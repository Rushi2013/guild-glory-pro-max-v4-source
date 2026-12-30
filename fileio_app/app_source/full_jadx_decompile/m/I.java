package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class I {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.Float f4672a;

    /* renamed from: b  reason: collision with root package name */
    public m.InterfaceC0472w f4673b;

    /* renamed from: c  reason: collision with root package name */
    public int f4674c;

    public I(java.lang.Float r1, m.InterfaceC0472w r2) {
            r0 = this;
            r0.<init>()
            r0.f4672a = r1
            r0.f4673b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof m.I
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            m.I r5 = (m.I) r5
            java.lang.Float r1 = r5.f4672a
            java.lang.Float r3 = r4.f4672a
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L27
            m.w r1 = r5.f4673b
            m.w r3 = r4.f4673b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 == 0) goto L27
            int r5 = r5.f4674c
            int r1 = r4.f4674c
            if (r5 != r1) goto L27
            goto L28
        L27:
            r0 = r2
        L28:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.Float r0 = r3.f4672a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            int r2 = r3.f4674c
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            m.w r1 = r3.f4673b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }
}
