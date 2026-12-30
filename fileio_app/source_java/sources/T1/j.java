package T1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j extends T1.h {

    /* renamed from: f  reason: collision with root package name */
    public final java.lang.Runnable f2934f;

    public j(java.lang.Runnable r1, long r2, T1.i r4) {
            r0 = this;
            r0.<init>(r2, r4)
            r0.f2934f = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            java.lang.Runnable r0 = r2.f2934f     // Catch: java.lang.Throwable -> Lb
            r0.run()     // Catch: java.lang.Throwable -> Lb
            T1.i r0 = r2.f2932e
            r0.getClass()
            return
        Lb:
            r0 = move-exception
            T1.i r1 = r2.f2932e
            r1.getClass()
            throw r0
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Task["
            r0.<init>(r1)
            java.lang.Runnable r1 = r4.f2934f
            java.lang.Class r2 = r1.getClass()
            java.lang.String r2 = r2.getSimpleName()
            r0.append(r2)
            r2 = 64
            r0.append(r2)
            java.lang.String r1 = M1.AbstractC0157x.h(r1)
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            long r2 = r4.f2931d
            r0.append(r2)
            r0.append(r1)
            T1.i r1 = r4.f2932e
            r0.append(r1)
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
