package O0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class p implements android.window.OnBackInvokedCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2352a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function0 f2353b;

    public /* synthetic */ p(kotlin.jvm.functions.Function0 r1, int r2) {
            r0 = this;
            r0.f2352a = r2
            r0.f2353b = r1
            r0.<init>()
            return
    }

    public final void onBackInvoked() {
            r2 = this;
            int r0 = r2.f2352a
            switch(r0) {
                case 0: goto L10;
                default: goto L5;
            }
        L5:
            kotlin.jvm.functions.Function0 r0 = r2.f2353b
            java.lang.String r1 = "$onBackInvoked"
            D1.i.e(r0, r1)
            r0.invoke()
            return
        L10:
            kotlin.jvm.functions.Function0 r0 = r2.f2353b
            if (r0 == 0) goto L17
            r0.invoke()
        L17:
            return
    }
}
