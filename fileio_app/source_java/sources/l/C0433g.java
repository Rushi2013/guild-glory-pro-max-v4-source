package l;
/* renamed from: l.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0433g extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ o0.AbstractC0537M[] f4572e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ l.C0434h f4573f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f4574g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f4575h;

    public C0433g(o0.AbstractC0537M[] r1, l.C0434h r2, int r3, int r4) {
            r0 = this;
            r0.f4572e = r1
            r0.f4573f = r2
            r0.f4574g = r3
            r0.f4575h = r4
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            o0.L r12 = (o0.AbstractC0536L) r12
            o0.M[] r0 = r11.f4572e
            int r1 = r0.length
            r2 = 0
        L6:
            if (r2 >= r1) goto L3a
            r3 = r0[r2]
            if (r3 == 0) goto L37
            l.h r4 = r11.f4573f
            l.m r4 = r4.f4576a
            S.d r5 = r4.f4585b
            int r4 = r3.f5239d
            int r6 = r3.f5240e
            long r6 = i0.c.c(r4, r6)
            int r4 = r11.f4574g
            int r8 = r11.f4575h
            long r8 = i0.c.c(r4, r8)
            L0.k r10 = L0.k.f1917d
            long r4 = r5.a(r6, r8, r10)
            r6 = 32
            long r6 = r4 >> r6
            int r6 = (int) r6
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r7
            int r4 = (int) r4
            o0.AbstractC0536L.d(r12, r3, r6, r4)
        L37:
            int r2 = r2 + 1
            goto L6
        L3a:
            r1.m r12 = r1.C0871m.f7018a
            return r12
    }
}
