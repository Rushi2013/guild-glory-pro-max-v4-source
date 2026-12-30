package F0;
/* renamed from: F0.e  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0080e {

    /* renamed from: a  reason: collision with root package name */
    public final r0.C0851w f1233a;

    /* renamed from: b  reason: collision with root package name */
    public final F0.n f1234b;

    /* renamed from: c  reason: collision with root package name */
    public final java.lang.Object f1235c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1236d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1237e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1238f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1239g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f1240h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f1241i;

    /* renamed from: j  reason: collision with root package name */
    public F0.y f1242j;

    /* renamed from: k  reason: collision with root package name */
    public z0.C1000D f1243k;

    /* renamed from: l  reason: collision with root package name */
    public D.N f1244l;

    /* renamed from: m  reason: collision with root package name */
    public D1.j f1245m;

    /* renamed from: n  reason: collision with root package name */
    public Y.e f1246n;

    /* renamed from: o  reason: collision with root package name */
    public Y.e f1247o;

    /* renamed from: p  reason: collision with root package name */
    public final android.view.inputmethod.CursorAnchorInfo.Builder f1248p;

    /* renamed from: q  reason: collision with root package name */
    public final float[] f1249q;

    /* renamed from: r  reason: collision with root package name */
    public final android.graphics.Matrix f1250r;

    public C0080e(r0.C0851w r1, F0.n r2) {
            r0 = this;
            r0.<init>()
            r0.f1233a = r1
            r0.f1234b = r2
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.f1235c = r1
            F0.d r1 = F0.C0079d.f1227g
            r0.f1245m = r1
            android.view.inputmethod.CursorAnchorInfo$Builder r1 = new android.view.inputmethod.CursorAnchorInfo$Builder
            r1.<init>()
            r0.f1248p = r1
            float[] r1 = Z.D.a()
            r0.f1249q = r1
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            r0.f1250r = r1
            return
    }

    public final void a() {
            r25 = this;
            r0 = r25
            F0.n r1 = r0.f1234b
            java.lang.Object r2 = r1.f1268a
            java.lang.Object r3 = r2.getValue()
            android.view.inputmethod.InputMethodManager r3 = (android.view.inputmethod.InputMethodManager) r3
            java.lang.Object r1 = r1.f1269b
            android.view.View r1 = (android.view.View) r1
            boolean r3 = r3.isActive(r1)
            if (r3 != 0) goto L17
            return
        L17:
            D1.j r3 = r0.f1245m
            Z.D r4 = new Z.D
            float[] r5 = r0.f1249q
            r4.<init>(r5)
            r3.invoke(r4)
            r0.w r3 = r0.f1233a
            r3.C()
            float[] r4 = r3.f6939O
            Z.D.g(r5, r4)
            long r6 = r3.f6943S
            float r4 = Y.c.d(r6)
            long r6 = r3.f6943S
            float r6 = Y.c.e(r6)
            float[] r3 = r3.f6938N
            Z.D.d(r3)
            Z.D.i(r3, r4, r6)
            r0.Q.n(r5, r3)
            android.graphics.Matrix r3 = r0.f1250r
            Z.J.v(r3, r5)
            F0.y r4 = r0.f1242j
            D1.i.b(r4)
            D.N r5 = r0.f1244l
            D1.i.b(r5)
            z0.D r6 = r0.f1243k
            D1.i.b(r6)
            Y.e r7 = r0.f1246n
            D1.i.b(r7)
            Y.e r8 = r0.f1247o
            D1.i.b(r8)
            boolean r9 = r0.f1238f
            boolean r10 = r0.f1239g
            boolean r11 = r0.f1240h
            boolean r12 = r0.f1241i
            android.view.inputmethod.CursorAnchorInfo$Builder r15 = r0.f1248p
            r15.reset()
            r15.setMatrix(r3)
            long r13 = r4.f1290b
            int r3 = z0.C1002F.e(r13)
            int r13 = z0.C1002F.d(r13)
            r15.setSelectionRange(r3, r13)
            K0.f r14 = K0.f.f1827e
            r20 = 1
            if (r9 == 0) goto Lea
            if (r3 >= 0) goto L89
            goto Lea
        L89:
            r5.a(r3)
            Y.e r9 = r6.c(r3)
            r16 = 32
            r17 = r14
            long r13 = r6.f8097c
            long r13 = r13 >> r16
            int r13 = (int) r13
            float r13 = (float) r13
            float r14 = r9.f3097a
            r0 = 0
            float r14 = a.AbstractC0220a.t(r14, r0, r13)
            float r0 = r9.f3098b
            boolean r0 = i0.c.k(r7, r14, r0)
            float r13 = r9.f3100d
            boolean r13 = i0.c.k(r7, r14, r13)
            K0.f r3 = r6.a(r3)
            r21 = r1
            r1 = r17
            if (r3 != r1) goto Lba
            r3 = r20
            goto Lbb
        Lba:
            r3 = 0
        Lbb:
            if (r0 != 0) goto Lc3
            if (r13 == 0) goto Lc0
            goto Lc3
        Lc0:
            r16 = 0
            goto Lc5
        Lc3:
            r16 = r20
        Lc5:
            if (r0 == 0) goto Lc9
            if (r13 != 0) goto Lcb
        Lc9:
            r16 = r16 | 2
        Lcb:
            if (r3 == 0) goto Ld0
            r0 = r16 | 4
            goto Ld2
        Ld0:
            r0 = r16
        Ld2:
            float r3 = r9.f3098b
            float r9 = r9.f3100d
            r17 = r1
            r1 = 0
            r13 = r15
            r1 = r17
            r22 = r2
            r2 = r15
            r15 = r3
            r16 = r9
            r17 = r9
            r18 = r0
            r13.setInsertionMarkerLocation(r14, r15, r16, r17, r18)
            goto Lf0
        Lea:
            r21 = r1
            r22 = r2
            r1 = r14
            r2 = r15
        Lf0:
            if (r10 == 0) goto L194
            r0 = -1
            z0.F r3 = r4.f1291c
            if (r3 == 0) goto Lfe
            long r9 = r3.f8107a
            int r9 = z0.C1002F.e(r9)
            goto Lff
        Lfe:
            r9 = r0
        Lff:
            if (r3 == 0) goto L107
            long r13 = r3.f8107a
            int r0 = z0.C1002F.d(r13)
        L107:
            if (r9 < 0) goto L194
            if (r9 >= r0) goto L194
            z0.f r3 = r4.f1289a
            java.lang.String r3 = r3.f8132a
            java.lang.CharSequence r3 = r3.subSequence(r9, r0)
            r2.setComposingText(r9, r3)
            r5.a(r9)
            r5.a(r0)
            int r3 = r0 - r9
            int r3 = r3 * 4
            float[] r3 = new float[r3]
            long r13 = Y.f.e(r9, r0)
            z0.m r4 = r6.f8096b
            r4.a(r13, r3)
            r4 = r9
        L12c:
            if (r4 >= r0) goto L194
            r5.a(r4)
            int r10 = r4 - r9
            int r10 = r10 * 4
            r15 = r3[r10]
            int r13 = r10 + 1
            r14 = r3[r13]
            int r13 = r10 + 2
            r13 = r3[r13]
            int r10 = r10 + 3
            r10 = r3[r10]
            r23 = r0
            float r0 = r7.f3099c
            int r0 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r0 <= 0) goto L162
            float r0 = r7.f3097a
            int r0 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r0 > 0) goto L152
            goto L162
        L152:
            float r0 = r7.f3100d
            int r0 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r0 <= 0) goto L162
            float r0 = r7.f3098b
            int r0 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r0 > 0) goto L15f
            goto L162
        L15f:
            r0 = r20
            goto L163
        L162:
            r0 = 0
        L163:
            boolean r16 = i0.c.k(r7, r15, r14)
            if (r16 == 0) goto L173
            boolean r16 = i0.c.k(r7, r13, r10)
            if (r16 != 0) goto L170
            goto L173
        L170:
            r24 = r3
            goto L176
        L173:
            r0 = r0 | 2
            goto L170
        L176:
            K0.f r3 = r6.a(r4)
            if (r3 != r1) goto L17e
            r0 = r0 | 4
        L17e:
            r19 = r0
            r0 = r13
            r13 = r2
            r3 = r14
            r14 = r4
            r16 = r3
            r17 = r0
            r18 = r10
            r13.addCharacterBounds(r14, r15, r16, r17, r18, r19)
            int r4 = r4 + 1
            r0 = r23
            r3 = r24
            goto L12c
        L194:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L19f
            if (r11 == 0) goto L19f
            F0.AbstractC0077b.a(r2, r8)
        L19f:
            r1 = 34
            if (r0 < r1) goto L1a8
            if (r12 == 0) goto L1a8
            F0.AbstractC0078c.a(r2, r6, r7)
        L1a8:
            android.view.inputmethod.CursorAnchorInfo r0 = r2.build()
            java.lang.Object r1 = r22.getValue()
            android.view.inputmethod.InputMethodManager r1 = (android.view.inputmethod.InputMethodManager) r1
            r2 = r21
            r1.updateCursorAnchorInfo(r2, r0)
            r1 = 0
            r0 = r25
            r0.f1237e = r1
            return
    }
}
