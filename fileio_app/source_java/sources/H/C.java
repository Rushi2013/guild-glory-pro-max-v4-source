package H;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class C {

    /* renamed from: a  reason: collision with root package name */
    public final int f1662a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1663b;

    public C(int r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f1662a = r1
            r0.f1663b = r2
            return
    }

    public /* synthetic */ C(int r3, int r4, int r5) {
            r2 = this;
            r0 = r5 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r3 = r1
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lb
            r4 = r1
        Lb:
            r2.<init>(r3, r4)
            return
    }

    public abstract void a(A.C0019p r1, F0.n r2, G.H0 r3, G.C0120t r4);

    public java.lang.String b(int r3) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IntParameter("
            r0.<init>(r1)
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    public java.lang.String c(int r3) {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ObjectParameter("
            r0.<init>(r1)
            r0.append(r3)
            r3 = 41
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.Class r0 = r1.getClass()
            D1.e r0 = D1.u.a(r0)
            java.lang.String r0 = r0.b()
            if (r0 != 0) goto L10
            java.lang.String r0 = ""
        L10:
            return r0
    }
}
