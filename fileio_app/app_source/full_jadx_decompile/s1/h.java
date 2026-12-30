package s1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class h extends s1.a implements java.util.Set {
    @Override // java.util.Collection, java.util.Set
    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r4 != r3) goto L4
            r4 = 1
            return r4
        L4:
            boolean r0 = r4 instanceof java.util.Set
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            java.util.Set r4 = (java.util.Set) r4
            java.lang.String r0 = "other"
            D1.i.e(r4, r0)
            int r0 = r3.size()
            int r2 = r4.size()
            if (r0 == r2) goto L1c
            goto L22
        L1c:
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r1 = r3.containsAll(r4)
        L22:
            return r1
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
            r4 = this;
            java.util.Iterator r0 = r4.iterator()
            r1 = 0
            r2 = r1
        L6:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L1a
            java.lang.Object r3 = r0.next()
            if (r3 == 0) goto L17
            int r3 = r3.hashCode()
            goto L18
        L17:
            r3 = r1
        L18:
            int r2 = r2 + r3
            goto L6
        L1a:
            return r2
    }
}
