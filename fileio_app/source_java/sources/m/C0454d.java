package m;
/* renamed from: m.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0454d {

    /* renamed from: a  reason: collision with root package name */
    public final y.s f4779a;

    /* renamed from: b  reason: collision with root package name */
    public final java.lang.Object f4780b;

    /* renamed from: c  reason: collision with root package name */
    public final m.C0460j f4781c;

    /* renamed from: d  reason: collision with root package name */
    public final G.C0102j0 f4782d;

    /* renamed from: e  reason: collision with root package name */
    public final G.C0102j0 f4783e;

    /* renamed from: f  reason: collision with root package name */
    public final m.O f4784f;

    /* renamed from: g  reason: collision with root package name */
    public final m.AbstractC0465o f4785g;

    /* renamed from: h  reason: collision with root package name */
    public final m.AbstractC0465o f4786h;

    /* renamed from: i  reason: collision with root package name */
    public final m.AbstractC0465o f4787i;

    /* renamed from: j  reason: collision with root package name */
    public final m.AbstractC0465o f4788j;

    public C0454d(java.lang.Object r3, y.s r4, java.lang.Object r5, int r6) {
            r2 = this;
            r6 = r6 & 4
            r0 = 0
            if (r6 == 0) goto L6
            r5 = r0
        L6:
            r2.<init>()
            r2.f4779a = r4
            r2.f4780b = r5
            m.j r6 = new m.j
            r1 = 60
            r6.<init>(r4, r3, r0, r1)
            r2.f4781c = r6
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            G.W r0 = G.W.f1429i
            G.j0 r4 = G.C0089d.J(r4, r0)
            r2.f4782d = r4
            G.j0 r3 = G.C0089d.J(r3, r0)
            r2.f4783e = r3
            m.O r3 = new m.O
            r3.<init>()
            r2.f4784f = r3
            m.Q r3 = new m.Q
            r3.<init>(r5)
            m.o r3 = r6.f4840f
            boolean r4 = r3 instanceof m.C0461k
            if (r4 == 0) goto L3b
            m.k r5 = m.AbstractC0455e.f4806e
            goto L4b
        L3b:
            boolean r5 = r3 instanceof m.C0462l
            if (r5 == 0) goto L42
            m.l r5 = m.AbstractC0455e.f4807f
            goto L4b
        L42:
            boolean r5 = r3 instanceof m.C0463m
            if (r5 == 0) goto L49
            m.m r5 = m.AbstractC0455e.f4808g
            goto L4b
        L49:
            m.n r5 = m.AbstractC0455e.f4809h
        L4b:
            r2.f4785g = r5
            if (r4 == 0) goto L52
            m.k r3 = m.AbstractC0455e.f4802a
            goto L62
        L52:
            boolean r4 = r3 instanceof m.C0462l
            if (r4 == 0) goto L59
            m.l r3 = m.AbstractC0455e.f4803b
            goto L62
        L59:
            boolean r3 = r3 instanceof m.C0463m
            if (r3 == 0) goto L60
            m.m r3 = m.AbstractC0455e.f4804c
            goto L62
        L60:
            m.n r3 = m.AbstractC0455e.f4805d
        L62:
            r2.f4786h = r3
            r2.f4787i = r5
            r2.f4788j = r3
            return
    }

    public static final java.lang.Object a(m.C0454d r8, java.lang.Object r9) {
            m.o r0 = r8.f4785g
            m.o r1 = r8.f4787i
            boolean r0 = D1.i.a(r1, r0)
            m.o r2 = r8.f4788j
            if (r0 == 0) goto L15
            m.o r0 = r8.f4786h
            boolean r0 = D1.i.a(r2, r0)
            if (r0 == 0) goto L15
            goto L62
        L15:
            y.s r8 = r8.f4779a
            java.lang.Object r0 = r8.f7949e
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            java.lang.Object r0 = r0.invoke(r9)
            m.o r0 = (m.AbstractC0465o) r0
            int r3 = r0.b()
            r4 = 0
            r5 = r4
        L27:
            if (r4 >= r3) goto L58
            float r6 = r0.a(r4)
            float r7 = r1.a(r4)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 < 0) goto L41
            float r6 = r0.a(r4)
            float r7 = r2.a(r4)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 <= 0) goto L55
        L41:
            float r5 = r0.a(r4)
            float r6 = r1.a(r4)
            float r7 = r2.a(r4)
            float r5 = a.AbstractC0220a.t(r5, r6, r7)
            r0.e(r5, r4)
            r5 = 1
        L55:
            int r4 = r4 + 1
            goto L27
        L58:
            if (r5 == 0) goto L62
            java.lang.Object r8 = r8.f7950f
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.lang.Object r9 = r8.invoke(r0)
        L62:
            return r9
    }

    public static final void b(m.C0454d r3) {
            m.j r0 = r3.f4781c
            m.o r1 = r0.f4840f
            r1.d()
            r1 = -9223372036854775808
            r0.f4841g = r1
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            G.j0 r3 = r3.f4782d
            r3.setValue(r0)
            return
    }

    public static java.lang.Object c(m.C0454d r15, java.lang.Object r16, m.InterfaceC0474y r17, kotlin.jvm.functions.Function1 r18, v1.d r19, int r20) {
            r8 = r15
            y.s r0 = r8.f4779a
            java.lang.Object r0 = r0.f7950f
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            m.j r1 = r8.f4781c
            m.o r1 = r1.f4840f
            java.lang.Object r2 = r0.invoke(r1)
            r0 = r20 & 8
            if (r0 == 0) goto L16
            r0 = 0
            r6 = r0
            goto L18
        L16:
            r6 = r18
        L18:
            java.lang.Object r12 = r15.d()
            m.Y r3 = new m.Y
            y.s r11 = r8.f4779a
            java.lang.Object r0 = r11.f7949e
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            java.lang.Object r0 = r0.invoke(r2)
            r14 = r0
            m.o r14 = (m.AbstractC0465o) r14
            r9 = r3
            r10 = r17
            r13 = r16
            r9.<init>(r10, r11, r12, r13, r14)
            m.j r0 = r8.f4781c
            long r4 = r0.f4841g
            m.b r9 = new m.b
            r7 = 0
            r0 = r9
            r1 = r15
            r0.<init>(r1, r2, r3, r4, r6, r7)
            m.O r0 = r8.f4784f
            r1 = r19
            java.lang.Object r0 = m.O.a(r0, r9, r1)
            return r0
    }

    public final java.lang.Object d() {
            r1 = this;
            m.j r0 = r1.f4781c
            G.j0 r0 = r0.f4839e
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    public final java.lang.Object e(java.lang.Object r3, v1.d r4) {
            r2 = this;
            m.c r0 = new m.c
            r1 = 0
            r0.<init>(r2, r3, r1)
            m.O r3 = r2.f4784f
            java.lang.Object r3 = m.O.a(r3, r0, r4)
            w1.a r4 = w1.a.f7763d
            if (r3 != r4) goto L11
            return r3
        L11:
            r1.m r3 = r1.C0871m.f7018a
            return r3
    }
}
