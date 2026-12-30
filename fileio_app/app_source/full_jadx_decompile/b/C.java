package b;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C {

    /* renamed from: a  reason: collision with root package name */
    public static final b.C f3693a = null;

    static {
            b.C r0 = new b.C
            r0.<init>()
            b.C.f3693a = r0
            return
    }

    public final android.window.OnBackInvokedCallback a(kotlin.jvm.functions.Function1<? super b.C0263b, r1.C0871m> r2, kotlin.jvm.functions.Function1<? super b.C0263b, r1.C0871m> r3, kotlin.jvm.functions.Function0<r1.C0871m> r4, kotlin.jvm.functions.Function0<r1.C0871m> r5) {
            r1 = this;
            java.lang.String r0 = "onBackStarted"
            D1.i.e(r2, r0)
            java.lang.String r0 = "onBackProgressed"
            D1.i.e(r3, r0)
            java.lang.String r0 = "onBackInvoked"
            D1.i.e(r4, r0)
            java.lang.String r0 = "onBackCancelled"
            D1.i.e(r5, r0)
            b.B r0 = new b.B
            r0.<init>(r2, r3, r4, r5)
            return r0
    }
}
