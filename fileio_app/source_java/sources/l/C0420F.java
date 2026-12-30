package l;
/* renamed from: l.F  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0420F {

    /* renamed from: a  reason: collision with root package name */
    public final float f4538a;

    /* renamed from: b  reason: collision with root package name */
    public final m.InterfaceC0474y f4539b;

    public C0420F(float r1, m.InterfaceC0474y r2) {
            r0 = this;
            r0.<init>()
            r0.f4538a = r1
            r0.f4539b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof l.C0420F
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            l.F r5 = (l.C0420F) r5
            float r1 = r5.f4538a
            float r3 = r4.f4538a
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 == 0) goto L17
            return r2
        L17:
            m.y r1 = r4.f4539b
            m.y r5 = r5.f4539b
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            float r0 = r2.f4538a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            m.y r1 = r2.f4539b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Fade(alpha="
            r0.<init>(r1)
            float r1 = r2.f4538a
            r0.append(r1)
            java.lang.String r1 = ", animationSpec="
            r0.append(r1)
            m.y r1 = r2.f4539b
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
