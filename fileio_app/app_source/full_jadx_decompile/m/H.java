package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class H implements G.H {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4669a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4670b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4671c;

    public /* synthetic */ H(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f4669a = r2
            r0.f4670b = r1
            r0.f4671c = r3
            r0.<init>()
            return
    }

    @Override // G.H
    public final void a() {
            r5 = this;
            r0 = 0
            java.lang.Object r1 = r5.f4671c
            java.lang.Object r2 = r5.f4670b
            int r3 = r5.f4669a
            switch(r3) {
                case 0: goto L94;
                case 1: goto L8a;
                case 2: goto L74;
                case 3: goto L6a;
                case 4: goto L5e;
                case 5: goto L44;
                case 6: goto L38;
                case 7: goto L2c;
                case 8: goto L24;
                default: goto La;
            }
        La:
            G.c0 r2 = (G.InterfaceC0088c0) r2
            java.lang.Object r3 = r2.getValue()
            q.k r3 = (q.C0737k) r3
            if (r3 == 0) goto L23
            q.j r4 = new q.j
            r4.<init>(r3)
            q.i r1 = (q.C0735i) r1
            if (r1 == 0) goto L20
            r1.b(r4)
        L20:
            r2.setValue(r0)
        L23:
            return
        L24:
            t.I r2 = (t.I) r2
            java.util.LinkedHashSet r0 = r2.f7210c
            r0.add(r1)
            return
        L2c:
            android.content.Context r2 = (android.content.Context) r2
            android.content.Context r0 = r2.getApplicationContext()
            r0.U r1 = (r0.U) r1
            r0.unregisterComponentCallbacks(r1)
            return
        L38:
            android.content.Context r2 = (android.content.Context) r2
            android.content.Context r0 = r2.getApplicationContext()
            r0.T r1 = (r0.T) r1
            r0.unregisterComponentCallbacks(r1)
            return
        L44:
            r.U r2 = (r.U) r2
            int r3 = r2.f6485s
            int r3 = r3 + (-1)
            r2.f6485s = r3
            if (r3 != 0) goto L5d
            int r3 = Y0.AbstractC0197u.f3180a
            android.view.View r1 = (android.view.View) r1
            Y0.AbstractC0193p.b(r1, r0)
            Y0.AbstractC0197u.a(r1, r0)
            r.B r0 = r2.f6486t
            r1.removeOnAttachStateChangeListener(r0)
        L5d:
            return
        L5e:
            androidx.lifecycle.u r2 = (androidx.lifecycle.InterfaceC0260u) r2
            androidx.lifecycle.p r0 = r2.getLifecycle()
            Y0.f r1 = (Y0.C0183f) r1
            r0.b(r1)
            return
        L6a:
            m.h0 r2 = (m.h0) r2
            Q.s r0 = r2.f4834i
            m.d0 r1 = (m.d0) r1
            r0.remove(r1)
            return
        L74:
            m.h0 r2 = (m.h0) r2
            m.a0 r1 = (m.a0) r1
            G.j0 r0 = r1.f4765b
            java.lang.Object r0 = r0.getValue()
            m.Z r0 = (m.Z) r0
            if (r0 == 0) goto L89
            m.d0 r0 = r0.f4755d
            Q.s r1 = r2.f4834i
            r1.remove(r0)
        L89:
            return
        L8a:
            m.h0 r2 = (m.h0) r2
            Q.s r0 = r2.f4835j
            m.h0 r1 = (m.h0) r1
            r0.remove(r1)
            return
        L94:
            m.G r2 = (m.G) r2
            I.d r0 = r2.f4665a
            m.D r1 = (m.D) r1
            r0.m(r1)
            return
    }
}
