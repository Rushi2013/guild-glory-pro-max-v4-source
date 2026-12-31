package androidx.compose.ui.graphics.colorspace;
/* compiled from: WhitePoint.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006B'\b\u0012\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\r\u0010\u0017\u001a\u00020\u0018H\u0001¢\u0006\u0002\b\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/WhitePoint;", "", "x", "", "y", "z", "(FFF)V", "sum", "(FFFF)V", "(FF)V", "getX", "()F", "getY", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "toXyz", "", "toXyz$ui_graphics_release", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class WhitePoint {
    private final float x;
    private final float y;

    public WhitePoint(float r1, float r2) {
            r0 = this;
            r0.<init>()
            r0.x = r1
            r0.y = r2
            return
    }

    public WhitePoint(float r2, float r3, float r4) {
            r1 = this;
            float r0 = r2 + r3
            float r0 = r0 + r4
            r1.<init>(r2, r3, r4, r0)
            return
    }

    private WhitePoint(float r1, float r2, float r3, float r4) {
            r0 = this;
            float r1 = r1 / r4
            float r2 = r2 / r4
            r0.<init>(r1, r2)
            return
    }

    public static /* synthetic */ androidx.compose.ui.graphics.colorspace.WhitePoint copy$default(androidx.compose.ui.graphics.colorspace.WhitePoint r0, float r1, float r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            float r1 = r0.x
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            float r2 = r0.y
        Lc:
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = r0.copy(r1, r2)
            return r0
    }

    public final float component1() {
            r1 = this;
            float r0 = r1.x
            return r0
    }

    public final float component2() {
            r1 = this;
            float r0 = r1.y
            return r0
    }

    public final androidx.compose.ui.graphics.colorspace.WhitePoint copy(float r2, float r3) {
            r1 = this;
            androidx.compose.ui.graphics.colorspace.WhitePoint r0 = new androidx.compose.ui.graphics.colorspace.WhitePoint
            r0.<init>(r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.graphics.colorspace.WhitePoint
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.graphics.colorspace.WhitePoint r5 = (androidx.compose.ui.graphics.colorspace.WhitePoint) r5
            float r1 = r4.x
            float r3 = r5.x
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r4.y
            float r5 = r5.y
            int r5 = java.lang.Float.compare(r1, r5)
            if (r5 == 0) goto L22
            return r2
        L22:
            return r0
    }

    public final float getX() {
            r1 = this;
            float r0 = r1.x
            return r0
    }

    public final float getY() {
            r1 = this;
            float r0 = r1.y
            return r0
    }

    public int hashCode() {
            r2 = this;
            float r0 = r2.x
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.y
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "WhitePoint(x="
            r0.<init>(r1)
            float r1 = r2.x
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", y="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.y
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public final float[] toXyz$ui_graphics_release() {
            r5 = this;
            float r0 = r5.x
            float r1 = r5.y
            float r2 = r0 / r1
            r3 = 1065353216(0x3f800000, float:1.0)
            float r0 = r3 - r0
            float r0 = r0 - r1
            float r0 = r0 / r1
            r1 = 3
            float[] r1 = new float[r1]
            r4 = 0
            r1[r4] = r2
            r2 = 1
            r1[r2] = r3
            r2 = 2
            r1[r2] = r0
            return r1
    }
}
