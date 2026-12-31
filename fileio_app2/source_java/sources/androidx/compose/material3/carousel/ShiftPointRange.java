package androidx.compose.material3.carousel;
/* compiled from: Strategy.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Landroidx/compose/material3/carousel/ShiftPointRange;", "", "fromStepIndex", "", "toStepIndex", "steppedInterpolation", "", "(IIF)V", "getFromStepIndex", "()I", "getSteppedInterpolation", "()F", "getToStepIndex", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ShiftPointRange {
    private final int fromStepIndex;
    private final float steppedInterpolation;
    private final int toStepIndex;

    public ShiftPointRange(int r1, int r2, float r3) {
            r0 = this;
            r0.<init>()
            r0.fromStepIndex = r1
            r0.toStepIndex = r2
            r0.steppedInterpolation = r3
            return
    }

    public static /* synthetic */ androidx.compose.material3.carousel.ShiftPointRange copy$default(androidx.compose.material3.carousel.ShiftPointRange r0, int r1, int r2, float r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            int r1 = r0.fromStepIndex
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            int r2 = r0.toStepIndex
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            float r3 = r0.steppedInterpolation
        L12:
            androidx.compose.material3.carousel.ShiftPointRange r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final int component1() {
            r1 = this;
            int r0 = r1.fromStepIndex
            return r0
    }

    public final int component2() {
            r1 = this;
            int r0 = r1.toStepIndex
            return r0
    }

    public final float component3() {
            r1 = this;
            float r0 = r1.steppedInterpolation
            return r0
    }

    public final androidx.compose.material3.carousel.ShiftPointRange copy(int r2, int r3, float r4) {
            r1 = this;
            androidx.compose.material3.carousel.ShiftPointRange r0 = new androidx.compose.material3.carousel.ShiftPointRange
            r0.<init>(r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.material3.carousel.ShiftPointRange
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.material3.carousel.ShiftPointRange r5 = (androidx.compose.material3.carousel.ShiftPointRange) r5
            int r1 = r4.fromStepIndex
            int r3 = r5.fromStepIndex
            if (r1 == r3) goto L13
            return r2
        L13:
            int r1 = r4.toStepIndex
            int r3 = r5.toStepIndex
            if (r1 == r3) goto L1a
            return r2
        L1a:
            float r1 = r4.steppedInterpolation
            float r5 = r5.steppedInterpolation
            int r5 = java.lang.Float.compare(r1, r5)
            if (r5 == 0) goto L25
            return r2
        L25:
            return r0
    }

    public final int getFromStepIndex() {
            r1 = this;
            int r0 = r1.fromStepIndex
            return r0
    }

    public final float getSteppedInterpolation() {
            r1 = this;
            float r0 = r1.steppedInterpolation
            return r0
    }

    public final int getToStepIndex() {
            r1 = this;
            int r0 = r1.toStepIndex
            return r0
    }

    public int hashCode() {
            r2 = this;
            int r0 = r2.fromStepIndex
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            int r1 = r2.toStepIndex
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.steppedInterpolation
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ShiftPointRange(fromStepIndex="
            r0.<init>(r1)
            int r1 = r2.fromStepIndex
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", toStepIndex="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.toStepIndex
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", steppedInterpolation="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.steppedInterpolation
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
