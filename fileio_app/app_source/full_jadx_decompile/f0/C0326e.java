package f0;
/* renamed from: f0.e  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0326e {

    /* renamed from: k  reason: collision with root package name */
    public static final E0.a f4073k = null;

    /* renamed from: l  reason: collision with root package name */
    public static int f4074l;

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.String f4075a;

    /* renamed from: b  reason: collision with root package name */
    public final float f4076b;

    /* renamed from: c  reason: collision with root package name */
    public final float f4077c;

    /* renamed from: d  reason: collision with root package name */
    public final float f4078d;

    /* renamed from: e  reason: collision with root package name */
    public final float f4079e;

    /* renamed from: f  reason: collision with root package name */
    public final f0.C0345x f4080f;

    /* renamed from: g  reason: collision with root package name */
    public final long f4081g;

    /* renamed from: h  reason: collision with root package name */
    public final int f4082h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f4083i;

    /* renamed from: j  reason: collision with root package name */
    public final int f4084j;

    static {
            E0.a r0 = new E0.a
            r1 = 19
            r0.<init>(r1)
            f0.C0326e.f4073k = r0
            return
    }

    public C0326e(java.lang.String r4, float r5, float r6, float r7, float r8, f0.C0345x r9, long r10, int r12, boolean r13) {
            r3 = this;
            E0.a r0 = f0.C0326e.f4073k
            monitor-enter(r0)
            int r1 = f0.C0326e.f4074l     // Catch: java.lang.Throwable -> L22
            int r2 = r1 + 1
            f0.C0326e.f4074l = r2     // Catch: java.lang.Throwable -> L22
            monitor-exit(r0)
            r3.<init>()
            r3.f4075a = r4
            r3.f4076b = r5
            r3.f4077c = r6
            r3.f4078d = r7
            r3.f4079e = r8
            r3.f4080f = r9
            r3.f4081g = r10
            r3.f4082h = r12
            r3.f4083i = r13
            r3.f4084j = r1
            return
        L22:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof f0.C0326e
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            f0.e r8 = (f0.C0326e) r8
            java.lang.String r1 = r8.f4075a
            java.lang.String r3 = r7.f4075a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            float r1 = r7.f4076b
            float r3 = r8.f4076b
            boolean r1 = L0.e.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            float r1 = r7.f4077c
            float r3 = r8.f4077c
            boolean r1 = L0.e.a(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            float r1 = r7.f4078d
            float r3 = r8.f4078d
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L66
            float r1 = r7.f4079e
            float r3 = r8.f4079e
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L66
            f0.x r1 = r7.f4080f
            f0.x r3 = r8.f4080f
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L48
            return r2
        L48:
            long r3 = r7.f4081g
            long r5 = r8.f4081g
            boolean r1 = Z.C0218t.c(r3, r5)
            if (r1 != 0) goto L53
            return r2
        L53:
            int r1 = r7.f4082h
            int r3 = r8.f4082h
            boolean r1 = Z.J.m(r1, r3)
            if (r1 != 0) goto L5e
            return r2
        L5e:
            boolean r1 = r7.f4083i
            boolean r8 = r8.f4083i
            if (r1 == r8) goto L65
            return r2
        L65:
            return r0
        L66:
            return r2
    }

    public final int hashCode() {
            r5 = this;
            java.lang.String r0 = r5.f4075a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            float r2 = r5.f4076b
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r5.f4077c
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r5.f4078d
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r5.f4079e
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            f0.x r2 = r5.f4080f
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            int r0 = Z.C0218t.f3289h
            long r3 = r5.f4081g
            int r0 = A.AbstractC0016m.b(r2, r1, r3)
            int r2 = r5.f4082h
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            boolean r1 = r5.f4083i
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }
}
