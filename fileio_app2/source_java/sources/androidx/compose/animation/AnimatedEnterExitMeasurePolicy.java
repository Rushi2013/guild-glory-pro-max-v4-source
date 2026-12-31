package androidx.compose.animation;
/* compiled from: AnimatedVisibility.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\r\u001a\u00020\u000e*\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\"\u0010\u0014\u001a\u00020\u000e*\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0015\u001a\u00020\u000eH\u0016J,\u0010\u0016\u001a\u00020\u0017*\u00020\u00182\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00190\u00112\u0006\u0010\u001a\u001a\u00020\u001bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\"\u0010\u001e\u001a\u00020\u000e*\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\"\u0010\u001f\u001a\u00020\u000e*\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0015\u001a\u00020\u000eH\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, d2 = {"Landroidx/compose/animation/AnimatedEnterExitMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "scope", "Landroidx/compose/animation/AnimatedVisibilityScopeImpl;", "(Landroidx/compose/animation/AnimatedVisibilityScopeImpl;)V", "hasLookaheadOccurred", "", "getHasLookaheadOccurred", "()Z", "setHasLookaheadOccurred", "(Z)V", "getScope", "()Landroidx/compose/animation/AnimatedVisibilityScopeImpl;", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AnimatedEnterExitMeasurePolicy implements androidx.compose.ui.layout.MeasurePolicy {
    private boolean hasLookaheadOccurred;
    private final androidx.compose.animation.AnimatedVisibilityScopeImpl scope;

    public AnimatedEnterExitMeasurePolicy(androidx.compose.animation.AnimatedVisibilityScopeImpl r1) {
            r0 = this;
            r0.<init>()
            r0.scope = r1
            return
    }

    public final boolean getHasLookaheadOccurred() {
            r1 = this;
            boolean r0 = r1.hasLookaheadOccurred
            return r0
    }

    public final androidx.compose.animation.AnimatedVisibilityScopeImpl getScope() {
            r1 = this;
            androidx.compose.animation.AnimatedVisibilityScopeImpl r0 = r1.scope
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
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo38measure3p2s80s(androidx.compose.ui.layout.MeasureScope r11, java.util.List<? extends androidx.compose.ui.layout.Measurable> r12, long r13) {
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r12.size()
            r0.<init>(r1)
            int r1 = r12.size()
            r2 = 0
            r3 = r2
        Lf:
            if (r3 >= r1) goto L24
            java.lang.Object r4 = r12.get(r3)
            r5 = r0
            java.util.Collection r5 = (java.util.Collection) r5
            androidx.compose.ui.layout.Measurable r4 = (androidx.compose.ui.layout.Measurable) r4
            androidx.compose.ui.layout.Placeable r4 = r4.mo5175measureBRTryo0(r13)
            r5.add(r4)
            int r3 = r3 + 1
            goto Lf
        L24:
            java.util.List r0 = (java.util.List) r0
            boolean r12 = r0.isEmpty()
            r13 = 0
            r14 = 1
            if (r12 == 0) goto L30
            r12 = r13
            goto L56
        L30:
            java.lang.Object r12 = r0.get(r2)
            r1 = r12
            androidx.compose.ui.layout.Placeable r1 = (androidx.compose.ui.layout.Placeable) r1
            int r1 = r1.getWidth()
            int r3 = kotlin.collections.CollectionsKt.getLastIndex(r0)
            if (r14 > r3) goto L56
            r4 = r14
        L42:
            java.lang.Object r5 = r0.get(r4)
            r6 = r5
            androidx.compose.ui.layout.Placeable r6 = (androidx.compose.ui.layout.Placeable) r6
            int r6 = r6.getWidth()
            if (r1 >= r6) goto L51
            r12 = r5
            r1 = r6
        L51:
            if (r4 == r3) goto L56
            int r4 = r4 + 1
            goto L42
        L56:
            androidx.compose.ui.layout.Placeable r12 = (androidx.compose.ui.layout.Placeable) r12
            if (r12 == 0) goto L60
            int r12 = r12.getWidth()
            r4 = r12
            goto L61
        L60:
            r4 = r2
        L61:
            boolean r12 = r0.isEmpty()
            if (r12 == 0) goto L68
            goto L8f
        L68:
            java.lang.Object r12 = r0.get(r2)
            r13 = r12
            androidx.compose.ui.layout.Placeable r13 = (androidx.compose.ui.layout.Placeable) r13
            int r13 = r13.getHeight()
            int r1 = kotlin.collections.CollectionsKt.getLastIndex(r0)
            if (r14 > r1) goto L8e
            r3 = r14
        L7a:
            java.lang.Object r5 = r0.get(r3)
            r6 = r5
            androidx.compose.ui.layout.Placeable r6 = (androidx.compose.ui.layout.Placeable) r6
            int r6 = r6.getHeight()
            if (r13 >= r6) goto L89
            r12 = r5
            r13 = r6
        L89:
            if (r3 == r1) goto L8e
            int r3 = r3 + 1
            goto L7a
        L8e:
            r13 = r12
        L8f:
            androidx.compose.ui.layout.Placeable r13 = (androidx.compose.ui.layout.Placeable) r13
            if (r13 == 0) goto L97
            int r2 = r13.getHeight()
        L97:
            r5 = r2
            boolean r12 = r11.isLookingAhead()
            if (r12 == 0) goto Lb2
            r10.hasLookaheadOccurred = r14
            androidx.compose.animation.AnimatedVisibilityScopeImpl r12 = r10.scope
            androidx.compose.runtime.MutableState r12 = r12.getTargetSize$animation_release()
            long r13 = androidx.compose.ui.unit.IntSizeKt.IntSize(r4, r5)
            androidx.compose.ui.unit.IntSize r13 = androidx.compose.ui.unit.IntSize.m6461boximpl(r13)
            r12.setValue(r13)
            goto Lc7
        Lb2:
            boolean r12 = r10.hasLookaheadOccurred
            if (r12 != 0) goto Lc7
            androidx.compose.animation.AnimatedVisibilityScopeImpl r12 = r10.scope
            androidx.compose.runtime.MutableState r12 = r12.getTargetSize$animation_release()
            long r13 = androidx.compose.ui.unit.IntSizeKt.IntSize(r4, r5)
            androidx.compose.ui.unit.IntSize r13 = androidx.compose.ui.unit.IntSize.m6461boximpl(r13)
            r12.setValue(r13)
        Lc7:
            androidx.compose.animation.AnimatedEnterExitMeasurePolicy$measure$1 r12 = new androidx.compose.animation.AnimatedEnterExitMeasurePolicy$measure$1
            r12.<init>(r0)
            r7 = r12
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r8 = 4
            r9 = 0
            r6 = 0
            r3 = r11
            androidx.compose.ui.layout.MeasureResult r11 = androidx.compose.ui.layout.MeasureScope.layout$default(r3, r4, r5, r6, r7, r8, r9)
            return r11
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

    public final void setHasLookaheadOccurred(boolean r1) {
            r0 = this;
            r0.hasLookaheadOccurred = r1
            return
    }
}
