package com.milkcocoa.info.miena.util

import android.nfc.Tag
import android.nfc.tech.IsoDep
import com.milkcocoa.info.miena.adpu.Adpu

/**
 * IsoDepUtil
 * @author keita
 * @since 2023/12/17 13:28
 */

/**
 *
 */
object IsoDepUtil {
    fun Tag.isoDep(timeout: Int = 1000) = IsoDep.get(this).apply { this.timeout = timeout }
    fun <T> IsoDep.critical(action: (Adpu) -> T): T {
        return kotlin.runCatching {
            connect()
            val result: T = action(Adpu(this))
            close()
            result
        }.getOrThrow().also {
            close()
        }
    }
}