package M1;
/* renamed from: M1.s  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0152s extends v1.a implements v1.f {

    /* renamed from: e  reason: collision with root package name */
    public static final M1.r f2032e = null;

    static {
            M1.r r0 = new M1.r
            v1.e r1 = v1.e.f7353d
            M1.q r2 = M1.C0151q.f2027e
            r0.<init>(r1, r2)
            M1.AbstractC0152s.f2032e = r0
            return
    }

    public AbstractC0152s() {
            r1 = this;
            v1.e r0 = v1.e.f7353d
            r1.<init>(r0)
            return
    }

    @Override // v1.a, v1.i
    public final v1.i d(v1.h r4) {
            r3 = this;
            java.lang.String r0 = "key"
            D1.i.e(r4, r0)
            boolean r0 = r4 instanceof M1.r
            v1.j r1 = v1.j.f7354d
            if (r0 == 0) goto L22
            M1.r r4 = (M1.r) r4
            v1.h r0 = r3.f7347d
            if (r0 == r4) goto L15
            v1.h r2 = r4.f2030e
            if (r2 != r0) goto L20
        L15:
            D1.j r4 = r4.f2029d
            java.lang.Object r4 = r4.invoke(r3)
            v1.g r4 = (v1.g) r4
            if (r4 == 0) goto L20
            goto L26
        L20:
            r1 = r3
            goto L26
        L22:
            v1.e r0 = v1.e.f7353d
            if (r0 != r4) goto L20
        L26:
            return r1
    }

    public abstract void i(v1.i r1, java.lang.Runnable r2);

    @Override // v1.a, v1.i
    public final v1.g j(v1.h r4) {
            r3 = this;
            java.lang.String r0 = "key"
            D1.i.e(r4, r0)
            boolean r0 = r4 instanceof M1.r
            r1 = 0
            if (r0 == 0) goto L20
            M1.r r4 = (M1.r) r4
            v1.h r0 = r3.f7347d
            if (r0 == r4) goto L14
            v1.h r2 = r4.f2030e
            if (r2 != r0) goto L25
        L14:
            D1.j r4 = r4.f2029d
            java.lang.Object r4 = r4.invoke(r3)
            v1.g r4 = (v1.g) r4
            if (r4 == 0) goto L25
            r1 = r4
            goto L25
        L20:
            v1.e r0 = v1.e.f7353d
            if (r0 != r4) goto L25
            r1 = r3
        L25:
            return r1
    }

    public boolean k() {
            r1 = this;
            boolean r0 = r1 instanceof M1.p0
            r0 = r0 ^ 1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r2.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            r1 = 64
            r0.append(r1)
            java.lang.String r1 = M1.AbstractC0157x.h(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
