package androidx.compose.ui.text.android.animation;
/* compiled from: SegmentBreaker.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/text/android/animation/Segment;", "", "startOffset", "", "endOffset", "left", "top", "right", "bottom", "(IIIIII)V", "getBottom", "()I", "getEndOffset", "getLeft", "getRight", "getStartOffset", "getTop", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Segment {
    public static final int $stable = 0;
    private final int bottom;
    private final int endOffset;
    private final int left;
    private final int right;
    private final int startOffset;
    private final int top;

    static {
            return
    }

    public Segment(int r1, int r2, int r3, int r4, int r5, int r6) {
            r0 = this;
            r0.<init>()
            r0.startOffset = r1
            r0.endOffset = r2
            r0.left = r3
            r0.top = r4
            r0.right = r5
            r0.bottom = r6
            return
    }

    public static /* synthetic */ androidx.compose.ui.text.android.animation.Segment copy$default(androidx.compose.ui.text.android.animation.Segment r4, int r5, int r6, int r7, int r8, int r9, int r10, int r11, java.lang.Object r12) {
            r12 = r11 & 1
            if (r12 == 0) goto L6
            int r5 = r4.startOffset
        L6:
            r12 = r11 & 2
            if (r12 == 0) goto Lc
            int r6 = r4.endOffset
        Lc:
            r12 = r6
            r6 = r11 & 4
            if (r6 == 0) goto L13
            int r7 = r4.left
        L13:
            r0 = r7
            r6 = r11 & 8
            if (r6 == 0) goto L1a
            int r8 = r4.top
        L1a:
            r1 = r8
            r6 = r11 & 16
            if (r6 == 0) goto L21
            int r9 = r4.right
        L21:
            r2 = r9
            r6 = r11 & 32
            if (r6 == 0) goto L28
            int r10 = r4.bottom
        L28:
            r3 = r10
            r6 = r4
            r7 = r5
            r8 = r12
            r9 = r0
            r10 = r1
            r11 = r2
            r12 = r3
            androidx.compose.ui.text.android.animation.Segment r4 = r6.copy(r7, r8, r9, r10, r11, r12)
            return r4
    }

    public final int component1() {
            r1 = this;
            int r0 = r1.startOffset
            return r0
    }

    public final int component2() {
            r1 = this;
            int r0 = r1.endOffset
            return r0
    }

    public final int component3() {
            r1 = this;
            int r0 = r1.left
            return r0
    }

    public final int component4() {
            r1 = this;
            int r0 = r1.top
            return r0
    }

    public final int component5() {
            r1 = this;
            int r0 = r1.right
            return r0
    }

    public final int component6() {
            r1 = this;
            int r0 = r1.bottom
            return r0
    }

    public final androidx.compose.ui.text.android.animation.Segment copy(int r9, int r10, int r11, int r12, int r13, int r14) {
            r8 = this;
            androidx.compose.ui.text.android.animation.Segment r7 = new androidx.compose.ui.text.android.animation.Segment
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r7
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.text.android.animation.Segment
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.text.android.animation.Segment r5 = (androidx.compose.ui.text.android.animation.Segment) r5
            int r1 = r4.startOffset
            int r3 = r5.startOffset
            if (r1 == r3) goto L13
            return r2
        L13:
            int r1 = r4.endOffset
            int r3 = r5.endOffset
            if (r1 == r3) goto L1a
            return r2
        L1a:
            int r1 = r4.left
            int r3 = r5.left
            if (r1 == r3) goto L21
            return r2
        L21:
            int r1 = r4.top
            int r3 = r5.top
            if (r1 == r3) goto L28
            return r2
        L28:
            int r1 = r4.right
            int r3 = r5.right
            if (r1 == r3) goto L2f
            return r2
        L2f:
            int r1 = r4.bottom
            int r5 = r5.bottom
            if (r1 == r5) goto L36
            return r2
        L36:
            return r0
    }

    public final int getBottom() {
            r1 = this;
            int r0 = r1.bottom
            return r0
    }

    public final int getEndOffset() {
            r1 = this;
            int r0 = r1.endOffset
            return r0
    }

    public final int getLeft() {
            r1 = this;
            int r0 = r1.left
            return r0
    }

    public final int getRight() {
            r1 = this;
            int r0 = r1.right
            return r0
    }

    public final int getStartOffset() {
            r1 = this;
            int r0 = r1.startOffset
            return r0
    }

    public final int getTop() {
            r1 = this;
            int r0 = r1.top
            return r0
    }

    public int hashCode() {
            r2 = this;
            int r0 = r2.startOffset
            int r0 = java.lang.Integer.hashCode(r0)
            int r0 = r0 * 31
            int r1 = r2.endOffset
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.left
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.top
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.right
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.bottom
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Segment(startOffset="
            r0.<init>(r1)
            int r1 = r2.startOffset
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", endOffset="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.endOffset
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", left="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.left
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", top="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.top
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", right="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.right
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", bottom="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.bottom
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
