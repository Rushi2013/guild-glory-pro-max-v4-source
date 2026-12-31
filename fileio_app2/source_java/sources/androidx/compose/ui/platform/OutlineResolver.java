package androidx.compose.ui.platform;
/* compiled from: OutlineResolver.android.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)J\u0018\u0010*\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u001dø\u0001\u0000¢\u0006\u0004\b,\u0010-J:\u0010.\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010/\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\b2\u0006\u00100\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u001aø\u0001\u0000¢\u0006\u0004\b2\u00103J\b\u00104\u001a\u00020'H\u0002J\u0010\u00105\u001a\u00020'2\u0006\u00106\u001a\u00020\u000eH\u0002J\u0010\u00107\u001a\u00020'2\u0006\u00108\u001a\u000209H\u0002J\u0010\u0010:\u001a\u00020'2\u0006\u0010;\u001a\u00020#H\u0002J0\u0010<\u001a\u00020\b*\u0004\u0018\u00010#2\u0006\u0010=\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020\u001fH\u0002ø\u0001\u0000¢\u0006\u0004\b?\u0010@R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u000e8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000bR\u000e\u0010\u0017\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\u00020\u001aX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u001dX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001bR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006A"}, d2 = {"Landroidx/compose/ui/platform/OutlineResolver;", "", "()V", "androidOutline", "Landroid/graphics/Outline;", "getAndroidOutline", "()Landroid/graphics/Outline;", "<set-?>", "", "cacheIsDirty", "getCacheIsDirty$ui_release", "()Z", "cachedOutline", "cachedRrectPath", "Landroidx/compose/ui/graphics/Path;", "clipPath", "getClipPath", "()Landroidx/compose/ui/graphics/Path;", "isSupportedOutline", "outline", "Landroidx/compose/ui/graphics/Outline;", "outlineClipSupported", "getOutlineClipSupported", "outlineNeeded", "outlinePath", "rectSize", "Landroidx/compose/ui/geometry/Size;", "J", "rectTopLeft", "Landroidx/compose/ui/geometry/Offset;", "roundedCornerRadius", "", "tmpOpPath", "tmpPath", "tmpRoundRect", "Landroidx/compose/ui/geometry/RoundRect;", "tmpTouchPointPath", "usePathForClip", "clipToOutline", "", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "isInOutline", "position", "isInOutline-k-4lQ0M", "(J)Z", "update", "alpha", "elevation", "size", "update-S_szKao", "(Landroidx/compose/ui/graphics/Outline;FZFJ)Z", "updateCache", "updateCacheWithPath", "composePath", "updateCacheWithRect", "rect", "Landroidx/compose/ui/geometry/Rect;", "updateCacheWithRoundRect", "roundRect", "isSameBounds", "offset", "radius", "isSameBounds-4L21HEs", "(Landroidx/compose/ui/geometry/RoundRect;JJF)Z", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class OutlineResolver {
    public static final int $stable = 8;
    private boolean cacheIsDirty;
    private final android.graphics.Outline cachedOutline;
    private androidx.compose.ui.graphics.Path cachedRrectPath;
    private boolean isSupportedOutline;
    private androidx.compose.ui.graphics.Outline outline;
    private boolean outlineNeeded;
    private androidx.compose.ui.graphics.Path outlinePath;
    private long rectSize;
    private long rectTopLeft;
    private float roundedCornerRadius;
    private androidx.compose.ui.graphics.Path tmpOpPath;
    private androidx.compose.ui.graphics.Path tmpPath;
    private androidx.compose.ui.geometry.RoundRect tmpRoundRect;
    private androidx.compose.ui.graphics.Path tmpTouchPointPath;
    private boolean usePathForClip;

    static {
            return
    }

    public OutlineResolver() {
            r2 = this;
            r2.<init>()
            r0 = 1
            r2.isSupportedOutline = r0
            android.graphics.Outline r0 = new android.graphics.Outline
            r0.<init>()
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.setAlpha(r1)
            r2.cachedOutline = r0
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            r2.rectTopLeft = r0
            androidx.compose.ui.geometry.Size$Companion r0 = androidx.compose.ui.geometry.Size.Companion
            long r0 = r0.m3677getZeroNHjbRc()
            r2.rectSize = r0
            return
    }

    /* renamed from: isSameBounds-4L21HEs  reason: not valid java name */
    private final boolean m5564isSameBounds4L21HEs(androidx.compose.ui.geometry.RoundRect r5, long r6, long r8, float r10) {
            r4 = this;
            r0 = 0
            if (r5 == 0) goto L51
            boolean r1 = androidx.compose.ui.geometry.RoundRectKt.isSimple(r5)
            if (r1 != 0) goto La
            goto L51
        La:
            float r1 = r5.getLeft()
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L51
            float r1 = r5.getTop()
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r6)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L51
            float r1 = r5.getRight()
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
            float r3 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r8)
            float r2 = r2 + r3
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L51
            float r1 = r5.getBottom()
            float r6 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r6)
            float r7 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r8)
            float r6 = r6 + r7
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 != 0) goto L51
            long r5 = r5.m3649getTopLeftCornerRadiuskKHJgLs()
            float r5 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r5)
            int r5 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r5 != 0) goto L51
            r0 = 1
        L51:
            return r0
    }

    private final void updateCache() {
            r4 = this;
            boolean r0 = r4.cacheIsDirty
            if (r0 == 0) goto L65
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            r4.rectTopLeft = r0
            r0 = 0
            r4.roundedCornerRadius = r0
            r1 = 0
            r4.outlinePath = r1
            r1 = 0
            r4.cacheIsDirty = r1
            r4.usePathForClip = r1
            androidx.compose.ui.graphics.Outline r1 = r4.outline
            if (r1 == 0) goto L60
            boolean r2 = r4.outlineNeeded
            if (r2 == 0) goto L60
            long r2 = r4.rectSize
            float r2 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r2)
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 <= 0) goto L60
            long r2 = r4.rectSize
            float r2 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r2)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L60
            r0 = 1
            r4.isSupportedOutline = r0
            boolean r0 = r1 instanceof androidx.compose.ui.graphics.Outline.Rectangle
            if (r0 == 0) goto L44
            androidx.compose.ui.graphics.Outline$Rectangle r1 = (androidx.compose.ui.graphics.Outline.Rectangle) r1
            androidx.compose.ui.geometry.Rect r0 = r1.getRect()
            r4.updateCacheWithRect(r0)
            goto L65
        L44:
            boolean r0 = r1 instanceof androidx.compose.ui.graphics.Outline.Rounded
            if (r0 == 0) goto L52
            androidx.compose.ui.graphics.Outline$Rounded r1 = (androidx.compose.ui.graphics.Outline.Rounded) r1
            androidx.compose.ui.geometry.RoundRect r0 = r1.getRoundRect()
            r4.updateCacheWithRoundRect(r0)
            goto L65
        L52:
            boolean r0 = r1 instanceof androidx.compose.ui.graphics.Outline.Generic
            if (r0 == 0) goto L65
            androidx.compose.ui.graphics.Outline$Generic r1 = (androidx.compose.ui.graphics.Outline.Generic) r1
            androidx.compose.ui.graphics.Path r0 = r1.getPath()
            r4.updateCacheWithPath(r0)
            goto L65
        L60:
            android.graphics.Outline r0 = r4.cachedOutline
            r0.setEmpty()
        L65:
            return
    }

    private final void updateCacheWithPath(androidx.compose.ui.graphics.Path r4) {
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            r2 = 1
            if (r0 > r1) goto L19
            boolean r0 = r4.isConvex()
            if (r0 == 0) goto Le
            goto L19
        Le:
            r0 = 0
            r3.isSupportedOutline = r0
            android.graphics.Outline r0 = r3.cachedOutline
            r0.setEmpty()
            r3.usePathForClip = r2
            goto L32
        L19:
            android.graphics.Outline r0 = r3.cachedOutline
            boolean r1 = r4 instanceof androidx.compose.ui.graphics.AndroidPath
            if (r1 == 0) goto L35
            r1 = r4
            androidx.compose.ui.graphics.AndroidPath r1 = (androidx.compose.ui.graphics.AndroidPath) r1
            android.graphics.Path r1 = r1.getInternalPath()
            r0.setConvexPath(r1)
            android.graphics.Outline r0 = r3.cachedOutline
            boolean r0 = r0.canClip()
            r0 = r0 ^ r2
            r3.usePathForClip = r0
        L32:
            r3.outlinePath = r4
            return
        L35:
            java.lang.UnsupportedOperationException r4 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Unable to obtain android.graphics.Path"
            r4.<init>(r0)
            throw r4
    }

    private final void updateCacheWithRect(androidx.compose.ui.geometry.Rect r5) {
            r4 = this;
            float r0 = r5.getLeft()
            float r1 = r5.getTop()
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            r4.rectTopLeft = r0
            float r0 = r5.getWidth()
            float r1 = r5.getHeight()
            long r0 = androidx.compose.ui.geometry.SizeKt.Size(r0, r1)
            r4.rectSize = r0
            android.graphics.Outline r0 = r4.cachedOutline
            float r1 = r5.getLeft()
            int r1 = java.lang.Math.round(r1)
            float r2 = r5.getTop()
            int r2 = java.lang.Math.round(r2)
            float r3 = r5.getRight()
            int r3 = java.lang.Math.round(r3)
            float r5 = r5.getBottom()
            int r5 = java.lang.Math.round(r5)
            r0.setRect(r1, r2, r3, r5)
            return
    }

    private final void updateCacheWithRoundRect(androidx.compose.ui.geometry.RoundRect r9) {
            r8 = this;
            long r0 = r9.m3649getTopLeftCornerRadiuskKHJgLs()
            float r0 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            float r1 = r9.getLeft()
            float r2 = r9.getTop()
            long r1 = androidx.compose.ui.geometry.OffsetKt.Offset(r1, r2)
            r8.rectTopLeft = r1
            float r1 = r9.getWidth()
            float r2 = r9.getHeight()
            long r1 = androidx.compose.ui.geometry.SizeKt.Size(r1, r2)
            r8.rectSize = r1
            boolean r1 = androidx.compose.ui.geometry.RoundRectKt.isSimple(r9)
            if (r1 == 0) goto L53
            android.graphics.Outline r2 = r8.cachedOutline
            float r1 = r9.getLeft()
            int r3 = java.lang.Math.round(r1)
            float r1 = r9.getTop()
            int r4 = java.lang.Math.round(r1)
            float r1 = r9.getRight()
            int r5 = java.lang.Math.round(r1)
            float r9 = r9.getBottom()
            int r6 = java.lang.Math.round(r9)
            r7 = r0
            r2.setRoundRect(r3, r4, r5, r6, r7)
            r8.roundedCornerRadius = r0
            goto L68
        L53:
            androidx.compose.ui.graphics.Path r0 = r8.cachedRrectPath
            if (r0 != 0) goto L5d
            androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            r8.cachedRrectPath = r0
        L5d:
            r0.reset()
            r1 = 2
            r2 = 0
            androidx.compose.ui.graphics.Path.addRoundRect$default(r0, r9, r2, r1, r2)
            r8.updateCacheWithPath(r0)
        L68:
            return
    }

    public final void clipToOutline(androidx.compose.ui.graphics.Canvas r21) {
            r20 = this;
            r7 = r20
            r8 = r21
            androidx.compose.ui.graphics.Path r0 = r20.getClipPath()
            r9 = 0
            r10 = 2
            r11 = 0
            if (r0 == 0) goto L12
            androidx.compose.ui.graphics.Canvas.m3811clipPathmtrdDE$default(r8, r0, r9, r10, r11)
            goto La3
        L12:
            float r6 = r7.roundedCornerRadius
            r12 = 0
            int r0 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
            if (r0 <= 0) goto L72
            androidx.compose.ui.graphics.Path r13 = r7.tmpPath
            androidx.compose.ui.geometry.RoundRect r1 = r7.tmpRoundRect
            if (r13 == 0) goto L2b
            long r2 = r7.rectTopLeft
            long r4 = r7.rectSize
            r0 = r20
            boolean r0 = r0.m5564isSameBounds4L21HEs(r1, r2, r4, r6)
            if (r0 != 0) goto L6e
        L2b:
            long r0 = r7.rectTopLeft
            float r14 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            long r0 = r7.rectTopLeft
            float r15 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            long r0 = r7.rectTopLeft
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            long r1 = r7.rectSize
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r1)
            float r16 = r0 + r1
            long r0 = r7.rectTopLeft
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            long r1 = r7.rectSize
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r1)
            float r17 = r0 + r1
            float r0 = r7.roundedCornerRadius
            long r18 = androidx.compose.ui.geometry.CornerRadiusKt.CornerRadius$default(r0, r12, r10, r11)
            androidx.compose.ui.geometry.RoundRect r0 = androidx.compose.ui.geometry.RoundRectKt.m3653RoundRectgG7oq9Y(r14, r15, r16, r17, r18)
            if (r13 != 0) goto L64
            androidx.compose.ui.graphics.Path r13 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            goto L67
        L64:
            r13.reset()
        L67:
            androidx.compose.ui.graphics.Path.addRoundRect$default(r13, r0, r11, r10, r11)
            r7.tmpRoundRect = r0
            r7.tmpPath = r13
        L6e:
            androidx.compose.ui.graphics.Canvas.m3811clipPathmtrdDE$default(r8, r13, r9, r10, r11)
            goto La3
        L72:
            long r0 = r7.rectTopLeft
            float r9 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            long r0 = r7.rectTopLeft
            float r10 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            long r0 = r7.rectTopLeft
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            long r1 = r7.rectSize
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r1)
            float r11 = r0 + r1
            long r0 = r7.rectTopLeft
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            long r1 = r7.rectSize
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r1)
            float r12 = r0 + r1
            r14 = 16
            r15 = 0
            r13 = 0
            r8 = r21
            androidx.compose.ui.graphics.Canvas.m3812clipRectN_I0leg$default(r8, r9, r10, r11, r12, r13, r14, r15)
        La3:
            return
    }

    public final android.graphics.Outline getAndroidOutline() {
            r1 = this;
            r1.updateCache()
            boolean r0 = r1.outlineNeeded
            if (r0 == 0) goto Lf
            boolean r0 = r1.isSupportedOutline
            if (r0 != 0) goto Lc
            goto Lf
        Lc:
            android.graphics.Outline r0 = r1.cachedOutline
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
    }

    public final boolean getCacheIsDirty$ui_release() {
            r1 = this;
            boolean r0 = r1.cacheIsDirty
            return r0
    }

    public final androidx.compose.ui.graphics.Path getClipPath() {
            r1 = this;
            r1.updateCache()
            androidx.compose.ui.graphics.Path r0 = r1.outlinePath
            return r0
    }

    public final boolean getOutlineClipSupported() {
            r1 = this;
            boolean r0 = r1.usePathForClip
            r0 = r0 ^ 1
            return r0
    }

    /* renamed from: isInOutline-k-4lQ0M  reason: not valid java name */
    public final boolean m5565isInOutlinek4lQ0M(long r4) {
            r3 = this;
            boolean r0 = r3.outlineNeeded
            r1 = 1
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.graphics.Outline r0 = r3.outline
            if (r0 != 0) goto Lb
            return r1
        Lb:
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            androidx.compose.ui.graphics.Path r5 = r3.tmpTouchPointPath
            androidx.compose.ui.graphics.Path r2 = r3.tmpOpPath
            boolean r4 = androidx.compose.ui.platform.ShapeContainingUtilKt.isInOutline(r0, r1, r4, r5, r2)
            return r4
    }

    /* renamed from: update-S_szKao  reason: not valid java name */
    public final boolean m5566updateS_szKao(androidx.compose.ui.graphics.Outline r3, float r4, boolean r5, float r6, long r7) {
            r2 = this;
            android.graphics.Outline r0 = r2.cachedOutline
            r0.setAlpha(r4)
            androidx.compose.ui.graphics.Outline r4 = r2.outline
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r3)
            r0 = r4 ^ 1
            r1 = 1
            if (r4 != 0) goto L14
            r2.outline = r3
            r2.cacheIsDirty = r1
        L14:
            r2.rectSize = r7
            if (r3 == 0) goto L21
            if (r5 != 0) goto L1f
            r3 = 0
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 <= 0) goto L21
        L1f:
            r3 = r1
            goto L22
        L21:
            r3 = 0
        L22:
            boolean r4 = r2.outlineNeeded
            if (r4 == r3) goto L2a
            r2.outlineNeeded = r3
            r2.cacheIsDirty = r1
        L2a:
            return r0
    }
}
