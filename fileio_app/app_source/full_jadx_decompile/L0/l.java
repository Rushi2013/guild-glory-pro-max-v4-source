package L0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class l implements M0.a {

    /* renamed from: a  reason: collision with root package name */
    public final float f1920a;

    public l(float r1) {
            r0 = this;
            r0.<init>()
            r0.f1920a = r1
            return
    }

    @Override // M0.a
    public final float a(float r2) {
            r1 = this;
            float r0 = r1.f1920a
            float r2 = r2 / r0
            return r2
    }

    @Override // M0.a
    public final float b(float r2) {
            r1 = this;
            float r0 = r1.f1920a
            float r2 = r2 * r0
            return r2
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof L0.l
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            L0.l r4 = (L0.l) r4
            float r1 = r3.f1920a
            float r4 = r4.f1920a
            int r4 = java.lang.Float.compare(r1, r4)
            if (r4 == 0) goto L17
            return r2
        L17:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f1920a
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LinearFontScaleConverter(fontScale="
            r0.<init>(r1)
            float r1 = r3.f1920a
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.f(r0, r1, r2)
            return r0
    }
}
