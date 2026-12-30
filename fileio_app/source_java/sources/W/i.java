package W;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class i implements Z.A {

    /* renamed from: a  reason: collision with root package name */
    public j.x f3023a;

    /* renamed from: b  reason: collision with root package name */
    public Z.A f3024b;

    @Override // Z.A
    public final void a(c0.C0289b r2) {
            r1 = this;
            Z.A r0 = r1.f3024b
            if (r0 == 0) goto L7
            r0.a(r2)
        L7:
            return
    }

    @Override // Z.A
    public final c0.C0289b b() {
            r3 = this;
            Z.A r0 = r3.f3024b
            if (r0 == 0) goto L1c
            c0.b r0 = r0.b()
            j.x r1 = r3.f3023a
            if (r1 != 0) goto L18
            j.x r1 = new j.x
            r2 = 1
            r1.<init>(r2)
            r1.a(r0)
            r3.f3023a = r1
            goto L1b
        L18:
            r1.a(r0)
        L1b:
            return r0
        L1c:
            java.lang.String r0 = "GraphicsContext not provided"
            Y.h.I(r0)
            r0 = 0
            throw r0
    }

    public final void c() {
            r6 = this;
            j.x r0 = r6.f3023a
            if (r0 == 0) goto L1f
            java.lang.Object[] r1 = r0.f4329a
            int r2 = r0.f4330b
            r3 = 0
            r4 = r3
        La:
            if (r4 >= r2) goto L16
            r5 = r1[r4]
            c0.b r5 = (c0.C0289b) r5
            r6.a(r5)
            int r4 = r4 + 1
            goto La
        L16:
            java.lang.Object[] r1 = r0.f4329a
            int r2 = r0.f4330b
            s1.k.x0(r1, r3, r2)
            r0.f4330b = r3
        L1f:
            return
    }
}
