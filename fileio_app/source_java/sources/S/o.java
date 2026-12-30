package S;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public interface o extends S.q {
    @Override // S.q
    default java.lang.Object b(java.lang.Object r1, kotlin.jvm.functions.Function2 r2) {
            r0 = this;
            java.lang.Object r1 = r2.invoke(r1, r0)
            return r1
    }

    @Override // S.q
    default boolean g(kotlin.jvm.functions.Function1 r1) {
            r0 = this;
            java.lang.Object r1 = r1.invoke(r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            return r1
    }
}
