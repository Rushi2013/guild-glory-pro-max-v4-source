package K;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class c extends s1.e implements java.util.List, java.util.Collection, E1.a {
    public abstract K.c b(int r1, java.lang.Object r2);

    public abstract K.c c(java.lang.Object r1);

    @Override // s1.a, java.util.Collection, java.util.List
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            int r2 = r1.indexOf(r2)
            r0 = -1
            if (r2 == r0) goto L9
            r2 = 1
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }

    @Override // s1.a, java.util.Collection, java.util.List
    public final boolean containsAll(java.util.Collection r3) {
            r2 = this;
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r0 = r3 instanceof java.util.Collection
            r1 = 1
            if (r0 == 0) goto L11
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L11
            goto L26
        L11:
            java.util.Iterator r3 = r3.iterator()
        L15:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L26
            java.lang.Object r0 = r3.next()
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L15
            r1 = 0
        L26:
            return r1
    }

    public K.c d(java.util.Collection r2) {
            r1 = this;
            K.g r0 = r1.e()
            r0.addAll(r2)
            K.c r2 = r0.c()
            return r2
    }

    public abstract K.g e();

    public abstract K.c f(K.b r1);

    public abstract K.c g(int r1);

    public abstract K.c h(int r1, java.lang.Object r2);

    @Override // s1.e, java.util.Collection, java.lang.Iterable, java.util.List
    public final java.util.Iterator iterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r0 = r1.listIterator(r0)
            return r0
    }

    @Override // s1.e, java.util.List
    public final java.util.ListIterator listIterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r0 = r1.listIterator(r0)
            return r0
    }

    @Override // s1.e, java.util.List
    public final java.util.List subList(int r2, int r3) {
            r1 = this;
            J.a r0 = new J.a
            r0.<init>(r1, r2, r3)
            return r0
    }
}
