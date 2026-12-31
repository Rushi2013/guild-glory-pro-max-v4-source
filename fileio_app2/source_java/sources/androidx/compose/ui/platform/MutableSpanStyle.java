package androidx.compose.ui.platform;
/* compiled from: AndroidClipboardManager.android.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B¥\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0002\u0010\u001cJ\u0006\u0010P\u001a\u00020QR\"\u0010\u0017\u001a\u00020\u0003X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0002\u001a\u00020\u0003X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b&\u0010\u001e\"\u0004\b'\u0010 R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u0010\u0004\u001a\u00020\u0005X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b0\u0010\u001e\"\u0004\b1\u0010 R\"\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010\u0010\u001a\u00020\u0005X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010!\u001a\u0004\b>\u0010\u001e\"\u0004\b?\u0010 R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010O\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006R"}, d2 = {"Landroidx/compose/ui/platform/MutableSpanStyle;", "", "color", "Landroidx/compose/ui/graphics/Color;", "fontSize", "Landroidx/compose/ui/unit/TextUnit;", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "fontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "fontSynthesis", "Landroidx/compose/ui/text/font/FontSynthesis;", "fontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "fontFeatureSettings", "", "letterSpacing", "baselineShift", "Landroidx/compose/ui/text/style/BaselineShift;", "textGeometricTransform", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "localeList", "Landroidx/compose/ui/text/intl/LocaleList;", "background", "textDecoration", "Landroidx/compose/ui/text/style/TextDecoration;", "shadow", "Landroidx/compose/ui/graphics/Shadow;", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getBackground-0d7_KjU", "()J", "setBackground-8_81llA", "(J)V", "J", "getBaselineShift-5SSeXJ0", "()Landroidx/compose/ui/text/style/BaselineShift;", "setBaselineShift-_isdbwI", "(Landroidx/compose/ui/text/style/BaselineShift;)V", "getColor-0d7_KjU", "setColor-8_81llA", "getFontFamily", "()Landroidx/compose/ui/text/font/FontFamily;", "setFontFamily", "(Landroidx/compose/ui/text/font/FontFamily;)V", "getFontFeatureSettings", "()Ljava/lang/String;", "setFontFeatureSettings", "(Ljava/lang/String;)V", "getFontSize-XSAIIZE", "setFontSize--R2X_6o", "getFontStyle-4Lr2A7w", "()Landroidx/compose/ui/text/font/FontStyle;", "setFontStyle-mLjRB2g", "(Landroidx/compose/ui/text/font/FontStyle;)V", "getFontSynthesis-ZQGJjVo", "()Landroidx/compose/ui/text/font/FontSynthesis;", "setFontSynthesis-tDdu0R4", "(Landroidx/compose/ui/text/font/FontSynthesis;)V", "getFontWeight", "()Landroidx/compose/ui/text/font/FontWeight;", "setFontWeight", "(Landroidx/compose/ui/text/font/FontWeight;)V", "getLetterSpacing-XSAIIZE", "setLetterSpacing--R2X_6o", "getLocaleList", "()Landroidx/compose/ui/text/intl/LocaleList;", "setLocaleList", "(Landroidx/compose/ui/text/intl/LocaleList;)V", "getShadow", "()Landroidx/compose/ui/graphics/Shadow;", "setShadow", "(Landroidx/compose/ui/graphics/Shadow;)V", "getTextDecoration", "()Landroidx/compose/ui/text/style/TextDecoration;", "setTextDecoration", "(Landroidx/compose/ui/text/style/TextDecoration;)V", "getTextGeometricTransform", "()Landroidx/compose/ui/text/style/TextGeometricTransform;", "setTextGeometricTransform", "(Landroidx/compose/ui/text/style/TextGeometricTransform;)V", "toSpanStyle", "Landroidx/compose/ui/text/SpanStyle;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class MutableSpanStyle {
    private long background;
    private androidx.compose.ui.text.style.BaselineShift baselineShift;
    private long color;
    private androidx.compose.ui.text.font.FontFamily fontFamily;
    private java.lang.String fontFeatureSettings;
    private long fontSize;
    private androidx.compose.ui.text.font.FontStyle fontStyle;
    private androidx.compose.ui.text.font.FontSynthesis fontSynthesis;
    private androidx.compose.ui.text.font.FontWeight fontWeight;
    private long letterSpacing;
    private androidx.compose.ui.text.intl.LocaleList localeList;
    private androidx.compose.ui.graphics.Shadow shadow;
    private androidx.compose.ui.text.style.TextDecoration textDecoration;
    private androidx.compose.ui.text.style.TextGeometricTransform textGeometricTransform;

    private MutableSpanStyle(long r4, long r6, androidx.compose.ui.text.font.FontWeight r8, androidx.compose.ui.text.font.FontStyle r9, androidx.compose.ui.text.font.FontSynthesis r10, androidx.compose.ui.text.font.FontFamily r11, java.lang.String r12, long r13, androidx.compose.ui.text.style.BaselineShift r15, androidx.compose.ui.text.style.TextGeometricTransform r16, androidx.compose.ui.text.intl.LocaleList r17, long r18, androidx.compose.ui.text.style.TextDecoration r20, androidx.compose.ui.graphics.Shadow r21) {
            r3 = this;
            r0 = r3
            r3.<init>()
            r1 = r4
            r0.color = r1
            r1 = r6
            r0.fontSize = r1
            r1 = r8
            r0.fontWeight = r1
            r1 = r9
            r0.fontStyle = r1
            r1 = r10
            r0.fontSynthesis = r1
            r1 = r11
            r0.fontFamily = r1
            r1 = r12
            r0.fontFeatureSettings = r1
            r1 = r13
            r0.letterSpacing = r1
            r1 = r15
            r0.baselineShift = r1
            r1 = r16
            r0.textGeometricTransform = r1
            r1 = r17
            r0.localeList = r1
            r1 = r18
            r0.background = r1
            r1 = r20
            r0.textDecoration = r1
            r1 = r21
            r0.shadow = r1
            return
    }

    public /* synthetic */ MutableSpanStyle(long r20, long r22, androidx.compose.ui.text.font.FontWeight r24, androidx.compose.ui.text.font.FontStyle r25, androidx.compose.ui.text.font.FontSynthesis r26, androidx.compose.ui.text.font.FontFamily r27, java.lang.String r28, long r29, androidx.compose.ui.text.style.BaselineShift r31, androidx.compose.ui.text.style.TextGeometricTransform r32, androidx.compose.ui.text.intl.LocaleList r33, long r34, androidx.compose.ui.text.style.TextDecoration r36, androidx.compose.ui.graphics.Shadow r37, int r38, kotlin.jvm.internal.DefaultConstructorMarker r39) {
            r19 = this;
            r0 = r38
            r1 = r0 & 1
            if (r1 == 0) goto Ld
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            goto Lf
        Ld:
            r1 = r20
        Lf:
            r3 = r0 & 2
            if (r3 == 0) goto L1a
            androidx.compose.ui.unit.TextUnit$Companion r3 = androidx.compose.ui.unit.TextUnit.Companion
            long r3 = r3.m6503getUnspecifiedXSAIIZE()
            goto L1c
        L1a:
            r3 = r22
        L1c:
            r5 = r0 & 4
            if (r5 == 0) goto L22
            r5 = 0
            goto L24
        L22:
            r5 = r24
        L24:
            r7 = r0 & 8
            if (r7 == 0) goto L2a
            r7 = 0
            goto L2c
        L2a:
            r7 = r25
        L2c:
            r8 = r0 & 16
            if (r8 == 0) goto L32
            r8 = 0
            goto L34
        L32:
            r8 = r26
        L34:
            r9 = r0 & 32
            if (r9 == 0) goto L3a
            r9 = 0
            goto L3c
        L3a:
            r9 = r27
        L3c:
            r10 = r0 & 64
            if (r10 == 0) goto L42
            r10 = 0
            goto L44
        L42:
            r10 = r28
        L44:
            r11 = r0 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L4f
            androidx.compose.ui.unit.TextUnit$Companion r11 = androidx.compose.ui.unit.TextUnit.Companion
            long r11 = r11.m6503getUnspecifiedXSAIIZE()
            goto L51
        L4f:
            r11 = r29
        L51:
            r13 = r0 & 256(0x100, float:3.59E-43)
            if (r13 == 0) goto L57
            r13 = 0
            goto L59
        L57:
            r13 = r31
        L59:
            r14 = r0 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L5f
            r14 = 0
            goto L61
        L5f:
            r14 = r32
        L61:
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L67
            r15 = 0
            goto L69
        L67:
            r15 = r33
        L69:
            r6 = r0 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L74
            androidx.compose.ui.graphics.Color$Companion r6 = androidx.compose.ui.graphics.Color.Companion
            long r16 = r6.m3876getUnspecified0d7_KjU()
            goto L76
        L74:
            r16 = r34
        L76:
            r6 = r0 & 4096(0x1000, float:5.74E-42)
            if (r6 == 0) goto L7c
            r6 = 0
            goto L7e
        L7c:
            r6 = r36
        L7e:
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L84
            r0 = 0
            goto L86
        L84:
            r0 = r37
        L86:
            r18 = 0
            r39 = r18
            r20 = r19
            r21 = r1
            r23 = r3
            r25 = r5
            r26 = r7
            r27 = r8
            r28 = r9
            r29 = r10
            r30 = r11
            r32 = r13
            r33 = r14
            r34 = r15
            r35 = r16
            r37 = r6
            r38 = r0
            r20.<init>(r21, r23, r25, r26, r27, r28, r29, r30, r32, r33, r34, r35, r37, r38, r39)
            return
    }

    public /* synthetic */ MutableSpanStyle(long r1, long r3, androidx.compose.ui.text.font.FontWeight r5, androidx.compose.ui.text.font.FontStyle r6, androidx.compose.ui.text.font.FontSynthesis r7, androidx.compose.ui.text.font.FontFamily r8, java.lang.String r9, long r10, androidx.compose.ui.text.style.BaselineShift r12, androidx.compose.ui.text.style.TextGeometricTransform r13, androidx.compose.ui.text.intl.LocaleList r14, long r15, androidx.compose.ui.text.style.TextDecoration r17, androidx.compose.ui.graphics.Shadow r18, kotlin.jvm.internal.DefaultConstructorMarker r19) {
            r0 = this;
            r0.<init>(r1, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r17, r18)
            return
    }

    /* renamed from: getBackground-0d7_KjU  reason: not valid java name */
    public final long m5544getBackground0d7_KjU() {
            r2 = this;
            long r0 = r2.background
            return r0
    }

    /* renamed from: getBaselineShift-5SSeXJ0  reason: not valid java name */
    public final androidx.compose.ui.text.style.BaselineShift m5545getBaselineShift5SSeXJ0() {
            r1 = this;
            androidx.compose.ui.text.style.BaselineShift r0 = r1.baselineShift
            return r0
    }

    /* renamed from: getColor-0d7_KjU  reason: not valid java name */
    public final long m5546getColor0d7_KjU() {
            r2 = this;
            long r0 = r2.color
            return r0
    }

    public final androidx.compose.ui.text.font.FontFamily getFontFamily() {
            r1 = this;
            androidx.compose.ui.text.font.FontFamily r0 = r1.fontFamily
            return r0
    }

    public final java.lang.String getFontFeatureSettings() {
            r1 = this;
            java.lang.String r0 = r1.fontFeatureSettings
            return r0
    }

    /* renamed from: getFontSize-XSAIIZE  reason: not valid java name */
    public final long m5547getFontSizeXSAIIZE() {
            r2 = this;
            long r0 = r2.fontSize
            return r0
    }

    /* renamed from: getFontStyle-4Lr2A7w  reason: not valid java name */
    public final androidx.compose.ui.text.font.FontStyle m5548getFontStyle4Lr2A7w() {
            r1 = this;
            androidx.compose.ui.text.font.FontStyle r0 = r1.fontStyle
            return r0
    }

    /* renamed from: getFontSynthesis-ZQGJjVo  reason: not valid java name */
    public final androidx.compose.ui.text.font.FontSynthesis m5549getFontSynthesisZQGJjVo() {
            r1 = this;
            androidx.compose.ui.text.font.FontSynthesis r0 = r1.fontSynthesis
            return r0
    }

    public final androidx.compose.ui.text.font.FontWeight getFontWeight() {
            r1 = this;
            androidx.compose.ui.text.font.FontWeight r0 = r1.fontWeight
            return r0
    }

    /* renamed from: getLetterSpacing-XSAIIZE  reason: not valid java name */
    public final long m5550getLetterSpacingXSAIIZE() {
            r2 = this;
            long r0 = r2.letterSpacing
            return r0
    }

    public final androidx.compose.ui.text.intl.LocaleList getLocaleList() {
            r1 = this;
            androidx.compose.ui.text.intl.LocaleList r0 = r1.localeList
            return r0
    }

    public final androidx.compose.ui.graphics.Shadow getShadow() {
            r1 = this;
            androidx.compose.ui.graphics.Shadow r0 = r1.shadow
            return r0
    }

    public final androidx.compose.ui.text.style.TextDecoration getTextDecoration() {
            r1 = this;
            androidx.compose.ui.text.style.TextDecoration r0 = r1.textDecoration
            return r0
    }

    public final androidx.compose.ui.text.style.TextGeometricTransform getTextGeometricTransform() {
            r1 = this;
            androidx.compose.ui.text.style.TextGeometricTransform r0 = r1.textGeometricTransform
            return r0
    }

    /* renamed from: setBackground-8_81llA  reason: not valid java name */
    public final void m5551setBackground8_81llA(long r1) {
            r0 = this;
            r0.background = r1
            return
    }

    /* renamed from: setBaselineShift-_isdbwI  reason: not valid java name */
    public final void m5552setBaselineShift_isdbwI(androidx.compose.ui.text.style.BaselineShift r1) {
            r0 = this;
            r0.baselineShift = r1
            return
    }

    /* renamed from: setColor-8_81llA  reason: not valid java name */
    public final void m5553setColor8_81llA(long r1) {
            r0 = this;
            r0.color = r1
            return
    }

    public final void setFontFamily(androidx.compose.ui.text.font.FontFamily r1) {
            r0 = this;
            r0.fontFamily = r1
            return
    }

    public final void setFontFeatureSettings(java.lang.String r1) {
            r0 = this;
            r0.fontFeatureSettings = r1
            return
    }

    /* renamed from: setFontSize--R2X_6o  reason: not valid java name */
    public final void m5554setFontSizeR2X_6o(long r1) {
            r0 = this;
            r0.fontSize = r1
            return
    }

    /* renamed from: setFontStyle-mLjRB2g  reason: not valid java name */
    public final void m5555setFontStylemLjRB2g(androidx.compose.ui.text.font.FontStyle r1) {
            r0 = this;
            r0.fontStyle = r1
            return
    }

    /* renamed from: setFontSynthesis-tDdu0R4  reason: not valid java name */
    public final void m5556setFontSynthesistDdu0R4(androidx.compose.ui.text.font.FontSynthesis r1) {
            r0 = this;
            r0.fontSynthesis = r1
            return
    }

    public final void setFontWeight(androidx.compose.ui.text.font.FontWeight r1) {
            r0 = this;
            r0.fontWeight = r1
            return
    }

    /* renamed from: setLetterSpacing--R2X_6o  reason: not valid java name */
    public final void m5557setLetterSpacingR2X_6o(long r1) {
            r0 = this;
            r0.letterSpacing = r1
            return
    }

    public final void setLocaleList(androidx.compose.ui.text.intl.LocaleList r1) {
            r0 = this;
            r0.localeList = r1
            return
    }

    public final void setShadow(androidx.compose.ui.graphics.Shadow r1) {
            r0 = this;
            r0.shadow = r1
            return
    }

    public final void setTextDecoration(androidx.compose.ui.text.style.TextDecoration r1) {
            r0 = this;
            r0.textDecoration = r1
            return
    }

    public final void setTextGeometricTransform(androidx.compose.ui.text.style.TextGeometricTransform r1) {
            r0 = this;
            r0.textGeometricTransform = r1
            return
    }

    public final androidx.compose.ui.text.SpanStyle toSpanStyle() {
            r28 = this;
            r0 = r28
            androidx.compose.ui.text.SpanStyle r24 = new androidx.compose.ui.text.SpanStyle
            r1 = r24
            long r2 = r0.color
            long r4 = r0.fontSize
            androidx.compose.ui.text.font.FontWeight r6 = r0.fontWeight
            androidx.compose.ui.text.font.FontStyle r7 = r0.fontStyle
            androidx.compose.ui.text.font.FontSynthesis r8 = r0.fontSynthesis
            androidx.compose.ui.text.font.FontFamily r9 = r0.fontFamily
            java.lang.String r10 = r0.fontFeatureSettings
            long r11 = r0.letterSpacing
            androidx.compose.ui.text.style.BaselineShift r13 = r0.baselineShift
            androidx.compose.ui.text.style.TextGeometricTransform r14 = r0.textGeometricTransform
            androidx.compose.ui.text.intl.LocaleList r15 = r0.localeList
            r25 = r1
            r26 = r2
            long r1 = r0.background
            r16 = r1
            androidx.compose.ui.text.style.TextDecoration r1 = r0.textDecoration
            r18 = r1
            androidx.compose.ui.graphics.Shadow r1 = r0.shadow
            r19 = r1
            r22 = 49152(0xc000, float:6.8877E-41)
            r23 = 0
            r20 = 0
            r21 = 0
            r1 = r25
            r2 = r26
            r1.<init>(r2, r4, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r18, r19, r20, r21, r22, r23)
            return r24
    }
}
