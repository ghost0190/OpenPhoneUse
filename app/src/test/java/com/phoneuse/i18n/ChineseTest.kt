package com.phoneuse.i18n

import java.util.Locale
import java.time.DayOfWeek
import com.phoneuse.agent.FileModule
import com.phoneuse.cards.CardActions
import com.phoneuse.cards.PhotosCard
import com.phoneuse.phone.ConfirmGate
import com.phoneuse.phone.ConfirmKind
import com.phoneuse.phone.RunTrigger
import com.phoneuse.routine.RoutineText
import com.phoneuse.proactive.BriefingText
import com.phoneuse.ui.chat.confirmCopy
import com.phoneuse.risk.RiskCategory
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

    @Test fun chineseCardActionsKeepTheirOriginalAuthorizationRules() {
        Lang.korean = false
        Lang.arabic = false
        Lang.chinese = true
        val event = RunTrigger.CardButton(CardActions.saveEvent().text)
        assertEquals("按原样保存此日程", event.prompt)
        assertNull(ConfirmGate.refusal(ConfirmKind.EVENT, event, tainted = false))
        assertNotNull(ConfirmGate.refusal(ConfirmKind.EVENT, event, tainted = true))
        val photos = PhotosCard("test", listOf("content://a", "content://b", "content://c"))
        for (selected in listOf(emptySet<String>(), setOf("content://a", "content://c"))) {
            val button = RunTrigger.CardButton(CardActions.makeAlbum(photos, selected).text)
            assertNull(ConfirmGate.refusal(ConfirmKind.ALBUM, button, tainted = false))
            assertNotNull(ConfirmGate.refusal(ConfirmKind.ALBUM, button, tainted = true))
        }
        assertNotNull(ConfirmGate.refusal(ConfirmKind.ALBUM, RunTrigger.Other, tainted = false))
        assertNotNull(ConfirmGate.refusal(ConfirmKind.ALBUM, RunTrigger.CardButton("用照片 1 创建相册并发送"), tainted = false))
    }

    @Test fun chineseTrashConfirmationAndRoutineDetails() {
        Lang.korean = false
        Lang.arabic = false
        Lang.chinese = true
        val paths = (1..7).map { "Download/$it.txt" }
        val summary = FileModule.trashSummary(paths)
        assertEquals(paths.take(5) to 2, FileModule.parseTrash(summary))
        assertEquals("将 7 个文件移至回收站？", confirmCopy(RiskCategory.DELETE, summary).question)
        assertEquals("周一", RoutineText.dayLabel(DayOfWeek.MONDAY))
        assertEquals("每周一", RoutineText.days(setOf(DayOfWeek.MONDAY)))
        assertEquals("2 小时", RoutineText.minutes(120))
        assertTrue(BriefingText.WEATHER_INSTRUCTIONS.contains("Simplified Chinese"))
        assertEquals("手机报告当前为 静音 模式。", ChineseStrings.translate("The phone reported silent mode."))
    }

    @Test fun storedNativeSummariesRemainReadableAfterLanguageChange() {
        Lang.korean = false
        Lang.arabic = false
        Lang.chinese = false
        val text = "First line\nSecond line"
        val sms = com.phoneuse.phone.SmsTool.confirmSummary("123456789", text)
        val timer = com.phoneuse.phone.AlarmTool.timerSummary(60, "Tea")
        Lang.chinese = true
        val card = confirmCopy(RiskCategory.SEND, sms)
        assertEquals("确认短信", card.kicker)
        assertEquals(listOf(text), card.details)
        assertTrue(card.question.contains("123456789"))
        val timerCard = confirmCopy(RiskCategory.CHANGE, timer)
        assertEquals("确认计时器", timerCard.kicker)
        assertEquals(listOf("Tea"), timerCard.details)
        val chineseSms = com.phoneuse.phone.SmsTool.confirmSummary("123456789", text)
        Lang.chinese = false
        assertEquals(listOf(text), confirmCopy(RiskCategory.SEND, chineseSms).details)
        // An ordinary text with the same label but no private marker must stay generic.
        assertEquals("Confirm send", confirmCopy(RiskCategory.SEND, "Send text → 123456789\nhi").kicker)
    }

    @Test fun indirectLabelsAreTranslated() {
        Lang.korean = false
        Lang.arabic = false
        Lang.chinese = true
        assertEquals("待办事项", com.phoneuse.memory.MemoryKind.TODO.label)
        assertEquals("收到通知时", com.phoneuse.routine.TriggerKind.NOTIFICATION.label)
        assertEquals("仅发送通知", com.phoneuse.routine.ActionKind.NOTIFY.label)
        assertEquals("输入 1,200 token，输出 34 token", ChineseStrings.translate("1,200 tokens in, 34 out"))
    }
}
