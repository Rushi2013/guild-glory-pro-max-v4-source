package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class H extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public static final r0.H f6596f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final r0.H f6597g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final r0.H f6598h = null;

    /* renamed from: i  reason: collision with root package name */
    public static final r0.H f6599i = null;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f6600e;

    static {
            r0.H r0 = new r0.H
            r1 = 2
            r2 = 0
            r0.<init>(r1, r2)
            r0.H.f6596f = r0
            r0.H r0 = new r0.H
            r1 = 2
            r2 = 1
            r0.<init>(r1, r2)
            r0.H.f6597g = r0
            r0.H r0 = new r0.H
            r1 = 2
            r2 = 2
            r0.<init>(r1, r2)
            r0.H.f6598h = r0
            r0.H r0 = new r0.H
            r1 = 2
            r2 = 3
            r0.<init>(r1, r2)
            r0.H.f6599i = r0
            return
    }

    public /* synthetic */ H(int r1, int r2) {
            r0 = this;
            r0.f6600e = r2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4) {
            r2 = this;
            int r0 = r2.f6600e
            switch(r0) {
                case 0: goto L37;
                case 1: goto L1d;
                case 2: goto L13;
                default: goto L5;
            }
        L5:
            android.view.View r3 = (android.view.View) r3
            android.graphics.Matrix r4 = (android.graphics.Matrix) r4
            android.graphics.Matrix r3 = r3.getMatrix()
            r4.set(r3)
            r1.m r3 = r1.C0871m.f7018a
            return r3
        L13:
            r0.o0 r3 = (r0.InterfaceC0837o0) r3
            android.graphics.Matrix r4 = (android.graphics.Matrix) r4
            r3.J(r4)
            r1.m r3 = r1.C0871m.f7018a
            return r3
        L1d:
            G.p r3 = (G.C0113p) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r4 = r4 & 3
            r0 = 2
            if (r4 != r0) goto L34
            boolean r4 = r3.B()
            if (r4 != 0) goto L31
            goto L34
        L31:
            r3.P()
        L34:
            r1.m r3 = r1.C0871m.f7018a
            return r3
        L37:
            x0.m r3 = (x0.m) r3
            x0.m r4 = (x0.m) r4
            x0.i r3 = r3.f7834d
            x0.s r0 = x0.p.f7872n
            java.util.LinkedHashMap r3 = r3.f7825d
            java.lang.Object r3 = r3.get(r0)
            r1 = 0
            if (r3 != 0) goto L4c
            java.lang.Float r3 = java.lang.Float.valueOf(r1)
        L4c:
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            x0.i r4 = r4.f7834d
            java.util.LinkedHashMap r4 = r4.f7825d
            java.lang.Object r4 = r4.get(r0)
            if (r4 != 0) goto L60
            java.lang.Float r4 = java.lang.Float.valueOf(r1)
        L60:
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            int r3 = java.lang.Float.compare(r3, r4)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            return r3
    }
}
