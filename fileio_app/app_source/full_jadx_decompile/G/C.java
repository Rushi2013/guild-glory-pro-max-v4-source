package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C implements android.view.Choreographer.FrameCallback {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1302d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ M1.C0140f f1303e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f1304f;

    public C(M1.C0140f r1, G.C0106l0 r2, kotlin.jvm.functions.Function1 r3) {
            r0 = this;
            r2 = 1
            r0.f1302d = r2
            r0.<init>()
            r0.f1303e = r1
            r0.f1304f = r3
            return
    }

    public C(M1.C0140f r2, kotlin.jvm.functions.Function1 r3) {
            r1 = this;
            r0 = 0
            r1.f1302d = r0
            r1.<init>()
            r1.f1303e = r2
            r1.f1304f = r3
            return
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long r4) {
            r3 = this;
            M1.f r0 = r3.f1303e
            kotlin.jvm.functions.Function1 r1 = r3.f1304f
            int r2 = r3.f1302d
            switch(r2) {
                case 0: goto L1b;
                default: goto L9;
            }
        L9:
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L12
            java.lang.Object r4 = r1.invoke(r4)     // Catch: java.lang.Throwable -> L12
            goto L17
        L12:
            r4 = move-exception
            r1.i r4 = Y.d.O(r4)
        L17:
            r0.r(r4)
            return
        L1b:
            G.D r2 = G.D.f1307d
            java.lang.Long r4 = java.lang.Long.valueOf(r4)     // Catch: java.lang.Throwable -> L26
            java.lang.Object r4 = r1.invoke(r4)     // Catch: java.lang.Throwable -> L26
            goto L2b
        L26:
            r4 = move-exception
            r1.i r4 = Y.d.O(r4)
        L2b:
            r0.r(r4)
            return
    }
}
