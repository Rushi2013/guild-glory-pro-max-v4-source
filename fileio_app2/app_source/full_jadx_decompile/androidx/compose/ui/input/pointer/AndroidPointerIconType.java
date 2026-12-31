package androidx.compose.ui.input.pointer;
/* compiled from: PointerIcon.android.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/input/pointer/AndroidPointerIconType;", "Landroidx/compose/ui/input/pointer/PointerIcon;", "type", "", "(I)V", "getType", "()I", "equals", "", "other", "", "hashCode", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidPointerIconType implements androidx.compose.ui.input.pointer.PointerIcon {
    public static final int $stable = 0;
    private final int type;

    static {
            return
    }

    public AndroidPointerIconType(int r1) {
            r0 = this;
            r0.<init>()
            r0.type = r1
            return
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            java.lang.Class r1 = r3.getClass()
            if (r4 == 0) goto Lf
            java.lang.Class r2 = r4.getClass()
            goto L10
        Lf:
            r2 = 0
        L10:
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r2 = 0
            if (r1 != 0) goto L18
            return r2
        L18:
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r1)
            androidx.compose.ui.input.pointer.AndroidPointerIconType r4 = (androidx.compose.ui.input.pointer.AndroidPointerIconType) r4
            int r1 = r3.type
            int r4 = r4.type
            if (r1 == r4) goto L26
            return r2
        L26:
            return r0
    }

    public final int getType() {
            r1 = this;
            int r0 = r1.type
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.type
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AndroidPointerIcon(type="
            r0.<init>(r1)
            int r1 = r2.type
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
