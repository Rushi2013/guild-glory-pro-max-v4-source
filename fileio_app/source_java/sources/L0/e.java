package L0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e implements java.lang.Comparable {

    /* renamed from: d  reason: collision with root package name */
    public final float f1907d;

    public /* synthetic */ e(float r1) {
            r0 = this;
            r0.<init>()
            r0.f1907d = r1
            return
    }

    public static final boolean a(float r0, float r1) {
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 != 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public static java.lang.String b(float r1) {
            boolean r0 = java.lang.Float.isNaN(r1)
            if (r0 == 0) goto L9
            java.lang.String r1 = "Dp.Unspecified"
            goto L1a
        L9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = ".dp"
            r0.append(r1)
            java.lang.String r1 = r0.toString()
        L1a:
            return r1
    }

    @Override // java.lang.Comparable
    public final int compareTo(java.lang.Object r2) {
            r1 = this;
            L0.e r2 = (L0.e) r2
            float r2 = r2.f1907d
            float r0 = r1.f1907d
            int r2 = java.lang.Float.compare(r0, r2)
            return r2
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof L0.e
            r1 = 0
            if (r0 != 0) goto L6
            goto L14
        L6:
            L0.e r3 = (L0.e) r3
            float r3 = r3.f1907d
            float r0 = r2.f1907d
            int r3 = java.lang.Float.compare(r0, r3)
            if (r3 == 0) goto L13
            goto L14
        L13:
            r1 = 1
        L14:
            return r1
    }

    public final int hashCode() {
            r1 = this;
            float r0 = r1.f1907d
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            float r0 = r1.f1907d
            java.lang.String r0 = b(r0)
            return r0
    }
}
