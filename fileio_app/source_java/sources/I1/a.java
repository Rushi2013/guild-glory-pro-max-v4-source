package I1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final float f1768a;

    /* renamed from: b  reason: collision with root package name */
    public final float f1769b;

    public a(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.f1768a = r1
            r0.f1769b = r2
            return
    }

    public static boolean b(java.lang.Float r0, java.lang.Float r1) {
            float r0 = r0.floatValue()
            float r1 = r1.floatValue()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto Le
            r0 = 1
            goto Lf
        Le:
            r0 = 0
        Lf:
            return r0
    }

    public final boolean a() {
            r2 = this;
            float r0 = r2.f1768a
            float r1 = r2.f1769b
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof I1.a
            if (r0 == 0) goto L27
            boolean r0 = r2.a()
            if (r0 == 0) goto L13
            r0 = r3
            I1.a r0 = (I1.a) r0
            boolean r0 = r0.a()
            if (r0 != 0) goto L25
        L13:
            I1.a r3 = (I1.a) r3
            float r0 = r3.f1768a
            float r1 = r2.f1768a
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L27
            float r0 = r2.f1769b
            float r3 = r3.f1769b
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 != 0) goto L27
        L25:
            r3 = 1
            goto L28
        L27:
            r3 = 0
        L28:
            return r3
    }

    public final int hashCode() {
            r2 = this;
            boolean r0 = r2.a()
            if (r0 == 0) goto L8
            r0 = -1
            goto L17
        L8:
            float r0 = r2.f1768a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.f1769b
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
        L17:
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            float r1 = r2.f1768a
            r0.append(r1)
            java.lang.String r1 = ".."
            r0.append(r1)
            float r1 = r2.f1769b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
