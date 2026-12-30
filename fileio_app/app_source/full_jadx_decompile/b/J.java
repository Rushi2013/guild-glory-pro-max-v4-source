package b;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class J extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: f  reason: collision with root package name */
    public static final b.J f3708f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final b.J f3709g = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f3710e;

    static {
            b.J r0 = new b.J
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            b.J.f3708f = r0
            b.J r0 = new b.J
            r1 = 1
            r2 = 1
            r0.<init>(r1, r2)
            b.J.f3709g = r0
            return
    }

    public /* synthetic */ J(int r1, int r2) {
            r0 = this;
            r0.f3710e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f3710e
            switch(r0) {
                case 0: goto L1c;
                default: goto L5;
            }
        L5:
            android.view.View r2 = (android.view.View) r2
            java.lang.String r0 = "it"
            D1.i.e(r2, r0)
            r0 = 2131034196(0x7f050054, float:1.7678903E38)
            java.lang.Object r2 = r2.getTag(r0)
            boolean r0 = r2 instanceof b.H
            if (r0 == 0) goto L1a
            b.H r2 = (b.H) r2
            goto L1b
        L1a:
            r2 = 0
        L1b:
            return r2
        L1c:
            android.view.View r2 = (android.view.View) r2
            java.lang.String r0 = "it"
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
