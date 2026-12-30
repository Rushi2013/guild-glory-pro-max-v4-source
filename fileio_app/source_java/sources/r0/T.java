package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class T implements android.content.ComponentCallbacks2 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ android.content.res.Configuration f6710d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ v0.C0928a f6711e;

    public T(android.content.res.Configuration r1, v0.C0928a r2) {
            r0 = this;
            r0.<init>()
            r0.f6710d = r1
            r0.f6711e = r2
            return
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(android.content.res.Configuration r4) {
            r3 = this;
            android.content.res.Configuration r0 = r3.f6710d
            r0.updateFrom(r4)
            v0.a r1 = r3.f6711e
            java.util.HashMap r1 = r1.f7345a
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L11:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L33
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r2 = r2.getValue()
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            java.lang.Object r2 = r2.get()
            if (r2 != 0) goto L2d
            r1.remove()
            goto L11
        L2d:
            java.lang.ClassCastException r4 = new java.lang.ClassCastException
            r4.<init>()
            throw r4
        L33:
            r0.setTo(r4)
            return
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
            r1 = this;
            v0.a r0 = r1.f6711e
            java.util.HashMap r0 = r0.f7345a
            r0.clear()
            return
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int r1) {
            r0 = this;
            v0.a r1 = r0.f6711e
            java.util.HashMap r1 = r1.f7345a
            r1.clear()
            return
    }
}
