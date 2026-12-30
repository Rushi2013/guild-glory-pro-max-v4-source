package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class J extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f573e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ D.K f574f;

    public /* synthetic */ J(D.K r1, int r2) {
            r0 = this;
            r0.f573e = r2
            r0.f574f = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r8 = this;
            D.K r0 = r8.f574f
            int r1 = r8.f573e
            switch(r1) {
                case 0: goto L4a;
                default: goto L7;
            }
        L7:
            G.z r1 = D.l0.f753b
            java.lang.Object r1 = q0.AbstractC0754f.i(r0, r1)
            D.j0 r1 = (D.j0) r1
            if (r1 != 0) goto L19
            C.y r1 = r0.f579w
            if (r1 == 0) goto L47
            r0.x0(r1)
            goto L47
        L19:
            C.y r1 = r0.f579w
            if (r1 != 0) goto L47
            A.Z r6 = new A.Z
            r1 = 1
            r6.<init>(r1, r0)
            D.J r7 = new D.J
            r1 = 0
            r7.<init>(r0, r1)
            m.m0 r1 = C.w.f416a
            boolean r1 = C.C.f323a
            q.i r3 = r0.f575s
            boolean r4 = r0.f576t
            float r5 = r0.f577u
            if (r1 == 0) goto L3c
            C.d r1 = new C.d
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7)
            goto L42
        L3c:
            C.b r1 = new C.b
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7)
        L42:
            r0.w0(r1)
            r0.f579w = r1
        L47:
            r1.m r0 = r1.C0871m.f7018a
            return r0
        L4a:
            G.z r1 = D.l0.f753b
            java.lang.Object r0 = q0.AbstractC0754f.i(r0, r1)
            D.j0 r0 = (D.j0) r0
            if (r0 == 0) goto L58
            C.h r0 = r0.f731b
            if (r0 != 0) goto L5a
        L58:
            C.h r0 = D.k0.f749a
        L5a:
            return r0
    }
}
