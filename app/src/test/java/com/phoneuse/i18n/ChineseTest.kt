package com.phoneuse.i18n

import java.util.Locale
import org.junit.After
import org.junit.Assert.*
import org.junit.Test

class ChineseTest {
    private val korean = Lang.korean
    private val arabic = Lang.arabic
    private val chinese = Lang.chinese

    @After fun restore() {
        Lang.korean = korean
        Lang.arabic = arabic
        Lang.chinese = chinese
    }

    @Test fun simplifiedChineseLocales() {
        assertTrue(Lang.isSimplifiedChinese(Locale.SIMPLIFIED_CHINESE))
        assertTrue(Lang.isSimplifiedChinese(Locale.forLanguageTag("zh-Hans")))
        assertTrue(Lang.isSimplifiedChinese(Locale.forLanguageTag("zh-SG")))
        assertFalse(Lang.isSimplifiedChinese(Locale.forLanguageTag("zh-Hant-TW")))
        assertFalse(Lang.isSimplifiedChinese(Locale.TRADITIONAL_CHINESE))
        assertFalse(Lang.isSimplifiedChinese(Locale.KOREA))
    }

    @Test fun translatesAndFallsBack() {
        Lang.korean = false
        Lang.arabic = false
        Lang.chinese = true
        assertEquals("zh-CN", Lang.tag)
        assertEquals("Simplified Chinese", Lang.name)
        assertEquals("设置", tr("Settings", "설정"))
        assertEquals("3 秒", tr("3 seconds", "3초"))
        assertEquals("模型 ID（例如：gpt-4o）", ChineseStrings.translate("Model ID (e.g. gpt-4o)"))
        assertEquals("拨打 Settings？", ChineseStrings.translate("Call Settings?"))
        assertEquals("OpenPhoneUse", tr("OpenPhoneUse", "OpenPhoneUse"))
        Lang.chinese = false
        assertEquals("Settings", tr("Settings", "설정"))
    }
}
