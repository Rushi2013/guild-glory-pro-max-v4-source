package G0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final java.util.Locale f1651a;

    public a(java.util.Locale r1) {
            r0 = this;
            r0.<init>()
            r0.f1651a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            r0 = 0
            if (r3 != 0) goto L4
            return r0
        L4:
            boolean r1 = r3 instanceof G0.a
            if (r1 != 0) goto L9
            return r0
        L9:
            if (r2 != r3) goto Ld
            r3 = 1
            return r3
        Ld:
            java.util.Locale r0 = r2.f1651a
            java.lang.String r0 = r0.toLanguageTag()
            G0.a r3 = (G0.a) r3
            java.util.Locale r3 = r3.f1651a
            java.lang.String r3 = r3.toLanguageTag()
            boolean r3 = D1.i.a(r0, r3)
            return r3
    }

    public final int hashCode() {
            r1 = this;
            java.util.Locale r0 = r1.f1651a
            java.lang.String r0 = r0.toLanguageTag()
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            java.util.Locale r0 = r1.f1651a
            java.lang.String r0 = r0.toLanguageTag()
            return r0
    }
}
