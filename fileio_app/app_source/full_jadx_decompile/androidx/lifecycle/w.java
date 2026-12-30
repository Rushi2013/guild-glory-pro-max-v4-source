package androidx.lifecycle;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class w extends androidx.lifecycle.AbstractC0256p {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3676a;

    /* renamed from: b  reason: collision with root package name */
    public i.C0361a f3677b;

    /* renamed from: c  reason: collision with root package name */
    public androidx.lifecycle.EnumC0255o f3678c;

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.ref.WeakReference f3679d;

    /* renamed from: e  reason: collision with root package name */
    public int f3680e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3681f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f3682g;

    /* renamed from: h  reason: collision with root package name */
    public final java.util.ArrayList f3683h;

    /* renamed from: i  reason: collision with root package name */
    public final P1.G f3684i;

    public w(androidx.lifecycle.InterfaceC0260u r3) {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r1 = 0
            r0.<init>(r1)
            r0 = 1
            r2.f3676a = r0
            i.a r0 = new i.a
            r0.<init>()
            r2.f3677b = r0
            androidx.lifecycle.o r0 = androidx.lifecycle.EnumC0255o.f3668e
            r2.f3678c = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.f3683h = r1
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r3)
            r2.f3679d = r1
            P1.G r3 = new P1.G
            r3.<init>(r0)
            r2.f3684i = r3
            return
    }

    @Override // androidx.lifecycle.AbstractC0256p
    public final void a(androidx.lifecycle.InterfaceC0259t r10) {
            r9 = this;
            java.util.ArrayList r0 = r9.f3683h
            r1 = 1
            java.lang.String r2 = "observer"
            D1.i.e(r10, r2)
            java.lang.String r2 = "addObserver"
            r9.d(r2)
            androidx.lifecycle.o r2 = r9.f3678c
            androidx.lifecycle.o r3 = androidx.lifecycle.EnumC0255o.f3667d
            if (r2 != r3) goto L14
            goto L16
        L14:
            androidx.lifecycle.o r3 = androidx.lifecycle.EnumC0255o.f3668e
        L16:
            androidx.lifecycle.v r2 = new androidx.lifecycle.v
            r2.<init>()
            java.util.HashMap r4 = androidx.lifecycle.x.f3685a
            boolean r4 = r10 instanceof androidx.lifecycle.InterfaceC0258s
            boolean r5 = r10 instanceof androidx.lifecycle.InterfaceC0245e
            r6 = 0
            r7 = 0
            if (r4 == 0) goto L33
            if (r5 == 0) goto L33
            androidx.lifecycle.g r4 = new androidx.lifecycle.g
            r5 = r10
            androidx.lifecycle.e r5 = (androidx.lifecycle.InterfaceC0245e) r5
            r8 = r10
            androidx.lifecycle.s r8 = (androidx.lifecycle.InterfaceC0258s) r8
            r4.<init>(r5, r8)
            goto L87
        L33:
            if (r5 == 0) goto L3e
            androidx.lifecycle.g r4 = new androidx.lifecycle.g
            r5 = r10
            androidx.lifecycle.e r5 = (androidx.lifecycle.InterfaceC0245e) r5
            r4.<init>(r5, r6)
            goto L87
        L3e:
            if (r4 == 0) goto L44
            r4 = r10
            androidx.lifecycle.s r4 = (androidx.lifecycle.InterfaceC0258s) r4
            goto L87
        L44:
            java.lang.Class r4 = r10.getClass()
            int r5 = androidx.lifecycle.x.b(r4)
            r8 = 2
            if (r5 != r8) goto L82
            java.util.HashMap r5 = androidx.lifecycle.x.f3686b
            java.lang.Object r4 = r5.get(r4)
            D1.i.b(r4)
            java.util.List r4 = (java.util.List) r4
            int r5 = r4.size()
            if (r5 == r1) goto L78
            int r5 = r4.size()
            androidx.lifecycle.i[] r8 = new androidx.lifecycle.InterfaceC0249i[r5]
            if (r5 > 0) goto L6e
            k1.b r4 = new k1.b
            r4.<init>(r1, r8)
            goto L87
        L6e:
            java.lang.Object r0 = r4.get(r7)
            java.lang.reflect.Constructor r0 = (java.lang.reflect.Constructor) r0
            androidx.lifecycle.x.a(r0, r10)
            throw r6
        L78:
            java.lang.Object r0 = r4.get(r7)
            java.lang.reflect.Constructor r0 = (java.lang.reflect.Constructor) r0
            androidx.lifecycle.x.a(r0, r10)
            throw r6
        L82:
            androidx.lifecycle.g r4 = new androidx.lifecycle.g
            r4.<init>(r10)
        L87:
            r2.f3675b = r4
            r2.f3674a = r3
            i.a r3 = r9.f3677b
            i.c r4 = r3.a(r10)
            if (r4 == 0) goto L96
            java.lang.Object r6 = r4.f4182e
            goto Lb4
        L96:
            java.util.HashMap r4 = r3.f4177h
            i.c r5 = new i.c
            r5.<init>(r10, r2)
            int r8 = r3.f4191g
            int r8 = r8 + r1
            r3.f4191g = r8
            i.c r8 = r3.f4189e
            if (r8 != 0) goto Lab
            r3.f4188d = r5
            r3.f4189e = r5
            goto Lb1
        Lab:
            r8.f4183f = r5
            r5.f4184g = r8
            r3.f4189e = r5
        Lb1:
            r4.put(r10, r5)
        Lb4:
            androidx.lifecycle.v r6 = (androidx.lifecycle.C0261v) r6
            if (r6 == 0) goto Lb9
            return
        Lb9:
            java.lang.ref.WeakReference r3 = r9.f3679d
            java.lang.Object r3 = r3.get()
            androidx.lifecycle.u r3 = (androidx.lifecycle.InterfaceC0260u) r3
            if (r3 != 0) goto Lc4
            return
        Lc4:
            int r4 = r9.f3680e
            if (r4 != 0) goto Lcc
            boolean r4 = r9.f3681f
            if (r4 == 0) goto Lcd
        Lcc:
            r7 = r1
        Lcd:
            androidx.lifecycle.o r4 = r9.c(r10)
            int r5 = r9.f3680e
            int r5 = r5 + r1
            r9.f3680e = r5
        Ld6:
            androidx.lifecycle.o r5 = r2.f3674a
            int r4 = r5.compareTo(r4)
            if (r4 >= 0) goto L120
            i.a r4 = r9.f3677b
            java.util.HashMap r4 = r4.f4177h
            boolean r4 = r4.containsKey(r10)
            if (r4 == 0) goto L120
            androidx.lifecycle.o r4 = r2.f3674a
            r0.add(r4)
            androidx.lifecycle.l r4 = androidx.lifecycle.EnumC0254n.Companion
            androidx.lifecycle.o r5 = r2.f3674a
            r4.getClass()
            androidx.lifecycle.n r4 = androidx.lifecycle.C0252l.b(r5)
            if (r4 == 0) goto L10a
            r2.a(r3, r4)
            int r4 = r0.size()
            int r4 = r4 - r1
            r0.remove(r4)
            androidx.lifecycle.o r4 = r9.c(r10)
            goto Ld6
        L10a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "no event up from "
            r0.<init>(r1)
            androidx.lifecycle.o r1 = r2.f3674a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        L120:
            if (r7 != 0) goto L125
            r9.g()
        L125:
            int r10 = r9.f3680e
            int r10 = r10 + (-1)
            r9.f3680e = r10
            return
    }

    @Override // androidx.lifecycle.AbstractC0256p
    public final void b(androidx.lifecycle.InterfaceC0259t r2) {
            r1 = this;
            java.lang.String r0 = "observer"
            D1.i.e(r2, r0)
            java.lang.String r0 = "removeObserver"
            r1.d(r0)
            i.a r0 = r1.f3677b
            r0.b(r2)
            return
    }

    public final androidx.lifecycle.EnumC0255o c(androidx.lifecycle.InterfaceC0259t r4) {
            r3 = this;
            i.a r0 = r3.f3677b
            java.util.HashMap r0 = r0.f4177h
            boolean r1 = r0.containsKey(r4)
            r2 = 0
            if (r1 == 0) goto L14
            java.lang.Object r4 = r0.get(r4)
            i.c r4 = (i.C0363c) r4
            i.c r4 = r4.f4184g
            goto L15
        L14:
            r4 = r2
        L15:
            if (r4 == 0) goto L20
            java.lang.Object r4 = r4.f4182e
            androidx.lifecycle.v r4 = (androidx.lifecycle.C0261v) r4
            if (r4 == 0) goto L20
            androidx.lifecycle.o r4 = r4.f3674a
            goto L21
        L20:
            r4 = r2
        L21:
            java.util.ArrayList r0 = r3.f3683h
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L36
            int r1 = r0.size()
            int r1 = r1 + (-1)
            java.lang.Object r0 = r0.get(r1)
            r2 = r0
            androidx.lifecycle.o r2 = (androidx.lifecycle.EnumC0255o) r2
        L36:
            androidx.lifecycle.o r0 = r3.f3678c
            java.lang.String r1 = "state1"
            D1.i.e(r0, r1)
            if (r4 == 0) goto L46
            int r1 = r4.compareTo(r0)
            if (r1 >= 0) goto L46
            goto L47
        L46:
            r4 = r0
        L47:
            if (r2 == 0) goto L50
            int r0 = r2.compareTo(r4)
            if (r0 >= 0) goto L50
            goto L51
        L50:
            r2 = r4
        L51:
            return r2
    }

    public final void d(java.lang.String r4) {
            r3 = this;
            boolean r0 = r3.f3676a
            if (r0 == 0) goto L55
            h.a r0 = h.C0355a.f4170d
            if (r0 == 0) goto Lb
            h.a r0 = h.C0355a.f4170d
            goto L20
        Lb:
            java.lang.Class<h.a> r0 = h.C0355a.class
            monitor-enter(r0)
            h.a r1 = h.C0355a.f4170d     // Catch: java.lang.Throwable -> L1b
            if (r1 != 0) goto L1d
            h.a r1 = new h.a     // Catch: java.lang.Throwable -> L1b
            r2 = 0
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L1b
            h.C0355a.f4170d = r1     // Catch: java.lang.Throwable -> L1b
            goto L1d
        L1b:
            r4 = move-exception
            goto L53
        L1d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            h.a r0 = h.C0355a.f4170d
        L20:
            java.lang.Object r0 = r0.f4171c
            h.a r0 = (h.C0355a) r0
            r0.getClass()
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            java.lang.Thread r0 = r0.getThread()
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            if (r0 != r1) goto L36
            goto L55
        L36:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Method "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = " must be called on the main thread"
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L53:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            throw r4
        L55:
            return
    }

    public final void e(androidx.lifecycle.EnumC0254n r2) {
            r1 = this;
            java.lang.String r0 = "event"
            D1.i.e(r2, r0)
            java.lang.String r0 = "handleLifecycleEvent"
            r1.d(r0)
            androidx.lifecycle.o r2 = r2.a()
            r1.f(r2)
            return
    }

    public final void f(androidx.lifecycle.EnumC0255o r4) {
            r3 = this;
            androidx.lifecycle.o r0 = r3.f3678c
            if (r0 != r4) goto L5
            return
        L5:
            androidx.lifecycle.o r1 = androidx.lifecycle.EnumC0255o.f3668e
            androidx.lifecycle.o r2 = androidx.lifecycle.EnumC0255o.f3667d
            if (r0 != r1) goto L3e
            if (r4 == r2) goto Le
            goto L3e
        Le:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "State must be at least CREATED to move to "
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = ", but was "
            r0.append(r4)
            androidx.lifecycle.o r4 = r3.f3678c
            r0.append(r4)
            java.lang.String r4 = " in component "
            r0.append(r4)
            java.lang.ref.WeakReference r4 = r3.f3679d
            java.lang.Object r4 = r4.get()
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r4 = r4.toString()
            r0.<init>(r4)
            throw r0
        L3e:
            r3.f3678c = r4
            boolean r4 = r3.f3681f
            r0 = 1
            if (r4 != 0) goto L5e
            int r4 = r3.f3680e
            if (r4 == 0) goto L4a
            goto L5e
        L4a:
            r3.f3681f = r0
            r3.g()
            r4 = 0
            r3.f3681f = r4
            androidx.lifecycle.o r4 = r3.f3678c
            if (r4 != r2) goto L5d
            i.a r4 = new i.a
            r4.<init>()
            r3.f3677b = r4
        L5d:
            return
        L5e:
            r3.f3682g = r0
            return
    }

    public final void g() {
            r7 = this;
            java.lang.ref.WeakReference r0 = r7.f3679d
            java.lang.Object r0 = r0.get()
            androidx.lifecycle.u r0 = (androidx.lifecycle.InterfaceC0260u) r0
            if (r0 == 0) goto L176
        La:
            i.a r1 = r7.f3677b
            int r2 = r1.f4191g
            r3 = 0
            if (r2 != 0) goto L12
            goto L30
        L12:
            i.c r1 = r1.f4188d
            D1.i.b(r1)
            java.lang.Object r1 = r1.f4182e
            androidx.lifecycle.v r1 = (androidx.lifecycle.C0261v) r1
            androidx.lifecycle.o r1 = r1.f3674a
            i.a r2 = r7.f3677b
            i.c r2 = r2.f4189e
            D1.i.b(r2)
            java.lang.Object r2 = r2.f4182e
            androidx.lifecycle.v r2 = (androidx.lifecycle.C0261v) r2
            androidx.lifecycle.o r2 = r2.f3674a
            if (r1 != r2) goto L42
            androidx.lifecycle.o r1 = r7.f3678c
            if (r1 != r2) goto L42
        L30:
            r7.f3682g = r3
            androidx.lifecycle.o r0 = r7.f3678c
            P1.G r1 = r7.f3684i
            r1.getClass()
            if (r0 != 0) goto L3d
            R1.u r0 = Q1.c.f2721b
        L3d:
            r2 = 0
            r1.g(r2, r0)
            return
        L42:
            r7.f3682g = r3
            androidx.lifecycle.o r1 = r7.f3678c
            i.a r2 = r7.f3677b
            i.c r2 = r2.f4188d
            D1.i.b(r2)
            java.lang.Object r2 = r2.f4182e
            androidx.lifecycle.v r2 = (androidx.lifecycle.C0261v) r2
            androidx.lifecycle.o r2 = r2.f3674a
            int r1 = r1.compareTo(r2)
            if (r1 >= 0) goto Le0
            i.a r1 = r7.f3677b
            i.b r2 = new i.b
            i.c r3 = r1.f4189e
            i.c r4 = r1.f4188d
            r5 = 1
            r2.<init>(r3, r4, r5)
            java.util.WeakHashMap r1 = r1.f4190f
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r1.put(r2, r3)
        L6c:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto Le0
            boolean r1 = r7.f3682g
            if (r1 != 0) goto Le0
            java.lang.Object r1 = r2.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.String r3 = "next()"
            D1.i.d(r1, r3)
            java.lang.Object r3 = r1.getKey()
            androidx.lifecycle.t r3 = (androidx.lifecycle.InterfaceC0259t) r3
            java.lang.Object r1 = r1.getValue()
            androidx.lifecycle.v r1 = (androidx.lifecycle.C0261v) r1
        L8d:
            androidx.lifecycle.o r4 = r1.f3674a
            androidx.lifecycle.o r5 = r7.f3678c
            int r4 = r4.compareTo(r5)
            if (r4 <= 0) goto L6c
            boolean r4 = r7.f3682g
            if (r4 != 0) goto L6c
            i.a r4 = r7.f3677b
            java.util.HashMap r4 = r4.f4177h
            boolean r4 = r4.containsKey(r3)
            if (r4 == 0) goto L6c
            androidx.lifecycle.l r4 = androidx.lifecycle.EnumC0254n.Companion
            androidx.lifecycle.o r5 = r1.f3674a
            r4.getClass()
            androidx.lifecycle.n r4 = androidx.lifecycle.C0252l.a(r5)
            if (r4 == 0) goto Lca
            androidx.lifecycle.o r5 = r4.a()
            java.util.ArrayList r6 = r7.f3683h
            r6.add(r5)
            r1.a(r0, r4)
            java.util.ArrayList r4 = r7.f3683h
            int r5 = r4.size()
            int r5 = r5 + (-1)
            r4.remove(r5)
            goto L8d
        Lca:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "no event down from "
            r2.<init>(r3)
            androidx.lifecycle.o r1 = r1.f3674a
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        Le0:
            i.a r1 = r7.f3677b
            i.c r1 = r1.f4189e
            boolean r2 = r7.f3682g
            if (r2 != 0) goto La
            if (r1 == 0) goto La
            androidx.lifecycle.o r2 = r7.f3678c
            java.lang.Object r1 = r1.f4182e
            androidx.lifecycle.v r1 = (androidx.lifecycle.C0261v) r1
            androidx.lifecycle.o r1 = r1.f3674a
            int r1 = r2.compareTo(r1)
            if (r1 <= 0) goto La
            i.a r1 = r7.f3677b
            r1.getClass()
            i.d r2 = new i.d
            r2.<init>(r1)
            java.util.WeakHashMap r1 = r1.f4190f
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r1.put(r2, r3)
        L109:
            boolean r1 = r2.hasNext()
            if (r1 == 0) goto La
            boolean r1 = r7.f3682g
            if (r1 != 0) goto La
            java.lang.Object r1 = r2.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r3 = r1.getKey()
            androidx.lifecycle.t r3 = (androidx.lifecycle.InterfaceC0259t) r3
            java.lang.Object r1 = r1.getValue()
            androidx.lifecycle.v r1 = (androidx.lifecycle.C0261v) r1
        L125:
            androidx.lifecycle.o r4 = r1.f3674a
            androidx.lifecycle.o r5 = r7.f3678c
            int r4 = r4.compareTo(r5)
            if (r4 >= 0) goto L109
            boolean r4 = r7.f3682g
            if (r4 != 0) goto L109
            i.a r4 = r7.f3677b
            java.util.HashMap r4 = r4.f4177h
            boolean r4 = r4.containsKey(r3)
            if (r4 == 0) goto L109
            androidx.lifecycle.o r4 = r1.f3674a
            java.util.ArrayList r5 = r7.f3683h
            r5.add(r4)
            androidx.lifecycle.l r4 = androidx.lifecycle.EnumC0254n.Companion
            androidx.lifecycle.o r5 = r1.f3674a
            r4.getClass()
            androidx.lifecycle.n r4 = androidx.lifecycle.C0252l.b(r5)
            if (r4 == 0) goto L160
            r1.a(r0, r4)
            java.util.ArrayList r4 = r7.f3683h
            int r5 = r4.size()
            int r5 = r5 + (-1)
            r4.remove(r5)
            goto L125
        L160:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "no event up from "
            r2.<init>(r3)
            androidx.lifecycle.o r1 = r1.f3674a
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        L176:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state."
            r0.<init>(r1)
            throw r0
    }
}
