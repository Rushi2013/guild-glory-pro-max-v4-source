package r1;
/* renamed from: r1.e  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public enum EnumC0863e extends java.lang.Enum {

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ r1.EnumC0863e[] f7010d = null;

    static {
            r1.e r0 = new r1.e
            java.lang.String r1 = "SYNCHRONIZED"
            r2 = 0
            r0.<init>(r1, r2)
            r1.e r1 = new r1.e
            java.lang.String r2 = "PUBLICATION"
            r3 = 1
            r1.<init>(r2, r3)
            r1.e r2 = new r1.e
            java.lang.String r3 = "NONE"
            r4 = 2
            r2.<init>(r3, r4)
            r1.e[] r0 = new r1.EnumC0863e[]{r0, r1, r2}
            r1.EnumC0863e.f7010d = r0
            return
    }

    public static r1.EnumC0863e valueOf(java.lang.String r1) {
            java.lang.Class<r1.e> r0 = r1.EnumC0863e.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            r1.e r1 = (r1.EnumC0863e) r1
            return r1
    }

    public static r1.EnumC0863e[] values() {
            r1.e[] r0 = r1.EnumC0863e.f7010d
            java.lang.Object r0 = r0.clone()
            r1.e[] r0 = (r1.EnumC0863e[]) r0
            return r0
    }
}
