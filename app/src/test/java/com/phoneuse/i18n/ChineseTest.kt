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
        assertEquals("将 2 个文件移至回收站？", ChineseStrings.translate("Move 2 files to the trash?"))
        assertEquals("发送消息前确认", ChineseStrings.translate("Confirm before sending messages"))
        assertEquals("已打开 Settings", ChineseStrings.translate("Opened Settings"))
        assertEquals("第 4 步", ChineseStrings.translate("Step 4"))
        assertEquals("手机报告当前音量为 50%。", ChineseStrings.translate("The phone reported 50% volume."))
        assertEquals("3 条需要回复 →", ChineseStrings.translate("3 need reply →"))
        assertEquals("5 分钟前", ChineseStrings.translate("5 min ago"))
        assertEquals("Office 地图，2 个地点", ChineseStrings.translate("Office map, 2 places"))
        assertEquals("模型调用失败：HTTP 500", ChineseStrings.translate("Model call failed: HTTP 500"))
        assertEquals("MCP 服务器错误（HTTP 401）", ChineseStrings.translate("MCP server error (HTTP 401)"))
        assertEquals("将 2 个文件移至回收站？", ChineseStrings.translate("Move 2 files to the trash?"))
        Lang.chinese = false
        assertEquals("Settings", tr("Settings", "설정"))
    }
}
