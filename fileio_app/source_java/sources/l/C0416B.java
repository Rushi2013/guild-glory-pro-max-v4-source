package l;
/* renamed from: l.B  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0416B extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f4524e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ l.C0417C f4525f;

    public /* synthetic */ C0416B(l.C0417C r1, int r2) {
            r0 = this;
            r0.f4524e = r2
            r0.f4525f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f4524e
            switch(r0) {
                case 0: goto L32;
                default: goto L5;
            }
        L5:
            m.b0 r5 = (m.b0) r5
            l.u r0 = l.u.f4602d
            l.u r1 = l.u.f4603e
            boolean r0 = r5.a(r0, r1)
            l.C r2 = r4.f4525f
            if (r0 == 0) goto L1d
            l.D r5 = r2.f4527r
            l.L r5 = r5.f4534a
            r5.getClass()
            m.Q r5 = l.z.f4620c
            goto L31
        L1d:
            l.u r0 = l.u.f4604f
            boolean r5 = r5.a(r1, r0)
            if (r5 == 0) goto L2f
            l.E r5 = r2.f4528s
            l.L r5 = r5.f4537a
            r5.getClass()
            m.Q r5 = l.z.f4620c
            goto L31
        L2f:
            m.Q r5 = l.z.f4620c
        L31:
            return r5
        L32:
            m.b0 r5 = (m.b0) r5
            l.u r0 = l.u.f4602d
            l.u r1 = l.u.f4603e
            boolean r0 = r5.a(r0, r1)
            r2 = 0
            l.C r3 = r4.f4525f
            if (r0 == 0) goto L49
            l.D r5 = r3.f4527r
            l.L r5 = r5.f4534a
            r5.getClass()
            goto L5b
        L49:
            l.u r0 = l.u.f4604f
            boolean r5 = r5.a(r1, r0)
            if (r5 == 0) goto L59
            l.E r5 = r3.f4528s
            l.L r5 = r5.f4537a
            r5.getClass()
            goto L5b
        L59:
            m.Q r2 = l.z.f4621d
        L5b:
            if (r2 != 0) goto L5f
            m.Q r2 = l.z.f4621d
        L5f:
            return r2
    }
}
