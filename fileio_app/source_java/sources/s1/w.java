package s1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class w extends Y.h {
    public static int L(int r1) {
            if (r1 >= 0) goto L3
            goto L19
        L3:
            r0 = 3
            if (r1 >= r0) goto L9
            int r1 = r1 + 1
            goto L19
        L9:
            r0 = 1073741824(0x40000000, float:2.0)
            if (r1 >= r0) goto L16
            float r1 = (float) r1
            r0 = 1061158912(0x3f400000, float:0.75)
            float r1 = r1 / r0
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 + r0
            int r1 = (int) r1
            goto L19
        L16:
            r1 = 2147483647(0x7fffffff, float:NaN)
        L19:
            return r1
    }

    public static final void M(java.util.HashMap r4, r1.C0865g[] r5) {
            int r0 = r5.length
            r1 = 0
        L2:
            if (r1 >= r0) goto L10
            r2 = r5[r1]
            java.lang.Object r3 = r2.f7011d
            java.lang.Object r2 = r2.f7012e
            r4.put(r3, r2)
            int r1 = r1 + 1
            goto L2
        L10:
            return
    }
}
