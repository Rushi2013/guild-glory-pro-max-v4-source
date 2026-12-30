package K1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class h extends K1.i {
    public static java.lang.Object k0(K1.d r1) {
            K1.c r0 = new K1.c
            r0.<init>(r1)
            boolean r1 = r0.hasNext()
            if (r1 != 0) goto Ld
            r1 = 0
            return r1
        Ld:
            java.lang.Object r1 = r0.next()
            return r1
    }

    public static K1.f l0(java.lang.Object r3, kotlin.jvm.functions.Function1 r4) {
            if (r3 != 0) goto L5
            K1.b r3 = K1.b.f1847a
            goto L12
        L5:
            B1.i r0 = new B1.i
            A.K r1 = new A.K
            r2 = 8
            r1.<init>(r2, r3)
            r0.<init>(r1, r4)
            r3 = r0
        L12:
            return r3
    }

    public static K1.d m0(K1.f r1, kotlin.jvm.functions.Function1 r2) {
            B1.i r0 = new B1.i
            r0.<init>(r1, r2)
            K1.d r1 = new K1.d
            r2 = 0
            r1.<init>(r2, r0)
            return r1
    }

    public static java.util.List n0(K1.f r2) {
            java.util.Iterator r2 = r2.iterator()
            boolean r0 = r2.hasNext()
            if (r0 != 0) goto Ld
            s1.t r2 = s1.t.f7169d
            return r2
        Ld:
            java.lang.Object r0 = r2.next()
            boolean r1 = r2.hasNext()
            if (r1 != 0) goto L1c
            java.util.List r2 = Y.f.v(r0)
            return r2
        L1c:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.add(r0)
        L24:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L32
            java.lang.Object r0 = r2.next()
            r1.add(r0)
            goto L24
        L32:
            return r1
    }
}
