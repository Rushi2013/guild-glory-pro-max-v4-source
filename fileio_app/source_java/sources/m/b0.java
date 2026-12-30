package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public interface b0 {
    default boolean a(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            java.lang.Object r0 = r1.b()
            boolean r2 = r2.equals(r0)
            if (r2 == 0) goto L16
            java.lang.Object r2 = r1.c()
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L16
            r2 = 1
            goto L17
        L16:
            r2 = 0
        L17:
            return r2
    }

    java.lang.Object b();

    java.lang.Object c();
}
