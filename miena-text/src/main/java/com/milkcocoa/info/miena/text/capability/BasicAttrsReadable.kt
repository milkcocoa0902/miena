package com.milkcocoa.info.miena.text.capability

import android.nfc.Tag
import android.util.Log
import com.milkcocoa.info.miena.adpu.ApduCommand
import com.milkcocoa.info.miena.entity.BasicAttrs
import com.milkcocoa.info.miena.text.util.AttrTag
import com.milkcocoa.info.miena.util.Extension.asn1FrameIterator
import com.milkcocoa.info.miena.util.Extension.toByteArray
import com.milkcocoa.info.miena.util.IsoDepUtil.critical
import com.milkcocoa.info.miena.util.IsoDepUtil.isoDep

interface BasicAttrsReadable {
    fun selectBasicAttrs(tag: Tag)
    fun readBasicAttrs(tag: Tag): BasicAttrs
}