package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class B implements java.util.List, E1.c {

    /* renamed from: d  reason: collision with root package name */
    public final Q.s f2588d;

    /* renamed from: e  reason: collision with root package name */
    public final int f2589e;

    /* renamed from: f  reason: collision with root package name */
    public int f2590f;

    /* renamed from: g  reason: collision with root package name */
    public int f2591g;

    public B(Q.s r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f2588d = r1
            r0.f2589e = r2
            int r1 = r1.e()
            r0.f2590f = r1
            int r3 = r3 - r2
            r0.f2591g = r3
            return
    }

    public final void a() {
            r2 = this;
            Q.s r0 = r2.f2588d
            int r0 = r0.e()
            int r1 = r2.f2590f
            if (r0 != r1) goto Lb
            return
        Lb:
            java.util.ConcurrentModificationException r0 = new java.util.ConcurrentModificationException
            r0.<init>()
            throw r0
    }

    @Override // java.util.List
    public final void add(int r2, java.lang.Object r3) {
            r1 = this;
            r1.a()
            int r0 = r1.f2589e
            int r0 = r0 + r2
            Q.s r2 = r1.f2588d
            r2.add(r0, r3)
            int r3 = r1.f2591g
            int r3 = r3 + 1
            r1.f2591g = r3
            int r2 = r2.e()
            r1.f2590f = r2
            return
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(java.lang.Object r3) {
            r2 = this;
            r2.a()
            int r0 = r2.f2591g
            int r1 = r2.f2589e
            int r1 = r1 + r0
            Q.s r0 = r2.f2588d
            r0.add(r1, r3)
            int r3 = r2.f2591g
            r1 = 1
            int r3 = r3 + r1
            r2.f2591g = r3
            int r3 = r0.e()
            r2.f2590f = r3
            return r1
    }

    @Override // java.util.List
    public final boolean addAll(int r3, java.util.Collection r4) {
            r2 = this;
            r2.a()
            int r0 = r2.f2589e
            int r3 = r3 + r0
            Q.s r0 = r2.f2588d
            boolean r3 = r0.addAll(r3, r4)
            if (r3 == 0) goto L1d
            int r1 = r2.f2591g
            int r4 = r4.size()
            int r4 = r4 + r1
            r2.f2591g = r4
            int r4 = r0.e()
            r2.f2590f = r4
        L1d:
            return r3
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(java.util.Collection r2) {
            r1 = this;
            int r0 = r1.f2591g
            boolean r2 = r1.addAll(r0, r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
            r11 = this;
            int r0 = r11.f2591g
            if (r0 <= 0) goto L84
            r11.a()
            Q.s r0 = r11.f2588d
            int r1 = r11.f2589e
            int r2 = r11.f2591g
            int r2 = r2 + r1
            r0.getClass()
        L11:
            java.lang.Object r3 = Q.t.f2663a
            monitor-enter(r3)
            Q.r r4 = r0.f2662d     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r4, r5)     // Catch: java.lang.Throwable -> L81
            Q.z r4 = Q.p.i(r4)     // Catch: java.lang.Throwable -> L81
            Q.r r4 = (Q.r) r4     // Catch: java.lang.Throwable -> L81
            int r5 = r4.f2660d     // Catch: java.lang.Throwable -> L81
            K.c r4 = r4.f2659c     // Catch: java.lang.Throwable -> L81
            monitor-exit(r3)
            D1.i.b(r4)
            K.g r6 = r4.e()
            java.util.List r7 = r6.subList(r1, r2)
            r7.clear()
            K.c r6 = r6.c()
            boolean r4 = D1.i.a(r6, r4)
            r7 = 0
            if (r4 != 0) goto L76
            Q.r r4 = r0.f2662d
            java.lang.String r8 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r4, r8)
            java.lang.Object r8 = Q.p.f2649b
            monitor-enter(r8)
            Q.i r9 = Q.p.k()     // Catch: java.lang.Throwable -> L70
            Q.z r4 = Q.p.w(r4, r0, r9)     // Catch: java.lang.Throwable -> L70
            Q.r r4 = (Q.r) r4     // Catch: java.lang.Throwable -> L70
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L70
            int r10 = r4.f2660d     // Catch: java.lang.Throwable -> L65
            if (r10 != r5) goto L67
            r4.f2659c = r6     // Catch: java.lang.Throwable -> L65
            int r10 = r10 + 1
            r4.f2660d = r10     // Catch: java.lang.Throwable -> L65
            int r5 = r4.f2661e     // Catch: java.lang.Throwable -> L65
            r6 = 1
            int r5 = r5 + r6
            r4.f2661e = r5     // Catch: java.lang.Throwable -> L65
            goto L68
        L65:
            r0 = move-exception
            goto L72
        L67:
            r6 = r7
        L68:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L70
            monitor-exit(r8)
            Q.p.n(r9, r0)
            if (r6 == 0) goto L11
            goto L76
        L70:
            r0 = move-exception
            goto L74
        L72:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L70
            throw r0     // Catch: java.lang.Throwable -> L70
        L74:
            monitor-exit(r8)
            throw r0
        L76:
            r11.f2591g = r7
            Q.s r0 = r11.f2588d
            int r0 = r0.e()
            r11.f2590f = r0
            goto L84
        L81:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L84:
            return
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(java.lang.Object r1) {
            r0 = this;
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(java.util.Collection r3) {
            r2 = this;
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            boolean r0 = r3 instanceof java.util.Collection
            r1 = 1
            if (r0 == 0) goto L11
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L11
            goto L26
        L11:
            java.util.Iterator r3 = r3.iterator()
        L15:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L26
            java.lang.Object r0 = r3.next()
            boolean r0 = r2.contains(r0)
            if (r0 != 0) goto L15
            r1 = 0
        L26:
            return r1
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            r1.a()
            int r0 = r1.f2591g
            Q.t.a(r2, r0)
            int r0 = r1.f2589e
            int r0 = r0 + r2
            Q.s r2 = r1.f2588d
            java.lang.Object r2 = r2.get(r0)
            return r2
    }

    @Override // java.util.List
    public final int indexOf(java.lang.Object r5) {
            r4 = this;
            r4.a()
            int r0 = r4.f2591g
            int r1 = r4.f2589e
            int r0 = r0 + r1
            I1.d r0 = a.AbstractC0220a.O(r1, r0)
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2b
            r2 = r0
            I1.c r2 = (I1.c) r2
            int r2 = r2.a()
            Q.s r3 = r4.f2588d
            java.lang.Object r3 = r3.get(r2)
            boolean r3 = D1.i.a(r5, r3)
            if (r3 == 0) goto L10
            int r2 = r2 - r1
            return r2
        L2b:
            r5 = -1
            return r5
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
            r1 = this;
            int r0 = r1.f2591g
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r0 = r1.listIterator(r0)
            return r0
    }

    @Override // java.util.List
    public final int lastIndexOf(java.lang.Object r4) {
            r3 = this;
            r3.a()
            int r0 = r3.f2591g
            int r1 = r3.f2589e
            int r0 = r0 + r1
            int r0 = r0 + (-1)
        La:
            if (r0 < r1) goto L1d
            Q.s r2 = r3.f2588d
            java.lang.Object r2 = r2.get(r0)
            boolean r2 = D1.i.a(r4, r2)
            if (r2 == 0) goto L1a
            int r0 = r0 - r1
            return r0
        L1a:
            int r0 = r0 + (-1)
            goto La
        L1d:
            r4 = -1
            return r4
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator() {
            r1 = this;
            r0 = 0
            java.util.ListIterator r0 = r1.listIterator(r0)
            return r0
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator(int r2) {
            r1 = this;
            r1.a()
            D1.r r0 = new D1.r
            r0.<init>()
            int r2 = r2 + (-1)
            r0.f941d = r2
            Q.A r2 = new Q.A
            r2.<init>(r0, r1)
            return r2
    }

    @Override // java.util.List
    public final java.lang.Object remove(int r3) {
            r2 = this;
            r2.a()
            int r0 = r2.f2589e
            int r0 = r0 + r3
            Q.s r3 = r2.f2588d
            java.lang.Object r0 = r3.remove(r0)
            int r1 = r2.f2591g
            int r1 = r1 + (-1)
            r2.f2591g = r1
            int r3 = r3.e()
            r2.f2590f = r3
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(java.lang.Object r1) {
            r0 = this;
            int r1 = r0.indexOf(r1)
            if (r1 < 0) goto Lb
            r0.remove(r1)
            r1 = 1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(java.util.Collection r4) {
            r3 = this;
            java.util.Iterator r4 = r4.iterator()
            r0 = 0
        L5:
            r1 = r0
        L6:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L1a
            java.lang.Object r2 = r4.next()
            boolean r2 = r3.remove(r2)
            if (r2 != 0) goto L18
            if (r1 == 0) goto L5
        L18:
            r1 = 1
            goto L6
        L1a:
            return r1
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(java.util.Collection r14) {
            r13 = this;
            r13.a()
            Q.s r0 = r13.f2588d
            int r1 = r13.f2589e
            int r2 = r13.f2591g
            int r2 = r2 + r1
            int r3 = r0.size()
        Le:
            java.lang.Object r4 = Q.t.f2663a
            monitor-enter(r4)
            Q.r r5 = r0.f2662d     // Catch: java.lang.Throwable -> L8d
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r5, r6)     // Catch: java.lang.Throwable -> L8d
            Q.z r5 = Q.p.i(r5)     // Catch: java.lang.Throwable -> L8d
            Q.r r5 = (Q.r) r5     // Catch: java.lang.Throwable -> L8d
            int r6 = r5.f2660d     // Catch: java.lang.Throwable -> L8d
            K.c r5 = r5.f2659c     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r4)
            D1.i.b(r5)
            K.g r7 = r5.e()
            java.util.List r8 = r7.subList(r1, r2)
            r8.retainAll(r14)
            K.c r7 = r7.c()
            boolean r5 = D1.i.a(r7, r5)
            r8 = 1
            r9 = 0
            if (r5 != 0) goto L74
            Q.r r5 = r0.f2662d
            java.lang.String r10 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r5, r10)
            java.lang.Object r10 = Q.p.f2649b
            monitor-enter(r10)
            Q.i r11 = Q.p.k()     // Catch: java.lang.Throwable -> L6e
            Q.z r5 = Q.p.w(r5, r0, r11)     // Catch: java.lang.Throwable -> L6e
            Q.r r5 = (Q.r) r5     // Catch: java.lang.Throwable -> L6e
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L6e
            int r12 = r5.f2660d     // Catch: java.lang.Throwable -> L63
            if (r12 != r6) goto L65
            r5.f2659c = r7     // Catch: java.lang.Throwable -> L63
            int r12 = r12 + 1
            r5.f2660d = r12     // Catch: java.lang.Throwable -> L63
            int r6 = r5.f2661e     // Catch: java.lang.Throwable -> L63
            int r6 = r6 + r8
            r5.f2661e = r6     // Catch: java.lang.Throwable -> L63
            r5 = r8
            goto L66
        L63:
            r14 = move-exception
            goto L70
        L65:
            r5 = r9
        L66:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r10)
            Q.p.n(r11, r0)
            if (r5 == 0) goto Le
            goto L74
        L6e:
            r14 = move-exception
            goto L72
        L70:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            throw r14     // Catch: java.lang.Throwable -> L6e
        L72:
            monitor-exit(r10)
            throw r14
        L74:
            int r14 = r0.size()
            int r3 = r3 - r14
            if (r3 <= 0) goto L88
            Q.s r14 = r13.f2588d
            int r14 = r14.e()
            r13.f2590f = r14
            int r14 = r13.f2591g
            int r14 = r14 - r3
            r13.f2591g = r14
        L88:
            if (r3 <= 0) goto L8b
            goto L8c
        L8b:
            r8 = r9
        L8c:
            return r8
        L8d:
            r14 = move-exception
            monitor-exit(r4)
            throw r14
    }

    @Override // java.util.List
    public final java.lang.Object set(int r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f2591g
            Q.t.a(r2, r0)
            r1.a()
            int r0 = r1.f2589e
            int r2 = r2 + r0
            Q.s r0 = r1.f2588d
            java.lang.Object r2 = r0.set(r2, r3)
            int r3 = r0.e()
            r1.f2590f = r3
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
            r1 = this;
            int r0 = r1.f2591g
            return r0
    }

    @Override // java.util.List
    public final java.util.List subList(int r3, int r4) {
            r2 = this;
            if (r3 < 0) goto La
            if (r3 > r4) goto La
            int r0 = r2.f2591g
            if (r4 > r0) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            if (r0 == 0) goto L1c
            r2.a()
            Q.B r0 = new Q.B
            int r1 = r2.f2589e
            int r3 = r3 + r1
            int r4 = r4 + r1
            Q.s r1 = r2.f2588d
            r0.<init>(r1, r3, r4)
            return r0
        L1c:
            java.lang.String r3 = "fromIndex or toIndex are out of bounds"
            G.C0089d.R(r3)
            r3 = 0
            throw r3
    }

    @Override // java.util.List, java.util.Collection
    public final java.lang.Object[] toArray() {
            r1 = this;
            java.lang.Object[] r0 = D1.h.a(r1)
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final java.lang.Object[] toArray(java.lang.Object[] r1) {
            r0 = this;
            java.lang.Object[] r1 = D1.h.b(r0, r1)
            return r1
    }
}
