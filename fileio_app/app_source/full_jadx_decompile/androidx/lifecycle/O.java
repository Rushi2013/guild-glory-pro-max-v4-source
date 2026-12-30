package androidx.lifecycle;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class O {

    /* renamed from: a  reason: collision with root package name */
    public final i1.C0370c f3643a;

    public O() {
            r1 = this;
            r1.<init>()
            i1.c r0 = new i1.c
            r0.<init>()
            r1.f3643a = r0
            return
    }

    public final void a(java.lang.String r3, java.lang.AutoCloseable r4) {
            r2 = this;
            i1.c r0 = r2.f3643a
            if (r0 == 0) goto L1f
            boolean r1 = r0.f4220d
            if (r1 == 0) goto Lc
            i1.C0370c.a(r4)
            goto L1f
        Lc:
            i1.d r1 = r0.f4217a
            monitor-enter(r1)
            java.util.LinkedHashMap r0 = r0.f4218b     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r3 = r0.put(r3, r4)     // Catch: java.lang.Throwable -> L1c
            java.lang.AutoCloseable r3 = (java.lang.AutoCloseable) r3     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r1)
            i1.C0370c.a(r3)
            goto L1f
        L1c:
            r3 = move-exception
            monitor-exit(r1)
            throw r3
        L1f:
            return
    }

    public final void b() {
            r4 = this;
            i1.c r0 = r4.f3643a
            if (r0 == 0) goto L4a
            boolean r1 = r0.f4220d
            if (r1 == 0) goto L9
            goto L4a
        L9:
            r1 = 1
            r0.f4220d = r1
            i1.d r1 = r0.f4217a
            monitor-enter(r1)
            java.util.LinkedHashMap r2 = r0.f4218b     // Catch: java.lang.Throwable -> L29
            java.util.Collection r2 = r2.values()     // Catch: java.lang.Throwable -> L29
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L29
        L19:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L29
            if (r3 == 0) goto L2b
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L29
            java.lang.AutoCloseable r3 = (java.lang.AutoCloseable) r3     // Catch: java.lang.Throwable -> L29
            i1.C0370c.a(r3)     // Catch: java.lang.Throwable -> L29
            goto L19
        L29:
            r0 = move-exception
            goto L48
        L2b:
            java.util.LinkedHashSet r2 = r0.f4219c     // Catch: java.lang.Throwable -> L29
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L29
        L31:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L29
            if (r3 == 0) goto L41
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L29
            java.lang.AutoCloseable r3 = (java.lang.AutoCloseable) r3     // Catch: java.lang.Throwable -> L29
            i1.C0370c.a(r3)     // Catch: java.lang.Throwable -> L29
            goto L31
        L41:
            java.util.LinkedHashSet r0 = r0.f4219c     // Catch: java.lang.Throwable -> L29
            r0.clear()     // Catch: java.lang.Throwable -> L29
            monitor-exit(r1)
            goto L4a
        L48:
            monitor-exit(r1)
            throw r0
        L4a:
            return
    }

    public final java.lang.AutoCloseable c(java.lang.String r3) {
            r2 = this;
            i1.c r0 = r2.f3643a
            if (r0 == 0) goto L14
            i1.d r1 = r0.f4217a
            monitor-enter(r1)
            java.util.LinkedHashMap r0 = r0.f4218b     // Catch: java.lang.Throwable -> L11
            java.lang.Object r3 = r0.get(r3)     // Catch: java.lang.Throwable -> L11
            java.lang.AutoCloseable r3 = (java.lang.AutoCloseable) r3     // Catch: java.lang.Throwable -> L11
            monitor-exit(r1)
            goto L15
        L11:
            r3 = move-exception
            monitor-exit(r1)
            throw r3
        L14:
            r3 = 0
        L15:
            return r3
    }
}
