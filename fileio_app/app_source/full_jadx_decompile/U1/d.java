package U1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d extends U1.h implements U1.a {

    /* renamed from: g  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2981g = null;
    private volatile java.lang.Object owner;

    static {
            java.lang.Class<java.lang.Object> r0 = java.lang.Object.class
            java.lang.String r1 = "owner"
            java.lang.Class<U1.d> r2 = U1.d.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r2, r0, r1)
            U1.d.f2981g = r0
            return
    }

    public d(boolean r1) {
            r0 = this;
            r0.<init>(r1)
            if (r1 == 0) goto L7
            r1 = 0
            goto L9
        L7:
            R1.u r1 = U1.e.f2982a
        L9:
            r0.owner = r1
            return
    }

    public final java.lang.Object c(java.lang.Object r8, x1.c r9) {
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = U1.h.f2989f
            int r1 = r0.get(r7)
            r2 = 1
            if (r1 <= r2) goto L16
        L9:
            int r1 = r0.get(r7)
            if (r1 <= r2) goto L0
            boolean r1 = r0.compareAndSet(r7, r1, r2)
            if (r1 == 0) goto L9
            goto L0
        L16:
            r3 = 0
            r4 = 2
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = U1.d.f2981g
            if (r1 > 0) goto L3e
            if (r8 != 0) goto L20
        L1e:
            r3 = r2
            goto L49
        L20:
            int r1 = r0.get(r7)
            int r1 = java.lang.Math.max(r1, r3)
            if (r1 != 0) goto L37
            java.lang.Object r1 = r5.get(r7)
            R1.u r6 = U1.e.f2982a
            if (r1 == r6) goto L20
            if (r1 != r8) goto L36
            r3 = r2
            goto L37
        L36:
            r3 = r4
        L37:
            if (r3 == r2) goto L3c
            if (r3 == r4) goto L1e
            goto L0
        L3c:
            r3 = r4
            goto L49
        L3e:
            int r6 = r1 + (-1)
            boolean r0 = r0.compareAndSet(r7, r1, r6)
            if (r0 == 0) goto L0
            r5.set(r7, r8)
        L49:
            r1.m r0 = r1.C0871m.f7018a
            if (r3 == 0) goto L94
            if (r3 == r2) goto L71
            if (r3 == r4) goto L59
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "unexpected"
            r8.<init>(r9)
            throw r8
        L59:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "This mutex is already locked by the specified owner: "
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            java.lang.String r8 = r8.toString()
            r9.<init>(r8)
            throw r9
        L71:
            v1.d r9 = Y.h.w(r9)
            M1.f r9 = M1.AbstractC0157x.j(r9)
            U1.c r1 = new U1.c     // Catch: java.lang.Throwable -> L8f
            r1.<init>(r7, r9, r8)     // Catch: java.lang.Throwable -> L8f
            r7.a(r1)     // Catch: java.lang.Throwable -> L8f
            java.lang.Object r8 = r9.p()
            w1.a r9 = w1.a.f7763d
            if (r8 != r9) goto L8a
            goto L8b
        L8a:
            r8 = r0
        L8b:
            if (r8 != r9) goto L94
            r0 = r8
            goto L94
        L8f:
            r8 = move-exception
            r9.B()
            throw r8
        L94:
            return r0
    }

    public final void d(java.lang.Object r5) {
            r4 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = U1.h.f2989f
            int r0 = r0.get(r4)
            r1 = 0
            int r0 = java.lang.Math.max(r0, r1)
            if (r0 != 0) goto L52
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = U1.d.f2981g
            java.lang.Object r1 = r0.get(r4)
            R1.u r2 = U1.e.f2982a
            if (r1 == r2) goto L0
            if (r1 == r5) goto L41
            if (r5 != 0) goto L1c
            goto L41
        L1c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "This mutex is locked by "
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r1 = ", but "
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = " is expected"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r5 = r5.toString()
            r0.<init>(r5)
            throw r0
        L41:
            boolean r3 = r0.compareAndSet(r4, r1, r2)
            if (r3 == 0) goto L4b
            r4.b()
            return
        L4b:
            java.lang.Object r3 = r0.get(r4)
            if (r3 == r1) goto L41
            goto L0
        L52:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "This mutex is not locked"
            r5.<init>(r0)
            throw r5
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Mutex@"
            r0.<init>(r1)
            java.lang.String r1 = M1.AbstractC0157x.h(r3)
            r0.append(r1)
            java.lang.String r1 = "[isLocked="
            r0.append(r1)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = U1.h.f2989f
            int r1 = r1.get(r3)
            r2 = 0
            int r1 = java.lang.Math.max(r1, r2)
            if (r1 != 0) goto L21
            r2 = 1
        L21:
            r0.append(r2)
            java.lang.String r1 = ",owner="
            r0.append(r1)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = U1.d.f2981g
            java.lang.Object r1 = r1.get(r3)
            r0.append(r1)
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
