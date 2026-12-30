package r;
/* renamed from: r.s  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0802s extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ o0.AbstractC0537M[] f6533e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ r.C0803t f6534f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f6535g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ o0.InterfaceC0531G f6536h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ int[] f6537i;

    public C0802s(o0.AbstractC0537M[] r1, r.C0803t r2, int r3, o0.InterfaceC0531G r4, int[] r5) {
            r0 = this;
            r0.f6533e = r1
            r0.f6534f = r2
            r0.f6535g = r3
            r0.f6536h = r4
            r0.f6537i = r5
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            o0.L r12 = (o0.AbstractC0536L) r12
            o0.M[] r0 = r11.f6533e
            int r1 = r0.length
            r2 = 0
            r3 = r2
            r4 = r3
        L8:
            if (r3 >= r1) goto L4d
            r5 = r0[r3]
            int r6 = r4 + 1
            D1.i.b(r5)
            java.lang.Object r7 = r5.t()
            boolean r8 = r7 instanceof r.K
            r9 = 0
            if (r8 == 0) goto L1d
            r.K r7 = (r.K) r7
            goto L1e
        L1d:
            r7 = r9
        L1e:
            o0.G r8 = r11.f6536h
            L0.k r8 = r8.getLayoutDirection()
            r.t r10 = r11.f6534f
            r10.getClass()
            if (r7 == 0) goto L2d
            r.w r9 = r7.f6450c
        L2d:
            int r7 = r11.f6535g
            if (r9 == 0) goto L39
            int r10 = r5.f5239d
            int r7 = r7 - r10
            int r7 = r9.a(r7, r8)
            goto L42
        L39:
            int r9 = r5.f5239d
            int r7 = r7 - r9
            S.g r9 = r10.f6539b
            int r7 = r9.a(r2, r7, r8)
        L42:
            int[] r8 = r11.f6537i
            r4 = r8[r4]
            o0.AbstractC0536L.d(r12, r5, r7, r4)
            int r3 = r3 + 1
            r4 = r6
            goto L8
        L4d:
            r1.m r12 = r1.C0871m.f7018a
            return r12
    }
}
