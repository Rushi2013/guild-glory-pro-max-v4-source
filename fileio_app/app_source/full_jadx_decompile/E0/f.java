package E0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f implements E0.e {

    /* renamed from: a  reason: collision with root package name */
    public final E0.a f980a;

    /* renamed from: b  reason: collision with root package name */
    public final E0.q f981b;

    /* renamed from: c  reason: collision with root package name */
    public final y.s f982c;

    /* renamed from: d  reason: collision with root package name */
    public final E0.i f983d;

    /* renamed from: e  reason: collision with root package name */
    public final A.Z f984e;

    public f(E0.a r6, E0.b r7) {
            r5 = this;
            y.s r0 = E0.g.f985a
            E0.i r1 = new E0.i
            y.s r2 = E0.g.f985a
            v1.j r2 = v1.j.f7354d
            r1.<init>()
            N1.d r3 = H0.i.f1743a
            E0.h r4 = E0.i.f986a
            r4.getClass()
            v1.i r3 = Y.d.g0(r4, r3)
            v1.i r2 = r3.o(r2)
            M1.l0 r3 = new M1.l0
            r4 = 0
            r3.<init>(r4)
            v1.i r2 = r2.o(r3)
            M1.AbstractC0157x.a(r2)
            A.Z r2 = new A.Z
            r3 = 3
            r2.<init>(r3)
            r5.<init>()
            r5.f980a = r6
            r5.f981b = r7
            r5.f982c = r0
            r5.f983d = r1
            r5.f984e = r2
            A.h0 r6 = new A.h0
            r7 = 1
            r6.<init>(r7, r5)
            return
    }

    public final E0.t a(E0.s r7) {
            r6 = this;
            y.s r0 = r6.f982c
            java.lang.Object r1 = r0.f7949e
            E0.a r1 = (E0.a) r1
            monitor-enter(r1)
            java.lang.Object r2 = r0.f7950f     // Catch: java.lang.Throwable -> L43
            D0.b r2 = (D0.b) r2     // Catch: java.lang.Throwable -> L43
            java.lang.Object r2 = r2.a(r7)     // Catch: java.lang.Throwable -> L43
            E0.t r2 = (E0.t) r2     // Catch: java.lang.Throwable -> L43
            if (r2 == 0) goto L48
            boolean r3 = r2.f1010e     // Catch: java.lang.Throwable -> L43
            if (r3 == 0) goto L1a
            monitor-exit(r1)
            goto La8
        L1a:
            java.lang.Object r2 = r0.f7950f     // Catch: java.lang.Throwable -> L43
            D0.b r2 = (D0.b) r2     // Catch: java.lang.Throwable -> L43
            java.lang.Object r3 = r2.f913e     // Catch: java.lang.Throwable -> L43
            E0.a r3 = (E0.a) r3     // Catch: java.lang.Throwable -> L43
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L43
            java.lang.Object r4 = r2.f914f     // Catch: java.lang.Throwable -> L3d
            java.util.HashMap r4 = (java.util.HashMap) r4     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r4 = r4.remove(r7)     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r5 = r2.f915g     // Catch: java.lang.Throwable -> L3d
            java.util.LinkedHashSet r5 = (java.util.LinkedHashSet) r5     // Catch: java.lang.Throwable -> L3d
            r5.remove(r7)     // Catch: java.lang.Throwable -> L3d
            if (r4 == 0) goto L3f
            int r5 = r2.e()     // Catch: java.lang.Throwable -> L3d
            int r5 = r5 + (-1)
            r2.f910b = r5     // Catch: java.lang.Throwable -> L3d
            goto L3f
        L3d:
            r7 = move-exception
            goto L46
        L3f:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L43
            E0.t r4 = (E0.t) r4     // Catch: java.lang.Throwable -> L43
            goto L48
        L43:
            r7 = move-exception
            goto Lbc
        L46:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L43
            throw r7     // Catch: java.lang.Throwable -> L43
        L48:
            monitor-exit(r1)
            E0.i r1 = r6.f983d     // Catch: java.lang.Exception -> Lb3
            r1.getClass()     // Catch: java.lang.Exception -> Lb3
            A.Z r1 = r6.f984e     // Catch: java.lang.Exception -> Lb3
            r1.getClass()     // Catch: java.lang.Exception -> Lb3
            E0.r r2 = r7.f1004a     // Catch: java.lang.Exception -> Lb3
            if (r2 != 0) goto L59
            r3 = 1
            goto L5b
        L59:
            boolean r3 = r2 instanceof E0.c     // Catch: java.lang.Exception -> Lb3
        L5b:
            java.lang.Object r1 = r1.f81e     // Catch: java.lang.Exception -> Lb3
            E0.a r1 = (E0.a) r1     // Catch: java.lang.Exception -> Lb3
            int r4 = r7.f1006c     // Catch: java.lang.Exception -> Lb3
            E0.l r5 = r7.f1005b     // Catch: java.lang.Exception -> Lb3
            if (r3 == 0) goto L76
            int r1 = r1.f978d     // Catch: java.lang.Exception -> Lb3
            switch(r1) {
                case 2: goto L70;
                default: goto L6a;
            }     // Catch: java.lang.Exception -> Lb3
        L6a:
            r1 = 0
            android.graphics.Typeface r1 = E0.a.g(r1, r5, r4)     // Catch: java.lang.Exception -> Lb3
            goto L80
        L70:
            r1 = 0
            android.graphics.Typeface r1 = E0.a.f(r1, r5, r4)     // Catch: java.lang.Exception -> Lb3
            goto L80
        L76:
            boolean r3 = r2 instanceof E0.n     // Catch: java.lang.Exception -> Lb3
            if (r3 == 0) goto L86
            E0.n r2 = (E0.n) r2     // Catch: java.lang.Exception -> Lb3
            android.graphics.Typeface r1 = r1.h(r2, r5, r4)     // Catch: java.lang.Exception -> Lb3
        L80:
            E0.t r2 = new E0.t     // Catch: java.lang.Exception -> Lb3
            r2.<init>(r1)     // Catch: java.lang.Exception -> Lb3
            goto L88
        L86:
            r1 = 0
            r2 = r1
        L88:
            if (r2 == 0) goto Lab
            java.lang.Object r1 = r0.f7949e
            E0.a r1 = (E0.a) r1
            monitor-enter(r1)
            java.lang.Object r3 = r0.f7950f     // Catch: java.lang.Throwable -> La5
            D0.b r3 = (D0.b) r3     // Catch: java.lang.Throwable -> La5
            java.lang.Object r3 = r3.a(r7)     // Catch: java.lang.Throwable -> La5
            if (r3 != 0) goto La7
            boolean r3 = r2.f1010e     // Catch: java.lang.Throwable -> La5
            if (r3 == 0) goto La7
            java.lang.Object r0 = r0.f7950f     // Catch: java.lang.Throwable -> La5
            D0.b r0 = (D0.b) r0     // Catch: java.lang.Throwable -> La5
            r0.b(r7, r2)     // Catch: java.lang.Throwable -> La5
            goto La7
        La5:
            r7 = move-exception
            goto La9
        La7:
            monitor-exit(r1)
        La8:
            return r2
        La9:
            monitor-exit(r1)
            throw r7
        Lab:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> Lb3
            java.lang.String r0 = "Could not load font"
            r7.<init>(r0)     // Catch: java.lang.Exception -> Lb3
            throw r7     // Catch: java.lang.Exception -> Lb3
        Lb3:
            r7 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Could not load font"
            r0.<init>(r1, r7)
            throw r0
        Lbc:
            monitor-exit(r1)
            throw r7
    }

    public final E0.t b(E0.r r8, E0.l r9, int r10, int r11) {
            r7 = this;
            E0.s r6 = new E0.s
            E0.q r0 = r7.f981b
            r0.getClass()
            E0.l r2 = r0.a(r9)
            E0.a r9 = r7.f980a
            r9.getClass()
            r5 = 0
            r0 = r6
            r1 = r8
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            E0.t r8 = r7.a(r6)
            return r8
    }
}
