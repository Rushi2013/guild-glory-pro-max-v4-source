package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class A implements java.util.ListIterator, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ D1.r f2586d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Q.B f2587e;

    public A(D1.r r1, Q.B r2) {
            r0 = this;
            r0.<init>()
            r0.f2586d = r1
            r0.f2587e = r2
            return
    }

    @Override // java.util.ListIterator
    public final void add(java.lang.Object r2) {
            r1 = this;
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot modify a state list through an iterator"
            r2.<init>(r0)
            throw r2
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
            r3 = this;
            D1.r r0 = r3.f2586d
            int r0 = r0.f941d
            Q.B r1 = r3.f2587e
            int r1 = r1.f2591g
            r2 = 1
            int r1 = r1 - r2
            if (r0 >= r1) goto Ld
            goto Le
        Ld:
            r2 = 0
        Le:
            return r2
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
            r1 = this;
            D1.r r0 = r1.f2586d
            int r0 = r0.f941d
            if (r0 < 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final java.lang.Object next() {
            r4 = this;
            D1.r r0 = r4.f2586d
            int r1 = r0.f941d
            int r1 = r1 + 1
            Q.B r2 = r4.f2587e
            int r3 = r2.f2591g
            Q.t.a(r1, r3)
            r0.f941d = r1
            java.lang.Object r0 = r2.get(r1)
            return r0
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
            r1 = this;
            D1.r r0 = r1.f2586d
            int r0 = r0.f941d
            int r0 = r0 + 1
            return r0
    }

    @Override // java.util.ListIterator
    public final java.lang.Object previous() {
            r4 = this;
            D1.r r0 = r4.f2586d
            int r1 = r0.f941d
            Q.B r2 = r4.f2587e
            int r3 = r2.f2591g
            Q.t.a(r1, r3)
            int r3 = r1 + (-1)
            r0.f941d = r3
            java.lang.Object r0 = r2.get(r1)
            return r0
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
            r1 = this;
            D1.r r0 = r1.f2586d
            int r0 = r0.f941d
            return r0
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
            r2 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Cannot modify a state list through an iterator"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.ListIterator
    public final void set(java.lang.Object r2) {
            r1 = this;
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot modify a state list through an iterator"
            r2.<init>(r0)
            throw r2
    }
}
