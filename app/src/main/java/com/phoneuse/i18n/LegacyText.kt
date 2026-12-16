package com.phoneuse.i18n

/**
 * Legacy Korean tool prose, not protocol tokens or user-provided data.
 * Preserve upstream behavior for all other locales.
 */
internal fun zhText(original: String, chinese: String): String =
    if (Lang.chinese && !Lang.korean && !Lang.arabic) chinese else original
