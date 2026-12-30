package s;
/* renamed from: s.r  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0890r extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ s.u f7122h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ int f7123i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ int f7124j;

    public C0890r(s.u r1, int r2, int r3, v1.d r4) {
            r0 = this;
            r0.f7122h = r1
            r0.f7123i = r2
            r0.f7124j = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            s.r r4 = new s.r
            int r0 = r3.f7123i
            int r1 = r3.f7124j
            s.u r2 = r3.f7122h
            r4.<init>(r2, r0, r1, r5)
            return r4
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r5) {
            r4 = this;
            Y.d.o0(r5)
            s.u r5 = r4.f7122h
            C.F r0 = r5.f7133d
            java.lang.Object r1 = r0.f332b
            G.g0 r1 = (G.C0096g0) r1
            int r1 = r1.g()
            int r2 = r4.f7123i
            int r3 = r4.f7124j
            if (r1 != r2) goto L1f
            java.lang.Object r1 = r0.f333c
            G.g0 r1 = (G.C0096g0) r1
            int r1 = r1.g()
            if (r1 == r3) goto L24
        L1f:
            androidx.compose.foundation.lazy.layout.a r1 = r5.f7142m
            r1.c()
        L24:
            r0.e(r2, r3)
            r1 = 0
            r0.f334d = r1
            q0.D r5 = r5.f7139j
            if (r5 == 0) goto L31
            r5.k()
        L31:
            r1.m r5 = r1.C0871m.f7018a
            return r5
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            p.U r1 = (p.U) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            s.r r1 = (s.C0890r) r1
            r1.m r2 = r1.C0871m.f7018a
            r1.d(r2)
            return r2
    }
}
