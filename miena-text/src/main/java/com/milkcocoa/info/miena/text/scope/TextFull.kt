package com.milkcocoa.info.miena.text.scope

import android.nfc.Tag
import android.util.Log
import com.milkcocoa.info.miena.text.protocol.MienaTextFull
import com.milkcocoa.info.miena.adpu.Adpu
import com.milkcocoa.info.miena.adpu.ApduCommand
import com.milkcocoa.info.miena.adpu.CommandAdpu
import com.milkcocoa.info.miena.entity.BasicAttrs
import com.milkcocoa.info.miena.entity.PersonalNumber
import com.milkcocoa.info.miena.exception.IllegalTagException
import com.milkcocoa.info.miena.pin.DigitPin
import com.milkcocoa.info.miena.text.Text
import com.milkcocoa.info.miena.text.util.AttrTag
import com.milkcocoa.info.miena.util.Extension.asn1FrameIterator
import com.milkcocoa.info.miena.util.Extension.toByteArray
import com.milkcocoa.info.miena.util.IsoDepUtil.critical
import com.milkcocoa.info.miena.util.IsoDepUtil.isoDep

/**
 * TextSupportFull
 * @author keita
 * @since 2023/12/18 20:49
 */

/**
 *
 */
class TextFull: Text<DigitPin>(), MienaTextFull {
    override val pinCodeElementFile: ByteArray by lazy {
        byteArrayOf(0x00, 0x11)
    }
}