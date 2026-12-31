package androidx.compose.foundation.text.input.internal;
/* compiled from: TextFieldCoreModifier.kt */
@kotlin.Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006BM\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0002\u0010\u0017J\"\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020!H\u0002ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\b\u0010,\u001a\u00020-H\u0016J\u0010\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u000200H\u0016J\b\u00101\u001a\u00020-H\u0002JN\u00102\u001a\u00020-2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\f\u00103\u001a\u00020-*\u000204H\u0016J\f\u00105\u001a\u00020-*\u000206H\u0016J\f\u00107\u001a\u00020-*\u000208H\u0002J(\u00109\u001a\u00020-*\u0002082\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u001f0;2\u0006\u0010=\u001a\u00020>H\u0002J&\u0010?\u001a\u00020-*\u0002082\u0006\u0010@\u001a\u00020\u001f2\u0006\u0010=\u001a\u00020>H\u0002ø\u0001\u0000¢\u0006\u0004\bA\u0010BJ\u0014\u0010C\u001a\u00020-*\u0002082\u0006\u0010=\u001a\u00020>H\u0002J&\u0010D\u001a\u00020E*\u00020F2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0016ø\u0001\u0000¢\u0006\u0004\bK\u0010LJ&\u0010M\u001a\u00020E*\u00020F2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0002ø\u0001\u0000¢\u0006\u0004\bN\u0010LJ&\u0010O\u001a\u00020E*\u00020F2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020JH\u0002ø\u0001\u0000¢\u0006\u0004\bP\u0010LJ6\u0010Q\u001a\u00020-*\u00020R2\u0006\u0010S\u001a\u00020!2\u0006\u0010T\u001a\u00020!2\u0006\u0010(\u001a\u00020\u001f2\u0006\u0010U\u001a\u00020VH\u0002ø\u0001\u0000¢\u0006\u0004\bW\u0010XR\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Y"}, d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldCoreModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "isFocused", "", "isDragHovered", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "cursorBrush", "Landroidx/compose/ui/graphics/Brush;", "writeable", "scrollState", "Landroidx/compose/foundation/ScrollState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "(ZZLandroidx/compose/foundation/text/input/internal/TextLayoutState;Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/ui/graphics/Brush;ZLandroidx/compose/foundation/ScrollState;Landroidx/compose/foundation/gestures/Orientation;)V", "changeObserverJob", "Lkotlinx/coroutines/Job;", "cursorAnimation", "Landroidx/compose/foundation/text/input/internal/CursorAnimationState;", "previousCursorRect", "Landroidx/compose/ui/geometry/Rect;", "previousSelection", "Landroidx/compose/ui/text/TextRange;", "previousTextLayoutSize", "", "showCursor", "getShowCursor", "()Z", "textFieldMagnifierNode", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNode;", "calculateOffsetToFollow", "currSelection", "currTextLayoutSize", "calculateOffsetToFollow-72CqOWE", "(JI)I", "onAttach", "", "onGloballyPositioned", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "startCursorJob", "updateNode", "applySemantics", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "draw", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "drawCursor", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "drawHighlight", "highlight", "Lkotlin/Pair;", "Landroidx/compose/foundation/text/input/TextHighlightType;", "textLayoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "drawSelection", "selection", "drawSelection-Sb-Bc2M", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;JLandroidx/compose/ui/text/TextLayoutResult;)V", "drawText", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "measureHorizontalScroll", "measureHorizontalScroll-3p2s80s", "measureVerticalScroll", "measureVerticalScroll-3p2s80s", "updateScrollState", "Landroidx/compose/ui/unit/Density;", "containerSize", "textLayoutSize", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "updateScrollState-tIlFzwE", "(Landroidx/compose/ui/unit/Density;IIJLandroidx/compose/ui/unit/LayoutDirection;)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldCoreModifierNode extends androidx.compose.ui.node.DelegatingNode implements androidx.compose.ui.node.LayoutModifierNode, androidx.compose.ui.node.DrawModifierNode, androidx.compose.ui.node.CompositionLocalConsumerModifierNode, androidx.compose.ui.node.GlobalPositionAwareModifierNode, androidx.compose.ui.node.SemanticsModifierNode {
    public static final int $stable = 8;
    private kotlinx.coroutines.Job changeObserverJob;
    private final androidx.compose.foundation.text.input.internal.CursorAnimationState cursorAnimation;
    private androidx.compose.ui.graphics.Brush cursorBrush;
    private boolean isDragHovered;
    private boolean isFocused;
    private androidx.compose.foundation.gestures.Orientation orientation;
    private androidx.compose.ui.geometry.Rect previousCursorRect;
    private androidx.compose.ui.text.TextRange previousSelection;
    private int previousTextLayoutSize;
    private androidx.compose.foundation.ScrollState scrollState;
    private final androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode textFieldMagnifierNode;
    private androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState textFieldSelectionState;
    private androidx.compose.foundation.text.input.internal.TransformedTextFieldState textFieldState;
    private androidx.compose.foundation.text.input.internal.TextLayoutState textLayoutState;
    private boolean writeable;

    static {
            return
    }

    public TextFieldCoreModifierNode(boolean r1, boolean r2, androidx.compose.foundation.text.input.internal.TextLayoutState r3, androidx.compose.foundation.text.input.internal.TransformedTextFieldState r4, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r5, androidx.compose.ui.graphics.Brush r6, boolean r7, androidx.compose.foundation.ScrollState r8, androidx.compose.foundation.gestures.Orientation r9) {
            r0 = this;
            r0.<init>()
            r0.isFocused = r1
            r0.isDragHovered = r2
            r0.textLayoutState = r3
            r0.textFieldState = r4
            r0.textFieldSelectionState = r5
            r0.cursorBrush = r6
            r0.writeable = r7
            r0.scrollState = r8
            r0.orientation = r9
            androidx.compose.foundation.text.input.internal.CursorAnimationState r1 = new androidx.compose.foundation.text.input.internal.CursorAnimationState
            r1.<init>()
            r0.cursorAnimation = r1
            androidx.compose.ui.geometry.Rect r1 = new androidx.compose.ui.geometry.Rect
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            r1.<init>(r2, r2, r2, r2)
            r0.previousCursorRect = r1
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = r0.textFieldState
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r2 = r0.textFieldSelectionState
            androidx.compose.foundation.text.input.internal.TextLayoutState r3 = r0.textLayoutState
            boolean r4 = r0.isFocused
            if (r4 != 0) goto L36
            boolean r4 = r0.isDragHovered
            if (r4 == 0) goto L34
            goto L36
        L34:
            r4 = 0
            goto L37
        L36:
            r4 = 1
        L37:
            androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode r1 = androidx.compose.foundation.text.input.internal.selection.AndroidTextFieldMagnifier_androidKt.textFieldMagnifierNode(r1, r2, r3, r4)
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.node.DelegatableNode r1 = r0.delegate(r1)
            androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode r1 = (androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode) r1
            r0.textFieldMagnifierNode = r1
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.CursorAnimationState access$getCursorAnimation$p(androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r0) {
            androidx.compose.foundation.text.input.internal.CursorAnimationState r0 = r0.cursorAnimation
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.ScrollState access$getScrollState$p(androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r0) {
            androidx.compose.foundation.ScrollState r0 = r0.scrollState
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.TransformedTextFieldState access$getTextFieldState$p(androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r0) {
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r0.textFieldState
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.TextLayoutState access$getTextLayoutState$p(androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r0) {
            androidx.compose.foundation.text.input.internal.TextLayoutState r0 = r0.textLayoutState
            return r0
    }

    /* renamed from: access$updateScrollState-tIlFzwE  reason: not valid java name */
    public static final /* synthetic */ void m1194access$updateScrollStatetIlFzwE(androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode r0, androidx.compose.ui.unit.Density r1, int r2, int r3, long r4, androidx.compose.ui.unit.LayoutDirection r6) {
            r0.m1199updateScrollStatetIlFzwE(r1, r2, r3, r4, r6)
            return
    }

    /* renamed from: calculateOffsetToFollow-72CqOWE  reason: not valid java name */
    private final int m1195calculateOffsetToFollow72CqOWE(long r5, int r7) {
            r4 = this;
            androidx.compose.ui.text.TextRange r0 = r4.previousSelection
            if (r0 == 0) goto L34
            int r1 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r5)
            long r2 = r0.m5788unboximpl()
            int r0 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r2)
            if (r1 != r0) goto L34
            androidx.compose.ui.text.TextRange r0 = r4.previousSelection
            if (r0 == 0) goto L2f
            int r1 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r5)
            long r2 = r0.m5788unboximpl()
            int r0 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r2)
            if (r1 != r0) goto L2f
            int r0 = r4.previousTextLayoutSize
            if (r7 == r0) goto L2d
            int r5 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r5)
            goto L38
        L2d:
            r5 = -1
            goto L38
        L2f:
            int r5 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r5)
            goto L38
        L34:
            int r5 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r5)
        L38:
            return r5
    }

    private final void drawCursor(androidx.compose.ui.graphics.drawscope.DrawScope r17) {
            r16 = this;
            r0 = r16
            androidx.compose.foundation.text.input.internal.CursorAnimationState r1 = r0.cursorAnimation
            float r11 = r1.getCursorAlpha()
            r1 = 0
            int r1 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r1 != 0) goto Le
            goto L14
        Le:
            boolean r1 = r16.getShowCursor()
            if (r1 != 0) goto L15
        L14:
            return
        L15:
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r0.textFieldSelectionState
            androidx.compose.ui.geometry.Rect r1 = r1.getCursorRect()
            androidx.compose.ui.graphics.Brush r3 = r0.cursorBrush
            long r4 = r1.m3633getTopCenterF1C5BW0()
            long r6 = r1.m3626getBottomCenterF1C5BW0()
            float r8 = r1.getWidth()
            r14 = 432(0x1b0, float:6.05E-43)
            r15 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r2 = r17
            androidx.compose.ui.graphics.drawscope.DrawScope.m4381drawLine1RTmtNc$default(r2, r3, r4, r6, r8, r9, r10, r11, r12, r13, r14, r15)
            return
    }

    private final void drawHighlight(androidx.compose.ui.graphics.drawscope.DrawScope r13, kotlin.Pair<androidx.compose.foundation.text.input.TextHighlightType, androidx.compose.ui.text.TextRange> r14, androidx.compose.ui.text.TextLayoutResult r15) {
            r12 = this;
            java.lang.Object r0 = r14.component1()
            androidx.compose.foundation.text.input.TextHighlightType r0 = (androidx.compose.foundation.text.input.TextHighlightType) r0
            int r0 = r0.m1119unboximpl()
            java.lang.Object r14 = r14.component2()
            androidx.compose.ui.text.TextRange r14 = (androidx.compose.ui.text.TextRange) r14
            long r1 = r14.m5788unboximpl()
            boolean r14 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r1)
            if (r14 == 0) goto L1b
            return
        L1b:
            int r14 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r1)
            int r1 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r1)
            androidx.compose.ui.graphics.Path r3 = r15.getPathForRange(r14, r1)
            androidx.compose.foundation.text.input.TextHighlightType$Companion r14 = androidx.compose.foundation.text.input.TextHighlightType.Companion
            int r14 = r14.m1120getHandwritingDeletePreviewsxJuwY()
            boolean r14 = androidx.compose.foundation.text.input.TextHighlightType.m1116equalsimpl0(r0, r14)
            if (r14 == 0) goto L87
            androidx.compose.ui.text.TextLayoutInput r14 = r15.getLayoutInput()
            androidx.compose.ui.text.TextStyle r14 = r14.getStyle()
            androidx.compose.ui.graphics.Brush r4 = r14.getBrush()
            if (r4 == 0) goto L4f
            r9 = 56
            r10 = 0
            r5 = 1045220557(0x3e4ccccd, float:0.2)
            r6 = 0
            r7 = 0
            r8 = 0
            r2 = r13
            androidx.compose.ui.graphics.drawscope.DrawScope.m4385drawPathGBMwjPU$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            goto La5
        L4f:
            androidx.compose.ui.text.TextLayoutInput r14 = r15.getLayoutInput()
            androidx.compose.ui.text.TextStyle r14 = r14.getStyle()
            long r14 = r14.m5814getColor0d7_KjU()
            r0 = 16
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r0 == 0) goto L62
            goto L68
        L62:
            androidx.compose.ui.graphics.Color$Companion r14 = androidx.compose.ui.graphics.Color.Companion
            long r14 = r14.m3866getBlack0d7_KjU()
        L68:
            r4 = r14
            float r14 = androidx.compose.ui.graphics.Color.m3842getAlphaimpl(r4)
            r15 = 1045220557(0x3e4ccccd, float:0.2)
            float r6 = r14 * r15
            r10 = 14
            r11 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            long r4 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r4, r6, r7, r8, r9, r10, r11)
            r10 = 60
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r2 = r13
            androidx.compose.ui.graphics.drawscope.DrawScope.m4386drawPathLG529CI$default(r2, r3, r4, r6, r7, r8, r9, r10, r11)
            goto La5
        L87:
            r14 = r12
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r14 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r14
            androidx.compose.runtime.ProvidableCompositionLocal r15 = androidx.compose.foundation.text.selection.TextSelectionColorsKt.getLocalTextSelectionColors()
            androidx.compose.runtime.CompositionLocal r15 = (androidx.compose.runtime.CompositionLocal) r15
            java.lang.Object r14 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r14, r15)
            androidx.compose.foundation.text.selection.TextSelectionColors r14 = (androidx.compose.foundation.text.selection.TextSelectionColors) r14
            long r4 = r14.m1409getBackgroundColor0d7_KjU()
            r10 = 60
            r11 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r2 = r13
            androidx.compose.ui.graphics.drawscope.DrawScope.m4386drawPathLG529CI$default(r2, r3, r4, r6, r7, r8, r9, r10, r11)
        La5:
            return
    }

    /* renamed from: drawSelection-Sb-Bc2M  reason: not valid java name */
    private final void m1196drawSelectionSbBc2M(androidx.compose.ui.graphics.drawscope.DrawScope r12, long r13, androidx.compose.ui.text.TextLayoutResult r15) {
            r11 = this;
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r13)
            int r13 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r13)
            if (r0 == r13) goto L2c
            r14 = r11
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r14 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r14
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.foundation.text.selection.TextSelectionColorsKt.getLocalTextSelectionColors()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            java.lang.Object r14 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r14, r1)
            androidx.compose.foundation.text.selection.TextSelectionColors r14 = (androidx.compose.foundation.text.selection.TextSelectionColors) r14
            long r3 = r14.m1409getBackgroundColor0d7_KjU()
            androidx.compose.ui.graphics.Path r2 = r15.getPathForRange(r0, r13)
            r9 = 60
            r10 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r1 = r12
            androidx.compose.ui.graphics.drawscope.DrawScope.m4386drawPathLG529CI$default(r1, r2, r3, r5, r6, r7, r8, r9, r10)
        L2c:
            return
    }

    private final void drawText(androidx.compose.ui.graphics.drawscope.DrawScope r2, androidx.compose.ui.text.TextLayoutResult r3) {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.DrawContext r2 = r2.getDrawContext()
            androidx.compose.ui.graphics.Canvas r2 = r2.getCanvas()
            androidx.compose.ui.text.TextPainter r0 = androidx.compose.ui.text.TextPainter.INSTANCE
            r0.paint(r2, r3)
            return
    }

    private final boolean getShowCursor() {
            r1 = this;
            boolean r0 = r1.writeable
            if (r0 == 0) goto L16
            boolean r0 = r1.isFocused
            if (r0 != 0) goto Lc
            boolean r0 = r1.isDragHovered
            if (r0 == 0) goto L16
        Lc:
            androidx.compose.ui.graphics.Brush r0 = r1.cursorBrush
            boolean r0 = androidx.compose.foundation.text.input.internal.TextFieldCoreModifierKt.access$isSpecified(r0)
            if (r0 == 0) goto L16
            r0 = 1
            goto L17
        L16:
            r0 = 0
        L17:
            return r0
    }

    /* renamed from: measureHorizontalScroll-3p2s80s  reason: not valid java name */
    private final androidx.compose.ui.layout.MeasureResult m1197measureHorizontalScroll3p2s80s(androidx.compose.ui.layout.MeasureScope r9, androidx.compose.ui.layout.Measurable r10, long r11) {
            r8 = this;
            r6 = 13
            r7 = 0
            r2 = 0
            r3 = 2147483647(0x7fffffff, float:NaN)
            r4 = 0
            r5 = 0
            r0 = r11
            long r0 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r0, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.layout.Placeable r10 = r10.mo5175measureBRTryo0(r0)
            int r0 = r10.getWidth()
            int r11 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r11)
            int r2 = java.lang.Math.min(r0, r11)
            int r3 = r10.getHeight()
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$measureHorizontalScroll$1 r11 = new androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$measureHorizontalScroll$1
            r11.<init>(r8, r9, r2, r10)
            r5 = r11
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r6 = 4
            r4 = 0
            r1 = r9
            androidx.compose.ui.layout.MeasureResult r9 = androidx.compose.ui.layout.MeasureScope.layout$default(r1, r2, r3, r4, r5, r6, r7)
            return r9
    }

    /* renamed from: measureVerticalScroll-3p2s80s  reason: not valid java name */
    private final androidx.compose.ui.layout.MeasureResult m1198measureVerticalScroll3p2s80s(androidx.compose.ui.layout.MeasureScope r9, androidx.compose.ui.layout.Measurable r10, long r11) {
            r8 = this;
            r6 = 7
            r7 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 2147483647(0x7fffffff, float:NaN)
            r0 = r11
            long r0 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r0, r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.layout.Placeable r10 = r10.mo5175measureBRTryo0(r0)
            int r0 = r10.getHeight()
            int r11 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r11)
            int r3 = java.lang.Math.min(r0, r11)
            int r2 = r10.getWidth()
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$measureVerticalScroll$1 r11 = new androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$measureVerticalScroll$1
            r11.<init>(r8, r9, r3, r10)
            r5 = r11
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r6 = 4
            r4 = 0
            r1 = r9
            androidx.compose.ui.layout.MeasureResult r9 = androidx.compose.ui.layout.MeasureScope.layout$default(r1, r2, r3, r4, r5, r6, r7)
            return r9
    }

    private final void startCursorJob() {
            r6 = this;
            kotlinx.coroutines.CoroutineScope r0 = r6.getCoroutineScope()
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$startCursorJob$1 r1 = new androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$startCursorJob$1
            r2 = 0
            r1.<init>(r6, r2)
            r3 = r1
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = 3
            r5 = 0
            r1 = 0
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            r6.changeObserverJob = r0
            return
    }

    /* renamed from: updateScrollState-tIlFzwE  reason: not valid java name */
    private final void m1199updateScrollStatetIlFzwE(androidx.compose.ui.unit.Density r9, int r10, int r11, long r12, androidx.compose.ui.unit.LayoutDirection r14) {
            r8 = this;
            int r0 = r11 - r10
            androidx.compose.foundation.ScrollState r1 = r8.scrollState
            r1.setMaxValue$foundation_release(r0)
            int r0 = r8.m1195calculateOffsetToFollow72CqOWE(r12, r11)
            if (r0 < 0) goto Lca
            boolean r1 = r8.getShowCursor()
            if (r1 != 0) goto L15
            goto Lca
        L15:
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = r8.textLayoutState
            androidx.compose.ui.text.TextLayoutResult r1 = r1.getLayoutResult()
            if (r1 != 0) goto L1e
            return
        L1e:
            kotlin.ranges.IntRange r2 = new kotlin.ranges.IntRange
            androidx.compose.ui.text.TextLayoutInput r3 = r1.getLayoutInput()
            androidx.compose.ui.text.AnnotatedString r3 = r3.getText()
            int r3 = r3.length()
            r4 = 0
            r2.<init>(r4, r3)
            kotlin.ranges.ClosedRange r2 = (kotlin.ranges.ClosedRange) r2
            int r0 = kotlin.ranges.RangesKt.coerceIn(r0, r2)
            androidx.compose.ui.geometry.Rect r0 = r1.getCursorRect(r0)
            androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Rtl
            r2 = 1
            if (r14 != r1) goto L41
            r14 = r2
            goto L42
        L41:
            r14 = r4
        L42:
            androidx.compose.ui.geometry.Rect r9 = androidx.compose.foundation.text.input.internal.TextFieldCoreModifierKt.access$getCursorRectInScroller(r9, r0, r14, r11)
            float r14 = r9.getLeft()
            androidx.compose.ui.geometry.Rect r1 = r8.previousCursorRect
            float r1 = r1.getLeft()
            int r14 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r14 != 0) goto L66
            float r14 = r9.getTop()
            androidx.compose.ui.geometry.Rect r1 = r8.previousCursorRect
            float r1 = r1.getTop()
            int r14 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r14 != 0) goto L66
            int r14 = r8.previousTextLayoutSize
            if (r11 == r14) goto Lca
        L66:
            androidx.compose.foundation.gestures.Orientation r14 = r8.orientation
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r14 != r1) goto L6d
            r4 = r2
        L6d:
            if (r4 == 0) goto L74
            float r14 = r9.getTop()
            goto L78
        L74:
            float r14 = r9.getLeft()
        L78:
            if (r4 == 0) goto L7f
            float r1 = r9.getBottom()
            goto L83
        L7f:
            float r1 = r9.getRight()
        L83:
            androidx.compose.foundation.ScrollState r2 = r8.scrollState
            int r2 = r2.getValue()
            int r3 = r2 + r10
            float r3 = (float) r3
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 <= 0) goto L92
        L90:
            float r1 = r1 - r3
            goto Lab
        L92:
            float r2 = (float) r2
            int r4 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            if (r4 >= 0) goto L9f
            float r5 = r1 - r14
            float r6 = (float) r10
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto L9f
            goto L90
        L9f:
            if (r4 >= 0) goto Laa
            float r1 = r1 - r14
            float r10 = (float) r10
            int r10 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            if (r10 > 0) goto Laa
            float r1 = r14 - r2
            goto Lab
        Laa:
            r1 = 0
        Lab:
            androidx.compose.ui.text.TextRange r10 = androidx.compose.ui.text.TextRange.m5772boximpl(r12)
            r8.previousSelection = r10
            r8.previousCursorRect = r9
            r8.previousTextLayoutSize = r11
            kotlinx.coroutines.CoroutineScope r2 = r8.getCoroutineScope()
            kotlinx.coroutines.CoroutineStart r4 = kotlinx.coroutines.CoroutineStart.UNDISPATCHED
            androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$updateScrollState$1 r9 = new androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$updateScrollState$1
            r10 = 0
            r9.<init>(r8, r1, r0, r10)
            r5 = r9
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = 1
            r7 = 0
            r3 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
        Lca:
            return
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2) {
            r1 = this;
            androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode r0 = r1.textFieldMagnifierNode
            r0.applySemantics(r2)
            return
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r6) {
            r5 = this;
            r6.drawContent()
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r5.textFieldState
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getVisualText()
            androidx.compose.foundation.text.input.internal.TextLayoutState r1 = r5.textLayoutState
            androidx.compose.ui.text.TextLayoutResult r1 = r1.getLayoutResult()
            if (r1 != 0) goto L12
            return
        L12:
            kotlin.Pair r2 = r0.getHighlight()
            if (r2 == 0) goto L1e
            r3 = r6
            androidx.compose.ui.graphics.drawscope.DrawScope r3 = (androidx.compose.ui.graphics.drawscope.DrawScope) r3
            r5.drawHighlight(r3, r2, r1)
        L1e:
            long r2 = r0.m1108getSelectiond9O1mEE()
            boolean r2 = androidx.compose.ui.text.TextRange.m5778getCollapsedimpl(r2)
            if (r2 == 0) goto L38
            r2 = r6
            androidx.compose.ui.graphics.drawscope.DrawScope r2 = (androidx.compose.ui.graphics.drawscope.DrawScope) r2
            r5.drawText(r2, r1)
            boolean r0 = r0.shouldShowSelection()
            if (r0 == 0) goto L4e
            r5.drawCursor(r2)
            goto L4e
        L38:
            boolean r2 = r0.shouldShowSelection()
            if (r2 == 0) goto L48
            r2 = r6
            androidx.compose.ui.graphics.drawscope.DrawScope r2 = (androidx.compose.ui.graphics.drawscope.DrawScope) r2
            long r3 = r0.m1108getSelectiond9O1mEE()
            r5.m1196drawSelectionSbBc2M(r2, r3, r1)
        L48:
            r0 = r6
            androidx.compose.ui.graphics.drawscope.DrawScope r0 = (androidx.compose.ui.graphics.drawscope.DrawScope) r0
            r5.drawText(r0, r1)
        L4e:
            androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode r0 = r5.textFieldMagnifierNode
            r0.draw(r6)
            return
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r3, androidx.compose.ui.layout.Measurable r4, long r5) {
            r2 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r2.orientation
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r0 != r1) goto Lb
            androidx.compose.ui.layout.MeasureResult r3 = r2.m1198measureVerticalScroll3p2s80s(r3, r4, r5)
            goto Lf
        Lb:
            androidx.compose.ui.layout.MeasureResult r3 = r2.m1197measureHorizontalScroll3p2s80s(r3, r4, r5)
        Lf:
            return r3
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r1 = this;
            boolean r0 = r1.isFocused
            if (r0 == 0) goto Ld
            boolean r0 = r1.getShowCursor()
            if (r0 == 0) goto Ld
            r1.startCursorJob()
        Ld:
            return
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public void onGloballyPositioned(androidx.compose.ui.layout.LayoutCoordinates r2) {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TextLayoutState r0 = r1.textLayoutState
            r0.setCoreNodeCoordinates(r2)
            androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode r0 = r1.textFieldMagnifierNode
            r0.onGloballyPositioned(r2)
            return
    }

    public final void updateNode(boolean r7, boolean r8, androidx.compose.foundation.text.input.internal.TextLayoutState r9, androidx.compose.foundation.text.input.internal.TransformedTextFieldState r10, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r11, androidx.compose.ui.graphics.Brush r12, boolean r13, androidx.compose.foundation.ScrollState r14, androidx.compose.foundation.gestures.Orientation r15) {
            r6 = this;
            boolean r0 = r6.getShowCursor()
            boolean r1 = r6.isFocused
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2 = r6.textFieldState
            androidx.compose.foundation.text.input.internal.TextLayoutState r3 = r6.textLayoutState
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r4 = r6.textFieldSelectionState
            androidx.compose.foundation.ScrollState r5 = r6.scrollState
            r6.isFocused = r7
            r6.isDragHovered = r8
            r6.textLayoutState = r9
            r6.textFieldState = r10
            r6.textFieldSelectionState = r11
            r6.cursorBrush = r12
            r6.writeable = r13
            r6.scrollState = r14
            r6.orientation = r15
            androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode r12 = r6.textFieldMagnifierNode
            r13 = 1
            if (r7 != 0) goto L2a
            if (r8 == 0) goto L28
            goto L2a
        L28:
            r7 = 0
            goto L2b
        L2a:
            r7 = r13
        L2b:
            r12.update(r10, r11, r9, r7)
            boolean r7 = r6.getShowCursor()
            if (r7 != 0) goto L44
            kotlinx.coroutines.Job r7 = r6.changeObserverJob
            r8 = 0
            if (r7 == 0) goto L3c
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r7, r8, r13, r8)
        L3c:
            r6.changeObserverJob = r8
            androidx.compose.foundation.text.input.internal.CursorAnimationState r7 = r6.cursorAnimation
            r7.cancelAndHide()
            goto L51
        L44:
            if (r1 == 0) goto L4e
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r10)
            if (r7 == 0) goto L4e
            if (r0 != 0) goto L51
        L4e:
            r6.startCursorJob()
        L51:
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r10)
            if (r7 == 0) goto L69
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r9)
            if (r7 == 0) goto L69
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r11)
            if (r7 == 0) goto L69
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r14)
            if (r7 != 0) goto L6f
        L69:
            r7 = r6
            androidx.compose.ui.node.LayoutModifierNode r7 = (androidx.compose.ui.node.LayoutModifierNode) r7
            androidx.compose.ui.node.LayoutModifierNodeKt.invalidateMeasurement(r7)
        L6f:
            return
    }
}
