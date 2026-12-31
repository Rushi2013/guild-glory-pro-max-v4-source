package androidx.compose.foundation.layout;
/* compiled from: WindowInsets.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\nH\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/layout/ExcludeInsets;", "Landroidx/compose/foundation/layout/WindowInsets;", "included", "excluded", "(Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/foundation/layout/WindowInsets;)V", "equals", "", "other", "", "getBottom", "", "density", "Landroidx/compose/ui/unit/Density;", "getLeft", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getRight", "getTop", "hashCode", "toString", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ExcludeInsets implements androidx.compose.foundation.layout.WindowInsets {
    private final androidx.compose.foundation.layout.WindowInsets excluded;
    private final androidx.compose.foundation.layout.WindowInsets included;

    public ExcludeInsets(androidx.compose.foundation.layout.WindowInsets r1, androidx.compose.foundation.layout.WindowInsets r2) {
            r0 = this;
            r0.<init>()
            r0.included = r1
            r0.excluded = r2
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.ExcludeInsets
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.layout.ExcludeInsets r5 = (androidx.compose.foundation.layout.ExcludeInsets) r5
            androidx.compose.foundation.layout.WindowInsets r1 = r5.included
            androidx.compose.foundation.layout.WindowInsets r3 = r4.included
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto L21
            androidx.compose.foundation.layout.WindowInsets r5 = r5.excluded
            androidx.compose.foundation.layout.WindowInsets r1 = r4.excluded
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r1)
            if (r5 == 0) goto L21
            goto L22
        L21:
            r0 = r2
        L22:
            return r0
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getBottom(androidx.compose.ui.unit.Density r3) {
            r2 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r2.included
            int r0 = r0.getBottom(r3)
            androidx.compose.foundation.layout.WindowInsets r1 = r2.excluded
            int r3 = r1.getBottom(r3)
            int r0 = r0 - r3
            r3 = 0
            int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r3)
            return r3
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getLeft(androidx.compose.ui.unit.Density r3, androidx.compose.ui.unit.LayoutDirection r4) {
            r2 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r2.included
            int r0 = r0.getLeft(r3, r4)
            androidx.compose.foundation.layout.WindowInsets r1 = r2.excluded
            int r3 = r1.getLeft(r3, r4)
            int r0 = r0 - r3
            r3 = 0
            int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r3)
            return r3
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getRight(androidx.compose.ui.unit.Density r3, androidx.compose.ui.unit.LayoutDirection r4) {
            r2 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r2.included
            int r0 = r0.getRight(r3, r4)
            androidx.compose.foundation.layout.WindowInsets r1 = r2.excluded
            int r3 = r1.getRight(r3, r4)
            int r0 = r0 - r3
            r3 = 0
            int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r3)
            return r3
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getTop(androidx.compose.ui.unit.Density r3) {
            r2 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r2.included
            int r0 = r0.getTop(r3)
            androidx.compose.foundation.layout.WindowInsets r1 = r2.excluded
            int r3 = r1.getTop(r3)
            int r0 = r0 - r3
            r3 = 0
            int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r3)
            return r3
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r2.included
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            androidx.compose.foundation.layout.WindowInsets r1 = r2.excluded
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "("
            r0.<init>(r1)
            androidx.compose.foundation.layout.WindowInsets r1 = r2.included
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = " - "
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.layout.WindowInsets r1 = r2.excluded
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
