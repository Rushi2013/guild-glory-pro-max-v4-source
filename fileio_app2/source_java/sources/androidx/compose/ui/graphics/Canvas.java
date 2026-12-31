package androidx.compose.ui.graphics;
/* compiled from: Canvas.kt */
@kotlin.Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ$\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ<\u0010\n\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\b\b\u0002\u0010\u0006\u001a\u00020\u0007H&ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H&ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u0003H&J0\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016JH\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H&J0\u0010#\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J*\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"H&ø\u0001\u0000¢\u0006\u0004\b*\u0010+J*\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020(2\u0006\u0010!\u001a\u00020\"H&ø\u0001\u0000¢\u0006\u0004\b0\u00101JJ\u00102\u001a\u00020\u00032\u0006\u0010-\u001a\u00020.2\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u0002062\b\b\u0002\u00107\u001a\u0002042\b\b\u0002\u00108\u001a\u0002062\u0006\u0010!\u001a\u00020\"H&ø\u0001\u0000¢\u0006\u0004\b9\u0010:J*\u0010;\u001a\u00020\u00032\u0006\u0010<\u001a\u00020(2\u0006\u0010=\u001a\u00020(2\u0006\u0010!\u001a\u00020\"H&ø\u0001\u0000¢\u0006\u0004\b>\u0010?J\u0018\u0010@\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010!\u001a\u00020\"H\u0016J0\u0010@\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"H&J\u0018\u0010A\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"H&J0\u0010B\u001a\u00020\u00032\u0006\u0010C\u001a\u00020D2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020(0F2\u0006\u0010!\u001a\u00020\"H&ø\u0001\u0000¢\u0006\u0004\bG\u0010HJ*\u0010I\u001a\u00020\u00032\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020J2\u0006\u0010!\u001a\u00020\"H&ø\u0001\u0000¢\u0006\u0004\bK\u0010LJ\u0018\u0010M\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010!\u001a\u00020\"H\u0016J0\u0010M\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"H&J@\u0010N\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010O\u001a\u00020\u00102\u0006\u0010P\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"H&J*\u0010Q\u001a\u00020\u00032\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020U2\u0006\u0010!\u001a\u00020\"H&ø\u0001\u0000¢\u0006\u0004\bV\u0010WJ\b\u0010X\u001a\u00020\u0003H&J\b\u0010Y\u001a\u00020\u0003H&J\u0010\u0010Z\u001a\u00020\u00032\u0006\u0010[\u001a\u00020\u0010H&J\b\u0010\\\u001a\u00020\u0003H&J\u0018\u0010]\u001a\u00020\u00032\u0006\u0010^\u001a\u00020\f2\u0006\u0010!\u001a\u00020\"H&J\u001a\u0010_\u001a\u00020\u00032\u0006\u0010`\u001a\u00020\u00102\b\b\u0002\u0010a\u001a\u00020\u0010H&J\u0018\u0010b\u001a\u00020\u00032\u0006\u0010`\u001a\u00020\u00102\u0006\u0010a\u001a\u00020\u0010H&J\u0018\u0010c\u001a\u00020\u00032\u0006\u0010d\u001a\u00020\u00102\u0006\u0010e\u001a\u00020\u0010H\u0016J\u0018\u0010f\u001a\u00020\u00032\u0006\u0010g\u001a\u00020\u00102\u0006\u0010h\u001a\u00020\u0010H&ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006iÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/Canvas;", "", "clipPath", "", "path", "Landroidx/compose/ui/graphics/Path;", "clipOp", "Landroidx/compose/ui/graphics/ClipOp;", "clipPath-mtrdD-E", "(Landroidx/compose/ui/graphics/Path;I)V", "clipRect", "rect", "Landroidx/compose/ui/geometry/Rect;", "clipRect-mtrdD-E", "(Landroidx/compose/ui/geometry/Rect;I)V", "left", "", "top", "right", "bottom", "clipRect-N_I0leg", "(FFFFI)V", "concat", "matrix", "Landroidx/compose/ui/graphics/Matrix;", "concat-58bKbWc", "([F)V", "disableZ", "drawArc", "startAngle", "sweepAngle", "useCenter", "", "paint", "Landroidx/compose/ui/graphics/Paint;", "drawArcRad", "startAngleRad", "sweepAngleRad", "drawCircle", "center", "Landroidx/compose/ui/geometry/Offset;", "radius", "drawCircle-9KIMszo", "(JFLandroidx/compose/ui/graphics/Paint;)V", "drawImage", "image", "Landroidx/compose/ui/graphics/ImageBitmap;", "topLeftOffset", "drawImage-d-4ec7I", "(Landroidx/compose/ui/graphics/ImageBitmap;JLandroidx/compose/ui/graphics/Paint;)V", "drawImageRect", "srcOffset", "Landroidx/compose/ui/unit/IntOffset;", "srcSize", "Landroidx/compose/ui/unit/IntSize;", "dstOffset", "dstSize", "drawImageRect-HPBpro0", "(Landroidx/compose/ui/graphics/ImageBitmap;JJJJLandroidx/compose/ui/graphics/Paint;)V", "drawLine", "p1", "p2", "drawLine-Wko1d7g", "(JJLandroidx/compose/ui/graphics/Paint;)V", "drawOval", "drawPath", "drawPoints", "pointMode", "Landroidx/compose/ui/graphics/PointMode;", "points", "", "drawPoints-O7TthRY", "(ILjava/util/List;Landroidx/compose/ui/graphics/Paint;)V", "drawRawPoints", "", "drawRawPoints-O7TthRY", "(I[FLandroidx/compose/ui/graphics/Paint;)V", "drawRect", "drawRoundRect", "radiusX", "radiusY", "drawVertices", "vertices", "Landroidx/compose/ui/graphics/Vertices;", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "drawVertices-TPEHhCM", "(Landroidx/compose/ui/graphics/Vertices;ILandroidx/compose/ui/graphics/Paint;)V", "enableZ", "restore", "rotate", "degrees", "save", "saveLayer", "bounds", "scale", "sx", "sy", "skew", "skewRad", "sxRad", "syRad", "translate", "dx", "dy", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface Canvas {

    /* compiled from: Canvas.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        /* renamed from: clipPath-mtrdD-E$default  reason: not valid java name */
        public static /* synthetic */ void m3816clipPathmtrdDE$default(androidx.compose.ui.graphics.Canvas r0, androidx.compose.ui.graphics.Path r1, int r2, int r3, java.lang.Object r4) {
                androidx.compose.ui.graphics.Canvas.m3811clipPathmtrdDE$default(r0, r1, r2, r3, r4)
                return
        }

        /* renamed from: clipRect-N_I0leg$default  reason: not valid java name */
        public static /* synthetic */ void m3817clipRectN_I0leg$default(androidx.compose.ui.graphics.Canvas r0, float r1, float r2, float r3, float r4, int r5, int r6, java.lang.Object r7) {
                androidx.compose.ui.graphics.Canvas.m3812clipRectN_I0leg$default(r0, r1, r2, r3, r4, r5, r6, r7)
                return
        }

        @java.lang.Deprecated
        /* renamed from: clipRect-mtrdD-E  reason: not valid java name */
        public static void m3818clipRectmtrdDE(androidx.compose.ui.graphics.Canvas r0, androidx.compose.ui.geometry.Rect r1, int r2) {
                androidx.compose.ui.graphics.Canvas.m3810access$clipRectmtrdDE$jd(r0, r1, r2)
                return
        }

        /* renamed from: clipRect-mtrdD-E$default  reason: not valid java name */
        public static /* synthetic */ void m3819clipRectmtrdDE$default(androidx.compose.ui.graphics.Canvas r0, androidx.compose.ui.geometry.Rect r1, int r2, int r3, java.lang.Object r4) {
                androidx.compose.ui.graphics.Canvas.m3813clipRectmtrdDE$default(r0, r1, r2, r3, r4)
                return
        }

        @java.lang.Deprecated
        public static void drawArc(androidx.compose.ui.graphics.Canvas r0, androidx.compose.ui.geometry.Rect r1, float r2, float r3, boolean r4, androidx.compose.ui.graphics.Paint r5) {
                androidx.compose.ui.graphics.Canvas.access$drawArc$jd(r0, r1, r2, r3, r4, r5)
                return
        }

        @java.lang.Deprecated
        public static void drawArcRad(androidx.compose.ui.graphics.Canvas r0, androidx.compose.ui.geometry.Rect r1, float r2, float r3, boolean r4, androidx.compose.ui.graphics.Paint r5) {
                androidx.compose.ui.graphics.Canvas.access$drawArcRad$jd(r0, r1, r2, r3, r4, r5)
                return
        }

        /* renamed from: drawImageRect-HPBpro0$default  reason: not valid java name */
        public static /* synthetic */ void m3820drawImageRectHPBpro0$default(androidx.compose.ui.graphics.Canvas r0, androidx.compose.ui.graphics.ImageBitmap r1, long r2, long r4, long r6, long r8, androidx.compose.ui.graphics.Paint r10, int r11, java.lang.Object r12) {
                androidx.compose.ui.graphics.Canvas.m3814drawImageRectHPBpro0$default(r0, r1, r2, r4, r6, r8, r10, r11, r12)
                return
        }

        @java.lang.Deprecated
        public static void drawOval(androidx.compose.ui.graphics.Canvas r0, androidx.compose.ui.geometry.Rect r1, androidx.compose.ui.graphics.Paint r2) {
                androidx.compose.ui.graphics.Canvas.access$drawOval$jd(r0, r1, r2)
                return
        }

        @java.lang.Deprecated
        public static void drawRect(androidx.compose.ui.graphics.Canvas r0, androidx.compose.ui.geometry.Rect r1, androidx.compose.ui.graphics.Paint r2) {
                androidx.compose.ui.graphics.Canvas.access$drawRect$jd(r0, r1, r2)
                return
        }

        public static /* synthetic */ void scale$default(androidx.compose.ui.graphics.Canvas r0, float r1, float r2, int r3, java.lang.Object r4) {
                androidx.compose.ui.graphics.Canvas.scale$default(r0, r1, r2, r3, r4)
                return
        }

        @java.lang.Deprecated
        public static void skewRad(androidx.compose.ui.graphics.Canvas r0, float r1, float r2) {
                androidx.compose.ui.graphics.Canvas.access$skewRad$jd(r0, r1, r2)
                return
        }
    }

    /* renamed from: access$clipRect-mtrdD-E$jd  reason: not valid java name */
    static /* synthetic */ void m3810access$clipRectmtrdDE$jd(androidx.compose.ui.graphics.Canvas r0, androidx.compose.ui.geometry.Rect r1, int r2) {
            super.m3815clipRectmtrdDE(r1, r2)
            return
    }

    static /* synthetic */ void access$drawArc$jd(androidx.compose.ui.graphics.Canvas r0, androidx.compose.ui.geometry.Rect r1, float r2, float r3, boolean r4, androidx.compose.ui.graphics.Paint r5) {
            super.drawArc(r1, r2, r3, r4, r5)
            return
    }

    static /* synthetic */ void access$drawArcRad$jd(androidx.compose.ui.graphics.Canvas r0, androidx.compose.ui.geometry.Rect r1, float r2, float r3, boolean r4, androidx.compose.ui.graphics.Paint r5) {
            super.drawArcRad(r1, r2, r3, r4, r5)
            return
    }

    static /* synthetic */ void access$drawOval$jd(androidx.compose.ui.graphics.Canvas r0, androidx.compose.ui.geometry.Rect r1, androidx.compose.ui.graphics.Paint r2) {
            super.drawOval(r1, r2)
            return
    }

    static /* synthetic */ void access$drawRect$jd(androidx.compose.ui.graphics.Canvas r0, androidx.compose.ui.geometry.Rect r1, androidx.compose.ui.graphics.Paint r2) {
            super.drawRect(r1, r2)
            return
    }

    static /* synthetic */ void access$skewRad$jd(androidx.compose.ui.graphics.Canvas r0, float r1, float r2) {
            super.skewRad(r1, r2)
            return
    }

    /* renamed from: clipPath-mtrdD-E$default  reason: not valid java name */
    static /* synthetic */ void m3811clipPathmtrdDE$default(androidx.compose.ui.graphics.Canvas r0, androidx.compose.ui.graphics.Path r1, int r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto L10
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            androidx.compose.ui.graphics.ClipOp$Companion r2 = androidx.compose.ui.graphics.ClipOp.Companion
            int r2 = r2.m3829getIntersectrtfAjoo()
        Lc:
            r0.mo3693clipPathmtrdDE(r1, r2)
            return
        L10:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: clipRect-N_I0leg$default  reason: not valid java name */
    static /* synthetic */ void m3812clipRectN_I0leg$default(androidx.compose.ui.graphics.Canvas r6, float r7, float r8, float r9, float r10, int r11, int r12, java.lang.Object r13) {
            if (r13 != 0) goto L16
            r12 = r12 & 16
            if (r12 == 0) goto Lc
            androidx.compose.ui.graphics.ClipOp$Companion r11 = androidx.compose.ui.graphics.ClipOp.Companion
            int r11 = r11.m3829getIntersectrtfAjoo()
        Lc:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r0.mo3694clipRectN_I0leg(r1, r2, r3, r4, r5)
            return
        L16:
            java.lang.UnsupportedOperationException r6 = new java.lang.UnsupportedOperationException
            java.lang.String r7 = "Super calls with default arguments not supported in this target, function: clipRect-N_I0leg"
            r6.<init>(r7)
            throw r6
    }

    /* renamed from: clipRect-mtrdD-E$default  reason: not valid java name */
    static /* synthetic */ void m3813clipRectmtrdDE$default(androidx.compose.ui.graphics.Canvas r0, androidx.compose.ui.geometry.Rect r1, int r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto L10
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            androidx.compose.ui.graphics.ClipOp$Companion r2 = androidx.compose.ui.graphics.ClipOp.Companion
            int r2 = r2.m3829getIntersectrtfAjoo()
        Lc:
            r0.m3815clipRectmtrdDE(r1, r2)
            return
        L10:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: clipRect-mtrdD-E"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: drawImageRect-HPBpro0$default  reason: not valid java name */
    static /* synthetic */ void m3814drawImageRectHPBpro0$default(androidx.compose.ui.graphics.Canvas r13, androidx.compose.ui.graphics.ImageBitmap r14, long r15, long r17, long r19, long r21, androidx.compose.ui.graphics.Paint r23, int r24, java.lang.Object r25) {
            if (r25 != 0) goto L41
            r0 = r24 & 2
            if (r0 == 0) goto Le
            androidx.compose.ui.unit.IntOffset$Companion r0 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = r0.m6437getZeronOccac()
            r4 = r0
            goto Lf
        Le:
            r4 = r15
        Lf:
            r0 = r24 & 4
            if (r0 == 0) goto L21
            int r0 = r14.getWidth()
            int r1 = r14.getHeight()
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r1)
            r6 = r0
            goto L23
        L21:
            r6 = r17
        L23:
            r0 = r24 & 8
            if (r0 == 0) goto L2f
            androidx.compose.ui.unit.IntOffset$Companion r0 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = r0.m6437getZeronOccac()
            r8 = r0
            goto L31
        L2f:
            r8 = r19
        L31:
            r0 = r24 & 16
            if (r0 == 0) goto L37
            r10 = r6
            goto L39
        L37:
            r10 = r21
        L39:
            r2 = r13
            r3 = r14
            r12 = r23
            r2.mo3698drawImageRectHPBpro0(r3, r4, r6, r8, r10, r12)
            return
        L41:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: drawImageRect-HPBpro0"
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ void scale$default(androidx.compose.ui.graphics.Canvas r0, float r1, float r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lb
            r3 = r3 & 2
            if (r3 == 0) goto L7
            r2 = r1
        L7:
            r0.scale(r1, r2)
            return
        Lb:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: scale"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: clipPath-mtrdD-E */
    void mo3693clipPathmtrdDE(androidx.compose.ui.graphics.Path r1, int r2);

    /* renamed from: clipRect-N_I0leg */
    void mo3694clipRectN_I0leg(float r1, float r2, float r3, float r4, int r5);

    /* renamed from: clipRect-mtrdD-E  reason: not valid java name */
    default void m3815clipRectmtrdDE(androidx.compose.ui.geometry.Rect r7, int r8) {
            r6 = this;
            float r1 = r7.getLeft()
            float r2 = r7.getTop()
            float r3 = r7.getRight()
            float r4 = r7.getBottom()
            r0 = r6
            r5 = r8
            r0.mo3694clipRectN_I0leg(r1, r2, r3, r4, r5)
            return
    }

    /* renamed from: concat-58bKbWc */
    void mo3695concat58bKbWc(float[] r1);

    void disableZ();

    void drawArc(float r1, float r2, float r3, float r4, float r5, float r6, boolean r7, androidx.compose.ui.graphics.Paint r8);

    default void drawArc(androidx.compose.ui.geometry.Rect r10, float r11, float r12, boolean r13, androidx.compose.ui.graphics.Paint r14) {
            r9 = this;
            float r1 = r10.getLeft()
            float r2 = r10.getTop()
            float r3 = r10.getRight()
            float r4 = r10.getBottom()
            r0 = r9
            r5 = r11
            r6 = r12
            r7 = r13
            r8 = r14
            r0.drawArc(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    default void drawArcRad(androidx.compose.ui.geometry.Rect r7, float r8, float r9, boolean r10, androidx.compose.ui.graphics.Paint r11) {
            r6 = this;
            float r2 = androidx.compose.ui.graphics.DegreesKt.degrees(r8)
            float r3 = androidx.compose.ui.graphics.DegreesKt.degrees(r9)
            r0 = r6
            r1 = r7
            r4 = r10
            r5 = r11
            r0.drawArc(r1, r2, r3, r4, r5)
            return
    }

    /* renamed from: drawCircle-9KIMszo */
    void mo3696drawCircle9KIMszo(long r1, float r3, androidx.compose.ui.graphics.Paint r4);

    /* renamed from: drawImage-d-4ec7I */
    void mo3697drawImaged4ec7I(androidx.compose.ui.graphics.ImageBitmap r1, long r2, androidx.compose.ui.graphics.Paint r4);

    /* renamed from: drawImageRect-HPBpro0 */
    void mo3698drawImageRectHPBpro0(androidx.compose.ui.graphics.ImageBitmap r1, long r2, long r4, long r6, long r8, androidx.compose.ui.graphics.Paint r10);

    /* renamed from: drawLine-Wko1d7g */
    void mo3699drawLineWko1d7g(long r1, long r3, androidx.compose.ui.graphics.Paint r5);

    void drawOval(float r1, float r2, float r3, float r4, androidx.compose.ui.graphics.Paint r5);

    default void drawOval(androidx.compose.ui.geometry.Rect r7, androidx.compose.ui.graphics.Paint r8) {
            r6 = this;
            float r1 = r7.getLeft()
            float r2 = r7.getTop()
            float r3 = r7.getRight()
            float r4 = r7.getBottom()
            r0 = r6
            r5 = r8
            r0.drawOval(r1, r2, r3, r4, r5)
            return
    }

    void drawPath(androidx.compose.ui.graphics.Path r1, androidx.compose.ui.graphics.Paint r2);

    /* renamed from: drawPoints-O7TthRY */
    void mo3700drawPointsO7TthRY(int r1, java.util.List<androidx.compose.ui.geometry.Offset> r2, androidx.compose.ui.graphics.Paint r3);

    /* renamed from: drawRawPoints-O7TthRY */
    void mo3701drawRawPointsO7TthRY(int r1, float[] r2, androidx.compose.ui.graphics.Paint r3);

    void drawRect(float r1, float r2, float r3, float r4, androidx.compose.ui.graphics.Paint r5);

    default void drawRect(androidx.compose.ui.geometry.Rect r7, androidx.compose.ui.graphics.Paint r8) {
            r6 = this;
            float r1 = r7.getLeft()
            float r2 = r7.getTop()
            float r3 = r7.getRight()
            float r4 = r7.getBottom()
            r0 = r6
            r5 = r8
            r0.drawRect(r1, r2, r3, r4, r5)
            return
    }

    void drawRoundRect(float r1, float r2, float r3, float r4, float r5, float r6, androidx.compose.ui.graphics.Paint r7);

    /* renamed from: drawVertices-TPEHhCM */
    void mo3702drawVerticesTPEHhCM(androidx.compose.ui.graphics.Vertices r1, int r2, androidx.compose.ui.graphics.Paint r3);

    void enableZ();

    void restore();

    void rotate(float r1);

    void save();

    void saveLayer(androidx.compose.ui.geometry.Rect r1, androidx.compose.ui.graphics.Paint r2);

    void scale(float r1, float r2);

    void skew(float r1, float r2);

    default void skewRad(float r1, float r2) {
            r0 = this;
            float r1 = androidx.compose.ui.graphics.DegreesKt.degrees(r1)
            float r2 = androidx.compose.ui.graphics.DegreesKt.degrees(r2)
            r0.skew(r1, r2)
            return
    }

    void translate(float r1, float r2);
}
