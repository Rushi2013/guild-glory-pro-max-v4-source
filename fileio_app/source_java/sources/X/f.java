package X;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final r0.C0838p f3044a;

    /* renamed from: b  reason: collision with root package name */
    public final X.e f3045b;

    /* renamed from: c  reason: collision with root package name */
    public final j.C f3046c;

    /* renamed from: d  reason: collision with root package name */
    public final j.C f3047d;

    /* renamed from: e  reason: collision with root package name */
    public final j.C f3048e;

    /* renamed from: f  reason: collision with root package name */
    public final j.C f3049f;

    public f(r0.C0838p r1, X.e r2) {
            r0 = this;
            r0.<init>()
            r0.f3044a = r1
            r0.f3045b = r2
            int r1 = j.G.f4244a
            j.C r1 = new j.C
            r1.<init>()
            r0.f3046c = r1
            j.C r1 = new j.C
            r1.<init>()
            r0.f3047d = r1
            j.C r1 = new j.C
            r1.<init>()
            r0.f3048e = r1
            j.C r1 = new j.C
            r1.<init>()
            r0.f3049f = r1
            return
    }

    public final boolean a() {
            r1 = this;
            j.C r0 = r1.f3046c
            boolean r0 = r0.h()
            if (r0 != 0) goto L1b
            j.C r0 = r1.f3048e
            boolean r0 = r0.h()
            if (r0 != 0) goto L1b
            j.C r0 = r1.f3047d
            boolean r0 = r0.h()
            if (r0 == 0) goto L19
            goto L1b
        L19:
            r0 = 0
            goto L1c
        L1b:
            r0 = 1
        L1c:
            return r0
    }

    public final void b(j.C r9, java.lang.Object r10) {
            r8 = this;
            boolean r9 = r9.a(r10)
            if (r9 == 0) goto L2c
            j.C r9 = r8.f3046c
            int r9 = r9.f4239d
            j.C r10 = r8.f3047d
            int r10 = r10.f4239d
            int r9 = r9 + r10
            j.C r10 = r8.f3048e
            int r10 = r10.f4239d
            int r9 = r9 + r10
            r10 = 1
            if (r9 != r10) goto L2c
            X.e r9 = new X.e
            java.lang.Class<X.f> r3 = X.f.class
            java.lang.String r4 = "invalidateNodes"
            r1 = 0
            java.lang.String r5 = "invalidateNodes()V"
            r6 = 0
            r7 = 0
            r0 = r9
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r0.p r10 = r8.f3044a
            r10.invoke(r9)
        L2c:
            return
    }
}
