package androidx.compose.foundation.layout;
/* compiled from: WindowInsets.android.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u0018\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0096\u0002J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0018\u0010!\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0016J\u0010\u0010\"\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010#\u001a\u00020\u0003H\u0016J\b\u0010$\u001a\u00020\u0005H\u0016J\u001d\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0003H\u0000¢\u0006\u0002\b*R+\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00108F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006+"}, d2 = {"Landroidx/compose/foundation/layout/AndroidWindowInsets;", "Landroidx/compose/foundation/layout/WindowInsets;", "type", "", "name", "", "(ILjava/lang/String;)V", "<set-?>", "Landroidx/core/graphics/Insets;", "insets", "getInsets$foundation_layout_release", "()Landroidx/core/graphics/Insets;", "setInsets$foundation_layout_release", "(Landroidx/core/graphics/Insets;)V", "insets$delegate", "Landroidx/compose/runtime/MutableState;", "", "isVisible", "()Z", "setVisible", "(Z)V", "isVisible$delegate", "getType$foundation_layout_release", "()I", "equals", "other", "", "getBottom", "density", "Landroidx/compose/ui/unit/Density;", "getLeft", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getRight", "getTop", "hashCode", "toString", "update", "", "windowInsetsCompat", "Landroidx/core/view/WindowInsetsCompat;", "typeMask", "update$foundation_layout_release", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidWindowInsets implements androidx.compose.foundation.layout.WindowInsets {
    public static final int $stable = 0;
    private final androidx.compose.runtime.MutableState insets$delegate;
    private final androidx.compose.runtime.MutableState isVisible$delegate;
    private final java.lang.String name;
    private final int type;

    static {
            return
    }

    public AndroidWindowInsets(int r2, java.lang.String r3) {
            r1 = this;
            r1.<init>()
            r1.type = r2
            r1.name = r3
            androidx.core.graphics.Insets r2 = androidx.core.graphics.Insets.NONE
            r3 = 0
            r0 = 2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r3, r0, r3)
            r1.insets$delegate = r2
            r2 = 1
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r3, r0, r3)
            r1.isVisible$delegate = r2
            return
    }

    private final void setVisible(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isVisible$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.foundation.layout.AndroidWindowInsets
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r3.type
            androidx.compose.foundation.layout.AndroidWindowInsets r4 = (androidx.compose.foundation.layout.AndroidWindowInsets) r4
            int r4 = r4.type
            if (r1 != r4) goto L13
            goto L14
        L13:
            r0 = r2
        L14:
            return r0
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getBottom(androidx.compose.ui.unit.Density r1) {
            r0 = this;
            androidx.core.graphics.Insets r1 = r0.getInsets$foundation_layout_release()
            int r1 = r1.bottom
            return r1
    }

    public final androidx.core.graphics.Insets getInsets$foundation_layout_release() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.insets$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.core.graphics.Insets r0 = (androidx.core.graphics.Insets) r0
            return r0
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getLeft(androidx.compose.ui.unit.Density r1, androidx.compose.ui.unit.LayoutDirection r2) {
            r0 = this;
            androidx.core.graphics.Insets r1 = r0.getInsets$foundation_layout_release()
            int r1 = r1.left
            return r1
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getRight(androidx.compose.ui.unit.Density r1, androidx.compose.ui.unit.LayoutDirection r2) {
            r0 = this;
            androidx.core.graphics.Insets r1 = r0.getInsets$foundation_layout_release()
            int r1 = r1.right
            return r1
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getTop(androidx.compose.ui.unit.Density r1) {
            r0 = this;
            androidx.core.graphics.Insets r1 = r0.getInsets$foundation_layout_release()
            int r1 = r1.top
            return r1
    }

    public final int getType$foundation_layout_release() {
            r1 = this;
            int r0 = r1.type
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.type
            return r0
    }

    public final boolean isVisible() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isVisible$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final void setInsets$foundation_layout_release(androidx.core.graphics.Insets r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.insets$delegate
            r0.setValue(r2)
            return
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r3.name
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 40
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.core.graphics.Insets r1 = r3.getInsets$foundation_layout_release()
            int r1 = r1.left
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.core.graphics.Insets r2 = r3.getInsets$foundation_layout_release()
            int r2 = r2.top
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.core.graphics.Insets r2 = r3.getInsets$foundation_layout_release()
            int r2 = r2.right
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.core.graphics.Insets r1 = r3.getInsets$foundation_layout_release()
            int r1 = r1.bottom
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public final void update$foundation_layout_release(androidx.core.view.WindowInsetsCompat r2, int r3) {
            r1 = this;
            if (r3 == 0) goto L7
            int r0 = r1.type
            r3 = r3 & r0
            if (r3 == 0) goto L19
        L7:
            int r3 = r1.type
            androidx.core.graphics.Insets r3 = r2.getInsets(r3)
            r1.setInsets$foundation_layout_release(r3)
            int r3 = r1.type
            boolean r2 = r2.isVisible(r3)
            r1.setVisible(r2)
        L19:
            return
    }
}
