package P1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class s implements P1.E, P1.InterfaceC0170e, Q1.p {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ P1.G f2555d;

    public s(P1.G r1) {
            r0 = this;
            r0.<init>()
            r0.f2555d = r1
            return
    }

    @Override // P1.E
    public final java.lang.Object getValue() {
            r1 = this;
            P1.G r0 = r1.f2555d
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    @Override // Q1.p
    public final P1.InterfaceC0170e h(v1.i r3, int r4, int r5) {
            r2 = this;
            r0 = 2
            if (r4 < 0) goto L6
            if (r4 >= r0) goto L6
            goto L9
        L6:
            r1 = -2
            if (r4 != r1) goto Ld
        L9:
            if (r5 != r0) goto Ld
        Lb:
            r0 = r2
            goto L1b
        Ld:
            if (r4 == 0) goto L12
            r0 = -3
            if (r4 != r0) goto L16
        L12:
            r0 = 1
            if (r5 != r0) goto L16
            goto Lb
        L16:
            Q1.i r0 = new Q1.i
            r0.<init>(r2, r3, r4, r5)
        L1b:
            return r0
    }

    @Override // P1.InterfaceC0170e
    public final java.lang.Object i(P1.InterfaceC0171f r2, v1.d r3) {
            r1 = this;
            P1.G r0 = r1.f2555d
            r0.i(r2, r3)
            w1.a r2 = w1.a.f7763d
            return r2
    }
}
