package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class B0 {

    /* renamed from: a  reason: collision with root package name */
    public final D1.j f6549a;

    /* renamed from: b  reason: collision with root package name */
    public android.graphics.Matrix f6550b;

    /* renamed from: c  reason: collision with root package name */
    public android.graphics.Matrix f6551c;

    /* renamed from: d  reason: collision with root package name */
    public float[] f6552d;

    /* renamed from: e  reason: collision with root package name */
    public float[] f6553e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6554f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f6555g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f6556h;

    public B0(kotlin.jvm.functions.Function2 r1) {
            r0 = this;
            r0.<init>()
            D1.j r1 = (D1.j) r1
            r0.f6549a = r1
            r1 = 1
            r0.f6554f = r1
            r0.f6555g = r1
            r0.f6556h = r1
            return
    }

    public final float[] a(java.lang.Object r3) {
            r2 = this;
            float[] r0 = r2.f6553e
            if (r0 != 0) goto La
            float[] r0 = Z.D.a()
            r2.f6553e = r0
        La:
            boolean r1 = r2.f6555g
            if (r1 == 0) goto L1b
            float[] r3 = r2.b(r3)
            boolean r3 = r0.Q.h(r3, r0)
            r2.f6556h = r3
            r3 = 0
            r2.f6555g = r3
        L1b:
            boolean r3 = r2.f6556h
            if (r3 == 0) goto L20
            goto L21
        L20:
            r0 = 0
        L21:
            return r0
    }

    public final float[] b(java.lang.Object r4) {
            r3 = this;
            float[] r0 = r3.f6552d
            if (r0 != 0) goto La
            float[] r0 = Z.D.a()
            r3.f6552d = r0
        La:
            boolean r1 = r3.f6554f
            if (r1 != 0) goto Lf
            return r0
        Lf:
            android.graphics.Matrix r1 = r3.f6550b
            if (r1 != 0) goto L1a
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            r3.f6550b = r1
        L1a:
            D1.j r2 = r3.f6549a
            r2.invoke(r4, r1)
            android.graphics.Matrix r4 = r3.f6551c
            if (r4 == 0) goto L29
            boolean r2 = r1.equals(r4)
            if (r2 != 0) goto L30
        L29:
            Z.J.w(r1, r0)
            r3.f6550b = r4
            r3.f6551c = r1
        L30:
            r4 = 0
            r3.f6554f = r4
            return r0
    }

    public final void c() {
            r1 = this;
            r0 = 1
            r1.f6554f = r0
            r1.f6555g = r0
            return
    }
}
