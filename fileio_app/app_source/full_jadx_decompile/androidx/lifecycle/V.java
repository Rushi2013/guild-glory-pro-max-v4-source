package androidx.lifecycle;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class V extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: f  reason: collision with root package name */
    public static final androidx.lifecycle.V f3649f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final androidx.lifecycle.V f3650g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final androidx.lifecycle.V f3651h = null;

    /* renamed from: i  reason: collision with root package name */
    public static final androidx.lifecycle.V f3652i = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f3653e;

    static {
            androidx.lifecycle.V r0 = new androidx.lifecycle.V
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            androidx.lifecycle.V.f3649f = r0
            androidx.lifecycle.V r0 = new androidx.lifecycle.V
            r1 = 1
            r2 = 1
            r0.<init>(r1, r2)
            androidx.lifecycle.V.f3650g = r0
            androidx.lifecycle.V r0 = new androidx.lifecycle.V
            r1 = 1
            r2 = 2
            r0.<init>(r1, r2)
            androidx.lifecycle.V.f3651h = r0
            androidx.lifecycle.V r0 = new androidx.lifecycle.V
            r1 = 1
            r2 = 3
            r0.<init>(r1, r2)
            androidx.lifecycle.V.f3652i = r0
            return
    }

    public /* synthetic */ V(int r1, int r2) {
            r0 = this;
            r0.f3653e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f3653e
            switch(r0) {
                case 0: goto L47;
                case 1: goto L30;
                case 2: goto L1c;
                default: goto L5;
            }
        L5:
            android.view.View r2 = (android.view.View) r2
            java.lang.String r0 = "view"
            D1.i.e(r2, r0)
            r0 = 2131034198(0x7f050056, float:1.7678907E38)
            java.lang.Object r2 = r2.getTag(r0)
            boolean r0 = r2 instanceof androidx.lifecycle.U
            if (r0 == 0) goto L1a
            androidx.lifecycle.U r2 = (androidx.lifecycle.U) r2
            goto L1b
        L1a:
            r2 = 0
        L1b:
            return r2
        L1c:
            android.view.View r2 = (android.view.View) r2
            java.lang.String r0 = "view"
            D1.i.e(r2, r0)
            android.view.ViewParent r2 = r2.getParent()
            boolean r0 = r2 instanceof android.view.View
            if (r0 == 0) goto L2e
            android.view.View r2 = (android.view.View) r2
            goto L2f
        L2e:
            r2 = 0
        L2f:
            return r2
        L30:
            android.view.View r2 = (android.view.View) r2
            java.lang.String r0 = "viewParent"
            D1.i.e(r2, r0)
            r0 = 2131034195(0x7f050053, float:1.76789E38)
            java.lang.Object r2 = r2.getTag(r0)
            boolean r0 = r2 instanceof androidx.lifecycle.InterfaceC0260u
            if (r0 == 0) goto L45
            androidx.lifecycle.u r2 = (androidx.lifecycle.InterfaceC0260u) r2
            goto L46
        L45:
            r2 = 0
        L46:
            return r2
        L47:
            android.view.View r2 = (android.view.View) r2
            java.lang.String r0 = "currentView"
            D1.i.e(r2, r0)
            android.view.ViewParent r2 = r2.getParent()
            boolean r0 = r2 instanceof android.view.View
            if (r0 == 0) goto L59
            android.view.View r2 = (android.view.View) r2
            goto L5a
        L59:
            r2 = 0
        L5a:
            return r2
    }
}
