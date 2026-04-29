package com.milkcocoa.info.miena.text.scope

import android.nfc.Tag
import com.milkcocoa.info.miena.text.protocol.MienaTextNumber
import com.milkcocoa.info.miena.adpu.Adpu
import com.milkcocoa.info.miena.adpu.ApduCommand
import com.milkcocoa.info.miena.adpu.CommandAdpu
import com.milkcocoa.info.miena.entity.BasicAttrs
import com.milkcocoa.info.miena.entity.PersonalNumber
import com.milkcocoa.info.miena.exception.IllegalTagException
import com.milkcocoa.info.miena.pin.MyNumberPin
import com.milkcocoa.info.miena.text.Text
import com.milkcocoa.info.miena.util.Extension.toByteArray
import com.milkcocoa.info.miena.util.IsoDepUtil.critical
import com.milkcocoa.info.miena.util.IsoDepUtil.isoDep

/**
 * TextSupportNumber
 * @author keita
 * @since 2023/12/18 20:49
 */

/**
 *
 */
class TextNumber: Text<MyNumberPin>(), MienaTextNumber {
    override val pinCodeElementFile: ByteArray by lazy {
        byteArrayOf(0x00, 0x14)
    }
}