package androidx.compose.material3.internal;
/* compiled from: MutableWindowInsets.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0018\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R+\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0003¨\u0006\u0014"}, d2 = {"Landroidx/compose/material3/internal/MutableWindowInsets;", "Landroidx/compose/foundation/layout/WindowInsets;", "initialInsets", "(Landroidx/compose/foundation/layout/WindowInsets;)V", "<set-?>", "insets", "getInsets", "()Landroidx/compose/foundation/layout/WindowInsets;", "setInsets", "insets$delegate", "Landroidx/compose/runtime/MutableState;", "getBottom", "", "density", "Landroidx/compose/ui/unit/Density;", "getLeft", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getRight", "getTop", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MutableWindowInsets implements androidx.compose.foundation.layout.WindowInsets {
    public static final int $stable = 0;
    private final androidx.compose.runtime.MutableState insets$delegate;

    static {
            return
    }

    public MutableWindowInsets() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public MutableWindowInsets(androidx.compose.foundation.layout.WindowInsets r3) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r1 = 2
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r0, r1, r0)
            r2.insets$delegate = r3
            return
    }

    public /* synthetic */ MutableWindowInsets(androidx.compose.foundation.layout.WindowInsets r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L9
            r1 = 0
            androidx.compose.foundation.layout.WindowInsets r1 = androidx.compose.foundation.layout.WindowInsetsKt.WindowInsets(r1, r1, r1, r1)
        L9:
            r0.<init>(r1)
            return
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getBottom(androidx.compose.ui.unit.Density r2) {
            r1 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r1.getInsets()
            int r2 = r0.getBottom(r2)
            return r2
    }

    public final androidx.compose.foundation.layout.WindowInsets getInsets() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.insets$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.layout.WindowInsets r0 = (androidx.compose.foundation.layout.WindowInsets) r0
            return r0
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getLeft(androidx.compose.ui.unit.Density r2, androidx.compose.ui.unit.LayoutDirection r3) {
            r1 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r1.getInsets()
            int r2 = r0.getLeft(r2, r3)
            return r2
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getRight(androidx.compose.ui.unit.Density r2, androidx.compose.ui.unit.LayoutDirection r3) {
            r1 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r1.getInsets()
            int r2 = r0.getRight(r2, r3)
            return r2
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getTop(androidx.compose.ui.unit.Density r2) {
            r1 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r1.getInsets()
            int r2 = r0.getTop(r2)
            return r2
    }

    public final void setInsets(androidx.compose.foundation.layout.WindowInsets r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.insets$delegate
            r0.setValue(r2)
            return
    }
}
