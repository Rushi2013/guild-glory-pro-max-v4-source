package B1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f extends B1.c {

    /* renamed from: b  reason: collision with root package name */
    public boolean f307b;

    /* renamed from: c  reason: collision with root package name */
    public java.io.File[] f308c;

    /* renamed from: d  reason: collision with root package name */
    public int f309d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ B1.g f310e;

    public f(B1.g r1, java.io.File r2) {
            r0 = this;
            r0.f310e = r1
            r0.<init>(r2)
            return
    }

    @Override // B1.h
    public final java.io.File a() {
            r6 = this;
            boolean r0 = r6.f307b
            java.io.File r1 = r6.f313a
            B1.g r2 = r6.f310e
            if (r0 != 0) goto L11
            B1.i r0 = r2.f312g
            r0.getClass()
            r0 = 1
            r6.f307b = r0
            return r1
        L11:
            java.io.File[] r0 = r6.f308c
            r3 = 0
            if (r0 == 0) goto L22
            int r4 = r6.f309d
            int r5 = r0.length
            if (r4 >= r5) goto L1c
            goto L22
        L1c:
            B1.i r0 = r2.f312g
            r0.getClass()
            return r3
        L22:
            if (r0 != 0) goto L3e
            java.io.File[] r0 = r1.listFiles()
            r6.f308c = r0
            if (r0 != 0) goto L31
            B1.i r0 = r2.f312g
            r0.getClass()
        L31:
            java.io.File[] r0 = r6.f308c
            if (r0 == 0) goto L38
            int r0 = r0.length
            if (r0 != 0) goto L3e
        L38:
            B1.i r0 = r2.f312g
            r0.getClass()
            return r3
        L3e:
            java.io.File[] r0 = r6.f308c
            D1.i.b(r0)
            int r1 = r6.f309d
            int r2 = r1 + 1
            r6.f309d = r2
            r0 = r0[r1]
            return r0
    }
}
