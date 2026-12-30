package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    public Q.n f2624a;

    /* renamed from: b  reason: collision with root package name */
    public int f2625b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2626c;

    /* renamed from: d  reason: collision with root package name */
    public int f2627d;

    public i(int r7, Q.n r8) {
            r6 = this;
            r6.<init>()
            r6.f2624a = r8
            r6.f2625b = r7
            if (r7 == 0) goto L42
            Q.n r8 = r6.e()
            F0.n r0 = Q.p.f2648a
            int[] r0 = r8.f2644g
            if (r0 == 0) goto L17
            r7 = 0
            r7 = r0[r7]
            goto L34
        L17:
            long r0 = r8.f2642e
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            int r5 = r8.f2643f
            if (r4 == 0) goto L27
            int r7 = java.lang.Long.numberOfTrailingZeros(r0)
        L25:
            int r7 = r7 + r5
            goto L34
        L27:
            long r0 = r8.f2641d
            int r8 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r8 == 0) goto L34
            int r5 = r5 + 64
            int r7 = java.lang.Long.numberOfTrailingZeros(r0)
            goto L25
        L34:
            java.lang.Object r8 = Q.p.f2649b
            monitor-enter(r8)
            Q.l r0 = Q.p.f2652e     // Catch: java.lang.Throwable -> L3f
            int r7 = r0.a(r7)     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r8)
            goto L43
        L3f:
            r7 = move-exception
            monitor-exit(r8)
            throw r7
        L42:
            r7 = -1
        L43:
            r6.f2627d = r7
            return
    }

    public static void p(Q.i r1) {
            F0.n r0 = Q.p.f2648a
            r0.v(r1)
            return
    }

    public final void a() {
            r2 = this;
            java.lang.Object r0 = Q.p.f2649b
            monitor-enter(r0)
            r2.b()     // Catch: java.lang.Throwable -> Lb
            r2.o()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r0)
            return
        Lb:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public void b() {
            r2 = this;
            Q.n r0 = Q.p.f2650c
            int r1 = r2.d()
            Q.n r0 = r0.b(r1)
            Q.p.f2650c = r0
            return
    }

    public abstract void c();

    public int d() {
            r1 = this;
            int r0 = r1.f2625b
            return r0
    }

    public Q.n e() {
            r1 = this;
            Q.n r0 = r1.f2624a
            return r0
    }

    public abstract kotlin.jvm.functions.Function1 f();

    public abstract boolean g();

    public int h() {
            r1 = this;
            r0 = 0
            return r0
    }

    public abstract kotlin.jvm.functions.Function1 i();

    public final Q.i j() {
            r2 = this;
            F0.n r0 = Q.p.f2648a
            java.lang.Object r1 = r0.g()
            Q.i r1 = (Q.i) r1
            r0.v(r2)
            return r1
    }

    public abstract void k();

    public abstract void l();

    public abstract void m();

    public abstract void n(Q.x r1);

    public void o() {
            r1 = this;
            int r0 = r1.f2627d
            if (r0 < 0) goto La
            Q.p.u(r0)
            r0 = -1
            r1.f2627d = r0
        La:
            return
    }

    public void q(int r1) {
            r0 = this;
            r0.f2625b = r1
            return
    }

    public void r(Q.n r1) {
            r0 = this;
            r0.f2624a = r1
            return
    }

    public void s(int r2) {
            r1 = this;
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Updating write count is not supported for this snapshot"
            r2.<init>(r0)
            throw r2
    }

    public abstract Q.i t(kotlin.jvm.functions.Function1 r1);
}
