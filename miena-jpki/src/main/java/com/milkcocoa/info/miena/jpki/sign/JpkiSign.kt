package com.milkcocoa.info.miena.jpki.sign

import com.milkcocoa.info.miena.jpki.Jpki
import com.milkcocoa.info.miena.pin.StrPin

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