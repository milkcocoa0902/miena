package com.milkcocoa.info.miena.jpki.protocol

import android.nfc.Tag
import com.milkcocoa.info.miena.pin.Pin
import com.milkcocoa.info.miena.protocol.Miena
import java.security.cert.X509Certificate

/**
 * Miina
 * @author keita
 * @since 2023/12/17 13:53
 */

/**
 *
 */
interface MiinaJpki<PIN : Pin> : Miena<PIN> {
    override val dedicatedFile: ByteArray
        get() = byteArrayOf(
            0xD3.toByte(),
            0x92.toByte(),
            0xF0.toByte(),
            0x00,
            0x26,
            0x01,
            0x00,
            0x00,
            0x00,
            0x01
        )




    val certificatePublicKeyEF: ByteArray
    val certificatePrivateKeyEF: ByteArray

    fun selectCertificatePublicKey(tag: Tag) = selectEF(tag, certificatePublicKeyEF)
    fun readCertificatePublicKey(tag: Tag): X509Certificate
    fun computeSignature(tag: Tag, data: ByteArray): ByteArray
    fun selectCertificatePrivateKey(tag: Tag) = selectEF(tag, certificatePrivateKeyEF)
}