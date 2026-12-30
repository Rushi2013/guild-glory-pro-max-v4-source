package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class X extends M1.d0 {

    /* renamed from: f  reason: collision with root package name */
    public final boolean f1980f;

    public X(M1.U r6) {
            r5 = this;
            r0 = 1
            r5.<init>(r0)
            r5.T(r6)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = M1.d0.f2001e
            java.lang.Object r1 = r6.get(r5)
            M1.i r1 = (M1.InterfaceC0143i) r1
            boolean r2 = r1 instanceof M1.C0144j
            r3 = 0
            if (r2 == 0) goto L17
            M1.j r1 = (M1.C0144j) r1
            goto L18
        L17:
            r1 = r3
        L18:
            r2 = 0
            if (r1 == 0) goto L3b
            M1.d0 r1 = r1.j()
        L1f:
            boolean r4 = r1.N()
            if (r4 == 0) goto L26
            goto L3c
        L26:
            java.lang.Object r1 = r6.get(r1)
            M1.i r1 = (M1.InterfaceC0143i) r1
            boolean r4 = r1 instanceof M1.C0144j
            if (r4 == 0) goto L33
            M1.j r1 = (M1.C0144j) r1
            goto L34
        L33:
            r1 = r3
        L34:
            if (r1 == 0) goto L3b
            M1.d0 r1 = r1.j()
            goto L1f
        L3b:
            r0 = r2
        L3c:
            r5.f1980f = r0
            return
    }

    @Override // M1.d0
    public final boolean N() {
            r1 = this;
            boolean r0 = r1.f1980f
            return r0
    }

    @Override // M1.d0
    public final boolean O() {
            r1 = this;
            r0 = 1
            return r0
    }
}
