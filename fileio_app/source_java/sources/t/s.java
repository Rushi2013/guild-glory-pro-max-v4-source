package t;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class s extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f7269e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7270f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f7271g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f7272h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7273i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7274j;

    public s(java.lang.Object r2, int r3, t.x r4, O.o r5, int r6) {
            r1 = this;
            r0 = 1
            r1.f7269e = r0
            r1.f7270f = r2
            r1.f7271g = r3
            r1.f7273i = r4
            r1.f7274j = r5
            r1.f7272h = r6
            r2 = 2
            r1.<init>(r2)
            return
    }

    public s(s.C0880h r2, java.lang.Object r3, int r4, java.lang.Object r5, int r6) {
            r1 = this;
            r0 = 0
            r1.f7269e = r0
            r1.f7273i = r2
            r1.f7270f = r3
            r1.f7271g = r4
            r1.f7274j = r5
            r1.f7272h = r6
            r2 = 2
            r1.<init>(r2)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9) {
            r7 = this;
            int r0 = r7.f7269e
            switch(r0) {
                case 0: goto L29;
                default: goto L5;
            }
        L5:
            r5 = r8
            G.p r5 = (G.C0113p) r5
            java.lang.Number r9 = (java.lang.Number) r9
            r9.intValue()
            int r8 = r7.f7272h
            r8 = r8 | 1
            int r6 = G.C0089d.T(r8)
            java.lang.Object r8 = r7.f7274j
            r4 = r8
            O.o r4 = (O.o) r4
            java.lang.Object r1 = r7.f7270f
            int r2 = r7.f7271g
            java.lang.Object r8 = r7.f7273i
            r3 = r8
            t.x r3 = (t.x) r3
            Y.d.v(r1, r2, r3, r4, r5, r6)
            r1.m r8 = r1.C0871m.f7018a
            return r8
        L29:
            r4 = r8
            G.p r4 = (G.C0113p) r4
            java.lang.Number r9 = (java.lang.Number) r9
            r9.intValue()
            int r8 = r7.f7272h
            r8 = r8 | 1
            int r5 = G.C0089d.T(r8)
            java.lang.Object r3 = r7.f7274j
            java.lang.Object r8 = r7.f7273i
            r0 = r8
            s.h r0 = (s.C0880h) r0
            java.lang.Object r1 = r7.f7270f
            int r2 = r7.f7271g
            Y.d.J(r0, r1, r2, r3, r4, r5)
            r1.m r8 = r1.C0871m.f7018a
            return r8
    }
}
