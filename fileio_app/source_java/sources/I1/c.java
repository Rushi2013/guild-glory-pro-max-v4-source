package I1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c implements java.util.Iterator, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public final int f1773d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1774e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1775f;

    /* renamed from: g  reason: collision with root package name */
    public int f1776g;

    public c(int r3, int r4, int r5) {
            r2 = this;
            r2.<init>()
            r2.f1773d = r5
            r2.f1774e = r4
            r0 = 0
            r1 = 1
            if (r5 <= 0) goto Lf
            if (r3 > r4) goto L12
        Ld:
            r0 = r1
            goto L12
        Lf:
            if (r3 < r4) goto L12
            goto Ld
        L12:
            r2.f1775f = r0
            if (r0 == 0) goto L17
            goto L18
        L17:
            r3 = r4
        L18:
            r2.f1776g = r3
            return
    }

    public final int a() {
            r2 = this;
            int r0 = r2.f1776g
            int r1 = r2.f1774e
            if (r0 != r1) goto L14
            boolean r1 = r2.f1775f
            if (r1 == 0) goto Le
            r1 = 0
            r2.f1775f = r1
            goto L19
        Le:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L14:
            int r1 = r2.f1773d
            int r1 = r1 + r0
            r2.f1776g = r1
        L19:
            return r0
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r1 = this;
            boolean r0 = r1.f1775f
            return r0
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ java.lang.Object next() {
            r1 = this;
            int r0 = r1.a()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
    }

    @Override // java.util.Iterator
    public final void remove() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }
}
