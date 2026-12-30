package b;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class l implements java.lang.Runnable {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f3728d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f3729e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f3730f;

    public /* synthetic */ l(b.n r1, int r2, E0.a r3) {
            r0 = this;
            r3 = 0
            r0.f3728d = r3
            r0.<init>()
            r0.f3730f = r1
            r0.f3729e = r2
            return
    }

    public /* synthetic */ l(java.util.function.IntConsumer r2, int r3) {
            r1 = this;
            r0 = 1
            r1.f3728d = r0
            r1.<init>()
            r1.f3730f = r2
            r1.f3729e = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            int r0 = r5.f3728d
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r5.f3730f
            java.util.function.IntConsumer r0 = (java.util.function.IntConsumer) r0
            int r1 = r5.f3729e
            r0.accept(r1)
            return
        Lf:
            java.lang.Object r0 = r5.f3730f
            b.n r0 = (b.n) r0
            java.lang.String r1 = "this$0"
            D1.i.e(r0, r1)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.util.LinkedHashMap r2 = r0.f3990a
            int r3 = r5.f3729e
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r2 = r2.get(r3)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L2b
            goto L5a
        L2b:
            java.util.LinkedHashMap r3 = r0.f3994e
            java.lang.Object r3 = r3.get(r2)
            e.f r3 = (e.C0311f) r3
            if (r3 == 0) goto L38
            e.c r4 = r3.f3982a
            goto L39
        L38:
            r4 = 0
        L39:
            if (r4 != 0) goto L46
            android.os.Bundle r3 = r0.f3996g
            r3.remove(r2)
            java.util.LinkedHashMap r0 = r0.f3995f
            r0.put(r2, r1)
            goto L5a
        L46:
            e.c r3 = r3.f3982a
            java.lang.String r4 = "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>"
            D1.i.c(r3, r4)
            java.util.ArrayList r0 = r0.f3993d
            boolean r0 = r0.remove(r2)
            if (r0 == 0) goto L5a
            Q.h r3 = (Q.h) r3
            r3.b(r1)
        L5a:
            return
    }
}
