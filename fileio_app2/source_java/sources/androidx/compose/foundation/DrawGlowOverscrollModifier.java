package androidx.compose.foundation;
/* compiled from: AndroidOverscroll.android.kt */
@kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B6\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\b\r¢\u0006\u0002\u0010\u000eJ6\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\n\u0010\u0017\u001a\u00060\u0018j\u0002`\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\f\u0010\u001c\u001a\u00020\f*\u00020\u001dH\u0016J \u0010\u001e\u001a\u00020\u0010*\u00020\u001f2\u0006\u0010 \u001a\u00020\u00162\n\u0010\u0017\u001a\u00060\u0018j\u0002`\u0019H\u0002J \u0010!\u001a\u00020\u0010*\u00020\u001f2\u0006\u0010\"\u001a\u00020\u00162\n\u0010\u0017\u001a\u00060\u0018j\u0002`\u0019H\u0002J \u0010#\u001a\u00020\u0010*\u00020\u001f2\u0006\u0010$\u001a\u00020\u00162\n\u0010\u0017\u001a\u00060\u0018j\u0002`\u0019H\u0002J \u0010%\u001a\u00020\u0010*\u00020\u001f2\u0006\u0010&\u001a\u00020\u00162\n\u0010\u0017\u001a\u00060\u0018j\u0002`\u0019H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006'"}, d2 = {"Landroidx/compose/foundation/DrawGlowOverscrollModifier;", "Landroidx/compose/ui/draw/DrawModifier;", "Landroidx/compose/ui/platform/InspectorValueInfo;", "overscrollEffect", "Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;", "edgeEffectWrapper", "Landroidx/compose/foundation/EdgeEffectWrapper;", "overscrollConfig", "Landroidx/compose/foundation/OverscrollConfiguration;", "inspectorInfo", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;Landroidx/compose/foundation/EdgeEffectWrapper;Landroidx/compose/foundation/OverscrollConfiguration;Lkotlin/jvm/functions/Function1;)V", "drawWithRotationAndOffset", "", "rotationDegrees", "", "offset", "Landroidx/compose/ui/geometry/Offset;", "edgeEffect", "Landroid/widget/EdgeEffect;", "canvas", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "drawWithRotationAndOffset-ubNVwUQ", "(FJLandroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "draw", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "drawBottomGlow", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "bottom", "drawLeftGlow", "left", "drawRightGlow", "right", "drawTopGlow", "top", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DrawGlowOverscrollModifier extends androidx.compose.ui.platform.InspectorValueInfo implements androidx.compose.ui.draw.DrawModifier {
    private final androidx.compose.foundation.EdgeEffectWrapper edgeEffectWrapper;
    private final androidx.compose.foundation.OverscrollConfiguration overscrollConfig;
    private final androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect overscrollEffect;

    public DrawGlowOverscrollModifier(androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r1, androidx.compose.foundation.EdgeEffectWrapper r2, androidx.compose.foundation.OverscrollConfiguration r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r4) {
            r0 = this;
            r0.<init>(r4)
            r0.overscrollEffect = r1
            r0.edgeEffectWrapper = r2
            r0.overscrollConfig = r3
            return
    }

    private final boolean drawBottomGlow(androidx.compose.ui.graphics.drawscope.DrawScope r9, android.widget.EdgeEffect r10, android.graphics.Canvas r11) {
            r8 = this;
            androidx.compose.foundation.OverscrollConfiguration r0 = r8.overscrollConfig
            androidx.compose.foundation.layout.PaddingValues r0 = r0.getDrawPadding()
            float r0 = r0.mo631calculateBottomPaddingD9Ej5fM()
            float r0 = r9.mo373toPx0680j_4(r0)
            long r1 = r9.mo4396getSizeNHjbRc()
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r1)
            float r1 = -r1
            long r2 = r9.mo4396getSizeNHjbRc()
            float r9 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r2)
            float r9 = -r9
            float r9 = r9 + r0
            long r4 = androidx.compose.ui.geometry.OffsetKt.Offset(r1, r9)
            r3 = 1127481344(0x43340000, float:180.0)
            r2 = r8
            r6 = r10
            r7 = r11
            boolean r9 = r2.m290drawWithRotationAndOffsetubNVwUQ(r3, r4, r6, r7)
            return r9
    }

    private final boolean drawLeftGlow(androidx.compose.ui.graphics.drawscope.DrawScope r8, android.widget.EdgeEffect r9, android.graphics.Canvas r10) {
            r7 = this;
            long r0 = r8.mo4396getSizeNHjbRc()
            float r0 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r0)
            float r0 = -r0
            androidx.compose.foundation.OverscrollConfiguration r1 = r7.overscrollConfig
            androidx.compose.foundation.layout.PaddingValues r1 = r1.getDrawPadding()
            androidx.compose.ui.unit.LayoutDirection r2 = r8.getLayoutDirection()
            float r1 = r1.mo632calculateLeftPaddingu2uoSUM(r2)
            float r8 = r8.mo373toPx0680j_4(r1)
            long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r8)
            r2 = 1132920832(0x43870000, float:270.0)
            r1 = r7
            r5 = r9
            r6 = r10
            boolean r8 = r1.m290drawWithRotationAndOffsetubNVwUQ(r2, r3, r5, r6)
            return r8
    }

    private final boolean drawRightGlow(androidx.compose.ui.graphics.drawscope.DrawScope r8, android.widget.EdgeEffect r9, android.graphics.Canvas r10) {
            r7 = this;
            long r0 = r8.mo4396getSizeNHjbRc()
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r0)
            int r0 = kotlin.math.MathKt.roundToInt(r0)
            androidx.compose.foundation.OverscrollConfiguration r1 = r7.overscrollConfig
            androidx.compose.foundation.layout.PaddingValues r1 = r1.getDrawPadding()
            androidx.compose.ui.unit.LayoutDirection r2 = r8.getLayoutDirection()
            float r1 = r1.mo633calculateRightPaddingu2uoSUM(r2)
            float r0 = (float) r0
            float r0 = -r0
            float r8 = r8.mo373toPx0680j_4(r1)
            float r0 = r0 + r8
            r8 = 0
            long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r8, r0)
            r2 = 1119092736(0x42b40000, float:90.0)
            r1 = r7
            r5 = r9
            r6 = r10
            boolean r8 = r1.m290drawWithRotationAndOffsetubNVwUQ(r2, r3, r5, r6)
            return r8
    }

    private final boolean drawTopGlow(androidx.compose.ui.graphics.drawscope.DrawScope r8, android.widget.EdgeEffect r9, android.graphics.Canvas r10) {
            r7 = this;
            androidx.compose.foundation.OverscrollConfiguration r0 = r7.overscrollConfig
            androidx.compose.foundation.layout.PaddingValues r0 = r0.getDrawPadding()
            float r0 = r0.mo634calculateTopPaddingD9Ej5fM()
            float r8 = r8.mo373toPx0680j_4(r0)
            r0 = 0
            long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r8)
            r2 = 0
            r1 = r7
            r5 = r9
            r6 = r10
            boolean r8 = r1.m290drawWithRotationAndOffsetubNVwUQ(r2, r3, r5, r6)
            return r8
    }

    /* renamed from: drawWithRotationAndOffset-ubNVwUQ  reason: not valid java name */
    private final boolean m290drawWithRotationAndOffsetubNVwUQ(float r2, long r3, android.widget.EdgeEffect r5, android.graphics.Canvas r6) {
            r1 = this;
            int r0 = r6.save()
            r6.rotate(r2)
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            r6.translate(r2, r3)
            boolean r2 = r5.draw(r6)
            r6.restoreToCount(r0)
            return r2
    }

    @Override // androidx.compose.ui.draw.DrawModifier
    public void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r8) {
            r7 = this;
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r0 = r7.overscrollEffect
            long r1 = r8.mo4396getSizeNHjbRc()
            r0.m220updateSizeuvyYCjk$foundation_release(r1)
            long r0 = r8.mo4396getSizeNHjbRc()
            boolean r0 = androidx.compose.ui.geometry.Size.m3670isEmptyimpl(r0)
            if (r0 == 0) goto L17
            r8.drawContent()
            return
        L17:
            r8.drawContent()
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r0 = r7.overscrollEffect
            androidx.compose.runtime.MutableState r0 = r0.getRedrawSignal$foundation_release()
            r0.getValue()
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r8.getDrawContext()
            androidx.compose.ui.graphics.Canvas r0 = r0.getCanvas()
            android.graphics.Canvas r0 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.getNativeCanvas(r0)
            androidx.compose.foundation.EdgeEffectWrapper r1 = r7.edgeEffectWrapper
            boolean r2 = r1.isLeftAnimating()
            r3 = 0
            if (r2 == 0) goto L44
            android.widget.EdgeEffect r2 = r1.getOrCreateLeftEffect()
            r4 = r8
            androidx.compose.ui.graphics.drawscope.DrawScope r4 = (androidx.compose.ui.graphics.drawscope.DrawScope) r4
            boolean r2 = r7.drawLeftGlow(r4, r2, r0)
            goto L45
        L44:
            r2 = r3
        L45:
            boolean r4 = r1.isTopAnimating()
            r5 = 1
            if (r4 == 0) goto L5f
            android.widget.EdgeEffect r4 = r1.getOrCreateTopEffect()
            r6 = r8
            androidx.compose.ui.graphics.drawscope.DrawScope r6 = (androidx.compose.ui.graphics.drawscope.DrawScope) r6
            boolean r4 = r7.drawTopGlow(r6, r4, r0)
            if (r4 != 0) goto L5e
            if (r2 == 0) goto L5c
            goto L5e
        L5c:
            r2 = r3
            goto L5f
        L5e:
            r2 = r5
        L5f:
            boolean r4 = r1.isRightAnimating()
            if (r4 == 0) goto L78
            android.widget.EdgeEffect r4 = r1.getOrCreateRightEffect()
            r6 = r8
            androidx.compose.ui.graphics.drawscope.DrawScope r6 = (androidx.compose.ui.graphics.drawscope.DrawScope) r6
            boolean r4 = r7.drawRightGlow(r6, r4, r0)
            if (r4 != 0) goto L77
            if (r2 == 0) goto L75
            goto L77
        L75:
            r2 = r3
            goto L78
        L77:
            r2 = r5
        L78:
            boolean r4 = r1.isBottomAnimating()
            if (r4 == 0) goto L8e
            android.widget.EdgeEffect r1 = r1.getOrCreateBottomEffect()
            androidx.compose.ui.graphics.drawscope.DrawScope r8 = (androidx.compose.ui.graphics.drawscope.DrawScope) r8
            boolean r8 = r7.drawBottomGlow(r8, r1, r0)
            if (r8 != 0) goto L8c
            if (r2 == 0) goto L8d
        L8c:
            r3 = r5
        L8d:
            r2 = r3
        L8e:
            if (r2 == 0) goto L95
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r8 = r7.overscrollEffect
            r8.invalidateOverscroll$foundation_release()
        L95:
            return
    }
}
