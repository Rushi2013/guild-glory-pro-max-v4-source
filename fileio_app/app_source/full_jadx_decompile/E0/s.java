package E0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    public final E0.r f1004a;

    /* renamed from: b  reason: collision with root package name */
    public final E0.l f1005b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1006c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1007d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Object f1008e;

    public s(E0.r r1, E0.l r2, int r3, int r4, java.lang.Object r5) {
            r0 = this;
            r0.<init>()
            r0.f1004a = r1
            r0.f1005b = r2
            r0.f1006c = r3
            r0.f1007d = r4
            r0.f1008e = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof E0.s
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            E0.s r5 = (E0.s) r5
            E0.r r1 = r5.f1004a
            E0.r r3 = r4.f1004a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            E0.l r1 = r4.f1005b
            E0.l r3 = r5.f1005b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            int r1 = r4.f1006c
            int r3 = r5.f1006c
            boolean r1 = E0.j.a(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            int r1 = r4.f1007d
            int r3 = r5.f1007d
            boolean r1 = E0.k.a(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.Object r1 = r4.f1008e
            java.lang.Object r5 = r5.f1008e
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final int hashCode() {
            r4 = this;
            r0 = 0
            E0.r r1 = r4.f1004a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            r2 = 31
            int r1 = r1 * r2
            E0.l r3 = r4.f1005b
            int r3 = r3.f996d
            int r1 = r1 + r3
            int r1 = r1 * r2
            int r3 = r4.f1006c
            int r1 = m.AbstractC0457g.a(r3, r1, r2)
            int r3 = r4.f1007d
            int r1 = m.AbstractC0457g.a(r3, r1, r2)
            java.lang.Object r2 = r4.f1008e
            if (r2 != 0) goto L25
            goto L29
        L25:
            int r0 = r2.hashCode()
        L29:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TypefaceRequest(fontFamily="
            r0.<init>(r1)
            E0.r r1 = r3.f1004a
            r0.append(r1)
            java.lang.String r1 = ", fontWeight="
            r0.append(r1)
            E0.l r1 = r3.f1005b
            r0.append(r1)
            java.lang.String r1 = ", fontStyle="
            r0.append(r1)
            r1 = 0
            int r2 = r3.f1006c
            boolean r1 = E0.j.a(r2, r1)
            if (r1 == 0) goto L27
            java.lang.String r1 = "Normal"
            goto L33
        L27:
            r1 = 1
            boolean r1 = E0.j.a(r2, r1)
            if (r1 == 0) goto L31
            java.lang.String r1 = "Italic"
            goto L33
        L31:
            java.lang.String r1 = "Invalid"
        L33:
            r0.append(r1)
            java.lang.String r1 = ", fontSynthesis="
            r0.append(r1)
            int r1 = r3.f1007d
            java.lang.String r1 = E0.k.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", resourceLoaderCacheKey="
            r0.append(r1)
            java.lang.Object r1 = r3.f1008e
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
