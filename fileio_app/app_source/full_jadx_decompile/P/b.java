package P;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b implements G.A0 {

    /* renamed from: d  reason: collision with root package name */
    public P.n f2430d;

    /* renamed from: e  reason: collision with root package name */
    public P.k f2431e;

    /* renamed from: f  reason: collision with root package name */
    public java.lang.String f2432f;

    /* renamed from: g  reason: collision with root package name */
    public java.lang.Object f2433g;

    /* renamed from: h  reason: collision with root package name */
    public java.lang.Object[] f2434h;

    /* renamed from: i  reason: collision with root package name */
    public F0.n f2435i;

    /* renamed from: j  reason: collision with root package name */
    public final A.K f2436j;

    public b(P.n r1, P.k r2, java.lang.String r3, java.lang.Object r4, java.lang.Object[] r5) {
            r0 = this;
            r0.<init>()
            r0.f2430d = r1
            r0.f2431e = r2
            r0.f2432f = r3
            r0.f2433g = r4
            r0.f2434h = r5
            A.K r1 = new A.K
            r2 = 10
            r1.<init>(r2, r0)
            r0.f2436j = r1
            return
    }

    @Override // G.A0
    public final void a() {
            r1 = this;
            F0.n r0 = r1.f2435i
            if (r0 == 0) goto L7
            r0.B()
        L7:
            return
    }

    @Override // G.A0
    public final void b() {
            r0 = this;
            r0.d()
            return
    }

    @Override // G.A0
    public final void c() {
            r1 = this;
            F0.n r0 = r1.f2435i
            if (r0 == 0) goto L7
            r0.B()
        L7:
            return
    }

    public final void d() {
            r4 = this;
            P.k r0 = r4.f2431e
            F0.n r1 = r4.f2435i
            if (r1 != 0) goto L62
            if (r0 == 0) goto L61
            A.K r1 = r4.f2436j
            java.lang.Object r2 = r1.invoke()
            if (r2 == 0) goto L59
            boolean r3 = r0.b(r2)
            if (r3 != 0) goto L59
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            boolean r1 = r2 instanceof Q.q
            if (r1 == 0) goto L51
            Q.q r2 = (Q.q) r2
            G.M0 r1 = r2.d()
            G.W r3 = G.W.f1426f
            if (r1 == r3) goto L39
            G.M0 r1 = r2.d()
            G.W r3 = G.W.f1429i
            if (r1 == r3) goto L39
            G.M0 r1 = r2.d()
            G.W r3 = G.W.f1427g
            if (r1 == r3) goto L39
            java.lang.String r1 = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver"
            goto L55
        L39:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "MutableState containing "
            r1.<init>(r3)
            java.lang.Object r2 = r2.getValue()
            r1.append(r2)
            java.lang.String r2 = " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable()."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            goto L55
        L51:
            java.lang.String r1 = i0.c.s(r2)
        L55:
            r0.<init>(r1)
            throw r0
        L59:
            java.lang.String r2 = r4.f2432f
            F0.n r0 = r0.c(r2, r1)
            r4.f2435i = r0
        L61:
            return
        L62:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "entry("
            r0.<init>(r1)
            F0.n r1 = r4.f2435i
            r0.append(r1)
            java.lang.String r1 = ") is not null"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }
}
