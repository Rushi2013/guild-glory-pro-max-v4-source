package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c0 extends R1.b {

    /* renamed from: b  reason: collision with root package name */
    public final M1.Y f1995b;

    /* renamed from: c  reason: collision with root package name */
    public M1.f0 f1996c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ M1.d0 f1997d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ M1.P f1998e;

    public c0(M1.Y r1, M1.d0 r2, M1.P r3) {
            r0 = this;
            r0.f1997d = r2
            r0.f1998e = r3
            r0.<init>()
            r0.f1995b = r1
            return
    }

    @Override // R1.b
    public final void b(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            R1.j r5 = (R1.j) r5
            if (r6 != 0) goto L6
            r6 = 1
            goto L7
        L6:
            r6 = 0
        L7:
            M1.Y r0 = r4.f1995b
            if (r6 == 0) goto Ld
            r1 = r0
            goto Lf
        Ld:
            M1.f0 r1 = r4.f1996c
        Lf:
            if (r1 == 0) goto L2a
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = R1.j.f2799d
        L13:
            boolean r3 = r2.compareAndSet(r5, r4, r1)
            if (r3 == 0) goto L24
            if (r6 == 0) goto L2a
            M1.f0 r5 = r4.f1996c
            D1.i.b(r5)
            r0.f(r5)
            goto L2a
        L24:
            java.lang.Object r3 = r2.get(r5)
            if (r3 == r4) goto L13
        L2a:
            return
    }

    @Override // R1.b
    public final R1.u c(java.lang.Object r2) {
            r1 = this;
            R1.j r2 = (R1.j) r2
            M1.d0 r2 = r1.f1997d
            java.lang.Object r2 = r2.Q()
            M1.P r0 = r1.f1998e
            if (r2 != r0) goto Le
            r2 = 0
            goto L10
        Le:
            R1.u r2 = R1.a.f2779e
        L10:
            return r2
    }
}
