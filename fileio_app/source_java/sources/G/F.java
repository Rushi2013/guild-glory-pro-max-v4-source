package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class F extends Q.y implements G.S0 {

    /* renamed from: e  reason: collision with root package name */
    public final kotlin.jvm.functions.Function0 f1330e;

    /* renamed from: f  reason: collision with root package name */
    public final G.W f1331f;

    /* renamed from: g  reason: collision with root package name */
    public G.E f1332g;

    public F(kotlin.jvm.functions.Function0 r1, G.W r2) {
            r0 = this;
            r0.<init>()
            r0.f1330e = r1
            r0.f1331f = r2
            G.E r1 = new G.E
            r1.<init>()
            r0.f1332g = r1
            return
    }

    @Override // Q.x
    public final void a(Q.z r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>"
            D1.i.c(r2, r0)
            G.E r2 = (G.E) r2
            r1.f1332g = r2
            return
    }

    @Override // Q.x
    public final Q.z b() {
            r1 = this;
            G.E r0 = r1.f1332g
            return r0
    }

    public final G.E g(G.E r22, Q.i r23, boolean r24, kotlin.jvm.functions.Function0 r25) {
            r21 = this;
            r1 = r21
            r0 = r22
            r2 = r23
            boolean r3 = r0.c(r1, r2)
            r4 = 1
            r5 = 0
            if (r3 == 0) goto Lcf
            if (r24 == 0) goto Lce
            I.d r3 = G.C0089d.A()
            int r6 = r3.f1755f
            if (r6 <= 0) goto L25
            java.lang.Object[] r7 = r3.f1753d
            r8 = r5
        L1b:
            r9 = r7[r8]
            G.o r9 = (G.C0111o) r9
            r9.b()
            int r8 = r8 + r4
            if (r8 < r6) goto L1b
        L25:
            j.w r6 = r0.f1313e     // Catch: java.lang.Throwable -> L3a
            F0.n r7 = G.N0.f1388a     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r8 = r7.g()     // Catch: java.lang.Throwable -> L3a
            O.p r8 = (O.p) r8     // Catch: java.lang.Throwable -> L3a
            if (r8 != 0) goto L3d
            O.p r8 = new O.p     // Catch: java.lang.Throwable -> L3a
            r8.<init>(r5)     // Catch: java.lang.Throwable -> L3a
            r7.v(r8)     // Catch: java.lang.Throwable -> L3a
            goto L3d
        L3a:
            r0 = move-exception
            goto Lba
        L3d:
            int r7 = r8.f2262a     // Catch: java.lang.Throwable -> L3a
            java.lang.Object[] r9 = r6.f4324b     // Catch: java.lang.Throwable -> L3a
            int[] r10 = r6.f4325c     // Catch: java.lang.Throwable -> L3a
            long[] r6 = r6.f4323a     // Catch: java.lang.Throwable -> L3a
            int r11 = r6.length     // Catch: java.lang.Throwable -> L3a
            int r11 = r11 + (-2)
            if (r11 < 0) goto La5
            r12 = r5
        L4b:
            r13 = r6[r12]     // Catch: java.lang.Throwable -> L3a
            r24 = r6
            long r5 = ~r13     // Catch: java.lang.Throwable -> L3a
            r16 = 7
            long r5 = r5 << r16
            long r5 = r5 & r13
            r16 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r5 = r5 & r16
            int r5 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r5 == 0) goto L9c
            int r5 = r12 - r11
            int r5 = ~r5     // Catch: java.lang.Throwable -> L3a
            int r5 = r5 >>> 31
            r6 = 8
            int r5 = 8 - r5
            r15 = 0
        L6a:
            if (r15 >= r5) goto L99
            r17 = 255(0xff, double:1.26E-321)
            long r17 = r13 & r17
            r19 = 128(0x80, double:6.3E-322)
            int r17 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r17 >= 0) goto L92
            int r17 = r12 << 3
            int r17 = r17 + r15
            r18 = r9[r17]     // Catch: java.lang.Throwable -> L3a
            r17 = r10[r17]     // Catch: java.lang.Throwable -> L3a
            r4 = r18
            Q.x r4 = (Q.x) r4     // Catch: java.lang.Throwable -> L3a
            int r6 = r7 + r17
            r8.f2262a = r6     // Catch: java.lang.Throwable -> L3a
            kotlin.jvm.functions.Function1 r6 = r23.f()     // Catch: java.lang.Throwable -> L3a
            if (r6 == 0) goto L8f
            r6.invoke(r4)     // Catch: java.lang.Throwable -> L3a
        L8f:
            r4 = 8
            goto L93
        L92:
            r4 = r6
        L93:
            long r13 = r13 >> r4
            int r15 = r15 + 1
            r6 = r4
            r4 = 1
            goto L6a
        L99:
            r4 = r6
            if (r5 != r4) goto La5
        L9c:
            if (r12 == r11) goto La5
            int r12 = r12 + 1
            r6 = r24
            r4 = 1
            r5 = 0
            goto L4b
        La5:
            r8.f2262a = r7     // Catch: java.lang.Throwable -> L3a
            int r2 = r3.f1755f
            if (r2 <= 0) goto Lce
            java.lang.Object[] r3 = r3.f1753d
            r5 = 0
        Lae:
            r4 = r3[r5]
            G.o r4 = (G.C0111o) r4
            r4.a()
            r4 = 1
            int r5 = r5 + r4
            if (r5 < r2) goto Lae
            goto Lce
        Lba:
            int r2 = r3.f1755f
            if (r2 <= 0) goto Lcd
            java.lang.Object[] r3 = r3.f1753d
            r5 = 0
        Lc1:
            r4 = r3[r5]
            G.o r4 = (G.C0111o) r4
            r4.a()
            r4 = 1
            int r5 = r5 + r4
            if (r5 >= r2) goto Lcd
            goto Lc1
        Lcd:
            throw r0
        Lce:
            return r0
        Lcf:
            j.w r2 = new j.w
            r2.<init>()
            F0.n r3 = G.N0.f1388a
            java.lang.Object r4 = r3.g()
            O.p r4 = (O.p) r4
            if (r4 != 0) goto Le8
            O.p r4 = new O.p
            r5 = 0
            r4.<init>(r5)
            r3.v(r4)
            goto Le9
        Le8:
            r5 = 0
        Le9:
            int r3 = r4.f2262a
            I.d r6 = G.C0089d.A()
            int r7 = r6.f1755f
            if (r7 <= 0) goto L107
            java.lang.Object[] r8 = r6.f1753d
            r16 = r5
        Lf7:
            r9 = r8[r16]
            G.o r9 = (G.C0111o) r9
            r9.b()
            r9 = 1
            int r10 = r16 + 1
            if (r10 < r7) goto L104
            goto L107
        L104:
            r16 = r10
            goto Lf7
        L107:
            int r7 = r3 + 1
            r4.f2262a = r7     // Catch: java.lang.Throwable -> L19c
            D.f r7 = new D.f     // Catch: java.lang.Throwable -> L19c
            r7.<init>(r1, r4, r2, r3)     // Catch: java.lang.Throwable -> L19c
            r8 = r25
            java.lang.Object r7 = Q.t.e(r8, r7)     // Catch: java.lang.Throwable -> L19c
            r4.f2262a = r3     // Catch: java.lang.Throwable -> L19c
            int r3 = r6.f1755f
            if (r3 <= 0) goto L129
            java.lang.Object[] r4 = r6.f1753d
        L11e:
            r6 = r4[r5]
            G.o r6 = (G.C0111o) r6
            r6.a()
            r6 = 1
            int r5 = r5 + r6
            if (r5 < r3) goto L11e
        L129:
            java.lang.Object r3 = Q.p.f2649b
            monitor-enter(r3)
            Q.i r4 = Q.p.k()     // Catch: java.lang.Throwable -> L14a
            java.lang.Object r5 = r0.f1314f     // Catch: java.lang.Throwable -> L14a
            java.lang.Object r6 = G.E.f1310h     // Catch: java.lang.Throwable -> L14a
            if (r5 == r6) goto L14c
            G.W r6 = r1.f1331f     // Catch: java.lang.Throwable -> L14a
            if (r6 == 0) goto L14c
            boolean r5 = r6.a(r7, r5)     // Catch: java.lang.Throwable -> L14a
            r6 = 1
            if (r5 != r6) goto L14c
            r0.f1313e = r2     // Catch: java.lang.Throwable -> L14a
            int r2 = r0.d(r1, r4)     // Catch: java.lang.Throwable -> L14a
            r0.f1315g = r2     // Catch: java.lang.Throwable -> L14a
            goto L16a
        L14a:
            r0 = move-exception
            goto L19a
        L14c:
            G.E r0 = r1.f1332g     // Catch: java.lang.Throwable -> L14a
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L14a
            Q.z r5 = Q.p.m(r0, r1)     // Catch: java.lang.Throwable -> L197
            r5.a(r0)     // Catch: java.lang.Throwable -> L197
            int r0 = r4.d()     // Catch: java.lang.Throwable -> L197
            r5.f2691a = r0     // Catch: java.lang.Throwable -> L197
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14a
            r0 = r5
            G.E r0 = (G.E) r0     // Catch: java.lang.Throwable -> L14a
            r0.f1313e = r2     // Catch: java.lang.Throwable -> L14a
            int r2 = r0.d(r1, r4)     // Catch: java.lang.Throwable -> L14a
            r0.f1315g = r2     // Catch: java.lang.Throwable -> L14a
            r0.f1314f = r7     // Catch: java.lang.Throwable -> L14a
        L16a:
            monitor-exit(r3)
            F0.n r2 = G.N0.f1388a
            java.lang.Object r2 = r2.g()
            O.p r2 = (O.p) r2
            if (r2 == 0) goto L196
            int r2 = r2.f2262a
            if (r2 != 0) goto L196
            Q.i r2 = Q.p.k()
            r2.m()
            monitor-enter(r3)
            Q.i r2 = Q.p.k()     // Catch: java.lang.Throwable -> L193
            int r4 = r2.d()     // Catch: java.lang.Throwable -> L193
            r0.f1311c = r4     // Catch: java.lang.Throwable -> L193
            int r2 = r2.h()     // Catch: java.lang.Throwable -> L193
            r0.f1312d = r2     // Catch: java.lang.Throwable -> L193
            monitor-exit(r3)
            goto L196
        L193:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L196:
            return r0
        L197:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14a
            throw r0     // Catch: java.lang.Throwable -> L14a
        L19a:
            monitor-exit(r3)
            throw r0
        L19c:
            r0 = move-exception
            int r2 = r6.f1755f
            if (r2 <= 0) goto L1af
            java.lang.Object[] r3 = r6.f1753d
        L1a3:
            r4 = r3[r5]
            G.o r4 = (G.C0111o) r4
            r4.a()
            r4 = 1
            int r5 = r5 + r4
            if (r5 >= r2) goto L1af
            goto L1a3
        L1af:
            throw r0
    }

    @Override // G.S0
    public final java.lang.Object getValue() {
            r4 = this;
            Q.i r0 = Q.p.k()
            kotlin.jvm.functions.Function1 r0 = r0.f()
            if (r0 == 0) goto Ld
            r0.invoke(r4)
        Ld:
            Q.i r0 = Q.p.k()
            G.E r1 = r4.f1332g
            Q.z r1 = Q.p.j(r1, r0)
            G.E r1 = (G.E) r1
            r2 = 1
            kotlin.jvm.functions.Function0 r3 = r4.f1330e
            G.E r0 = r4.g(r1, r0, r2, r3)
            java.lang.Object r0 = r0.f1314f
            return r0
    }

    public final G.E h() {
            r4 = this;
            Q.i r0 = Q.p.k()
            G.E r1 = r4.f1332g
            Q.z r1 = Q.p.j(r1, r0)
            G.E r1 = (G.E) r1
            r2 = 0
            kotlin.jvm.functions.Function0 r3 = r4.f1330e
            G.E r0 = r4.g(r1, r0, r2, r3)
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            G.E r0 = r3.f1332g
            Q.z r0 = Q.p.i(r0)
            G.E r0 = (G.E) r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DerivedState(value="
            r0.<init>(r1)
            G.E r1 = r3.f1332g
            Q.z r1 = Q.p.i(r1)
            G.E r1 = (G.E) r1
            Q.i r2 = Q.p.k()
            boolean r2 = r1.c(r3, r2)
            if (r2 == 0) goto L28
            java.lang.Object r1 = r1.f1314f
            java.lang.String r1 = java.lang.String.valueOf(r1)
            goto L2a
        L28:
            java.lang.String r1 = "<Not calculated>"
        L2a:
            r0.append(r1)
            java.lang.String r1 = ")@"
            r0.append(r1)
            int r1 = r3.hashCode()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
