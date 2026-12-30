package t;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class J implements t.z {

    /* renamed from: d  reason: collision with root package name */
    public final int f7211d;

    /* renamed from: e  reason: collision with root package name */
    public final long f7212e;

    /* renamed from: f  reason: collision with root package name */
    public final t.K f7213f;

    /* renamed from: g  reason: collision with root package name */
    public o0.InterfaceC0543T f7214g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f7215h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f7216i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f7217j;

    /* renamed from: k  reason: collision with root package name */
    public Q.l f7218k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f7219l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ F0.n f7220m;

    public J(F0.n r1, int r2, long r3, t.K r5) {
            r0 = this;
            r0.<init>()
            r0.f7220m = r1
            r0.f7211d = r2
            r0.f7212e = r3
            r0.f7213f = r5
            return
    }

    @Override // t.z
    public final void a() {
            r1 = this;
            r0 = 1
            r1.f7219l = r0
            return
    }

    public final boolean b(t.C0899a r13) {
            r12 = this;
            boolean r0 = r12.c()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            F0.n r0 = r12.f7220m
            java.lang.Object r0 = r0.f1269b
            t.r r0 = (t.r) r0
            C.v r0 = r0.f7267b
            java.lang.Object r0 = r0.invoke()
            s.h r0 = (s.C0880h) r0
            int r2 = r12.f7211d
            r0.b(r2)
            o0.T r0 = r12.f7214g
            r2 = 1
            if (r0 == 0) goto L22
            r0 = r2
            goto L23
        L22:
            r0 = r1
        L23:
            r3 = 0
            t.K r5 = r12.f7213f
            if (r0 != 0) goto L5e
            long r6 = r5.f7221a
            long r8 = r13.a()
            boolean r0 = r12.f7219l
            if (r0 == 0) goto L37
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 > 0) goto L3b
        L37:
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 >= 0) goto L5d
        L3b:
            long r6 = java.lang.System.nanoTime()
            java.lang.String r0 = "compose:lazy:prefetch:compose"
            android.os.Trace.beginSection(r0)
            r12.d()     // Catch: java.lang.Throwable -> L58
            android.os.Trace.endSection()
            long r8 = java.lang.System.nanoTime()
            long r8 = r8 - r6
            long r6 = r5.f7221a
            long r6 = t.K.a(r5, r8, r6)
            r5.f7221a = r6
            goto L5e
        L58:
            r13 = move-exception
            android.os.Trace.endSection()
            throw r13
        L5d:
            return r2
        L5e:
            boolean r0 = r12.f7219l
            if (r0 != 0) goto L156
            boolean r0 = r12.f7217j
            if (r0 != 0) goto Lc3
            long r6 = r13.a()
            int r0 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r0 <= 0) goto Lc2
            java.lang.String r0 = "compose:lazy:prefetch:resolve-nested"
            android.os.Trace.beginSection(r0)
            o0.T r0 = r12.f7214g     // Catch: java.lang.Throwable -> Lb4
            if (r0 == 0) goto Lb6
            D1.t r6 = new D1.t     // Catch: java.lang.Throwable -> Lb4
            r6.<init>()     // Catch: java.lang.Throwable -> Lb4
            k0.l r7 = new k0.l     // Catch: java.lang.Throwable -> Lb4
            r8 = 3
            r7.<init>(r6, r8)     // Catch: java.lang.Throwable -> Lb4
            r0.c(r7)     // Catch: java.lang.Throwable -> Lb4
            java.lang.Object r0 = r6.f943d     // Catch: java.lang.Throwable -> Lb4
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> Lb4
            if (r0 == 0) goto Lab
            Q.l r6 = new Q.l     // Catch: java.lang.Throwable -> Lb4
            r6.<init>()     // Catch: java.lang.Throwable -> Lb4
            r6.f2633e = r12     // Catch: java.lang.Throwable -> Lb4
            r6.f2631c = r0     // Catch: java.lang.Throwable -> Lb4
            int r7 = r0.size()     // Catch: java.lang.Throwable -> Lb4
            java.util.List[] r7 = new java.util.List[r7]     // Catch: java.lang.Throwable -> Lb4
            r6.f2632d = r7     // Catch: java.lang.Throwable -> Lb4
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> Lb4
            if (r0 != 0) goto La3
            goto Lac
        La3:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "NestedPrefetchController shouldn't be created with no states"
            r13.<init>(r0)     // Catch: java.lang.Throwable -> Lb4
            throw r13     // Catch: java.lang.Throwable -> Lb4
        Lab:
            r6 = 0
        Lac:
            r12.f7218k = r6     // Catch: java.lang.Throwable -> Lb4
            r12.f7217j = r2     // Catch: java.lang.Throwable -> Lb4
            android.os.Trace.endSection()
            goto Lc3
        Lb4:
            r13 = move-exception
            goto Lbe
        Lb6:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "Should precompose before resolving nested prefetch states"
            r13.<init>(r0)     // Catch: java.lang.Throwable -> Lb4
            throw r13     // Catch: java.lang.Throwable -> Lb4
        Lbe:
            android.os.Trace.endSection()
            throw r13
        Lc2:
            return r2
        Lc3:
            Q.l r0 = r12.f7218k
            if (r0 == 0) goto L156
            java.lang.Object r6 = r0.f2632d
            java.util.List[] r6 = (java.util.List[]) r6
            int r7 = r0.f2629a
            java.lang.Object r8 = r0.f2631c
            java.util.List r8 = (java.util.List) r8
            int r9 = r8.size()
            if (r7 < r9) goto Ld9
            goto L156
        Ld9:
            java.lang.Object r7 = r0.f2633e
            t.J r7 = (t.J) r7
            boolean r7 = r7.f7216i
            if (r7 != 0) goto L14e
            java.lang.String r7 = "compose:lazy:prefetch:nested"
            android.os.Trace.beginSection(r7)
        Le6:
            int r7 = r0.f2629a     // Catch: java.lang.Throwable -> L117
            int r9 = r8.size()     // Catch: java.lang.Throwable -> L117
            if (r7 >= r9) goto L146
            int r7 = r0.f2629a     // Catch: java.lang.Throwable -> L117
            r7 = r6[r7]     // Catch: java.lang.Throwable -> L117
            if (r7 != 0) goto L119
            long r9 = r13.a()     // Catch: java.lang.Throwable -> L117
            int r7 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r7 > 0) goto L100
        Lfc:
            android.os.Trace.endSection()
            goto L137
        L100:
            int r7 = r0.f2629a     // Catch: java.lang.Throwable -> L117
            java.lang.Object r9 = r8.get(r7)     // Catch: java.lang.Throwable -> L117
            t.A r9 = (t.C0893A) r9     // Catch: java.lang.Throwable -> L117
            D.f0 r10 = r9.f7185a     // Catch: java.lang.Throwable -> L117
            t.y r11 = new t.y     // Catch: java.lang.Throwable -> L117
            r11.<init>(r9)     // Catch: java.lang.Throwable -> L117
            r10.invoke(r11)     // Catch: java.lang.Throwable -> L117
            java.util.ArrayList r9 = r11.f7288a     // Catch: java.lang.Throwable -> L117
            r6[r7] = r9     // Catch: java.lang.Throwable -> L117
            goto L119
        L117:
            r13 = move-exception
            goto L14a
        L119:
            int r7 = r0.f2629a     // Catch: java.lang.Throwable -> L117
            r7 = r6[r7]     // Catch: java.lang.Throwable -> L117
            D1.i.b(r7)     // Catch: java.lang.Throwable -> L117
        L120:
            int r9 = r0.f2630b     // Catch: java.lang.Throwable -> L117
            int r10 = r7.size()     // Catch: java.lang.Throwable -> L117
            if (r9 >= r10) goto L13e
            int r9 = r0.f2630b     // Catch: java.lang.Throwable -> L117
            java.lang.Object r9 = r7.get(r9)     // Catch: java.lang.Throwable -> L117
            t.J r9 = (t.J) r9     // Catch: java.lang.Throwable -> L117
            boolean r9 = r9.b(r13)     // Catch: java.lang.Throwable -> L117
            if (r9 == 0) goto L138
            goto Lfc
        L137:
            return r2
        L138:
            int r9 = r0.f2630b     // Catch: java.lang.Throwable -> L117
            int r9 = r9 + r2
            r0.f2630b = r9     // Catch: java.lang.Throwable -> L117
            goto L120
        L13e:
            r0.f2630b = r1     // Catch: java.lang.Throwable -> L117
            int r7 = r0.f2629a     // Catch: java.lang.Throwable -> L117
            int r7 = r7 + r2
            r0.f2629a = r7     // Catch: java.lang.Throwable -> L117
            goto Le6
        L146:
            android.os.Trace.endSection()
            goto L156
        L14a:
            android.os.Trace.endSection()
            throw r13
        L14e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "Should not execute nested prefetch on canceled request"
            r13.<init>(r0)
            throw r13
        L156:
            boolean r0 = r12.f7215h
            if (r0 != 0) goto L1bc
            long r6 = r12.f7212e
            r8 = 3
            long r8 = r8 & r6
            int r0 = (int) r8
            r8 = r0 & 1
            int r8 = r8 << r2
            r0 = r0 & 2
            int r0 = r0 >> r2
            int r0 = r0 * 3
            int r0 = r0 + r8
            r8 = 33
            long r8 = r6 >> r8
            int r8 = (int) r8
            int r9 = r0 + 13
            int r9 = r2 << r9
            int r9 = r9 - r2
            r8 = r8 & r9
            int r8 = r8 - r2
            if (r8 != 0) goto L178
            goto L1bc
        L178:
            int r8 = r0 + 46
            long r8 = r6 >> r8
            int r8 = (int) r8
            int r0 = 18 - r0
            int r0 = r2 << r0
            int r0 = r0 - r2
            r0 = r0 & r8
            int r0 = r0 - r2
            if (r0 != 0) goto L187
            goto L1bc
        L187:
            long r8 = r5.f7222b
            long r10 = r13.a()
            boolean r13 = r12.f7219l
            if (r13 == 0) goto L195
            int r13 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r13 > 0) goto L199
        L195:
            int r13 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r13 >= 0) goto L1bb
        L199:
            long r2 = java.lang.System.nanoTime()
            java.lang.String r13 = "compose:lazy:prefetch:measure"
            android.os.Trace.beginSection(r13)
            r12.e(r6)     // Catch: java.lang.Throwable -> L1b6
            android.os.Trace.endSection()
            long r6 = java.lang.System.nanoTime()
            long r6 = r6 - r2
            long r2 = r5.f7222b
            long r2 = t.K.a(r5, r6, r2)
            r5.f7222b = r2
            goto L1bc
        L1b6:
            r13 = move-exception
            android.os.Trace.endSection()
            throw r13
        L1bb:
            return r2
        L1bc:
            return r1
    }

    public final boolean c() {
            r2 = this;
            boolean r0 = r2.f7216i
            if (r0 != 0) goto L1e
            F0.n r0 = r2.f7220m
            java.lang.Object r0 = r0.f1269b
            t.r r0 = (t.r) r0
            C.v r0 = r0.f7267b
            java.lang.Object r0 = r0.invoke()
            s.h r0 = (s.C0880h) r0
            int r0 = r0.c()
            int r1 = r2.f7211d
            if (r1 < 0) goto L1e
            if (r1 >= r0) goto L1e
            r0 = 1
            goto L1f
        L1e:
            r0 = 0
        L1f:
            return r0
    }

    @Override // t.z
    public final void cancel() {
            r1 = this;
            boolean r0 = r1.f7216i
            if (r0 != 0) goto L11
            r0 = 1
            r1.f7216i = r0
            o0.T r0 = r1.f7214g
            if (r0 == 0) goto Le
            r0.a()
        Le:
            r0 = 0
            r1.f7214g = r0
        L11:
            return
    }

    public final void d() {
            r5 = this;
            boolean r0 = r5.c()
            if (r0 == 0) goto L41
            o0.T r0 = r5.f7214g
            if (r0 != 0) goto L39
            F0.n r0 = r5.f7220m
            java.lang.Object r1 = r0.f1269b
            t.r r1 = (t.r) r1
            C.v r1 = r1.f7267b
            java.lang.Object r1 = r1.invoke()
            s.h r1 = (s.C0880h) r1
            int r2 = r5.f7211d
            java.lang.Object r3 = r1.d(r2)
            r1.b(r2)
            java.lang.Object r1 = r0.f1269b
            t.r r1 = (t.r) r1
            r4 = 0
            kotlin.jvm.functions.Function2 r1 = r1.a(r3, r2, r4)
            java.lang.Object r0 = r0.f1268a
            o0.V r0 = (o0.C0545V) r0
            o0.A r0 = r0.a()
            o0.T r0 = r0.g(r3, r1)
            r5.f7214g = r0
            return
        L39:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Request was already composed!"
            r0.<init>(r1)
            throw r0
        L41:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Callers should check whether the request is still valid before calling performComposition()"
            r0.<init>(r1)
            throw r0
    }

    public final void e(long r4) {
            r3 = this;
            boolean r0 = r3.f7216i
            if (r0 != 0) goto L2d
            boolean r0 = r3.f7215h
            if (r0 != 0) goto L25
            r0 = 1
            r3.f7215h = r0
            o0.T r0 = r3.f7214g
            if (r0 == 0) goto L1d
            int r1 = r0.d()
            r2 = 0
        L14:
            if (r2 >= r1) goto L1c
            r0.b(r4, r2)
            int r2 = r2 + 1
            goto L14
        L1c:
            return
        L1d:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "performComposition() must be called before performMeasure()"
            r4.<init>(r5)
            throw r4
        L25:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Request was already measured!"
            r4.<init>(r5)
            throw r4
        L2d:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Callers should check whether the request is still valid before calling performMeasure()"
            r4.<init>(r5)
            throw r4
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "HandleAndRequestImpl { index = "
            r0.<init>(r1)
            int r1 = r3.f7211d
            r0.append(r1)
            java.lang.String r1 = ", constraints = "
            r0.append(r1)
            long r1 = r3.f7212e
            java.lang.String r1 = L0.a.k(r1)
            r0.append(r1)
            java.lang.String r1 = ", isComposed = "
            r0.append(r1)
            o0.T r1 = r3.f7214g
            if (r1 == 0) goto L25
            r1 = 1
            goto L26
        L25:
            r1 = 0
        L26:
            r0.append(r1)
            java.lang.String r1 = ", isMeasured = "
            r0.append(r1)
            boolean r1 = r3.f7215h
            r0.append(r1)
            java.lang.String r1 = ", isCanceled = "
            r0.append(r1)
            boolean r1 = r3.f7216i
            r0.append(r1)
            java.lang.String r1 = " }"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
