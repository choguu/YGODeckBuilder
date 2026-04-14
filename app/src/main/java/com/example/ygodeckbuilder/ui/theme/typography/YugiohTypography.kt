package com.example.ygodeckbuilder.ui.theme.typography

import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp

class YugiohTypography internal constructor(
    // Regular styles
    val r8: TextStyle,
    val r9: TextStyle,
    val r12: TextStyle,
    val r14: TextStyle,
    val r15: TextStyle,
    val r16: TextStyle,
    val r16HighLH: TextStyle,
    val r18: TextStyle,
    val r24: TextStyle,
    // Medium styles
    val m10: TextStyle,
    val m11: TextStyle,
    val m11LowLH: TextStyle,
    val m12: TextStyle,
    val m13: TextStyle,
    val m14: TextStyle,
    val m15: TextStyle,
    val m16: TextStyle,
    val m18: TextStyle,
    val m20: TextStyle,
    val m32: TextStyle,
    // SemiBold styles
    val sb9: TextStyle,
    val sb11: TextStyle,
    val sb12: TextStyle,
    val sb13: TextStyle,
    val sb14: TextStyle,
    val sb15: TextStyle,
    val sb16: TextStyle,
    val sb16HighLH: TextStyle,
    val sb18: TextStyle,
    val sb20: TextStyle,
    val sb25: TextStyle,
    val sb27: TextStyle,
    val sb30: TextStyle,
    val sb32: TextStyle,
    val sb37: TextStyle,
    val sb42: TextStyle,
    // Bold styles
    val b7: TextStyle,
    val b8: TextStyle,
    val b9: TextStyle,
    val b10: TextStyle,
    val b11: TextStyle,
    val b12: TextStyle,
    val b14: TextStyle,
    val b16: TextStyle,
    val b20: TextStyle,
    val b23: TextStyle,
    val b25: TextStyle,
    val b28: TextStyle,
    val b37: TextStyle,
    val b101: TextStyle,
) {
    constructor(
        defaultFontFamily: FontFamily = FontFamily.Default,
        // Regular styles
        r8: TextStyle = regularTextStyle(
            fontSize = 8.sp,
        ),
        r9: TextStyle = regularTextStyle(
            fontSize = 9.sp,
        ),
        r12: TextStyle = regularTextStyle(
            fontSize = 12.sp,
        ),
        r14: TextStyle = regularTextStyle(
            fontSize = 14.sp,
            lineHeight = 17.75.sp,
        ),
        r15: TextStyle = regularTextStyle(
            fontSize = 15.sp,
            lineHeight = 17.75.sp,
        ),
        r16: TextStyle = regularTextStyle(
            fontSize = 16.sp,
            letterSpacing = (-0.01).em,
        ),
        r16HighLH: TextStyle = regularTextStyle(
            fontSize = 16.sp,
            lineHeight = 24.sp,
            letterSpacing = (-0.01).em,
        ),
        r18: TextStyle = regularTextStyle(
            fontSize = 18.sp,
            lineHeight = 23.sp,
        ),
        r24: TextStyle = regularTextStyle(
            fontSize = 24.sp,
            letterSpacing = (-0.03).em,
        ),
        // Medium styles
        m10: TextStyle = mediumTextStyle(
            fontSize = 10.sp,
        ),
        m11: TextStyle = mediumTextStyle(
            fontSize = 11.sp,
        ),
        m11LowLH: TextStyle = mediumTextStyle(
            fontSize = 11.sp,
            lineHeight = 13.sp,
        ),
        m12: TextStyle = mediumTextStyle(
            fontSize = 12.sp,
        ),
        m13: TextStyle = mediumTextStyle(
            fontSize = 13.sp,
            lineHeight = 17.sp,
        ),
        m14: TextStyle = mediumTextStyle(
            fontSize = 14.sp,
            lineHeight = 17.75.sp,
        ),
        m15: TextStyle = mediumTextStyle(
            fontSize = 15.sp,
            lineHeight = 20.sp,
        ),
        m16: TextStyle = mediumTextStyle(
            fontSize = 16.sp,
            lineHeight = 21.sp,
            letterSpacing = (-0.01).em,
        ),
        m18: TextStyle = mediumTextStyle(
            fontSize = 18.sp,
            lineHeight = 23.sp,
            letterSpacing = (-0.01).em,
        ),
        m20: TextStyle = mediumTextStyle(
            fontSize = 20.sp,
        ),
        m32: TextStyle = mediumTextStyle(
            fontSize = 32.sp,
            lineHeight = 41.sp,
        ),
        // SemiBold styles
        sb9: TextStyle = semiBoldTextStyle(
            fontSize = 9.sp,
            lineHeight = 11.41.sp,
        ),
        sb11: TextStyle = semiBoldTextStyle(
            fontSize = 11.sp,
        ),
        sb12: TextStyle = semiBoldTextStyle(
            fontSize = 12.sp,
        ),
        sb13: TextStyle = semiBoldTextStyle(
            fontSize = 13.sp,
            lineHeight = 17.sp,
        ),
        sb14: TextStyle = semiBoldTextStyle(
            fontSize = 14.sp,
        ),
        sb15: TextStyle = semiBoldTextStyle(
            fontSize = 15.sp,
        ),
        sb16: TextStyle = semiBoldTextStyle(
            fontSize = 16.sp,
        ),
        sb16HighLH: TextStyle = semiBoldTextStyle(
            fontSize = 16.sp,
            lineHeight = 25.sp,
        ),
        sb18: TextStyle = semiBoldTextStyle(
            fontSize = 18.sp,
        ),
        sb20: TextStyle = semiBoldTextStyle(
            fontSize = 20.sp,
            lineHeight = 25.36.sp,
            letterSpacing = (-0.01).em,
        ),
        sb25: TextStyle = semiBoldTextStyle(
            fontSize = 25.sp,
        ),
        sb27: TextStyle = semiBoldTextStyle(
            fontSize = 27.sp,
        ),
        sb30: TextStyle = semiBoldTextStyle(
            fontSize = 30.sp,
        ),
        sb32: TextStyle = semiBoldTextStyle(
            fontSize = 32.sp,
        ),
        sb37: TextStyle = semiBoldTextStyle(
            fontSize = 37.sp,
            lineHeight = 47.sp,
        ),
        sb42: TextStyle = semiBoldTextStyle(
            fontSize = 42.sp,
            lineHeight = 50.sp,
        ),
        // Bold styles
        b7: TextStyle = boldTextStyle(
            fontSize = 7.sp,
            letterSpacing = (0.02).em,
        ),
        b8: TextStyle = boldTextStyle(
            fontSize = 8.sp,
            letterSpacing = (0.02).em,
        ),
        b9: TextStyle = boldTextStyle(
            fontSize = 9.sp,
            letterSpacing = (0.02).em,
        ),
        b10: TextStyle = boldTextStyle(
            fontSize = 10.sp,
            letterSpacing = (-0.03).em,
        ),
        b11: TextStyle = boldTextStyle(
            fontSize = 11.sp,
        ),
        b12: TextStyle = boldTextStyle(
            fontSize = 12.sp,
            letterSpacing = (0.03).em,
        ),
        b14: TextStyle = boldTextStyle(
            fontSize = 14.sp,
        ),
        b16: TextStyle = boldTextStyle(
            fontSize = 16.sp,
        ),
        b20: TextStyle = boldTextStyle(
            fontSize = 20.sp,
        ),
        b23: TextStyle = boldTextStyle(
            fontSize = 23.sp,
        ),
        b25: TextStyle = boldTextStyle(
            fontSize = 25.sp,
        ),
        b28: TextStyle = boldTextStyle(
            fontSize = 28.sp,
            lineHeight = 35.5.sp,
        ),
        b37: TextStyle = boldTextStyle(
            fontSize = 37.sp,
            lineHeight = 47.sp,
        ),
        b101: TextStyle = semiBoldTextStyle(
            fontSize = 101.sp,
            lineHeight = 86.sp,
        ),
    ) : this(
        r8 = r8.withDefaultFontFamily(defaultFontFamily),
        r9 = r9.withDefaultFontFamily(defaultFontFamily),
        r12 = r12.withDefaultFontFamily(defaultFontFamily),
        r14 = r14.withDefaultFontFamily(defaultFontFamily),
        r15 = r15.withDefaultFontFamily(defaultFontFamily),
        r16 = r16.withDefaultFontFamily(defaultFontFamily),
        r16HighLH = r16HighLH.withDefaultFontFamily(defaultFontFamily),
        r18 = r18.withDefaultFontFamily(defaultFontFamily),
        r24 = r24.withDefaultFontFamily(defaultFontFamily),
        m10 = m10.withDefaultFontFamily(defaultFontFamily),
        m11 = m11.withDefaultFontFamily(defaultFontFamily),
        m11LowLH = m11LowLH.withDefaultFontFamily(defaultFontFamily),
        m12 = m12.withDefaultFontFamily(defaultFontFamily),
        m13 = m13.withDefaultFontFamily(defaultFontFamily),
        m14 = m14.withDefaultFontFamily(defaultFontFamily),
        m15 = m15.withDefaultFontFamily(defaultFontFamily),
        m16 = m16.withDefaultFontFamily(defaultFontFamily),
        m18 = m18.withDefaultFontFamily(defaultFontFamily),
        m20 = m20.withDefaultFontFamily(defaultFontFamily),
        m32 = m32.withDefaultFontFamily(defaultFontFamily),
        sb9 = sb9.withDefaultFontFamily(defaultFontFamily),
        sb11 = sb11.withDefaultFontFamily(defaultFontFamily),
        sb12 = sb12.withDefaultFontFamily(defaultFontFamily),
        sb13 = sb13.withDefaultFontFamily(defaultFontFamily),
        sb14 = sb14.withDefaultFontFamily(defaultFontFamily),
        sb15 = sb15.withDefaultFontFamily(defaultFontFamily),
        sb16 = sb16.withDefaultFontFamily(defaultFontFamily),
        sb16HighLH = sb16HighLH.withDefaultFontFamily(defaultFontFamily),
        sb18 = sb18.withDefaultFontFamily(defaultFontFamily),
        sb20 = sb20.withDefaultFontFamily(defaultFontFamily),
        sb25 = sb25.withDefaultFontFamily(defaultFontFamily),
        sb27 = sb27.withDefaultFontFamily(defaultFontFamily),
        sb30 = sb30.withDefaultFontFamily(defaultFontFamily),
        sb32 = sb32.withDefaultFontFamily(defaultFontFamily),
        sb37 = sb37.withDefaultFontFamily(defaultFontFamily),
        sb42 = sb42.withDefaultFontFamily(defaultFontFamily),
        b7 = b7.withDefaultFontFamily(defaultFontFamily),
        b8 = b8.withDefaultFontFamily(defaultFontFamily),
        b9 = b9.withDefaultFontFamily(defaultFontFamily),
        b10 = b10.withDefaultFontFamily(defaultFontFamily),
        b11 = b11.withDefaultFontFamily(defaultFontFamily),
        b12 = b12.withDefaultFontFamily(defaultFontFamily),
        b14 = b14.withDefaultFontFamily(defaultFontFamily),
        b16 = b16.withDefaultFontFamily(defaultFontFamily),
        b20 = b20.withDefaultFontFamily(defaultFontFamily),
        b23 = b23.withDefaultFontFamily(defaultFontFamily),
        b25 = b25.withDefaultFontFamily(defaultFontFamily),
        b28 = b28.withDefaultFontFamily(defaultFontFamily),
        b37 = b37.withDefaultFontFamily(defaultFontFamily),
        b101 = b101.withDefaultFontFamily(defaultFontFamily),
    )

    fun copy(
        r14: TextStyle = this.r14,
        r15: TextStyle = this.r15,
        r16: TextStyle = this.r16,
        r16HighLH: TextStyle = this.r16HighLH,
        r18: TextStyle = this.r18,
        r24: TextStyle = this.r24,
        m11: TextStyle = this.m11,
        m11LowLH: TextStyle = this.m11LowLH,
        m12: TextStyle = this.m12,
        m13: TextStyle = this.m13,
        m14: TextStyle = this.m14,
        m15: TextStyle = this.m15,
        m16: TextStyle = this.m16,
        m20: TextStyle = this.m20,
        m32: TextStyle = this.m32,
        sb9: TextStyle = this.sb9,
        sb11: TextStyle = this.sb11,
        sb12: TextStyle = this.sb12,
        sb13: TextStyle = this.sb13,
        sb14: TextStyle = this.sb14,
        sb15: TextStyle = this.sb15,
        sb16: TextStyle = this.sb16,
        sb16HighLH: TextStyle = this.sb16HighLH,
        sb18: TextStyle = this.sb18,
        sb20: TextStyle = this.sb20,
        sb25: TextStyle = this.sb25,
        sb30: TextStyle = this.sb30,
        sb32: TextStyle = this.sb32,
        sb37: TextStyle = this.sb37,
        sb42: TextStyle = this.sb42,
        b9: TextStyle = this.b9,
        b10: TextStyle = this.b10,
        b11: TextStyle = this.b11,
        b12: TextStyle = this.b12,
        b14: TextStyle = this.b14,
        b16: TextStyle = this.b16,
        b20: TextStyle = this.b20,
        b25: TextStyle = this.b25,
        b28: TextStyle = this.b28,
        b37: TextStyle = this.b37,
        b101: TextStyle = this.b101,
    ): YugiohTypography = YugiohTypography(
        r14 = r14,
        r15 = r15,
        r16 = r16,
        r16HighLH = r16HighLH,
        r18 = r18,
        r24 = r24,
        m11 = m11,
        m11LowLH = m11LowLH,
        m12 = m12,
        m13 = m13,
        m14 = m14,
        m15 = m15,
        m16 = m16,
        m20 = m20,
        m32 = m32,
        sb9 = sb9,
        sb11 = sb11,
        sb12 = sb12,
        sb13 = sb13,
        sb14 = sb14,
        sb15 = sb15,
        sb16 = sb16,
        sb16HighLH = sb16HighLH,
        sb18 = sb18,
        sb20 = sb20,
        sb25 = sb25,
        sb30 = sb30,
        sb32 = sb32,
        sb37 = sb37,
        sb42 = sb42,
        b9 = b9,
        b10 = b10,
        b12 = b12,
        b11 = b11,
        b14 = b14,
        b16 = b16,
        b20 = b20,
        b25 = b25,
        b28 = b28,
        b37 = b37,
        b101 = b101,
    )

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is YugiohTypography) return false

        if (r14 != other.r14) return false
        if (r15 != other.r15) return false
        if (r16 != other.r16) return false
        if (r16HighLH != other.r16HighLH) return false
        if (r18 != other.r18) return false
        if (r24 != other.r24) return false
        if (m11 != other.m11) return false
        if (m11LowLH != other.m11LowLH) return false
        if (m12 != other.m12) return false
        if (m13 != other.m13) return false
        if (m14 != other.m14) return false
        if (m15 != other.m15) return false
        if (m16 != other.m16) return false
        if (m20 != other.m20) return false
        if (m32 != other.m32) return false
        if (sb9 != other.sb9) return false
        if (sb11 != other.sb11) return false
        if (sb12 != other.sb12) return false
        if (sb13 != other.sb13) return false
        if (sb14 != other.sb14) return false
        if (sb15 != other.sb15) return false
        if (sb16 != other.sb16) return false
        if (sb16HighLH != other.sb16HighLH) return false
        if (sb18 != other.sb18) return false
        if (sb20 != other.sb20) return false
        if (sb25 != other.sb25) return false
        if (sb30 != other.sb30) return false
        if (sb32 != other.sb32) return false
        if (sb37 != other.sb37) return false
        if (sb42 != other.sb42) return false
        if (b9 != other.b9) return false
        if (b10 != other.b10) return false
        if (b12 != other.b12) return false
        if (b14 != other.b14) return false
        if (b16 != other.b16) return false
        if (b20 != other.b20) return false
        if (b25 != other.b25) return false
        if (b28 != other.b28) return false
        if (b37 != other.b37) return false
        if (b101 != other.b101) return false
        return true
    }

    override fun hashCode(): Int {
        var result = r14.hashCode()
        result = 31 * result + r15.hashCode()
        result = 31 * result + r16.hashCode()
        result = 31 * result + r16HighLH.hashCode()
        result = 31 * result + r18.hashCode()
        result = 31 * result + r24.hashCode()
        result = 31 * result + m11.hashCode()
        result = 31 * result + m11LowLH.hashCode()
        result = 31 * result + m12.hashCode()
        result = 31 * result + m13.hashCode()
        result = 31 * result + m14.hashCode()
        result = 31 * result + m15.hashCode()
        result = 31 * result + m16.hashCode()
        result = 31 * result + m20.hashCode()
        result = 31 * result + m32.hashCode()
        result = 31 * result + sb9.hashCode()
        result = 31 * result + sb11.hashCode()
        result = 31 * result + sb12.hashCode()
        result = 31 * result + sb13.hashCode()
        result = 31 * result + sb14.hashCode()
        result = 31 * result + sb15.hashCode()
        result = 31 * result + sb16.hashCode()
        result = 31 * result + sb16HighLH.hashCode()
        result = 31 * result + sb18.hashCode()
        result = 31 * result + sb20.hashCode()
        result = 31 * result + sb25.hashCode()
        result = 31 * result + sb30.hashCode()
        result = 31 * result + sb32.hashCode()
        result = 31 * result + sb37.hashCode()
        result = 31 * result + sb42.hashCode()
        result = 31 * result + b9.hashCode()
        result = 31 * result + b10.hashCode()
        result = 31 * result + b12.hashCode()
        result = 31 * result + b14.hashCode()
        result = 31 * result + b16.hashCode()
        result = 31 * result + b20.hashCode()
        result = 31 * result + b25.hashCode()
        result = 31 * result + b28.hashCode()
        result = 31 * result + b37.hashCode()
        result = 31 * result + b101.hashCode()
        return result
    }
}

