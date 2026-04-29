package com.milkcocoa.info.miena.text.scope

import android.nfc.Tag
import com.milkcocoa.info.miena.text.protocol.MienaTextBasicAttrs
import com.milkcocoa.info.miena.pin.ComplexPin
import com.milkcocoa.info.miena.text.Text

/**
 * TextSupportBasicAttrs
 * @author keita
 * @since 2023/12/18 20:48
 */

/**
 *
 */
class TextBasicAttrs: Text<ComplexPin>(), MienaTextBasicAttrs {
    override val pinCodeElementFile: ByteArray = byteArrayOf(0x00, 0x15)
    override val basicAttrsEF: ByteArray = byteArrayOf(0x00, 0x02)
}