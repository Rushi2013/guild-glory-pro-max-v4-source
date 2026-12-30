package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class u0 {

    /* renamed from: a  reason: collision with root package name */
    public final v.C0926d f869a;

    /* renamed from: b  reason: collision with root package name */
    public final v.C0926d f870b;

    /* renamed from: c  reason: collision with root package name */
    public final v.C0926d f871c;

    /* renamed from: d  reason: collision with root package name */
    public final v.C0926d f872d;

    /* renamed from: e  reason: collision with root package name */
    public final v.C0926d f873e;

    public u0(v.C0926d r1, v.C0926d r2, v.C0926d r3, v.C0926d r4, v.C0926d r5) {
            r0 = this;
            r0.<init>()
            r0.f869a = r1
            r0.f870b = r2
            r0.f871c = r3
            r0.f872d = r4
            r0.f873e = r5
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof D.u0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            D.u0 r5 = (D.u0) r5
            v.d r1 = r5.f869a
            v.d r3 = r4.f869a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            v.d r1 = r4.f870b
            v.d r3 = r5.f870b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            v.d r1 = r4.f871c
            v.d r3 = r5.f871c
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            v.d r1 = r4.f872d
            v.d r3 = r5.f872d
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            v.d r1 = r4.f873e
            v.d r5 = r5.f873e
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            v.d r0 = r2.f869a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            v.d r1 = r2.f870b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            v.d r0 = r2.f871c
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            v.d r1 = r2.f872d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            v.d r0 = r2.f873e
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Shapes(extraSmall="
            r0.<init>(r1)
            v.d r1 = r2.f869a
            r0.append(r1)
            java.lang.String r1 = ", small="
            r0.append(r1)
            v.d r1 = r2.f870b
            r0.append(r1)
            java.lang.String r1 = ", medium="
            r0.append(r1)
            v.d r1 = r2.f871c
            r0.append(r1)
            java.lang.String r1 = ", large="
            r0.append(r1)
            v.d r1 = r2.f872d
            r0.append(r1)
            java.lang.String r1 = ", extraLarge="
            r0.append(r1)
            v.d r1 = r2.f873e
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
