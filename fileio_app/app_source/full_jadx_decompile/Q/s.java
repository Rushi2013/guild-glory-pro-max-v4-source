package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class s implements Q.x, java.util.List, java.util.RandomAccess, E1.c {

    /* renamed from: d  reason: collision with root package name */
    public Q.r f2662d;

    public s() {
            r3 = this;
            r3.<init>()
            K.j r0 = K.j.f1811e
            Q.r r1 = new Q.r
            r1.<init>(r0)
            F0.n r2 = Q.p.f2648a
            java.lang.Object r2 = r2.g()
            if (r2 == 0) goto L1c
            Q.r r2 = new Q.r
            r2.<init>(r0)
            r0 = 1
            r2.f2691a = r0
            r1.f2692b = r2
        L1c:
            r3.f2662d = r1
            return
    }

    @Override // Q.x
    public final void a(Q.z r2) {
            r1 = this;
            Q.r r0 = r1.f2662d
            r2.f2692b = r0
            Q.r r2 = (Q.r) r2
            r1.f2662d = r2
            return
    }

    @Override // java.util.List
    public final void add(int r8, java.lang.Object r9) {
            r7 = this;
        L0:
            java.lang.Object r0 = Q.t.f2663a
            monitor-enter(r0)
            Q.r r1 = r7.f2662d     // Catch: java.lang.Throwable -> L5a
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r1, r2)     // Catch: java.lang.Throwable -> L5a
            Q.z r1 = Q.p.i(r1)     // Catch: java.lang.Throwable -> L5a
            Q.r r1 = (Q.r) r1     // Catch: java.lang.Throwable -> L5a
            int r2 = r1.f2660d     // Catch: java.lang.Throwable -> L5a
            K.c r1 = r1.f2659c     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r0)
            D1.i.b(r1)
            K.c r3 = r1.b(r8, r9)
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L23
            goto L53
        L23:
            Q.r r1 = r7.f2662d
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r1, r4)
            java.lang.Object r4 = Q.p.f2649b
            monitor-enter(r4)
            Q.i r5 = Q.p.k()     // Catch: java.lang.Throwable -> L54
            Q.z r1 = Q.p.w(r1, r7, r5)     // Catch: java.lang.Throwable -> L54
            Q.r r1 = (Q.r) r1     // Catch: java.lang.Throwable -> L54
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L54
            int r6 = r1.f2660d     // Catch: java.lang.Throwable -> L49
            if (r6 != r2) goto L4b
            r1.f2659c = r3     // Catch: java.lang.Throwable -> L49
            int r2 = r1.f2661e     // Catch: java.lang.Throwable -> L49
            r3 = 1
            int r2 = r2 + r3
            r1.f2661e = r2     // Catch: java.lang.Throwable -> L49
            int r6 = r6 + 1
            r1.f2660d = r6     // Catch: java.lang.Throwable -> L49
            goto L4c
        L49:
            r8 = move-exception
            goto L56
        L4b:
            r3 = 0
        L4c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            monitor-exit(r4)
            Q.p.n(r5, r7)
            if (r3 == 0) goto L0
        L53:
            return
        L54:
            r8 = move-exception
            goto L58
        L56:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            throw r8     // Catch: java.lang.Throwable -> L54
        L58:
            monitor-exit(r4)
            throw r8
        L5a:
            r8 = move-exception
            monitor-exit(r0)
            throw r8
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(java.lang.Object r10) {
            r9 = this;
        L0:
            java.lang.Object r0 = Q.t.f2663a
            monitor-enter(r0)
            Q.r r1 = r9.f2662d     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r1, r2)     // Catch: java.lang.Throwable -> L5c
            Q.z r1 = Q.p.i(r1)     // Catch: java.lang.Throwable -> L5c
            Q.r r1 = (Q.r) r1     // Catch: java.lang.Throwable -> L5c
            int r2 = r1.f2660d     // Catch: java.lang.Throwable -> L5c
            K.c r1 = r1.f2659c     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r0)
            D1.i.b(r1)
            K.c r3 = r1.c(r10)
            boolean r1 = r3.equals(r1)
            r4 = 0
            if (r1 == 0) goto L24
            goto L55
        L24:
            Q.r r1 = r9.f2662d
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r1, r5)
            java.lang.Object r5 = Q.p.f2649b
            monitor-enter(r5)
            Q.i r6 = Q.p.k()     // Catch: java.lang.Throwable -> L56
            Q.z r1 = Q.p.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L56
            Q.r r1 = (Q.r) r1     // Catch: java.lang.Throwable -> L56
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L56
            int r7 = r1.f2660d     // Catch: java.lang.Throwable -> L4b
            r8 = 1
            if (r7 != r2) goto L4d
            r1.f2659c = r3     // Catch: java.lang.Throwable -> L4b
            int r2 = r1.f2661e     // Catch: java.lang.Throwable -> L4b
            int r2 = r2 + r8
            r1.f2661e = r2     // Catch: java.lang.Throwable -> L4b
            int r7 = r7 + 1
            r1.f2660d = r7     // Catch: java.lang.Throwable -> L4b
            r4 = r8
            goto L4d
        L4b:
            r10 = move-exception
            goto L58
        L4d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r5)
            Q.p.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L55:
            return r4
        L56:
            r10 = move-exception
            goto L5a
        L58:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            throw r10     // Catch: java.lang.Throwable -> L56
        L5a:
            monitor-exit(r5)
            throw r10
        L5c:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
    }

    @Override // java.util.List
    public final boolean addAll(int r2, java.util.Collection r3) {
            r1 = this;
            D.f0 r0 = new D.f0
            r0.<init>(r2, r3)
            boolean r2 = r1.f(r0)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(java.util.Collection r10) {
            r9 = this;
        L0:
            java.lang.Object r0 = Q.t.f2663a
            monitor-enter(r0)
            Q.r r1 = r9.f2662d     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r1, r2)     // Catch: java.lang.Throwable -> L5c
            Q.z r1 = Q.p.i(r1)     // Catch: java.lang.Throwable -> L5c
            Q.r r1 = (Q.r) r1     // Catch: java.lang.Throwable -> L5c
            int r2 = r1.f2660d     // Catch: java.lang.Throwable -> L5c
            K.c r1 = r1.f2659c     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r0)
            D1.i.b(r1)
            K.c r3 = r1.d(r10)
            boolean r1 = D1.i.a(r3, r1)
            r4 = 0
            if (r1 == 0) goto L24
            goto L55
        L24:
            Q.r r1 = r9.f2662d
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r1, r5)
            java.lang.Object r5 = Q.p.f2649b
            monitor-enter(r5)
            Q.i r6 = Q.p.k()     // Catch: java.lang.Throwable -> L56
            Q.z r1 = Q.p.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L56
            Q.r r1 = (Q.r) r1     // Catch: java.lang.Throwable -> L56
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L56
            int r7 = r1.f2660d     // Catch: java.lang.Throwable -> L4b
            r8 = 1
            if (r7 != r2) goto L4d
            r1.f2659c = r3     // Catch: java.lang.Throwable -> L4b
            int r2 = r1.f2661e     // Catch: java.lang.Throwable -> L4b
            int r2 = r2 + r8
            r1.f2661e = r2     // Catch: java.lang.Throwable -> L4b
            int r7 = r7 + 1
            r1.f2660d = r7     // Catch: java.lang.Throwable -> L4b
            r4 = r8
            goto L4d
        L4b:
            r10 = move-exception
            goto L58
        L4d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r5)
            Q.p.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L55:
            return r4
        L56:
            r10 = move-exception
            goto L5a
        L58:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            throw r10     // Catch: java.lang.Throwable -> L56
        L5a:
            monitor-exit(r5)
            throw r10
        L5c:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
    }

    @Override // Q.x
    public final Q.z b() {
            r1 = this;
            Q.r r0 = r1.f2662d
            return r0
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
            r5 = this;
            Q.r r0 = r5.f2662d
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r0, r1)
            java.lang.Object r1 = Q.p.f2649b
            monitor-enter(r1)
            Q.i r2 = Q.p.k()     // Catch: java.lang.Throwable -> L2d
            Q.z r0 = Q.p.w(r0, r5, r2)     // Catch: java.lang.Throwable -> L2d
            Q.r r0 = (Q.r) r0     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r3 = Q.t.f2663a     // Catch: java.lang.Throwable -> L2d
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L2d
            K.j r4 = K.j.f1811e     // Catch: java.lang.Throwable -> L2f
            r0.f2659c = r4     // Catch: java.lang.Throwable -> L2f
            int r4 = r0.f2660d     // Catch: java.lang.Throwable -> L2f
            int r4 = r4 + 1
            r0.f2660d = r4     // Catch: java.lang.Throwable -> L2f
            int r4 = r0.f2661e     // Catch: java.lang.Throwable -> L2f
            int r4 = r4 + 1
            r0.f2661e = r4     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2d
            monitor-exit(r1)
            Q.p.n(r2, r5)
            return
        L2d:
            r0 = move-exception
            goto L32
        L2f:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2d
            throw r0     // Catch: java.lang.Throwable -> L2d
        L32:
            monitor-exit(r1)
            throw r0
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(java.lang.Object r2) {
            r1 = this;
            Q.r r0 = r1.d()
            K.c r0 = r0.f2659c
            boolean r2 = r0.contains(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(java.util.Collection r2) {
            r1 = this;
            Q.r r0 = r1.d()
            K.c r0 = r0.f2659c
            boolean r2 = r0.containsAll(r2)
            return r2
    }

    public final Q.r d() {
            r2 = this;
            Q.r r0 = r2.f2662d
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r0, r1)
            Q.z r0 = Q.p.t(r0, r2)
            Q.r r0 = (Q.r) r0
            return r0
    }

    public final int e() {
            r2 = this;
            Q.r r0 = r2.f2662d
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r0, r1)
            Q.z r0 = Q.p.i(r0)
            Q.r r0 = (Q.r) r0
            int r0 = r0.f2661e
            return r0
    }

    public final boolean f(kotlin.jvm.functions.Function1 r9) {
            r8 = this;
        L0:
            java.lang.Object r0 = Q.t.f2663a
            monitor-enter(r0)
            Q.r r1 = r8.f2662d     // Catch: java.lang.Throwable -> L68
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r1, r2)     // Catch: java.lang.Throwable -> L68
            Q.z r1 = Q.p.i(r1)     // Catch: java.lang.Throwable -> L68
            Q.r r1 = (Q.r) r1     // Catch: java.lang.Throwable -> L68
            int r2 = r1.f2660d     // Catch: java.lang.Throwable -> L68
            K.c r1 = r1.f2659c     // Catch: java.lang.Throwable -> L68
            monitor-exit(r0)
            D1.i.b(r1)
            K.g r3 = r1.e()
            java.lang.Object r4 = r9.invoke(r3)
            K.c r3 = r3.c()
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L61
            Q.r r1 = r8.f2662d
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r1, r5)
            java.lang.Object r5 = Q.p.f2649b
            monitor-enter(r5)
            Q.i r6 = Q.p.k()     // Catch: java.lang.Throwable -> L5b
            Q.z r1 = Q.p.w(r1, r8, r6)     // Catch: java.lang.Throwable -> L5b
            Q.r r1 = (Q.r) r1     // Catch: java.lang.Throwable -> L5b
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L5b
            int r7 = r1.f2660d     // Catch: java.lang.Throwable -> L50
            if (r7 != r2) goto L52
            r1.f2659c = r3     // Catch: java.lang.Throwable -> L50
            int r7 = r7 + 1
            r1.f2660d = r7     // Catch: java.lang.Throwable -> L50
            int r2 = r1.f2661e     // Catch: java.lang.Throwable -> L50
            r3 = 1
            int r2 = r2 + r3
            r1.f2661e = r2     // Catch: java.lang.Throwable -> L50
            goto L53
        L50:
            r9 = move-exception
            goto L5d
        L52:
            r3 = 0
        L53:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r5)
            Q.p.n(r6, r8)
            if (r3 == 0) goto L0
            goto L61
        L5b:
            r9 = move-exception
            goto L5f
        L5d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5b
            throw r9     // Catch: java.lang.Throwable -> L5b
        L5f:
            monitor-exit(r5)
            throw r9
        L61:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r9 = r4.booleanValue()
            return r9
        L68:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
    }

    @Override // java.util.List
    public final java.lang.Object get(int r2) {
            r1 = this;
            Q.r r0 = r1.d()
            K.c r0 = r0.f2659c
            java.lang.Object r2 = r0.get(r2)
            return r2
    }

    @Override // java.util.List
    public final int indexOf(java.lang.Object r2) {
            r1 = this;
            Q.r r0 = r1.d()
            K.c r0 = r0.f2659c
            int r2 = r0.indexOf(r2)
            return r2
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
            r1 = this;
            Q.r r0 = r1.d()
            K.c r0 = r0.f2659c
            s1.a r0 = (s1.a) r0
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final java.util.Iterator iterator() {
            r1 = this;
            java.util.ListIterator r0 = r1.listIterator()
            return r0
    }

    @Override // java.util.List
    public final int lastIndexOf(java.lang.Object r2) {
            r1 = this;
            Q.r r0 = r1.d()
            K.c r0 = r0.f2659c
            int r2 = r0.lastIndexOf(r2)
            return r2
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator() {
            r2 = this;
            Q.w r0 = new Q.w
            r1 = 0
            r0.<init>(r2, r1)
            return r0
    }

    @Override // java.util.List
    public final java.util.ListIterator listIterator(int r2) {
            r1 = this;
            Q.w r0 = new Q.w
            r0.<init>(r1, r2)
            return r0
    }

    @Override // java.util.List
    public final java.lang.Object remove(int r9) {
            r8 = this;
            java.lang.Object r0 = r8.get(r9)
        L4:
            java.lang.Object r1 = Q.t.f2663a
            monitor-enter(r1)
            Q.r r2 = r8.f2662d     // Catch: java.lang.Throwable -> L5e
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r2, r3)     // Catch: java.lang.Throwable -> L5e
            Q.z r2 = Q.p.i(r2)     // Catch: java.lang.Throwable -> L5e
            Q.r r2 = (Q.r) r2     // Catch: java.lang.Throwable -> L5e
            int r3 = r2.f2660d     // Catch: java.lang.Throwable -> L5e
            K.c r2 = r2.f2659c     // Catch: java.lang.Throwable -> L5e
            monitor-exit(r1)
            D1.i.b(r2)
            K.c r4 = r2.g(r9)
            boolean r2 = D1.i.a(r4, r2)
            if (r2 == 0) goto L27
            goto L57
        L27:
            Q.r r2 = r8.f2662d
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r2, r5)
            java.lang.Object r5 = Q.p.f2649b
            monitor-enter(r5)
            Q.i r6 = Q.p.k()     // Catch: java.lang.Throwable -> L58
            Q.z r2 = Q.p.w(r2, r8, r6)     // Catch: java.lang.Throwable -> L58
            Q.r r2 = (Q.r) r2     // Catch: java.lang.Throwable -> L58
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L58
            int r7 = r2.f2660d     // Catch: java.lang.Throwable -> L4d
            if (r7 != r3) goto L4f
            r2.f2659c = r4     // Catch: java.lang.Throwable -> L4d
            int r3 = r2.f2661e     // Catch: java.lang.Throwable -> L4d
            r4 = 1
            int r3 = r3 + r4
            r2.f2661e = r3     // Catch: java.lang.Throwable -> L4d
            int r7 = r7 + 1
            r2.f2660d = r7     // Catch: java.lang.Throwable -> L4d
            goto L50
        L4d:
            r9 = move-exception
            goto L5a
        L4f:
            r4 = 0
        L50:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L58
            monitor-exit(r5)
            Q.p.n(r6, r8)
            if (r4 == 0) goto L4
        L57:
            return r0
        L58:
            r9 = move-exception
            goto L5c
        L5a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L58
            throw r9     // Catch: java.lang.Throwable -> L58
        L5c:
            monitor-exit(r5)
            throw r9
        L5e:
            r9 = move-exception
            monitor-exit(r1)
            throw r9
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(java.lang.Object r10) {
            r9 = this;
        L0:
            java.lang.Object r0 = Q.t.f2663a
            monitor-enter(r0)
            Q.r r1 = r9.f2662d     // Catch: java.lang.Throwable -> L65
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r1, r2)     // Catch: java.lang.Throwable -> L65
            Q.z r1 = Q.p.i(r1)     // Catch: java.lang.Throwable -> L65
            Q.r r1 = (Q.r) r1     // Catch: java.lang.Throwable -> L65
            int r2 = r1.f2660d     // Catch: java.lang.Throwable -> L65
            K.c r1 = r1.f2659c     // Catch: java.lang.Throwable -> L65
            monitor-exit(r0)
            D1.i.b(r1)
            int r3 = r1.indexOf(r10)
            r4 = -1
            if (r3 == r4) goto L24
            K.c r3 = r1.g(r3)
            goto L25
        L24:
            r3 = r1
        L25:
            boolean r1 = D1.i.a(r3, r1)
            r4 = 0
            if (r1 == 0) goto L2d
            goto L5e
        L2d:
            Q.r r1 = r9.f2662d
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r1, r5)
            java.lang.Object r5 = Q.p.f2649b
            monitor-enter(r5)
            Q.i r6 = Q.p.k()     // Catch: java.lang.Throwable -> L5f
            Q.z r1 = Q.p.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L5f
            Q.r r1 = (Q.r) r1     // Catch: java.lang.Throwable -> L5f
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L5f
            int r7 = r1.f2660d     // Catch: java.lang.Throwable -> L54
            r8 = 1
            if (r7 != r2) goto L56
            r1.f2659c = r3     // Catch: java.lang.Throwable -> L54
            int r2 = r1.f2661e     // Catch: java.lang.Throwable -> L54
            int r2 = r2 + r8
            r1.f2661e = r2     // Catch: java.lang.Throwable -> L54
            int r7 = r7 + 1
            r1.f2660d = r7     // Catch: java.lang.Throwable -> L54
            r4 = r8
            goto L56
        L54:
            r10 = move-exception
            goto L61
        L56:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5f
            monitor-exit(r5)
            Q.p.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L5e:
            return r4
        L5f:
            r10 = move-exception
            goto L63
        L61:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5f
            throw r10     // Catch: java.lang.Throwable -> L5f
        L63:
            monitor-exit(r5)
            throw r10
        L65:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(java.util.Collection r10) {
            r9 = this;
        L0:
            java.lang.Object r0 = Q.t.f2663a
            monitor-enter(r0)
            Q.r r1 = r9.f2662d     // Catch: java.lang.Throwable -> L62
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r1, r2)     // Catch: java.lang.Throwable -> L62
            Q.z r1 = Q.p.i(r1)     // Catch: java.lang.Throwable -> L62
            Q.r r1 = (Q.r) r1     // Catch: java.lang.Throwable -> L62
            int r2 = r1.f2660d     // Catch: java.lang.Throwable -> L62
            K.c r1 = r1.f2659c     // Catch: java.lang.Throwable -> L62
            monitor-exit(r0)
            D1.i.b(r1)
            K.b r3 = new K.b
            r4 = 0
            r3.<init>(r4, r10)
            K.c r3 = r1.f(r3)
            boolean r1 = D1.i.a(r3, r1)
            r4 = 0
            if (r1 == 0) goto L2a
            goto L5b
        L2a:
            Q.r r1 = r9.f2662d
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r1, r5)
            java.lang.Object r5 = Q.p.f2649b
            monitor-enter(r5)
            Q.i r6 = Q.p.k()     // Catch: java.lang.Throwable -> L5c
            Q.z r1 = Q.p.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L5c
            Q.r r1 = (Q.r) r1     // Catch: java.lang.Throwable -> L5c
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L5c
            int r7 = r1.f2660d     // Catch: java.lang.Throwable -> L51
            r8 = 1
            if (r7 != r2) goto L53
            r1.f2659c = r3     // Catch: java.lang.Throwable -> L51
            int r2 = r1.f2661e     // Catch: java.lang.Throwable -> L51
            int r2 = r2 + r8
            r1.f2661e = r2     // Catch: java.lang.Throwable -> L51
            int r7 = r7 + 1
            r1.f2660d = r7     // Catch: java.lang.Throwable -> L51
            r4 = r8
            goto L53
        L51:
            r10 = move-exception
            goto L5e
        L53:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r5)
            Q.p.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L5b:
            return r4
        L5c:
            r10 = move-exception
            goto L60
        L5e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            throw r10     // Catch: java.lang.Throwable -> L5c
        L60:
            monitor-exit(r5)
            throw r10
        L62:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(java.util.Collection r3) {
            r2 = this;
            K.b r0 = new K.b
            r1 = 2
            r0.<init>(r1, r3)
            boolean r3 = r2.f(r0)
            return r3
    }

    @Override // java.util.List
    public final java.lang.Object set(int r9, java.lang.Object r10) {
            r8 = this;
            java.lang.Object r0 = r8.get(r9)
        L4:
            java.lang.Object r1 = Q.t.f2663a
            monitor-enter(r1)
            Q.r r2 = r8.f2662d     // Catch: java.lang.Throwable -> L59
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r2, r3)     // Catch: java.lang.Throwable -> L59
            Q.z r2 = Q.p.i(r2)     // Catch: java.lang.Throwable -> L59
            Q.r r2 = (Q.r) r2     // Catch: java.lang.Throwable -> L59
            int r3 = r2.f2660d     // Catch: java.lang.Throwable -> L59
            K.c r2 = r2.f2659c     // Catch: java.lang.Throwable -> L59
            monitor-exit(r1)
            D1.i.b(r2)
            K.c r4 = r2.h(r9, r10)
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L27
            goto L52
        L27:
            Q.r r2 = r8.f2662d
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r2, r5)
            java.lang.Object r5 = Q.p.f2649b
            monitor-enter(r5)
            Q.i r6 = Q.p.k()     // Catch: java.lang.Throwable -> L53
            Q.z r2 = Q.p.w(r2, r8, r6)     // Catch: java.lang.Throwable -> L53
            Q.r r2 = (Q.r) r2     // Catch: java.lang.Throwable -> L53
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L53
            int r7 = r2.f2660d     // Catch: java.lang.Throwable -> L48
            if (r7 != r3) goto L4a
            r2.f2659c = r4     // Catch: java.lang.Throwable -> L48
            int r7 = r7 + 1
            r2.f2660d = r7     // Catch: java.lang.Throwable -> L48
            r2 = 1
            goto L4b
        L48:
            r9 = move-exception
            goto L55
        L4a:
            r2 = 0
        L4b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L53
            monitor-exit(r5)
            Q.p.n(r6, r8)
            if (r2 == 0) goto L4
        L52:
            return r0
        L53:
            r9 = move-exception
            goto L57
        L55:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L53
            throw r9     // Catch: java.lang.Throwable -> L53
        L57:
            monitor-exit(r5)
            throw r9
        L59:
            r9 = move-exception
            monitor-exit(r1)
            throw r9
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
            r1 = this;
            Q.r r0 = r1.d()
            K.c r0 = r0.f2659c
            s1.a r0 = (s1.a) r0
            int r0 = r0.a()
            return r0
    }

    @Override // java.util.List
    public final java.util.List subList(int r2, int r3) {
            r1 = this;
            if (r2 < 0) goto Lc
            if (r2 > r3) goto Lc
            int r0 = r1.size()
            if (r3 > r0) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            if (r0 == 0) goto L15
            Q.B r0 = new Q.B
            r0.<init>(r1, r2, r3)
            return r0
        L15:
            java.lang.String r2 = "fromIndex or toIndex are out of bounds"
            G.C0089d.R(r2)
            r2 = 0
            throw r2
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

    public final java.lang.String toString() {
            r3 = this;
            Q.r r0 = r3.f2662d
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            D1.i.c(r0, r1)
            Q.z r0 = Q.p.i(r0)
            Q.r r0 = (Q.r) r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "SnapshotStateList(value="
            r1.<init>(r2)
            K.c r0 = r0.f2659c
            r1.append(r0)
            java.lang.String r0 = ")@"
            r1.append(r0)
            int r0 = r3.hashCode()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
    }
}
