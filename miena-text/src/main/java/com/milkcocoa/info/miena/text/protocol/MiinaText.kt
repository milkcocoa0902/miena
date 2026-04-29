package com.milkcocoa.info.miena.text.protocol

import android.nfc.Tag
import com.milkcocoa.info.miena.entity.BasicAttrs
import com.milkcocoa.info.miena.entity.BasicInfo
import com.milkcocoa.info.miena.entity.CardSignature
import com.milkcocoa.info.miena.entity.PersonalNumber
import com.milkcocoa.info.miena.pin.Pin
import com.milkcocoa.info.miena.protocol.Miena

/**
 * Miina
 * @author keita
 * @since 2023/12/17 13:53
 */

/**
 *
 */
interface MienaText<PIN: Pin>: Miena<PIN> {
    override val dedicatedFile: ByteArray
        get() = byteArrayOf(
                0xD3.toByte(),
                0x92.toByte(),
                0x10.toByte(),
                0x00,
                0x31,
                0x00,
                0x01,
                0x01,
                0x04,
                0x08
            )

    val basicInformationEF: ByteArray get() = byteArrayOf(0x00, 0x05)
    val certificateEF: ByteArray get() = byteArrayOf(0x00, 0x04)
    val signatureEF: ByteArray get() = byteArrayOf(0x00, 0x03)
    val basicAttrsEF: ByteArray? get() = null
    val personalNumberEF: ByteArray? get() = null


    fun selectBasicInfo(tag: Tag){
        selectEF(tag, basicInformationEF)
    }

    fun selectCertificate(tag: Tag){
        selectEF(tag, certificateEF)
    }

    fun selectSignature(tag: Tag){
        selectEF(tag, signatureEF)
    }

    fun readSignature(tag: Tag): CardSignature
    fun readBasicInfo(tag: Tag): BasicInfo
    fun readCertificate(tag: Tag)
}

