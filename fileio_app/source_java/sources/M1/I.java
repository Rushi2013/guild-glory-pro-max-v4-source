package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class I implements java.lang.Runnable, java.lang.Comparable, M1.E {
    private volatile java.lang.Object _heap;

    /* renamed from: d  reason: collision with root package name */
    public long f1962d;

    /* renamed from: e  reason: collision with root package name */
    public int f1963e;

    @Override // M1.E
    public final void a() {
            r5 = this;
            monitor-enter(r5)
            java.lang.Object r0 = r5._heap     // Catch: java.lang.Throwable -> L11
            R1.u r1 = M1.AbstractC0157x.f2037b     // Catch: java.lang.Throwable -> L11
            if (r0 != r1) goto L9
            monitor-exit(r5)
            return
        L9:
            boolean r2 = r0 instanceof M1.J     // Catch: java.lang.Throwable -> L11
            r3 = 0
            if (r2 == 0) goto L13
            M1.J r0 = (M1.J) r0     // Catch: java.lang.Throwable -> L11
            goto L14
        L11:
            r0 = move-exception
            goto L31
        L13:
            r0 = r3
        L14:
            if (r0 == 0) goto L2d
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L11
            java.lang.Object r2 = r5._heap     // Catch: java.lang.Throwable -> L2a
            boolean r4 = r2 instanceof R1.x     // Catch: java.lang.Throwable -> L2a
            if (r4 == 0) goto L20
            r3 = r2
            R1.x r3 = (R1.x) r3     // Catch: java.lang.Throwable -> L2a
        L20:
            if (r3 != 0) goto L23
            goto L28
        L23:
            int r2 = r5.f1963e     // Catch: java.lang.Throwable -> L2a
            r0.b(r2)     // Catch: java.lang.Throwable -> L2a
        L28:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            goto L2d
        L2a:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L11
            throw r1     // Catch: java.lang.Throwable -> L11
        L2d:
            r5._heap = r1     // Catch: java.lang.Throwable -> L11
            monitor-exit(r5)
            return
        L31:
            monitor-exit(r5)
            throw r0
    }

    public final int b(long r9, M1.J r11, M1.K r12) {
            r8 = this;
            monitor-enter(r8)
            java.lang.Object r0 = r8._heap     // Catch: java.lang.Throwable -> L2a
            R1.u r1 = M1.AbstractC0157x.f2037b     // Catch: java.lang.Throwable -> L2a
            if (r0 != r1) goto La
            monitor-exit(r8)
            r9 = 2
            return r9
        La:
            monitor-enter(r11)     // Catch: java.lang.Throwable -> L2a
            M1.I[] r0 = r11.f2825a     // Catch: java.lang.Throwable -> L33
            r1 = 0
            if (r0 == 0) goto L13
            r0 = r0[r1]     // Catch: java.lang.Throwable -> L33
            goto L14
        L13:
            r0 = 0
        L14:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = M1.K.f1965j     // Catch: java.lang.Throwable -> L33
            r12.getClass()     // Catch: java.lang.Throwable -> L33
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = M1.K.f1967l     // Catch: java.lang.Throwable -> L33
            int r12 = r2.get(r12)     // Catch: java.lang.Throwable -> L33
            r2 = 1
            if (r12 == 0) goto L24
            r12 = r2
            goto L25
        L24:
            r12 = r1
        L25:
            if (r12 == 0) goto L2c
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r8)
            return r2
        L2a:
            r9 = move-exception
            goto L5c
        L2c:
            r2 = 0
            if (r0 != 0) goto L35
            r11.f1964c = r9     // Catch: java.lang.Throwable -> L33
            goto L49
        L33:
            r9 = move-exception
            goto L5a
        L35:
            long r4 = r0.f1962d     // Catch: java.lang.Throwable -> L33
            long r6 = r4 - r9
            int r12 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r12 < 0) goto L3e
            goto L3f
        L3e:
            r9 = r4
        L3f:
            long r4 = r11.f1964c     // Catch: java.lang.Throwable -> L33
            long r4 = r9 - r4
            int r12 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r12 <= 0) goto L49
            r11.f1964c = r9     // Catch: java.lang.Throwable -> L33
        L49:
            long r9 = r8.f1962d     // Catch: java.lang.Throwable -> L33
            long r4 = r11.f1964c     // Catch: java.lang.Throwable -> L33
            long r9 = r9 - r4
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r9 >= 0) goto L54
            r8.f1962d = r4     // Catch: java.lang.Throwable -> L33
        L54:
            r11.a(r8)     // Catch: java.lang.Throwable -> L33
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r8)
            return r1
        L5a:
            monitor-exit(r11)     // Catch: java.lang.Throwable -> L2a
            throw r9     // Catch: java.lang.Throwable -> L2a
        L5c:
            monitor-exit(r8)
            throw r9
    }

    @Override // java.lang.Comparable
    public final int compareTo(java.lang.Object r5) {
            r4 = this;
            M1.I r5 = (M1.I) r5
            long r0 = r4.f1962d
            long r2 = r5.f1962d
            long r0 = r0 - r2
            r2 = 0
            int r5 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r5 <= 0) goto Lf
            r5 = 1
            goto L14
        Lf:
            if (r5 >= 0) goto L13
            r5 = -1
            goto L14
        L13:
            r5 = 0
        L14:
            return r5
    }

    public final void d(M1.J r3) {
            r2 = this;
            java.lang.Object r0 = r2._heap
            R1.u r1 = M1.AbstractC0157x.f2037b
            if (r0 == r1) goto L9
            r2._heap = r3
            return
        L9:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Failed requirement."
            r3.<init>(r0)
            throw r3
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Delayed[nanos="
            r0.<init>(r1)
            long r1 = r3.f1962d
            r0.append(r1)
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
