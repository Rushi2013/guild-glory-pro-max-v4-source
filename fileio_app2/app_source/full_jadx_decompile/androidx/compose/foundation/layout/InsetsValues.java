package androidx.compose.foundation.layout;
/* compiled from: WindowInsets.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0003H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/layout/InsetsValues;", "", "left", "", "top", "right", "bottom", "(IIII)V", "getBottom", "()I", "getLeft", "getRight", "getTop", "equals", "", "other", "hashCode", "toString", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InsetsValues {
    public static final int $stable = 0;
    private final int bottom;
    private final int left;
    private final int right;
    private final int top;

    static {
            return
    }

    public InsetsValues(int r1, int r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.left = r1
            r0.top = r2
            r0.right = r3
            r0.bottom = r4
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.InsetsValues
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r4.left
            androidx.compose.foundation.layout.InsetsValues r5 = (androidx.compose.foundation.layout.InsetsValues) r5
            int r3 = r5.left
            if (r1 != r3) goto L25
            int r1 = r4.top
            int r3 = r5.top
            if (r1 != r3) goto L25
            int r1 = r4.right
            int r3 = r5.right
            if (r1 != r3) goto L25
            int r1 = r4.bottom
            int r5 = r5.bottom
            if (r1 != r5) goto L25
            goto L26
        L25:
            r0 = r2
        L26:
            return r0
    }

    public final int getBottom() {
            r1 = this;
            int r0 = r1.bottom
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

    public final int getTop() {
            r1 = this;
            int r0 = r1.top
            return r0
    }

    public int hashCode() {
            r2 = this;
            int r0 = r2.left
            int r0 = r0 * 31
            int r1 = r2.top
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.right
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.bottom
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "InsetsValues(left="
            r0.<init>(r1)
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
