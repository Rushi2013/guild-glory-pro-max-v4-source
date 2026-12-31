package androidx.compose.ui.input.pointer;
/* compiled from: PointerIcon.android.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/input/pointer/AndroidPointerIcon;", "Landroidx/compose/ui/input/pointer/PointerIcon;", "pointerIcon", "Landroid/view/PointerIcon;", "(Landroid/view/PointerIcon;)V", "getPointerIcon", "()Landroid/view/PointerIcon;", "equals", "", "other", "", "hashCode", "", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidPointerIcon implements androidx.compose.ui.input.pointer.PointerIcon {
    public static final int $stable = 0;
    private final android.view.PointerIcon pointerIcon;

    static {
            return
    }

    public AndroidPointerIcon(android.view.PointerIcon r1) {
            r0 = this;
            r0.<init>()
            r0.pointerIcon = r1
            return
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L4
            r3 = 1
            return r3
        L4:
            java.lang.Class r0 = r2.getClass()
            if (r3 == 0) goto Lf
            java.lang.Class r1 = r3.getClass()
            goto L10
        Lf:
            r1 = 0
        L10:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L18
            r3 = 0
            return r3
        L18:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIcon"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            androidx.compose.ui.input.pointer.AndroidPointerIcon r3 = (androidx.compose.ui.input.pointer.AndroidPointerIcon) r3
            android.view.PointerIcon r0 = r2.pointerIcon
            android.view.PointerIcon r3 = r3.pointerIcon
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            return r3
    }

    public final android.view.PointerIcon getPointerIcon() {
            r1 = this;
            android.view.PointerIcon r0 = r1.pointerIcon
            return r0
    }

    public int hashCode() {
            r1 = this;
            android.view.PointerIcon r0 = r1.pointerIcon
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AndroidPointerIcon(pointerIcon="
            r0.<init>(r1)
            android.view.PointerIcon r1 = r2.pointerIcon
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
