package androidx.compose.foundation;
/* compiled from: AndroidOverscroll.android.kt */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B.\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0002\b\u000b¢\u0006\u0002\u0010\fJ\u001c\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\n\u0010\u0016\u001a\u00060\u0017j\u0002`\u0018H\u0002J\u001c\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u00152\n\u0010\u0016\u001a\u00060\u0017j\u0002`\u0018H\u0002J\u001c\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u00152\n\u0010\u0016\u001a\u00060\u0017j\u0002`\u0018H\u0002J\u001c\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00152\n\u0010\u0016\u001a\u00060\u0017j\u0002`\u0018H\u0002J$\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00152\n\u0010\u0016\u001a\u00060\u0017j\u0002`\u0018H\u0002J\b\u0010#\u001a\u00020\u0013H\u0002J\b\u0010$\u001a\u00020\u0013H\u0002J\f\u0010%\u001a\u00020\n*\u00020&H\u0016R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006'"}, d2 = {"Landroidx/compose/foundation/DrawStretchOverscrollModifier;", "Landroidx/compose/ui/draw/DrawModifier;", "Landroidx/compose/ui/platform/InspectorValueInfo;", "overscrollEffect", "Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;", "edgeEffectWrapper", "Landroidx/compose/foundation/EdgeEffectWrapper;", "inspectorInfo", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;Landroidx/compose/foundation/EdgeEffectWrapper;Lkotlin/jvm/functions/Function1;)V", "_renderNode", "Landroid/graphics/RenderNode;", "renderNode", "getRenderNode", "()Landroid/graphics/RenderNode;", "drawBottomStretch", "", "bottom", "Landroid/widget/EdgeEffect;", "canvas", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "drawLeftStretch", "left", "drawRightStretch", "right", "drawTopStretch", "top", "drawWithRotation", "rotationDegrees", "", "edgeEffect", "shouldDrawHorizontalStretch", "shouldDrawVerticalStretch", "draw", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DrawStretchOverscrollModifier extends androidx.compose.ui.platform.InspectorValueInfo implements androidx.compose.ui.draw.DrawModifier {
    private android.graphics.RenderNode _renderNode;
    private final androidx.compose.foundation.EdgeEffectWrapper edgeEffectWrapper;
    private final androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect overscrollEffect;

    public DrawStretchOverscrollModifier(androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r1, androidx.compose.foundation.EdgeEffectWrapper r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r3) {
            r0 = this;
            r0.<init>(r3)
            r0.overscrollEffect = r1
            r0.edgeEffectWrapper = r2
            return
    }

    private final boolean drawBottomStretch(android.widget.EdgeEffect r2, android.graphics.Canvas r3) {
            r1 = this;
            r0 = 1127481344(0x43340000, float:180.0)
            boolean r2 = r1.drawWithRotation(r0, r2, r3)
            return r2
    }

    private final boolean drawLeftStretch(android.widget.EdgeEffect r2, android.graphics.Canvas r3) {
            r1 = this;
            r0 = 1132920832(0x43870000, float:270.0)
            boolean r2 = r1.drawWithRotation(r0, r2, r3)
            return r2
    }

    private final boolean drawRightStretch(android.widget.EdgeEffect r2, android.graphics.Canvas r3) {
            r1 = this;
            r0 = 1119092736(0x42b40000, float:90.0)
            boolean r2 = r1.drawWithRotation(r0, r2, r3)
            return r2
    }

    private final boolean drawTopStretch(android.widget.EdgeEffect r2, android.graphics.Canvas r3) {
            r1 = this;
            r0 = 0
            boolean r2 = r1.drawWithRotation(r0, r2, r3)
            return r2
    }

    private final boolean drawWithRotation(float r2, android.widget.EdgeEffect r3, android.graphics.Canvas r4) {
            r1 = this;
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto La
            boolean r2 = r3.draw(r4)
            return r2
        La:
            int r0 = r4.save()
            r4.rotate(r2)
            boolean r2 = r3.draw(r4)
            r4.restoreToCount(r0)
            return r2
    }

    private final android.graphics.RenderNode getRenderNode() {
            r2 = this;
            android.graphics.RenderNode r0 = r2._renderNode
            if (r0 != 0) goto Ld
            android.graphics.RenderNode r0 = new android.graphics.RenderNode
            java.lang.String r1 = "AndroidEdgeEffectOverscrollEffect"
            r0.<init>(r1)
            r2._renderNode = r0
        Ld:
            return r0
    }

    private final boolean shouldDrawHorizontalStretch() {
            r2 = this;
            androidx.compose.foundation.EdgeEffectWrapper r0 = r2.edgeEffectWrapper
            boolean r1 = r0.isLeftAnimating()
            if (r1 != 0) goto L1d
            boolean r1 = r0.isLeftNegationStretched()
            if (r1 != 0) goto L1d
            boolean r1 = r0.isRightAnimating()
            if (r1 != 0) goto L1d
            boolean r0 = r0.isRightNegationStretched()
            if (r0 == 0) goto L1b
            goto L1d
        L1b:
            r0 = 0
            goto L1e
        L1d:
            r0 = 1
        L1e:
            return r0
    }

    private final boolean shouldDrawVerticalStretch() {
            r2 = this;
            androidx.compose.foundation.EdgeEffectWrapper r0 = r2.edgeEffectWrapper
            boolean r1 = r0.isTopAnimating()
            if (r1 != 0) goto L1d
            boolean r1 = r0.isTopNegationStretched()
            if (r1 != 0) goto L1d
            boolean r1 = r0.isBottomAnimating()
            if (r1 != 0) goto L1d
            boolean r0 = r0.isBottomNegationStretched()
            if (r0 == 0) goto L1b
            goto L1d
        L1b:
            r0 = 0
            goto L1e
        L1d:
            r0 = 1
        L1e:
            return r0
    }

    @Override // androidx.compose.ui.draw.DrawModifier
    public void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r18) {
            r17 = this;
            r1 = r17
            r0 = r18
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r2 = r1.overscrollEffect
            long r3 = r18.mo4396getSizeNHjbRc()
            r2.m220updateSizeuvyYCjk$foundation_release(r3)
            long r2 = r18.mo4396getSizeNHjbRc()
            boolean r2 = androidx.compose.ui.geometry.Size.m3670isEmptyimpl(r2)
            if (r2 == 0) goto L1b
            r18.drawContent()
            return
        L1b:
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r2 = r1.overscrollEffect
            androidx.compose.runtime.MutableState r2 = r2.getRedrawSignal$foundation_release()
            r2.getValue()
            float r2 = androidx.compose.foundation.ClipScrollableContainerKt.getMaxSupportedElevation()
            float r2 = r0.mo373toPx0680j_4(r2)
            androidx.compose.ui.graphics.drawscope.DrawContext r3 = r18.getDrawContext()
            androidx.compose.ui.graphics.Canvas r3 = r3.getCanvas()
            android.graphics.Canvas r3 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.getNativeCanvas(r3)
            androidx.compose.foundation.EdgeEffectWrapper r4 = r1.edgeEffectWrapper
            boolean r5 = r17.shouldDrawVerticalStretch()
            boolean r6 = r17.shouldDrawHorizontalStretch()
            r7 = 0
            if (r5 == 0) goto L57
            if (r6 == 0) goto L57
            android.graphics.RenderNode r8 = r17.getRenderNode()
            int r9 = r3.getWidth()
            int r10 = r3.getHeight()
            r8.setPosition(r7, r7, r9, r10)
            goto L88
        L57:
            if (r5 == 0) goto L70
            android.graphics.RenderNode r8 = r17.getRenderNode()
            int r9 = r3.getWidth()
            int r10 = kotlin.math.MathKt.roundToInt(r2)
            int r10 = r10 * 2
            int r9 = r9 + r10
            int r10 = r3.getHeight()
            r8.setPosition(r7, r7, r9, r10)
            goto L88
        L70:
            if (r6 == 0) goto L292
            android.graphics.RenderNode r8 = r17.getRenderNode()
            int r9 = r3.getWidth()
            int r10 = r3.getHeight()
            int r11 = kotlin.math.MathKt.roundToInt(r2)
            int r11 = r11 * 2
            int r10 = r10 + r11
            r8.setPosition(r7, r7, r9, r10)
        L88:
            android.graphics.RenderNode r8 = r17.getRenderNode()
            android.graphics.RecordingCanvas r8 = r8.beginRecording()
            boolean r9 = r4.isLeftNegationStretched()
            if (r9 == 0) goto La3
            android.widget.EdgeEffect r9 = r4.getOrCreateLeftEffectNegation()
            r10 = r8
            android.graphics.Canvas r10 = (android.graphics.Canvas) r10
            r1.drawRightStretch(r9, r10)
            r9.finish()
        La3:
            boolean r9 = r4.isLeftAnimating()
            r10 = 1
            if (r9 == 0) goto Ld7
            android.widget.EdgeEffect r9 = r4.getOrCreateLeftEffect()
            r11 = r8
            android.graphics.Canvas r11 = (android.graphics.Canvas) r11
            boolean r11 = r1.drawLeftStretch(r9, r11)
            boolean r12 = r4.isLeftStretched()
            if (r12 == 0) goto Ld8
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r12 = r1.overscrollEffect
            long r12 = r12.m219displacementF1C5BW0$foundation_release()
            float r12 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r12)
            androidx.compose.foundation.EdgeEffectCompat r13 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            android.widget.EdgeEffect r14 = r4.getOrCreateLeftEffectNegation()
            androidx.compose.foundation.EdgeEffectCompat r15 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            float r9 = r15.getDistanceCompat(r9)
            float r15 = (float) r10
            float r15 = r15 - r12
            r13.onPullDistanceCompat(r14, r9, r15)
            goto Ld8
        Ld7:
            r11 = r7
        Ld8:
            boolean r9 = r4.isTopNegationStretched()
            if (r9 == 0) goto Leb
            android.widget.EdgeEffect r9 = r4.getOrCreateTopEffectNegation()
            r12 = r8
            android.graphics.Canvas r12 = (android.graphics.Canvas) r12
            r1.drawBottomStretch(r9, r12)
            r9.finish()
        Leb:
            boolean r9 = r4.isTopAnimating()
            if (r9 == 0) goto L123
            android.widget.EdgeEffect r9 = r4.getOrCreateTopEffect()
            r12 = r8
            android.graphics.Canvas r12 = (android.graphics.Canvas) r12
            boolean r12 = r1.drawTopStretch(r9, r12)
            if (r12 != 0) goto L103
            if (r11 == 0) goto L101
            goto L103
        L101:
            r11 = r7
            goto L104
        L103:
            r11 = r10
        L104:
            boolean r12 = r4.isTopStretched()
            if (r12 == 0) goto L123
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r12 = r1.overscrollEffect
            long r12 = r12.m219displacementF1C5BW0$foundation_release()
            float r12 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r12)
            androidx.compose.foundation.EdgeEffectCompat r13 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            android.widget.EdgeEffect r14 = r4.getOrCreateTopEffectNegation()
            androidx.compose.foundation.EdgeEffectCompat r15 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            float r9 = r15.getDistanceCompat(r9)
            r13.onPullDistanceCompat(r14, r9, r12)
        L123:
            boolean r9 = r4.isRightNegationStretched()
            if (r9 == 0) goto L136
            android.widget.EdgeEffect r9 = r4.getOrCreateRightEffectNegation()
            r12 = r8
            android.graphics.Canvas r12 = (android.graphics.Canvas) r12
            r1.drawLeftStretch(r9, r12)
            r9.finish()
        L136:
            boolean r9 = r4.isRightAnimating()
            if (r9 == 0) goto L16e
            android.widget.EdgeEffect r9 = r4.getOrCreateRightEffect()
            r12 = r8
            android.graphics.Canvas r12 = (android.graphics.Canvas) r12
            boolean r12 = r1.drawRightStretch(r9, r12)
            if (r12 != 0) goto L14e
            if (r11 == 0) goto L14c
            goto L14e
        L14c:
            r11 = r7
            goto L14f
        L14e:
            r11 = r10
        L14f:
            boolean r12 = r4.isRightStretched()
            if (r12 == 0) goto L16e
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r12 = r1.overscrollEffect
            long r12 = r12.m219displacementF1C5BW0$foundation_release()
            float r12 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r12)
            androidx.compose.foundation.EdgeEffectCompat r13 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            android.widget.EdgeEffect r14 = r4.getOrCreateRightEffectNegation()
            androidx.compose.foundation.EdgeEffectCompat r15 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            float r9 = r15.getDistanceCompat(r9)
            r13.onPullDistanceCompat(r14, r9, r12)
        L16e:
            boolean r9 = r4.isBottomNegationStretched()
            if (r9 == 0) goto L181
            android.widget.EdgeEffect r9 = r4.getOrCreateBottomEffectNegation()
            r12 = r8
            android.graphics.Canvas r12 = (android.graphics.Canvas) r12
            r1.drawTopStretch(r9, r12)
            r9.finish()
        L181:
            boolean r9 = r4.isBottomAnimating()
            if (r9 == 0) goto L1b9
            android.widget.EdgeEffect r9 = r4.getOrCreateBottomEffect()
            r12 = r8
            android.graphics.Canvas r12 = (android.graphics.Canvas) r12
            boolean r12 = r1.drawBottomStretch(r9, r12)
            if (r12 != 0) goto L196
            if (r11 == 0) goto L197
        L196:
            r7 = r10
        L197:
            boolean r11 = r4.isBottomStretched()
            if (r11 == 0) goto L1b8
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r11 = r1.overscrollEffect
            long r11 = r11.m219displacementF1C5BW0$foundation_release()
            float r11 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r11)
            androidx.compose.foundation.EdgeEffectCompat r12 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            android.widget.EdgeEffect r4 = r4.getOrCreateBottomEffectNegation()
            androidx.compose.foundation.EdgeEffectCompat r13 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            float r9 = r13.getDistanceCompat(r9)
            float r10 = (float) r10
            float r10 = r10 - r11
            r12.onPullDistanceCompat(r4, r9, r10)
        L1b8:
            r11 = r7
        L1b9:
            if (r11 == 0) goto L1c0
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r4 = r1.overscrollEffect
            r4.invalidateOverscroll$foundation_release()
        L1c0:
            r4 = 0
            if (r6 == 0) goto L1c5
            r6 = r4
            goto L1c6
        L1c5:
            r6 = r2
        L1c6:
            if (r5 == 0) goto L1c9
            r2 = r4
        L1c9:
            r4 = r0
            androidx.compose.ui.graphics.drawscope.DrawScope r4 = (androidx.compose.ui.graphics.drawscope.DrawScope) r4
            androidx.compose.ui.unit.LayoutDirection r5 = r18.getLayoutDirection()
            android.graphics.Canvas r8 = (android.graphics.Canvas) r8
            androidx.compose.ui.graphics.Canvas r7 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.Canvas(r8)
            long r8 = r18.mo4396getSizeNHjbRc()
            androidx.compose.ui.graphics.drawscope.DrawContext r10 = r4.getDrawContext()
            androidx.compose.ui.unit.Density r10 = r10.getDensity()
            androidx.compose.ui.graphics.drawscope.DrawContext r11 = r4.getDrawContext()
            androidx.compose.ui.unit.LayoutDirection r11 = r11.getLayoutDirection()
            androidx.compose.ui.graphics.drawscope.DrawContext r12 = r4.getDrawContext()
            androidx.compose.ui.graphics.Canvas r12 = r12.getCanvas()
            androidx.compose.ui.graphics.drawscope.DrawContext r13 = r4.getDrawContext()
            long r13 = r13.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.drawscope.DrawContext r15 = r4.getDrawContext()
            androidx.compose.ui.graphics.layer.GraphicsLayer r15 = r15.getGraphicsLayer()
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r4.getDrawContext()
            r16 = r3
            r3 = r0
            androidx.compose.ui.unit.Density r3 = (androidx.compose.ui.unit.Density) r3
            r1.setDensity(r3)
            r1.setLayoutDirection(r5)
            r1.setCanvas(r7)
            r1.mo4318setSizeuvyYCjk(r8)
            r3 = 0
            r1.setGraphicsLayer(r3)
            r7.save()
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r4.getDrawContext()     // Catch: java.lang.Throwable -> L27a
            androidx.compose.ui.graphics.drawscope.DrawTransform r1 = r1.getTransform()     // Catch: java.lang.Throwable -> L27a
            r1.translate(r6, r2)     // Catch: java.lang.Throwable -> L27a
            r18.drawContent()     // Catch: java.lang.Throwable -> L26a
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r4.getDrawContext()     // Catch: java.lang.Throwable -> L27a
            androidx.compose.ui.graphics.drawscope.DrawTransform r0 = r0.getTransform()     // Catch: java.lang.Throwable -> L27a
            float r1 = -r6
            float r2 = -r2
            r0.translate(r1, r2)     // Catch: java.lang.Throwable -> L27a
            r7.restore()
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r4.getDrawContext()
            r0.setDensity(r10)
            r0.setLayoutDirection(r11)
            r0.setCanvas(r12)
            r0.mo4318setSizeuvyYCjk(r13)
            r0.setGraphicsLayer(r15)
            android.graphics.RenderNode r0 = r17.getRenderNode()
            r0.endRecording()
            int r0 = r16.save()
            r3 = r16
            r3.translate(r1, r2)
            android.graphics.RenderNode r1 = r17.getRenderNode()
            r3.drawRenderNode(r1)
            r3.restoreToCount(r0)
            return
        L26a:
            r0 = move-exception
            r1 = r0
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r4.getDrawContext()     // Catch: java.lang.Throwable -> L27a
            androidx.compose.ui.graphics.drawscope.DrawTransform r0 = r0.getTransform()     // Catch: java.lang.Throwable -> L27a
            float r3 = -r6
            float r2 = -r2
            r0.translate(r3, r2)     // Catch: java.lang.Throwable -> L27a
            throw r1     // Catch: java.lang.Throwable -> L27a
        L27a:
            r0 = move-exception
            r7.restore()
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r4.getDrawContext()
            r1.setDensity(r10)
            r1.setLayoutDirection(r11)
            r1.setCanvas(r12)
            r1.mo4318setSizeuvyYCjk(r13)
            r1.setGraphicsLayer(r15)
            throw r0
        L292:
            r18.drawContent()
            return
    }
}
