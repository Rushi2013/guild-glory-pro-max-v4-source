package z0;
/* renamed from: z0.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C1011f implements java.lang.CharSequence {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.String f8132a;

    /* renamed from: b  reason: collision with root package name */
    public final java.util.List f8133b;

    /* renamed from: c  reason: collision with root package name */
    public final java.util.List f8134c;

    /* renamed from: d  reason: collision with root package name */
    public final java.util.List f8135d;

    static {
            y.s r0 = z0.y.f8233a
            return
    }

    public C1011f(java.lang.String r2, java.util.ArrayList r3, int r4) {
            r1 = this;
            r4 = r4 & 2
            s1.t r0 = s1.t.f7169d
            if (r4 == 0) goto L7
            r3 = r0
        L7:
            boolean r4 = r3.isEmpty()
            r0 = 0
            if (r4 == 0) goto Lf
            r3 = r0
        Lf:
            r1.<init>(r2, r3, r0, r0)
            return
    }

    public C1011f(java.lang.String r3, java.util.List r4, java.util.List r5, java.util.List r6) {
            r2 = this;
            r2.<init>()
            r2.f8132a = r3
            r2.f8133b = r4
            r2.f8134c = r5
            r2.f8135d = r6
            if (r5 == 0) goto L82
            z0.e r3 = new z0.e
            r3.<init>()
            int r4 = r5.size()
            r6 = 0
            r0 = 1
            if (r4 > r0) goto L1f
            java.util.List r3 = s1.l.d0(r5)
            goto L34
        L1f:
            java.lang.Object[] r4 = new java.lang.Object[r6]
            java.lang.Object[] r4 = r5.toArray(r4)
            java.lang.String r5 = "<this>"
            D1.i.e(r4, r5)
            int r5 = r4.length
            if (r5 <= r0) goto L30
            java.util.Arrays.sort(r4, r3)
        L30:
            java.util.List r3 = s1.k.q0(r4)
        L34:
            int r4 = r3.size()
            r5 = -1
        L39:
            if (r6 >= r4) goto L82
            java.lang.Object r0 = r3.get(r6)
            z0.d r0 = (z0.C1009d) r0
            int r1 = r0.f8129b
            if (r1 < r5) goto L7a
            java.lang.String r5 = r2.f8132a
            int r5 = r5.length()
            int r1 = r0.f8130c
            if (r1 > r5) goto L53
            int r6 = r6 + 1
            r5 = r1
            goto L39
        L53:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "ParagraphStyle range ["
            r3.<init>(r4)
            int r4 = r0.f8129b
            r3.append(r4)
            java.lang.String r4 = ", "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r4 = ") is out of boundary"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
        L7a:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "ParagraphStyle should not overlap"
            r3.<init>(r4)
            throw r3
        L82:
            return
    }

    public final java.util.List a() {
            r1 = this;
            java.util.List r0 = r1.f8133b
            if (r0 != 0) goto L6
            s1.t r0 = s1.t.f7169d
        L6:
            return r0
    }

    public final z0.C1011f b(int r6, int r7) {
            r5 = this;
            if (r6 > r7) goto L2e
            java.lang.String r0 = r5.f8132a
            if (r6 != 0) goto Ld
            int r1 = r0.length()
            if (r7 != r1) goto Ld
            return r5
        Ld:
            java.lang.String r0 = r0.substring(r6, r7)
            java.lang.String r1 = "this as java.lang.String…ing(startIndex, endIndex)"
            D1.i.d(r0, r1)
            z0.f r1 = new z0.f
            java.util.List r2 = r5.f8133b
            java.util.ArrayList r2 = z0.AbstractC1012g.a(r2, r6, r7)
            java.util.List r3 = r5.f8134c
            java.util.ArrayList r3 = z0.AbstractC1012g.a(r3, r6, r7)
            java.util.List r4 = r5.f8135d
            java.util.ArrayList r6 = z0.AbstractC1012g.a(r4, r6, r7)
            r1.<init>(r0, r2, r3, r6)
            return r1
        L2e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "start ("
            r0.<init>(r1)
            r0.append(r6)
            java.lang.String r6 = ") should be less or equal to end ("
            r0.append(r6)
            r0.append(r7)
            r6 = 41
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
    }

    @Override // java.lang.CharSequence
    public final char charAt(int r2) {
            r1 = this;
            java.lang.String r0 = r1.f8132a
            char r2 = r0.charAt(r2)
            return r2
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof z0.C1011f
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z0.f r5 = (z0.C1011f) r5
            java.lang.String r1 = r5.f8132a
            java.lang.String r3 = r4.f8132a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.util.List r1 = r4.f8133b
            java.util.List r3 = r5.f8133b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.util.List r1 = r4.f8134c
            java.util.List r3 = r5.f8134c
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.util.List r1 = r4.f8135d
            java.util.List r5 = r5.f8135d
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f8132a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            r1 = 0
            java.util.List r2 = r3.f8133b
            if (r2 == 0) goto L12
            int r2 = r2.hashCode()
            goto L13
        L12:
            r2 = r1
        L13:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.util.List r2 = r3.f8134c
            if (r2 == 0) goto L1f
            int r2 = r2.hashCode()
            goto L20
        L1f:
            r2 = r1
        L20:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.util.List r2 = r3.f8135d
            if (r2 == 0) goto L2b
            int r1 = r2.hashCode()
        L2b:
            int r0 = r0 + r1
            return r0
    }

    @Override // java.lang.CharSequence
    public final int length() {
            r1 = this;
            java.lang.String r0 = r1.f8132a
            int r0 = r0.length()
            return r0
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ /* synthetic */ java.lang.CharSequence subSequence(int r1, int r2) {
            r0 = this;
            z0.f r1 = r0.b(r1, r2)
            return r1
    }

    @Override // java.lang.CharSequence
    public final java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = r1.f8132a
            return r0
    }
}
