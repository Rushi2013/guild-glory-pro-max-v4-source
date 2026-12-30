package t;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class H extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public static final t.H f7207e = null;

    static {
            t.H r0 = new t.H
            r1 = 2
            r0.<init>(r1)
            t.H.f7207e = r0
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            P.b r3 = (P.b) r3
            t.I r4 = (t.I) r4
            G.j0 r3 = r4.f7209b
            java.lang.Object r3 = r3.getValue()
            P.c r3 = (P.c) r3
            if (r3 == 0) goto L22
            java.util.LinkedHashSet r0 = r4.f7210c
            java.util.Iterator r0 = r0.iterator()
        L14:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L22
            java.lang.Object r1 = r0.next()
            r3.a(r1)
            goto L14
        L22:
            P.l r3 = r4.f7208a
            java.util.Map r3 = r3.a()
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L2f
            r3 = 0
        L2f:
            return r3
    }
}
