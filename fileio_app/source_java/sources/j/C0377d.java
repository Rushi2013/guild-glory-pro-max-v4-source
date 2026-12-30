package j;
/* renamed from: j.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0377d implements java.util.Iterator, java.util.Map.Entry {

    /* renamed from: d  reason: collision with root package name */
    public int f4258d;

    /* renamed from: e  reason: collision with root package name */
    public int f4259e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4260f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ j.C0379f f4261g;

    public C0377d(j.C0379f r1) {
            r0 = this;
            r0.<init>()
            r0.f4261g = r1
            int r1 = r1.f4247f
            int r1 = r1 + (-1)
            r0.f4258d = r1
            r1 = -1
            r0.f4259e = r1
            return
    }

    @Override // java.util.Map.Entry
    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r4.f4260f
            if (r0 == 0) goto L30
            boolean r0 = r5 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r0 = r5.getKey()
            int r2 = r4.f4259e
            j.f r3 = r4.f4261g
            java.lang.Object r2 = r3.e(r2)
            boolean r0 = D1.i.a(r0, r2)
            if (r0 == 0) goto L2f
            java.lang.Object r5 = r5.getValue()
            int r0 = r4.f4259e
            java.lang.Object r0 = r3.h(r0)
            boolean r5 = D1.i.a(r5, r0)
            if (r5 == 0) goto L2f
            r1 = 1
        L2f:
            return r1
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "This container does not support retaining Map.Entry objects"
            r5.<init>(r0)
            throw r5
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getKey() {
            r2 = this;
            boolean r0 = r2.f4260f
            if (r0 == 0) goto Ld
            j.f r0 = r2.f4261g
            int r1 = r2.f4259e
            java.lang.Object r0 = r0.e(r1)
            return r0
        Ld:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This container does not support retaining Map.Entry objects"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object getValue() {
            r2 = this;
            boolean r0 = r2.f4260f
            if (r0 == 0) goto Ld
            j.f r0 = r2.f4261g
            int r1 = r2.f4259e
            java.lang.Object r0 = r0.h(r1)
            return r0
        Ld:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This container does not support retaining Map.Entry objects"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r2 = this;
            int r0 = r2.f4259e
            int r1 = r2.f4258d
            if (r0 >= r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f4260f
            if (r0 == 0) goto L24
            int r0 = r3.f4259e
            j.f r1 = r3.f4261g
            java.lang.Object r0 = r1.e(r0)
            int r2 = r3.f4259e
            java.lang.Object r1 = r1.h(r2)
            r2 = 0
            if (r0 != 0) goto L17
            r0 = r2
            goto L1b
        L17:
            int r0 = r0.hashCode()
        L1b:
            if (r1 != 0) goto L1e
            goto L22
        L1e:
            int r2 = r1.hashCode()
        L22:
            r0 = r0 ^ r2
            return r0
        L24:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "This container does not support retaining Map.Entry objects"
            r0.<init>(r1)
            throw r0
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r2 = this;
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lf
            int r0 = r2.f4259e
            r1 = 1
            int r0 = r0 + r1
            r2.f4259e = r0
            r2.f4260f = r1
            return r2
        Lf:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Iterator
    public final void remove() {
            r2 = this;
            boolean r0 = r2.f4260f
            if (r0 == 0) goto L1b
            j.f r0 = r2.f4261g
            int r1 = r2.f4259e
            r0.f(r1)
            int r0 = r2.f4259e
            int r0 = r0 + (-1)
            r2.f4259e = r0
            int r0 = r2.f4258d
            int r0 = r0 + (-1)
            r2.f4258d = r0
            r0 = 0
            r2.f4260f = r0
            return
        L1b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Map.Entry
    public final java.lang.Object setValue(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r2.f4260f
            if (r0 == 0) goto Ld
            j.f r0 = r2.f4261g
            int r1 = r2.f4259e
            java.lang.Object r3 = r0.g(r1, r3)
            return r3
        Ld:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "This container does not support retaining Map.Entry objects"
            r3.<init>(r0)
            throw r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Object r1 = r2.getKey()
            r0.append(r1)
            java.lang.String r1 = "="
            r0.append(r1)
            java.lang.Object r1 = r2.getValue()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
