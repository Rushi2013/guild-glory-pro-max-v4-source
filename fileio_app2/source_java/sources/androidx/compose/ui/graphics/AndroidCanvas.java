package androidx.compose.ui.graphics;
/* compiled from: AndroidCanvas.android.kt */
@kotlin.Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J:\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 H\u0016ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\b\u0010#\u001a\u00020\u000fH\u0016JH\u0010$\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u00182\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0016J*\u0010+\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*H\u0016ø\u0001\u0000¢\u0006\u0004\b/\u00100J*\u00101\u001a\u00020\u000f2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020-2\u0006\u0010)\u001a\u00020*H\u0016ø\u0001\u0000¢\u0006\u0004\b5\u00106JB\u00107\u001a\u00020\u000f2\u0006\u00102\u001a\u0002032\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u0002092\u0006\u0010=\u001a\u00020;2\u0006\u0010)\u001a\u00020*H\u0016ø\u0001\u0000¢\u0006\u0004\b>\u0010?J*\u0010@\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020-2\u0006\u0010B\u001a\u00020-2\u0006\u0010)\u001a\u00020*H\u0016ø\u0001\u0000¢\u0006\u0004\bC\u0010DJ&\u0010E\u001a\u00020\u000f2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020-0G2\u0006\u0010)\u001a\u00020*2\u0006\u0010H\u001a\u00020IH\u0002J0\u0010J\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*H\u0016J\u0018\u0010K\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010)\u001a\u00020*H\u0016J0\u0010L\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020N2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020-0G2\u0006\u0010)\u001a\u00020*H\u0016ø\u0001\u0000¢\u0006\u0004\bO\u0010PJ\u001e\u0010L\u001a\u00020\u000f2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020-0G2\u0006\u0010)\u001a\u00020*H\u0002J \u0010Q\u001a\u00020\u000f2\u0006\u0010F\u001a\u00020R2\u0006\u0010)\u001a\u00020*2\u0006\u0010H\u001a\u00020IH\u0002J*\u0010S\u001a\u00020\u000f2\u0006\u0010M\u001a\u00020N2\u0006\u0010F\u001a\u00020R2\u0006\u0010)\u001a\u00020*H\u0016ø\u0001\u0000¢\u0006\u0004\bT\u0010UJ \u0010S\u001a\u00020\u000f2\u0006\u0010F\u001a\u00020R2\u0006\u0010)\u001a\u00020*2\u0006\u0010H\u001a\u00020IH\u0002J0\u0010V\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*H\u0016J@\u0010W\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00182\u0006\u0010X\u001a\u00020\u00182\u0006\u0010Y\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*H\u0016J*\u0010Z\u001a\u00020\u000f2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020^2\u0006\u0010)\u001a\u00020*H\u0016ø\u0001\u0000¢\u0006\u0004\b_\u0010`J\b\u0010a\u001a\u00020\u000fH\u0016J\b\u0010b\u001a\u00020\u000fH\u0016J\u0010\u0010c\u001a\u00020\u000f2\u0006\u0010d\u001a\u00020\u0018H\u0016J\b\u0010e\u001a\u00020\u000fH\u0016J\u0018\u0010f\u001a\u00020\u000f2\u0006\u0010g\u001a\u00020h2\u0006\u0010)\u001a\u00020*H\u0016J\u0018\u0010i\u001a\u00020\u000f2\u0006\u0010j\u001a\u00020\u00182\u0006\u0010k\u001a\u00020\u0018H\u0016J\u0018\u0010l\u001a\u00020\u000f2\u0006\u0010j\u001a\u00020\u00182\u0006\u0010k\u001a\u00020\u0018H\u0016J\u0018\u0010m\u001a\u00020\u000f2\u0006\u0010n\u001a\u00020\u00182\u0006\u0010o\u001a\u00020\u0018H\u0016J\u0014\u0010p\u001a\u00020q*\u00020\u0013ø\u0001\u0000¢\u0006\u0004\br\u0010sR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0005\u001a\u00060\u0006j\u0002`\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\b\u0010\u0002\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006t"}, d2 = {"Landroidx/compose/ui/graphics/AndroidCanvas;", "Landroidx/compose/ui/graphics/Canvas;", "()V", "dstRect", "Landroid/graphics/Rect;", "internalCanvas", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "getInternalCanvas$annotations", "getInternalCanvas", "()Landroid/graphics/Canvas;", "setInternalCanvas", "(Landroid/graphics/Canvas;)V", "srcRect", "clipPath", "", "path", "Landroidx/compose/ui/graphics/Path;", "clipOp", "Landroidx/compose/ui/graphics/ClipOp;", "clipPath-mtrdD-E", "(Landroidx/compose/ui/graphics/Path;I)V", "clipRect", "left", "", "top", "right", "bottom", "clipRect-N_I0leg", "(FFFFI)V", "concat", "matrix", "Landroidx/compose/ui/graphics/Matrix;", "concat-58bKbWc", "([F)V", "disableZ", "drawArc", "startAngle", "sweepAngle", "useCenter", "", "paint", "Landroidx/compose/ui/graphics/Paint;", "drawCircle", "center", "Landroidx/compose/ui/geometry/Offset;", "radius", "drawCircle-9KIMszo", "(JFLandroidx/compose/ui/graphics/Paint;)V", "drawImage", "image", "Landroidx/compose/ui/graphics/ImageBitmap;", "topLeftOffset", "drawImage-d-4ec7I", "(Landroidx/compose/ui/graphics/ImageBitmap;JLandroidx/compose/ui/graphics/Paint;)V", "drawImageRect", "srcOffset", "Landroidx/compose/ui/unit/IntOffset;", "srcSize", "Landroidx/compose/ui/unit/IntSize;", "dstOffset", "dstSize", "drawImageRect-HPBpro0", "(Landroidx/compose/ui/graphics/ImageBitmap;JJJJLandroidx/compose/ui/graphics/Paint;)V", "drawLine", "p1", "p2", "drawLine-Wko1d7g", "(JJLandroidx/compose/ui/graphics/Paint;)V", "drawLines", "points", "", "stepBy", "", "drawOval", "drawPath", "drawPoints", "pointMode", "Landroidx/compose/ui/graphics/PointMode;", "drawPoints-O7TthRY", "(ILjava/util/List;Landroidx/compose/ui/graphics/Paint;)V", "drawRawLines", "", "drawRawPoints", "drawRawPoints-O7TthRY", "(I[FLandroidx/compose/ui/graphics/Paint;)V", "drawRect", "drawRoundRect", "radiusX", "radiusY", "drawVertices", "vertices", "Landroidx/compose/ui/graphics/Vertices;", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "drawVertices-TPEHhCM", "(Landroidx/compose/ui/graphics/Vertices;ILandroidx/compose/ui/graphics/Paint;)V", "enableZ", "restore", "rotate", "degrees", "save", "saveLayer", "bounds", "Landroidx/compose/ui/geometry/Rect;", "scale", "sx", "sy", "skew", "translate", "dx", "dy", "toRegionOp", "Landroid/graphics/Region$Op;", "toRegionOp--7u2Bmg", "(I)Landroid/graphics/Region$Op;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidCanvas implements androidx.compose.ui.graphics.Canvas {
    private android.graphics.Rect dstRect;
    private android.graphics.Canvas internalCanvas;
    private android.graphics.Rect srcRect;

    public AndroidCanvas() {
            r1 = this;
            r1.<init>()
            android.graphics.Canvas r0 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.access$getEmptyCanvas$p()
            r1.internalCanvas = r0
            return
    }

    private final void drawLines(java.util.List<androidx.compose.ui.geometry.Offset> r10, androidx.compose.ui.graphics.Paint r11, int r12) {
            r9 = this;
            int r0 = r10.size()
            r1 = 2
            if (r0 < r1) goto L47
            android.graphics.Paint r11 = r11.asFrameworkPaint()
            r0 = 0
        Lc:
            int r1 = r10.size()
            int r1 = r1 + (-1)
            if (r0 >= r1) goto L47
            java.lang.Object r1 = r10.get(r0)
            androidx.compose.ui.geometry.Offset r1 = (androidx.compose.ui.geometry.Offset) r1
            long r1 = r1.m3609unboximpl()
            int r3 = r0 + 1
            java.lang.Object r3 = r10.get(r3)
            androidx.compose.ui.geometry.Offset r3 = (androidx.compose.ui.geometry.Offset) r3
            long r3 = r3.m3609unboximpl()
            android.graphics.Canvas r5 = r9.internalCanvas
            float r6 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r1)
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r1)
            float r7 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r8 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            r2 = r5
            r3 = r6
            r4 = r1
            r5 = r7
            r6 = r8
            r7 = r11
            r2.drawLine(r3, r4, r5, r6, r7)
            int r0 = r0 + r12
            goto Lc
        L47:
            return
    }

    private final void drawPoints(java.util.List<androidx.compose.ui.geometry.Offset> r7, androidx.compose.ui.graphics.Paint r8) {
            r6 = this;
            int r0 = r7.size()
            r1 = 0
        L5:
            if (r1 >= r0) goto L25
            java.lang.Object r2 = r7.get(r1)
            androidx.compose.ui.geometry.Offset r2 = (androidx.compose.ui.geometry.Offset) r2
            long r2 = r2.m3609unboximpl()
            android.graphics.Canvas r4 = r6.internalCanvas
            float r5 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            android.graphics.Paint r3 = r8.asFrameworkPaint()
            r4.drawPoint(r5, r2, r3)
            int r1 = r1 + 1
            goto L5
        L25:
            return
    }

    private final void drawRawLines(float[] r8, androidx.compose.ui.graphics.Paint r9, int r10) {
            r7 = this;
            int r0 = r8.length
            r1 = 4
            if (r0 < r1) goto L2b
            int r0 = r8.length
            int r0 = r0 % 2
            if (r0 != 0) goto L2b
            android.graphics.Paint r9 = r9.asFrameworkPaint()
            r0 = 0
        Le:
            int r1 = r8.length
            int r1 = r1 + (-3)
            if (r0 >= r1) goto L2b
            r2 = r8[r0]
            int r1 = r0 + 1
            r3 = r8[r1]
            int r1 = r0 + 2
            r4 = r8[r1]
            int r1 = r0 + 3
            r5 = r8[r1]
            android.graphics.Canvas r1 = r7.internalCanvas
            r6 = r9
            r1.drawLine(r2, r3, r4, r5, r6)
            int r1 = r10 * 2
            int r0 = r0 + r1
            goto Le
        L2b:
            return
    }

    private final void drawRawPoints(float[] r5, androidx.compose.ui.graphics.Paint r6, int r7) {
            r4 = this;
            int r0 = r5.length
            int r0 = r0 % 2
            if (r0 != 0) goto L1c
            android.graphics.Paint r6 = r6.asFrameworkPaint()
            r0 = 0
        La:
            int r1 = r5.length
            int r1 = r1 + (-1)
            if (r0 >= r1) goto L1c
            r1 = r5[r0]
            int r2 = r0 + 1
            r2 = r5[r2]
            android.graphics.Canvas r3 = r4.internalCanvas
            r3.drawPoint(r1, r2, r6)
            int r0 = r0 + r7
            goto La
        L1c:
            return
    }

    public static /* synthetic */ void getInternalCanvas$annotations() {
            return
    }

    @Override // androidx.compose.ui.graphics.Canvas
    /* renamed from: clipPath-mtrdD-E  reason: not valid java name */
    public void mo3693clipPathmtrdDE(androidx.compose.ui.graphics.Path r3, int r4) {
            r2 = this;
            android.graphics.Canvas r0 = r2.internalCanvas
            boolean r1 = r3 instanceof androidx.compose.ui.graphics.AndroidPath
            if (r1 == 0) goto L14
            androidx.compose.ui.graphics.AndroidPath r3 = (androidx.compose.ui.graphics.AndroidPath) r3
            android.graphics.Path r3 = r3.getInternalPath()
            android.graphics.Region$Op r4 = r2.m3703toRegionOp7u2Bmg(r4)
            r0.clipPath(r3, r4)
            return
        L14:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            java.lang.String r4 = "Unable to obtain android.graphics.Path"
            r3.<init>(r4)
            throw r3
    }

    @Override // androidx.compose.ui.graphics.Canvas
    /* renamed from: clipRect-N_I0leg  reason: not valid java name */
    public void mo3694clipRectN_I0leg(float r7, float r8, float r9, float r10, int r11) {
            r6 = this;
            android.graphics.Canvas r0 = r6.internalCanvas
            android.graphics.Region$Op r5 = r6.m3703toRegionOp7u2Bmg(r11)
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.clipRect(r1, r2, r3, r4, r5)
            return
    }

    @Override // androidx.compose.ui.graphics.Canvas
    /* renamed from: concat-58bKbWc  reason: not valid java name */
    public void mo3695concat58bKbWc(float[] r2) {
            r1 = this;
            boolean r0 = androidx.compose.ui.graphics.MatrixKt.m4095isIdentity58bKbWc(r2)
            if (r0 != 0) goto L13
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt.m3710setFromEL8BTi8(r0, r2)
            android.graphics.Canvas r2 = r1.internalCanvas
            r2.concat(r0)
        L13:
            return
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public void disableZ() {
            r3 = this;
            androidx.compose.ui.graphics.CanvasUtils r0 = androidx.compose.ui.graphics.CanvasUtils.INSTANCE
            android.graphics.Canvas r1 = r3.internalCanvas
            r2 = 0
            r0.enableZ(r1, r2)
            return
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public void drawArc(float r11, float r12, float r13, float r14, float r15, float r16, boolean r17, androidx.compose.ui.graphics.Paint r18) {
            r10 = this;
            r0 = r10
            android.graphics.Canvas r1 = r0.internalCanvas
            android.graphics.Paint r9 = r18.asFrameworkPaint()
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r1.drawArc(r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    @Override // androidx.compose.ui.graphics.Canvas
    /* renamed from: drawCircle-9KIMszo  reason: not valid java name */
    public void mo3696drawCircle9KIMszo(long r3, float r5, androidx.compose.ui.graphics.Paint r6) {
            r2 = this;
            android.graphics.Canvas r0 = r2.internalCanvas
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            android.graphics.Paint r4 = r6.asFrameworkPaint()
            r0.drawCircle(r1, r3, r5, r4)
            return
    }

    @Override // androidx.compose.ui.graphics.Canvas
    /* renamed from: drawImage-d-4ec7I  reason: not valid java name */
    public void mo3697drawImaged4ec7I(androidx.compose.ui.graphics.ImageBitmap r3, long r4, androidx.compose.ui.graphics.Paint r6) {
            r2 = this;
            android.graphics.Canvas r0 = r2.internalCanvas
            android.graphics.Bitmap r3 = androidx.compose.ui.graphics.AndroidImageBitmap_androidKt.asAndroidBitmap(r3)
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            android.graphics.Paint r5 = r6.asFrameworkPaint()
            r0.drawBitmap(r3, r1, r4, r5)
            return
    }

    @Override // androidx.compose.ui.graphics.Canvas
    /* renamed from: drawImageRect-HPBpro0  reason: not valid java name */
    public void mo3698drawImageRectHPBpro0(androidx.compose.ui.graphics.ImageBitmap r5, long r6, long r8, long r10, long r12, androidx.compose.ui.graphics.Paint r14) {
            r4 = this;
            android.graphics.Rect r0 = r4.srcRect
            if (r0 != 0) goto L12
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r4.srcRect = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r4.dstRect = r0
        L12:
            android.graphics.Canvas r0 = r4.internalCanvas
            android.graphics.Bitmap r5 = androidx.compose.ui.graphics.AndroidImageBitmap_androidKt.asAndroidBitmap(r5)
            android.graphics.Rect r1 = r4.srcRect
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r2 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r6)
            r1.left = r2
            int r2 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r6)
            r1.top = r2
            int r2 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r6)
            int r3 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r8)
            int r2 = r2 + r3
            r1.right = r2
            int r6 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r6)
            int r7 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r8)
            int r6 = r6 + r7
            r1.bottom = r6
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            android.graphics.Rect r6 = r4.dstRect
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            int r7 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r10)
            r6.left = r7
            int r7 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r10)
            r6.top = r7
            int r7 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r10)
            int r8 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r12)
            int r7 = r7 + r8
            r6.right = r7
            int r7 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r10)
            int r8 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r12)
            int r7 = r7 + r8
            r6.bottom = r7
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            android.graphics.Paint r7 = r14.asFrameworkPaint()
            r0.drawBitmap(r5, r1, r6, r7)
            return
    }

    @Override // androidx.compose.ui.graphics.Canvas
    /* renamed from: drawLine-Wko1d7g  reason: not valid java name */
    public void mo3699drawLineWko1d7g(long r7, long r9, androidx.compose.ui.graphics.Paint r11) {
            r6 = this;
            android.graphics.Canvas r0 = r6.internalCanvas
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r7)
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r7)
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r9)
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r9)
            android.graphics.Paint r5 = r11.asFrameworkPaint()
            r0.drawLine(r1, r2, r3, r4, r5)
            return
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public void drawOval(float r7, float r8, float r9, float r10, androidx.compose.ui.graphics.Paint r11) {
            r6 = this;
            android.graphics.Canvas r0 = r6.internalCanvas
            android.graphics.Paint r5 = r11.asFrameworkPaint()
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.drawOval(r1, r2, r3, r4, r5)
            return
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public void drawPath(androidx.compose.ui.graphics.Path r3, androidx.compose.ui.graphics.Paint r4) {
            r2 = this;
            android.graphics.Canvas r0 = r2.internalCanvas
            boolean r1 = r3 instanceof androidx.compose.ui.graphics.AndroidPath
            if (r1 == 0) goto L14
            androidx.compose.ui.graphics.AndroidPath r3 = (androidx.compose.ui.graphics.AndroidPath) r3
            android.graphics.Path r3 = r3.getInternalPath()
            android.graphics.Paint r4 = r4.asFrameworkPaint()
            r0.drawPath(r3, r4)
            return
        L14:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            java.lang.String r4 = "Unable to obtain android.graphics.Path"
            r3.<init>(r4)
            throw r3
    }

    @Override // androidx.compose.ui.graphics.Canvas
    /* renamed from: drawPoints-O7TthRY  reason: not valid java name */
    public void mo3700drawPointsO7TthRY(int r2, java.util.List<androidx.compose.ui.geometry.Offset> r3, androidx.compose.ui.graphics.Paint r4) {
            r1 = this;
            androidx.compose.ui.graphics.PointMode$Companion r0 = androidx.compose.ui.graphics.PointMode.Companion
            int r0 = r0.m4145getLinesr_lszbg()
            boolean r0 = androidx.compose.ui.graphics.PointMode.m4141equalsimpl0(r2, r0)
            if (r0 == 0) goto L11
            r2 = 2
            r1.drawLines(r3, r4, r2)
            goto L31
        L11:
            androidx.compose.ui.graphics.PointMode$Companion r0 = androidx.compose.ui.graphics.PointMode.Companion
            int r0 = r0.m4147getPolygonr_lszbg()
            boolean r0 = androidx.compose.ui.graphics.PointMode.m4141equalsimpl0(r2, r0)
            if (r0 == 0) goto L22
            r2 = 1
            r1.drawLines(r3, r4, r2)
            goto L31
        L22:
            androidx.compose.ui.graphics.PointMode$Companion r0 = androidx.compose.ui.graphics.PointMode.Companion
            int r0 = r0.m4146getPointsr_lszbg()
            boolean r2 = androidx.compose.ui.graphics.PointMode.m4141equalsimpl0(r2, r0)
            if (r2 == 0) goto L31
            r1.drawPoints(r3, r4)
        L31:
            return
    }

    @Override // androidx.compose.ui.graphics.Canvas
    /* renamed from: drawRawPoints-O7TthRY  reason: not valid java name */
    public void mo3701drawRawPointsO7TthRY(int r3, float[] r4, androidx.compose.ui.graphics.Paint r5) {
            r2 = this;
            int r0 = r4.length
            r1 = 2
            int r0 = r0 % r1
            if (r0 != 0) goto L36
            androidx.compose.ui.graphics.PointMode$Companion r0 = androidx.compose.ui.graphics.PointMode.Companion
            int r0 = r0.m4145getLinesr_lszbg()
            boolean r0 = androidx.compose.ui.graphics.PointMode.m4141equalsimpl0(r3, r0)
            if (r0 == 0) goto L15
            r2.drawRawLines(r4, r5, r1)
            goto L35
        L15:
            androidx.compose.ui.graphics.PointMode$Companion r0 = androidx.compose.ui.graphics.PointMode.Companion
            int r0 = r0.m4147getPolygonr_lszbg()
            boolean r0 = androidx.compose.ui.graphics.PointMode.m4141equalsimpl0(r3, r0)
            if (r0 == 0) goto L26
            r3 = 1
            r2.drawRawLines(r4, r5, r3)
            goto L35
        L26:
            androidx.compose.ui.graphics.PointMode$Companion r0 = androidx.compose.ui.graphics.PointMode.Companion
            int r0 = r0.m4146getPointsr_lszbg()
            boolean r3 = androidx.compose.ui.graphics.PointMode.m4141equalsimpl0(r3, r0)
            if (r3 == 0) goto L35
            r2.drawRawPoints(r4, r5, r1)
        L35:
            return
        L36:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r4 = "points must have an even number of values"
            r3.<init>(r4)
            throw r3
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public void drawRect(float r7, float r8, float r9, float r10, androidx.compose.ui.graphics.Paint r11) {
            r6 = this;
            android.graphics.Canvas r0 = r6.internalCanvas
            android.graphics.Paint r5 = r11.asFrameworkPaint()
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.drawRect(r1, r2, r3, r4, r5)
            return
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public void drawRoundRect(float r9, float r10, float r11, float r12, float r13, float r14, androidx.compose.ui.graphics.Paint r15) {
            r8 = this;
            android.graphics.Canvas r0 = r8.internalCanvas
            android.graphics.Paint r7 = r15.asFrameworkPaint()
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.drawRoundRect(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    @Override // androidx.compose.ui.graphics.Canvas
    /* renamed from: drawVertices-TPEHhCM  reason: not valid java name */
    public void mo3702drawVerticesTPEHhCM(androidx.compose.ui.graphics.Vertices r15, int r16, androidx.compose.ui.graphics.Paint r17) {
            r14 = this;
            r0 = r14
            android.graphics.Canvas r1 = r0.internalCanvas
            int r2 = r15.m4242getVertexModec2xauaI()
            android.graphics.Canvas$VertexMode r2 = androidx.compose.ui.graphics.AndroidVertexMode_androidKt.m3746toAndroidVertexModeJOOmi9M(r2)
            float[] r3 = r15.getPositions()
            int r3 = r3.length
            float[] r4 = r15.getPositions()
            float[] r6 = r15.getTextureCoordinates()
            int[] r8 = r15.getColors()
            short[] r10 = r15.getIndices()
            short[] r5 = r15.getIndices()
            int r12 = r5.length
            android.graphics.Paint r13 = r17.asFrameworkPaint()
            r5 = 0
            r7 = 0
            r9 = 0
            r11 = 0
            r1.drawVertices(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public void enableZ() {
            r3 = this;
            androidx.compose.ui.graphics.CanvasUtils r0 = androidx.compose.ui.graphics.CanvasUtils.INSTANCE
            android.graphics.Canvas r1 = r3.internalCanvas
            r2 = 1
            r0.enableZ(r1, r2)
            return
    }

    public final android.graphics.Canvas getInternalCanvas() {
            r1 = this;
            android.graphics.Canvas r0 = r1.internalCanvas
            return r0
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public void restore() {
            r1 = this;
            android.graphics.Canvas r0 = r1.internalCanvas
            r0.restore()
            return
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public void rotate(float r2) {
            r1 = this;
            android.graphics.Canvas r0 = r1.internalCanvas
            r0.rotate(r2)
            return
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public void save() {
            r1 = this;
            android.graphics.Canvas r0 = r1.internalCanvas
            r0.save()
            return
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public void saveLayer(androidx.compose.ui.geometry.Rect r8, androidx.compose.ui.graphics.Paint r9) {
            r7 = this;
            android.graphics.Canvas r0 = r7.internalCanvas
            float r1 = r8.getLeft()
            float r2 = r8.getTop()
            float r3 = r8.getRight()
            float r4 = r8.getBottom()
            android.graphics.Paint r5 = r9.asFrameworkPaint()
            r6 = 31
            r0.saveLayer(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public void scale(float r2, float r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.internalCanvas
            r0.scale(r2, r3)
            return
    }

    public final void setInternalCanvas(android.graphics.Canvas r1) {
            r0 = this;
            r0.internalCanvas = r1
            return
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public void skew(float r2, float r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.internalCanvas
            r0.skew(r2, r3)
            return
    }

    /* renamed from: toRegionOp--7u2Bmg  reason: not valid java name */
    public final android.graphics.Region.Op m3703toRegionOp7u2Bmg(int r2) {
            r1 = this;
            androidx.compose.ui.graphics.ClipOp$Companion r0 = androidx.compose.ui.graphics.ClipOp.Companion
            int r0 = r0.m3828getDifferencertfAjoo()
            boolean r2 = androidx.compose.ui.graphics.ClipOp.m3824equalsimpl0(r2, r0)
            if (r2 == 0) goto Lf
            android.graphics.Region$Op r2 = android.graphics.Region.Op.DIFFERENCE
            goto L11
        Lf:
            android.graphics.Region$Op r2 = android.graphics.Region.Op.INTERSECT
        L11:
            return r2
    }

    @Override // androidx.compose.ui.graphics.Canvas
    public void translate(float r2, float r3) {
            r1 = this;
            android.graphics.Canvas r0 = r1.internalCanvas
            r0.translate(r2, r3)
            return
    }
}
