package q0;
/* renamed from: q0.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0756h extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public static final q0.C0756h f6303f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final q0.C0756h f6304g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final q0.C0756h f6305h = null;

    /* renamed from: i  reason: collision with root package name */
    public static final q0.C0756h f6306i = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f6307e;

    static {
            q0.h r0 = new q0.h
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2)
            q0.C0756h.f6303f = r0
            q0.h r0 = new q0.h
            r1 = 2
            r2 = 1
            r0.<init>(r1, r2)
            q0.C0756h.f6304g = r0
            q0.h r0 = new q0.h
            r1 = 2
            r2 = 2
            r0.<init>(r1, r2)
            q0.C0756h.f6305h = r0
            q0.h r0 = new q0.h
            r1 = 2
            r2 = 3
            r0.<init>(r1, r2)
            q0.C0756h.f6306i = r0
            return
    }

    public /* synthetic */ C0756h(int r1, int r2) {
            r0 = this;
            r0.f6307e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            int r0 = r8.f6307e
            switch(r0) {
                case 0: goto L1af;
                case 1: goto L1a3;
                case 2: goto L197;
                default: goto L5;
            }
        L5:
            q0.j r9 = (q0.InterfaceC0758j) r9
            G.w r10 = (G.InterfaceC0126w) r10
            q0.D r9 = (q0.C0743D) r9
            r9.f6118w = r10
            G.T0 r0 = r0.AbstractC0833m0.f6831f
            O.r r10 = (O.r) r10
            r10.getClass()
            java.lang.Object r0 = G.C0089d.K(r10, r0)
            L0.b r0 = (L0.b) r0
            r9.U(r0)
            G.T0 r0 = r0.AbstractC0833m0.f6837l
            java.lang.Object r0 = G.C0089d.K(r10, r0)
            L0.k r0 = (L0.k) r0
            L0.k r1 = r9.f6116u
            if (r1 == r0) goto Laa
            r9.f6116u = r0
            r9.A()
            q0.D r0 = r9.s()
            if (r0 == 0) goto L37
            r0.y()
        L37:
            r9.z()
            G.t r0 = r9.f6120y
            java.lang.Object r0 = r0.f1561f
            S.p r0 = (S.p) r0
            int r1 = r0.f2864g
            r1 = r1 & 4
            if (r1 == 0) goto Laa
        L46:
            if (r0 == 0) goto Laa
            int r1 = r0.f2863f
            r1 = r1 & 4
            if (r1 == 0) goto La1
            r1 = 0
            r2 = r0
            r3 = r1
        L51:
            if (r2 == 0) goto La1
            boolean r4 = r2 instanceof q0.InterfaceC0763o
            if (r4 == 0) goto L63
            q0.o r2 = (q0.InterfaceC0763o) r2
            boolean r4 = r2 instanceof W.b
            if (r4 == 0) goto L9c
            W.b r2 = (W.b) r2
            r2.w0()
            goto L9c
        L63:
            int r4 = r2.f2863f
            r4 = r4 & 4
            if (r4 == 0) goto L9c
            boolean r4 = r2 instanceof q0.AbstractC0761m
            if (r4 == 0) goto L9c
            r4 = r2
            q0.m r4 = (q0.AbstractC0761m) r4
            S.p r4 = r4.f6326r
            r5 = 0
        L73:
            r6 = 1
            if (r4 == 0) goto L99
            int r7 = r4.f2863f
            r7 = r7 & 4
            if (r7 == 0) goto L96
            int r5 = r5 + 1
            if (r5 != r6) goto L82
            r2 = r4
            goto L96
        L82:
            if (r3 != 0) goto L8d
            I.d r3 = new I.d
            r6 = 16
            S.p[] r6 = new S.p[r6]
            r3.<init>(r6)
        L8d:
            if (r2 == 0) goto L93
            r3.b(r2)
            r2 = r1
        L93:
            r3.b(r4)
        L96:
            S.p r4 = r4.f2866i
            goto L73
        L99:
            if (r5 != r6) goto L9c
            goto L51
        L9c:
            S.p r2 = q0.AbstractC0754f.f(r3)
            goto L51
        La1:
            int r1 = r0.f2864g
            r1 = r1 & 4
            if (r1 == 0) goto Laa
            S.p r0 = r0.f2866i
            goto L46
        Laa:
            G.T0 r0 = r0.AbstractC0833m0.f6842q
            java.lang.Object r10 = G.C0089d.K(r10, r0)
            r0.W0 r10 = (r0.W0) r10
            r0.W0 r0 = r9.f6117v
            boolean r0 = D1.i.a(r0, r10)
            if (r0 != 0) goto L121
            r9.f6117v = r10
            G.t r10 = r9.f6120y
            java.lang.Object r10 = r10.f1561f
            S.p r10 = (S.p) r10
            int r0 = r10.f2864g
            r1 = 16
            r0 = r0 & r1
            if (r0 == 0) goto L121
        Lc9:
            if (r10 == 0) goto L121
            int r0 = r10.f2863f
            r0 = r0 & r1
            if (r0 == 0) goto L119
            r0 = 0
            r2 = r10
            r3 = r0
        Ld3:
            if (r2 == 0) goto L119
            boolean r4 = r2 instanceof q0.k0
            if (r4 == 0) goto Ldf
            q0.k0 r2 = (q0.k0) r2
            r2.G()
            goto L114
        Ldf:
            int r4 = r2.f2863f
            r4 = r4 & r1
            if (r4 == 0) goto L114
            boolean r4 = r2 instanceof q0.AbstractC0761m
            if (r4 == 0) goto L114
            r4 = r2
            q0.m r4 = (q0.AbstractC0761m) r4
            S.p r4 = r4.f6326r
            r5 = 0
        Lee:
            r6 = 1
            if (r4 == 0) goto L111
            int r7 = r4.f2863f
            r7 = r7 & r1
            if (r7 == 0) goto L10e
            int r5 = r5 + 1
            if (r5 != r6) goto Lfc
            r2 = r4
            goto L10e
        Lfc:
            if (r3 != 0) goto L105
            I.d r3 = new I.d
            S.p[] r6 = new S.p[r1]
            r3.<init>(r6)
        L105:
            if (r2 == 0) goto L10b
            r3.b(r2)
            r2 = r0
        L10b:
            r3.b(r4)
        L10e:
            S.p r4 = r4.f2866i
            goto Lee
        L111:
            if (r5 != r6) goto L114
            goto Ld3
        L114:
            S.p r2 = q0.AbstractC0754f.f(r3)
            goto Ld3
        L119:
            int r0 = r10.f2864g
            r0 = r0 & r1
            if (r0 == 0) goto L121
            S.p r10 = r10.f2866i
            goto Lc9
        L121:
            G.t r9 = r9.f6120y
            java.lang.Object r9 = r9.f1561f
            S.p r9 = (S.p) r9
            int r10 = r9.f2864g
            r0 = 32768(0x8000, float:4.5918E-41)
            r10 = r10 & r0
            if (r10 == 0) goto L194
        L12f:
            if (r9 == 0) goto L194
            int r10 = r9.f2863f
            r10 = r10 & r0
            if (r10 == 0) goto L18c
            r10 = 0
            r1 = r9
            r2 = r10
        L139:
            if (r1 == 0) goto L18c
            boolean r3 = r1 instanceof q0.InterfaceC0759k
            r4 = 1
            if (r3 == 0) goto L151
            q0.k r1 = (q0.InterfaceC0759k) r1
            S.p r1 = (S.p) r1
            S.p r1 = r1.f2861d
            boolean r3 = r1.f2873p
            if (r3 == 0) goto L14e
            q0.a0.d(r1)
            goto L187
        L14e:
            r1.f2870m = r4
            goto L187
        L151:
            int r3 = r1.f2863f
            r3 = r3 & r0
            if (r3 == 0) goto L187
            boolean r3 = r1 instanceof q0.AbstractC0761m
            if (r3 == 0) goto L187
            r3 = r1
            q0.m r3 = (q0.AbstractC0761m) r3
            S.p r3 = r3.f6326r
            r5 = 0
        L160:
            if (r3 == 0) goto L184
            int r6 = r3.f2863f
            r6 = r6 & r0
            if (r6 == 0) goto L181
            int r5 = r5 + 1
            if (r5 != r4) goto L16d
            r1 = r3
            goto L181
        L16d:
            if (r2 != 0) goto L178
            I.d r2 = new I.d
            r6 = 16
            S.p[] r6 = new S.p[r6]
            r2.<init>(r6)
        L178:
            if (r1 == 0) goto L17e
            r2.b(r1)
            r1 = r10
        L17e:
            r2.b(r3)
        L181:
            S.p r3 = r3.f2866i
            goto L160
        L184:
            if (r5 != r4) goto L187
            goto L139
        L187:
            S.p r1 = q0.AbstractC0754f.f(r2)
            goto L139
        L18c:
            int r10 = r9.f2864g
            r10 = r10 & r0
            if (r10 == 0) goto L194
            S.p r9 = r9.f2866i
            goto L12f
        L194:
            r1.m r9 = r1.C0871m.f7018a
            return r9
        L197:
            q0.j r9 = (q0.InterfaceC0758j) r9
            S.q r10 = (S.q) r10
            q0.D r9 = (q0.C0743D) r9
            r9.X(r10)
            r1.m r9 = r1.C0871m.f7018a
            return r9
        L1a3:
            q0.j r9 = (q0.InterfaceC0758j) r9
            o0.E r10 = (o0.InterfaceC0529E) r10
            q0.D r9 = (q0.C0743D) r9
            r9.W(r10)
            r1.m r9 = r1.C0871m.f7018a
            return r9
        L1af:
            q0.j r9 = (q0.InterfaceC0758j) r9
            java.lang.Number r10 = (java.lang.Number) r10
            r10.intValue()
            r9.getClass()
            r1.m r9 = r1.C0871m.f7018a
            return r9
    }
}
