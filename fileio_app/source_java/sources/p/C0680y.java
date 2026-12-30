package p;
/* renamed from: p.y  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0680y extends x1.h implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public k0.C0401i f5895f;

    /* renamed from: g  reason: collision with root package name */
    public int f5896g;

    /* renamed from: h  reason: collision with root package name */
    public int f5897h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5898i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ D1.t f5899j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ D1.t f5900k;

    public C0680y(D1.t r1, D1.t r2, v1.d r3) {
            r0 = this;
            r0.f5899j = r1
            r0.f5900k = r2
            r0.<init>(r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            p.y r0 = new p.y
            D1.t r1 = r3.f5899j
            D1.t r2 = r3.f5900k
            r0.<init>(r1, r2, r5)
            r0.f5898i = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r17) {
            r16 = this;
            r0 = r16
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f5897h
            r3 = 1
            r4 = 2
            r5 = 0
            if (r2 == 0) goto L32
            if (r2 == r3) goto L26
            if (r2 != r4) goto L1e
            int r2 = r0.f5896g
            k0.i r7 = r0.f5895f
            java.lang.Object r8 = r0.f5898i
            k0.A r8 = (k0.C0390A) r8
            Y.d.o0(r17)
            r5 = r17
            goto La7
        L1e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L26:
            int r2 = r0.f5896g
            java.lang.Object r7 = r0.f5898i
            k0.A r7 = (k0.C0390A) r7
            Y.d.o0(r17)
            r8 = r17
            goto L4e
        L32:
            Y.d.o0(r17)
            java.lang.Object r2 = r0.f5898i
            k0.A r2 = (k0.C0390A) r2
            r7 = r2
            r2 = 0
        L3b:
            if (r2 != 0) goto L123
            k0.j r8 = k0.EnumC0402j.f4447e
            r0.f5898i = r7
            r0.f5895f = r5
            r0.f5896g = r2
            r0.f5897h = r3
            java.lang.Object r8 = r7.a(r8, r0)
            if (r8 != r1) goto L4e
            return r1
        L4e:
            k0.i r8 = (k0.C0401i) r8
            java.lang.Object r9 = r8.f4443a
            int r10 = r9.size()
            r11 = 0
        L57:
            if (r11 >= r10) goto L69
            java.lang.Object r12 = r9.get(r11)
            k0.s r12 = (k0.s) r12
            boolean r12 = k0.q.c(r12)
            if (r12 != 0) goto L66
            goto L6a
        L66:
            int r11 = r11 + 1
            goto L57
        L69:
            r2 = r3
        L6a:
            java.lang.Object r9 = r8.f4443a
            int r10 = r9.size()
            r11 = 0
        L71:
            if (r11 >= r10) goto L93
            java.lang.Object r12 = r9.get(r11)
            k0.s r12 = (k0.s) r12
            boolean r13 = r12.b()
            if (r13 != 0) goto L92
            k0.C r13 = r7.f4407h
            long r13 = r13.f4419z
            long r5 = r7.c()
            boolean r5 = k0.q.g(r12, r13, r5)
            if (r5 == 0) goto L8e
            goto L92
        L8e:
            int r11 = r11 + 1
            r5 = 0
            goto L71
        L92:
            r2 = r3
        L93:
            k0.j r5 = k0.EnumC0402j.f4448f
            r0.f5898i = r7
            r0.f5895f = r8
            r0.f5896g = r2
            r0.f5897h = r4
            java.lang.Object r5 = r7.a(r5, r0)
            if (r5 != r1) goto La4
            return r1
        La4:
            r15 = r8
            r8 = r7
            r7 = r15
        La7:
            k0.i r5 = (k0.C0401i) r5
            java.lang.Object r5 = r5.f4443a
            int r6 = r5.size()
            r9 = 0
        Lb0:
            if (r9 >= r6) goto Lc3
            java.lang.Object r10 = r5.get(r9)
            k0.s r10 = (k0.s) r10
            boolean r10 = r10.b()
            if (r10 == 0) goto Lc0
            r2 = r3
            goto Lc3
        Lc0:
            int r9 = r9 + 1
            goto Lb0
        Lc3:
            D1.t r5 = r0.f5899j
            java.lang.Object r6 = r5.f943d
            k0.s r6 = (k0.s) r6
            long r9 = r6.f4459a
            boolean r6 = p.AbstractC0620C.d(r7, r9)
            D1.t r9 = r0.f5900k
            java.lang.Object r7 = r7.f4443a
            if (r6 == 0) goto Lfa
            int r6 = r7.size()
            r10 = 0
        Lda:
            if (r10 >= r6) goto Leb
            java.lang.Object r11 = r7.get(r10)
            r12 = r11
            k0.s r12 = (k0.s) r12
            boolean r12 = r12.f4462d
            if (r12 == 0) goto Le8
            goto Lec
        Le8:
            int r10 = r10 + 1
            goto Lda
        Leb:
            r11 = 0
        Lec:
            k0.s r11 = (k0.s) r11
            if (r11 == 0) goto Lf5
            r5.f943d = r11
            r9.f943d = r11
            goto L11f
        Lf5:
            r2 = r3
            r7 = r8
        Lf7:
            r5 = 0
            goto L3b
        Lfa:
            int r6 = r7.size()
            r10 = 0
        Lff:
            if (r10 >= r6) goto L11c
            java.lang.Object r11 = r7.get(r10)
            r12 = r11
            k0.s r12 = (k0.s) r12
            long r12 = r12.f4459a
            java.lang.Object r14 = r5.f943d
            k0.s r14 = (k0.s) r14
            long r3 = r14.f4459a
            boolean r3 = k0.r.a(r12, r3)
            if (r3 == 0) goto L117
            goto L11d
        L117:
            int r10 = r10 + 1
            r3 = 1
            r4 = 2
            goto Lff
        L11c:
            r11 = 0
        L11d:
            r9.f943d = r11
        L11f:
            r7 = r8
            r3 = 1
            r4 = 2
            goto Lf7
        L123:
            r1.m r1 = r1.C0871m.f7018a
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.A r1 = (k0.C0390A) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.y r1 = (p.C0680y) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
