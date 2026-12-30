package O1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j extends R1.s {

    /* renamed from: h  reason: collision with root package name */
    public final O1.b f2419h;

    /* renamed from: i  reason: collision with root package name */
    public final java.util.concurrent.atomic.AtomicReferenceArray f2420i;

    public j(long r1, O1.j r3, O1.b r4, int r5) {
            r0 = this;
            r0.<init>(r1, r3, r5)
            r0.f2419h = r4
            java.util.concurrent.atomic.AtomicReferenceArray r1 = new java.util.concurrent.atomic.AtomicReferenceArray
            int r2 = O1.d.f2396b
            int r2 = r2 * 2
            r1.<init>(r2)
            r0.f2420i = r1
            return
    }

    @Override // R1.s
    public final int f() {
            r1 = this;
            int r0 = O1.d.f2396b
            return r0
    }

    @Override // R1.s
    public final void g(int r7, v1.i r8) {
            r6 = this;
            int r0 = O1.d.f2396b
            if (r7 < r0) goto L6
            r1 = 1
            goto L7
        L6:
            r1 = 0
        L7:
            if (r1 == 0) goto La
            int r7 = r7 - r0
        La:
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r6.f2420i
            int r2 = r7 * 2
            java.lang.Object r0 = r0.get(r2)
        L12:
            java.lang.Object r2 = r6.k(r7)
            boolean r3 = r2 instanceof M1.s0
            O1.b r4 = r6.f2419h
            r5 = 0
            if (r3 != 0) goto L71
            boolean r3 = r2 instanceof O1.r
            if (r3 == 0) goto L22
            goto L71
        L22:
            R1.u r3 = O1.d.f2404j
            if (r2 == r3) goto L5b
            R1.u r3 = O1.d.f2405k
            if (r2 != r3) goto L2b
            goto L5b
        L2b:
            R1.u r3 = O1.d.f2401g
            if (r2 == r3) goto L12
            R1.u r3 = O1.d.f2400f
            if (r2 != r3) goto L34
            goto L12
        L34:
            R1.u r7 = O1.d.f2403i
            if (r2 == r7) goto L5a
            R1.u r7 = O1.d.f2398d
            if (r2 != r7) goto L3d
            goto L5a
        L3d:
            R1.u r7 = O1.d.f2406l
            if (r2 != r7) goto L42
            return
        L42:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "unexpected state: "
            r8.<init>(r0)
            r8.append(r2)
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L5a:
            return
        L5b:
            r6.m(r7, r5)
            if (r1 == 0) goto L70
            D1.i.b(r4)
            kotlin.jvm.functions.Function1 r7 = r4.f2393e
            if (r7 == 0) goto L70
            M1.o r7 = R1.a.a(r7, r0, r5)
            if (r7 == 0) goto L70
            M1.AbstractC0157x.k(r7, r8)
        L70:
            return
        L71:
            if (r1 == 0) goto L76
            R1.u r3 = O1.d.f2404j
            goto L78
        L76:
            R1.u r3 = O1.d.f2405k
        L78:
            boolean r2 = r6.j(r2, r7, r3)
            if (r2 == 0) goto L12
            r6.m(r7, r5)
            r2 = r1 ^ 1
            r6.l(r7, r2)
            if (r1 == 0) goto L98
            D1.i.b(r4)
            kotlin.jvm.functions.Function1 r7 = r4.f2393e
            if (r7 == 0) goto L98
            M1.o r7 = R1.a.a(r7, r0, r5)
            if (r7 == 0) goto L98
            M1.AbstractC0157x.k(r7, r8)
        L98:
            return
    }

    public final boolean j(java.lang.Object r4, int r5, java.lang.Object r6) {
            r3 = this;
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r3.f2420i
            int r5 = r5 * 2
            r1 = 1
            int r5 = r5 + r1
        L6:
            boolean r2 = r0.compareAndSet(r5, r4, r6)
            if (r2 == 0) goto Ld
            goto L14
        Ld:
            java.lang.Object r2 = r0.get(r5)
            if (r2 == r4) goto L6
            r1 = 0
        L14:
            return r1
    }

    public final java.lang.Object k(int r2) {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r1.f2420i
            int r2 = r2 * 2
            int r2 = r2 + 1
            java.lang.Object r2 = r0.get(r2)
            return r2
    }

    public final void l(int r5, boolean r6) {
            r4 = this;
            if (r6 == 0) goto L12
            O1.b r6 = r4.f2419h
            D1.i.b(r6)
            int r0 = O1.d.f2396b
            long r0 = (long) r0
            long r2 = r4.f2815f
            long r2 = r2 * r0
            long r0 = (long) r5
            long r2 = r2 + r0
            r6.E(r2)
        L12:
            r4.h()
            return
    }

    public final void m(int r2, java.lang.Object r3) {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r1.f2420i
            int r2 = r2 * 2
            r0.lazySet(r2, r3)
            return
    }

    public final void n(int r2, R1.u r3) {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r1.f2420i
            int r2 = r2 * 2
            int r2 = r2 + 1
            r0.set(r2, r3)
            return
    }
}
