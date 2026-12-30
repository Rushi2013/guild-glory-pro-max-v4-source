package j;
/* renamed from: j.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0381h {

    /* renamed from: a  reason: collision with root package name */
    public static final float[] f4269a = null;

    static {
            long[] r0 = j.F.f4243a
            r1 = 0
            int r2 = j.F.f(r1)
            if (r2 <= 0) goto L13
            int r2 = j.F.e(r2)
            r3 = 7
            int r2 = java.lang.Math.max(r3, r2)
            goto L14
        L13:
            r2 = r1
        L14:
            if (r2 != 0) goto L17
            goto L22
        L17:
            int r0 = r2 + 15
            r0 = r0 & (-8)
            int r0 = r0 >> 3
            long[] r0 = new long[r0]
            s1.k.y0(r0)
        L22:
            int r3 = r2 >> 3
            r4 = r2 & 7
            int r4 = r4 << 3
            r5 = r0[r3]
            r7 = 255(0xff, double:1.26E-321)
            long r7 = r7 << r4
            long r9 = ~r7
            long r4 = r5 & r9
            long r4 = r4 | r7
            r0[r3] = r4
            float[] r0 = new float[r2]
            float[] r0 = new float[r1]
            j.AbstractC0381h.f4269a = r0
            return
    }
}
