package com.milkcocoa.info.miena.text.protocol

import android.nfc.Tag
import com.milkcocoa.info.miena.entity.BasicAttrs
import com.milkcocoa.info.miena.pin.ComplexPin
import com.milkcocoa.info.miena.text.capability.BasicAttrsReadable

interface MienaTextBasicAttrs: MienaText<ComplexPin>, BasicAttrsReadable{
    override fun selectBasicAttrs(tag: Tag){
        selectEF(tag, basicAttrsElementFile)
    }
}