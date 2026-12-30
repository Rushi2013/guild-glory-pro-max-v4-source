package r1;
/* renamed from: r1.k  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0869k implements r1.InterfaceC0862d, java.io.Serializable {

    /* renamed from: d  reason: collision with root package name */
    public kotlin.jvm.functions.Function0 f7014d;

    /* renamed from: e  reason: collision with root package name */
    public volatile java.lang.Object f7015e;

    /* renamed from: f  reason: collision with root package name */
    public final java.lang.Object f7016f;

    public C0869k(kotlin.jvm.functions.Function0 r2) {
            r1 = this;
            java.lang.String r0 = "initializer"
            D1.i.e(r2, r0)
            r1.<init>()
            r1.f7014d = r2
            r1.l r2 = r1.C0870l.f7017a
            r1.f7015e = r2
            r1.f7016f = r1
            return
    }

    @Override // r1.InterfaceC0862d
    public final java.lang.Object getValue() {
            r3 = this;
            java.lang.Object r0 = r3.f7015e
            r1.l r1 = r1.C0870l.f7017a
            if (r0 == r1) goto L7
            return r0
        L7:
            java.lang.Object r0 = r3.f7016f
            monitor-enter(r0)
            java.lang.Object r2 = r3.f7015e     // Catch: java.lang.Throwable -> L1f
            if (r2 == r1) goto Lf
            goto L1d
        Lf:
            kotlin.jvm.functions.Function0 r1 = r3.f7014d     // Catch: java.lang.Throwable -> L1f
            D1.i.b(r1)     // Catch: java.lang.Throwable -> L1f
            java.lang.Object r2 = r1.invoke()     // Catch: java.lang.Throwable -> L1f
            r3.f7015e = r2     // Catch: java.lang.Throwable -> L1f
            r1 = 0
            r3.f7014d = r1     // Catch: java.lang.Throwable -> L1f
        L1d:
            monitor-exit(r0)
            return r2
        L1f:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.Object r0 = r2.f7015e
            r1.l r1 = r1.C0870l.f7017a
            if (r0 == r1) goto Lf
            java.lang.Object r0 = r2.getValue()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            goto L11
        Lf:
            java.lang.String r0 = "Lazy value not initialized yet."
        L11:
            return r0
    }
}
