package x0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final S.p f7831a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f7832b;

    /* renamed from: c  reason: collision with root package name */
    public final q0.C0743D f7833c;

    /* renamed from: d  reason: collision with root package name */
    public final x0.i f7834d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f7835e;

    /* renamed from: f  reason: collision with root package name */
    public x0.m f7836f;

    /* renamed from: g  reason: collision with root package name */
    public final int f7837g;

    public m(S.p r1, boolean r2, q0.C0743D r3, x0.i r4) {
            r0 = this;
            r0.<init>()
            r0.f7831a = r1
            r0.f7832b = r2
            r0.f7833c = r3
            r0.f7834d = r4
            int r1 = r3.f6100e
            r0.f7837g = r1
            return
    }

    public static /* synthetic */ java.util.List h(x0.m r2, boolean r3, int r4) {
            r0 = r4 & 1
            r1 = 0
            if (r0 == 0) goto La
            boolean r0 = r2.f7832b
            r0 = r0 ^ 1
            goto Lb
        La:
            r0 = r1
        Lb:
            r4 = r4 & 2
            if (r4 == 0) goto L10
            r3 = r1
        L10:
            java.util.List r2 = r2.g(r0, r3, r1)
            return r2
    }

    public final x0.m a(x0.f r6, kotlin.jvm.functions.Function1 r7) {
            r5 = this;
            x0.i r0 = new x0.i
            r0.<init>()
            r1 = 0
            r0.f7826e = r1
            r0.f7827f = r1
            r7.invoke(r0)
            x0.m r2 = new x0.m
            x0.k r3 = new x0.k
            r3.<init>(r7)
            q0.D r7 = new q0.D
            int r4 = r5.f7837g
            if (r6 == 0) goto L1f
            r6 = 1000000000(0x3b9aca00, float:0.0047237873)
        L1d:
            int r4 = r4 + r6
            goto L23
        L1f:
            r6 = 2000000000(0x77359400, float:3.682842E33)
            goto L1d
        L23:
            r6 = 1
            r7.<init>(r4, r6)
            r2.<init>(r3, r1, r7, r0)
            r2.f7835e = r6
            r2.f7836f = r5
            return r2
    }

    public final void b(q0.C0743D r6, java.util.ArrayList r7, boolean r8) {
            r5 = this;
            I.d r6 = r6.u()
            int r0 = r6.f1755f
            if (r0 <= 0) goto L36
            java.lang.Object[] r6 = r6.f1753d
            r1 = 0
        Lb:
            r2 = r6[r1]
            q0.D r2 = (q0.C0743D) r2
            boolean r3 = r2.D()
            if (r3 == 0) goto L32
            if (r8 != 0) goto L1b
            boolean r3 = r2.f6096G
            if (r3 != 0) goto L32
        L1b:
            G.t r3 = r2.f6120y
            r4 = 8
            boolean r3 = r3.f(r4)
            if (r3 == 0) goto L2f
            boolean r3 = r5.f7832b
            x0.m r2 = Y.h.c(r2, r3)
            r7.add(r2)
            goto L32
        L2f:
            r5.b(r2, r7, r8)
        L32:
            int r1 = r1 + 1
            if (r1 < r0) goto Lb
        L36:
            return
    }

    public final q0.Z c() {
            r2 = this;
            boolean r0 = r2.f7835e
            if (r0 == 0) goto L11
            x0.m r0 = r2.j()
            if (r0 == 0) goto Lf
            q0.Z r0 = r0.c()
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
        L11:
            q0.D r0 = r2.f7833c
            q0.m0 r0 = Y.h.u(r0)
            if (r0 == 0) goto L1a
            goto L1c
        L1a:
            S.p r0 = r2.f7831a
        L1c:
            r1 = 8
            q0.Z r0 = q0.AbstractC0754f.r(r0, r1)
            return r0
    }

    public final void d(java.util.List r6) {
            r5 = this;
            r0 = 0
            java.util.List r1 = r5.o(r0, r0)
            int r2 = r1.size()
        L9:
            if (r0 >= r2) goto L27
            java.lang.Object r3 = r1.get(r0)
            x0.m r3 = (x0.m) r3
            boolean r4 = r3.l()
            if (r4 == 0) goto L1b
            r6.add(r3)
            goto L24
        L1b:
            x0.i r4 = r3.f7834d
            boolean r4 = r4.f7827f
            if (r4 != 0) goto L24
            r3.d(r6)
        L24:
            int r0 = r0 + 1
            goto L9
        L27:
            return
    }

    public final Y.e e() {
            r3 = this;
            q0.Z r0 = r3.c()
            if (r0 == 0) goto L1c
            S.p r1 = r0.I0()
            boolean r1 = r1.f2873p
            if (r1 == 0) goto Lf
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 == 0) goto L1c
            o0.p r1 = o0.AbstractC0542S.g(r0)
            r2 = 1
            Y.e r0 = r1.W(r0, r2)
            goto L1e
        L1c:
            Y.e r0 = Y.e.f3096e
        L1e:
            return r0
    }

    public final Y.e f() {
            r2 = this;
            q0.Z r0 = r2.c()
            if (r0 == 0) goto L17
            S.p r1 = r0.I0()
            boolean r1 = r1.f2873p
            if (r1 == 0) goto Lf
            goto L10
        Lf:
            r0 = 0
        L10:
            if (r0 == 0) goto L17
            Y.e r0 = o0.AbstractC0542S.e(r0)
            goto L19
        L17:
            Y.e r0 = Y.e.f3096e
        L19:
            return r0
    }

    public final java.util.List g(boolean r1, boolean r2, boolean r3) {
            r0 = this;
            if (r1 != 0) goto Lb
            x0.i r1 = r0.f7834d
            boolean r1 = r1.f7827f
            if (r1 == 0) goto Lb
            s1.t r1 = s1.t.f7169d
            return r1
        Lb:
            boolean r1 = r0.l()
            if (r1 == 0) goto L1a
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.d(r1)
            return r1
        L1a:
            java.util.List r1 = r0.o(r2, r3)
            return r1
    }

    public final x0.i i() {
            r3 = this;
            boolean r0 = r3.l()
            x0.i r1 = r3.f7834d
            if (r0 == 0) goto L20
            x0.i r0 = new x0.i
            r0.<init>()
            boolean r2 = r1.f7826e
            r0.f7826e = r2
            boolean r2 = r1.f7827f
            r0.f7827f = r2
            java.util.LinkedHashMap r2 = r0.f7825d
            java.util.LinkedHashMap r1 = r1.f7825d
            r2.putAll(r1)
            r3.n(r0)
            return r0
        L20:
            return r1
    }

    public final x0.m j() {
            r6 = this;
            x0.m r0 = r6.f7836f
            if (r0 == 0) goto L5
            return r0
        L5:
            r0 = 0
            q0.D r1 = r6.f7833c
            boolean r2 = r6.f7832b
            if (r2 == 0) goto L26
            x0.l r3 = x0.l.f7830e
            q0.D r4 = r1.s()
        L12:
            if (r4 == 0) goto L26
            java.lang.Object r5 = r3.invoke(r4)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L21
            goto L27
        L21:
            q0.D r4 = r4.s()
            goto L12
        L26:
            r4 = r0
        L27:
            if (r4 != 0) goto L41
            q0.D r1 = r1.s()
        L2d:
            if (r1 == 0) goto L40
            r3 = 8
            G.t r4 = r1.f6120y
            boolean r3 = r4.f(r3)
            if (r3 == 0) goto L3b
            r4 = r1
            goto L41
        L3b:
            q0.D r1 = r1.s()
            goto L2d
        L40:
            r4 = r0
        L41:
            if (r4 != 0) goto L44
            return r0
        L44:
            x0.m r0 = Y.h.c(r4, r2)
            return r0
    }

    public final x0.i k() {
            r1 = this;
            x0.i r0 = r1.f7834d
            return r0
    }

    public final boolean l() {
            r1 = this;
            boolean r0 = r1.f7832b
            if (r0 == 0) goto Lc
            x0.i r0 = r1.f7834d
            boolean r0 = r0.f7826e
            if (r0 == 0) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
    }

    public final boolean m() {
            r3 = this;
            boolean r0 = r3.f7835e
            if (r0 != 0) goto L2c
            r0 = 4
            r1 = 1
            java.util.List r0 = h(r3, r1, r0)
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L2c
            q0.D r0 = r3.f7833c
            q0.D r0 = r0.s()
        L16:
            if (r0 == 0) goto L28
            x0.i r2 = r0.o()
            if (r2 == 0) goto L23
            boolean r2 = r2.f7826e
            if (r2 != r1) goto L23
            goto L29
        L23:
            q0.D r0 = r0.s()
            goto L16
        L28:
            r0 = 0
        L29:
            if (r0 != 0) goto L2c
            goto L2d
        L2c:
            r1 = 0
        L2d:
            return r1
    }

    public final void n(x0.i r11) {
            r10 = this;
            x0.i r0 = r10.f7834d
            boolean r0 = r0.f7827f
            if (r0 != 0) goto L5c
            r0 = 0
            java.util.List r1 = r10.o(r0, r0)
            int r2 = r1.size()
        Lf:
            if (r0 >= r2) goto L5c
            java.lang.Object r3 = r1.get(r0)
            x0.m r3 = (x0.m) r3
            boolean r4 = r3.l()
            if (r4 != 0) goto L59
            x0.i r4 = r3.f7834d
            java.util.LinkedHashMap r4 = r4.f7825d
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L29:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L56
            java.lang.Object r5 = r4.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r6 = r5.getKey()
            x0.s r6 = (x0.s) r6
            java.lang.Object r5 = r5.getValue()
            java.util.LinkedHashMap r7 = r11.f7825d
            java.lang.Object r8 = r7.get(r6)
            java.lang.String r9 = "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>"
            D1.i.c(r6, r9)
            kotlin.jvm.functions.Function2 r9 = r6.f7888b
            java.lang.Object r5 = r9.invoke(r8, r5)
            if (r5 == 0) goto L29
            r7.put(r6, r5)
            goto L29
        L56:
            r3.n(r11)
        L59:
            int r0 = r0 + 1
            goto Lf
        L5c:
            return
    }

    public final java.util.List o(boolean r6, boolean r7) {
            r5 = this;
            boolean r0 = r5.f7835e
            if (r0 == 0) goto L7
            s1.t r6 = s1.t.f7169d
            return r6
        L7:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            q0.D r1 = r5.f7833c
            r5.b(r1, r0, r7)
            if (r6 == 0) goto L72
            x0.s r6 = x0.p.f7877s
            x0.i r7 = r5.f7834d
            java.util.LinkedHashMap r1 = r7.f7825d
            java.lang.Object r6 = r1.get(r6)
            r2 = 0
            if (r6 != 0) goto L21
            r6 = r2
        L21:
            x0.f r6 = (x0.f) r6
            if (r6 == 0) goto L3d
            boolean r3 = r7.f7826e
            if (r3 == 0) goto L3d
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L3d
            r0.x0 r3 = new r0.x0
            r4 = 11
            r3.<init>(r4, r6)
            x0.m r6 = r5.a(r6, r3)
            r0.add(r6)
        L3d:
            x0.s r6 = x0.p.f7859a
            boolean r3 = r1.containsKey(r6)
            if (r3 == 0) goto L72
            boolean r3 = r0.isEmpty()
            if (r3 != 0) goto L72
            boolean r7 = r7.f7826e
            if (r7 == 0) goto L72
            java.lang.Object r6 = r1.get(r6)
            if (r6 != 0) goto L56
            r6 = r2
        L56:
            java.util.List r6 = (java.util.List) r6
            if (r6 == 0) goto L61
            java.lang.Object r6 = s1.l.Q(r6)
            java.lang.String r6 = (java.lang.String) r6
            goto L62
        L61:
            r6 = r2
        L62:
            if (r6 == 0) goto L72
            D.l r7 = new D.l
            r1 = 2
            r7.<init>(r6, r1)
            x0.m r6 = r5.a(r2, r7)
            r7 = 0
            r0.add(r7, r6)
        L72:
            return r0
    }
}
