package androidx.compose.foundation;
/* compiled from: Background.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010%\u001a\u00020&H\u0016J\f\u0010'\u001a\u00020&*\u00020(H\u0016J\f\u0010)\u001a\u00020&*\u00020(H\u0002J\f\u0010*\u001a\u00020&*\u00020(H\u0002J\f\u0010+\u001a\u00020\u001d*\u00020(H\u0002R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0004\u001a\u00020\u0005X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\u00020 X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006,"}, d2 = {"Landroidx/compose/foundation/BackgroundNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/ObserverModifierNode;", "color", "Landroidx/compose/ui/graphics/Color;", "brush", "Landroidx/compose/ui/graphics/Brush;", "alpha", "", "shape", "Landroidx/compose/ui/graphics/Shape;", "(JLandroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Shape;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAlpha", "()F", "setAlpha", "(F)V", "getBrush", "()Landroidx/compose/ui/graphics/Brush;", "setBrush", "(Landroidx/compose/ui/graphics/Brush;)V", "getColor-0d7_KjU", "()J", "setColor-8_81llA", "(J)V", "J", "lastLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "lastOutline", "Landroidx/compose/ui/graphics/Outline;", "lastShape", "lastSize", "Landroidx/compose/ui/geometry/Size;", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "setShape", "(Landroidx/compose/ui/graphics/Shape;)V", "onObservedReadsChanged", "", "draw", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "drawOutline", "drawRect", "getOutline", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BackgroundNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.DrawModifierNode, androidx.compose.ui.node.ObserverModifierNode {
    private float alpha;
    private androidx.compose.ui.graphics.Brush brush;
    private long color;
    private androidx.compose.ui.unit.LayoutDirection lastLayoutDirection;
    private androidx.compose.ui.graphics.Outline lastOutline;
    private androidx.compose.ui.graphics.Shape lastShape;
    private long lastSize;
    private androidx.compose.ui.graphics.Shape shape;

    private BackgroundNode(long r1, androidx.compose.ui.graphics.Brush r3, float r4, androidx.compose.ui.graphics.Shape r5) {
            r0 = this;
            r0.<init>()
            r0.color = r1
            r0.brush = r3
            r0.alpha = r4
            r0.shape = r5
            androidx.compose.ui.geometry.Size$Companion r1 = androidx.compose.ui.geometry.Size.Companion
            long r1 = r1.m3676getUnspecifiedNHjbRc()
            r0.lastSize = r1
            return
    }

    public /* synthetic */ BackgroundNode(long r1, androidx.compose.ui.graphics.Brush r3, float r4, androidx.compose.ui.graphics.Shape r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r3, r4, r5)
            return
    }

    private final void drawOutline(androidx.compose.ui.graphics.drawscope.ContentDrawScope r12) {
            r11 = this;
            androidx.compose.ui.graphics.Outline r10 = r11.getOutline(r12)
            long r0 = r11.color
            androidx.compose.ui.graphics.Color$Companion r2 = androidx.compose.ui.graphics.Color.Companion
            long r2 = r2.m3876getUnspecified0d7_KjU()
            boolean r0 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r0, r2)
            if (r0 != 0) goto L22
            r0 = r12
            androidx.compose.ui.graphics.drawscope.DrawScope r0 = (androidx.compose.ui.graphics.drawscope.DrawScope) r0
            long r2 = r11.color
            r8 = 60
            r9 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r1 = r10
            androidx.compose.ui.graphics.OutlineKt.m4099drawOutlinewDX37Ww$default(r0, r1, r2, r4, r5, r6, r7, r8, r9)
        L22:
            androidx.compose.ui.graphics.Brush r2 = r11.brush
            if (r2 == 0) goto L35
            r0 = r12
            androidx.compose.ui.graphics.drawscope.DrawScope r0 = (androidx.compose.ui.graphics.drawscope.DrawScope) r0
            float r3 = r11.alpha
            r7 = 56
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r1 = r10
            androidx.compose.ui.graphics.OutlineKt.m4097drawOutlinehn5TExg$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        L35:
            return
    }

    private final void drawRect(androidx.compose.ui.graphics.drawscope.ContentDrawScope r28) {
            r27 = this;
            r0 = r27
            long r1 = r0.color
            androidx.compose.ui.graphics.Color$Companion r3 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r3.m3876getUnspecified0d7_KjU()
            boolean r1 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r1, r3)
            if (r1 != 0) goto L24
            r2 = r28
            androidx.compose.ui.graphics.drawscope.DrawScope r2 = (androidx.compose.ui.graphics.drawscope.DrawScope) r2
            long r3 = r0.color
            r13 = 126(0x7e, float:1.77E-43)
            r14 = 0
            r5 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            androidx.compose.ui.graphics.drawscope.DrawScope.m4390drawRectnJ9OG0$default(r2, r3, r5, r7, r9, r10, r11, r12, r13, r14)
        L24:
            androidx.compose.ui.graphics.Brush r1 = r0.brush
            if (r1 == 0) goto L43
            r15 = r28
            androidx.compose.ui.graphics.drawscope.DrawScope r15 = (androidx.compose.ui.graphics.drawscope.DrawScope) r15
            float r2 = r0.alpha
            r25 = 118(0x76, float:1.65E-43)
            r26 = 0
            r17 = 0
            r19 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r16 = r1
            r21 = r2
            androidx.compose.ui.graphics.drawscope.DrawScope.m4389drawRectAsUm42w$default(r15, r16, r17, r19, r21, r22, r23, r24, r25, r26)
        L43:
            return
    }

    private final androidx.compose.ui.graphics.Outline getOutline(androidx.compose.ui.graphics.drawscope.ContentDrawScope r6) {
            r5 = this;
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            long r1 = r6.mo4396getSizeNHjbRc()
            long r3 = r5.lastSize
            boolean r1 = androidx.compose.ui.geometry.Size.m3664equalsimpl0(r1, r3)
            if (r1 == 0) goto L2b
            androidx.compose.ui.unit.LayoutDirection r1 = r6.getLayoutDirection()
            androidx.compose.ui.unit.LayoutDirection r2 = r5.lastLayoutDirection
            if (r1 != r2) goto L2b
            androidx.compose.ui.graphics.Shape r1 = r5.lastShape
            androidx.compose.ui.graphics.Shape r2 = r5.shape
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L2b
            androidx.compose.ui.graphics.Outline r1 = r5.lastOutline
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0.element = r1
            goto L38
        L2b:
            r1 = r5
            androidx.compose.ui.Modifier$Node r1 = (androidx.compose.ui.Modifier.Node) r1
            androidx.compose.foundation.BackgroundNode$getOutline$1 r2 = new androidx.compose.foundation.BackgroundNode$getOutline$1
            r2.<init>(r0, r5, r6)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            androidx.compose.ui.node.ObserverModifierNodeKt.observeReads(r1, r2)
        L38:
            T r1 = r0.element
            androidx.compose.ui.graphics.Outline r1 = (androidx.compose.ui.graphics.Outline) r1
            r5.lastOutline = r1
            long r1 = r6.mo4396getSizeNHjbRc()
            r5.lastSize = r1
            androidx.compose.ui.unit.LayoutDirection r6 = r6.getLayoutDirection()
            r5.lastLayoutDirection = r6
            androidx.compose.ui.graphics.Shape r6 = r5.shape
            r5.lastShape = r6
            T r6 = r0.element
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            androidx.compose.ui.graphics.Outline r6 = (androidx.compose.ui.graphics.Outline) r6
            return r6
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r3) {
            r2 = this;
            androidx.compose.ui.graphics.Shape r0 = r2.shape
            androidx.compose.ui.graphics.Shape r1 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            if (r0 != r1) goto Lc
            r2.drawRect(r3)
            goto Lf
        Lc:
            r2.drawOutline(r3)
        Lf:
            r3.drawContent()
            return
    }

    public final float getAlpha() {
            r1 = this;
            float r0 = r1.alpha
            return r0
    }

    public final androidx.compose.ui.graphics.Brush getBrush() {
            r1 = this;
            androidx.compose.ui.graphics.Brush r0 = r1.brush
            return r0
    }

    /* renamed from: getColor-0d7_KjU  reason: not valid java name */
    public final long m237getColor0d7_KjU() {
            r2 = this;
            long r0 = r2.color
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getShape() {
            r1 = this;
            androidx.compose.ui.graphics.Shape r0 = r1.shape
            return r0
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public void onObservedReadsChanged() {
            r2 = this;
            androidx.compose.ui.geometry.Size$Companion r0 = androidx.compose.ui.geometry.Size.Companion
            long r0 = r0.m3676getUnspecifiedNHjbRc()
            r2.lastSize = r0
            r0 = 0
            r2.lastLayoutDirection = r0
            r2.lastOutline = r0
            r2.lastShape = r0
            r0 = r2
            androidx.compose.ui.node.DrawModifierNode r0 = (androidx.compose.ui.node.DrawModifierNode) r0
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r0)
            return
    }

    public final void setAlpha(float r1) {
            r0 = this;
            r0.alpha = r1
            return
    }

    public final void setBrush(androidx.compose.ui.graphics.Brush r1) {
            r0 = this;
            r0.brush = r1
            return
    }

    /* renamed from: setColor-8_81llA  reason: not valid java name */
    public final void m238setColor8_81llA(long r1) {
            r0 = this;
            r0.color = r1
            return
    }

    public final void setShape(androidx.compose.ui.graphics.Shape r1) {
            r0 = this;
            r0.shape = r1
            return
    }
}
