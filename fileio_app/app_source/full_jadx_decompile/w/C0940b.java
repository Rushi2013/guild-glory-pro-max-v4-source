package w;
/* renamed from: w.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0940b extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f7484e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ long f7485f;

    public /* synthetic */ C0940b(long r1, int r3) {
            r0 = this;
            r0.f7484e = r3
            r0.f7485f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r10) {
            r9 = this;
            int r0 = r9.f7484e
            switch(r0) {
                case 0: goto L1b;
                default: goto L5;
            }
        L5:
            x0.i r10 = (x0.i) r10
            x0.s r0 = A.G.f26c
            A.F r7 = new A.F
            w.F r2 = w.EnumC0935F.f7370d
            long r3 = r9.f7485f
            r6 = 1
            r5 = 2
            r1 = r7
            r1.<init>(r2, r3, r5, r6)
            r10.c(r0, r7)
            r1.m r10 = r1.C0871m.f7018a
            return r10
        L1b:
            W.c r10 = (W.c) r10
            W.a r0 = r10.f3011d
            long r0 = r0.g()
            float r0 = Y.i.d(r0)
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            A.Z r1 = F1.a.D(r10, r0)
            Z.l r2 = new Z.l
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 5
            r5 = 29
            long r6 = r9.f7485f
            if (r3 < r5) goto L40
            Z.m r3 = Z.C0212m.f3278a
            android.graphics.BlendModeColorFilter r3 = r3.a(r6, r4)
            goto L4d
        L40:
            android.graphics.PorterDuffColorFilter r3 = new android.graphics.PorterDuffColorFilter
            int r5 = Z.J.B(r6)
            android.graphics.PorterDuff$Mode r8 = Z.J.E(r4)
            r3.<init>(r5, r8)
        L4d:
            r2.<init>(r6, r4, r3)
            p.X0 r3 = new p.X0
            r3.<init>(r0, r1, r2)
            A.Z r10 = r10.a(r3)
            return r10
    }
}
