package F0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class B implements F0.t {

    /* renamed from: a  reason: collision with root package name */
    public final android.view.View f1202a;

    /* renamed from: b  reason: collision with root package name */
    public final F0.n f1203b;

    /* renamed from: c  reason: collision with root package name */
    public final java.util.concurrent.Executor f1204c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1205d;

    /* renamed from: e  reason: collision with root package name */
    public D1.j f1206e;

    /* renamed from: f  reason: collision with root package name */
    public D1.j f1207f;

    /* renamed from: g  reason: collision with root package name */
    public F0.y f1208g;

    /* renamed from: h  reason: collision with root package name */
    public F0.m f1209h;

    /* renamed from: i  reason: collision with root package name */
    public final java.util.ArrayList f1210i;

    /* renamed from: j  reason: collision with root package name */
    public final java.lang.Object f1211j;

    /* renamed from: k  reason: collision with root package name */
    public android.graphics.Rect f1212k;

    /* renamed from: l  reason: collision with root package name */
    public final F0.C0080e f1213l;

    /* renamed from: m  reason: collision with root package name */
    public final I.d f1214m;

    /* renamed from: n  reason: collision with root package name */
    public C.t f1215n;

    public B(android.view.View r6, r0.C0851w r7) {
            r5 = this;
            F0.n r0 = new F0.n
            r0.<init>()
            r0.f1269b = r6
            A.K r1 = new A.K
            r2 = 3
            r1.<init>(r2, r0)
            r1.d r1 = Y.h.y(r1)
            r0.f1268a = r1
            A.Z r1 = new A.Z
            r1.<init>(r6)
            r0.f1270c = r1
            android.view.Choreographer r1 = android.view.Choreographer.getInstance()
            F0.C r2 = new F0.C
            r2.<init>(r1)
            r5.<init>()
            r5.f1202a = r6
            r5.f1203b = r0
            r5.f1204c = r2
            F0.d r6 = F0.C0079d.f1228h
            r5.f1206e = r6
            F0.d r6 = F0.C0079d.f1229i
            r5.f1207f = r6
            F0.y r6 = new F0.y
            long r1 = z0.C1002F.f8105b
            r3 = 4
            java.lang.String r4 = ""
            r6.<init>(r4, r1, r3)
            r5.f1208g = r6
            F0.m r6 = F0.m.f1261g
            r5.f1209h = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r5.f1210i = r6
            A.K r6 = new A.K
            r1 = 4
            r6.<init>(r1, r5)
            r1.d r6 = Y.h.y(r6)
            r5.f1211j = r6
            F0.e r6 = new F0.e
            r6.<init>(r7, r0)
            r5.f1213l = r6
            I.d r6 = new I.d
            r7 = 16
            F0.A[] r7 = new F0.A[r7]
            r6.<init>(r7)
            r5.f1214m = r6
            return
    }

    @Override // F0.t
    public final void a(Y.e r5) {
            r4 = this;
            android.graphics.Rect r0 = new android.graphics.Rect
            float r1 = r5.f3097a
            int r1 = F1.a.a0(r1)
            float r2 = r5.f3098b
            int r2 = F1.a.a0(r2)
            float r3 = r5.f3099c
            int r3 = F1.a.a0(r3)
            float r5 = r5.f3100d
            int r5 = F1.a.a0(r5)
            r0.<init>(r1, r2, r3, r5)
            r4.f1212k = r0
            java.util.ArrayList r5 = r4.f1210i
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L35
            android.graphics.Rect r5 = r4.f1212k
            if (r5 == 0) goto L35
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>(r5)
            android.view.View r5 = r4.f1202a
            r5.requestRectangleOnScreen(r0)
        L35:
            return
    }

    @Override // F0.t
    public final void b(F0.y r3, D.N r4, z0.C1000D r5, r0.C0854x0 r6, Y.e r7, Y.e r8) {
            r2 = this;
            F0.e r0 = r2.f1213l
            java.lang.Object r1 = r0.f1235c
            monitor-enter(r1)
            r0.f1242j = r3     // Catch: java.lang.Throwable -> L1a
            r0.f1244l = r4     // Catch: java.lang.Throwable -> L1a
            r0.f1243k = r5     // Catch: java.lang.Throwable -> L1a
            r0.f1245m = r6     // Catch: java.lang.Throwable -> L1a
            r0.f1246n = r7     // Catch: java.lang.Throwable -> L1a
            r0.f1247o = r8     // Catch: java.lang.Throwable -> L1a
            boolean r3 = r0.f1237e     // Catch: java.lang.Throwable -> L1a
            if (r3 != 0) goto L1c
            boolean r3 = r0.f1236d     // Catch: java.lang.Throwable -> L1a
            if (r3 == 0) goto L1f
            goto L1c
        L1a:
            r3 = move-exception
            goto L21
        L1c:
            r0.a()     // Catch: java.lang.Throwable -> L1a
        L1f:
            monitor-exit(r1)
            return
        L21:
            monitor-exit(r1)
            throw r3
    }

    @Override // F0.t
    public final void c() {
            r1 = this;
            F0.A r0 = F0.A.f1199f
            r1.i(r0)
            return
    }

    @Override // F0.t
    public final void d(F0.y r2, F0.m r3, P.h r4, w.r r5) {
            r1 = this;
            r0 = 1
            r1.f1205d = r0
            r1.f1208g = r2
            r1.f1209h = r3
            r1.f1206e = r4
            r1.f1207f = r5
            F0.A r2 = F0.A.f1197d
            r1.i(r2)
            return
    }

    @Override // F0.t
    public final void e() {
            r1 = this;
            F0.A r0 = F0.A.f1200g
            r1.i(r0)
            return
    }

    @Override // F0.t
    public final void f() {
            r1 = this;
            r0 = 0
            r1.f1205d = r0
            F0.d r0 = F0.C0079d.f1230j
            r1.f1206e = r0
            F0.d r0 = F0.C0079d.f1231k
            r1.f1207f = r0
            r0 = 0
            r1.f1212k = r0
            F0.A r0 = F0.A.f1198e
            r1.i(r0)
            return
    }

    @Override // F0.t
    public final void g(F0.y r11, F0.y r12) {
            r10 = this;
            F0.y r0 = r10.f1208g
            long r0 = r0.f1290b
            long r2 = r12.f1290b
            boolean r0 = z0.C1002F.a(r0, r2)
            r1 = 0
            if (r0 == 0) goto L1c
            F0.y r0 = r10.f1208g
            z0.F r0 = r0.f1291c
            z0.F r2 = r12.f1291c
            boolean r0 = D1.i.a(r0, r2)
            if (r0 != 0) goto L1a
            goto L1c
        L1a:
            r0 = r1
            goto L1d
        L1c:
            r0 = 1
        L1d:
            r10.f1208g = r12
            java.util.ArrayList r2 = r10.f1210i
            int r2 = r2.size()
            r3 = r1
        L26:
            if (r3 >= r2) goto L3e
            java.util.ArrayList r4 = r10.f1210i
            java.lang.Object r4 = r4.get(r3)
            java.lang.ref.WeakReference r4 = (java.lang.ref.WeakReference) r4
            java.lang.Object r4 = r4.get()
            F0.u r4 = (F0.u) r4
            if (r4 != 0) goto L39
            goto L3b
        L39:
            r4.f1278d = r12
        L3b:
            int r3 = r3 + 1
            goto L26
        L3e:
            F0.e r2 = r10.f1213l
            java.lang.Object r3 = r2.f1235c
            monitor-enter(r3)
            r4 = 0
            r2.f1242j = r4     // Catch: java.lang.Throwable -> L144
            r2.f1244l = r4     // Catch: java.lang.Throwable -> L144
            r2.f1243k = r4     // Catch: java.lang.Throwable -> L144
            F0.d r5 = F0.C0079d.f1226f     // Catch: java.lang.Throwable -> L144
            r2.f1245m = r5     // Catch: java.lang.Throwable -> L144
            r2.f1246n = r4     // Catch: java.lang.Throwable -> L144
            r2.f1247o = r4     // Catch: java.lang.Throwable -> L144
            monitor-exit(r3)
            boolean r2 = D1.i.a(r11, r12)
            r3 = -1
            if (r2 == 0) goto L98
            if (r0 == 0) goto L97
            F0.n r11 = r10.f1203b
            long r0 = r12.f1290b
            int r6 = z0.C1002F.e(r0)
            long r0 = r12.f1290b
            int r7 = z0.C1002F.d(r0)
            F0.y r12 = r10.f1208g
            z0.F r12 = r12.f1291c
            if (r12 == 0) goto L78
            long r0 = r12.f8107a
            int r12 = z0.C1002F.e(r0)
            r8 = r12
            goto L79
        L78:
            r8 = r3
        L79:
            F0.y r12 = r10.f1208g
            z0.F r12 = r12.f1291c
            if (r12 == 0) goto L85
            long r0 = r12.f8107a
            int r3 = z0.C1002F.d(r0)
        L85:
            r9 = r3
            java.lang.Object r12 = r11.f1268a
            java.lang.Object r12 = r12.getValue()
            r4 = r12
            android.view.inputmethod.InputMethodManager r4 = (android.view.inputmethod.InputMethodManager) r4
            java.lang.Object r11 = r11.f1269b
            r5 = r11
            android.view.View r5 = (android.view.View) r5
            r4.updateSelection(r5, r6, r7, r8, r9)
        L97:
            return
        L98:
            if (r11 == 0) goto Lcf
            z0.f r0 = r11.f1289a
            java.lang.String r0 = r0.f8132a
            z0.f r2 = r12.f1289a
            java.lang.String r2 = r2.f8132a
            boolean r0 = D1.i.a(r0, r2)
            if (r0 == 0) goto Lbc
            long r4 = r11.f1290b
            long r6 = r12.f1290b
            boolean r0 = z0.C1002F.a(r4, r6)
            if (r0 == 0) goto Lcf
            z0.F r11 = r11.f1291c
            z0.F r12 = r12.f1291c
            boolean r11 = D1.i.a(r11, r12)
            if (r11 != 0) goto Lcf
        Lbc:
            F0.n r11 = r10.f1203b
            java.lang.Object r12 = r11.f1268a
            java.lang.Object r12 = r12.getValue()
            android.view.inputmethod.InputMethodManager r12 = (android.view.inputmethod.InputMethodManager) r12
            java.lang.Object r11 = r11.f1269b
            android.view.View r11 = (android.view.View) r11
            r12.restartInput(r11)
            goto L143
        Lcf:
            java.util.ArrayList r11 = r10.f1210i
            int r11 = r11.size()
        Ld5:
            if (r1 >= r11) goto L143
            java.util.ArrayList r12 = r10.f1210i
            java.lang.Object r12 = r12.get(r1)
            java.lang.ref.WeakReference r12 = (java.lang.ref.WeakReference) r12
            java.lang.Object r12 = r12.get()
            F0.u r12 = (F0.u) r12
            if (r12 == 0) goto L140
            F0.y r0 = r10.f1208g
            F0.n r2 = r10.f1203b
            boolean r4 = r12.f1282h
            if (r4 != 0) goto Lf0
            goto L140
        Lf0:
            r12.f1278d = r0
            boolean r4 = r12.f1280f
            if (r4 == 0) goto L10b
            int r12 = r12.f1279e
            android.view.inputmethod.ExtractedText r4 = a.AbstractC0220a.N(r0)
            java.lang.Object r5 = r2.f1268a
            java.lang.Object r5 = r5.getValue()
            android.view.inputmethod.InputMethodManager r5 = (android.view.inputmethod.InputMethodManager) r5
            java.lang.Object r6 = r2.f1269b
            android.view.View r6 = (android.view.View) r6
            r5.updateExtractedText(r6, r12, r4)
        L10b:
            z0.F r12 = r0.f1291c
            if (r12 == 0) goto L117
            long r4 = r12.f8107a
            int r12 = z0.C1002F.e(r4)
            r8 = r12
            goto L118
        L117:
            r8 = r3
        L118:
            z0.F r12 = r0.f1291c
            if (r12 == 0) goto L124
            long r4 = r12.f8107a
            int r12 = z0.C1002F.d(r4)
            r9 = r12
            goto L125
        L124:
            r9 = r3
        L125:
            long r4 = r0.f1290b
            int r6 = z0.C1002F.e(r4)
            int r7 = z0.C1002F.d(r4)
            java.lang.Object r12 = r2.f1268a
            java.lang.Object r12 = r12.getValue()
            r4 = r12
            android.view.inputmethod.InputMethodManager r4 = (android.view.inputmethod.InputMethodManager) r4
            java.lang.Object r12 = r2.f1269b
            r5 = r12
            android.view.View r5 = (android.view.View) r5
            r4.updateSelection(r5, r6, r7, r8, r9)
        L140:
            int r1 = r1 + 1
            goto Ld5
        L143:
            return
        L144:
            r11 = move-exception
            monitor-exit(r3)
            throw r11
    }

    @Override // F0.t
    public final void h() {
            r1 = this;
            F0.A r0 = F0.A.f1197d
            r1.i(r0)
            return
    }

    public final void i(F0.A r2) {
            r1 = this;
            I.d r0 = r1.f1214m
            r0.b(r2)
            C.t r2 = r1.f1215n
            if (r2 != 0) goto L16
            C.t r2 = new C.t
            r0 = 1
            r2.<init>(r0, r1)
            java.util.concurrent.Executor r0 = r1.f1204c
            r0.execute(r2)
            r1.f1215n = r2
        L16:
            return
    }
}
