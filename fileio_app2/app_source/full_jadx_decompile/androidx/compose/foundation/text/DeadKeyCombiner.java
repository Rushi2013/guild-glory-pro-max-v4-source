package androidx.compose.foundation.text;
/* compiled from: DeadKeyCombiner.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/text/DeadKeyCombiner;", "", "()V", "deadKeyCode", "", "Ljava/lang/Integer;", "consume", "event", "Landroidx/compose/ui/input/key/KeyEvent;", "consume-ZmokQxo", "(Landroid/view/KeyEvent;)Ljava/lang/Integer;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DeadKeyCombiner {
    public static final int $stable = 8;
    private java.lang.Integer deadKeyCode;

    static {
            return
    }

    public DeadKeyCombiner() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: consume-ZmokQxo  reason: not valid java name */
    public final java.lang.Integer m995consumeZmokQxo(android.view.KeyEvent r4) {
            r3 = this;
            int r4 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4906getUtf16CodePointZmokQxo(r4)
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r4
            r1 = 0
            if (r0 == 0) goto L15
            r0 = 2147483647(0x7fffffff, float:NaN)
            r4 = r4 & r0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.deadKeyCode = r4
            return r1
        L15:
            java.lang.Integer r0 = r3.deadKeyCode
            if (r0 == 0) goto L39
            r3.deadKeyCode = r1
            int r0 = r0.intValue()
            int r0 = android.view.KeyCharacterMap.getDeadChar(r0, r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = r0
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            if (r2 != 0) goto L31
            goto L32
        L31:
            r1 = r0
        L32:
            if (r1 != 0) goto L38
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
        L38:
            return r1
        L39:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            return r4
    }
}
