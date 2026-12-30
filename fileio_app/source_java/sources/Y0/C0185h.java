package Y0;
/* renamed from: Y0.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0185h {

    /* renamed from: a  reason: collision with root package name */
    public final b.RunnableC0265d f3165a;

    /* renamed from: b  reason: collision with root package name */
    public final java.util.concurrent.CopyOnWriteArrayList f3166b;

    /* renamed from: c  reason: collision with root package name */
    public final java.util.HashMap f3167c;

    public C0185h(b.RunnableC0265d r2) {
            r1 = this;
            r1.<init>()
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            r1.f3166b = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f3167c = r0
            r1.f3165a = r2
            return
    }

    public final void a() {
            r4 = this;
            java.util.concurrent.CopyOnWriteArrayList r0 = r4.f3166b
            r1 = 0
            r0.remove(r1)
            java.util.HashMap r0 = r4.f3167c
            java.lang.Object r0 = r0.remove(r1)
            Y0.g r0 = (Y0.C0184g) r0
            if (r0 == 0) goto L19
            androidx.lifecycle.p r2 = r0.f3163a
            androidx.lifecycle.s r3 = r0.f3164b
            r2.b(r3)
            r0.f3164b = r1
        L19:
            b.d r0 = r4.f3165a
            r0.run()
            return
    }
}
