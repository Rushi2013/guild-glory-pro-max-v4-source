package Y0;
/* renamed from: Y0.u  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0197u {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f3180a = 0;

    static {
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            return
    }

    public static void a(android.view.View r3, r.RunnableC0784B r4) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            r2 = 0
            if (r0 < r1) goto L12
            if (r4 == 0) goto Le
            Y0.B r2 = new Y0.B
            r2.<init>(r4)
        Le:
            A0.l.l(r3, r2)
            goto L36
        L12:
            android.view.animation.PathInterpolator r0 = Y0.A.f3112d
            r0 = 2131034182(0x7f050046, float:1.7678874E38)
            java.lang.Object r0 = r3.getTag(r0)
            r1 = 2131034190(0x7f05004e, float:1.767889E38)
            if (r4 != 0) goto L29
            r3.setTag(r1, r2)
            if (r0 != 0) goto L36
            r3.setOnApplyWindowInsetsListener(r2)
            goto L36
        L29:
            Y0.z r2 = new Y0.z
            r2.<init>(r3, r4)
            r3.setTag(r1, r2)
            if (r0 != 0) goto L36
            r3.setOnApplyWindowInsetsListener(r2)
        L36:
            return
    }
}
