package androidx.compose.foundation;
/* compiled from: Border.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÂ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0007HÂ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\tHÂ\u0003J9\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u0006\u0010\u0015\u001a\u00020\tJ\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J@\u0010\u0018\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0017\u0010\u001e\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u001f¢\u0006\u0002\b\"H\u0086\bø\u0001\u0000¢\u0006\u0004\b#\u0010$R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006%"}, d2 = {"Landroidx/compose/foundation/BorderCache;", "", "imageBitmap", "Landroidx/compose/ui/graphics/ImageBitmap;", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "canvasDrawScope", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "borderPath", "Landroidx/compose/ui/graphics/Path;", "(Landroidx/compose/ui/graphics/ImageBitmap;Landroidx/compose/ui/graphics/Canvas;Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;Landroidx/compose/ui/graphics/Path;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "obtainPath", "toString", "", "drawBorderCache", "Landroidx/compose/ui/draw/CacheDrawScope;", "borderSize", "Landroidx/compose/ui/unit/IntSize;", "config", "Landroidx/compose/ui/graphics/ImageBitmapConfig;", "block", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "Lkotlin/ExtensionFunctionType;", "drawBorderCache-EMwLDEs", "(Landroidx/compose/ui/draw/CacheDrawScope;JILkotlin/jvm/functions/Function1;)Landroidx/compose/ui/graphics/ImageBitmap;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BorderCache {
    private androidx.compose.ui.graphics.Path borderPath;
    private androidx.compose.ui.graphics.Canvas canvas;
    private androidx.compose.ui.graphics.drawscope.CanvasDrawScope canvasDrawScope;
    private androidx.compose.ui.graphics.ImageBitmap imageBitmap;

    public BorderCache() {
            r7 = this;
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public BorderCache(androidx.compose.ui.graphics.ImageBitmap r1, androidx.compose.ui.graphics.Canvas r2, androidx.compose.ui.graphics.drawscope.CanvasDrawScope r3, androidx.compose.ui.graphics.Path r4) {
            r0 = this;
            r0.<init>()
            r0.imageBitmap = r1
            r0.canvas = r2
            r0.canvasDrawScope = r3
            r0.borderPath = r4
            return
    }

    public /* synthetic */ BorderCache(androidx.compose.ui.graphics.ImageBitmap r2, androidx.compose.ui.graphics.Canvas r3, androidx.compose.ui.graphics.drawscope.CanvasDrawScope r4, androidx.compose.ui.graphics.Path r5, int r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r1 = this;
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto L6
            r2 = r0
        L6:
            r7 = r6 & 2
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r7 = r6 & 4
            if (r7 == 0) goto L10
            r4 = r0
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            r5 = r0
        L15:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.Canvas access$getCanvas$p(androidx.compose.foundation.BorderCache r0) {
            androidx.compose.ui.graphics.Canvas r0 = r0.canvas
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.drawscope.CanvasDrawScope access$getCanvasDrawScope$p(androidx.compose.foundation.BorderCache r0) {
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r0.canvasDrawScope
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.ImageBitmap access$getImageBitmap$p(androidx.compose.foundation.BorderCache r0) {
            androidx.compose.ui.graphics.ImageBitmap r0 = r0.imageBitmap
            return r0
    }

    public static final /* synthetic */ void access$setCanvas$p(androidx.compose.foundation.BorderCache r0, androidx.compose.ui.graphics.Canvas r1) {
            r0.canvas = r1
            return
    }

    public static final /* synthetic */ void access$setCanvasDrawScope$p(androidx.compose.foundation.BorderCache r0, androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1) {
            r0.canvasDrawScope = r1
            return
    }

    public static final /* synthetic */ void access$setImageBitmap$p(androidx.compose.foundation.BorderCache r0, androidx.compose.ui.graphics.ImageBitmap r1) {
            r0.imageBitmap = r1
            return
    }

    private final androidx.compose.ui.graphics.ImageBitmap component1() {
            r1 = this;
            androidx.compose.ui.graphics.ImageBitmap r0 = r1.imageBitmap
            return r0
    }

    private final androidx.compose.ui.graphics.Canvas component2() {
            r1 = this;
            androidx.compose.ui.graphics.Canvas r0 = r1.canvas
            return r0
    }

    private final androidx.compose.ui.graphics.drawscope.CanvasDrawScope component3() {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r1.canvasDrawScope
            return r0
    }

    private final androidx.compose.ui.graphics.Path component4() {
            r1 = this;
            androidx.compose.ui.graphics.Path r0 = r1.borderPath
            return r0
    }

    public static /* synthetic */ androidx.compose.foundation.BorderCache copy$default(androidx.compose.foundation.BorderCache r0, androidx.compose.ui.graphics.ImageBitmap r1, androidx.compose.ui.graphics.Canvas r2, androidx.compose.ui.graphics.drawscope.CanvasDrawScope r3, androidx.compose.ui.graphics.Path r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            androidx.compose.ui.graphics.ImageBitmap r1 = r0.imageBitmap
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            androidx.compose.ui.graphics.Canvas r2 = r0.canvas
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r3 = r0.canvasDrawScope
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            androidx.compose.ui.graphics.Path r4 = r0.borderPath
        L18:
            androidx.compose.foundation.BorderCache r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final androidx.compose.foundation.BorderCache copy(androidx.compose.ui.graphics.ImageBitmap r2, androidx.compose.ui.graphics.Canvas r3, androidx.compose.ui.graphics.drawscope.CanvasDrawScope r4, androidx.compose.ui.graphics.Path r5) {
            r1 = this;
            androidx.compose.foundation.BorderCache r0 = new androidx.compose.foundation.BorderCache
            r0.<init>(r2, r3, r4, r5)
            return r0
    }

    /* renamed from: drawBorderCache-EMwLDEs  reason: not valid java name */
    public final androidx.compose.ui.graphics.ImageBitmap m244drawBorderCacheEMwLDEs(androidx.compose.ui.draw.CacheDrawScope r31, long r32, int r34, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r35) {
            r30 = this;
            r0 = r30
            androidx.compose.ui.graphics.ImageBitmap r1 = access$getImageBitmap$p(r30)
            androidx.compose.ui.graphics.Canvas r2 = access$getCanvas$p(r30)
            r3 = 0
            if (r1 == 0) goto L16
            int r4 = r1.mo3707getConfig_sVssgQ()
            androidx.compose.ui.graphics.ImageBitmapConfig r4 = androidx.compose.ui.graphics.ImageBitmapConfig.m4053boximpl(r4)
            goto L17
        L16:
            r4 = r3
        L17:
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r5 = androidx.compose.ui.graphics.ImageBitmapConfig.Companion
            int r5 = r5.m4061getArgb8888_sVssgQ()
            r6 = 0
            if (r4 != 0) goto L22
            r4 = r6
            goto L2a
        L22:
            int r4 = r4.m4059unboximpl()
            boolean r4 = androidx.compose.ui.graphics.ImageBitmapConfig.m4056equalsimpl0(r4, r5)
        L2a:
            if (r4 != 0) goto L3f
            if (r1 == 0) goto L36
            int r3 = r1.mo3707getConfig_sVssgQ()
            androidx.compose.ui.graphics.ImageBitmapConfig r3 = androidx.compose.ui.graphics.ImageBitmapConfig.m4053boximpl(r3)
        L36:
            r4 = r34
            boolean r3 = androidx.compose.ui.graphics.ImageBitmapConfig.m4055equalsimpl(r4, r3)
            if (r3 == 0) goto L42
            goto L41
        L3f:
            r4 = r34
        L41:
            r6 = 1
        L42:
            if (r1 == 0) goto L6a
            if (r2 == 0) goto L6a
            long r7 = r31.m3489getSizeNHjbRc()
            float r3 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r7)
            int r5 = r1.getWidth()
            float r5 = (float) r5
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L6a
            long r7 = r31.m3489getSizeNHjbRc()
            float r3 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r7)
            int r5 = r1.getHeight()
            float r5 = (float) r5
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L6a
            if (r6 != 0) goto L87
        L6a:
            int r7 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r32)
            int r8 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r32)
            r12 = 24
            r13 = 0
            r10 = 0
            r11 = 0
            r9 = r34
            androidx.compose.ui.graphics.ImageBitmap r1 = androidx.compose.ui.graphics.ImageBitmapKt.m4066ImageBitmapx__hDU$default(r7, r8, r9, r10, r11, r12, r13)
            access$setImageBitmap$p(r0, r1)
            androidx.compose.ui.graphics.Canvas r2 = androidx.compose.ui.graphics.CanvasKt.Canvas(r1)
            access$setCanvas$p(r0, r2)
        L87:
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r3 = access$getCanvasDrawScope$p(r30)
            if (r3 != 0) goto L95
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r3 = new androidx.compose.ui.graphics.drawscope.CanvasDrawScope
            r3.<init>()
            access$setCanvasDrawScope$p(r0, r3)
        L95:
            long r9 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r32)
            androidx.compose.ui.unit.LayoutDirection r4 = r31.getLayoutDirection()
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r5 = r3.getDrawParams()
            androidx.compose.ui.unit.Density r15 = r5.component1()
            androidx.compose.ui.unit.LayoutDirection r14 = r5.component2()
            androidx.compose.ui.graphics.Canvas r13 = r5.component3()
            long r11 = r5.m4313component4NHjbRc()
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r5 = r3.getDrawParams()
            r6 = r31
            androidx.compose.ui.unit.Density r6 = (androidx.compose.ui.unit.Density) r6
            r5.setDensity(r6)
            r5.setLayoutDirection(r4)
            r5.setCanvas(r2)
            r5.m4316setSizeuvyYCjk(r9)
            r2.save()
            r7 = r3
            androidx.compose.ui.graphics.drawscope.DrawScope r7 = (androidx.compose.ui.graphics.drawscope.DrawScope) r7
            androidx.compose.ui.graphics.Color$Companion r4 = androidx.compose.ui.graphics.Color.Companion
            long r5 = r4.m3866getBlack0d7_KjU()
            androidx.compose.ui.graphics.BlendMode$Companion r4 = androidx.compose.ui.graphics.BlendMode.Companion
            int r16 = r4.m3755getClear0nO6VwU()
            r17 = 58
            r18 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r4 = r7
            r24 = r7
            r7 = r19
            r25 = r11
            r11 = r21
            r12 = r22
            r27 = r13
            r13 = r23
            r28 = r14
            r14 = r16
            r29 = r15
            r15 = r17
            r16 = r18
            androidx.compose.ui.graphics.drawscope.DrawScope.m4390drawRectnJ9OG0$default(r4, r5, r7, r9, r11, r12, r13, r14, r15, r16)
            r4 = r35
            r5 = r24
            r4.invoke(r5)
            r2.restore()
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r2 = r3.getDrawParams()
            r3 = r29
            r2.setDensity(r3)
            r3 = r28
            r2.setLayoutDirection(r3)
            r3 = r27
            r2.setCanvas(r3)
            r3 = r25
            r2.m4316setSizeuvyYCjk(r3)
            r1.prepareToDraw()
            return r1
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.BorderCache
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.BorderCache r5 = (androidx.compose.foundation.BorderCache) r5
            androidx.compose.ui.graphics.ImageBitmap r1 = r4.imageBitmap
            androidx.compose.ui.graphics.ImageBitmap r3 = r5.imageBitmap
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.graphics.Canvas r1 = r4.canvas
            androidx.compose.ui.graphics.Canvas r3 = r5.canvas
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = r4.canvasDrawScope
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r3 = r5.canvasDrawScope
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            androidx.compose.ui.graphics.Path r1 = r4.borderPath
            androidx.compose.ui.graphics.Path r5 = r5.borderPath
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public int hashCode() {
            r3 = this;
            androidx.compose.ui.graphics.ImageBitmap r0 = r3.imageBitmap
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            androidx.compose.ui.graphics.Canvas r2 = r3.canvas
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r2 = r3.canvasDrawScope
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            androidx.compose.ui.graphics.Path r2 = r3.borderPath
            if (r2 != 0) goto L2c
            goto L30
        L2c:
            int r1 = r2.hashCode()
        L30:
            int r0 = r0 + r1
            return r0
    }

    public final androidx.compose.ui.graphics.Path obtainPath() {
            r1 = this;
            androidx.compose.ui.graphics.Path r0 = r1.borderPath
            if (r0 != 0) goto La
            androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            r1.borderPath = r0
        La:
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BorderCache(imageBitmap="
            r0.<init>(r1)
            androidx.compose.ui.graphics.ImageBitmap r1 = r2.imageBitmap
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", canvas="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.graphics.Canvas r1 = r2.canvas
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", canvasDrawScope="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = r2.canvasDrawScope
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", borderPath="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.graphics.Path r1 = r2.borderPath
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
