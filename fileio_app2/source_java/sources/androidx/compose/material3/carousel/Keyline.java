package androidx.compose.material3.carousel;
/* compiled from: KeylineList.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003JO\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006 "}, d2 = {"Landroidx/compose/material3/carousel/Keyline;", "", "size", "", "offset", "unadjustedOffset", "isFocal", "", "isAnchor", "isPivot", "cutoff", "(FFFZZZF)V", "getCutoff", "()F", "()Z", "getOffset", "getSize", "getUnadjustedOffset", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Keyline {
    public static final int $stable = 0;
    private final float cutoff;
    private final boolean isAnchor;
    private final boolean isFocal;
    private final boolean isPivot;
    private final float offset;
    private final float size;
    private final float unadjustedOffset;

    static {
            return
    }

    public Keyline(float r1, float r2, float r3, boolean r4, boolean r5, boolean r6, float r7) {
            r0 = this;
            r0.<init>()
            r0.size = r1
            r0.offset = r2
            r0.unadjustedOffset = r3
            r0.isFocal = r4
            r0.isAnchor = r5
            r0.isPivot = r6
            r0.cutoff = r7
            return
    }

    public static /* synthetic */ androidx.compose.material3.carousel.Keyline copy$default(androidx.compose.material3.carousel.Keyline r5, float r6, float r7, float r8, boolean r9, boolean r10, boolean r11, float r12, int r13, java.lang.Object r14) {
            r14 = r13 & 1
            if (r14 == 0) goto L6
            float r6 = r5.size
        L6:
            r14 = r13 & 2
            if (r14 == 0) goto Lc
            float r7 = r5.offset
        Lc:
            r14 = r7
            r7 = r13 & 4
            if (r7 == 0) goto L13
            float r8 = r5.unadjustedOffset
        L13:
            r0 = r8
            r7 = r13 & 8
            if (r7 == 0) goto L1a
            boolean r9 = r5.isFocal
        L1a:
            r1 = r9
            r7 = r13 & 16
            if (r7 == 0) goto L21
            boolean r10 = r5.isAnchor
        L21:
            r2 = r10
            r7 = r13 & 32
            if (r7 == 0) goto L28
            boolean r11 = r5.isPivot
        L28:
            r3 = r11
            r7 = r13 & 64
            if (r7 == 0) goto L2f
            float r12 = r5.cutoff
        L2f:
            r4 = r12
            r7 = r5
            r8 = r6
            r9 = r14
            r10 = r0
            r11 = r1
            r12 = r2
            r13 = r3
            r14 = r4
            androidx.compose.material3.carousel.Keyline r5 = r7.copy(r8, r9, r10, r11, r12, r13, r14)
            return r5
    }

    public final float component1() {
            r1 = this;
            float r0 = r1.size
            return r0
    }

    public final float component2() {
            r1 = this;
            float r0 = r1.offset
            return r0
    }

    public final float component3() {
            r1 = this;
            float r0 = r1.unadjustedOffset
            return r0
    }

    public final boolean component4() {
            r1 = this;
            boolean r0 = r1.isFocal
            return r0
    }

    public final boolean component5() {
            r1 = this;
            boolean r0 = r1.isAnchor
            return r0
    }

    public final boolean component6() {
            r1 = this;
            boolean r0 = r1.isPivot
            return r0
    }

    public final float component7() {
            r1 = this;
            float r0 = r1.cutoff
            return r0
    }

    public final androidx.compose.material3.carousel.Keyline copy(float r10, float r11, float r12, boolean r13, boolean r14, boolean r15, float r16) {
            r9 = this;
            androidx.compose.material3.carousel.Keyline r8 = new androidx.compose.material3.carousel.Keyline
            r0 = r8
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.material3.carousel.Keyline
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.material3.carousel.Keyline r5 = (androidx.compose.material3.carousel.Keyline) r5
            float r1 = r4.size
            float r3 = r5.size
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r4.offset
            float r3 = r5.offset
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L22
            return r2
        L22:
            float r1 = r4.unadjustedOffset
            float r3 = r5.unadjustedOffset
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L2d
            return r2
        L2d:
            boolean r1 = r4.isFocal
            boolean r3 = r5.isFocal
            if (r1 == r3) goto L34
            return r2
        L34:
            boolean r1 = r4.isAnchor
            boolean r3 = r5.isAnchor
            if (r1 == r3) goto L3b
            return r2
        L3b:
            boolean r1 = r4.isPivot
            boolean r3 = r5.isPivot
            if (r1 == r3) goto L42
            return r2
        L42:
            float r1 = r4.cutoff
            float r5 = r5.cutoff
            int r5 = java.lang.Float.compare(r1, r5)
            if (r5 == 0) goto L4d
            return r2
        L4d:
            return r0
    }

    public final float getCutoff() {
            r1 = this;
            float r0 = r1.cutoff
            return r0
    }

    public final float getOffset() {
            r1 = this;
            float r0 = r1.offset
            return r0
    }

    public final float getSize() {
            r1 = this;
            float r0 = r1.size
            return r0
    }

    public final float getUnadjustedOffset() {
            r1 = this;
            float r0 = r1.unadjustedOffset
            return r0
    }

    public int hashCode() {
            r2 = this;
            float r0 = r2.size
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.offset
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.unadjustedOffset
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.isFocal
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.isAnchor
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.isPivot
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.cutoff
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public final boolean isAnchor() {
            r1 = this;
            boolean r0 = r1.isAnchor
            return r0
    }

    public final boolean isFocal() {
            r1 = this;
            boolean r0 = r1.isFocal
            return r0
    }

    public final boolean isPivot() {
            r1 = this;
            boolean r0 = r1.isPivot
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Keyline(size="
            r0.<init>(r1)
            float r1 = r2.size
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", offset="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.offset
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", unadjustedOffset="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.unadjustedOffset
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", isFocal="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.isFocal
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", isAnchor="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.isAnchor
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", isPivot="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.isPivot
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", cutoff="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.cutoff
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
