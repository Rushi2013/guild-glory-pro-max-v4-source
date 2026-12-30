package A0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class G extends android.graphics.Canvas {

    /* renamed from: a  reason: collision with root package name */
    public android.graphics.Canvas f240a;

    @Override // android.graphics.Canvas
    public final boolean clipOutPath(android.graphics.Path r3) {
            r2 = this;
            A0.i r0 = A0.C0037i.f263a
            android.graphics.Canvas r1 = r2.f240a
            if (r1 == 0) goto Lb
            boolean r3 = r0.a(r1, r3)
            return r3
        Lb:
            java.lang.String r3 = "nativeCanvas"
            D1.i.h(r3)
            r3 = 0
            throw r3
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(float r7, float r8, float r9, float r10) {
            r6 = this;
            A0.i r0 = A0.C0037i.f263a
            android.graphics.Canvas r1 = r6.f240a
            if (r1 == 0) goto Lf
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            boolean r7 = r0.b(r1, r2, r3, r4, r5)
            return r7
        Lf:
            java.lang.String r7 = "nativeCanvas"
            D1.i.h(r7)
            r7 = 0
            throw r7
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(int r7, int r8, int r9, int r10) {
            r6 = this;
            A0.i r0 = A0.C0037i.f263a
            android.graphics.Canvas r1 = r6.f240a
            if (r1 == 0) goto Lf
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            boolean r7 = r0.c(r1, r2, r3, r4, r5)
            return r7
        Lf:
            java.lang.String r7 = "nativeCanvas"
            D1.i.h(r7)
            r7 = 0
            throw r7
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(android.graphics.Rect r3) {
            r2 = this;
            A0.i r0 = A0.C0037i.f263a
            android.graphics.Canvas r1 = r2.f240a
            if (r1 == 0) goto Lb
            boolean r3 = r0.d(r1, r3)
            return r3
        Lb:
            java.lang.String r3 = "nativeCanvas"
            D1.i.h(r3)
            r3 = 0
            throw r3
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(android.graphics.RectF r3) {
            r2 = this;
            A0.i r0 = A0.C0037i.f263a
            android.graphics.Canvas r1 = r2.f240a
            if (r1 == 0) goto Lb
            boolean r3 = r0.e(r1, r3)
            return r3
        Lb:
            java.lang.String r3 = "nativeCanvas"
            D1.i.h(r3)
            r3 = 0
            throw r3
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(android.graphics.Path r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            boolean r2 = r0.clipPath(r2)
            return r2
        L9:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(android.graphics.Path r2, android.graphics.Region.Op r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            boolean r2 = r0.clipPath(r2, r3)
            return r2
        L9:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float r2, float r3, float r4, float r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            boolean r2 = r0.clipRect(r2, r3, r4, r5)
            return r2
        L9:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float r7, float r8, float r9, float r10, android.graphics.Region.Op r11) {
            r6 = this;
            android.graphics.Canvas r0 = r6.f240a
            if (r0 == 0) goto Le
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            boolean r7 = r0.clipRect(r1, r2, r3, r4, r5)
            return r7
        Le:
            java.lang.String r7 = "nativeCanvas"
            D1.i.h(r7)
            r7 = 0
            throw r7
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(int r2, int r3, int r4, int r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            boolean r2 = r0.clipRect(r2, r3, r4, r5)
            return r2
        L9:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(android.graphics.Rect r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            boolean r2 = r0.clipRect(r2)
            return r2
        L9:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(android.graphics.Rect r2, android.graphics.Region.Op r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            boolean r2 = r0.clipRect(r2, r3)
            return r2
        L9:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(android.graphics.RectF r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            boolean r2 = r0.clipRect(r2)
            return r2
        L9:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(android.graphics.RectF r2, android.graphics.Region.Op r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            boolean r2 = r0.clipRect(r2, r3)
            return r2
        L9:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void concat(android.graphics.Matrix r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.concat(r2)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void disableZ() {
            r2 = this;
            A0.k r0 = A0.k.f264a
            android.graphics.Canvas r1 = r2.f240a
            if (r1 == 0) goto La
            r0.a(r1)
            return
        La:
            java.lang.String r0 = "nativeCanvas"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    @Override // android.graphics.Canvas
    public final void drawARGB(int r2, int r3, int r4, int r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawARGB(r2, r3, r4, r5)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawArc(float r11, float r12, float r13, float r14, float r15, float r16, boolean r17, android.graphics.Paint r18) {
            r10 = this;
            r0 = r10
            android.graphics.Canvas r1 = r0.f240a
            if (r1 == 0) goto L14
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r9 = r18
            r1.drawArc(r2, r3, r4, r5, r6, r7, r8, r9)
            return
        L14:
            java.lang.String r1 = "nativeCanvas"
            D1.i.h(r1)
            r1 = 0
            throw r1
    }

    @Override // android.graphics.Canvas
    public final void drawArc(android.graphics.RectF r7, float r8, float r9, boolean r10, android.graphics.Paint r11) {
            r6 = this;
            android.graphics.Canvas r0 = r6.f240a
            if (r0 == 0) goto Ld
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.drawArc(r1, r2, r3, r4, r5)
            return
        Ld:
            java.lang.String r7 = "nativeCanvas"
            D1.i.h(r7)
            r7 = 0
            throw r7
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(android.graphics.Bitmap r2, float r3, float r4, android.graphics.Paint r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawBitmap(r2, r3, r4, r5)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(android.graphics.Bitmap r2, android.graphics.Matrix r3, android.graphics.Paint r4) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawBitmap(r2, r3, r4)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(android.graphics.Bitmap r2, android.graphics.Rect r3, android.graphics.Rect r4, android.graphics.Paint r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawBitmap(r2, r3, r4, r5)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(android.graphics.Bitmap r2, android.graphics.Rect r3, android.graphics.RectF r4, android.graphics.Paint r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawBitmap(r2, r3, r4, r5)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] r12, int r13, int r14, float r15, float r16, int r17, int r18, boolean r19, android.graphics.Paint r20) {
            r11 = this;
            r0 = r11
            android.graphics.Canvas r1 = r0.f240a
            if (r1 == 0) goto L17
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r1.drawBitmap(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        L17:
            java.lang.String r1 = "nativeCanvas"
            D1.i.h(r1)
            r1 = 0
            throw r1
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] r12, int r13, int r14, int r15, int r16, int r17, int r18, boolean r19, android.graphics.Paint r20) {
            r11 = this;
            r0 = r11
            android.graphics.Canvas r1 = r0.f240a
            if (r1 == 0) goto L17
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r1.drawBitmap(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        L17:
            java.lang.String r1 = "nativeCanvas"
            D1.i.h(r1)
            r1 = 0
            throw r1
    }

    @Override // android.graphics.Canvas
    public final void drawBitmapMesh(android.graphics.Bitmap r11, int r12, int r13, float[] r14, int r15, int[] r16, int r17, android.graphics.Paint r18) {
            r10 = this;
            r0 = r10
            android.graphics.Canvas r1 = r0.f240a
            if (r1 == 0) goto L14
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r9 = r18
            r1.drawBitmapMesh(r2, r3, r4, r5, r6, r7, r8, r9)
            return
        L14:
            java.lang.String r1 = "nativeCanvas"
            D1.i.h(r1)
            r1 = 0
            throw r1
    }

    @Override // android.graphics.Canvas
    public final void drawCircle(float r2, float r3, float r4, android.graphics.Paint r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawCircle(r2, r3, r4, r5)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawColor(r2)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int r3, android.graphics.BlendMode r4) {
            r2 = this;
            A0.k r0 = A0.k.f264a
            android.graphics.Canvas r1 = r2.f240a
            if (r1 == 0) goto La
            r0.b(r1, r3, r4)
            return
        La:
            java.lang.String r3 = "nativeCanvas"
            D1.i.h(r3)
            r3 = 0
            throw r3
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int r2, android.graphics.PorterDuff.Mode r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawColor(r2, r3)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long r3) {
            r2 = this;
            A0.k r0 = A0.k.f264a
            android.graphics.Canvas r1 = r2.f240a
            if (r1 == 0) goto La
            r0.c(r1, r3)
            return
        La:
            java.lang.String r3 = "nativeCanvas"
            D1.i.h(r3)
            r3 = 0
            throw r3
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long r3, android.graphics.BlendMode r5) {
            r2 = this;
            A0.k r0 = A0.k.f264a
            android.graphics.Canvas r1 = r2.f240a
            if (r1 == 0) goto La
            r0.d(r1, r3, r5)
            return
        La:
            java.lang.String r3 = "nativeCanvas"
            D1.i.h(r3)
            r3 = 0
            throw r3
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(android.graphics.RectF r11, float r12, float r13, android.graphics.RectF r14, float r15, float r16, android.graphics.Paint r17) {
            r10 = this;
            A0.k r0 = A0.k.f264a
            r9 = r10
            android.graphics.Canvas r1 = r9.f240a
            if (r1 == 0) goto L14
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r0.e(r1, r2, r3, r4, r5, r6, r7, r8)
            return
        L14:
            java.lang.String r0 = "nativeCanvas"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(android.graphics.RectF r8, float[] r9, android.graphics.RectF r10, float[] r11, android.graphics.Paint r12) {
            r7 = this;
            A0.k r0 = A0.k.f264a
            android.graphics.Canvas r1 = r7.f240a
            if (r1 == 0) goto Lf
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r0.f(r1, r2, r3, r4, r5, r6)
            return
        Lf:
            java.lang.String r8 = "nativeCanvas"
            D1.i.h(r8)
            r8 = 0
            throw r8
    }

    @Override // android.graphics.Canvas
    public final void drawGlyphs(int[] r11, int r12, float[] r13, int r14, int r15, android.graphics.fonts.Font r16, android.graphics.Paint r17) {
            r10 = this;
            A0.o r0 = A0.o.f266a
            r9 = r10
            android.graphics.Canvas r1 = r9.f240a
            if (r1 == 0) goto L14
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r0.a(r1, r2, r3, r4, r5, r6, r7, r8)
            return
        L14:
            java.lang.String r0 = "nativeCanvas"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    @Override // android.graphics.Canvas
    public final void drawLine(float r7, float r8, float r9, float r10, android.graphics.Paint r11) {
            r6 = this;
            android.graphics.Canvas r0 = r6.f240a
            if (r0 == 0) goto Ld
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.drawLine(r1, r2, r3, r4, r5)
            return
        Ld:
            java.lang.String r7 = "nativeCanvas"
            D1.i.h(r7)
            r7 = 0
            throw r7
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] r2, int r3, int r4, android.graphics.Paint r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawLines(r2, r3, r4, r5)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] r2, android.graphics.Paint r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawLines(r2, r3)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawOval(float r7, float r8, float r9, float r10, android.graphics.Paint r11) {
            r6 = this;
            android.graphics.Canvas r0 = r6.f240a
            if (r0 == 0) goto Ld
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.drawOval(r1, r2, r3, r4, r5)
            return
        Ld:
            java.lang.String r7 = "nativeCanvas"
            D1.i.h(r7)
            r7 = 0
            throw r7
    }

    @Override // android.graphics.Canvas
    public final void drawOval(android.graphics.RectF r2, android.graphics.Paint r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawOval(r2, r3)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawPaint(android.graphics.Paint r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawPaint(r2)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(android.graphics.NinePatch r3, android.graphics.Rect r4, android.graphics.Paint r5) {
            r2 = this;
            A0.o r0 = A0.o.f266a
            android.graphics.Canvas r1 = r2.f240a
            if (r1 == 0) goto La
            r0.b(r1, r3, r4, r5)
            return
        La:
            java.lang.String r3 = "nativeCanvas"
            D1.i.h(r3)
            r3 = 0
            throw r3
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(android.graphics.NinePatch r3, android.graphics.RectF r4, android.graphics.Paint r5) {
            r2 = this;
            A0.o r0 = A0.o.f266a
            android.graphics.Canvas r1 = r2.f240a
            if (r1 == 0) goto La
            r0.c(r1, r3, r4, r5)
            return
        La:
            java.lang.String r3 = "nativeCanvas"
            D1.i.h(r3)
            r3 = 0
            throw r3
    }

    @Override // android.graphics.Canvas
    public final void drawPath(android.graphics.Path r2, android.graphics.Paint r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawPath(r2, r3)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(android.graphics.Picture r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawPicture(r2)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(android.graphics.Picture r2, android.graphics.Rect r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawPicture(r2, r3)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(android.graphics.Picture r2, android.graphics.RectF r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawPicture(r2, r3)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawPoint(float r2, float r3, android.graphics.Paint r4) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawPoint(r2, r3, r4)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] r2, int r3, int r4, android.graphics.Paint r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawPoints(r2, r3, r4, r5)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] r2, android.graphics.Paint r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawPoints(r2, r3)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(java.lang.String r2, float[] r3, android.graphics.Paint r4) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawPosText(r2, r3, r4)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(char[] r7, int r8, int r9, float[] r10, android.graphics.Paint r11) {
            r6 = this;
            android.graphics.Canvas r0 = r6.f240a
            if (r0 == 0) goto Ld
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.drawPosText(r1, r2, r3, r4, r5)
            return
        Ld:
            java.lang.String r7 = "nativeCanvas"
            D1.i.h(r7)
            r7 = 0
            throw r7
    }

    @Override // android.graphics.Canvas
    public final void drawRGB(int r2, int r3, int r4) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawRGB(r2, r3, r4)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawRect(float r7, float r8, float r9, float r10, android.graphics.Paint r11) {
            r6 = this;
            android.graphics.Canvas r0 = r6.f240a
            if (r0 == 0) goto Ld
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.drawRect(r1, r2, r3, r4, r5)
            return
        Ld:
            java.lang.String r7 = "nativeCanvas"
            D1.i.h(r7)
            r7 = 0
            throw r7
    }

    @Override // android.graphics.Canvas
    public final void drawRect(android.graphics.Rect r2, android.graphics.Paint r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawRect(r2, r3)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawRect(android.graphics.RectF r2, android.graphics.Paint r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawRect(r2, r3)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawRenderNode(android.graphics.RenderNode r3) {
            r2 = this;
            A0.k r0 = A0.k.f264a
            android.graphics.Canvas r1 = r2.f240a
            if (r1 == 0) goto La
            r0.g(r1, r3)
            return
        La:
            java.lang.String r3 = "nativeCanvas"
            D1.i.h(r3)
            r3 = 0
            throw r3
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(float r9, float r10, float r11, float r12, float r13, float r14, android.graphics.Paint r15) {
            r8 = this;
            android.graphics.Canvas r0 = r8.f240a
            if (r0 == 0) goto Lf
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r0.drawRoundRect(r1, r2, r3, r4, r5, r6, r7)
            return
        Lf:
            java.lang.String r9 = "nativeCanvas"
            D1.i.h(r9)
            r9 = 0
            throw r9
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(android.graphics.RectF r2, float r3, float r4, android.graphics.Paint r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawRoundRect(r2, r3, r4, r5)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawText(java.lang.CharSequence r8, int r9, int r10, float r11, float r12, android.graphics.Paint r13) {
            r7 = this;
            android.graphics.Canvas r0 = r7.f240a
            if (r0 == 0) goto Le
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r0.drawText(r1, r2, r3, r4, r5, r6)
            return
        Le:
            java.lang.String r8 = "nativeCanvas"
            D1.i.h(r8)
            r8 = 0
            throw r8
    }

    @Override // android.graphics.Canvas
    public final void drawText(java.lang.String r2, float r3, float r4, android.graphics.Paint r5) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.drawText(r2, r3, r4, r5)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void drawText(java.lang.String r8, int r9, int r10, float r11, float r12, android.graphics.Paint r13) {
            r7 = this;
            android.graphics.Canvas r0 = r7.f240a
            if (r0 == 0) goto Le
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r0.drawText(r1, r2, r3, r4, r5, r6)
            return
        Le:
            java.lang.String r8 = "nativeCanvas"
            D1.i.h(r8)
            r8 = 0
            throw r8
    }

    @Override // android.graphics.Canvas
    public final void drawText(char[] r8, int r9, int r10, float r11, float r12, android.graphics.Paint r13) {
            r7 = this;
            android.graphics.Canvas r0 = r7.f240a
            if (r0 == 0) goto Le
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r0.drawText(r1, r2, r3, r4, r5, r6)
            return
        Le:
            java.lang.String r8 = "nativeCanvas"
            D1.i.h(r8)
            r8 = 0
            throw r8
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(java.lang.String r7, android.graphics.Path r8, float r9, float r10, android.graphics.Paint r11) {
            r6 = this;
            android.graphics.Canvas r0 = r6.f240a
            if (r0 == 0) goto Ld
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r0.drawTextOnPath(r1, r2, r3, r4, r5)
            return
        Ld:
            java.lang.String r7 = "nativeCanvas"
            D1.i.h(r7)
            r7 = 0
            throw r7
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(char[] r9, int r10, int r11, android.graphics.Path r12, float r13, float r14, android.graphics.Paint r15) {
            r8 = this;
            android.graphics.Canvas r0 = r8.f240a
            if (r0 == 0) goto Lf
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r0.drawTextOnPath(r1, r2, r3, r4, r5, r6, r7)
            return
        Lf:
            java.lang.String r9 = "nativeCanvas"
            D1.i.h(r9)
            r9 = 0
            throw r9
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(android.graphics.text.MeasuredText r13, int r14, int r15, int r16, int r17, float r18, float r19, boolean r20, android.graphics.Paint r21) {
            r12 = this;
            A0.k r0 = A0.k.f264a
            r11 = r12
            android.graphics.Canvas r1 = r11.f240a
            if (r1 == 0) goto L1a
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            r0.h(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        L1a:
            java.lang.String r0 = "nativeCanvas"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(java.lang.CharSequence r13, int r14, int r15, int r16, int r17, float r18, float r19, boolean r20, android.graphics.Paint r21) {
            r12 = this;
            A0.g r0 = A0.C0035g.f262a
            r11 = r12
            android.graphics.Canvas r1 = r11.f240a
            if (r1 == 0) goto L1a
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            r0.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        L1a:
            java.lang.String r0 = "nativeCanvas"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(char[] r13, int r14, int r15, int r16, int r17, float r18, float r19, boolean r20, android.graphics.Paint r21) {
            r12 = this;
            A0.g r0 = A0.C0035g.f262a
            r11 = r12
            android.graphics.Canvas r1 = r11.f240a
            if (r1 == 0) goto L1a
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            r0.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        L1a:
            java.lang.String r0 = "nativeCanvas"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    @Override // android.graphics.Canvas
    public final void drawVertices(android.graphics.Canvas.VertexMode r15, int r16, float[] r17, int r18, float[] r19, int r20, int[] r21, int r22, short[] r23, int r24, int r25, android.graphics.Paint r26) {
            r14 = this;
            r0 = r14
            android.graphics.Canvas r1 = r0.f240a
            if (r1 == 0) goto L20
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            r9 = r22
            r10 = r23
            r11 = r24
            r12 = r25
            r13 = r26
            r1.drawVertices(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        L20:
            java.lang.String r1 = "nativeCanvas"
            D1.i.h(r1)
            r1 = 0
            throw r1
    }

    @Override // android.graphics.Canvas
    public final void enableZ() {
            r2 = this;
            A0.k r0 = A0.k.f264a
            android.graphics.Canvas r1 = r2.f240a
            if (r1 == 0) goto La
            r0.i(r1)
            return
        La:
            java.lang.String r0 = "nativeCanvas"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    @Override // android.graphics.Canvas
    public final boolean getClipBounds(android.graphics.Rect r5) {
            r4 = this;
            android.graphics.Canvas r0 = r4.f240a
            if (r0 == 0) goto L16
            boolean r0 = r0.getClipBounds(r5)
            if (r0 == 0) goto L15
            int r1 = r5.width()
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 0
            r5.set(r3, r3, r1, r2)
        L15:
            return r0
        L16:
            java.lang.String r5 = "nativeCanvas"
            D1.i.h(r5)
            r5 = 0
            throw r5
    }

    @Override // android.graphics.Canvas
    public final int getDensity() {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            int r0 = r0.getDensity()
            return r0
        L9:
            java.lang.String r0 = "nativeCanvas"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    @Override // android.graphics.Canvas
    public final android.graphics.DrawFilter getDrawFilter() {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            android.graphics.DrawFilter r0 = r0.getDrawFilter()
            return r0
        L9:
            java.lang.String r0 = "nativeCanvas"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    @Override // android.graphics.Canvas
    public final int getHeight() {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            int r0 = r0.getHeight()
            return r0
        L9:
            java.lang.String r0 = "nativeCanvas"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    @Override // android.graphics.Canvas
    public final void getMatrix(android.graphics.Matrix r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.getMatrix(r2)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapHeight() {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            int r0 = r0.getMaximumBitmapHeight()
            return r0
        L9:
            java.lang.String r0 = "nativeCanvas"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapWidth() {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            int r0 = r0.getMaximumBitmapWidth()
            return r0
        L9:
            java.lang.String r0 = "nativeCanvas"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    @Override // android.graphics.Canvas
    public final int getSaveCount() {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            int r0 = r0.getSaveCount()
            return r0
        L9:
            java.lang.String r0 = "nativeCanvas"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    @Override // android.graphics.Canvas
    public final int getWidth() {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            int r0 = r0.getWidth()
            return r0
        L9:
            java.lang.String r0 = "nativeCanvas"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    @Override // android.graphics.Canvas
    public final boolean isOpaque() {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            boolean r0 = r0.isOpaque()
            return r0
        L9:
            java.lang.String r0 = "nativeCanvas"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float r7, float r8, float r9, float r10) {
            r6 = this;
            A0.m r0 = A0.m.f265a
            android.graphics.Canvas r1 = r6.f240a
            if (r1 == 0) goto Lf
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            boolean r7 = r0.a(r1, r2, r3, r4, r5)
            return r7
        Lf:
            java.lang.String r7 = "nativeCanvas"
            D1.i.h(r7)
            r7 = 0
            throw r7
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float r7, float r8, float r9, float r10, android.graphics.Canvas.EdgeType r11) {
            r6 = this;
            android.graphics.Canvas r0 = r6.f240a
            if (r0 == 0) goto Le
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            boolean r7 = r0.quickReject(r1, r2, r3, r4, r5)
            return r7
        Le:
            java.lang.String r7 = "nativeCanvas"
            D1.i.h(r7)
            r7 = 0
            throw r7
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(android.graphics.Path r3) {
            r2 = this;
            A0.m r0 = A0.m.f265a
            android.graphics.Canvas r1 = r2.f240a
            if (r1 == 0) goto Lb
            boolean r3 = r0.b(r1, r3)
            return r3
        Lb:
            java.lang.String r3 = "nativeCanvas"
            D1.i.h(r3)
            r3 = 0
            throw r3
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(android.graphics.Path r2, android.graphics.Canvas.EdgeType r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            boolean r2 = r0.quickReject(r2, r3)
            return r2
        L9:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(android.graphics.RectF r3) {
            r2 = this;
            A0.m r0 = A0.m.f265a
            android.graphics.Canvas r1 = r2.f240a
            if (r1 == 0) goto Lb
            boolean r3 = r0.c(r1, r3)
            return r3
        Lb:
            java.lang.String r3 = "nativeCanvas"
            D1.i.h(r3)
            r3 = 0
            throw r3
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(android.graphics.RectF r2, android.graphics.Canvas.EdgeType r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            boolean r2 = r0.quickReject(r2, r3)
            return r2
        L9:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void restore() {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.restore()
            return
        L8:
            java.lang.String r0 = "nativeCanvas"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    @Override // android.graphics.Canvas
    public final void restoreToCount(int r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.restoreToCount(r2)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void rotate(float r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.rotate(r2)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final int save() {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            int r0 = r0.save()
            return r0
        L9:
            java.lang.String r0 = "nativeCanvas"
            D1.i.h(r0)
            r0 = 0
            throw r0
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float r7, float r8, float r9, float r10, android.graphics.Paint r11) {
            r6 = this;
            android.graphics.Canvas r0 = r6.f240a
            if (r0 == 0) goto Le
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            int r7 = r0.saveLayer(r1, r2, r3, r4, r5)
            return r7
        Le:
            java.lang.String r7 = "nativeCanvas"
            D1.i.h(r7)
            r7 = 0
            throw r7
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float r8, float r9, float r10, float r11, android.graphics.Paint r12, int r13) {
            r7 = this;
            android.graphics.Canvas r0 = r7.f240a
            if (r0 == 0) goto Lf
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            int r8 = r0.saveLayer(r1, r2, r3, r4, r5, r6)
            return r8
        Lf:
            java.lang.String r8 = "nativeCanvas"
            D1.i.h(r8)
            r8 = 0
            throw r8
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(android.graphics.RectF r2, android.graphics.Paint r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            int r2 = r0.saveLayer(r2, r3)
            return r2
        L9:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(android.graphics.RectF r2, android.graphics.Paint r3, int r4) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            int r2 = r0.saveLayer(r2, r3, r4)
            return r2
        L9:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float r7, float r8, float r9, float r10, int r11) {
            r6 = this;
            android.graphics.Canvas r0 = r6.f240a
            if (r0 == 0) goto Le
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            int r7 = r0.saveLayerAlpha(r1, r2, r3, r4, r5)
            return r7
        Le:
            java.lang.String r7 = "nativeCanvas"
            D1.i.h(r7)
            r7 = 0
            throw r7
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float r8, float r9, float r10, float r11, int r12, int r13) {
            r7 = this;
            android.graphics.Canvas r0 = r7.f240a
            if (r0 == 0) goto Lf
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            int r8 = r0.saveLayerAlpha(r1, r2, r3, r4, r5, r6)
            return r8
        Lf:
            java.lang.String r8 = "nativeCanvas"
            D1.i.h(r8)
            r8 = 0
            throw r8
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(android.graphics.RectF r2, int r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            int r2 = r0.saveLayerAlpha(r2, r3)
            return r2
        L9:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(android.graphics.RectF r2, int r3, int r4) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L9
            int r2 = r0.saveLayerAlpha(r2, r3, r4)
            return r2
        L9:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void scale(float r2, float r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.scale(r2, r3)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void setBitmap(android.graphics.Bitmap r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.setBitmap(r2)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void setDensity(int r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.setDensity(r2)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void setDrawFilter(android.graphics.DrawFilter r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.setDrawFilter(r2)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void setMatrix(android.graphics.Matrix r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.setMatrix(r2)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void skew(float r2, float r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.skew(r2, r3)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }

    @Override // android.graphics.Canvas
    public final void translate(float r2, float r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.f240a
            if (r0 == 0) goto L8
            r0.translate(r2, r3)
            return
        L8:
            java.lang.String r2 = "nativeCanvas"
            D1.i.h(r2)
            r2 = 0
            throw r2
    }
}
