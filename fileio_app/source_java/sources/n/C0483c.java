package n;
/* renamed from: n.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0483c extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public q.C0737k f5015h;

    /* renamed from: i  reason: collision with root package name */
    public int f5016i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ n.C0498s f5017j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ long f5018k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ q.C0735i f5019l;

    public C0483c(n.C0498s r1, long r2, q.C0735i r4, v1.d r5) {
            r0 = this;
            r0.f5017j = r1
            r0.f5018k = r2
            r0.f5019l = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r7, v1.d r8) {
            r6 = this;
            n.c r7 = new n.c
            long r2 = r6.f5018k
            q.i r4 = r6.f5019l
            n.s r1 = r6.f5017j
            r0 = r7
            r5 = r8
            r0.<init>(r1, r2, r4, r5)
            return r7
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r17) {
            r16 = this;
            r0 = r16
            r1 = 1
            w1.a r2 = w1.a.f7763d
            int r3 = r0.f5016i
            n.s r4 = r0.f5017j
            r5 = 2
            if (r3 == 0) goto L24
            if (r3 == r1) goto L1f
            if (r3 != r5) goto L17
            q.k r1 = r0.f5015h
            Y.d.o0(r17)
            goto L10d
        L17:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L1f:
            Y.d.o0(r17)
            goto Lf9
        L24:
            Y.d.o0(r17)
            p.a r3 = p.V.f5704r
            S.p r6 = r4.f2861d
            boolean r7 = r6.f2873p
            if (r7 == 0) goto L112
            S.p r6 = r6.f2865h
            q0.D r7 = q0.AbstractC0754f.t(r4)
            r9 = 0
        L36:
            if (r7 == 0) goto Lc4
            G.t r10 = r7.f6120y
            java.lang.Object r10 = r10.f1561f
            S.p r10 = (S.p) r10
            int r10 = r10.f2864g
            r11 = 262144(0x40000, float:3.67342E-40)
            r10 = r10 & r11
            r12 = 0
            if (r10 == 0) goto Lb1
        L46:
            if (r6 == 0) goto Lb1
            int r10 = r6.f2863f
            r10 = r10 & r11
            if (r10 == 0) goto Lae
            r10 = r6
            r13 = r12
        L4f:
            if (r10 == 0) goto Lae
            boolean r14 = r10 instanceof q0.p0
            if (r14 == 0) goto L74
            q0.p0 r10 = (q0.p0) r10
            java.lang.Object r14 = r10.t()
            boolean r14 = r3.equals(r14)
            if (r14 == 0) goto L70
            if (r9 != 0) goto L6c
            p.V r10 = (p.V) r10
            boolean r9 = r10.f5705q
            if (r9 == 0) goto L6a
            goto L6c
        L6a:
            r9 = 0
            goto L6d
        L6c:
            r9 = r1
        L6d:
            r10 = r9 ^ 1
            goto L71
        L70:
            r10 = r1
        L71:
            if (r10 != 0) goto La9
            goto Lc4
        L74:
            int r14 = r10.f2863f
            r14 = r14 & r11
            if (r14 == 0) goto La9
            boolean r14 = r10 instanceof q0.AbstractC0761m
            if (r14 == 0) goto La9
            r14 = r10
            q0.m r14 = (q0.AbstractC0761m) r14
            S.p r14 = r14.f6326r
            r15 = 0
        L83:
            if (r14 == 0) goto La6
            int r8 = r14.f2863f
            r8 = r8 & r11
            if (r8 == 0) goto La3
            int r15 = r15 + r1
            if (r15 != r1) goto L8f
            r10 = r14
            goto La3
        L8f:
            if (r13 != 0) goto L9a
            I.d r13 = new I.d
            r8 = 16
            S.p[] r8 = new S.p[r8]
            r13.<init>(r8)
        L9a:
            if (r10 == 0) goto La0
            r13.b(r10)
            r10 = r12
        La0:
            r13.b(r14)
        La3:
            S.p r14 = r14.f2866i
            goto L83
        La6:
            if (r15 != r1) goto La9
            goto L4f
        La9:
            S.p r10 = q0.AbstractC0754f.f(r13)
            goto L4f
        Lae:
            S.p r6 = r6.f2865h
            goto L46
        Lb1:
            q0.D r7 = r7.s()
            if (r7 == 0) goto Lc1
            G.t r6 = r7.f6120y
            if (r6 == 0) goto Lc1
            java.lang.Object r6 = r6.f1560e
            q0.n0 r6 = (q0.n0) r6
            goto L36
        Lc1:
            r6 = r12
            goto L36
        Lc4:
            if (r9 != 0) goto Leb
            int r3 = n.AbstractC0499t.f5120b
            android.view.View r3 = q0.AbstractC0754f.v(r4)
            android.view.ViewParent r3 = r3.getParent()
        Ld0:
            if (r3 == 0) goto Le5
            boolean r6 = r3 instanceof android.view.ViewGroup
            if (r6 == 0) goto Le5
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            boolean r6 = r3.shouldDelayChildPressedState()
            if (r6 == 0) goto Le0
            r3 = r1
            goto Le6
        Le0:
            android.view.ViewParent r3 = r3.getParent()
            goto Ld0
        Le5:
            r3 = 0
        Le6:
            if (r3 == 0) goto Le9
            goto Leb
        Le9:
            r8 = 0
            goto Lec
        Leb:
            r8 = r1
        Lec:
            if (r8 == 0) goto Lf9
            long r6 = n.AbstractC0499t.f5119a
            r0.f5016i = r1
            java.lang.Object r1 = M1.AbstractC0157x.e(r6, r0)
            if (r1 != r2) goto Lf9
            return r2
        Lf9:
            q.k r1 = new q.k
            long r6 = r0.f5018k
            r1.<init>(r6)
            r0.f5015h = r1
            r0.f5016i = r5
            q.i r3 = r0.f5019l
            java.lang.Object r3 = r3.a(r1, r0)
            if (r3 != r2) goto L10d
            return r2
        L10d:
            r4.f5104C = r1
            r1.m r1 = r1.C0871m.f7018a
            return r1
        L112:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "visitAncestors called on an unattached node"
            r1.<init>(r2)
            throw r1
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            n.c r1 = (n.C0483c) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
