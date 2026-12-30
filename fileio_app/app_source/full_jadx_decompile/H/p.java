package H;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class p extends H.C {

    /* renamed from: c  reason: collision with root package name */
    public static final H.p f1703c = null;

    static {
            H.p r0 = new H.p
            r1 = 0
            r2 = 2
            r3 = 1
            r0.<init>(r3, r1, r2)
            H.p.f1703c = r0
            return
    }

    @Override // H.C
    public final void a(A.C0019p r21, F0.n r22, G.H0 r23, G.C0120t r24) {
            r20 = this;
            r0 = r23
            r1 = 0
            r2 = r21
            int r2 = r2.c(r1)
            int r3 = r0.f1361n
            r4 = 1
            if (r3 != 0) goto L10
            r3 = r4
            goto L11
        L10:
            r3 = r1
        L11:
            r5 = 0
            if (r3 == 0) goto L16c
            if (r2 < 0) goto L18
            r3 = r4
            goto L19
        L18:
            r3 = r1
        L19:
            java.lang.String r6 = "Parameter offset is out of bounds"
            if (r3 == 0) goto L167
            if (r2 != 0) goto L21
            goto L15f
        L21:
            int r3 = r0.f1367t
            int r7 = r0.f1369v
            int r8 = r0.f1368u
            r9 = r3
        L28:
            if (r2 <= 0) goto L40
            int[] r10 = r0.f1349b
            int r11 = r0.p(r9)
            int r11 = r11 * 5
            int r11 = r11 + 3
            r10 = r10[r11]
            int r9 = r9 + r10
            if (r9 > r8) goto L3c
            int r2 = r2 + (-1)
            goto L28
        L3c:
            G.C0089d.u(r6)
            throw r5
        L40:
            int[] r2 = r0.f1349b
            int r6 = r0.p(r9)
            int r6 = r6 * 5
            int r6 = r6 + 3
            r2 = r2[r6]
            int[] r6 = r0.f1349b
            int r8 = r0.f1367t
            int r8 = r0.p(r8)
            int r6 = r0.f(r6, r8)
            int[] r8 = r0.f1349b
            int r10 = r0.p(r9)
            int r8 = r0.f(r8, r10)
            int[] r10 = r0.f1349b
            int r9 = r9 + r2
            int r11 = r0.p(r9)
            int r10 = r0.f(r10, r11)
            int r11 = r10 - r8
            int r12 = r0.f1367t
            int r12 = r12 - r4
            int r12 = java.lang.Math.max(r12, r1)
            r0.s(r11, r12)
            r0.r(r2)
            int[] r12 = r0.f1349b
            int r13 = r0.p(r9)
            int r13 = r13 * 5
            int r14 = r0.p(r3)
            int r14 = r14 * 5
            int r15 = r2 * 5
            int r15 = r15 + r13
            s1.k.s0(r12, r12, r14, r13, r15)
            if (r11 <= 0) goto La2
            java.lang.Object[] r13 = r0.f1350c
            int r14 = r8 + r11
            int r14 = r0.g(r14)
            int r10 = r10 + r11
            int r10 = r0.g(r10)
            s1.k.t0(r13, r13, r6, r14, r10)
        La2:
            int r8 = r8 + r11
            int r6 = r8 - r6
            int r10 = r0.f1358k
            int r13 = r0.f1359l
            java.lang.Object[] r14 = r0.f1350c
            int r14 = r14.length
            int r15 = r0.f1360m
            int r1 = r3 + r2
            r5 = r3
        Lb1:
            if (r5 >= r1) goto Leb
            int r4 = r0.p(r5)
            int r16 = r0.f(r12, r4)
            r17 = r1
            int r1 = r16 - r6
            r16 = r6
            if (r15 >= r4) goto Lc5
            r6 = 0
            goto Lc6
        Lc5:
            r6 = r10
        Lc6:
            int r1 = G.H0.h(r1, r6, r13, r14)
            int r6 = r0.f1358k
            r18 = r10
            int r10 = r0.f1359l
            r19 = r13
            java.lang.Object[] r13 = r0.f1350c
            int r13 = r13.length
            int r1 = G.H0.h(r1, r6, r10, r13)
            int r4 = r4 * 5
            int r4 = r4 + 4
            r12[r4] = r1
            int r5 = r5 + 1
            r6 = r16
            r1 = r17
            r10 = r18
            r13 = r19
            r4 = 1
            goto Lb1
        Leb:
            int r1 = r9 + r2
            int r4 = r23.n()
            java.util.ArrayList r5 = r0.f1351d
            int r5 = G.C0089d.n(r5, r9, r4)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            if (r5 < 0) goto L11f
        Lfe:
            java.util.ArrayList r10 = r0.f1351d
            int r10 = r10.size()
            if (r5 >= r10) goto L11f
            java.util.ArrayList r10 = r0.f1351d
            java.lang.Object r10 = r10.get(r5)
            G.c r10 = (G.C0087c) r10
            int r12 = r0.c(r10)
            if (r12 < r9) goto L11f
            if (r12 >= r1) goto L11f
            r6.add(r10)
            java.util.ArrayList r10 = r0.f1351d
            r10.remove(r5)
            goto Lfe
        L11f:
            int r1 = r3 - r9
            int r5 = r6.size()
            r10 = 0
        L126:
            if (r10 >= r5) goto L14d
            java.lang.Object r12 = r6.get(r10)
            G.c r12 = (G.C0087c) r12
            int r13 = r0.c(r12)
            int r13 = r13 + r1
            int r14 = r0.f1354g
            if (r13 < r14) goto L13d
            int r14 = r4 - r13
            int r14 = -r14
            r12.f1439a = r14
            goto L13f
        L13d:
            r12.f1439a = r13
        L13f:
            java.util.ArrayList r14 = r0.f1351d
            int r13 = G.C0089d.n(r14, r13, r4)
            java.util.ArrayList r14 = r0.f1351d
            r14.add(r13, r12)
            int r10 = r10 + 1
            goto L126
        L14d:
            boolean r1 = r0.B(r9, r2)
            if (r1 != 0) goto L160
            int r1 = r0.f1368u
            r0.l(r7, r1, r3)
            if (r11 <= 0) goto L15f
            r1 = 1
            int r9 = r9 - r1
            r0.C(r8, r11, r9)
        L15f:
            return
        L160:
            java.lang.String r0 = "Unexpectedly removed anchors"
            G.C0089d.u(r0)
            r0 = 0
            throw r0
        L167:
            r0 = r5
            G.C0089d.u(r6)
            throw r0
        L16c:
            r0 = r5
            java.lang.String r1 = "Cannot move a group while inserting"
            G.C0089d.u(r1)
            throw r0
    }

    @Override // H.C
    public final java.lang.String b(int r2) {
            r1 = this;
            r0 = 0
            boolean r0 = F1.a.E(r2, r0)
            if (r0 == 0) goto La
            java.lang.String r2 = "offset"
            goto Le
        La:
            java.lang.String r2 = super.b(r2)
        Le:
            return r2
    }
}
