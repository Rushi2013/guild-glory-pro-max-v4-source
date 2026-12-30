package A;
/* renamed from: A.i  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0012i extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f154e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function0 f155f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ boolean f156g;

    public C0012i(long r1, kotlin.jvm.functions.Function0 r3, boolean r4) {
            r0 = this;
            r0.f154e = r1
            r0.f155f = r3
            r0.f156g = r4
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            W.c r9 = (W.c) r9
            W.a r0 = r9.f3011d
            long r0 = r0.g()
            float r0 = Y.i.d(r0)
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            A.Z r0 = F1.a.D(r9, r0)
            Z.l r1 = new Z.l
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 5
            r4 = 29
            long r5 = r8.f154e
            if (r2 < r4) goto L25
            Z.m r2 = Z.C0212m.f3278a
            android.graphics.BlendModeColorFilter r2 = r2.a(r5, r3)
            goto L32
        L25:
            android.graphics.PorterDuffColorFilter r2 = new android.graphics.PorterDuffColorFilter
            int r4 = Z.J.B(r5)
            android.graphics.PorterDuff$Mode r7 = Z.J.E(r3)
            r2.<init>(r4, r7)
        L32:
            r1.<init>(r5, r3, r2)
            A.h r2 = new A.h
            kotlin.jvm.functions.Function0 r3 = r8.f155f
            boolean r4 = r8.f156g
            r2.<init>(r3, r4, r0, r1)
            A.Z r9 = r9.a(r2)
            return r9
    }
}
