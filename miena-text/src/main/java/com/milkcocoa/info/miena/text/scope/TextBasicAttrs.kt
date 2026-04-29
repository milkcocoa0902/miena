package com.milkcocoa.info.miena.text.scope

import android.R.attr.name
import android.nfc.Tag
import android.util.Log
import com.milkcocoa.info.miena.text.protocol.MienaTextBasicAttrs
import com.milkcocoa.info.miena.adpu.Adpu
import com.milkcocoa.info.miena.adpu.ApduCommand
import com.milkcocoa.info.miena.adpu.CommandAdpu
import com.milkcocoa.info.miena.entity.BasicAttrs
import com.milkcocoa.info.miena.entity.PersonalNumber
import com.milkcocoa.info.miena.pin.ComplexPin
import com.milkcocoa.info.miena.text.Text
import com.milkcocoa.info.miena.util.Extension.asn1FrameIterator
import com.milkcocoa.info.miena.util.Extension.toByteArray
import com.milkcocoa.info.miena.util.IsoDepUtil.critical
import com.milkcocoa.info.miena.util.IsoDepUtil.isoDep

/**
 * TextSupportBasicAttrs
 * @author keita
 * @since 2023/12/18 20:48
 */

/**
 *
 */
class TextBasicAttrs: Text<ComplexPin>(), MienaTextBasicAttrs {
    override val pinCodeElementFile: ByteArray by lazy {
        byteArrayOf(0x00, 0x15)
    }
}