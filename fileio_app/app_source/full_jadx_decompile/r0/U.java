package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class U implements android.content.ComponentCallbacks2 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ v0.C0929b f6712d;

    public U(v0.C0929b r1) {
            r0 = this;
            r0.<init>()
            r0.f6712d = r1
            return
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(android.content.res.Configuration r2) {
            r1 = this;
            v0.b r2 = r1.f6712d
            monitor-enter(r2)
            j.r r0 = r2.f7346a     // Catch: java.lang.Throwable -> La
            r0.a()     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)
            return
        La:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
            r2 = this;
            v0.b r0 = r2.f6712d
            monitor-enter(r0)
            j.r r1 = r0.f7346a     // Catch: java.lang.Throwable -> La
            r1.a()     // Catch: java.lang.Throwable -> La
            monitor-exit(r0)
            return
        La:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int r2) {
            r1 = this;
            v0.b r2 = r1.f6712d
            monitor-enter(r2)
            j.r r0 = r2.f7346a     // Catch: java.lang.Throwable -> La
            r0.a()     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)
            return
        La:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
    }
}
