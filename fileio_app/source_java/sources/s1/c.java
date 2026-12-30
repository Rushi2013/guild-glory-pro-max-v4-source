package s1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c extends D1.a implements java.util.ListIterator {

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ s1.e f7158g;

    public c(s1.e r4, int r5) {
            r3 = this;
            r3.f7158g = r4
            r0 = 1
            r3.<init>(r0, r4)
            int r4 = r4.a()
            if (r5 < 0) goto L11
            if (r5 > r4) goto L11
            r3.f920e = r5
            return
        L11:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "index: "
            java.lang.String r2 = ", size: "
            java.lang.String r4 = A.AbstractC0016m.e(r1, r5, r2, r4)
            r0.<init>(r4)
            throw r0
    }

    @Override // java.util.ListIterator
    public final void add(java.lang.Object r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
            r1 = this;
            int r0 = r1.f920e
            if (r0 <= 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
            r1 = this;
            int r0 = r1.f920e
            return r0
    }

    @Override // java.util.ListIterator
    public final java.lang.Object previous() {
            r2 = this;
            boolean r0 = r2.hasPrevious()
            if (r0 == 0) goto L13
            int r0 = r2.f920e
            int r0 = r0 + (-1)
            r2.f920e = r0
            s1.e r1 = r2.f7158g
            java.lang.Object r0 = r1.get(r0)
            return r0
        L13:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
            r1 = this;
            int r0 = r1.f920e
            int r0 = r0 + (-1)
            return r0
    }

    @Override // java.util.ListIterator
    public final void set(java.lang.Object r2) {
            r1 = this;
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Operation is not supported for read-only collection"
            r2.<init>(r0)
            throw r2
    }
}
