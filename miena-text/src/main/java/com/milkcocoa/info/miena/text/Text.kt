package com.milkcocoa.info.miena.text

import android.nfc.Tag
import android.util.Log
import com.milkcocoa.info.miena.text.protocol.MienaText
import com.milkcocoa.info.miena.adpu.ApduCommand
import com.milkcocoa.info.miena.entity.BasicInfo
import com.milkcocoa.info.miena.entity.CardSignature
import com.milkcocoa.info.miena.pin.Pin
import com.milkcocoa.info.miena.protocol.Miena
import com.milkcocoa.info.miena.util.Extension.asn1FrameIterator
import com.milkcocoa.info.miena.util.Extension.toByteArray
import com.milkcocoa.info.miena.util.Extension.toHexString
import com.milkcocoa.info.miena.util.IsoDepUtil.critical
import com.milkcocoa.info.miena.util.IsoDepUtil.isoDep

/**
 * TextSupport
 * @author keita
 * @since 2023/12/18 20:52
 */

/**
 *
 */
import com.milkcocoa.info.miena.entity.BasicAttrs
import com.milkcocoa.info.miena.entity.PersonalNumber
import com.milkcocoa.info.miena.exception.IllegalTagException
import com.milkcocoa.info.miena.text.capability.BasicAttrsReadable
import com.milkcocoa.info.miena.text.capability.PersonalNumberReadable
import com.milkcocoa.info.miena.text.util.AttrTag
import com.milkcocoa.info.miena.text.scope.TextBasicAttrs
import com.milkcocoa.info.miena.text.scope.TextFull
import com.milkcocoa.info.miena.text.scope.TextNumber

abstract class Text<PIN: Pin>: MienaText<PIN>, PersonalNumberReadable, BasicAttrsReadable {
    override fun selectPersonalNumber(tag: Tag) {
        personalNumberEF?.let { selectEF(tag, it) } ?: throw IllegalStateException("Not supported")
    }

    override fun readPersonalNumber(tag: Tag): PersonalNumber {
        return tag.isoDep().critical { apdu->
            val readPersonalNumberResult = apdu.transceive(ApduCommand.ReadBinary(
                P1 = 0x00,
                P2 = 0x00,
                Le = 0x00.toByteArray()
            ))
            val maybePersonalNumber = readPersonalNumberResult.asn1FrameIterator().next()
            maybePersonalNumber.tag.takeIf { it == 16 } ?: throw IllegalTagException("マイナンバーじゃない")

            return@critical PersonalNumber(String(maybePersonalNumber.value!!))
        }
    }

    override fun selectBasicAttrs(tag: Tag) {
        basicAttrsEF?.let { selectEF(tag, it) } ?: throw IllegalStateException("Not supported")
    }

