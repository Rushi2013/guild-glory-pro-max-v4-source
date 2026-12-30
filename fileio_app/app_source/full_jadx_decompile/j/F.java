package j;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class F {

    /* renamed from: a  reason: collision with root package name */
    public static final long[] f4243a = null;

    static {
            r0 = 2
            long[] r0 = new long[r0]
            r0 = {x0010: FILL_ARRAY_DATA  , data: [-9187201950435737345, -1} // fill-array
            j.F.f4243a = r0
            j.z r0 = new j.z
            r1 = 0
            r0.<init>(r1)
            return
    }

    public static final void a(long[] r7, int r8) {
            java.lang.String r0 = "metadata"
            D1.i.e(r7, r0)
            r0 = 7
            int r8 = r8 + r0
            int r8 = r8 >> 3
            r1 = 0
            r2 = r1
        Lb:
            if (r2 >= r8) goto L23
            r3 = r7[r2]
            r5 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r3 = r3 & r5
            long r5 = ~r3
            long r3 = r3 >>> r0
            long r5 = r5 + r3
            r3 = -72340172838076674(0xfefefefefefefefe, double:-5.3140103725178076E303)
            long r3 = r3 & r5
            r7[r2] = r3
            int r2 = r2 + 1
            goto Lb
        L23:
            int r8 = r7.length
            int r0 = r8 + (-1)
            int r8 = r8 + (-2)
            r2 = r7[r8]
            r4 = 72057594037927935(0xffffffffffffff, double:7.291122019556397E-304)
            long r2 = r2 & r4
            r4 = -72057594037927936(0xff00000000000000, double:-5.486124068793689E303)
            long r2 = r2 | r4
            r7[r8] = r2
            r1 = r7[r1]
            r7[r0] = r1
            return
    }

    public static final int b(long[] r4, int r5, int r6) {
            java.lang.String r0 = "metadata"
            D1.i.e(r4, r0)
        L5:
            if (r5 >= r6) goto L1d
            int r0 = r5 >> 3
            r0 = r4[r0]
            r2 = r5 & 7
            int r2 = r2 << 3
            long r0 = r0 >> r2
            r2 = 255(0xff, double:1.26E-321)
            long r0 = r0 & r2
            r2 = 128(0x80, double:6.3E-322)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L1a
            return r5
        L1a:
            int r5 = r5 + 1
            goto L5
        L1d:
            r4 = -1
            return r4
    }

    public static final int c(int r1) {
            r0 = 7
            if (r1 != r0) goto L5
            r1 = 6
            return r1
        L5:
            int r0 = r1 / 8
            int r1 = r1 - r0
            return r1
    }

    public static final int d(int r0) {
            if (r0 != 0) goto L4
            r0 = 6
            goto L8
        L4:
            int r0 = r0 * 2
            int r0 = r0 + 1
        L8:
            return r0
    }

    public static final int e(int r1) {
            if (r1 <= 0) goto La
            r0 = -1
            int r1 = java.lang.Integer.numberOfLeadingZeros(r1)
            int r1 = r0 >>> r1
            goto Lb
        La:
            r1 = 0
        Lb:
            return r1
    }

    public static final int f(int r2) {
            r0 = 7
            if (r2 != r0) goto L6
            r2 = 8
            return r2
        L6:
            int r1 = r2 + (-1)
            int r1 = r1 / r0
            int r1 = r1 + r2
            return r1
    }
}
