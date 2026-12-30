package b;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class B implements android.window.OnBackAnimationCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f3689a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f3690b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function0 f3691c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function0 f3692d;

    public B(kotlin.jvm.functions.Function1 r1, kotlin.jvm.functions.Function1 r2, kotlin.jvm.functions.Function0 r3, kotlin.jvm.functions.Function0 r4) {
            r0 = this;
            r0.<init>()
            r0.f3689a = r1
            r0.f3690b = r2
            r0.f3691c = r3
            r0.f3692d = r4
            return
    }

    public final void onBackCancelled() {
            r1 = this;
            kotlin.jvm.functions.Function0 r0 = r1.f3692d
            r0.invoke()
            return
    }

    public final void onBackInvoked() {
            r1 = this;
            kotlin.jvm.functions.Function0 r0 = r1.f3691c
            r0.invoke()
            return
    }

    public final void onBackProgressed(android.window.BackEvent r3) {
            r2 = this;
            java.lang.String r0 = "backEvent"
            D1.i.e(r3, r0)
            kotlin.jvm.functions.Function1 r0 = r2.f3690b
            b.b r1 = new b.b
            r1.<init>(r3)
            r0.invoke(r1)
            return
    }

    public final void onBackStarted(android.window.BackEvent r3) {
            r2 = this;
            java.lang.String r0 = "backEvent"
            D1.i.e(r3, r0)
            kotlin.jvm.functions.Function1 r0 = r2.f3689a
            b.b r1 = new b.b
            r1.<init>(r3)
            r0.invoke(r1)
            return
    }
}
