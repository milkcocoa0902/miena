package com.milkcocoa.info.miena.protocol

import android.nfc.Tag
import com.milkcocoa.info.miena.adpu.Adpu
import com.milkcocoa.info.miena.adpu.ApduCommand
import com.milkcocoa.info.miena.adpu.CommandAdpu
import com.milkcocoa.info.miena.exception.NoVerifyCountRemainsException
import com.milkcocoa.info.miena.pin.Pin
import com.milkcocoa.info.miena.util.IsoDepUtil.critical
import com.milkcocoa.info.miena.util.IsoDepUtil.isoDep

/**
 * Miena
 * @author keita
 * @since 2023/12/19 02:24
 */

/**
 *
 */
interface Miena<PIN: Pin> {
    val dedicatedFile: ByteArray
    val pinCodeElementFile: ByteArray

    fun selectAP(tag: Tag){
        tag.isoDep().critical { apdu ->
            apdu.transceive(ApduCommand.SelectAP(DF = dedicatedFile))
        }
    }

    fun selectPin(tag: Tag) {
        selectEF(tag, pinCodeElementFile)
    }

    fun selectEF(tag: Tag, addr: ByteArray){
        if(addr.size != 2) throw IllegalArgumentException("")

        tag.isoDep().critical { apdu ->
            val selectFile = CommandAdpu(
                CLA = 0x00,
                INS = 0xA4.toByte(),
                P1 = 0x02,
                P2 = 0x0C,
                Lc = byteArrayOf(0x02),
                DF = addr
            )
            apdu.transceive(ApduCommand.SelectElement(
                DF = addr,
            ))
        }
    }

    fun verifyPin(tag: Tag?, pin: PIN){
        requireNotNull(tag)

        tag.isoDep().critical { apdu->
            apdu.transceive(ApduCommand.Verify(
                DF = pin.toByteArray(),
                Lc = byteArrayOf(pin.length().toByte())
            ))
        }
    }

    fun verifyCountRemains(tag: Tag): Int{
        return tag.isoDep().critical { apdu->
            val verifyAdpu = CommandAdpu(
                CLA = 0x00,
                INS = 0x20,
                P1 = 0x00,
                P2 = 0x80.toByte()
            )
            val response = apdu.transceive(
                ApduCommand.Verify(
                    DF = byteArrayOf(),
                ),
                validate = false
            )

            // ロックまでの残回数を問い合わせるとき、コマンドの終端が変化する
            // 終端が[0x63, 0x6?]になり、?が残回数
            for(cnt in 1.until(15)){
                if(response.validate(sw1 = 0x63, sw2 = (0xC0 + cnt).toByte())){
                    return@critical cnt
                }
            }
            throw NoVerifyCountRemainsException("カードがロックされています")
        }
    }
}