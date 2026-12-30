package O1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    public static final O1.h f2418a = null;

    static {
            O1.h r0 = new O1.h
            r0.<init>()
            O1.i.f2418a = r0
            return
    }

    public static O1.b a(int r4, int r5, int r6) {
            r0 = r6 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r4 = r1
        L6:
            r0 = 2
            r6 = r6 & r0
            r2 = 1
            if (r6 == 0) goto Lc
            r5 = r2
        Lc:
            r6 = -2
            r3 = 0
            if (r4 == r6) goto L4e
            r6 = -1
            if (r4 == r6) goto L3e
            if (r4 == 0) goto L2f
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r6) goto L29
            if (r5 != r2) goto L22
            O1.b r5 = new O1.b
            r5.<init>(r4, r3)
            goto L63
        L22:
            O1.m r6 = new O1.m
            r6.<init>(r4, r5, r3)
            r5 = r6
            goto L63
        L29:
            O1.b r5 = new O1.b
            r5.<init>(r6, r3)
            goto L63
        L2f:
            if (r5 != r2) goto L38
            O1.b r4 = new O1.b
            r4.<init>(r1, r3)
        L36:
            r5 = r4
            goto L63
        L38:
            O1.m r4 = new O1.m
            r4.<init>(r2, r5, r3)
            goto L36
        L3e:
            if (r5 != r2) goto L46
            O1.m r5 = new O1.m
            r5.<init>(r2, r0, r3)
            goto L63
        L46:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "CONFLATED capacity cannot be used with non-default onBufferOverflow"
            r4.<init>(r5)
            throw r4
        L4e:
            if (r5 != r2) goto L5d
            O1.b r4 = new O1.b
            O1.e r5 = O1.f.f2416b
            r5.getClass()
            int r5 = O1.e.f2415b
            r4.<init>(r5, r3)
            goto L36
        L5d:
            O1.m r4 = new O1.m
            r4.<init>(r2, r5, r3)
            goto L36
        L63:
            return r5
    }
}
