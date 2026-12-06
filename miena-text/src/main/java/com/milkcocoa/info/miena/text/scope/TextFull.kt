package com.milkcocoa.info.miena.text.scope

import android.nfc.Tag
import com.milkcocoa.info.miena.pin.DigitPin
import com.milkcocoa.info.miena.text.MienaText
import com.milkcocoa.info.miena.text.capability.BasicAttrsReadable
import com.milkcocoa.info.miena.text.capability.PersonalNumberReadable

/**
 * TextSupportFull
 * @author keita
 * @since 2023/12/18 20:49
 */

/**
 *
 */
class TextFull: MienaText<DigitPin>, BasicAttrsReadable, PersonalNumberReadable {
    override val pinCodeElementFile: ByteArray = byteArrayOf(0x00, 0x11)
    override val basicAttrsEF: ByteArray = byteArrayOf(0x00, 0x02)
    override val personalNumberEF: ByteArray = byteArrayOf(0x00, 0x01)
    override fun selectBasicAttrs(tag: Tag) {
        selectEF(tag, basicAttrsEF)
    }
    override fun selectPersonalNumber(tag: Tag) {
        selectEF(tag, personalNumberEF)
    }
}