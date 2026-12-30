package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e extends Q.C0177d {

    /* renamed from: o  reason: collision with root package name */
    public final Q.C0177d f2617o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f2618p;

    public e(int r1, Q.n r2, kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function1 r4, Q.C0177d r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            r0.f2617o = r5
            r5.k()
            return
    }

    @Override // Q.C0177d, Q.i
    public final void c() {
            r1 = this;
            boolean r0 = r1.f2626c
            if (r0 != 0) goto L13
            super.c()
            boolean r0 = r1.f2618p
            if (r0 != 0) goto L13
            r0 = 1
            r1.f2618p = r0
            Q.d r0 = r1.f2617o
            r0.l()
        L13:
            return
    }

    @Override // Q.C0177d
    public final Q.t v() {
            r7 = this;
            Q.d r0 = r7.f2617o
            boolean r1 = r0.f2616m
            if (r1 != 0) goto Led
            boolean r1 = r0.f2626c
            if (r1 == 0) goto Lc
            goto Led
        Lc:
            j.C r1 = r7.f2611h
            int r2 = r7.f2625b
            r3 = 0
            if (r1 == 0) goto L1c
            Q.n r4 = r0.e()
            java.util.HashMap r0 = Q.p.c(r0, r7, r4)
            goto L1d
        L1c:
            r0 = r3
        L1d:
            java.lang.Object r4 = Q.p.f2649b
            monitor-enter(r4)
            Q.p.d(r7)     // Catch: java.lang.Throwable -> L58
            if (r1 == 0) goto L5b
            int r5 = r1.f4239d     // Catch: java.lang.Throwable -> L58
            if (r5 != 0) goto L2a
            goto L5b
        L2a:
            Q.d r5 = r7.f2617o     // Catch: java.lang.Throwable -> L58
            int r5 = r5.d()     // Catch: java.lang.Throwable -> L58
            Q.d r6 = r7.f2617o     // Catch: java.lang.Throwable -> L58
            Q.n r6 = r6.e()     // Catch: java.lang.Throwable -> L58
            Q.t r0 = r7.y(r5, r0, r6)     // Catch: java.lang.Throwable -> L58
            Q.k r5 = Q.k.f2628b     // Catch: java.lang.Throwable -> L58
            boolean r5 = r0.equals(r5)     // Catch: java.lang.Throwable -> L58
            if (r5 != 0) goto L44
            monitor-exit(r4)
            return r0
        L44:
            Q.d r0 = r7.f2617o     // Catch: java.lang.Throwable -> L58
            j.C r0 = r0.w()     // Catch: java.lang.Throwable -> L58
            if (r0 == 0) goto L50
            r0.i(r1)     // Catch: java.lang.Throwable -> L58
            goto L5e
        L50:
            Q.d r0 = r7.f2617o     // Catch: java.lang.Throwable -> L58
            r0.A(r1)     // Catch: java.lang.Throwable -> L58
            r7.f2611h = r3     // Catch: java.lang.Throwable -> L58
            goto L5e
        L58:
            r0 = move-exception
            goto Leb
        L5b:
            r7.a()     // Catch: java.lang.Throwable -> L58
        L5e:
            Q.d r0 = r7.f2617o     // Catch: java.lang.Throwable -> L58
            int r0 = r0.d()     // Catch: java.lang.Throwable -> L58
            if (r0 >= r2) goto L6b
            Q.d r0 = r7.f2617o     // Catch: java.lang.Throwable -> L58
            r0.u()     // Catch: java.lang.Throwable -> L58
        L6b:
            Q.d r0 = r7.f2617o     // Catch: java.lang.Throwable -> L58
            Q.n r1 = r0.e()     // Catch: java.lang.Throwable -> L58
            Q.n r1 = r1.b(r2)     // Catch: java.lang.Throwable -> L58
            Q.n r3 = r7.f2613j     // Catch: java.lang.Throwable -> L58
            Q.n r1 = r1.a(r3)     // Catch: java.lang.Throwable -> L58
            r0.r(r1)     // Catch: java.lang.Throwable -> L58
            Q.d r0 = r7.f2617o     // Catch: java.lang.Throwable -> L58
            r0.z(r2)     // Catch: java.lang.Throwable -> L58
            Q.d r0 = r7.f2617o     // Catch: java.lang.Throwable -> L58
            int r1 = r7.f2627d     // Catch: java.lang.Throwable -> L58
            r2 = -1
            r7.f2627d = r2     // Catch: java.lang.Throwable -> L58
            if (r1 < 0) goto L9f
            int[] r2 = r0.f2614k     // Catch: java.lang.Throwable -> L58
            java.lang.String r3 = "<this>"
            D1.i.e(r2, r3)     // Catch: java.lang.Throwable -> L58
            int r3 = r2.length     // Catch: java.lang.Throwable -> L58
            int r5 = r3 + 1
            int[] r2 = java.util.Arrays.copyOf(r2, r5)     // Catch: java.lang.Throwable -> L58
            r2[r3] = r1     // Catch: java.lang.Throwable -> L58
            r0.f2614k = r2     // Catch: java.lang.Throwable -> L58
            goto La2
        L9f:
            r0.getClass()     // Catch: java.lang.Throwable -> L58
        La2:
            Q.d r0 = r7.f2617o     // Catch: java.lang.Throwable -> L58
            Q.n r1 = r7.f2613j     // Catch: java.lang.Throwable -> L58
            r0.getClass()     // Catch: java.lang.Throwable -> L58
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L58
            Q.n r2 = r0.f2613j     // Catch: java.lang.Throwable -> Le8
            Q.n r1 = r2.d(r1)     // Catch: java.lang.Throwable -> Le8
            r0.f2613j = r1     // Catch: java.lang.Throwable -> Le8
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L58
            Q.d r0 = r7.f2617o     // Catch: java.lang.Throwable -> L58
            int[] r1 = r7.f2614k     // Catch: java.lang.Throwable -> L58
            r0.getClass()     // Catch: java.lang.Throwable -> L58
            int r2 = r1.length     // Catch: java.lang.Throwable -> L58
            if (r2 != 0) goto Lbe
            goto Ld6
        Lbe:
            int[] r2 = r0.f2614k     // Catch: java.lang.Throwable -> L58
            int r3 = r2.length     // Catch: java.lang.Throwable -> L58
            if (r3 != 0) goto Lc4
            goto Ld4
        Lc4:
            int r3 = r2.length     // Catch: java.lang.Throwable -> L58
            int r5 = r1.length     // Catch: java.lang.Throwable -> L58
            int r6 = r3 + r5
            int[] r2 = java.util.Arrays.copyOf(r2, r6)     // Catch: java.lang.Throwable -> L58
            r6 = 0
            java.lang.System.arraycopy(r1, r6, r2, r3, r5)     // Catch: java.lang.Throwable -> L58
            D1.i.b(r2)     // Catch: java.lang.Throwable -> L58
            r1 = r2
        Ld4:
            r0.f2614k = r1     // Catch: java.lang.Throwable -> L58
        Ld6:
            monitor-exit(r4)
            r0 = 1
            r7.f2616m = r0
            boolean r1 = r7.f2618p
            if (r1 != 0) goto Le5
            r7.f2618p = r0
            Q.d r0 = r7.f2617o
            r0.l()
        Le5:
            Q.k r0 = Q.k.f2628b
            return r0
        Le8:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L58
            throw r0     // Catch: java.lang.Throwable -> L58
        Leb:
            monitor-exit(r4)
            throw r0
        Led:
            Q.j r0 = new Q.j
            r0.<init>()
            return r0
    }
}
