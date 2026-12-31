package androidx.compose.foundation.layout;
/* compiled from: FlowLayout.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/layout/FlowLayoutData;", "", "fillCrossAxisFraction", "", "(F)V", "getFillCrossAxisFraction", "()F", "setFillCrossAxisFraction", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FlowLayoutData {
    public static final int $stable = 8;
    private float fillCrossAxisFraction;

    static {
            return
    }

    public FlowLayoutData(float r1) {
            r0 = this;
            r0.<init>()
            r0.fillCrossAxisFraction = r1
            return
    }

    public static /* synthetic */ androidx.compose.foundation.layout.FlowLayoutData copy$default(androidx.compose.foundation.layout.FlowLayoutData r0, float r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            float r1 = r0.fillCrossAxisFraction
        L6:
            androidx.compose.foundation.layout.FlowLayoutData r0 = r0.copy(r1)
            return r0
    }

    public final float component1() {
            r1 = this;
            float r0 = r1.fillCrossAxisFraction
            return r0
    }

    public final androidx.compose.foundation.layout.FlowLayoutData copy(float r2) {
            r1 = this;
            androidx.compose.foundation.layout.FlowLayoutData r0 = new androidx.compose.foundation.layout.FlowLayoutData
            r0.<init>(r2)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof androidx.compose.foundation.layout.FlowLayoutData
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.layout.FlowLayoutData r4 = (androidx.compose.foundation.layout.FlowLayoutData) r4
            float r1 = r3.fillCrossAxisFraction
            float r4 = r4.fillCrossAxisFraction
            int r4 = java.lang.Float.compare(r1, r4)
            if (r4 == 0) goto L17
            return r2
        L17:
            return r0
    }

    public final float getFillCrossAxisFraction() {
            r1 = this;
            float r0 = r1.fillCrossAxisFraction
            return r0
    }

    public int hashCode() {
            r1 = this;
            float r0 = r1.fillCrossAxisFraction
            int r0 = java.lang.Float.hashCode(r0)
            return r0
    }

    public final void setFillCrossAxisFraction(float r1) {
            r0 = this;
            r0.fillCrossAxisFraction = r1
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "FlowLayoutData(fillCrossAxisFraction="
            r0.<init>(r1)
            float r1 = r2.fillCrossAxisFraction
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
