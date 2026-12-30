package V;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f3002e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ D1.p f3003f;

    public d(A.Z r1, V.f r2, D1.p r3) {
            r0 = this;
            r1 = 0
            r0.f3002e = r1
            r0.f3003f = r3
            r1 = 1
            r0.<init>(r1)
            return
    }

    public d(D1.p r2) {
            r1 = this;
            r0 = 1
            r1.f3002e = r0
            r1.f3003f = r2
            r2 = 1
            r1.<init>(r2)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f3002e
            switch(r0) {
                case 0: goto L16;
                default: goto L5;
            }
        L5:
            k0.m r2 = (k0.C0405m) r2
            boolean r2 = r2.f4453r
            if (r2 == 0) goto L13
            D1.p r2 = r1.f3003f
            r0 = 0
            r2.f939d = r0
            q0.o0 r2 = q0.o0.f6333f
            goto L15
        L13:
            q0.o0 r2 = q0.o0.f6331d
        L15:
            return r2
        L16:
            V.f r2 = (V.f) r2
            boolean r2 = r2.f2873p
            if (r2 != 0) goto L1f
            q0.o0 r2 = q0.o0.f6332e
            goto L27
        L1f:
            D1.p r2 = r1.f3003f
            boolean r0 = r2.f939d
            r2.f939d = r0
            q0.o0 r2 = q0.o0.f6331d
        L27:
            return r2
    }
}
