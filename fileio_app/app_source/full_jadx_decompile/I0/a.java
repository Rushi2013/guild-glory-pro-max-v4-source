package I0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final I0.a f1767a = null;

    static {
            I0.a r0 = new I0.a
            r0.<init>()
            I0.a.f1767a = r0
            return
    }

    public final java.lang.Object a(G0.b r3) {
            r2 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = s1.n.K(r3)
            r0.<init>(r1)
            java.util.List r3 = r3.f1653d
            java.util.Iterator r3 = r3.iterator()
        Lf:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L21
            java.lang.Object r1 = r3.next()
            G0.a r1 = (G0.a) r1
            java.util.Locale r1 = r1.f1651a
            r0.add(r1)
            goto Lf
        L21:
            r3 = 0
            java.util.Locale[] r3 = new java.util.Locale[r3]
            java.lang.Object[] r3 = r0.toArray(r3)
            java.util.Locale[] r3 = (java.util.Locale[]) r3
            int r0 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r0)
            java.util.Locale[] r3 = (java.util.Locale[]) r3
            android.os.LocaleList r0 = new android.os.LocaleList
            r0.<init>(r3)
            android.text.style.LocaleSpan r3 = new android.text.style.LocaleSpan
            r3.<init>(r0)
            return r3
    }

    public final void b(H0.f r3, G0.b r4) {
            r2 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = s1.n.K(r4)
            r0.<init>(r1)
            java.util.List r4 = r4.f1653d
            java.util.Iterator r4 = r4.iterator()
        Lf:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L21
            java.lang.Object r1 = r4.next()
            G0.a r1 = (G0.a) r1
            java.util.Locale r1 = r1.f1651a
            r0.add(r1)
            goto Lf
        L21:
            r4 = 0
            java.util.Locale[] r4 = new java.util.Locale[r4]
            java.lang.Object[] r4 = r0.toArray(r4)
            java.util.Locale[] r4 = (java.util.Locale[]) r4
            int r0 = r4.length
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r0)
            java.util.Locale[] r4 = (java.util.Locale[]) r4
            android.os.LocaleList r0 = new android.os.LocaleList
            r0.<init>(r4)
            r3.setTextLocales(r0)
            return
    }
}
