package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class B extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f465e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function0 f466f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ S.q f467g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ boolean f468h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ Z.O f469i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ D.C0069t f470j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ r.H f471k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ q.C0735i f472l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ int f473m;

    public B(kotlin.jvm.functions.Function0 r1, S.q r2, boolean r3, Z.O r4, D.C0069t r5, D.k0 r6, r.H r7, q.C0735i r8, int r9, int r10) {
            r0 = this;
            r6 = 2
            r0.f465e = r10
            switch(r10) {
                case 1: goto L1c;
                default: goto L6;
            }
        L6:
            O.o r10 = o1.AbstractC0594c.f5417a
            r0.f466f = r1
            r0.f467g = r2
            r0.f468h = r3
            r0.f469i = r4
            r0.f470j = r5
            r0.f471k = r7
            r0.f472l = r8
            r0.f473m = r9
            r0.<init>(r6)
            return
        L1c:
            O.o r10 = o1.AbstractC0594c.f5417a
            r0.f466f = r1
            r0.f467g = r2
            r0.f468h = r3
            r0.f469i = r4
            r0.f470j = r5
            r0.f471k = r7
            r0.f472l = r8
            r0.f473m = r9
            r0.<init>(r6)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r25, java.lang.Object r26) {
            r24 = this;
            r0 = r24
            r1.m r1 = r1.C0871m.f7018a
            int r2 = r0.f473m
            int r3 = r0.f465e
            switch(r3) {
                case 0: goto L31;
                default: goto Lb;
            }
        Lb:
            r12 = r25
            G.p r12 = (G.C0113p) r12
            r3 = r26
            java.lang.Number r3 = (java.lang.Number) r3
            r3.intValue()
            r2 = r2 | 1
            int r13 = G.C0089d.T(r2)
            O.o r2 = o1.AbstractC0594c.f5417a
            r9 = 0
            r.H r10 = r0.f471k
            kotlin.jvm.functions.Function0 r4 = r0.f466f
            S.q r5 = r0.f467g
            boolean r6 = r0.f468h
            Z.O r7 = r0.f469i
            D.t r8 = r0.f470j
            q.i r11 = r0.f472l
            D.k0.d(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return r1
        L31:
            r22 = r25
            G.p r22 = (G.C0113p) r22
            r3 = r26
            java.lang.Number r3 = (java.lang.Number) r3
            r3.intValue()
            r2 = r2 | 1
            int r23 = G.C0089d.T(r2)
            O.o r2 = o1.AbstractC0594c.f5417a
            r19 = 0
            r.H r2 = r0.f471k
            kotlin.jvm.functions.Function0 r14 = r0.f466f
            S.q r15 = r0.f467g
            boolean r3 = r0.f468h
            Z.O r4 = r0.f469i
            D.t r5 = r0.f470j
            q.i r6 = r0.f472l
            r16 = r3
            r17 = r4
            r18 = r5
            r20 = r2
            r21 = r6
            D.k0.b(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            return r1
    }
}
