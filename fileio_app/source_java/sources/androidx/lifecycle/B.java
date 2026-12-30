package androidx.lifecycle;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class B implements androidx.lifecycle.InterfaceC0260u {

    /* renamed from: l  reason: collision with root package name */
    public static final androidx.lifecycle.B f3605l = null;

    /* renamed from: d  reason: collision with root package name */
    public int f3606d;

    /* renamed from: e  reason: collision with root package name */
    public int f3607e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3608f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3609g;

    /* renamed from: h  reason: collision with root package name */
    public android.os.Handler f3610h;

    /* renamed from: i  reason: collision with root package name */
    public final androidx.lifecycle.w f3611i;

    /* renamed from: j  reason: collision with root package name */
    public final C.t f3612j;

    /* renamed from: k  reason: collision with root package name */
    public final A.Z f3613k;

    static {
            androidx.lifecycle.B r0 = new androidx.lifecycle.B
            r0.<init>()
            androidx.lifecycle.B.f3605l = r0
            return
    }

    public B() {
            r2 = this;
            r2.<init>()
            r0 = 1
            r2.f3608f = r0
            r2.f3609g = r0
            androidx.lifecycle.w r0 = new androidx.lifecycle.w
            r0.<init>(r2)
            r2.f3611i = r0
            C.t r0 = new C.t
            r1 = 4
            r0.<init>(r1, r2)
            r2.f3612j = r0
            A.Z r0 = new A.Z
            r1 = 17
            r0.<init>(r1, r2)
            r2.f3613k = r0
            return
    }

    public final void a() {
            r2 = this;
            int r0 = r2.f3607e
            r1 = 1
            int r0 = r0 + r1
            r2.f3607e = r0
            if (r0 != r1) goto L21
            boolean r0 = r2.f3608f
            if (r0 == 0) goto L17
            androidx.lifecycle.w r0 = r2.f3611i
            androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_RESUME
            r0.e(r1)
            r0 = 0
            r2.f3608f = r0
            goto L21
        L17:
            android.os.Handler r0 = r2.f3610h
            D1.i.b(r0)
            C.t r1 = r2.f3612j
            r0.removeCallbacks(r1)
        L21:
            return
    }

    @Override // androidx.lifecycle.InterfaceC0260u
    public final androidx.lifecycle.AbstractC0256p getLifecycle() {
            r1 = this;
            androidx.lifecycle.w r0 = r1.f3611i
            return r0
    }
}
