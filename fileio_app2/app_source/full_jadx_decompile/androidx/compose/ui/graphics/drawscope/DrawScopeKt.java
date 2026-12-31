package androidx.compose.ui.graphics.drawscope;
/* compiled from: DrawScope.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aB\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001ab\u0010\f\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001aP\u0010\u0014\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\tH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\\\u0010\u0014\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a!\u0010#\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00010\bH\u0086\b\u001a.\u0010$\u001a\u00020\u0001*\u00020\u00022\u0006\u0010$\u001a\u00020\u000e2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\tH\u0086\b\u001a:\u0010$\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\u000e2\b\b\u0002\u0010&\u001a\u00020\u000e2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\tH\u0086\b\u001aF\u0010$\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\tH\u0086\b\u001aB\u0010'\u001a\u00020\u0001*\u00020\u00022\u0006\u0010(\u001a\u00020\u000e2\b\b\u0002\u0010)\u001a\u00020*2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001aB\u0010-\u001a\u00020\u0001*\u00020\u00022\u0006\u0010.\u001a\u00020\u000e2\b\b\u0002\u0010)\u001a\u00020*2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b/\u0010,\u001aB\u00100\u001a\u00020\u0001*\u00020\u00022\u0006\u00100\u001a\u00020\u000e2\b\b\u0002\u0010)\u001a\u00020*2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b1\u0010,\u001aJ\u00100\u001a\u00020\u0001*\u00020\u00022\u0006\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u000e2\b\b\u0002\u0010)\u001a\u00020*2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\tH\u0086\bø\u0001\u0000¢\u0006\u0004\b4\u00105\u001a:\u00106\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\tH\u0086\b\u001a?\u00107\u001a\u00020\u0001*\u00020\u00022\u0017\u00108\u001a\u0013\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\t2\u0017\u0010:\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0002\b\tH\u0086\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006;"}, d2 = {"clipPath", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "path", "Landroidx/compose/ui/graphics/Path;", "clipOp", "Landroidx/compose/ui/graphics/ClipOp;", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "clipPath-KD09W0M", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/graphics/Path;ILkotlin/jvm/functions/Function1;)V", "clipRect", "left", "", "top", "right", "bottom", "clipRect-rOu3jXo", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFFFILkotlin/jvm/functions/Function1;)V", "draw", "density", "Landroidx/compose/ui/unit/Density;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "size", "Landroidx/compose/ui/geometry/Size;", "draw-GRGpd60", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/graphics/Canvas;JLkotlin/jvm/functions/Function1;)V", "graphicsLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "draw-ymL40Pk", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/graphics/Canvas;JLandroidx/compose/ui/graphics/layer/GraphicsLayer;Lkotlin/jvm/functions/Function1;)V", "drawIntoCanvas", "inset", "horizontal", "vertical", "rotate", "degrees", "pivot", "Landroidx/compose/ui/geometry/Offset;", "rotate-Rg1IO4c", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FJLkotlin/jvm/functions/Function1;)V", "rotateRad", "radians", "rotateRad-Rg1IO4c", "scale", "scale-Rg1IO4c", "scaleX", "scaleY", "scale-Fgt4K4Q", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;FFJLkotlin/jvm/functions/Function1;)V", "translate", "withTransform", "transformBlock", "Landroidx/compose/ui/graphics/drawscope/DrawTransform;", "drawBlock", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DrawScopeKt {
    /* renamed from: clipPath-KD09W0M  reason: not valid java name */
    public static final void m4436clipPathKD09W0M(androidx.compose.ui.graphics.drawscope.DrawScope r5, androidx.compose.ui.graphics.Path r6, int r7, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r8) {
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r5.getDrawContext()
            long r1 = r0.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r3 = r0.getCanvas()
            r3.save()
            r3 = 1
            androidx.compose.ui.graphics.drawscope.DrawTransform r4 = r0.getTransform()     // Catch: java.lang.Throwable -> L2b
            r4.mo4319clipPathmtrdDE(r6, r7)     // Catch: java.lang.Throwable -> L2b
            r8.invoke(r5)     // Catch: java.lang.Throwable -> L2b
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            androidx.compose.ui.graphics.Canvas r5 = r0.getCanvas()
            r5.restore()
            r0.mo4318setSizeuvyYCjk(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            return
        L2b:
            r5 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            androidx.compose.ui.graphics.Canvas r6 = r0.getCanvas()
            r6.restore()
            r0.mo4318setSizeuvyYCjk(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            throw r5
    }

    /* renamed from: clipPath-KD09W0M$default  reason: not valid java name */
    public static /* synthetic */ void m4437clipPathKD09W0M$default(androidx.compose.ui.graphics.drawscope.DrawScope r3, androidx.compose.ui.graphics.Path r4, int r5, kotlin.jvm.functions.Function1 r6, int r7, java.lang.Object r8) {
            r7 = r7 & 2
            if (r7 == 0) goto La
            androidx.compose.ui.graphics.ClipOp$Companion r5 = androidx.compose.ui.graphics.ClipOp.Companion
            int r5 = r5.m3829getIntersectrtfAjoo()
        La:
            androidx.compose.ui.graphics.drawscope.DrawContext r7 = r3.getDrawContext()
            long r0 = r7.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r8 = r7.getCanvas()
            r8.save()
            r8 = 1
            androidx.compose.ui.graphics.drawscope.DrawTransform r2 = r7.getTransform()     // Catch: java.lang.Throwable -> L35
            r2.mo4319clipPathmtrdDE(r4, r5)     // Catch: java.lang.Throwable -> L35
            r6.invoke(r3)     // Catch: java.lang.Throwable -> L35
            kotlin.jvm.internal.InlineMarker.finallyStart(r8)
            androidx.compose.ui.graphics.Canvas r3 = r7.getCanvas()
            r3.restore()
            r7.mo4318setSizeuvyYCjk(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r8)
            return
        L35:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r8)
            androidx.compose.ui.graphics.Canvas r4 = r7.getCanvas()
            r4.restore()
            r7.mo4318setSizeuvyYCjk(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r8)
            throw r3
    }

    /* renamed from: clipRect-rOu3jXo  reason: not valid java name */
    public static final void m4438clipRectrOu3jXo(androidx.compose.ui.graphics.drawscope.DrawScope r11, float r12, float r13, float r14, float r15, int r16, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r17) {
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r11.getDrawContext()
            long r2 = r1.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r0 = r1.getCanvas()
            r0.save()
            r4 = 1
            androidx.compose.ui.graphics.drawscope.DrawTransform r5 = r1.getTransform()     // Catch: java.lang.Throwable -> L34
            r6 = r12
            r7 = r13
            r8 = r14
            r9 = r15
            r10 = r16
            r5.mo4320clipRectN_I0leg(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L34
            r0 = r11
            r5 = r17
            r5.invoke(r11)     // Catch: java.lang.Throwable -> L34
            kotlin.jvm.internal.InlineMarker.finallyStart(r4)
            androidx.compose.ui.graphics.Canvas r0 = r1.getCanvas()
            r0.restore()
            r1.mo4318setSizeuvyYCjk(r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r4)
            return
        L34:
            r0 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r4)
            androidx.compose.ui.graphics.Canvas r5 = r1.getCanvas()
            r5.restore()
            r1.mo4318setSizeuvyYCjk(r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r4)
            throw r0
    }

    /* renamed from: clipRect-rOu3jXo$default  reason: not valid java name */
    public static /* synthetic */ void m4439clipRectrOu3jXo$default(androidx.compose.ui.graphics.drawscope.DrawScope r7, float r8, float r9, float r10, float r11, int r12, kotlin.jvm.functions.Function1 r13, int r14, java.lang.Object r15) {
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L7
            r2 = r0
            goto L8
        L7:
            r2 = r8
        L8:
            r8 = r14 & 2
            if (r8 == 0) goto Le
            r3 = r0
            goto Lf
        Le:
            r3 = r9
        Lf:
            r8 = r14 & 4
            if (r8 == 0) goto L1b
            long r8 = r7.mo4396getSizeNHjbRc()
            float r10 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r8)
        L1b:
            r4 = r10
            r8 = r14 & 8
            if (r8 == 0) goto L28
            long r8 = r7.mo4396getSizeNHjbRc()
            float r11 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r8)
        L28:
            r5 = r11
            r8 = r14 & 16
            if (r8 == 0) goto L33
            androidx.compose.ui.graphics.ClipOp$Companion r8 = androidx.compose.ui.graphics.ClipOp.Companion
            int r12 = r8.m3829getIntersectrtfAjoo()
        L33:
            r6 = r12
            androidx.compose.ui.graphics.drawscope.DrawContext r8 = r7.getDrawContext()
            long r9 = r8.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r11 = r8.getCanvas()
            r11.save()
            r11 = 1
            androidx.compose.ui.graphics.drawscope.DrawTransform r1 = r8.getTransform()     // Catch: java.lang.Throwable -> L5f
            r1.mo4320clipRectN_I0leg(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L5f
            r13.invoke(r7)     // Catch: java.lang.Throwable -> L5f
            kotlin.jvm.internal.InlineMarker.finallyStart(r11)
            androidx.compose.ui.graphics.Canvas r7 = r8.getCanvas()
            r7.restore()
            r8.mo4318setSizeuvyYCjk(r9)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r11)
            return
        L5f:
            r7 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r11)
            androidx.compose.ui.graphics.Canvas r12 = r8.getCanvas()
            r12.restore()
            r8.mo4318setSizeuvyYCjk(r9)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r11)
            throw r7
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Please use a new overload accepting nullable GraphicsLayer")
    /* renamed from: draw-GRGpd60  reason: not valid java name */
    public static final /* synthetic */ void m4440drawGRGpd60(androidx.compose.ui.graphics.drawscope.DrawScope r7, androidx.compose.ui.unit.Density r8, androidx.compose.ui.unit.LayoutDirection r9, androidx.compose.ui.graphics.Canvas r10, long r11, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r13) {
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r7.getDrawContext()
            androidx.compose.ui.unit.Density r0 = r0.getDensity()
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r7.getDrawContext()
            androidx.compose.ui.unit.LayoutDirection r1 = r1.getLayoutDirection()
            androidx.compose.ui.graphics.drawscope.DrawContext r2 = r7.getDrawContext()
            androidx.compose.ui.graphics.Canvas r2 = r2.getCanvas()
            androidx.compose.ui.graphics.drawscope.DrawContext r3 = r7.getDrawContext()
            long r3 = r3.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.drawscope.DrawContext r5 = r7.getDrawContext()
            androidx.compose.ui.graphics.layer.GraphicsLayer r5 = r5.getGraphicsLayer()
            androidx.compose.ui.graphics.drawscope.DrawContext r6 = r7.getDrawContext()
            r6.setDensity(r8)
            r6.setLayoutDirection(r9)
            r6.setCanvas(r10)
            r6.mo4318setSizeuvyYCjk(r11)
            r8 = 0
            r6.setGraphicsLayer(r8)
            r10.save()
            r8 = 1
            r13.invoke(r7)     // Catch: java.lang.Throwable -> L60
            kotlin.jvm.internal.InlineMarker.finallyStart(r8)
            r10.restore()
            androidx.compose.ui.graphics.drawscope.DrawContext r7 = r7.getDrawContext()
            r7.setDensity(r0)
            r7.setLayoutDirection(r1)
            r7.setCanvas(r2)
            r7.mo4318setSizeuvyYCjk(r3)
            r7.setGraphicsLayer(r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r8)
            return
        L60:
            r9 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r8)
            r10.restore()
            androidx.compose.ui.graphics.drawscope.DrawContext r7 = r7.getDrawContext()
            r7.setDensity(r0)
            r7.setLayoutDirection(r1)
            r7.setCanvas(r2)
            r7.mo4318setSizeuvyYCjk(r3)
            r7.setGraphicsLayer(r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r8)
            throw r9
    }

    /* renamed from: draw-ymL40Pk  reason: not valid java name */
    public static final void m4441drawymL40Pk(androidx.compose.ui.graphics.drawscope.DrawScope r7, androidx.compose.ui.unit.Density r8, androidx.compose.ui.unit.LayoutDirection r9, androidx.compose.ui.graphics.Canvas r10, long r11, androidx.compose.ui.graphics.layer.GraphicsLayer r13, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r14) {
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r7.getDrawContext()
            androidx.compose.ui.unit.Density r0 = r0.getDensity()
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r7.getDrawContext()
            androidx.compose.ui.unit.LayoutDirection r1 = r1.getLayoutDirection()
            androidx.compose.ui.graphics.drawscope.DrawContext r2 = r7.getDrawContext()
            androidx.compose.ui.graphics.Canvas r2 = r2.getCanvas()
            androidx.compose.ui.graphics.drawscope.DrawContext r3 = r7.getDrawContext()
            long r3 = r3.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.drawscope.DrawContext r5 = r7.getDrawContext()
            androidx.compose.ui.graphics.layer.GraphicsLayer r5 = r5.getGraphicsLayer()
            androidx.compose.ui.graphics.drawscope.DrawContext r6 = r7.getDrawContext()
            r6.setDensity(r8)
            r6.setLayoutDirection(r9)
            r6.setCanvas(r10)
            r6.mo4318setSizeuvyYCjk(r11)
            r6.setGraphicsLayer(r13)
            r10.save()
            r8 = 1
            r14.invoke(r7)     // Catch: java.lang.Throwable -> L5f
            kotlin.jvm.internal.InlineMarker.finallyStart(r8)
            r10.restore()
            androidx.compose.ui.graphics.drawscope.DrawContext r7 = r7.getDrawContext()
            r7.setDensity(r0)
            r7.setLayoutDirection(r1)
            r7.setCanvas(r2)
            r7.mo4318setSizeuvyYCjk(r3)
            r7.setGraphicsLayer(r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r8)
            return
        L5f:
            r9 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r8)
            r10.restore()
            androidx.compose.ui.graphics.drawscope.DrawContext r7 = r7.getDrawContext()
            r7.setDensity(r0)
            r7.setLayoutDirection(r1)
            r7.setCanvas(r2)
            r7.mo4318setSizeuvyYCjk(r3)
            r7.setGraphicsLayer(r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r8)
            throw r9
    }

    /* renamed from: draw-ymL40Pk$default  reason: not valid java name */
    public static /* synthetic */ void m4442drawymL40Pk$default(androidx.compose.ui.graphics.drawscope.DrawScope r5, androidx.compose.ui.unit.Density r6, androidx.compose.ui.unit.LayoutDirection r7, androidx.compose.ui.graphics.Canvas r8, long r9, androidx.compose.ui.graphics.layer.GraphicsLayer r11, kotlin.jvm.functions.Function1 r12, int r13, java.lang.Object r14) {
            r13 = r13 & 16
            if (r13 == 0) goto L5
            r11 = 0
        L5:
            androidx.compose.ui.graphics.drawscope.DrawContext r13 = r5.getDrawContext()
            androidx.compose.ui.unit.Density r13 = r13.getDensity()
            androidx.compose.ui.graphics.drawscope.DrawContext r14 = r5.getDrawContext()
            androidx.compose.ui.unit.LayoutDirection r14 = r14.getLayoutDirection()
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r5.getDrawContext()
            androidx.compose.ui.graphics.Canvas r0 = r0.getCanvas()
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r5.getDrawContext()
            long r1 = r1.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.drawscope.DrawContext r3 = r5.getDrawContext()
            androidx.compose.ui.graphics.layer.GraphicsLayer r3 = r3.getGraphicsLayer()
            androidx.compose.ui.graphics.drawscope.DrawContext r4 = r5.getDrawContext()
            r4.setDensity(r6)
            r4.setLayoutDirection(r7)
            r4.setCanvas(r8)
            r4.mo4318setSizeuvyYCjk(r9)
            r4.setGraphicsLayer(r11)
            r8.save()
            r6 = 1
            r12.invoke(r5)     // Catch: java.lang.Throwable -> L64
            kotlin.jvm.internal.InlineMarker.finallyStart(r6)
            r8.restore()
            androidx.compose.ui.graphics.drawscope.DrawContext r5 = r5.getDrawContext()
            r5.setDensity(r13)
            r5.setLayoutDirection(r14)
            r5.setCanvas(r0)
            r5.mo4318setSizeuvyYCjk(r1)
            r5.setGraphicsLayer(r3)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r6)
            return
        L64:
            r7 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r6)
            r8.restore()
            androidx.compose.ui.graphics.drawscope.DrawContext r5 = r5.getDrawContext()
            r5.setDensity(r13)
            r5.setLayoutDirection(r14)
            r5.setCanvas(r0)
            r5.mo4318setSizeuvyYCjk(r1)
            r5.setGraphicsLayer(r3)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r6)
            throw r7
    }

    public static final void drawIntoCanvas(androidx.compose.ui.graphics.drawscope.DrawScope r0, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.Canvas, kotlin.Unit> r1) {
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r0.getDrawContext()
            androidx.compose.ui.graphics.Canvas r0 = r0.getCanvas()
            r1.invoke(r0)
            return
    }

    public static final void inset(androidx.compose.ui.graphics.drawscope.DrawScope r1, float r2, float r3, float r4, float r5, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r6) {
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r0 = r0.getTransform()
            r0.inset(r2, r3, r4, r5)
            r0 = 1
            r6.invoke(r1)     // Catch: java.lang.Throwable -> L25
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r1 = r1.getTransform()
            float r2 = -r2
            float r3 = -r3
            float r4 = -r4
            float r5 = -r5
            r1.inset(r2, r3, r4, r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            return
        L25:
            r6 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r1 = r1.getTransform()
            float r2 = -r2
            float r3 = -r3
            float r4 = -r4
            float r5 = -r5
            r1.inset(r2, r3, r4, r5)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            throw r6
    }

    public static final void inset(androidx.compose.ui.graphics.drawscope.DrawScope r1, float r2, float r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r4) {
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r0 = r0.getTransform()
            r0.inset(r2, r3, r2, r3)
            r0 = 1
            r4.invoke(r1)     // Catch: java.lang.Throwable -> L23
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r1 = r1.getTransform()
            float r2 = -r2
            float r3 = -r3
            r1.inset(r2, r3, r2, r3)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            return
        L23:
            r4 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r1 = r1.getTransform()
            float r2 = -r2
            float r3 = -r3
            r1.inset(r2, r3, r2, r3)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            throw r4
    }

    public static final void inset(androidx.compose.ui.graphics.drawscope.DrawScope r1, float r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r3) {
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r0 = r0.getTransform()
            r0.inset(r2, r2, r2, r2)
            r0 = 1
            r3.invoke(r1)     // Catch: java.lang.Throwable -> L22
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r1 = r1.getTransform()
            float r2 = -r2
            r1.inset(r2, r2, r2, r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            return
        L22:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r1 = r1.getTransform()
            float r2 = -r2
            r1.inset(r2, r2, r2, r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            throw r3
    }

    public static /* synthetic */ void inset$default(androidx.compose.ui.graphics.drawscope.DrawScope r1, float r2, float r3, kotlin.jvm.functions.Function1 r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r2 = r0
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lb
            r3 = r0
        Lb:
            androidx.compose.ui.graphics.drawscope.DrawContext r5 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r5 = r5.getTransform()
            r5.inset(r2, r3, r2, r3)
            r5 = 1
            r4.invoke(r1)     // Catch: java.lang.Throwable -> L2e
            kotlin.jvm.internal.InlineMarker.finallyStart(r5)
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r1 = r1.getTransform()
            float r2 = -r2
            float r3 = -r3
            r1.inset(r2, r3, r2, r3)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r5)
            return
        L2e:
            r4 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r5)
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r1 = r1.getTransform()
            float r2 = -r2
            float r3 = -r3
            r1.inset(r2, r3, r2, r3)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r5)
            throw r4
    }

    /* renamed from: rotate-Rg1IO4c  reason: not valid java name */
    public static final void m4443rotateRg1IO4c(androidx.compose.ui.graphics.drawscope.DrawScope r5, float r6, long r7, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r9) {
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r5.getDrawContext()
            long r1 = r0.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r3 = r0.getCanvas()
            r3.save()
            r3 = 1
            androidx.compose.ui.graphics.drawscope.DrawTransform r4 = r0.getTransform()     // Catch: java.lang.Throwable -> L2b
            r4.mo4323rotateUv8p0NA(r6, r7)     // Catch: java.lang.Throwable -> L2b
            r9.invoke(r5)     // Catch: java.lang.Throwable -> L2b
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            androidx.compose.ui.graphics.Canvas r5 = r0.getCanvas()
            r5.restore()
            r0.mo4318setSizeuvyYCjk(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            return
        L2b:
            r5 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            androidx.compose.ui.graphics.Canvas r6 = r0.getCanvas()
            r6.restore()
            r0.mo4318setSizeuvyYCjk(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            throw r5
    }

    /* renamed from: rotate-Rg1IO4c$default  reason: not valid java name */
    public static /* synthetic */ void m4444rotateRg1IO4c$default(androidx.compose.ui.graphics.drawscope.DrawScope r3, float r4, long r5, kotlin.jvm.functions.Function1 r7, int r8, java.lang.Object r9) {
            r8 = r8 & 2
            if (r8 == 0) goto L8
            long r5 = r3.mo4395getCenterF1C5BW0()
        L8:
            androidx.compose.ui.graphics.drawscope.DrawContext r8 = r3.getDrawContext()
            long r0 = r8.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r9 = r8.getCanvas()
            r9.save()
            r9 = 1
            androidx.compose.ui.graphics.drawscope.DrawTransform r2 = r8.getTransform()     // Catch: java.lang.Throwable -> L33
            r2.mo4323rotateUv8p0NA(r4, r5)     // Catch: java.lang.Throwable -> L33
            r7.invoke(r3)     // Catch: java.lang.Throwable -> L33
            kotlin.jvm.internal.InlineMarker.finallyStart(r9)
            androidx.compose.ui.graphics.Canvas r3 = r8.getCanvas()
            r3.restore()
            r8.mo4318setSizeuvyYCjk(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r9)
            return
        L33:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r9)
            androidx.compose.ui.graphics.Canvas r4 = r8.getCanvas()
            r4.restore()
            r8.mo4318setSizeuvyYCjk(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r9)
            throw r3
    }

    /* renamed from: rotateRad-Rg1IO4c  reason: not valid java name */
    public static final void m4445rotateRadRg1IO4c(androidx.compose.ui.graphics.drawscope.DrawScope r5, float r6, long r7, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r9) {
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r5.getDrawContext()
            long r1 = r0.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r3 = r0.getCanvas()
            r3.save()
            r3 = 1
            androidx.compose.ui.graphics.drawscope.DrawTransform r4 = r0.getTransform()     // Catch: java.lang.Throwable -> L2f
            float r6 = androidx.compose.ui.graphics.DegreesKt.degrees(r6)     // Catch: java.lang.Throwable -> L2f
            r4.mo4323rotateUv8p0NA(r6, r7)     // Catch: java.lang.Throwable -> L2f
            r9.invoke(r5)     // Catch: java.lang.Throwable -> L2f
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            androidx.compose.ui.graphics.Canvas r5 = r0.getCanvas()
            r5.restore()
            r0.mo4318setSizeuvyYCjk(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            return
        L2f:
            r5 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            androidx.compose.ui.graphics.Canvas r6 = r0.getCanvas()
            r6.restore()
            r0.mo4318setSizeuvyYCjk(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            throw r5
    }

    /* renamed from: rotateRad-Rg1IO4c$default  reason: not valid java name */
    public static /* synthetic */ void m4446rotateRadRg1IO4c$default(androidx.compose.ui.graphics.drawscope.DrawScope r3, float r4, long r5, kotlin.jvm.functions.Function1 r7, int r8, java.lang.Object r9) {
            r8 = r8 & 2
            if (r8 == 0) goto L8
            long r5 = r3.mo4395getCenterF1C5BW0()
        L8:
            androidx.compose.ui.graphics.drawscope.DrawContext r8 = r3.getDrawContext()
            long r0 = r8.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r9 = r8.getCanvas()
            r9.save()
            r9 = 1
            androidx.compose.ui.graphics.drawscope.DrawTransform r2 = r8.getTransform()     // Catch: java.lang.Throwable -> L37
            float r4 = androidx.compose.ui.graphics.DegreesKt.degrees(r4)     // Catch: java.lang.Throwable -> L37
            r2.mo4323rotateUv8p0NA(r4, r5)     // Catch: java.lang.Throwable -> L37
            r7.invoke(r3)     // Catch: java.lang.Throwable -> L37
            kotlin.jvm.internal.InlineMarker.finallyStart(r9)
            androidx.compose.ui.graphics.Canvas r3 = r8.getCanvas()
            r3.restore()
            r8.mo4318setSizeuvyYCjk(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r9)
            return
        L37:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r9)
            androidx.compose.ui.graphics.Canvas r4 = r8.getCanvas()
            r4.restore()
            r8.mo4318setSizeuvyYCjk(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r9)
            throw r3
    }

    /* renamed from: scale-Fgt4K4Q  reason: not valid java name */
    public static final void m4447scaleFgt4K4Q(androidx.compose.ui.graphics.drawscope.DrawScope r5, float r6, float r7, long r8, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r10) {
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r5.getDrawContext()
            long r1 = r0.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r3 = r0.getCanvas()
            r3.save()
            r3 = 1
            androidx.compose.ui.graphics.drawscope.DrawTransform r4 = r0.getTransform()     // Catch: java.lang.Throwable -> L2b
            r4.mo4324scale0AR0LA0(r6, r7, r8)     // Catch: java.lang.Throwable -> L2b
            r10.invoke(r5)     // Catch: java.lang.Throwable -> L2b
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            androidx.compose.ui.graphics.Canvas r5 = r0.getCanvas()
            r5.restore()
            r0.mo4318setSizeuvyYCjk(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            return
        L2b:
            r5 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            androidx.compose.ui.graphics.Canvas r6 = r0.getCanvas()
            r6.restore()
            r0.mo4318setSizeuvyYCjk(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            throw r5
    }

    /* renamed from: scale-Fgt4K4Q$default  reason: not valid java name */
    public static /* synthetic */ void m4448scaleFgt4K4Q$default(androidx.compose.ui.graphics.drawscope.DrawScope r3, float r4, float r5, long r6, kotlin.jvm.functions.Function1 r8, int r9, java.lang.Object r10) {
            r9 = r9 & 4
            if (r9 == 0) goto L8
            long r6 = r3.mo4395getCenterF1C5BW0()
        L8:
            androidx.compose.ui.graphics.drawscope.DrawContext r9 = r3.getDrawContext()
            long r0 = r9.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r10 = r9.getCanvas()
            r10.save()
            r10 = 1
            androidx.compose.ui.graphics.drawscope.DrawTransform r2 = r9.getTransform()     // Catch: java.lang.Throwable -> L33
            r2.mo4324scale0AR0LA0(r4, r5, r6)     // Catch: java.lang.Throwable -> L33
            r8.invoke(r3)     // Catch: java.lang.Throwable -> L33
            kotlin.jvm.internal.InlineMarker.finallyStart(r10)
            androidx.compose.ui.graphics.Canvas r3 = r9.getCanvas()
            r3.restore()
            r9.mo4318setSizeuvyYCjk(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r10)
            return
        L33:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r10)
            androidx.compose.ui.graphics.Canvas r4 = r9.getCanvas()
            r4.restore()
            r9.mo4318setSizeuvyYCjk(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r10)
            throw r3
    }

    /* renamed from: scale-Rg1IO4c  reason: not valid java name */
    public static final void m4449scaleRg1IO4c(androidx.compose.ui.graphics.drawscope.DrawScope r5, float r6, long r7, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r9) {
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r5.getDrawContext()
            long r1 = r0.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r3 = r0.getCanvas()
            r3.save()
            r3 = 1
            androidx.compose.ui.graphics.drawscope.DrawTransform r4 = r0.getTransform()     // Catch: java.lang.Throwable -> L2b
            r4.mo4324scale0AR0LA0(r6, r6, r7)     // Catch: java.lang.Throwable -> L2b
            r9.invoke(r5)     // Catch: java.lang.Throwable -> L2b
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            androidx.compose.ui.graphics.Canvas r5 = r0.getCanvas()
            r5.restore()
            r0.mo4318setSizeuvyYCjk(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            return
        L2b:
            r5 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            androidx.compose.ui.graphics.Canvas r6 = r0.getCanvas()
            r6.restore()
            r0.mo4318setSizeuvyYCjk(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            throw r5
    }

    /* renamed from: scale-Rg1IO4c$default  reason: not valid java name */
    public static /* synthetic */ void m4450scaleRg1IO4c$default(androidx.compose.ui.graphics.drawscope.DrawScope r3, float r4, long r5, kotlin.jvm.functions.Function1 r7, int r8, java.lang.Object r9) {
            r8 = r8 & 2
            if (r8 == 0) goto L8
            long r5 = r3.mo4395getCenterF1C5BW0()
        L8:
            androidx.compose.ui.graphics.drawscope.DrawContext r8 = r3.getDrawContext()
            long r0 = r8.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r9 = r8.getCanvas()
            r9.save()
            r9 = 1
            androidx.compose.ui.graphics.drawscope.DrawTransform r2 = r8.getTransform()     // Catch: java.lang.Throwable -> L33
            r2.mo4324scale0AR0LA0(r4, r4, r5)     // Catch: java.lang.Throwable -> L33
            r7.invoke(r3)     // Catch: java.lang.Throwable -> L33
            kotlin.jvm.internal.InlineMarker.finallyStart(r9)
            androidx.compose.ui.graphics.Canvas r3 = r8.getCanvas()
            r3.restore()
            r8.mo4318setSizeuvyYCjk(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r9)
            return
        L33:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r9)
            androidx.compose.ui.graphics.Canvas r4 = r8.getCanvas()
            r4.restore()
            r8.mo4318setSizeuvyYCjk(r0)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r9)
            throw r3
    }

    public static final void translate(androidx.compose.ui.graphics.drawscope.DrawScope r1, float r2, float r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r4) {
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r0 = r0.getTransform()
            r0.translate(r2, r3)
            r0 = 1
            r4.invoke(r1)     // Catch: java.lang.Throwable -> L23
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r1 = r1.getTransform()
            float r2 = -r2
            float r3 = -r3
            r1.translate(r2, r3)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            return
        L23:
            r4 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r0)
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r1 = r1.getTransform()
            float r2 = -r2
            float r3 = -r3
            r1.translate(r2, r3)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r0)
            throw r4
    }

    public static /* synthetic */ void translate$default(androidx.compose.ui.graphics.drawscope.DrawScope r1, float r2, float r3, kotlin.jvm.functions.Function1 r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r2 = r0
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lb
            r3 = r0
        Lb:
            androidx.compose.ui.graphics.drawscope.DrawContext r5 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r5 = r5.getTransform()
            r5.translate(r2, r3)
            r5 = 1
            r4.invoke(r1)     // Catch: java.lang.Throwable -> L2e
            kotlin.jvm.internal.InlineMarker.finallyStart(r5)
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r1 = r1.getTransform()
            float r2 = -r2
            float r3 = -r3
            r1.translate(r2, r3)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r5)
            return
        L2e:
            r4 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r5)
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r1 = r1.getTransform()
            float r2 = -r2
            float r3 = -r3
            r1.translate(r2, r3)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r5)
            throw r4
    }

    public static final void withTransform(androidx.compose.ui.graphics.drawscope.DrawScope r5, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawTransform, kotlin.Unit> r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r7) {
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r5.getDrawContext()
            long r1 = r0.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.Canvas r3 = r0.getCanvas()
            r3.save()
            r3 = 1
            androidx.compose.ui.graphics.drawscope.DrawTransform r4 = r0.getTransform()     // Catch: java.lang.Throwable -> L2b
            r6.invoke(r4)     // Catch: java.lang.Throwable -> L2b
            r7.invoke(r5)     // Catch: java.lang.Throwable -> L2b
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            androidx.compose.ui.graphics.Canvas r5 = r0.getCanvas()
            r5.restore()
            r0.mo4318setSizeuvyYCjk(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            return
        L2b:
            r5 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            androidx.compose.ui.graphics.Canvas r6 = r0.getCanvas()
            r6.restore()
            r0.mo4318setSizeuvyYCjk(r1)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            throw r5
    }
}
