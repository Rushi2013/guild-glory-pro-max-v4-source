package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class i0 implements n.e0 {

    /* renamed from: a  reason: collision with root package name */
    public static final n.i0 f5040a = null;

    static {
            n.i0 r0 = new n.i0
            r0.<init>()
            n.i0.f5040a = r0
            return
    }

    @Override // n.e0
    public final n.d0 a(android.view.View r3, boolean r4, long r5, float r7, float r8, boolean r9, L0.b r10, float r11) {
            r2 = this;
            if (r4 == 0) goto Ld
            n.h0 r4 = new n.h0
            android.widget.Magnifier r5 = new android.widget.Magnifier
            r5.<init>(r3)
            r4.<init>(r5)
            goto L61
        Ld:
            long r4 = r10.B(r5)
            float r6 = r10.H(r7)
            float r7 = r10.H(r8)
            android.widget.Magnifier$Builder r8 = new android.widget.Magnifier$Builder
            r8.<init>(r3)
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r3 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r3 == 0) goto L3a
            float r3 = Y.i.d(r4)
            int r3 = F1.a.a0(r3)
            float r4 = Y.i.b(r4)
            int r4 = F1.a.a0(r4)
            r8.setSize(r3, r4)
        L3a:
            boolean r3 = java.lang.Float.isNaN(r6)
            if (r3 != 0) goto L43
            r8.setCornerRadius(r6)
        L43:
            boolean r3 = java.lang.Float.isNaN(r7)
            if (r3 != 0) goto L4c
            r8.setElevation(r7)
        L4c:
            boolean r3 = java.lang.Float.isNaN(r11)
            if (r3 != 0) goto L55
            r8.setInitialZoom(r11)
        L55:
            r8.setClippingEnabled(r9)
            android.widget.Magnifier r3 = r8.build()
            n.h0 r4 = new n.h0
            r4.<init>(r3)
        L61:
            return r4
    }

    @Override // n.e0
    public final boolean b() {
            r1 = this;
            r0 = 1
            return r0
    }
}
