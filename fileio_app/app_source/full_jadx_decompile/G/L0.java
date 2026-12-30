package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class L0 extends Q.z {

    /* renamed from: c  reason: collision with root package name */
    public java.lang.Object f1384c;

    public L0(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0.f1384c = r1
            return
    }

    @Override // Q.z
    public final void a(Q.z r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>"
            D1.i.c(r2, r0)
            G.L0 r2 = (G.L0) r2
            java.lang.Object r2 = r2.f1384c
            r1.f1384c = r2
            return
    }

    @Override // Q.z
    public final Q.z b() {
            r2 = this;
            G.L0 r0 = new G.L0
            java.lang.Object r1 = r2.f1384c
            r0.<init>(r1)
            return r0
    }
}
