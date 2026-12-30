package androidx.compose.foundation.lazy.layout;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final j.z f3485a;

    /* renamed from: b  reason: collision with root package name */
    public t.t f3486b;

    /* renamed from: c  reason: collision with root package name */
    public final j.C f3487c;

    /* renamed from: d  reason: collision with root package name */
    public final java.util.ArrayList f3488d;

    /* renamed from: e  reason: collision with root package name */
    public final java.util.ArrayList f3489e;

    /* renamed from: f  reason: collision with root package name */
    public final java.util.ArrayList f3490f;

    /* renamed from: g  reason: collision with root package name */
    public final java.util.ArrayList f3491g;

    /* renamed from: h  reason: collision with root package name */
    public final java.util.ArrayList f3492h;

    /* renamed from: i  reason: collision with root package name */
    public final S.q f3493i;

    public a() {
            r1 = this;
            r1.<init>()
            long[] r0 = j.F.f4243a
            j.z r0 = new j.z
            r0.<init>()
            r1.f3485a = r0
            int r0 = j.G.f4244a
            j.C r0 = new j.C
            r0.<init>()
            r1.f3487c = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f3488d = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f3489e = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f3490f = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f3491g = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f3492h = r0
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement
            r0.<init>(r1)
            r1.f3493i = r0
            return
    }

    public static int e(int[] r2, s.C0885m r3) {
            r3.getClass()
            r0 = 0
            r1 = r2[r0]
            int r3 = r3.f7109m
            int r1 = r1 + r3
            r2[r0] = r1
            int r2 = java.lang.Math.max(r0, r1)
            return r2
    }

    public final long a() {
            r2 = this;
            java.util.ArrayList r0 = r2.f3492h
            int r1 = r0.size()
            if (r1 > 0) goto Lb
            r0 = 0
            return r0
        Lb:
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            A.AbstractC0016m.m(r0)
            r0 = 0
            throw r0
    }

    public final void b(int r30, int r31, java.util.ArrayList r32, A.C0015l r33, s.C0882j r34, boolean r35, boolean r36, int r37, int r38) {
            r29 = this;
            r0 = r29
            r1 = r30
            r2 = r31
            r3 = r32
            r4 = r33
            t.t r5 = r0.f3486b
            r0.f3486b = r4
            int r6 = r32.size()
            r8 = 0
        L13:
            if (r8 >= r6) goto L35
            java.lang.Object r9 = r3.get(r8)
            s.m r9 = (s.C0885m) r9
            java.util.List r10 = r9.f7098b
            int r10 = r10.size()
            r11 = 0
        L22:
            if (r11 >= r10) goto L32
            java.util.List r12 = r9.f7098b
            java.lang.Object r12 = r12.get(r11)
            o0.M r12 = (o0.AbstractC0537M) r12
            r12.t()
            int r11 = r11 + 1
            goto L22
        L32:
            int r8 = r8 + 1
            goto L13
        L35:
            j.z r6 = r0.f3485a
            int r8 = r6.f4339e
            if (r8 != 0) goto L3f
            r29.c()
            return
        L3f:
            java.lang.Object r8 = s1.l.Q(r32)
            s.m r8 = (s.C0885m) r8
            if (r35 != 0) goto L4c
            if (r36 != 0) goto L4a
            goto L4c
        L4a:
            r9 = 0
            goto L4d
        L4c:
            r9 = 1
        L4d:
            java.lang.Object[] r10 = r6.f4336b
            long[] r11 = r6.f4335a
            int r12 = r11.length
            int r12 = r12 + (-2)
            r15 = 255(0xff, double:1.26E-321)
            r17 = 7
            j.C r8 = r0.f3487c
            r18 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r14 = r8
            if (r12 < 0) goto La3
            r13 = 0
        L63:
            r7 = r11[r13]
            long r1 = ~r7
            long r1 = r1 << r17
            long r1 = r1 & r7
            long r1 = r1 & r18
            int r1 = (r1 > r18 ? 1 : (r1 == r18 ? 0 : -1))
            if (r1 == 0) goto L98
            int r1 = r13 - r12
            int r1 = ~r1
            int r1 = r1 >>> 31
            r2 = 8
            int r1 = 8 - r1
            r2 = 0
        L79:
            if (r2 >= r1) goto L94
            long r22 = r7 & r15
            r20 = 128(0x80, double:6.3E-322)
            int r22 = (r22 > r20 ? 1 : (r22 == r20 ? 0 : -1))
            if (r22 >= 0) goto L8c
            int r22 = r13 << 3
            int r22 = r22 + r2
            r15 = r10[r22]
            r14.a(r15)
        L8c:
            r15 = 8
            long r7 = r7 >> r15
            int r2 = r2 + 1
            r15 = 255(0xff, double:1.26E-321)
            goto L79
        L94:
            r15 = 8
            if (r1 != r15) goto La3
        L98:
            if (r13 == r12) goto La3
            int r13 = r13 + 1
            r1 = r30
            r2 = r31
            r15 = 255(0xff, double:1.26E-321)
            goto L63
        La3:
            int r1 = r32.size()
            r2 = 0
        La8:
            if (r2 >= r1) goto Ld9
            java.lang.Object r7 = r3.get(r2)
            s.m r7 = (s.C0885m) r7
            java.lang.Object r8 = r7.f7104h
            r14.j(r8)
            java.util.List r8 = r7.f7098b
            int r8 = r8.size()
            r10 = 0
        Lbc:
            if (r10 >= r8) goto Lcc
            java.util.List r11 = r7.f7098b
            java.lang.Object r11 = r11.get(r10)
            o0.M r11 = (o0.AbstractC0537M) r11
            r11.t()
            int r10 = r10 + 1
            goto Lbc
        Lcc:
            java.lang.Object r7 = r7.f7104h
            j.z r8 = r0.f3485a
            java.lang.Object r7 = r8.g(r7)
            t.n r7 = (t.AbstractC0912n) r7
            int r2 = r2 + 1
            goto La8
        Ld9:
            r2 = 0
            int[] r1 = new int[]{r2}
            java.util.ArrayList r2 = r0.f3489e
            java.util.ArrayList r7 = r0.f3488d
            r8 = 0
            if (r9 == 0) goto L15d
            if (r5 == 0) goto L15d
            boolean r10 = r7.isEmpty()
            if (r10 != 0) goto L122
            int r10 = r7.size()
            r11 = 1
            if (r10 <= r11) goto Lfd
            t.o r10 = new t.o
            r12 = 1
            r10.<init>(r5, r12)
            s1.q.L(r7, r10)
        Lfd:
            int r10 = r7.size()
            if (r10 > 0) goto L108
            r10 = 0
            java.util.Arrays.fill(r1, r10, r11, r10)
            goto L122
        L108:
            r10 = 0
            java.lang.Object r2 = r7.get(r10)
            s.m r2 = (s.C0885m) r2
            e(r1, r2)
            java.lang.Object r1 = r2.f7104h
            java.lang.Object r1 = r6.e(r1)
            D1.i.b(r1)
            A.AbstractC0016m.m(r1)
            r2.a(r10)
            throw r8
        L122:
            boolean r10 = r2.isEmpty()
            if (r10 != 0) goto L15d
            int r10 = r2.size()
            r11 = 1
            if (r10 <= r11) goto L138
            t.o r10 = new t.o
            r12 = 0
            r10.<init>(r5, r12)
            s1.q.L(r2, r10)
        L138:
            int r5 = r2.size()
            if (r5 > 0) goto L143
            r5 = 0
            java.util.Arrays.fill(r1, r5, r11, r5)
            goto L15d
        L143:
            r5 = 0
            java.lang.Object r2 = r2.get(r5)
            s.m r2 = (s.C0885m) r2
            e(r1, r2)
            java.lang.Object r1 = r2.f7104h
            java.lang.Object r1 = r6.e(r1)
            D1.i.b(r1)
            A.AbstractC0016m.m(r1)
            r2.a(r5)
            throw r8
        L15d:
            java.lang.Object[] r5 = r14.f4237b
            long[] r10 = r14.f4236a
            int r11 = r10.length
            int r11 = r11 + (-2)
            java.util.ArrayList r12 = r0.f3491g
            java.util.ArrayList r13 = r0.f3490f
            if (r11 < 0) goto L1c4
            r16 = r9
            r15 = 0
        L16d:
            r8 = r10[r15]
            r22 = r2
            long r2 = ~r8
            long r2 = r2 << r17
            long r2 = r2 & r8
            long r2 = r2 & r18
            int r2 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r2 == 0) goto L1b5
            int r2 = r15 - r11
            int r2 = ~r2
            int r2 = r2 >>> 31
            r3 = 8
            int r2 = 8 - r2
            r25 = r8
            r8 = 0
        L187:
            if (r8 >= r2) goto L1ae
            r23 = 255(0xff, double:1.26E-321)
            long r27 = r25 & r23
            r20 = 128(0x80, double:6.3E-322)
            int r9 = (r27 > r20 ? 1 : (r27 == r20 ? 0 : -1))
            if (r9 < 0) goto L19a
            long r25 = r25 >> r3
            int r8 = r8 + 1
            r3 = 8
            goto L187
        L19a:
            int r1 = r15 << 3
            int r1 = r1 + r8
            r1 = r5[r1]
            java.lang.Object r2 = r6.e(r1)
            D1.i.b(r2)
            A.AbstractC0016m.m(r2)
            r4.b(r1)
            r1 = 0
            throw r1
        L1ae:
            r20 = 128(0x80, double:6.3E-322)
            r23 = 255(0xff, double:1.26E-321)
            if (r2 != r3) goto L1c8
            goto L1bb
        L1b5:
            r3 = 8
            r20 = 128(0x80, double:6.3E-322)
            r23 = 255(0xff, double:1.26E-321)
        L1bb:
            if (r15 == r11) goto L1c8
            int r15 = r15 + 1
            r3 = r32
            r2 = r22
            goto L16d
        L1c4:
            r22 = r2
            r16 = r9
        L1c8:
            boolean r2 = r13.isEmpty()
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r2 != 0) goto L232
            int r2 = r13.size()
            r3 = 1
            if (r2 <= r3) goto L1e3
            t.p r2 = new t.p
            r3 = 1
            r2.<init>(r4, r3)
            s1.q.L(r13, r2)
        L1e3:
            int r2 = r13.size()
            r3 = 0
        L1e8:
            if (r3 >= r2) goto L227
            java.lang.Object r5 = r13.get(r3)
            s.m r5 = (s.C0885m) r5
            java.lang.Object r10 = r5.f7104h
            java.lang.Object r10 = r6.e(r10)
            D1.i.b(r10)
            A.AbstractC0016m.m(r10)
            int r10 = e(r1, r5)
            if (r35 == 0) goto L225
            java.lang.Object r11 = s1.l.P(r32)
            s.m r11 = (s.C0885m) r11
            r15 = 0
            long r17 = r11.a(r15)
            r11 = r14
            long r14 = r17 & r8
            int r14 = (int) r14
            int r14 = r14 - r10
            r10 = r30
            r15 = r31
            r5.c(r14, r10, r15)
            if (r16 != 0) goto L21f
            int r3 = r3 + 1
            r14 = r11
            goto L1e8
        L21f:
            r3 = 1
            r0.d(r5, r3)
            r1 = 0
            throw r1
        L225:
            r1 = 0
            throw r1
        L227:
            r10 = r30
            r15 = r31
            r11 = r14
            r2 = 0
            r3 = 1
            java.util.Arrays.fill(r1, r2, r3, r2)
            goto L238
        L232:
            r10 = r30
            r15 = r31
            r11 = r14
            r3 = 1
        L238:
            boolean r2 = r12.isEmpty()
            if (r2 != 0) goto L298
            int r2 = r12.size()
            if (r2 <= r3) goto L24d
            t.p r2 = new t.p
            r3 = 0
            r2.<init>(r4, r3)
            s1.q.L(r12, r2)
        L24d:
            int r2 = r12.size()
            r3 = 0
        L252:
            if (r3 >= r2) goto L298
            java.lang.Object r4 = r12.get(r3)
            s.m r4 = (s.C0885m) r4
            java.lang.Object r5 = r4.f7104h
            java.lang.Object r5 = r6.e(r5)
            D1.i.b(r5)
            A.AbstractC0016m.m(r5)
            int r5 = e(r1, r4)
            if (r35 == 0) goto L296
            java.lang.Object r14 = s1.l.V(r32)
            s.m r14 = (s.C0885m) r14
            r8 = 0
            long r19 = r14.a(r8)
            r36 = r1
            r33 = r2
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r19 & r8
            int r1 = (int) r1
            int r1 = r1 + r5
            r4.c(r1, r10, r15)
            if (r16 != 0) goto L290
            int r3 = r3 + 1
            r2 = r33
            r1 = r36
            goto L252
        L290:
            r1 = 1
            r0.d(r4, r1)
            r1 = 0
            throw r1
        L296:
            r1 = 0
            throw r1
        L298:
            java.util.Collections.reverse(r13)
            r1 = r32
            r2 = 0
            r1.addAll(r2, r13)
            r1.addAll(r12)
            r7.clear()
            r22.clear()
            r13.clear()
            r12.clear()
            r11.b()
            return
    }

    public final void c() {
            r15 = this;
            j.z r0 = r15.f3485a
            int r1 = r0.f4339e
            if (r1 == 0) goto L4e
            java.lang.Object[] r1 = r0.f4337c
            long[] r2 = r0.f4335a
            int r3 = r2.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L4b
            r4 = 0
            r5 = r4
        L11:
            r6 = r2[r5]
            long r8 = ~r6
            r10 = 7
            long r8 = r8 << r10
            long r8 = r8 & r6
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r8 = r8 & r10
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L46
            int r8 = r5 - r3
            int r8 = ~r8
            int r8 = r8 >>> 31
            r9 = 8
            int r8 = 8 - r8
            r10 = r4
        L2b:
            if (r10 >= r8) goto L44
            r11 = 255(0xff, double:1.26E-321)
            long r11 = r11 & r6
            r13 = 128(0x80, double:6.3E-322)
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 < 0) goto L3a
            long r6 = r6 >> r9
            int r10 = r10 + 1
            goto L2b
        L3a:
            int r0 = r5 << 3
            int r0 = r0 + r10
            r0 = r1[r0]
            A.AbstractC0016m.m(r0)
            r0 = 0
            throw r0
        L44:
            if (r8 != r9) goto L4b
        L46:
            if (r5 == r3) goto L4b
            int r5 = r5 + 1
            goto L11
        L4b:
            r0.a()
        L4e:
            t.g r0 = t.C0905g.f7241e
            r15.f3486b = r0
            return
    }

    public final void d(s.C0885m r1, boolean r2) {
            r0 = this;
            java.lang.Object r1 = r1.f7104h
            j.z r2 = r0.f3485a
            java.lang.Object r1 = r2.e(r1)
            D1.i.b(r1)
            A.AbstractC0016m.m(r1)
            r1 = 0
            throw r1
    }
}
