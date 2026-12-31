package androidx.compose.ui.platform;
/* compiled from: AndroidComposeView.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/MotionEventVerifierApi29;", "", "()V", "isValidMotionEvent", "", "event", "Landroid/view/MotionEvent;", "index", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class MotionEventVerifierApi29 {
    public static final androidx.compose.ui.platform.MotionEventVerifierApi29 INSTANCE = null;

    static {
            androidx.compose.ui.platform.MotionEventVerifierApi29 r0 = new androidx.compose.ui.platform.MotionEventVerifierApi29
            r0.<init>()
            androidx.compose.ui.platform.MotionEventVerifierApi29.INSTANCE = r0
            return
    }

    private MotionEventVerifierApi29() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean isValidMotionEvent(android.view.MotionEvent r3, int r4) {
            r2 = this;
            float r0 = r3.getRawX(r4)
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L22
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L22
            float r3 = r3.getRawY(r4)
            boolean r4 = java.lang.Float.isInfinite(r3)
            if (r4 != 0) goto L22
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L22
            r3 = 1
            goto L23
        L22:
            r3 = 0
        L23:
            return r3
    }
}
