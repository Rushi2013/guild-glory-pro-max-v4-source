package androidx.compose.material.ripple;
/* compiled from: RippleTheme.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0014"}, d2 = {"Landroidx/compose/material/ripple/RippleAlpha;", "", "draggedAlpha", "", "focusedAlpha", "hoveredAlpha", "pressedAlpha", "(FFFF)V", "getDraggedAlpha", "()F", "getFocusedAlpha", "getHoveredAlpha", "getPressedAlpha", "equals", "", "other", "hashCode", "", "toString", "", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RippleAlpha {
    public static final int $stable = 0;
    private final float draggedAlpha;
    private final float focusedAlpha;
    private final float hoveredAlpha;
    private final float pressedAlpha;

    static {
            return
    }

    public RippleAlpha(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.draggedAlpha = r1
            r0.focusedAlpha = r2
            r0.hoveredAlpha = r3
            r0.pressedAlpha = r4
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.material.ripple.RippleAlpha
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            float r1 = r4.draggedAlpha
            androidx.compose.material.ripple.RippleAlpha r5 = (androidx.compose.material.ripple.RippleAlpha) r5
            float r3 = r5.draggedAlpha
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L2d
            float r1 = r4.focusedAlpha
            float r3 = r5.focusedAlpha
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L2d
            float r1 = r4.hoveredAlpha
            float r3 = r5.hoveredAlpha
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L2d
            float r1 = r4.pressedAlpha
            float r5 = r5.pressedAlpha
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 != 0) goto L2d
            return r0
        L2d:
            return r2
    }

    public final float getDraggedAlpha() {
            r1 = this;
            float r0 = r1.draggedAlpha
            return r0
    }

    public final float getFocusedAlpha() {
            r1 = this;
            float r0 = r1.focusedAlpha
            return r0
    }

    public final float getHoveredAlpha() {
            r1 = this;
            float r0 = r1.hoveredAlpha
            return r0
    }

    public final float getPressedAlpha() {
            r1 = this;
            float r0 = r1.pressedAlpha
            return r0
    }

    public int hashCode() {
            r2 = this;
            float r0 = r2.draggedAlpha
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.focusedAlpha
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.hoveredAlpha
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.pressedAlpha
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RippleAlpha(draggedAlpha="
            r0.<init>(r1)
            float r1 = r2.draggedAlpha
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", focusedAlpha="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.focusedAlpha
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", hoveredAlpha="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.hoveredAlpha
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", pressedAlpha="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.pressedAlpha
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
