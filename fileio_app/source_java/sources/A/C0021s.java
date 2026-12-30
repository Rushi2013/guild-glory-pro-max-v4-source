package A;
/* renamed from: A.s  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0021s implements a0.InterfaceC0229i, m.InterfaceC0472w {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f186a;

    public /* synthetic */ C0021s(int r1) {
            r0 = this;
            r0.f186a = r1
            r0.<init>()
            return
    }

    @Override // m.InterfaceC0472w
    public float a(float r1) {
            r0 = this;
            return r1
    }

    @Override // a0.InterfaceC0229i
    public double b(double r5) {
            r4 = this;
            int r0 = r4.f186a
            switch(r0) {
                case 5: goto L39;
                case 6: goto L6;
                default: goto L5;
            }
        L5:
            return r5
        L6:
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 >= 0) goto Le
            double r0 = -r5
            goto Lf
        Le:
            r0 = r5
        Lf:
            r2 = 4585990280393462802(0x3fa4b5dcc63f1412, double:0.04045)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L2e
            r2 = 4606712849170623328(0x3fee54edcd0aeb60, double:0.9478672985781991)
            double r2 = r2 * r0
            r0 = 4587673935106099715(0x3faab1232f514a03, double:0.05213270142180095)
            double r2 = r2 + r0
            r0 = 4612586738352862003(0x4003333333333333, double:2.4)
            double r0 = java.lang.Math.pow(r2, r0)
            goto L34
        L2e:
            r2 = 4590241633823995264(0x3fb3d0722149b580, double:0.07739938080495357)
            double r0 = r0 * r2
        L34:
            double r5 = java.lang.Math.copySign(r0, r5)
            return r5
        L39:
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 >= 0) goto L41
            double r0 = -r5
            goto L42
        L41:
            r0 = r5
        L42:
            r2 = 4569365567241691235(0x3f69a5c61c57a063, double:0.0031308049535603718)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L61
            r2 = 4601177619296856747(0x3fdaaaaaaaaaaaab, double:0.4166666666666667)
            double r0 = java.lang.Math.pow(r0, r2)
            r2 = 4587673935106099715(0x3faab1232f514a03, double:0.05213270142180095)
            double r0 = r0 - r2
            r2 = 4606712849170623328(0x3fee54edcd0aeb60, double:0.9478672985781991)
        L5f:
            double r0 = r0 / r2
            goto L67
        L61:
            r2 = 4590241633823995264(0x3fb3d0722149b580, double:0.07739938080495357)
            goto L5f
        L67:
            double r5 = java.lang.Math.copySign(r0, r5)
            return r5
    }
}
