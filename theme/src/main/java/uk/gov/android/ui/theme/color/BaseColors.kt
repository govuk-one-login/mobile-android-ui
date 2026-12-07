package uk.gov.android.ui.theme.color

import androidx.compose.ui.graphics.Color

/**
 * You can reference these base colours in colour tokens (e.g. 'background'), and use those
 * to build custom themes.
 *
 * Don't use these colours directly in components.
 */
object BaseColors {
    /**
     * Use to highlight colour tokens that have no value because they are already defined as roles
     * within the Material 3 colour system.
     */
    val Undefined = Color.Magenta

    val Black1 = Color(0xFF0B0C0C)
    val Black1Alpha10 = Black1.copy(alpha = 0.1f)
    val Black2 = Color(0xFF000000)
    val Black2Alpha12 = Black2.copy(alpha = 0.12f)
    val Black2Alpha15 = Black2.copy(alpha = 0.15f)
    val Black2Alpha20 = Black2.copy(alpha = 0.2f)
    val Black2Alpha30 = Black2.copy(alpha = 0.3f)
    val Black2Alpha5 = Black2.copy(alpha = 0.05f)
    val Black2Alpha50 = Black2.copy(alpha = 0.5f)
    val Blue1 = Color(0xFF0F385C)
    val Blue2 = Color(0xFF1D70B8)
    val Blue3 = Color(0xFFEFFFFF)
    val Charcoal1 = Color(0xFF262626)
    val Charcoal2 = Color(0xFF3C3C3C)
    val Gold1 = Color(0xFFB89746)
    val Gold1Alpha25 = Gold1.copy(alpha = 0.25f)
    val Gold2 = Color(0xFFDDC78E)
    val Gold3 = Color(0xFFEBE6CF)
    val Green1 = Color(0xFF00703C)
    val Green10 = Color(0xFF66F39E)
    val Green1Alpha10 = Green1.copy(alpha = 0.1f)
    val Green2 = Color(0xFF008547)
    val Green3 = Color(0xFF03CD6E)
    val Green3Alpha10 = Green3.copy(alpha = 0.1f)
    val Green4 = Color(0xFFCCE2D8)
    val Green5 = Color(0xFF002D18)
    val Green6 = Color(0xFF02A458)
    val Green7 = Color(0xFF007840)
    val Green8 = Color(0xFF00542D)
    val Green9 = Color(0xFFCFE4DC)
    val Grey1 = Color(0xFF505A5F)
    val Grey2 = Color(0xFF6F777B)
    val Grey3 = Color(0xFFB1B4B6)
    val Grey4 = Color(0xFFF3F2F1)
    val Grey5 = Color(0xFFF2F2F7)
    val Grey6 = Color(0xFF939393)
    val Grey7 = Color(0xFFE7E6E5)
    val Grey8 = Color(0xFFCECECE)
    val Grey9 = Color(0xFF666666)
    val Pink1 = Color(0xFFF7DEE5)
    val Pink2 = Color(0xFFFFF4FD)
    val Pink3 = Color(0xFFFFD8F3)
    val Pink4 = Color(0xFFFBE9F7)
    val Red1 = Color(0xFFD4351C)
    val Red1Alpha10 = Red1.copy(alpha = 0.1f)
    val Red2 = Color(0xFFFF6961)
    val Red2Alpha10 = Red2.copy(alpha = 0.1f)
    val Red3 = Color(0xFF55150B)
    val Red4 = Color(0xFF9F2815)
    val Red5 = Color(0xFFCC544E)
    val Red6 = Color(0xFFF4D7D7)
    val Teal1 = Color(0xFF0D697C)
    val White = Color(0xFFFFFFFF)
    val WhiteAlpha10 = White.copy(alpha = 0.1f)
    val WhiteAlpha50 = White.copy(alpha = 0.5f)
    val Yellow1 = Color(0xFFFFDD00)
    val Yellow2 = Color(0xFF665800)
    val Yellow3 = Color(0xFFFBF5B5)
    val Yellow4 = Color(0xFFBFA600)
    val Yellow5 = Color(0xFFF7F4E5)

    // Department colours
    val MinistryOfDefence = Color(0xFF532A45)
    val HomeOffice = Color(0xFF732282)
    val HMRevenueAndCustoms = Color(0xFF008476)
    val DepartmentForTransport = Color(0xFF006853)
}