private fun regularTextStyle(
    fontSize: TextUnit,
    lineHeight: TextUnit = TextUnit.Unspecified,
    letterSpacing: TextUnit = 0.sp,
    fontStyle: FontStyle = FontStyle.Normal,
): TextStyle = TextStyle(
    platformStyle = PlatformTextStyle(
        includeFontPadding = true
    ),
    fontWeight = FontWeight.Normal,
    fontStyle = fontStyle,
    fontSize = fontSize,
    lineHeight = lineHeight,
    letterSpacing = letterSpacing,
)

private fun mediumTextStyle(
    fontSize: TextUnit,
    lineHeight: TextUnit = TextUnit.Unspecified,
    letterSpacing: TextUnit = 0.sp,
    fontStyle: FontStyle = FontStyle.Normal,
): TextStyle = TextStyle(
    platformStyle = PlatformTextStyle(
        includeFontPadding = true
    ),
    fontWeight = FontWeight.Medium,
    fontStyle = fontStyle,
    fontSize = fontSize,
    lineHeight = lineHeight,
    letterSpacing = letterSpacing,
)

private fun semiBoldTextStyle(
    fontSize: TextUnit,
    lineHeight: TextUnit = TextUnit.Unspecified,
    letterSpacing: TextUnit = 0.sp,
    fontStyle: FontStyle = FontStyle.Normal,
): TextStyle = TextStyle(
    platformStyle = PlatformTextStyle(
        includeFontPadding = true
    ),
    fontWeight = FontWeight.SemiBold,
    fontStyle = fontStyle,
    fontSize = fontSize,
    lineHeight = lineHeight,
    letterSpacing = letterSpacing,
)

private fun boldTextStyle(
    fontSize: TextUnit,
    lineHeight: TextUnit = TextUnit.Unspecified,
    letterSpacing: TextUnit = 0.sp,
    fontStyle: FontStyle = FontStyle.Normal,
): TextStyle = TextStyle(
    platformStyle = PlatformTextStyle(
        includeFontPadding = true
    ),
    fontWeight = FontWeight.Bold,
    fontStyle = fontStyle,
    fontSize = fontSize,
    lineHeight = lineHeight,
    letterSpacing = letterSpacing,
)

private fun TextStyle.withDefaultFontFamily(default: FontFamily): TextStyle {
    return if (fontFamily != null) this else copy(fontFamily = default)
}
