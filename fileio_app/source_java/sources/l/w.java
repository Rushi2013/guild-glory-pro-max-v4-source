package l;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class w extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f4612e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ l.C0418D f4613f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ l.C0419E f4614g;

    public /* synthetic */ w(l.C0418D r1, l.C0419E r2, int r3) {
            r0 = this;
            r0.f4612e = r3
            r0.f4613f = r1
            r0.f4614g = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f4612e
            switch(r0) {
                case 0: goto L76;
                case 1: goto L46;
                case 2: goto L25;
                default: goto L5;
            }
        L5:
            l.u r3 = (l.u) r3
            int r3 = r3.ordinal()
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r3 == 0) goto L20
            r1 = 1
            if (r3 == r1) goto L20
            r1 = 2
            if (r3 != r1) goto L1a
            l.E r3 = r2.f4614g
            l.L r3 = r3.f4537a
            goto L20
        L1a:
            M1.o r3 = new M1.o
            r3.<init>()
            throw r3
        L20:
            java.lang.Float r3 = java.lang.Float.valueOf(r0)
            return r3
        L25:
            m.b0 r3 = (m.b0) r3
            l.u r0 = l.u.f4602d
            l.u r1 = l.u.f4603e
            boolean r0 = r3.a(r0, r1)
            if (r0 == 0) goto L34
            m.Q r3 = l.z.f4619b
            goto L45
        L34:
            l.u r0 = l.u.f4604f
            boolean r3 = r3.a(r1, r0)
            if (r3 == 0) goto L43
            l.E r3 = r2.f4614g
            l.L r3 = r3.f4537a
            m.Q r3 = l.z.f4619b
            goto L45
        L43:
            m.Q r3 = l.z.f4619b
        L45:
            return r3
        L46:
            l.u r3 = (l.u) r3
            int r3 = r3.ordinal()
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r3 == 0) goto L67
            r1 = 1
            if (r3 == r1) goto L71
            r1 = 2
            if (r3 != r1) goto L61
            l.E r3 = r2.f4614g
            l.L r3 = r3.f4537a
            l.F r3 = r3.f4549a
            if (r3 == 0) goto L71
            float r0 = r3.f4538a
            goto L71
        L61:
            M1.o r3 = new M1.o
            r3.<init>()
            throw r3
        L67:
            l.D r3 = r2.f4613f
            l.L r3 = r3.f4534a
            l.F r3 = r3.f4549a
            if (r3 == 0) goto L71
            float r0 = r3.f4538a
        L71:
            java.lang.Float r3 = java.lang.Float.valueOf(r0)
            return r3
        L76:
            m.b0 r3 = (m.b0) r3
            l.u r0 = l.u.f4602d
            l.u r1 = l.u.f4603e
            boolean r0 = r3.a(r0, r1)
            if (r0 == 0) goto L91
            l.D r3 = r2.f4613f
            l.L r3 = r3.f4534a
            l.F r3 = r3.f4549a
            if (r3 == 0) goto L8e
            m.y r3 = r3.f4539b
            if (r3 != 0) goto Laa
        L8e:
            m.Q r3 = l.z.f4619b
            goto Laa
        L91:
            l.u r0 = l.u.f4604f
            boolean r3 = r3.a(r1, r0)
            if (r3 == 0) goto La8
            l.E r3 = r2.f4614g
            l.L r3 = r3.f4537a
            l.F r3 = r3.f4549a
            if (r3 == 0) goto La5
            m.y r3 = r3.f4539b
            if (r3 != 0) goto Laa
        La5:
            m.Q r3 = l.z.f4619b
            goto Laa
        La8:
            m.Q r3 = l.z.f4619b
        Laa:
            return r3
    }
}
