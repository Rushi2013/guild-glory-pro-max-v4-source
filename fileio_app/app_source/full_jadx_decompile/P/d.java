package P;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public static final P.d f2437f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final P.d f2438g = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f2439e;

    static {
            P.d r0 = new P.d
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2)
            P.d.f2437f = r0
            P.d r0 = new P.d
            r1 = 2
            r2 = 1
            r0.<init>(r1, r2)
            P.d.f2438g = r0
            return
    }

    public /* synthetic */ d(int r1, int r2) {
            r0 = this;
            r0.f2439e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f2439e
            switch(r0) {
                case 0: goto L8;
                default: goto L5;
            }
        L5:
            P.b r4 = (P.b) r4
            return r5
        L8:
            P.b r4 = (P.b) r4
            P.i r5 = (P.i) r5
            java.util.Map r4 = r5.f2455a
            java.lang.String r0 = "<this>"
            D1.i.e(r4, r0)
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>(r4)
            java.util.LinkedHashMap r4 = r5.f2456b
            java.util.Collection r4 = r4.values()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L24:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L4a
            java.lang.Object r5 = r4.next()
            P.f r5 = (P.f) r5
            boolean r1 = r5.f2444b
            if (r1 == 0) goto L24
            P.l r1 = r5.f2445c
            java.util.Map r1 = r1.a()
            boolean r2 = r1.isEmpty()
            java.lang.Object r5 = r5.f2443a
            if (r2 == 0) goto L46
            r0.remove(r5)
            goto L24
        L46:
            r0.put(r5, r1)
            goto L24
        L4a:
            boolean r4 = r0.isEmpty()
            if (r4 == 0) goto L51
            r0 = 0
        L51:
            return r0
    }
}
