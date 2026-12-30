package K0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final float f1816a;

    public /* synthetic */ a(float r1) {
            r0 = this;
            r0.<init>()
            r0.f1816a = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof K0.a
            r1 = 0
            if (r0 != 0) goto L6
            goto L14
        L6:
            K0.a r3 = (K0.a) r3
            float r3 = r3.f1816a
            float r0 = r2.f1816a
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
            float r0 = r1.f1816a
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BaselineShift(multiplier="
            r0.<init>(r1)
            float r1 = r2.f1816a
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
