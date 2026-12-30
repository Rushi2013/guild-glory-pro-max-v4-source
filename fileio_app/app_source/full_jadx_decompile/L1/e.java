package L1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e implements java.io.Serializable {

    /* renamed from: d  reason: collision with root package name */
    public final java.util.regex.Pattern f1938d;

    public e(java.lang.String r2) {
            r1 = this;
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.lang.String r0 = "compile(...)"
            D1.i.d(r2, r0)
            r1.<init>()
            r1.f1938d = r2
            return
    }

    public e(java.lang.String r1, int r2) {
            r0 = this;
            r2 = 66
            java.util.regex.Pattern r1 = java.util.regex.Pattern.compile(r1, r2)
            java.lang.String r2 = "compile(...)"
            D1.i.d(r1, r2)
            r0.<init>()
            r0.f1938d = r1
            return
    }

    public static F0.n a(L1.e r1, java.lang.String r2) {
            r1.getClass()
            java.lang.String r0 = "input"
            D1.i.e(r2, r0)
            java.util.regex.Pattern r1 = r1.f1938d
            java.util.regex.Matcher r1 = r1.matcher(r2)
            java.lang.String r0 = "matcher(...)"
            D1.i.d(r1, r0)
            r0 = 0
            boolean r0 = r1.find(r0)
            if (r0 != 0) goto L1c
            r1 = 0
            goto L22
        L1c:
            F0.n r0 = new F0.n
            r0.<init>(r1, r2)
            r1 = r0
        L22:
            return r1
    }

    public final F0.n b(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "input"
            D1.i.e(r3, r0)
            java.util.regex.Pattern r0 = r2.f1938d
            java.util.regex.Matcher r0 = r0.matcher(r3)
            java.lang.String r1 = "matcher(...)"
            D1.i.d(r0, r1)
            boolean r1 = r0.matches()
            if (r1 != 0) goto L18
            r3 = 0
            goto L1e
        L18:
            F0.n r1 = new F0.n
            r1.<init>(r0, r3)
            r3 = r1
        L1e:
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.util.regex.Pattern r0 = r2.f1938d
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "toString(...)"
            D1.i.d(r0, r1)
            return r0
    }
}
