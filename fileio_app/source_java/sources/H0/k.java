package H0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class k {

    /* renamed from: a  reason: collision with root package name */
    public static final H0.l f1745a = null;

    static {
            H0.l r0 = new H0.l
            r1 = 0
            r0.<init>(r1)
            H0.k.f1745a = r0
            return
    }

    public static final void a(z0.C1018m r12, Z.InterfaceC0215p r13, Z.J r14, float r15, Z.N r16, K0.h r17, b0.AbstractC0274c r18, int r19) {
            r0 = r12
            java.util.ArrayList r0 = r0.f8160h
            int r1 = r0.size()
            r2 = 0
        L8:
            if (r2 >= r1) goto L2e
            java.lang.Object r3 = r0.get(r2)
            z0.o r3 = (z0.o) r3
            z0.a r4 = r3.f8163a
            r5 = r13
            r6 = r14
            r7 = r15
            r8 = r16
            r9 = r17
            r10 = r18
            r11 = r19
            r4.g(r5, r6, r7, r8, r9, r10, r11)
            z0.a r3 = r3.f8163a
            float r3 = r3.b()
            r4 = 0
            r5 = r13
            r13.q(r4, r3)
            int r2 = r2 + 1
            goto L8
        L2e:
            return
    }

    public static final void b(android.text.TextPaint r2, float r3) {
            boolean r0 = java.lang.Float.isNaN(r3)
            if (r0 != 0) goto L1e
            r0 = 0
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto Lc
            r3 = r0
        Lc:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L13
            r3 = r0
        L13:
            r0 = 255(0xff, float:3.57E-43)
            float r0 = (float) r0
            float r3 = r3 * r0
            int r3 = java.lang.Math.round(r3)
            r2.setAlpha(r3)
        L1e:
            return
    }
}
