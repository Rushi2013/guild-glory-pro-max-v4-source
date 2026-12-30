package p;
/* renamed from: p.E  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0622E extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f5589e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ p.C0656l0 f5590f;

    public /* synthetic */ C0622E(p.C0656l0 r1, int r2) {
            r0 = this;
            r0.f5589e = r2
            r0.f5590f = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f5589e
            switch(r0) {
                case 0: goto L42;
                case 1: goto L20;
                default: goto L5;
            }
        L5:
            G.T0 r0 = r0.AbstractC0833m0.f6831f
            p.l0 r1 = r3.f5590f
            java.lang.Object r0 = q0.AbstractC0754f.i(r1, r0)
            L0.b r0 = (L0.b) r0
            A.Z r2 = new A.Z
            r2.<init>(r0)
            m.u r0 = new m.u
            r0.<init>(r2)
            p.m r1 = r1.f5807E
            r1.f5822a = r0
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L20:
            p.l0 r0 = r3.f5590f
            p.u0 r0 = r0.f5808F
            p.m0 r1 = r0.f5868a
            boolean r1 = r1.e()
            r2 = 1
            if (r1 != 0) goto L3a
            n.c0 r0 = r0.f5869b
            r1 = 0
            if (r0 == 0) goto L37
            boolean r0 = r0.e()
            goto L38
        L37:
            r0 = r1
        L38:
            if (r0 == 0) goto L3b
        L3a:
            r1 = r2
        L3b:
            r0 = r1 ^ 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L42:
            p.l0 r0 = r3.f5590f
            O1.b r0 = r0.f5818w
            if (r0 == 0) goto L4d
            p.r r1 = p.r.f5855a
            r0.m(r1)
        L4d:
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
