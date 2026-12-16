package com.phoneuse.i18n

import org.junit.Assert.assertEquals
import org.junit.Test

class LegacyTextTest {
    @Test fun legacyTextOnlyChangesInChinese() {
        val old = Triple(Lang.korean, Lang.arabic, Lang.chinese)
        try {
            Lang.korean = false
            Lang.arabic = false
            Lang.chinese = true
            assertEquals("无法保存联系人", zhText("연락처를 저장하지 못했어요", "无法保存联系人"))
            Lang.chinese = false
            assertEquals("연락처를 저장하지 못했어요", zhText("연락처를 저장하지 못했어요", "无法保存联系人"))
        } finally {
            Lang.korean = old.first
            Lang.arabic = old.second
            Lang.chinese = old.third
        }
    }
}
