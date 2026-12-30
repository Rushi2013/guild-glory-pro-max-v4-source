package I;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c implements java.util.ListIterator, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.Object f1751d;

    /* renamed from: e  reason: collision with root package name */
    public int f1752e;

    public c(int r1, java.util.List r2) {
            r0 = this;
            r0.<init>()
            r0.f1751d = r2
            r0.f1752e = r1
            return
    }

    @Override // java.util.ListIterator
    public final void add(java.lang.Object r3) {
            r2 = this;
            java.lang.Object r0 = r2.f1751d
            int r1 = r2.f1752e
            r0.add(r1, r3)
            int r3 = r2.f1752e
            int r3 = r3 + 1
            r2.f1752e = r3
            return
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
            r2 = this;
            int r0 = r2.f1752e
            java.lang.Object r1 = r2.f1751d
            int r1 = r1.size()
            if (r0 >= r1) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
            r1 = this;
            int r0 = r1.f1752e
            if (r0 <= 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final java.lang.Object next() {
            r2 = this;
            int r0 = r2.f1752e
            int r1 = r0 + 1
            r2.f1752e = r1
            java.lang.Object r1 = r2.f1751d
            java.lang.Object r0 = r1.get(r0)
            return r0
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
            r1 = this;
            int r0 = r1.f1752e
            return r0
    }

    @Override // java.util.ListIterator
    public final java.lang.Object previous() {
            r2 = this;
            int r0 = r2.f1752e
            int r0 = r0 + (-1)
            r2.f1752e = r0
            java.lang.Object r1 = r2.f1751d
            java.lang.Object r0 = r1.get(r0)
            return r0
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
            r1 = this;
            int r0 = r1.f1752e
            int r0 = r0 + (-1)
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
            r2 = this;
            int r0 = r2.f1752e
            int r0 = r0 + (-1)
            r2.f1752e = r0
            java.lang.Object r1 = r2.f1751d
            r1.remove(r0)
            return
    }

    @Override // java.util.ListIterator
    public final void set(java.lang.Object r3) {
            r2 = this;
            java.lang.Object r0 = r2.f1751d
            int r1 = r2.f1752e
            r0.set(r1, r3)
            return
    }
}
