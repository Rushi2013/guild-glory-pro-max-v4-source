package G1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b extends java.lang.ThreadLocal {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1656a;

    public /* synthetic */ b(int r1) {
            r0 = this;
            r0.f1656a = r1
            r0.<init>()
            return
    }

    @Override // java.lang.ThreadLocal
    public final java.lang.Object initialValue() {
            r3 = this;
            int r0 = r3.f1656a
            switch(r0) {
                case 0: goto L27;
                default: goto L5;
            }
        L5:
            r0.b0 r0 = new r0.b0
            android.view.Choreographer r1 = android.view.Choreographer.getInstance()
            android.os.Looper r2 = android.os.Looper.myLooper()
            if (r2 == 0) goto L1f
            android.os.Handler r2 = F1.a.A(r2)
            r0.<init>(r1, r2)
            G.l0 r1 = r0.f6771o
            v1.i r0 = Y.d.g0(r0, r1)
            return r0
        L1f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "no Looper on this thread"
            r0.<init>(r1)
            throw r0
        L27:
            java.util.Random r0 = new java.util.Random
            r0.<init>()
            return r0
    }
}
