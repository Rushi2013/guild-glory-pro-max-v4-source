package androidx.compose.ui.draw;
/* compiled from: PainterModifier.kt */
@kotlin.Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B?\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\u001a\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.H\u0002ø\u0001\u0000¢\u0006\u0004\b0\u00101J\u001a\u00102\u001a\u0002032\u0006\u00104\u001a\u000203H\u0002ø\u0001\u0000¢\u0006\u0004\b5\u00101J\b\u00106\u001a\u000207H\u0016J\f\u00108\u001a\u000209*\u00020:H\u0016J\u0016\u0010;\u001a\u00020\u0007*\u00020.H\u0002ø\u0001\u0000¢\u0006\u0004\b<\u0010=J\u0016\u0010>\u001a\u00020\u0007*\u00020.H\u0002ø\u0001\u0000¢\u0006\u0004\b?\u0010=J\u001c\u0010@\u001a\u00020A*\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020AH\u0016J\u001c\u0010F\u001a\u00020A*\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010G\u001a\u00020AH\u0016J&\u0010H\u001a\u00020I*\u00020J2\u0006\u0010C\u001a\u00020K2\u0006\u00104\u001a\u000203H\u0016ø\u0001\u0000¢\u0006\u0004\bL\u0010MJ\u001c\u0010N\u001a\u00020A*\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020AH\u0016J\u001c\u0010O\u001a\u00020A*\u00020B2\u0006\u0010C\u001a\u00020D2\u0006\u0010G\u001a\u00020AH\u0016R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010'\"\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010'\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006P"}, d2 = {"Landroidx/compose/ui/draw/PainterNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DrawModifierNode;", "painter", "Landroidx/compose/ui/graphics/painter/Painter;", "sizeToIntrinsics", "", "alignment", "Landroidx/compose/ui/Alignment;", "contentScale", "Landroidx/compose/ui/layout/ContentScale;", "alpha", "", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "(Landroidx/compose/ui/graphics/painter/Painter;ZLandroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;FLandroidx/compose/ui/graphics/ColorFilter;)V", "getAlignment", "()Landroidx/compose/ui/Alignment;", "setAlignment", "(Landroidx/compose/ui/Alignment;)V", "getAlpha", "()F", "setAlpha", "(F)V", "getColorFilter", "()Landroidx/compose/ui/graphics/ColorFilter;", "setColorFilter", "(Landroidx/compose/ui/graphics/ColorFilter;)V", "getContentScale", "()Landroidx/compose/ui/layout/ContentScale;", "setContentScale", "(Landroidx/compose/ui/layout/ContentScale;)V", "getPainter", "()Landroidx/compose/ui/graphics/painter/Painter;", "setPainter", "(Landroidx/compose/ui/graphics/painter/Painter;)V", "shouldAutoInvalidate", "getShouldAutoInvalidate", "()Z", "getSizeToIntrinsics", "setSizeToIntrinsics", "(Z)V", "useIntrinsicSize", "getUseIntrinsicSize", "calculateScaledSize", "Landroidx/compose/ui/geometry/Size;", "dstSize", "calculateScaledSize-E7KxVPU", "(J)J", "modifyConstraints", "Landroidx/compose/ui/unit/Constraints;", "constraints", "modifyConstraints-ZezNO4M", "toString", "", "draw", "", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "hasSpecifiedAndFiniteHeight", "hasSpecifiedAndFiniteHeight-uvyYCjk", "(J)Z", "hasSpecifiedAndFiniteWidth", "hasSpecifiedAndFiniteWidth-uvyYCjk", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class PainterNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode, androidx.compose.ui.node.DrawModifierNode {
    private androidx.compose.ui.Alignment alignment;
    private float alpha;
    private androidx.compose.ui.graphics.ColorFilter colorFilter;
    private androidx.compose.ui.layout.ContentScale contentScale;
    private androidx.compose.ui.graphics.painter.Painter painter;
    private boolean sizeToIntrinsics;

    public PainterNode(androidx.compose.ui.graphics.painter.Painter r1, boolean r2, androidx.compose.ui.Alignment r3, androidx.compose.ui.layout.ContentScale r4, float r5, androidx.compose.ui.graphics.ColorFilter r6) {
            r0 = this;
            r0.<init>()
            r0.painter = r1
            r0.sizeToIntrinsics = r2
            r0.alignment = r3
            r0.contentScale = r4
            r0.alpha = r5
            r0.colorFilter = r6
            return
    }

    public /* synthetic */ PainterNode(androidx.compose.ui.graphics.painter.Painter r8, boolean r9, androidx.compose.ui.Alignment r10, androidx.compose.ui.layout.ContentScale r11, float r12, androidx.compose.ui.graphics.ColorFilter r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
            r7 = this;
            r15 = r14 & 4
            if (r15 == 0) goto La
            androidx.compose.ui.Alignment$Companion r10 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r10 = r10.getCenter()
        La:
            r3 = r10
            r10 = r14 & 8
            if (r10 == 0) goto L15
            androidx.compose.ui.layout.ContentScale$Companion r10 = androidx.compose.ui.layout.ContentScale.Companion
            androidx.compose.ui.layout.ContentScale r11 = r10.getInside()
        L15:
            r4 = r11
            r10 = r14 & 16
            if (r10 == 0) goto L1c
            r12 = 1065353216(0x3f800000, float:1.0)
        L1c:
            r5 = r12
            r10 = r14 & 32
            if (r10 == 0) goto L22
            r13 = 0
        L22:
            r6 = r13
            r0 = r7
            r1 = r8
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    /* renamed from: calculateScaledSize-E7KxVPU  reason: not valid java name */
    private final long m3491calculateScaledSizeE7KxVPU(long r5) {
            r4 = this;
            boolean r0 = r4.getUseIntrinsicSize()
            if (r0 != 0) goto L7
            goto L64
        L7:
            androidx.compose.ui.graphics.painter.Painter r0 = r4.painter
            long r0 = r0.mo4516getIntrinsicSizeNHjbRc()
            boolean r0 = r4.m3493hasSpecifiedAndFiniteWidthuvyYCjk(r0)
            if (r0 != 0) goto L18
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r5)
            goto L22
        L18:
            androidx.compose.ui.graphics.painter.Painter r0 = r4.painter
            long r0 = r0.mo4516getIntrinsicSizeNHjbRc()
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r0)
        L22:
            androidx.compose.ui.graphics.painter.Painter r1 = r4.painter
            long r1 = r1.mo4516getIntrinsicSizeNHjbRc()
            boolean r1 = r4.m3492hasSpecifiedAndFiniteHeightuvyYCjk(r1)
            if (r1 != 0) goto L33
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r5)
            goto L3d
        L33:
            androidx.compose.ui.graphics.painter.Painter r1 = r4.painter
            long r1 = r1.mo4516getIntrinsicSizeNHjbRc()
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r1)
        L3d:
            long r0 = androidx.compose.ui.geometry.SizeKt.Size(r0, r1)
            float r2 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r5)
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L4b
            goto L53
        L4b:
            float r2 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r5)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L5a
        L53:
            androidx.compose.ui.geometry.Size$Companion r5 = androidx.compose.ui.geometry.Size.Companion
            long r5 = r5.m3677getZeroNHjbRc()
            goto L64
        L5a:
            androidx.compose.ui.layout.ContentScale r2 = r4.contentScale
            long r5 = r2.mo5166computeScaleFactorH7hwNQA(r0, r5)
            long r5 = androidx.compose.ui.layout.ScaleFactorKt.m5279timesUQTWf7w(r0, r5)
        L64:
            return r5
    }

    private final boolean getUseIntrinsicSize() {
            r4 = this;
            boolean r0 = r4.sizeToIntrinsics
            if (r0 == 0) goto L15
            androidx.compose.ui.graphics.painter.Painter r0 = r4.painter
            long r0 = r0.mo4516getIntrinsicSizeNHjbRc()
            r2 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            return r0
    }

    /* renamed from: hasSpecifiedAndFiniteHeight-uvyYCjk  reason: not valid java name */
    private final boolean m3492hasSpecifiedAndFiniteHeightuvyYCjk(long r3) {
            r2 = this;
            androidx.compose.ui.geometry.Size$Companion r0 = androidx.compose.ui.geometry.Size.Companion
            long r0 = r0.m3676getUnspecifiedNHjbRc()
            boolean r0 = androidx.compose.ui.geometry.Size.m3664equalsimpl0(r3, r0)
            if (r0 != 0) goto L1e
            float r3 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r3)
            boolean r4 = java.lang.Float.isInfinite(r3)
            if (r4 != 0) goto L1e
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L1e
            r3 = 1
            goto L1f
        L1e:
            r3 = 0
        L1f:
            return r3
    }

    /* renamed from: hasSpecifiedAndFiniteWidth-uvyYCjk  reason: not valid java name */
    private final boolean m3493hasSpecifiedAndFiniteWidthuvyYCjk(long r3) {
            r2 = this;
            androidx.compose.ui.geometry.Size$Companion r0 = androidx.compose.ui.geometry.Size.Companion
            long r0 = r0.m3676getUnspecifiedNHjbRc()
            boolean r0 = androidx.compose.ui.geometry.Size.m3664equalsimpl0(r3, r0)
            if (r0 != 0) goto L1e
            float r3 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r3)
            boolean r4 = java.lang.Float.isInfinite(r3)
            if (r4 != 0) goto L1e
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L1e
            r3 = 1
            goto L1f
        L1e:
            r3 = 0
        L1f:
            return r3
    }

    /* renamed from: modifyConstraints-ZezNO4M  reason: not valid java name */
    private final long m3494modifyConstraintsZezNO4M(long r12) {
            r11 = this;
            boolean r0 = androidx.compose.ui.unit.Constraints.m6248getHasBoundedWidthimpl(r12)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L10
            boolean r0 = androidx.compose.ui.unit.Constraints.m6247getHasBoundedHeightimpl(r12)
            if (r0 == 0) goto L10
            r0 = r1
            goto L11
        L10:
            r0 = r2
        L11:
            boolean r3 = androidx.compose.ui.unit.Constraints.m6250getHasFixedWidthimpl(r12)
            if (r3 == 0) goto L1e
            boolean r3 = androidx.compose.ui.unit.Constraints.m6249getHasFixedHeightimpl(r12)
            if (r3 == 0) goto L1e
            goto L1f
        L1e:
            r1 = r2
        L1f:
            boolean r2 = r11.getUseIntrinsicSize()
            if (r2 != 0) goto L27
            if (r0 != 0) goto L29
        L27:
            if (r1 == 0) goto L3c
        L29:
            int r5 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r12)
            int r7 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r12)
            r9 = 10
            r10 = 0
            r6 = 0
            r8 = 0
            r3 = r12
            long r12 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r3, r5, r6, r7, r8, r9, r10)
            return r12
        L3c:
            androidx.compose.ui.graphics.painter.Painter r0 = r11.painter
            long r0 = r0.mo4516getIntrinsicSizeNHjbRc()
            boolean r2 = r11.m3493hasSpecifiedAndFiniteWidthuvyYCjk(r0)
            if (r2 == 0) goto L51
            float r2 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r0)
            int r2 = java.lang.Math.round(r2)
            goto L55
        L51:
            int r2 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r12)
        L55:
            boolean r3 = r11.m3492hasSpecifiedAndFiniteHeightuvyYCjk(r0)
            if (r3 == 0) goto L64
            float r0 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r0)
            int r0 = java.lang.Math.round(r0)
            goto L68
        L64:
            int r0 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r12)
        L68:
            int r1 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r12, r2)
            int r0 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r12, r0)
            float r1 = (float) r1
            float r0 = (float) r0
            long r0 = androidx.compose.ui.geometry.SizeKt.Size(r1, r0)
            long r0 = r11.m3491calculateScaledSizeE7KxVPU(r0)
            float r2 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r0)
            int r2 = java.lang.Math.round(r2)
            int r5 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r12, r2)
            float r0 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r0)
            int r0 = java.lang.Math.round(r0)
            int r7 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r12, r0)
            r9 = 10
            r10 = 0
            r6 = 0
            r8 = 0
            r3 = r12
            long r12 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r3, r5, r6, r7, r8, r9, r10)
            return r12
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r13) {
            r12 = this;
            androidx.compose.ui.graphics.painter.Painter r0 = r12.painter
            long r0 = r0.mo4516getIntrinsicSizeNHjbRc()
            boolean r2 = r12.m3493hasSpecifiedAndFiniteWidthuvyYCjk(r0)
            if (r2 == 0) goto L11
            float r2 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r0)
            goto L19
        L11:
            long r2 = r13.mo4396getSizeNHjbRc()
            float r2 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r2)
        L19:
            boolean r3 = r12.m3492hasSpecifiedAndFiniteHeightuvyYCjk(r0)
            if (r3 == 0) goto L24
            float r0 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r0)
            goto L2c
        L24:
            long r0 = r13.mo4396getSizeNHjbRc()
            float r0 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r0)
        L2c:
            long r0 = androidx.compose.ui.geometry.SizeKt.Size(r2, r0)
            long r2 = r13.mo4396getSizeNHjbRc()
            float r2 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r2)
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L3e
            goto L4a
        L3e:
            long r4 = r13.mo4396getSizeNHjbRc()
            float r2 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r4)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L52
        L4a:
            androidx.compose.ui.geometry.Size$Companion r0 = androidx.compose.ui.geometry.Size.Companion
            long r0 = r0.m3677getZeroNHjbRc()
        L50:
            r4 = r0
            goto L61
        L52:
            androidx.compose.ui.layout.ContentScale r2 = r12.contentScale
            long r3 = r13.mo4396getSizeNHjbRc()
            long r2 = r2.mo5166computeScaleFactorH7hwNQA(r0, r3)
            long r0 = androidx.compose.ui.layout.ScaleFactorKt.m5279timesUQTWf7w(r0, r2)
            goto L50
        L61:
            androidx.compose.ui.Alignment r6 = r12.alignment
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r4)
            int r0 = java.lang.Math.round(r0)
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r4)
            int r1 = java.lang.Math.round(r1)
            long r7 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r1)
            long r0 = r13.mo4396getSizeNHjbRc()
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r0)
            int r0 = java.lang.Math.round(r0)
            long r1 = r13.mo4396getSizeNHjbRc()
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r1)
            int r1 = java.lang.Math.round(r1)
            long r9 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r1)
            androidx.compose.ui.unit.LayoutDirection r11 = r13.getLayoutDirection()
            long r0 = r6.mo3445alignKFBX0sM(r7, r9, r11)
            int r2 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r0)
            float r8 = (float) r2
            int r0 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r0)
            float r0 = (float) r0
            r1 = r13
            androidx.compose.ui.graphics.drawscope.DrawScope r1 = (androidx.compose.ui.graphics.drawscope.DrawScope) r1
            androidx.compose.ui.graphics.drawscope.DrawContext r2 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r2 = r2.getTransform()
            r2.translate(r8, r0)
            androidx.compose.ui.graphics.painter.Painter r2 = r12.painter     // Catch: java.lang.Throwable -> Lce
            float r6 = r12.alpha     // Catch: java.lang.Throwable -> Lce
            androidx.compose.ui.graphics.ColorFilter r7 = r12.colorFilter     // Catch: java.lang.Throwable -> Lce
            r3 = r1
            r2.m4522drawx_KDEd0(r3, r4, r6, r7)     // Catch: java.lang.Throwable -> Lce
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r1 = r1.getTransform()
            float r2 = -r8
            float r0 = -r0
            r1.translate(r2, r0)
            r13.drawContent()
            return
        Lce:
            r13 = move-exception
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r1.getDrawContext()
            androidx.compose.ui.graphics.drawscope.DrawTransform r1 = r1.getTransform()
            float r2 = -r8
            float r0 = -r0
            r1.translate(r2, r0)
            throw r13
    }

    public final androidx.compose.ui.Alignment getAlignment() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = r1.alignment
            return r0
    }

    public final float getAlpha() {
            r1 = this;
            float r0 = r1.alpha
            return r0
    }

    public final androidx.compose.ui.graphics.ColorFilter getColorFilter() {
            r1 = this;
            androidx.compose.ui.graphics.ColorFilter r0 = r1.colorFilter
            return r0
    }

    public final androidx.compose.ui.layout.ContentScale getContentScale() {
            r1 = this;
            androidx.compose.ui.layout.ContentScale r0 = r1.contentScale
            return r0
    }

    public final androidx.compose.ui.graphics.painter.Painter getPainter() {
            r1 = this;
            androidx.compose.ui.graphics.painter.Painter r0 = r1.painter
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
            r1 = this;
            r0 = 0
            return r0
    }

    public final boolean getSizeToIntrinsics() {
            r1 = this;
            boolean r0 = r1.sizeToIntrinsics
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r7, androidx.compose.ui.layout.IntrinsicMeasurable r8, int r9) {
            r6 = this;
            boolean r7 = r6.getUseIntrinsicSize()
            if (r7 == 0) goto L22
            r4 = 13
            r5 = 0
            r0 = 0
            r2 = 0
            r3 = 0
            r1 = r9
            long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r0, r1, r2, r3, r4, r5)
            long r0 = r6.m3494modifyConstraintsZezNO4M(r0)
            int r7 = r8.maxIntrinsicHeight(r9)
            int r8 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r0)
            int r7 = java.lang.Math.max(r8, r7)
            goto L26
        L22:
            int r7 = r8.maxIntrinsicHeight(r9)
        L26:
            return r7
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r7, androidx.compose.ui.layout.IntrinsicMeasurable r8, int r9) {
            r6 = this;
            boolean r7 = r6.getUseIntrinsicSize()
            if (r7 == 0) goto L21
            r4 = 7
            r5 = 0
            r0 = 0
            r1 = 0
            r2 = 0
            r3 = r9
            long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r0, r1, r2, r3, r4, r5)
            long r0 = r6.m3494modifyConstraintsZezNO4M(r0)
            int r7 = r8.maxIntrinsicWidth(r9)
            int r8 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r0)
            int r7 = java.lang.Math.max(r8, r7)
            goto L25
        L21:
            int r7 = r8.maxIntrinsicWidth(r9)
        L25:
            return r7
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r8, androidx.compose.ui.layout.Measurable r9, long r10) {
            r7 = this;
            long r10 = r7.m3494modifyConstraintsZezNO4M(r10)
            androidx.compose.ui.layout.Placeable r9 = r9.mo5175measureBRTryo0(r10)
            int r1 = r9.getWidth()
            int r2 = r9.getHeight()
            androidx.compose.ui.draw.PainterNode$measure$1 r10 = new androidx.compose.ui.draw.PainterNode$measure$1
            r10.<init>(r9)
            r4 = r10
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r8
            androidx.compose.ui.layout.MeasureResult r8 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r8
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r7, androidx.compose.ui.layout.IntrinsicMeasurable r8, int r9) {
            r6 = this;
            boolean r7 = r6.getUseIntrinsicSize()
            if (r7 == 0) goto L22
            r4 = 13
            r5 = 0
            r0 = 0
            r2 = 0
            r3 = 0
            r1 = r9
            long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r0, r1, r2, r3, r4, r5)
            long r0 = r6.m3494modifyConstraintsZezNO4M(r0)
            int r7 = r8.minIntrinsicHeight(r9)
            int r8 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r0)
            int r7 = java.lang.Math.max(r8, r7)
            goto L26
        L22:
            int r7 = r8.minIntrinsicHeight(r9)
        L26:
            return r7
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r7, androidx.compose.ui.layout.IntrinsicMeasurable r8, int r9) {
            r6 = this;
            boolean r7 = r6.getUseIntrinsicSize()
            if (r7 == 0) goto L21
            r4 = 7
            r5 = 0
            r0 = 0
            r1 = 0
            r2 = 0
            r3 = r9
            long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r0, r1, r2, r3, r4, r5)
            long r0 = r6.m3494modifyConstraintsZezNO4M(r0)
            int r7 = r8.minIntrinsicWidth(r9)
            int r8 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r0)
            int r7 = java.lang.Math.max(r8, r7)
            goto L25
        L21:
            int r7 = r8.minIntrinsicWidth(r9)
        L25:
            return r7
    }

    public final void setAlignment(androidx.compose.ui.Alignment r1) {
            r0 = this;
            r0.alignment = r1
            return
    }

    public final void setAlpha(float r1) {
            r0 = this;
            r0.alpha = r1
            return
    }

    public final void setColorFilter(androidx.compose.ui.graphics.ColorFilter r1) {
            r0 = this;
            r0.colorFilter = r1
            return
    }

    public final void setContentScale(androidx.compose.ui.layout.ContentScale r1) {
            r0 = this;
            r0.contentScale = r1
            return
    }

    public final void setPainter(androidx.compose.ui.graphics.painter.Painter r1) {
            r0 = this;
            r0.painter = r1
            return
    }

    public final void setSizeToIntrinsics(boolean r1) {
            r0 = this;
            r0.sizeToIntrinsics = r1
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PainterModifier(painter="
            r0.<init>(r1)
            androidx.compose.ui.graphics.painter.Painter r1 = r2.painter
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", sizeToIntrinsics="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.sizeToIntrinsics
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", alignment="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.Alignment r1 = r2.alignment
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", alpha="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.alpha
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", colorFilter="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.graphics.ColorFilter r1 = r2.colorFilter
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
