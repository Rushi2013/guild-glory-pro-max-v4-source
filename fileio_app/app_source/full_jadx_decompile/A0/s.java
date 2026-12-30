package A0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    public final int f274a;

    /* renamed from: b  reason: collision with root package name */
    public final int f275b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f276c;

    public s(int r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f274a = r1
            r0.f275b = r2
            r0.f276c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof A0.s
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            A0.s r5 = (A0.s) r5
            int r1 = r5.f274a
            int r3 = r4.f274a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r1 = r4.f275b
            int r3 = r5.f275b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            boolean r1 = r4.f276c
            boolean r5 = r5.f276c
            if (r1 == r5) goto L21
            return r2
        L21:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f274a
            int r0 = java.lang.Integer.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f275b
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            boolean r1 = r3.f276c
            int r1 = java.lang.Boolean.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BidiRun(start="
            r0.<init>(r1)
            int r1 = r2.f274a
            r0.append(r1)
            java.lang.String r1 = ", end="
            r0.append(r1)
            int r1 = r2.f275b
            r0.append(r1)
            java.lang.String r1 = ", isRtl="
            r0.append(r1)
            boolean r1 = r2.f276c
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
