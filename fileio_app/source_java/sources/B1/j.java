package B1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public enum j extends java.lang.Enum {

    /* renamed from: d  reason: collision with root package name */
    public static final B1.j f317d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ B1.j[] f318e = null;

    static {
            B1.j r0 = new B1.j
            java.lang.String r1 = "TOP_DOWN"
            r2 = 0
            r0.<init>(r1, r2)
            B1.j r1 = new B1.j
            java.lang.String r2 = "BOTTOM_UP"
            r3 = 1
            r1.<init>(r2, r3)
            B1.j.f317d = r1
            B1.j[] r0 = new B1.j[]{r0, r1}
            B1.j.f318e = r0
            return
    }

    public static B1.j valueOf(java.lang.String r1) {
            java.lang.Class<B1.j> r0 = B1.j.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            B1.j r1 = (B1.j) r1
            return r1
    }

    public static B1.j[] values() {
            B1.j[] r0 = B1.j.f318e
            java.lang.Object r0 = r0.clone()
            B1.j[] r0 = (B1.j[]) r0
            return r0
    }
}
