package s;
/* renamed from: s.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0874b extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f7025e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ s.u f7026f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ r.H f7027g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ boolean f7028h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ r.InterfaceC0792h f7029i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ boolean f7030j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ int f7031k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ S.c f7032l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7033m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7034n;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7035o;

    public C0874b(S.q r2, s.u r3, r.H r4, boolean r5, r.InterfaceC0792h r6, S.c r7, p.C0657m r8, boolean r9, kotlin.jvm.functions.Function1 r10, int r11) {
            r1 = this;
            r0 = 0
            r1.f7025e = r0
            r1.f7033m = r2
            r1.f7026f = r3
            r1.f7027g = r4
            r1.f7028h = r5
            r1.f7029i = r6
            r1.f7032l = r7
            r1.f7034n = r8
            r1.f7030j = r9
            r1.f7035o = r10
            r1.f7031k = r11
            r2 = 2
            r1.<init>(r2)
            return
    }

    public C0874b(s.u r1, r.H r2, boolean r3, J1.c r4, r.InterfaceC0792h r5, r.InterfaceC0790f r6, boolean r7, int r8, R1.d r9, Z.A r10, S.c r11, S.h r12) {
            r0 = this;
            r6 = 1
            r0.f7025e = r6
            r0.f7026f = r1
            r0.f7027g = r2
            r0.f7028h = r3
            r0.f7033m = r4
            r0.f7029i = r5
            r0.f7030j = r7
            r0.f7031k = r8
            r0.f7034n = r9
            r0.f7032l = r11
            r0.f7035o = r12
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r54, java.lang.Object r55) {
            r53 = this;
            r1 = r53
            int r0 = r1.f7025e
            switch(r0) {
                case 0: goto L982;
                default: goto L7;
            }
        L7:
            r0 = r54
            t.u r0 = (t.u) r0
            r2 = r55
            L0.a r2 = (L0.a) r2
            long r14 = r2.f1901a
            s.u r13 = r1.f7026f
            G.c0 r2 = r13.f7147r
            r2.getValue()
            boolean r2 = r13.f7131b
            if (r2 != 0) goto L28
            o0.W r2 = r0.f7276e
            boolean r2 = r2.A()
            if (r2 == 0) goto L25
            goto L28
        L25:
            r23 = 0
            goto L2a
        L28:
            r23 = 1
        L2a:
            p.N r10 = p.EnumC0631N.f5646d
            Y.h.j(r14, r10)
            o0.W r2 = r0.f7276e
            L0.k r2 = r2.getLayoutDirection()
            r.H r3 = r1.f7027g
            float r2 = r3.b(r2)
            o0.W r4 = r0.f7276e
            int r2 = r4.k(r2)
            o0.W r4 = r0.f7276e
            L0.k r4 = r4.getLayoutDirection()
            float r4 = r3.c(r4)
            o0.W r5 = r0.f7276e
            int r4 = r5.k(r4)
            float r5 = r3.d()
            o0.W r6 = r0.f7276e
            int r5 = r6.k(r5)
            float r3 = r3.a()
            o0.W r9 = r0.f7276e
            int r3 = r9.k(r3)
            int r8 = r5 + r3
            int r7 = r2 + r4
            boolean r6 = r1.f7028h
            if (r6 != 0) goto L6f
            r3 = r5
            goto L73
        L6f:
            if (r6 == 0) goto L72
            goto L73
        L72:
            r3 = r4
        L73:
            int r26 = r8 - r3
            int r4 = -r7
            int r11 = -r8
            r16 = r13
            long r12 = F1.a.U(r4, r11, r14)
            java.lang.Object r4 = r1.f7033m
            J1.c r4 = (J1.c) r4
            java.lang.Object r4 = r4.invoke()
            r11 = r4
            s.h r11 = (s.C0880h) r11
            s.c r4 = r11.f7048c
            r17 = r3
            int r3 = L0.a.h(r12)
            r18 = r7
            int r7 = L0.a.g(r12)
            r19 = r10
            G.g0 r10 = r4.f7036a
            r10.h(r3)
            G.g0 r3 = r4.f7037b
            r3.h(r7)
            java.lang.String r10 = "null verticalArrangement when isVertical == true"
            r.h r7 = r1.f7029i
            if (r7 == 0) goto L97b
            float r3 = r7.a()
            int r27 = r9.k(r3)
            int r3 = r11.c()
            int r4 = L0.a.g(r14)
            int r4 = r4 - r8
            if (r6 == 0) goto Lc4
            if (r4 <= 0) goto Lbe
            goto Lc4
        Lbe:
            int r5 = r5 + r4
            long r20 = a.AbstractC0220a.d(r2, r5)
            goto Lc8
        Lc4:
            long r20 = a.AbstractC0220a.d(r2, r5)
        Lc8:
            s.j r5 = new s.j
            boolean r2 = r1.f7028h
            r24 = r14
            s.u r14 = r1.f7026f
            S.c r15 = r1.f7032l
            r22 = r2
            java.lang.Object r2 = r1.f7035o
            r28 = r2
            S.h r28 = (S.h) r28
            r2 = r5
            r30 = r3
            r31 = r4
            r29 = r17
            r3 = r12
            r32 = r5
            r5 = r11
            r17 = r6
            r6 = r0
            r34 = r7
            r33 = r18
            r7 = r30
            r35 = r8
            r8 = r27
            r36 = r9
            r9 = r15
            r15 = r10
            r37 = r19
            r10 = r28
            r28 = r0
            r0 = r11
            r11 = r22
            r38 = r12
            r13 = 0
            r12 = r29
            r1 = r16
            r13 = r26
            r16 = r14
            r43 = r15
            r41 = r24
            r14 = r20
            r2.<init>(r3, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r16)
            Q.i r2 = Q.t.c()
            if (r2 == 0) goto L11e
            kotlin.jvm.functions.Function1 r4 = r2.f()
            goto L11f
        L11e:
            r4 = 0
        L11f:
            Q.i r5 = Q.t.d(r2)
            C.F r6 = r1.f7133d     // Catch: java.lang.Throwable -> L15d
            java.lang.Object r7 = r6.f332b     // Catch: java.lang.Throwable -> L15d
            G.g0 r7 = (G.C0096g0) r7     // Catch: java.lang.Throwable -> L15d
            int r7 = r7.g()     // Catch: java.lang.Throwable -> L15d
            java.lang.Object r8 = r6.f334d     // Catch: java.lang.Throwable -> L15d
            int r8 = Y.f.r(r7, r8, r0)     // Catch: java.lang.Throwable -> L15d
            if (r7 == r8) goto L160
            java.lang.Object r9 = r6.f332b     // Catch: java.lang.Throwable -> L15d
            G.g0 r9 = (G.C0096g0) r9     // Catch: java.lang.Throwable -> L15d
            r9.h(r8)     // Catch: java.lang.Throwable -> L15d
            java.lang.Object r9 = r6.f335e     // Catch: java.lang.Throwable -> L15d
            t.v r9 = (t.v) r9     // Catch: java.lang.Throwable -> L15d
            int r10 = r9.f7280e     // Catch: java.lang.Throwable -> L15d
            if (r7 == r10) goto L160
            r9.f7280e = r7     // Catch: java.lang.Throwable -> L15d
            int r7 = r7 / 30
            int r7 = r7 * 30
            int r10 = r7 + (-100)
            r15 = 0
            int r10 = java.lang.Math.max(r10, r15)     // Catch: java.lang.Throwable -> L15d
            int r7 = r7 + 130
            I1.d r7 = a.AbstractC0220a.O(r10, r7)     // Catch: java.lang.Throwable -> L15d
            G.j0 r9 = r9.f7279d     // Catch: java.lang.Throwable -> L15d
            r9.setValue(r7)     // Catch: java.lang.Throwable -> L15d
            goto L161
        L15d:
            r0 = move-exception
            goto L977
        L160:
            r15 = 0
        L161:
            java.lang.Object r6 = r6.f333c     // Catch: java.lang.Throwable -> L15d
            G.g0 r6 = (G.C0096g0) r6     // Catch: java.lang.Throwable -> L15d
            int r12 = r6.g()     // Catch: java.lang.Throwable -> L15d
            Q.t.f(r2, r5, r4)
            k0.h r2 = r1.f7143n
            I.d r4 = r2.f4442a
            boolean r4 = r4.l()
            s1.t r14 = s1.t.f7169d
            t.x r5 = r1.f7146q
            if (r4 != 0) goto L185
            Q.s r4 = r5.f7287d
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L185
            r4 = r14
            goto L246
        L185:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            I.d r2 = r2.f4442a
            boolean r6 = r2.l()
            if (r6 == 0) goto L1fc
            I1.d r6 = new I1.d
            boolean r7 = r2.k()
            java.lang.String r9 = "MutableVector is empty."
            if (r7 != 0) goto L1f6
            java.lang.Object[] r7 = r2.f1753d
            r10 = r7[r15]
            t.i r10 = (t.C0907i) r10
            int r10 = r10.f7245a
            int r11 = r2.f1755f
            if (r11 <= 0) goto L1b8
            r13 = r15
        L1a9:
            r16 = r7[r13]
            r3 = r16
            t.i r3 = (t.C0907i) r3
            int r3 = r3.f7245a
            if (r3 >= r10) goto L1b4
            r10 = r3
        L1b4:
            int r13 = r13 + 1
            if (r13 < r11) goto L1a9
        L1b8:
            if (r10 < 0) goto L1ee
            boolean r3 = r2.k()
            if (r3 != 0) goto L1e8
            java.lang.Object[] r3 = r2.f1753d
            r7 = r3[r15]
            t.i r7 = (t.C0907i) r7
            int r7 = r7.f7246b
            int r2 = r2.f1755f
            if (r2 <= 0) goto L1da
            r9 = r15
        L1cd:
            r11 = r3[r9]
            t.i r11 = (t.C0907i) r11
            int r11 = r11.f7246b
            if (r11 <= r7) goto L1d6
            r7 = r11
        L1d6:
            int r9 = r9 + 1
            if (r9 < r2) goto L1cd
        L1da:
            int r2 = r0.c()
            r3 = 1
            int r2 = r2 - r3
            int r2 = java.lang.Math.min(r7, r2)
            r6.<init>(r10, r2, r3)
            goto L1fe
        L1e8:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>(r9)
            throw r0
        L1ee:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "negative minIndex"
            r0.<init>(r1)
            throw r0
        L1f6:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>(r9)
            throw r0
        L1fc:
            I1.d r6 = I1.d.f1777g
        L1fe:
            Q.s r2 = r5.f7287d
            int r2 = r2.size()
            r3 = r15
        L205:
            if (r3 >= r2) goto L234
            java.lang.Object r7 = r5.get(r3)
            t.w r7 = (t.w) r7
            java.lang.Object r9 = r7.f7281a
            G.g0 r7 = r7.f7283c
            int r7 = r7.g()
            int r7 = Y.f.r(r7, r9, r0)
            int r9 = r6.f1770d
            int r10 = r6.f1771e
            if (r7 > r10) goto L222
            if (r9 > r7) goto L222
            goto L231
        L222:
            if (r7 < 0) goto L231
            int r9 = r0.c()
            if (r7 >= r9) goto L231
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r4.add(r7)
        L231:
            int r3 = r3 + 1
            goto L205
        L234:
            int r2 = r6.f1770d
            int r3 = r6.f1771e
            if (r2 > r3) goto L246
        L23a:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r2)
            r4.add(r5)
            if (r2 == r3) goto L246
            int r2 = r2 + 1
            goto L23a
        L246:
            boolean r2 = r36.A()
            if (r2 != 0) goto L261
            if (r23 != 0) goto L24f
            goto L261
        L24f:
            m.j r2 = r1.f7151v
            G.j0 r2 = r2.f4839e
            java.lang.Object r2 = r2.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
        L25d:
            r11 = r1
            r1 = r53
            goto L264
        L261:
            float r2 = r1.f7136g
            goto L25d
        L264:
            boolean r3 = r1.f7030j
            if (r3 == 0) goto L26d
            s.f r0 = r0.f7047b
            r0.getClass()
        L26d:
            boolean r0 = r36.A()
            s.l r3 = r11.f7132c
            r5 = r29
            if (r5 < 0) goto L96f
            if (r26 < 0) goto L967
            s1.u r6 = s1.u.f7170d
            r7 = r32
            s.h r9 = r7.f7064a
            java.lang.Object r10 = r1.f7034n
            R1.d r10 = (R1.d) r10
            r16 = r12
            androidx.compose.foundation.lazy.layout.a r15 = r11.f7142m
            A.l r9 = r9.f7049d
            r12 = r30
            if (r12 > 0) goto L309
            int r2 = L0.a.j(r38)
            int r3 = L0.a.i(r38)
            java.util.ArrayList r19 = new java.util.ArrayList
            r19.<init>()
            r24 = 0
            r25 = 0
            r16 = r15
            r17 = r2
            r18 = r3
            r20 = r9
            r21 = r7
            r22 = r0
            r16.b(r17, r18, r19, r20, r21, r22, r23, r24, r25)
            if (r0 != 0) goto L2c7
            r15.a()
            r8 = 0
            boolean r0 = L0.j.a(r8, r8)
            if (r0 != 0) goto L2c7
            int r0 = (int) r8
            r2 = r38
            int r0 = F1.a.y(r2, r0)
            int r4 = (int) r8
            int r3 = F1.a.x(r2, r4)
            r2 = r0
        L2c7:
            s.k r0 = s.C0883k.f7077f
            int r2 = r2 + r33
            r8 = r41
            int r2 = F1.a.y(r8, r2)
            int r3 = r3 + r35
            int r3 = F1.a.x(r8, r3)
            r15 = r36
            o0.F r0 = r15.s(r2, r3, r6, r0)
            int r8 = -r5
            r13 = r31
            int r16 = r13 + r26
            s.l r21 = new s.l
            r2 = r21
            r9 = 0
            long r12 = r7.f7066c
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r18 = r8
            r8 = r7
            r17 = 0
            r7 = r0
            r0 = r11
            r11 = r28
            r45 = r15
            r15 = r18
            r18 = r37
            r19 = r26
            r20 = r27
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r18, r19, r20)
            r22 = r45
            r1 = 0
            goto L957
        L309:
            r29 = r10
            r18 = r14
            r13 = r31
            r45 = r36
            r14 = r11
            r10 = r38
            if (r8 < r12) goto L31a
            int r8 = r12 + (-1)
            r16 = 0
        L31a:
            int r19 = java.lang.Math.round(r2)
            int r16 = r16 - r19
            if (r8 != 0) goto L32b
            if (r16 >= 0) goto L32b
            int r19 = r19 + r16
            r20 = r8
            r16 = 0
            goto L32d
        L32b:
            r20 = r8
        L32d:
            s1.j r8 = new s1.j
            r8.<init>()
            r30 = r6
            int r6 = -r5
            r31 = r14
            if (r27 >= 0) goto L33c
            r21 = r27
            goto L33e
        L33c:
            r21 = 0
        L33e:
            int r14 = r6 + r21
            int r16 = r16 + r14
            r32 = r6
            r21 = r9
            r38 = r10
            r9 = r16
            r6 = 0
        L34b:
            long r10 = r7.f7066c
            if (r9 >= 0) goto L36b
            if (r20 <= 0) goto L36b
            r36 = r15
            int r15 = r20 + (-1)
            s.m r10 = r7.a(r10, r15)
            r11 = 0
            r8.add(r11, r10)
            int r11 = r10.f7110n
            int r6 = java.lang.Math.max(r6, r11)
            int r10 = r10.f7109m
            int r9 = r9 + r10
            r20 = r15
            r15 = r36
            goto L34b
        L36b:
            r36 = r15
            r15 = 0
            if (r9 >= r14) goto L373
            int r19 = r19 + r9
            r9 = r14
        L373:
            r46 = r19
            int r9 = r9 - r14
            int r40 = r13 + r26
            r16 = r6
            if (r40 >= 0) goto L37d
            goto L37f
        L37d:
            r15 = r40
        L37f:
            int r6 = -r9
            r25 = r3
            r19 = r9
            r24 = r20
            r9 = 0
            r22 = 0
        L389:
            int r3 = r8.f7167f
            if (r9 >= r3) goto L3a3
            if (r6 < r15) goto L395
            r8.b(r9)
            r22 = 1
            goto L389
        L395:
            int r24 = r24 + 1
            java.lang.Object r3 = r8.get(r9)
            s.m r3 = (s.C0885m) r3
            int r3 = r3.f7109m
            int r6 = r6 + r3
            int r9 = r9 + 1
            goto L389
        L3a3:
            r3 = r16
            r47 = r22
            r9 = r24
        L3a9:
            if (r9 >= r12) goto L3b8
            if (r6 < r15) goto L3b5
            if (r6 <= 0) goto L3b5
            boolean r16 = r8.isEmpty()
            if (r16 == 0) goto L3b8
        L3b5:
            r16 = r15
            goto L3bb
        L3b8:
            r22 = r4
            goto L3e9
        L3bb:
            s.m r15 = r7.a(r10, r9)
            r22 = r4
            int r4 = r15.f7109m
            int r6 = r6 + r4
            if (r6 > r14) goto L3d5
            r24 = r6
            int r6 = r12 + (-1)
            if (r9 == r6) goto L3d7
            int r6 = r9 + 1
            int r19 = r19 - r4
            r20 = r6
            r47 = 1
            goto L3e0
        L3d5:
            r24 = r6
        L3d7:
            int r4 = r15.f7110n
            int r3 = java.lang.Math.max(r3, r4)
            r8.addLast(r15)
        L3e0:
            int r9 = r9 + 1
            r15 = r16
            r4 = r22
            r6 = r24
            goto L3a9
        L3e9:
            if (r6 >= r13) goto L424
            int r4 = r13 - r6
            int r19 = r19 - r4
            int r6 = r6 + r4
            r14 = r19
        L3f2:
            if (r14 >= r5) goto L412
            if (r20 <= 0) goto L412
            int r15 = r20 + (-1)
            r48 = r9
            s.m r9 = r7.a(r10, r15)
            r16 = r15
            r15 = 0
            r8.add(r15, r9)
            int r15 = r9.f7110n
            int r3 = java.lang.Math.max(r3, r15)
            int r9 = r9.f7109m
            int r14 = r14 + r9
            r20 = r16
            r9 = r48
            goto L3f2
        L412:
            r48 = r9
            r9 = r46
            int r46 = r9 + r4
            if (r14 >= 0) goto L421
            int r46 = r46 + r14
            int r6 = r6 + r14
            r4 = r46
            r14 = 0
            goto L42b
        L421:
            r4 = r46
            goto L42b
        L424:
            r48 = r9
            r9 = r46
            r4 = r9
            r14 = r19
        L42b:
            int r15 = java.lang.Math.round(r2)
            int r15 = java.lang.Integer.signum(r15)
            r16 = r3
            int r3 = java.lang.Integer.signum(r4)
            if (r15 != r3) goto L44c
            int r3 = java.lang.Math.round(r2)
            int r3 = java.lang.Math.abs(r3)
            int r15 = java.lang.Math.abs(r4)
            if (r3 < r15) goto L44c
            float r3 = (float) r4
            r15 = r3
            goto L44d
        L44c:
            r15 = r2
        L44d:
            float r2 = r2 - r15
            r3 = 0
            if (r0 == 0) goto L45c
            if (r4 <= r9) goto L45c
            int r19 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r19 > 0) goto L45c
            int r4 = r4 - r9
            float r4 = (float) r4
            float r4 = r4 + r2
            r9 = r4
            goto L45d
        L45c:
            r9 = r3
        L45d:
            if (r14 < 0) goto L95f
            int r2 = -r14
            java.lang.Object r4 = r8.first()
            s.m r4 = (s.C0885m) r4
            if (r5 > 0) goto L46e
            if (r27 >= 0) goto L46b
            goto L46e
        L46b:
            r3 = r4
            r4 = r14
            goto L49d
        L46e:
            int r5 = r8.f7167f
            r3 = r14
            r14 = 0
        L472:
            if (r14 >= r5) goto L498
            java.lang.Object r24 = r8.get(r14)
            r46 = r4
            r4 = r24
            s.m r4 = (s.C0885m) r4
            int r4 = r4.f7109m
            if (r3 == 0) goto L49a
            if (r4 > r3) goto L49a
            r24 = r5
            int r5 = s1.m.G(r8)
            if (r14 == r5) goto L49a
            int r3 = r3 - r4
            int r14 = r14 + 1
            java.lang.Object r4 = r8.get(r14)
            s.m r4 = (s.C0885m) r4
            r5 = r24
            goto L472
        L498:
            r46 = r4
        L49a:
            r4 = r3
            r3 = r46
        L49d:
            int r5 = r1.f7031k
            int r14 = r20 - r5
            r1 = 0
            int r14 = java.lang.Math.max(r1, r14)
            r46 = r9
            r1 = 1
            int r9 = r20 + (-1)
            if (r14 > r9) goto L4c5
            r1 = 0
        L4ae:
            if (r1 != 0) goto L4b5
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L4b5:
            r49 = r4
            s.m r4 = r7.a(r10, r9)
            r1.add(r4)
            if (r9 == r14) goto L4c8
            int r9 = r9 + (-1)
            r4 = r49
            goto L4ae
        L4c5:
            r49 = r4
            r1 = 0
        L4c8:
            int r4 = r22.size()
            r9 = -1
            int r4 = r4 + r9
            if (r4 < 0) goto L4f7
        L4d0:
            int r20 = r4 + (-1)
            r9 = r22
            java.lang.Object r4 = r9.get(r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            if (r4 >= r14) goto L4ee
            if (r1 != 0) goto L4e7
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L4e7:
            s.m r4 = r7.a(r10, r4)
            r1.add(r4)
        L4ee:
            if (r20 >= 0) goto L4f1
            goto L4f9
        L4f1:
            r22 = r9
            r4 = r20
            r9 = -1
            goto L4d0
        L4f7:
            r9 = r22
        L4f9:
            if (r1 != 0) goto L4fd
            r1 = r18
        L4fd:
            int r4 = r1.size()
            r14 = r16
            r16 = r2
            r2 = 0
        L506:
            if (r2 >= r4) goto L51d
            java.lang.Object r20 = r1.get(r2)
            r22 = r4
            r4 = r20
            s.m r4 = (s.C0885m) r4
            int r4 = r4.f7110n
            int r14 = java.lang.Math.max(r14, r4)
            int r2 = r2 + 1
            r4 = r22
            goto L506
        L51d:
            java.lang.Object r2 = s1.l.V(r8)
            s.m r2 = (s.C0885m) r2
            int r2 = r2.f7097a
            int r2 = r2 + r5
            int r4 = r12 + (-1)
            int r2 = java.lang.Math.min(r2, r4)
            java.lang.Object r5 = s1.l.V(r8)
            s.m r5 = (s.C0885m) r5
            int r5 = r5.f7097a
            r20 = 1
            int r5 = r5 + 1
            if (r5 > r2) goto L55b
            r20 = 0
        L53c:
            if (r20 != 0) goto L543
            java.util.ArrayList r20 = new java.util.ArrayList
            r20.<init>()
        L543:
            r50 = r13
            r22 = r14
            r14 = r20
            s.m r13 = r7.a(r10, r5)
            r14.add(r13)
            if (r5 == r2) goto L560
            int r5 = r5 + 1
            r20 = r14
            r14 = r22
            r13 = r50
            goto L53c
        L55b:
            r50 = r13
            r22 = r14
            r14 = 0
        L560:
            if (r0 == 0) goto L683
            if (r25 == 0) goto L683
            r5 = r25
            java.lang.Object r13 = r5.f7089j
            boolean r20 = r13.isEmpty()
            if (r20 != 0) goto L683
            int r20 = r13.size()
            r25 = 1
            int r20 = r20 + (-1)
            r51 = r0
            r25 = r14
            r14 = r20
        L57c:
            r0 = -1
            if (r0 >= r14) goto L5a3
            java.lang.Object r20 = r13.get(r14)
            r0 = r20
            s.m r0 = (s.C0885m) r0
            int r0 = r0.f7097a
            if (r0 <= r2) goto L5a0
            if (r14 == 0) goto L599
            int r0 = r14 + (-1)
            java.lang.Object r0 = r13.get(r0)
            s.m r0 = (s.C0885m) r0
            int r0 = r0.f7097a
            if (r0 > r2) goto L5a0
        L599:
            java.lang.Object r0 = r13.get(r14)
            s.m r0 = (s.C0885m) r0
            goto L5a4
        L5a0:
            int r14 = r14 + (-1)
            goto L57c
        L5a3:
            r0 = 0
        L5a4:
            java.lang.Object r13 = s1.l.V(r13)
            s.m r13 = (s.C0885m) r13
            if (r0 == 0) goto L5fd
            int r14 = r13.f7097a
            int r4 = java.lang.Math.min(r14, r4)
            int r0 = r0.f7097a
            if (r0 > r4) goto L5fd
            r14 = r25
        L5b8:
            if (r14 == 0) goto L5de
            r52 = r6
            int r6 = r14.size()
            r20 = r1
            r1 = 0
        L5c3:
            if (r1 >= r6) goto L5d9
            java.lang.Object r24 = r14.get(r1)
            r25 = r6
            r6 = r24
            s.m r6 = (s.C0885m) r6
            int r6 = r6.f7097a
            if (r6 != r0) goto L5d4
            goto L5db
        L5d4:
            int r1 = r1 + 1
            r6 = r25
            goto L5c3
        L5d9:
            r24 = 0
        L5db:
            s.m r24 = (s.C0885m) r24
            goto L5e4
        L5de:
            r20 = r1
            r52 = r6
            r24 = 0
        L5e4:
            if (r24 != 0) goto L5f4
            if (r14 != 0) goto L5ed
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
        L5ed:
            s.m r1 = r7.a(r10, r0)
            r14.add(r1)
        L5f4:
            if (r0 == r4) goto L603
            int r0 = r0 + 1
            r1 = r20
            r6 = r52
            goto L5b8
        L5fd:
            r20 = r1
            r52 = r6
            r14 = r25
        L603:
            int r0 = r13.f7107k
            int r1 = r5.f7091l
            int r1 = r1 - r0
            int r0 = r13.f7108l
            int r1 = r1 - r0
            float r0 = (float) r1
            float r0 = r0 - r15
            r1 = 0
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 <= 0) goto L68d
            int r1 = r13.f7097a
            r4 = 1
            int r1 = r1 + r4
            r4 = 0
        L617:
            if (r1 >= r12) goto L68d
            float r5 = (float) r4
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 >= 0) goto L68d
            if (r1 > r2) goto L640
            int r5 = r8.a()
            r6 = 0
        L625:
            if (r6 >= r5) goto L63a
            java.lang.Object r13 = r8.get(r6)
            r19 = r0
            r0 = r13
            s.m r0 = (s.C0885m) r0
            int r0 = r0.f7097a
            if (r0 != r1) goto L635
            goto L63d
        L635:
            int r6 = r6 + 1
            r0 = r19
            goto L625
        L63a:
            r19 = r0
            r13 = 0
        L63d:
            s.m r13 = (s.C0885m) r13
            goto L660
        L640:
            r19 = r0
            if (r14 == 0) goto L65f
            int r0 = r14.size()
            r5 = 0
        L649:
            if (r5 >= r0) goto L65a
            java.lang.Object r6 = r14.get(r5)
            r13 = r6
            s.m r13 = (s.C0885m) r13
            int r13 = r13.f7097a
            if (r13 != r1) goto L657
            goto L65b
        L657:
            int r5 = r5 + 1
            goto L649
        L65a:
            r6 = 0
        L65b:
            r13 = r6
            s.m r13 = (s.C0885m) r13
            goto L660
        L65f:
            r13 = 0
        L660:
            if (r13 == 0) goto L66a
            int r1 = r1 + 1
            int r0 = r13.f7109m
        L666:
            int r4 = r4 + r0
            r0 = r19
            goto L617
        L66a:
            if (r14 != 0) goto L671
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
        L671:
            s.m r0 = r7.a(r10, r1)
            r14.add(r0)
            int r1 = r1 + 1
            java.lang.Object r0 = s1.l.V(r14)
            s.m r0 = (s.C0885m) r0
            int r0 = r0.f7109m
            goto L666
        L683:
            r51 = r0
            r20 = r1
            r52 = r6
            r25 = r14
            r14 = r25
        L68d:
            if (r14 == 0) goto L6a1
            java.lang.Object r0 = s1.l.V(r14)
            s.m r0 = (s.C0885m) r0
            int r0 = r0.f7097a
            if (r0 <= r2) goto L6a1
            java.lang.Object r0 = s1.l.V(r14)
            s.m r0 = (s.C0885m) r0
            int r2 = r0.f7097a
        L6a1:
            int r0 = r9.size()
            r1 = 0
        L6a6:
            if (r1 >= r0) goto L6c5
            java.lang.Object r4 = r9.get(r1)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            if (r4 <= r2) goto L6c2
            if (r14 != 0) goto L6bb
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
        L6bb:
            s.m r4 = r7.a(r10, r4)
            r14.add(r4)
        L6c2:
            int r1 = r1 + 1
            goto L6a6
        L6c5:
            if (r14 != 0) goto L6c9
            r14 = r18
        L6c9:
            int r0 = r14.size()
            r2 = r22
            r1 = 0
        L6d0:
            if (r1 >= r0) goto L6e1
            java.lang.Object r4 = r14.get(r1)
            s.m r4 = (s.C0885m) r4
            int r4 = r4.f7110n
            int r2 = java.lang.Math.max(r2, r4)
            int r1 = r1 + 1
            goto L6d0
        L6e1:
            java.lang.Object r0 = r8.first()
            boolean r0 = D1.i.a(r3, r0)
            if (r0 == 0) goto L6fb
            boolean r0 = r20.isEmpty()
            if (r0 == 0) goto L6fb
            boolean r0 = r14.isEmpty()
            if (r0 == 0) goto L6fb
            r4 = r38
            r0 = 1
            goto L6fe
        L6fb:
            r4 = r38
            r0 = 0
        L6fe:
            int r1 = F1.a.y(r4, r2)
            r6 = r52
            int r2 = F1.a.x(r4, r6)
            r9 = r50
            int r10 = java.lang.Math.min(r2, r9)
            if (r6 >= r10) goto L712
            r10 = 1
            goto L713
        L712:
            r10 = 0
        L713:
            if (r10 == 0) goto L720
            if (r16 != 0) goto L718
            goto L720
        L718:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "non-zero itemsScrollOffset"
            r0.<init>(r1)
            throw r0
        L720:
            java.util.ArrayList r11 = new java.util.ArrayList
            int r13 = r8.a()
            int r18 = r20.size()
            int r18 = r18 + r13
            int r13 = r14.size()
            int r13 = r13 + r18
            r11.<init>(r13)
            if (r10 == 0) goto L7ff
            boolean r10 = r20.isEmpty()
            if (r10 == 0) goto L7f7
            boolean r10 = r14.isEmpty()
            if (r10 == 0) goto L7f7
            int r10 = r8.a()
            int[] r13 = new int[r10]
            r14 = 0
        L74a:
            if (r14 >= r10) goto L76b
            if (r17 != 0) goto L752
            r38 = r15
            r15 = r14
            goto L75c
        L752:
            int r16 = r10 - r14
            r18 = 1
            int r16 = r16 + (-1)
            r38 = r15
            r15 = r16
        L75c:
            java.lang.Object r15 = r8.get(r15)
            s.m r15 = (s.C0885m) r15
            int r15 = r15.f7108l
            r13[r14] = r15
            int r14 = r14 + 1
            r15 = r38
            goto L74a
        L76b:
            r38 = r15
            int[] r14 = new int[r10]
            r15 = 0
        L770:
            if (r15 >= r10) goto L779
            r16 = 0
            r14[r15] = r16
            int r15 = r15 + 1
            goto L770
        L779:
            r15 = r34
            if (r15 == 0) goto L7ef
            r34 = r3
            r3 = r28
            r15.c(r2, r3, r13, r14)
            if (r17 != 0) goto L794
            I1.d r13 = new I1.d
            int r15 = r10 + (-1)
            r39 = r0
            r28 = r3
            r0 = 1
            r3 = 0
            r13.<init>(r3, r15, r0)
            goto L7aa
        L794:
            r39 = r0
            r28 = r3
            r0 = 1
            r3 = 0
            I1.d r13 = new I1.d
            int r15 = r10 + (-1)
            r13.<init>(r3, r15, r0)
            int r15 = -r0
            I1.b r0 = new I1.b
            int r13 = r13.f1771e
            r0.<init>(r13, r3, r15)
            r13 = r0
        L7aa:
            int r0 = r13.f1770d
            int r15 = r13.f1771e
            int r13 = r13.f1772f
            if (r13 <= 0) goto L7b4
            if (r0 <= r15) goto L7b8
        L7b4:
            if (r13 >= 0) goto L7eb
            if (r15 > r0) goto L7eb
        L7b8:
            r16 = r14[r0]
            if (r17 != 0) goto L7c0
            r3 = r0
            r44 = 1
            goto L7c8
        L7c0:
            int r18 = r10 - r0
            r44 = 1
            int r18 = r18 + (-1)
            r3 = r18
        L7c8:
            java.lang.Object r3 = r8.get(r3)
            s.m r3 = (s.C0885m) r3
            if (r17 == 0) goto L7db
            int r16 = r2 - r16
            r54 = r10
            int r10 = r3.f7108l
            int r16 = r16 - r10
        L7d8:
            r10 = r16
            goto L7de
        L7db:
            r54 = r10
            goto L7d8
        L7de:
            r3.c(r10, r1, r2)
            r11.add(r3)
            if (r0 == r15) goto L85e
            int r0 = r0 + r13
            r10 = r54
            r3 = 0
            goto L7b8
        L7eb:
            r44 = 1
            goto L85e
        L7ef:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1 = r43
            r0.<init>(r1)
            throw r0
        L7f7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "no extra items"
            r0.<init>(r1)
            throw r0
        L7ff:
            r39 = r0
            r34 = r3
            r38 = r15
            r44 = 1
            int r0 = r20.size()
            r10 = r16
            r3 = 0
        L80e:
            if (r3 >= r0) goto L82a
            r13 = r20
            java.lang.Object r15 = r13.get(r3)
            s.m r15 = (s.C0885m) r15
            r54 = r0
            int r0 = r15.f7109m
            int r10 = r10 - r0
            r15.c(r10, r1, r2)
            r11.add(r15)
            int r3 = r3 + 1
            r0 = r54
            r20 = r13
            goto L80e
        L82a:
            int r0 = r8.a()
            r3 = r16
            r10 = 0
        L831:
            if (r10 >= r0) goto L845
            java.lang.Object r13 = r8.get(r10)
            s.m r13 = (s.C0885m) r13
            r13.c(r3, r1, r2)
            r11.add(r13)
            int r13 = r13.f7109m
            int r3 = r3 + r13
            int r10 = r10 + 1
            goto L831
        L845:
            int r0 = r14.size()
            r10 = 0
        L84a:
            if (r10 >= r0) goto L85e
            java.lang.Object r13 = r14.get(r10)
            s.m r13 = (s.C0885m) r13
            r13.c(r3, r1, r2)
            r11.add(r13)
            int r13 = r13.f7109m
            int r3 = r3 + r13
            int r10 = r10 + 1
            goto L84a
        L85e:
            r16 = r36
            r17 = r1
            r18 = r2
            r19 = r11
            r20 = r21
            r21 = r7
            r22 = r51
            r24 = r49
            r25 = r6
            r16.b(r17, r18, r19, r20, r21, r22, r23, r24, r25)
            if (r51 != 0) goto L8a7
            r36.a()
            r13 = 0
            boolean r0 = L0.j.a(r13, r13)
            if (r0 != 0) goto L8a7
            int r0 = (int) r13
            int r0 = java.lang.Math.max(r1, r0)
            int r1 = F1.a.y(r4, r0)
            int r0 = (int) r13
            int r0 = java.lang.Math.max(r2, r0)
            int r0 = F1.a.x(r4, r0)
            if (r0 == r2) goto L8a6
            int r2 = r11.size()
            r3 = 0
        L899:
            if (r3 >= r2) goto L8a6
            java.lang.Object r4 = r11.get(r3)
            s.m r4 = (s.C0885m) r4
            r4.f7111o = r0
            int r3 = r3 + 1
            goto L899
        L8a6:
            r2 = r0
        L8a7:
            r0 = r48
            if (r0 < r12) goto L8b0
            if (r6 <= r9) goto L8ae
            goto L8b0
        L8ae:
            r5 = 0
            goto L8b2
        L8b0:
            r5 = r44
        L8b2:
            P.h r0 = new P.h
            r14 = r31
            G.c0 r3 = r14.f7150u
            r6 = r51
            r4 = 0
            r0.<init>(r11, r4, r6, r3)
            int r1 = r1 + r33
            r3 = r41
            int r1 = F1.a.y(r3, r1)
            int r2 = r2 + r35
            int r2 = F1.a.x(r3, r2)
            r3 = r30
            r15 = r45
            o0.F r0 = r15.s(r1, r2, r3, r0)
            if (r39 == 0) goto L8d8
            r1 = r11
            goto L928
        L8d8:
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r11.size()
            r1.<init>(r2)
            int r2 = r11.size()
            r3 = 0
        L8e6:
            if (r3 >= r2) goto L928
            java.lang.Object r4 = r11.get(r3)
            r6 = r4
            s.m r6 = (s.C0885m) r6
            int r9 = r6.f7097a
            java.lang.Object r10 = r8.first()
            s.m r10 = (s.C0885m) r10
            int r10 = r10.f7097a
            if (r9 < r10) goto L925
            boolean r9 = r8.isEmpty()
            if (r9 != 0) goto L91d
            java.lang.Object[] r9 = r8.f7166e
            int r10 = r8.f7165d
            int r13 = s1.m.G(r8)
            int r13 = r13 + r10
            int r10 = r8.h(r13)
            r9 = r9[r10]
            s.m r9 = (s.C0885m) r9
            int r9 = r9.f7097a
            int r6 = r6.f7097a
            if (r6 <= r9) goto L919
            goto L925
        L919:
            r1.add(r4)
            goto L925
        L91d:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "ArrayDeque is empty."
            r0.<init>(r1)
            throw r0
        L925:
            int r3 = r3 + 1
            goto L8e6
        L928:
            s.l r21 = new s.l
            r2 = r21
            long r3 = r7.f7066c
            r17 = r12
            r12 = r3
            r11 = r28
            r16 = 0
            r3 = r34
            r4 = r49
            r18 = r32
            r6 = r38
            r7 = r0
            r8 = r46
            r9 = r47
            r10 = r29
            r0 = r14
            r14 = r1
            r22 = r15
            r1 = r16
            r15 = r18
            r16 = r40
            r18 = r37
            r19 = r26
            r20 = r27
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r18, r19, r20)
        L957:
            boolean r3 = r22.A()
            r0.f(r2, r3, r1)
            return r2
        L95f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "negative currentFirstItemScrollOffset"
            r0.<init>(r1)
            throw r0
        L967:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "invalid afterContentPadding"
            r0.<init>(r1)
            throw r0
        L96f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "invalid beforeContentPadding"
            r0.<init>(r1)
            throw r0
        L977:
            Q.t.f(r2, r5, r4)
            throw r0
        L97b:
            r1 = r10
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r1)
            throw r0
        L982:
            r11 = r54
            G.p r11 = (G.C0113p) r11
            r0 = r55
            java.lang.Number r0 = (java.lang.Number) r0
            r0.intValue()
            r1 = r53
            int r0 = r1.f7031k
            r0 = r0 | 1
            int r12 = G.C0089d.T(r0)
            S.c r7 = r1.f7032l
            java.lang.Object r0 = r1.f7034n
            r8 = r0
            p.m r8 = (p.C0657m) r8
            java.lang.Object r0 = r1.f7033m
            r2 = r0
            S.q r2 = (S.q) r2
            s.u r3 = r1.f7026f
            r.H r4 = r1.f7027g
            boolean r5 = r1.f7028h
            r.h r6 = r1.f7029i
            boolean r9 = r1.f7030j
            java.lang.Object r0 = r1.f7035o
            r10 = r0
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            Y.h.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
