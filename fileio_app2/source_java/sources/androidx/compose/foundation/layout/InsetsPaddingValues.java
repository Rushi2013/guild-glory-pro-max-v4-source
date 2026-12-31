package androidx.compose.foundation.layout;
/* compiled from: WindowInsets.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0015\u0010\t\u001a\u00020\nH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0013\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\nH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\fJ\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/layout/InsetsPaddingValues;", "Landroidx/compose/foundation/layout/PaddingValues;", "insets", "Landroidx/compose/foundation/layout/WindowInsets;", "density", "Landroidx/compose/ui/unit/Density;", "(Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/ui/unit/Density;)V", "getInsets", "()Landroidx/compose/foundation/layout/WindowInsets;", "calculateBottomPadding", "Landroidx/compose/ui/unit/Dp;", "calculateBottomPadding-D9Ej5fM", "()F", "calculateLeftPadding", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "calculateLeftPadding-u2uoSUM", "(Landroidx/compose/ui/unit/LayoutDirection;)F", "calculateRightPadding", "calculateRightPadding-u2uoSUM", "calculateTopPadding", "calculateTopPadding-D9Ej5fM", "equals", "", "other", "", "hashCode", "", "toString", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class InsetsPaddingValues implements androidx.compose.foundation.layout.PaddingValues {
    private final androidx.compose.ui.unit.Density density;
    private final androidx.compose.foundation.layout.WindowInsets insets;

    public InsetsPaddingValues(androidx.compose.foundation.layout.WindowInsets r1, androidx.compose.ui.unit.Density r2) {
            r0 = this;
            r0.<init>()
            r0.insets = r1
            r0.density = r2
            return
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* renamed from: calculateBottomPadding-D9Ej5fM  reason: not valid java name */
    public float mo631calculateBottomPaddingD9Ej5fM() {
            r2 = this;
            androidx.compose.ui.unit.Density r0 = r2.density
            androidx.compose.foundation.layout.WindowInsets r1 = r2.insets
            int r1 = r1.getBottom(r0)
            float r0 = r0.mo370toDpu2uoSUM(r1)
            return r0
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* renamed from: calculateLeftPadding-u2uoSUM  reason: not valid java name */
    public float mo632calculateLeftPaddingu2uoSUM(androidx.compose.ui.unit.LayoutDirection r3) {
            r2 = this;
            androidx.compose.ui.unit.Density r0 = r2.density
            androidx.compose.foundation.layout.WindowInsets r1 = r2.insets
            int r3 = r1.getLeft(r0, r3)
            float r3 = r0.mo370toDpu2uoSUM(r3)
            return r3
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* renamed from: calculateRightPadding-u2uoSUM  reason: not valid java name */
    public float mo633calculateRightPaddingu2uoSUM(androidx.compose.ui.unit.LayoutDirection r3) {
            r2 = this;
            androidx.compose.ui.unit.Density r0 = r2.density
            androidx.compose.foundation.layout.WindowInsets r1 = r2.insets
            int r3 = r1.getRight(r0, r3)
            float r3 = r0.mo370toDpu2uoSUM(r3)
            return r3
    }

    @Override // androidx.compose.foundation.layout.PaddingValues
    /* renamed from: calculateTopPadding-D9Ej5fM  reason: not valid java name */
    public float mo634calculateTopPaddingD9Ej5fM() {
            r2 = this;
            androidx.compose.ui.unit.Density r0 = r2.density
            androidx.compose.foundation.layout.WindowInsets r1 = r2.insets
            int r1 = r1.getTop(r0)
            float r0 = r0.mo370toDpu2uoSUM(r1)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.InsetsPaddingValues
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.layout.WindowInsets r1 = r4.insets
            androidx.compose.foundation.layout.InsetsPaddingValues r5 = (androidx.compose.foundation.layout.InsetsPaddingValues) r5
            androidx.compose.foundation.layout.WindowInsets r3 = r5.insets
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto L21
            androidx.compose.ui.unit.Density r1 = r4.density
            androidx.compose.ui.unit.Density r5 = r5.density
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 == 0) goto L21
            goto L22
        L21:
            r0 = r2
        L22:
            return r0
    }

    public final androidx.compose.foundation.layout.WindowInsets getInsets() {
            r1 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r1.insets
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r2.insets
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.ui.unit.Density r1 = r2.density
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InsetsPaddingValues(insets="
            r0.<init>(r1)
            androidx.compose.foundation.layout.WindowInsets r1 = r2.insets
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", density="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.unit.Density r1 = r2.density
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
