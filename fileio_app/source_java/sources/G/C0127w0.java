package G;
/* renamed from: G.w0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0127w0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public Q.h f1598h;

    /* renamed from: i  reason: collision with root package name */
    public int f1599i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f1600j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ G.z0 f1601k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ G.y0 f1602l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ G.X f1603m;

    public C0127w0(G.z0 r1, G.y0 r2, G.X r3, v1.d r4) {
            r0 = this;
            r0.f1601k = r1
            r0.f1602l = r2
            r0.f1603m = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r5, v1.d r6) {
            r4 = this;
            G.w0 r0 = new G.w0
            G.y0 r1 = r4.f1602l
            G.X r2 = r4.f1603m
            G.z0 r3 = r4.f1601k
            r0.<init>(r3, r1, r2, r6)
            r0.f1600j = r5
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r14) {
            r13 = this;
            r0 = 1
            w1.a r1 = w1.a.f7763d
            int r2 = r13.f1599i
            r3 = 0
            if (r2 == 0) goto L20
            if (r2 != r0) goto L18
            Q.h r0 = r13.f1598h
            java.lang.Object r1 = r13.f1600j
            M1.U r1 = (M1.U) r1
            Y.d.o0(r14)     // Catch: java.lang.Throwable -> L15
            goto L114
        L15:
            r14 = move-exception
            goto L13a
        L18:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L20:
            Y.d.o0(r14)
            java.lang.Object r14 = r13.f1600j
            M1.w r14 = (M1.InterfaceC0156w) r14
            v1.i r14 = r14.n()
            M1.U r14 = M1.AbstractC0157x.i(r14)
            G.z0 r2 = r13.f1601k
            java.lang.Object r4 = r2.f1631b
            monitor-enter(r4)
            java.lang.Throwable r5 = r2.f1633d     // Catch: java.lang.Throwable -> L15e
            if (r5 != 0) goto L170
            P1.G r5 = r2.f1647r     // Catch: java.lang.Throwable -> L15e
            java.lang.Object r5 = r5.getValue()     // Catch: java.lang.Throwable -> L15e
            G.t0 r5 = (G.EnumC0121t0) r5     // Catch: java.lang.Throwable -> L15e
            G.t0 r6 = G.EnumC0121t0.f1566e     // Catch: java.lang.Throwable -> L15e
            int r5 = r5.compareTo(r6)     // Catch: java.lang.Throwable -> L15e
            if (r5 <= 0) goto L168
            M1.U r5 = r2.f1632c     // Catch: java.lang.Throwable -> L15e
            if (r5 != 0) goto L160
            r2.f1632c = r14     // Catch: java.lang.Throwable -> L15e
            r2.t()     // Catch: java.lang.Throwable -> L15e
            monitor-exit(r4)
            D.z r2 = new D.z
            G.z0 r4 = r13.f1601k
            r5 = 2
            r2.<init>(r5, r4)
            F0.n r4 = Q.p.f2648a
            Q.o r4 = Q.o.f2646g
            Q.p.f(r4)
            java.lang.Object r4 = Q.p.f2649b
            monitor-enter(r4)
            java.lang.Object r5 = Q.p.f2654g     // Catch: java.lang.Throwable -> L15b
            java.util.List r5 = (java.util.List) r5     // Catch: java.lang.Throwable -> L15b
            java.util.ArrayList r5 = s1.l.Z(r5, r2)     // Catch: java.lang.Throwable -> L15b
            Q.p.f2654g = r5     // Catch: java.lang.Throwable -> L15b
            monitor-exit(r4)
            Q.h r4 = new Q.h
            r4.<init>(r2)
            P1.G r2 = G.z0.f1628v
            G.z0 r2 = r13.f1601k
            G.W r2 = r2.f1650u
        L7a:
            P1.G r5 = G.z0.f1628v
            java.lang.Object r6 = r5.getValue()
            J.b r6 = (J.b) r6
            r7 = r6
            M.b r7 = (M.b) r7
            L.c r8 = r7.f1947f
            boolean r9 = r8.containsKey(r2)
            if (r9 == 0) goto L8e
            goto Lcd
        L8e:
            boolean r9 = r7.isEmpty()
            N.b r10 = N.b.f2050a
            if (r9 == 0) goto La6
            M.a r7 = new M.a
            r7.<init>(r10, r10)
            L.c r7 = r8.a(r2, r7)
            M.b r8 = new M.b
            r8.<init>(r2, r2, r7)
            r7 = r8
            goto Lcd
        La6:
            java.lang.Object r9 = r7.f1946e
            java.lang.Object r11 = r8.get(r9)
            D1.i.b(r11)
            M.a r11 = (M.a) r11
            M.a r12 = new M.a
            java.lang.Object r11 = r11.f1942a
            r12.<init>(r11, r2)
            L.c r8 = r8.a(r9, r12)
            M.a r11 = new M.a
            r11.<init>(r9, r10)
            L.c r8 = r8.a(r2, r11)
            M.b r9 = new M.b
            java.lang.Object r7 = r7.f1945d
            r9.<init>(r7, r2, r8)
            r7 = r9
        Lcd:
            if (r6 == r7) goto Lda
            R1.u r8 = Q1.c.f2721b
            if (r6 != 0) goto Ld4
            r6 = r8
        Ld4:
            boolean r5 = r5.g(r6, r7)
            if (r5 == 0) goto L7a
        Lda:
            G.z0 r2 = r13.f1601k     // Catch: java.lang.Throwable -> Lfa
            java.lang.Object r5 = r2.f1631b     // Catch: java.lang.Throwable -> Lfa
            monitor-enter(r5)     // Catch: java.lang.Throwable -> Lfa
            java.util.List r2 = r2.w()     // Catch: java.lang.Throwable -> L137
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lfa
            int r5 = r2.size()     // Catch: java.lang.Throwable -> Lfa
            r6 = 0
        Le9:
            if (r6 >= r5) goto Lfc
            java.lang.Object r7 = r2.get(r6)     // Catch: java.lang.Throwable -> Lfa
            G.u r7 = (G.C0122u) r7     // Catch: java.lang.Throwable -> Lfa
            r7.q()     // Catch: java.lang.Throwable -> Lfa
            int r6 = r6 + r0
            goto Le9
        Lf6:
            r1 = r14
            r14 = r0
            r0 = r4
            goto L13a
        Lfa:
            r0 = move-exception
            goto Lf6
        Lfc:
            G.v0 r2 = new G.v0     // Catch: java.lang.Throwable -> Lfa
            G.y0 r5 = r13.f1602l     // Catch: java.lang.Throwable -> Lfa
            G.X r6 = r13.f1603m     // Catch: java.lang.Throwable -> Lfa
            r2.<init>(r5, r6, r3)     // Catch: java.lang.Throwable -> Lfa
            r13.f1600j = r14     // Catch: java.lang.Throwable -> Lfa
            r13.f1598h = r4     // Catch: java.lang.Throwable -> Lfa
            r13.f1599i = r0     // Catch: java.lang.Throwable -> Lfa
            java.lang.Object r0 = M1.AbstractC0157x.d(r2, r13)     // Catch: java.lang.Throwable -> Lfa
            if (r0 != r1) goto L112
            return r1
        L112:
            r1 = r14
            r0 = r4
        L114:
            r0.a()
            G.z0 r14 = r13.f1601k
            java.lang.Object r0 = r14.f1631b
            monitor-enter(r0)
            M1.U r2 = r14.f1632c     // Catch: java.lang.Throwable -> L123
            if (r2 != r1) goto L125
            r14.f1632c = r3     // Catch: java.lang.Throwable -> L123
            goto L125
        L123:
            r14 = move-exception
            goto L135
        L125:
            r14.t()     // Catch: java.lang.Throwable -> L123
            monitor-exit(r0)
            P1.G r14 = G.z0.f1628v
            G.z0 r14 = r13.f1601k
            G.W r14 = r14.f1650u
            G.W.b(r14)
            r1.m r14 = r1.C0871m.f7018a
            return r14
        L135:
            monitor-exit(r0)
            throw r14
        L137:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lfa
            throw r0     // Catch: java.lang.Throwable -> Lfa
        L13a:
            r0.a()
            G.z0 r0 = r13.f1601k
            java.lang.Object r2 = r0.f1631b
            monitor-enter(r2)
            M1.U r4 = r0.f1632c     // Catch: java.lang.Throwable -> L149
            if (r4 != r1) goto L14b
            r0.f1632c = r3     // Catch: java.lang.Throwable -> L149
            goto L14b
        L149:
            r14 = move-exception
            goto L159
        L14b:
            r0.t()     // Catch: java.lang.Throwable -> L149
            monitor-exit(r2)
            P1.G r0 = G.z0.f1628v
            G.z0 r0 = r13.f1601k
            G.W r0 = r0.f1650u
            G.W.b(r0)
            throw r14
        L159:
            monitor-exit(r2)
            throw r14
        L15b:
            r14 = move-exception
            monitor-exit(r4)
            throw r14
        L15e:
            r14 = move-exception
            goto L171
        L160:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L15e
            java.lang.String r0 = "Recomposer already running"
            r14.<init>(r0)     // Catch: java.lang.Throwable -> L15e
            throw r14     // Catch: java.lang.Throwable -> L15e
        L168:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L15e
            java.lang.String r0 = "Recomposer shut down"
            r14.<init>(r0)     // Catch: java.lang.Throwable -> L15e
            throw r14     // Catch: java.lang.Throwable -> L15e
        L170:
            throw r5     // Catch: java.lang.Throwable -> L15e
        L171:
            monitor-exit(r4)
            throw r14
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            G.w0 r1 = (G.C0127w0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
