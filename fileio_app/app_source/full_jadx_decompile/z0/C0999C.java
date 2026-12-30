package z0;
/* renamed from: z0.C  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0999C {

    /* renamed from: a  reason: collision with root package name */
    public final z0.C1011f f8085a;

    /* renamed from: b  reason: collision with root package name */
    public final z0.C1003G f8086b;

    /* renamed from: c  reason: collision with root package name */
    public final java.util.List f8087c;

    /* renamed from: d  reason: collision with root package name */
    public final int f8088d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f8089e;

    /* renamed from: f  reason: collision with root package name */
    public final int f8090f;

    /* renamed from: g  reason: collision with root package name */
    public final L0.b f8091g;

    /* renamed from: h  reason: collision with root package name */
    public final L0.k f8092h;

    /* renamed from: i  reason: collision with root package name */
    public final E0.e f8093i;

    /* renamed from: j  reason: collision with root package name */
    public final long f8094j;

    public C0999C(z0.C1011f r1, z0.C1003G r2, java.util.List r3, int r4, boolean r5, int r6, L0.b r7, L0.k r8, E0.e r9, long r10) {
            r0 = this;
            r0.<init>()
            r0.f8085a = r1
            r0.f8086b = r2
            r0.f8087c = r3
            r0.f8088d = r4
            r0.f8089e = r5
            r0.f8090f = r6
            r0.f8091g = r7
            r0.f8092h = r8
            r0.f8093i = r9
            r0.f8094j = r10
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof z0.C0999C
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z0.C r8 = (z0.C0999C) r8
            z0.f r1 = r8.f8085a
            z0.f r3 = r7.f8085a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            z0.G r1 = r7.f8086b
            z0.G r3 = r8.f8086b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.util.List r1 = r7.f8087c
            java.util.List r3 = r8.f8087c
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            int r1 = r7.f8088d
            int r3 = r8.f8088d
            if (r1 == r3) goto L34
            return r2
        L34:
            boolean r1 = r7.f8089e
            boolean r3 = r8.f8089e
            if (r1 == r3) goto L3b
            return r2
        L3b:
            int r1 = r7.f8090f
            int r3 = r8.f8090f
            boolean r1 = i0.c.p(r1, r3)
            if (r1 != 0) goto L46
            return r2
        L46:
            L0.b r1 = r7.f8091g
            L0.b r3 = r8.f8091g
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L51
            return r2
        L51:
            L0.k r1 = r7.f8092h
            L0.k r3 = r8.f8092h
            if (r1 == r3) goto L58
            return r2
        L58:
            E0.e r1 = r7.f8093i
            E0.e r3 = r8.f8093i
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L63
            return r2
        L63:
            long r3 = r7.f8094j
            long r5 = r8.f8094j
            boolean r8 = L0.a.b(r3, r5)
            if (r8 != 0) goto L6e
            return r2
        L6e:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            z0.f r0 = r3.f8085a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            z0.G r2 = r3.f8086b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            java.util.List r0 = r3.f8087c
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            int r2 = r3.f8088d
            int r0 = r0 + r2
            int r0 = r0 * r1
            boolean r2 = r3.f8089e
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            int r2 = r3.f8090f
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            L0.b r2 = r3.f8091g
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            L0.k r0 = r3.f8092h
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            E0.e r2 = r3.f8093i
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            long r0 = r3.f8094j
            int r0 = java.lang.Long.hashCode(r0)
            int r0 = r0 + r2
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextLayoutInput(text="
            r0.<init>(r1)
            z0.f r1 = r3.f8085a
            r0.append(r1)
            java.lang.String r1 = ", style="
            r0.append(r1)
            z0.G r1 = r3.f8086b
            r0.append(r1)
            java.lang.String r1 = ", placeholders="
            r0.append(r1)
            java.util.List r1 = r3.f8087c
            r0.append(r1)
            java.lang.String r1 = ", maxLines="
            r0.append(r1)
            int r1 = r3.f8088d
            r0.append(r1)
            java.lang.String r1 = ", softWrap="
            r0.append(r1)
            boolean r1 = r3.f8089e
            r0.append(r1)
            java.lang.String r1 = ", overflow="
            r0.append(r1)
            r1 = 1
            int r2 = r3.f8090f
            boolean r1 = i0.c.p(r2, r1)
            if (r1 == 0) goto L45
            java.lang.String r1 = "Clip"
            goto L5b
        L45:
            r1 = 2
            boolean r1 = i0.c.p(r2, r1)
            if (r1 == 0) goto L4f
            java.lang.String r1 = "Ellipsis"
            goto L5b
        L4f:
            r1 = 3
            boolean r1 = i0.c.p(r2, r1)
            if (r1 == 0) goto L59
            java.lang.String r1 = "Visible"
            goto L5b
        L59:
            java.lang.String r1 = "Invalid"
        L5b:
            r0.append(r1)
            java.lang.String r1 = ", density="
            r0.append(r1)
            L0.b r1 = r3.f8091g
            r0.append(r1)
            java.lang.String r1 = ", layoutDirection="
            r0.append(r1)
            L0.k r1 = r3.f8092h
            r0.append(r1)
            java.lang.String r1 = ", fontFamilyResolver="
            r0.append(r1)
            E0.e r1 = r3.f8093i
            r0.append(r1)
            java.lang.String r1 = ", constraints="
            r0.append(r1)
            long r1 = r3.f8094j
            java.lang.String r1 = L0.a.k(r1)
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
