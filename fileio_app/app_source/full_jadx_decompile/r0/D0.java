package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class D0 {

    /* renamed from: a  reason: collision with root package name */
    public static final r0.D0 f6568a = null;

    static {
            r0.D0 r0 = new r0.D0
            r0.<init>()
            r0.D0.f6568a = r0
            return
    }

    public final boolean a(android.view.MotionEvent r3, int r4) {
            r2 = this;
            float r0 = c0.AbstractC0293f.b(r3, r4)
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L22
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L22
            float r3 = c0.AbstractC0293f.q(r3, r4)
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
