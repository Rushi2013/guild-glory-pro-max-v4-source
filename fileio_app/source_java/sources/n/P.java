package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class P extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f4960e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ n.T f4961f;

    public /* synthetic */ P(n.T r1, int r2) {
            r0 = this;
            r0.f4960e = r2
            r0.f4961f = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f4960e
            switch(r0) {
                case 0: goto L17;
                case 1: goto Ld;
                default: goto L5;
            }
        L5:
            n.T r0 = r3.f4961f
            r0.y0()
            r1.m r0 = r1.C0871m.f7018a
            return r0
        Ld:
            n.T r0 = r3.f4961f
            long r0 = r0.f4972F
            Y.c r2 = new Y.c
            r2.<init>(r0)
            return r2
        L17:
            n.T r0 = r3.f4961f
            G.j0 r0 = r0.f4970D
            java.lang.Object r0 = r0.getValue()
            o0.p r0 = (o0.InterfaceC0564p) r0
            if (r0 == 0) goto L2a
            r1 = 0
            long r0 = r0.M(r1)
            goto L2f
        L2a:
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
        L2f:
            Y.c r2 = new Y.c
            r2.<init>(r0)
            return r2
    }
}
