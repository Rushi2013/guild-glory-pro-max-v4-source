package androidx.compose.foundation.layout;
/* compiled from: WindowInsets.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\nH\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/layout/PaddingValuesInsets;", "Landroidx/compose/foundation/layout/WindowInsets;", "paddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "(Landroidx/compose/foundation/layout/PaddingValues;)V", "equals", "", "other", "", "getBottom", "", "density", "Landroidx/compose/ui/unit/Density;", "getLeft", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getRight", "getTop", "hashCode", "toString", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class PaddingValuesInsets implements androidx.compose.foundation.layout.WindowInsets {
    private final androidx.compose.foundation.layout.PaddingValues paddingValues;

    public PaddingValuesInsets(androidx.compose.foundation.layout.PaddingValues r1) {
            r0 = this;
            r0.<init>()
            r0.paddingValues = r1
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r2 instanceof androidx.compose.foundation.layout.PaddingValuesInsets
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            androidx.compose.foundation.layout.PaddingValuesInsets r2 = (androidx.compose.foundation.layout.PaddingValuesInsets) r2
            androidx.compose.foundation.layout.PaddingValues r2 = r2.paddingValues
            androidx.compose.foundation.layout.PaddingValues r0 = r1.paddingValues
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            return r2
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getBottom(androidx.compose.ui.unit.Density r2) {
            r1 = this;
            androidx.compose.foundation.layout.PaddingValues r0 = r1.paddingValues
            float r0 = r0.mo631calculateBottomPaddingD9Ej5fM()
            int r2 = r2.mo367roundToPx0680j_4(r0)
            return r2
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getLeft(androidx.compose.ui.unit.Density r2, androidx.compose.ui.unit.LayoutDirection r3) {
            r1 = this;
            androidx.compose.foundation.layout.PaddingValues r0 = r1.paddingValues
            float r3 = r0.mo632calculateLeftPaddingu2uoSUM(r3)
            int r2 = r2.mo367roundToPx0680j_4(r3)
            return r2
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getRight(androidx.compose.ui.unit.Density r2, androidx.compose.ui.unit.LayoutDirection r3) {
            r1 = this;
            androidx.compose.foundation.layout.PaddingValues r0 = r1.paddingValues
            float r3 = r0.mo633calculateRightPaddingu2uoSUM(r3)
            int r2 = r2.mo367roundToPx0680j_4(r3)
            return r2
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getTop(androidx.compose.ui.unit.Density r2) {
            r1 = this;
            androidx.compose.foundation.layout.PaddingValues r0 = r1.paddingValues
            float r0 = r0.mo634calculateTopPaddingD9Ej5fM()
            int r2 = r2.mo367roundToPx0680j_4(r0)
            return r2
    }

    public int hashCode() {
            r1 = this;
            androidx.compose.foundation.layout.PaddingValues r0 = r1.paddingValues
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r6 = this;
            androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.unit.LayoutDirection.Ltr
            androidx.compose.foundation.layout.PaddingValues r1 = r6.paddingValues
            float r1 = r1.mo632calculateLeftPaddingu2uoSUM(r0)
            androidx.compose.foundation.layout.PaddingValues r2 = r6.paddingValues
            float r2 = r2.mo634calculateTopPaddingD9Ej5fM()
            androidx.compose.foundation.layout.PaddingValues r3 = r6.paddingValues
            float r0 = r3.mo633calculateRightPaddingu2uoSUM(r0)
            androidx.compose.foundation.layout.PaddingValues r3 = r6.paddingValues
            float r3 = r3.mo631calculateBottomPaddingD9Ej5fM()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "PaddingValues("
            r4.<init>(r5)
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
            java.lang.StringBuilder r1 = r4.append(r1)
            java.lang.String r4 = ", "
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r2 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r2)
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r0 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r0)
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r3)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
