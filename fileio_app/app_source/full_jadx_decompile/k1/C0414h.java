package k1;
/* renamed from: k1.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0414h extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: f  reason: collision with root package name */
    public static final k1.C0414h f4510f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final k1.C0414h f4511g = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f4512e;

    static {
            k1.h r0 = new k1.h
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            k1.C0414h.f4510f = r0
            k1.h r0 = new k1.h
            r1 = 1
            r2 = 1
            r0.<init>(r1, r2)
            k1.C0414h.f4511g = r0
            return
    }

    public /* synthetic */ C0414h(int r1, int r2) {
            r0 = this;
            r0.f4512e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f4512e
            switch(r0) {
                case 0: goto L1c;
                default: goto L5;
            }
        L5:
            android.view.View r2 = (android.view.View) r2
            java.lang.String r0 = "view"
            D1.i.e(r2, r0)
            r0 = 2131034197(0x7f050055, float:1.7678905E38)
            java.lang.Object r2 = r2.getTag(r0)
            boolean r0 = r2 instanceof k1.InterfaceC0413g
            if (r0 == 0) goto L1a
            k1.g r2 = (k1.InterfaceC0413g) r2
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
    }
}
