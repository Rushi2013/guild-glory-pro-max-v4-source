package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class N {

    /* renamed from: a  reason: collision with root package name */
    public int[] f1386a;

    /* renamed from: b  reason: collision with root package name */
    public int f1387b;

    public N() {
            r1 = this;
            r1.<init>()
            r0 = 10
            int[] r0 = new int[r0]
            r1.f1386a = r0
            return
    }

    public N(int r1) {
            r0 = this;
            r0.<init>()
            int[] r1 = new int[r1]
            r0.f1386a = r1
            return
    }

    public int a() {
            r2 = this;
            int[] r0 = r2.f1386a
            int r1 = r2.f1387b
            int r1 = r1 + (-1)
            r2.f1387b = r1
            r0 = r0[r1]
            return r0
    }

    public void b(int r4) {
            r3 = this;
            int r0 = r3.f1387b
            int[] r1 = r3.f1386a
            int r2 = r1.length
            if (r0 < r2) goto L15
            int r0 = r1.length
            int r0 = r0 * 2
            int[] r0 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String r1 = "copyOf(this, newSize)"
            D1.i.d(r0, r1)
            r3.f1386a = r0
        L15:
            int[] r0 = r3.f1386a
            int r1 = r3.f1387b
            int r2 = r1 + 1
            r3.f1387b = r2
            r0[r1] = r4
            return
    }

    public void c(int r5, int r6, int r7) {
            r4 = this;
            int r0 = r4.f1387b
            int r1 = r0 + 3
            int[] r2 = r4.f1386a
            int r3 = r2.length
            if (r1 < r3) goto L17
            int r3 = r2.length
            int r3 = r3 * 2
            int[] r2 = java.util.Arrays.copyOf(r2, r3)
            java.lang.String r3 = "copyOf(this, newSize)"
            D1.i.d(r2, r3)
            r4.f1386a = r2
        L17:
            int[] r2 = r4.f1386a
            int r5 = r5 + r7
            r2[r0] = r5
            int r5 = r0 + 1
            int r6 = r6 + r7
            r2[r5] = r6
            int r0 = r0 + 2
            r2[r0] = r7
            r4.f1387b = r1
            return
    }

    public void d(int r5, int r6, int r7, int r8) {
            r4 = this;
            int r0 = r4.f1387b
            int r1 = r0 + 4
            int[] r2 = r4.f1386a
            int r3 = r2.length
            if (r1 < r3) goto L17
            int r3 = r2.length
            int r3 = r3 * 2
            int[] r2 = java.util.Arrays.copyOf(r2, r3)
            java.lang.String r3 = "copyOf(this, newSize)"
            D1.i.d(r2, r3)
            r4.f1386a = r2
        L17:
            int[] r2 = r4.f1386a
            r2[r0] = r5
            int r5 = r0 + 1
            r2[r5] = r6
            int r5 = r0 + 2
            r2[r5] = r7
            int r0 = r0 + 3
            r2[r0] = r8
            r4.f1387b = r1
            return
    }

    public void e(int r6, int r7) {
            r5 = this;
            if (r6 >= r7) goto L30
            int r0 = r6 + (-3)
            r1 = r6
        L5:
            if (r1 >= r7) goto L23
            int[] r2 = r5.f1386a
            r3 = r2[r1]
            r4 = r2[r7]
            if (r3 < r4) goto L1b
            if (r3 != r4) goto L20
            int r3 = r1 + 1
            r3 = r2[r3]
            int r4 = r7 + 1
            r2 = r2[r4]
            if (r3 > r2) goto L20
        L1b:
            int r0 = r0 + 3
            r5.f(r0, r1)
        L20:
            int r1 = r1 + 3
            goto L5
        L23:
            int r1 = r0 + 3
            r5.f(r1, r7)
            r5.e(r6, r0)
            int r0 = r0 + 6
            r5.e(r0, r7)
        L30:
            return
    }

    public void f(int r6, int r7) {
            r5 = this;
            int[] r0 = r5.f1386a
            r1 = r0[r6]
            r2 = r0[r7]
            r0[r6] = r2
            r0[r7] = r1
            int r1 = r6 + 1
            int r2 = r7 + 1
            r3 = r0[r1]
            r4 = r0[r2]
            r0[r1] = r4
            r0[r2] = r3
            int r6 = r6 + 2
            int r7 = r7 + 2
            r1 = r0[r6]
            r2 = r0[r7]
            r0[r6] = r2
            r0[r7] = r1
            return
    }
}
