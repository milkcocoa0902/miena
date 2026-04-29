package com.milkcocoa.info.miena.jpki.authenticate

import android.nfc.Tag
import android.util.Log
import java.io.ByteArrayInputStream
import com.milkcocoa.info.miena.adpu.Adpu
import com.milkcocoa.info.miena.util.Extension.toByteArray
import com.milkcocoa.info.miena.adpu.CommandAdpu
import com.milkcocoa.info.miena.exception.NoVerifyCountRemainsException
import com.milkcocoa.info.miena.jpki.Jpki
import com.milkcocoa.info.miena.pin.DigitPin
import com.milkcocoa.info.miena.util.IsoDepUtil.critical
import com.milkcocoa.info.miena.util.IsoDepUtil.isoDep
import com.milkcocoa.info.miena.util.Sha1
import java.security.cert.CertificateFactory
import java.security.cert.X509Certificate
import kotlin.contracts.contract

class JpkiAuth : Jpki<DigitPin>(){
    override val certificatePublicKeyEF: ByteArray = byteArrayOf(0x00, 0x0A)
    override val certificatePrivateKeyEF: ByteArray = byteArrayOf(0x00, 0x17)
    override val pinCodeElementFile: ByteArray = byteArrayOf(0x00, 0x18)
}