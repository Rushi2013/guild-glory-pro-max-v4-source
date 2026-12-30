package o0;
/* renamed from: o0.A  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0525A implements G.InterfaceC0101j {

    /* renamed from: d  reason: collision with root package name */
    public final q0.C0743D f5213d;

    /* renamed from: e  reason: collision with root package name */
    public G.r f5214e;

    /* renamed from: f  reason: collision with root package name */
    public o0.InterfaceC0548Y f5215f;

    /* renamed from: g  reason: collision with root package name */
    public int f5216g;

    /* renamed from: h  reason: collision with root package name */
    public int f5217h;

    /* renamed from: i  reason: collision with root package name */
    public final java.util.HashMap f5218i;

    /* renamed from: j  reason: collision with root package name */
    public final java.util.HashMap f5219j;

    /* renamed from: k  reason: collision with root package name */
    public final o0.C0570v f5220k;

    /* renamed from: l  reason: collision with root package name */
    public final o0.C0568t f5221l;

    /* renamed from: m  reason: collision with root package name */
    public final java.util.HashMap f5222m;

    /* renamed from: n  reason: collision with root package name */
    public final o0.C0547X f5223n;

    /* renamed from: o  reason: collision with root package name */
    public final java.util.LinkedHashMap f5224o;

    /* renamed from: p  reason: collision with root package name */
    public final I.d f5225p;

    /* renamed from: q  reason: collision with root package name */
    public int f5226q;

    /* renamed from: r  reason: collision with root package name */
    public int f5227r;

    /* renamed from: s  reason: collision with root package name */
    public final java.lang.String f5228s;

    public C0525A(q0.C0743D r1, o0.InterfaceC0548Y r2) {
            r0 = this;
            r0.<init>()
            r0.f5213d = r1
            r0.f5215f = r2
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f5218i = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f5219j = r1
            o0.v r1 = new o0.v
            r1.<init>(r0)
            r0.f5220k = r1
            o0.t r1 = new o0.t
            r1.<init>(r0)
            r0.f5221l = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f5222m = r1
            o0.X r1 = new o0.X
            r1.<init>()
            r0.f5223n = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            r0.f5224o = r1
            I.d r1 = new I.d
            r2 = 16
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r1.<init>(r2)
            r0.f5225p = r1
            java.lang.String r1 = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement."
            r0.f5228s = r1
            return
    }

    public static G.C0122u i(G.C0122u r1, q0.C0743D r2, boolean r3, G.r r4, O.o r5) {
            if (r1 == 0) goto L6
            boolean r0 = r1.f1589u
            if (r0 == 0) goto L13
        L6:
            android.view.ViewGroup$LayoutParams r1 = r0.u1.f6899a
            F0.n r1 = new F0.n
            r1.<init>(r2)
            G.u r2 = new G.u
            r2.<init>(r4, r1)
            r1 = r2
        L13:
            if (r3 != 0) goto L19
            r1.j(r5)
            goto L33
        L19:
            G.p r2 = r1.f1588t
            r3 = 100
            r2.f1535y = r3
            r4 = 1
            r2.f1534x = r4
            r1.j(r5)
            boolean r4 = r2.f1499E
            if (r4 != 0) goto L34
            int r4 = r2.f1535y
            if (r4 != r3) goto L34
            r3 = -1
            r2.f1535y = r3
            r3 = 0
            r2.f1534x = r3
        L33:
            return r1
        L34:
            java.lang.String r1 = "Cannot disable reuse from root if it was caused by other groups"
            G.C0089d.R(r1)
            r1 = 0
            throw r1
    }

    @Override // G.InterfaceC0101j
    public final void a() {
            r1 = this;
            r0 = 1
            r1.f(r0)
            return
    }

    @Override // G.InterfaceC0101j
    public final void b() {
            r1 = this;
            r0 = 0
            r1.f(r0)
            return
    }

    @Override // G.InterfaceC0101j
    public final void c() {
            r4 = this;
            r0 = 1
            q0.D r1 = r4.f5213d
            r1.f6109n = r0
            java.util.HashMap r0 = r4.f5218i
            java.util.Collection r2 = r0.values()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L11:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L25
            java.lang.Object r3 = r2.next()
            o0.s r3 = (o0.C0567s) r3
            G.u r3 = r3.f5286c
            if (r3 == 0) goto L11
            r3.l()
            goto L11
        L25:
            r1.L()
            r2 = 0
            r1.f6109n = r2
            r0.clear()
            java.util.HashMap r0 = r4.f5219j
            r0.clear()
            r4.f5227r = r2
            r4.f5226q = r2
            java.util.HashMap r0 = r4.f5222m
            r0.clear()
            r4.e()
            return
    }

    public final void d(int r13) {
            r12 = this;
            r0 = 0
            r12.f5226q = r0
            q0.D r1 = r12.f5213d
            java.util.List r1 = r1.p()
            I.a r1 = (I.a) r1
            I.d r1 = r1.f1747d
            int r1 = r1.f1755f
            int r2 = r12.f5227r
            int r1 = r1 - r2
            r2 = 1
            int r1 = r1 - r2
            if (r13 > r1) goto Ld6
            o0.X r3 = r12.f5223n
            r3.clear()
            if (r13 > r1) goto L45
            r3 = r13
        L1e:
            q0.D r4 = r12.f5213d
            java.util.List r4 = r4.p()
            I.a r4 = (I.a) r4
            java.lang.Object r4 = r4.get(r3)
            q0.D r4 = (q0.C0743D) r4
            java.util.HashMap r5 = r12.f5218i
            java.lang.Object r4 = r5.get(r4)
            D1.i.b(r4)
            o0.s r4 = (o0.C0567s) r4
            java.lang.Object r4 = r4.f5284a
            o0.X r5 = r12.f5223n
            java.util.Set r5 = r5.f5260d
            r5.add(r4)
            if (r3 == r1) goto L45
            int r3 = r3 + 1
            goto L1e
        L45:
            o0.Y r3 = r12.f5215f
            o0.X r4 = r12.f5223n
            r3.f(r4)
            Q.i r3 = Q.t.c()
            if (r3 == 0) goto L57
            kotlin.jvm.functions.Function1 r4 = r3.f()
            goto L58
        L57:
            r4 = 0
        L58:
            Q.i r5 = Q.t.d(r3)
            r6 = r0
        L5d:
            if (r1 < r13) goto Ld2
            q0.D r7 = r12.f5213d     // Catch: java.lang.Throwable -> Lad
            java.util.List r7 = r7.p()     // Catch: java.lang.Throwable -> Lad
            I.a r7 = (I.a) r7     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r7 = r7.get(r1)     // Catch: java.lang.Throwable -> Lad
            q0.D r7 = (q0.C0743D) r7     // Catch: java.lang.Throwable -> Lad
            java.util.HashMap r8 = r12.f5218i     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r8 = r8.get(r7)     // Catch: java.lang.Throwable -> Lad
            D1.i.b(r8)     // Catch: java.lang.Throwable -> Lad
            o0.s r8 = (o0.C0567s) r8     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r9 = r8.f5284a     // Catch: java.lang.Throwable -> Lad
            o0.X r10 = r12.f5223n     // Catch: java.lang.Throwable -> Lad
            java.util.Set r10 = r10.f5260d     // Catch: java.lang.Throwable -> Lad
            boolean r10 = r10.contains(r9)     // Catch: java.lang.Throwable -> Lad
            if (r10 == 0) goto Laf
            int r10 = r12.f5226q     // Catch: java.lang.Throwable -> Lad
            int r10 = r10 + r2
            r12.f5226q = r10     // Catch: java.lang.Throwable -> Lad
            G.j0 r10 = r8.f5289f     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r10 = r10.getValue()     // Catch: java.lang.Throwable -> Lad
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> Lad
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> Lad
            if (r10 == 0) goto Lc6
            q0.K r6 = r7.f6121z     // Catch: java.lang.Throwable -> Lad
            q0.J r7 = r6.f6196r     // Catch: java.lang.Throwable -> Lad
            r10 = 3
            r7.f6166n = r10     // Catch: java.lang.Throwable -> Lad
            q0.I r6 = r6.f6197s     // Catch: java.lang.Throwable -> Lad
            if (r6 == 0) goto La4
            r6.f6139l = r10     // Catch: java.lang.Throwable -> Lad
        La4:
            G.j0 r6 = r8.f5289f     // Catch: java.lang.Throwable -> Lad
            java.lang.Boolean r7 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> Lad
            r6.setValue(r7)     // Catch: java.lang.Throwable -> Lad
            r6 = r2
            goto Lc6
        Lad:
            r13 = move-exception
            goto Lce
        Laf:
            q0.D r10 = r12.f5213d     // Catch: java.lang.Throwable -> Lad
            r10.f6109n = r2     // Catch: java.lang.Throwable -> Lad
            java.util.HashMap r11 = r12.f5218i     // Catch: java.lang.Throwable -> Lad
            r11.remove(r7)     // Catch: java.lang.Throwable -> Lad
            G.u r7 = r8.f5286c     // Catch: java.lang.Throwable -> Lad
            if (r7 == 0) goto Lbf
            r7.l()     // Catch: java.lang.Throwable -> Lad
        Lbf:
            q0.D r7 = r12.f5213d     // Catch: java.lang.Throwable -> Lad
            r7.M(r1, r2)     // Catch: java.lang.Throwable -> Lad
            r10.f6109n = r0     // Catch: java.lang.Throwable -> Lad
        Lc6:
            java.util.HashMap r7 = r12.f5219j     // Catch: java.lang.Throwable -> Lad
            r7.remove(r9)     // Catch: java.lang.Throwable -> Lad
            int r1 = r1 + (-1)
            goto L5d
        Lce:
            Q.t.f(r3, r5, r4)
            throw r13
        Ld2:
            Q.t.f(r3, r5, r4)
            goto Ld7
        Ld6:
            r6 = r0
        Ld7:
            if (r6 == 0) goto Lfb
            java.lang.Object r13 = Q.p.f2649b
            monitor-enter(r13)
            java.util.concurrent.atomic.AtomicReference r1 = Q.p.f2656i     // Catch: java.lang.Throwable -> Lf0
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> Lf0
            Q.c r1 = (Q.C0176c) r1     // Catch: java.lang.Throwable -> Lf0
            j.C r1 = r1.f2611h     // Catch: java.lang.Throwable -> Lf0
            if (r1 == 0) goto Lf2
            boolean r1 = r1.h()     // Catch: java.lang.Throwable -> Lf0
            if (r1 != r2) goto Lf2
            r0 = r2
            goto Lf2
        Lf0:
            r0 = move-exception
            goto Lf9
        Lf2:
            monitor-exit(r13)
            if (r0 == 0) goto Lfb
            Q.p.a()
            goto Lfb
        Lf9:
            monitor-exit(r13)
            throw r0
        Lfb:
            r12.e()
            return
    }

    public final void e() {
            r4 = this;
            q0.D r0 = r4.f5213d
            java.util.List r0 = r0.p()
            I.a r0 = (I.a) r0
            I.d r0 = r0.f1747d
            int r0 = r0.f1755f
            java.util.HashMap r1 = r4.f5218i
            int r2 = r1.size()
            if (r2 != r0) goto L73
            int r1 = r4.f5226q
            int r1 = r0 - r1
            int r2 = r4.f5227r
            int r1 = r1 - r2
            if (r1 < 0) goto L4e
            java.util.HashMap r0 = r4.f5222m
            int r1 = r0.size()
            int r2 = r4.f5227r
            if (r1 != r2) goto L28
            return
        L28:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Incorrect state. Precomposed children "
            r1.<init>(r2)
            int r2 = r4.f5227r
            r1.append(r2)
            java.lang.String r2 = ". Map size "
            r1.append(r2)
            int r0 = r0.size()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L4e:
            java.lang.String r1 = "Incorrect state. Total children "
            java.lang.String r2 = ". Reusable children "
            java.lang.StringBuilder r0 = A.AbstractC0016m.h(r1, r0, r2)
            int r1 = r4.f5226q
            r0.append(r1)
            java.lang.String r1 = ". Precomposed children "
            r0.append(r1)
            int r1 = r4.f5227r
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L73:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Inconsistency between the count of nodes tracked by the state ("
            r2.<init>(r3)
            int r1 = r1.size()
            r2.append(r1)
            java.lang.String r1 = ") and the children count on the SubcomposeLayout ("
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = "). Are you trying to use the state of the disposed SubcomposeLayout?"
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    public final void f(boolean r11) {
            r10 = this;
            r0 = 0
            r10.f5227r = r0
            java.util.HashMap r1 = r10.f5222m
            r1.clear()
            q0.D r1 = r10.f5213d
            java.util.List r2 = r1.p()
            I.a r2 = (I.a) r2
            I.d r2 = r2.f1747d
            int r2 = r2.f1755f
            int r3 = r10.f5226q
            if (r3 == r2) goto L8d
            r10.f5226q = r2
            Q.i r3 = Q.t.c()
            if (r3 == 0) goto L25
            kotlin.jvm.functions.Function1 r4 = r3.f()
            goto L26
        L25:
            r4 = 0
        L26:
            Q.i r5 = Q.t.d(r3)
        L2a:
            if (r0 >= r2) goto L85
            java.util.List r6 = r1.p()     // Catch: java.lang.Throwable -> L71
            I.a r6 = (I.a) r6     // Catch: java.lang.Throwable -> L71
            java.lang.Object r6 = r6.get(r0)     // Catch: java.lang.Throwable -> L71
            q0.D r6 = (q0.C0743D) r6     // Catch: java.lang.Throwable -> L71
            java.util.HashMap r7 = r10.f5218i     // Catch: java.lang.Throwable -> L71
            java.lang.Object r7 = r7.get(r6)     // Catch: java.lang.Throwable -> L71
            o0.s r7 = (o0.C0567s) r7     // Catch: java.lang.Throwable -> L71
            if (r7 == 0) goto L7e
            G.j0 r8 = r7.f5289f     // Catch: java.lang.Throwable -> L71
            java.lang.Object r8 = r8.getValue()     // Catch: java.lang.Throwable -> L71
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch: java.lang.Throwable -> L71
            boolean r8 = r8.booleanValue()     // Catch: java.lang.Throwable -> L71
            if (r8 == 0) goto L7e
            q0.K r6 = r6.f6121z     // Catch: java.lang.Throwable -> L71
            q0.J r8 = r6.f6196r     // Catch: java.lang.Throwable -> L71
            r9 = 3
            r8.f6166n = r9     // Catch: java.lang.Throwable -> L71
            q0.I r6 = r6.f6197s     // Catch: java.lang.Throwable -> L71
            if (r6 == 0) goto L5d
            r6.f6139l = r9     // Catch: java.lang.Throwable -> L71
        L5d:
            if (r11 == 0) goto L73
            G.u r6 = r7.f5286c     // Catch: java.lang.Throwable -> L71
            if (r6 == 0) goto L66
            r6.k()     // Catch: java.lang.Throwable -> L71
        L66:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L71
            G.W r8 = G.W.f1429i     // Catch: java.lang.Throwable -> L71
            G.j0 r6 = G.C0089d.J(r6, r8)     // Catch: java.lang.Throwable -> L71
            r7.f5289f = r6     // Catch: java.lang.Throwable -> L71
            goto L7a
        L71:
            r11 = move-exception
            goto L81
        L73:
            G.j0 r6 = r7.f5289f     // Catch: java.lang.Throwable -> L71
            java.lang.Boolean r8 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L71
            r6.setValue(r8)     // Catch: java.lang.Throwable -> L71
        L7a:
            o0.H r6 = o0.AbstractC0542S.f5252a     // Catch: java.lang.Throwable -> L71
            r7.f5284a = r6     // Catch: java.lang.Throwable -> L71
        L7e:
            int r0 = r0 + 1
            goto L2a
        L81:
            Q.t.f(r3, r5, r4)
            throw r11
        L85:
            Q.t.f(r3, r5, r4)
            java.util.HashMap r11 = r10.f5219j
            r11.clear()
        L8d:
            r10.e()
            return
    }

    public final o0.InterfaceC0543T g(java.lang.Object r8, kotlin.jvm.functions.Function2 r9) {
            r7 = this;
            q0.D r0 = r7.f5213d
            boolean r1 = r0.D()
            if (r1 != 0) goto Le
            o0.y r8 = new o0.y
            r8.<init>()
            return r8
        Le:
            r7.e()
            java.util.HashMap r1 = r7.f5219j
            boolean r1 = r1.containsKey(r8)
            if (r1 != 0) goto L76
            java.util.LinkedHashMap r1 = r7.f5224o
            r1.remove(r8)
            java.util.HashMap r1 = r7.f5222m
            java.lang.Object r2 = r1.get(r8)
            if (r2 != 0) goto L71
            q0.D r2 = r7.j(r8)
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L51
            java.util.List r5 = r0.p()
            I.a r5 = (I.a) r5
            I.d r5 = r5.f1747d
            int r5 = r5.j(r2)
            java.util.List r6 = r0.p()
            I.a r6 = (I.a) r6
            I.d r6 = r6.f1747d
            int r6 = r6.f1755f
            r0.f6109n = r4
            r0.H(r5, r6, r4)
            r0.f6109n = r3
            int r0 = r7.f5227r
            int r0 = r0 + r4
            r7.f5227r = r0
            goto L6e
        L51:
            java.util.List r2 = r0.p()
            I.a r2 = (I.a) r2
            I.d r2 = r2.f1747d
            int r2 = r2.f1755f
            q0.D r5 = new q0.D
            r6 = 2
            r5.<init>(r6, r3, r4)
            r0.f6109n = r4
            r0.x(r2, r5)
            r0.f6109n = r3
            int r0 = r7.f5227r
            int r0 = r0 + r4
            r7.f5227r = r0
            r2 = r5
        L6e:
            r1.put(r8, r2)
        L71:
            q0.D r2 = (q0.C0743D) r2
            r7.h(r2, r8, r9)
        L76:
            o0.z r9 = new o0.z
            r9.<init>(r7, r8)
            return r9
    }

    public final void h(q0.C0743D r12, java.lang.Object r13, kotlin.jvm.functions.Function2 r14) {
            r11 = this;
            java.util.HashMap r0 = r11.f5218i
            java.lang.Object r1 = r0.get(r12)
            r2 = 0
            if (r1 != 0) goto L23
            o0.s r1 = new o0.s
            O.o r3 = o0.AbstractC0556h.f5270a
            r1.<init>()
            r1.f5284a = r13
            r1.f5285b = r3
            r1.f5286c = r2
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            G.W r3 = G.W.f1429i
            G.j0 r13 = G.C0089d.J(r13, r3)
            r1.f5289f = r13
            r0.put(r12, r1)
        L23:
            o0.s r1 = (o0.C0567s) r1
            G.u r13 = r1.f5286c
            r0 = 0
            r3 = 1
            if (r13 == 0) goto L40
            java.lang.Object r4 = r13.f1575g
            monitor-enter(r4)
            A.Z r13 = r13.f1585q     // Catch: java.lang.Throwable -> L3d
            java.lang.Object r13 = r13.f81e     // Catch: java.lang.Throwable -> L3d
            j.z r13 = (j.z) r13     // Catch: java.lang.Throwable -> L3d
            int r13 = r13.f4339e     // Catch: java.lang.Throwable -> L3d
            if (r13 <= 0) goto L3a
            r13 = r3
            goto L3b
        L3a:
            r13 = r0
        L3b:
            monitor-exit(r4)
            goto L41
        L3d:
            r12 = move-exception
            monitor-exit(r4)
            throw r12
        L40:
            r13 = r3
        L41:
            kotlin.jvm.functions.Function2 r4 = r1.f5285b
            if (r4 != r14) goto L4b
            if (r13 != 0) goto L4b
            boolean r13 = r1.f5287d
            if (r13 == 0) goto L86
        L4b:
            r1.f5285b = r14
            Q.i r13 = Q.t.c()
            if (r13 == 0) goto L57
            kotlin.jvm.functions.Function1 r2 = r13.f()
        L57:
            Q.i r14 = Q.t.d(r13)
            q0.D r4 = r11.f5213d     // Catch: java.lang.Throwable -> L87
            r4.f6109n = r3     // Catch: java.lang.Throwable -> L87
            kotlin.jvm.functions.Function2 r5 = r1.f5285b     // Catch: java.lang.Throwable -> L87
            G.u r6 = r1.f5286c     // Catch: java.lang.Throwable -> L87
            G.r r7 = r11.f5214e     // Catch: java.lang.Throwable -> L87
            if (r7 == 0) goto L89
            boolean r8 = r1.f5288e     // Catch: java.lang.Throwable -> L87
            D.c r9 = new D.c     // Catch: java.lang.Throwable -> L87
            r10 = 3
            r9.<init>(r1, r5, r10)     // Catch: java.lang.Throwable -> L87
            O.o r5 = new O.o     // Catch: java.lang.Throwable -> L87
            r10 = -1750409193(0xffffffff97aae017, float:-1.1042561E-24)
            r5.<init>(r10, r9, r3)     // Catch: java.lang.Throwable -> L87
            G.u r12 = i(r6, r12, r8, r7, r5)     // Catch: java.lang.Throwable -> L87
            r1.f5286c = r12     // Catch: java.lang.Throwable -> L87
            r1.f5288e = r0     // Catch: java.lang.Throwable -> L87
            r4.f6109n = r0     // Catch: java.lang.Throwable -> L87
            Q.t.f(r13, r14, r2)
            r1.f5287d = r0
        L86:
            return
        L87:
            r12 = move-exception
            goto L91
        L89:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L87
            java.lang.String r0 = "parent composition reference not set"
            r12.<init>(r0)     // Catch: java.lang.Throwable -> L87
            throw r12     // Catch: java.lang.Throwable -> L87
        L91:
            Q.t.f(r13, r14, r2)
            throw r12
    }

    public final q0.C0743D j(java.lang.Object r12) {
            r11 = this;
            int r0 = r11.f5226q
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            q0.D r0 = r11.f5213d
            java.util.List r2 = r0.p()
            I.a r2 = (I.a) r2
            I.d r2 = r2.f1747d
            int r2 = r2.f1755f
            int r3 = r11.f5227r
            int r2 = r2 - r3
            int r3 = r11.f5226q
            int r3 = r2 - r3
            r4 = 1
            int r2 = r2 - r4
            r5 = r2
        L1c:
            java.util.HashMap r6 = r11.f5218i
            r7 = -1
            if (r5 < r3) goto L43
            java.util.List r8 = r0.p()
            I.a r8 = (I.a) r8
            java.lang.Object r8 = r8.get(r5)
            q0.D r8 = (q0.C0743D) r8
            java.lang.Object r8 = r6.get(r8)
            D1.i.b(r8)
            o0.s r8 = (o0.C0567s) r8
            java.lang.Object r8 = r8.f5284a
            boolean r8 = r8.equals(r12)
            if (r8 == 0) goto L40
            r8 = r5
            goto L44
        L40:
            int r5 = r5 + (-1)
            goto L1c
        L43:
            r8 = r7
        L44:
            if (r8 != r7) goto L75
        L46:
            if (r2 < r3) goto L74
            java.util.List r5 = r0.p()
            I.a r5 = (I.a) r5
            java.lang.Object r5 = r5.get(r2)
            q0.D r5 = (q0.C0743D) r5
            java.lang.Object r5 = r6.get(r5)
            D1.i.b(r5)
            o0.s r5 = (o0.C0567s) r5
            java.lang.Object r9 = r5.f5284a
            o0.H r10 = o0.AbstractC0542S.f5252a
            if (r9 == r10) goto L6f
            o0.Y r10 = r11.f5215f
            boolean r9 = r10.e(r12, r9)
            if (r9 == 0) goto L6c
            goto L6f
        L6c:
            int r2 = r2 + (-1)
            goto L46
        L6f:
            r5.f5284a = r12
            r5 = r2
            r8 = r5
            goto L75
        L74:
            r5 = r2
        L75:
            if (r8 != r7) goto L78
            goto Lab
        L78:
            if (r5 == r3) goto L82
            r0.f6109n = r4
            r0.H(r5, r3, r4)
            r12 = 0
            r0.f6109n = r12
        L82:
            int r12 = r11.f5226q
            int r12 = r12 + r7
            r11.f5226q = r12
            java.util.List r12 = r0.p()
            I.a r12 = (I.a) r12
            java.lang.Object r12 = r12.get(r3)
            r1 = r12
            q0.D r1 = (q0.C0743D) r1
            java.lang.Object r12 = r6.get(r1)
            D1.i.b(r12)
            o0.s r12 = (o0.C0567s) r12
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            G.W r2 = G.W.f1429i
            G.j0 r0 = G.C0089d.J(r0, r2)
            r12.f5289f = r0
            r12.f5288e = r4
            r12.f5287d = r4
        Lab:
            return r1
    }
}
