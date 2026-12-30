package androidx.lifecycle;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class ProcessLifecycleInitializer implements l1.InterfaceC0448b {
    public ProcessLifecycleInitializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // l1.InterfaceC0448b
    public final java.util.List a() {
            r1 = this;
            s1.t r0 = s1.t.f7169d
            return r0
    }

    @Override // l1.InterfaceC0448b
    public final java.lang.Object b(android.content.Context r5) {
            r4 = this;
            java.lang.String r0 = "context"
            D1.i.e(r5, r0)
            l1.a r0 = l1.C0447a.c(r5)
            java.lang.String r1 = "getInstance(context)"
            D1.i.d(r0, r1)
            java.util.HashSet r0 = r0.f4638b
            java.lang.Class<androidx.lifecycle.ProcessLifecycleInitializer> r1 = androidx.lifecycle.ProcessLifecycleInitializer.class
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L5a
            java.util.concurrent.atomic.AtomicBoolean r0 = androidx.lifecycle.r.f3673a
            r1 = 1
            boolean r0 = r0.getAndSet(r1)
            java.lang.String r1 = "null cannot be cast to non-null type android.app.Application"
            if (r0 == 0) goto L24
            goto L35
        L24:
            android.content.Context r0 = r5.getApplicationContext()
            D1.i.c(r0, r1)
            android.app.Application r0 = (android.app.Application) r0
            androidx.lifecycle.q r2 = new androidx.lifecycle.q
            r2.<init>()
            r0.registerActivityLifecycleCallbacks(r2)
        L35:
            androidx.lifecycle.B r0 = androidx.lifecycle.B.f3605l
            r0.getClass()
            android.os.Handler r2 = new android.os.Handler
            r2.<init>()
            r0.f3610h = r2
            androidx.lifecycle.w r2 = r0.f3611i
            androidx.lifecycle.n r3 = androidx.lifecycle.EnumC0254n.ON_CREATE
            r2.e(r3)
            android.content.Context r5 = r5.getApplicationContext()
            D1.i.c(r5, r1)
            android.app.Application r5 = (android.app.Application) r5
            androidx.lifecycle.A r1 = new androidx.lifecycle.A
            r1.<init>(r0)
            r5.registerActivityLifecycleCallbacks(r1)
            return r0
        L5a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml"
            r5.<init>(r0)
            throw r5
    }
}
