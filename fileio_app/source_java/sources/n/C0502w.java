package n;
/* renamed from: n.w  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0502w extends S.p implements q0.InterfaceC0763o {

    /* renamed from: q  reason: collision with root package name */
    public final q.C0735i f5126q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f5127r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f5128s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f5129t;

    public C0502w(q.C0735i r1) {
            r0 = this;
            r0.<init>()
            r0.f5126q = r1
            return
    }

    @Override // q0.InterfaceC0763o
    public final void e(q0.C0745F r11) {
            r10 = this;
            r11.a()
            boolean r0 = r10.f5127r
            b0.b r1 = r11.f6130d
            if (r0 == 0) goto L1d
            long r2 = Z.C0218t.f3283b
            r0 = 1050253722(0x3e99999a, float:0.3)
            long r5 = Z.C0218t.b(r0, r2)
            long r7 = r1.g()
            r9 = 122(0x7a, float:1.71E-43)
            r4 = r11
            b0.InterfaceC0275d.K(r4, r5, r7, r9)
            goto L38
        L1d:
            boolean r0 = r10.f5128s
            if (r0 != 0) goto L25
            boolean r0 = r10.f5129t
            if (r0 == 0) goto L38
        L25:
            long r2 = Z.C0218t.f3283b
            r0 = 1036831949(0x3dcccccd, float:0.1)
            long r5 = Z.C0218t.b(r0, r2)
            long r7 = r1.g()
            r9 = 122(0x7a, float:1.71E-43)
            r4 = r11
            b0.InterfaceC0275d.K(r4, r5, r7, r9)
        L38:
            return
    }

    @Override // S.p
    public final void o0() {
            r5 = this;
            M1.w r0 = r5.k0()
            n.v r1 = new n.v
            r2 = 0
            r1.<init>(r5, r2)
            r3 = 3
            r4 = 0
            M1.AbstractC0157x.p(r0, r2, r4, r1, r3)
            return
    }
}
