package com.milkcocoa.info.miena.text.protocol

import android.nfc.Tag
import com.milkcocoa.info.miena.pin.DigitPin
import com.milkcocoa.info.miena.text.capability.BasicAttrsReadable
import com.milkcocoa.info.miena.text.capability.PersonalNumberReadable

interface MienaTextFull: MienaText<DigitPin> , BasicAttrsReadable, PersonalNumberReadable