package D;
/* renamed from: D.v  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0071v implements P1.InterfaceC0171f {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f874d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f875e;

    public /* synthetic */ C0071v(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f874d = r1
            r0.f875e = r2
            r0.<init>()
            return
    }

    @Override // P1.InterfaceC0171f
    public final java.lang.Object a(java.lang.Object r2, v1.d r3) {
            r1 = this;
            int r3 = r1.f874d
            switch(r3) {
                case 0: goto L33;
                case 1: goto L21;
                default: goto L5;
            }
        L5:
            r1.m r2 = (r1.C0871m) r2
            java.lang.Object r2 = r1.f875e
            y.s r2 = (y.s) r2
            int r3 = android.os.Build.VERSION.SDK_INT
            r0 = 34
            if (r3 < r0) goto L1e
            y.h r3 = y.C0983h.f7937a
            android.view.inputmethod.InputMethodManager r0 = r2.t()
            java.lang.Object r2 = r2.f7949e
            android.view.View r2 = (android.view.View) r2
            r3.a(r0, r2)
        L1e:
            r1.m r2 = r1.C0871m.f7018a
            return r2
        L21:
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            java.lang.Object r3 = r1.f875e
            r0.C0 r3 = (r0.C0) r3
            G.f0 r3 = r3.f6561d
            r3.h(r2)
            r1.m r2 = r1.C0871m.f7018a
            return r2
        L33:
            q.h r2 = (q.InterfaceC0734h) r2
            boolean r3 = r2 instanceof q.C0732f
            java.lang.Object r0 = r1.f875e
            Q.s r0 = (Q.s) r0
            if (r3 == 0) goto L41
            r0.add(r2)
            goto L80
        L41:
            boolean r3 = r2 instanceof q.C0733g
            if (r3 == 0) goto L4d
            q.g r2 = (q.C0733g) r2
            q.f r2 = r2.f6081a
            r0.remove(r2)
            goto L80
        L4d:
            boolean r3 = r2 instanceof q.C0730d
            if (r3 == 0) goto L55
            r0.add(r2)
            goto L80
        L55:
            boolean r3 = r2 instanceof q.C0731e
            if (r3 == 0) goto L61
            q.e r2 = (q.C0731e) r2
            q.d r2 = r2.f6080a
            r0.remove(r2)
            goto L80
        L61:
            boolean r3 = r2 instanceof q.C0737k
            if (r3 == 0) goto L69
            r0.add(r2)
            goto L80
        L69:
            boolean r3 = r2 instanceof q.C0738l
            if (r3 == 0) goto L75
            q.l r2 = (q.C0738l) r2
            q.k r2 = r2.f6085a
            r0.remove(r2)
            goto L80
        L75:
            boolean r3 = r2 instanceof q.C0736j
            if (r3 == 0) goto L80
            q.j r2 = (q.C0736j) r2
            q.k r2 = r2.f6083a
            r0.remove(r2)
        L80:
            r1.m r2 = r1.C0871m.f7018a
            return r2
    }
}
