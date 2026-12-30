package G;
/* renamed from: G.q0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0116q0 {

    /* renamed from: a  reason: collision with root package name */
    public final G.AbstractC0114p0 f1538a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f1539b;

    /* renamed from: c  reason: collision with root package name */
    public final G.M0 f1540c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f1541d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Object f1542e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1543f;

    public C0116q0(G.AbstractC0114p0 r1, java.lang.Object r2, boolean r3, G.M0 r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f1538a = r1
            r0.f1539b = r3
            r0.f1540c = r4
            r0.f1541d = r5
            r0.f1542e = r2
            r1 = 1
            r0.f1543f = r1
            return
    }

    public final java.lang.Object a() {
            r2 = this;
            boolean r0 = r2.f1539b
            r1 = 0
            if (r0 == 0) goto L6
            goto Lb
        L6:
            java.lang.Object r0 = r2.f1542e
            if (r0 == 0) goto Lc
            r1 = r0
        Lb:
            return r1
        Lc:
            java.lang.String r0 = "Unexpected form of a provided value"
            G.C0089d.v(r0)
            throw r1
    }
}
