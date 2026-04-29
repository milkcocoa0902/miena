package com.milkcocoa.info.miena.jpki

import android.nfc.Tag
import com.milkcocoa.info.miena.jpki.protocol.MiinaJpki
import com.milkcocoa.info.miena.adpu.Adpu
import com.milkcocoa.info.miena.adpu.ApduCommand
import com.milkcocoa.info.miena.adpu.CommandAdpu
import com.milkcocoa.info.miena.jpki.authenticate.JpkiAuth
import com.milkcocoa.info.miena.jpki.sign.JpkiSign
import com.milkcocoa.info.miena.pin.Pin
import com.milkcocoa.info.miena.protocol.Miena
import com.milkcocoa.info.miena.util.Extension.toByteArray
import com.milkcocoa.info.miena.util.IsoDepUtil.critical
import com.milkcocoa.info.miena.util.IsoDepUtil.isoDep
import com.milkcocoa.info.miena.util.Sha1
import java.io.ByteArrayInputStream
import java.security.cert.CertificateFactory
import java.security.cert.X509Certificate

/**
 * Jpki
 * @author keita
 * @since 2023/12/17 13:50
 */

/**
 *
 */
abstract class Jpki<PIN: Pin> : MiinaJpki<PIN> {
    abstract val certificatePublicKeyEF: ByteArray
    abstract val certificatePrivateKeyEF: ByteArray

    override fun readCertificatePublicKey(tag: Tag): X509Certificate {
        return tag.isoDep().critical { adpu ->
            val preloadResponse = adpu.transceive(ApduCommand.ReadBinary(
                P1 = 0x00,
                P2 = 0x00,
                Le = byteArrayOf(0x04)
            ))
            val preloadAsn1 = preloadResponse.asn1FrameIterator().next().frameSize

            val certificateByteArray = adpu.transceive(ApduCommand.ReadBinary(
                P1 = 0x00,
                P2 = 0x00,
                Le = preloadAsn1.toByteArray()
            ))

            // X.509形式に変換
            CertificateFactory.getInstance("X.509").generateCertificate(
                ByteArrayInputStream(certificateByteArray.data)
            ) as X509Certificate
        }
    }

    override fun computeSignature(tag: Tag, data: ByteArray): ByteArray {
        return tag.isoDep(timeout = 5000).critical { apdu->

            val digestInfo = Sha1(data = data).digestInfo()

            val response = apdu.transceive(ApduCommand.ComputeSignature(
                Lc = byteArrayOf(digestInfo.size.toByte()),
                DF = digestInfo,
                Le = byteArrayOf(0x00)
            ))

            return@critical response.data
        }
    }



    override fun selectCertificatePublicKey(tag: Tag) {
        selectEF(tag, certificatePublicKeyEF)
    }

    override fun selectPin(tag: Tag) {
        selectEF(tag, pinCodeEF)
    }

    override fun selectCertificatePrivateKey(tag: Tag) {
        selectEF(tag, certificatePrivateKeyEF)
    }
}


val Miena<*>.jpkiAuth: JpkiAuth by lazy { JpkiAuth() }
val Miena<*>.jpkiSign: JpkiSign by lazy { JpkiSign() }