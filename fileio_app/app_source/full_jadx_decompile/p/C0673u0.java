package p;
/* renamed from: p.u0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0673u0 {

    /* renamed from: a  reason: collision with root package name */
    public p.InterfaceC0658m0 f5868a;

    /* renamed from: b  reason: collision with root package name */
    public n.c0 f5869b;

    /* renamed from: c  reason: collision with root package name */
    public p.C0657m f5870c;

    /* renamed from: d  reason: collision with root package name */
    public p.EnumC0631N f5871d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f5872e;

    /* renamed from: f  reason: collision with root package name */
    public F0.n f5873f;

    /* renamed from: g  reason: collision with root package name */
    public int f5874g;

    /* renamed from: h  reason: collision with root package name */
    public p.U f5875h;

    /* renamed from: i  reason: collision with root package name */
    public final p.C0667r0 f5876i;

    /* renamed from: j  reason: collision with root package name */
    public final A.h0 f5877j;

    public C0673u0(p.InterfaceC0658m0 r1, n.c0 r2, p.C0657m r3, p.EnumC0631N r4, boolean r5, F0.n r6) {
            r0 = this;
            r0.<init>()
            r0.f5868a = r1
            r0.f5869b = r2
            r0.f5870c = r3
            r0.f5871d = r4
            r0.f5872e = r5
            r0.f5873f = r6
            r1 = 1
            r0.f5874g = r1
            p.X r1 = androidx.compose.foundation.gestures.a.f3455a
            r0.f5875h = r1
            p.r0 r1 = new p.r0
            r1.<init>(r0)
            r0.f5876i = r1
            A.h0 r1 = new A.h0
            r2 = 24
            r1.<init>(r2, r0)
            r0.f5877j = r1
            return
    }

    public static final long a(p.C0673u0 r15, p.U r16, long r17, int r19) {
            r0 = r15
            r1 = r17
            F0.n r3 = r0.f5873f
            java.lang.Object r3 = r3.f1269b
            j0.e r3 = (j0.e) r3
            r4 = 0
            if (r3 == 0) goto L17
            boolean r5 = r3.f2873p
            if (r5 == 0) goto L17
            q0.p0 r3 = q0.AbstractC0754f.k(r3)
            j0.e r3 = (j0.e) r3
            goto L18
        L17:
            r3 = r4
        L18:
            r5 = 0
            r12 = r19
            if (r3 == 0) goto L24
            long r7 = r3.A0(r1, r12)
            r13 = r7
            goto L25
        L24:
            r13 = r5
        L25:
            long r1 = Y.c.g(r1, r13)
            p.N r3 = r0.f5871d
            p.N r7 = p.EnumC0631N.f5647e
            r8 = 0
            if (r3 != r7) goto L36
            r3 = 1
        L31:
            long r7 = Y.c.a(r1, r8, r3)
            goto L38
        L36:
            r3 = 2
            goto L31
        L38:
            long r7 = r15.d(r7)
            float r3 = r15.f(r7)
            r7 = r16
            float r3 = r7.a(r3)
            long r7 = r15.g(r3)
            long r10 = r15.d(r7)
            long r1 = Y.c.g(r1, r10)
            F0.n r0 = r0.f5873f
            java.lang.Object r0 = r0.f1269b
            j0.e r0 = (j0.e) r0
            if (r0 == 0) goto L65
            boolean r3 = r0.f2873p
            if (r3 == 0) goto L65
            q0.p0 r0 = q0.AbstractC0754f.k(r0)
            r4 = r0
            j0.e r4 = (j0.e) r4
        L65:
            r7 = r4
            if (r7 == 0) goto L72
            r8 = r10
            r3 = r10
            r10 = r1
            r12 = r19
            long r5 = r7.y0(r8, r10, r12)
            goto L73
        L72:
            r3 = r10
        L73:
            long r0 = Y.c.h(r13, r3)
            long r0 = Y.c.h(r0, r5)
            return r0
    }

    public final java.lang.Object b(long r12, x1.c r14) {
            r11 = this;
            boolean r0 = r14 instanceof p.C0662o0
            if (r0 == 0) goto L13
            r0 = r14
            p.o0 r0 = (p.C0662o0) r0
            int r1 = r0.f5837j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5837j = r1
            goto L18
        L13:
            p.o0 r0 = new p.o0
            r0.<init>(r11, r14)
        L18:
            java.lang.Object r14 = r0.f5835h
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f5837j
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            D1.s r12 = r0.f5834g
            Y.d.o0(r14)
            goto L53
        L29:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L31:
            Y.d.o0(r14)
            D1.s r14 = new D1.s
            r14.<init>()
            r14.f942d = r12
            n.V r2 = n.V.f4986d
            p.q0 r10 = new p.q0
            r9 = 0
            r4 = r10
            r5 = r11
            r6 = r14
            r7 = r12
            r4.<init>(r5, r6, r7, r9)
            r0.f5834g = r14
            r0.f5837j = r3
            java.lang.Object r12 = r11.e(r2, r10, r0)
            if (r12 != r1) goto L52
            return r1
        L52:
            r12 = r14
        L53:
            long r12 = r12.f942d
            L0.o r14 = new L0.o
            r14.<init>(r12)
            return r14
    }

    public final float c(float r2) {
            r1 = this;
            boolean r0 = r1.f5872e
            if (r0 == 0) goto L7
            r0 = -1
            float r0 = (float) r0
            float r2 = r2 * r0
        L7:
            return r2
    }

    public final long d(long r2) {
            r1 = this;
            boolean r0 = r1.f5872e
            if (r0 == 0) goto La
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            long r2 = Y.c.i(r0, r2)
        La:
            return r2
    }

    public final java.lang.Object e(n.V r4, kotlin.jvm.functions.Function2 r5, x1.c r6) {
            r3 = this;
            p.m0 r0 = r3.f5868a
            p.t0 r1 = new p.t0
            r2 = 0
            r1.<init>(r3, r5, r2)
            java.lang.Object r4 = r0.b(r4, r1, r6)
            w1.a r5 = w1.a.f7763d
            if (r4 != r5) goto L11
            return r4
        L11:
            r1.m r4 = r1.C0871m.f7018a
            return r4
    }

    public final float f(long r3) {
            r2 = this;
            p.N r0 = r2.f5871d
            p.N r1 = p.EnumC0631N.f5647e
            if (r0 != r1) goto Lb
            float r3 = Y.c.d(r3)
            goto Lf
        Lb:
            float r3 = Y.c.e(r3)
        Lf:
            return r3
    }

    public final long g(float r4) {
            r3 = this;
            r0 = 0
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 != 0) goto L8
            r0 = 0
            goto L17
        L8:
            p.N r1 = r3.f5871d
            p.N r2 = p.EnumC0631N.f5647e
            if (r1 != r2) goto L13
            long r0 = Y.d.z(r4, r0)
            goto L17
        L13:
            long r0 = Y.d.z(r0, r4)
        L17:
            return r0
    }
}
