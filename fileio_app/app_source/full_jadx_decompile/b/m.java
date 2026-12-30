package b;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class m implements java.lang.Runnable {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f3731d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f3732e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3733f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f3734g;

    public /* synthetic */ m(java.lang.Object r1, int r2, java.io.Serializable r3, int r4) {
            r0 = this;
            r0.f3731d = r4
            r0.f3733f = r1
            r0.f3732e = r2
            r0.f3734g = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f3731d
            switch(r0) {
                case 0: goto L13;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f3733f
            j1.a r0 = (j1.C0385a) r0
            j1.d r0 = r0.f4362b
            int r1 = r4.f3732e
            java.io.Serializable r2 = r4.f3734g
            r0.c(r1, r2)
            return
        L13:
            java.lang.String r0 = "this$0"
            java.lang.Object r1 = r4.f3733f
            b.n r1 = (b.n) r1
            D1.i.e(r1, r0)
            java.lang.String r0 = "$e"
            java.io.Serializable r2 = r4.f3734g
            android.content.IntentSender$SendIntentException r2 = (android.content.IntentSender.SendIntentException) r2
            D1.i.e(r2, r0)
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            java.lang.String r3 = "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST"
            android.content.Intent r0 = r0.setAction(r3)
            java.lang.String r3 = "androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION"
            android.content.Intent r0 = r0.putExtra(r3, r2)
            r2 = 0
            int r3 = r4.f3732e
            r1.a(r3, r2, r0)
            return
    }
}
