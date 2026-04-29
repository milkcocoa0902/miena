package com.milkcocoa.info.miena.text.protocol

import android.nfc.Tag
import com.milkcocoa.info.miena.pin.MyNumberPin
import com.milkcocoa.info.miena.text.capability.PersonalNumberReadable

interface MienaTextNumber: MienaText<MyNumberPin>, PersonalNumberReadable{
    override fun selectPersonalNumber(tag: Tag){
        selectEF(tag, personalNumberElementFile)
    }
}