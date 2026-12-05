package com.milkcocoa.info.miena.jpki.authenticate

import com.milkcocoa.info.miena.jpki.Jpki
import com.milkcocoa.info.miena.pin.DigitPin


class JpkiAuth : Jpki<DigitPin>(){
    override val certificatePublicKeyEF: ByteArray = byteArrayOf(0x00, 0x0A)
    override val certificatePrivateKeyEF: ByteArray = byteArrayOf(0x00, 0x17)
    override val pinCodeElementFile: ByteArray = byteArrayOf(0x00, 0x18)
}