package androidx.compose.foundation.layout;
/* compiled from: BoxWithConstraints.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u0015\u001a\u00020\u0004HÂ\u0003J\u0016\u0010\u0016\u001a\u00020\u0006HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\tJ'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001J\u0015\u0010#\u001a\u00020$*\u00020$2\u0006\u0010%\u001a\u00020&H\u0097\u0001J\r\u0010'\u001a\u00020$*\u00020$H\u0097\u0001R\u001c\u0010\u0005\u001a\u00020\u0006X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\f8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\f8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0011\u001a\u00020\f8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\f8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006("}, d2 = {"Landroidx/compose/foundation/layout/BoxWithConstraintsScopeImpl;", "Landroidx/compose/foundation/layout/BoxWithConstraintsScope;", "Landroidx/compose/foundation/layout/BoxScope;", "density", "Landroidx/compose/ui/unit/Density;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "(Landroidx/compose/ui/unit/Density;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getConstraints-msEJaDk", "()J", "J", "maxHeight", "Landroidx/compose/ui/unit/Dp;", "getMaxHeight-D9Ej5fM", "()F", "maxWidth", "getMaxWidth-D9Ej5fM", "minHeight", "getMinHeight-D9Ej5fM", "minWidth", "getMinWidth-D9Ej5fM", "component1", "component2", "component2-msEJaDk", "copy", "copy-0kLqBqw", "(Landroidx/compose/ui/unit/Density;J)Landroidx/compose/foundation/layout/BoxWithConstraintsScopeImpl;", "equals", "", "other", "", "hashCode", "", "toString", "", "align", "Landroidx/compose/ui/Modifier;", "alignment", "Landroidx/compose/ui/Alignment;", "matchParentSize", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BoxWithConstraintsScopeImpl implements androidx.compose.foundation.layout.BoxWithConstraintsScope, androidx.compose.foundation.layout.BoxScope {
    private final /* synthetic */ androidx.compose.foundation.layout.BoxScopeInstance $$delegate_0;
    private final long constraints;
    private final androidx.compose.ui.unit.Density density;

    private BoxWithConstraintsScopeImpl(androidx.compose.ui.unit.Density r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.density = r1
            r0.constraints = r2
            androidx.compose.foundation.layout.BoxScopeInstance r1 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            r0.$$delegate_0 = r1
            return
    }

    public /* synthetic */ BoxWithConstraintsScopeImpl(androidx.compose.ui.unit.Density r1, long r2, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    private final androidx.compose.ui.unit.Density component1() {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = r1.density
            return r0
    }

    /* renamed from: copy-0kLqBqw$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl m593copy0kLqBqw$default(androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl r0, androidx.compose.ui.unit.Density r1, long r2, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            androidx.compose.ui.unit.Density r1 = r0.density
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lc
            long r2 = r0.constraints
        Lc:
            androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl r0 = r0.m595copy0kLqBqw(r1, r2)
            return r0
    }

    @Override // androidx.compose.foundation.layout.BoxScope
    public androidx.compose.ui.Modifier align(androidx.compose.ui.Modifier r2, androidx.compose.ui.Alignment r3) {
            r1 = this;
            androidx.compose.foundation.layout.BoxScopeInstance r0 = r1.$$delegate_0
            androidx.compose.ui.Modifier r2 = r0.align(r2, r3)
            return r2
    }

    /* renamed from: component2-msEJaDk  reason: not valid java name */
    public final long m594component2msEJaDk() {
            r2 = this;
            long r0 = r2.constraints
            return r0
    }

    /* renamed from: copy-0kLqBqw  reason: not valid java name */
    public final androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl m595copy0kLqBqw(androidx.compose.ui.unit.Density r3, long r4) {
            r2 = this;
            androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl r0 = new androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl
            r1 = 0
            r0.<init>(r3, r4, r1)
            return r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl r8 = (androidx.compose.foundation.layout.BoxWithConstraintsScopeImpl) r8
            androidx.compose.ui.unit.Density r1 = r7.density
            androidx.compose.ui.unit.Density r3 = r8.density
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            long r3 = r7.constraints
            long r5 = r8.constraints
            boolean r8 = androidx.compose.ui.unit.Constraints.m6245equalsimpl0(r3, r5)
            if (r8 != 0) goto L22
            return r2
        L22:
            return r0
    }

    @Override // androidx.compose.foundation.layout.BoxWithConstraintsScope
    /* renamed from: getConstraints-msEJaDk */
    public long mo588getConstraintsmsEJaDk() {
            r2 = this;
            long r0 = r2.constraints
            return r0
    }

    @Override // androidx.compose.foundation.layout.BoxWithConstraintsScope
    /* renamed from: getMaxHeight-D9Ej5fM */
    public float mo589getMaxHeightD9Ej5fM() {
            r3 = this;
            androidx.compose.ui.unit.Density r0 = r3.density
            long r1 = r3.mo588getConstraintsmsEJaDk()
            boolean r1 = androidx.compose.ui.unit.Constraints.m6247getHasBoundedHeightimpl(r1)
            if (r1 == 0) goto L19
            long r1 = r3.mo588getConstraintsmsEJaDk()
            int r1 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r1)
            float r0 = r0.mo370toDpu2uoSUM(r1)
            goto L1f
        L19:
            androidx.compose.ui.unit.Dp$Companion r0 = androidx.compose.ui.unit.Dp.Companion
            float r0 = r0.m6318getInfinityD9Ej5fM()
        L1f:
            return r0
    }

    @Override // androidx.compose.foundation.layout.BoxWithConstraintsScope
    /* renamed from: getMaxWidth-D9Ej5fM */
    public float mo590getMaxWidthD9Ej5fM() {
            r3 = this;
            androidx.compose.ui.unit.Density r0 = r3.density
            long r1 = r3.mo588getConstraintsmsEJaDk()
            boolean r1 = androidx.compose.ui.unit.Constraints.m6248getHasBoundedWidthimpl(r1)
            if (r1 == 0) goto L19
            long r1 = r3.mo588getConstraintsmsEJaDk()
            int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r1)
            float r0 = r0.mo370toDpu2uoSUM(r1)
            goto L1f
        L19:
            androidx.compose.ui.unit.Dp$Companion r0 = androidx.compose.ui.unit.Dp.Companion
            float r0 = r0.m6318getInfinityD9Ej5fM()
        L1f:
            return r0
    }

    @Override // androidx.compose.foundation.layout.BoxWithConstraintsScope
    /* renamed from: getMinHeight-D9Ej5fM */
    public float mo591getMinHeightD9Ej5fM() {
            r3 = this;
            androidx.compose.ui.unit.Density r0 = r3.density
            long r1 = r3.mo588getConstraintsmsEJaDk()
            int r1 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r1)
            float r0 = r0.mo370toDpu2uoSUM(r1)
            return r0
    }

    @Override // androidx.compose.foundation.layout.BoxWithConstraintsScope
    /* renamed from: getMinWidth-D9Ej5fM */
    public float mo592getMinWidthD9Ej5fM() {
            r3 = this;
            androidx.compose.ui.unit.Density r0 = r3.density
            long r1 = r3.mo588getConstraintsmsEJaDk()
            int r1 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r1)
            float r0 = r0.mo370toDpu2uoSUM(r1)
            return r0
    }

    public int hashCode() {
            r3 = this;
            androidx.compose.ui.unit.Density r0 = r3.density
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            long r1 = r3.constraints
            int r1 = androidx.compose.ui.unit.Constraints.m6255hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.foundation.layout.BoxScope
    public androidx.compose.ui.Modifier matchParentSize(androidx.compose.ui.Modifier r2) {
            r1 = this;
            androidx.compose.foundation.layout.BoxScopeInstance r0 = r1.$$delegate_0
            androidx.compose.ui.Modifier r2 = r0.matchParentSize(r2)
            return r2
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BoxWithConstraintsScopeImpl(density="
            r0.<init>(r1)
            androidx.compose.ui.unit.Density r1 = r3.density
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", constraints="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.constraints
            java.lang.String r1 = androidx.compose.ui.unit.Constraints.m6257toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
