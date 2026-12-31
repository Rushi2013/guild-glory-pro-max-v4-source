package androidx.compose.ui.geometry;
/* compiled from: Rect.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\b\u0018\u0000 Y2\u00020\u0001:\u0001YB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\u001b\u0010@\u001a\u00020\u001e2\u0006\u0010A\u001a\u00020\rH\u0086\u0002ø\u0001\u0000¢\u0006\u0004\bB\u0010CJ1\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0010\u0010E\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\u0003H\u0007J\u0013\u0010G\u001a\u00020\u001e2\b\u0010H\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010I\u001a\u00020JHÖ\u0001J\u0010\u0010K\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\u0003H\u0007J\u0010\u0010L\u001a\u00020\u00002\u0006\u0010H\u001a\u00020\u0000H\u0007J(\u0010L\u001a\u00020\u00002\u0006\u0010M\u001a\u00020\u00032\u0006\u0010N\u001a\u00020\u00032\u0006\u0010O\u001a\u00020\u00032\u0006\u0010P\u001a\u00020\u0003H\u0007J\u000e\u0010Q\u001a\u00020\u001e2\u0006\u0010H\u001a\u00020\u0000J\b\u0010R\u001a\u00020SH\u0016J\u001a\u0010T\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\bU\u0010VJ\u0018\u0010T\u001a\u00020\u00002\u0006\u0010W\u001a\u00020\u00032\u0006\u0010X\u001a\u00020\u0003H\u0007R\u001c\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0018\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000fR\u001a\u0010\u001a\u001a\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\t\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u001d\u001a\u00020\u001e8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010\t\u001a\u0004\b\u001d\u0010 R\u001a\u0010!\u001a\u00020\u001e8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\"\u0010\t\u001a\u0004\b!\u0010 R\u001a\u0010#\u001a\u00020\u001e8FX\u0087\u0004¢\u0006\f\u0012\u0004\b$\u0010\t\u001a\u0004\b#\u0010 R\u001c\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b%\u0010\t\u001a\u0004\b&\u0010\u000bR\u0011\u0010'\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b(\u0010\u000bR\u0011\u0010)\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b*\u0010\u000bR\u001c\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b+\u0010\t\u001a\u0004\b,\u0010\u000bR \u0010-\u001a\u00020.8FX\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\u0012\u0004\b/\u0010\t\u001a\u0004\b0\u0010\u000fR\u001c\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b1\u0010\t\u001a\u0004\b2\u0010\u000bR\u0017\u00103\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b4\u0010\u000fR\u0017\u00105\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b6\u0010\u000fR\u0017\u00107\u001a\u00020\r8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b8\u0010\u000fR\u001a\u00109\u001a\u00020\u00038FX\u0087\u0004¢\u0006\f\u0012\u0004\b:\u0010\t\u001a\u0004\b;\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Z"}, d2 = {"Landroidx/compose/ui/geometry/Rect;", "", "left", "", "top", "right", "bottom", "(FFFF)V", "getBottom$annotations", "()V", "getBottom", "()F", "bottomCenter", "Landroidx/compose/ui/geometry/Offset;", "getBottomCenter-F1C5BW0", "()J", "bottomLeft", "getBottomLeft-F1C5BW0", "bottomRight", "getBottomRight-F1C5BW0", "center", "getCenter-F1C5BW0", "centerLeft", "getCenterLeft-F1C5BW0", "centerRight", "getCenterRight-F1C5BW0", "height", "getHeight$annotations", "getHeight", "isEmpty", "", "isEmpty$annotations", "()Z", "isFinite", "isFinite$annotations", "isInfinite", "isInfinite$annotations", "getLeft$annotations", "getLeft", "maxDimension", "getMaxDimension", "minDimension", "getMinDimension", "getRight$annotations", "getRight", "size", "Landroidx/compose/ui/geometry/Size;", "getSize-NH-jbRc$annotations", "getSize-NH-jbRc", "getTop$annotations", "getTop", "topCenter", "getTopCenter-F1C5BW0", "topLeft", "getTopLeft-F1C5BW0", "topRight", "getTopRight-F1C5BW0", "width", "getWidth$annotations", "getWidth", "component1", "component2", "component3", "component4", "contains", "offset", "contains-k-4lQ0M", "(J)Z", "copy", "deflate", "delta", "equals", "other", "hashCode", "", "inflate", "intersect", "otherLeft", "otherTop", "otherRight", "otherBottom", "overlaps", "toString", "", "translate", "translate-k-4lQ0M", "(J)Landroidx/compose/ui/geometry/Rect;", "translateX", "translateY", "Companion", "ui-geometry_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Rect {
    public static final int $stable = 0;
    public static final androidx.compose.ui.geometry.Rect.Companion Companion = null;
    private static final androidx.compose.ui.geometry.Rect Zero = null;
    private final float bottom;
    private final float left;
    private final float right;
    private final float top;

    /* compiled from: Rect.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/geometry/Rect$Companion;", "", "()V", "Zero", "Landroidx/compose/ui/geometry/Rect;", "getZero$annotations", "getZero", "()Landroidx/compose/ui/geometry/Rect;", "ui-geometry_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.ui.geometry.Rect getZero() {
                r1 = this;
                androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.geometry.Rect.access$getZero$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.geometry.Rect$Companion r0 = new androidx.compose.ui.geometry.Rect$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.geometry.Rect.Companion = r0
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            r1 = 0
            r0.<init>(r1, r1, r1, r1)
            androidx.compose.ui.geometry.Rect.Zero = r0
            return
    }

    public Rect(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.left = r1
            r0.top = r2
            r0.right = r3
            r0.bottom = r4
            return
    }

    public static final /* synthetic */ androidx.compose.ui.geometry.Rect access$getZero$cp() {
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.geometry.Rect.Zero
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.geometry.Rect copy$default(androidx.compose.ui.geometry.Rect r0, float r1, float r2, float r3, float r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            float r1 = r0.left
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            float r2 = r0.top
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            float r3 = r0.right
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            float r4 = r0.bottom
        L18:
            androidx.compose.ui.geometry.Rect r0 = r0.copy(r1, r2, r3, r4)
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

    /* renamed from: getSize-NH-jbRc$annotations  reason: not valid java name */
    public static /* synthetic */ void m3624getSizeNHjbRc$annotations() {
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

    public static /* synthetic */ void isFinite$annotations() {
            return
    }

    public static /* synthetic */ void isInfinite$annotations() {
            return
    }

    public final float component1() {
            r1 = this;
            float r0 = r1.left
            return r0
    }

    public final float component2() {
            r1 = this;
            float r0 = r1.top
            return r0
    }

    public final float component3() {
            r1 = this;
            float r0 = r1.right
            return r0
    }

    public final float component4() {
            r1 = this;
            float r0 = r1.bottom
            return r0
    }

    /* renamed from: contains-k-4lQ0M  reason: not valid java name */
    public final boolean m3625containsk4lQ0M(long r3) {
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

    public final androidx.compose.ui.geometry.Rect copy(float r2, float r3, float r4, float r5) {
            r1 = this;
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            r0.<init>(r2, r3, r4, r5)
            return r0
    }

    public final androidx.compose.ui.geometry.Rect deflate(float r1) {
            r0 = this;
            float r1 = -r1
            androidx.compose.ui.geometry.Rect r1 = r0.inflate(r1)
            return r1
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.geometry.Rect
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.geometry.Rect r5 = (androidx.compose.ui.geometry.Rect) r5
            float r1 = r4.left
            float r3 = r5.left
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L17
            return r2
        L17:
            float r1 = r4.top
            float r3 = r5.top
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L22
            return r2
        L22:
            float r1 = r4.right
            float r3 = r5.right
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L2d
            return r2
        L2d:
            float r1 = r4.bottom
            float r5 = r5.bottom
            int r5 = java.lang.Float.compare(r1, r5)
            if (r5 == 0) goto L38
            return r2
        L38:
            return r0
    }

    public final float getBottom() {
            r1 = this;
            float r0 = r1.bottom
            return r0
    }

    /* renamed from: getBottomCenter-F1C5BW0  reason: not valid java name */
    public final long m3626getBottomCenterF1C5BW0() {
            r3 = this;
            float r0 = r3.left
            float r1 = r3.getWidth()
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            float r0 = r0 + r1
            float r1 = r3.bottom
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            return r0
    }

    /* renamed from: getBottomLeft-F1C5BW0  reason: not valid java name */
    public final long m3627getBottomLeftF1C5BW0() {
            r2 = this;
            float r0 = r2.left
            float r1 = r2.bottom
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            return r0
    }

    /* renamed from: getBottomRight-F1C5BW0  reason: not valid java name */
    public final long m3628getBottomRightF1C5BW0() {
            r2 = this;
            float r0 = r2.right
            float r1 = r2.bottom
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            return r0
    }

    /* renamed from: getCenter-F1C5BW0  reason: not valid java name */
    public final long m3629getCenterF1C5BW0() {
            r4 = this;
            float r0 = r4.left
            float r1 = r4.getWidth()
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            float r0 = r0 + r1
            float r1 = r4.top
            float r3 = r4.getHeight()
            float r3 = r3 / r2
            float r1 = r1 + r3
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            return r0
    }

    /* renamed from: getCenterLeft-F1C5BW0  reason: not valid java name */
    public final long m3630getCenterLeftF1C5BW0() {
            r4 = this;
            float r0 = r4.left
            float r1 = r4.top
            float r2 = r4.getHeight()
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            float r1 = r1 + r2
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            return r0
    }

    /* renamed from: getCenterRight-F1C5BW0  reason: not valid java name */
    public final long m3631getCenterRightF1C5BW0() {
            r4 = this;
            float r0 = r4.right
            float r1 = r4.top
            float r2 = r4.getHeight()
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            float r1 = r1 + r2
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            return r0
    }

    public final float getHeight() {
            r2 = this;
            float r0 = r2.bottom
            float r1 = r2.top
            float r0 = r0 - r1
            return r0
    }

    public final float getLeft() {
            r1 = this;
            float r0 = r1.left
            return r0
    }

    public final float getMaxDimension() {
            r2 = this;
            float r0 = r2.getWidth()
            float r0 = java.lang.Math.abs(r0)
            float r1 = r2.getHeight()
            float r1 = java.lang.Math.abs(r1)
            float r0 = java.lang.Math.max(r0, r1)
            return r0
    }

    public final float getMinDimension() {
            r2 = this;
            float r0 = r2.getWidth()
            float r0 = java.lang.Math.abs(r0)
            float r1 = r2.getHeight()
            float r1 = java.lang.Math.abs(r1)
            float r0 = java.lang.Math.min(r0, r1)
            return r0
    }

    public final float getRight() {
            r1 = this;
            float r0 = r1.right
            return r0
    }

    /* renamed from: getSize-NH-jbRc  reason: not valid java name */
    public final long m3632getSizeNHjbRc() {
            r2 = this;
            float r0 = r2.getWidth()
            float r1 = r2.getHeight()
            long r0 = androidx.compose.ui.geometry.SizeKt.Size(r0, r1)
            return r0
    }

    public final float getTop() {
            r1 = this;
            float r0 = r1.top
            return r0
    }

    /* renamed from: getTopCenter-F1C5BW0  reason: not valid java name */
    public final long m3633getTopCenterF1C5BW0() {
            r3 = this;
            float r0 = r3.left
            float r1 = r3.getWidth()
            r2 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r2
            float r0 = r0 + r1
            float r1 = r3.top
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            return r0
    }

    /* renamed from: getTopLeft-F1C5BW0  reason: not valid java name */
    public final long m3634getTopLeftF1C5BW0() {
            r2 = this;
            float r0 = r2.left
            float r1 = r2.top
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            return r0
    }

    /* renamed from: getTopRight-F1C5BW0  reason: not valid java name */
    public final long m3635getTopRightF1C5BW0() {
            r2 = this;
            float r0 = r2.right
            float r1 = r2.top
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            return r0
    }

    public final float getWidth() {
            r2 = this;
            float r0 = r2.right
            float r1 = r2.left
            float r0 = r0 - r1
            return r0
    }

    public int hashCode() {
            r2 = this;
            float r0 = r2.left
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.top
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.right
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.bottom
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public final androidx.compose.ui.geometry.Rect inflate(float r6) {
            r5 = this;
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            float r1 = r5.left
            float r1 = r1 - r6
            float r2 = r5.top
            float r2 = r2 - r6
            float r3 = r5.right
            float r3 = r3 + r6
            float r4 = r5.bottom
            float r4 = r4 + r6
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public final androidx.compose.ui.geometry.Rect intersect(float r3, float r4, float r5, float r6) {
            r2 = this;
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            float r1 = r2.left
            float r3 = java.lang.Math.max(r1, r3)
            float r1 = r2.top
            float r4 = java.lang.Math.max(r1, r4)
            float r1 = r2.right
            float r5 = java.lang.Math.min(r1, r5)
            float r1 = r2.bottom
            float r6 = java.lang.Math.min(r1, r6)
            r0.<init>(r3, r4, r5, r6)
            return r0
    }

    public final androidx.compose.ui.geometry.Rect intersect(androidx.compose.ui.geometry.Rect r6) {
            r5 = this;
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            float r1 = r5.left
            float r2 = r6.left
            float r1 = java.lang.Math.max(r1, r2)
            float r2 = r5.top
            float r3 = r6.top
            float r2 = java.lang.Math.max(r2, r3)
            float r3 = r5.right
            float r4 = r6.right
            float r3 = java.lang.Math.min(r3, r4)
            float r4 = r5.bottom
            float r6 = r6.bottom
            float r6 = java.lang.Math.min(r4, r6)
            r0.<init>(r1, r2, r3, r6)
            return r0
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

    public final boolean isFinite() {
            r2 = this;
            float r0 = r2.left
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L3a
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L3a
            float r0 = r2.top
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L3a
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L3a
            float r0 = r2.right
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L3a
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L3a
            float r0 = r2.bottom
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L3a
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L3a
            r0 = 1
            goto L3b
        L3a:
            r0 = 0
        L3b:
            return r0
    }

    public final boolean isInfinite() {
            r2 = this;
            float r0 = r2.left
            r1 = 2139095040(0x7f800000, float:Infinity)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L1d
            float r0 = r2.top
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L1d
            float r0 = r2.right
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L1d
            float r0 = r2.bottom
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 < 0) goto L1b
            goto L1d
        L1b:
            r0 = 0
            goto L1e
        L1d:
            r0 = 1
        L1e:
            return r0
    }

    public final boolean overlaps(androidx.compose.ui.geometry.Rect r4) {
            r3 = this;
            float r0 = r3.right
            float r1 = r4.left
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            r1 = 0
            if (r0 <= 0) goto L25
            float r0 = r4.right
            float r2 = r3.left
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 > 0) goto L12
            goto L25
        L12:
            float r0 = r3.bottom
            float r2 = r4.top
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L25
            float r4 = r4.bottom
            float r0 = r3.top
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 > 0) goto L23
            goto L25
        L23:
            r4 = 1
            return r4
        L25:
            return r1
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Rect.fromLTRB("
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

    public final androidx.compose.ui.geometry.Rect translate(float r5, float r6) {
            r4 = this;
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            float r1 = r4.left
            float r1 = r1 + r5
            float r2 = r4.top
            float r2 = r2 + r6
            float r3 = r4.right
            float r3 = r3 + r5
            float r5 = r4.bottom
            float r5 = r5 + r6
            r0.<init>(r1, r2, r3, r5)
            return r0
    }

    /* renamed from: translate-k-4lQ0M  reason: not valid java name */
    public final androidx.compose.ui.geometry.Rect m3636translatek4lQ0M(long r6) {
            r5 = this;
            androidx.compose.ui.geometry.Rect r0 = new androidx.compose.ui.geometry.Rect
            float r1 = r5.left
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
            float r1 = r1 + r2
            float r2 = r5.top
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r6)
            float r2 = r2 + r3
            float r3 = r5.right
            float r4 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
            float r3 = r3 + r4
            float r4 = r5.bottom
            float r6 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r6)
            float r4 = r4 + r6
            r0.<init>(r1, r2, r3, r4)
            return r0
    }
}
