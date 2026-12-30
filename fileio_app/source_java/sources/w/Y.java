package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Y {

    /* renamed from: a  reason: collision with root package name */
    public final z0.C1011f f7468a;

    /* renamed from: b  reason: collision with root package name */
    public final z0.C1003G f7469b;

    /* renamed from: c  reason: collision with root package name */
    public final int f7470c;

    /* renamed from: d  reason: collision with root package name */
    public final int f7471d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f7472e;

    /* renamed from: f  reason: collision with root package name */
    public final int f7473f;

    /* renamed from: g  reason: collision with root package name */
    public final L0.b f7474g;

    /* renamed from: h  reason: collision with root package name */
    public final E0.e f7475h;

    /* renamed from: i  reason: collision with root package name */
    public final java.util.List f7476i;

    /* renamed from: j  reason: collision with root package name */
    public A0.t f7477j;

    /* renamed from: k  reason: collision with root package name */
    public L0.k f7478k;

    public Y(z0.C1011f r1, z0.C1003G r2, int r3, int r4, boolean r5, int r6, L0.b r7, E0.e r8, java.util.List r9) {
            r0 = this;
            r0.<init>()
            r0.f7468a = r1
            r0.f7469b = r2
            r0.f7470c = r3
            r0.f7471d = r4
            r0.f7472e = r5
            r0.f7473f = r6
            r0.f7474g = r7
            r0.f7475h = r8
            r0.f7476i = r9
            if (r3 <= 0) goto L2c
            if (r4 <= 0) goto L24
            if (r4 > r3) goto L1c
            return
        L1c:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "minLines greater than maxLines"
            r1.<init>(r2)
            throw r1
        L24:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "no minLines"
            r1.<init>(r2)
            throw r1
        L2c:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "no maxLines"
            r1.<init>(r2)
            throw r1
    }

    public final void a(L0.k r8) {
            r7 = this;
            A0.t r0 = r7.f7477j
            if (r0 == 0) goto Le
            L0.k r1 = r7.f7478k
            if (r8 != r1) goto Le
            boolean r1 = r0.b()
            if (r1 == 0) goto L24
        Le:
            r7.f7478k = r8
            z0.G r0 = r7.f7469b
            z0.G r3 = Y.h.E(r0, r8)
            A0.t r0 = new A0.t
            z0.f r2 = r7.f7468a
            java.util.List r4 = r7.f7476i
            L0.b r5 = r7.f7474g
            E0.e r6 = r7.f7475h
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6)
        L24:
            r7.f7477j = r0
            return
    }
}
