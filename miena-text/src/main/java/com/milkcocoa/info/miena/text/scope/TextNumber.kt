package com.milkcocoa.info.miena.text.scope


import android.nfc.Tag
import com.milkcocoa.info.miena.pin.MyNumberPin
import com.milkcocoa.info.miena.text.MienaText
import com.milkcocoa.info.miena.text.capability.PersonalNumberReadable

/**
 * TextSupportNumber
 * @author keita
 * @since 2023/12/18 20:49
 */

/**
 *
 */
class TextNumber: MienaText<MyNumberPin>, PersonalNumberReadable {
    override val pinCodeElementFile: ByteArray = byteArrayOf(0x00, 0x14)
    override val personalNumberEF: ByteArray = byteArrayOf(0x00, 0x01)
    override fun selectPersonalNumber(tag: Tag) {
        selectEF(tag, personalNumberEF)
    }
}