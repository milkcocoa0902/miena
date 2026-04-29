package com.milkcocoa.info.miena.jpki.sign

import android.nfc.Tag
import android.util.Log
import com.milkcocoa.info.miena.adpu.Adpu
import com.milkcocoa.info.miena.adpu.ApduCommand
import com.milkcocoa.info.miena.adpu.CommandAdpu
import com.milkcocoa.info.miena.exception.NoVerifyCountRemainsException
import com.milkcocoa.info.miena.jpki.Jpki
import com.milkcocoa.info.miena.pin.StrPin
import com.milkcocoa.info.miena.util.Extension.toByteArray
import com.milkcocoa.info.miena.util.IsoDepUtil.critical
import com.milkcocoa.info.miena.util.IsoDepUtil.isoDep
import com.milkcocoa.info.miena.util.Sha1
import java.io.ByteArrayInputStream
import java.security.cert.CertificateFactory
import java.security.cert.X509Certificate
import kotlin.experimental.and

/**
 * JpkiSign
 * @author keita
 * @since 2023/12/17 15:26
 */

/**
 *
 */
class JpkiSign: Jpki<StrPin>() {
    override val certificatePublicKeyEF: ByteArray = byteArrayOf(0x00, 0x01)
    override val certificatePrivateKeyEF: ByteArray = byteArrayOf(0x00, 0x1A)
    override val pinCodeElementFile: ByteArray = byteArrayOf(0x00, 0x1B)
}