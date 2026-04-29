package com.milkcocoa.info.miena.text.capability

import android.nfc.Tag
import android.util.Log
import com.milkcocoa.info.miena.adpu.ApduCommand
import com.milkcocoa.info.miena.entity.BasicAttrs
import com.milkcocoa.info.miena.text.util.AttrTag
import com.milkcocoa.info.miena.util.Extension.asn1FrameIterator
import com.milkcocoa.info.miena.util.Extension.toByteArray
import com.milkcocoa.info.miena.util.IsoDepUtil.critical
import com.milkcocoa.info.miena.util.IsoDepUtil.isoDep

interface BasicAttrsReadable {
    val basicAttrsElementFile: ByteArray get() = byteArrayOf(0x00, 0x02)

    fun selectBasicAttrs(tag: Tag)

    fun readBasicAttrs(tag: Tag): BasicAttrs {
        return tag.isoDep().critical { apdu->
            val preloadResponse = apdu.transceive(ApduCommand.ReadBinary(
                P1 = 0x00,
                P2 = 0x00,
                Le = byteArrayOf(0x03)
            ))
            // preloadResponse.validate()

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
}