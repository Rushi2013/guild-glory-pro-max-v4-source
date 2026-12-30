package s1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class k extends Y.d {
    public static java.util.List A0(java.lang.Object[] r3) {
            int r0 = r3.length
            if (r0 == 0) goto L19
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L12
            java.util.ArrayList r0 = new java.util.ArrayList
            s1.i r1 = new s1.i
            r1.<init>(r3, r2)
            r0.<init>(r1)
            goto L1b
        L12:
            r3 = r3[r2]
            java.util.List r0 = Y.f.v(r3)
            goto L1b
        L19:
            s1.t r0 = s1.t.f7169d
        L1b:
            return r0
    }

    public static java.util.List q0(java.lang.Object[] r1) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            java.util.List r1 = java.util.Arrays.asList(r1)
            java.lang.String r0 = "asList(...)"
            D1.i.d(r1, r0)
            return r1
    }

    public static void r0(char[] r1, char[] r2, int r3, int r4, int r5) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            java.lang.String r0 = "destination"
            D1.i.e(r2, r0)
            int r5 = r5 - r4
            java.lang.System.arraycopy(r1, r4, r2, r3, r5)
            return
    }

    public static void s0(int[] r1, int[] r2, int r3, int r4, int r5) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            java.lang.String r0 = "destination"
            D1.i.e(r2, r0)
            int r5 = r5 - r4
            java.lang.System.arraycopy(r1, r4, r2, r3, r5)
            return
    }

    public static void t0(java.lang.Object[] r1, java.lang.Object[] r2, int r3, int r4, int r5) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            java.lang.String r0 = "destination"
            D1.i.e(r2, r0)
            int r5 = r5 - r4
            java.lang.System.arraycopy(r1, r4, r2, r3, r5)
            return
    }

    public static /* synthetic */ void u0(int[] r2, int[] r3, int r4, int r5, int r6) {
            r0 = r6 & 2
            r1 = 0
            if (r0 == 0) goto L6
            r4 = r1
        L6:
            r6 = r6 & 8
            if (r6 == 0) goto Lb
            int r5 = r2.length
        Lb:
            s0(r2, r3, r4, r1, r5)
            return
    }

    public static /* synthetic */ void v0(java.lang.Object[] r1, java.lang.Object[] r2, int r3, int r4, int r5) {
            r5 = r5 & 4
            r0 = 0
            if (r5 == 0) goto L6
            r3 = r0
        L6:
            t0(r1, r2, r0, r3, r4)
            return
    }

    public static java.lang.Object[] w0(java.lang.Object[] r2, int r3, int r4) {
            java.lang.String r0 = "<this>"
            D1.i.e(r2, r0)
            int r0 = r2.length
            if (r4 > r0) goto L12
            java.lang.Object[] r2 = java.util.Arrays.copyOfRange(r2, r3, r4)
            java.lang.String r3 = "copyOfRange(...)"
            D1.i.d(r2, r3)
            return r2
        L12:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r1 = "toIndex ("
            r3.<init>(r1)
            r3.append(r4)
            java.lang.String r4 = ") is greater than size ("
            r3.append(r4)
            r3.append(r0)
            java.lang.String r4 = ")."
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    public static void x0(java.lang.Object[] r1, int r2, int r3) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            r0 = 0
            java.util.Arrays.fill(r1, r2, r3, r0)
            return
    }

    public static void y0(long[] r4) {
            int r0 = r4.length
            java.lang.String r1 = "<this>"
            D1.i.e(r4, r1)
            r1 = 0
            r2 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            java.util.Arrays.fill(r4, r1, r0, r2)
            return
    }

    public static int z0(java.lang.Object[] r3, java.lang.Object r4) {
            java.lang.String r0 = "<this>"
            D1.i.e(r3, r0)
            r0 = 0
            if (r4 != 0) goto L13
            int r4 = r3.length
        L9:
            if (r0 >= r4) goto L22
            r1 = r3[r0]
            if (r1 != 0) goto L10
            return r0
        L10:
            int r0 = r0 + 1
            goto L9
        L13:
            int r1 = r3.length
        L14:
            if (r0 >= r1) goto L22
            r2 = r3[r0]
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L1f
            return r0
        L1f:
            int r0 = r0 + 1
            goto L14
        L22:
            r3 = -1
            return r3
    }
}
