package com.milkcocoa.info.miena.text

import com.milkcocoa.info.miena.protocol.Miena

/**
 * TextSupport
 * @author keita
 * @since 2023/12/18 20:52
 */

/**
 *
 */
import com.milkcocoa.info.miena.text.scope.TextBasicAttrs
import com.milkcocoa.info.miena.text.scope.TextFull
import com.milkcocoa.info.miena.text.scope.TextNumber


val Miena<*>.textFull: TextFull by lazy { TextFull() }
val Miena<*>.textNumber: TextNumber by lazy { TextNumber() }
val Miena<*>.textBasicAttrs: TextBasicAttrs by lazy { TextBasicAttrs() }