    override fun readBasicAttrs(tag: Tag): BasicAttrs {
        return tag.isoDep().critical { apdu->
            val preloadResponse = apdu.transceive(ApduCommand.ReadBinary(
                P1 = 0x00,
                P2 = 0x00,
                Le = byteArrayOf(0x03)
            ))

            val readBasicAttrResult = apdu.transceive(ApduCommand.ReadBinary(
                P1 = 0x00,
                P2 = 0x03.toByte(), // 先頭の領域を読み飛ばす
                Le = preloadResponse.asn1FrameIterator().next().frameSize.toByteArray()
            ))

            var name: String = ""
            var address: String = ""
            var birth: String = ""
            var sex: String = ""
            readBasicAttrResult.rawData.asn1FrameIterator().forEach {
                when(AttrTag.valueOf(it.tag)){
                    AttrTag.Header -> Log.i("HEADER", it.value?.toList()?.toString() ?: "")
                    AttrTag.Name -> it.value?.apply { name = String(this) }
                    AttrTag.Address -> it.value?.apply { address = String(this) }
                    AttrTag.Birthday ->  it.value?.apply { birth = String(this) }
                    AttrTag.Sex -> it.value?.apply {
                        sex = String(this).let {
                            if(it == "1") "男性"
                            else if(it == "2") "女性"
                            else if(it == "9") "その他"
                            else "不明"
                        }
                    }
                    else -> Unit
                }
            }
            return@critical BasicAttrs(
                address = address,
                name = name,
                sex = sex,
                birthday = birth
            )
        }
    }
    override fun readBasicInfo(tag: Tag): BasicInfo {
        return tag.isoDep().critical {apdu->
            val preloadResponse = apdu.transceive(ApduCommand.ReadBinary(
                P1 = 0x00,
                P2 = 0x00,
                Le = 0x05.toByteArray()
            ))

            val readBasicInfoResult = apdu.transceive(ApduCommand.ReadBinary(
                P1 = 0x00,
                P2 = 0x05,
                Le = preloadResponse.asn1FrameIterator().next().frameSize.toByteArray()
            ))

            var apInfo = ""
            var version = -1
            var extAdpu = -1
            var vendor = -1
            var option = -1
            var keyId = ""
            readBasicInfoResult.asn1FrameIterator().forEach {
                when(it.tag){
                    65 ->{
                        it.value?.toHexString()?.apply { apInfo = this }
                        it.value?.getOrNull(0)?.toInt()?.apply { version = this }
                        it.value?.getOrNull(1)?.toInt()?.apply { extAdpu = this }
                        it.value?.getOrNull(2)?.toInt()?.apply { vendor = this }
                        it.value?.getOrNull(3)?.toInt()?.apply { option = this }
                    }
                    66 ->{
                        it.value?.toHexString()?.apply { keyId = this }
                    }
                    else ->{
                        // ??????
                        // Log.i("Padding?", it.value?.joinToString(separator = "") { eachByte -> "%02x".format(eachByte) } ?: "")
                    }
                }
            }

            return@critical BasicInfo(
                apInfo = apInfo,
                version = version,
                extAdpu = extAdpu,
                vendor = vendor,
                option = option,
                keyId = keyId
            )
        }
    }

    override fun readCertificate(tag: Tag) {
        tag.isoDep().critical {apdu->
            val preloadResponse = apdu.transceive(ApduCommand.ReadBinary(
                P1 = 0x00,
                P2 = 0x00,
                Le = byteArrayOf(0x00)
            ))
            val preloadAsn1 = preloadResponse.asn1FrameIterator().next().frameSize

            val certificateByteArray = apdu.transceive(ApduCommand.ReadBinary(
                P1 = 0x00,
                P2 = 0x00,
                Le = preloadAsn1.toByteArray()
            ))

            // 何フォーマットかわからないが、一応読み込めている。
            // 読み込めているデータ、もしかしたら間違っているかもしれないが、
            // フォーマットがわからないのでどうしようもない
            certificateByteArray.asn1FrameIterator().forEach {
                Log.i("FRAME", "${it.tag} : ${it.value?.let { String(it) }}")
            }
        }
    }
    override fun readSignature(tag: Tag) : CardSignature{
        return tag.isoDep().critical {apdu->
            // 5byte読みの根拠がわからん。
            // デバッグしてたら自分のカードだと5byteを境になんかあったのでひとひとまず
            val preloadResponse = apdu.transceive(ApduCommand.ReadBinary(
                P1 = 0x00,
                P2 = 0x00,
                Le = byteArrayOf(0x05)
            ))
            val preloadAsn1 = preloadResponse.asn1FrameIterator().next().frameSize

            val certificateByteArray = apdu.transceive(ApduCommand.ReadBinary(
                P1 = 0x00,
                P2 = 0x05,
                Le = preloadAsn1.toByteArray()
            ))

            var mynumDigest = ""
            var attrsDigest = ""
            var sig = ""
            certificateByteArray.asn1FrameIterator().forEach {
                when(it.tag){
                    49 ->{
                        it.value?.toHexString()?.apply { mynumDigest = this }
                    }
                    50 ->{
                        it.value?.toHexString()?.apply { attrsDigest = this }
                    }
                    51 ->{
                        it.value?.toHexString()?.apply { sig = this }
                    }
                    else ->{
                        // ??????
                        // Log.i("Padding?", it.value?.joinToString(separator = "") { eachByte -> "%02x".format(eachByte) } ?: "")
                    }
                }
            }

            return@critical CardSignature(
                myNumberDigest = mynumDigest,
                attrsDigest = attrsDigest,
                signature = sig
            )
        }
    }
}

val Miena<*>.textFull: TextFull by lazy { TextFull() }
val Miena<*>.textNumber: TextNumber by lazy { TextNumber() }
val Miena<*>.textBasicAttrs: TextBasicAttrs by lazy { TextBasicAttrs() }

