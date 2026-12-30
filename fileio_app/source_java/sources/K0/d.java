package K0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public static final float f1820a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    public static final float f1821b = 0.0f;

    /* renamed from: c  reason: collision with root package name */
    public static final float f1822c = 0.0f;

    static {
            r0 = 0
            a(r0)
            r0 = 1056964608(0x3f000000, float:0.5)
            a(r0)
            K0.d.f1820a = r0
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            a(r0)
            K0.d.f1821b = r0
            r0 = 1065353216(0x3f800000, float:1.0)
            a(r0)
            K0.d.f1822c = r0
            return
    }

    public static void a(float r1) {
            r0 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto Lc
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto Lc
            goto L12
        Lc:
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 != 0) goto L13
        L12:
            return
        L13:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "topRatio should be in [0..1] range or -1"
            r1.<init>(r0)
            throw r1
    }
}
