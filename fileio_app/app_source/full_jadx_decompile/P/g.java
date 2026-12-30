package P;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g implements G.H {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2446a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2447b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2448c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2449d;

    public g(P.f r2, P.i r3, java.lang.Object r4) {
            r1 = this;
            r0 = 0
            r1.f2446a = r0
            r1.<init>()
            r1.f2448c = r2
            r1.f2449d = r3
            r1.f2447b = r4
            return
    }

    public g(Q.s r2, java.lang.Object r3, l.C0439m r4) {
            r1 = this;
            r0 = 1
            r1.f2446a = r0
            r1.<init>()
            r1.f2448c = r2
            r1.f2447b = r3
            r1.f2449d = r4
            return
    }

    @Override // G.H
    public final void a() {
            r5 = this;
            int r0 = r5.f2446a
            switch(r0) {
                case 0: goto L18;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r5.f2448c
            Q.s r0 = (Q.s) r0
            java.lang.Object r1 = r5.f2447b
            r0.remove(r1)
            java.lang.Object r0 = r5.f2449d
            l.m r0 = (l.C0439m) r0
            j.z r0 = r0.f4587d
            r0.g(r1)
            return
        L18:
            java.lang.Object r0 = r5.f2449d
            P.i r0 = (P.i) r0
            java.util.Map r1 = r0.f2455a
            java.lang.Object r2 = r5.f2448c
            P.f r2 = (P.f) r2
            boolean r3 = r2.f2444b
            if (r3 == 0) goto L3b
            P.l r3 = r2.f2445c
            java.util.Map r3 = r3.a()
            boolean r4 = r3.isEmpty()
            java.lang.Object r2 = r2.f2443a
            if (r4 == 0) goto L38
            r1.remove(r2)
            goto L3b
        L38:
            r1.put(r2, r3)
        L3b:
            java.util.LinkedHashMap r0 = r0.f2456b
            java.lang.Object r1 = r5.f2447b
            r0.remove(r1)
            return
    }
}
