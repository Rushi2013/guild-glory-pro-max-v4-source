package androidx.lifecycle;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class J {

    /* renamed from: a  reason: collision with root package name */
    public static final E0.a f3627a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final E0.a f3628b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final E0.a f3629c = null;

    /* renamed from: d  reason: collision with root package name */
    public static final i1.C0371d f3630d = null;

    static {
            E0.a r0 = new E0.a
            r1 = 10
            r0.<init>(r1)
            androidx.lifecycle.J.f3627a = r0
            E0.a r0 = new E0.a
            r1 = 11
            r0.<init>(r1)
            androidx.lifecycle.J.f3628b = r0
            E0.a r0 = new E0.a
            r1 = 9
            r0.<init>(r1)
            androidx.lifecycle.J.f3629c = r0
            i1.d r0 = new i1.d
            r0.<init>()
            androidx.lifecycle.J.f3630d = r0
            return
    }

    public static final void a(androidx.lifecycle.O r1, k1.C0411e r2, androidx.lifecycle.AbstractC0256p r3) {
            java.lang.String r0 = "registry"
            D1.i.e(r2, r0)
            java.lang.String r0 = "lifecycle"
            D1.i.e(r3, r0)
            java.lang.String r0 = "androidx.lifecycle.savedstate.vm.tag"
            java.lang.AutoCloseable r1 = r1.c(r0)
            androidx.lifecycle.H r1 = (androidx.lifecycle.H) r1
            if (r1 == 0) goto L39
            boolean r0 = r1.f3626f
            if (r0 != 0) goto L39
            r1.e(r3, r2)
            r1 = r3
            androidx.lifecycle.w r1 = (androidx.lifecycle.w) r1
            androidx.lifecycle.o r1 = r1.f3678c
            androidx.lifecycle.o r0 = androidx.lifecycle.EnumC0255o.f3668e
            if (r1 == r0) goto L36
            androidx.lifecycle.o r0 = androidx.lifecycle.EnumC0255o.f3670g
            int r1 = r1.compareTo(r0)
            if (r1 < 0) goto L2d
            goto L36
        L2d:
            androidx.lifecycle.g r1 = new androidx.lifecycle.g
            r1.<init>(r3, r2)
            r3.a(r1)
            goto L39
        L36:
            r2.d()
        L39:
            return
    }

    public static androidx.lifecycle.G b(android.os.Bundle r5, android.os.Bundle r6) {
            if (r5 != 0) goto L37
            if (r6 != 0) goto La
            androidx.lifecycle.G r5 = new androidx.lifecycle.G
            r5.<init>()
            goto L36
        La:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.util.Set r0 = r6.keySet()
            java.util.Iterator r0 = r0.iterator()
        L17:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L30
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "key"
            D1.i.d(r1, r2)
            java.lang.Object r2 = r6.get(r1)
            r5.put(r1, r2)
            goto L17
        L30:
            androidx.lifecycle.G r6 = new androidx.lifecycle.G
            r6.<init>(r5)
            r5 = r6
        L36:
            return r5
        L37:
            java.lang.Class<androidx.lifecycle.G> r6 = androidx.lifecycle.G.class
            java.lang.ClassLoader r6 = r6.getClassLoader()
            D1.i.b(r6)
            r5.setClassLoader(r6)
            java.lang.String r6 = "keys"
            java.util.ArrayList r6 = r5.getParcelableArrayList(r6)
            java.lang.String r0 = "values"
            java.util.ArrayList r5 = r5.getParcelableArrayList(r0)
            if (r6 == 0) goto L84
            if (r5 == 0) goto L84
            int r0 = r6.size()
            int r1 = r5.size()
            if (r0 != r1) goto L84
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            int r1 = r6.size()
            r2 = 0
        L67:
            if (r2 >= r1) goto L7e
            java.lang.Object r3 = r6.get(r2)
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.String"
            D1.i.c(r3, r4)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r5.get(r2)
            r0.put(r3, r4)
            int r2 = r2 + 1
            goto L67
        L7e:
            androidx.lifecycle.G r5 = new androidx.lifecycle.G
            r5.<init>(r0)
            return r5
        L84:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Invalid bundle passed as restored state"
            r5.<init>(r6)
            throw r5
    }

    public static final androidx.lifecycle.G c(g1.C0354c r7) {
            E0.a r0 = androidx.lifecycle.J.f3627a
            java.util.LinkedHashMap r7 = r7.f4169a
            java.lang.Object r0 = r7.get(r0)
            k1.g r0 = (k1.InterfaceC0413g) r0
            if (r0 == 0) goto L8c
            E0.a r1 = androidx.lifecycle.J.f3628b
            java.lang.Object r1 = r7.get(r1)
            androidx.lifecycle.U r1 = (androidx.lifecycle.U) r1
            if (r1 == 0) goto L84
            E0.a r2 = androidx.lifecycle.J.f3629c
            java.lang.Object r2 = r7.get(r2)
            android.os.Bundle r2 = (android.os.Bundle) r2
            i1.d r3 = i1.C0371d.f4221a
            java.lang.Object r7 = r7.get(r3)
            java.lang.String r7 = (java.lang.String) r7
            if (r7 == 0) goto L7c
            k1.e r0 = r0.getSavedStateRegistry()
            k1.d r0 = r0.b()
            boolean r3 = r0 instanceof androidx.lifecycle.K
            r4 = 0
            if (r3 == 0) goto L38
            androidx.lifecycle.K r0 = (androidx.lifecycle.K) r0
            goto L39
        L38:
            r0 = r4
        L39:
            if (r0 == 0) goto L74
            androidx.lifecycle.L r1 = f(r1)
            java.util.LinkedHashMap r1 = r1.f3635b
            java.lang.Object r3 = r1.get(r7)
            androidx.lifecycle.G r3 = (androidx.lifecycle.G) r3
            if (r3 != 0) goto L73
            java.lang.Class[] r3 = androidx.lifecycle.G.f3618f
            r0.b()
            android.os.Bundle r3 = r0.f3633c
            if (r3 == 0) goto L57
            android.os.Bundle r3 = r3.getBundle(r7)
            goto L58
        L57:
            r3 = r4
        L58:
            android.os.Bundle r5 = r0.f3633c
            if (r5 == 0) goto L5f
            r5.remove(r7)
        L5f:
            android.os.Bundle r5 = r0.f3633c
            if (r5 == 0) goto L6c
            boolean r5 = r5.isEmpty()
            r6 = 1
            if (r5 != r6) goto L6c
            r0.f3633c = r4
        L6c:
            androidx.lifecycle.G r3 = b(r3, r2)
            r1.put(r7, r3)
        L73:
            return r3
        L74:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call"
            r7.<init>(r0)
            throw r7
        L7c:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "CreationExtras must have a value by `VIEW_MODEL_KEY`"
            r7.<init>(r0)
            throw r7
        L84:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`"
            r7.<init>(r0)
            throw r7
        L8c:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`"
            r7.<init>(r0)
            throw r7
    }

    public static final androidx.lifecycle.InterfaceC0260u d(android.view.View r1) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            androidx.lifecycle.V r0 = androidx.lifecycle.V.f3649f
            K1.f r1 = K1.h.l0(r1, r0)
            androidx.lifecycle.V r0 = androidx.lifecycle.V.f3650g
            K1.d r1 = K1.h.m0(r1, r0)
            java.lang.Object r1 = K1.h.k0(r1)
            androidx.lifecycle.u r1 = (androidx.lifecycle.InterfaceC0260u) r1
            return r1
    }

    public static final androidx.lifecycle.U e(android.view.View r1) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            androidx.lifecycle.V r0 = androidx.lifecycle.V.f3651h
            K1.f r1 = K1.h.l0(r1, r0)
            androidx.lifecycle.V r0 = androidx.lifecycle.V.f3652i
            K1.d r1 = K1.h.m0(r1, r0)
            java.lang.Object r1 = K1.h.k0(r1)
            androidx.lifecycle.U r1 = (androidx.lifecycle.U) r1
            return r1
    }

    public static final androidx.lifecycle.L f(androidx.lifecycle.U r3) {
            androidx.lifecycle.I r0 = new androidx.lifecycle.I
            r0.<init>()
            androidx.lifecycle.T r1 = r3.getViewModelStore()
            boolean r2 = r3 instanceof androidx.lifecycle.InterfaceC0250j
            if (r2 == 0) goto L14
            androidx.lifecycle.j r3 = (androidx.lifecycle.InterfaceC0250j) r3
            g1.b r3 = r3.getDefaultViewModelCreationExtras()
            goto L16
        L14:
            g1.a r3 = g1.C0352a.f4168b
        L16:
            java.lang.String r2 = "store"
            D1.i.e(r1, r2)
            java.lang.String r2 = "defaultCreationExtras"
            D1.i.e(r3, r2)
            F0.n r2 = new F0.n
            r2.<init>(r1, r0, r3)
            java.lang.Class<androidx.lifecycle.L> r3 = androidx.lifecycle.L.class
            D1.e r3 = D1.u.a(r3)
            java.lang.String r0 = "androidx.lifecycle.internal.SavedStateHandlesVM"
            androidx.lifecycle.O r3 = r2.q(r3, r0)
            androidx.lifecycle.L r3 = (androidx.lifecycle.L) r3
            return r3
    }

    public static final i1.C0368a g(androidx.lifecycle.O r5) {
            i1.d r0 = androidx.lifecycle.J.f3630d
            monitor-enter(r0)
            java.lang.String r1 = "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY"
            java.lang.AutoCloseable r1 = r5.c(r1)     // Catch: java.lang.Throwable -> L2b
            i1.a r1 = (i1.C0368a) r1     // Catch: java.lang.Throwable -> L2b
            if (r1 != 0) goto L2d
            v1.j r1 = v1.j.f7354d     // Catch: java.lang.Throwable -> L2b
            T1.d r2 = M1.D.f1955a     // Catch: java.lang.Throwable -> L15 java.lang.Throwable -> L2b
            N1.d r2 = R1.n.f2811a     // Catch: java.lang.Throwable -> L15 java.lang.Throwable -> L2b
            N1.d r1 = r2.f2057i     // Catch: java.lang.Throwable -> L15 java.lang.Throwable -> L2b
        L15:
            i1.a r2 = new i1.a     // Catch: java.lang.Throwable -> L2b
            M1.l0 r3 = new M1.l0     // Catch: java.lang.Throwable -> L2b
            r4 = 0
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L2b
            v1.i r1 = r1.o(r3)     // Catch: java.lang.Throwable -> L2b
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L2b
            java.lang.String r1 = "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY"
            r5.a(r1, r2)     // Catch: java.lang.Throwable -> L2b
            r1 = r2
            goto L2d
        L2b:
            r5 = move-exception
            goto L2f
        L2d:
            monitor-exit(r0)
            return r1
        L2f:
            monitor-exit(r0)
            throw r5
    }

    public static final void h(android.view.View r1, androidx.lifecycle.InterfaceC0260u r2) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            r0 = 2131034195(0x7f050053, float:1.76789E38)
            r1.setTag(r0, r2)
            return
    }
}
