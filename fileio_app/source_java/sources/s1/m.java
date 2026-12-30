package s1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class m extends Y.f {
    public static java.util.ArrayList F(java.lang.Object... r3) {
            int r0 = r3.length
            if (r0 != 0) goto L9
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            goto L15
        L9:
            java.util.ArrayList r0 = new java.util.ArrayList
            s1.i r1 = new s1.i
            r2 = 1
            r1.<init>(r3, r2)
            r0.<init>(r1)
            r3 = r0
        L15:
            return r3
    }

    public static int G(java.util.List r1) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            int r1 = r1.size()
            int r1 = r1 + (-1)
            return r1
    }

    public static java.util.List H(java.lang.Object... r1) {
            int r0 = r1.length
            if (r0 <= 0) goto L8
            java.util.List r1 = s1.k.q0(r1)
            goto La
        L8:
            s1.t r1 = s1.t.f7169d
        La:
            return r1
    }

    public static java.util.ArrayList I(java.lang.Object... r3) {
            int r0 = r3.length
            if (r0 != 0) goto L9
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            goto L15
        L9:
            java.util.ArrayList r0 = new java.util.ArrayList
            s1.i r1 = new s1.i
            r2 = 1
            r1.<init>(r3, r2)
            r0.<init>(r1)
            r3 = r0
        L15:
            return r3
    }

    public static void J() {
            java.lang.ArithmeticException r0 = new java.lang.ArithmeticException
            java.lang.String r1 = "Index overflow has happened."
            r0.<init>(r1)
            throw r0
    }
}
