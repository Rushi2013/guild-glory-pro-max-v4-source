package u;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7318h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ u.i f7319i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ q0.Z f7320j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ D1.j f7321k;

    public f(u.i r1, q0.Z r2, kotlin.jvm.functions.Function0 r3, v1.d r4) {
            r0 = this;
            r0.f7319i = r1
            r0.f7320j = r2
            D1.j r3 = (D1.j) r3
            r0.f7321k = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            u.f r4 = new u.f
            q0.Z r0 = r3.f7320j
            D1.j r1 = r3.f7321k
            u.i r2 = r3.f7319i
            r4.<init>(r2, r0, r1, r5)
            return r4
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r13) {
            r12 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r12.f7318h
            r1.m r2 = r1.C0871m.f7018a
            r3 = 1
            if (r1 == 0) goto L18
            if (r1 != r3) goto L10
            Y.d.o0(r13)
            goto Ld4
        L10:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L18:
            Y.d.o0(r13)
            u.i r13 = r12.f7319i
            p.k r1 = r13.f7331q
            u.e r4 = new u.e
            q0.Z r5 = r12.f7320j
            D1.j r6 = r12.f7321k
            r4.<init>(r13, r5, r6)
            r12.f7318h = r3
            r1.getClass()
            java.lang.Object r13 = r4.invoke()
            Y.e r13 = (Y.e) r13
            if (r13 == 0) goto Ld0
            long r5 = r1.f5793y
            boolean r13 = r1.y0(r13, r5)
            if (r13 != 0) goto Ld0
            M1.f r13 = new M1.f
            v1.d r5 = Y.h.w(r12)
            r13.<init>(r3, r5)
            r13.q()
            p.h r5 = new p.h
            r5.<init>(r4, r13)
            k0.h r6 = r1.f5789u
            r6.getClass()
            java.lang.Object r4 = r4.invoke()
            Y.e r4 = (Y.e) r4
            if (r4 != 0) goto L5f
            r13.r(r2)
            goto Lc9
        L5f:
            A.y r7 = new A.y
            r8 = 21
            r7.<init>(r6, r8, r5)
            r13.t(r7)
            I1.d r7 = new I1.d
            I.d r6 = r6.f4442a
            int r8 = r6.f1755f
            int r8 = r8 - r3
            r9 = 0
            r7.<init>(r9, r8, r3)
            int r7 = r7.f1771e
            if (r7 < 0) goto Lbf
        L78:
            java.lang.Object[] r8 = r6.f1753d
            r8 = r8[r7]
            p.h r8 = (p.C0647h) r8
            u.e r8 = r8.f5763a
            java.lang.Object r8 = r8.invoke()
            Y.e r8 = (Y.e) r8
            if (r8 != 0) goto L89
            goto Lba
        L89:
            Y.e r10 = r4.d(r8)
            boolean r11 = r10.equals(r4)
            if (r11 == 0) goto L98
            int r7 = r7 + r3
            r6.a(r7, r5)
            goto Lc2
        L98:
            boolean r8 = r10.equals(r8)
            if (r8 != 0) goto Lba
            java.util.concurrent.CancellationException r8 = new java.util.concurrent.CancellationException
            java.lang.String r10 = "bringIntoView call interrupted by a newer, non-overlapping call"
            r8.<init>(r10)
            int r10 = r6.f1755f
            int r10 = r10 - r3
            if (r10 > r7) goto Lba
        Laa:
            java.lang.Object[] r11 = r6.f1753d
            r11 = r11[r7]
            p.h r11 = (p.C0647h) r11
            M1.f r11 = r11.f5764b
            r11.C(r8)
            if (r10 == r7) goto Lba
            int r10 = r10 + 1
            goto Laa
        Lba:
            if (r7 == 0) goto Lbf
            int r7 = r7 + (-1)
            goto L78
        Lbf:
            r6.a(r9, r5)
        Lc2:
            boolean r3 = r1.f5794z
            if (r3 != 0) goto Lc9
            r1.z0()
        Lc9:
            java.lang.Object r13 = r13.p()
            if (r13 != r0) goto Ld0
            goto Ld1
        Ld0:
            r13 = r2
        Ld1:
            if (r13 != r0) goto Ld4
            return r0
        Ld4:
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            u.f r1 = (u.f) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
