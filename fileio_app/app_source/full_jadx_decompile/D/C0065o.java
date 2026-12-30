package D;
/* renamed from: D.o  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0065o extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ S.q f781e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ m.L f782f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f783g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ n.o0 f784h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ Z.O f785i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ long f786j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ float f787k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ float f788l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ O.o f789m;

    public C0065o(S.q r1, m.L r2, G.InterfaceC0088c0 r3, n.o0 r4, Z.O r5, long r6, float r8, float r9, O.o r10) {
            r0 = this;
            r0.f781e = r1
            r0.f782f = r2
            r0.f783g = r3
            r0.f784h = r4
            r0.f785i = r5
            r0.f786j = r6
            r0.f787k = r8
            r0.f788l = r9
            r0.f789m = r10
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r13, java.lang.Object r14) {
            r12 = this;
            r10 = r13
            G.p r10 = (G.C0113p) r10
            java.lang.Number r14 = (java.lang.Number) r14
            int r13 = r14.intValue()
            r13 = r13 & 3
            r14 = 2
            if (r13 != r14) goto L19
            boolean r13 = r10.B()
            if (r13 != 0) goto L15
            goto L19
        L15:
            r10.P()
            goto L30
        L19:
            m.L r1 = r12.f782f
            O.o r9 = r12.f789m
            r11 = 384(0x180, float:5.38E-43)
            S.q r0 = r12.f781e
            G.c0 r2 = r12.f783g
            n.o0 r3 = r12.f784h
            Z.O r4 = r12.f785i
            long r5 = r12.f786j
            float r7 = r12.f787k
            float r8 = r12.f788l
            D.Z.a(r0, r1, r2, r3, r4, r5, r7, r8, r9, r10, r11)
        L30:
            r1.m r13 = r1.C0871m.f7018a
            return r13
    }
}
