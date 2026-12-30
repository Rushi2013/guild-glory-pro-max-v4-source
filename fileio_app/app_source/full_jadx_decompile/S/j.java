package S;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public static final S.j f2855e = null;

    static {
            S.j r0 = new S.j
            r1 = 2
            r0.<init>(r1)
            S.j.f2855e = r0
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            java.lang.String r2 = (java.lang.String) r2
            S.o r3 = (S.o) r3
            int r0 = r2.length()
            if (r0 != 0) goto Lf
            java.lang.String r2 = r3.toString()
            goto L23
        Lf:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r2)
            java.lang.String r2 = ", "
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = r0.toString()
        L23:
            return r2
    }
}
