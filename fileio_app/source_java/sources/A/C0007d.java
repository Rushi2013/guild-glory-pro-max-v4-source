package A;
/* renamed from: A.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0007d extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ r0.W0 f118e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ long f119f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ boolean f120g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ S.q f121h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ A.InterfaceC0018o f122i;

    public C0007d(r0.W0 r1, long r2, boolean r4, S.q r5, A.InterfaceC0018o r6) {
            r0 = this;
            r0.f118e = r1
            r0.f119f = r2
            r0.f120g = r4
            r0.f121h = r5
            r0.f122i = r6
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            G.p r8 = (G.C0113p) r8
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r9 = r9 & 3
            r0 = 2
            if (r9 != r0) goto L18
            boolean r9 = r8.B()
            if (r9 != 0) goto L14
            goto L18
        L14:
            r8.P()
            goto L3a
        L18:
            G.T0 r9 = r0.AbstractC0833m0.f6842q
            r0.W0 r0 = r7.f118e
            G.q0 r9 = r9.a(r0)
            A.c r6 = new A.c
            S.q r4 = r7.f121h
            A.o r5 = r7.f122i
            long r1 = r7.f119f
            boolean r3 = r7.f120g
            r0 = r6
            r0.<init>(r1, r3, r4, r5)
            r0 = -1426434671(0xffffffffaafa5591, float:-4.4468295E-13)
            O.o r0 = O.t.b(r0, r6, r8)
            r1 = 56
            G.C0089d.a(r9, r0, r8, r1)
        L3a:
            r1.m r8 = r1.C0871m.f7018a
            return r8
    }
}
