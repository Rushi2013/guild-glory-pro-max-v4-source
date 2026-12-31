package androidx.compose.ui.layout;
/* compiled from: MultiContentMeasurePolicy.kt */
@kotlin.Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\"\u0010\u0011\u001a\u00020\u000e*\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u000eH\u0016J\"\u0010\u0017\u001a\u00020\u000e*\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u000eH\u0016J,\u0010\u0019\u001a\u00020\u001a*\u00020\u001b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00142\u0006\u0010\u001d\u001a\u00020\u001eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J\"\u0010!\u001a\u00020\u000e*\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u000eH\u0016J\"\u0010\"\u001a\u00020\u000e*\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0018\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, d2 = {"Landroidx/compose/ui/layout/MultiContentMeasurePolicyImpl;", "Landroidx/compose/ui/layout/MeasurePolicy;", "measurePolicy", "Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "(Landroidx/compose/ui/layout/MultiContentMeasurePolicy;)V", "getMeasurePolicy", "()Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "maxIntrinsicHeight", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MultiContentMeasurePolicyImpl implements androidx.compose.ui.layout.MeasurePolicy {
    public static final int $stable = 0;
    private final androidx.compose.ui.layout.MultiContentMeasurePolicy measurePolicy;

    static {
            return
    }

    public MultiContentMeasurePolicyImpl(androidx.compose.ui.layout.MultiContentMeasurePolicy r1) {
            r0 = this;
            r0.<init>()
            r0.measurePolicy = r1
            return
    }

    public static /* synthetic */ androidx.compose.ui.layout.MultiContentMeasurePolicyImpl copy$default(androidx.compose.ui.layout.MultiContentMeasurePolicyImpl r0, androidx.compose.ui.layout.MultiContentMeasurePolicy r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            androidx.compose.ui.layout.MultiContentMeasurePolicy r1 = r0.measurePolicy
        L6:
            androidx.compose.ui.layout.MultiContentMeasurePolicyImpl r0 = r0.copy(r1)
            return r0
    }

    public final androidx.compose.ui.layout.MultiContentMeasurePolicy component1() {
            r1 = this;
            androidx.compose.ui.layout.MultiContentMeasurePolicy r0 = r1.measurePolicy
            return r0
    }

    public final androidx.compose.ui.layout.MultiContentMeasurePolicyImpl copy(androidx.compose.ui.layout.MultiContentMeasurePolicy r2) {
            r1 = this;
            androidx.compose.ui.layout.MultiContentMeasurePolicyImpl r0 = new androidx.compose.ui.layout.MultiContentMeasurePolicyImpl
            r0.<init>(r2)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.ui.layout.MultiContentMeasurePolicyImpl
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.layout.MultiContentMeasurePolicyImpl r4 = (androidx.compose.ui.layout.MultiContentMeasurePolicyImpl) r4
            androidx.compose.ui.layout.MultiContentMeasurePolicy r1 = r3.measurePolicy
            androidx.compose.ui.layout.MultiContentMeasurePolicy r4 = r4.measurePolicy
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final androidx.compose.ui.layout.MultiContentMeasurePolicy getMeasurePolicy() {
            r1 = this;
            androidx.compose.ui.layout.MultiContentMeasurePolicy r0 = r1.measurePolicy
            return r0
    }

    public int hashCode() {
            r1 = this;
            androidx.compose.ui.layout.MultiContentMeasurePolicy r0 = r1.measurePolicy
            int r0 = r0.hashCode()
            return r0
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r2, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r3, int r4) {
            r1 = this;
            androidx.compose.ui.layout.MultiContentMeasurePolicy r3 = r1.measurePolicy
            java.util.List r0 = androidx.compose.ui.node.MeasureScopeWithLayoutNodeKt.getChildrenOfVirtualChildren(r2)
            int r2 = r3.maxIntrinsicHeight(r2, r0, r4)
            return r2
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r2, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r3, int r4) {
            r1 = this;
            androidx.compose.ui.layout.MultiContentMeasurePolicy r3 = r1.measurePolicy
            java.util.List r0 = androidx.compose.ui.node.MeasureScopeWithLayoutNodeKt.getChildrenOfVirtualChildren(r2)
            int r2 = r3.maxIntrinsicWidth(r2, r0, r4)
            return r2
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo38measure3p2s80s(androidx.compose.ui.layout.MeasureScope r2, java.util.List<? extends androidx.compose.ui.layout.Measurable> r3, long r4) {
            r1 = this;
            androidx.compose.ui.layout.MultiContentMeasurePolicy r3 = r1.measurePolicy
            r0 = r2
            androidx.compose.ui.layout.IntrinsicMeasureScope r0 = (androidx.compose.ui.layout.IntrinsicMeasureScope) r0
            java.util.List r0 = androidx.compose.ui.node.MeasureScopeWithLayoutNodeKt.getChildrenOfVirtualChildren(r0)
            androidx.compose.ui.layout.MeasureResult r2 = r3.mo629measure3p2s80s(r2, r0, r4)
            return r2
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r2, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r3, int r4) {
            r1 = this;
            androidx.compose.ui.layout.MultiContentMeasurePolicy r3 = r1.measurePolicy
            java.util.List r0 = androidx.compose.ui.node.MeasureScopeWithLayoutNodeKt.getChildrenOfVirtualChildren(r2)
            int r2 = r3.minIntrinsicHeight(r2, r0, r4)
            return r2
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r2, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r3, int r4) {
            r1 = this;
            androidx.compose.ui.layout.MultiContentMeasurePolicy r3 = r1.measurePolicy
            java.util.List r0 = androidx.compose.ui.node.MeasureScopeWithLayoutNodeKt.getChildrenOfVirtualChildren(r2)
            int r2 = r3.minIntrinsicWidth(r2, r0, r4)
            return r2
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MultiContentMeasurePolicyImpl(measurePolicy="
            r0.<init>(r1)
            androidx.compose.ui.layout.MultiContentMeasurePolicy r1 = r2.measurePolicy
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
