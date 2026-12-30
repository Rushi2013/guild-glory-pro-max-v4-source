package l;
/* renamed from: l.A  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0415A extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ o0.AbstractC0537M f4520e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ long f4521f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ long f4522g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ P.h f4523h;

    public C0415A(o0.AbstractC0537M r1, long r2, long r4, P.h r6) {
            r0 = this;
            r0.f4520e = r1
            r0.f4521f = r2
            r0.f4522g = r4
            r0.f4523h = r6
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            o0.L r9 = (o0.AbstractC0536L) r9
            long r0 = r8.f4521f
            r2 = 32
            long r3 = r0 >> r2
            int r3 = (int) r3
            long r4 = r8.f4522g
            long r6 = r4 >> r2
            int r2 = (int) r6
            int r3 = r3 + r2
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r6
            int r0 = (int) r0
            long r1 = r4 & r6
            int r1 = (int) r1
            int r0 = r0 + r1
            P.h r1 = r8.f4523h
            o0.M r2 = r8.f4520e
            r9.getClass()
            long r3 = a.AbstractC0220a.d(r3, r0)
            o0.AbstractC0536L.a(r9, r2)
            long r5 = r2.f5243h
            long r3 = L0.h.c(r3, r5)
            r9 = 0
            r2.c0(r3, r9, r1)
            r1.m r9 = r1.C0871m.f7018a
            return r9
    }
}
