package B1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d extends B1.c {

    /* renamed from: b  reason: collision with root package name */
    public boolean f301b;

    /* renamed from: c  reason: collision with root package name */
    public java.io.File[] f302c;

    /* renamed from: d  reason: collision with root package name */
    public int f303d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f304e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ B1.g f305f;

    public d(B1.g r1, java.io.File r2) {
            r0 = this;
            r0.f305f = r1
            r0.<init>(r2)
            return
    }

    @Override // B1.h
    public final java.io.File a() {
            r6 = this;
            boolean r0 = r6.f304e
            java.io.File r1 = r6.f313a
            r2 = 1
            B1.g r3 = r6.f305f
            if (r0 != 0) goto L21
            java.io.File[] r0 = r6.f302c
            if (r0 != 0) goto L21
            B1.i r0 = r3.f312g
            r0.getClass()
            java.io.File[] r0 = r1.listFiles()
            r6.f302c = r0
            if (r0 != 0) goto L21
            B1.i r0 = r3.f312g
            r0.getClass()
            r6.f304e = r2
        L21:
            java.io.File[] r0 = r6.f302c
            if (r0 == 0) goto L36
            int r4 = r6.f303d
            int r5 = r0.length
            if (r4 >= r5) goto L36
            D1.i.b(r0)
            int r1 = r6.f303d
            int r2 = r1 + 1
            r6.f303d = r2
            r0 = r0[r1]
            return r0
        L36:
            boolean r0 = r6.f301b
            if (r0 != 0) goto L3d
            r6.f301b = r2
            return r1
        L3d:
            B1.i r0 = r3.f312g
            r0.getClass()
            r0 = 0
            return r0
    }
}
