package F0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class D implements android.view.Choreographer.FrameCallback {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f1217d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ java.lang.Runnable f1218e;

    public /* synthetic */ D(java.lang.Runnable r1, int r2) {
            r0 = this;
            r0.f1217d = r2
            r0.f1218e = r1
            r0.<init>()
            return
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long r1) {
            r0 = this;
            int r1 = r0.f1217d
            switch(r1) {
                case 0: goto Lb;
                default: goto L5;
            }
        L5:
            java.lang.Runnable r1 = r0.f1218e
            r1.run()
            return
        Lb:
            java.lang.Runnable r1 = r0.f1218e
            r1.run()
            return
    }
}
