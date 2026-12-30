package O0;
/* renamed from: O0.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0160a implements G.H {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2302a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2303b;

    public /* synthetic */ C0160a(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f2302a = r1
            r0.f2303b = r2
            r0.<init>()
            return
    }

    @Override // G.H
    public final void a() {
            r3 = this;
            int r0 = r3.f2302a
            switch(r0) {
                case 0: goto L8e;
                case 1: goto L74;
                case 2: goto L56;
                case 3: goto L3b;
                case 4: goto L31;
                case 5: goto L29;
                case 6: goto L21;
                case 7: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f2303b
            A.b0 r0 = (A.b0) r0
            r0.k()
            return
        Ld:
            java.lang.Object r0 = r3.f2303b
            t.w r0 = (t.w) r0
            G.g0 r1 = r0.f7284d
            int r1 = r1.g()
            r2 = 0
        L18:
            if (r2 >= r1) goto L20
            r0.b()
            int r2 = r2 + 1
            goto L18
        L20:
            return
        L21:
            java.lang.Object r0 = r3.f2303b
            t.A r0 = (t.C0893A) r0
            r1 = 0
            r0.f7187c = r1
            return
        L29:
            java.lang.Object r0 = r3.f2303b
            t.q r0 = (t.q) r0
            r1 = 0
            r0.f7264d = r1
            return
        L31:
            java.lang.Object r0 = r3.f2303b
            r0.p0 r0 = (r0.C0839p0) r0
            r0.q0 r0 = r0.f6865a
            r0.invoke()
            return
        L3b:
            java.lang.Object r0 = r3.f2303b
            c.e r0 = (c.C0283e) r0
            java.util.concurrent.CopyOnWriteArrayList r0 = r0.f3743b
            java.util.Iterator r0 = r0.iterator()
        L45:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L55
            java.lang.Object r1 = r0.next()
            b.c r1 = (b.InterfaceC0264c) r1
            r1.cancel()
            goto L45
        L55:
            return
        L56:
            java.lang.Object r0 = r3.f2303b
            c.a r0 = (c.C0279a) r0
            e.j r0 = r0.f3764a
            if (r0 == 0) goto L68
            e.k r1 = r0.f3987a
            java.lang.String r0 = r0.f3988b
            r1.d(r0)
            r1.m r0 = r1.C0871m.f7018a
            goto L69
        L68:
            r0 = 0
        L69:
            if (r0 == 0) goto L6c
            return
        L6c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Launcher has not been initialized"
            r0.<init>(r1)
            throw r0
        L74:
            java.lang.Object r0 = r3.f2303b
            O0.B r0 = (O0.B) r0
            r0.s1 r1 = r0.f6750f
            if (r1 == 0) goto L7f
            r1.e()
        L7f:
            r1 = 0
            r0.f6750f = r1
            r0.requestLayout()
            androidx.lifecycle.J.h(r0, r1)
            android.view.WindowManager r1 = r0.f2287q
            r1.removeViewImmediate(r0)
            return
        L8e:
            java.lang.Object r0 = r3.f2303b
            O0.y r0 = (O0.y) r0
            r0.dismiss()
            O0.v r0 = r0.f2376j
            r0.s1 r1 = r0.f6750f
            if (r1 == 0) goto L9e
            r1.e()
        L9e:
            r1 = 0
            r0.f6750f = r1
            r0.requestLayout()
            return
    }
}
