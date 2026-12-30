package o0;
/* renamed from: o0.U  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0544U extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f5253e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ o0.C0545V f5254f;

    public /* synthetic */ C0544U(o0.C0545V r1, int r2) {
            r0 = this;
            r0.f5253e = r2
            r0.f5254f = r1
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            int r0 = r3.f5253e
            switch(r0) {
                case 0: goto L51;
                case 1: goto L3a;
                default: goto L5;
            }
        L5:
            q0.D r4 = (q0.C0743D) r4
            o0.V r5 = (o0.C0545V) r5
            o0.A r5 = r4.f6091A
            o0.V r0 = r3.f5254f
            if (r5 != 0) goto L18
            o0.A r5 = new o0.A
            o0.Y r1 = r0.f5255a
            r5.<init>(r4, r1)
            r4.f6091A = r5
        L18:
            r0.f5256b = r5
            o0.A r4 = r0.a()
            r4.e()
            o0.A r4 = r0.a()
            o0.Y r5 = r4.f5215f
            o0.Y r0 = r0.f5255a
            if (r5 == r0) goto L37
            r4.f5215f = r0
            r5 = 0
            r4.f(r5)
            r0 = 7
            q0.D r4 = r4.f5213d
            q0.C0743D.R(r4, r5, r0)
        L37:
            r1.m r4 = r1.C0871m.f7018a
            return r4
        L3a:
            q0.D r4 = (q0.C0743D) r4
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            o0.V r0 = r3.f5254f
            o0.A r0 = r0.a()
            o0.x r1 = new o0.x
            java.lang.String r2 = r0.f5228s
            r1.<init>(r0, r5, r2)
            r4.W(r1)
            r1.m r4 = r1.C0871m.f7018a
            return r4
        L51:
            q0.D r4 = (q0.C0743D) r4
            G.r r5 = (G.r) r5
            o0.V r4 = r3.f5254f
            o0.A r4 = r4.a()
            r4.f5214e = r5
            r1.m r4 = r1.C0871m.f7018a
            return r4
    }
}
