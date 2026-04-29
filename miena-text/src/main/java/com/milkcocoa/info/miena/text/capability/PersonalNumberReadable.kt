package com.milkcocoa.info.miena.text.capability

import android.nfc.Tag
import com.milkcocoa.info.miena.adpu.ApduCommand
import com.milkcocoa.info.miena.entity.PersonalNumber
import com.milkcocoa.info.miena.exception.IllegalTagException
import com.milkcocoa.info.miena.util.Extension.toByteArray
import com.milkcocoa.info.miena.util.IsoDepUtil.critical
import com.milkcocoa.info.miena.util.IsoDepUtil.isoDep

interface PersonalNumberReadable {
    fun selectPersonalNumber(tag: Tag)
    fun readPersonalNumber(tag: Tag): PersonalNumber
}