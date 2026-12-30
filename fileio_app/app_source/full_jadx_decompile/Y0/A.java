package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class A extends Y0.D {

    /* renamed from: d  reason: collision with root package name */
    public static final android.view.animation.PathInterpolator f3112d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final e1.animation.InterpolatorC0317a f3113e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final android.view.animation.DecelerateInterpolator f3114f = null;

    static {
            android.view.animation.PathInterpolator r0 = new android.view.animation.PathInterpolator
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 0
            r3 = 1066192077(0x3f8ccccd, float:1.1)
            r0.<init>(r2, r3, r2, r1)
            Y0.A.f3112d = r0
            e1.a r0 = new e1.a
            float[] r1 = e1.animation.InterpolatorC0317a.f4001c
            r0.<init>(r1)
            Y0.A.f3113e = r0
            android.view.animation.DecelerateInterpolator r0 = new android.view.animation.DecelerateInterpolator
            r0.<init>()
            Y0.A.f3114f = r0
            return
    }

    public static void d(Y0.E r2, android.view.View r3) {
            r.B r0 = i(r3)
            if (r0 == 0) goto Le
            r0.b(r2)
            int r0 = r0.f6422e
            if (r0 != 0) goto Le
            return
        Le:
            boolean r0 = r3 instanceof android.view.ViewGroup
            if (r0 == 0) goto L25
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            r0 = 0
        L15:
            int r1 = r3.getChildCount()
            if (r0 >= r1) goto L25
            android.view.View r1 = r3.getChildAt(r0)
            d(r2, r1)
            int r0 = r0 + 1
            goto L15
        L25:
            return
    }

    public static void e(android.view.View r2, android.view.WindowInsets r3, boolean r4) {
            r.B r0 = i(r2)
            r1 = 0
            if (r0 == 0) goto L16
            r0.f6421d = r3
            if (r4 != 0) goto L16
            r4 = 1
            r0.f6424g = r4
            r0.f6425h = r4
            int r0 = r0.f6422e
            if (r0 != 0) goto L15
            goto L16
        L15:
            r4 = r1
        L16:
            boolean r0 = r2 instanceof android.view.ViewGroup
            if (r0 == 0) goto L2c
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
        L1c:
            int r0 = r2.getChildCount()
            if (r1 >= r0) goto L2c
            android.view.View r0 = r2.getChildAt(r1)
            e(r0, r3, r4)
            int r1 = r1 + 1
            goto L1c
        L2c:
            return
    }

    public static void f(android.view.View r2, Y0.S r3) {
            r.B r0 = i(r2)
            if (r0 == 0) goto L16
            r.U r1 = r0.f6423f
            r.U.a(r1, r3)
            boolean r1 = r1.f6484r
            if (r1 == 0) goto L11
            Y0.S r3 = Y0.S.f3148b
        L11:
            int r0 = r0.f6422e
            if (r0 != 0) goto L16
            return
        L16:
            boolean r0 = r2 instanceof android.view.ViewGroup
            if (r0 == 0) goto L2d
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r0 = 0
        L1d:
            int r1 = r2.getChildCount()
            if (r0 >= r1) goto L2d
            android.view.View r1 = r2.getChildAt(r0)
            f(r1, r3)
            int r0 = r0 + 1
            goto L1d
        L2d:
            return
    }

    public static void g(android.view.View r2) {
            r.B r0 = i(r2)
            r1 = 0
            if (r0 == 0) goto Le
            r0.f6424g = r1
            int r0 = r0.f6422e
            if (r0 != 0) goto Le
            return
        Le:
            boolean r0 = r2 instanceof android.view.ViewGroup
            if (r0 == 0) goto L24
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
        L14:
            int r0 = r2.getChildCount()
            if (r1 >= r0) goto L24
            android.view.View r0 = r2.getChildAt(r1)
            g(r0)
            int r1 = r1 + 1
            goto L14
        L24:
            return
    }

    public static android.view.WindowInsets h(android.view.View r1, android.view.WindowInsets r2) {
            r0 = 2131034182(0x7f050046, float:1.7678874E38)
            java.lang.Object r0 = r1.getTag(r0)
            if (r0 == 0) goto La
            return r2
        La:
            android.view.WindowInsets r1 = r1.onApplyWindowInsets(r2)
            return r1
    }

    public static r.RunnableC0784B i(android.view.View r1) {
            r0 = 2131034190(0x7f05004e, float:1.767889E38)
            java.lang.Object r1 = r1.getTag(r0)
            boolean r0 = r1 instanceof Y0.z
            if (r0 == 0) goto L10
            Y0.z r1 = (Y0.z) r1
            r.B r1 = r1.f3190a
            goto L11
        L10:
            r1 = 0
        L11:
            return r1
    }
}
