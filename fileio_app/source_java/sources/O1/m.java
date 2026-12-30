package O1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class m extends O1.b {

    /* renamed from: o  reason: collision with root package name */
    public final int f2421o;

    public m(int r1, int r2, kotlin.jvm.functions.Function1 r3) {
            r0 = this;
            r0.<init>(r1, r3)
            r0.f2421o = r2
            r3 = 1
            if (r2 == r3) goto L28
            if (r1 < r3) goto Lb
            return
        Lb:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Buffered channel capacity must be at least 1, but "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = " was specified"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L28:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "This implementation does not support suspension for senders, use "
            r1.<init>(r2)
            java.lang.Class<O1.b> r2 = O1.b.class
            D1.e r2 = D1.u.a(r2)
            java.lang.String r2 = r2.b()
            r1.append(r2)
            java.lang.String r2 = " instead"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    public final java.lang.Object F(java.lang.Object r20, boolean r21) {
            r19 = this;
            r8 = r19
            r1.m r9 = r1.C0871m.f7018a
            int r0 = r8.f2421o
            r10 = 3
            r11 = 0
            if (r0 != r10) goto L2b
            java.lang.Object r0 = super.m(r20)
            boolean r1 = r0 instanceof O1.h
            if (r1 == 0) goto L28
            boolean r1 = r0 instanceof O1.g
            if (r1 == 0) goto L17
            goto L28
        L17:
            if (r21 == 0) goto Lee
            kotlin.jvm.functions.Function1 r0 = r8.f2393e
            if (r0 == 0) goto Lee
            r12 = r20
            M1.o r0 = R1.a.a(r0, r12, r11)
            if (r0 != 0) goto L27
            goto Lee
        L27:
            throw r0
        L28:
            r9 = r0
            goto Lee
        L2b:
            r12 = r20
            R1.u r13 = O1.d.f2398d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = O1.b.f2387j
            java.lang.Object r0 = r0.get(r8)
            O1.j r0 = (O1.j) r0
        L37:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = O1.b.f2383f
            long r1 = r1.getAndIncrement(r8)
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r14 = r1 & r3
            r3 = 0
            boolean r16 = r8.u(r1, r3)
            int r7 = O1.d.f2396b
            long r4 = (long) r7
            long r1 = r14 / r4
            long r11 = r14 % r4
            int r11 = (int) r11
            r21 = r11
            long r10 = r0.f2815f
            int r3 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r3 == 0) goto L73
            O1.j r1 = O1.b.b(r8, r1, r0)
            if (r1 != 0) goto L71
            if (r16 == 0) goto L6c
            java.lang.Throwable r0 = r19.q()
            O1.g r9 = new O1.g
            r9.<init>(r0)
            goto Lee
        L6c:
            r12 = r20
            r10 = 3
            r11 = 0
            goto L37
        L71:
            r10 = r1
            goto L74
        L73:
            r10 = r0
        L74:
            r0 = r19
            r1 = r10
            r2 = r21
            r3 = r20
            r17 = r4
            r4 = r14
            r6 = r13
            r11 = r7
            r7 = r16
            int r0 = O1.b.d(r0, r1, r2, r3, r4, r6, r7)
            if (r0 == 0) goto Leb
            r1 = 1
            if (r0 == r1) goto Lee
            r1 = 2
            if (r0 == r1) goto Lc0
            r1 = 3
            if (r0 == r1) goto Lb8
            r2 = 4
            if (r0 == r2) goto La1
            r2 = 5
            if (r0 == r2) goto L98
            goto L9b
        L98:
            r10.a()
        L9b:
            r12 = r20
            r0 = r10
            r11 = 0
            r10 = r1
            goto L37
        La1:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = O1.b.f2384g
            long r0 = r0.get(r8)
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r0 >= 0) goto Lae
            r10.a()
        Lae:
            java.lang.Throwable r0 = r19.q()
            O1.g r9 = new O1.g
            r9.<init>(r0)
            goto Lee
        Lb8:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "unexpected"
            r0.<init>(r1)
            throw r0
        Lc0:
            if (r16 == 0) goto Lcf
            r10.h()
            java.lang.Throwable r0 = r19.q()
            O1.g r9 = new O1.g
            r9.<init>(r0)
            goto Lee
        Lcf:
            boolean r0 = r13 instanceof M1.s0
            if (r0 == 0) goto Ld7
            r0 = r13
            M1.s0 r0 = (M1.s0) r0
            goto Ld8
        Ld7:
            r0 = 0
        Ld8:
            if (r0 == 0) goto Ldf
            int r11 = r21 + r11
            r0.a(r10, r11)
        Ldf:
            long r0 = r10.f2815f
            long r0 = r0 * r17
            r2 = r21
            long r2 = (long) r2
            long r0 = r0 + r2
            r8.j(r0)
            goto Lee
        Leb:
            r10.a()
        Lee:
            return r9
    }

    @Override // O1.b, O1.q
    public final java.lang.Object m(java.lang.Object r2) {
            r1 = this;
            r0 = 0
            java.lang.Object r2 = r1.F(r2, r0)
            return r2
    }

    @Override // O1.b, O1.q
    public final java.lang.Object t(java.lang.Object r2, v1.d r3) {
            r1 = this;
            r3 = 1
            java.lang.Object r3 = r1.F(r2, r3)
            boolean r3 = r3 instanceof O1.g
            if (r3 == 0) goto L21
            kotlin.jvm.functions.Function1 r3 = r1.f2393e
            if (r3 == 0) goto L1c
            r0 = 0
            M1.o r2 = R1.a.a(r3, r2, r0)
            if (r2 == 0) goto L1c
            java.lang.Throwable r3 = r1.q()
            Y.f.h(r2, r3)
            throw r2
        L1c:
            java.lang.Throwable r2 = r1.q()
            throw r2
        L21:
            r1.m r2 = r1.C0871m.f7018a
            return r2
    }

    @Override // O1.b
    public final boolean v() {
            r2 = this;
            r0 = 2
            int r1 = r2.f2421o
            if (r1 != r0) goto L7
            r0 = 1
            goto L8
        L7:
            r0 = 0
        L8:
            return r0
    }
}
