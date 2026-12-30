package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class I {

    /* renamed from: a  reason: collision with root package name */
    public final Y0.S f3129a;

    /* renamed from: b  reason: collision with root package name */
    public T0.a[] f3130b;

    public I() {
            r1 = this;
            Y0.S r0 = new Y0.S
            r0.<init>()
            r1.<init>(r0)
            return
    }

    public I(Y0.S r1) {
            r0 = this;
            r0.<init>()
            r0.f3129a = r1
            return
    }

    public final void a() {
            r5 = this;
            T0.a[] r0 = r5.f3130b
            if (r0 == 0) goto L51
            r1 = 0
            r1 = r0[r1]
            r2 = 1
            r0 = r0[r2]
            Y0.S r3 = r5.f3129a
            if (r0 != 0) goto L15
            Y0.O r0 = r3.f3149a
            r4 = 2
            T0.a r0 = r0.f(r4)
        L15:
            if (r1 != 0) goto L1d
            Y0.O r1 = r3.f3149a
            T0.a r1 = r1.f(r2)
        L1d:
            T0.a r0 = T0.a.a(r1, r0)
            r5.f(r0)
            T0.a[] r0 = r5.f3130b
            r1 = 16
            int r1 = Y.d.X(r1)
            r0 = r0[r1]
            if (r0 == 0) goto L33
            r5.e(r0)
        L33:
            T0.a[] r0 = r5.f3130b
            r1 = 32
            int r1 = Y.d.X(r1)
            r0 = r0[r1]
            if (r0 == 0) goto L42
            r5.d(r0)
        L42:
            T0.a[] r0 = r5.f3130b
            r1 = 64
            int r1 = Y.d.X(r1)
            r0 = r0[r1]
            if (r0 == 0) goto L51
            r5.g(r0)
        L51:
            return
    }

    public abstract Y0.S b();

    public void c(int r4, T0.a r5) {
            r3 = this;
            T0.a[] r0 = r3.f3130b
            if (r0 != 0) goto La
            r0 = 9
            T0.a[] r0 = new T0.a[r0]
            r3.f3130b = r0
        La:
            r0 = 1
        Lb:
            r1 = 256(0x100, float:3.59E-43)
            if (r0 > r1) goto L1f
            r1 = r4 & r0
            if (r1 != 0) goto L14
            goto L1c
        L14:
            T0.a[] r1 = r3.f3130b
            int r2 = Y.d.X(r0)
            r1[r2] = r5
        L1c:
            int r0 = r0 << 1
            goto Lb
        L1f:
            return
    }

    public void d(T0.a r1) {
            r0 = this;
            return
    }

    public void e(T0.a r1) {
            r0 = this;
            return
    }

    public abstract void f(T0.a r1);

    public void g(T0.a r1) {
            r0 = this;
            return
    }
}
