package G;
/* renamed from: G.p0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0114p0 {

    /* renamed from: a  reason: collision with root package name */
    public final G.U f1537a;

    public AbstractC0114p0(kotlin.jvm.functions.Function0 r2) {
            r1 = this;
            r1.<init>()
            G.U r0 = new G.U
            r0.<init>(r2)
            r1.f1537a = r0
            return
    }

    public abstract G.C0116q0 a(java.lang.Object r1);

    public G.V0 b() {
            r1 = this;
            G.U r0 = r1.f1537a
            return r0
    }

    public final G.V0 c(G.C0116q0 r4, G.V0 r5) {
            r3 = this;
            boolean r0 = r5 instanceof G.J
            r1 = 0
            if (r0 == 0) goto L16
            boolean r0 = r4.f1541d
            if (r0 == 0) goto L42
            r1 = r5
            G.J r1 = (G.J) r1
            G.j0 r5 = r1.f1373a
            java.lang.Object r0 = r4.a()
            r5.setValue(r0)
            goto L42
        L16:
            boolean r0 = r5 instanceof G.U0
            if (r0 == 0) goto L36
            boolean r0 = r4.f1539b
            if (r0 != 0) goto L22
            java.lang.Object r0 = r4.f1542e
            if (r0 == 0) goto L42
        L22:
            boolean r0 = r4.f1541d
            if (r0 != 0) goto L42
            java.lang.Object r0 = r4.a()
            G.U0 r5 = (G.U0) r5
            java.lang.Object r2 = r5.f1423a
            boolean r0 = D1.i.a(r0, r2)
            if (r0 == 0) goto L42
            r1 = r5
            goto L42
        L36:
            boolean r0 = r5 instanceof G.A
            if (r0 == 0) goto L42
            r4.getClass()
            G.A r5 = (G.A) r5
            r5.getClass()
        L42:
            if (r1 != 0) goto L65
            boolean r5 = r4.f1541d
            if (r5 == 0) goto L5b
            G.J r5 = new G.J
            G.M0 r0 = r4.f1540c
            if (r0 != 0) goto L50
            G.W r0 = G.W.f1429i
        L50:
            java.lang.Object r4 = r4.f1542e
            G.j0 r4 = G.C0089d.J(r4, r0)
            r5.<init>(r4)
        L59:
            r1 = r5
            goto L65
        L5b:
            G.U0 r5 = new G.U0
            java.lang.Object r4 = r4.a()
            r5.<init>(r4)
            goto L59
        L65:
            return r1
    }
}
