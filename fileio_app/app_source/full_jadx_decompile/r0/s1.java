package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class s1 implements G.InterfaceC0115q, androidx.lifecycle.InterfaceC0258s {

    /* renamed from: d  reason: collision with root package name */
    public final r0.C0851w f6884d;

    /* renamed from: e  reason: collision with root package name */
    public final G.C0122u f6885e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6886f;

    /* renamed from: g  reason: collision with root package name */
    public androidx.lifecycle.AbstractC0256p f6887g;

    /* renamed from: h  reason: collision with root package name */
    public O.o f6888h;

    public s1(r0.C0851w r1, G.C0122u r2) {
            r0 = this;
            r0.<init>()
            r0.f6884d = r1
            r0.f6885e = r2
            O.o r1 = r0.AbstractC0829k0.f6807a
            r0.f6888h = r1
            return
    }

    @Override // androidx.lifecycle.InterfaceC0258s
    public final void b(androidx.lifecycle.InterfaceC0260u r1, androidx.lifecycle.EnumC0254n r2) {
            r0 = this;
            androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_DESTROY
            if (r2 != r1) goto L8
            r0.e()
            goto L15
        L8:
            androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_CREATE
            if (r2 != r1) goto L15
            boolean r1 = r0.f6886f
            if (r1 != 0) goto L15
            O.o r1 = r0.f6888h
            r0.f(r1)
        L15:
            return
    }

    public final void e() {
            r3 = this;
            boolean r0 = r3.f6886f
            if (r0 != 0) goto L1b
            r0 = 1
            r3.f6886f = r0
            r0.w r0 = r3.f6884d
            android.view.View r0 = r0.getView()
            r1 = 2131034199(0x7f050057, float:1.7678909E38)
            r2 = 0
            r0.setTag(r1, r2)
            androidx.lifecycle.p r0 = r3.f6887g
            if (r0 == 0) goto L1b
            r0.b(r3)
        L1b:
            G.u r0 = r3.f6885e
            r0.l()
            return
    }

    public final void f(O.o r3) {
            r2 = this;
            r0.c0 r0 = new r0.c0
            r1 = 2
            r0.<init>(r2, r1, r3)
            r0.w r3 = r2.f6884d
            r3.setOnViewTreeOwnersAvailable(r0)
            return
    }
}
