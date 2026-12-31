package androidx.compose.ui.graphics;
/* compiled from: AndroidPath.android.kt */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J \u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001fH\u0016J \u0010!\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u001fH\u0016J\u0010\u0010$\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010$\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&H\u0016J\"\u0010'\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020\u00012\u0006\u0010)\u001a\u00020*H\u0016ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\u001dH\u0016J\u0018\u0010-\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&H\u0016J\u0010\u0010/\u001a\u00020\u001b2\u0006\u00100\u001a\u000201H\u0016J\u0018\u0010/\u001a\u00020\u001b2\u0006\u00100\u001a\u0002012\u0006\u0010%\u001a\u00020&H\u0016J(\u00102\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u00103\u001a\u00020\u000fH\u0016J\b\u00104\u001a\u00020\u001bH\u0016J8\u00105\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\u001f2\u0006\u00107\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\u001f2\u0006\u00109\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020\u001fH\u0016J\b\u0010<\u001a\u00020\u001dH\u0016J\u0018\u0010=\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020\u001f2\u0006\u0010?\u001a\u00020\u001fH\u0016J\u0018\u0010@\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020\u001f2\u0006\u0010?\u001a\u00020\u001fH\u0016J*\u0010A\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u00012\u0006\u0010C\u001a\u00020\u00012\u0006\u0010D\u001a\u00020EH\u0016ø\u0001\u0000¢\u0006\u0004\bF\u0010GJ(\u0010H\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\u001f2\u0006\u00107\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\u001f2\u0006\u00109\u001a\u00020\u001fH\u0016J(\u0010I\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\u001f2\u0006\u00107\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\u001f2\u0006\u00109\u001a\u00020\u001fH\u0016J8\u0010J\u001a\u00020\u001b2\u0006\u0010K\u001a\u00020\u001f2\u0006\u0010L\u001a\u00020\u001f2\u0006\u0010M\u001a\u00020\u001f2\u0006\u0010N\u001a\u00020\u001f2\u0006\u0010O\u001a\u00020\u001f2\u0006\u0010P\u001a\u00020\u001fH\u0016J\u0018\u0010Q\u001a\u00020\u001b2\u0006\u0010R\u001a\u00020\u001f2\u0006\u0010S\u001a\u00020\u001fH\u0016J\u0018\u0010T\u001a\u00020\u001b2\u0006\u0010R\u001a\u00020\u001f2\u0006\u0010S\u001a\u00020\u001fH\u0016J(\u0010U\u001a\u00020\u001b2\u0006\u0010K\u001a\u00020\u001f2\u0006\u0010L\u001a\u00020\u001f2\u0006\u0010M\u001a\u00020\u001f2\u0006\u0010N\u001a\u00020\u001fH\u0016J(\u0010V\u001a\u00020\u001b2\u0006\u0010K\u001a\u00020\u001f2\u0006\u0010L\u001a\u00020\u001f2\u0006\u0010M\u001a\u00020\u001f2\u0006\u0010N\u001a\u00020\u001fH\u0016J\b\u0010W\u001a\u00020\u001bH\u0016J\b\u0010X\u001a\u00020\u001bH\u0016J\u001a\u0010Y\u001a\u00020\u001b2\u0006\u0010Z\u001a\u00020[H\u0016ø\u0001\u0000¢\u0006\u0004\b\\\u0010]J\u001a\u0010^\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020*H\u0016ø\u0001\u0000¢\u0006\u0004\b_\u0010`J\u0010\u0010a\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\u001dH\u0002R*\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\f\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0012R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006b"}, d2 = {"Landroidx/compose/ui/graphics/AndroidPath;", "Landroidx/compose/ui/graphics/Path;", "internalPath", "Landroid/graphics/Path;", "(Landroid/graphics/Path;)V", "value", "Landroidx/compose/ui/graphics/PathFillType;", "fillType", "getFillType-Rg-k1Os", "()I", "setFillType-oQ8Xj4U", "(I)V", "getInternalPath", "()Landroid/graphics/Path;", "isConvex", "", "isConvex$annotations", "()V", "()Z", "isEmpty", "mMatrix", "Landroid/graphics/Matrix;", "radii", "", "rectF", "Landroid/graphics/RectF;", "addArc", "", "oval", "Landroidx/compose/ui/geometry/Rect;", "startAngleDegrees", "", "sweepAngleDegrees", "addArcRad", "startAngleRadians", "sweepAngleRadians", "addOval", "direction", "Landroidx/compose/ui/graphics/Path$Direction;", "addPath", "path", "offset", "Landroidx/compose/ui/geometry/Offset;", "addPath-Uv8p0NA", "(Landroidx/compose/ui/graphics/Path;J)V", "addRect", "rect", "addRoundRect", "roundRect", "Landroidx/compose/ui/geometry/RoundRect;", "arcTo", "forceMoveTo", "close", "cubicTo", "x1", "y1", "x2", "y2", "x3", "y3", "getBounds", "lineTo", "x", "y", "moveTo", "op", "path1", "path2", "operation", "Landroidx/compose/ui/graphics/PathOperation;", "op-N5in7k0", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Path;I)Z", "quadraticBezierTo", "quadraticTo", "relativeCubicTo", "dx1", "dy1", "dx2", "dy2", "dx3", "dy3", "relativeLineTo", "dx", "dy", "relativeMoveTo", "relativeQuadraticBezierTo", "relativeQuadraticTo", "reset", "rewind", "transform", "matrix", "Landroidx/compose/ui/graphics/Matrix;", "transform-58bKbWc", "([F)V", "translate", "translate-k-4lQ0M", "(J)V", "validateRectangle", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidPath implements androidx.compose.ui.graphics.Path {
    private final android.graphics.Path internalPath;
    private android.graphics.Matrix mMatrix;
    private float[] radii;
    private android.graphics.RectF rectF;

    public AndroidPath() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public AndroidPath(android.graphics.Path r1) {
            r0 = this;
            r0.<init>()
            r0.internalPath = r1
            return
    }

    public /* synthetic */ AndroidPath(android.graphics.Path r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L9
            android.graphics.Path r1 = new android.graphics.Path
            r1.<init>()
        L9:
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ void isConvex$annotations() {
            return
    }

    private final void validateRectangle(androidx.compose.ui.geometry.Rect r2) {
            r1 = this;
            float r0 = r2.getLeft()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L28
            float r0 = r2.getTop()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L28
            float r0 = r2.getRight()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L28
            float r2 = r2.getBottom()
            boolean r2 = java.lang.Float.isNaN(r2)
            if (r2 == 0) goto L2d
        L28:
            java.lang.String r2 = "Invalid rectangle, make sure no value is NaN"
            androidx.compose.ui.graphics.AndroidPath_androidKt.throwIllegalStateException(r2)
        L2d:
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public void addArc(androidx.compose.ui.geometry.Rect r5, float r6, float r7) {
            r4 = this;
            r4.validateRectangle(r5)
            android.graphics.RectF r0 = r4.rectF
            if (r0 != 0) goto Le
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r4.rectF = r0
        Le:
            android.graphics.RectF r0 = r4.rectF
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r1 = r5.getLeft()
            float r2 = r5.getTop()
            float r3 = r5.getRight()
            float r5 = r5.getBottom()
            r0.set(r1, r2, r3, r5)
            android.graphics.Path r5 = r4.internalPath
            android.graphics.RectF r0 = r4.rectF
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r5.addArc(r0, r6, r7)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public void addArcRad(androidx.compose.ui.geometry.Rect r1, float r2, float r3) {
            r0 = this;
            float r2 = androidx.compose.ui.graphics.DegreesKt.degrees(r2)
            float r3 = androidx.compose.ui.graphics.DegreesKt.degrees(r3)
            r0.addArc(r1, r2, r3)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public /* synthetic */ void addOval(androidx.compose.ui.geometry.Rect r2) {
            r1 = this;
            androidx.compose.ui.graphics.Path$Direction r0 = androidx.compose.ui.graphics.Path.Direction.CounterClockwise
            r1.addOval(r2, r0)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public void addOval(androidx.compose.ui.geometry.Rect r5, androidx.compose.ui.graphics.Path.Direction r6) {
            r4 = this;
            android.graphics.RectF r0 = r4.rectF
            if (r0 != 0) goto Lb
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r4.rectF = r0
        Lb:
            android.graphics.RectF r0 = r4.rectF
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r1 = r5.getLeft()
            float r2 = r5.getTop()
            float r3 = r5.getRight()
            float r5 = r5.getBottom()
            r0.set(r1, r2, r3, r5)
            android.graphics.Path r5 = r4.internalPath
            android.graphics.RectF r0 = r4.rectF
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            android.graphics.Path$Direction r6 = androidx.compose.ui.graphics.AndroidPath_androidKt.access$toPlatformPathDirection(r6)
            r5.addOval(r0, r6)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    /* renamed from: addPath-Uv8p0NA  reason: not valid java name */
    public void mo3730addPathUv8p0NA(androidx.compose.ui.graphics.Path r3, long r4) {
            r2 = this;
            android.graphics.Path r0 = r2.internalPath
            boolean r1 = r3 instanceof androidx.compose.ui.graphics.AndroidPath
            if (r1 == 0) goto L18
            androidx.compose.ui.graphics.AndroidPath r3 = (androidx.compose.ui.graphics.AndroidPath) r3
            android.graphics.Path r3 = r3.getInternalPath()
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            r0.addPath(r3, r1, r4)
            return
        L18:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            java.lang.String r4 = "Unable to obtain android.graphics.Path"
            r3.<init>(r4)
            throw r3
    }

    @Override // androidx.compose.ui.graphics.Path
    public /* synthetic */ void addRect(androidx.compose.ui.geometry.Rect r2) {
            r1 = this;
            androidx.compose.ui.graphics.Path$Direction r0 = androidx.compose.ui.graphics.Path.Direction.CounterClockwise
            r1.addRect(r2, r0)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public void addRect(androidx.compose.ui.geometry.Rect r5, androidx.compose.ui.graphics.Path.Direction r6) {
            r4 = this;
            r4.validateRectangle(r5)
            android.graphics.RectF r0 = r4.rectF
            if (r0 != 0) goto Le
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r4.rectF = r0
        Le:
            android.graphics.RectF r0 = r4.rectF
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r1 = r5.getLeft()
            float r2 = r5.getTop()
            float r3 = r5.getRight()
            float r5 = r5.getBottom()
            r0.set(r1, r2, r3, r5)
            android.graphics.Path r5 = r4.internalPath
            android.graphics.RectF r0 = r4.rectF
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            android.graphics.Path$Direction r6 = androidx.compose.ui.graphics.AndroidPath_androidKt.access$toPlatformPathDirection(r6)
            r5.addRect(r0, r6)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public /* synthetic */ void addRoundRect(androidx.compose.ui.geometry.RoundRect r2) {
            r1 = this;
            androidx.compose.ui.graphics.Path$Direction r0 = androidx.compose.ui.graphics.Path.Direction.CounterClockwise
            r1.addRoundRect(r2, r0)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public void addRoundRect(androidx.compose.ui.geometry.RoundRect r6, androidx.compose.ui.graphics.Path.Direction r7) {
            r5 = this;
            android.graphics.RectF r0 = r5.rectF
            if (r0 != 0) goto Lb
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r5.rectF = r0
        Lb:
            android.graphics.RectF r0 = r5.rectF
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r1 = r6.getLeft()
            float r2 = r6.getTop()
            float r3 = r6.getRight()
            float r4 = r6.getBottom()
            r0.set(r1, r2, r3, r4)
            float[] r0 = r5.radii
            if (r0 != 0) goto L2d
            r0 = 8
            float[] r0 = new float[r0]
            r5.radii = r0
        L2d:
            float[] r0 = r5.radii
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            long r1 = r6.m3649getTopLeftCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r1)
            r2 = 0
            r0[r2] = r1
            long r1 = r6.m3649getTopLeftCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r1)
            r2 = 1
            r0[r2] = r1
            long r1 = r6.m3650getTopRightCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r1)
            r2 = 2
            r0[r2] = r1
            long r1 = r6.m3650getTopRightCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r1)
            r2 = 3
            r0[r2] = r1
            long r1 = r6.m3648getBottomRightCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r1)
            r2 = 4
            r0[r2] = r1
            long r1 = r6.m3648getBottomRightCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r1)
            r2 = 5
            r0[r2] = r1
            long r1 = r6.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r1 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r1)
            r2 = 6
            r0[r2] = r1
            long r1 = r6.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r6 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r1)
            r1 = 7
            r0[r1] = r6
            android.graphics.Path r6 = r5.internalPath
            android.graphics.RectF r0 = r5.rectF
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float[] r1 = r5.radii
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            android.graphics.Path$Direction r7 = androidx.compose.ui.graphics.AndroidPath_androidKt.access$toPlatformPathDirection(r7)
            r6.addRoundRect(r0, r1, r7)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public void arcTo(androidx.compose.ui.geometry.Rect r5, float r6, float r7, boolean r8) {
            r4 = this;
            float r0 = r5.getLeft()
            float r1 = r5.getTop()
            float r2 = r5.getRight()
            float r5 = r5.getBottom()
            android.graphics.RectF r3 = r4.rectF
            if (r3 != 0) goto L1b
            android.graphics.RectF r3 = new android.graphics.RectF
            r3.<init>()
            r4.rectF = r3
        L1b:
            android.graphics.RectF r3 = r4.rectF
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            r3.set(r0, r1, r2, r5)
            android.graphics.Path r5 = r4.internalPath
            android.graphics.RectF r0 = r4.rectF
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r5.arcTo(r0, r6, r7, r8)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public void close() {
            r1 = this;
            android.graphics.Path r0 = r1.internalPath
            r0.close()
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public void cubicTo(float r8, float r9, float r10, float r11, float r12, float r13) {
            r7 = this;
            android.graphics.Path r0 = r7.internalPath
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r0.cubicTo(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public androidx.compose.ui.geometry.Rect getBounds() {
            r5 = this;
            android.graphics.RectF r0 = r5.rectF
            if (r0 != 0) goto Lb
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r5.rectF = r0
        Lb:
            android.graphics.RectF r0 = r5.rectF
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            android.graphics.Path r1 = r5.internalPath
            r2 = 1
            r1.computeBounds(r0, r2)
            androidx.compose.ui.geometry.Rect r1 = new androidx.compose.ui.geometry.Rect
            float r2 = r0.left
            float r3 = r0.top
            float r4 = r0.right
            float r0 = r0.bottom
            r1.<init>(r2, r3, r4, r0)
            return r1
    }

    @Override // androidx.compose.ui.graphics.Path
    /* renamed from: getFillType-Rg-k1Os  reason: not valid java name */
    public int mo3731getFillTypeRgk1Os() {
            r2 = this;
            android.graphics.Path r0 = r2.internalPath
            android.graphics.Path$FillType r0 = r0.getFillType()
            android.graphics.Path$FillType r1 = android.graphics.Path.FillType.EVEN_ODD
            if (r0 != r1) goto L11
            androidx.compose.ui.graphics.PathFillType$Companion r0 = androidx.compose.ui.graphics.PathFillType.Companion
            int r0 = r0.m4122getEvenOddRgk1Os()
            goto L17
        L11:
            androidx.compose.ui.graphics.PathFillType$Companion r0 = androidx.compose.ui.graphics.PathFillType.Companion
            int r0 = r0.m4123getNonZeroRgk1Os()
        L17:
            return r0
    }

    public final android.graphics.Path getInternalPath() {
            r1 = this;
            android.graphics.Path r0 = r1.internalPath
            return r0
    }

    @Override // androidx.compose.ui.graphics.Path
    public boolean isConvex() {
            r1 = this;
            android.graphics.Path r0 = r1.internalPath
            boolean r0 = r0.isConvex()
            return r0
    }

    @Override // androidx.compose.ui.graphics.Path
    public boolean isEmpty() {
            r1 = this;
            android.graphics.Path r0 = r1.internalPath
            boolean r0 = r0.isEmpty()
            return r0
    }

    @Override // androidx.compose.ui.graphics.Path
    public void lineTo(float r2, float r3) {
            r1 = this;
            android.graphics.Path r0 = r1.internalPath
            r0.lineTo(r2, r3)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public void moveTo(float r2, float r3) {
            r1 = this;
            android.graphics.Path r0 = r1.internalPath
            r0.moveTo(r2, r3)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    /* renamed from: op-N5in7k0  reason: not valid java name */
    public boolean mo3732opN5in7k0(androidx.compose.ui.graphics.Path r4, androidx.compose.ui.graphics.Path r5, int r6) {
            r3 = this;
            androidx.compose.ui.graphics.PathOperation$Companion r0 = androidx.compose.ui.graphics.PathOperation.Companion
            int r0 = r0.m4132getDifferenceb3I0S0c()
            boolean r0 = androidx.compose.ui.graphics.PathOperation.m4128equalsimpl0(r6, r0)
            if (r0 == 0) goto Lf
            android.graphics.Path$Op r6 = android.graphics.Path.Op.DIFFERENCE
            goto L3e
        Lf:
            androidx.compose.ui.graphics.PathOperation$Companion r0 = androidx.compose.ui.graphics.PathOperation.Companion
            int r0 = r0.m4133getIntersectb3I0S0c()
            boolean r0 = androidx.compose.ui.graphics.PathOperation.m4128equalsimpl0(r6, r0)
            if (r0 == 0) goto L1e
            android.graphics.Path$Op r6 = android.graphics.Path.Op.INTERSECT
            goto L3e
        L1e:
            androidx.compose.ui.graphics.PathOperation$Companion r0 = androidx.compose.ui.graphics.PathOperation.Companion
            int r0 = r0.m4134getReverseDifferenceb3I0S0c()
            boolean r0 = androidx.compose.ui.graphics.PathOperation.m4128equalsimpl0(r6, r0)
            if (r0 == 0) goto L2d
            android.graphics.Path$Op r6 = android.graphics.Path.Op.REVERSE_DIFFERENCE
            goto L3e
        L2d:
            androidx.compose.ui.graphics.PathOperation$Companion r0 = androidx.compose.ui.graphics.PathOperation.Companion
            int r0 = r0.m4135getUnionb3I0S0c()
            boolean r6 = androidx.compose.ui.graphics.PathOperation.m4128equalsimpl0(r6, r0)
            if (r6 == 0) goto L3c
            android.graphics.Path$Op r6 = android.graphics.Path.Op.UNION
            goto L3e
        L3c:
            android.graphics.Path$Op r6 = android.graphics.Path.Op.XOR
        L3e:
            android.graphics.Path r0 = r3.internalPath
            boolean r1 = r4 instanceof androidx.compose.ui.graphics.AndroidPath
            java.lang.String r2 = "Unable to obtain android.graphics.Path"
            if (r1 == 0) goto L61
            androidx.compose.ui.graphics.AndroidPath r4 = (androidx.compose.ui.graphics.AndroidPath) r4
            android.graphics.Path r4 = r4.getInternalPath()
            boolean r1 = r5 instanceof androidx.compose.ui.graphics.AndroidPath
            if (r1 == 0) goto L5b
            androidx.compose.ui.graphics.AndroidPath r5 = (androidx.compose.ui.graphics.AndroidPath) r5
            android.graphics.Path r5 = r5.getInternalPath()
            boolean r4 = r0.op(r4, r5, r6)
            return r4
        L5b:
            java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
            r4.<init>(r2)
            throw r4
        L61:
            java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
            r4.<init>(r2)
            throw r4
    }

    @Override // androidx.compose.ui.graphics.Path
    public void quadraticBezierTo(float r2, float r3, float r4, float r5) {
            r1 = this;
            android.graphics.Path r0 = r1.internalPath
            r0.quadTo(r2, r3, r4, r5)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public void quadraticTo(float r2, float r3, float r4, float r5) {
            r1 = this;
            android.graphics.Path r0 = r1.internalPath
            r0.quadTo(r2, r3, r4, r5)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public void relativeCubicTo(float r8, float r9, float r10, float r11, float r12, float r13) {
            r7 = this;
            android.graphics.Path r0 = r7.internalPath
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r0.rCubicTo(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public void relativeLineTo(float r2, float r3) {
            r1 = this;
            android.graphics.Path r0 = r1.internalPath
            r0.rLineTo(r2, r3)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public void relativeMoveTo(float r2, float r3) {
            r1 = this;
            android.graphics.Path r0 = r1.internalPath
            r0.rMoveTo(r2, r3)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public void relativeQuadraticBezierTo(float r2, float r3, float r4, float r5) {
            r1 = this;
            android.graphics.Path r0 = r1.internalPath
            r0.rQuadTo(r2, r3, r4, r5)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public void relativeQuadraticTo(float r2, float r3, float r4, float r5) {
            r1 = this;
            android.graphics.Path r0 = r1.internalPath
            r0.rQuadTo(r2, r3, r4, r5)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public void reset() {
            r1 = this;
            android.graphics.Path r0 = r1.internalPath
            r0.reset()
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    public void rewind() {
            r1 = this;
            android.graphics.Path r0 = r1.internalPath
            r0.rewind()
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    /* renamed from: setFillType-oQ8Xj4U  reason: not valid java name */
    public void mo3733setFillTypeoQ8Xj4U(int r3) {
            r2 = this;
            android.graphics.Path r0 = r2.internalPath
            androidx.compose.ui.graphics.PathFillType$Companion r1 = androidx.compose.ui.graphics.PathFillType.Companion
            int r1 = r1.m4122getEvenOddRgk1Os()
            boolean r3 = androidx.compose.ui.graphics.PathFillType.m4118equalsimpl0(r3, r1)
            if (r3 == 0) goto L11
            android.graphics.Path$FillType r3 = android.graphics.Path.FillType.EVEN_ODD
            goto L13
        L11:
            android.graphics.Path$FillType r3 = android.graphics.Path.FillType.WINDING
        L13:
            r0.setFillType(r3)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    /* renamed from: transform-58bKbWc  reason: not valid java name */
    public void mo3734transform58bKbWc(float[] r2) {
            r1 = this;
            android.graphics.Matrix r0 = r1.mMatrix
            if (r0 != 0) goto Lb
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r1.mMatrix = r0
        Lb:
            android.graphics.Matrix r0 = r1.mMatrix
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt.m3710setFromEL8BTi8(r0, r2)
            android.graphics.Path r2 = r1.internalPath
            android.graphics.Matrix r0 = r1.mMatrix
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r2.transform(r0)
            return
    }

    @Override // androidx.compose.ui.graphics.Path
    /* renamed from: translate-k-4lQ0M  reason: not valid java name */
    public void mo3735translatek4lQ0M(long r3) {
            r2 = this;
            android.graphics.Matrix r0 = r2.mMatrix
            if (r0 != 0) goto Lc
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r2.mMatrix = r0
            goto L12
        Lc:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r0.reset()
        L12:
            android.graphics.Matrix r0 = r2.mMatrix
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            r0.setTranslate(r1, r3)
            android.graphics.Path r3 = r2.internalPath
            android.graphics.Matrix r4 = r2.mMatrix
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r3.transform(r4)
            return
    }
}
