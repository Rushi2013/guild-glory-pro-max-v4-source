package b0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class g extends b0.AbstractC0274c {

    /* renamed from: b  reason: collision with root package name */
    public final float f3759b;

    /* renamed from: c  reason: collision with root package name */
    public final float f3760c;

    /* renamed from: d  reason: collision with root package name */
    public final int f3761d;

    /* renamed from: e  reason: collision with root package name */
    public final int f3762e;

    public g(float r3, float r4, int r5, int r6, int r7) {
            r2 = this;
            r0 = r7 & 2
            if (r0 == 0) goto L6
            r4 = 1082130432(0x40800000, float:4.0)
        L6:
            r0 = r7 & 4
            r1 = 0
            if (r0 == 0) goto Lc
            r5 = r1
        Lc:
            r7 = r7 & 8
            if (r7 == 0) goto L11
            r6 = r1
        L11:
            r2.<init>()
            r2.f3759b = r3
            r2.f3760c = r4
            r2.f3761d = r5
            r2.f3762e = r6
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof b0.g
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            b0.g r5 = (b0.g) r5
            float r1 = r5.f3759b
            float r3 = r4.f3759b
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L3b
            float r1 = r4.f3760c
            float r3 = r5.f3760c
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L3b
            int r1 = r4.f3761d
            int r3 = r5.f3761d
            boolean r1 = Z.J.p(r1, r3)
            if (r1 != 0) goto L27
            return r2
        L27:
            int r1 = r4.f3762e
            int r5 = r5.f3762e
            boolean r5 = Z.J.q(r1, r5)
            if (r5 != 0) goto L32
            return r2
        L32:
            r5 = 0
            boolean r5 = D1.i.a(r5, r5)
            if (r5 != 0) goto L3a
            return r2
        L3a:
            return r0
        L3b:
            return r2
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f3759b
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f3760c
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            int r2 = r3.f3761d
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            int r2 = r3.f3762e
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            return r0
    }

    public final java.lang.String toString() {
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Stroke(width="
            r0.<init>(r1)
            float r1 = r8.f3759b
            r0.append(r1)
            java.lang.String r1 = ", miter="
            r0.append(r1)
            float r1 = r8.f3760c
            r0.append(r1)
            java.lang.String r1 = ", cap="
            r0.append(r1)
            int r1 = r8.f3761d
            r2 = 0
            boolean r3 = Z.J.p(r1, r2)
            java.lang.String r4 = "Unknown"
            r5 = 2
            java.lang.String r6 = "Round"
            r7 = 1
            if (r3 == 0) goto L2d
            java.lang.String r1 = "Butt"
            goto L3f
        L2d:
            boolean r3 = Z.J.p(r1, r7)
            if (r3 == 0) goto L35
            r1 = r6
            goto L3f
        L35:
            boolean r1 = Z.J.p(r1, r5)
            if (r1 == 0) goto L3e
            java.lang.String r1 = "Square"
            goto L3f
        L3e:
            r1 = r4
        L3f:
            r0.append(r1)
            java.lang.String r1 = ", join="
            r0.append(r1)
            int r1 = r8.f3762e
            boolean r2 = Z.J.q(r1, r2)
            if (r2 == 0) goto L52
            java.lang.String r4 = "Miter"
            goto L62
        L52:
            boolean r2 = Z.J.q(r1, r7)
            if (r2 == 0) goto L5a
            r4 = r6
            goto L62
        L5a:
            boolean r1 = Z.J.q(r1, r5)
            if (r1 == 0) goto L62
            java.lang.String r4 = "Bevel"
        L62:
            r0.append(r4)
            java.lang.String r1 = ", pathEffect=null)"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
