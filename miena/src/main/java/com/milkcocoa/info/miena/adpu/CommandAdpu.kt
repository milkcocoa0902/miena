package com.milkcocoa.info.miena.adpu


sealed interface ApduCommand{
    val CLA: Byte
    val INS: Byte
    val P1: Byte
    val P2: Byte
    val Lc: ByteArray
    val DF: ByteArray
    val Le: ByteArray

    data class SelectAP(
        override val DF: ByteArray
    ): ApduCommand{
        override val CLA: Byte = 0x00
        override val INS: Byte = 0xA4.toByte()
        override val P1: Byte = 0x04
        override val P2: Byte = 0x0C
        override val Lc: ByteArray = byteArrayOf(DF.size.toByte())
        override val Le: ByteArray = byteArrayOf()

        init {
            require(DF.isNotEmpty()){ "DF size must be greater than 0" }
        }
    }

    data class SelectElement(
        override val DF: ByteArray
    ): ApduCommand{
        override val CLA: Byte = 0x00
        override val INS: Byte = 0xA4.toByte()
        override val P1: Byte = 0x02
        override val P2: Byte = 0x0C
        override val Lc: ByteArray = byteArrayOf(DF.size.toByte())
        override val Le: ByteArray = byteArrayOf()

        init {
            require(DF.isNotEmpty()){ "DF size must be greater than 0" }
        }
    }

    data class ReadBinary(
        override val P1: Byte = 0x00,
        override val P2: Byte = 0x00,
        override val Le: ByteArray = byteArrayOf(0x00)
    ): ApduCommand{
        override val CLA: Byte = 0x00
        override val INS: Byte = 0xB0.toByte()
        override val Lc: ByteArray = byteArrayOf()
        override val DF: ByteArray = byteArrayOf()
    }

    data class Verify(
        override val DF: ByteArray = byteArrayOf(),
    ): ApduCommand{
        override val CLA: Byte = 0x00
        override val INS: Byte = 0x20
        override val P1: Byte = 0x00
        override val P2: Byte = 0x80.toByte()
        override val Lc: ByteArray
            get() = when(val sz = DF.size) {
                0 -> byteArrayOf()
                else -> byteArrayOf(sz.toByte())
            }
        override val Le: ByteArray = byteArrayOf()
    }

    data class ComputeSignature(
        override val DF: ByteArray = byteArrayOf(),
        override val Le: ByteArray = byteArrayOf()
    ): ApduCommand{
        override val CLA: Byte = 0x80.toByte()
        override val INS: Byte = 0x2A
        override val P1: Byte = 0x00
        override val P2: Byte = 0x80.toByte()
        override val Lc: ByteArray = byteArrayOf(DF.size.toByte())

        init {
            require(DF.isNotEmpty()){ "DF size must be greater than 0" }
        }
    }

    fun build() = byteArrayOf(CLA, INS, P1, P2)
            .plus(Lc)
            .plus(DF)
            .plus(Le)
}