package com.milkcocoa.info.miena.text.scope

import android.nfc.Tag
import com.milkcocoa.info.miena.text.protocol.MienaTextFull
import com.milkcocoa.info.miena.pin.DigitPin
import com.milkcocoa.info.miena.text.Text

/**
 * TextSupportFull
 * @author keita
 * @since 2023/12/18 20:49
 */

/**
 *
 */
class TextFull: Text<DigitPin>(), MienaTextFull {
    override val pinCodeElementFile: ByteArray = byteArrayOf(0x00, 0x11)
    override val basicAttrsEF: ByteArray = byteArrayOf(0x00, 0x02)
    override val personalNumberEF: ByteArray = byteArrayOf(0x00, 0x01)
}