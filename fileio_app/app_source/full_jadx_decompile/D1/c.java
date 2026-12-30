package D1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class c implements J1.a, java.io.Serializable {

    /* renamed from: d  reason: collision with root package name */
    public transient J1.a f923d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Object f924e;

    /* renamed from: f  reason: collision with root package name */
    public final java.lang.Class f925f;

    /* renamed from: g  reason: collision with root package name */
    public final java.lang.String f926g;

    /* renamed from: h  reason: collision with root package name */
    public final java.lang.String f927h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f928i;

    public c(java.lang.Object r1, java.lang.Class r2, java.lang.String r3, java.lang.String r4, boolean r5) {
            r0 = this;
            r0.<init>()
            r0.f924e = r1
            r0.f925f = r2
            r0.f926g = r3
            r0.f927h = r4
            r0.f928i = r5
            return
    }

    public J1.a a() {
            r1 = this;
            J1.a r0 = r1.f923d
            if (r0 != 0) goto La
            J1.a r0 = r1.b()
            r1.f923d = r0
        La:
            return r0
    }

    public abstract J1.a b();

    public final D1.d c() {
            r2 = this;
            java.lang.Class r0 = r2.f925f
            boolean r1 = r2.f928i
            if (r1 == 0) goto L11
            D1.v r1 = D1.u.f944a
            r1.getClass()
            D1.m r1 = new D1.m
            r1.<init>(r0)
            goto L15
        L11:
            D1.e r1 = D1.u.a(r0)
        L15:
            return r1
    }

    public abstract J1.a d();

    @Override // kotlin.reflect.KAnnotatedElement
    public final java.util.List getAnnotations() {
            r1 = this;
            J1.a r0 = r1.d()
            D1.c r0 = (D1.c) r0
            java.util.List r0 = r0.getAnnotations()
            return r0
    }
}
