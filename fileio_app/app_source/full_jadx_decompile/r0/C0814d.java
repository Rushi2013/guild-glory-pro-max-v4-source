package r0;
/* renamed from: r0.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0814d extends r0.AbstractC0810b {

    /* renamed from: e  reason: collision with root package name */
    public static r0.C0814d f6781e;

    /* renamed from: c  reason: collision with root package name */
    public z0.C1000D f6782c;

    /* renamed from: d  reason: collision with root package name */
    public x0.m f6783d;

    @Override // r0.AbstractC0810b
    public final int[] a(int r6) {
            r5 = this;
            java.lang.String r0 = r5.c()
            int r0 = r0.length()
            r1 = 0
            if (r0 > 0) goto Lc
            return r1
        Lc:
            java.lang.String r0 = r5.c()
            int r0 = r0.length()
            if (r6 < r0) goto L17
            return r1
        L17:
            x0.m r0 = r5.f6783d     // Catch: java.lang.IllegalStateException -> L96
            if (r0 == 0) goto L90
            Y.e r0 = r0.e()     // Catch: java.lang.IllegalStateException -> L96
            float r0 = r0.b()     // Catch: java.lang.IllegalStateException -> L96
            int r0 = java.lang.Math.round(r0)     // Catch: java.lang.IllegalStateException -> L96
            if (r6 <= 0) goto L2a
            goto L2b
        L2a:
            r6 = 0
        L2b:
            z0.D r2 = r5.f6782c
            java.lang.String r3 = "layoutResult"
            if (r2 == 0) goto L8c
            int r2 = r2.e(r6)
            z0.D r4 = r5.f6782c
            if (r4 == 0) goto L88
            z0.m r4 = r4.f8096b
            float r2 = r4.d(r2)
            float r0 = (float) r0
            float r2 = r2 + r0
            z0.D r0 = r5.f6782c
            if (r0 == 0) goto L84
            if (r0 == 0) goto L80
            z0.m r0 = r0.f8096b
            int r4 = r0.f8158f
            int r4 = r4 + (-1)
            float r0 = r0.d(r4)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 >= 0) goto L66
            z0.D r0 = r5.f6782c
            if (r0 == 0) goto L62
            z0.m r0 = r0.f8096b
            int r0 = r0.c(r2)
        L5f:
            int r0 = r0 + (-1)
            goto L6f
        L62:
            D1.i.h(r3)
            throw r1
        L66:
            z0.D r0 = r5.f6782c
            if (r0 == 0) goto L7c
            z0.m r0 = r0.f8096b
            int r0 = r0.f8158f
            goto L5f
        L6f:
            K0.f r1 = K0.f.f1826d
            int r0 = r5.e(r0, r1)
            int r0 = r0 + 1
            int[] r6 = r5.b(r6, r0)
            return r6
        L7c:
            D1.i.h(r3)
            throw r1
        L80:
            D1.i.h(r3)
            throw r1
        L84:
            D1.i.h(r3)
            throw r1
        L88:
            D1.i.h(r3)
            throw r1
        L8c:
            D1.i.h(r3)
            throw r1
        L90:
            java.lang.String r6 = "node"
            D1.i.h(r6)     // Catch: java.lang.IllegalStateException -> L96
            throw r1     // Catch: java.lang.IllegalStateException -> L96
        L96:
            return r1
    }

    @Override // r0.AbstractC0810b
    public final int[] d(int r6) {
            r5 = this;
            java.lang.String r0 = r5.c()
            int r0 = r0.length()
            r1 = 0
            if (r0 > 0) goto Lc
            return r1
        Lc:
            if (r6 > 0) goto Lf
            return r1
        Lf:
            x0.m r0 = r5.f6783d     // Catch: java.lang.IllegalStateException -> L7d
            if (r0 == 0) goto L77
            Y.e r0 = r0.e()     // Catch: java.lang.IllegalStateException -> L7d
            float r0 = r0.b()     // Catch: java.lang.IllegalStateException -> L7d
            int r0 = java.lang.Math.round(r0)     // Catch: java.lang.IllegalStateException -> L7d
            java.lang.String r2 = r5.c()
            int r2 = r2.length()
            if (r2 <= r6) goto L2a
            goto L2b
        L2a:
            r6 = r2
        L2b:
            z0.D r2 = r5.f6782c
            java.lang.String r3 = "layoutResult"
            if (r2 == 0) goto L73
            int r2 = r2.e(r6)
            z0.D r4 = r5.f6782c
            if (r4 == 0) goto L6f
            z0.m r4 = r4.f8096b
            float r4 = r4.d(r2)
            float r0 = (float) r0
            float r4 = r4 - r0
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 <= 0) goto L55
            z0.D r0 = r5.f6782c
            if (r0 == 0) goto L51
            z0.m r0 = r0.f8096b
            int r0 = r0.c(r4)
            goto L56
        L51:
            D1.i.h(r3)
            throw r1
        L55:
            r0 = 0
        L56:
            java.lang.String r1 = r5.c()
            int r1 = r1.length()
            if (r6 != r1) goto L64
            if (r0 >= r2) goto L64
            int r0 = r0 + 1
        L64:
            K0.f r1 = K0.f.f1827e
            int r0 = r5.e(r0, r1)
            int[] r6 = r5.b(r0, r6)
            return r6
        L6f:
            D1.i.h(r3)
            throw r1
        L73:
            D1.i.h(r3)
            throw r1
        L77:
            java.lang.String r6 = "node"
            D1.i.h(r6)     // Catch: java.lang.IllegalStateException -> L7d
            throw r1     // Catch: java.lang.IllegalStateException -> L7d
        L7d:
            return r1
    }

    public final int e(int r5, K0.f r6) {
            r4 = this;
            z0.D r0 = r4.f6782c
            r1 = 0
            java.lang.String r2 = "layoutResult"
            if (r0 == 0) goto L36
            int r0 = r0.h(r5)
            z0.D r3 = r4.f6782c
            if (r3 == 0) goto L32
            K0.f r0 = r3.i(r0)
            if (r6 == r0) goto L22
            z0.D r6 = r4.f6782c
            if (r6 == 0) goto L1e
            int r5 = r6.h(r5)
            goto L2d
        L1e:
            D1.i.h(r2)
            throw r1
        L22:
            z0.D r6 = r4.f6782c
            if (r6 == 0) goto L2e
            r0 = 0
            int r5 = r6.d(r5, r0)
            int r5 = r5 + (-1)
        L2d:
            return r5
        L2e:
            D1.i.h(r2)
            throw r1
        L32:
            D1.i.h(r2)
            throw r1
        L36:
            D1.i.h(r2)
            throw r1
    }
}
