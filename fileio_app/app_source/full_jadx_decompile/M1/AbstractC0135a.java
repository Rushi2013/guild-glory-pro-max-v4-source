package M1;
/* renamed from: M1.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0135a extends M1.d0 implements v1.d, M1.InterfaceC0156w {

    /* renamed from: f  reason: collision with root package name */
    public final v1.i f1983f;

    public AbstractC0135a(v1.i r1, boolean r2) {
            r0 = this;
            r0.<init>(r2)
            M1.t r2 = M1.C0153t.f2034e
            v1.g r2 = r1.j(r2)
            M1.U r2 = (M1.U) r2
            r0.T(r2)
            v1.i r1 = r1.o(r0)
            r0.f1983f = r1
            return
    }

    @Override // M1.d0
    public final java.lang.String H() {
            r2 = this;
            java.lang.Class r0 = r2.getClass()
            java.lang.String r0 = r0.getSimpleName()
            java.lang.String r1 = " was cancelled"
            java.lang.String r0 = r0.concat(r1)
            return r0
    }

    @Override // M1.d0
    public final void S(M1.C0149o r2) {
            r1 = this;
            v1.i r0 = r1.f1983f
            M1.AbstractC0157x.k(r2, r0)
            return
    }

    @Override // M1.d0
    public final void Y(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof M1.C0147m
            if (r0 == 0) goto L17
            M1.m r3 = (M1.C0147m) r3
            java.lang.Throwable r0 = r3.f2019a
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = M1.C0147m.f2018b
            int r3 = r1.get(r3)
            if (r3 == 0) goto L12
            r3 = 1
            goto L13
        L12:
            r3 = 0
        L13:
            r2.e0(r0, r3)
            goto L1a
        L17:
            r2.f0(r3)
        L1a:
            return
    }

    public void e0(java.lang.Throwable r1, boolean r2) {
            r0 = this;
            return
    }

    public void f0(java.lang.Object r1) {
            r0 = this;
            return
    }

    public final void g0(int r3, M1.AbstractC0135a r4, kotlin.jvm.functions.Function2 r5) {
            r2 = this;
            int r3 = m.AbstractC0457g.c(r3)
            if (r3 == 0) goto L50
            r0 = 1
            if (r3 == r0) goto L53
            r0 = 2
            if (r3 == r0) goto L3d
            r1 = 3
            if (r3 != r1) goto L37
            v1.i r3 = r2.f1983f     // Catch: java.lang.Throwable -> L28
            r1 = 0
            java.lang.Object r1 = R1.a.m(r3, r1)     // Catch: java.lang.Throwable -> L28
            D1.w.d(r0, r5)     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r4 = r5.invoke(r4, r2)     // Catch: java.lang.Throwable -> L2a
            R1.a.g(r3, r1)     // Catch: java.lang.Throwable -> L28
            w1.a r3 = w1.a.f7763d
            if (r4 == r3) goto L53
            r2.r(r4)
            goto L53
        L28:
            r3 = move-exception
            goto L2f
        L2a:
            r4 = move-exception
            R1.a.g(r3, r1)     // Catch: java.lang.Throwable -> L28
            throw r4     // Catch: java.lang.Throwable -> L28
        L2f:
            r1.i r3 = Y.d.O(r3)
            r2.r(r3)
            goto L53
        L37:
            M1.o r3 = new M1.o
            r3.<init>()
            throw r3
        L3d:
            java.lang.String r3 = "<this>"
            D1.i.e(r5, r3)
            v1.d r3 = Y.h.l(r5, r4, r2)
            v1.d r3 = Y.h.w(r3)
            r1.m r4 = r1.C0871m.f7018a
            r3.r(r4)
            goto L53
        L50:
            F1.a.f0(r5, r4, r2)
        L53:
            return
    }

    @Override // v1.d
    public final v1.i l() {
            r1 = this;
            v1.i r0 = r1.f1983f
            return r0
    }

    @Override // M1.InterfaceC0156w
    public final v1.i n() {
            r1 = this;
            v1.i r0 = r1.f1983f
            return r0
    }

    @Override // v1.d
    public final void r(java.lang.Object r3) {
            r2 = this;
            java.lang.Throwable r0 = r1.AbstractC0868j.a(r3)
            if (r0 != 0) goto L7
            goto Ld
        L7:
            M1.m r3 = new M1.m
            r1 = 0
            r3.<init>(r0, r1)
        Ld:
            java.lang.Object r3 = r2.V(r3)
            R1.u r0 = M1.AbstractC0157x.f2040e
            if (r3 != r0) goto L16
            return
        L16:
            r2.D(r3)
            return
    }
}
