package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class h implements e.InterfaceC0308c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2623a;

    public /* synthetic */ h(G.InterfaceC0088c0 r1) {
            r0 = this;
            r0.<init>()
            r0.f2623a = r1
            return
    }

    public /* synthetic */ h(kotlin.jvm.functions.Function2 r1) {
            r0 = this;
            r0.<init>()
            D1.j r1 = (D1.j) r1
            r0.f2623a = r1
            return
    }

    public void a() {
            r9 = this;
            java.lang.Object r0 = r9.f2623a
            D1.j r0 = (D1.j) r0
            java.lang.Object r1 = Q.p.f2649b
            monitor-enter(r1)
            java.lang.Object r2 = Q.p.f2654g     // Catch: java.lang.Throwable -> L3a
            java.util.List r2 = (java.util.List) r2     // Catch: java.lang.Throwable -> L3a
            java.lang.String r3 = "<this>"
            D1.i.e(r2, r3)     // Catch: java.lang.Throwable -> L3a
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3a
            int r4 = s1.n.K(r2)     // Catch: java.lang.Throwable -> L3a
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L3a
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L3a
            r4 = 0
            r5 = r4
        L1f:
            boolean r6 = r2.hasNext()     // Catch: java.lang.Throwable -> L3a
            if (r6 == 0) goto L3c
            java.lang.Object r6 = r2.next()     // Catch: java.lang.Throwable -> L3a
            r7 = 1
            if (r5 != 0) goto L34
            boolean r8 = D1.i.a(r6, r0)     // Catch: java.lang.Throwable -> L3a
            if (r8 == 0) goto L34
            r5 = r7
            r7 = r4
        L34:
            if (r7 == 0) goto L1f
            r3.add(r6)     // Catch: java.lang.Throwable -> L3a
            goto L1f
        L3a:
            r0 = move-exception
            goto L40
        L3c:
            Q.p.f2654g = r3     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r1)
            return
        L40:
            monitor-exit(r1)
            throw r0
    }

    public void b(java.lang.Object r2) {
            r1 = this;
            java.lang.Object r0 = r1.f2623a
            G.c0 r0 = (G.InterfaceC0088c0) r0
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r0.invoke(r2)
            return
    }
}
