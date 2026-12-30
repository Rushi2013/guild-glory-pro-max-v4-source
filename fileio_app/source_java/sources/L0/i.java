package L0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class i {

    /* renamed from: e  reason: collision with root package name */
    public static final L0.i f1911e = null;

    /* renamed from: a  reason: collision with root package name */
    public final int f1912a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1913b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1914c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1915d;

    static {
            L0.i r0 = new L0.i
            r1 = 0
            r0.<init>(r1, r1, r1, r1)
            L0.i.f1911e = r0
            return
    }

    public i(int r1, int r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f1912a = r1
            r0.f1913b = r2
            r0.f1914c = r3
            r0.f1915d = r4
            return
    }

    public final int a() {
            r2 = this;
            int r0 = r2.f1915d
            int r1 = r2.f1913b
            int r0 = r0 - r1
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof L0.i
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            L0.i r5 = (L0.i) r5
            int r1 = r5.f1912a
            int r3 = r4.f1912a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r1 = r4.f1913b
            int r3 = r5.f1913b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            int r1 = r4.f1914c
            int r3 = r5.f1914c
            if (r1 == r3) goto L21
            return r2
        L21:
            int r1 = r4.f1915d
            int r5 = r5.f1915d
            if (r1 == r5) goto L28
            return r2
        L28:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f1912a
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f1913b
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            int r2 = r3.f1914c
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            int r1 = r3.f1915d
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IntRect.fromLTRB("
            r0.<init>(r1)
            int r1 = r3.f1912a
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            int r2 = r3.f1913b
            r0.append(r2)
            r0.append(r1)
            int r2 = r3.f1914c
            r0.append(r2)
            r0.append(r1)
            int r1 = r3.f1915d
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
