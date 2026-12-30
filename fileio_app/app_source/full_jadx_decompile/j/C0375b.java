package j;
/* renamed from: j.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0375b implements java.util.Iterator, E1.a {

    /* renamed from: d  reason: collision with root package name */
    public int f4252d;

    /* renamed from: e  reason: collision with root package name */
    public int f4253e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4254f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f4255g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4256h;

    public C0375b(int r1) {
            r0 = this;
            r0.<init>()
            r0.f4252d = r1
            return
    }

    public C0375b(j.C0379f r1, int r2) {
            r0 = this;
            r0.f4255g = r2
            switch(r2) {
                case 1: goto Ld;
                default: goto L5;
            }
        L5:
            r0.f4256h = r1
            int r1 = r1.f4247f
            r0.<init>(r1)
            return
        Ld:
            r0.f4256h = r1
            int r1 = r1.f4247f
            r0.<init>(r1)
            return
    }

    public C0375b(j.C0380g r2) {
            r1 = this;
            r0 = 2
            r1.f4255g = r0
            r1.f4256h = r2
            int r2 = r2.f4268f
            r1.<init>(r2)
            return
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
            r2 = this;
            int r0 = r2.f4253e
            int r1 = r2.f4252d
            if (r0 >= r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
            r3 = this;
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L30
            int r0 = r3.f4253e
            int r1 = r3.f4255g
            switch(r1) {
                case 0: goto L1f;
                case 1: goto L16;
                default: goto Ld;
            }
        Ld:
            java.lang.Object r1 = r3.f4256h
            j.g r1 = (j.C0380g) r1
            java.lang.Object[] r1 = r1.f4267e
            r0 = r1[r0]
            goto L27
        L16:
            java.lang.Object r1 = r3.f4256h
            j.f r1 = (j.C0379f) r1
            java.lang.Object r0 = r1.h(r0)
            goto L27
        L1f:
            java.lang.Object r1 = r3.f4256h
            j.f r1 = (j.C0379f) r1
            java.lang.Object r0 = r1.e(r0)
        L27:
            int r1 = r3.f4253e
            r2 = 1
            int r1 = r1 + r2
            r3.f4253e = r1
            r3.f4254f = r2
            return r0
        L30:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
    }

    @Override // java.util.Iterator
    public final void remove() {
            r2 = this;
            boolean r0 = r2.f4254f
            if (r0 == 0) goto L30
            int r0 = r2.f4253e
            int r0 = r0 + (-1)
            r2.f4253e = r0
            int r1 = r2.f4255g
            switch(r1) {
                case 0: goto L1f;
                case 1: goto L17;
                default: goto Lf;
            }
        Lf:
            java.lang.Object r1 = r2.f4256h
            j.g r1 = (j.C0380g) r1
            r1.a(r0)
            goto L26
        L17:
            java.lang.Object r1 = r2.f4256h
            j.f r1 = (j.C0379f) r1
            r1.f(r0)
            goto L26
        L1f:
            java.lang.Object r1 = r2.f4256h
            j.f r1 = (j.C0379f) r1
            r1.f(r0)
        L26:
            int r0 = r2.f4252d
            int r0 = r0 + (-1)
            r2.f4252d = r0
            r0 = 0
            r2.f4254f = r0
            return
        L30:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Call next() before removing an element."
            r0.<init>(r1)
            throw r0
    }
}
