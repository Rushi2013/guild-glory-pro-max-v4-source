package z;
/* renamed from: z.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0991f {

    /* renamed from: a  reason: collision with root package name */
    public final z0.C1011f f8041a;

    /* renamed from: b  reason: collision with root package name */
    public z0.C1011f f8042b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f8043c;

    /* renamed from: d  reason: collision with root package name */
    public z.C0989d f8044d;

    public C0991f(z0.C1011f r1, z0.C1011f r2) {
            r0 = this;
            r0.<init>()
            r0.f8041a = r1
            r0.f8042b = r2
            r1 = 0
            r0.f8043c = r1
            r1 = 0
            r0.f8044d = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof z.C0991f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z.f r5 = (z.C0991f) r5
            z0.f r1 = r5.f8041a
            z0.f r3 = r4.f8041a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            z0.f r1 = r4.f8042b
            z0.f r3 = r5.f8042b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            boolean r1 = r4.f8043c
            boolean r3 = r5.f8043c
            if (r1 == r3) goto L29
            return r2
        L29:
            z.d r1 = r4.f8044d
            z.d r5 = r5.f8044d
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L34
            return r2
        L34:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            z0.f r0 = r3.f8041a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            z0.f r2 = r3.f8042b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            boolean r0 = r3.f8043c
            int r0 = A.AbstractC0016m.c(r2, r1, r0)
            z.d r1 = r3.f8044d
            if (r1 != 0) goto L1d
            r1 = 0
            goto L21
        L1d:
            int r1 = r1.hashCode()
        L21:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextSubstitutionValue(original="
            r0.<init>(r1)
            z0.f r1 = r2.f8041a
            r0.append(r1)
            java.lang.String r1 = ", substitution="
            r0.append(r1)
            z0.f r1 = r2.f8042b
            r0.append(r1)
            java.lang.String r1 = ", isShowingSubstitution="
            r0.append(r1)
            boolean r1 = r2.f8043c
            r0.append(r1)
            java.lang.String r1 = ", layoutCache="
            r0.append(r1)
            z.d r1 = r2.f8044d
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
