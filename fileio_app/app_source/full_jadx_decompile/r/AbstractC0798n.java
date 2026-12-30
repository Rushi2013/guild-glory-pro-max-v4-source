package r;
/* renamed from: r.n  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0798n {

    /* renamed from: a  reason: collision with root package name */
    public static final java.util.HashMap f6515a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final java.util.HashMap f6516b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final r.C0797m f6517c = null;

    static {
            r0 = 1
            java.util.HashMap r0 = c(r0)
            r.AbstractC0798n.f6515a = r0
            r0 = 0
            java.util.HashMap r0 = c(r0)
            r.AbstractC0798n.f6516b = r0
            r.m r0 = r.C0797m.f6512b
            r.AbstractC0798n.f6517c = r0
            return
    }

    public static final void a(S.q r5, G.C0113p r6, int r7) {
            r0 = -211209833(0xfffffffff3693197, float:-1.8475509E31)
            r6.W(r0)
            r0 = r7 & 6
            r1 = 2
            if (r0 != 0) goto L16
            boolean r0 = r6.f(r5)
            if (r0 == 0) goto L13
            r0 = 4
            goto L14
        L13:
            r0 = r1
        L14:
            r0 = r0 | r7
            goto L17
        L16:
            r0 = r7
        L17:
            r0 = r0 & 3
            if (r0 != r1) goto L26
            boolean r0 = r6.B()
            if (r0 != 0) goto L22
            goto L26
        L22:
            r6.P()
            goto L71
        L26:
            int r0 = r6.f1510P
            S.q r1 = S.a.d(r6, r5)
            G.n0 r2 = r6.m()
            q0.i r3 = q0.InterfaceC0758j.f6322c
            r3.getClass()
            q0.n r3 = q0.C0757i.f6317b
            r6.Y()
            boolean r4 = r6.f1509O
            if (r4 == 0) goto L42
            r6.l(r3)
            goto L45
        L42:
            r6.h0()
        L45:
            q0.h r3 = q0.C0757i.f6320e
            r.m r4 = r.AbstractC0798n.f6517c
            G.C0089d.Q(r6, r4, r3)
            q0.h r3 = q0.C0757i.f6319d
            G.C0089d.Q(r6, r2, r3)
            q0.h r2 = q0.C0757i.f6318c
            G.C0089d.Q(r6, r1, r2)
            q0.h r1 = q0.C0757i.f6321f
            boolean r2 = r6.f1509O
            if (r2 != 0) goto L6a
            java.lang.Object r2 = r6.K()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r2 = D1.i.a(r2, r3)
            if (r2 != 0) goto L6d
        L6a:
            A.AbstractC0016m.k(r0, r6, r0, r1)
        L6d:
            r0 = 1
            r6.p(r0)
        L71:
            G.s0 r6 = r6.t()
            if (r6 == 0) goto L7f
            O0.u r0 = new O0.u
            r1 = 3
            r0.<init>(r7, r1, r5)
            r6.f1552d = r0
        L7f:
            return
    }

    public static final void b(o0.AbstractC0536L r6, o0.AbstractC0537M r7, o0.InterfaceC0528D r8, L0.k r9, int r10, int r11, S.i r12) {
            java.lang.Object r8 = r8.t()
            boolean r0 = r8 instanceof r.C0795k
            if (r0 == 0) goto Lb
            r.k r8 = (r.C0795k) r8
            goto Lc
        Lb:
            r8 = 0
        Lc:
            if (r8 == 0) goto L15
            S.i r8 = r8.f6507q
            if (r8 != 0) goto L13
            goto L15
        L13:
            r0 = r8
            goto L16
        L15:
            r0 = r12
        L16:
            int r8 = r7.f5239d
            int r12 = r7.f5240e
            long r1 = i0.c.c(r8, r12)
            long r3 = i0.c.c(r10, r11)
            r5 = r9
            long r8 = r0.a(r1, r3, r5)
            o0.AbstractC0536L.e(r6, r7, r8)
            return
    }

    public static final java.util.HashMap c(boolean r2) {
            java.util.HashMap r0 = new java.util.HashMap
            r1 = 9
            r0.<init>(r1)
            S.i r1 = S.b.f2833d
            d(r0, r2, r1)
            S.i r1 = S.b.f2834e
            d(r0, r2, r1)
            S.i r1 = S.b.f2835f
            d(r0, r2, r1)
            S.i r1 = S.b.f2836g
            d(r0, r2, r1)
            S.i r1 = S.b.f2837h
            d(r0, r2, r1)
            S.i r1 = S.b.f2838i
            d(r0, r2, r1)
            S.i r1 = S.b.f2839j
            d(r0, r2, r1)
            S.i r1 = S.b.f2840k
            d(r0, r2, r1)
            S.i r1 = S.b.f2841l
            d(r0, r2, r1)
            return r0
    }

    public static final void d(java.util.HashMap r1, boolean r2, S.i r3) {
            r.q r0 = new r.q
            r0.<init>(r3, r2)
            r1.put(r3, r0)
            return
    }

    public static final o0.InterfaceC0529E e(S.i r1, boolean r2) {
            if (r2 == 0) goto L5
            java.util.HashMap r0 = r.AbstractC0798n.f6515a
            goto L7
        L5:
            java.util.HashMap r0 = r.AbstractC0798n.f6516b
        L7:
            java.lang.Object r0 = r0.get(r1)
            o0.E r0 = (o0.InterfaceC0529E) r0
            if (r0 != 0) goto L14
            r.q r0 = new r.q
            r0.<init>(r1, r2)
        L14:
            return r0
    }
}
