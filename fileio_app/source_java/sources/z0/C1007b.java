package z0;
/* renamed from: z0.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C1007b {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.Object f8120a;

    /* renamed from: b  reason: collision with root package name */
    public final int f8121b;

    /* renamed from: c  reason: collision with root package name */
    public final int f8122c;

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.String f8123d;

    public /* synthetic */ C1007b(int r2, int r3, java.lang.Object r4) {
            r1 = this;
            java.lang.String r0 = ""
            r1.<init>(r4, r2, r3, r0)
            return
    }

    public C1007b(java.lang.Object r1, int r2, int r3, java.lang.String r4) {
            r0 = this;
            r0.<init>()
            r0.f8120a = r1
            r0.f8121b = r2
            r0.f8122c = r3
            r0.f8123d = r4
            return
    }

    public final z0.C1009d a(int r5) {
            r4 = this;
            int r0 = r4.f8122c
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 != r1) goto L7
            goto L8
        L7:
            r5 = r0
        L8:
            if (r5 == r1) goto L16
            z0.d r0 = new z0.d
            int r1 = r4.f8121b
            java.lang.String r2 = r4.f8123d
            java.lang.Object r3 = r4.f8120a
            r0.<init>(r3, r1, r5, r2)
            return r0
        L16:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Item.end should be set first"
            r5.<init>(r0)
            throw r5
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof z0.C1007b
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z0.b r5 = (z0.C1007b) r5
            java.lang.Object r1 = r5.f8120a
            java.lang.Object r3 = r4.f8120a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.f8121b
            int r3 = r5.f8121b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            int r1 = r4.f8122c
            int r3 = r5.f8122c
            if (r1 == r3) goto L25
            return r2
        L25:
            java.lang.String r1 = r4.f8123d
            java.lang.String r5 = r5.f8123d
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L30
            return r2
        L30:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.Object r0 = r3.f8120a
            if (r0 != 0) goto L6
            r0 = 0
            goto La
        L6:
            int r0 = r0.hashCode()
        La:
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f8121b
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            int r2 = r3.f8122c
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            java.lang.String r1 = r3.f8123d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MutableRange(item="
            r0.<init>(r1)
            java.lang.Object r1 = r2.f8120a
            r0.append(r1)
            java.lang.String r1 = ", start="
            r0.append(r1)
            int r1 = r2.f8121b
            r0.append(r1)
            java.lang.String r1 = ", end="
            r0.append(r1)
            int r1 = r2.f8122c
            r0.append(r1)
            java.lang.String r1 = ", tag="
            r0.append(r1)
            java.lang.String r1 = r2.f8123d
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
