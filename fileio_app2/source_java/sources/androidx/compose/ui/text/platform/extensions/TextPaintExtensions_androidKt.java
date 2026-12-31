package androidx.compose.ui.text.platform.extensions;
/* compiled from: TextPaintExtensions.android.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a6\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u001aP\u0010\u000f\u001a\u0004\u0018\u00010\u0004*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00042&\u0010\u0012\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00132\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0000\u001a\f\u0010\u001b\u001a\u00020\b*\u00020\u0004H\u0000\u001a\u0016\u0010\u001c\u001a\u00020\u001d*\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, d2 = {"correctBlurRadius", "", "blurRadius", "generateFallbackSpanStyle", "Landroidx/compose/ui/text/SpanStyle;", "letterSpacing", "Landroidx/compose/ui/unit/TextUnit;", "requiresLetterSpacing", "", "background", "Landroidx/compose/ui/graphics/Color;", "baselineShift", "Landroidx/compose/ui/text/style/BaselineShift;", "generateFallbackSpanStyle-62GTOB8", "(JZJLandroidx/compose/ui/text/style/BaselineShift;)Landroidx/compose/ui/text/SpanStyle;", "applySpanStyle", "Landroidx/compose/ui/text/platform/AndroidTextPaint;", "style", "resolveTypeface", "Lkotlin/Function4;", "Landroidx/compose/ui/text/font/FontFamily;", "Landroidx/compose/ui/text/font/FontWeight;", "Landroidx/compose/ui/text/font/FontStyle;", "Landroidx/compose/ui/text/font/FontSynthesis;", "Landroid/graphics/Typeface;", "density", "Landroidx/compose/ui/unit/Density;", "hasFontAttributes", "setTextMotion", "", "textMotion", "Landroidx/compose/ui/text/style/TextMotion;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextPaintExtensions_androidKt {
    public static final androidx.compose.ui.text.SpanStyle applySpanStyle(androidx.compose.ui.text.platform.AndroidTextPaint r6, androidx.compose.ui.text.SpanStyle r7, kotlin.jvm.functions.Function4<? super androidx.compose.ui.text.font.FontFamily, ? super androidx.compose.ui.text.font.FontWeight, ? super androidx.compose.ui.text.font.FontStyle, ? super androidx.compose.ui.text.font.FontSynthesis, ? extends android.graphics.Typeface> r8, androidx.compose.ui.unit.Density r9, boolean r10) {
            long r0 = r7.m5735getFontSizeXSAIIZE()
            long r0 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r0)
            androidx.compose.ui.unit.TextUnitType$Companion r2 = androidx.compose.ui.unit.TextUnitType.Companion
            long r2 = r2.m6525getSpUIouoOA()
            boolean r2 = androidx.compose.ui.unit.TextUnitType.m6520equalsimpl0(r0, r2)
            if (r2 == 0) goto L20
            long r0 = r7.m5735getFontSizeXSAIIZE()
            float r0 = r9.mo372toPxR2X_6o(r0)
            r6.setTextSize(r0)
            goto L3c
        L20:
            androidx.compose.ui.unit.TextUnitType$Companion r2 = androidx.compose.ui.unit.TextUnitType.Companion
            long r2 = r2.m6524getEmUIouoOA()
            boolean r0 = androidx.compose.ui.unit.TextUnitType.m6520equalsimpl0(r0, r2)
            if (r0 == 0) goto L3c
            float r0 = r6.getTextSize()
            long r1 = r7.m5735getFontSizeXSAIIZE()
            float r1 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r1)
            float r0 = r0 * r1
            r6.setTextSize(r0)
        L3c:
            boolean r0 = hasFontAttributes(r7)
            if (r0 == 0) goto L85
            androidx.compose.ui.text.font.FontFamily r0 = r7.getFontFamily()
            androidx.compose.ui.text.font.FontWeight r1 = r7.getFontWeight()
            if (r1 != 0) goto L52
            androidx.compose.ui.text.font.FontWeight$Companion r1 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r1 = r1.getNormal()
        L52:
            androidx.compose.ui.text.font.FontStyle r2 = r7.m5736getFontStyle4Lr2A7w()
            if (r2 == 0) goto L5d
            int r2 = r2.m5897unboximpl()
            goto L63
        L5d:
            androidx.compose.ui.text.font.FontStyle$Companion r2 = androidx.compose.ui.text.font.FontStyle.Companion
            int r2 = r2.m5901getNormal_LCdwA()
        L63:
            androidx.compose.ui.text.font.FontStyle r2 = androidx.compose.ui.text.font.FontStyle.m5891boximpl(r2)
            androidx.compose.ui.text.font.FontSynthesis r3 = r7.m5737getFontSynthesisZQGJjVo()
            if (r3 == 0) goto L72
            int r3 = r3.m5910unboximpl()
            goto L78
        L72:
            androidx.compose.ui.text.font.FontSynthesis$Companion r3 = androidx.compose.ui.text.font.FontSynthesis.Companion
            int r3 = r3.m5911getAllGVVA2EU()
        L78:
            androidx.compose.ui.text.font.FontSynthesis r3 = androidx.compose.ui.text.font.FontSynthesis.m5902boximpl(r3)
            java.lang.Object r8 = r8.invoke(r0, r1, r2, r3)
            android.graphics.Typeface r8 = (android.graphics.Typeface) r8
            r6.setTypeface(r8)
        L85:
            androidx.compose.ui.text.intl.LocaleList r8 = r7.getLocaleList()
            if (r8 == 0) goto La4
            androidx.compose.ui.text.intl.LocaleList r8 = r7.getLocaleList()
            androidx.compose.ui.text.intl.LocaleList$Companion r0 = androidx.compose.ui.text.intl.LocaleList.Companion
            androidx.compose.ui.text.intl.LocaleList r0 = r0.getCurrent()
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r8 != 0) goto La4
            androidx.compose.ui.text.platform.extensions.LocaleListHelperMethods r8 = androidx.compose.ui.text.platform.extensions.LocaleListHelperMethods.INSTANCE
            androidx.compose.ui.text.intl.LocaleList r0 = r7.getLocaleList()
            r8.setTextLocales(r6, r0)
        La4:
            java.lang.String r8 = r7.getFontFeatureSettings()
            if (r8 == 0) goto Lbd
            java.lang.String r8 = r7.getFontFeatureSettings()
            java.lang.String r0 = ""
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r8 != 0) goto Lbd
            java.lang.String r8 = r7.getFontFeatureSettings()
            r6.setFontFeatureSettings(r8)
        Lbd:
            androidx.compose.ui.text.style.TextGeometricTransform r8 = r7.getTextGeometricTransform()
            if (r8 == 0) goto Lf3
            androidx.compose.ui.text.style.TextGeometricTransform r8 = r7.getTextGeometricTransform()
            androidx.compose.ui.text.style.TextGeometricTransform$Companion r0 = androidx.compose.ui.text.style.TextGeometricTransform.Companion
            androidx.compose.ui.text.style.TextGeometricTransform r0 = r0.getNone$ui_text_release()
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)
            if (r8 != 0) goto Lf3
            float r8 = r6.getTextScaleX()
            androidx.compose.ui.text.style.TextGeometricTransform r0 = r7.getTextGeometricTransform()
            float r0 = r0.getScaleX()
            float r8 = r8 * r0
            r6.setTextScaleX(r8)
            float r8 = r6.getTextSkewX()
            androidx.compose.ui.text.style.TextGeometricTransform r0 = r7.getTextGeometricTransform()
            float r0 = r0.getSkewX()
            float r8 = r8 + r0
            r6.setTextSkewX(r8)
        Lf3:
            long r0 = r7.m5734getColor0d7_KjU()
            r6.m6053setColor8_81llA(r0)
            androidx.compose.ui.graphics.Brush r8 = r7.getBrush()
            androidx.compose.ui.geometry.Size$Companion r0 = androidx.compose.ui.geometry.Size.Companion
            long r0 = r0.m3676getUnspecifiedNHjbRc()
            float r2 = r7.getAlpha()
            r6.m6051setBrush12SF9DM(r8, r0, r2)
            androidx.compose.ui.graphics.Shadow r8 = r7.getShadow()
            r6.setShadow(r8)
            androidx.compose.ui.text.style.TextDecoration r8 = r7.getTextDecoration()
            r6.setTextDecoration(r8)
            androidx.compose.ui.graphics.drawscope.DrawStyle r8 = r7.getDrawStyle()
            r6.setDrawStyle(r8)
            long r0 = r7.m5738getLetterSpacingXSAIIZE()
            long r0 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r0)
            androidx.compose.ui.unit.TextUnitType$Companion r8 = androidx.compose.ui.unit.TextUnitType.Companion
            long r2 = r8.m6525getSpUIouoOA()
            boolean r8 = androidx.compose.ui.unit.TextUnitType.m6520equalsimpl0(r0, r2)
            if (r8 == 0) goto L15d
            long r0 = r7.m5738getLetterSpacingXSAIIZE()
            float r8 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r0)
            r0 = 0
            int r8 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r8 != 0) goto L142
            goto L15d
        L142:
            float r8 = r6.getTextSize()
            float r1 = r6.getTextScaleX()
            float r8 = r8 * r1
            long r1 = r7.m5738getLetterSpacingXSAIIZE()
            float r9 = r9.mo372toPxR2X_6o(r1)
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 != 0) goto L158
            goto L17c
        L158:
            float r9 = r9 / r8
            r6.setLetterSpacing(r9)
            goto L17c
        L15d:
            long r8 = r7.m5738getLetterSpacingXSAIIZE()
            long r8 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r8)
            androidx.compose.ui.unit.TextUnitType$Companion r0 = androidx.compose.ui.unit.TextUnitType.Companion
            long r0 = r0.m6524getEmUIouoOA()
            boolean r8 = androidx.compose.ui.unit.TextUnitType.m6520equalsimpl0(r8, r0)
            if (r8 == 0) goto L17c
            long r8 = r7.m5738getLetterSpacingXSAIIZE()
            float r8 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r8)
            r6.setLetterSpacing(r8)
        L17c:
            long r0 = r7.m5738getLetterSpacingXSAIIZE()
            long r3 = r7.m5732getBackground0d7_KjU()
            androidx.compose.ui.text.style.BaselineShift r5 = r7.m5733getBaselineShift5SSeXJ0()
            r2 = r10
            androidx.compose.ui.text.SpanStyle r6 = m6067generateFallbackSpanStyle62GTOB8(r0, r2, r3, r5)
            return r6
    }

    public static /* synthetic */ androidx.compose.ui.text.SpanStyle applySpanStyle$default(androidx.compose.ui.text.platform.AndroidTextPaint r0, androidx.compose.ui.text.SpanStyle r1, kotlin.jvm.functions.Function4 r2, androidx.compose.ui.unit.Density r3, boolean r4, int r5, java.lang.Object r6) {
            r5 = r5 & 8
            if (r5 == 0) goto L5
            r4 = 0
        L5:
            androidx.compose.ui.text.SpanStyle r0 = applySpanStyle(r0, r1, r2, r3, r4)
            return r0
    }

    public static final float correctBlurRadius(float r1) {
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L6
            r1 = 1
        L6:
            return r1
    }

    /* renamed from: generateFallbackSpanStyle-62GTOB8  reason: not valid java name */
    private static final androidx.compose.ui.text.SpanStyle m6067generateFallbackSpanStyle62GTOB8(long r31, boolean r33, long r34, androidx.compose.ui.text.style.BaselineShift r36) {
            r0 = r34
            r2 = 1
            r3 = 0
            if (r33 == 0) goto L22
            long r4 = androidx.compose.ui.unit.TextUnit.m6491getTypeUIouoOA(r31)
            androidx.compose.ui.unit.TextUnitType$Companion r6 = androidx.compose.ui.unit.TextUnitType.Companion
            long r6 = r6.m6525getSpUIouoOA()
            boolean r4 = androidx.compose.ui.unit.TextUnitType.m6520equalsimpl0(r4, r6)
            if (r4 == 0) goto L22
            float r4 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r31)
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L20
            goto L22
        L20:
            r4 = r2
            goto L23
        L22:
            r4 = r3
        L23:
            androidx.compose.ui.graphics.Color$Companion r5 = androidx.compose.ui.graphics.Color.Companion
            long r5 = r5.m3876getUnspecified0d7_KjU()
            boolean r5 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r0, r5)
            if (r5 != 0) goto L3d
            androidx.compose.ui.graphics.Color$Companion r5 = androidx.compose.ui.graphics.Color.Companion
            long r5 = r5.m3875getTransparent0d7_KjU()
            boolean r5 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r0, r5)
            if (r5 != 0) goto L3d
            r5 = r2
            goto L3e
        L3d:
            r5 = r3
        L3e:
            if (r36 == 0) goto L51
            androidx.compose.ui.text.style.BaselineShift$Companion r6 = androidx.compose.ui.text.style.BaselineShift.Companion
            float r6 = r6.m6082getNoney9eOQZs()
            float r7 = r36.m6078unboximpl()
            boolean r6 = androidx.compose.ui.text.style.BaselineShift.m6075equalsimpl0(r7, r6)
            if (r6 != 0) goto L51
            goto L52
        L51:
            r2 = r3
        L52:
            r3 = 0
            if (r4 != 0) goto L5a
            if (r5 != 0) goto L5a
            if (r2 != 0) goto L5a
            goto L9b
        L5a:
            if (r4 == 0) goto L5f
            r18 = r31
            goto L67
        L5f:
            androidx.compose.ui.unit.TextUnit$Companion r4 = androidx.compose.ui.unit.TextUnit.Companion
            long r6 = r4.m6503getUnspecifiedXSAIIZE()
            r18 = r6
        L67:
            if (r5 == 0) goto L6a
            goto L70
        L6a:
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            long r0 = r0.m3876getUnspecified0d7_KjU()
        L70:
            r23 = r0
            if (r2 == 0) goto L77
            r20 = r36
            goto L79
        L77:
            r20 = r3
        L79:
            androidx.compose.ui.text.SpanStyle r3 = new androidx.compose.ui.text.SpanStyle
            r8 = r3
            r29 = 63103(0xf67f, float:8.8426E-41)
            r30 = 0
            r9 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r21 = 0
            r22 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r8.<init>(r9, r11, r13, r14, r15, r16, r17, r18, r20, r21, r22, r23, r25, r26, r27, r28, r29, r30)
        L9b:
            return r3
    }

    public static final boolean hasFontAttributes(androidx.compose.ui.text.SpanStyle r1) {
            androidx.compose.ui.text.font.FontFamily r0 = r1.getFontFamily()
            if (r0 != 0) goto L15
            androidx.compose.ui.text.font.FontStyle r0 = r1.m5736getFontStyle4Lr2A7w()
            if (r0 != 0) goto L15
            androidx.compose.ui.text.font.FontWeight r1 = r1.getFontWeight()
            if (r1 == 0) goto L13
            goto L15
        L13:
            r1 = 0
            goto L16
        L15:
            r1 = 1
        L16:
            return r1
    }

    public static final void setTextMotion(androidx.compose.ui.text.platform.AndroidTextPaint r2, androidx.compose.ui.text.style.TextMotion r3) {
            if (r3 != 0) goto L8
            androidx.compose.ui.text.style.TextMotion$Companion r3 = androidx.compose.ui.text.style.TextMotion.Companion
            androidx.compose.ui.text.style.TextMotion r3 = r3.getStatic()
        L8:
            boolean r0 = r3.getSubpixelTextPositioning$ui_text_release()
            if (r0 == 0) goto L15
            int r0 = r2.getFlags()
            r0 = r0 | 128(0x80, float:1.8E-43)
            goto L1b
        L15:
            int r0 = r2.getFlags()
            r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
        L1b:
            r2.setFlags(r0)
            int r3 = r3.m6216getLinearity4e0Vf04$ui_text_release()
            androidx.compose.ui.text.style.TextMotion$Linearity$Companion r0 = androidx.compose.ui.text.style.TextMotion.Linearity.Companion
            int r0 = r0.m6225getLinear4e0Vf04()
            boolean r0 = androidx.compose.ui.text.style.TextMotion.Linearity.m6220equalsimpl0(r3, r0)
            r1 = 0
            if (r0 == 0) goto L3c
            int r3 = r2.getFlags()
            r3 = r3 | 64
            r2.setFlags(r3)
            r2.setHinting(r1)
            goto L66
        L3c:
            androidx.compose.ui.text.style.TextMotion$Linearity$Companion r0 = androidx.compose.ui.text.style.TextMotion.Linearity.Companion
            int r0 = r0.m6224getFontHinting4e0Vf04()
            boolean r0 = androidx.compose.ui.text.style.TextMotion.Linearity.m6220equalsimpl0(r3, r0)
            if (r0 == 0) goto L50
            r2.getFlags()
            r3 = 1
            r2.setHinting(r3)
            goto L66
        L50:
            androidx.compose.ui.text.style.TextMotion$Linearity$Companion r0 = androidx.compose.ui.text.style.TextMotion.Linearity.Companion
            int r0 = r0.m6226getNone4e0Vf04()
            boolean r3 = androidx.compose.ui.text.style.TextMotion.Linearity.m6220equalsimpl0(r3, r0)
            if (r3 == 0) goto L63
            r2.getFlags()
            r2.setHinting(r1)
            goto L66
        L63:
            r2.getFlags()
        L66:
            return
    }
}
