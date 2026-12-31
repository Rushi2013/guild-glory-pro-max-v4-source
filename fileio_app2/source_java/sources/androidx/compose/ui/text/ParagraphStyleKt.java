package androidx.compose.ui.text;
/* compiled from: ParagraphStyle.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007\u001a&\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0000\u001af\u0010\u000f\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00012\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0000ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a\u0018\u0010\"\u001a\u0004\u0018\u00010\n*\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\nH\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006$"}, d2 = {"DefaultLineHeight", "Landroidx/compose/ui/unit/TextUnit;", "J", "lerp", "Landroidx/compose/ui/text/ParagraphStyle;", "start", "stop", "fraction", "", "lerpPlatformStyle", "Landroidx/compose/ui/text/PlatformParagraphStyle;", "resolveParagraphStyleDefaults", "style", "direction", "Landroidx/compose/ui/unit/LayoutDirection;", "fastMerge", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", "textDirection", "Landroidx/compose/ui/text/style/TextDirection;", "lineHeight", "textIndent", "Landroidx/compose/ui/text/style/TextIndent;", "platformStyle", "lineHeightStyle", "Landroidx/compose/ui/text/style/LineHeightStyle;", "lineBreak", "Landroidx/compose/ui/text/style/LineBreak;", "hyphens", "Landroidx/compose/ui/text/style/Hyphens;", "textMotion", "Landroidx/compose/ui/text/style/TextMotion;", "fastMerge-j5T8yCg", "(Landroidx/compose/ui/text/ParagraphStyle;IIJLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformParagraphStyle;Landroidx/compose/ui/text/style/LineHeightStyle;IILandroidx/compose/ui/text/style/TextMotion;)Landroidx/compose/ui/text/ParagraphStyle;", "mergePlatformStyle", "other", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ParagraphStyleKt {
    private static final long DefaultLineHeight = 0;

    static {
            androidx.compose.ui.unit.TextUnit$Companion r0 = androidx.compose.ui.unit.TextUnit.Companion
            long r0 = r0.m6503getUnspecifiedXSAIIZE()
            androidx.compose.ui.text.ParagraphStyleKt.DefaultLineHeight = r0
            return
    }

    /* renamed from: fastMerge-j5T8yCg  reason: not valid java name */
    public static final androidx.compose.ui.text.ParagraphStyle m5693fastMergej5T8yCg(androidx.compose.ui.text.ParagraphStyle r23, int r24, int r25, long r26, androidx.compose.ui.text.style.TextIndent r28, androidx.compose.ui.text.PlatformParagraphStyle r29, androidx.compose.ui.text.style.LineHeightStyle r30, int r31, int r32, androidx.compose.ui.text.style.TextMotion r33) {
            r0 = r23
            r1 = r24
            r2 = r25
            r3 = r28
            r4 = r29
            r5 = r30
            r6 = r31
            r7 = r32
            r8 = r33
            androidx.compose.ui.text.style.TextAlign$Companion r9 = androidx.compose.ui.text.style.TextAlign.Companion
            int r9 = r9.m6194getUnspecifiede0LSkKk()
            boolean r9 = androidx.compose.ui.text.style.TextAlign.m6184equalsimpl0(r1, r9)
            if (r9 != 0) goto L2d
            int r9 = r23.m5690getTextAligne0LSkKk()
            boolean r9 = androidx.compose.ui.text.style.TextAlign.m6184equalsimpl0(r1, r9)
            if (r9 == 0) goto L29
            goto L2d
        L29:
            r11 = r26
            goto Lb4
        L2d:
            boolean r9 = androidx.compose.ui.unit.TextUnitKt.m6510isUnspecifiedR2X_6o(r26)
            if (r9 != 0) goto L40
            long r9 = r23.m5688getLineHeightXSAIIZE()
            r11 = r26
            boolean r9 = androidx.compose.ui.unit.TextUnit.m6489equalsimpl0(r11, r9)
            if (r9 == 0) goto Lb4
            goto L42
        L40:
            r11 = r26
        L42:
            if (r3 == 0) goto L4e
            androidx.compose.ui.text.style.TextIndent r9 = r23.getTextIndent()
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r9)
            if (r9 == 0) goto Lb4
        L4e:
            androidx.compose.ui.text.style.TextDirection$Companion r9 = androidx.compose.ui.text.style.TextDirection.Companion
            int r9 = r9.m6207getUnspecifieds_7Xco()
            boolean r9 = androidx.compose.ui.text.style.TextDirection.m6198equalsimpl0(r2, r9)
            if (r9 != 0) goto L64
            int r9 = r23.m5692getTextDirections_7Xco()
            boolean r9 = androidx.compose.ui.text.style.TextDirection.m6198equalsimpl0(r2, r9)
            if (r9 == 0) goto Lb4
        L64:
            if (r4 == 0) goto L70
            androidx.compose.ui.text.PlatformParagraphStyle r9 = r23.getPlatformStyle()
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r9)
            if (r9 == 0) goto Lb4
        L70:
            if (r5 == 0) goto L7c
            androidx.compose.ui.text.style.LineHeightStyle r9 = r23.getLineHeightStyle()
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r9)
            if (r9 == 0) goto Lb4
        L7c:
            androidx.compose.ui.text.style.LineBreak$Companion r9 = androidx.compose.ui.text.style.LineBreak.Companion
            int r9 = r9.m6121getUnspecifiedrAG3T2k()
            boolean r9 = androidx.compose.ui.text.style.LineBreak.m6107equalsimpl0(r6, r9)
            if (r9 != 0) goto L92
            int r9 = r23.m5687getLineBreakrAG3T2k()
            boolean r9 = androidx.compose.ui.text.style.LineBreak.m6107equalsimpl0(r6, r9)
            if (r9 == 0) goto Lb4
        L92:
            androidx.compose.ui.text.style.Hyphens$Companion r9 = androidx.compose.ui.text.style.Hyphens.Companion
            int r9 = r9.m6100getUnspecifiedvmbZdU8()
            boolean r9 = androidx.compose.ui.text.style.Hyphens.m6094equalsimpl0(r7, r9)
            if (r9 != 0) goto La8
            int r9 = r23.m5685getHyphensvmbZdU8()
            boolean r9 = androidx.compose.ui.text.style.Hyphens.m6094equalsimpl0(r7, r9)
            if (r9 == 0) goto Lb4
        La8:
            if (r8 == 0) goto L13a
            androidx.compose.ui.text.style.TextMotion r9 = r23.getTextMotion()
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
            if (r9 != 0) goto L13a
        Lb4:
            boolean r9 = androidx.compose.ui.unit.TextUnitKt.m6510isUnspecifiedR2X_6o(r26)
            if (r9 == 0) goto Lc0
            long r9 = r23.m5688getLineHeightXSAIIZE()
            r14 = r9
            goto Lc1
        Lc0:
            r14 = r11
        Lc1:
            if (r3 != 0) goto Lc7
            androidx.compose.ui.text.style.TextIndent r3 = r23.getTextIndent()
        Lc7:
            r16 = r3
            androidx.compose.ui.text.style.TextAlign$Companion r3 = androidx.compose.ui.text.style.TextAlign.Companion
            int r3 = r3.m6194getUnspecifiede0LSkKk()
            boolean r3 = androidx.compose.ui.text.style.TextAlign.m6184equalsimpl0(r1, r3)
            if (r3 != 0) goto Ld6
            goto Lda
        Ld6:
            int r1 = r23.m5690getTextAligne0LSkKk()
        Lda:
            r12 = r1
            androidx.compose.ui.text.style.TextDirection$Companion r1 = androidx.compose.ui.text.style.TextDirection.Companion
            int r1 = r1.m6207getUnspecifieds_7Xco()
            boolean r1 = androidx.compose.ui.text.style.TextDirection.m6198equalsimpl0(r2, r1)
            if (r1 != 0) goto Le9
            r13 = r2
            goto Lee
        Le9:
            int r1 = r23.m5692getTextDirections_7Xco()
            r13 = r1
        Lee:
            androidx.compose.ui.text.PlatformParagraphStyle r17 = mergePlatformStyle(r0, r4)
            if (r5 != 0) goto Lfb
            androidx.compose.ui.text.style.LineHeightStyle r1 = r23.getLineHeightStyle()
            r18 = r1
            goto Lfd
        Lfb:
            r18 = r5
        Lfd:
            androidx.compose.ui.text.style.LineBreak$Companion r1 = androidx.compose.ui.text.style.LineBreak.Companion
            int r1 = r1.m6121getUnspecifiedrAG3T2k()
            boolean r1 = androidx.compose.ui.text.style.LineBreak.m6107equalsimpl0(r6, r1)
            if (r1 != 0) goto L10c
            r19 = r6
            goto L112
        L10c:
            int r1 = r23.m5687getLineBreakrAG3T2k()
            r19 = r1
        L112:
            androidx.compose.ui.text.style.Hyphens$Companion r1 = androidx.compose.ui.text.style.Hyphens.Companion
            int r1 = r1.m6100getUnspecifiedvmbZdU8()
            boolean r1 = androidx.compose.ui.text.style.Hyphens.m6094equalsimpl0(r7, r1)
            if (r1 != 0) goto L121
            r20 = r7
            goto L127
        L121:
            int r1 = r23.m5685getHyphensvmbZdU8()
            r20 = r1
        L127:
            if (r8 != 0) goto L130
            androidx.compose.ui.text.style.TextMotion r0 = r23.getTextMotion()
            r21 = r0
            goto L132
        L130:
            r21 = r8
        L132:
            androidx.compose.ui.text.ParagraphStyle r0 = new androidx.compose.ui.text.ParagraphStyle
            r22 = 0
            r11 = r0
            r11.<init>(r12, r13, r14, r16, r17, r18, r19, r20, r21, r22)
        L13a:
            return r0
    }

    public static final androidx.compose.ui.text.ParagraphStyle lerp(androidx.compose.ui.text.ParagraphStyle r13, androidx.compose.ui.text.ParagraphStyle r14, float r15) {
            androidx.compose.ui.text.ParagraphStyle r12 = new androidx.compose.ui.text.ParagraphStyle
            int r0 = r13.m5690getTextAligne0LSkKk()
            androidx.compose.ui.text.style.TextAlign r0 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r0)
            int r1 = r14.m5690getTextAligne0LSkKk()
            androidx.compose.ui.text.style.TextAlign r1 = androidx.compose.ui.text.style.TextAlign.m6181boximpl(r1)
            java.lang.Object r0 = androidx.compose.ui.text.SpanStyleKt.lerpDiscrete(r0, r1, r15)
            androidx.compose.ui.text.style.TextAlign r0 = (androidx.compose.ui.text.style.TextAlign) r0
            int r1 = r0.m6187unboximpl()
            int r0 = r13.m5692getTextDirections_7Xco()
            androidx.compose.ui.text.style.TextDirection r0 = androidx.compose.ui.text.style.TextDirection.m6195boximpl(r0)
            int r2 = r14.m5692getTextDirections_7Xco()
            androidx.compose.ui.text.style.TextDirection r2 = androidx.compose.ui.text.style.TextDirection.m6195boximpl(r2)
            java.lang.Object r0 = androidx.compose.ui.text.SpanStyleKt.lerpDiscrete(r0, r2, r15)
            androidx.compose.ui.text.style.TextDirection r0 = (androidx.compose.ui.text.style.TextDirection) r0
            int r2 = r0.m6201unboximpl()
            long r3 = r13.m5688getLineHeightXSAIIZE()
            long r5 = r14.m5688getLineHeightXSAIIZE()
            long r3 = androidx.compose.ui.text.SpanStyleKt.m5740lerpTextUnitInheritableC3pnCVY(r3, r5, r15)
            androidx.compose.ui.text.style.TextIndent r0 = r13.getTextIndent()
            if (r0 != 0) goto L4e
            androidx.compose.ui.text.style.TextIndent$Companion r0 = androidx.compose.ui.text.style.TextIndent.Companion
            androidx.compose.ui.text.style.TextIndent r0 = r0.getNone()
        L4e:
            androidx.compose.ui.text.style.TextIndent r5 = r14.getTextIndent()
            if (r5 != 0) goto L5a
            androidx.compose.ui.text.style.TextIndent$Companion r5 = androidx.compose.ui.text.style.TextIndent.Companion
            androidx.compose.ui.text.style.TextIndent r5 = r5.getNone()
        L5a:
            androidx.compose.ui.text.style.TextIndent r5 = androidx.compose.ui.text.style.TextIndentKt.lerp(r0, r5, r15)
            androidx.compose.ui.text.PlatformParagraphStyle r0 = r13.getPlatformStyle()
            androidx.compose.ui.text.PlatformParagraphStyle r6 = r14.getPlatformStyle()
            androidx.compose.ui.text.PlatformParagraphStyle r6 = lerpPlatformStyle(r0, r6, r15)
            androidx.compose.ui.text.style.LineHeightStyle r0 = r13.getLineHeightStyle()
            androidx.compose.ui.text.style.LineHeightStyle r7 = r14.getLineHeightStyle()
            java.lang.Object r0 = androidx.compose.ui.text.SpanStyleKt.lerpDiscrete(r0, r7, r15)
            r7 = r0
            androidx.compose.ui.text.style.LineHeightStyle r7 = (androidx.compose.ui.text.style.LineHeightStyle) r7
            int r0 = r13.m5687getLineBreakrAG3T2k()
            androidx.compose.ui.text.style.LineBreak r0 = androidx.compose.ui.text.style.LineBreak.m6101boximpl(r0)
            int r8 = r14.m5687getLineBreakrAG3T2k()
            androidx.compose.ui.text.style.LineBreak r8 = androidx.compose.ui.text.style.LineBreak.m6101boximpl(r8)
            java.lang.Object r0 = androidx.compose.ui.text.SpanStyleKt.lerpDiscrete(r0, r8, r15)
            androidx.compose.ui.text.style.LineBreak r0 = (androidx.compose.ui.text.style.LineBreak) r0
            int r8 = r0.m6113unboximpl()
            int r0 = r13.m5685getHyphensvmbZdU8()
            androidx.compose.ui.text.style.Hyphens r0 = androidx.compose.ui.text.style.Hyphens.m6091boximpl(r0)
            int r9 = r14.m5685getHyphensvmbZdU8()
            androidx.compose.ui.text.style.Hyphens r9 = androidx.compose.ui.text.style.Hyphens.m6091boximpl(r9)
            java.lang.Object r0 = androidx.compose.ui.text.SpanStyleKt.lerpDiscrete(r0, r9, r15)
            androidx.compose.ui.text.style.Hyphens r0 = (androidx.compose.ui.text.style.Hyphens) r0
            int r9 = r0.m6097unboximpl()
            androidx.compose.ui.text.style.TextMotion r13 = r13.getTextMotion()
            androidx.compose.ui.text.style.TextMotion r14 = r14.getTextMotion()
            java.lang.Object r13 = androidx.compose.ui.text.SpanStyleKt.lerpDiscrete(r13, r14, r15)
            r10 = r13
            androidx.compose.ui.text.style.TextMotion r10 = (androidx.compose.ui.text.style.TextMotion) r10
            r11 = 0
            r0 = r12
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r11)
            return r12
    }

    private static final androidx.compose.ui.text.PlatformParagraphStyle lerpPlatformStyle(androidx.compose.ui.text.PlatformParagraphStyle r0, androidx.compose.ui.text.PlatformParagraphStyle r1, float r2) {
            if (r0 != 0) goto L6
            if (r1 != 0) goto L6
            r0 = 0
            return r0
        L6:
            if (r0 != 0) goto Le
            androidx.compose.ui.text.PlatformParagraphStyle$Companion r0 = androidx.compose.ui.text.PlatformParagraphStyle.Companion
            androidx.compose.ui.text.PlatformParagraphStyle r0 = r0.getDefault()
        Le:
            if (r1 != 0) goto L16
            androidx.compose.ui.text.PlatformParagraphStyle$Companion r1 = androidx.compose.ui.text.PlatformParagraphStyle.Companion
            androidx.compose.ui.text.PlatformParagraphStyle r1 = r1.getDefault()
        L16:
            androidx.compose.ui.text.PlatformParagraphStyle r0 = androidx.compose.ui.text.AndroidTextStyle_androidKt.lerp(r0, r1, r2)
            return r0
    }

    private static final androidx.compose.ui.text.PlatformParagraphStyle mergePlatformStyle(androidx.compose.ui.text.ParagraphStyle r1, androidx.compose.ui.text.PlatformParagraphStyle r2) {
            androidx.compose.ui.text.PlatformParagraphStyle r0 = r1.getPlatformStyle()
            if (r0 != 0) goto L7
            return r2
        L7:
            if (r2 != 0) goto Le
            androidx.compose.ui.text.PlatformParagraphStyle r1 = r1.getPlatformStyle()
            return r1
        Le:
            androidx.compose.ui.text.PlatformParagraphStyle r1 = r1.getPlatformStyle()
            androidx.compose.ui.text.PlatformParagraphStyle r1 = r1.merge(r2)
            return r1
    }

    public static final androidx.compose.ui.text.ParagraphStyle resolveParagraphStyleDefaults(androidx.compose.ui.text.ParagraphStyle r13, androidx.compose.ui.unit.LayoutDirection r14) {
            androidx.compose.ui.text.ParagraphStyle r12 = new androidx.compose.ui.text.ParagraphStyle
            int r0 = r13.m5690getTextAligne0LSkKk()
            androidx.compose.ui.text.style.TextAlign$Companion r1 = androidx.compose.ui.text.style.TextAlign.Companion
            int r1 = r1.m6194getUnspecifiede0LSkKk()
            boolean r0 = androidx.compose.ui.text.style.TextAlign.m6184equalsimpl0(r0, r1)
            if (r0 == 0) goto L19
            androidx.compose.ui.text.style.TextAlign$Companion r0 = androidx.compose.ui.text.style.TextAlign.Companion
            int r0 = r0.m6193getStarte0LSkKk()
            goto L1d
        L19:
            int r0 = r13.m5690getTextAligne0LSkKk()
        L1d:
            r1 = r0
            int r0 = r13.m5692getTextDirections_7Xco()
            int r2 = androidx.compose.ui.text.TextStyleKt.m5830resolveTextDirectionIhaHGbI(r14, r0)
            long r3 = r13.m5688getLineHeightXSAIIZE()
            boolean r14 = androidx.compose.ui.unit.TextUnitKt.m6510isUnspecifiedR2X_6o(r3)
            if (r14 == 0) goto L33
            long r3 = androidx.compose.ui.text.ParagraphStyleKt.DefaultLineHeight
            goto L37
        L33:
            long r3 = r13.m5688getLineHeightXSAIIZE()
        L37:
            androidx.compose.ui.text.style.TextIndent r14 = r13.getTextIndent()
            if (r14 != 0) goto L43
            androidx.compose.ui.text.style.TextIndent$Companion r14 = androidx.compose.ui.text.style.TextIndent.Companion
            androidx.compose.ui.text.style.TextIndent r14 = r14.getNone()
        L43:
            r5 = r14
            androidx.compose.ui.text.PlatformParagraphStyle r6 = r13.getPlatformStyle()
            androidx.compose.ui.text.style.LineHeightStyle r7 = r13.getLineHeightStyle()
            int r14 = r13.m5687getLineBreakrAG3T2k()
            androidx.compose.ui.text.style.LineBreak$Companion r0 = androidx.compose.ui.text.style.LineBreak.Companion
            int r0 = r0.m6121getUnspecifiedrAG3T2k()
            boolean r14 = androidx.compose.ui.text.style.LineBreak.m6107equalsimpl0(r14, r0)
            if (r14 == 0) goto L63
            androidx.compose.ui.text.style.LineBreak$Companion r14 = androidx.compose.ui.text.style.LineBreak.Companion
            int r14 = r14.m6120getSimplerAG3T2k()
            goto L67
        L63:
            int r14 = r13.m5687getLineBreakrAG3T2k()
        L67:
            r8 = r14
            int r14 = r13.m5685getHyphensvmbZdU8()
            androidx.compose.ui.text.style.Hyphens$Companion r0 = androidx.compose.ui.text.style.Hyphens.Companion
            int r0 = r0.m6100getUnspecifiedvmbZdU8()
            boolean r14 = androidx.compose.ui.text.style.Hyphens.m6094equalsimpl0(r14, r0)
            if (r14 == 0) goto L7f
            androidx.compose.ui.text.style.Hyphens$Companion r14 = androidx.compose.ui.text.style.Hyphens.Companion
            int r14 = r14.m6099getNonevmbZdU8()
            goto L83
        L7f:
            int r14 = r13.m5685getHyphensvmbZdU8()
        L83:
            r9 = r14
            androidx.compose.ui.text.style.TextMotion r13 = r13.getTextMotion()
            if (r13 != 0) goto L90
            androidx.compose.ui.text.style.TextMotion$Companion r13 = androidx.compose.ui.text.style.TextMotion.Companion
            androidx.compose.ui.text.style.TextMotion r13 = r13.getStatic()
        L90:
            r10 = r13
            r11 = 0
            r0 = r12
            r0.<init>(r1, r2, r3, r5, r6, r7, r8, r9, r10, r11)
            return r12
    }
}
