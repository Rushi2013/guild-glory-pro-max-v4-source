package androidx.compose.material3;
/* compiled from: NavigationItem.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\fJ\"\u0010\u0017\u001a\u00020\u0018*\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\u0018H\u0016J,\u0010\u001e\u001a\u00020\u001f*\u00020 2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020!0\u001b2\u0006\u0010\"\u001a\u00020#H\u0016ø\u0001\u0000¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\n\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0019\u0010\t\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0015\u0010\u0012R\u0019\u0010\u000b\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0016\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006&"}, d2 = {"Landroidx/compose/material3/TopIconOrIconOnlyMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "hasLabel", "", "animationProgress", "Lkotlin/Function0;", "", "indicatorHorizontalPadding", "Landroidx/compose/ui/unit/Dp;", "indicatorVerticalPadding", "indicatorToLabelVerticalPadding", "topIconItemVerticalPadding", "(ZLkotlin/jvm/functions/Function0;FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAnimationProgress", "()Lkotlin/jvm/functions/Function0;", "getHasLabel", "()Z", "getIndicatorHorizontalPadding-D9Ej5fM", "()F", "F", "getIndicatorToLabelVerticalPadding-D9Ej5fM", "getIndicatorVerticalPadding-D9Ej5fM", "getTopIconItemVerticalPadding-D9Ej5fM", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TopIconOrIconOnlyMeasurePolicy implements androidx.compose.ui.layout.MeasurePolicy {
    private final kotlin.jvm.functions.Function0<java.lang.Float> animationProgress;
    private final boolean hasLabel;
    private final float indicatorHorizontalPadding;
    private final float indicatorToLabelVerticalPadding;
    private final float indicatorVerticalPadding;
    private final float topIconItemVerticalPadding;

    private TopIconOrIconOnlyMeasurePolicy(boolean r1, kotlin.jvm.functions.Function0<java.lang.Float> r2, float r3, float r4, float r5, float r6) {
            r0 = this;
            r0.<init>()
            r0.hasLabel = r1
            r0.animationProgress = r2
            r0.indicatorHorizontalPadding = r3
            r0.indicatorVerticalPadding = r4
            r0.indicatorToLabelVerticalPadding = r5
            r0.topIconItemVerticalPadding = r6
            return
    }

    public /* synthetic */ TopIconOrIconOnlyMeasurePolicy(boolean r1, kotlin.jvm.functions.Function0 r2, float r3, float r4, float r5, float r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public final kotlin.jvm.functions.Function0<java.lang.Float> getAnimationProgress() {
            r1 = this;
            kotlin.jvm.functions.Function0<java.lang.Float> r0 = r1.animationProgress
            return r0
    }

    public final boolean getHasLabel() {
            r1 = this;
            boolean r0 = r1.hasLabel
            return r0
    }

    /* renamed from: getIndicatorHorizontalPadding-D9Ej5fM  reason: not valid java name */
    public final float m2545getIndicatorHorizontalPaddingD9Ej5fM() {
            r1 = this;
            float r0 = r1.indicatorHorizontalPadding
            return r0
    }

    /* renamed from: getIndicatorToLabelVerticalPadding-D9Ej5fM  reason: not valid java name */
    public final float m2546getIndicatorToLabelVerticalPaddingD9Ej5fM() {
            r1 = this;
            float r0 = r1.indicatorToLabelVerticalPadding
            return r0
    }

    /* renamed from: getIndicatorVerticalPadding-D9Ej5fM  reason: not valid java name */
    public final float m2547getIndicatorVerticalPaddingD9Ej5fM() {
            r1 = this;
            float r0 = r1.indicatorVerticalPadding
            return r0
    }

    /* renamed from: getTopIconItemVerticalPadding-D9Ej5fM  reason: not valid java name */
    public final float m2548getTopIconItemVerticalPaddingD9Ej5fM() {
            r1 = this;
            float r0 = r1.topIconItemVerticalPadding
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r8, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r9, int r10) {
            r7 = this;
            int r0 = r9.size()
            r1 = 0
            r2 = r1
        L6:
            if (r2 >= r0) goto L6b
            java.lang.Object r3 = r9.get(r2)
            androidx.compose.ui.layout.IntrinsicMeasurable r3 = (androidx.compose.ui.layout.IntrinsicMeasurable) r3
            java.lang.Object r4 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r3)
            java.lang.String r5 = "icon"
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L68
            int r0 = r3.maxIntrinsicHeight(r10)
            int r2 = r9.size()
            r3 = r1
        L23:
            if (r3 >= r2) goto L3c
            java.lang.Object r4 = r9.get(r3)
            r5 = r4
            androidx.compose.ui.layout.IntrinsicMeasurable r5 = (androidx.compose.ui.layout.IntrinsicMeasurable) r5
            java.lang.Object r5 = androidx.compose.material3.internal.TextFieldImplKt.getLayoutId(r5)
            java.lang.String r6 = "label"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r5 == 0) goto L39
            goto L3d
        L39:
            int r3 = r3 + 1
            goto L23
        L3c:
            r4 = 0
        L3d:
            androidx.compose.ui.layout.IntrinsicMeasurable r4 = (androidx.compose.ui.layout.IntrinsicMeasurable) r4
            if (r4 == 0) goto L45
            int r1 = r4.maxIntrinsicHeight(r10)
        L45:
            float r9 = r7.topIconItemVerticalPadding
            r10 = 2
            float r10 = (float) r10
            float r9 = r9 * r10
            float r9 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
            float r2 = r7.indicatorVerticalPadding
            float r2 = r2 * r10
            float r10 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            float r9 = r9 + r10
            float r9 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
            float r10 = r7.indicatorToLabelVerticalPadding
            float r9 = r9 + r10
            float r9 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
            int r8 = r8.mo367roundToPx0680j_4(r9)
            int r0 = r0 + r1
            int r0 = r0 + r8
            return r0
        L68:
            int r2 = r2 + 1
            goto L6
        L6b:
            java.util.NoSuchElementException r8 = new java.util.NoSuchElementException
            java.lang.String r9 = "Collection contains no element matching the predicate."
            r8.<init>(r9)
            throw r8
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo38measure3p2s80s(androidx.compose.ui.layout.MeasureScope r19, java.util.List<? extends androidx.compose.ui.layout.Measurable> r20, long r21) {
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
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
            r4 = r21
            long r12 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r4, r6, r7, r8, r9, r10, r11)
            int r4 = r20.size()
            r5 = 0
            r6 = r5
        L25:
            java.lang.String r7 = "Collection contains no element matching the predicate."
            if (r6 >= r4) goto L148
            java.lang.Object r8 = r2.get(r6)
            androidx.compose.ui.layout.Measurable r8 = (androidx.compose.ui.layout.Measurable) r8
            java.lang.Object r9 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r8)
            java.lang.String r10 = "icon"
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r10)
            if (r9 == 0) goto L144
            float r4 = r0.indicatorHorizontalPadding
            r6 = 2
            float r6 = (float) r6
            float r4 = r4 * r6
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
            int r4 = r1.mo367roundToPx0680j_4(r4)
            int r4 = -r4
            float r9 = r0.indicatorVerticalPadding
            float r9 = r9 * r6
            float r9 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
            int r9 = r1.mo367roundToPx0680j_4(r9)
            int r9 = -r9
            long r9 = androidx.compose.ui.unit.ConstraintsKt.m6271offsetNN6EwU(r12, r4, r9)
            androidx.compose.ui.layout.Placeable r4 = r8.mo5175measureBRTryo0(r9)
            int r8 = r4.getWidth()
            float r9 = r0.indicatorHorizontalPadding
            float r9 = r9 * r6
            float r9 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
            int r9 = r1.mo367roundToPx0680j_4(r9)
            int r8 = r8 + r9
            int r9 = r4.getHeight()
            float r10 = r0.indicatorVerticalPadding
            float r10 = r10 * r6
            float r6 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r10)
            int r6 = r1.mo367roundToPx0680j_4(r6)
            int r9 = r9 + r6
            float r6 = (float) r8
            float r6 = r6 * r3
            int r3 = kotlin.math.MathKt.roundToInt(r6)
            int r6 = r20.size()
            r10 = r5
        L88:
            if (r10 >= r6) goto L13e
            java.lang.Object r11 = r2.get(r10)
            androidx.compose.ui.layout.Measurable r11 = (androidx.compose.ui.layout.Measurable) r11
            java.lang.Object r14 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r11)
            java.lang.String r15 = "indicatorRipple"
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r15)
            if (r14 == 0) goto L13a
            androidx.compose.ui.unit.Constraints$Companion r6 = androidx.compose.ui.unit.Constraints.Companion
            long r14 = r6.m6262fixedJhjzzOo(r8, r9)
            long r14 = androidx.compose.ui.unit.ConstraintsKt.m6267constrainN9IONVI(r12, r14)
            androidx.compose.ui.layout.Placeable r6 = r11.mo5175measureBRTryo0(r14)
            int r8 = r20.size()
            r10 = r5
        Laf:
            if (r10 >= r8) goto L134
            java.lang.Object r11 = r2.get(r10)
            androidx.compose.ui.layout.Measurable r11 = (androidx.compose.ui.layout.Measurable) r11
            java.lang.Object r14 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r11)
            java.lang.String r15 = "indicator"
            boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r15)
            if (r14 == 0) goto L130
            androidx.compose.ui.unit.Constraints$Companion r8 = androidx.compose.ui.unit.Constraints.Companion
            long r8 = r8.m6262fixedJhjzzOo(r3, r9)
            long r8 = androidx.compose.ui.unit.ConstraintsKt.m6267constrainN9IONVI(r12, r8)
            androidx.compose.ui.layout.Placeable r8 = r11.mo5175measureBRTryo0(r8)
            boolean r3 = r0.hasLabel
            if (r3 == 0) goto L124
            int r3 = r20.size()
        Ld9:
            if (r5 >= r3) goto L11e
            java.lang.Object r9 = r2.get(r5)
            androidx.compose.ui.layout.Measurable r9 = (androidx.compose.ui.layout.Measurable) r9
            java.lang.Object r10 = androidx.compose.ui.layout.LayoutIdKt.getLayoutId(r9)
            java.lang.String r11 = "label"
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r11)
            if (r10 == 0) goto L11b
            int r2 = r8.getHeight()
            float r3 = r0.indicatorToLabelVerticalPadding
            int r3 = r1.mo367roundToPx0680j_4(r3)
            int r2 = r2 + r3
            int r15 = -r2
            r16 = 1
            r17 = 0
            r14 = 0
            long r2 = androidx.compose.ui.unit.ConstraintsKt.m6272offsetNN6EwU$default(r12, r14, r15, r16, r17)
            androidx.compose.ui.layout.Placeable r2 = r9.mo5175measureBRTryo0(r2)
            float r9 = r0.indicatorToLabelVerticalPadding
            float r10 = r0.indicatorVerticalPadding
            float r11 = r0.topIconItemVerticalPadding
            r1 = r19
            r3 = r4
            r4 = r6
            r5 = r8
            r6 = r21
            r8 = r9
            r9 = r10
            r10 = r11
            androidx.compose.ui.layout.MeasureResult r1 = androidx.compose.material3.NavigationItemKt.m1996access$placeLabelAndTopIconqoqLrGI(r1, r2, r3, r4, r5, r6, r8, r9, r10)
            goto L12f
        L11b:
            int r5 = r5 + 1
            goto Ld9
        L11e:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>(r7)
            throw r1
        L124:
            r1 = r19
            r2 = r4
            r3 = r6
            r4 = r8
            r5 = r21
            androidx.compose.ui.layout.MeasureResult r1 = androidx.compose.material3.NavigationItemKt.m1994access$placeIconX9ElhV4(r1, r2, r3, r4, r5)
        L12f:
            return r1
        L130:
            int r10 = r10 + 1
            goto Laf
        L134:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>(r7)
            throw r1
        L13a:
            int r10 = r10 + 1
            goto L88
        L13e:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>(r7)
            throw r1
        L144:
            int r6 = r6 + 1
            goto L25
        L148:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>(r7)
            throw r1
    }
}
