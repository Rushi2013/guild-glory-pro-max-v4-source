package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class h0 extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f698e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ float f699f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ m.D f700g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ long f701h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ m.D f702i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ long f703j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ m.D f704k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ m.D f705l;

    public h0(int r1, float r2, m.D r3, long r4, m.D r6, long r7, m.D r9, m.D r10) {
            r0 = this;
            r0.f698e = r1
            r0.f699f = r2
            r0.f700g = r3
            r0.f701h = r4
            r0.f702i = r6
            r0.f703j = r7
            r0.f704k = r9
            r0.f705l = r10
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r14) {
            r13 = this;
            b0.d r14 = (b0.InterfaceC0275d) r14
            long r0 = r14.g()
            float r7 = Y.i.b(r0)
            int r0 = r13.f698e
            r1 = 0
            boolean r0 = Z.J.p(r0, r1)
            float r1 = r13.f699f
            if (r0 != 0) goto L2f
            long r2 = r14.g()
            float r0 = Y.i.b(r2)
            long r2 = r14.g()
            float r2 = Y.i.d(r2)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L2a
            goto L2f
        L2a:
            float r0 = r14.f0(r7)
            float r1 = r1 + r0
        L2f:
            long r2 = r14.g()
            float r0 = Y.i.d(r2)
            float r0 = r14.f0(r0)
            float r8 = r1 / r0
            m.D r0 = r13.f700g
            G.j0 r1 = r0.f4653g
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r9 = 1065353216(0x3f800000, float:1.0)
            float r2 = r9 - r8
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            G.j0 r10 = r0.f4653g
            r11 = 0
            if (r1 >= 0) goto L7d
            java.lang.Object r0 = r10.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r0 <= 0) goto L71
            java.lang.Object r0 = r10.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r0 = r0 + r8
            r1 = r0
            goto L72
        L71:
            r1 = r11
        L72:
            r2 = 1065353216(0x3f800000, float:1.0)
            long r3 = r13.f701h
            int r6 = r13.f698e
            r0 = r14
            r5 = r7
            D.i0.c(r0, r1, r2, r3, r5, r6)
        L7d:
            java.lang.Object r0 = r10.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            m.D r1 = r13.f702i
            G.j0 r2 = r1.f4653g
            java.lang.Object r2 = r2.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r0 = r0 - r2
            int r0 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            G.j0 r12 = r1.f4653g
            if (r0 <= 0) goto Lb9
            java.lang.Object r0 = r10.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r1 = r0.floatValue()
            java.lang.Object r0 = r12.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r2 = r0.floatValue()
            long r3 = r13.f703j
            int r6 = r13.f698e
            r0 = r14
            r5 = r7
            D.i0.c(r0, r1, r2, r3, r5, r6)
        Lb9:
            java.lang.Object r0 = r12.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            m.D r10 = r13.f704k
            if (r0 <= 0) goto L10e
            G.j0 r0 = r10.f4653g
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r0 <= 0) goto Le8
            G.j0 r0 = r10.f4653g
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r0 = r0 + r8
            r1 = r0
            goto Le9
        Le8:
            r1 = r11
        Le9:
            java.lang.Object r0 = r12.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r0 >= 0) goto L104
            java.lang.Object r0 = r12.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r0 = r0 - r8
            r2 = r0
            goto L105
        L104:
            r2 = r9
        L105:
            long r3 = r13.f701h
            int r6 = r13.f698e
            r0 = r14
            r5 = r7
            D.i0.c(r0, r1, r2, r3, r5, r6)
        L10e:
            G.j0 r0 = r10.f4653g
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            m.D r1 = r13.f705l
            G.j0 r2 = r1.f4653g
            java.lang.Object r2 = r2.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            float r0 = r0 - r2
            int r0 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            G.j0 r11 = r1.f4653g
            if (r0 <= 0) goto L14e
            G.j0 r0 = r10.f4653g
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r1 = r0.floatValue()
            java.lang.Object r0 = r11.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r2 = r0.floatValue()
            long r3 = r13.f703j
            int r6 = r13.f698e
            r0 = r14
            r5 = r7
            D.i0.c(r0, r1, r2, r3, r5, r6)
        L14e:
            java.lang.Object r0 = r11.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r0 <= 0) goto L182
            java.lang.Object r0 = r11.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r0 >= 0) goto L177
            java.lang.Object r0 = r11.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r0 = r0 - r8
            r2 = r0
            goto L178
        L177:
            r2 = r9
        L178:
            r1 = 0
            long r3 = r13.f701h
            int r6 = r13.f698e
            r0 = r14
            r5 = r7
            D.i0.c(r0, r1, r2, r3, r5, r6)
        L182:
            r1.m r14 = r1.C0871m.f7018a
            return r14
    }
}
