package k0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class q {

    /* renamed from: a  reason: collision with root package name */
    public static final k0.C0393a f4456a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final java.lang.StackTraceElement[] f4457b = null;

    static {
            k0.a r0 = new k0.a
            r1 = 1000(0x3e8, float:1.401E-42)
            r0.<init>(r1)
            k0.q.f4456a = r0
            k0.a r0 = new k0.a
            r1 = 1007(0x3ef, float:1.411E-42)
            r0.<init>(r1)
            k0.a r0 = new k0.a
            r1 = 1008(0x3f0, float:1.413E-42)
            r0.<init>(r1)
            k0.a r0 = new k0.a
            r1 = 1002(0x3ea, float:1.404E-42)
            r0.<init>(r1)
            r0 = 0
            java.lang.StackTraceElement[] r0 = new java.lang.StackTraceElement[r0]
            k0.q.f4457b = r0
            return
    }

    public static final boolean a(k0.s r1) {
            boolean r0 = r1.f4466h
            if (r0 != 0) goto La
            boolean r1 = r1.f4462d
            if (r1 == 0) goto La
            r1 = 1
            goto Lb
        La:
            r1 = 0
        Lb:
            return r1
    }

    public static final boolean b(k0.s r1) {
            boolean r0 = r1.b()
            if (r0 != 0) goto L10
            boolean r0 = r1.f4466h
            if (r0 == 0) goto L10
            boolean r1 = r1.f4462d
            if (r1 != 0) goto L10
            r1 = 1
            goto L11
        L10:
            r1 = 0
        L11:
            return r1
    }

    public static final boolean c(k0.s r1) {
            boolean r0 = r1.f4466h
            if (r0 == 0) goto La
            boolean r1 = r1.f4462d
            if (r1 != 0) goto La
            r1 = 1
            goto Lb
        La:
            r1 = 0
        Lb:
            return r1
    }

    public static final boolean d(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    public static final boolean e(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    public static final boolean f(k0.s r4, long r5) {
            long r0 = r4.f4461c
            float r4 = Y.c.d(r0)
            float r0 = Y.c.e(r0)
            r1 = 32
            long r1 = r5 >> r1
            int r1 = (int) r1
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r2
            int r5 = (int) r5
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L2c
            float r1 = (float) r1
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 > 0) goto L2c
            int r4 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r4 < 0) goto L2c
            float r4 = (float) r5
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 <= 0) goto L2a
            goto L2c
        L2a:
            r4 = 0
            goto L2d
        L2c:
            r4 = 1
        L2d:
            return r4
    }

    public static final boolean g(k0.s r7, long r8, long r10) {
            int r0 = r7.f4467i
            r1 = 1
            boolean r0 = e(r0, r1)
            if (r0 != 0) goto Le
            boolean r7 = f(r7, r8)
            return r7
        Le:
            long r2 = r7.f4461c
            float r7 = Y.c.d(r2)
            float r0 = Y.c.e(r2)
            float r2 = Y.i.d(r10)
            float r2 = -r2
            r3 = 32
            long r3 = r8 >> r3
            int r3 = (int) r3
            float r3 = (float) r3
            float r4 = Y.i.d(r10)
            float r4 = r4 + r3
            float r3 = Y.i.b(r10)
            float r3 = -r3
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r5
            int r8 = (int) r8
            float r8 = (float) r8
            float r9 = Y.i.b(r10)
            float r9 = r9 + r8
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 < 0) goto L4c
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 > 0) goto L4c
            int r7 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r7 < 0) goto L4c
            int r7 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r7 <= 0) goto L4b
            goto L4c
        L4b:
            r1 = 0
        L4c:
            return r1
    }

    public static final long h(k0.s r4, boolean r5) {
            long r0 = r4.f4465g
            long r2 = r4.f4461c
            long r0 = Y.c.g(r2, r0)
            if (r5 != 0) goto L12
            boolean r4 = r4.b()
            if (r4 == 0) goto L12
            r0 = 0
        L12:
            return r0
    }
}
