package A;
/* renamed from: A.q  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0020q {

    /* renamed from: a  reason: collision with root package name */
    public final K0.f f180a;

    /* renamed from: b  reason: collision with root package name */
    public final int f181b;

    /* renamed from: c  reason: collision with root package name */
    public final long f182c;

    public C0020q(K0.f r1, int r2, long r3) {
            r0 = this;
            r0.<init>()
            r0.f180a = r1
            r0.f181b = r2
            r0.f182c = r3
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof A.C0020q
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            A.q r8 = (A.C0020q) r8
            K0.f r1 = r8.f180a
            K0.f r3 = r7.f180a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r1 = r7.f181b
            int r3 = r8.f181b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            long r3 = r7.f182c
            long r5 = r8.f182c
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r8 == 0) goto L23
            return r2
        L23:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            K0.f r0 = r3.f180a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f181b
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            long r1 = r3.f182c
            int r1 = java.lang.Long.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnchorInfo(direction="
            r0.<init>(r1)
            K0.f r1 = r3.f180a
            r0.append(r1)
            java.lang.String r1 = ", offset="
            r0.append(r1)
            int r1 = r3.f181b
            r0.append(r1)
            java.lang.String r1 = ", selectableId="
            r0.append(r1)
            long r1 = r3.f182c
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
