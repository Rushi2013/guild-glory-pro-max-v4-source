package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class d0 implements M1.U, M1.j0 {

    /* renamed from: d  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2000d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicReferenceFieldUpdater f2001e = null;
    private volatile java.lang.Object _parentHandle;
    private volatile java.lang.Object _state;

    static {
            java.lang.String r0 = "_state"
            java.lang.Class<M1.d0> r1 = M1.d0.class
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            M1.d0.f2000d = r0
            java.lang.String r0 = "_parentHandle"
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = java.util.concurrent.atomic.AtomicReferenceFieldUpdater.newUpdater(r1, r2, r0)
            M1.d0.f2001e = r0
            return
    }

    public d0(boolean r1) {
            r0 = this;
            r0.<init>()
            if (r1 == 0) goto L8
            M1.G r1 = M1.AbstractC0157x.f2045j
            goto La
        L8:
            M1.G r1 = M1.AbstractC0157x.f2044i
        La:
            r0._state = r1
            return
    }

    public static M1.C0144j W(R1.j r2) {
        L0:
            boolean r0 = r2.i()
            if (r0 == 0) goto L24
            R1.j r0 = r2.e()
            if (r0 != 0) goto L22
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = R1.j.f2800e
            java.lang.Object r2 = r1.get(r2)
            R1.j r2 = (R1.j) r2
        L14:
            boolean r0 = r2.i()
            if (r0 != 0) goto L1b
            goto L0
        L1b:
            java.lang.Object r2 = r1.get(r2)
            R1.j r2 = (R1.j) r2
            goto L14
        L22:
            r2 = r0
            goto L0
        L24:
            R1.j r2 = r2.h()
            boolean r0 = r2.i()
            if (r0 != 0) goto L24
            boolean r0 = r2 instanceof M1.C0144j
            if (r0 == 0) goto L35
            M1.j r2 = (M1.C0144j) r2
            return r2
        L35:
            boolean r0 = r2 instanceof M1.f0
            if (r0 == 0) goto L24
            r2 = 0
            return r2
    }

    public static java.lang.String c0(java.lang.Object r2) {
            boolean r0 = r2 instanceof M1.b0
            java.lang.String r1 = "Active"
            if (r0 == 0) goto L1a
            M1.b0 r2 = (M1.b0) r2
            boolean r0 = r2.e()
            if (r0 == 0) goto L11
            java.lang.String r1 = "Cancelling"
            goto L33
        L11:
            boolean r2 = r2.f()
            if (r2 == 0) goto L33
            java.lang.String r1 = "Completing"
            goto L33
        L1a:
            boolean r0 = r2 instanceof M1.P
            if (r0 == 0) goto L2a
            M1.P r2 = (M1.P) r2
            boolean r2 = r2.b()
            if (r2 == 0) goto L27
            goto L33
        L27:
            java.lang.String r1 = "New"
            goto L33
        L2a:
            boolean r2 = r2 instanceof M1.C0147m
            if (r2 == 0) goto L31
            java.lang.String r1 = "Cancelled"
            goto L33
        L31:
            java.lang.String r1 = "Completed"
        L33:
            return r1
    }

    public final boolean A(M1.P r7, M1.f0 r8, M1.Y r9) {
            r6 = this;
            M1.c0 r0 = new M1.c0
            r0.<init>(r9, r6, r7)
        L5:
            R1.j r7 = r8.e()
            if (r7 != 0) goto L21
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = R1.j.f2800e
            java.lang.Object r7 = r1.get(r8)
            R1.j r7 = (R1.j) r7
        L13:
            boolean r2 = r7.i()
            if (r2 != 0) goto L1a
            goto L21
        L1a:
            java.lang.Object r7 = r1.get(r7)
            R1.j r7 = (R1.j) r7
            goto L13
        L21:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = R1.j.f2800e
            r1.lazySet(r9, r7)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = R1.j.f2799d
            r1.lazySet(r9, r8)
            r0.f1996c = r8
        L2d:
            boolean r2 = r1.compareAndSet(r7, r8, r0)
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L40
            java.lang.Object r7 = r0.a(r7)
            if (r7 != 0) goto L3e
            r7 = r5
            goto L47
        L3e:
            r7 = r4
            goto L47
        L40:
            java.lang.Object r2 = r1.get(r7)
            if (r2 == r8) goto L2d
            r7 = r3
        L47:
            if (r7 == r5) goto L4c
            if (r7 == r4) goto L4d
            goto L5
        L4c:
            r3 = r5
        L4d:
            return r3
    }

    public void B(java.lang.Object r1) {
            r0 = this;
            return
    }

    public void D(java.lang.Object r1) {
            r0 = this;
            r0.B(r1)
            return
    }

    public final boolean E(java.lang.Object r10) {
            r9 = this;
            R1.u r0 = M1.AbstractC0157x.f2039d
            boolean r1 = r9.O()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L39
        La:
            java.lang.Object r0 = r9.Q()
            boolean r1 = r0 instanceof M1.P
            if (r1 == 0) goto L32
            boolean r1 = r0 instanceof M1.b0
            if (r1 == 0) goto L20
            r1 = r0
            M1.b0 r1 = (M1.b0) r1
            boolean r1 = r1.f()
            if (r1 == 0) goto L20
            goto L32
        L20:
            M1.m r1 = new M1.m
            java.lang.Throwable r4 = r9.K(r10)
            r1.<init>(r4, r2)
            java.lang.Object r0 = r9.d0(r0, r1)
            R1.u r1 = M1.AbstractC0157x.f2041f
            if (r0 == r1) goto La
            goto L34
        L32:
            R1.u r0 = M1.AbstractC0157x.f2039d
        L34:
            R1.u r1 = M1.AbstractC0157x.f2040e
            if (r0 != r1) goto L39
            return r3
        L39:
            R1.u r1 = M1.AbstractC0157x.f2039d
            if (r0 != r1) goto Lf6
            r0 = 0
            r1 = r0
        L3f:
            java.lang.Object r4 = r9.Q()
            boolean r5 = r4 instanceof M1.b0
            if (r5 == 0) goto L92
            monitor-enter(r4)
            r5 = r4
            M1.b0 r5 = (M1.b0) r5     // Catch: java.lang.Throwable -> L71
            r5.getClass()     // Catch: java.lang.Throwable -> L71
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = M1.b0.f1991g     // Catch: java.lang.Throwable -> L71
            java.lang.Object r5 = r6.get(r5)     // Catch: java.lang.Throwable -> L71
            R1.u r6 = M1.AbstractC0157x.f2043h     // Catch: java.lang.Throwable -> L71
            if (r5 != r6) goto L5a
            r5 = r3
            goto L5b
        L5a:
            r5 = r2
        L5b:
            if (r5 == 0) goto L63
            R1.u r10 = M1.AbstractC0157x.f2042g     // Catch: java.lang.Throwable -> L71
            monitor-exit(r4)
        L60:
            r0 = r10
            goto Lf6
        L63:
            r5 = r4
            M1.b0 r5 = (M1.b0) r5     // Catch: java.lang.Throwable -> L71
            boolean r5 = r5.e()     // Catch: java.lang.Throwable -> L71
            if (r1 != 0) goto L73
            java.lang.Throwable r1 = r9.K(r10)     // Catch: java.lang.Throwable -> L71
            goto L73
        L71:
            r10 = move-exception
            goto L90
        L73:
            r10 = r4
            M1.b0 r10 = (M1.b0) r10     // Catch: java.lang.Throwable -> L71
            r10.a(r1)     // Catch: java.lang.Throwable -> L71
            r10 = r4
            M1.b0 r10 = (M1.b0) r10     // Catch: java.lang.Throwable -> L71
            java.lang.Throwable r10 = r10.c()     // Catch: java.lang.Throwable -> L71
            if (r5 != 0) goto L83
            r0 = r10
        L83:
            monitor-exit(r4)
            if (r0 == 0) goto L8d
            M1.b0 r4 = (M1.b0) r4
            M1.f0 r10 = r4.f1992d
            r9.X(r10, r0)
        L8d:
            R1.u r10 = M1.AbstractC0157x.f2039d
            goto L60
        L90:
            monitor-exit(r4)
            throw r10
        L92:
            boolean r5 = r4 instanceof M1.P
            if (r5 == 0) goto Lf2
            if (r1 != 0) goto L9c
            java.lang.Throwable r1 = r9.K(r10)
        L9c:
            r5 = r4
            M1.P r5 = (M1.P) r5
            boolean r6 = r5.b()
            if (r6 == 0) goto Lc7
            M1.f0 r6 = r9.P(r5)
            if (r6 != 0) goto Lac
            goto L3f
        Lac:
            M1.b0 r7 = new M1.b0
            r7.<init>(r6, r1)
        Lb1:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = M1.d0.f2000d
            boolean r8 = r4.compareAndSet(r9, r5, r7)
            if (r8 == 0) goto Lbf
            r9.X(r6, r1)
            R1.u r10 = M1.AbstractC0157x.f2039d
            goto L60
        Lbf:
            java.lang.Object r4 = r4.get(r9)
            if (r4 == r5) goto Lb1
            goto L3f
        Lc7:
            M1.m r5 = new M1.m
            r5.<init>(r1, r2)
            java.lang.Object r5 = r9.d0(r4, r5)
            R1.u r6 = M1.AbstractC0157x.f2039d
            if (r5 == r6) goto Lda
            R1.u r4 = M1.AbstractC0157x.f2041f
            if (r5 == r4) goto L3f
            r0 = r5
            goto Lf6
        Lda:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot happen in "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        Lf2:
            R1.u r10 = M1.AbstractC0157x.f2042g
            goto L60
        Lf6:
            R1.u r10 = M1.AbstractC0157x.f2039d
            if (r0 != r10) goto Lfc
        Lfa:
            r2 = r3
            goto L10a
        Lfc:
            R1.u r10 = M1.AbstractC0157x.f2040e
            if (r0 != r10) goto L101
            goto Lfa
        L101:
            R1.u r10 = M1.AbstractC0157x.f2042g
            if (r0 != r10) goto L106
            goto L10a
        L106:
            r9.B(r0)
            goto Lfa
        L10a:
            return r2
    }

    public void F(java.util.concurrent.CancellationException r1) {
            r0 = this;
            r0.E(r1)
            return
    }

    public final boolean G(java.lang.Throwable r5) {
            r4 = this;
            boolean r0 = r4.U()
            r1 = 1
            if (r0 == 0) goto L8
            return r1
        L8:
            boolean r0 = r5 instanceof java.util.concurrent.CancellationException
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = M1.d0.f2001e
            java.lang.Object r2 = r2.get(r4)
            M1.i r2 = (M1.InterfaceC0143i) r2
            if (r2 == 0) goto L24
            M1.h0 r3 = M1.h0.f2011d
            if (r2 != r3) goto L19
            goto L24
        L19:
            boolean r5 = r2.c(r5)
            if (r5 != 0) goto L23
            if (r0 == 0) goto L22
            goto L23
        L22:
            r1 = 0
        L23:
            return r1
        L24:
            return r0
    }

    public java.lang.String H() {
            r1 = this;
            java.lang.String r0 = "Job was cancelled"
            return r0
    }

    public boolean I(java.lang.Throwable r3) {
            r2 = this;
            boolean r0 = r3 instanceof java.util.concurrent.CancellationException
            r1 = 1
            if (r0 == 0) goto L6
            return r1
        L6:
            boolean r3 = r2.E(r3)
            if (r3 == 0) goto L13
            boolean r3 = r2.N()
            if (r3 == 0) goto L13
            goto L14
        L13:
            r1 = 0
        L14:
            return r1
    }

    public final void J(M1.P r8, java.lang.Object r9) {
            r7 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.d0.f2001e
            java.lang.Object r1 = r0.get(r7)
            M1.i r1 = (M1.InterfaceC0143i) r1
            if (r1 == 0) goto L12
            r1.a()
            M1.h0 r1 = M1.h0.f2011d
            r0.set(r7, r1)
        L12:
            boolean r0 = r9 instanceof M1.C0147m
            r1 = 0
            if (r0 == 0) goto L1a
            M1.m r9 = (M1.C0147m) r9
            goto L1b
        L1a:
            r9 = r1
        L1b:
            if (r9 == 0) goto L20
            java.lang.Throwable r9 = r9.f2019a
            goto L21
        L20:
            r9 = r1
        L21:
            boolean r0 = r8 instanceof M1.Y
            java.lang.String r2 = " for "
            java.lang.String r3 = "Exception in completion handler "
            if (r0 == 0) goto L4c
            r0 = r8
            M1.Y r0 = (M1.Y) r0     // Catch: java.lang.Throwable -> L30
            r0.k(r9)     // Catch: java.lang.Throwable -> L30
            goto L96
        L30:
            r9 = move-exception
            M1.o r0 = new M1.o
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r8)
            r1.append(r2)
            r1.append(r7)
            java.lang.String r8 = r1.toString()
            r0.<init>(r8, r9)
            r7.S(r0)
            goto L96
        L4c:
            M1.f0 r8 = r8.d()
            if (r8 == 0) goto L96
            java.lang.Object r0 = r8.g()
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            D1.i.c(r0, r4)
            R1.j r0 = (R1.j) r0
        L5d:
            boolean r4 = r0.equals(r8)
            if (r4 != 0) goto L91
            boolean r4 = r0 instanceof M1.Y
            if (r4 == 0) goto L8c
            r4 = r0
            M1.Y r4 = (M1.Y) r4
            r4.k(r9)     // Catch: java.lang.Throwable -> L6e
            goto L8c
        L6e:
            r5 = move-exception
            if (r1 == 0) goto L75
            Y.f.h(r1, r5)
            goto L8c
        L75:
            M1.o r1 = new M1.o
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r3)
            r6.append(r4)
            r6.append(r2)
            r6.append(r7)
            java.lang.String r4 = r6.toString()
            r1.<init>(r4, r5)
        L8c:
            R1.j r0 = r0.h()
            goto L5d
        L91:
            if (r1 == 0) goto L96
            r7.S(r1)
        L96:
            return
    }

    public final java.lang.Throwable K(java.lang.Object r5) {
            r4 = this;
            boolean r0 = r5 instanceof java.lang.Throwable
            if (r0 == 0) goto L7
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            goto L44
        L7:
            M1.j0 r5 = (M1.j0) r5
            M1.d0 r5 = (M1.d0) r5
            java.lang.Object r0 = r5.Q()
            boolean r1 = r0 instanceof M1.b0
            r2 = 0
            if (r1 == 0) goto L1c
            r1 = r0
            M1.b0 r1 = (M1.b0) r1
            java.lang.Throwable r1 = r1.c()
            goto L2b
        L1c:
            boolean r1 = r0 instanceof M1.C0147m
            if (r1 == 0) goto L26
            r1 = r0
            M1.m r1 = (M1.C0147m) r1
            java.lang.Throwable r1 = r1.f2019a
            goto L2b
        L26:
            boolean r1 = r0 instanceof M1.P
            if (r1 != 0) goto L45
            r1 = r2
        L2b:
            boolean r3 = r1 instanceof java.util.concurrent.CancellationException
            if (r3 == 0) goto L32
            r2 = r1
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L32:
            if (r2 != 0) goto L43
            M1.V r2 = new M1.V
            java.lang.String r0 = c0(r0)
            java.lang.String r3 = "Parent job is "
            java.lang.String r0 = r3.concat(r0)
            r2.<init>(r0, r1, r5)
        L43:
            r5 = r2
        L44:
            return r5
        L45:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Cannot be cancelling child in this state: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
    }

    public final java.lang.Object L(M1.b0 r8, java.lang.Object r9) {
            r7 = this;
            boolean r0 = r9 instanceof M1.C0147m
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r9
            M1.m r0 = (M1.C0147m) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 == 0) goto Le
            java.lang.Throwable r1 = r0.f2019a
        Le:
            monitor-enter(r8)
            r8.e()     // Catch: java.lang.Throwable -> L9f
            java.util.ArrayList r0 = r8.g(r1)     // Catch: java.lang.Throwable -> L9f
            java.lang.Throwable r2 = r7.M(r8, r0)     // Catch: java.lang.Throwable -> L9f
            r3 = 1
            if (r2 == 0) goto L53
            int r4 = r0.size()     // Catch: java.lang.Throwable -> L9f
            if (r4 > r3) goto L24
            goto L53
        L24:
            int r4 = r0.size()     // Catch: java.lang.Throwable -> L9f
            java.util.IdentityHashMap r5 = new java.util.IdentityHashMap     // Catch: java.lang.Throwable -> L9f
            r5.<init>(r4)     // Catch: java.lang.Throwable -> L9f
            java.util.Set r4 = java.util.Collections.newSetFromMap(r5)     // Catch: java.lang.Throwable -> L9f
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L9f
        L35:
            boolean r5 = r0.hasNext()     // Catch: java.lang.Throwable -> L9f
            if (r5 == 0) goto L53
            java.lang.Object r5 = r0.next()     // Catch: java.lang.Throwable -> L9f
            java.lang.Throwable r5 = (java.lang.Throwable) r5     // Catch: java.lang.Throwable -> L9f
            if (r5 == r2) goto L35
            if (r5 == r2) goto L35
            boolean r6 = r5 instanceof java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L9f
            if (r6 != 0) goto L35
            boolean r6 = r4.add(r5)     // Catch: java.lang.Throwable -> L9f
            if (r6 == 0) goto L35
            Y.f.h(r2, r5)     // Catch: java.lang.Throwable -> L9f
            goto L35
        L53:
            monitor-exit(r8)
            r0 = 0
            if (r2 != 0) goto L58
            goto L60
        L58:
            if (r2 != r1) goto L5b
            goto L60
        L5b:
            M1.m r9 = new M1.m
            r9.<init>(r2, r0)
        L60:
            if (r2 == 0) goto L7b
            boolean r1 = r7.G(r2)
            if (r1 != 0) goto L6e
            boolean r1 = r7.R(r2)
            if (r1 == 0) goto L7b
        L6e:
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally"
            D1.i.c(r9, r1)
            r1 = r9
            M1.m r1 = (M1.C0147m) r1
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = M1.C0147m.f2018b
            r2.compareAndSet(r1, r0, r3)
        L7b:
            r7.Y(r9)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.d0.f2000d
            boolean r1 = r9 instanceof M1.P
            if (r1 == 0) goto L8d
            M1.Q r1 = new M1.Q
            r2 = r9
            M1.P r2 = (M1.P) r2
            r1.<init>(r2)
            goto L8e
        L8d:
            r1 = r9
        L8e:
            boolean r2 = r0.compareAndSet(r7, r8, r1)
            if (r2 == 0) goto L95
            goto L9b
        L95:
            java.lang.Object r2 = r0.get(r7)
            if (r2 == r8) goto L8e
        L9b:
            r7.J(r8, r9)
            return r9
        L9f:
            r9 = move-exception
            monitor-exit(r8)
            throw r9
    }

    public final java.lang.Throwable M(M1.b0 r4, java.util.ArrayList r5) {
            r3 = this;
            boolean r0 = r5.isEmpty()
            r1 = 0
            if (r0 == 0) goto L18
            boolean r4 = r4.e()
            if (r4 == 0) goto L17
            M1.V r4 = new M1.V
            java.lang.String r5 = r3.H()
            r4.<init>(r5, r1, r3)
            return r4
        L17:
            return r1
        L18:
            java.util.Iterator r4 = r5.iterator()
        L1c:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r4.next()
            r2 = r0
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            boolean r2 = r2 instanceof java.util.concurrent.CancellationException
            if (r2 != 0) goto L1c
            goto L2f
        L2e:
            r0 = r1
        L2f:
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            if (r0 == 0) goto L34
            return r0
        L34:
            r4 = 0
            java.lang.Object r4 = r5.get(r4)
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            boolean r0 = r4 instanceof M1.o0
            if (r0 == 0) goto L5c
            java.util.Iterator r5 = r5.iterator()
        L43:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L57
            java.lang.Object r0 = r5.next()
            r2 = r0
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            if (r2 == r4) goto L43
            boolean r2 = r2 instanceof M1.o0
            if (r2 == 0) goto L43
            r1 = r0
        L57:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            if (r1 == 0) goto L5c
            return r1
        L5c:
            return r4
    }

    public boolean N() {
            r1 = this;
            r0 = 1
            return r0
    }

    public boolean O() {
            r1 = this;
            boolean r0 = r1 instanceof M1.C0145k
            return r0
    }

    public final M1.f0 P(M1.P r4) {
            r3 = this;
            M1.f0 r0 = r4.d()
            if (r0 != 0) goto L33
            boolean r0 = r4 instanceof M1.G
            if (r0 == 0) goto L10
            M1.f0 r0 = new M1.f0
            r0.<init>()
            goto L33
        L10:
            boolean r0 = r4 instanceof M1.Y
            if (r0 == 0) goto L1b
            M1.Y r4 = (M1.Y) r4
            r3.a0(r4)
            r0 = 0
            goto L33
        L1b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "State should have list: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L33:
            return r0
    }

    public final java.lang.Object Q() {
            r2 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.d0.f2000d
            java.lang.Object r0 = r0.get(r2)
            boolean r1 = r0 instanceof R1.o
            if (r1 != 0) goto Lb
            return r0
        Lb:
            R1.o r0 = (R1.o) r0
            r0.a(r2)
            goto L0
    }

    public boolean R(java.lang.Throwable r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    public void S(M1.C0149o r1) {
            r0 = this;
            throw r1
    }

    public final void T(M1.U r4) {
            r3 = this;
            M1.h0 r0 = M1.h0.f2011d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = M1.d0.f2001e
            if (r4 != 0) goto La
            r1.set(r3, r0)
            return
        La:
            r4.f()
            M1.i r4 = r4.s(r3)
            r1.set(r3, r4)
            java.lang.Object r2 = r3.Q()
            boolean r2 = r2 instanceof M1.P
            if (r2 != 0) goto L22
            r4.a()
            r1.set(r3, r0)
        L22:
            return
    }

    public boolean U() {
            r1 = this;
            boolean r0 = r1 instanceof M1.C0137c
            return r0
    }

    public final java.lang.Object V(java.lang.Object r5) {
            r4 = this;
        L0:
            java.lang.Object r0 = r4.Q()
            java.lang.Object r0 = r4.d0(r0, r5)
            R1.u r1 = M1.AbstractC0157x.f2039d
            if (r0 != r1) goto L35
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Job "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r2 = " is already complete or completing, but is being completed with "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            boolean r2 = r5 instanceof M1.C0147m
            r3 = 0
            if (r2 == 0) goto L2c
            M1.m r5 = (M1.C0147m) r5
            goto L2d
        L2c:
            r5 = r3
        L2d:
            if (r5 == 0) goto L31
            java.lang.Throwable r3 = r5.f2019a
        L31:
            r0.<init>(r1, r3)
            throw r0
        L35:
            R1.u r1 = M1.AbstractC0157x.f2041f
            if (r0 == r1) goto L0
            return r0
    }

    public final void X(M1.f0 r7, java.lang.Throwable r8) {
            r6 = this;
            java.lang.Object r0 = r7.g()
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            D1.i.c(r0, r1)
            R1.j r0 = (R1.j) r0
            r1 = 0
        Lc:
            boolean r2 = r0.equals(r7)
            if (r2 != 0) goto L44
            boolean r2 = r0 instanceof M1.W
            if (r2 == 0) goto L3f
            r2 = r0
            M1.Y r2 = (M1.Y) r2
            r2.k(r8)     // Catch: java.lang.Throwable -> L1d
            goto L3f
        L1d:
            r3 = move-exception
            if (r1 == 0) goto L24
            Y.f.h(r1, r3)
            goto L3f
        L24:
            M1.o r1 = new M1.o
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Exception in completion handler "
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = " for "
            r4.append(r2)
            r4.append(r6)
            java.lang.String r2 = r4.toString()
            r1.<init>(r2, r3)
        L3f:
            R1.j r0 = r0.h()
            goto Lc
        L44:
            if (r1 == 0) goto L49
            r6.S(r1)
        L49:
            r6.G(r8)
            return
    }

    public void Y(java.lang.Object r1) {
            r0 = this;
            return
    }

    public void Z() {
            r0 = this;
            return
    }

    @Override // M1.U
    public void a(java.util.concurrent.CancellationException r3) {
            r2 = this;
            if (r3 != 0) goto Lc
            M1.V r3 = new M1.V
            java.lang.String r0 = r2.H()
            r1 = 0
            r3.<init>(r0, r1, r2)
        Lc:
            r2.F(r3)
            return
    }

    public final void a0(M1.Y r4) {
            r3 = this;
            M1.f0 r0 = new M1.f0
            r0.<init>()
            r4.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = R1.j.f2800e
            r1.lazySet(r0, r4)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = R1.j.f2799d
            r1.lazySet(r0, r4)
        L12:
            java.lang.Object r2 = r4.g()
            if (r2 == r4) goto L19
            goto L22
        L19:
            boolean r2 = r1.compareAndSet(r4, r4, r0)
            if (r2 == 0) goto L36
            r0.f(r4)
        L22:
            R1.j r2 = r4.h()
        L26:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.d0.f2000d
            boolean r1 = r0.compareAndSet(r3, r4, r2)
            if (r1 == 0) goto L2f
            goto L35
        L2f:
            java.lang.Object r0 = r0.get(r3)
            if (r0 == r4) goto L26
        L35:
            return
        L36:
            java.lang.Object r2 = r1.get(r4)
            if (r2 == r4) goto L19
            goto L12
    }

    @Override // M1.U
    public boolean b() {
            r2 = this;
            java.lang.Object r0 = r2.Q()
            boolean r1 = r0 instanceof M1.P
            if (r1 == 0) goto L12
            M1.P r0 = (M1.P) r0
            boolean r0 = r0.b()
            if (r0 == 0) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            return r0
    }

    public final int b0(java.lang.Object r6) {
            r5 = this;
            boolean r0 = r6 instanceof M1.G
            r1 = 1
            r2 = -1
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = M1.d0.f2000d
            r4 = 0
            if (r0 == 0) goto L24
            r0 = r6
            M1.G r0 = (M1.G) r0
            boolean r0 = r0.f1959d
            if (r0 == 0) goto L11
            return r4
        L11:
            M1.G r0 = M1.AbstractC0157x.f2045j
        L13:
            boolean r4 = r3.compareAndSet(r5, r6, r0)
            if (r4 == 0) goto L1d
            r5.Z()
            return r1
        L1d:
            java.lang.Object r4 = r3.get(r5)
            if (r4 == r6) goto L13
            return r2
        L24:
            boolean r0 = r6 instanceof M1.O
            if (r0 == 0) goto L3e
            r0 = r6
            M1.O r0 = (M1.O) r0
            M1.f0 r0 = r0.f1973d
        L2d:
            boolean r4 = r3.compareAndSet(r5, r6, r0)
            if (r4 == 0) goto L37
            r5.Z()
            return r1
        L37:
            java.lang.Object r4 = r3.get(r5)
            if (r4 == r6) goto L2d
            return r2
        L3e:
            return r4
    }

    @Override // M1.U
    public final M1.E c(boolean r8, boolean r9, kotlin.jvm.functions.Function1 r10) {
            r7 = this;
            r0 = 0
            if (r8 == 0) goto L14
            boolean r1 = r10 instanceof M1.W
            if (r1 == 0) goto Lb
            r1 = r10
            M1.W r1 = (M1.W) r1
            goto Lc
        Lb:
            r1 = r0
        Lc:
            if (r1 != 0) goto L26
            M1.S r1 = new M1.S
            r1.<init>(r10)
            goto L26
        L14:
            boolean r1 = r10 instanceof M1.Y
            if (r1 == 0) goto L1c
            r1 = r10
            M1.Y r1 = (M1.Y) r1
            goto L1d
        L1c:
            r1 = r0
        L1d:
            if (r1 == 0) goto L20
            goto L26
        L20:
            M1.T r1 = new M1.T
            r2 = 0
            r1.<init>(r2, r10)
        L26:
            r1.f1981g = r7
        L28:
            java.lang.Object r2 = r7.Q()
            boolean r3 = r2 instanceof M1.G
            if (r3 == 0) goto L67
            r3 = r2
            M1.G r3 = (M1.G) r3
            boolean r4 = r3.f1959d
            if (r4 == 0) goto L47
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = M1.d0.f2000d
        L39:
            boolean r3 = r4.compareAndSet(r7, r2, r1)
            if (r3 == 0) goto L40
            return r1
        L40:
            java.lang.Object r3 = r4.get(r7)
            if (r3 == r2) goto L39
            goto L28
        L47:
            M1.f0 r2 = new M1.f0
            r2.<init>()
            boolean r4 = r3.f1959d
            if (r4 == 0) goto L52
            r4 = r2
            goto L57
        L52:
            M1.O r4 = new M1.O
            r4.<init>(r2)
        L57:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = M1.d0.f2000d
            boolean r5 = r2.compareAndSet(r7, r3, r4)
            if (r5 == 0) goto L60
            goto L28
        L60:
            java.lang.Object r2 = r2.get(r7)
            if (r2 == r3) goto L57
            goto L28
        L67:
            boolean r3 = r2 instanceof M1.P
            if (r3 == 0) goto Lc8
            r3 = r2
            M1.P r3 = (M1.P) r3
            M1.f0 r3 = r3.d()
            if (r3 != 0) goto L7f
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.JobNode"
            D1.i.c(r2, r3)
            M1.Y r2 = (M1.Y) r2
            r7.a0(r2)
            goto L28
        L7f:
            M1.h0 r4 = M1.h0.f2011d
            if (r8 == 0) goto Lb6
            boolean r5 = r2 instanceof M1.b0
            if (r5 == 0) goto Lb6
            monitor-enter(r2)
            r5 = r2
            M1.b0 r5 = (M1.b0) r5     // Catch: java.lang.Throwable -> L9f
            java.lang.Throwable r5 = r5.c()     // Catch: java.lang.Throwable -> L9f
            if (r5 == 0) goto La1
            boolean r6 = r10 instanceof M1.C0144j     // Catch: java.lang.Throwable -> L9f
            if (r6 == 0) goto Lb2
            r6 = r2
            M1.b0 r6 = (M1.b0) r6     // Catch: java.lang.Throwable -> L9f
            boolean r6 = r6.f()     // Catch: java.lang.Throwable -> L9f
            if (r6 != 0) goto Lb2
            goto La1
        L9f:
            r8 = move-exception
            goto Lb4
        La1:
            r4 = r2
            M1.P r4 = (M1.P) r4     // Catch: java.lang.Throwable -> L9f
            boolean r4 = r7.A(r4, r3, r1)     // Catch: java.lang.Throwable -> L9f
            if (r4 != 0) goto Lad
            monitor-exit(r2)
            goto L28
        Lad:
            if (r5 != 0) goto Lb1
            monitor-exit(r2)
            return r1
        Lb1:
            r4 = r1
        Lb2:
            monitor-exit(r2)
            goto Lb7
        Lb4:
            monitor-exit(r2)
            throw r8
        Lb6:
            r5 = r0
        Lb7:
            if (r5 == 0) goto Lbf
            if (r9 == 0) goto Lbe
            r10.invoke(r5)
        Lbe:
            return r4
        Lbf:
            M1.P r2 = (M1.P) r2
            boolean r2 = r7.A(r2, r3, r1)
            if (r2 == 0) goto L28
            return r1
        Lc8:
            if (r9 == 0) goto Ld9
            boolean r8 = r2 instanceof M1.C0147m
            if (r8 == 0) goto Ld1
            M1.m r2 = (M1.C0147m) r2
            goto Ld2
        Ld1:
            r2 = r0
        Ld2:
            if (r2 == 0) goto Ld6
            java.lang.Throwable r0 = r2.f2019a
        Ld6:
            r10.invoke(r0)
        Ld9:
            M1.h0 r8 = M1.h0.f2011d
            return r8
    }

    @Override // v1.i
    public final v1.i d(v1.h r1) {
            r0 = this;
            v1.i r1 = Y.d.f0(r0, r1)
            return r1
    }

    public final java.lang.Object d0(java.lang.Object r7, java.lang.Object r8) {
            r6 = this;
            boolean r0 = r7 instanceof M1.P
            if (r0 != 0) goto L7
            R1.u r7 = M1.AbstractC0157x.f2039d
            return r7
        L7:
            boolean r0 = r7 instanceof M1.G
            if (r0 != 0) goto Lf
            boolean r0 = r7 instanceof M1.Y
            if (r0 == 0) goto L41
        Lf:
            boolean r0 = r7 instanceof M1.C0144j
            if (r0 != 0) goto L41
            boolean r0 = r8 instanceof M1.C0147m
            if (r0 != 0) goto L41
            r0 = r7
            M1.P r0 = (M1.P) r0
            boolean r7 = r8 instanceof M1.P
            if (r7 == 0) goto L28
            M1.Q r7 = new M1.Q
            r1 = r8
            M1.P r1 = (M1.P) r1
            r7.<init>(r1)
            r1 = r7
            goto L29
        L28:
            r1 = r8
        L29:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = M1.d0.f2000d
            boolean r2 = r7.compareAndSet(r6, r0, r1)
            if (r2 == 0) goto L38
            r6.Y(r8)
            r6.J(r0, r8)
            return r8
        L38:
            java.lang.Object r7 = r7.get(r6)
            if (r7 == r0) goto L29
            R1.u r7 = M1.AbstractC0157x.f2041f
            return r7
        L41:
            M1.P r7 = (M1.P) r7
            M1.f0 r0 = r6.P(r7)
            if (r0 != 0) goto L4d
            R1.u r7 = M1.AbstractC0157x.f2041f
            goto Ldf
        L4d:
            boolean r1 = r7 instanceof M1.b0
            r2 = 0
            if (r1 == 0) goto L56
            r1 = r7
            M1.b0 r1 = (M1.b0) r1
            goto L57
        L56:
            r1 = r2
        L57:
            if (r1 != 0) goto L5e
            M1.b0 r1 = new M1.b0
            r1.<init>(r0, r2)
        L5e:
            monitor-enter(r1)
            boolean r3 = r1.f()     // Catch: java.lang.Throwable -> L85
            if (r3 == 0) goto L6a
            R1.u r7 = M1.AbstractC0157x.f2039d     // Catch: java.lang.Throwable -> L85
            monitor-exit(r1)
            goto Ldf
        L6a:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = M1.b0.f1989e     // Catch: java.lang.Throwable -> L85
            r4 = 1
            r3.set(r1, r4)     // Catch: java.lang.Throwable -> L85
            if (r1 == r7) goto L87
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = M1.d0.f2000d     // Catch: java.lang.Throwable -> L85
        L74:
            boolean r5 = r3.compareAndSet(r6, r7, r1)     // Catch: java.lang.Throwable -> L85
            if (r5 == 0) goto L7b
            goto L87
        L7b:
            java.lang.Object r5 = r3.get(r6)     // Catch: java.lang.Throwable -> L85
            if (r5 == r7) goto L74
            R1.u r7 = M1.AbstractC0157x.f2041f     // Catch: java.lang.Throwable -> L85
            monitor-exit(r1)
            goto Ldf
        L85:
            r7 = move-exception
            goto Le0
        L87:
            boolean r3 = r1.e()     // Catch: java.lang.Throwable -> L85
            boolean r5 = r8 instanceof M1.C0147m     // Catch: java.lang.Throwable -> L85
            if (r5 == 0) goto L93
            r5 = r8
            M1.m r5 = (M1.C0147m) r5     // Catch: java.lang.Throwable -> L85
            goto L94
        L93:
            r5 = r2
        L94:
            if (r5 == 0) goto L9b
            java.lang.Throwable r5 = r5.f2019a     // Catch: java.lang.Throwable -> L85
            r1.a(r5)     // Catch: java.lang.Throwable -> L85
        L9b:
            java.lang.Throwable r5 = r1.c()     // Catch: java.lang.Throwable -> L85
            if (r3 != 0) goto La2
            goto La3
        La2:
            r5 = r2
        La3:
            monitor-exit(r1)
            if (r5 == 0) goto La9
            r6.X(r0, r5)
        La9:
            boolean r0 = r7 instanceof M1.C0144j
            if (r0 == 0) goto Lb1
            r0 = r7
            M1.j r0 = (M1.C0144j) r0
            goto Lb2
        Lb1:
            r0 = r2
        Lb2:
            if (r0 != 0) goto Lbf
            M1.f0 r7 = r7.d()
            if (r7 == 0) goto Lc0
            M1.j r2 = W(r7)
            goto Lc0
        Lbf:
            r2 = r0
        Lc0:
            if (r2 == 0) goto Ldb
        Lc2:
            M1.d0 r7 = r2.f2012h
            M1.a0 r0 = new M1.a0
            r0.<init>(r6, r1, r2, r8)
            r3 = 0
            M1.E r7 = M1.AbstractC0157x.l(r7, r3, r0, r4)
            M1.h0 r0 = M1.h0.f2011d
            if (r7 == r0) goto Ld5
            R1.u r7 = M1.AbstractC0157x.f2040e
            goto Ldf
        Ld5:
            M1.j r2 = W(r2)
            if (r2 != 0) goto Lc2
        Ldb:
            java.lang.Object r7 = r6.L(r1, r8)
        Ldf:
            return r7
        Le0:
            monitor-exit(r1)
            throw r7
    }

    @Override // M1.U
    public final java.util.concurrent.CancellationException e() {
            r4 = this;
            java.lang.Object r0 = r4.Q()
            boolean r1 = r0 instanceof M1.b0
            r2 = 0
            java.lang.String r3 = "Job is still new or active: "
            if (r1 == 0) goto L4c
            M1.b0 r0 = (M1.b0) r0
            java.lang.Throwable r0 = r0.c()
            if (r0 == 0) goto L36
            java.lang.Class r1 = r4.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r3 = " is cancelling"
            java.lang.String r1 = r1.concat(r3)
            boolean r3 = r0 instanceof java.util.concurrent.CancellationException
            if (r3 == 0) goto L28
            r2 = r0
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L28:
            if (r2 != 0) goto L80
            M1.V r2 = new M1.V
            if (r1 != 0) goto L32
            java.lang.String r1 = r4.H()
        L32:
            r2.<init>(r1, r0, r4)
            goto L80
        L36:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L4c:
            boolean r1 = r0 instanceof M1.P
            if (r1 != 0) goto L81
            boolean r1 = r0 instanceof M1.C0147m
            if (r1 == 0) goto L6c
            M1.m r0 = (M1.C0147m) r0
            java.lang.Throwable r0 = r0.f2019a
            boolean r1 = r0 instanceof java.util.concurrent.CancellationException
            if (r1 == 0) goto L5f
            r2 = r0
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L5f:
            if (r2 != 0) goto L80
            M1.V r1 = new M1.V
            java.lang.String r2 = r4.H()
            r1.<init>(r2, r0, r4)
            r2 = r1
            goto L80
        L6c:
            M1.V r0 = new M1.V
            java.lang.Class r1 = r4.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r3 = " has completed normally"
            java.lang.String r1 = r1.concat(r3)
            r0.<init>(r1, r2, r4)
            r2 = r0
        L80:
            return r2
        L81:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // M1.U
    public final boolean f() {
            r2 = this;
        L0:
            java.lang.Object r0 = r2.Q()
            int r0 = r2.b0(r0)
            if (r0 == 0) goto Lf
            r1 = 1
            if (r0 == r1) goto Le
            goto L0
        Le:
            return r1
        Lf:
            r0 = 0
            return r0
    }

    @Override // v1.i
    public final java.lang.Object g(java.lang.Object r1, kotlin.jvm.functions.Function2 r2) {
            r0 = this;
            java.lang.Object r1 = r2.invoke(r1, r0)
            return r1
    }

    @Override // v1.g
    public final v1.h getKey() {
            r1 = this;
            M1.t r0 = M1.C0153t.f2034e
            return r0
    }

    @Override // M1.U
    public final M1.U getParent() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = M1.d0.f2001e
            java.lang.Object r0 = r0.get(r1)
            M1.i r0 = (M1.InterfaceC0143i) r0
            if (r0 == 0) goto Lf
            M1.U r0 = r0.getParent()
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
    }

    @Override // v1.i
    public final v1.g j(v1.h r1) {
            r0 = this;
            v1.g r1 = Y.d.R(r0, r1)
            return r1
    }

    @Override // v1.i
    public final v1.i o(v1.i r1) {
            r0 = this;
            v1.i r1 = Y.d.g0(r0, r1)
            return r1
    }

    @Override // M1.U
    public final M1.E p(kotlin.jvm.functions.Function1 r3) {
            r2 = this;
            r0 = 0
            r1 = 1
            M1.E r3 = r2.c(r0, r1, r3)
            return r3
    }

    @Override // M1.U
    public final M1.InterfaceC0143i s(M1.d0 r3) {
            r2 = this;
            M1.j r0 = new M1.j
            r0.<init>(r3)
            r3 = 2
            r1 = 1
            M1.E r3 = M1.AbstractC0157x.l(r2, r1, r0, r3)
            M1.i r3 = (M1.InterfaceC0143i) r3
            return r3
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.Class r2 = r3.getClass()
            java.lang.String r2 = r2.getSimpleName()
            r1.append(r2)
            r2 = 123(0x7b, float:1.72E-43)
            r1.append(r2)
            java.lang.Object r2 = r3.Q()
            java.lang.String r2 = c0(r2)
            r1.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            r1 = 64
            r0.append(r1)
            java.lang.String r1 = M1.AbstractC0157x.h(r3)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // M1.U
    public final java.lang.Object u(x1.c r5) {
            r4 = this;
        L0:
            java.lang.Object r0 = r4.Q()
            boolean r1 = r0 instanceof M1.P
            r1.m r2 = r1.C0871m.f7018a
            if (r1 != 0) goto L12
            v1.i r5 = r5.l()
            M1.AbstractC0157x.f(r5)
            return r2
        L12:
            int r0 = r4.b0(r0)
            if (r0 < 0) goto L0
            M1.f r0 = new M1.f
            v1.d r5 = Y.h.w(r5)
            r1 = 1
            r0.<init>(r1, r5)
            r0.q()
            M1.T r5 = new M1.T
            r3 = 2
            r5.<init>(r3, r0)
            r3 = 0
            M1.E r5 = r4.c(r3, r1, r5)
            M1.F r1 = new M1.F
            r3 = 0
            r1.<init>(r3, r5)
            r0.t(r1)
            java.lang.Object r5 = r0.p()
            w1.a r0 = w1.a.f7763d
            if (r5 != r0) goto L42
            goto L43
        L42:
            r5 = r2
        L43:
            if (r5 != r0) goto L46
            return r5
        L46:
            return r2
    }
}
