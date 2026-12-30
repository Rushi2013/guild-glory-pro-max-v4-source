package w;
/* renamed from: w.i  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0947i extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f7571e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f7572f;

    public /* synthetic */ C0947i(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f7571e = r1
            r0.f7572f = r2
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r3 = this;
            int r0 = r3.f7571e
            switch(r0) {
                case 0: goto L66;
                case 1: goto L5d;
                case 2: goto L52;
                case 3: goto L38;
                case 4: goto L2b;
                case 5: goto L18;
                default: goto L5;
            }
        L5:
            r0 = 0
            java.lang.Object r1 = r3.f7572f
            z.k r1 = (z.C0996k) r1
            r1.B = r0
            q0.AbstractC0754f.o(r1)
            q0.AbstractC0754f.n(r1)
            q0.AbstractC0754f.m(r1)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L18:
            r0 = 0
            java.lang.Object r1 = r3.f7572f
            z.h r1 = (z.C0993h) r1
            r1.f8051F = r0
            q0.AbstractC0754f.o(r1)
            q0.AbstractC0754f.n(r1)
            q0.AbstractC0754f.m(r1)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L2b:
            android.view.inputmethod.BaseInputConnection r0 = new android.view.inputmethod.BaseInputConnection
            java.lang.Object r1 = r3.f7572f
            y.y r1 = (y.y) r1
            android.view.View r1 = r1.f7977a
            r2 = 0
            r0.<init>(r1, r2)
            return r0
        L38:
            java.lang.Object r0 = r3.f7572f
            y.s r0 = (y.s) r0
            java.lang.Object r0 = r0.f7949e
            android.view.View r0 = (android.view.View) r0
            android.content.Context r0 = r0.getContext()
            java.lang.String r1 = "input_method"
            java.lang.Object r0 = r0.getSystemService(r1)
            java.lang.String r1 = "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"
            D1.i.c(r0, r1)
            android.view.inputmethod.InputMethodManager r0 = (android.view.inputmethod.InputMethodManager) r0
            return r0
        L52:
            w.n0 r0 = new w.n0
            r1 = 0
            java.lang.Object r2 = r3.f7572f
            p.N r2 = (p.EnumC0631N) r2
            r0.<init>(r2, r1)
            return r0
        L5d:
            java.lang.Object r0 = r3.f7572f
            w.Q r0 = (w.Q) r0
            w.p0 r0 = r0.d()
            return r0
        L66:
            o.l r0 = o.C0520l.f5208a
            java.lang.Object r1 = r3.f7572f
            o.o r1 = (o.C0523o) r1
            G.j0 r1 = r1.f5210a
            r1.setValue(r0)
            r1.m r0 = r1.C0871m.f7018a
            return r0
    }
}
