package androidx.compose.ui.input.key;
/* compiled from: KeyEvent.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0088\u0001\u0002¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/input/key/KeyEvent;", "", "nativeKeyEvent", "Landroid/view/KeyEvent;", "Landroidx/compose/ui/input/key/NativeKeyEvent;", "constructor-impl", "(Landroid/view/KeyEvent;)Landroid/view/KeyEvent;", "getNativeKeyEvent", "()Landroid/view/KeyEvent;", "equals", "", "other", "equals-impl", "(Landroid/view/KeyEvent;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Landroid/view/KeyEvent;)I", "toString", "", "toString-impl", "(Landroid/view/KeyEvent;)Ljava/lang/String;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class KeyEvent {
    private final android.view.KeyEvent nativeKeyEvent;

    private /* synthetic */ KeyEvent(android.view.KeyEvent r1) {
            r0 = this;
            r0.<init>()
            r0.nativeKeyEvent = r1
            return
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.input.key.KeyEvent m4887boximpl(android.view.KeyEvent r1) {
            androidx.compose.ui.input.key.KeyEvent r0 = new androidx.compose.ui.input.key.KeyEvent
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static android.view.KeyEvent m4888constructorimpl(android.view.KeyEvent r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m4889equalsimpl(android.view.KeyEvent r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.input.key.KeyEvent
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.input.key.KeyEvent r3 = (androidx.compose.ui.input.key.KeyEvent) r3
            android.view.KeyEvent r3 = r3.m4893unboximpl()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L13
            return r1
        L13:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m4890equalsimpl0(android.view.KeyEvent r0, android.view.KeyEvent r1) {
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m4891hashCodeimpl(android.view.KeyEvent r0) {
            int r0 = r0.hashCode()
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m4892toStringimpl(android.view.KeyEvent r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "KeyEvent(nativeKeyEvent="
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            r0 = 41
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            android.view.KeyEvent r0 = r1.nativeKeyEvent
            boolean r2 = m4889equalsimpl(r0, r2)
            return r2
    }

    public final android.view.KeyEvent getNativeKeyEvent() {
            r1 = this;
            android.view.KeyEvent r0 = r1.nativeKeyEvent
            return r0
    }

    public int hashCode() {
            r1 = this;
            android.view.KeyEvent r0 = r1.nativeKeyEvent
            int r0 = m4891hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            android.view.KeyEvent r0 = r1.nativeKeyEvent
            java.lang.String r0 = m4892toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ android.view.KeyEvent m4893unboximpl() {
            r1 = this;
            android.view.KeyEvent r0 = r1.nativeKeyEvent
            return r0
    }
}
