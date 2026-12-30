package E;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public static final z0.u f951a = null;

    static {
            z0.u r0 = new z0.u
            z0.t r1 = new z0.t
            r1.<init>()
            r0.<init>(r1)
            E.c.f951a = r0
            return
    }

    public static final void a(long r7, z0.C1003G r9, O.o r10, G.C0113p r11, int r12) {
            r0 = -716124955(0xffffffffd550cce5, float:-1.4348652E13)
            r11.W(r0)
            r0 = r12 & 6
            if (r0 != 0) goto L15
            boolean r0 = r11.e(r7)
            if (r0 == 0) goto L12
            r0 = 4
            goto L13
        L12:
            r0 = 2
        L13:
            r0 = r0 | r12
            goto L16
        L15:
            r0 = r12
        L16:
            r1 = r12 & 48
            if (r1 != 0) goto L26
            boolean r1 = r11.f(r9)
            if (r1 == 0) goto L23
            r1 = 32
            goto L25
        L23:
            r1 = 16
        L25:
            r0 = r0 | r1
        L26:
            r1 = r12 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L36
            boolean r1 = r11.h(r10)
            if (r1 == 0) goto L33
            r1 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r1 = 128(0x80, float:1.8E-43)
        L35:
            r0 = r0 | r1
        L36:
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L47
            boolean r1 = r11.B()
            if (r1 != 0) goto L43
            goto L47
        L43:
            r11.P()
            goto L70
        L47:
            G.z r1 = D.C0.f531a
            java.lang.Object r2 = r11.k(r1)
            z0.G r2 = (z0.C1003G) r2
            z0.G r2 = r2.d(r9)
            G.z r3 = D.I.f572a
            Z.t r4 = new Z.t
            r4.<init>(r7)
            G.q0 r3 = r3.a(r4)
            G.q0 r1 = r1.a(r2)
            G.q0[] r1 = new G.C0116q0[]{r3, r1}
            int r0 = r0 >> 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r2 = 8
            r0 = r0 | r2
            G.C0089d.b(r1, r10, r11, r0)
        L70:
            G.s0 r11 = r11.t()
            if (r11 == 0) goto L82
            E.i r6 = new E.i
            r0 = r6
            r1 = r7
            r3 = r9
            r4 = r10
            r5 = r12
            r0.<init>(r1, r3, r4, r5)
            r11.f1552d = r6
        L82:
            return
    }
}
