package s;
/* renamed from: s.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0880h {

    /* renamed from: a  reason: collision with root package name */
    public final s.u f7046a;

    /* renamed from: b  reason: collision with root package name */
    public final s.C0878f f7047b;

    /* renamed from: c  reason: collision with root package name */
    public final s.C0875c f7048c;

    /* renamed from: d  reason: collision with root package name */
    public final A.C0015l f7049d;

    public C0880h(s.u r1, s.C0878f r2, s.C0875c r3, A.C0015l r4) {
            r0 = this;
            r0.<init>()
            r0.f7046a = r1
            r0.f7047b = r2
            r0.f7048c = r3
            r0.f7049d = r4
            return
    }

    public final void a(int r9, java.lang.Object r10, G.C0113p r11, int r12) {
            r8 = this;
            r0 = -462424778(0xffffffffe46ff536, float:-1.7705765E22)
            r11.W(r0)
            r0 = r12 & 6
            if (r0 != 0) goto L15
            boolean r0 = r11.d(r9)
            if (r0 == 0) goto L12
            r0 = 4
            goto L13
        L12:
            r0 = 2
        L13:
            r0 = r0 | r12
            goto L16
        L15:
            r0 = r12
        L16:
            r1 = r12 & 48
            if (r1 != 0) goto L26
            boolean r1 = r11.h(r10)
            if (r1 == 0) goto L23
            r1 = 32
            goto L25
        L23:
            r1 = 16
        L25:
            r0 = r0 | r1
        L26:
            r1 = r12 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L36
            boolean r1 = r11.f(r8)
            if (r1 == 0) goto L33
            r1 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r1 = 128(0x80, float:1.8E-43)
        L35:
            r0 = r0 | r1
        L36:
            r1 = r0 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            if (r1 != r2) goto L47
            boolean r1 = r11.B()
            if (r1 != 0) goto L43
            goto L47
        L43:
            r11.P()
            goto L6a
        L47:
            s.u r1 = r8.f7046a
            t.x r4 = r1.f7146q
            O0.u r1 = new O0.u
            r2 = 5
            r1.<init>(r9, r2, r8)
            r2 = -824725566(0xffffffffced7afc2, float:-1.80931E9)
            O.o r5 = O.t.b(r2, r1, r11)
            int r1 = r0 >> 3
            r1 = r1 & 14
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            int r0 = r0 << 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            r7 = r1 | r0
            r2 = r10
            r3 = r9
            r6 = r11
            Y.d.v(r2, r3, r4, r5, r6, r7)
        L6a:
            G.s0 r11 = r11.t()
            if (r11 == 0) goto L77
            s.g r0 = new s.g
            r0.<init>(r8, r9, r10, r12)
            r11.f1552d = r0
        L77:
            return
    }

    public final java.lang.Object b(int r3) {
            r2 = this;
            s.f r0 = r2.f7047b
            r0.getClass()
            A.l r0 = r0.f7041a
            t.h r0 = r0.c(r3)
            int r1 = r0.f7242a
            int r3 = r3 - r1
            F0.n r0 = r0.f7244c
            java.lang.Object r0 = r0.f1268a
            A.h0 r0 = (A.h0) r0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.invoke(r3)
            r3 = 0
            return r3
    }

    public final int c() {
            r1 = this;
            s.f r0 = r1.f7047b
            r0.getClass()
            A.l r0 = r0.f7041a
            int r0 = r0.f165d
            return r0
    }

    public final java.lang.Object d(int r4) {
            r3 = this;
            A.l r0 = r3.f7049d
            int r1 = r0.f165d
            int r1 = r4 - r1
            if (r1 < 0) goto L19
            java.lang.Object r0 = r0.f167f
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            java.lang.String r2 = "<this>"
            D1.i.e(r0, r2)
            int r2 = r0.length
            int r2 = r2 + (-1)
            if (r1 > r2) goto L19
            r0 = r0[r1]
            goto L1a
        L19:
            r0 = 0
        L1a:
            if (r0 != 0) goto L40
            s.f r0 = r3.f7047b
            r0.getClass()
            A.l r0 = r0.f7041a
            t.h r0 = r0.c(r4)
            int r1 = r0.f7242a
            int r1 = r4 - r1
            F0.n r0 = r0.f7244c
            java.lang.Object r0 = r0.f1269b
            A.y r0 = (A.C0027y) r0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r0 = r0.invoke(r1)
            if (r0 != 0) goto L40
            t.f r0 = new t.f
            r0.<init>(r4)
        L40:
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r2 instanceof s.C0880h
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            s.h r2 = (s.C0880h) r2
            s.f r2 = r2.f7047b
            s.f r0 = r1.f7047b
            boolean r2 = D1.i.a(r0, r2)
            return r2
    }

    public final int hashCode() {
            r1 = this;
            s.f r0 = r1.f7047b
            int r0 = r0.hashCode()
            return r0
    }
}
