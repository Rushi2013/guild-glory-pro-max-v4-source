package r0;
/* renamed from: r0.u  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0847u extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f6895e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ r0.C0851w f6896f;

    public /* synthetic */ C0847u(r0.C0851w r1, int r2) {
            r0 = this;
            r0.f6895e = r2
            r0.f6896f = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f6895e
            switch(r0) {
                case 0: goto Lc;
                default: goto L5;
            }
        L5:
            r0.w r0 = r3.f6896f
            r0.l r0 = r0.C0851w.f(r0)
            return r0
        Lc:
            r0.w r0 = r3.f6896f
            android.view.MotionEvent r1 = r0.f6974p0
            if (r1 == 0) goto L29
            int r1 = r1.getActionMasked()
            r2 = 7
            if (r1 == r2) goto L1e
            r2 = 9
            if (r1 == r2) goto L1e
            goto L29
        L1e:
            long r1 = android.os.SystemClock.uptimeMillis()
            r0.f6976q0 = r1
            p1.i r1 = r0.f6981t0
            r0.post(r1)
        L29:
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
