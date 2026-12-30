package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class S {

    /* renamed from: b  reason: collision with root package name */
    public static final Y0.S f3148b = null;

    /* renamed from: a  reason: collision with root package name */
    public final Y0.O f3149a;

    static {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto Lb
            Y0.S r0 = Y0.N.f3145q
            Y0.S.f3148b = r0
            goto Lf
        Lb:
            Y0.S r0 = Y0.O.f3146b
            Y0.S.f3148b = r0
        Lf:
            return
    }

    public S() {
            r1 = this;
            r1.<init>()
            Y0.O r0 = new Y0.O
            r0.<init>(r1)
            r1.f3149a = r0
            return
    }

    public S(android.view.WindowInsets r3) {
            r2 = this;
            r2.<init>()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L11
            Y0.N r0 = new Y0.N
            r0.<init>(r2, r3)
            r2.f3149a = r0
            goto L30
        L11:
            r1 = 29
            if (r0 < r1) goto L1d
            Y0.M r0 = new Y0.M
            r0.<init>(r2, r3)
            r2.f3149a = r0
            goto L30
        L1d:
            r1 = 28
            if (r0 < r1) goto L29
            Y0.L r0 = new Y0.L
            r0.<init>(r2, r3)
            r2.f3149a = r0
            goto L30
        L29:
            Y0.K r0 = new Y0.K
            r0.<init>(r2, r3)
            r2.f3149a = r0
        L30:
            return
    }

    public static Y0.S b(android.view.View r2, android.view.WindowInsets r3) {
            Y0.S r0 = new Y0.S
            r3.getClass()
            r0.<init>(r3)
            if (r2 == 0) goto L22
            boolean r3 = r2.isAttachedToWindow()
            if (r3 == 0) goto L22
            int r3 = Y0.AbstractC0197u.f3180a
            Y0.S r3 = Y0.AbstractC0194q.a(r2)
            Y0.O r1 = r0.f3149a
            r1.q(r3)
            android.view.View r2 = r2.getRootView()
            r1.d(r2)
        L22:
            return r0
    }

    public final android.view.WindowInsets a() {
            r2 = this;
            Y0.O r0 = r2.f3149a
            boolean r1 = r0 instanceof Y0.J
            if (r1 == 0) goto Lb
            Y0.J r0 = (Y0.J) r0
            android.view.WindowInsets r0 = r0.f3136c
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r2 instanceof Y0.S
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            Y0.S r2 = (Y0.S) r2
            Y0.O r2 = r2.f3149a
            Y0.O r0 = r1.f3149a
            boolean r2 = java.util.Objects.equals(r0, r2)
            return r2
    }

    public final int hashCode() {
            r1 = this;
            Y0.O r0 = r1.f3149a
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            int r0 = r0.hashCode()
        La:
            return r0
    }
}
