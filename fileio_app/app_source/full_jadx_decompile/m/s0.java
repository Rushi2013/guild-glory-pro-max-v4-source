package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class s0 {

    /* renamed from: a  reason: collision with root package name */
    public final m.AbstractC0465o f4901a;

    /* renamed from: b  reason: collision with root package name */
    public final m.InterfaceC0472w f4902b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4903c;

    public s0(m.AbstractC0465o r1, m.InterfaceC0472w r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f4901a = r1
            r0.f4902b = r2
            r0.f4903c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof m.s0
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            m.s0 r5 = (m.s0) r5
            m.o r1 = r5.f4901a
            m.o r3 = r4.f4901a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            m.w r1 = r4.f4902b
            m.w r3 = r5.f4902b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            int r1 = r4.f4903c
            int r5 = r5.f4903c
            if (r1 != r5) goto L29
            return r0
        L29:
            return r2
    }

    public final int hashCode() {
            r2 = this;
            m.o r0 = r2.f4901a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            m.w r1 = r2.f4902b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r0 = r2.f4903c
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "VectorizedKeyframeSpecElementInfo(vectorValue="
            r0.<init>(r1)
            m.o r1 = r3.f4901a
            r0.append(r1)
            java.lang.String r1 = ", easing="
            r0.append(r1)
            m.w r1 = r3.f4902b
            r0.append(r1)
            java.lang.String r1 = ", arcMode="
            r0.append(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "ArcMode(value="
            r1.<init>(r2)
            int r2 = r3.f4903c
            r1.append(r2)
            r2 = 41
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
