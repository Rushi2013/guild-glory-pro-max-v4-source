package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e0 extends D1.j implements kotlin.jvm.functions.Function3 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ w.Q f7516e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ A.b0 f7517f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ F0.y f7518g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ boolean f7519h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ boolean f7520i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ D.N f7521j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ w.q0 f7522k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ w.r f7523l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ int f7524m;

    public e0(w.Q r1, A.b0 r2, F0.y r3, boolean r4, boolean r5, D.N r6, w.q0 r7, w.r r8, int r9) {
            r0 = this;
            r0.f7516e = r1
            r0.f7517f = r2
            r0.f7518g = r3
            r0.f7519h = r4
            r0.f7520i = r5
            r0.f7521j = r6
            r0.f7522k = r7
            r0.f7523l = r8
            r0.f7524m = r9
            r1 = 3
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function3
    public final java.lang.Object invoke(java.lang.Object r23, java.lang.Object r24, java.lang.Object r25) {
            r22 = this;
            r0 = r22
            r1 = r23
            S.q r1 = (S.q) r1
            r1 = r24
            G.p r1 = (G.C0113p) r1
            r2 = r25
            java.lang.Number r2 = (java.lang.Number) r2
            r2.intValue()
            r2 = 851809892(0x32c59664, float:2.3002208E-8)
            r1.U(r2)
            java.lang.Object r2 = r1.K()
            G.W r3 = G.C0105l.f1474a
            if (r2 != r3) goto L27
            A.k0 r2 = new A.k0
            r2.<init>()
            r1.e0(r2)
        L27:
            r10 = r2
            A.k0 r10 = (A.k0) r10
            java.lang.Object r2 = r1.K()
            if (r2 != r3) goto L38
            w.D r2 = new w.D
            r2.<init>()
            r1.e0(r2)
        L38:
            r13 = r2
            w.D r13 = (w.C0933D) r13
            w.d0 r2 = new w.d0
            w.Q r5 = r0.f7516e
            A.b0 r6 = r0.f7517f
            F0.y r7 = r0.f7518g
            D.N r11 = r0.f7521j
            w.q0 r12 = r0.f7522k
            boolean r8 = r0.f7519h
            boolean r9 = r0.f7520i
            w.r r14 = r0.f7523l
            int r15 = r0.f7524m
            r4 = r2
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            boolean r4 = r1.h(r2)
            java.lang.Object r5 = r1.K()
            if (r4 != 0) goto L5f
            if (r5 != r3) goto L75
        L5f:
            r0.p r5 = new r0.p
            java.lang.String r19 = "process-ZmokQxo(Landroid/view/KeyEvent;)Z"
            r20 = 0
            r15 = 1
            java.lang.Class<w.d0> r17 = w.d0.class
            java.lang.String r18 = "process"
            r21 = 2
            r14 = r5
            r16 = r2
            r14.<init>(r15, r16, r17, r18, r19, r20, r21)
            r1.e0(r5)
        L75:
            D1.g r5 = (D1.g) r5
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            S.q r2 = androidx.compose.ui.input.key.a.a(r5)
            r3 = 0
            r1.p(r3)
            return r2
    }
}
