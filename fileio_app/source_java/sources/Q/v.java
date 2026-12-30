package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    public final D1.j f2676a;

    /* renamed from: b  reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReference f2677b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2678c;

    /* renamed from: d  reason: collision with root package name */
    public final D.C0075z f2679d;

    /* renamed from: e  reason: collision with root package name */
    public final A.h0 f2680e;

    /* renamed from: f  reason: collision with root package name */
    public final I.d f2681f;

    /* renamed from: g  reason: collision with root package name */
    public Q.h f2682g;

    /* renamed from: h  reason: collision with root package name */
    public Q.u f2683h;

    /* renamed from: i  reason: collision with root package name */
    public long f2684i;

    public v(kotlin.jvm.functions.Function1 r3) {
            r2 = this;
            r2.<init>()
            D1.j r3 = (D1.j) r3
            r2.f2676a = r3
            java.util.concurrent.atomic.AtomicReference r3 = new java.util.concurrent.atomic.AtomicReference
            r0 = 0
            r3.<init>(r0)
            r2.f2677b = r3
            D.z r3 = new D.z
            r0 = 5
            r3.<init>(r0, r2)
            r2.f2679d = r3
            A.h0 r3 = new A.h0
            r0 = 9
            r3.<init>(r0, r2)
            r2.f2680e = r3
            I.d r3 = new I.d
            r0 = 16
            Q.u[] r0 = new Q.u[r0]
            r3.<init>(r0)
            r2.f2681f = r3
            r0 = -1
            r2.f2684i = r0
            return
    }

    public static final boolean a(Q.v r10) {
            I.d r0 = r10.f2681f
            monitor-enter(r0)
            boolean r1 = r10.f2678c     // Catch: java.lang.Throwable -> L87
            monitor-exit(r0)
            r0 = 0
            if (r1 == 0) goto La
            goto L52
        La:
            r1 = r0
        Lb:
            java.util.concurrent.atomic.AtomicReference r2 = r10.f2677b
            java.lang.Object r3 = r2.get()
            r4 = 0
            r5 = 1
            if (r3 != 0) goto L16
            goto L4f
        L16:
            boolean r6 = r3 instanceof java.util.Set
            if (r6 == 0) goto L20
            r6 = r3
            java.util.Set r6 = (java.util.Set) r6
            r7 = r6
        L1e:
            r6 = r4
            goto L48
        L20:
            boolean r6 = r3 instanceof java.util.List
            if (r6 == 0) goto L81
            r6 = r3
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r7 = r6.get(r0)
            java.util.Set r7 = (java.util.Set) r7
            int r8 = r6.size()
            r9 = 2
            if (r8 != r9) goto L39
            java.lang.Object r4 = r6.get(r5)
            goto L1e
        L39:
            int r8 = r6.size()
            if (r8 <= r9) goto L1e
            int r4 = r6.size()
            java.util.List r4 = r6.subList(r5, r4)
            goto L1e
        L48:
            boolean r4 = r2.compareAndSet(r3, r6)
            if (r4 == 0) goto L7a
            r4 = r7
        L4f:
            if (r4 != 0) goto L53
            r0 = r1
        L52:
            return r0
        L53:
            I.d r2 = r10.f2681f
            monitor-enter(r2)
            I.d r3 = r10.f2681f     // Catch: java.lang.Throwable -> L74
            int r6 = r3.f1755f     // Catch: java.lang.Throwable -> L74
            if (r6 <= 0) goto L76
            java.lang.Object[] r3 = r3.f1753d     // Catch: java.lang.Throwable -> L74
            r7 = r0
        L5f:
            r8 = r3[r7]     // Catch: java.lang.Throwable -> L74
            Q.u r8 = (Q.u) r8     // Catch: java.lang.Throwable -> L74
            boolean r8 = r8.b(r4)     // Catch: java.lang.Throwable -> L74
            if (r8 != 0) goto L6e
            if (r1 == 0) goto L6c
            goto L6e
        L6c:
            r1 = r0
            goto L6f
        L6e:
            r1 = r5
        L6f:
            int r7 = r7 + 1
            if (r7 < r6) goto L5f
            goto L76
        L74:
            r10 = move-exception
            goto L78
        L76:
            monitor-exit(r2)
            goto Lb
        L78:
            monitor-exit(r2)
            throw r10
        L7a:
            java.lang.Object r4 = r2.get()
            if (r4 == r3) goto L48
            goto Lb
        L81:
            java.lang.String r10 = "Unexpected notification"
            G.C0089d.v(r10)
            throw r4
        L87:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
    }

    public final void b() {
            r6 = this;
            I.d r0 = r6.f2681f
            monitor-enter(r0)
            I.d r1 = r6.f2681f     // Catch: java.lang.Throwable -> L31
            int r2 = r1.f1755f     // Catch: java.lang.Throwable -> L31
            if (r2 <= 0) goto L33
            java.lang.Object[] r1 = r1.f1753d     // Catch: java.lang.Throwable -> L31
            r3 = 0
        Lc:
            r4 = r1[r3]     // Catch: java.lang.Throwable -> L31
            Q.u r4 = (Q.u) r4     // Catch: java.lang.Throwable -> L31
            A.Z r5 = r4.f2668e     // Catch: java.lang.Throwable -> L31
            java.lang.Object r5 = r5.f81e     // Catch: java.lang.Throwable -> L31
            j.z r5 = (j.z) r5     // Catch: java.lang.Throwable -> L31
            r5.a()     // Catch: java.lang.Throwable -> L31
            j.z r5 = r4.f2669f     // Catch: java.lang.Throwable -> L31
            r5.a()     // Catch: java.lang.Throwable -> L31
            A.Z r5 = r4.f2674k     // Catch: java.lang.Throwable -> L31
            java.lang.Object r5 = r5.f81e     // Catch: java.lang.Throwable -> L31
            j.z r5 = (j.z) r5     // Catch: java.lang.Throwable -> L31
            r5.a()     // Catch: java.lang.Throwable -> L31
            java.util.HashMap r4 = r4.f2675l     // Catch: java.lang.Throwable -> L31
            r4.clear()     // Catch: java.lang.Throwable -> L31
            int r3 = r3 + 1
            if (r3 < r2) goto Lc
            goto L33
        L31:
            r1 = move-exception
            goto L35
        L33:
            monitor-exit(r0)
            return
        L35:
            monitor-exit(r0)
            throw r1
    }

    public final void c(java.lang.Object r9, kotlin.jvm.functions.Function1 r10, kotlin.jvm.functions.Function0 r11) {
            r8 = this;
            I.d r0 = r8.f2681f
            monitor-enter(r0)
            I.d r1 = r8.f2681f     // Catch: java.lang.Throwable -> L90
            int r2 = r1.f1755f     // Catch: java.lang.Throwable -> L90
            r3 = 0
            if (r2 <= 0) goto L1b
            java.lang.Object[] r4 = r1.f1753d     // Catch: java.lang.Throwable -> L90
            r5 = 0
        Ld:
            r6 = r4[r5]     // Catch: java.lang.Throwable -> L90
            r7 = r6
            Q.u r7 = (Q.u) r7     // Catch: java.lang.Throwable -> L90
            kotlin.jvm.functions.Function1 r7 = r7.f2664a     // Catch: java.lang.Throwable -> L90
            if (r7 != r10) goto L17
            goto L1c
        L17:
            int r5 = r5 + 1
            if (r5 < r2) goto Ld
        L1b:
            r6 = r3
        L1c:
            Q.u r6 = (Q.u) r6     // Catch: java.lang.Throwable -> L90
            if (r6 != 0) goto L31
            Q.u r6 = new Q.u     // Catch: java.lang.Throwable -> L90
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>"
            D1.i.c(r10, r2)     // Catch: java.lang.Throwable -> L90
            r2 = 1
            D1.w.d(r2, r10)     // Catch: java.lang.Throwable -> L90
            r6.<init>(r10)     // Catch: java.lang.Throwable -> L90
            r1.b(r6)     // Catch: java.lang.Throwable -> L90
        L31:
            monitor-exit(r0)
            Q.u r10 = r8.f2683h
            long r0 = r8.f2684i
            r4 = -1
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto L78
            long r4 = G.C0089d.y()
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 != 0) goto L45
            goto L78
        L45:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Detected multithreaded access to SnapshotStateObserver: previousThreadId="
            r9.<init>(r10)
            r9.append(r0)
            java.lang.String r10 = "), currentThread={id="
            r9.append(r10)
            long r10 = G.C0089d.y()
            r9.append(r10)
            java.lang.String r10 = ", name="
            r9.append(r10)
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            java.lang.String r10 = r10.getName()
            r9.append(r10)
            java.lang.String r10 = "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread."
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            G.C0089d.R(r9)
            throw r3
        L78:
            r8.f2683h = r6     // Catch: java.lang.Throwable -> L8a
            long r2 = G.C0089d.y()     // Catch: java.lang.Throwable -> L8a
            r8.f2684i = r2     // Catch: java.lang.Throwable -> L8a
            A.h0 r2 = r8.f2680e     // Catch: java.lang.Throwable -> L8a
            r6.a(r9, r2, r11)     // Catch: java.lang.Throwable -> L8a
            r8.f2683h = r10
            r8.f2684i = r0
            return
        L8a:
            r9 = move-exception
            r8.f2683h = r10
            r8.f2684i = r0
            throw r9
        L90:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
    }

    public final void d() {
            r3 = this;
            D.z r0 = r3.f2679d
            F0.n r1 = Q.p.f2648a
            Q.o r1 = Q.o.f2646g
            Q.p.f(r1)
            java.lang.Object r1 = Q.p.f2649b
            monitor-enter(r1)
            java.lang.Object r2 = Q.p.f2654g     // Catch: java.lang.Throwable -> L1f
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L1f
            java.util.ArrayList r2 = s1.l.Z(r2, r0)     // Catch: java.lang.Throwable -> L1f
            Q.p.f2654g = r2     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r1)
            Q.h r1 = new Q.h
            r1.<init>(r0)
            r3.f2682g = r1
            return
        L1f:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
    }
}
