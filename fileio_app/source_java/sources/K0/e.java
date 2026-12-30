package K0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e {

    /* renamed from: c  reason: collision with root package name */
    public static final K0.e f1823c = null;

    /* renamed from: a  reason: collision with root package name */
    public final float f1824a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1825b;

    static {
            K0.e r0 = new K0.e
            float r1 = K0.d.f1821b
            r2 = 17
            r0.<init>(r1, r2)
            K0.e.f1823c = r0
            return
    }

    public e(float r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f1824a = r1
            r0.f1825b = r2
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof K0.e
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            K0.e r5 = (K0.e) r5
            float r1 = r5.f1824a
            float r3 = K0.d.f1820a
            float r3 = r4.f1824a
            int r1 = java.lang.Float.compare(r3, r1)
            if (r1 != 0) goto L1f
            int r1 = r4.f1825b
            int r5 = r5.f1825b
            if (r1 != r5) goto L1f
            return r0
        L1f:
            return r2
    }

    public final int hashCode() {
            r2 = this;
            float r0 = K0.d.f1820a
            float r0 = r2.f1824a
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            int r1 = r2.f1825b
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LineHeightStyle(alignment="
            r0.<init>(r1)
            float r1 = r5.f1824a
            r2 = 0
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 41
            if (r2 != 0) goto L15
            float r1 = K0.d.f1820a
            java.lang.String r1 = "LineHeightStyle.Alignment.Top"
            goto L41
        L15:
            float r2 = K0.d.f1820a
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 != 0) goto L1e
            java.lang.String r1 = "LineHeightStyle.Alignment.Center"
            goto L41
        L1e:
            float r2 = K0.d.f1821b
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 != 0) goto L27
            java.lang.String r1 = "LineHeightStyle.Alignment.Proportional"
            goto L41
        L27:
            float r2 = K0.d.f1822c
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 != 0) goto L30
            java.lang.String r1 = "LineHeightStyle.Alignment.Bottom"
            goto L41
        L30:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "LineHeightStyle.Alignment(topPercentage = "
            r2.<init>(r4)
            r2.append(r1)
            r2.append(r3)
            java.lang.String r1 = r2.toString()
        L41:
            r0.append(r1)
            java.lang.String r1 = ", trim="
            r0.append(r1)
            r1 = 1
            int r2 = r5.f1825b
            if (r2 != r1) goto L51
            java.lang.String r1 = "LineHeightStyle.Trim.FirstLineTop"
            goto L66
        L51:
            r1 = 16
            if (r2 != r1) goto L58
            java.lang.String r1 = "LineHeightStyle.Trim.LastLineBottom"
            goto L66
        L58:
            r1 = 17
            if (r2 != r1) goto L5f
            java.lang.String r1 = "LineHeightStyle.Trim.Both"
            goto L66
        L5f:
            if (r2 != 0) goto L64
            java.lang.String r1 = "LineHeightStyle.Trim.None"
            goto L66
        L64:
            java.lang.String r1 = "Invalid"
        L66:
            r0.append(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
