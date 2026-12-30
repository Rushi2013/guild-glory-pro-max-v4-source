package Z;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class M extends Z.J {

    /* renamed from: e  reason: collision with root package name */
    public android.graphics.Shader f3228e;

    /* renamed from: f  reason: collision with root package name */
    public long f3229f;

    public M() {
            r2 = this;
            r2.<init>()
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r2.f3229f = r0
            return
    }

    public abstract android.graphics.Shader G(long r1);

    @Override // Z.J
    public final void k(float r4, long r5, Z.C0206g r7) {
            r3 = this;
            android.graphics.Shader r0 = r3.f3228e
            if (r0 == 0) goto Lc
            long r1 = r3.f3229f
            boolean r1 = Y.i.a(r1, r5)
            if (r1 != 0) goto L25
        Lc:
            boolean r0 = Y.i.e(r5)
            if (r0 == 0) goto L1d
            r0 = 0
            r3.f3228e = r0
            r5 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r3.f3229f = r5
            goto L25
        L1d:
            android.graphics.Shader r0 = r3.G(r5)
            r3.f3228e = r0
            r3.f3229f = r5
        L25:
            android.graphics.Paint r5 = r7.f3265a
            int r5 = r5.getColor()
            long r5 = Z.J.c(r5)
            long r1 = Z.C0218t.f3283b
            boolean r5 = Z.C0218t.c(r5, r1)
            if (r5 != 0) goto L3a
            r7.e(r1)
        L3a:
            android.graphics.Shader r5 = r7.f3267c
            boolean r5 = D1.i.a(r5, r0)
            if (r5 != 0) goto L45
            r7.h(r0)
        L45:
            android.graphics.Paint r5 = r7.f3265a
            int r5 = r5.getAlpha()
            float r5 = (float) r5
            r6 = 1132396544(0x437f0000, float:255.0)
            float r5 = r5 / r6
            int r5 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r5 != 0) goto L54
            goto L57
        L54:
            r7.c(r4)
        L57:
            return
    }
}
