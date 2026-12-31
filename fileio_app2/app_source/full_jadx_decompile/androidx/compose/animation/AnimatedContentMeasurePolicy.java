package androidx.compose.animation;
/* compiled from: AnimatedContent.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u0007\u001a\u00020\b*\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\bH\u0016J\"\u0010\u000e\u001a\u00020\b*\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\bH\u0016J,\u0010\u0010\u001a\u00020\u0011*\u00020\u00122\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\"\u0010\u0018\u001a\u00020\b*\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\bH\u0016J\"\u0010\u0019\u001a\u00020\b*\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\bH\u0016R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, d2 = {"Landroidx/compose/animation/AnimatedContentMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "rootScope", "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "(Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;)V", "getRootScope", "()Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AnimatedContentMeasurePolicy implements androidx.compose.ui.layout.MeasurePolicy {
    private final androidx.compose.animation.AnimatedContentTransitionScopeImpl<?> rootScope;

    public AnimatedContentMeasurePolicy(androidx.compose.animation.AnimatedContentTransitionScopeImpl<?> r1) {
            r0 = this;
            r0.<init>()
            r0.rootScope = r1
            return
    }

    public final androidx.compose.animation.AnimatedContentTransitionScopeImpl<?> getRootScope() {
            r1 = this;
            androidx.compose.animation.AnimatedContentTransitionScopeImpl<?> r0 = r1.rootScope
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r6, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r7, int r8) {
            r5 = this;
            boolean r6 = r7.isEmpty()
            r0 = 0
            if (r6 == 0) goto L9
            r6 = 0
            goto L3c
        L9:
            java.lang.Object r6 = r7.get(r0)
            androidx.compose.ui.layout.IntrinsicMeasurable r6 = (androidx.compose.ui.layout.IntrinsicMeasurable) r6
            int r6 = r6.maxIntrinsicHeight(r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Comparable r6 = (java.lang.Comparable) r6
            int r1 = kotlin.collections.CollectionsKt.getLastIndex(r7)
            r2 = 1
            if (r2 > r1) goto L3c
        L20:
            java.lang.Object r3 = r7.get(r2)
            androidx.compose.ui.layout.IntrinsicMeasurable r3 = (androidx.compose.ui.layout.IntrinsicMeasurable) r3
            int r3 = r3.maxIntrinsicHeight(r8)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            int r4 = r3.compareTo(r6)
            if (r4 <= 0) goto L37
            r6 = r3
        L37:
            if (r2 == r1) goto L3c
            int r2 = r2 + 1
            goto L20
        L3c:
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L44
            int r0 = r6.intValue()
        L44:
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r6, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r7, int r8) {
            r5 = this;
            boolean r6 = r7.isEmpty()
            r0 = 0
            if (r6 == 0) goto L9
            r6 = 0
            goto L3c
        L9:
            java.lang.Object r6 = r7.get(r0)
            androidx.compose.ui.layout.IntrinsicMeasurable r6 = (androidx.compose.ui.layout.IntrinsicMeasurable) r6
            int r6 = r6.maxIntrinsicWidth(r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Comparable r6 = (java.lang.Comparable) r6
            int r1 = kotlin.collections.CollectionsKt.getLastIndex(r7)
            r2 = 1
            if (r2 > r1) goto L3c
        L20:
            java.lang.Object r3 = r7.get(r2)
            androidx.compose.ui.layout.IntrinsicMeasurable r3 = (androidx.compose.ui.layout.IntrinsicMeasurable) r3
            int r3 = r3.maxIntrinsicWidth(r8)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            int r4 = r3.compareTo(r6)
            if (r4 <= 0) goto L37
            r6 = r3
        L37:
            if (r2 == r1) goto L3c
            int r2 = r2 + 1
            goto L20
        L3c:
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L44
            int r0 = r6.intValue()
        L44:
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s  reason: not valid java name */
    public androidx.compose.ui.layout.MeasureResult mo38measure3p2s80s(androidx.compose.ui.layout.MeasureScope r21, java.util.List<? extends androidx.compose.ui.layout.Measurable> r22, long r23) {
            r20 = this;
            r0 = r20
            r1 = r22
            r2 = r23
            int r4 = r22.size()
            androidx.compose.ui.layout.Placeable[] r5 = new androidx.compose.ui.layout.Placeable[r4]
            androidx.compose.ui.unit.IntSize$Companion r6 = androidx.compose.ui.unit.IntSize.Companion
            long r6 = r6.m6474getZeroYbymL2g()
            int r8 = r22.size()
            r9 = 0
            r10 = r9
        L18:
            r11 = 0
            r12 = 1
            if (r10 >= r8) goto L4d
            java.lang.Object r13 = r1.get(r10)
            androidx.compose.ui.layout.Measurable r13 = (androidx.compose.ui.layout.Measurable) r13
            java.lang.Object r14 = r13.getParentData()
            boolean r15 = r14 instanceof androidx.compose.animation.AnimatedContentTransitionScopeImpl.ChildData
            if (r15 == 0) goto L2d
            r11 = r14
            androidx.compose.animation.AnimatedContentTransitionScopeImpl$ChildData r11 = (androidx.compose.animation.AnimatedContentTransitionScopeImpl.ChildData) r11
        L2d:
            if (r11 == 0) goto L4a
            boolean r11 = r11.isTarget()
            if (r11 != r12) goto L4a
            androidx.compose.ui.layout.Placeable r6 = r13.mo5175measureBRTryo0(r2)
            int r7 = r6.getWidth()
            int r11 = r6.getHeight()
            long r11 = androidx.compose.ui.unit.IntSizeKt.IntSize(r7, r11)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            r5[r10] = r6
            r6 = r11
        L4a:
            int r10 = r10 + 1
            goto L18
        L4d:
            int r8 = r22.size()
            r10 = r9
        L52:
            if (r10 >= r8) goto L67
            java.lang.Object r13 = r1.get(r10)
            androidx.compose.ui.layout.Measurable r13 = (androidx.compose.ui.layout.Measurable) r13
            r14 = r5[r10]
            if (r14 != 0) goto L64
            androidx.compose.ui.layout.Placeable r13 = r13.mo5175measureBRTryo0(r2)
            r5[r10] = r13
        L64:
            int r10 = r10 + 1
            goto L52
        L67:
            boolean r1 = r21.isLookingAhead()
            if (r1 == 0) goto L73
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r6)
        L71:
            r14 = r1
            goto Lb2
        L73:
            if (r4 != 0) goto L77
            r1 = r11
            goto Laa
        L77:
            r1 = r5[r9]
            int r2 = kotlin.collections.ArraysKt.getLastIndex(r5)
            if (r2 != 0) goto L80
            goto Laa
        L80:
            if (r1 == 0) goto L87
            int r3 = r1.getWidth()
            goto L88
        L87:
            r3 = r9
        L88:
            kotlin.ranges.IntRange r8 = new kotlin.ranges.IntRange
            r8.<init>(r12, r2)
            kotlin.collections.IntIterator r2 = r8.iterator()
        L91:
            boolean r8 = r2.hasNext()
            if (r8 == 0) goto Laa
            int r8 = r2.nextInt()
            r8 = r5[r8]
            if (r8 == 0) goto La4
            int r10 = r8.getWidth()
            goto La5
        La4:
            r10 = r9
        La5:
            if (r3 >= r10) goto L91
            r1 = r8
            r3 = r10
            goto L91
        Laa:
            if (r1 == 0) goto Lb1
            int r1 = r1.getWidth()
            goto L71
        Lb1:
            r14 = r9
        Lb2:
            boolean r1 = r21.isLookingAhead()
            if (r1 == 0) goto Lbe
            int r9 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r6)
        Lbc:
            r15 = r9
            goto Lfb
        Lbe:
            if (r4 != 0) goto Lc1
            goto Lf4
        Lc1:
            r11 = r5[r9]
            int r1 = kotlin.collections.ArraysKt.getLastIndex(r5)
            if (r1 != 0) goto Lca
            goto Lf4
        Lca:
            if (r11 == 0) goto Ld1
            int r2 = r11.getHeight()
            goto Ld2
        Ld1:
            r2 = r9
        Ld2:
            kotlin.ranges.IntRange r3 = new kotlin.ranges.IntRange
            r3.<init>(r12, r1)
            kotlin.collections.IntIterator r1 = r3.iterator()
        Ldb:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Lf4
            int r3 = r1.nextInt()
            r3 = r5[r3]
            if (r3 == 0) goto Lee
            int r4 = r3.getHeight()
            goto Lef
        Lee:
            r4 = r9
        Lef:
            if (r2 >= r4) goto Ldb
            r11 = r3
            r2 = r4
            goto Ldb
        Lf4:
            if (r11 == 0) goto Lbc
            int r9 = r11.getHeight()
            goto Lbc
        Lfb:
            boolean r1 = r21.isLookingAhead()
            if (r1 != 0) goto L10a
            androidx.compose.animation.AnimatedContentTransitionScopeImpl<?> r1 = r0.rootScope
            long r2 = androidx.compose.ui.unit.IntSizeKt.IntSize(r14, r15)
            r1.m63setMeasuredSizeozmzZPI$animation_release(r2)
        L10a:
            androidx.compose.animation.AnimatedContentMeasurePolicy$measure$3 r1 = new androidx.compose.animation.AnimatedContentMeasurePolicy$measure$3
            r1.<init>(r5, r0, r14, r15)
            r17 = r1
            kotlin.jvm.functions.Function1 r17 = (kotlin.jvm.functions.Function1) r17
            r18 = 4
            r19 = 0
            r16 = 0
            r13 = r21
            androidx.compose.ui.layout.MeasureResult r1 = androidx.compose.ui.layout.MeasureScope.layout$default(r13, r14, r15, r16, r17, r18, r19)
            return r1
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r6, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r7, int r8) {
            r5 = this;
            boolean r6 = r7.isEmpty()
            r0 = 0
            if (r6 == 0) goto L9
            r6 = 0
            goto L3c
        L9:
            java.lang.Object r6 = r7.get(r0)
            androidx.compose.ui.layout.IntrinsicMeasurable r6 = (androidx.compose.ui.layout.IntrinsicMeasurable) r6
            int r6 = r6.minIntrinsicHeight(r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Comparable r6 = (java.lang.Comparable) r6
            int r1 = kotlin.collections.CollectionsKt.getLastIndex(r7)
            r2 = 1
            if (r2 > r1) goto L3c
        L20:
            java.lang.Object r3 = r7.get(r2)
            androidx.compose.ui.layout.IntrinsicMeasurable r3 = (androidx.compose.ui.layout.IntrinsicMeasurable) r3
            int r3 = r3.minIntrinsicHeight(r8)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            int r4 = r3.compareTo(r6)
            if (r4 <= 0) goto L37
            r6 = r3
        L37:
            if (r2 == r1) goto L3c
            int r2 = r2 + 1
            goto L20
        L3c:
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L44
            int r0 = r6.intValue()
        L44:
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r6, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r7, int r8) {
            r5 = this;
            boolean r6 = r7.isEmpty()
            r0 = 0
            if (r6 == 0) goto L9
            r6 = 0
            goto L3c
        L9:
            java.lang.Object r6 = r7.get(r0)
            androidx.compose.ui.layout.IntrinsicMeasurable r6 = (androidx.compose.ui.layout.IntrinsicMeasurable) r6
            int r6 = r6.minIntrinsicWidth(r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Comparable r6 = (java.lang.Comparable) r6
            int r1 = kotlin.collections.CollectionsKt.getLastIndex(r7)
            r2 = 1
            if (r2 > r1) goto L3c
        L20:
            java.lang.Object r3 = r7.get(r2)
            androidx.compose.ui.layout.IntrinsicMeasurable r3 = (androidx.compose.ui.layout.IntrinsicMeasurable) r3
            int r3 = r3.minIntrinsicWidth(r8)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            int r4 = r3.compareTo(r6)
            if (r4 <= 0) goto L37
            r6 = r3
        L37:
            if (r2 == r1) goto L3c
            int r2 = r2 + 1
            goto L20
        L3c:
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L44
            int r0 = r6.intValue()
        L44:
            return r0
    }
}
