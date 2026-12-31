package androidx.compose.ui.unit;
/* compiled from: IntRect.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\b\u0018\u0000 P2\u00020\u0001:\u0001PB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\u0018\u0010<\u001a\u00020\u001e2\u0006\u0010=\u001a\u00020\rø\u0001\u0000¢\u0006\u0004\b>\u0010?J1\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0010\u0010A\u001a\u00020\u00002\u0006\u0010B\u001a\u00020\u0003H\u0007J\u0013\u0010C\u001a\u00020\u001e2\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010E\u001a\u00020\u0003HÖ\u0001J\u0010\u0010F\u001a\u00020\u00002\u0006\u0010B\u001a\u00020\u0003H\u0007J\u0010\u0010G\u001a\u00020\u00002\u0006\u0010D\u001a\u00020\u0000H\u0007J\u000e\u0010H\u001a\u00020\u001e2\u0006\u0010D\u001a\u00020\u0000J\b\u0010I\u001a\u00020JH\u0016J\u001a\u0010K\u001a\u00020\u00002\u0006\u0010=\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\bL\u0010MJ\u0018\u0010K\u001a\u00020\u00002\u0006\u0010N\u001a\u00020\u00032\u0006\u0010O\u001a\u00020\u0003H\u0007R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0018\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u001a\u0010\u001a\u001a\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\t\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u001d\u001a\u00020\u001e8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010\t\u001a\u0004\b\u001d\u0010 R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b!\u0010\t\u001a\u0004\b\"\u0010\u000bR\u0011\u0010#\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b$\u0010\u000bR\u0011\u0010%\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b&\u0010\u000bR\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b'\u0010\t\u001a\u0004\b(\u0010\u000bR \u0010)\u001a\u00020*8FX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b+\u0010\t\u001a\u0004\b,\u0010\u000fR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b-\u0010\t\u001a\u0004\b.\u0010\u000bR\u0017\u0010/\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b0\u0010\u000fR\u0017\u00101\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b2\u0010\u000fR\u0017\u00103\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b4\u0010\u000fR\u001a\u00105\u001a\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b6\u0010\t\u001a\u0004\b7\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Q"}, d2 = {"Landroidx/compose/ui/unit/IntRect;", "", "left", "", "top", "right", "bottom", "(IIII)V", "getBottom$annotations", "()V", "getBottom", "()I", "bottomCenter", "Landroidx/compose/ui/unit/IntOffset;", "getBottomCenter-nOcc-ac", "()J", "bottomLeft", "getBottomLeft-nOcc-ac", "bottomRight", "getBottomRight-nOcc-ac", "center", "getCenter-nOcc-ac", "centerLeft", "getCenterLeft-nOcc-ac", "centerRight", "getCenterRight-nOcc-ac", "height", "getHeight$annotations", "getHeight", "isEmpty", "", "isEmpty$annotations", "()Z", "getLeft$annotations", "getLeft", "maxDimension", "getMaxDimension", "minDimension", "getMinDimension", "getRight$annotations", "getRight", "size", "Landroidx/compose/ui/unit/IntSize;", "getSize-YbymL2g$annotations", "getSize-YbymL2g", "getTop$annotations", "getTop", "topCenter", "getTopCenter-nOcc-ac", "topLeft", "getTopLeft-nOcc-ac", "topRight", "getTopRight-nOcc-ac", "width", "getWidth$annotations", "getWidth", "component1", "component2", "component3", "component4", "contains", "offset", "contains--gyyYBs", "(J)Z", "copy", "deflate", "delta", "equals", "other", "hashCode", "inflate", "intersect", "overlaps", "toString", "", "translate", "translate--gyyYBs", "(J)Landroidx/compose/ui/unit/IntRect;", "translateX", "translateY", "Companion", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IntRect {
    public static final int $stable = 0;
    public static final androidx.compose.ui.unit.IntRect.Companion Companion = null;
    private static final androidx.compose.ui.unit.IntRect Zero = null;
    private final int bottom;
    private final int left;
    private final int right;
    private final int top;

    /* compiled from: IntRect.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/unit/IntRect$Companion;", "", "()V", "Zero", "Landroidx/compose/ui/unit/IntRect;", "getZero$annotations", "getZero", "()Landroidx/compose/ui/unit/IntRect;", "ui-unit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public static /* synthetic */ void getZero$annotations() {
                return
        }

        public final androidx.compose.ui.unit.IntRect getZero() {
                r1 = this;
                androidx.compose.ui.unit.IntRect r0 = androidx.compose.ui.unit.IntRect.access$getZero$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.unit.IntRect$Companion r0 = new androidx.compose.ui.unit.IntRect$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.unit.IntRect.Companion = r0
            androidx.compose.ui.unit.IntRect r0 = new androidx.compose.ui.unit.IntRect
            r1 = 0
            r0.<init>(r1, r1, r1, r1)
            androidx.compose.ui.unit.IntRect.Zero = r0
            return
    }

    public IntRect(int r1, int r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.left = r1
            r0.top = r2
            r0.right = r3
            r0.bottom = r4
            return
    }

    public static final /* synthetic */ androidx.compose.ui.unit.IntRect access$getZero$cp() {
            androidx.compose.ui.unit.IntRect r0 = androidx.compose.ui.unit.IntRect.Zero
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.unit.IntRect copy$default(androidx.compose.ui.unit.IntRect r0, int r1, int r2, int r3, int r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            int r1 = r0.left
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            int r2 = r0.top
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            int r3 = r0.right
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            int r4 = r0.bottom
        L18:
            androidx.compose.ui.unit.IntRect r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public static /* synthetic */ void getBottom$annotations() {
            return
    }

    public static /* synthetic */ void getHeight$annotations() {
            return
    }

    public static /* synthetic */ void getLeft$annotations() {
            return
    }

    public static /* synthetic */ void getRight$annotations() {
            return
    }

    /* renamed from: getSize-YbymL2g$annotations  reason: not valid java name */
    public static /* synthetic */ void m6445getSizeYbymL2g$annotations() {
            return
    }

    public static /* synthetic */ void getTop$annotations() {
            return
    }

    public static /* synthetic */ void getWidth$annotations() {
            return
    }

    public static /* synthetic */ void isEmpty$annotations() {
            return
    }

    public final int component1() {
            r1 = this;
            int r0 = r1.left
            return r0
    }

    public final int component2() {
            r1 = this;
            int r0 = r1.top
            return r0
    }

    public final int component3() {
            r1 = this;
            int r0 = r1.right
            return r0
    }

    public final int component4() {
            r1 = this;
            int r0 = r1.bottom
            return r0
    }

    /* renamed from: contains--gyyYBs  reason: not valid java name */
    public final boolean m6446containsgyyYBs(long r3) {
            r2 = this;
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r3)
            int r1 = r2.left
            if (r0 < r1) goto L22
            int r0 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r3)
            int r1 = r2.right
            if (r0 >= r1) goto L22
            int r0 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r3)
            int r1 = r2.top
            if (r0 < r1) goto L22
            int r3 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r3)
            int r4 = r2.bottom
            if (r3 >= r4) goto L22
            r3 = 1
            goto L23
        L22:
            r3 = 0
        L23:
            return r3
    }

    public final androidx.compose.ui.unit.IntRect copy(int r2, int r3, int r4, int r5) {
            r1 = this;
            androidx.compose.ui.unit.IntRect r0 = new androidx.compose.ui.unit.IntRect
            r0.<init>(r2, r3, r4, r5)
            return r0
    }

    public final androidx.compose.ui.unit.IntRect deflate(int r1) {
            r0 = this;
            int r1 = -r1
            androidx.compose.ui.unit.IntRect r1 = r0.inflate(r1)
            return r1
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.unit.IntRect
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.unit.IntRect r5 = (androidx.compose.ui.unit.IntRect) r5
            int r1 = r4.left
            int r3 = r5.left
            if (r1 == r3) goto L13
            return r2
        L13:
            int r1 = r4.top
            int r3 = r5.top
            if (r1 == r3) goto L1a
            return r2
        L1a:
            int r1 = r4.right
            int r3 = r5.right
            if (r1 == r3) goto L21
            return r2
        L21:
            int r1 = r4.bottom
            int r5 = r5.bottom
            if (r1 == r5) goto L28
            return r2
        L28:
            return r0
    }

    public final int getBottom() {
            r1 = this;
            int r0 = r1.bottom
            return r0
    }

    /* renamed from: getBottomCenter-nOcc-ac  reason: not valid java name */
    public final long m6447getBottomCenternOccac() {
            r2 = this;
            int r0 = r2.left
            int r1 = r2.getWidth()
            int r1 = r1 / 2
            int r0 = r0 + r1
            int r1 = r2.bottom
            long r0 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r1)
            return r0
    }

    /* renamed from: getBottomLeft-nOcc-ac  reason: not valid java name */
    public final long m6448getBottomLeftnOccac() {
            r2 = this;
            int r0 = r2.left
            int r1 = r2.bottom
            long r0 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r1)
            return r0
    }

    /* renamed from: getBottomRight-nOcc-ac  reason: not valid java name */
    public final long m6449getBottomRightnOccac() {
            r2 = this;
            int r0 = r2.right
            int r1 = r2.bottom
            long r0 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r1)
            return r0
    }

    /* renamed from: getCenter-nOcc-ac  reason: not valid java name */
    public final long m6450getCenternOccac() {
            r3 = this;
            int r0 = r3.left
            int r1 = r3.getWidth()
            int r1 = r1 / 2
            int r0 = r0 + r1
            int r1 = r3.top
            int r2 = r3.getHeight()
            int r2 = r2 / 2
            int r1 = r1 + r2
            long r0 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r1)
            return r0
    }

    /* renamed from: getCenterLeft-nOcc-ac  reason: not valid java name */
    public final long m6451getCenterLeftnOccac() {
            r3 = this;
            int r0 = r3.left
            int r1 = r3.top
            int r2 = r3.getHeight()
            int r2 = r2 / 2
            int r1 = r1 + r2
            long r0 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r1)
            return r0
    }

    /* renamed from: getCenterRight-nOcc-ac  reason: not valid java name */
    public final long m6452getCenterRightnOccac() {
            r3 = this;
            int r0 = r3.right
            int r1 = r3.top
            int r2 = r3.getHeight()
            int r2 = r2 / 2
            int r1 = r1 + r2
            long r0 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r1)
            return r0
    }

    public final int getHeight() {
            r2 = this;
            int r0 = r2.bottom
            int r1 = r2.top
            int r0 = r0 - r1
            return r0
    }

    public final int getLeft() {
            r1 = this;
            int r0 = r1.left
            return r0
    }

    public final int getMaxDimension() {
            r2 = this;
            int r0 = r2.getWidth()
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.getHeight()
            int r1 = java.lang.Math.abs(r1)
            int r0 = java.lang.Math.max(r0, r1)
            return r0
    }

    public final int getMinDimension() {
            r2 = this;
            int r0 = r2.getWidth()
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.getHeight()
            int r1 = java.lang.Math.abs(r1)
            int r0 = java.lang.Math.min(r0, r1)
            return r0
    }

    public final int getRight() {
            r1 = this;
            int r0 = r1.right
            return r0
    }

    /* renamed from: getSize-YbymL2g  reason: not valid java name */
    public final long m6453getSizeYbymL2g() {
            r2 = this;
            int r0 = r2.getWidth()
            int r1 = r2.getHeight()
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r1)
            return r0
    }

    public final int getTop() {
            r1 = this;
            int r0 = r1.top
            return r0
    }

    /* renamed from: getTopCenter-nOcc-ac  reason: not valid java name */
    public final long m6454getTopCenternOccac() {
            r2 = this;
            int r0 = r2.left
            int r1 = r2.getWidth()
            int r1 = r1 / 2
            int r0 = r0 + r1
            int r1 = r2.top
            long r0 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r1)
            return r0
    }

    /* renamed from: getTopLeft-nOcc-ac  reason: not valid java name */
    public final long m6455getTopLeftnOccac() {
            r2 = this;
            int r0 = r2.left
            int r1 = r2.top
            long r0 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r1)
            return r0
    }

    /* renamed from: getTopRight-nOcc-ac  reason: not valid java name */
    public final long m6456getTopRightnOccac() {
            r2 = this;
            int r0 = r2.right
            int r1 = r2.top
            long r0 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r1)
            return r0
    }

    public final int getWidth() {
            r2 = this;
            int r0 = r2.right
            int r1 = r2.left
            int r0 = r0 - r1
            return r0
    }

    public int hashCode() {
            r2 = this;
            int r0 = r2.left
            int r0 = java.lang.Integer.hashCode(r0)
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

    public final androidx.compose.ui.unit.IntRect inflate(int r6) {
            r5 = this;
            androidx.compose.ui.unit.IntRect r0 = new androidx.compose.ui.unit.IntRect
            int r1 = r5.left
            int r1 = r1 - r6
            int r2 = r5.top
            int r2 = r2 - r6
            int r3 = r5.right
            int r3 = r3 + r6
            int r4 = r5.bottom
            int r4 = r4 + r6
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public final androidx.compose.ui.unit.IntRect intersect(androidx.compose.ui.unit.IntRect r6) {
            r5 = this;
            androidx.compose.ui.unit.IntRect r0 = new androidx.compose.ui.unit.IntRect
            int r1 = r5.left
            int r2 = r6.left
            int r1 = java.lang.Math.max(r1, r2)
            int r2 = r5.top
            int r3 = r6.top
            int r2 = java.lang.Math.max(r2, r3)
            int r3 = r5.right
            int r4 = r6.right
            int r3 = java.lang.Math.min(r3, r4)
            int r4 = r5.bottom
            int r6 = r6.bottom
            int r6 = java.lang.Math.min(r4, r6)
            r0.<init>(r1, r2, r3, r6)
            return r0
    }

    public final boolean isEmpty() {
            r2 = this;
            int r0 = r2.left
            int r1 = r2.right
            if (r0 >= r1) goto Lf
            int r0 = r2.top
            int r1 = r2.bottom
            if (r0 < r1) goto Ld
            goto Lf
        Ld:
            r0 = 0
            goto L10
        Lf:
            r0 = 1
        L10:
            return r0
    }

    public final boolean overlaps(androidx.compose.ui.unit.IntRect r4) {
            r3 = this;
            int r0 = r3.right
            int r1 = r4.left
            r2 = 0
            if (r0 <= r1) goto L1d
            int r0 = r4.right
            int r1 = r3.left
            if (r0 > r1) goto Le
            goto L1d
        Le:
            int r0 = r3.bottom
            int r1 = r4.top
            if (r0 <= r1) goto L1d
            int r4 = r4.bottom
            int r0 = r3.top
            if (r4 > r0) goto L1b
            goto L1d
        L1b:
            r4 = 1
            return r4
        L1d:
            return r2
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IntRect.fromLTRB("
            r0.<init>(r1)
            int r1 = r3.left
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", "
            java.lang.StringBuilder r0 = r0.append(r1)
            int r2 = r3.top
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            int r2 = r3.right
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r3.bottom
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    public final androidx.compose.ui.unit.IntRect translate(int r5, int r6) {
            r4 = this;
            androidx.compose.ui.unit.IntRect r0 = new androidx.compose.ui.unit.IntRect
            int r1 = r4.left
            int r1 = r1 + r5
            int r2 = r4.top
            int r2 = r2 + r6
            int r3 = r4.right
            int r3 = r3 + r5
            int r5 = r4.bottom
            int r5 = r5 + r6
            r0.<init>(r1, r2, r3, r5)
            return r0
    }

    /* renamed from: translate--gyyYBs  reason: not valid java name */
    public final androidx.compose.ui.unit.IntRect m6457translategyyYBs(long r6) {
            r5 = this;
            androidx.compose.ui.unit.IntRect r0 = new androidx.compose.ui.unit.IntRect
            int r1 = r5.left
            int r2 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r6)
            int r1 = r1 + r2
            int r2 = r5.top
            int r3 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r6)
            int r2 = r2 + r3
            int r3 = r5.right
            int r4 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r6)
            int r3 = r3 + r4
            int r4 = r5.bottom
            int r6 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r6)
            int r4 = r4 + r6
            r0.<init>(r1, r2, r3, r4)
            return r0
    }
}
