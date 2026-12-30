package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class J0 extends Q.z {

    /* renamed from: c  reason: collision with root package name */
    public int f1374c;

    public J0(int r1) {
            r0 = this;
            r0.<init>()
            r0.f1374c = r1
            return
    }

    @Override // Q.z
    public final void a(Q.z r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord"
            D1.i.c(r2, r0)
            G.J0 r2 = (G.J0) r2
            int r2 = r2.f1374c
            r1.f1374c = r2
            return
    }

    @Override // Q.z
    public final Q.z b() {
            r2 = this;
            G.J0 r0 = new G.J0
            int r1 = r2.f1374c
            r0.<init>(r1)
            return r0
    }
}
