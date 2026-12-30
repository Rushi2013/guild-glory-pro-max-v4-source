package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Y implements w.Z {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ A.b0 f78a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f79b;

    public Y(A.b0 r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f78a = r1
            r0.f79b = r2
            return
    }

    @Override // w.Z
    public final void a() {
            r3 = this;
            A.b0 r0 = r3.f78a
            G.j0 r1 = r0.f105o
            r2 = 0
            r1.setValue(r2)
            G.j0 r1 = r0.f106p
            r1.setValue(r2)
            r1 = 1
            r0.p(r1)
            return
    }

    @Override // w.Z
    public final void b() {
            r3 = this;
            A.b0 r0 = r3.f78a
            G.j0 r1 = r0.f105o
            r2 = 0
            r1.setValue(r2)
            G.j0 r1 = r0.f106p
            r1.setValue(r2)
            r1 = 1
            r0.p(r1)
            return
    }

    @Override // w.Z
    public final void c(long r1) {
            r0 = this;
            return
    }

    @Override // w.Z
    public final void d(long r10) {
            r9 = this;
            A.b0 r8 = r9.f78a
            long r0 = r8.f104n
            long r10 = Y.c.h(r0, r10)
            r8.f104n = r10
            long r0 = r8.f102l
            long r10 = Y.c.h(r0, r10)
            Y.c r0 = new Y.c
            r0.<init>(r10)
            G.j0 r10 = r8.f106p
            r10.setValue(r0)
            F0.y r1 = r8.j()
            Y.c r10 = r8.g()
            D1.i.b(r10)
            A.s r6 = A.C0022t.f192g
            r4 = 0
            boolean r5 = r9.f79b
            long r2 = r10.f3093a
            r7 = 1
            r0 = r8
            A.b0.a(r0, r1, r2, r4, r5, r6, r7)
            r10 = 0
            r8.p(r10)
            return
    }

    @Override // w.Z
    public final void e() {
            r4 = this;
            boolean r0 = r4.f79b
            if (r0 == 0) goto L7
            w.F r1 = w.EnumC0935F.f7371e
            goto L9
        L7:
            w.F r1 = w.EnumC0935F.f7372f
        L9:
            A.b0 r2 = r4.f78a
            G.j0 r3 = r2.f105o
            r3.setValue(r1)
            long r0 = r2.i(r0)
            float r3 = A.G.f24a
            float r3 = Y.c.d(r0)
            float r0 = Y.c.e(r0)
            r1 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 - r1
            long r0 = Y.d.z(r3, r0)
            w.Q r3 = r2.f94d
            if (r3 == 0) goto L57
            w.p0 r3 = r3.d()
            if (r3 != 0) goto L30
            goto L57
        L30:
            long r0 = r3.e(r0)
            r2.f102l = r0
            Y.c r3 = new Y.c
            r3.<init>(r0)
            G.j0 r0 = r2.f106p
            r0.setValue(r3)
            r0 = 0
            r2.f104n = r0
            r0 = -1
            r2.f107q = r0
            w.Q r0 = r2.f94d
            if (r0 != 0) goto L4c
            goto L53
        L4c:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            G.j0 r0 = r0.f7420q
            r0.setValue(r1)
        L53:
            r0 = 0
            r2.p(r0)
        L57:
            return
    }

    @Override // w.Z
    public final void onCancel() {
            r0 = this;
            return
    }
}
