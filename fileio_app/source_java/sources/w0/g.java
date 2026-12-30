package w0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class g implements android.os.CancellationSignal.OnCancelListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7750a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7751b;

    public /* synthetic */ g(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f7750a = r1
            r0.f7751b = r2
            r0.<init>()
            return
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
            r4 = this;
            int r0 = r4.f7750a
            switch(r0) {
                case 0: goto L20;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f7751b
            A.b0 r0 = (A.b0) r0
            if (r0 == 0) goto L1f
            w.Q r1 = r0.f94d
            if (r1 != 0) goto L10
            goto L15
        L10:
            long r2 = z0.C1002F.f8105b
            r1.e(r2)
        L15:
            w.Q r0 = r0.f94d
            if (r0 != 0) goto L1a
            goto L1f
        L1a:
            long r1 = z0.C1002F.f8105b
            r0.f(r1)
        L1f:
            return
        L20:
            java.lang.Object r0 = r4.f7751b
            M1.k0 r0 = (M1.k0) r0
            r1 = 0
            r0.a(r1)
            return
    }
}
