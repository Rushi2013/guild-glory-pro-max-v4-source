package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class K0 extends Q.z {

    /* renamed from: c  reason: collision with root package name */
    public long f1378c;

    public K0(long r1) {
            r0 = this;
            r0.<init>()
            r0.f1378c = r1
            return
    }

    @Override // Q.z
    public final void a(Q.z r3) {
            r2 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord"
            D1.i.c(r3, r0)
            G.K0 r3 = (G.K0) r3
            long r0 = r3.f1378c
            r2.f1378c = r0
            return
    }

    @Override // Q.z
    public final Q.z b() {
            r3 = this;
            G.K0 r0 = new G.K0
            long r1 = r3.f1378c
            r0.<init>(r1)
            return r0
    }
}
