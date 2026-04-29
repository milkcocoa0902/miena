package com.milkcocoa.info.miena.text.capability

import android.nfc.Tag
import com.milkcocoa.info.miena.adpu.ApduCommand
import com.milkcocoa.info.miena.entity.PersonalNumber
import com.milkcocoa.info.miena.exception.IllegalTagException
import com.milkcocoa.info.miena.util.Extension.toByteArray
import com.milkcocoa.info.miena.util.IsoDepUtil.critical
import com.milkcocoa.info.miena.util.IsoDepUtil.isoDep

interface PersonalNumberReadable {
    val personalNumberElementFile: ByteArray get() = byteArrayOf(0x00, 0x01)

    fun selectPersonalNumber(tag: Tag)

    fun readPersonalNumber(tag: Tag): PersonalNumber{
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
}