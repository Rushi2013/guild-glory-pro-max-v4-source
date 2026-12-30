package O0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class z implements java.lang.Runnable {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f2378d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function0 f2379e;

    public /* synthetic */ z(kotlin.jvm.functions.Function0 r1, int r2) {
            r0 = this;
            r0.f2378d = r2
            r0.f2379e = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            int r0 = r1.f2378d
            switch(r0) {
                case 0: goto Lb;
                default: goto L5;
            }
        L5:
            kotlin.jvm.functions.Function0 r0 = r1.f2379e
            r0.invoke()
            return
        Lb:
            kotlin.jvm.functions.Function0 r0 = r1.f2379e
            r0.invoke()
            return
    }
}
