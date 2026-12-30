package G;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class I0 extends Q.z {

    /* renamed from: c  reason: collision with root package name */
    public float f1372c;

    public I0(float r1) {
            r0 = this;
            r0.<init>()
            r0.f1372c = r1
            return
    }

    @Override // Q.z
    public final void a(Q.z r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord"
            D1.i.c(r2, r0)
            G.I0 r2 = (G.I0) r2
            float r2 = r2.f1372c
            r1.f1372c = r2
            return
    }

    @Override // Q.z
    public final Q.z b() {
            r2 = this;
            G.I0 r0 = new G.I0
            float r1 = r2.f1372c
            r0.<init>(r1)
            return r0
    }
}
