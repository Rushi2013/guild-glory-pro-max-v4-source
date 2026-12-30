package y;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class z {

    /* renamed from: a  reason: collision with root package name */
    public static final y.z f7990a = null;

    static {
            y.z r0 = new y.z
            r0.<init>()
            y.z.f7990a = r0
            return
    }

    public final void a(android.view.inputmethod.EditorInfo r3, G0.b r4) {
            r2 = this;
            G0.b r0 = G0.b.f1652f
            boolean r0 = D1.i.a(r4, r0)
            if (r0 == 0) goto Lc
            r4 = 0
            r3.hintLocales = r4
            goto L44
        Lc:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = s1.n.K(r4)
            r0.<init>(r1)
            java.util.List r4 = r4.f1653d
            java.util.Iterator r4 = r4.iterator()
        L1b:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L2d
            java.lang.Object r1 = r4.next()
            G0.a r1 = (G0.a) r1
            java.util.Locale r1 = r1.f1651a
            r0.add(r1)
            goto L1b
        L2d:
            r4 = 0
            java.util.Locale[] r4 = new java.util.Locale[r4]
            java.lang.Object[] r4 = r0.toArray(r4)
            java.util.Locale[] r4 = (java.util.Locale[]) r4
            int r0 = r4.length
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r0)
            java.util.Locale[] r4 = (java.util.Locale[]) r4
            android.os.LocaleList r0 = new android.os.LocaleList
            r0.<init>(r4)
            r3.hintLocales = r0
        L44:
            return
    }
}
