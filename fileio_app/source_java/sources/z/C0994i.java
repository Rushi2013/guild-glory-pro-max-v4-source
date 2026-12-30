package z;
/* renamed from: z.i  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0994i {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.String f8062a;

    /* renamed from: b  reason: collision with root package name */
    public java.lang.String f8063b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f8064c;

    /* renamed from: d  reason: collision with root package name */
    public z.C0990e f8065d;

    public C0994i(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.f8062a = r1
            r0.f8063b = r2
            r1 = 0
            r0.f8064c = r1
            r1 = 0
            r0.f8065d = r1
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof z.C0994i
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z.i r5 = (z.C0994i) r5
            java.lang.String r1 = r5.f8062a
            java.lang.String r3 = r4.f8062a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.f8063b
            java.lang.String r3 = r5.f8063b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            boolean r1 = r4.f8064c
            boolean r3 = r5.f8064c
            if (r1 == r3) goto L29
            return r2
        L29:
            z.e r1 = r4.f8065d
            z.e r5 = r5.f8065d
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L34
            return r2
        L34:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f8062a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.f8063b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            boolean r0 = r3.f8064c
            int r0 = A.AbstractC0016m.c(r2, r1, r0)
            z.e r1 = r3.f8065d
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
            java.lang.String r1 = "TextSubstitution(layoutCache="
            r0.<init>(r1)
            z.e r1 = r2.f8065d
            r0.append(r1)
            java.lang.String r1 = ", isShowingSubstitution="
            r0.append(r1)
            boolean r1 = r2.f8064c
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
