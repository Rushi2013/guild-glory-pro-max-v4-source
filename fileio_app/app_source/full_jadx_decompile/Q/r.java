package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class r extends Q.z {

    /* renamed from: c  reason: collision with root package name */
    public K.c f2659c;

    /* renamed from: d  reason: collision with root package name */
    public int f2660d;

    /* renamed from: e  reason: collision with root package name */
    public int f2661e;

    public r(K.c r1) {
            r0 = this;
            r0.<init>()
            r0.f2659c = r1
            return
    }

    @Override // Q.z
    public final void a(Q.z r3) {
            r2 = this;
            java.lang.Object r0 = Q.t.f2663a
            monitor-enter(r0)
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>"
            D1.i.c(r3, r1)     // Catch: java.lang.Throwable -> L1e
            r1 = r3
            Q.r r1 = (Q.r) r1     // Catch: java.lang.Throwable -> L1e
            K.c r1 = r1.f2659c     // Catch: java.lang.Throwable -> L1e
            r2.f2659c = r1     // Catch: java.lang.Throwable -> L1e
            r1 = r3
            Q.r r1 = (Q.r) r1     // Catch: java.lang.Throwable -> L1e
            int r1 = r1.f2660d     // Catch: java.lang.Throwable -> L1e
            r2.f2660d = r1     // Catch: java.lang.Throwable -> L1e
            Q.r r3 = (Q.r) r3     // Catch: java.lang.Throwable -> L1e
            int r3 = r3.f2661e     // Catch: java.lang.Throwable -> L1e
            r2.f2661e = r3     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r0)
            return
        L1e:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
    }

    @Override // Q.z
    public final Q.z b() {
            r2 = this;
            Q.r r0 = new Q.r
            K.c r1 = r2.f2659c
            r0.<init>(r1)
            return r0
    }
}
