package androidx.compose.material3;
/* compiled from: NavigationItem.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0002\u0010\tJ\"\u0010\u0011\u001a\u00020\u0012*\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0012H\u0016J\"\u0010\u0018\u001a\u00020\u0012*\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0019\u001a\u00020\u0012H\u0016J,\u0010\u001a\u001a\u00020\u001b*\u00020\u001c2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00152\u0006\u0010\u001e\u001a\u00020\u001fH\u0016ø\u0001\u0000¢\u0006\u0004\b \u0010!R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0019\u0010\b\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\r\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, d2 = {"Landroidx/compose/material3/StartIconMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "animationProgress", "Lkotlin/Function0;", "", "indicatorHorizontalPadding", "Landroidx/compose/ui/unit/Dp;", "indicatorVerticalPadding", "startIconToLabelHorizontalPadding", "(Lkotlin/jvm/functions/Function0;FFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAnimationProgress", "()Lkotlin/jvm/functions/Function0;", "getIndicatorHorizontalPadding-D9Ej5fM", "()F", "F", "getIndicatorVerticalPadding-D9Ej5fM", "getStartIconToLabelHorizontalPadding-D9Ej5fM", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class StartIconMeasurePolicy implements androidx.compose.ui.layout.MeasurePolicy {
    private final kotlin.jvm.functions.Function0<java.lang.Float> animationProgress;
    private final float indicatorHorizontalPadding;
    private final float indicatorVerticalPadding;
    private final float startIconToLabelHorizontalPadding;

    private StartIconMeasurePolicy(kotlin.jvm.functions.Function0<java.lang.Float> r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.animationProgress = r1
            r0.indicatorHorizontalPadding = r2
            r0.indicatorVerticalPadding = r3
            r0.startIconToLabelHorizontalPadding = r4
            return
    }

    public /* synthetic */ StartIconMeasurePolicy(kotlin.jvm.functions.Function0 r1, float r2, float r3, float r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public final kotlin.jvm.functions.Function0<java.lang.Float> getAnimationProgress() {
            r1 = this;
            kotlin.jvm.functions.Function0<java.lang.Float> r0 = r1.animationProgress
            return r0
    }

    /* renamed from: getIndicatorHorizontalPadding-D9Ej5fM  reason: not valid java name */
    public final float m2212getIndicatorHorizontalPaddingD9Ej5fM() {
            r1 = this;
            float r0 = r1.indicatorHorizontalPadding
            return r0
    }

    /* renamed from: getIndicatorVerticalPadding-D9Ej5fM  reason: not valid java name */
    public final float m2213getIndicatorVerticalPaddingD9Ej5fM() {
            r1 = this;
            float r0 = r1.indicatorVerticalPadding
            return r0
    }

    /* renamed from: getStartIconToLabelHorizontalPadding-D9Ej5fM  reason: not valid java name */
    public final float m2214getStartIconToLabelHorizontalPaddingD9Ej5fM() {
            r1 = this;
            float r0 = r1.startIconToLabelHorizontalPadding
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r8, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r9, int r10) {
            r7 = this;
            int r0 = r9.size()
            r1 = 0
            r2 = r1
        L6:
            java.lang.String r3 = "Collection contains no element matching the predicate."
            if (r2 >= r0) goto L5b
            java.lang.Object r4 = r9.get(r2)
            androidx.compose.ui.layout.IntrinsicMeasurable r4 = (androidx.compose.ui.layout.IntrinsicMeasurable) r4
            java.lang.Object r5 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r4)
            java.lang.String r6 = "icon"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 == 0) goto L58
            int r0 = r4.maxIntrinsicHeight(r10)
            int r2 = r9.size()
        L24:
            if (r1 >= r2) goto L52
            java.lang.Object r4 = r9.get(r1)
            androidx.compose.ui.layout.IntrinsicMeasurable r4 = (androidx.compose.ui.layout.IntrinsicMeasurable) r4
            java.lang.Object r5 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r4)
            java.lang.String r6 = "label"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 == 0) goto L4f
            int r9 = r4.maxIntrinsicHeight(r10)
            float r10 = r7.indicatorVerticalPadding
            r1 = 2
            float r1 = (float) r1
            float r10 = r10 * r1
            float r10 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r10)
            int r8 = r8.mo367roundToPx0680j_4(r10)
            int r9 = java.lang.Math.max(r0, r9)
            int r9 = r9 + r8
            return r9
        L4f:
            int r1 = r1 + 1
            goto L24
        L52:
            java.util.NoSuchElementException r8 = new java.util.NoSuchElementException
            r8.<init>(r3)
            throw r8
        L58:
            int r2 = r2 + 1
            goto L6
        L5b:
            java.util.NoSuchElementException r8 = new java.util.NoSuchElementException
            r8.<init>(r3)
            throw r8
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r8, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r9, int r10) {
            r7 = this;
            int r0 = r9.size()
            r1 = 0
            r2 = r1
        L6:
            java.lang.String r3 = "Collection contains no element matching the predicate."
            if (r2 >= r0) goto L5f
            java.lang.Object r4 = r9.get(r2)
            androidx.compose.ui.layout.IntrinsicMeasurable r4 = (androidx.compose.ui.layout.IntrinsicMeasurable) r4
            java.lang.Object r5 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r4)
            java.lang.String r6 = "icon"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 == 0) goto L5c
            int r0 = r4.maxIntrinsicWidth(r10)
            int r2 = r9.size()
        L24:
            if (r1 >= r2) goto L56
            java.lang.Object r4 = r9.get(r1)
            androidx.compose.ui.layout.IntrinsicMeasurable r4 = (androidx.compose.ui.layout.IntrinsicMeasurable) r4
            java.lang.Object r5 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r4)
            java.lang.String r6 = "label"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 == 0) goto L53
            int r9 = r4.maxIntrinsicWidth(r10)
            float r10 = r7.indicatorHorizontalPadding
            r1 = 2
            float r1 = (float) r1
            float r10 = r10 * r1
            float r10 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r10)
            float r1 = r7.startIconToLabelHorizontalPadding
            float r10 = r10 + r1
            float r10 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r10)
            int r8 = r8.mo367roundToPx0680j_4(r10)
            int r0 = r0 + r9
            int r0 = r0 + r8
            return r0
        L53:
            int r1 = r1 + 1
            goto L24
        L56:
            java.util.NoSuchElementException r8 = new java.util.NoSuchElementException
            r8.<init>(r3)
            throw r8
        L5c:
            int r2 = r2 + 1
            goto L6
        L5f:
            java.util.NoSuchElementException r8 = new java.util.NoSuchElementException
            r8.<init>(r3)
            throw r8
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo38measure3p2s80s(androidx.compose.ui.layout.MeasureScope r18, java.util.List<? extends androidx.compose.ui.layout.Measurable> r19, long r20) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            kotlin.jvm.functions.Function0<java.lang.Float> r3 = r0.animationProgress
            java.lang.Object r3 = r3.invoke()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            r10 = 10
            r11 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r4 = r20
            long r4 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r4, r6, r7, r8, r9, r10, r11)
            float r6 = r0.indicatorHorizontalPadding
            r7 = 2
            float r7 = (float) r7
            float r6 = r6 * r7
            float r6 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r6)
            int r6 = r1.mo367roundToPx0680j_4(r6)
            int r6 = -r6
            float r8 = r0.indicatorVerticalPadding
            float r8 = r8 * r7
            float r8 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r8)
            int r8 = r1.mo367roundToPx0680j_4(r8)
            int r8 = -r8
            long r9 = androidx.compose.ui.unit.ConstraintsKt.m6271offsetNN6EwU(r4, r6, r8)
            int r6 = r19.size()
            r11 = 0
        L42:
            java.lang.String r15 = "Collection contains no element matching the predicate."
            if (r11 >= r6) goto L150
            java.lang.Object r12 = r2.get(r11)
            androidx.compose.ui.layout.Measurable r12 = (androidx.compose.ui.layout.Measurable) r12
            java.lang.Object r13 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r12)
            java.lang.String r14 = "icon"
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r14)
            if (r13 == 0) goto L14c
            androidx.compose.ui.layout.Placeable r6 = r12.mo5175measureBRTryo0(r9)
            int r11 = r19.size()
            r12 = 0
        L61:
            if (r12 >= r11) goto L145
            java.lang.Object r13 = r2.get(r12)
            r14 = r13
            androidx.compose.ui.layout.Measurable r14 = (androidx.compose.ui.layout.Measurable) r14
            java.lang.Object r13 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r14)
            java.lang.String r8 = "label"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r8)
            if (r8 == 0) goto L140
            int r8 = r6.getWidth()
            float r11 = r0.startIconToLabelHorizontalPadding
            int r11 = r1.mo367roundToPx0680j_4(r11)
            int r8 = r8 + r11
            int r11 = -r8
            r13 = 2
            r8 = 0
            r12 = 0
            r16 = r15
            r15 = r14
            r14 = r8
            long r8 = androidx.compose.ui.unit.ConstraintsKt.m6272offsetNN6EwU$default(r9, r11, r12, r13, r14)
            androidx.compose.ui.layout.Placeable r8 = r15.mo5175measureBRTryo0(r8)
            int r9 = r6.getWidth()
            int r10 = r8.getWidth()
            int r9 = r9 + r10
            float r10 = r0.startIconToLabelHorizontalPadding
            float r11 = r0.indicatorHorizontalPadding
            float r11 = r11 * r7
            float r11 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r11)
            float r10 = r10 + r11
            float r10 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r10)
            int r10 = r1.mo367roundToPx0680j_4(r10)
            int r9 = r9 + r10
            int r10 = r6.getHeight()
            int r11 = r8.getHeight()
            int r10 = java.lang.Math.max(r10, r11)
            float r11 = r0.indicatorVerticalPadding
            float r11 = r11 * r7
            float r7 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r11)
            int r7 = r1.mo367roundToPx0680j_4(r7)
            int r10 = r10 + r7
            float r7 = (float) r9
            float r7 = r7 * r3
            int r3 = kotlin.math.MathKt.roundToInt(r7)
            int r7 = r19.size()
            r11 = 0
        Ld0:
            if (r11 >= r7) goto L138
            java.lang.Object r12 = r2.get(r11)
            androidx.compose.ui.layout.Measurable r12 = (androidx.compose.ui.layout.Measurable) r12
            java.lang.Object r13 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r12)
            java.lang.String r14 = "indicatorRipple"
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r14)
            if (r13 == 0) goto L133
            androidx.compose.ui.unit.Constraints$Companion r7 = androidx.compose.ui.unit.Constraints.Companion
            long r13 = r7.m6262fixedJhjzzOo(r9, r10)
            long r13 = androidx.compose.ui.unit.ConstraintsKt.m6267constrainN9IONVI(r4, r13)
            androidx.compose.ui.layout.Placeable r7 = r12.mo5175measureBRTryo0(r13)
            int r9 = r19.size()
            r11 = 0
        Lf7:
            if (r11 >= r9) goto L12b
            java.lang.Object r12 = r2.get(r11)
            androidx.compose.ui.layout.Measurable r12 = (androidx.compose.ui.layout.Measurable) r12
            java.lang.Object r13 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r12)
            java.lang.String r14 = "indicator"
            boolean r13 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r14)
            if (r13 == 0) goto L128
            androidx.compose.ui.unit.Constraints$Companion r2 = androidx.compose.ui.unit.Constraints.Companion
            long r2 = r2.m6262fixedJhjzzOo(r3, r10)
            long r2 = androidx.compose.ui.unit.ConstraintsKt.m6267constrainN9IONVI(r4, r2)
            androidx.compose.ui.layout.Placeable r5 = r12.mo5175measureBRTryo0(r2)
            float r9 = r0.startIconToLabelHorizontalPadding
            r1 = r18
            r2 = r8
            r3 = r6
            r4 = r7
            r6 = r20
            r8 = r9
            androidx.compose.ui.layout.MeasureResult r1 = androidx.compose.material3.NavigationItemKt.m1995access$placeLabelAndStartIconnru01g4(r1, r2, r3, r4, r5, r6, r8)
            return r1
        L128:
            int r11 = r11 + 1
            goto Lf7
        L12b:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r13 = r16
            r1.<init>(r13)
            throw r1
        L133:
            r13 = r16
            int r11 = r11 + 1
            goto Ld0
        L138:
            r13 = r16
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>(r13)
            throw r1
        L140:
            r13 = r15
            int r12 = r12 + 1
            goto L61
        L145:
            r13 = r15
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>(r13)
            throw r1
        L14c:
            int r11 = r11 + 1
            goto L42
        L150:
            r13 = r15
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>(r13)
            throw r1
    }
}
