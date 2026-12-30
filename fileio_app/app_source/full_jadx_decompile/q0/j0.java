package q0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j0 implements q0.g0 {

    /* renamed from: d  reason: collision with root package name */
    public final o0.InterfaceC0530F f6323d;

    /* renamed from: e  reason: collision with root package name */
    public final q0.N f6324e;

    public j0(o0.InterfaceC0530F r1, q0.N r2) {
            r0 = this;
            r0.<init>()
            r0.f6323d = r1
            r0.f6324e = r2
            return
    }

    @Override // q0.g0
    public final boolean J() {
            r1 = this;
            q0.N r0 = r1.f6324e
            o0.p r0 = r0.o0()
            boolean r0 = r0.r()
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof q0.j0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            q0.j0 r5 = (q0.j0) r5
            o0.F r1 = r5.f6323d
            o0.F r3 = r4.f6323d
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            q0.N r1 = r4.f6324e
            q0.N r5 = r5.f6324e
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            o0.F r0 = r2.f6323d
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            q0.N r1 = r2.f6324e
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PlaceableResult(result="
            r0.<init>(r1)
            o0.F r1 = r2.f6323d
            r0.append(r1)
            java.lang.String r1 = ", placeable="
            r0.append(r1)
            q0.N r1 = r2.f6324e
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
