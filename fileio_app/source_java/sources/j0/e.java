package j0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e extends S.p implements q0.p0 {

    /* renamed from: q  reason: collision with root package name */
    public final p.C0638c0 f4358q;

    /* renamed from: r  reason: collision with root package name */
    public final F0.n f4359r;

    /* renamed from: s  reason: collision with root package name */
    public final java.lang.String f4360s;

    public e(p.C0638c0 r1, F0.n r2) {
            r0 = this;
            r0.<init>()
            r0.f4358q = r1
            r0.f4359r = r2
            java.lang.String r1 = "androidx.compose.ui.input.nestedscroll.NestedScrollNode"
            r0.f4360s = r1
            return
    }

    public final long A0(long r5, int r7) {
            r4 = this;
            boolean r0 = r4.f2873p
            r1 = 0
            if (r0 == 0) goto Le
            if (r0 == 0) goto Le
            q0.p0 r0 = q0.AbstractC0754f.k(r4)
            r1 = r0
            j0.e r1 = (j0.e) r1
        Le:
            r2 = 0
            if (r1 == 0) goto L17
            long r0 = r1.A0(r5, r7)
            goto L18
        L17:
            r0 = r2
        L18:
            Y.c.g(r5, r0)
            long r5 = Y.c.h(r0, r2)
            return r5
    }

    @Override // S.p
    public final void o0() {
            r3 = this;
            F0.n r0 = r3.f4359r
            r0.f1269b = r3
            A.K r1 = new A.K
            r2 = 16
            r1.<init>(r2, r3)
            r0.f1268a = r1
            M1.w r1 = r3.k0()
            r0.f1270c = r1
            return
    }

    @Override // S.p
    public final void p0() {
            r2 = this;
            F0.n r0 = r2.f4359r
            java.lang.Object r1 = r0.f1269b
            j0.e r1 = (j0.e) r1
            if (r1 != r2) goto Lb
            r1 = 0
            r0.f1269b = r1
        Lb:
            return
    }

    @Override // q0.p0
    public final java.lang.Object t() {
            r1 = this;
            java.lang.String r0 = r1.f4360s
            return r0
    }

    public final M1.InterfaceC0156w w0() {
            r2 = this;
            boolean r0 = r2.f2873p
            if (r0 == 0) goto Lb
            q0.p0 r0 = q0.AbstractC0754f.k(r2)
            j0.e r0 = (j0.e) r0
            goto Lc
        Lb:
            r0 = 0
        Lc:
            if (r0 == 0) goto L13
            M1.w r0 = r0.w0()
            goto L1b
        L13:
            F0.n r0 = r2.f4359r
            java.lang.Object r0 = r0.f1270c
            M1.w r0 = (M1.InterfaceC0156w) r0
            if (r0 == 0) goto L1c
        L1b:
            return r0
        L1c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first."
            r0.<init>(r1)
            throw r0
    }

    public final java.lang.Object x0(long r16, long r18, x1.c r20) {
            r15 = this;
            r0 = r15
            r1 = r20
            boolean r2 = r1 instanceof j0.c
            if (r2 == 0) goto L16
            r2 = r1
            j0.c r2 = (j0.c) r2
            int r3 = r2.f4352l
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r2.f4352l = r3
            goto L1b
        L16:
            j0.c r2 = new j0.c
            r2.<init>(r15, r1)
        L1b:
            java.lang.Object r1 = r2.f4350j
            w1.a r9 = w1.a.f7763d
            int r3 = r2.f4352l
            r10 = 2
            r4 = 1
            if (r3 == 0) goto L44
            if (r3 == r4) goto L38
            if (r3 != r10) goto L30
            long r2 = r2.f4348h
            Y.d.o0(r1)
            goto L92
        L30:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L38:
            long r3 = r2.f4349i
            long r5 = r2.f4348h
            j0.e r7 = r2.f4347g
            Y.d.o0(r1)
            r13 = r3
            r11 = r5
            goto L62
        L44:
            Y.d.o0(r1)
            r2.f4347g = r0
            r11 = r16
            r2.f4348h = r11
            r13 = r18
            r2.f4349i = r13
            r2.f4352l = r4
            p.c0 r3 = r0.f4358q
            r4 = r16
            r6 = r18
            r8 = r2
            java.lang.Object r1 = r3.a(r4, r6, r8)
            if (r1 != r9) goto L61
            return r9
        L61:
            r7 = r0
        L62:
            L0.o r1 = (L0.o) r1
            long r4 = r1.f1925a
            boolean r1 = r7.f2873p
            r3 = 0
            if (r1 == 0) goto L74
            if (r1 == 0) goto L74
            q0.p0 r1 = q0.AbstractC0754f.k(r7)
            j0.e r1 = (j0.e) r1
            goto L75
        L74:
            r1 = r3
        L75:
            if (r1 == 0) goto L98
            long r6 = L0.o.e(r11, r4)
            long r11 = L0.o.d(r13, r4)
            r2.f4347g = r3
            r2.f4348h = r4
            r2.f4352l = r10
            r3 = r1
            r13 = r4
            r4 = r6
            r6 = r11
            r8 = r2
            java.lang.Object r1 = r3.x0(r4, r6, r8)
            if (r1 != r9) goto L91
            return r9
        L91:
            r2 = r13
        L92:
            L0.o r1 = (L0.o) r1
            long r4 = r1.f1925a
            r13 = r2
            goto L9b
        L98:
            r13 = r4
            r4 = 0
        L9b:
            long r1 = L0.o.e(r13, r4)
            L0.o r3 = new L0.o
            r3.<init>(r1)
            return r3
    }

    public final long y0(long r16, long r18, int r20) {
            r15 = this;
            r0 = r15
            r1 = r18
            p.c0 r3 = r0.f4358q
            boolean r4 = r3.f5743b
            r5 = 0
            if (r4 == 0) goto L2d
            p.u0 r3 = r3.f5742a
            p.m0 r4 = r3.f5868a
            boolean r4 = r4.e()
            if (r4 == 0) goto L16
            goto L2d
        L16:
            p.m0 r4 = r3.f5868a
            float r7 = r3.f(r1)
            float r7 = r3.c(r7)
            float r4 = r4.c(r7)
            float r4 = r3.c(r4)
            long r3 = r3.g(r4)
            goto L2e
        L2d:
            r3 = r5
        L2e:
            boolean r7 = r0.f2873p
            r8 = 0
            if (r7 == 0) goto L3c
            if (r7 == 0) goto L3c
            q0.p0 r7 = q0.AbstractC0754f.k(r15)
            r8 = r7
            j0.e r8 = (j0.e) r8
        L3c:
            r9 = r8
            if (r9 == 0) goto L4f
            r7 = r16
            long r10 = Y.c.h(r7, r3)
            long r12 = Y.c.g(r1, r3)
            r14 = r20
            long r5 = r9.y0(r10, r12, r14)
        L4f:
            long r1 = Y.c.h(r3, r5)
            return r1
    }

    public final java.lang.Object z0(long r12, v1.d r14) {
            r11 = this;
            boolean r0 = r14 instanceof j0.d
            if (r0 == 0) goto L13
            r0 = r14
            j0.d r0 = (j0.d) r0
            int r1 = r0.f4357k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4357k = r1
            goto L1a
        L13:
            j0.d r0 = new j0.d
            x1.c r14 = (x1.c) r14
            r0.<init>(r11, r14)
        L1a:
            java.lang.Object r14 = r0.f4355i
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f4357k
            r3 = 0
            r5 = 0
            r6 = 2
            r7 = 1
            if (r2 == 0) goto L41
            if (r2 == r7) goto L39
            if (r2 != r6) goto L31
            long r12 = r0.f4354h
            Y.d.o0(r14)
            goto L80
        L31:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L39:
            long r12 = r0.f4354h
            j0.e r2 = r0.f4353g
            Y.d.o0(r14)
            goto L62
        L41:
            Y.d.o0(r14)
            boolean r14 = r11.f2873p
            if (r14 == 0) goto L51
            if (r14 == 0) goto L51
            q0.p0 r14 = q0.AbstractC0754f.k(r11)
            j0.e r14 = (j0.e) r14
            goto L52
        L51:
            r14 = r5
        L52:
            if (r14 == 0) goto L6a
            r0.f4353g = r11
            r0.f4354h = r12
            r0.f4357k = r7
            java.lang.Object r14 = r14.z0(r12, r0)
            if (r14 != r1) goto L61
            return r1
        L61:
            r2 = r11
        L62:
            L0.o r14 = (L0.o) r14
            long r7 = r14.f1925a
            r9 = r12
            r12 = r7
            r7 = r9
            goto L6d
        L6a:
            r2 = r11
            r7 = r12
            r12 = r3
        L6d:
            p.c0 r14 = r2.f4358q
            L0.o.d(r7, r12)
            r0.f4353g = r5
            r0.f4354h = r12
            r0.f4357k = r6
            L0.o r14 = new L0.o
            r14.<init>(r3)
            if (r14 != r1) goto L80
            return r1
        L80:
            L0.o r14 = (L0.o) r14
            long r0 = r14.f1925a
            long r12 = L0.o.e(r12, r0)
            L0.o r14 = new L0.o
            r14.<init>(r12)
            return r14
    }
}
