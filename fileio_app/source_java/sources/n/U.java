package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class U {

    /* renamed from: a  reason: collision with root package name */
    public static final x0.s f4985a = null;

    static {
            x0.s r0 = new x0.s
            java.lang.String r1 = "MagnifierPositionInRoot"
            r0.<init>(r1)
            n.U.f4985a = r0
            return
    }

    public static boolean a() {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r0 < r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }
}
