package s1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class r extends s1.q {
    public static void M(java.lang.Iterable r1, java.util.AbstractCollection r2) {
            java.lang.String r0 = "<this>"
            D1.i.e(r2, r0)
            java.lang.String r0 = "elements"
            D1.i.e(r1, r0)
            boolean r0 = r1 instanceof java.util.Collection
            if (r0 == 0) goto L14
            java.util.Collection r1 = (java.util.Collection) r1
            r2.addAll(r1)
            return
        L14:
            java.util.Iterator r1 = r1.iterator()
        L18:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L26
            java.lang.Object r0 = r1.next()
            r2.add(r0)
            goto L18
        L26:
            return
    }
}
