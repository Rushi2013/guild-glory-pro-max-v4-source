package androidx.compose.ui.input.pointer;
/* compiled from: PointerEvent.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00060\u0003j\u0002`\u0004¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerKeyboardModifiers;", "", "packedValue", "", "Landroidx/compose/ui/input/pointer/NativePointerKeyboardModifiers;", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerKeyboardModifiers {
    private final int packedValue;

    private /* synthetic */ PointerKeyboardModifiers(int r1) {
            r0 = this;
            r0.<init>()
            r0.packedValue = r1
            return
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.input.pointer.PointerKeyboardModifiers m5108boximpl(int r1) {
            androidx.compose.ui.input.pointer.PointerKeyboardModifiers r0 = new androidx.compose.ui.input.pointer.PointerKeyboardModifiers
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int m5109constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m5110equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.input.pointer.PointerKeyboardModifiers
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.input.pointer.PointerKeyboardModifiers r3 = (androidx.compose.ui.input.pointer.PointerKeyboardModifiers) r3
            int r3 = r3.m5114unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m5111equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m5112hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m5113toStringimpl(int r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PointerKeyboardModifiers(packedValue="
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.packedValue
            boolean r2 = m5110equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.packedValue
            int r0 = m5112hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.packedValue
            java.lang.String r0 = m5113toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m5114unboximpl() {
            r1 = this;
            int r0 = r1.packedValue
            return r0
    }
}
