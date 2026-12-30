package G1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c extends G1.a {

    /* renamed from: f  reason: collision with root package name */
    public final G1.b f1657f;

    public c() {
            r2 = this;
            r2.<init>()
            G1.b r0 = new G1.b
            r1 = 0
            r0.<init>(r1)
            r2.f1657f = r0
            return
    }

    @Override // G1.a
    public final java.util.Random a() {
            r2 = this;
            G1.b r0 = r2.f1657f
            java.lang.Object r0 = r0.get()
            java.lang.String r1 = "get(...)"
            D1.i.d(r0, r1)
            java.util.Random r0 = (java.util.Random) r0
            return r0
    }
}
