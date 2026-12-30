package Y0;
/* renamed from: Y0.w  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0199w extends D1.g implements kotlin.jvm.functions.Function1 {

    /* renamed from: l  reason: collision with root package name */
    public static final Y0.C0199w f3182l = null;

    static {
            Y0.w r6 = new Y0.w
            java.lang.String r4 = "getParent()Landroid/view/ViewParent;"
            r5 = 0
            r1 = 1
            java.lang.Class<android.view.ViewParent> r2 = android.view.ViewParent.class
            java.lang.String r3 = "getParent"
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            Y0.C0199w.f3182l = r6
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r1) {
            r0 = this;
            android.view.ViewParent r1 = (android.view.ViewParent) r1
            android.view.ViewParent r1 = r1.getParent()
            return r1
    }
}
