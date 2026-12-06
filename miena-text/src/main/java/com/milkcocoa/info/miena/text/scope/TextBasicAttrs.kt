package com.milkcocoa.info.miena.text.scope

import android.nfc.Tag
import com.milkcocoa.info.miena.pin.ComplexPin
import com.milkcocoa.info.miena.text.MienaText
import com.milkcocoa.info.miena.text.capability.BasicAttrsReadable

/**
 * TextSupportBasicAttrs
 * @author keita
 * @since 2023/12/18 20:48
 */

/**
 *
 */
class TextBasicAttrs: MienaText<ComplexPin>, BasicAttrsReadable {
    override val pinCodeElementFile: ByteArray = byteArrayOf(0x00, 0x15)
    override val basicAttrsEF: ByteArray = byteArrayOf(0x00, 0x02)
    override fun selectBasicAttrs(tag: Tag) {
        selectEF(tag, basicAttrsEF)
    }
}