package Z;
/* renamed from: Z.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0206g {

    /* renamed from: a  reason: collision with root package name */
    public final android.graphics.Paint f3265a;

    /* renamed from: b  reason: collision with root package name */
    public int f3266b;

    /* renamed from: c  reason: collision with root package name */
    public android.graphics.Shader f3267c;

    /* renamed from: d  reason: collision with root package name */
    public Z.C0211l f3268d;

    public C0206g(android.graphics.Paint r1) {
            r0 = this;
            r0.<init>()
            r0.f3265a = r1
            r1 = 3
            r0.f3266b = r1
            return
    }

    public final int a() {
            r4 = this;
            android.graphics.Paint r0 = r4.f3265a
            android.graphics.Paint$Cap r0 = r0.getStrokeCap()
            if (r0 != 0) goto La
            r0 = -1
            goto L12
        La:
            int[] r1 = Z.AbstractC0207h.f3269a
            int r0 = r0.ordinal()
            r0 = r1[r0]
        L12:
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L20
            r3 = 2
            if (r0 == r3) goto L1f
            r2 = 3
            if (r0 == r2) goto L1d
            goto L20
        L1d:
            r1 = r3
            goto L20
        L1f:
            r1 = r2
        L20:
            return r1
    }

    public final int b() {
            r4 = this;
            android.graphics.Paint r0 = r4.f3265a
            android.graphics.Paint$Join r0 = r0.getStrokeJoin()
            if (r0 != 0) goto La
            r0 = -1
            goto L12
        La:
            int[] r1 = Z.AbstractC0207h.f3270b
            int r0 = r0.ordinal()
            r0 = r1[r0]
        L12:
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L20
            r3 = 2
            if (r0 == r3) goto L1f
            r3 = 3
            if (r0 == r3) goto L1d
            goto L20
        L1d:
            r1 = r2
            goto L20
        L1f:
            r1 = r3
        L20:
            return r1
    }

    public final void c(float r3) {
            r2 = this;
            r0 = 1132396544(0x437f0000, float:255.0)
            float r3 = r3 * r0
            double r0 = (double) r3
            double r0 = java.lang.Math.rint(r0)
            float r3 = (float) r0
            int r3 = (int) r3
            android.graphics.Paint r0 = r2.f3265a
            r0.setAlpha(r3)
            return
    }

    public final void d(int r4) {
            r3 = this;
            int r0 = r3.f3266b
            boolean r0 = Z.J.m(r0, r4)
            if (r0 != 0) goto L24
            r3.f3266b = r4
            int r0 = android.os.Build.VERSION.SDK_INT
            android.graphics.Paint r1 = r3.f3265a
            r2 = 29
            if (r0 < r2) goto L18
            Z.U r0 = Z.U.f3255a
            r0.a(r1, r4)
            goto L24
        L18:
            android.graphics.PorterDuffXfermode r0 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r4 = Z.J.E(r4)
            r0.<init>(r4)
            r1.setXfermode(r0)
        L24:
            return
    }

    public final void e(long r1) {
            r0 = this;
            int r1 = Z.J.B(r1)
            android.graphics.Paint r2 = r0.f3265a
            r2.setColor(r1)
            return
    }

    public final void f(Z.C0211l r2) {
            r1 = this;
            r1.f3268d = r2
            if (r2 == 0) goto L7
            android.graphics.ColorFilter r2 = r2.f3275a
            goto L8
        L7:
            r2 = 0
        L8:
            android.graphics.Paint r0 = r1.f3265a
            r0.setColorFilter(r2)
            return
    }

    public final void g(int r2) {
            r1 = this;
            r0 = 1
            if (r2 != 0) goto L5
            r2 = r0
            goto L6
        L5:
            r2 = 0
        L6:
            r2 = r2 ^ r0
            android.graphics.Paint r0 = r1.f3265a
            r0.setFilterBitmap(r2)
            return
    }

    public final void h(android.graphics.Shader r2) {
            r1 = this;
            r1.f3267c = r2
            android.graphics.Paint r0 = r1.f3265a
            r0.setShader(r2)
            return
    }

    public final void i(int r2) {
            r1 = this;
            r0 = 2
            boolean r0 = Z.J.p(r2, r0)
            if (r0 == 0) goto La
            android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.SQUARE
            goto L20
        La:
            r0 = 1
            boolean r0 = Z.J.p(r2, r0)
            if (r0 == 0) goto L14
            android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.ROUND
            goto L20
        L14:
            r0 = 0
            boolean r2 = Z.J.p(r2, r0)
            if (r2 == 0) goto L1e
            android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.BUTT
            goto L20
        L1e:
            android.graphics.Paint$Cap r2 = android.graphics.Paint.Cap.BUTT
        L20:
            android.graphics.Paint r0 = r1.f3265a
            r0.setStrokeCap(r2)
            return
    }

    public final void j(int r2) {
            r1 = this;
            r0 = 0
            boolean r0 = Z.J.q(r2, r0)
            if (r0 == 0) goto La
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.MITER
            goto L20
        La:
            r0 = 2
            boolean r0 = Z.J.q(r2, r0)
            if (r0 == 0) goto L14
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.BEVEL
            goto L20
        L14:
            r0 = 1
            boolean r2 = Z.J.q(r2, r0)
            if (r2 == 0) goto L1e
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.ROUND
            goto L20
        L1e:
            android.graphics.Paint$Join r2 = android.graphics.Paint.Join.MITER
        L20:
            android.graphics.Paint r0 = r1.f3265a
            r0.setStrokeJoin(r2)
            return
    }

    public final void k(float r2) {
            r1 = this;
            android.graphics.Paint r0 = r1.f3265a
            r0.setStrokeWidth(r2)
            return
    }

    public final void l(int r2) {
            r1 = this;
            r0 = 1
            if (r2 != r0) goto L6
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.STROKE
            goto L8
        L6:
            android.graphics.Paint$Style r2 = android.graphics.Paint.Style.FILL
        L8:
            android.graphics.Paint r0 = r1.f3265a
            r0.setStyle(r2)
            return
    }
}
