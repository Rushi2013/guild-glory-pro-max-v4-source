package l;
/* renamed from: l.e  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0431e extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ m.h0 f4565e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4566f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f4567g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ l.C0439m f4568h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ Q.s f4569i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ O.o f4570j;

    public C0431e(m.h0 r1, java.lang.Object r2, kotlin.jvm.functions.Function1 r3, l.C0439m r4, Q.s r5, O.o r6) {
            r0 = this;
            r0.f4565e = r1
            r0.f4566f = r2
            r0.f4567g = r3
            r0.f4568h = r4
            r0.f4569i = r5
            r0.f4570j = r6
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r14, java.lang.Object r15) {
            r13 = this;
            r7 = r14
            G.p r7 = (G.C0113p) r7
            java.lang.Number r15 = (java.lang.Number) r15
            int r14 = r15.intValue()
            r14 = r14 & 3
            r15 = 2
            if (r14 != r15) goto L1a
            boolean r14 = r7.B()
            if (r14 != 0) goto L15
            goto L1a
        L15:
            r7.P()
            goto L109
        L1a:
            java.lang.Object r14 = r7.K()
            G.W r15 = G.C0105l.f1474a
            kotlin.jvm.functions.Function1 r0 = r13.f4567g
            l.m r4 = r13.f4568h
            if (r14 != r15) goto L2f
            java.lang.Object r14 = r0.invoke(r4)
            l.t r14 = (l.t) r14
            r7.e0(r14)
        L2f:
            l.t r14 = (l.t) r14
            m.h0 r8 = r13.f4565e
            m.b0 r1 = r8.f()
            java.lang.Object r1 = r1.c()
            java.lang.Object r3 = r13.f4566f
            boolean r1 = D1.i.a(r1, r3)
            boolean r1 = r7.g(r1)
            java.lang.Object r2 = r7.K()
            if (r1 != 0) goto L4d
            if (r2 != r15) goto L6b
        L4d:
            m.b0 r1 = r8.f()
            java.lang.Object r1 = r1.c()
            boolean r1 = D1.i.a(r1, r3)
            if (r1 == 0) goto L5f
            l.E r0 = l.C0419E.f4535b
        L5d:
            r2 = r0
            goto L68
        L5f:
            java.lang.Object r0 = r0.invoke(r4)
            l.t r0 = (l.t) r0
            l.E r0 = r0.f4599b
            goto L5d
        L68:
            r7.e0(r2)
        L6b:
            r9 = r2
            l.E r9 = (l.C0419E) r9
            java.lang.Object r0 = r7.K()
            G.j0 r1 = r8.f4829d
            if (r0 != r15) goto L86
            l.j r0 = new l.j
            java.lang.Object r2 = r1.getValue()
            boolean r2 = D1.i.a(r3, r2)
            r0.<init>(r2)
            r7.e0(r0)
        L86:
            l.j r0 = (l.C0436j) r0
            l.D r10 = r14.f4598a
            boolean r2 = r7.h(r14)
            java.lang.Object r5 = r7.K()
            if (r2 != 0) goto L96
            if (r5 != r15) goto L9f
        L96:
            A.j0 r5 = new A.j0
            r2 = 1
            r5.<init>(r2, r14)
            r7.e0(r5)
        L9f:
            kotlin.jvm.functions.Function3 r5 = (kotlin.jvm.functions.Function3) r5
            S.q r14 = androidx.compose.ui.layout.a.a(r5)
            java.lang.Object r1 = r1.getValue()
            boolean r1 = D1.i.a(r3, r1)
            G.j0 r2 = r0.f4577a
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2.setValue(r1)
            S.q r14 = r14.i(r0)
            boolean r0 = r7.h(r3)
            java.lang.Object r1 = r7.K()
            if (r0 != 0) goto Lc6
            if (r1 != r15) goto Lcf
        Lc6:
            Q.a r1 = new Q.a
            r0 = 1
            r1.<init>(r0, r3)
            r7.e0(r1)
        Lcf:
            r11 = r1
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            boolean r0 = r7.f(r9)
            java.lang.Object r1 = r7.K()
            if (r0 != 0) goto Lde
            if (r1 != r15) goto Le8
        Lde:
            D.z r1 = new D.z
            r15 = 8
            r1.<init>(r15, r9)
            r7.e0(r1)
        Le8:
            r15 = r1
            kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15
            l.d r0 = new l.d
            Q.s r2 = r13.f4569i
            O.o r5 = r13.f4570j
            r6 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6)
            r1 = -616195562(0xffffffffdb459a16, float:-5.561999E16)
            O.o r6 = O.t.b(r1, r0, r7)
            r12 = 12582912(0xc00000, float:1.7632415E-38)
            r0 = r8
            r1 = r11
            r2 = r14
            r3 = r10
            r4 = r9
            r5 = r15
            r8 = r12
            androidx.compose.animation.a.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        L109:
            r1.m r14 = r1.C0871m.f7018a
            return r14
    }
}
