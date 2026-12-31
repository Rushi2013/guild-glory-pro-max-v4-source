package androidx.compose.foundation.layout;
/* compiled from: AlignmentLine.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a>\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a2\u0010\u0012\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a2\u0010\u0012\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00162\b\b\u0002\u0010\u000b\u001a\u00020\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a*\u0010\u0019\u001a\u00020\u0013*\u00020\u00132\b\b\u0002\u0010\u001a\u001a\u00020\n2\b\b\u0002\u0010\u001b\u001a\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a*\u0010\u0019\u001a\u00020\u0013*\u00020\u00132\b\b\u0002\u0010\u001a\u001a\u00020\u00162\b\b\u0002\u0010\u001b\u001a\u00020\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001f\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, d2 = {"horizontal", "", "Landroidx/compose/ui/layout/AlignmentLine;", "getHorizontal", "(Landroidx/compose/ui/layout/AlignmentLine;)Z", "alignmentLineOffsetMeasure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "alignmentLine", "before", "Landroidx/compose/ui/unit/Dp;", "after", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "alignmentLineOffsetMeasure-tjqqzMA", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/AlignmentLine;FFLandroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "paddingFrom", "Landroidx/compose/ui/Modifier;", "paddingFrom-4j6BHR0", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/layout/AlignmentLine;FF)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/unit/TextUnit;", "paddingFrom-Y_r0B1c", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/layout/AlignmentLine;JJ)Landroidx/compose/ui/Modifier;", "paddingFromBaseline", "top", "bottom", "paddingFromBaseline-VpY3zN4", "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", "paddingFromBaseline-wCyjxdI", "(Landroidx/compose/ui/Modifier;JJ)Landroidx/compose/ui/Modifier;", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AlignmentLineKt {
    /* renamed from: access$alignmentLineOffsetMeasure-tjqqzMA  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.layout.MeasureResult m529access$alignmentLineOffsetMeasuretjqqzMA(androidx.compose.ui.layout.MeasureScope r0, androidx.compose.ui.layout.AlignmentLine r1, float r2, float r3, androidx.compose.ui.layout.Measurable r4, long r5) {
            androidx.compose.ui.layout.MeasureResult r0 = m530alignmentLineOffsetMeasuretjqqzMA(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static final /* synthetic */ boolean access$getHorizontal(androidx.compose.ui.layout.AlignmentLine r0) {
            boolean r0 = getHorizontal(r0)
            return r0
    }

    /* renamed from: alignmentLineOffsetMeasure-tjqqzMA  reason: not valid java name */
    private static final androidx.compose.ui.layout.MeasureResult m530alignmentLineOffsetMeasuretjqqzMA(androidx.compose.ui.layout.MeasureScope r14, androidx.compose.ui.layout.AlignmentLine r15, float r16, float r17, androidx.compose.ui.layout.Measurable r18, long r19) {
            r0 = r14
            r3 = r16
            r1 = r17
            boolean r2 = getHorizontal(r15)
            if (r2 == 0) goto L19
            r10 = 11
            r11 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r4 = r19
            long r4 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r4, r6, r7, r8, r9, r10, r11)
            goto L26
        L19:
            r12 = 14
            r13 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r6 = r19
            long r4 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r6, r8, r9, r10, r11, r12, r13)
        L26:
            r2 = r18
            androidx.compose.ui.layout.Placeable r7 = r2.mo5175measureBRTryo0(r4)
            r2 = r15
            int r4 = r7.get(r15)
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = 0
            if (r4 == r5) goto L37
            goto L38
        L37:
            r4 = r6
        L38:
            boolean r5 = getHorizontal(r15)
            if (r5 == 0) goto L43
            int r5 = r7.getHeight()
            goto L47
        L43:
            int r5 = r7.getWidth()
        L47:
            boolean r8 = getHorizontal(r15)
            if (r8 == 0) goto L52
            int r8 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r19)
            goto L56
        L52:
            int r8 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r19)
        L56:
            androidx.compose.ui.unit.Dp$Companion r9 = androidx.compose.ui.unit.Dp.Companion
            float r9 = r9.m6319getUnspecifiedD9Ej5fM()
            boolean r9 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r3, r9)
            if (r9 != 0) goto L67
            int r9 = r14.mo367roundToPx0680j_4(r3)
            goto L68
        L67:
            r9 = r6
        L68:
            int r9 = r9 - r4
            int r8 = r8 - r5
            int r9 = kotlin.ranges.RangesKt.coerceIn(r9, r6, r8)
            androidx.compose.ui.unit.Dp$Companion r10 = androidx.compose.ui.unit.Dp.Companion
            float r10 = r10.m6319getUnspecifiedD9Ej5fM()
            boolean r10 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r10)
            if (r10 != 0) goto L7f
            int r1 = r14.mo367roundToPx0680j_4(r1)
            goto L80
        L7f:
            r1 = r6
        L80:
            int r1 = r1 - r5
            int r1 = r1 + r4
            int r8 = r8 - r9
            int r6 = kotlin.ranges.RangesKt.coerceIn(r1, r6, r8)
            boolean r1 = getHorizontal(r15)
            if (r1 == 0) goto L92
            int r1 = r7.getWidth()
            goto La0
        L92:
            int r1 = r7.getWidth()
            int r1 = r1 + r9
            int r1 = r1 + r6
            int r4 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r19)
            int r1 = java.lang.Math.max(r1, r4)
        La0:
            r10 = r1
            boolean r1 = getHorizontal(r15)
            if (r1 == 0) goto Lb6
            int r1 = r7.getHeight()
            int r1 = r1 + r9
            int r1 = r1 + r6
            int r4 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r19)
            int r1 = java.lang.Math.max(r1, r4)
            goto Lba
        Lb6:
            int r1 = r7.getHeight()
        Lba:
            r11 = r1
            androidx.compose.foundation.layout.AlignmentLineKt$alignmentLineOffsetMeasure$1 r12 = new androidx.compose.foundation.layout.AlignmentLineKt$alignmentLineOffsetMeasure$1
            r1 = r12
            r2 = r15
            r3 = r16
            r4 = r9
            r5 = r10
            r8 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r1 = r12
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r2 = 4
            r3 = 0
            r4 = 0
            r15 = r10
            r16 = r11
            r17 = r4
            r18 = r1
            r19 = r2
            r20 = r3
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r14, r15, r16, r17, r18, r19, r20)
            return r0
    }

    private static final boolean getHorizontal(androidx.compose.ui.layout.AlignmentLine r0) {
            boolean r0 = r0 instanceof androidx.compose.ui.layout.HorizontalAlignmentLine
            return r0
    }

    /* renamed from: paddingFrom-4j6BHR0  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m531paddingFrom4j6BHR0(androidx.compose.ui.Modifier r7, androidx.compose.ui.layout.AlignmentLine r8, float r9, float r10) {
            androidx.compose.foundation.layout.AlignmentLineOffsetDpElement r6 = new androidx.compose.foundation.layout.AlignmentLineOffsetDpElement
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto L10
            androidx.compose.foundation.layout.AlignmentLineKt$paddingFrom-4j6BHR0$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.AlignmentLineKt$paddingFrom-4j6BHR0$$inlined$debugInspectorInfo$1
            r0.<init>(r8, r9, r10)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            r4 = r0
            r5 = 0
            r0 = r6
            r1 = r8
            r2 = r9
            r3 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            androidx.compose.ui.Modifier r7 = r7.then(r6)
            return r7
    }

    /* renamed from: paddingFrom-4j6BHR0$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m532paddingFrom4j6BHR0$default(androidx.compose.ui.Modifier r0, androidx.compose.ui.layout.AlignmentLine r1, float r2, float r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto La
            androidx.compose.ui.unit.Dp$Companion r2 = androidx.compose.ui.unit.Dp.Companion
            float r2 = r2.m6319getUnspecifiedD9Ej5fM()
        La:
            r4 = r4 & 4
            if (r4 == 0) goto L14
            androidx.compose.ui.unit.Dp$Companion r3 = androidx.compose.ui.unit.Dp.Companion
            float r3 = r3.m6319getUnspecifiedD9Ej5fM()
        L14:
            androidx.compose.ui.Modifier r0 = m531paddingFrom4j6BHR0(r0, r1, r2, r3)
            return r0
    }

    /* renamed from: paddingFrom-Y_r0B1c  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m533paddingFromY_r0B1c(androidx.compose.ui.Modifier r9, androidx.compose.ui.layout.AlignmentLine r10, long r11, long r13) {
            androidx.compose.foundation.layout.AlignmentLineOffsetTextUnitElement r8 = new androidx.compose.foundation.layout.AlignmentLineOffsetTextUnitElement
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto L14
            androidx.compose.foundation.layout.AlignmentLineKt$paddingFrom-Y_r0B1c$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.AlignmentLineKt$paddingFrom-Y_r0B1c$$inlined$debugInspectorInfo$1
            r1 = r0
            r2 = r10
            r3 = r11
            r5 = r13
            r1.<init>(r2, r3, r5)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L18
        L14:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L18:
            r6 = r0
            r7 = 0
            r0 = r8
            r1 = r10
            r2 = r11
            r4 = r13
            r0.<init>(r1, r2, r4, r6, r7)
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            androidx.compose.ui.Modifier r9 = r9.then(r8)
            return r9
    }

    /* renamed from: paddingFrom-Y_r0B1c$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m534paddingFromY_r0B1c$default(androidx.compose.ui.Modifier r6, androidx.compose.ui.layout.AlignmentLine r7, long r8, long r10, int r12, java.lang.Object r13) {
            r13 = r12 & 2
            if (r13 == 0) goto La
            androidx.compose.ui.unit.TextUnit$Companion r8 = androidx.compose.ui.unit.TextUnit.Companion
            long r8 = r8.m6503getUnspecifiedXSAIIZE()
        La:
            r2 = r8
            r8 = r12 & 4
            if (r8 == 0) goto L15
            androidx.compose.ui.unit.TextUnit$Companion r8 = androidx.compose.ui.unit.TextUnit.Companion
            long r10 = r8.m6503getUnspecifiedXSAIIZE()
        L15:
            r4 = r10
            r0 = r6
            r1 = r7
            androidx.compose.ui.Modifier r6 = m533paddingFromY_r0B1c(r0, r1, r2, r4)
            return r6
    }

    /* renamed from: paddingFromBaseline-VpY3zN4  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m535paddingFromBaselineVpY3zN4(androidx.compose.ui.Modifier r7, float r8, float r9) {
            androidx.compose.ui.unit.Dp$Companion r0 = androidx.compose.ui.unit.Dp.Companion
            float r0 = r0.m6319getUnspecifiedD9Ej5fM()
            boolean r0 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r8, r0)
            if (r0 != 0) goto L21
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            r1 = r0
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.ui.layout.HorizontalAlignmentLine r0 = androidx.compose.ui.layout.AlignmentLineKt.getFirstBaseline()
            r2 = r0
            androidx.compose.ui.layout.AlignmentLine r2 = (androidx.compose.ui.layout.AlignmentLine) r2
            r5 = 4
            r6 = 0
            r4 = 0
            r3 = r8
            androidx.compose.ui.Modifier r8 = m532paddingFrom4j6BHR0$default(r1, r2, r3, r4, r5, r6)
            goto L25
        L21:
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
        L25:
            androidx.compose.ui.Modifier r7 = r7.then(r8)
            androidx.compose.ui.unit.Dp$Companion r8 = androidx.compose.ui.unit.Dp.Companion
            float r8 = r8.m6319getUnspecifiedD9Ej5fM()
            boolean r8 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r9, r8)
            if (r8 != 0) goto L4a
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            r0 = r8
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.layout.HorizontalAlignmentLine r8 = androidx.compose.ui.layout.AlignmentLineKt.getLastBaseline()
            r1 = r8
            androidx.compose.ui.layout.AlignmentLine r1 = (androidx.compose.ui.layout.AlignmentLine) r1
            r4 = 2
            r5 = 0
            r2 = 0
            r3 = r9
            androidx.compose.ui.Modifier r8 = m532paddingFrom4j6BHR0$default(r0, r1, r2, r3, r4, r5)
            goto L4e
        L4a:
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
        L4e:
            androidx.compose.ui.Modifier r7 = r7.then(r8)
            return r7
    }

    /* renamed from: paddingFromBaseline-VpY3zN4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m536paddingFromBaselineVpY3zN4$default(androidx.compose.ui.Modifier r0, float r1, float r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto La
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r1 = r1.m6319getUnspecifiedD9Ej5fM()
        La:
            r3 = r3 & 2
            if (r3 == 0) goto L14
            androidx.compose.ui.unit.Dp$Companion r2 = androidx.compose.ui.unit.Dp.Companion
            float r2 = r2.m6319getUnspecifiedD9Ej5fM()
        L14:
            androidx.compose.ui.Modifier r0 = m535paddingFromBaselineVpY3zN4(r0, r1, r2)
            return r0
    }

    /* renamed from: paddingFromBaseline-wCyjxdI  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m537paddingFromBaselinewCyjxdI(androidx.compose.ui.Modifier r9, long r10, long r12) {
            boolean r0 = androidx.compose.ui.unit.TextUnitKt.m6510isUnspecifiedR2X_6o(r10)
            if (r0 != 0) goto L1c
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            r1 = r0
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.ui.layout.HorizontalAlignmentLine r0 = androidx.compose.ui.layout.AlignmentLineKt.getFirstBaseline()
            r2 = r0
            androidx.compose.ui.layout.AlignmentLine r2 = (androidx.compose.ui.layout.AlignmentLine) r2
            r7 = 4
            r8 = 0
            r5 = 0
            r3 = r10
            androidx.compose.ui.Modifier r10 = m534paddingFromY_r0B1c$default(r1, r2, r3, r5, r7, r8)
            goto L20
        L1c:
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r10 = (androidx.compose.ui.Modifier) r10
        L20:
            androidx.compose.ui.Modifier r9 = r9.then(r10)
            boolean r10 = androidx.compose.ui.unit.TextUnitKt.m6510isUnspecifiedR2X_6o(r12)
            if (r10 != 0) goto L40
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            r0 = r10
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.layout.HorizontalAlignmentLine r10 = androidx.compose.ui.layout.AlignmentLineKt.getLastBaseline()
            r1 = r10
            androidx.compose.ui.layout.AlignmentLine r1 = (androidx.compose.ui.layout.AlignmentLine) r1
            r6 = 2
            r7 = 0
            r2 = 0
            r4 = r12
            androidx.compose.ui.Modifier r10 = m534paddingFromY_r0B1c$default(r0, r1, r2, r4, r6, r7)
            goto L44
        L40:
            androidx.compose.ui.Modifier$Companion r10 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r10 = (androidx.compose.ui.Modifier) r10
        L44:
            androidx.compose.ui.Modifier r9 = r9.then(r10)
            return r9
    }

    /* renamed from: paddingFromBaseline-wCyjxdI$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m538paddingFromBaselinewCyjxdI$default(androidx.compose.ui.Modifier r0, long r1, long r3, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto La
            androidx.compose.ui.unit.TextUnit$Companion r1 = androidx.compose.ui.unit.TextUnit.Companion
            long r1 = r1.m6503getUnspecifiedXSAIIZE()
        La:
            r5 = r5 & 2
            if (r5 == 0) goto L14
            androidx.compose.ui.unit.TextUnit$Companion r3 = androidx.compose.ui.unit.TextUnit.Companion
            long r3 = r3.m6503getUnspecifiedXSAIIZE()
        L14:
            androidx.compose.ui.Modifier r0 = m537paddingFromBaselinewCyjxdI(r0, r1, r3)
            return r0
    }
}
