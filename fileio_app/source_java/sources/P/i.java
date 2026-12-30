package P;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class i implements P.c {

    /* renamed from: d  reason: collision with root package name */
    public static final y.s f2454d = null;

    /* renamed from: a  reason: collision with root package name */
    public final java.util.Map f2455a;

    /* renamed from: b  reason: collision with root package name */
    public final java.util.LinkedHashMap f2456b;

    /* renamed from: c  reason: collision with root package name */
    public P.k f2457c;

    static {
            P.d r0 = P.d.f2437f
            P.e r1 = P.e.f2440f
            y.s r2 = P.o.f2465a
            y.s r2 = new y.s
            r3 = 5
            r2.<init>(r0, r3, r1)
            P.i.f2454d = r2
            return
    }

    public i(java.util.Map r1) {
            r0 = this;
            r0.<init>()
            r0.f2455a = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f2456b = r1
            return
    }

    @Override // P.c
    public final void a(java.lang.Object r2) {
            r1 = this;
            java.util.LinkedHashMap r0 = r1.f2456b
            java.lang.Object r0 = r0.get(r2)
            P.f r0 = (P.f) r0
            if (r0 == 0) goto Le
            r2 = 0
            r0.f2444b = r2
            goto L13
        Le:
            java.util.Map r0 = r1.f2455a
            r0.remove(r2)
        L13:
            return
    }

    @Override // P.c
    public final void e(java.lang.Object r8, O.o r9, G.C0113p r10, int r11) {
            r7 = this;
            r0 = -1198538093(0xffffffffb88fc293, float:-6.8550136E-5)
            r10.W(r0)
            r0 = r11 & 6
            if (r0 != 0) goto L15
            boolean r0 = r10.h(r8)
            if (r0 == 0) goto L12
            r0 = 4
            goto L13
        L12:
            r0 = 2
        L13:
            r0 = r0 | r11
            goto L16
        L15:
            r0 = r11
        L16:
            r1 = r11 & 48
            if (r1 != 0) goto L26
            boolean r1 = r10.h(r9)
            if (r1 == 0) goto L23
            r1 = 32
            goto L25
        L23:
            r1 = 16
        L25:
            r0 = r0 | r1
        L26:
            r1 = r11 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L36
            boolean r1 = r10.h(r7)
            if (r1 == 0) goto L33
            r1 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r1 = 128(0x80, float:1.8E-43)
        L35:
            r0 = r0 | r1
        L36:
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L48
            boolean r1 = r10.B()
            if (r1 != 0) goto L43
            goto L48
        L43:
            r10.P()
            goto Ld2
        L48:
            r10.X(r8)
            java.lang.Object r1 = r10.K()
            G.W r2 = G.C0105l.f1474a
            if (r1 != r2) goto L85
            P.k r1 = r7.f2457c
            if (r1 == 0) goto L5c
            boolean r1 = r1.b(r8)
            goto L5d
        L5c:
            r1 = 1
        L5d:
            if (r1 == 0) goto L68
            P.f r1 = new P.f
            r1.<init>(r7, r8)
            r10.e0(r1)
            goto L85
        L68:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Type of the key "
            r9.<init>(r10)
            r9.append(r8)
            java.lang.String r8 = " is not supported. On Android you can only use types which can be stored inside the Bundle."
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        L85:
            P.f r1 = (P.f) r1
            G.T0 r3 = P.m.f2464a
            P.l r4 = r1.f2445c
            G.q0 r3 = r3.a(r4)
            r0 = r0 & 112(0x70, float:1.57E-43)
            r4 = 8
            r0 = r0 | r4
            G.C0089d.a(r3, r9, r10, r0)
            r1.m r0 = r1.C0871m.f7018a
            boolean r3 = r10.h(r7)
            boolean r4 = r10.h(r8)
            r3 = r3 | r4
            boolean r4 = r10.h(r1)
            r3 = r3 | r4
            java.lang.Object r4 = r10.K()
            if (r3 != 0) goto Laf
            if (r4 != r2) goto Lb8
        Laf:
            P.h r4 = new P.h
            r2 = 0
            r4.<init>(r7, r8, r1, r2)
            r10.e0(r4)
        Lb8:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            G.C0089d.d(r0, r4, r10)
            boolean r0 = r10.f1534x
            r1 = 0
            if (r0 == 0) goto Lcf
            G.E0 r0 = r10.f1500F
            int r0 = r0.f1324i
            int r2 = r10.f1535y
            if (r0 != r2) goto Lcf
            r0 = -1
            r10.f1535y = r0
            r10.f1534x = r1
        Lcf:
            r10.p(r1)
        Ld2:
            G.s0 r10 = r10.t()
            if (r10 == 0) goto Le5
            A.a r6 = new A.a
            r5 = 4
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r10.f1552d = r6
        Le5:
            return
    }
}
