package K;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d extends K.a {

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f1790f;

    /* renamed from: g  reason: collision with root package name */
    public final java.lang.Object f1791g;

    public d(int r2, java.lang.Object r3) {
            r1 = this;
            r0 = 1
            r1.f1790f = r0
            r0 = 1
            r1.<init>(r2, r0)
            r1.f1791g = r3
            return
    }

    public d(java.lang.Object[] r2, int r3, int r4) {
            r1 = this;
            r0 = 0
            r1.f1790f = r0
            r1.<init>(r3, r4)
            r1.f1791g = r2
            return
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final java.lang.Object next() {
            r2 = this;
            int r0 = r2.f1790f
            switch(r0) {
                case 0: goto L1a;
                default: goto L5;
            }
        L5:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L14
            int r0 = r2.f1786d
            int r0 = r0 + 1
            r2.f1786d = r0
            java.lang.Object r0 = r2.f1791g
            return r0
        L14:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L1a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2d
            int r0 = r2.f1786d
            int r1 = r0 + 1
            r2.f1786d = r1
            java.lang.Object r1 = r2.f1791g
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            r0 = r1[r0]
            return r0
        L2d:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    @Override // java.util.ListIterator
    public final java.lang.Object previous() {
            r2 = this;
            int r0 = r2.f1790f
            switch(r0) {
                case 0: goto L1a;
                default: goto L5;
            }
        L5:
            boolean r0 = r2.hasPrevious()
            if (r0 == 0) goto L14
            int r0 = r2.f1786d
            int r0 = r0 + (-1)
            r2.f1786d = r0
            java.lang.Object r0 = r2.f1791g
            return r0
        L14:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L1a:
            boolean r0 = r2.hasPrevious()
            if (r0 == 0) goto L2d
            int r0 = r2.f1786d
            int r0 = r0 + (-1)
            r2.f1786d = r0
            java.lang.Object r1 = r2.f1791g
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            r0 = r1[r0]
            return r0
        L2d:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }
}
