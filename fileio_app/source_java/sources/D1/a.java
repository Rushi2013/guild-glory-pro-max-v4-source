package D1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class a implements java.util.Iterator, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f919d;

    /* renamed from: e  reason: collision with root package name */
    public int f920e;

    /* renamed from: f  reason: collision with root package name */
    public final java.lang.Object f921f;

    public /* synthetic */ a(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f919d = r1
            r0.f921f = r2
            r0.<init>()
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r2 = this;
            int r0 = r2.f919d
            switch(r0) {
                case 0: goto L15;
                default: goto L5;
            }
        L5:
            int r0 = r2.f920e
            java.lang.Object r1 = r2.f921f
            s1.e r1 = (s1.e) r1
            int r1 = r1.a()
            if (r0 >= r1) goto L13
            r0 = 1
            goto L14
        L13:
            r0 = 0
        L14:
            return r0
        L15:
            int r0 = r2.f920e
            java.lang.Object r1 = r2.f921f
            java.lang.Object[] r1 = (java.lang.Object[]) r1
            int r1 = r1.length
            if (r0 >= r1) goto L20
            r0 = 1
            goto L21
        L20:
            r0 = 0
        L21:
            return r0
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r3 = this;
            int r0 = r3.f919d
            switch(r0) {
                case 0: goto L20;
                default: goto L5;
            }
        L5:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L1a
            int r0 = r3.f920e
            int r1 = r0 + 1
            r3.f920e = r1
            java.lang.Object r1 = r3.f921f
            s1.e r1 = (s1.e) r1
            java.lang.Object r0 = r1.get(r0)
            return r0
        L1a:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L20:
            java.lang.Object r0 = r3.f921f     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L2d
            java.lang.Object[] r0 = (java.lang.Object[]) r0     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L2d
            int r1 = r3.f920e     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L2d
            int r2 = r1 + 1
            r3.f920e = r2     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L2d
            r0 = r0[r1]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L2d
            return r0
        L2d:
            r0 = move-exception
            int r1 = r3.f920e
            int r1 = r1 + (-1)
            r3.f920e = r1
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r0 = r0.getMessage()
            r1.<init>(r0)
            throw r1
    }

    @Override // java.util.Iterator
    public final void remove() {
            r2 = this;
            int r0 = r2.f919d
            switch(r0) {
                case 0: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
        Ld:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }
}
