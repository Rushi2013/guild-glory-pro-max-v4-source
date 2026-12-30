package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class p0 {

    /* renamed from: a  reason: collision with root package name */
    public final z0.C1000D f7642a;

    /* renamed from: b  reason: collision with root package name */
    public o0.InterfaceC0564p f7643b;

    /* renamed from: c  reason: collision with root package name */
    public o0.InterfaceC0564p f7644c;

    public p0(z0.C1000D r1, o0.InterfaceC0564p r2) {
            r0 = this;
            r0.<init>()
            r0.f7642a = r1
            r1 = 0
            r0.f7643b = r1
            r0.f7644c = r2
            return
    }

    public final long a(long r5) {
            r4 = this;
            o0.p r0 = r4.f7643b
            Y.e r1 = Y.e.f3096e
            if (r0 == 0) goto L1d
            boolean r2 = r0.r()
            if (r2 == 0) goto L18
            o0.p r2 = r4.f7644c
            if (r2 == 0) goto L16
            r3 = 1
            Y.e r0 = r2.W(r0, r3)
            goto L19
        L16:
            r0 = 0
            goto L19
        L18:
            r0 = r1
        L19:
            if (r0 != 0) goto L1c
            goto L1d
        L1c:
            r1 = r0
        L1d:
            float r0 = Y.c.d(r5)
            float r2 = r1.f3097a
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L28
            goto L37
        L28:
            float r0 = Y.c.d(r5)
            float r2 = r1.f3099c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L33
            goto L37
        L33:
            float r2 = Y.c.d(r5)
        L37:
            float r0 = Y.c.e(r5)
            float r3 = r1.f3098b
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 >= 0) goto L42
            goto L51
        L42:
            float r0 = Y.c.e(r5)
            float r3 = r1.f3100d
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L4d
            goto L51
        L4d:
            float r3 = Y.c.e(r5)
        L51:
            long r5 = Y.d.z(r2, r3)
            return r5
    }

    public final int b(long r1, boolean r3) {
            r0 = this;
            if (r3 == 0) goto L6
            long r1 = r0.a(r1)
        L6:
            long r1 = r0.d(r1)
            z0.D r3 = r0.f7642a
            z0.m r3 = r3.f8096b
            int r1 = r3.e(r1)
            return r1
    }

    public final boolean c(long r5) {
            r4 = this;
            long r5 = r4.a(r5)
            long r5 = r4.d(r5)
            float r0 = Y.c.e(r5)
            z0.D r1 = r4.f7642a
            z0.m r2 = r1.f8096b
            int r0 = r2.c(r0)
            float r2 = Y.c.d(r5)
            float r3 = r1.f(r0)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 < 0) goto L2e
            float r5 = Y.c.d(r5)
            float r6 = r1.g(r0)
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 > 0) goto L2e
            r5 = 1
            goto L2f
        L2e:
            r5 = 0
        L2f:
            return r5
    }

    public final long d(long r5) {
            r4 = this;
            o0.p r0 = r4.f7643b
            if (r0 == 0) goto L22
            boolean r1 = r0.r()
            r2 = 0
            if (r1 == 0) goto Lc
            goto Ld
        Lc:
            r0 = r2
        Ld:
            if (r0 != 0) goto L10
            goto L22
        L10:
            o0.p r1 = r4.f7644c
            if (r1 == 0) goto L22
            boolean r3 = r1.r()
            if (r3 == 0) goto L1b
            r2 = r1
        L1b:
            if (r2 != 0) goto L1e
            goto L22
        L1e:
            long r5 = r0.z(r2, r5)
        L22:
            return r5
    }

    public final long e(long r5) {
            r4 = this;
            o0.p r0 = r4.f7643b
            if (r0 == 0) goto L22
            boolean r1 = r0.r()
            r2 = 0
            if (r1 == 0) goto Lc
            goto Ld
        Lc:
            r0 = r2
        Ld:
            if (r0 != 0) goto L10
            goto L22
        L10:
            o0.p r1 = r4.f7644c
            if (r1 == 0) goto L22
            boolean r3 = r1.r()
            if (r3 == 0) goto L1b
            r2 = r1
        L1b:
            if (r2 != 0) goto L1e
            goto L22
        L1e:
            long r5 = r2.z(r0, r5)
        L22:
            return r5
    }
}
