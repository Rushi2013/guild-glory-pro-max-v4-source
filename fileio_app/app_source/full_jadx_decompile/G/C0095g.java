package G;
/* renamed from: G.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0095g implements G.X {

    /* renamed from: d  reason: collision with root package name */
    public final A.K f1453d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Object f1454e;

    /* renamed from: f  reason: collision with root package name */
    public java.lang.Throwable f1455f;

    /* renamed from: g  reason: collision with root package name */
    public java.util.ArrayList f1456g;

    /* renamed from: h  reason: collision with root package name */
    public java.util.ArrayList f1457h;

    /* renamed from: i  reason: collision with root package name */
    public final G.C0091e f1458i;

    public C0095g(A.K r2) {
            r1 = this;
            r1.<init>()
            r1.f1453d = r2
            java.lang.Object r2 = new java.lang.Object
            r2.<init>()
            r1.f1454e = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f1456g = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f1457h = r2
            G.e r2 = new G.e
            r0 = 0
            r2.<init>(r0)
            r1.f1458i = r2
            return
    }

    @Override // v1.i
    public final v1.i d(v1.h r1) {
            r0 = this;
            v1.i r1 = Y.d.f0(r0, r1)
            return r1
    }

    @Override // v1.i
    public final java.lang.Object g(java.lang.Object r1, kotlin.jvm.functions.Function2 r2) {
            r0 = this;
            java.lang.Object r1 = r2.invoke(r1, r0)
            return r1
    }

    public final void h(long r8) {
            r7 = this;
            java.lang.Object r0 = r7.f1454e
            monitor-enter(r0)
            java.util.ArrayList r1 = r7.f1456g     // Catch: java.lang.Throwable -> L38
            java.util.ArrayList r2 = r7.f1457h     // Catch: java.lang.Throwable -> L38
            r7.f1456g = r2     // Catch: java.lang.Throwable -> L38
            r7.f1457h = r1     // Catch: java.lang.Throwable -> L38
            G.e r2 = r7.f1458i     // Catch: java.lang.Throwable -> L38
            r3 = 0
            r2.set(r3)     // Catch: java.lang.Throwable -> L38
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L38
        L15:
            if (r3 >= r2) goto L3a
            java.lang.Object r4 = r1.get(r3)     // Catch: java.lang.Throwable -> L38
            G.f r4 = (G.C0093f) r4     // Catch: java.lang.Throwable -> L38
            r4.getClass()     // Catch: java.lang.Throwable -> L38
            kotlin.jvm.functions.Function1 r5 = r4.f1450a     // Catch: java.lang.Throwable -> L2b
            java.lang.Long r6 = java.lang.Long.valueOf(r8)     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r5 = r5.invoke(r6)     // Catch: java.lang.Throwable -> L2b
            goto L30
        L2b:
            r5 = move-exception
            r1.i r5 = Y.d.O(r5)     // Catch: java.lang.Throwable -> L38
        L30:
            M1.f r4 = r4.f1451b     // Catch: java.lang.Throwable -> L38
            r4.r(r5)     // Catch: java.lang.Throwable -> L38
            int r3 = r3 + 1
            goto L15
        L38:
            r8 = move-exception
            goto L3f
        L3a:
            r1.clear()     // Catch: java.lang.Throwable -> L38
            monitor-exit(r0)
            return
        L3f:
            monitor-exit(r0)
            throw r8
    }

    @Override // v1.i
    public final v1.g j(v1.h r1) {
            r0 = this;
            v1.g r1 = Y.d.R(r0, r1)
            return r1
    }

    @Override // v1.i
    public final v1.i o(v1.i r1) {
            r0 = this;
            v1.i r1 = Y.d.g0(r0, r1)
            return r1
    }

    @Override // G.X
    public final java.lang.Object v(kotlin.jvm.functions.Function1 r8, x1.c r9) {
            r7 = this;
            M1.f r0 = new M1.f
            v1.d r9 = Y.h.w(r9)
            r1 = 1
            r0.<init>(r1, r9)
            r0.q()
            G.f r9 = new G.f
            r9.<init>(r0, r8)
            java.lang.Object r8 = r7.f1454e
            monitor-enter(r8)
            java.lang.Throwable r2 = r7.f1455f     // Catch: java.lang.Throwable -> L22
            if (r2 == 0) goto L24
            r1.i r9 = Y.d.O(r2)     // Catch: java.lang.Throwable -> L22
            r0.r(r9)     // Catch: java.lang.Throwable -> L22
            monitor-exit(r8)
            goto L80
        L22:
            r9 = move-exception
            goto L85
        L24:
            java.util.ArrayList r2 = r7.f1456g     // Catch: java.lang.Throwable -> L22
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L22
            java.util.ArrayList r3 = r7.f1456g     // Catch: java.lang.Throwable -> L22
            r3.add(r9)     // Catch: java.lang.Throwable -> L22
            if (r2 == 0) goto L36
            G.e r3 = r7.f1458i     // Catch: java.lang.Throwable -> L22
            r3.set(r1)     // Catch: java.lang.Throwable -> L22
        L36:
            monitor-exit(r8)
            A.y r8 = new A.y
            r1 = 4
            r8.<init>(r7, r1, r9)
            r0.t(r8)
            if (r2 == 0) goto L80
            A.K r8 = r7.f1453d
            r8.invoke()     // Catch: java.lang.Throwable -> L48
            goto L80
        L48:
            r8 = move-exception
            java.lang.Object r9 = r7.f1454e
            monitor-enter(r9)
            java.lang.Throwable r1 = r7.f1455f     // Catch: java.lang.Throwable -> L70
            if (r1 == 0) goto L52
            monitor-exit(r9)
            goto L80
        L52:
            r7.f1455f = r8     // Catch: java.lang.Throwable -> L70
            java.util.ArrayList r1 = r7.f1456g     // Catch: java.lang.Throwable -> L70
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L70
            r3 = 0
            r4 = r3
        L5c:
            if (r4 >= r2) goto L72
            java.lang.Object r5 = r1.get(r4)     // Catch: java.lang.Throwable -> L70
            G.f r5 = (G.C0093f) r5     // Catch: java.lang.Throwable -> L70
            M1.f r5 = r5.f1451b     // Catch: java.lang.Throwable -> L70
            r1.i r6 = Y.d.O(r8)     // Catch: java.lang.Throwable -> L70
            r5.r(r6)     // Catch: java.lang.Throwable -> L70
            int r4 = r4 + 1
            goto L5c
        L70:
            r8 = move-exception
            goto L7e
        L72:
            java.util.ArrayList r8 = r7.f1456g     // Catch: java.lang.Throwable -> L70
            r8.clear()     // Catch: java.lang.Throwable -> L70
            G.e r8 = r7.f1458i     // Catch: java.lang.Throwable -> L70
            r8.set(r3)     // Catch: java.lang.Throwable -> L70
            monitor-exit(r9)
            goto L80
        L7e:
            monitor-exit(r9)
            throw r8
        L80:
            java.lang.Object r8 = r0.p()
            return r8
        L85:
            monitor-exit(r8)
            throw r9
    }
}
