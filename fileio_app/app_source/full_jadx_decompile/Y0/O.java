package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class O {

    /* renamed from: b  reason: collision with root package name */
    public static final Y0.S f3146b = null;

    /* renamed from: a  reason: collision with root package name */
    public final Y0.S f3147a;

    static {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto Lc
            Y0.H r0 = new Y0.H
            r0.<init>()
            goto L1b
        Lc:
            r1 = 29
            if (r0 < r1) goto L16
            Y0.G r0 = new Y0.G
            r0.<init>()
            goto L1b
        L16:
            Y0.F r0 = new Y0.F
            r0.<init>()
        L1b:
            Y0.S r0 = r0.b()
            Y0.O r0 = r0.f3149a
            Y0.S r0 = r0.a()
            Y0.O r0 = r0.f3149a
            Y0.S r0 = r0.b()
            Y0.O r0 = r0.f3149a
            Y0.S r0 = r0.c()
            Y0.O.f3146b = r0
            return
    }

    public O(Y0.S r1) {
            r0 = this;
            r0.<init>()
            r0.f3147a = r1
            return
    }

    public Y0.S a() {
            r1 = this;
            Y0.S r0 = r1.f3147a
            return r0
    }

    public Y0.S b() {
            r1 = this;
            Y0.S r0 = r1.f3147a
            return r0
    }

    public Y0.S c() {
            r1 = this;
            Y0.S r0 = r1.f3147a
            return r0
    }

    public void d(android.view.View r1) {
            r0 = this;
            return
    }

    public Y0.C0180c e() {
            r1 = this;
            r0 = 0
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Y0.O
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Y0.O r5 = (Y0.O) r5
            boolean r1 = r4.n()
            boolean r3 = r5.n()
            if (r1 != r3) goto L4b
            boolean r1 = r4.m()
            boolean r3 = r5.m()
            if (r1 != r3) goto L4b
            T0.a r1 = r4.k()
            T0.a r3 = r5.k()
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L4b
            T0.a r1 = r4.i()
            T0.a r3 = r5.i()
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L4b
            Y0.c r1 = r4.e()
            Y0.c r5 = r5.e()
            boolean r5 = java.util.Objects.equals(r1, r5)
            if (r5 == 0) goto L4b
            goto L4c
        L4b:
            r0 = r2
        L4c:
            return r0
    }

    public T0.a f(int r1) {
            r0 = this;
            T0.a r1 = T0.a.f2888e
            return r1
    }

    public T0.a g(int r2) {
            r1 = this;
            r2 = r2 & 8
            if (r2 != 0) goto L7
            T0.a r2 = T0.a.f2888e
            return r2
        L7:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Unable to query the maximum insets for IME"
            r2.<init>(r0)
            throw r2
    }

    public T0.a h() {
            r1 = this;
            T0.a r0 = r1.k()
            return r0
    }

    public int hashCode() {
            r5 = this;
            boolean r0 = r5.n()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r1 = r5.m()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            T0.a r2 = r5.k()
            T0.a r3 = r5.i()
            Y0.c r4 = r5.e()
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r2, r3, r4}
            int r0 = java.util.Objects.hash(r0)
            return r0
    }

    public T0.a i() {
            r1 = this;
            T0.a r0 = T0.a.f2888e
            return r0
    }

    public T0.a j() {
            r1 = this;
            T0.a r0 = r1.k()
            return r0
    }

    public T0.a k() {
            r1 = this;
            T0.a r0 = T0.a.f2888e
            return r0
    }

    public T0.a l() {
            r1 = this;
            T0.a r0 = r1.k()
            return r0
    }

    public boolean m() {
            r1 = this;
            r0 = 0
            return r0
    }

    public boolean n() {
            r1 = this;
            r0 = 0
            return r0
    }

    public boolean o(int r1) {
            r0 = this;
            r1 = 1
            return r1
    }

    public void p(T0.a[] r1) {
            r0 = this;
            return
    }

    public void q(Y0.S r1) {
            r0 = this;
            return
    }

    public void r(T0.a r1) {
            r0 = this;
            return
    }
}
