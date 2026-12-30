package D;
/* renamed from: D.q  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0067q extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f828e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f829f;

    public /* synthetic */ C0067q(G.InterfaceC0088c0 r1, int r2) {
            r0 = this;
            r0.f828e = r2
            r0.f829f = r1
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11) {
            r9 = this;
            r0 = 0
            r1.m r1 = r1.C0871m.f7018a
            G.c0 r2 = r9.f829f
            r3 = 2
            int r4 = r9.f828e
            switch(r4) {
                case 0: goto L89;
                case 1: goto L64;
                case 2: goto L32;
                default: goto Lb;
            }
        Lb:
            G.p r10 = (G.C0113p) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r11 = r11 & 3
            if (r11 != r3) goto L22
            boolean r11 = r10.B()
            if (r11 != 0) goto L1e
            goto L22
        L1e:
            r10.P()
            goto L31
        L22:
            G.z r11 = O0.o.f2351a
            java.lang.Object r11 = r2.getValue()
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r11.invoke(r10, r0)
        L31:
            return r1
        L32:
            G.p r10 = (G.C0113p) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r11 = r11 & 3
            if (r11 != r3) goto L49
            boolean r11 = r10.B()
            if (r11 != 0) goto L45
            goto L49
        L45:
            r10.P()
            goto L63
        L49:
            S.n r11 = S.n.f2860a
            O0.d r0 = O0.C0163d.f2311f
            S.q r11 = x0.j.a(r11, r0)
            D.q r0 = new D.q
            r3 = 1
            r0.<init>(r2, r3)
            r2 = -533674951(0xffffffffe030c439, float:-5.0949473E19)
            O.o r0 = O.t.b(r2, r0, r10)
            r2 = 48
            a.AbstractC0220a.g(r11, r0, r10, r2)
        L63:
            return r1
        L64:
            G.p r10 = (G.C0113p) r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r11 = r11 & 3
            if (r11 != r3) goto L7b
            boolean r11 = r10.B()
            if (r11 != 0) goto L77
            goto L7b
        L77:
            r10.P()
            goto L88
        L7b:
            java.lang.Object r11 = r2.getValue()
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r11.invoke(r10, r0)
        L88:
            return r1
        L89:
            L0.i r10 = (L0.i) r10
            L0.i r11 = (L0.i) r11
            float r0 = D.Z.f630a
            int r0 = r11.f1912a
            int r4 = r10.f1914c
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = 0
            if (r0 < r4) goto L9a
        L98:
            r0 = r6
            goto Lba
        L9a:
            int r4 = r11.f1914c
            int r7 = r10.f1912a
            if (r4 > r7) goto La2
            r0 = r5
            goto Lba
        La2:
            int r8 = r4 - r0
            if (r8 != 0) goto La7
            goto L98
        La7:
            int r7 = java.lang.Math.max(r7, r0)
            int r8 = r10.f1914c
            int r8 = java.lang.Math.min(r8, r4)
            int r8 = r8 + r7
            int r8 = r8 / r3
            int r8 = r8 - r0
            float r0 = (float) r8
            int r7 = r11.f1912a
            int r4 = r4 - r7
            float r4 = (float) r4
            float r0 = r0 / r4
        Lba:
            int r4 = r11.f1913b
            int r7 = r10.f1915d
            if (r4 < r7) goto Lc2
        Lc0:
            r5 = r6
            goto Le3
        Lc2:
            int r8 = r11.f1915d
            int r10 = r10.f1913b
            if (r8 > r10) goto Lc9
            goto Le3
        Lc9:
            int r5 = r11.a()
            if (r5 != 0) goto Ld0
            goto Lc0
        Ld0:
            int r10 = java.lang.Math.max(r10, r4)
            int r5 = java.lang.Math.min(r7, r8)
            int r5 = r5 + r10
            int r5 = r5 / r3
            int r5 = r5 - r4
            float r10 = (float) r5
            int r11 = r11.a()
            float r11 = (float) r11
            float r5 = r10 / r11
        Le3:
            long r10 = Z.J.i(r0, r5)
            Z.T r0 = new Z.T
            r0.<init>(r10)
            r2.setValue(r0)
            return r1
    }
}
