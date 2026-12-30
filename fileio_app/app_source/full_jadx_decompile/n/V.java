package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public enum V extends java.lang.Enum {

    /* renamed from: d  reason: collision with root package name */
    public static final n.V f4986d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final n.V f4987e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ n.V[] f4988f = null;

    static {
            n.V r0 = new n.V
            java.lang.String r1 = "Default"
            r2 = 0
            r0.<init>(r1, r2)
            n.V.f4986d = r0
            n.V r1 = new n.V
            java.lang.String r2 = "UserInput"
            r3 = 1
            r1.<init>(r2, r3)
            n.V.f4987e = r1
            n.V r2 = new n.V
            java.lang.String r3 = "PreventUserInput"
            r4 = 2
            r2.<init>(r3, r4)
            n.V[] r0 = new n.V[]{r0, r1, r2}
            n.V.f4988f = r0
            return
    }

    public static n.V valueOf(java.lang.String r1) {
            java.lang.Class<n.V> r0 = n.V.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            n.V r1 = (n.V) r1
            return r1
    }

    public static n.V[] values() {
            n.V[] r0 = n.V.f4988f
            java.lang.Object r0 = r0.clone()
            n.V[] r0 = (n.V[]) r0
            return r0
    }
}
