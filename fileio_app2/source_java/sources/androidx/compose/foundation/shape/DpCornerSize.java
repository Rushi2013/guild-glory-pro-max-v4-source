package androidx.compose.foundation.shape;
/* compiled from: CornerSize.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0016\u0010\n\u001a\u00020\u0004HÂ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\tJ\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\"\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\b\u0010\u001d\u001a\u00020\u001eH\u0016R\u0016\u0010\u0003\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/shape/DpCornerSize;", "Landroidx/compose/foundation/shape/CornerSize;", "Landroidx/compose/ui/platform/InspectableValue;", "size", "Landroidx/compose/ui/unit/Dp;", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "F", "valueOverride", "getValueOverride-D9Ej5fM", "()F", "component1", "component1-D9Ej5fM", "copy", "copy-0680j_4", "(F)Landroidx/compose/foundation/shape/DpCornerSize;", "equals", "", "other", "", "hashCode", "", "toPx", "", "shapeSize", "Landroidx/compose/ui/geometry/Size;", "density", "Landroidx/compose/ui/unit/Density;", "toPx-TmRCtEA", "(JLandroidx/compose/ui/unit/Density;)F", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DpCornerSize implements androidx.compose.foundation.shape.CornerSize, androidx.compose.ui.platform.InspectableValue {
    private final float size;

    private DpCornerSize(float r1) {
            r0 = this;
            r0.<init>()
            r0.size = r1
            return
    }

    public /* synthetic */ DpCornerSize(float r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    /* renamed from: component1-D9Ej5fM  reason: not valid java name */
    private final float m960component1D9Ej5fM() {
            r1 = this;
            float r0 = r1.size
            return r0
    }

    /* renamed from: copy-0680j_4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.shape.DpCornerSize m961copy0680j_4$default(androidx.compose.foundation.shape.DpCornerSize r0, float r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            float r1 = r0.size
        L6:
            androidx.compose.foundation.shape.DpCornerSize r0 = r0.m962copy0680j_4(r1)
            return r0
    }

    /* renamed from: copy-0680j_4  reason: not valid java name */
    public final androidx.compose.foundation.shape.DpCornerSize m962copy0680j_4(float r3) {
            r2 = this;
            androidx.compose.foundation.shape.DpCornerSize r0 = new androidx.compose.foundation.shape.DpCornerSize
            r1 = 0
            r0.<init>(r3, r1)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.foundation.shape.DpCornerSize
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.shape.DpCornerSize r4 = (androidx.compose.foundation.shape.DpCornerSize) r4
            float r1 = r3.size
            float r4 = r4.size
            boolean r4 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            return r0
    }

    @Override // androidx.compose.ui.platform.InspectableValue
    public /* bridge */ /* synthetic */ java.lang.Object getValueOverride() {
            r1 = this;
            float r0 = r1.m963getValueOverrideD9Ej5fM()
            androidx.compose.ui.unit.Dp r0 = androidx.compose.ui.unit.Dp.m6297boximpl(r0)
            return r0
    }

    /* renamed from: getValueOverride-D9Ej5fM  reason: not valid java name */
    public float m963getValueOverrideD9Ej5fM() {
            r1 = this;
            float r0 = r1.size
            return r0
    }

    public int hashCode() {
            r1 = this;
            float r0 = r1.size
            int r0 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r0)
            return r0
    }

    @Override // androidx.compose.foundation.shape.CornerSize
    /* renamed from: toPx-TmRCtEA */
    public float mo955toPxTmRCtEA(long r1, androidx.compose.ui.unit.Density r3) {
            r0 = this;
            float r1 = r0.size
            float r1 = r3.mo373toPx0680j_4(r1)
            return r1
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CornerSize(size = "
            r0.<init>(r1)
            float r1 = r2.size
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ".dp)"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
