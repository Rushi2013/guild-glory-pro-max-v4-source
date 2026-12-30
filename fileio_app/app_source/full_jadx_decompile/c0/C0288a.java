package c0;
/* renamed from: c0.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0288a extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: f  reason: collision with root package name */
    public static final c0.C0288a f3781f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final c0.C0288a f3782g = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f3783e;

    static {
            c0.a r0 = new c0.a
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            c0.C0288a.f3781f = r0
            c0.a r0 = new c0.a
            r1 = 1
            r2 = 1
            r0.<init>(r1, r2)
            c0.C0288a.f3782g = r0
            return
    }

    public /* synthetic */ C0288a(int r1, int r2) {
            r0 = this;
            r0.f3783e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            int r0 = r7.f3783e
            switch(r0) {
                case 0: goto L14;
                default: goto L5;
            }
        L5:
            r1 = r8
            b0.d r1 = (b0.InterfaceC0275d) r1
            long r2 = Z.C0218t.f3287f
            r4 = 0
            r6 = 126(0x7e, float:1.77E-43)
            b0.InterfaceC0275d.K(r1, r2, r4, r6)
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L14:
            b0.d r8 = (b0.InterfaceC0275d) r8
            r1.m r8 = r1.C0871m.f7018a
            return r8
    }
}
