package o1;
/* renamed from: o1.B  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final /* synthetic */ class C0576B implements kotlin.jvm.functions.Function2 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5315d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f5316e;

    public /* synthetic */ C0576B(int r2) {
            r1 = this;
            r0 = 2
            r1.f5315d = r0
            O.o r0 = o1.AbstractC0594c.f5417a
            r1.<init>()
            r1.f5316e = r2
            return
    }

    public /* synthetic */ C0576B(int r1, int r2) {
            r0 = this;
            r0.f5315d = r2
            r0.f5316e = r1
            r0.<init>()
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            r1.m r0 = r1.C0871m.f7018a
            int r1 = r3.f5316e
            int r2 = r3.f5315d
            G.p r4 = (G.C0113p) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            switch(r2) {
                case 0: goto L29;
                case 1: goto L1c;
                default: goto Ld;
            }
        Ld:
            r5.getClass()
            r5 = r1 | 1
            int r5 = G.C0089d.T(r5)
            O.o r1 = o1.AbstractC0594c.f5417a
            q1.AbstractC0781h.a(r5, r4)
            return r0
        L1c:
            r5.intValue()
            r5 = r1 | 1
            int r5 = G.C0089d.T(r5)
            Y.d.b(r5, r4)
            return r0
        L29:
            r5.intValue()
            r5 = r1 | 1
            int r5 = G.C0089d.T(r5)
            Y.d.j(r5, r4)
            return r0
    }
}
