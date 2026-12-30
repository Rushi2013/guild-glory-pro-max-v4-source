package Z;
/* renamed from: Z.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0202c implements Z.InterfaceC0215p {

    /* renamed from: a  reason: collision with root package name */
    public android.graphics.Canvas f3257a;

    /* renamed from: b  reason: collision with root package name */
    public android.graphics.Rect f3258b;

    /* renamed from: c  reason: collision with root package name */
    public android.graphics.Rect f3259c;

    public C0202c() {
            r1 = this;
            r1.<init>()
            android.graphics.Canvas r0 = Z.AbstractC0203d.f3260a
            r1.f3257a = r0
            return
    }

    @Override // Z.InterfaceC0215p
    public final void a(float r9, float r10, float r11, float r12, float r13, float r14, Z.C0206g r15) {
            r8 = this;
            android.graphics.Canvas r0 = r8.f3257a
            android.graphics.Paint r7 = r15.f3265a
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.drawRoundRect(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    @Override // Z.InterfaceC0215p
    public final void b() {
            r1 = this;
            android.graphics.Canvas r0 = r1.f3257a
            r0.restore()
            return
    }

    @Override // Z.InterfaceC0215p
    public final void c(A.Z r3, long r4, Z.C0206g r6) {
            r2 = this;
            android.graphics.Canvas r0 = r2.f3257a
            float r1 = Y.c.d(r4)
            float r4 = Y.c.e(r4)
            android.graphics.Paint r5 = r6.f3265a
            java.lang.Object r3 = r3.f81e
            android.graphics.Bitmap r3 = (android.graphics.Bitmap) r3
            r0.drawBitmap(r3, r1, r4, r5)
            return
    }

    @Override // Z.InterfaceC0215p
    public final void d(Z.I r3, Z.C0206g r4) {
            r2 = this;
            android.graphics.Canvas r0 = r2.f3257a
            boolean r1 = r3 instanceof Z.C0208i
            if (r1 == 0) goto L10
            Z.i r3 = (Z.C0208i) r3
            android.graphics.Path r3 = r3.f3271a
            android.graphics.Paint r4 = r4.f3265a
            r0.drawPath(r3, r4)
            return
        L10:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            java.lang.String r4 = "Unable to obtain android.graphics.Path"
            r3.<init>(r4)
            throw r3
    }

    @Override // Z.InterfaceC0215p
    public final void f(float r3, long r4, Z.C0206g r6) {
            r2 = this;
            android.graphics.Canvas r0 = r2.f3257a
            float r1 = Y.c.d(r4)
            float r4 = Y.c.e(r4)
            android.graphics.Paint r5 = r6.f3265a
            r0.drawCircle(r1, r4, r3, r5)
            return
    }

    @Override // Z.InterfaceC0215p
    public final void g(float r2, float r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f3257a
            r0.scale(r2, r3)
            return
    }

    @Override // Z.InterfaceC0215p
    public final void h() {
            r1 = this;
            android.graphics.Canvas r0 = r1.f3257a
            r0.save()
            return
    }

    @Override // Z.InterfaceC0215p
    public final void i(long r7, long r9, Z.C0206g r11) {
            r6 = this;
            android.graphics.Canvas r0 = r6.f3257a
            float r1 = Y.c.d(r7)
            float r2 = Y.c.e(r7)
            float r3 = Y.c.d(r9)
            float r4 = Y.c.e(r9)
            android.graphics.Paint r5 = r11.f3265a
            r0.drawLine(r1, r2, r3, r4, r5)
            return
    }

    @Override // Z.InterfaceC0215p
    public final void j() {
            r2 = this;
            android.graphics.Canvas r0 = r2.f3257a
            r1 = 0
            Z.J.l(r0, r1)
            return
    }

    @Override // Z.InterfaceC0215p
    public final void k(Z.I r3, int r4) {
            r2 = this;
            android.graphics.Canvas r0 = r2.f3257a
            boolean r1 = r3 instanceof Z.C0208i
            if (r1 == 0) goto L15
            Z.i r3 = (Z.C0208i) r3
            android.graphics.Path r3 = r3.f3271a
            if (r4 != 0) goto Lf
            android.graphics.Region$Op r4 = android.graphics.Region.Op.DIFFERENCE
            goto L11
        Lf:
            android.graphics.Region$Op r4 = android.graphics.Region.Op.INTERSECT
        L11:
            r0.clipPath(r3, r4)
            return
        L15:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            java.lang.String r4 = "Unable to obtain android.graphics.Path"
            r3.<init>(r4)
            throw r3
    }

    @Override // Z.InterfaceC0215p
    public final void m(float r7, float r8, float r9, float r10, Z.C0206g r11) {
            r6 = this;
            android.graphics.Canvas r0 = r6.f3257a
            android.graphics.Paint r5 = r11.f3265a
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.drawRect(r1, r2, r3, r4, r5)
            return
    }

    @Override // Z.InterfaceC0215p
    public final void n(float[] r7) {
            r6 = this;
            r0 = 0
            r1 = r0
        L2:
            r2 = 4
            if (r1 >= r2) goto L2b
            r3 = r0
        L6:
            if (r3 >= r2) goto L28
            if (r1 != r3) goto Ld
            r4 = 1065353216(0x3f800000, float:1.0)
            goto Le
        Ld:
            r4 = 0
        Le:
            int r5 = r1 * 4
            int r5 = r5 + r3
            r5 = r7[r5]
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 != 0) goto L1a
            int r3 = r3 + 1
            goto L6
        L1a:
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            Z.J.v(r0, r7)
            android.graphics.Canvas r7 = r6.f3257a
            r7.concat(r0)
            goto L2b
        L28:
            int r1 = r1 + 1
            goto L2
        L2b:
            return
    }

    @Override // Z.InterfaceC0215p
    public final void o() {
            r2 = this;
            android.graphics.Canvas r0 = r2.f3257a
            r1 = 1
            Z.J.l(r0, r1)
            return
    }

    @Override // Z.InterfaceC0215p
    public final void p(float r7, float r8, float r9, float r10, int r11) {
            r6 = this;
            android.graphics.Canvas r0 = r6.f3257a
            if (r11 != 0) goto L8
            android.graphics.Region$Op r11 = android.graphics.Region.Op.DIFFERENCE
        L6:
            r5 = r11
            goto Lb
        L8:
            android.graphics.Region$Op r11 = android.graphics.Region.Op.INTERSECT
            goto L6
        Lb:
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.clipRect(r1, r2, r3, r4, r5)
            return
    }

    @Override // Z.InterfaceC0215p
    public final void q(float r2, float r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f3257a
            r0.translate(r2, r3)
            return
    }

    @Override // Z.InterfaceC0215p
    public final void r() {
            r2 = this;
            r0 = 1110704128(0x42340000, float:45.0)
            android.graphics.Canvas r1 = r2.f3257a
            r1.rotate(r0)
            return
    }

    @Override // Z.InterfaceC0215p
    public final void s(float r11, float r12, float r13, float r14, float r15, float r16, Z.C0206g r17) {
            r10 = this;
            r0 = r10
            android.graphics.Canvas r1 = r0.f3257a
            r2 = r17
            android.graphics.Paint r9 = r2.f3265a
            r8 = 0
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r1.drawArc(r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    @Override // Z.InterfaceC0215p
    public final void t(A.Z r13, long r14, long r16, long r18, long r20, Z.C0206g r22) {
            r12 = this;
            r0 = r12
            r1 = r13
            android.graphics.Rect r2 = r0.f3258b
            if (r2 != 0) goto L14
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            r0.f3258b = r2
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            r0.f3259c = r2
        L14:
            android.graphics.Canvas r2 = r0.f3257a
            if (r1 == 0) goto L61
            android.graphics.Rect r3 = r0.f3258b
            D1.i.b(r3)
            r4 = 32
            long r5 = r14 >> r4
            int r5 = (int) r5
            r3.left = r5
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r14 & r6
            int r8 = (int) r8
            r3.top = r8
            long r9 = r16 >> r4
            int r9 = (int) r9
            int r5 = r5 + r9
            r3.right = r5
            long r9 = r16 & r6
            int r5 = (int) r9
            int r8 = r8 + r5
            r3.bottom = r8
            android.graphics.Rect r5 = r0.f3259c
            D1.i.b(r5)
            long r8 = r18 >> r4
            int r8 = (int) r8
            r5.left = r8
            long r9 = r18 & r6
            int r9 = (int) r9
            r5.top = r9
            long r10 = r20 >> r4
            int r4 = (int) r10
            int r8 = r8 + r4
            r5.right = r8
            long r6 = r20 & r6
            int r4 = (int) r6
            int r9 = r9 + r4
            r5.bottom = r9
            r4 = r22
            android.graphics.Paint r4 = r4.f3265a
            java.lang.Object r1 = r1.f81e
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            r2.drawBitmap(r1, r3, r5, r4)
            return
        L61:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Unable to obtain android.graphics.Bitmap"
            r1.<init>(r2)
            throw r1
    }

    public final android.graphics.Canvas u() {
            r1 = this;
            android.graphics.Canvas r0 = r1.f3257a
            return r0
    }

    public final void v(android.graphics.Canvas r1) {
            r0 = this;
            r0.f3257a = r1
            return
    }
}
