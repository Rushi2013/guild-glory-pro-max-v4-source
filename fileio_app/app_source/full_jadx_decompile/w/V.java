package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class V extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f7438e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ w.Z f7439f;

    public /* synthetic */ V(w.Z r1, int r2) {
            r0 = this;
            r0.f7438e = r2
            r0.f7439f = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r1 = this;
            int r0 = r1.f7438e
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            w.Z r0 = r1.f7439f
            r0.onCancel()
            r1.m r0 = r1.C0871m.f7018a
            return r0
        Ld:
            w.Z r0 = r1.f7439f
            r0.a()
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
