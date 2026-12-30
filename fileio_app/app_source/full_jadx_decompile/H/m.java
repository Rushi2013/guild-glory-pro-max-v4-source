package H;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class m extends H.C {

    /* renamed from: d  reason: collision with root package name */
    public static final H.m f1696d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final H.m f1697e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final H.m f1698f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final H.m f1699g = null;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f1700c;

    static {
            H.m r0 = new H.m
            r1 = 1
            r2 = 2
            r3 = 0
            r0.<init>(r1, r2, r3)
            H.m.f1696d = r0
            H.m r0 = new H.m
            r1 = 1
            r2 = 1
            r0.<init>(r1, r1, r2)
            H.m.f1697e = r0
            H.m r0 = new H.m
            r1 = 1
            r2 = 2
            r3 = 2
            r0.<init>(r1, r2, r3)
            H.m.f1698f = r0
            H.m r0 = new H.m
            r1 = 1
            r2 = 3
            r0.<init>(r1, r1, r2)
            H.m.f1699g = r0
            return
    }

    public /* synthetic */ m(int r1, int r2, int r3) {
            r0 = this;
            r0.f1700c = r3
            r0.<init>(r1, r2)
            return
    }

    @Override // H.C
    public final void a(A.C0019p r5, F0.n r6, G.H0 r7, G.C0120t r8) {
            r4 = this;
            int r0 = r4.f1700c
            switch(r0) {
                case 0: goto Lec;
                case 1: goto Lc6;
                case 2: goto L50;
                default: goto L5;
            }
        L5:
            r6 = 0
            java.lang.Object r0 = r5.d(r6)
            int r5 = r5.c(r6)
            boolean r6 = r0 instanceof G.B0
            if (r6 == 0) goto L1e
            r6 = r0
            G.B0 r6 = (G.B0) r6
            G.A0 r6 = r6.f1300a
            java.lang.Object r1 = r8.f1558c
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r6)
        L1e:
            int r6 = r7.f1367t
            int r6 = r7.F(r6, r5)
            int r6 = r7.g(r6)
            java.lang.Object[] r1 = r7.f1350c
            r2 = r1[r6]
            r1[r6] = r0
            boolean r6 = r2 instanceof G.B0
            if (r6 == 0) goto L46
            int r6 = r7.o()
            int r0 = r7.f1367t
            int r5 = r7.F(r0, r5)
            int r6 = r6 - r5
            G.B0 r2 = (G.B0) r2
            G.A0 r5 = r2.f1300a
            r7 = -1
            r8.h(r5, r6, r7, r7)
            goto L4f
        L46:
            boolean r5 = r2 instanceof G.C0119s0
            if (r5 == 0) goto L4f
            G.s0 r2 = (G.C0119s0) r2
            r2.d()
        L4f:
            return
        L50:
            r6 = 0
            java.lang.Object r0 = r5.d(r6)
            r1 = 1
            java.lang.Object r1 = r5.d(r1)
            G.c r1 = (G.C0087c) r1
            int r5 = r5.c(r6)
            boolean r6 = r0 instanceof G.B0
            if (r6 == 0) goto L70
            r6 = r0
            G.B0 r6 = (G.B0) r6
            G.A0 r6 = r6.f1300a
            java.lang.Object r2 = r8.f1558c
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.add(r6)
        L70:
            int r6 = r7.c(r1)
            int r1 = r7.F(r6, r5)
            int r1 = r7.g(r1)
            java.lang.Object[] r2 = r7.f1350c
            r3 = r2[r1]
            r2[r1] = r0
            boolean r0 = r3 instanceof G.B0
            if (r0 == 0) goto Lbc
            int r0 = r7.o()
            int r5 = r7.F(r6, r5)
            int r0 = r0 - r5
            G.B0 r3 = (G.B0) r3
            G.c r5 = r3.f1301b
            if (r5 == 0) goto Lb4
            boolean r6 = r5.a()
            if (r6 == 0) goto Lb4
            int r5 = r7.c(r5)
            int r6 = r7.o()
            int[] r1 = r7.f1349b
            int r2 = r7.q(r5)
            int r2 = r2 + r5
            int r2 = r7.p(r2)
            int r7 = r7.f(r1, r2)
            int r6 = r6 - r7
            goto Lb6
        Lb4:
            r5 = -1
            r6 = r5
        Lb6:
            G.A0 r7 = r3.f1300a
            r8.h(r7, r0, r5, r6)
            goto Lc5
        Lbc:
            boolean r5 = r3 instanceof G.C0119s0
            if (r5 == 0) goto Lc5
            G.s0 r3 = (G.C0119s0) r3
            r3.d()
        Lc5:
            return
        Lc6:
            r8 = 0
            java.lang.Object r0 = r5.d(r8)
            G.c r0 = (G.C0087c) r0
            int r5 = r5.c(r8)
            r6.C()
            r0.getClass()
            int r8 = r7.c(r0)
            java.lang.Object r7 = r7.w(r8)
            r6.getClass()
            q0.D r7 = (q0.C0743D) r7
            java.lang.Object r6 = r6.f1268a
            q0.D r6 = (q0.C0743D) r6
            r6.x(r5, r7)
            return
        Lec:
            r8 = 0
            java.lang.Object r0 = r5.d(r8)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r0 = r0.invoke()
            r1 = 1
            java.lang.Object r1 = r5.d(r1)
            G.c r1 = (G.C0087c) r1
            r5.c(r8)
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>"
            D1.i.c(r6, r5)
            r1.getClass()
            int r5 = r7.c(r1)
            r7.M(r5, r0)
            r6.getClass()
            r5 = r0
            q0.D r5 = (q0.C0743D) r5
            r6.f(r0)
            return
    }

    @Override // H.C
    public final java.lang.String b(int r2) {
            r1 = this;
            int r0 = r1.f1700c
            switch(r0) {
                case 0: goto L32;
                case 1: goto L23;
                case 2: goto L14;
                default: goto L5;
            }
        L5:
            r0 = 0
            boolean r0 = F1.a.E(r2, r0)
            if (r0 == 0) goto Lf
            java.lang.String r2 = "groupSlotIndex"
            goto L13
        Lf:
            java.lang.String r2 = super.b(r2)
        L13:
            return r2
        L14:
            r0 = 0
            boolean r0 = F1.a.E(r2, r0)
            if (r0 == 0) goto L1e
            java.lang.String r2 = "groupSlotIndex"
            goto L22
        L1e:
            java.lang.String r2 = super.b(r2)
        L22:
            return r2
        L23:
            r0 = 0
            boolean r0 = F1.a.E(r2, r0)
            if (r0 == 0) goto L2d
            java.lang.String r2 = "insertIndex"
            goto L31
        L2d:
            java.lang.String r2 = super.b(r2)
        L31:
            return r2
        L32:
            r0 = 0
            boolean r0 = F1.a.E(r2, r0)
            if (r0 == 0) goto L3c
            java.lang.String r2 = "insertIndex"
            goto L40
        L3c:
            java.lang.String r2 = super.b(r2)
        L40:
            return r2
    }

    @Override // H.C
    public final java.lang.String c(int r2) {
            r1 = this;
            int r0 = r1.f1700c
            switch(r0) {
                case 0: goto L3c;
                case 1: goto L2d;
                case 2: goto L14;
                default: goto L5;
            }
        L5:
            r0 = 0
            boolean r0 = a.AbstractC0220a.x(r2, r0)
            if (r0 == 0) goto Lf
            java.lang.String r2 = "value"
            goto L13
        Lf:
            java.lang.String r2 = super.c(r2)
        L13:
            return r2
        L14:
            r0 = 0
            boolean r0 = a.AbstractC0220a.x(r2, r0)
            if (r0 == 0) goto L1e
            java.lang.String r2 = "value"
            goto L2c
        L1e:
            r0 = 1
            boolean r0 = a.AbstractC0220a.x(r2, r0)
            if (r0 == 0) goto L28
            java.lang.String r2 = "anchor"
            goto L2c
        L28:
            java.lang.String r2 = super.c(r2)
        L2c:
            return r2
        L2d:
            r0 = 0
            boolean r0 = a.AbstractC0220a.x(r2, r0)
            if (r0 == 0) goto L37
            java.lang.String r2 = "groupAnchor"
            goto L3b
        L37:
            java.lang.String r2 = super.c(r2)
        L3b:
            return r2
        L3c:
            r0 = 0
            boolean r0 = a.AbstractC0220a.x(r2, r0)
            if (r0 == 0) goto L46
            java.lang.String r2 = "factory"
            goto L54
        L46:
            r0 = 1
            boolean r0 = a.AbstractC0220a.x(r2, r0)
            if (r0 == 0) goto L50
            java.lang.String r2 = "groupAnchor"
            goto L54
        L50:
            java.lang.String r2 = super.c(r2)
        L54:
            return r2
    }
}
