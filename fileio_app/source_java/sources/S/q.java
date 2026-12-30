package S;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public interface q {
    java.lang.Object b(java.lang.Object r1, kotlin.jvm.functions.Function2 r2);

    boolean g(kotlin.jvm.functions.Function1 r1);

    default S.q i(S.q r2) {
            r1 = this;
            S.n r0 = S.n.f2860a
            if (r2 != r0) goto L6
            r0 = r1
            goto Lb
        L6:
            S.k r0 = new S.k
            r0.<init>(r1, r2)
        Lb:
            return r0
    }
}
