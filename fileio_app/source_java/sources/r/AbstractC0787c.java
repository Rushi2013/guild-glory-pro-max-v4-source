package r;
/* renamed from: r.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0787c {

    /* renamed from: a  reason: collision with root package name */
    public static final r.C0786b f6494a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final r.C0786b f6495b = null;

    static {
            r.b r0 = new r.b
            r1 = 0
            r0.<init>(r1)
            r.AbstractC0787c.f6494a = r0
            r.b r0 = new r.b
            r1 = 1
            r0.<init>(r1)
            r.AbstractC0787c.f6495b = r0
            return
    }

    public static final void a(G.C0113p r5, S.q r6) {
            r.m r0 = r.C0797m.f6513c
            int r1 = r5.f1510P
            S.q r6 = S.a.d(r5, r6)
            G.n0 r2 = r5.m()
            q0.i r3 = q0.InterfaceC0758j.f6322c
            r3.getClass()
            q0.n r3 = q0.C0757i.f6317b
            F0.n r4 = r5.f1511a
            r5.Y()
            boolean r4 = r5.f1509O
            if (r4 == 0) goto L20
            r5.l(r3)
            goto L23
        L20:
            r5.h0()
        L23:
            q0.h r3 = q0.C0757i.f6320e
            G.C0089d.Q(r5, r0, r3)
            q0.h r0 = q0.C0757i.f6319d
            G.C0089d.Q(r5, r2, r0)
            q0.h r0 = q0.C0757i.f6318c
            G.C0089d.Q(r5, r6, r0)
            q0.h r6 = q0.C0757i.f6321f
            boolean r0 = r5.f1509O
            if (r0 != 0) goto L46
            java.lang.Object r0 = r5.K()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            boolean r0 = D1.i.a(r0, r2)
            if (r0 != 0) goto L49
        L46:
            A.AbstractC0016m.k(r1, r5, r1, r6)
        L49:
            r6 = 1
            r5.p(r6)
            return
    }

    public static final r.K b(o0.InterfaceC0528D r1) {
            java.lang.Object r1 = r1.t()
            boolean r0 = r1 instanceof r.K
            if (r0 == 0) goto Lb
            r.K r1 = (r.K) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            return r1
    }

    public static final float c(r.K r0) {
            if (r0 == 0) goto L5
            float r0 = r0.f6448a
            goto L6
        L5:
            r0 = 0
        L6:
            return r0
    }

    public static o0.InterfaceC0530F d(r.J r41, int r42, int r43, int r44, int r45, int r46, o0.InterfaceC0531G r47, java.util.List r48, o0.AbstractC0537M[] r49, int r50) {
            r0 = r41
            r1 = r42
            r2 = r44
            r3 = r45
            r4 = r46
            r5 = r48
            r6 = r50
            long r7 = (long) r4
            int[] r9 = new int[r6]
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
        L18:
            if (r12 >= r6) goto L89
            java.lang.Object r19 = r5.get(r12)
            r11 = r19
            o0.D r11 = (o0.InterfaceC0528D) r11
            r.K r19 = b(r11)
            float r19 = c(r19)
            r18 = 0
            int r20 = (r19 > r18 ? 1 : (r19 == r18 ? 0 : -1))
            if (r20 <= 0) goto L37
            float r10 = r10 + r19
            int r13 = r13 + 1
            r20 = r7
            goto L7e
        L37:
            int r15 = r2 - r14
            r19 = r49[r12]
            if (r19 != 0) goto L5c
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r2 != r1) goto L49
            r20 = r7
            r1 = 2147483647(0x7fffffff, float:NaN)
        L47:
            r5 = 0
            goto L51
        L49:
            if (r15 >= 0) goto L4d
            r1 = 0
            goto L4e
        L4d:
            r1 = r15
        L4e:
            r20 = r7
            goto L47
        L51:
            long r6 = r0.j(r5, r1, r3, r5)
            o0.M r19 = r11.a(r6)
        L59:
            r1 = r19
            goto L5f
        L5c:
            r20 = r7
            goto L59
        L5f:
            int r5 = r0.i(r1)
            int r6 = r0.e(r1)
            r9[r12] = r5
            int r7 = r15 - r5
            if (r7 >= 0) goto L6e
            r7 = 0
        L6e:
            int r15 = java.lang.Math.min(r4, r7)
            int r5 = r5 + r15
            int r14 = r14 + r5
            r5 = r17
            int r5 = java.lang.Math.max(r5, r6)
            r49[r12] = r1
            r17 = r5
        L7e:
            int r12 = r12 + 1
            r1 = r42
            r5 = r48
            r6 = r50
            r7 = r20
            goto L18
        L89:
            r20 = r7
            r5 = r17
            if (r13 != 0) goto L9a
            int r14 = r14 - r15
            r6 = r42
            r7 = r0
            r15 = r5
            r19 = r9
            r2 = 0
            r5 = 0
            goto L32e
        L9a:
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r2 == r1) goto La1
            r1 = r2
            goto La3
        La1:
            r1 = r42
        La3:
            int r4 = r13 + (-1)
            long r6 = (long) r4
            long r7 = r20 * r6
            int r4 = r1 - r14
            long r11 = (long) r4
            long r11 = r11 - r7
            r22 = 0
            int r4 = (r11 > r22 ? 1 : (r11 == r22 ? 0 : -1))
            if (r4 >= 0) goto Lb4
            r11 = r22
        Lb4:
            float r4 = (float) r11
            float r4 = r4 / r10
            r22 = r11
            r6 = 0
        Lb9:
            java.lang.String r15 = "weightedSize "
            r17 = r5
            java.lang.String r5 = "weightUnitSpace "
            r19 = r9
            java.lang.String r9 = "totalWeight "
            java.lang.String r3 = "remainingToTarget "
            r46 = r15
            java.lang.String r15 = "arrangementSpacingTotal "
            r24 = r5
            java.lang.String r5 = "fixedSpace "
            r25 = r10
            java.lang.String r10 = "weightChildrenCount "
            r26 = r9
            java.lang.String r9 = "arrangementSpacingPx "
            r27 = r11
            java.lang.String r11 = "targetSpace "
            java.lang.String r12 = "mainAxisMin "
            r0 = r50
            if (r6 >= r0) goto L181
            r0 = r48
            java.lang.Object r29 = r0.get(r6)
            o0.D r29 = (o0.InterfaceC0528D) r29
            r.K r29 = b(r29)
            r30 = r3
            float r3 = c(r29)
            r31 = r7
            float r7 = r4 * r3
            int r3 = java.lang.Math.round(r7)     // Catch: java.lang.IllegalArgumentException -> L10d
            long r7 = (long) r3
            long r22 = r22 - r7
            int r6 = r6 + 1
            r0 = r41
            r3 = r45
            r5 = r17
            r9 = r19
            r10 = r25
            r11 = r27
            r7 = r31
            goto Lb9
        L10d:
            r0 = move-exception
            r6 = r0
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r16 = r6
            java.lang.String r6 = "This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax "
            r8.<init>(r6)
            r8.append(r2)
            r8.append(r12)
            r6 = r42
            r8.append(r6)
            r8.append(r11)
            r8.append(r1)
            r8.append(r9)
            r1 = r20
            r8.append(r1)
            r8.append(r10)
            r8.append(r13)
            r8.append(r5)
            r8.append(r14)
            r8.append(r15)
            r1 = r31
            r8.append(r1)
            r1 = r30
            r8.append(r1)
            r1 = r27
            r8.append(r1)
            r1 = r26
            r8.append(r1)
            r1 = r25
            r8.append(r1)
            r1 = r24
            r8.append(r1)
            r8.append(r4)
            java.lang.String r1 = "itemWeight "
            r8.append(r1)
            r8.append(r3)
            r3 = r46
            r8.append(r3)
            r8.append(r7)
            java.lang.String r1 = r8.toString()
            r0.<init>(r1)
            r1 = r16
            java.lang.Throwable r0 = r0.initCause(r1)
            throw r0
        L181:
            r6 = r42
            r33 = r7
            r7 = r20
            r37 = r24
            r35 = r27
            r20 = r3
            r24 = r5
            r21 = r14
            r0 = 0
            r3 = 0
            r14 = r48
            r5 = r50
            r40 = r17
            r17 = r15
            r15 = r40
        L19d:
            if (r0 >= r5) goto L31b
            r27 = r49[r0]
            if (r27 != 0) goto L2db
            java.lang.Object r27 = r14.get(r0)
            r5 = r27
            o0.D r5 = (o0.InterfaceC0528D) r5
            r.K r14 = b(r5)
            r27 = r13
            float r13 = c(r14)
            r18 = 0
            int r28 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            if (r28 <= 0) goto L2d3
            r28 = r10
            int r10 = java.lang.Long.signum(r22)
            r29 = r7
            long r7 = (long) r10
            long r22 = r22 - r7
            float r7 = r4 * r13
            int r8 = java.lang.Math.round(r7)
            int r8 = r8 + r10
            r31 = r10
            r10 = 0
            int r8 = java.lang.Math.max(r10, r8)
            r10 = 1
            if (r14 == 0) goto L1e7
            boolean r14 = r14.f6449b     // Catch: java.lang.IllegalArgumentException -> L1da
            goto L1e8
        L1da:
            r0 = move-exception
            r38 = r4
            r39 = r9
            r32 = r13
            r4 = r20
            r20 = r7
            goto L245
        L1e7:
            r14 = r10
        L1e8:
            if (r14 == 0) goto L1ff
            r14 = 2147483647(0x7fffffff, float:NaN)
            if (r8 == r14) goto L202
            r38 = r4
            r14 = r8
            r39 = r9
            r32 = r13
            r4 = r20
        L1f8:
            r13 = r45
            r20 = r7
            r7 = r41
            goto L20c
        L1ff:
            r14 = 2147483647(0x7fffffff, float:NaN)
        L202:
            r38 = r4
            r39 = r9
            r32 = r13
            r4 = r20
            r14 = 0
            goto L1f8
        L20c:
            long r8 = r7.j(r14, r8, r13, r10)     // Catch: java.lang.IllegalArgumentException -> L244
            o0.M r5 = r5.a(r8)
            int r8 = r7.i(r5)
            int r9 = r7.e(r5)
            r19[r0] = r8
            int r3 = r3 + r8
            int r8 = java.lang.Math.max(r15, r9)
            r49[r0] = r5
            r15 = r8
            r31 = r17
            r5 = r21
            r32 = r24
            r8 = r25
            r14 = r27
            r10 = r28
            r20 = r29
            r24 = r33
            r29 = r37
            r17 = r38
            r9 = r39
            r28 = r46
            r30 = r26
            r26 = r35
            goto L2fa
        L244:
            r0 = move-exception
        L245:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax "
            r5.<init>(r7)
            r5.append(r2)
            r5.append(r12)
            r5.append(r6)
            r5.append(r11)
            r5.append(r1)
            r9 = r39
            r5.append(r9)
            r1 = r29
            r5.append(r1)
            r10 = r28
            r5.append(r10)
            r14 = r27
            r5.append(r14)
            r1 = r24
            r5.append(r1)
            r1 = r21
            r5.append(r1)
            r1 = r17
            r5.append(r1)
            r1 = r33
            r5.append(r1)
            r5.append(r4)
            r1 = r35
            r5.append(r1)
            r1 = r26
            r5.append(r1)
            r1 = r25
            r5.append(r1)
            r1 = r37
            r5.append(r1)
            r1 = r38
            r5.append(r1)
            java.lang.String r1 = "weight "
            r5.append(r1)
            r1 = r32
            r5.append(r1)
            r1 = r46
            r5.append(r1)
            r4 = r20
            r5.append(r4)
            java.lang.String r1 = "crossAxisDesiredSize nullremainderUnit "
            r5.append(r1)
            r1 = r31
            r5.append(r1)
            java.lang.String r1 = "childMainAxisSize "
            r5.append(r1)
            r5.append(r8)
            java.lang.String r1 = r5.toString()
            r3.<init>(r1)
            java.lang.Throwable r0 = r3.initCause(r0)
            throw r0
        L2d3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "All weights <= 0 should have placeables"
            r0.<init>(r1)
            throw r0
        L2db:
            r28 = r46
            r14 = r13
            r31 = r17
            r5 = r21
            r32 = r24
            r30 = r26
            r26 = r35
            r29 = r37
            r18 = 0
            r13 = r45
            r17 = r4
            r4 = r20
            r20 = r7
            r8 = r25
            r24 = r33
            r7 = r41
        L2fa:
            int r0 = r0 + 1
            r13 = r14
            r33 = r24
            r35 = r26
            r46 = r28
            r37 = r29
            r26 = r30
            r24 = r32
            r14 = r48
            r25 = r8
            r7 = r20
            r20 = r4
            r21 = r5
            r4 = r17
            r17 = r31
            r5 = r50
            goto L19d
        L31b:
            r7 = r41
            r5 = r21
            r24 = r33
            long r0 = (long) r3
            long r0 = r0 + r24
            int r0 = (int) r0
            int r1 = r2 - r5
            r2 = 0
            int r0 = a.AbstractC0220a.u(r0, r2, r1)
            r14 = r5
            r5 = r0
        L32e:
            int r5 = r5 + r14
            if (r5 >= 0) goto L332
            r5 = r2
        L332:
            int r0 = java.lang.Math.max(r5, r6)
            r1 = r43
            int r1 = java.lang.Math.max(r1, r2)
            int r1 = java.lang.Math.max(r15, r1)
            r3 = r50
            int[] r4 = new int[r3]
            r5 = r2
        L345:
            if (r5 >= r3) goto L34c
            r4[r5] = r2
            int r5 = r5 + 1
            goto L345
        L34c:
            r5 = r47
            r6 = r19
            r7.b(r0, r5, r6, r4)
            r42 = r49
            r43 = r47
            r44 = r4
            r45 = r0
            r46 = r1
            o0.F r0 = r41.d(r42, r43, r44, r45, r46)
            return r0
    }

    public static final r.D e(T0.a r4) {
            r.D r0 = new r.D
            int r1 = r4.f2889a
            int r2 = r4.f2892d
            int r3 = r4.f2890b
            int r4 = r4.f2891c
            r0.<init>(r1, r3, r4, r2)
            return r0
    }
}
