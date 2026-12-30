package b;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class o extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f3736e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ com.guild.glory.updated.dbs3.MainActivity f3737f;

    public /* synthetic */ o(com.guild.glory.updated.dbs3.MainActivity r1, int r2) {
            r0 = this;
            r0.f3736e = r2
            r0.f3737f = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r5 = this;
            int r0 = r5.f3736e
            switch(r0) {
                case 0: goto L57;
                case 1: goto L4f;
                case 2: goto L3d;
                default: goto L5;
            }
        L5:
            b.F r0 = new b.F
            b.d r1 = new b.d
            com.guild.glory.updated.dbs3.MainActivity r2 = r5.f3737f
            r3 = 1
            r1.<init>(r2, r3)
            r0.<init>(r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 33
            if (r1 < r3) goto L3c
            android.os.Looper r1 = android.os.Looper.myLooper()
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L39
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            r1.<init>(r3)
            U.a r3 = new U.a
            r4 = 1
            r3.<init>(r2, r4, r0)
            r1.post(r3)
            goto L3c
        L39:
            b.p.access$addObserverForBackInvoker(r2, r0)
        L3c:
            return r0
        L3d:
            b.w r0 = new b.w
            com.guild.glory.updated.dbs3.MainActivity r1 = r5.f3737f
            b.j r2 = b.p.access$getReportFullyDrawnExecutor$p(r1)
            b.o r3 = new b.o
            r4 = 1
            r3.<init>(r1, r4)
            r0.<init>(r2, r3)
            return r0
        L4f:
            com.guild.glory.updated.dbs3.MainActivity r0 = r5.f3737f
            r0.reportFullyDrawn()
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L57:
            androidx.lifecycle.M r0 = new androidx.lifecycle.M
            com.guild.glory.updated.dbs3.MainActivity r1 = r5.f3737f
            android.app.Application r2 = r1.getApplication()
            android.content.Intent r3 = r1.getIntent()
            if (r3 == 0) goto L6e
            android.content.Intent r3 = r1.getIntent()
            android.os.Bundle r3 = r3.getExtras()
            goto L6f
        L6e:
            r3 = 0
        L6f:
            r0.<init>(r2, r1, r3)
            return r0
    }
}
