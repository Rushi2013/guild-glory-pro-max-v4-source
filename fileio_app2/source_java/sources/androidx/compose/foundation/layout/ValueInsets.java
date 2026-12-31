package androidx.compose.foundation.layout;
/* compiled from: WindowInsets.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0018\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u001e\u001a\u00020\u0016H\u0016J\b\u0010\u001f\u001a\u00020\u0005H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR+\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00038@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006 "}, d2 = {"Landroidx/compose/foundation/layout/ValueInsets;", "Landroidx/compose/foundation/layout/WindowInsets;", "insets", "Landroidx/compose/foundation/layout/InsetsValues;", "name", "", "(Landroidx/compose/foundation/layout/InsetsValues;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "<set-?>", "value", "getValue$foundation_layout_release", "()Landroidx/compose/foundation/layout/InsetsValues;", "setValue$foundation_layout_release", "(Landroidx/compose/foundation/layout/InsetsValues;)V", "value$delegate", "Landroidx/compose/runtime/MutableState;", "equals", "", "other", "", "getBottom", "", "density", "Landroidx/compose/ui/unit/Density;", "getLeft", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getRight", "getTop", "hashCode", "toString", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ValueInsets implements androidx.compose.foundation.layout.WindowInsets {
    public static final int $stable = 0;
    private final java.lang.String name;
    private final androidx.compose.runtime.MutableState value$delegate;

    static {
            return
    }

    public ValueInsets(androidx.compose.foundation.layout.InsetsValues r2, java.lang.String r3) {
            r1 = this;
            r1.<init>()
            r1.name = r3
            r3 = 0
            r0 = 2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r3, r0, r3)
            r1.value$delegate = r2
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r2 != r1) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r2 instanceof androidx.compose.foundation.layout.ValueInsets
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            androidx.compose.foundation.layout.InsetsValues r0 = r1.getValue$foundation_layout_release()
            androidx.compose.foundation.layout.ValueInsets r2 = (androidx.compose.foundation.layout.ValueInsets) r2
            androidx.compose.foundation.layout.InsetsValues r2 = r2.getValue$foundation_layout_release()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            return r2
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getBottom(androidx.compose.ui.unit.Density r1) {
            r0 = this;
            androidx.compose.foundation.layout.InsetsValues r1 = r0.getValue$foundation_layout_release()
            int r1 = r1.getBottom()
            return r1
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getLeft(androidx.compose.ui.unit.Density r1, androidx.compose.ui.unit.LayoutDirection r2) {
            r0 = this;
            androidx.compose.foundation.layout.InsetsValues r1 = r0.getValue$foundation_layout_release()
            int r1 = r1.getLeft()
            return r1
    }

    public final java.lang.String getName() {
            r1 = this;
            java.lang.String r0 = r1.name
            return r0
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getRight(androidx.compose.ui.unit.Density r1, androidx.compose.ui.unit.LayoutDirection r2) {
            r0 = this;
            androidx.compose.foundation.layout.InsetsValues r1 = r0.getValue$foundation_layout_release()
            int r1 = r1.getRight()
            return r1
    }

    @Override // androidx.compose.foundation.layout.WindowInsets
    public int getTop(androidx.compose.ui.unit.Density r1) {
            r0 = this;
            androidx.compose.foundation.layout.InsetsValues r1 = r0.getValue$foundation_layout_release()
            int r1 = r1.getTop()
            return r1
    }

    public final androidx.compose.foundation.layout.InsetsValues getValue$foundation_layout_release() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.value$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.layout.InsetsValues r0 = (androidx.compose.foundation.layout.InsetsValues) r0
            return r0
    }

    public int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.name
            int r0 = r0.hashCode()
            return r0
    }

    public final void setValue$foundation_layout_release(androidx.compose.foundation.layout.InsetsValues r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.value$delegate
            r0.setValue(r2)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r2.name
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "(left="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.layout.InsetsValues r1 = r2.getValue$foundation_layout_release()
            int r1 = r1.getLeft()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", top="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.layout.InsetsValues r1 = r2.getValue$foundation_layout_release()
            int r1 = r1.getTop()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", right="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.layout.InsetsValues r1 = r2.getValue$foundation_layout_release()
            int r1 = r1.getRight()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", bottom="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.foundation.layout.InsetsValues r1 = r2.getValue$foundation_layout_release()
            int r1 = r1.getBottom()
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
