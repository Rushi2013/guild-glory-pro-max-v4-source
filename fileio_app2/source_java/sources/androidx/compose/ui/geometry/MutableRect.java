package androidx.compose.ui.geometry;
/* compiled from: MutableRect.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u001b\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b \u0010!J(\u0010\"\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0007J&\u0010$\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003J\b\u0010%\u001a\u00020&H\u0016R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\u00038Æ\u0002¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\t\"\u0004\b\u0012\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0015\u001a\u00020\u00168Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u000bR\u0012\u0010\u001b\u001a\u00020\u00038Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001c\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006'"}, d2 = {"Landroidx/compose/ui/geometry/MutableRect;", "", "left", "", "top", "right", "bottom", "(FFFF)V", "getBottom", "()F", "setBottom", "(F)V", "height", "getHeight", "isEmpty", "", "()Z", "getLeft", "setLeft", "getRight", "setRight", "size", "Landroidx/compose/ui/geometry/Size;", "getSize-NH-jbRc", "()J", "getTop", "setTop", "width", "getWidth", "contains", "offset", "Landroidx/compose/ui/geometry/Offset;", "contains-k-4lQ0M", "(J)Z", "intersect", "", "set", "toString", "", "ui-geometry_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MutableRect {
    public static final int $stable = 8;
    private float bottom;
    private float left;
    private float right;
    private float top;

    static {
            return
    }

    public MutableRect(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.left = r1
            r0.top = r2
            r0.right = r3
            r0.bottom = r4
            return
    }

    /* renamed from: contains-k-4lQ0M  reason: not valid java name */
    public final boolean m3586containsk4lQ0M(long r3) {
            r2 = this;
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r1 = r2.left
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L2a
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r1 = r2.right
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L2a
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            float r1 = r2.top
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L2a
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            float r4 = r2.bottom
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L2a
            r3 = 1
            goto L2b
        L2a:
            r3 = 0
        L2b:
            return r3
    }

    public final float getBottom() {
            r1 = this;
            float r0 = r1.bottom
            return r0
    }

    public final float getHeight() {
            r2 = this;
            float r0 = r2.getBottom()
            float r1 = r2.getTop()
            float r0 = r0 - r1
            return r0
    }

    public final float getLeft() {
            r1 = this;
            float r0 = r1.left
            return r0
    }

    public final float getRight() {
            r1 = this;
            float r0 = r1.right
            return r0
    }

    /* renamed from: getSize-NH-jbRc  reason: not valid java name */
    public final long m3587getSizeNHjbRc() {
            r3 = this;
            float r0 = r3.getRight()
            float r1 = r3.getLeft()
            float r0 = r0 - r1
            float r1 = r3.getBottom()
            float r2 = r3.getTop()
            float r1 = r1 - r2
            long r0 = androidx.compose.ui.geometry.SizeKt.Size(r0, r1)
            return r0
    }

    public final float getTop() {
            r1 = this;
            float r0 = r1.top
            return r0
    }

    public final float getWidth() {
            r2 = this;
            float r0 = r2.getRight()
            float r1 = r2.getLeft()
            float r0 = r0 - r1
            return r0
    }

    public final void intersect(float r2, float r3, float r4, float r5) {
            r1 = this;
            float r0 = r1.left
            float r2 = java.lang.Math.max(r2, r0)
            r1.left = r2
            float r2 = r1.top
            float r2 = java.lang.Math.max(r3, r2)
            r1.top = r2
            float r2 = r1.right
            float r2 = java.lang.Math.min(r4, r2)
            r1.right = r2
            float r2 = r1.bottom
            float r2 = java.lang.Math.min(r5, r2)
            r1.bottom = r2
            return
    }

    public final boolean isEmpty() {
            r2 = this;
            float r0 = r2.left
            float r1 = r2.right
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L13
            float r0 = r2.top
            float r1 = r2.bottom
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L11
            goto L13
        L11:
            r0 = 0
            goto L14
        L13:
            r0 = 1
        L14:
            return r0
    }

    public final void set(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.left = r1
            r0.top = r2
            r0.right = r3
            r0.bottom = r4
            return
    }

    public final void setBottom(float r1) {
            r0 = this;
            r0.bottom = r1
            return
    }

    public final void setLeft(float r1) {
            r0 = this;
            r0.left = r1
            return
    }

    public final void setRight(float r1) {
            r0 = this;
            r0.right = r1
            return
    }

    public final void setTop(float r1) {
            r0 = this;
            r0.top = r1
            return
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MutableRect("
            r0.<init>(r1)
            float r1 = r4.left
            r2 = 1
            java.lang.String r1 = androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(r1, r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r0 = r0.append(r1)
            float r3 = r4.top
            java.lang.String r3 = androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(r3, r2)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.StringBuilder r0 = r0.append(r1)
            float r3 = r4.right
            java.lang.String r3 = androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(r3, r2)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r4.bottom
            java.lang.String r1 = androidx.compose.ui.geometry.GeometryUtilsKt.toStringAsFixed(r1, r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
