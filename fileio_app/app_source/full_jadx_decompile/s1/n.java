package s1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class n extends s1.m {
    public static int K(java.lang.Iterable r1) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L10
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            goto L12
        L10:
            r1 = 10
        L12:
            return r1
    }
}
