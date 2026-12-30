package b;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class y extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f3745e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ b.F f3746f;

    public /* synthetic */ y(b.F r1, int r2) {
            r0 = this;
            r0.f3745e = r2
            r0.f3746f = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            int r0 = r3.f3745e
            switch(r0) {
                case 0: goto L34;
                default: goto L5;
            }
        L5:
            b.b r4 = (b.C0263b) r4
            java.lang.String r0 = "backEvent"
            D1.i.e(r4, r0)
            b.F r4 = r3.f3746f
            b.x r0 = r4.f3702c
            if (r0 != 0) goto L31
            s1.j r4 = r4.f3701b
            int r0 = r4.a()
            java.util.ListIterator r4 = r4.listIterator(r0)
        L1c:
            boolean r0 = r4.hasPrevious()
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r4.previous()
            r1 = r0
            b.x r1 = (b.x) r1
            boolean r1 = r1.f3742a
            if (r1 == 0) goto L1c
            goto L2f
        L2e:
            r0 = 0
        L2f:
            b.x r0 = (b.x) r0
        L31:
            r1.m r4 = r1.C0871m.f7018a
            return r4
        L34:
            b.b r4 = (b.C0263b) r4
            java.lang.String r0 = "backEvent"
            D1.i.e(r4, r0)
            b.F r4 = r3.f3746f
            s1.j r0 = r4.f3701b
            int r1 = r0.a()
            java.util.ListIterator r0 = r0.listIterator(r1)
        L47:
            boolean r1 = r0.hasPrevious()
            if (r1 == 0) goto L59
            java.lang.Object r1 = r0.previous()
            r2 = r1
            b.x r2 = (b.x) r2
            boolean r2 = r2.f3742a
            if (r2 == 0) goto L47
            goto L5a
        L59:
            r1 = 0
        L5a:
            b.x r1 = (b.x) r1
            b.x r0 = r4.f3702c
            if (r0 == 0) goto L63
            r4.b()
        L63:
            r4.f3702c = r1
            r1.m r4 = r1.C0871m.f7018a
            return r4
    }
}
