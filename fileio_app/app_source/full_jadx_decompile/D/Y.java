package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Y extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function2 f625e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ D.U f626f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ boolean f627g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function2 f628h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ O.o f629i;

    public Y(kotlin.jvm.functions.Function2 r1, D.U r2, boolean r3, kotlin.jvm.functions.Function2 r4, O.o r5) {
            r0 = this;
            r0.f625e = r1
            r0.f626f = r2
            r0.f627g = r3
            r0.f628h = r4
            r0.f629i = r5
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11) {
            r9 = this;
            G.p r10 = (G.C0113p) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r11 = r11 & 3
            r0 = 2
            if (r11 != r0) goto L19
            boolean r11 = r10.B()
            if (r11 != 0) goto L14
            goto L19
        L14:
            r10.P()
            goto L97
        L19:
            r11 = 1264683960(0x4b618bb8, float:1.4781368E7)
            r10.U(r11)
            r11 = 56
            boolean r0 = r9.f627g
            D.U r1 = r9.f626f
            kotlin.jvm.functions.Function2 r2 = r9.f625e
            if (r2 == 0) goto L4b
            G.z r3 = D.I.f572a
            if (r0 == 0) goto L30
            long r4 = r1.f601b
            goto L32
        L30:
            long r4 = r1.f604e
        L32:
            Z.t r6 = new Z.t
            r6.<init>(r4)
            G.q0 r3 = r3.a(r6)
            D.b r4 = new D.b
            r5 = 2
            r4.<init>(r2, r5)
            r5 = 2035552199(0x79540fc7, float:6.8817934E34)
            O.o r4 = O.t.b(r5, r4, r10)
            G.C0089d.a(r3, r4, r10, r11)
        L4b:
            r3 = 0
            r10.p(r3)
            G.z r3 = D.I.f572a
            if (r0 == 0) goto L56
            long r4 = r1.f600a
            goto L58
        L56:
            long r4 = r1.f603d
        L58:
            Z.t r6 = new Z.t
            r6.<init>(r4)
            G.q0 r4 = r3.a(r6)
            D.W r5 = new D.W
            O.o r6 = r9.f629i
            kotlin.jvm.functions.Function2 r7 = r9.f628h
            r8 = 1
            r5.<init>(r2, r7, r6, r8)
            r2 = -1728894036(0xffffffff98f32bac, float:-6.2858125E-24)
            O.o r2 = O.t.b(r2, r5, r10)
            G.C0089d.a(r4, r2, r10, r11)
            if (r7 == 0) goto L97
            if (r0 == 0) goto L7c
            long r0 = r1.f602c
            goto L7e
        L7c:
            long r0 = r1.f605f
        L7e:
            Z.t r2 = new Z.t
            r2.<init>(r0)
            G.q0 r0 = r3.a(r2)
            D.b r1 = new D.b
            r2 = 3
            r1.<init>(r7, r2)
            r2 = 580312062(0x2296dbfe, float:4.0890507E-18)
            O.o r1 = O.t.b(r2, r1, r10)
            G.C0089d.a(r0, r1, r10, r11)
        L97:
            r1.m r10 = r1.C0871m.f7018a
            return r10
    }
}
