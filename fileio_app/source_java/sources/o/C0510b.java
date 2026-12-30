package o;
/* renamed from: o.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0510b extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f5163e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f5164f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ S.q f5165g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f5166h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5167i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5168j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ r1.InterfaceC0861c f5169k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ r1.InterfaceC0861c f5170l;

    public C0510b(java.lang.String r2, boolean r3, o.C0511c r4, S.q r5, kotlin.jvm.functions.Function3 r6, kotlin.jvm.functions.Function0 r7, int r8) {
            r1 = this;
            r0 = 1
            r1.f5163e = r0
            r1.f5167i = r2
            r1.f5164f = r3
            r1.f5168j = r4
            r1.f5165g = r5
            r1.f5169k = r6
            D1.j r7 = (D1.j) r7
            r1.f5170l = r7
            r1.f5166h = r8
            r2 = 2
            r1.<init>(r2)
            return
    }

    public C0510b(o.C0523o r2, kotlin.jvm.functions.Function0 r3, A.C0027y r4, S.q r5, boolean r6, O.o r7, int r8) {
            r1 = this;
            r0 = 0
            r1.f5163e = r0
            r1.f5167i = r2
            r1.f5168j = r3
            r1.f5169k = r4
            r1.f5165g = r5
            r1.f5164f = r6
            r1.f5170l = r7
            r1.f5166h = r8
            r2 = 2
            r1.<init>(r2)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11) {
            r9 = this;
            int r0 = r9.f5163e
            switch(r0) {
                case 0: goto L33;
                default: goto L5;
            }
        L5:
            r7 = r10
            G.p r7 = (G.C0113p) r7
            java.lang.Number r11 = (java.lang.Number) r11
            r11.intValue()
            int r10 = r9.f5166h
            r10 = r10 | 1
            int r8 = G.C0089d.T(r10)
            r1.c r10 = r9.f5170l
            r6 = r10
            D1.j r6 = (D1.j) r6
            java.lang.Object r10 = r9.f5168j
            r3 = r10
            o.c r3 = (o.C0511c) r3
            S.q r4 = r9.f5165g
            java.lang.Object r10 = r9.f5167i
            r1 = r10
            java.lang.String r1 = (java.lang.String) r1
            boolean r2 = r9.f5164f
            r1.c r10 = r9.f5169k
            r5 = r10
            kotlin.jvm.functions.Function3 r5 = (kotlin.jvm.functions.Function3) r5
            o.AbstractC0524p.b(r1, r2, r3, r4, r5, r6, r7, r8)
            r1.m r10 = r1.C0871m.f7018a
            return r10
        L33:
            r6 = r10
            G.p r6 = (G.C0113p) r6
            java.lang.Number r11 = (java.lang.Number) r11
            r11.intValue()
            int r10 = r9.f5166h
            r10 = r10 | 1
            int r7 = G.C0089d.T(r10)
            r1.c r10 = r9.f5170l
            r5 = r10
            O.o r5 = (O.o) r5
            r1.c r10 = r9.f5169k
            r2 = r10
            A.y r2 = (A.C0027y) r2
            S.q r3 = r9.f5165g
            java.lang.Object r10 = r9.f5167i
            r0 = r10
            o.o r0 = (o.C0523o) r0
            java.lang.Object r10 = r9.f5168j
            r1 = r10
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            boolean r4 = r9.f5164f
            Y.d.m(r0, r1, r2, r3, r4, r5, r6, r7)
            r1.m r10 = r1.C0871m.f7018a
            return r10
    }
}
