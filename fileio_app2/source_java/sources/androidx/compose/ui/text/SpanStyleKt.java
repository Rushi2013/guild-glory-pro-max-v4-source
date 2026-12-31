package androidx.compose.ui.text;
/* compiled from: SpanStyle.kt */
@kotlin.Metadata(d1 = {"\u0000\u0082\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e\u001a+\u0010\u000f\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u00102\u0006\u0010\u0011\u001a\u0002H\u00102\u0006\u0010\u0012\u001a\u0002H\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\u0010\u0013\u001a&\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u000b\u001a\u0004\u0018\u00010\u00152\b\u0010\f\u001a\u0004\u0018\u00010\u00152\u0006\u0010\r\u001a\u00020\u000eH\u0002\u001a*\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u000eH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0010\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\nH\u0000\u001aÀ\u0001\u0010\u001c\u001a\u00020\n*\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010,\u001a\u00020\u00072\b\u0010-\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u0001022\u0006\u00103\u001a\u00020\u00012\b\u00104\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u00010\u00152\b\u00109\u001a\u0004\u0018\u00010:H\u0000ø\u0001\u0000¢\u0006\u0004\b;\u0010<\u001a\u0018\u0010=\u001a\u0004\u0018\u00010\u0015*\u00020\n2\b\u0010>\u001a\u0004\u0018\u00010\u0015H\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006?"}, d2 = {"DefaultBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "J", "DefaultColor", "DefaultColorForegroundStyle", "Landroidx/compose/ui/text/style/TextForegroundStyle;", "DefaultFontSize", "Landroidx/compose/ui/unit/TextUnit;", "DefaultLetterSpacing", "lerp", "Landroidx/compose/ui/text/SpanStyle;", "start", "stop", "fraction", "", "lerpDiscrete", "T", "a", "b", "(Ljava/lang/Object;Ljava/lang/Object;F)Ljava/lang/Object;", "lerpPlatformStyle", "Landroidx/compose/ui/text/PlatformSpanStyle;", "lerpTextUnitInheritable", "t", "lerpTextUnitInheritable-C3pnCVY", "(JJF)J", "resolveSpanStyleDefaults", "style", "fastMerge", "color", "brush", "Landroidx/compose/ui/graphics/Brush;", "alpha", "fontSize", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "fontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "fontSynthesis", "Landroidx/compose/ui/text/font/FontSynthesis;", "fontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "fontFeatureSettings", "", "letterSpacing", "baselineShift", "Landroidx/compose/ui/text/style/BaselineShift;", "textGeometricTransform", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "localeList", "Landroidx/compose/ui/text/intl/LocaleList;", "background", "textDecoration", "Landroidx/compose/ui/text/style/TextDecoration;", "shadow", "Landroidx/compose/ui/graphics/Shadow;", "platformStyle", "drawStyle", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "fastMerge-dSHsh3o", "(Landroidx/compose/ui/text/SpanStyle;JLandroidx/compose/ui/graphics/Brush;FJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/PlatformSpanStyle;Landroidx/compose/ui/graphics/drawscope/DrawStyle;)Landroidx/compose/ui/text/SpanStyle;", "mergePlatformStyle", "other", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SpanStyleKt {
    private static final long DefaultBackgroundColor = 0;
    private static final long DefaultColor = 0;
    private static final androidx.compose.ui.text.style.TextForegroundStyle DefaultColorForegroundStyle = null;
    private static final long DefaultFontSize = 0;
    private static final long DefaultLetterSpacing = 0;

    static {
            r0 = 14
            long r0 = androidx.compose.ui.unit.TextUnitKt.getSp(r0)
            androidx.compose.ui.text.SpanStyleKt.DefaultFontSize = r0
            r0 = 0
            long r0 = androidx.compose.ui.unit.TextUnitKt.getSp(r0)
            androidx.compose.ui.text.SpanStyleKt.DefaultLetterSpacing = r0
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            long r0 = r0.m3875getTransparent0d7_KjU()
            androidx.compose.ui.text.SpanStyleKt.DefaultBackgroundColor = r0
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            long r0 = r0.m3866getBlack0d7_KjU()
            androidx.compose.ui.text.SpanStyleKt.DefaultColor = r0
            androidx.compose.ui.text.style.TextForegroundStyle$Companion r2 = androidx.compose.ui.text.style.TextForegroundStyle.Companion
            androidx.compose.ui.text.style.TextForegroundStyle r0 = r2.m6209from8_81llA(r0)
            androidx.compose.ui.text.SpanStyleKt.DefaultColorForegroundStyle = r0
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.style.TextForegroundStyle access$getDefaultColorForegroundStyle$p() {
            androidx.compose.ui.text.style.TextForegroundStyle r0 = androidx.compose.ui.text.SpanStyleKt.DefaultColorForegroundStyle
            return r0
    }

    /* renamed from: fastMerge-dSHsh3o  reason: not valid java name */
    public static final androidx.compose.ui.text.SpanStyle m5739fastMergedSHsh3o(androidx.compose.ui.text.SpanStyle r21, long r22, androidx.compose.ui.graphics.Brush r24, float r25, long r26, androidx.compose.ui.text.font.FontWeight r28, androidx.compose.ui.text.font.FontStyle r29, androidx.compose.ui.text.font.FontSynthesis r30, androidx.compose.ui.text.font.FontFamily r31, java.lang.String r32, long r33, androidx.compose.ui.text.style.BaselineShift r35, androidx.compose.ui.text.style.TextGeometricTransform r36, androidx.compose.ui.text.intl.LocaleList r37, long r38, androidx.compose.ui.text.style.TextDecoration r40, androidx.compose.ui.graphics.Shadow r41, androidx.compose.ui.text.PlatformSpanStyle r42, androidx.compose.ui.graphics.drawscope.DrawStyle r43) {
            r0 = r21
            r1 = r22
            r3 = r24
            r4 = r25
            r5 = r28
            r6 = r29
            r7 = r30
            r8 = r31
            r9 = r32
            r10 = r35
            r11 = r36
            r12 = r37
            r13 = r38
            r15 = r40
            r0 = r41
            boolean r16 = androidx.compose.ui.unit.TextUnitKt.m6510isUnspecifiedR2X_6o(r26)
            r17 = 16
            if (r16 != 0) goto L3f
            long r13 = r21.m5735getFontSizeXSAIIZE()
            r11 = r26
            boolean r13 = androidx.compose.ui.unit.TextUnit.m6489equalsimpl0(r11, r13)
            if (r13 == 0) goto L33
            goto L41
        L33:
            r0 = r21
            r13 = r36
        L37:
            r11 = r38
        L39:
            r14 = r42
        L3b:
            r15 = r43
            goto L13f
        L3f:
            r11 = r26
        L41:
            if (r3 != 0) goto L55
            int r13 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            if (r13 == 0) goto L55
            androidx.compose.ui.text.style.TextForegroundStyle r13 = r21.getTextForegroundStyle$ui_text_release()
            long r13 = r13.mo6086getColor0d7_KjU()
            boolean r13 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r1, r13)
            if (r13 == 0) goto L33
        L55:
            if (r6 == 0) goto L61
            androidx.compose.ui.text.font.FontStyle r13 = r21.m5736getFontStyle4Lr2A7w()
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r13)
            if (r13 == 0) goto L33
        L61:
            if (r5 == 0) goto L6d
            androidx.compose.ui.text.font.FontWeight r13 = r21.getFontWeight()
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r13)
            if (r13 == 0) goto L33
        L6d:
            if (r8 == 0) goto L75
            androidx.compose.ui.text.font.FontFamily r13 = r21.getFontFamily()
            if (r8 != r13) goto L33
        L75:
            boolean r13 = androidx.compose.ui.unit.TextUnitKt.m6510isUnspecifiedR2X_6o(r33)
            if (r13 != 0) goto L88
            long r13 = r21.m5738getLetterSpacingXSAIIZE()
            r11 = r33
            boolean r13 = androidx.compose.ui.unit.TextUnit.m6489equalsimpl0(r11, r13)
            if (r13 == 0) goto L33
            goto L8a
        L88:
            r11 = r33
        L8a:
            if (r15 == 0) goto L96
            androidx.compose.ui.text.style.TextDecoration r13 = r21.getTextDecoration()
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r13)
            if (r13 == 0) goto L33
        L96:
            androidx.compose.ui.text.style.TextForegroundStyle r13 = r21.getTextForegroundStyle$ui_text_release()
            androidx.compose.ui.graphics.Brush r13 = r13.getBrush()
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r13)
            if (r13 == 0) goto L33
            if (r3 == 0) goto Lb2
            androidx.compose.ui.text.style.TextForegroundStyle r13 = r21.getTextForegroundStyle$ui_text_release()
            float r13 = r13.getAlpha()
            int r13 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r13 != 0) goto L33
        Lb2:
            if (r7 == 0) goto Lbe
            androidx.compose.ui.text.font.FontSynthesis r13 = r21.m5737getFontSynthesisZQGJjVo()
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r13)
            if (r13 == 0) goto L33
        Lbe:
            if (r9 == 0) goto Lca
            java.lang.String r13 = r21.getFontFeatureSettings()
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r13)
            if (r13 == 0) goto L33
        Lca:
            if (r10 == 0) goto Ld6
            androidx.compose.ui.text.style.BaselineShift r13 = r21.m5733getBaselineShift5SSeXJ0()
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r13)
            if (r13 == 0) goto L33
        Ld6:
            r13 = r36
            if (r13 == 0) goto Le9
            androidx.compose.ui.text.style.TextGeometricTransform r14 = r21.getTextGeometricTransform()
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r14)
            if (r14 == 0) goto Le5
            goto Le9
        Le5:
            r0 = r21
            goto L37
        Le9:
            r14 = r37
            if (r14 == 0) goto Lf7
            androidx.compose.ui.text.intl.LocaleList r11 = r21.getLocaleList()
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r11)
            if (r11 == 0) goto Le5
        Lf7:
            r11 = r38
            int r16 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            if (r16 == 0) goto L10c
            long r14 = r21.m5732getBackground0d7_KjU()
            boolean r14 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r11, r14)
            if (r14 == 0) goto L108
            goto L10c
        L108:
            r0 = r21
            goto L39
        L10c:
            if (r0 == 0) goto L118
            androidx.compose.ui.graphics.Shadow r14 = r21.getShadow()
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r14)
            if (r14 == 0) goto L108
        L118:
            r14 = r42
            if (r14 == 0) goto L12b
            androidx.compose.ui.text.PlatformSpanStyle r15 = r21.getPlatformStyle()
            boolean r15 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r15)
            if (r15 == 0) goto L127
            goto L12b
        L127:
            r0 = r21
            goto L3b
        L12b:
            r15 = r43
            if (r15 == 0) goto L13c
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r21.getDrawStyle()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r0)
            if (r0 != 0) goto L13c
            r0 = r21
            goto L13f
        L13c:
            r0 = r21
            return r0
        L13f:
            if (r3 == 0) goto L148
            androidx.compose.ui.text.style.TextForegroundStyle$Companion r1 = androidx.compose.ui.text.style.TextForegroundStyle.Companion
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r1.from(r3, r4)
            goto L14e
        L148:
            androidx.compose.ui.text.style.TextForegroundStyle$Companion r3 = androidx.compose.ui.text.style.TextForegroundStyle.Companion
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r3.m6209from8_81llA(r1)
        L14e:
            androidx.compose.ui.text.style.TextForegroundStyle r2 = r21.getTextForegroundStyle$ui_text_release()
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r2.merge(r1)
            if (r8 != 0) goto L15d
            androidx.compose.ui.text.font.FontFamily r2 = r21.getFontFamily()
            goto L15e
        L15d:
            r2 = r8
        L15e:
            boolean r3 = androidx.compose.ui.unit.TextUnitKt.m6510isUnspecifiedR2X_6o(r26)
            if (r3 != 0) goto L167
            r3 = r26
            goto L16b
        L167:
            long r3 = r21.m5735getFontSizeXSAIIZE()
        L16b:
            if (r5 != 0) goto L171
            androidx.compose.ui.text.font.FontWeight r5 = r21.getFontWeight()
        L171:
            if (r6 != 0) goto L177
            androidx.compose.ui.text.font.FontStyle r6 = r21.m5736getFontStyle4Lr2A7w()
        L177:
            if (r7 != 0) goto L17d
            androidx.compose.ui.text.font.FontSynthesis r7 = r21.m5737getFontSynthesisZQGJjVo()
        L17d:
            if (r9 != 0) goto L184
            java.lang.String r8 = r21.getFontFeatureSettings()
            r9 = r8
        L184:
            boolean r8 = androidx.compose.ui.unit.TextUnitKt.m6510isUnspecifiedR2X_6o(r33)
            if (r8 != 0) goto L18d
            r19 = r33
            goto L191
        L18d:
            long r19 = r21.m5738getLetterSpacingXSAIIZE()
        L191:
            if (r10 != 0) goto L198
            androidx.compose.ui.text.style.BaselineShift r8 = r21.m5733getBaselineShift5SSeXJ0()
            r10 = r8
        L198:
            if (r13 != 0) goto L19f
            androidx.compose.ui.text.style.TextGeometricTransform r8 = r21.getTextGeometricTransform()
            r13 = r8
        L19f:
            if (r37 != 0) goto L1a6
            androidx.compose.ui.text.intl.LocaleList r8 = r21.getLocaleList()
            goto L1a8
        L1a6:
            r8 = r37
        L1a8:
            int r16 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            if (r16 == 0) goto L1ad
            goto L1b1
        L1ad:
            long r11 = r21.m5732getBackground0d7_KjU()
        L1b1:
            if (r40 != 0) goto L1b8
            androidx.compose.ui.text.style.TextDecoration r16 = r21.getTextDecoration()
            goto L1ba
        L1b8:
            r16 = r40
        L1ba:
            if (r41 != 0) goto L1c1
            androidx.compose.ui.graphics.Shadow r17 = r21.getShadow()
            goto L1c3
        L1c1:
            r17 = r41
        L1c3:
            androidx.compose.ui.text.PlatformSpanStyle r14 = mergePlatformStyle(r0, r14)
            if (r15 != 0) goto L1ce
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r21.getDrawStyle()
            r15 = r0
        L1ce:
            androidx.compose.ui.text.SpanStyle r0 = new androidx.compose.ui.text.SpanStyle
            r21 = r0
            r18 = 0
            r41 = r18
            r22 = r1
            r23 = r3
            r25 = r5
            r26 = r6
            r27 = r7
            r28 = r2
            r29 = r9
            r30 = r19
            r32 = r10
            r33 = r13
            r34 = r8
            r35 = r11
            r37 = r16
            r38 = r17
            r39 = r14
            r40 = r15
            r21.<init>(r22, r23, r25, r26, r27, r28, r29, r30, r32, r33, r34, r35, r37, r38, r39, r40, r41)
            return r0
    }

    public static final androidx.compose.ui.text.SpanStyle lerp(androidx.compose.ui.text.SpanStyle r28, androidx.compose.ui.text.SpanStyle r29, float r30) {
            r0 = r30
            androidx.compose.ui.text.style.TextForegroundStyle r1 = r28.getTextForegroundStyle$ui_text_release()
            androidx.compose.ui.text.style.TextForegroundStyle r2 = r29.getTextForegroundStyle$ui_text_release()
            androidx.compose.ui.text.style.TextForegroundStyle r4 = androidx.compose.ui.text.style.TextDrawStyleKt.lerp(r1, r2, r0)
            androidx.compose.ui.text.font.FontFamily r1 = r28.getFontFamily()
            androidx.compose.ui.text.font.FontFamily r2 = r29.getFontFamily()
            java.lang.Object r1 = lerpDiscrete(r1, r2, r0)
            r10 = r1
            androidx.compose.ui.text.font.FontFamily r10 = (androidx.compose.ui.text.font.FontFamily) r10
            long r1 = r28.m5735getFontSizeXSAIIZE()
            long r5 = r29.m5735getFontSizeXSAIIZE()
            long r5 = m5740lerpTextUnitInheritableC3pnCVY(r1, r5, r0)
            androidx.compose.ui.text.font.FontWeight r1 = r28.getFontWeight()
            if (r1 != 0) goto L35
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r1 = r1.getNormal()
        L35:
            androidx.compose.ui.text.font.FontWeight r2 = r29.getFontWeight()
            if (r2 != 0) goto L41
            androidx.compose.ui.text.font.FontWeight$Companion r2 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r2 = r2.getNormal()
        L41:
            androidx.compose.ui.text.font.FontWeight r7 = androidx.compose.ui.text.font.FontWeightKt.lerp(r1, r2, r0)
            androidx.compose.ui.text.font.FontStyle r1 = r28.m5736getFontStyle4Lr2A7w()
            androidx.compose.ui.text.font.FontStyle r2 = r29.m5736getFontStyle4Lr2A7w()
            java.lang.Object r1 = lerpDiscrete(r1, r2, r0)
            r8 = r1
            androidx.compose.ui.text.font.FontStyle r8 = (androidx.compose.ui.text.font.FontStyle) r8
            androidx.compose.ui.text.font.FontSynthesis r1 = r28.m5737getFontSynthesisZQGJjVo()
            androidx.compose.ui.text.font.FontSynthesis r2 = r29.m5737getFontSynthesisZQGJjVo()
            java.lang.Object r1 = lerpDiscrete(r1, r2, r0)
            r9 = r1
            androidx.compose.ui.text.font.FontSynthesis r9 = (androidx.compose.ui.text.font.FontSynthesis) r9
            java.lang.String r1 = r28.getFontFeatureSettings()
            java.lang.String r2 = r29.getFontFeatureSettings()
            java.lang.Object r1 = lerpDiscrete(r1, r2, r0)
            r11 = r1
            java.lang.String r11 = (java.lang.String) r11
            long r1 = r28.m5738getLetterSpacingXSAIIZE()
            long r12 = r29.m5738getLetterSpacingXSAIIZE()
            long r12 = m5740lerpTextUnitInheritableC3pnCVY(r1, r12, r0)
            androidx.compose.ui.text.style.BaselineShift r1 = r28.m5733getBaselineShift5SSeXJ0()
            r2 = 0
            if (r1 == 0) goto L8a
            float r1 = r1.m6078unboximpl()
            goto L8e
        L8a:
            float r1 = androidx.compose.ui.text.style.BaselineShift.m6073constructorimpl(r2)
        L8e:
            androidx.compose.ui.text.style.BaselineShift r3 = r29.m5733getBaselineShift5SSeXJ0()
            if (r3 == 0) goto L99
            float r2 = r3.m6078unboximpl()
            goto L9d
        L99:
            float r2 = androidx.compose.ui.text.style.BaselineShift.m6073constructorimpl(r2)
        L9d:
            float r1 = androidx.compose.ui.text.style.BaselineShiftKt.m6085lerpjWV1Mfo(r1, r2, r0)
            androidx.compose.ui.text.style.TextGeometricTransform r2 = r28.getTextGeometricTransform()
            if (r2 != 0) goto Lad
            androidx.compose.ui.text.style.TextGeometricTransform$Companion r2 = androidx.compose.ui.text.style.TextGeometricTransform.Companion
            androidx.compose.ui.text.style.TextGeometricTransform r2 = r2.getNone$ui_text_release()
        Lad:
            androidx.compose.ui.text.style.TextGeometricTransform r3 = r29.getTextGeometricTransform()
            if (r3 != 0) goto Lb9
            androidx.compose.ui.text.style.TextGeometricTransform$Companion r3 = androidx.compose.ui.text.style.TextGeometricTransform.Companion
            androidx.compose.ui.text.style.TextGeometricTransform r3 = r3.getNone$ui_text_release()
        Lb9:
            androidx.compose.ui.text.style.TextGeometricTransform r15 = androidx.compose.ui.text.style.TextGeometricTransformKt.lerp(r2, r3, r0)
            androidx.compose.ui.text.intl.LocaleList r2 = r28.getLocaleList()
            androidx.compose.ui.text.intl.LocaleList r3 = r29.getLocaleList()
            java.lang.Object r2 = lerpDiscrete(r2, r3, r0)
            r16 = r2
            androidx.compose.ui.text.intl.LocaleList r16 = (androidx.compose.ui.text.intl.LocaleList) r16
            long r2 = r28.m5732getBackground0d7_KjU()
            r17 = r15
            long r14 = r29.m5732getBackground0d7_KjU()
            long r18 = androidx.compose.ui.graphics.ColorKt.m3891lerpjxsXWHM(r2, r14, r0)
            androidx.compose.ui.text.style.TextDecoration r2 = r28.getTextDecoration()
            androidx.compose.ui.text.style.TextDecoration r3 = r29.getTextDecoration()
            java.lang.Object r2 = lerpDiscrete(r2, r3, r0)
            androidx.compose.ui.text.style.TextDecoration r2 = (androidx.compose.ui.text.style.TextDecoration) r2
            androidx.compose.ui.graphics.Shadow r3 = r28.getShadow()
            if (r3 != 0) goto L100
            androidx.compose.ui.graphics.Shadow r3 = new androidx.compose.ui.graphics.Shadow
            r26 = 7
            r27 = 0
            r21 = 0
            r23 = 0
            r25 = 0
            r20 = r3
            r20.<init>(r21, r23, r25, r26, r27)
        L100:
            androidx.compose.ui.graphics.Shadow r14 = r29.getShadow()
            if (r14 != 0) goto L117
            androidx.compose.ui.graphics.Shadow r14 = new androidx.compose.ui.graphics.Shadow
            r26 = 7
            r27 = 0
            r21 = 0
            r23 = 0
            r25 = 0
            r20 = r14
            r20.<init>(r21, r23, r25, r26, r27)
        L117:
            androidx.compose.ui.graphics.Shadow r20 = androidx.compose.ui.graphics.ShadowKt.lerp(r3, r14, r0)
            androidx.compose.ui.text.PlatformSpanStyle r3 = r28.getPlatformStyle()
            androidx.compose.ui.text.PlatformSpanStyle r14 = r29.getPlatformStyle()
            androidx.compose.ui.text.PlatformSpanStyle r21 = lerpPlatformStyle(r3, r14, r0)
            androidx.compose.ui.graphics.drawscope.DrawStyle r3 = r28.getDrawStyle()
            androidx.compose.ui.graphics.drawscope.DrawStyle r14 = r29.getDrawStyle()
            java.lang.Object r0 = lerpDiscrete(r3, r14, r0)
            r22 = r0
            androidx.compose.ui.graphics.drawscope.DrawStyle r22 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r22
            androidx.compose.ui.text.SpanStyle r0 = new androidx.compose.ui.text.SpanStyle
            r3 = r0
            androidx.compose.ui.text.style.BaselineShift r14 = androidx.compose.ui.text.style.BaselineShift.m6072boximpl(r1)
            r23 = 0
            r15 = r17
            r17 = r18
            r19 = r2
            r3.<init>(r4, r5, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r19, r20, r21, r22, r23)
            return r0
    }

    public static final <T> T lerpDiscrete(T r4, T r5, float r6) {
            double r0 = (double) r6
            r2 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 >= 0) goto L8
            goto L9
        L8:
            r4 = r5
        L9:
            return r4
    }

    private static final androidx.compose.ui.text.PlatformSpanStyle lerpPlatformStyle(androidx.compose.ui.text.PlatformSpanStyle r0, androidx.compose.ui.text.PlatformSpanStyle r1, float r2) {
            if (r0 != 0) goto L6
            if (r1 != 0) goto L6
            r0 = 0
            return r0
        L6:
            if (r0 != 0) goto Le
            androidx.compose.ui.text.PlatformSpanStyle$Companion r0 = androidx.compose.ui.text.PlatformSpanStyle.Companion
            androidx.compose.ui.text.PlatformSpanStyle r0 = r0.getDefault()
        Le:
            if (r1 != 0) goto L16
            androidx.compose.ui.text.PlatformSpanStyle$Companion r1 = androidx.compose.ui.text.PlatformSpanStyle.Companion
            androidx.compose.ui.text.PlatformSpanStyle r1 = r1.getDefault()
        L16:
            androidx.compose.ui.text.PlatformSpanStyle r0 = androidx.compose.ui.text.AndroidTextStyle_androidKt.lerp(r0, r1, r2)
            return r0
    }

    /* renamed from: lerpTextUnitInheritable-C3pnCVY  reason: not valid java name */
    public static final long m5740lerpTextUnitInheritableC3pnCVY(long r1, long r3, float r5) {
            boolean r0 = androidx.compose.ui.unit.TextUnitKt.m6510isUnspecifiedR2X_6o(r1)
            if (r0 != 0) goto L12
            boolean r0 = androidx.compose.ui.unit.TextUnitKt.m6510isUnspecifiedR2X_6o(r3)
            if (r0 == 0) goto Ld
            goto L12
        Ld:
            long r1 = androidx.compose.ui.unit.TextUnitKt.m6512lerpC3pnCVY(r1, r3, r5)
            return r1
        L12:
            androidx.compose.ui.unit.TextUnit r1 = androidx.compose.ui.unit.TextUnit.m6482boximpl(r1)
            androidx.compose.ui.unit.TextUnit r2 = androidx.compose.ui.unit.TextUnit.m6482boximpl(r3)
            java.lang.Object r1 = lerpDiscrete(r1, r2, r5)
            androidx.compose.ui.unit.TextUnit r1 = (androidx.compose.ui.unit.TextUnit) r1
            long r1 = r1.m6501unboximpl()
            return r1
    }

    private static final androidx.compose.ui.text.PlatformSpanStyle mergePlatformStyle(androidx.compose.ui.text.SpanStyle r1, androidx.compose.ui.text.PlatformSpanStyle r2) {
            androidx.compose.ui.text.PlatformSpanStyle r0 = r1.getPlatformStyle()
            if (r0 != 0) goto L7
            return r2
        L7:
            if (r2 != 0) goto Le
            androidx.compose.ui.text.PlatformSpanStyle r1 = r1.getPlatformStyle()
            return r1
        Le:
            androidx.compose.ui.text.PlatformSpanStyle r1 = r1.getPlatformStyle()
            androidx.compose.ui.text.PlatformSpanStyle r1 = r1.merge(r2)
            return r1
    }

    public static final androidx.compose.ui.text.SpanStyle resolveSpanStyleDefaults(androidx.compose.ui.text.SpanStyle r23) {
            androidx.compose.ui.text.style.TextForegroundStyle r0 = r23.getTextForegroundStyle$ui_text_release()
            androidx.compose.ui.text.SpanStyleKt$resolveSpanStyleDefaults$1 r1 = androidx.compose.ui.text.SpanStyleKt$resolveSpanStyleDefaults$1.INSTANCE
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.ui.text.style.TextForegroundStyle r3 = r0.takeOrElse(r1)
            long r0 = r23.m5735getFontSizeXSAIIZE()
            boolean r0 = androidx.compose.ui.unit.TextUnitKt.m6510isUnspecifiedR2X_6o(r0)
            if (r0 == 0) goto L19
            long r0 = androidx.compose.ui.text.SpanStyleKt.DefaultFontSize
            goto L1d
        L19:
            long r0 = r23.m5735getFontSizeXSAIIZE()
        L1d:
            r4 = r0
            androidx.compose.ui.text.font.FontWeight r0 = r23.getFontWeight()
            if (r0 != 0) goto L2a
            androidx.compose.ui.text.font.FontWeight$Companion r0 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r0 = r0.getNormal()
        L2a:
            r6 = r0
            androidx.compose.ui.text.font.FontStyle r0 = r23.m5736getFontStyle4Lr2A7w()
            if (r0 == 0) goto L36
            int r0 = r0.m5897unboximpl()
            goto L3c
        L36:
            androidx.compose.ui.text.font.FontStyle$Companion r0 = androidx.compose.ui.text.font.FontStyle.Companion
            int r0 = r0.m5901getNormal_LCdwA()
        L3c:
            androidx.compose.ui.text.font.FontStyle r7 = androidx.compose.ui.text.font.FontStyle.m5891boximpl(r0)
            androidx.compose.ui.text.font.FontSynthesis r0 = r23.m5737getFontSynthesisZQGJjVo()
            if (r0 == 0) goto L4b
            int r0 = r0.m5910unboximpl()
            goto L51
        L4b:
            androidx.compose.ui.text.font.FontSynthesis$Companion r0 = androidx.compose.ui.text.font.FontSynthesis.Companion
            int r0 = r0.m5911getAllGVVA2EU()
        L51:
            androidx.compose.ui.text.font.FontSynthesis r8 = androidx.compose.ui.text.font.FontSynthesis.m5902boximpl(r0)
            androidx.compose.ui.text.font.FontFamily r0 = r23.getFontFamily()
            if (r0 != 0) goto L63
            androidx.compose.ui.text.font.FontFamily$Companion r0 = androidx.compose.ui.text.font.FontFamily.Companion
            androidx.compose.ui.text.font.SystemFontFamily r0 = r0.getDefault()
            androidx.compose.ui.text.font.FontFamily r0 = (androidx.compose.ui.text.font.FontFamily) r0
        L63:
            r9 = r0
            java.lang.String r0 = r23.getFontFeatureSettings()
            if (r0 != 0) goto L6c
            java.lang.String r0 = ""
        L6c:
            r10 = r0
            long r0 = r23.m5738getLetterSpacingXSAIIZE()
            boolean r0 = androidx.compose.ui.unit.TextUnitKt.m6510isUnspecifiedR2X_6o(r0)
            if (r0 == 0) goto L7a
            long r0 = androidx.compose.ui.text.SpanStyleKt.DefaultLetterSpacing
            goto L7e
        L7a:
            long r0 = r23.m5738getLetterSpacingXSAIIZE()
        L7e:
            r11 = r0
            androidx.compose.ui.text.style.BaselineShift r0 = r23.m5733getBaselineShift5SSeXJ0()
            if (r0 == 0) goto L8a
            float r0 = r0.m6078unboximpl()
            goto L90
        L8a:
            androidx.compose.ui.text.style.BaselineShift$Companion r0 = androidx.compose.ui.text.style.BaselineShift.Companion
            float r0 = r0.m6082getNoney9eOQZs()
        L90:
            androidx.compose.ui.text.style.BaselineShift r13 = androidx.compose.ui.text.style.BaselineShift.m6072boximpl(r0)
            androidx.compose.ui.text.style.TextGeometricTransform r0 = r23.getTextGeometricTransform()
            if (r0 != 0) goto La0
            androidx.compose.ui.text.style.TextGeometricTransform$Companion r0 = androidx.compose.ui.text.style.TextGeometricTransform.Companion
            androidx.compose.ui.text.style.TextGeometricTransform r0 = r0.getNone$ui_text_release()
        La0:
            r14 = r0
            androidx.compose.ui.text.intl.LocaleList r0 = r23.getLocaleList()
            if (r0 != 0) goto Lad
            androidx.compose.ui.text.intl.LocaleList$Companion r0 = androidx.compose.ui.text.intl.LocaleList.Companion
            androidx.compose.ui.text.intl.LocaleList r0 = r0.getCurrent()
        Lad:
            r15 = r0
            long r0 = r23.m5732getBackground0d7_KjU()
            r16 = 16
            int r2 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r2 == 0) goto Lb9
            goto Lbb
        Lb9:
            long r0 = androidx.compose.ui.text.SpanStyleKt.DefaultBackgroundColor
        Lbb:
            r16 = r0
            androidx.compose.ui.text.style.TextDecoration r0 = r23.getTextDecoration()
            if (r0 != 0) goto Lc9
            androidx.compose.ui.text.style.TextDecoration$Companion r0 = androidx.compose.ui.text.style.TextDecoration.Companion
            androidx.compose.ui.text.style.TextDecoration r0 = r0.getNone()
        Lc9:
            r18 = r0
            androidx.compose.ui.graphics.Shadow r0 = r23.getShadow()
            if (r0 != 0) goto Ld7
            androidx.compose.ui.graphics.Shadow$Companion r0 = androidx.compose.ui.graphics.Shadow.Companion
            androidx.compose.ui.graphics.Shadow r0 = r0.getNone()
        Ld7:
            r19 = r0
            androidx.compose.ui.text.PlatformSpanStyle r20 = r23.getPlatformStyle()
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = r23.getDrawStyle()
            if (r0 != 0) goto Le7
            androidx.compose.ui.graphics.drawscope.Fill r0 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r0
        Le7:
            r21 = r0
            androidx.compose.ui.text.SpanStyle r0 = new androidx.compose.ui.text.SpanStyle
            r2 = r0
            r22 = 0
            r2.<init>(r3, r4, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16, r18, r19, r20, r21, r22)
            return r0
    }
}
