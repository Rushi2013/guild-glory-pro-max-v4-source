package androidx.emoji2.text;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class EmojiCompatInitializer implements l1.InterfaceC0448b {
    public EmojiCompatInitializer() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // l1.InterfaceC0448b
    public final java.util.List a() {
            r1 = this;
            java.lang.Class<androidx.lifecycle.ProcessLifecycleInitializer> r0 = androidx.lifecycle.ProcessLifecycleInitializer.class
            java.util.List r0 = java.util.Collections.singletonList(r0)
            return r0
    }

    @Override // l1.InterfaceC0448b
    public final java.lang.Object b(android.content.Context r4) {
            r3 = this;
            c1.r r0 = new c1.r
            A.Z r1 = new A.Z
            r1.<init>(r4)
            r0.<init>(r1)
            r1 = 1
            r0.f3940b = r1
            c1.i r1 = c1.i.f3910k
            if (r1 != 0) goto L26
            java.lang.Object r1 = c1.i.f3909j
            monitor-enter(r1)
            c1.i r2 = c1.i.f3910k     // Catch: java.lang.Throwable -> L20
            if (r2 != 0) goto L22
            c1.i r2 = new c1.i     // Catch: java.lang.Throwable -> L20
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L20
            c1.i.f3910k = r2     // Catch: java.lang.Throwable -> L20
            goto L22
        L20:
            r4 = move-exception
            goto L24
        L22:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L20
            goto L26
        L24:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L20
            throw r4
        L26:
            l1.a r4 = l1.C0447a.c(r4)
            java.lang.Class<androidx.lifecycle.ProcessLifecycleInitializer> r0 = androidx.lifecycle.ProcessLifecycleInitializer.class
            r4.getClass()
            java.lang.Object r1 = l1.C0447a.f4636e
            monitor-enter(r1)
            java.util.HashMap r2 = r4.f4637a     // Catch: java.lang.Throwable -> L44
            java.lang.Object r2 = r2.get(r0)     // Catch: java.lang.Throwable -> L44
            if (r2 != 0) goto L46
            java.util.HashSet r2 = new java.util.HashSet     // Catch: java.lang.Throwable -> L44
            r2.<init>()     // Catch: java.lang.Throwable -> L44
            java.lang.Object r2 = r4.b(r0, r2)     // Catch: java.lang.Throwable -> L44
            goto L46
        L44:
            r4 = move-exception
            goto L58
        L46:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L44
            androidx.lifecycle.u r2 = (androidx.lifecycle.InterfaceC0260u) r2
            androidx.lifecycle.p r4 = r2.getLifecycle()
            c1.j r0 = new c1.j
            r0.<init>(r3, r4)
            r4.a(r0)
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L58:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L44
            throw r4
    }
}
