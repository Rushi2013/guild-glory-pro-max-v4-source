package z0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    public final z0.C1006a f8163a;

    /* renamed from: b  reason: collision with root package name */
    public final int f8164b;

    /* renamed from: c  reason: collision with root package name */
    public final int f8165c;

    /* renamed from: d  reason: collision with root package name */
    public final int f8166d;

    /* renamed from: e  reason: collision with root package name */
    public final int f8167e;

    /* renamed from: f  reason: collision with root package name */
    public final float f8168f;

    /* renamed from: g  reason: collision with root package name */
    public final float f8169g;

    public o(z0.C1006a r1, int r2, int r3, int r4, int r5, float r6, float r7) {
            r0 = this;
            r0.<init>()
            r0.f8163a = r1
            r0.f8164b = r2
            r0.f8165c = r3
            r0.f8166d = r4
            r0.f8167e = r5
            r0.f8168f = r6
            r0.f8169g = r7
            return
    }

    public final long a(long r4, boolean r6) {
            r3 = this;
            if (r6 == 0) goto Ld
            int r6 = z0.C1002F.f8106c
            long r0 = z0.C1002F.f8105b
            boolean r6 = z0.C1002F.a(r4, r0)
            if (r6 == 0) goto Ld
            return r0
        Ld:
            int r6 = z0.C1002F.f8106c
            r6 = 32
            long r0 = r4 >> r6
            int r6 = (int) r0
            int r0 = r3.f8164b
            int r6 = r6 + r0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r1
            int r4 = (int) r4
            int r4 = r4 + r0
            long r4 = Y.f.e(r6, r4)
            return r4
    }

    public final int b(int r3) {
            r2 = this;
            int r0 = r2.f8165c
            int r1 = r2.f8164b
            int r3 = a.AbstractC0220a.u(r3, r1, r0)
            int r3 = r3 - r1
            return r3
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof z0.o
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z0.o r5 = (z0.o) r5
            z0.a r1 = r5.f8163a
            z0.a r3 = r4.f8163a
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.f8164b
            int r3 = r5.f8164b
            if (r1 == r3) goto L1e
            return r2
        L1e:
            int r1 = r4.f8165c
            int r3 = r5.f8165c
            if (r1 == r3) goto L25
            return r2
        L25:
            int r1 = r4.f8166d
            int r3 = r5.f8166d
            if (r1 == r3) goto L2c
            return r2
        L2c:
            int r1 = r4.f8167e
            int r3 = r5.f8167e
            if (r1 == r3) goto L33
            return r2
        L33:
            float r1 = r4.f8168f
            float r3 = r5.f8168f
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L3e
            return r2
        L3e:
            float r1 = r4.f8169g
            float r5 = r5.f8169g
            int r5 = java.lang.Float.compare(r1, r5)
            if (r5 == 0) goto L49
            return r2
        L49:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            z0.a r0 = r3.f8163a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f8164b
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            int r2 = r3.f8165c
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            int r2 = r3.f8166d
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            int r2 = r3.f8167e
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            float r2 = r3.f8168f
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r1 = r3.f8169g
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ParagraphInfo(paragraph="
            r0.<init>(r1)
            z0.a r1 = r3.f8163a
            r0.append(r1)
            java.lang.String r1 = ", startIndex="
            r0.append(r1)
            int r1 = r3.f8164b
            r0.append(r1)
            java.lang.String r1 = ", endIndex="
            r0.append(r1)
            int r1 = r3.f8165c
            r0.append(r1)
            java.lang.String r1 = ", startLineIndex="
            r0.append(r1)
            int r1 = r3.f8166d
            r0.append(r1)
            java.lang.String r1 = ", endLineIndex="
            r0.append(r1)
            int r1 = r3.f8167e
            r0.append(r1)
            java.lang.String r1 = ", top="
            r0.append(r1)
            float r1 = r3.f8168f
            r0.append(r1)
            java.lang.String r1 = ", bottom="
            r0.append(r1)
            float r1 = r3.f8169g
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.f(r0, r1, r2)
            return r0
    }
}
