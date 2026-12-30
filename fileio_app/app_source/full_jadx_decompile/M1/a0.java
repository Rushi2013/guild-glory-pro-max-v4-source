package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a0 extends M1.Y {

    /* renamed from: h  reason: collision with root package name */
    public final M1.d0 f1984h;

    /* renamed from: i  reason: collision with root package name */
    public final M1.b0 f1985i;

    /* renamed from: j  reason: collision with root package name */
    public final M1.C0144j f1986j;

    /* renamed from: k  reason: collision with root package name */
    public final java.lang.Object f1987k;

    public a0(M1.d0 r1, M1.b0 r2, M1.C0144j r3, java.lang.Object r4) {
            r0 = this;
            r0.<init>()
            r0.f1984h = r1
            r0.f1985i = r2
            r0.f1986j = r3
            r0.f1987k = r4
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Object r1) {
            r0 = this;
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            r0.k(r1)
            r1.m r1 = r1.C0871m.f7018a
            return r1
    }

    @Override // M1.Y
    public final void k(java.lang.Throwable r8) {
            r7 = this;
            M1.j r8 = r7.f1986j
            M1.d0 r0 = r7.f1984h
            r0.getClass()
            M1.j r8 = M1.d0.W(r8)
            M1.b0 r1 = r7.f1985i
            java.lang.Object r2 = r7.f1987k
            if (r8 == 0) goto L29
        L11:
            M1.d0 r3 = r8.f2012h
            M1.a0 r4 = new M1.a0
            r4.<init>(r0, r1, r8, r2)
            r5 = 0
            r6 = 1
            M1.E r3 = M1.AbstractC0157x.l(r3, r5, r4, r6)
            M1.h0 r4 = M1.h0.f2011d
            if (r3 == r4) goto L23
            goto L30
        L23:
            M1.j r8 = M1.d0.W(r8)
            if (r8 != 0) goto L11
        L29:
            java.lang.Object r8 = r0.L(r1, r2)
            r0.B(r8)
        L30:
            return
    }
}
