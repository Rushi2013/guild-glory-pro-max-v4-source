package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class E extends Q.z {

    /* renamed from: h  reason: collision with root package name */
    public static final java.lang.Object f1310h = null;

    /* renamed from: c  reason: collision with root package name */
    public int f1311c;

    /* renamed from: d  reason: collision with root package name */
    public int f1312d;

    /* renamed from: e  reason: collision with root package name */
    public j.w f1313e;

    /* renamed from: f  reason: collision with root package name */
    public java.lang.Object f1314f;

    /* renamed from: g  reason: collision with root package name */
    public int f1315g;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            G.E.f1310h = r0
            return
    }

    public E() {
            r2 = this;
            r2.<init>()
            j.w r0 = j.D.f4241a
            java.lang.String r1 = "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>"
            D1.i.c(r0, r1)
            r2.f1313e = r0
            java.lang.Object r0 = G.E.f1310h
            r2.f1314f = r0
            return
    }

    @Override // Q.z
    public final void a(Q.z r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>"
            D1.i.c(r2, r0)
            G.E r2 = (G.E) r2
            j.w r0 = r2.f1313e
            r1.f1313e = r0
            java.lang.Object r0 = r2.f1314f
            r1.f1314f = r0
            int r2 = r2.f1315g
            r1.f1315g = r2
            return
    }

    @Override // Q.z
    public final Q.z b() {
            r1 = this;
            G.E r0 = new G.E
            r0.<init>()
            return r0
    }

    public final boolean c(G.F r7, Q.i r8) {
            r6 = this;
            java.lang.Object r0 = Q.p.f2649b
            monitor-enter(r0)
            int r1 = r6.f1311c     // Catch: java.lang.Throwable -> L18
            int r2 = r8.d()     // Catch: java.lang.Throwable -> L18
            r3 = 1
            r4 = 0
            if (r1 != r2) goto L1a
            int r1 = r6.f1312d     // Catch: java.lang.Throwable -> L18
            int r2 = r8.h()     // Catch: java.lang.Throwable -> L18
            if (r1 == r2) goto L16
            goto L1a
        L16:
            r1 = r4
            goto L1b
        L18:
            r7 = move-exception
            goto L45
        L1a:
            r1 = r3
        L1b:
            monitor-exit(r0)
            java.lang.Object r2 = r6.f1314f
            java.lang.Object r5 = G.E.f1310h
            if (r2 == r5) goto L2d
            if (r1 == 0) goto L2e
            int r2 = r6.f1315g
            int r7 = r6.d(r7, r8)
            if (r2 != r7) goto L2d
            goto L2e
        L2d:
            r3 = r4
        L2e:
            if (r3 == 0) goto L44
            if (r1 == 0) goto L44
            monitor-enter(r0)
            int r7 = r8.d()     // Catch: java.lang.Throwable -> L41
            r6.f1311c = r7     // Catch: java.lang.Throwable -> L41
            int r7 = r8.h()     // Catch: java.lang.Throwable -> L41
            r6.f1312d = r7     // Catch: java.lang.Throwable -> L41
            monitor-exit(r0)
            goto L44
        L41:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        L44:
            return r3
        L45:
            monitor-exit(r0)
            throw r7
    }

    public final int d(G.F r21, Q.i r22) {
            r20 = this;
            r0 = r22
            java.lang.Object r1 = Q.p.f2649b
            monitor-enter(r1)
            r2 = r20
            j.w r3 = r2.f1313e     // Catch: java.lang.Throwable -> Le2
            monitor-exit(r1)
            int r1 = r3.f4327e
            r4 = 7
            if (r1 == 0) goto Le0
            I.d r1 = G.C0089d.A()
            int r5 = r1.f1755f
            r6 = 1
            if (r5 <= 0) goto L25
            java.lang.Object[] r8 = r1.f1753d
            r9 = 0
        L1b:
            r10 = r8[r9]
            G.o r10 = (G.C0111o) r10
            r10.b()
            int r9 = r9 + r6
            if (r9 < r5) goto L1b
        L25:
            java.lang.Object[] r5 = r3.f4324b     // Catch: java.lang.Throwable -> L7e
            int[] r8 = r3.f4325c     // Catch: java.lang.Throwable -> L7e
            long[] r3 = r3.f4323a     // Catch: java.lang.Throwable -> L7e
            int r9 = r3.length     // Catch: java.lang.Throwable -> L7e
            int r9 = r9 + (-2)
            if (r9 < 0) goto Lb7
            r11 = r4
            r10 = 0
        L32:
            r12 = r3[r10]     // Catch: java.lang.Throwable -> L7e
            long r14 = ~r12     // Catch: java.lang.Throwable -> L7e
            long r14 = r14 << r4
            long r14 = r14 & r12
            r16 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r14 = r14 & r16
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 == 0) goto Lac
            int r14 = r10 - r9
            int r14 = ~r14     // Catch: java.lang.Throwable -> L7e
            int r14 = r14 >>> 31
            r15 = 8
            int r14 = 8 - r14
            r4 = 0
        L4c:
            if (r4 >= r14) goto La5
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r12 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L9b
            int r16 = r10 << 3
            int r16 = r16 + r4
            r17 = r5[r16]     // Catch: java.lang.Throwable -> L7e
            r15 = r8[r16]     // Catch: java.lang.Throwable -> L7e
            r7 = r17
            Q.x r7 = (Q.x) r7     // Catch: java.lang.Throwable -> L7e
            if (r15 == r6) goto L68
            r2 = 0
            goto L96
        L68:
            boolean r15 = r7 instanceof G.F     // Catch: java.lang.Throwable -> L7e
            if (r15 == 0) goto L81
            G.F r7 = (G.F) r7     // Catch: java.lang.Throwable -> L7e
            G.E r15 = r7.f1332g     // Catch: java.lang.Throwable -> L7e
            Q.z r15 = Q.p.j(r15, r0)     // Catch: java.lang.Throwable -> L7e
            G.E r15 = (G.E) r15     // Catch: java.lang.Throwable -> L7e
            kotlin.jvm.functions.Function0 r6 = r7.f1330e     // Catch: java.lang.Throwable -> L7e
            r2 = 0
            G.E r6 = r7.g(r15, r0, r2, r6)     // Catch: java.lang.Throwable -> L99
            goto L8a
        L7e:
            r0 = move-exception
            r2 = 0
            goto Lcc
        L81:
            r2 = 0
            Q.z r6 = r7.b()     // Catch: java.lang.Throwable -> L99
            Q.z r6 = Q.p.j(r6, r0)     // Catch: java.lang.Throwable -> L99
        L8a:
            int r11 = r11 * 31
            int r7 = java.lang.System.identityHashCode(r6)     // Catch: java.lang.Throwable -> L99
            int r11 = r11 + r7
            int r11 = r11 * 31
            int r6 = r6.f2691a     // Catch: java.lang.Throwable -> L99
            int r11 = r11 + r6
        L96:
            r6 = 8
            goto L9d
        L99:
            r0 = move-exception
            goto Lcc
        L9b:
            r2 = 0
            r6 = r15
        L9d:
            long r12 = r12 >> r6
            int r4 = r4 + 1
            r2 = r20
            r15 = r6
            r6 = 1
            goto L4c
        La5:
            r6 = r15
            r2 = 0
            if (r14 != r6) goto Laa
            goto Lad
        Laa:
            r4 = r11
            goto Lb9
        Lac:
            r2 = 0
        Lad:
            if (r10 == r9) goto Laa
            int r10 = r10 + 1
            r2 = r20
            r4 = 7
            r6 = 1
            goto L32
        Lb7:
            r2 = 0
            r4 = 7
        Lb9:
            int r0 = r1.f1755f
            if (r0 <= 0) goto Le1
            java.lang.Object[] r1 = r1.f1753d
            r7 = r2
        Lc0:
            r2 = r1[r7]
            G.o r2 = (G.C0111o) r2
            r2.a()
            r2 = 1
            int r7 = r7 + r2
            if (r7 < r0) goto Lc0
            goto Le1
        Lcc:
            int r3 = r1.f1755f
            if (r3 <= 0) goto Ldf
            java.lang.Object[] r1 = r1.f1753d
            r7 = r2
        Ld3:
            r2 = r1[r7]
            G.o r2 = (G.C0111o) r2
            r2.a()
            r2 = 1
            int r7 = r7 + r2
            if (r7 >= r3) goto Ldf
            goto Ld3
        Ldf:
            throw r0
        Le0:
            r4 = 7
        Le1:
            return r4
        Le2:
            r0 = move-exception
            r2 = r0
            monitor-exit(r1)
            throw r2
    }
}
