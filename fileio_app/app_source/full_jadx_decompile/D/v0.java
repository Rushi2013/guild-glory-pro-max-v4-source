package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class v0 {

    /* renamed from: a  reason: collision with root package name */
    public static final G.T0 f876a = null;

    static {
            D.D r0 = D.D.f540n
            G.T0 r1 = new G.T0
            r1.<init>(r0)
            D.v0.f876a = r1
            return
    }

    public static final Z.O a(int r3, G.C0113p r4) {
            G.T0 r0 = D.v0.f876a
            java.lang.Object r4 = r4.k(r0)
            D.u0 r4 = (D.u0) r4
            int r3 = m.AbstractC0457g.c(r3)
            switch(r3) {
                case 0: goto L52;
                case 1: goto L4b;
                case 2: goto L48;
                case 3: goto L41;
                case 4: goto L3e;
                case 5: goto L3b;
                case 6: goto L25;
                case 7: goto L1e;
                case 8: goto L1b;
                case 9: goto L18;
                case 10: goto L15;
                default: goto Lf;
            }
        Lf:
            M1.o r3 = new M1.o
            r3.<init>()
            throw r3
        L15:
            v.d r3 = r4.f870b
            goto L54
        L18:
            E0.a r3 = Z.J.f3203a
            goto L54
        L1b:
            v.d r3 = r4.f871c
            goto L54
        L1e:
            v.d r3 = r4.f872d
            v.d r3 = b(r3)
            goto L54
        L25:
            v.d r3 = r4.f872d
            r0 = 0
            float r4 = (float) r0
            v.b r0 = new v.b
            r0.<init>(r4)
            v.b r1 = new v.b
            r1.<init>(r4)
            r4 = 6
            r2 = 0
            v.d r3 = v.C0926d.a(r3, r0, r2, r1, r4)
            goto L54
        L3b:
            v.d r3 = r4.f872d
            goto L54
        L3e:
            v.d r3 = v.AbstractC0927e.f7344a
            goto L54
        L41:
            v.d r3 = r4.f869a
            v.d r3 = b(r3)
            goto L54
        L48:
            v.d r3 = r4.f869a
            goto L54
        L4b:
            v.d r3 = r4.f873e
            v.d r3 = b(r3)
            goto L54
        L52:
            v.d r3 = r4.f873e
        L54:
            return r3
    }

    public static final v.C0926d b(v.C0926d r4) {
            r0 = 0
            float r0 = (float) r0
            v.b r1 = new v.b
            r1.<init>(r0)
            v.b r2 = new v.b
            r2.<init>(r0)
            r0 = 3
            r3 = 0
            v.d r4 = v.C0926d.a(r4, r3, r2, r1, r0)
            return r4
    }
}
