package y;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    public final y.C0978c f7958a;

    /* renamed from: b  reason: collision with root package name */
    public final y.s f7959b;

    /* renamed from: c  reason: collision with root package name */
    public final java.lang.Object f7960c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f7961d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f7962e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f7963f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f7964g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f7965h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f7966i;

    /* renamed from: j  reason: collision with root package name */
    public F0.y f7967j;

    /* renamed from: k  reason: collision with root package name */
    public z0.C1000D f7968k;

    /* renamed from: l  reason: collision with root package name */
    public D.N f7969l;

    /* renamed from: m  reason: collision with root package name */
    public Y.e f7970m;

    /* renamed from: n  reason: collision with root package name */
    public Y.e f7971n;

    /* renamed from: o  reason: collision with root package name */
    public final android.view.inputmethod.CursorAnchorInfo.Builder f7972o;

    /* renamed from: p  reason: collision with root package name */
    public final float[] f7973p;

    /* renamed from: q  reason: collision with root package name */
    public final android.graphics.Matrix f7974q;

    public v(y.C0978c r1, y.s r2) {
            r0 = this;
            r0.<init>()
            r0.f7958a = r1
            r0.f7959b = r2
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.f7960c = r1
            android.view.inputmethod.CursorAnchorInfo$Builder r1 = new android.view.inputmethod.CursorAnchorInfo$Builder
            r1.<init>()
            r0.f7972o = r1
            float[] r1 = Z.D.a()
            r0.f7973p = r1
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            r0.f7974q = r1
            return
    }

    public final void a() {
            r26 = this;
            r0 = r26
            y.s r1 = r0.f7959b
            android.view.inputmethod.InputMethodManager r2 = r1.t()
            java.lang.Object r3 = r1.f7949e
            android.view.View r3 = (android.view.View) r3
            boolean r2 = r2.isActive(r3)
            if (r2 == 0) goto L1d2
            F0.y r2 = r0.f7967j
            if (r2 == 0) goto L1d2
            D.N r2 = r0.f7969l
            if (r2 == 0) goto L1d2
            z0.D r2 = r0.f7968k
            if (r2 == 0) goto L1d2
            Y.e r2 = r0.f7970m
            if (r2 == 0) goto L1d2
            Y.e r2 = r0.f7971n
            if (r2 != 0) goto L28
            goto L1d2
        L28:
            float[] r2 = r0.f7973p
            Z.D.d(r2)
            y.c r4 = r0.f7958a
            y.u r4 = r4.f7920l
            G.j0 r4 = r4.f7957t
            java.lang.Object r4 = r4.getValue()
            o0.p r4 = (o0.InterfaceC0564p) r4
            if (r4 == 0) goto L49
            boolean r5 = r4.r()
            if (r5 == 0) goto L42
            goto L43
        L42:
            r4 = 0
        L43:
            if (r4 != 0) goto L46
            goto L49
        L46:
            r4.w(r2)
        L49:
            Y.e r4 = r0.f7971n
            D1.i.b(r4)
            float r4 = r4.f3097a
            float r4 = -r4
            Y.e r5 = r0.f7971n
            D1.i.b(r5)
            float r5 = r5.f3098b
            float r5 = -r5
            r6 = 0
            Z.D.h(r2, r4, r5, r6)
            android.graphics.Matrix r4 = r0.f7974q
            Z.J.v(r4, r2)
            F0.y r2 = r0.f7967j
            D1.i.b(r2)
            D.N r5 = r0.f7969l
            D1.i.b(r5)
            z0.D r7 = r0.f7968k
            D1.i.b(r7)
            Y.e r8 = r0.f7970m
            D1.i.b(r8)
            Y.e r9 = r0.f7971n
            D1.i.b(r9)
            boolean r10 = r0.f7963f
            boolean r11 = r0.f7964g
            boolean r12 = r0.f7965h
            boolean r13 = r0.f7966i
            android.view.inputmethod.CursorAnchorInfo$Builder r15 = r0.f7972o
            r15.reset()
            r15.setMatrix(r4)
            r21 = r7
            long r6 = r2.f1290b
            int r14 = z0.C1002F.e(r6)
            int r6 = z0.C1002F.d(r6)
            r15.setSelectionRange(r14, r6)
            K0.f r6 = K0.f.f1827e
            if (r10 == 0) goto Lfa
            if (r14 >= 0) goto La1
            goto Lfa
        La1:
            r5.a(r14)
            r10 = r21
            Y.e r7 = r10.c(r14)
            r17 = 32
            r22 = r5
            long r4 = r10.f8097c
            long r4 = r4 >> r17
            int r4 = (int) r4
            float r4 = (float) r4
            float r5 = r7.f3097a
            r0 = 0
            float r0 = a.AbstractC0220a.t(r5, r0, r4)
            float r4 = r7.f3098b
            boolean r4 = Y.f.n(r8, r0, r4)
            float r5 = r7.f3100d
            boolean r5 = Y.f.n(r8, r0, r5)
            K0.f r14 = r10.a(r14)
            if (r14 != r6) goto Lcf
            r14 = 1
            goto Ld0
        Lcf:
            r14 = 0
        Ld0:
            if (r4 != 0) goto Ld8
            if (r5 == 0) goto Ld5
            goto Ld8
        Ld5:
            r16 = 0
            goto Lda
        Ld8:
            r16 = 1
        Lda:
            if (r4 == 0) goto Lde
            if (r5 != 0) goto Le0
        Lde:
            r16 = r16 | 2
        Le0:
            if (r14 == 0) goto Le7
            r4 = r16 | 4
            r19 = r4
            goto Le9
        Le7:
            r19 = r16
        Le9:
            float r4 = r7.f3098b
            float r5 = r7.f3100d
            r14 = r15
            r7 = r15
            r15 = r0
            r16 = r4
            r17 = r5
            r18 = r5
            r14.setInsertionMarkerLocation(r15, r16, r17, r18, r19)
            goto Lff
        Lfa:
            r22 = r5
            r7 = r15
            r10 = r21
        Lff:
            if (r11 == 0) goto L1ae
            r0 = -1
            z0.F r4 = r2.f1291c
            if (r4 == 0) goto L10d
            long r14 = r4.f8107a
            int r5 = z0.C1002F.e(r14)
            goto L10e
        L10d:
            r5 = r0
        L10e:
            if (r4 == 0) goto L116
            long r14 = r4.f8107a
            int r0 = z0.C1002F.d(r14)
        L116:
            if (r5 < 0) goto L1ae
            if (r5 >= r0) goto L1ae
            z0.f r2 = r2.f1289a
            java.lang.String r2 = r2.f8132a
            java.lang.CharSequence r2 = r2.subSequence(r5, r0)
            r7.setComposingText(r5, r2)
            r2 = r22
            r2.a(r5)
            r2.a(r0)
            int r4 = r0 - r5
            int r4 = r4 * 4
            float[] r4 = new float[r4]
            long r14 = Y.f.e(r5, r0)
            z0.m r11 = r10.f8096b
            r11.a(r14, r4)
            r11 = r5
        L13d:
            if (r11 >= r0) goto L1ae
            r2.a(r11)
            int r14 = r11 - r5
            int r14 = r14 * 4
            r15 = r4[r14]
            int r16 = r14 + 1
            r22 = r0
            r0 = r4[r16]
            int r16 = r14 + 2
            r23 = r2
            r2 = r4[r16]
            int r14 = r14 + 3
            r14 = r4[r14]
            r24 = r4
            float r4 = r8.f3099c
            int r4 = (r4 > r15 ? 1 : (r4 == r15 ? 0 : -1))
            if (r4 <= 0) goto L176
            float r4 = r8.f3097a
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 > 0) goto L167
            goto L176
        L167:
            float r4 = r8.f3100d
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 <= 0) goto L176
            float r4 = r8.f3098b
            int r4 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r4 > 0) goto L174
            goto L176
        L174:
            r4 = 1
            goto L177
        L176:
            r4 = 0
        L177:
            boolean r16 = Y.f.n(r8, r15, r0)
            if (r16 == 0) goto L187
            boolean r16 = Y.f.n(r8, r2, r14)
            if (r16 != 0) goto L184
            goto L187
        L184:
            r25 = r5
            goto L18a
        L187:
            r4 = r4 | 2
            goto L184
        L18a:
            K0.f r5 = r10.a(r11)
            if (r5 != r6) goto L192
            r4 = r4 | 4
        L192:
            r20 = r4
            r4 = r14
            r14 = r7
            r5 = r15
            r15 = r11
            r16 = r5
            r17 = r0
            r18 = r2
            r19 = r4
            r14.addCharacterBounds(r15, r16, r17, r18, r19, r20)
            int r11 = r11 + 1
            r0 = r22
            r2 = r23
            r4 = r24
            r5 = r25
            goto L13d
        L1ae:
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r0 < r2) goto L1b9
            if (r12 == 0) goto L1b9
            y.AbstractC0984i.a(r7, r9)
        L1b9:
            r2 = 34
            if (r0 < r2) goto L1c2
            if (r13 == 0) goto L1c2
            y.j.a(r7, r10, r8)
        L1c2:
            android.view.inputmethod.CursorAnchorInfo r0 = r7.build()
            android.view.inputmethod.InputMethodManager r1 = r1.t()
            r1.updateCursorAnchorInfo(r3, r0)
            r1 = 0
            r0 = r26
            r0.f7962e = r1
        L1d2:
            return
    }
}
