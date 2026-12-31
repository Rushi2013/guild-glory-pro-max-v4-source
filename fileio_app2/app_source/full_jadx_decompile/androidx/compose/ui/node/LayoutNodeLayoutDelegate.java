package androidx.compose.ui.node;
/* compiled from: LayoutNodeLayoutDelegate.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0000\u0018\u00002\u00020\u0001:\u0002ghB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\r\u0010R\u001a\u00020MH\u0000¢\u0006\u0002\bSJ\u0006\u0010T\u001a\u00020MJ\u0006\u0010U\u001a\u00020MJ\r\u0010V\u001a\u00020MH\u0000¢\u0006\u0002\bWJ\r\u0010X\u001a\u00020MH\u0000¢\u0006\u0002\bYJ\r\u0010Z\u001a\u00020MH\u0000¢\u0006\u0002\b[J\r\u0010\\\u001a\u00020MH\u0000¢\u0006\u0002\b]J\u0006\u0010^\u001a\u00020MJ\u001a\u0010_\u001a\u00020M2\u0006\u0010`\u001a\u00020\"H\u0002ø\u0001\u0000¢\u0006\u0004\ba\u0010bJ\u001a\u0010c\u001a\u00020M2\u0006\u0010`\u001a\u00020\"H\u0002ø\u0001\u0000¢\u0006\u0004\bd\u0010bJ\u0006\u0010e\u001a\u00020MJ\u0006\u0010f\u001a\u00020MR\u0014\u0010\u0005\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0019\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001e\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0014\u0010\u001f\u001a\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010\rR\u0019\u0010!\u001a\u0004\u0018\u00010\"8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0019\u0010%\u001a\u0004\u0018\u00010\"8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b&\u0010$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010'\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0016R\u000e\u0010)\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010+\u001a\u00020*2\u0006\u0010\u001c\u001a\u00020*@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0016\u0010.\u001a\u0004\u0018\u00010\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\bR$\u00100\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0016\"\u0004\b2\u0010\u0018R$\u00103\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0016\"\u0004\b5\u0010\u0018R\u001e\u00106\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0016R\u000e\u00108\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00109\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u0016R*\u0010<\u001a\b\u0018\u00010;R\u00020\u00002\f\u0010\u001c\u001a\b\u0018\u00010;R\u00020\u0000@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0018\u0010?\u001a\u00060@R\u00020\u0000X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u001e\u0010C\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\u0016R\u000e\u0010E\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010G\u001a\u00020H8F¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0014\u0010K\u001a\b\u0012\u0004\u0012\u00020M0LX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010N\u001a\u00020\"X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010OR\u0014\u0010P\u001a\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010\r\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006i"}, d2 = {"Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;", "", "layoutNode", "Landroidx/compose/ui/node/LayoutNode;", "(Landroidx/compose/ui/node/LayoutNode;)V", "alignmentLinesOwner", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "getAlignmentLinesOwner$ui_release", "()Landroidx/compose/ui/node/AlignmentLinesOwner;", "value", "", "childrenAccessingCoordinatesDuringPlacement", "getChildrenAccessingCoordinatesDuringPlacement", "()I", "setChildrenAccessingCoordinatesDuringPlacement", "(I)V", "childrenAccessingLookaheadCoordinatesDuringPlacement", "getChildrenAccessingLookaheadCoordinatesDuringPlacement", "setChildrenAccessingLookaheadCoordinatesDuringPlacement", "", "coordinatesAccessedDuringModifierPlacement", "getCoordinatesAccessedDuringModifierPlacement", "()Z", "setCoordinatesAccessedDuringModifierPlacement", "(Z)V", "coordinatesAccessedDuringPlacement", "getCoordinatesAccessedDuringPlacement", "setCoordinatesAccessedDuringPlacement", "<set-?>", "detachedFromParentLookaheadPass", "getDetachedFromParentLookaheadPass$ui_release", "height", "getHeight$ui_release", "lastConstraints", "Landroidx/compose/ui/unit/Constraints;", "getLastConstraints-DWUhwKw", "()Landroidx/compose/ui/unit/Constraints;", "lastLookaheadConstraints", "getLastLookaheadConstraints-DWUhwKw", "layoutPending", "getLayoutPending$ui_release", "layoutPendingForAlignment", "Landroidx/compose/ui/node/LayoutNode$LayoutState;", "layoutState", "getLayoutState$ui_release", "()Landroidx/compose/ui/node/LayoutNode$LayoutState;", "lookaheadAlignmentLinesOwner", "getLookaheadAlignmentLinesOwner$ui_release", "lookaheadCoordinatesAccessedDuringModifierPlacement", "getLookaheadCoordinatesAccessedDuringModifierPlacement", "setLookaheadCoordinatesAccessedDuringModifierPlacement", "lookaheadCoordinatesAccessedDuringPlacement", "getLookaheadCoordinatesAccessedDuringPlacement", "setLookaheadCoordinatesAccessedDuringPlacement", "lookaheadLayoutPending", "getLookaheadLayoutPending$ui_release", "lookaheadLayoutPendingForAlignment", "lookaheadMeasurePending", "getLookaheadMeasurePending$ui_release", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate;", "lookaheadPassDelegate", "getLookaheadPassDelegate$ui_release", "()Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate;", "measurePassDelegate", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "getMeasurePassDelegate$ui_release", "()Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "measurePending", "getMeasurePending$ui_release", "nextChildLookaheadPlaceOrder", "nextChildPlaceOrder", "outerCoordinator", "Landroidx/compose/ui/node/NodeCoordinator;", "getOuterCoordinator", "()Landroidx/compose/ui/node/NodeCoordinator;", "performMeasureBlock", "Lkotlin/Function0;", "", "performMeasureConstraints", "J", "width", "getWidth$ui_release", "ensureLookaheadDelegateCreated", "ensureLookaheadDelegateCreated$ui_release", "invalidateParentData", "markChildrenDirty", "markLayoutPending", "markLayoutPending$ui_release", "markLookaheadLayoutPending", "markLookaheadLayoutPending$ui_release", "markLookaheadMeasurePending", "markLookaheadMeasurePending$ui_release", "markMeasurePending", "markMeasurePending$ui_release", "onCoordinatesUsed", "performLookaheadMeasure", "constraints", "performLookaheadMeasure-BRTryo0", "(J)V", "performMeasure", "performMeasure-BRTryo0", "resetAlignmentLines", "updateParentData", "LookaheadPassDelegate", "MeasurePassDelegate", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutNodeLayoutDelegate {
    public static final int $stable = 8;
    private int childrenAccessingCoordinatesDuringPlacement;
    private int childrenAccessingLookaheadCoordinatesDuringPlacement;
    private boolean coordinatesAccessedDuringModifierPlacement;
    private boolean coordinatesAccessedDuringPlacement;
    private boolean detachedFromParentLookaheadPass;
    private final androidx.compose.ui.node.LayoutNode layoutNode;
    private boolean layoutPending;
    private boolean layoutPendingForAlignment;
    private androidx.compose.ui.node.LayoutNode.LayoutState layoutState;
    private boolean lookaheadCoordinatesAccessedDuringModifierPlacement;
    private boolean lookaheadCoordinatesAccessedDuringPlacement;
    private boolean lookaheadLayoutPending;
    private boolean lookaheadLayoutPendingForAlignment;
    private boolean lookaheadMeasurePending;
    private androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate;
    private final androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate measurePassDelegate;
    private boolean measurePending;
    private int nextChildLookaheadPlaceOrder;
    private int nextChildPlaceOrder;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> performMeasureBlock;
    private long performMeasureConstraints;

    /* compiled from: LayoutNodeLayoutDelegate.kt */
    @kotlin.Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0014\u0010b\u001a\u000e\u0012\u0004\u0012\u00020d\u0012\u0004\u0012\u00020J0cH\u0016J\b\u0010e\u001a\u00020.H\u0002J\b\u0010f\u001a\u00020.H\u0002J\u001c\u0010g\u001a\u00020.2\u0012\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020.0,H\u0016J!\u0010i\u001a\u00020.2\u0016\u0010h\u001a\u0012\u0012\b\u0012\u00060\u0000R\u00020\b\u0012\u0004\u0012\u00020.0,H\u0082\bJ\u0011\u0010j\u001a\u00020J2\u0006\u0010k\u001a\u00020dH\u0096\u0002J\u000e\u0010l\u001a\u00020.2\u0006\u0010m\u001a\u00020\u0012J\u0006\u0010n\u001a\u00020.J\b\u0010o\u001a\u00020.H\u0016J\b\u0010p\u001a\u00020.H\u0002J\b\u0010q\u001a\u00020.H\u0002J\u0010\u0010r\u001a\u00020J2\u0006\u0010s\u001a\u00020JH\u0016J\u0010\u0010t\u001a\u00020J2\u0006\u0010u\u001a\u00020JH\u0016J\u001a\u0010v\u001a\u00020\u00012\u0006\u0010w\u001a\u00020$H\u0016ø\u0001\u0000¢\u0006\u0004\bx\u0010yJ\u0010\u0010z\u001a\u00020J2\u0006\u0010s\u001a\u00020JH\u0016J\u0010\u0010{\u001a\u00020J2\u0006\u0010u\u001a\u00020JH\u0016J\u0006\u0010|\u001a\u00020.J\b\u0010}\u001a\u00020.H\u0002J\b\u0010~\u001a\u00020.H\u0002J\u0006\u0010\u007f\u001a\u00020.J\u000f\u0010\u0080\u0001\u001a\u00020.H\u0000¢\u0006\u0003\b\u0081\u0001JC\u0010\u0082\u0001\u001a\u00020.2\u0007\u0010\u0083\u0001\u001a\u0002032\u0007\u0010\u0084\u0001\u001a\u0002082\u001a\u0010\u0085\u0001\u001a\u0015\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.\u0018\u00010,¢\u0006\u0002\b/H\u0014ø\u0001\u0000¢\u0006\u0006\b\u0086\u0001\u0010\u0087\u0001J0\u0010\u0082\u0001\u001a\u00020.2\u0007\u0010\u0083\u0001\u001a\u0002032\u0007\u0010\u0084\u0001\u001a\u0002082\u0007\u0010\u0088\u0001\u001a\u00020(H\u0014ø\u0001\u0000¢\u0006\u0006\b\u0086\u0001\u0010\u0089\u0001JN\u0010\u008a\u0001\u001a\u00020.2\u0007\u0010\u0083\u0001\u001a\u0002032\u0007\u0010\u0084\u0001\u001a\u0002082\u001a\u0010\u0085\u0001\u001a\u0015\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.\u0018\u00010,¢\u0006\u0002\b/2\t\u0010\u0088\u0001\u001a\u0004\u0018\u00010(H\u0002ø\u0001\u0000¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001b\u0010\u008d\u0001\u001a\u00020\u00122\u0006\u0010w\u001a\u00020$ø\u0001\u0000¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u0007\u0010\u0090\u0001\u001a\u00020.J\t\u0010\u0091\u0001\u001a\u00020.H\u0016J\t\u0010\u0092\u0001\u001a\u00020.H\u0016J\u0013\u0010\u0093\u0001\u001a\u00020.2\b\u0010\u0094\u0001\u001a\u00030\u0095\u0001H\u0002J\u0007\u0010\u0096\u0001\u001a\u00020\u0012R\u0018\u0010\u0006\u001a\f\u0012\b\u0012\u00060\u0000R\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\f\u0012\b\u0012\u00060\u0000R\u00020\b0\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u0012X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0014\"\u0004\b\u001f\u0010\u0016R$\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0012@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R\u0019\u0010#\u001a\u0004\u0018\u00010$8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b%\u0010&R\"\u0010)\u001a\u0004\u0018\u00010(2\b\u0010'\u001a\u0004\u0018\u00010(@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+RD\u00100\u001a\u0015\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.\u0018\u00010,¢\u0006\u0002\b/2\u0019\u0010'\u001a\u0015\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020.\u0018\u00010,¢\u0006\u0002\b/@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R&\u00104\u001a\u0002032\u0006\u0010'\u001a\u000203@BX\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u00107\u001a\u0004\b5\u00106R\u001e\u00109\u001a\u0002082\u0006\u0010'\u001a\u000208@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u001e\u0010<\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u0014R\u0016\u0010>\u001a\u0004\u0018\u00010$X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u0018\u0010?\u001a\u00060@R\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u001a\u0010C\u001a\u00020DX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0014\u0010I\u001a\u00020J8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bK\u0010LR\u000e\u0010M\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010N\u001a\u00020J8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u0010LR\u000e\u0010P\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010Q\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\"\u0010U\u001a\u0004\u0018\u00010T2\b\u0010'\u001a\u0004\u0018\u00010T@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\bV\u0010WR\u000e\u0010X\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010Y\u001a\u00020JX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010L\"\u0004\b[\u0010\\R\u001a\u0010]\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010\u0014\"\u0004\b_\u0010\u0016R\u0018\u0010`\u001a\u00020J2\u0006\u0010'\u001a\u00020J@BX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0097\u0001"}, d2 = {"Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate;", "Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "Landroidx/compose/ui/node/MotionReferencePlacementDelegate;", "(Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;)V", "_childDelegates", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;", "alignmentLines", "Landroidx/compose/ui/node/AlignmentLines;", "getAlignmentLines", "()Landroidx/compose/ui/node/AlignmentLines;", "childDelegates", "", "getChildDelegates$ui_release", "()Ljava/util/List;", "childDelegatesDirty", "", "getChildDelegatesDirty$ui_release", "()Z", "setChildDelegatesDirty$ui_release", "(Z)V", "duringAlignmentLinesQuery", "getDuringAlignmentLinesQuery$ui_release", "setDuringAlignmentLinesQuery$ui_release", "innerCoordinator", "Landroidx/compose/ui/node/NodeCoordinator;", "getInnerCoordinator", "()Landroidx/compose/ui/node/NodeCoordinator;", "isPlaced", "setPlaced", "new", "isPlacedUnderMotionFrameOfReference", "setPlacedUnderMotionFrameOfReference", "lastConstraints", "Landroidx/compose/ui/unit/Constraints;", "getLastConstraints-DWUhwKw", "()Landroidx/compose/ui/unit/Constraints;", "<set-?>", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "lastExplicitLayer", "getLastExplicitLayer$ui_release", "()Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "", "Lkotlin/ExtensionFunctionType;", "lastLayerBlock", "getLastLayerBlock$ui_release", "()Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/unit/IntOffset;", "lastPosition", "getLastPosition-nOcc-ac$ui_release", "()J", "J", "", "lastZIndex", "getLastZIndex$ui_release", "()F", "layingOutChildren", "getLayingOutChildren", "lookaheadConstraints", "measurePassDelegate", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "getMeasurePassDelegate$ui_release", "()Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "measuredByParent", "Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "getMeasuredByParent$ui_release", "()Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "setMeasuredByParent$ui_release", "(Landroidx/compose/ui/node/LayoutNode$UsageByParent;)V", "measuredHeight", "", "getMeasuredHeight", "()I", "measuredOnce", "measuredWidth", "getMeasuredWidth", "onNodePlacedCalled", "parentAlignmentLinesOwner", "getParentAlignmentLinesOwner", "()Landroidx/compose/ui/node/AlignmentLinesOwner;", "", "parentData", "getParentData", "()Ljava/lang/Object;", "parentDataDirty", "placeOrder", "getPlaceOrder$ui_release", "setPlaceOrder$ui_release", "(I)V", "placedOnce", "getPlacedOnce$ui_release", "setPlacedOnce$ui_release", "previousPlaceOrder", "relayoutWithoutParentInProgress", "calculateAlignmentLines", "", "Landroidx/compose/ui/layout/AlignmentLine;", "checkChildrenPlaceOrderForUpdates", "clearPlaceOrder", "forEachChildAlignmentLinesOwner", "block", "forEachChildDelegate", "get", "alignmentLine", "invalidateIntrinsicsParent", "forceRequest", "invalidateParentData", "layoutChildren", "markNodeAndSubtreeAsPlaced", "markSubtreeAsNotPlaced", "maxIntrinsicHeight", "width", "maxIntrinsicWidth", "height", "measure", "constraints", "measure-BRTryo0", "(J)Landroidx/compose/ui/layout/Placeable;", "minIntrinsicHeight", "minIntrinsicWidth", "notifyChildrenUsingLookaheadCoordinatesWhilePlacing", "onBeforeLayoutChildren", "onIntrinsicsQueried", "onNodeDetached", "onNodePlaced", "onNodePlaced$ui_release", "placeAt", "position", "zIndex", "layerBlock", "placeAt-f8xVGno", "(JFLkotlin/jvm/functions/Function1;)V", "layer", "(JFLandroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "placeSelf", "placeSelf-MLgxB_4", "(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "remeasure", "remeasure-BRTryo0", "(J)Z", "replace", "requestLayout", "requestMeasure", "trackLookaheadMeasurementByParent", "node", "Landroidx/compose/ui/node/LayoutNode;", "updateParentData", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public final class LookaheadPassDelegate extends androidx.compose.ui.layout.Placeable implements androidx.compose.ui.layout.Measurable, androidx.compose.ui.node.AlignmentLinesOwner, androidx.compose.ui.node.MotionReferencePlacementDelegate {
        private final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate> _childDelegates;
        private final androidx.compose.ui.node.AlignmentLines alignmentLines;
        private boolean childDelegatesDirty;
        private boolean duringAlignmentLinesQuery;
        private boolean isPlaced;
        private boolean isPlacedUnderMotionFrameOfReference;
        private androidx.compose.ui.graphics.layer.GraphicsLayer lastExplicitLayer;
        private kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> lastLayerBlock;
        private long lastPosition;
        private float lastZIndex;
        private boolean layingOutChildren;
        private androidx.compose.ui.unit.Constraints lookaheadConstraints;
        private androidx.compose.ui.node.LayoutNode.UsageByParent measuredByParent;
        private boolean measuredOnce;
        private boolean onNodePlacedCalled;
        private java.lang.Object parentData;
        private boolean parentDataDirty;
        private int placeOrder;
        private boolean placedOnce;
        private int previousPlaceOrder;
        private boolean relayoutWithoutParentInProgress;
        final /* synthetic */ androidx.compose.ui.node.LayoutNodeLayoutDelegate this$0;

        /* compiled from: LayoutNodeLayoutDelegate.kt */
        @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1 = null;

            static {
                    androidx.compose.ui.node.LayoutNode$LayoutState[] r0 = androidx.compose.ui.node.LayoutNode.LayoutState.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    r1 = 1
                    androidx.compose.ui.node.LayoutNode$LayoutState r2 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadMeasuring     // Catch: java.lang.NoSuchFieldError -> L10
                    int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    r2 = 2
                    androidx.compose.ui.node.LayoutNode$LayoutState r3 = androidx.compose.ui.node.LayoutNode.LayoutState.Measuring     // Catch: java.lang.NoSuchFieldError -> L19
                    int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    androidx.compose.ui.node.LayoutNode$LayoutState r3 = androidx.compose.ui.node.LayoutNode.LayoutState.LayingOut     // Catch: java.lang.NoSuchFieldError -> L22
                    int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                    r4 = 3
                    r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L22
                L22:
                    androidx.compose.ui.node.LayoutNode$LayoutState r3 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadLayingOut     // Catch: java.lang.NoSuchFieldError -> L2b
                    int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                    r4 = 4
                    r0[r3] = r4     // Catch: java.lang.NoSuchFieldError -> L2b
                L2b:
                    androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.WhenMappings.$EnumSwitchMapping$0 = r0
                    androidx.compose.ui.node.LayoutNode$UsageByParent[] r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    androidx.compose.ui.node.LayoutNode$UsageByParent r3 = androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock     // Catch: java.lang.NoSuchFieldError -> L3c
                    int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3c
                    r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L3c
                L3c:
                    androidx.compose.ui.node.LayoutNode$UsageByParent r1 = androidx.compose.ui.node.LayoutNode.UsageByParent.InLayoutBlock     // Catch: java.lang.NoSuchFieldError -> L44
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L44
                L44:
                    androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.WhenMappings.$EnumSwitchMapping$1 = r0
                    return
            }
        }

        public LookaheadPassDelegate(androidx.compose.ui.node.LayoutNodeLayoutDelegate r3) {
                r2 = this;
                r2.this$0 = r3
                r2.<init>()
                r3 = 2147483647(0x7fffffff, float:NaN)
                r2.previousPlaceOrder = r3
                r2.placeOrder = r3
                androidx.compose.ui.node.LayoutNode$UsageByParent r3 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                r2.measuredByParent = r3
                androidx.compose.ui.unit.IntOffset$Companion r3 = androidx.compose.ui.unit.IntOffset.Companion
                long r0 = r3.m6437getZeronOccac()
                r2.lastPosition = r0
                androidx.compose.ui.node.LookaheadAlignmentLines r3 = new androidx.compose.ui.node.LookaheadAlignmentLines
                r0 = r2
                androidx.compose.ui.node.AlignmentLinesOwner r0 = (androidx.compose.ui.node.AlignmentLinesOwner) r0
                r3.<init>(r0)
                androidx.compose.ui.node.AlignmentLines r3 = (androidx.compose.ui.node.AlignmentLines) r3
                r2.alignmentLines = r3
                androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
                r0 = 16
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate[] r0 = new androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate[r0]
                r1 = 0
                r3.<init>(r0, r1)
                r2._childDelegates = r3
                r3 = 1
                r2.childDelegatesDirty = r3
                r2.parentDataDirty = r3
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r3 = r2.getMeasurePassDelegate$ui_release()
                java.lang.Object r3 = r3.getParentData()
                r2.parentData = r3
                return
        }

        public static final /* synthetic */ void access$checkChildrenPlaceOrderForUpdates(androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate r0) {
                r0.checkChildrenPlaceOrderForUpdates()
                return
        }

        public static final /* synthetic */ void access$clearPlaceOrder(androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate r0) {
                r0.clearPlaceOrder()
                return
        }

        private final void checkChildrenPlaceOrderForUpdates() {
                r6 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r6.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.runtime.collection.MutableVector r0 = r0.get_children$ui_release()
                int r1 = r0.getSize()
                if (r1 <= 0) goto L36
                java.lang.Object[] r0 = r0.getContent()
                r2 = 0
            L15:
                r3 = r0[r2]
                androidx.compose.ui.node.LayoutNode r3 = (androidx.compose.ui.node.LayoutNode) r3
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r3 = r3.getLayoutDelegate$ui_release()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r3 = r3.getLookaheadPassDelegate$ui_release()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                int r4 = r3.previousPlaceOrder
                int r5 = r3.placeOrder
                if (r4 == r5) goto L32
                r4 = 2147483647(0x7fffffff, float:NaN)
                if (r5 != r4) goto L32
                r3.markSubtreeAsNotPlaced()
            L32:
                int r2 = r2 + 1
                if (r2 < r1) goto L15
            L36:
                return
        }

        private final void clearPlaceOrder() {
                r6 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r6.this$0
                r1 = 0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setNextChildLookaheadPlaceOrder$p(r0, r1)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r6.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.runtime.collection.MutableVector r0 = r0.get_children$ui_release()
                int r2 = r0.getSize()
                if (r2 <= 0) goto L40
                java.lang.Object[] r0 = r0.getContent()
            L1a:
                r3 = r0[r1]
                androidx.compose.ui.node.LayoutNode r3 = (androidx.compose.ui.node.LayoutNode) r3
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r3 = r3.getLayoutDelegate$ui_release()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r3 = r3.getLookaheadPassDelegate$ui_release()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                int r4 = r3.placeOrder
                r3.previousPlaceOrder = r4
                r4 = 2147483647(0x7fffffff, float:NaN)
                r3.placeOrder = r4
                androidx.compose.ui.node.LayoutNode$UsageByParent r4 = r3.measuredByParent
                androidx.compose.ui.node.LayoutNode$UsageByParent r5 = androidx.compose.ui.node.LayoutNode.UsageByParent.InLayoutBlock
                if (r4 != r5) goto L3c
                androidx.compose.ui.node.LayoutNode$UsageByParent r4 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                r3.measuredByParent = r4
            L3c:
                int r1 = r1 + 1
                if (r1 < r2) goto L1a
            L40:
                return
        }

        private final void forEachChildDelegate(kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate, kotlin.Unit> r5) {
                r4 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r4.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.runtime.collection.MutableVector r0 = r0.get_children$ui_release()
                int r1 = r0.getSize()
                if (r1 <= 0) goto L2b
                java.lang.Object[] r0 = r0.getContent()
                r2 = 0
            L15:
                r3 = r0[r2]
                androidx.compose.ui.node.LayoutNode r3 = (androidx.compose.ui.node.LayoutNode) r3
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r3 = r3.getLayoutDelegate$ui_release()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r3 = r3.getLookaheadPassDelegate$ui_release()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                r5.invoke(r3)
                int r2 = r2 + 1
                if (r2 < r1) goto L15
            L2b:
                return
        }

        private final void markNodeAndSubtreeAsPlaced() {
                r7 = this;
                boolean r0 = r7.isPlaced()
                r1 = 1
                r7.setPlaced(r1)
                if (r0 != 0) goto L20
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r7.this$0
                boolean r0 = r0.getLookaheadMeasurePending$ui_release()
                if (r0 == 0) goto L20
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r7.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                r5 = 6
                r6 = 0
                r2 = 1
                r3 = 0
                r4 = 0
                androidx.compose.ui.node.LayoutNode.requestLookaheadRemeasure$ui_release$default(r1, r2, r3, r4, r5, r6)
            L20:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r7.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.runtime.collection.MutableVector r0 = r0.get_children$ui_release()
                int r1 = r0.getSize()
                if (r1 <= 0) goto L5d
                java.lang.Object[] r0 = r0.getContent()
                r2 = 0
            L35:
                r3 = r0[r2]
                androidx.compose.ui.node.LayoutNode r3 = (androidx.compose.ui.node.LayoutNode) r3
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r4 = r3.getLookaheadPassDelegate$ui_release()
                if (r4 == 0) goto L51
                int r5 = r4.placeOrder
                r6 = 2147483647(0x7fffffff, float:NaN)
                if (r5 == r6) goto L4c
                r4.markNodeAndSubtreeAsPlaced()
                r3.rescheduleRemeasureOrRelayout$ui_release(r3)
            L4c:
                int r2 = r2 + 1
                if (r2 < r1) goto L35
                goto L5d
            L51:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope."
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
            L5d:
                return
        }

        private final void markSubtreeAsNotPlaced() {
                r4 = this;
                boolean r0 = r4.isPlaced()
                if (r0 == 0) goto L34
                r0 = 0
                r4.setPlaced(r0)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r4.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                androidx.compose.runtime.collection.MutableVector r1 = r1.get_children$ui_release()
                int r2 = r1.getSize()
                if (r2 <= 0) goto L34
                java.lang.Object[] r1 = r1.getContent()
            L1e:
                r3 = r1[r0]
                androidx.compose.ui.node.LayoutNode r3 = (androidx.compose.ui.node.LayoutNode) r3
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r3 = r3.getLayoutDelegate$ui_release()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r3 = r3.getLookaheadPassDelegate$ui_release()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                r3.markSubtreeAsNotPlaced()
                int r0 = r0 + 1
                if (r0 < r2) goto L1e
            L34:
                return
        }

        private final void onBeforeLayoutChildren() {
                r11 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r11.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r11.this$0
                androidx.compose.runtime.collection.MutableVector r0 = r0.get_children$ui_release()
                int r2 = r0.getSize()
                if (r2 <= 0) goto L59
                java.lang.Object[] r0 = r0.getContent()
                r3 = 0
            L17:
                r4 = r0[r3]
                androidx.compose.ui.node.LayoutNode r4 = (androidx.compose.ui.node.LayoutNode) r4
                boolean r5 = r4.getLookaheadMeasurePending$ui_release()
                if (r5 == 0) goto L55
                androidx.compose.ui.node.LayoutNode$UsageByParent r5 = r4.getMeasuredByParentInLookahead$ui_release()
                androidx.compose.ui.node.LayoutNode$UsageByParent r6 = androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock
                if (r5 != r6) goto L55
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r5 = r4.getLayoutDelegate$ui_release()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r5 = r5.getLookaheadPassDelegate$ui_release()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r4 = r4.getLayoutDelegate$ui_release()
                androidx.compose.ui.unit.Constraints r4 = r4.m5344getLastLookaheadConstraintsDWUhwKw()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
                long r6 = r4.m6258unboximpl()
                boolean r4 = r5.m5348remeasureBRTryo0(r6)
                if (r4 == 0) goto L55
                androidx.compose.ui.node.LayoutNode r5 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                r9 = 7
                r10 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                androidx.compose.ui.node.LayoutNode.requestLookaheadRemeasure$ui_release$default(r5, r6, r7, r8, r9, r10)
            L55:
                int r3 = r3 + 1
                if (r3 < r2) goto L17
            L59:
                return
        }

        private final void onIntrinsicsQueried() {
                r7 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r7.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                r5 = 7
                r6 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                androidx.compose.ui.node.LayoutNode.requestLookaheadRemeasure$ui_release$default(r1, r2, r3, r4, r5, r6)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r7.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
                if (r0 == 0) goto L4d
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r7.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                androidx.compose.ui.node.LayoutNode$UsageByParent r1 = r1.getIntrinsicsUsageByParent$ui_release()
                androidx.compose.ui.node.LayoutNode$UsageByParent r2 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                if (r1 != r2) goto L4d
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r7.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                androidx.compose.ui.node.LayoutNode$LayoutState r2 = r0.getLayoutState$ui_release()
                int[] r3 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.WhenMappings.$EnumSwitchMapping$0
                int r2 = r2.ordinal()
                r2 = r3[r2]
                r3 = 2
                if (r2 == r3) goto L48
                r3 = 3
                if (r2 == r3) goto L45
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r0.getIntrinsicsUsageByParent$ui_release()
                goto L4a
            L45:
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.InLayoutBlock
                goto L4a
            L48:
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock
            L4a:
                r1.setIntrinsicsUsageByParent$ui_release(r0)
            L4d:
                return
        }

        /* renamed from: placeSelf-MLgxB_4  reason: not valid java name */
        private final void m5345placeSelfMLgxB_4(long r10, float r12, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r13, androidx.compose.ui.graphics.layer.GraphicsLayer r14) {
                r9 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r9.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                boolean r0 = r0.isDeactivated()
                if (r0 == 0) goto L11
                java.lang.String r0 = "place is called on a deactivated node"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
            L11:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r9.this$0
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadLayingOut
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setLayoutState$p(r0, r1)
                r0 = 1
                r9.placedOnce = r0
                r1 = 0
                r9.onNodePlacedCalled = r1
                long r2 = r9.lastPosition
                boolean r2 = androidx.compose.ui.unit.IntOffset.m6426equalsimpl0(r10, r2)
                if (r2 != 0) goto L3e
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r9.this$0
                boolean r2 = r2.getLookaheadCoordinatesAccessedDuringModifierPlacement()
                if (r2 != 0) goto L36
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r9.this$0
                boolean r2 = r2.getLookaheadCoordinatesAccessedDuringPlacement()
                if (r2 == 0) goto L3b
            L36:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r9.this$0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setLookaheadLayoutPending$p(r2, r0)
            L3b:
                r9.notifyChildrenUsingLookaheadCoordinatesWhilePlacing()
            L3e:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r9.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r0)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r9.this$0
                boolean r2 = r2.getLookaheadLayoutPending$ui_release()
                if (r2 != 0) goto L6a
                boolean r2 = r9.isPlaced()
                if (r2 == 0) goto L6a
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r9.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                r0.m5359placeSelfApparentToRealOffsetgyyYBs$ui_release(r10)
                r9.onNodePlaced$ui_release()
                goto L90
            L6a:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r9.this$0
                r2.setLookaheadCoordinatesAccessedDuringModifierPlacement(r1)
                androidx.compose.ui.node.AlignmentLines r2 = r9.getAlignmentLines()
                r2.setUsedByModifierLayout$ui_release(r1)
                androidx.compose.ui.node.OwnerSnapshotObserver r3 = r0.getSnapshotObserver()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r9.this$0
                androidx.compose.ui.node.LayoutNode r4 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$placeSelf$2 r1 = new androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$placeSelf$2
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r9.this$0
                r1.<init>(r2, r0, r10)
                r6 = r1
                kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
                r7 = 2
                r8 = 0
                r5 = 0
                androidx.compose.ui.node.OwnerSnapshotObserver.observeLayoutModifierSnapshotReads$ui_release$default(r3, r4, r5, r6, r7, r8)
            L90:
                r9.lastPosition = r10
                r9.lastZIndex = r12
                r9.lastLayerBlock = r13
                r9.lastExplicitLayer = r14
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r10 = r9.this$0
                androidx.compose.ui.node.LayoutNode$LayoutState r11 = androidx.compose.ui.node.LayoutNode.LayoutState.Idle
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setLayoutState$p(r10, r11)
                return
        }

        private final void trackLookaheadMeasurementByParent(androidx.compose.ui.node.LayoutNode r5) {
                r4 = this;
                androidx.compose.ui.node.LayoutNode r0 = r5.getParent$ui_release()
                if (r0 == 0) goto L57
                androidx.compose.ui.node.LayoutNode$UsageByParent r1 = r4.measuredByParent
                androidx.compose.ui.node.LayoutNode$UsageByParent r2 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                r3 = 1
                if (r1 == r2) goto L16
                boolean r5 = r5.getCanMultiMeasure$ui_release()
                if (r5 == 0) goto L14
                goto L16
            L14:
                r5 = 0
                goto L17
            L16:
                r5 = r3
            L17:
                if (r5 != 0) goto L1e
                java.lang.String r5 = "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r5)
            L1e:
                androidx.compose.ui.node.LayoutNode$LayoutState r5 = r0.getLayoutState$ui_release()
                int[] r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.WhenMappings.$EnumSwitchMapping$0
                int r5 = r5.ordinal()
                r5 = r1[r5]
                if (r5 == r3) goto L52
                r1 = 2
                if (r5 == r1) goto L52
                r1 = 3
                if (r5 == r1) goto L4f
                r1 = 4
                if (r5 != r1) goto L36
                goto L4f
            L36:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Measurable could be only measured from the parent's measure or layout block. Parents state is "
                r1.<init>(r2)
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = r0.getLayoutState$ui_release()
                java.lang.StringBuilder r0 = r1.append(r0)
                java.lang.String r0 = r0.toString()
                r5.<init>(r0)
                throw r5
            L4f:
                androidx.compose.ui.node.LayoutNode$UsageByParent r5 = androidx.compose.ui.node.LayoutNode.UsageByParent.InLayoutBlock
                goto L54
            L52:
                androidx.compose.ui.node.LayoutNode$UsageByParent r5 = androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock
            L54:
                r4.measuredByParent = r5
                goto L5b
            L57:
                androidx.compose.ui.node.LayoutNode$UsageByParent r5 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                r4.measuredByParent = r5
            L5b:
                return
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> calculateAlignmentLines() {
                r3 = this;
                boolean r0 = r3.duringAlignmentLinesQuery
                r1 = 1
                if (r0 != 0) goto L2d
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r3.this$0
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = r0.getLayoutState$ui_release()
                androidx.compose.ui.node.LayoutNode$LayoutState r2 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadMeasuring
                if (r0 != r2) goto L26
                androidx.compose.ui.node.AlignmentLines r0 = r3.getAlignmentLines()
                r0.setUsedByModifierMeasurement$ui_release(r1)
                androidx.compose.ui.node.AlignmentLines r0 = r3.getAlignmentLines()
                boolean r0 = r0.getDirty$ui_release()
                if (r0 == 0) goto L2d
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r3.this$0
                r0.markLookaheadLayoutPending$ui_release()
                goto L2d
            L26:
                androidx.compose.ui.node.AlignmentLines r0 = r3.getAlignmentLines()
                r0.setUsedByModifierLayout$ui_release(r1)
            L2d:
                androidx.compose.ui.node.NodeCoordinator r0 = r3.getInnerCoordinator()
                androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
                if (r0 != 0) goto L38
                goto L3b
            L38:
                r0.setPlacingForAlignment$ui_release(r1)
            L3b:
                r3.layoutChildren()
                androidx.compose.ui.node.NodeCoordinator r0 = r3.getInnerCoordinator()
                androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
                if (r0 != 0) goto L49
                goto L4d
            L49:
                r1 = 0
                r0.setPlacingForAlignment$ui_release(r1)
            L4d:
                androidx.compose.ui.node.AlignmentLines r0 = r3.getAlignmentLines()
                java.util.Map r0 = r0.getLastCalculation()
                return r0
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public void forEachChildAlignmentLinesOwner(kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.AlignmentLinesOwner, kotlin.Unit> r5) {
                r4 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r4.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.runtime.collection.MutableVector r0 = r0.get_children$ui_release()
                int r1 = r0.getSize()
                if (r1 <= 0) goto L2b
                java.lang.Object[] r0 = r0.getContent()
                r2 = 0
            L15:
                r3 = r0[r2]
                androidx.compose.ui.node.LayoutNode r3 = (androidx.compose.ui.node.LayoutNode) r3
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r3 = r3.getLayoutDelegate$ui_release()
                androidx.compose.ui.node.AlignmentLinesOwner r3 = r3.getLookaheadAlignmentLinesOwner$ui_release()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                r5.invoke(r3)
                int r2 = r2 + 1
                if (r2 < r1) goto L15
            L2b:
                return
        }

        @Override // androidx.compose.ui.layout.Measured
        public int get(androidx.compose.ui.layout.AlignmentLine r5) {
                r4 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r4.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
                r1 = 0
                if (r0 == 0) goto L12
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = r0.getLayoutState$ui_release()
                goto L13
            L12:
                r0 = r1
            L13:
                androidx.compose.ui.node.LayoutNode$LayoutState r2 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadMeasuring
                r3 = 1
                if (r0 != r2) goto L20
                androidx.compose.ui.node.AlignmentLines r0 = r4.getAlignmentLines()
                r0.setUsedDuringParentMeasurement$ui_release(r3)
                goto L3b
            L20:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r4.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
                if (r0 == 0) goto L30
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = r0.getLayoutState$ui_release()
            L30:
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadLayingOut
                if (r1 != r0) goto L3b
                androidx.compose.ui.node.AlignmentLines r0 = r4.getAlignmentLines()
                r0.setUsedDuringParentLayout$ui_release(r3)
            L3b:
                r4.duringAlignmentLinesQuery = r3
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r4.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                int r5 = r0.get(r5)
                r0 = 0
                r4.duringAlignmentLinesQuery = r0
                return r5
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public androidx.compose.ui.node.AlignmentLines getAlignmentLines() {
                r1 = this;
                androidx.compose.ui.node.AlignmentLines r0 = r1.alignmentLines
                return r0
        }

        public final java.util.List<androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate> getChildDelegates$ui_release() {
                r8 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r8.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                r0.getChildren$ui_release()
                boolean r0 = r8.childDelegatesDirty
                if (r0 != 0) goto L14
                androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate> r0 = r8._childDelegates
                java.util.List r0 = r0.asMutableList()
                return r0
            L14:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r8.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate> r1 = r8._childDelegates
                androidx.compose.runtime.collection.MutableVector r2 = r0.get_children$ui_release()
                int r3 = r2.getSize()
                r4 = 0
                if (r3 <= 0) goto L57
                java.lang.Object[] r2 = r2.getContent()
                r5 = r4
            L2c:
                r6 = r2[r5]
                androidx.compose.ui.node.LayoutNode r6 = (androidx.compose.ui.node.LayoutNode) r6
                int r7 = r1.getSize()
                if (r7 > r5) goto L45
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r6 = r6.getLayoutDelegate$ui_release()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r6 = r6.getLookaheadPassDelegate$ui_release()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
                r1.add(r6)
                goto L53
            L45:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r6 = r6.getLayoutDelegate$ui_release()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r6 = r6.getLookaheadPassDelegate$ui_release()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
                r1.set(r5, r6)
            L53:
                int r5 = r5 + 1
                if (r5 < r3) goto L2c
            L57:
                java.util.List r0 = r0.getChildren$ui_release()
                int r0 = r0.size()
                int r2 = r1.getSize()
                r1.removeRange(r0, r2)
                r8.childDelegatesDirty = r4
                androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate> r0 = r8._childDelegates
                java.util.List r0 = r0.asMutableList()
                return r0
        }

        public final boolean getChildDelegatesDirty$ui_release() {
                r1 = this;
                boolean r0 = r1.childDelegatesDirty
                return r0
        }

        public final boolean getDuringAlignmentLinesQuery$ui_release() {
                r1 = this;
                boolean r0 = r1.duringAlignmentLinesQuery
                return r0
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public androidx.compose.ui.node.NodeCoordinator getInnerCoordinator() {
                r1 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getInnerCoordinator$ui_release()
                return r0
        }

        /* renamed from: getLastConstraints-DWUhwKw  reason: not valid java name */
        public final androidx.compose.ui.unit.Constraints m5346getLastConstraintsDWUhwKw() {
                r1 = this;
                androidx.compose.ui.unit.Constraints r0 = r1.lookaheadConstraints
                return r0
        }

        public final androidx.compose.ui.graphics.layer.GraphicsLayer getLastExplicitLayer$ui_release() {
                r1 = this;
                androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r1.lastExplicitLayer
                return r0
        }

        public final kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> getLastLayerBlock$ui_release() {
                r1 = this;
                kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r0 = r1.lastLayerBlock
                return r0
        }

        /* renamed from: getLastPosition-nOcc-ac$ui_release  reason: not valid java name */
        public final long m5347getLastPositionnOccac$ui_release() {
                r2 = this;
                long r0 = r2.lastPosition
                return r0
        }

        public final float getLastZIndex$ui_release() {
                r1 = this;
                float r0 = r1.lastZIndex
                return r0
        }

        public final boolean getLayingOutChildren() {
                r1 = this;
                boolean r0 = r1.layingOutChildren
                return r0
        }

        public final androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate getMeasurePassDelegate$ui_release() {
                r1 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.this$0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r0.getMeasurePassDelegate$ui_release()
                return r0
        }

        public final androidx.compose.ui.node.LayoutNode.UsageByParent getMeasuredByParent$ui_release() {
                r1 = this;
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r1.measuredByParent
                return r0
        }

        @Override // androidx.compose.ui.layout.Placeable, androidx.compose.ui.layout.Measured
        public int getMeasuredHeight() {
                r1 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                int r0 = r0.getMeasuredHeight()
                return r0
        }

        @Override // androidx.compose.ui.layout.Placeable, androidx.compose.ui.layout.Measured
        public int getMeasuredWidth() {
                r1 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                int r0 = r0.getMeasuredWidth()
                return r0
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public androidx.compose.ui.node.AlignmentLinesOwner getParentAlignmentLinesOwner() {
                r1 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
                if (r0 == 0) goto L17
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r0.getLayoutDelegate$ui_release()
                if (r0 == 0) goto L17
                androidx.compose.ui.node.AlignmentLinesOwner r0 = r0.getLookaheadAlignmentLinesOwner$ui_release()
                goto L18
            L17:
                r0 = 0
            L18:
                return r0
        }

        @Override // androidx.compose.ui.layout.Measured, androidx.compose.ui.layout.IntrinsicMeasurable
        public java.lang.Object getParentData() {
                r1 = this;
                java.lang.Object r0 = r1.parentData
                return r0
        }

        public final int getPlaceOrder$ui_release() {
                r1 = this;
                int r0 = r1.placeOrder
                return r0
        }

        public final boolean getPlacedOnce$ui_release() {
                r1 = this;
                boolean r0 = r1.placedOnce
                return r0
        }

        public final void invalidateIntrinsicsParent(boolean r10) {
                r9 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r9.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r9.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                androidx.compose.ui.node.LayoutNode$UsageByParent r1 = r1.getIntrinsicsUsageByParent$ui_release()
                if (r0 == 0) goto L66
                androidx.compose.ui.node.LayoutNode$UsageByParent r2 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                if (r1 == r2) goto L66
            L1a:
                r3 = r0
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r3.getIntrinsicsUsageByParent$ui_release()
                if (r0 != r1) goto L27
                androidx.compose.ui.node.LayoutNode r0 = r3.getParent$ui_release()
                if (r0 != 0) goto L1a
            L27:
                int[] r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate.WhenMappings.$EnumSwitchMapping$1
                int r1 = r1.ordinal()
                r0 = r0[r1]
                r1 = 1
                if (r0 == r1) goto L4f
                r1 = 2
                if (r0 != r1) goto L43
                androidx.compose.ui.node.LayoutNode r0 = r3.getLookaheadRoot$ui_release()
                if (r0 == 0) goto L3f
                r3.requestLookaheadRelayout$ui_release(r10)
                goto L66
            L3f:
                r3.requestRelayout$ui_release(r10)
                goto L66
            L43:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "Intrinsics isn't used by the parent"
                java.lang.String r0 = r0.toString()
                r10.<init>(r0)
                throw r10
            L4f:
                androidx.compose.ui.node.LayoutNode r0 = r3.getLookaheadRoot$ui_release()
                if (r0 == 0) goto L5e
                r7 = 6
                r8 = 0
                r5 = 0
                r6 = 0
                r4 = r10
                androidx.compose.ui.node.LayoutNode.requestLookaheadRemeasure$ui_release$default(r3, r4, r5, r6, r7, r8)
                goto L66
            L5e:
                r7 = 6
                r8 = 0
                r5 = 0
                r6 = 0
                r4 = r10
                androidx.compose.ui.node.LayoutNode.requestRemeasure$ui_release$default(r3, r4, r5, r6, r7, r8)
            L66:
                return
        }

        public final void invalidateParentData() {
                r1 = this;
                r0 = 1
                r1.parentDataDirty = r0
                return
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public boolean isPlaced() {
                r1 = this;
                boolean r0 = r1.isPlaced
                return r0
        }

        @Override // androidx.compose.ui.node.MotionReferencePlacementDelegate
        public boolean isPlacedUnderMotionFrameOfReference() {
                r1 = this;
                boolean r0 = r1.isPlacedUnderMotionFrameOfReference
                return r0
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public void layoutChildren() {
                r12 = this;
                r0 = 1
                r12.layingOutChildren = r0
                androidx.compose.ui.node.AlignmentLines r1 = r12.getAlignmentLines()
                r1.recalculateQueryOwner()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r12.this$0
                boolean r1 = r1.getLookaheadLayoutPending$ui_release()
                if (r1 == 0) goto L15
                r12.onBeforeLayoutChildren()
            L15:
                androidx.compose.ui.node.NodeCoordinator r1 = r12.getInnerCoordinator()
                androidx.compose.ui.node.LookaheadDelegate r1 = r1.getLookaheadDelegate()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r12.this$0
                boolean r2 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLookaheadLayoutPendingForAlignment$p(r2)
                r3 = 0
                if (r2 != 0) goto L3b
                boolean r2 = r12.duringAlignmentLinesQuery
                if (r2 != 0) goto L91
                boolean r2 = r1.isPlacingForAlignment$ui_release()
                if (r2 != 0) goto L91
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r12.this$0
                boolean r2 = r2.getLookaheadLayoutPending$ui_release()
                if (r2 == 0) goto L91
            L3b:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r12.this$0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setLookaheadLayoutPending$p(r2, r3)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r12.this$0
                androidx.compose.ui.node.LayoutNode$LayoutState r2 = r2.getLayoutState$ui_release()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r4 = r12.this$0
                androidx.compose.ui.node.LayoutNode$LayoutState r5 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadLayingOut
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setLayoutState$p(r4, r5)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r4 = r12.this$0
                androidx.compose.ui.node.LayoutNode r4 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r4)
                androidx.compose.ui.node.Owner r4 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r4)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r5 = r12.this$0
                r5.setLookaheadCoordinatesAccessedDuringPlacement(r3)
                androidx.compose.ui.node.OwnerSnapshotObserver r6 = r4.getSnapshotObserver()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r4 = r12.this$0
                androidx.compose.ui.node.LayoutNode r7 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r4)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$layoutChildren$1 r4 = new androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$layoutChildren$1
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r5 = r12.this$0
                r4.<init>(r12, r1, r5)
                r9 = r4
                kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
                r10 = 2
                r11 = 0
                r8 = 0
                androidx.compose.ui.node.OwnerSnapshotObserver.observeLayoutSnapshotReads$ui_release$default(r6, r7, r8, r9, r10, r11)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r4 = r12.this$0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setLayoutState$p(r4, r2)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r12.this$0
                boolean r2 = r2.getLookaheadCoordinatesAccessedDuringPlacement()
                if (r2 == 0) goto L8c
                boolean r1 = r1.isPlacingForAlignment$ui_release()
                if (r1 == 0) goto L8c
                r12.requestLayout()
            L8c:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r12.this$0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setLookaheadLayoutPendingForAlignment$p(r1, r3)
            L91:
                androidx.compose.ui.node.AlignmentLines r1 = r12.getAlignmentLines()
                boolean r1 = r1.getUsedDuringParentLayout$ui_release()
                if (r1 == 0) goto La2
                androidx.compose.ui.node.AlignmentLines r1 = r12.getAlignmentLines()
                r1.setPreviousUsedDuringParentLayout$ui_release(r0)
            La2:
                androidx.compose.ui.node.AlignmentLines r0 = r12.getAlignmentLines()
                boolean r0 = r0.getDirty$ui_release()
                if (r0 == 0) goto Lbd
                androidx.compose.ui.node.AlignmentLines r0 = r12.getAlignmentLines()
                boolean r0 = r0.getRequired$ui_release()
                if (r0 == 0) goto Lbd
                androidx.compose.ui.node.AlignmentLines r0 = r12.getAlignmentLines()
                r0.recalculate()
            Lbd:
                r12.layingOutChildren = r3
                return
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public int maxIntrinsicHeight(int r2) {
                r1 = this;
                r1.onIntrinsicsQueried()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                int r2 = r0.maxIntrinsicHeight(r2)
                return r2
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public int maxIntrinsicWidth(int r2) {
                r1 = this;
                r1.onIntrinsicsQueried()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                int r2 = r0.maxIntrinsicWidth(r2)
                return r2
        }

        @Override // androidx.compose.ui.layout.Measurable
        /* renamed from: measure-BRTryo0 */
        public androidx.compose.ui.layout.Placeable mo5175measureBRTryo0(long r4) {
                r3 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r3.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
                r1 = 0
                if (r0 == 0) goto L12
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = r0.getLayoutState$ui_release()
                goto L13
            L12:
                r0 = r1
            L13:
                androidx.compose.ui.node.LayoutNode$LayoutState r2 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadMeasuring
                if (r0 == r2) goto L2b
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r3.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
                if (r0 == 0) goto L27
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = r0.getLayoutState$ui_release()
            L27:
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadLayingOut
                if (r1 != r0) goto L31
            L2b:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r3.this$0
                r1 = 0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setDetachedFromParentLookaheadPass$p(r0, r1)
            L31:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r3.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                r3.trackLookaheadMeasurementByParent(r0)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r3.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r0.getIntrinsicsUsageByParent$ui_release()
                androidx.compose.ui.node.LayoutNode$UsageByParent r1 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                if (r0 != r1) goto L51
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r3.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                r0.clearSubtreeIntrinsicsUsage$ui_release()
            L51:
                r3.m5348remeasureBRTryo0(r4)
                r4 = r3
                androidx.compose.ui.layout.Placeable r4 = (androidx.compose.ui.layout.Placeable) r4
                return r4
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public int minIntrinsicHeight(int r2) {
                r1 = this;
                r1.onIntrinsicsQueried()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                int r2 = r0.minIntrinsicHeight(r2)
                return r2
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public int minIntrinsicWidth(int r2) {
                r1 = this;
                r1.onIntrinsicsQueried()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                int r2 = r0.minIntrinsicWidth(r2)
                return r2
        }

        public final void notifyChildrenUsingLookaheadCoordinatesWhilePlacing() {
                r8 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r8.this$0
                int r0 = r0.getChildrenAccessingLookaheadCoordinatesDuringPlacement()
                if (r0 <= 0) goto L4a
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r8.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.runtime.collection.MutableVector r0 = r0.get_children$ui_release()
                int r1 = r0.getSize()
                if (r1 <= 0) goto L4a
                java.lang.Object[] r0 = r0.getContent()
                r2 = 0
                r3 = r2
            L1e:
                r4 = r0[r3]
                androidx.compose.ui.node.LayoutNode r4 = (androidx.compose.ui.node.LayoutNode) r4
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r5 = r4.getLayoutDelegate$ui_release()
                boolean r6 = r5.getLookaheadCoordinatesAccessedDuringPlacement()
                if (r6 != 0) goto L32
                boolean r6 = r5.getLookaheadCoordinatesAccessedDuringModifierPlacement()
                if (r6 == 0) goto L3d
            L32:
                boolean r6 = r5.getLookaheadLayoutPending$ui_release()
                if (r6 != 0) goto L3d
                r6 = 0
                r7 = 1
                androidx.compose.ui.node.LayoutNode.requestLookaheadRelayout$ui_release$default(r4, r2, r7, r6)
            L3d:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r4 = r5.getLookaheadPassDelegate$ui_release()
                if (r4 == 0) goto L46
                r4.notifyChildrenUsingLookaheadCoordinatesWhilePlacing()
            L46:
                int r3 = r3 + 1
                if (r3 < r1) goto L1e
            L4a:
                return
        }

        public final void onNodeDetached() {
                r1 = this;
                r0 = 2147483647(0x7fffffff, float:NaN)
                r1.placeOrder = r0
                r1.previousPlaceOrder = r0
                r0 = 0
                r1.setPlaced(r0)
                return
        }

        public final void onNodePlaced$ui_release() {
                r5 = this;
                r0 = 1
                r5.onNodePlacedCalled = r0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r5.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                androidx.compose.ui.node.LayoutNode r1 = r1.getParent$ui_release()
                boolean r2 = r5.isPlaced()
                r3 = 0
                if (r2 != 0) goto L21
                r5.markNodeAndSubtreeAsPlaced()
                boolean r2 = r5.relayoutWithoutParentInProgress
                if (r2 == 0) goto L21
                if (r1 == 0) goto L21
                r2 = 0
                androidx.compose.ui.node.LayoutNode.requestLookaheadRelayout$ui_release$default(r1, r3, r0, r2)
            L21:
                if (r1 == 0) goto L5d
                boolean r2 = r5.relayoutWithoutParentInProgress
                if (r2 != 0) goto L5f
                androidx.compose.ui.node.LayoutNode$LayoutState r2 = r1.getLayoutState$ui_release()
                androidx.compose.ui.node.LayoutNode$LayoutState r4 = androidx.compose.ui.node.LayoutNode.LayoutState.LayingOut
                if (r2 == r4) goto L37
                androidx.compose.ui.node.LayoutNode$LayoutState r2 = r1.getLayoutState$ui_release()
                androidx.compose.ui.node.LayoutNode$LayoutState r4 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadLayingOut
                if (r2 != r4) goto L5f
            L37:
                int r2 = r5.placeOrder
                r4 = 2147483647(0x7fffffff, float:NaN)
                if (r2 != r4) goto L3f
                r3 = r0
            L3f:
                if (r3 != 0) goto L46
                java.lang.String r2 = "Place was called on a node which was placed already"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r2)
            L46:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r1.getLayoutDelegate$ui_release()
                int r2 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getNextChildLookaheadPlaceOrder$p(r2)
                r5.placeOrder = r2
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r1.getLayoutDelegate$ui_release()
                int r2 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getNextChildLookaheadPlaceOrder$p(r1)
                int r2 = r2 + r0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setNextChildLookaheadPlaceOrder$p(r1, r2)
                goto L5f
            L5d:
                r5.placeOrder = r3
            L5f:
                r5.layoutChildren()
                return
        }

        @Override // androidx.compose.ui.layout.Placeable
        /* renamed from: placeAt-f8xVGno */
        protected void mo5236placeAtf8xVGno(long r7, float r9, androidx.compose.ui.graphics.layer.GraphicsLayer r10) {
                r6 = this;
                r4 = 0
                r0 = r6
                r1 = r7
                r3 = r9
                r5 = r10
                r0.m5345placeSelfMLgxB_4(r1, r3, r4, r5)
                return
        }

        @Override // androidx.compose.ui.layout.Placeable
        /* renamed from: placeAt-f8xVGno */
        protected void mo5176placeAtf8xVGno(long r7, float r9, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r10) {
                r6 = this;
                r5 = 0
                r0 = r6
                r1 = r7
                r3 = r9
                r4 = r10
                r0.m5345placeSelfMLgxB_4(r1, r3, r4, r5)
                return
        }

        /* renamed from: remeasure-BRTryo0  reason: not valid java name */
        public final boolean m5348remeasureBRTryo0(long r7) {
                r6 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r6.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                boolean r0 = r0.isDeactivated()
                if (r0 == 0) goto L11
                java.lang.String r0 = "measure is called on a deactivated node"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
            L11:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r6.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r6.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r6.this$0
                androidx.compose.ui.node.LayoutNode r2 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r2)
                boolean r2 = r2.getCanMultiMeasure$ui_release()
                r3 = 1
                r4 = 0
                if (r2 != 0) goto L3a
                if (r0 == 0) goto L38
                boolean r0 = r0.getCanMultiMeasure$ui_release()
                if (r0 == 0) goto L38
                goto L3a
            L38:
                r0 = r4
                goto L3b
            L3a:
                r0 = r3
            L3b:
                r1.setCanMultiMeasure$ui_release(r0)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r6.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                boolean r0 = r0.getLookaheadMeasurePending$ui_release()
                if (r0 != 0) goto L7a
                androidx.compose.ui.unit.Constraints r0 = r6.lookaheadConstraints
                if (r0 != 0) goto L50
                r0 = r4
                goto L58
            L50:
                long r0 = r0.m6258unboximpl()
                boolean r0 = androidx.compose.ui.unit.Constraints.m6245equalsimpl0(r0, r7)
            L58:
                if (r0 != 0) goto L5b
                goto L7a
            L5b:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r7 = r6.this$0
                androidx.compose.ui.node.LayoutNode r7 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r7)
                androidx.compose.ui.node.Owner r7 = r7.getOwner$ui_release()
                if (r7 == 0) goto L70
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r8 = r6.this$0
                androidx.compose.ui.node.LayoutNode r8 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r8)
                r7.forceMeasureTheSubtree(r8, r3)
            L70:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r7 = r6.this$0
                androidx.compose.ui.node.LayoutNode r7 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r7)
                r7.resetSubtreeIntrinsicsUsage$ui_release()
                return r4
            L7a:
                androidx.compose.ui.unit.Constraints r0 = androidx.compose.ui.unit.Constraints.m6240boximpl(r7)
                r6.lookaheadConstraints = r0
                r6.m5238setMeasurementConstraintsBRTryo0(r7)
                androidx.compose.ui.node.AlignmentLines r0 = r6.getAlignmentLines()
                r0.setUsedByModifierMeasurement$ui_release(r4)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$remeasure$2 r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate$remeasure$2.INSTANCE
                kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
                r6.forEachChildAlignmentLinesOwner(r0)
                boolean r0 = r6.measuredOnce
                if (r0 == 0) goto L9a
                long r0 = r6.m5234getMeasuredSizeYbymL2g()
                goto La0
            L9a:
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r0, r0)
            La0:
                r6.measuredOnce = r3
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r6.this$0
                androidx.compose.ui.node.NodeCoordinator r2 = r2.getOuterCoordinator()
                androidx.compose.ui.node.LookaheadDelegate r2 = r2.getLookaheadDelegate()
                if (r2 == 0) goto Lb0
                r5 = r3
                goto Lb1
            Lb0:
                r5 = r4
            Lb1:
                if (r5 != 0) goto Lb8
                java.lang.String r5 = "Lookahead result from lookaheadRemeasure cannot be null"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r5)
            Lb8:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r5 = r6.this$0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.m5339access$performLookaheadMeasureBRTryo0(r5, r7)
                int r7 = r2.getWidth()
                int r8 = r2.getHeight()
                long r7 = androidx.compose.ui.unit.IntSizeKt.IntSize(r7, r8)
                r6.m5237setMeasuredSizeozmzZPI(r7)
                int r7 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
                int r8 = r2.getWidth()
                if (r7 != r8) goto Le2
                int r7 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
                int r8 = r2.getHeight()
                if (r7 == r8) goto Le1
                goto Le2
            Le1:
                r3 = r4
            Le2:
                return r3
        }

        public final void replace() {
                r9 = this;
                r0 = 1
                r1 = 0
                r9.relayoutWithoutParentInProgress = r0     // Catch: java.lang.Throwable -> L37
                boolean r2 = r9.placedOnce     // Catch: java.lang.Throwable -> L37
                if (r2 != 0) goto Ld
                java.lang.String r2 = "replace() called on item that was not placed"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r2)     // Catch: java.lang.Throwable -> L37
            Ld:
                r9.onNodePlacedCalled = r1     // Catch: java.lang.Throwable -> L37
                boolean r2 = r9.isPlaced()     // Catch: java.lang.Throwable -> L37
                long r4 = r9.lastPosition     // Catch: java.lang.Throwable -> L37
                kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r7 = r9.lastLayerBlock     // Catch: java.lang.Throwable -> L37
                androidx.compose.ui.graphics.layer.GraphicsLayer r8 = r9.lastExplicitLayer     // Catch: java.lang.Throwable -> L37
                r6 = 0
                r3 = r9
                r3.m5345placeSelfMLgxB_4(r4, r6, r7, r8)     // Catch: java.lang.Throwable -> L37
                if (r2 == 0) goto L34
                boolean r2 = r9.onNodePlacedCalled     // Catch: java.lang.Throwable -> L37
                if (r2 != 0) goto L34
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r9.this$0     // Catch: java.lang.Throwable -> L37
                androidx.compose.ui.node.LayoutNode r2 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r2)     // Catch: java.lang.Throwable -> L37
                androidx.compose.ui.node.LayoutNode r2 = r2.getParent$ui_release()     // Catch: java.lang.Throwable -> L37
                if (r2 == 0) goto L34
                r3 = 0
                androidx.compose.ui.node.LayoutNode.requestLookaheadRelayout$ui_release$default(r2, r1, r0, r3)     // Catch: java.lang.Throwable -> L37
            L34:
                r9.relayoutWithoutParentInProgress = r1
                return
            L37:
                r0 = move-exception
                r9.relayoutWithoutParentInProgress = r1
                throw r0
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public void requestLayout() {
                r4 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r4.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                r1 = 1
                r2 = 0
                r3 = 0
                androidx.compose.ui.node.LayoutNode.requestLookaheadRelayout$ui_release$default(r0, r3, r1, r2)
                return
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public void requestMeasure() {
                r7 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r7.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                r5 = 7
                r6 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                androidx.compose.ui.node.LayoutNode.requestLookaheadRemeasure$ui_release$default(r1, r2, r3, r4, r5, r6)
                return
        }

        public final void setChildDelegatesDirty$ui_release(boolean r1) {
                r0 = this;
                r0.childDelegatesDirty = r1
                return
        }

        public final void setDuringAlignmentLinesQuery$ui_release(boolean r1) {
                r0 = this;
                r0.duringAlignmentLinesQuery = r1
                return
        }

        public final void setMeasuredByParent$ui_release(androidx.compose.ui.node.LayoutNode.UsageByParent r1) {
                r0 = this;
                r0.measuredByParent = r1
                return
        }

        public final void setPlaceOrder$ui_release(int r1) {
                r0 = this;
                r0.placeOrder = r1
                return
        }

        public void setPlaced(boolean r1) {
                r0 = this;
                r0.isPlaced = r1
                return
        }

        public final void setPlacedOnce$ui_release(boolean r1) {
                r0 = this;
                r0.placedOnce = r1
                return
        }

        @Override // androidx.compose.ui.node.MotionReferencePlacementDelegate
        public void setPlacedUnderMotionFrameOfReference(boolean r3) {
                r2 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r2.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
                if (r0 == 0) goto L15
                boolean r0 = r0.isPlacedUnderMotionFrameOfReference()
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                goto L16
            L15:
                r0 = 0
            L16:
                java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 != 0) goto L30
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r2.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
                if (r0 != 0) goto L2d
                goto L30
            L2d:
                r0.setPlacedUnderMotionFrameOfReference(r3)
            L30:
                r2.isPlacedUnderMotionFrameOfReference = r3
                return
        }

        public final boolean updateParentData() {
                r2 = this;
                java.lang.Object r0 = r2.getParentData()
                r1 = 0
                if (r0 != 0) goto L1b
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r2.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                java.lang.Object r0 = r0.getParentData()
                if (r0 != 0) goto L1b
                return r1
            L1b:
                boolean r0 = r2.parentDataDirty
                if (r0 != 0) goto L20
                return r1
            L20:
                r2.parentDataDirty = r1
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r2.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                java.lang.Object r0 = r0.getParentData()
                r2.parentData = r0
                r0 = 1
                return r0
        }
    }

    /* compiled from: LayoutNodeLayoutDelegate.kt */
    @kotlin.Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\u0014\u0010_\u001a\u000e\u0012\u0004\u0012\u00020a\u0012\u0004\u0012\u00020A0`H\u0016J\b\u0010b\u001a\u00020/H\u0002J\b\u0010c\u001a\u00020/H\u0002J\u001c\u0010d\u001a\u00020/2\u0012\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020/0-H\u0016J!\u0010f\u001a\u00020/2\u0016\u0010e\u001a\u0012\u0012\b\u0012\u00060\u0000R\u00020\b\u0012\u0004\u0012\u00020/0-H\u0082\bJ\u0011\u0010g\u001a\u00020A2\u0006\u0010h\u001a\u00020aH\u0096\u0002J\u000e\u0010i\u001a\u00020/2\u0006\u0010j\u001a\u00020\u0012J\u0006\u0010k\u001a\u00020/J\b\u0010l\u001a\u00020/H\u0016J\r\u0010m\u001a\u00020/H\u0000¢\u0006\u0002\bnJ\b\u0010o\u001a\u00020/H\u0002J\b\u0010p\u001a\u00020/H\u0002J\u0010\u0010q\u001a\u00020A2\u0006\u0010r\u001a\u00020AH\u0016J\u0010\u0010s\u001a\u00020A2\u0006\u0010t\u001a\u00020AH\u0016J\u001a\u0010u\u001a\u00020\u00022\u0006\u0010v\u001a\u00020'H\u0016ø\u0001\u0000¢\u0006\u0004\bw\u0010xJ\u0006\u0010y\u001a\u00020/J\u0010\u0010z\u001a\u00020A2\u0006\u0010r\u001a\u00020AH\u0016J\u0010\u0010{\u001a\u00020A2\u0006\u0010t\u001a\u00020AH\u0016J\u0006\u0010|\u001a\u00020/J\b\u0010}\u001a\u00020/H\u0002J\b\u0010~\u001a\u00020/H\u0002J\u0006\u0010\u007f\u001a\u00020/J\u000f\u0010\u0080\u0001\u001a\u00020/H\u0000¢\u0006\u0003\b\u0081\u0001JB\u0010\u0082\u0001\u001a\u00020/2\u0007\u0010\u0083\u0001\u001a\u0002022\u0006\u0010\\\u001a\u0002052\u001a\u0010\u0084\u0001\u001a\u0015\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/\u0018\u00010-¢\u0006\u0002\b0H\u0014ø\u0001\u0000¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J/\u0010\u0082\u0001\u001a\u00020/2\u0007\u0010\u0083\u0001\u001a\u0002022\u0006\u0010\\\u001a\u0002052\u0007\u0010\u0087\u0001\u001a\u00020+H\u0014ø\u0001\u0000¢\u0006\u0006\b\u0085\u0001\u0010\u0088\u0001J\u0007\u0010\u0089\u0001\u001a\u00020/JM\u0010\u008a\u0001\u001a\u00020/2\u0007\u0010\u0083\u0001\u001a\u0002022\u0006\u0010\\\u001a\u0002052\u001a\u0010\u0084\u0001\u001a\u0015\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/\u0018\u00010-¢\u0006\u0002\b02\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010+H\u0002ø\u0001\u0000¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001JM\u0010\u008d\u0001\u001a\u00020/2\u0007\u0010\u0083\u0001\u001a\u0002022\u0006\u0010\\\u001a\u0002052\u001a\u0010\u0084\u0001\u001a\u0015\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/\u0018\u00010-¢\u0006\u0002\b02\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010+H\u0002ø\u0001\u0000¢\u0006\u0006\b\u008e\u0001\u0010\u008c\u0001J\u001b\u0010\u008f\u0001\u001a\u00020\u00122\u0006\u0010v\u001a\u00020'ø\u0001\u0000¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0007\u0010\u0092\u0001\u001a\u00020/J\t\u0010\u0093\u0001\u001a\u00020/H\u0016J\t\u0010\u0094\u0001\u001a\u00020/H\u0016J\u0013\u0010\u0095\u0001\u001a\u00020/2\b\u0010\u0096\u0001\u001a\u00030\u0097\u0001H\u0002J\u0007\u0010\u0098\u0001\u001a\u00020\u0012R\u0018\u0010\u0006\u001a\f\u0012\b\u0012\u00060\u0000R\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\f\u0012\b\u0012\u00060\u0000R\u00020\b0\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u0012@PX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R$\u0010!\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u0012@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0014\"\u0004\b\"\u0010\u0016R$\u0010$\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u0012@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0014\"\u0004\b%\u0010\u0016R\u0019\u0010&\u001a\u0004\u0018\u00010'8Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010,\u001a\u0015\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/\u0018\u00010-¢\u0006\u0002\b0X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00101\u001a\u000202X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u00103R\u000e\u00104\u001a\u000205X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u00106\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0014R\u0014\u00108\u001a\b\u0012\u0004\u0012\u00020/09X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010:\u001a\u00020;X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0014\u0010@\u001a\u00020A8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u000e\u0010D\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010E\u001a\u00020A8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010CR\u000e\u0010G\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010I\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010KR\"\u0010M\u001a\u0004\u0018\u00010L2\b\u0010\u001e\u001a\u0004\u0018\u00010L@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\bN\u0010OR\u000e\u0010P\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010Q\u001a\u00020A2\u0006\u0010\u001e\u001a\u00020A@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bR\u0010CR\u0014\u0010S\u001a\b\u0012\u0004\u0012\u00020/09X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010T\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R!\u0010U\u001a\u0015\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/\u0018\u00010-¢\u0006\u0002\b0X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010V\u001a\u000202X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u00103R\u000e\u0010W\u001a\u000205X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010Y\u001a\u00020A2\u0006\u0010\u001e\u001a\u00020A@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010CR\u000e\u0010[\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\\\u001a\u0002052\u0006\u0010\u001e\u001a\u000205@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b]\u0010^\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0099\u0001"}, d2 = {"Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "Landroidx/compose/ui/layout/Measurable;", "Landroidx/compose/ui/layout/Placeable;", "Landroidx/compose/ui/node/AlignmentLinesOwner;", "Landroidx/compose/ui/node/MotionReferencePlacementDelegate;", "(Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;)V", "_childDelegates", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;", "alignmentLines", "Landroidx/compose/ui/node/AlignmentLines;", "getAlignmentLines", "()Landroidx/compose/ui/node/AlignmentLines;", "childDelegates", "", "getChildDelegates$ui_release", "()Ljava/util/List;", "childDelegatesDirty", "", "getChildDelegatesDirty$ui_release", "()Z", "setChildDelegatesDirty$ui_release", "(Z)V", "duringAlignmentLinesQuery", "getDuringAlignmentLinesQuery$ui_release", "setDuringAlignmentLinesQuery$ui_release", "innerCoordinator", "Landroidx/compose/ui/node/NodeCoordinator;", "getInnerCoordinator", "()Landroidx/compose/ui/node/NodeCoordinator;", "<set-?>", "isPlaced", "setPlaced$ui_release", "isPlacedByParent", "setPlacedByParent$ui_release", "new", "isPlacedUnderMotionFrameOfReference", "setPlacedUnderMotionFrameOfReference", "lastConstraints", "Landroidx/compose/ui/unit/Constraints;", "getLastConstraints-DWUhwKw", "()Landroidx/compose/ui/unit/Constraints;", "lastExplicitLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "lastLayerBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "", "Lkotlin/ExtensionFunctionType;", "lastPosition", "Landroidx/compose/ui/unit/IntOffset;", "J", "lastZIndex", "", "layingOutChildren", "getLayingOutChildren", "layoutChildrenBlock", "Lkotlin/Function0;", "measuredByParent", "Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "getMeasuredByParent$ui_release", "()Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "setMeasuredByParent$ui_release", "(Landroidx/compose/ui/node/LayoutNode$UsageByParent;)V", "measuredHeight", "", "getMeasuredHeight", "()I", "measuredOnce", "measuredWidth", "getMeasuredWidth", "needsCoordinatesUpdate", "onNodePlacedCalled", "parentAlignmentLinesOwner", "getParentAlignmentLinesOwner", "()Landroidx/compose/ui/node/AlignmentLinesOwner;", "", "parentData", "getParentData", "()Ljava/lang/Object;", "parentDataDirty", "placeOrder", "getPlaceOrder$ui_release", "placeOuterCoordinatorBlock", "placeOuterCoordinatorLayer", "placeOuterCoordinatorLayerBlock", "placeOuterCoordinatorPosition", "placeOuterCoordinatorZIndex", "placedOnce", "previousPlaceOrder", "getPreviousPlaceOrder$ui_release", "relayoutWithoutParentInProgress", "zIndex", "getZIndex$ui_release", "()F", "calculateAlignmentLines", "", "Landroidx/compose/ui/layout/AlignmentLine;", "checkChildrenPlaceOrderForUpdates", "clearPlaceOrder", "forEachChildAlignmentLinesOwner", "block", "forEachChildDelegate", "get", "alignmentLine", "invalidateIntrinsicsParent", "forceRequest", "invalidateParentData", "layoutChildren", "markDetachedFromParentLookaheadPass", "markDetachedFromParentLookaheadPass$ui_release", "markNodeAndSubtreeAsPlaced", "markSubtreeAsNotPlaced", "maxIntrinsicHeight", "width", "maxIntrinsicWidth", "height", "measure", "constraints", "measure-BRTryo0", "(J)Landroidx/compose/ui/layout/Placeable;", "measureBasedOnLookahead", "minIntrinsicHeight", "minIntrinsicWidth", "notifyChildrenUsingCoordinatesWhilePlacing", "onBeforeLayoutChildren", "onIntrinsicsQueried", "onNodeDetached", "onNodePlaced", "onNodePlaced$ui_release", "placeAt", "position", "layerBlock", "placeAt-f8xVGno", "(JFLkotlin/jvm/functions/Function1;)V", "layer", "(JFLandroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "placeBasedOnLookahead", "placeOuterCoordinator", "placeOuterCoordinator-MLgxB_4", "(JFLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "placeSelf", "placeSelf-MLgxB_4", "remeasure", "remeasure-BRTryo0", "(J)Z", "replace", "requestLayout", "requestMeasure", "trackMeasurementByParent", "node", "Landroidx/compose/ui/node/LayoutNode;", "updateParentData", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public final class MeasurePassDelegate extends androidx.compose.ui.layout.Placeable implements androidx.compose.ui.layout.Measurable, androidx.compose.ui.node.AlignmentLinesOwner, androidx.compose.ui.node.MotionReferencePlacementDelegate {
        private final androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate> _childDelegates;
        private final androidx.compose.ui.node.AlignmentLines alignmentLines;
        private boolean childDelegatesDirty;
        private boolean duringAlignmentLinesQuery;
        private boolean isPlaced;
        private boolean isPlacedByParent;
        private boolean isPlacedUnderMotionFrameOfReference;
        private androidx.compose.ui.graphics.layer.GraphicsLayer lastExplicitLayer;
        private kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> lastLayerBlock;
        private long lastPosition;
        private float lastZIndex;
        private boolean layingOutChildren;
        private final kotlin.jvm.functions.Function0<kotlin.Unit> layoutChildrenBlock;
        private androidx.compose.ui.node.LayoutNode.UsageByParent measuredByParent;
        private boolean measuredOnce;
        private boolean needsCoordinatesUpdate;
        private boolean onNodePlacedCalled;
        private java.lang.Object parentData;
        private boolean parentDataDirty;
        private int placeOrder;
        private final kotlin.jvm.functions.Function0<kotlin.Unit> placeOuterCoordinatorBlock;
        private androidx.compose.ui.graphics.layer.GraphicsLayer placeOuterCoordinatorLayer;
        private kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> placeOuterCoordinatorLayerBlock;
        private long placeOuterCoordinatorPosition;
        private float placeOuterCoordinatorZIndex;
        private boolean placedOnce;
        private int previousPlaceOrder;
        private boolean relayoutWithoutParentInProgress;
        final /* synthetic */ androidx.compose.ui.node.LayoutNodeLayoutDelegate this$0;
        private float zIndex;

        /* compiled from: LayoutNodeLayoutDelegate.kt */
        @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;
            public static final /* synthetic */ int[] $EnumSwitchMapping$1 = null;

            static {
                    androidx.compose.ui.node.LayoutNode$LayoutState[] r0 = androidx.compose.ui.node.LayoutNode.LayoutState.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    r1 = 1
                    androidx.compose.ui.node.LayoutNode$LayoutState r2 = androidx.compose.ui.node.LayoutNode.LayoutState.Measuring     // Catch: java.lang.NoSuchFieldError -> L10
                    int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                    r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
                L10:
                    r2 = 2
                    androidx.compose.ui.node.LayoutNode$LayoutState r3 = androidx.compose.ui.node.LayoutNode.LayoutState.LayingOut     // Catch: java.lang.NoSuchFieldError -> L19
                    int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                    r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
                L19:
                    androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.WhenMappings.$EnumSwitchMapping$0 = r0
                    androidx.compose.ui.node.LayoutNode$UsageByParent[] r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    androidx.compose.ui.node.LayoutNode$UsageByParent r3 = androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock     // Catch: java.lang.NoSuchFieldError -> L2a
                    int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2a
                    r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L2a
                L2a:
                    androidx.compose.ui.node.LayoutNode$UsageByParent r1 = androidx.compose.ui.node.LayoutNode.UsageByParent.InLayoutBlock     // Catch: java.lang.NoSuchFieldError -> L32
                    int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L32
                    r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L32
                L32:
                    androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.WhenMappings.$EnumSwitchMapping$1 = r0
                    return
            }
        }

        public MeasurePassDelegate(androidx.compose.ui.node.LayoutNodeLayoutDelegate r5) {
                r4 = this;
                r4.this$0 = r5
                r4.<init>()
                r0 = 2147483647(0x7fffffff, float:NaN)
                r4.previousPlaceOrder = r0
                r4.placeOrder = r0
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                r4.measuredByParent = r0
                androidx.compose.ui.unit.IntOffset$Companion r0 = androidx.compose.ui.unit.IntOffset.Companion
                long r0 = r0.m6437getZeronOccac()
                r4.lastPosition = r0
                r0 = 1
                r4.parentDataDirty = r0
                androidx.compose.ui.node.LayoutNodeAlignmentLines r1 = new androidx.compose.ui.node.LayoutNodeAlignmentLines
                r2 = r4
                androidx.compose.ui.node.AlignmentLinesOwner r2 = (androidx.compose.ui.node.AlignmentLinesOwner) r2
                r1.<init>(r2)
                androidx.compose.ui.node.AlignmentLines r1 = (androidx.compose.ui.node.AlignmentLines) r1
                r4.alignmentLines = r1
                androidx.compose.runtime.collection.MutableVector r1 = new androidx.compose.runtime.collection.MutableVector
                r2 = 16
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate[] r2 = new androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate[r2]
                r3 = 0
                r1.<init>(r2, r3)
                r4._childDelegates = r1
                r4.childDelegatesDirty = r0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$layoutChildrenBlock$1 r0 = new androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$layoutChildrenBlock$1
                r0.<init>(r4)
                kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                r4.layoutChildrenBlock = r0
                androidx.compose.ui.unit.IntOffset$Companion r0 = androidx.compose.ui.unit.IntOffset.Companion
                long r0 = r0.m6437getZeronOccac()
                r4.placeOuterCoordinatorPosition = r0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$placeOuterCoordinatorBlock$1 r0 = new androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$placeOuterCoordinatorBlock$1
                r0.<init>(r5, r4)
                kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                r4.placeOuterCoordinatorBlock = r0
                return
        }

        public static final /* synthetic */ void access$checkChildrenPlaceOrderForUpdates(androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate r0) {
                r0.checkChildrenPlaceOrderForUpdates()
                return
        }

        public static final /* synthetic */ void access$clearPlaceOrder(androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate r0) {
                r0.clearPlaceOrder()
                return
        }

        public static final /* synthetic */ androidx.compose.ui.graphics.layer.GraphicsLayer access$getPlaceOuterCoordinatorLayer$p(androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate r0) {
                androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r0.placeOuterCoordinatorLayer
                return r0
        }

        public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getPlaceOuterCoordinatorLayerBlock$p(androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate r0) {
                kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r0 = r0.placeOuterCoordinatorLayerBlock
                return r0
        }

        public static final /* synthetic */ long access$getPlaceOuterCoordinatorPosition$p(androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate r2) {
                long r0 = r2.placeOuterCoordinatorPosition
                return r0
        }

        public static final /* synthetic */ float access$getPlaceOuterCoordinatorZIndex$p(androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate r0) {
                float r0 = r0.placeOuterCoordinatorZIndex
                return r0
        }

        private final void checkChildrenPlaceOrderForUpdates() {
                r7 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r7.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.runtime.collection.MutableVector r1 = r0.get_children$ui_release()
                int r2 = r1.getSize()
                if (r2 <= 0) goto L3f
                java.lang.Object[] r1 = r1.getContent()
                r3 = 0
            L15:
                r4 = r1[r3]
                androidx.compose.ui.node.LayoutNode r4 = (androidx.compose.ui.node.LayoutNode) r4
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r5 = r4.getMeasurePassDelegate$ui_release()
                int r5 = r5.previousPlaceOrder
                int r6 = r4.getPlaceOrder$ui_release()
                if (r5 == r6) goto L3b
                r0.onZSortedChildrenInvalidated$ui_release()
                r0.invalidateLayer$ui_release()
                int r5 = r4.getPlaceOrder$ui_release()
                r6 = 2147483647(0x7fffffff, float:NaN)
                if (r5 != r6) goto L3b
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r4 = r4.getMeasurePassDelegate$ui_release()
                r4.markSubtreeAsNotPlaced()
            L3b:
                int r3 = r3 + 1
                if (r3 < r2) goto L15
            L3f:
                return
        }

        private final void clearPlaceOrder() {
                r7 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r7.this$0
                r1 = 0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setNextChildPlaceOrder$p(r0, r1)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r7.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.runtime.collection.MutableVector r0 = r0.get_children$ui_release()
                int r2 = r0.getSize()
                if (r2 <= 0) goto L3c
                java.lang.Object[] r0 = r0.getContent()
                r3 = r1
            L1b:
                r4 = r0[r3]
                androidx.compose.ui.node.LayoutNode r4 = (androidx.compose.ui.node.LayoutNode) r4
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r4 = r4.getMeasurePassDelegate$ui_release()
                int r5 = r4.placeOrder
                r4.previousPlaceOrder = r5
                r5 = 2147483647(0x7fffffff, float:NaN)
                r4.placeOrder = r5
                r4.isPlacedByParent = r1
                androidx.compose.ui.node.LayoutNode$UsageByParent r5 = r4.measuredByParent
                androidx.compose.ui.node.LayoutNode$UsageByParent r6 = androidx.compose.ui.node.LayoutNode.UsageByParent.InLayoutBlock
                if (r5 != r6) goto L38
                androidx.compose.ui.node.LayoutNode$UsageByParent r5 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                r4.measuredByParent = r5
            L38:
                int r3 = r3 + 1
                if (r3 < r2) goto L1b
            L3c:
                return
        }

        private final void forEachChildDelegate(kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate, kotlin.Unit> r5) {
                r4 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r4.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.runtime.collection.MutableVector r0 = r0.get_children$ui_release()
                int r1 = r0.getSize()
                if (r1 <= 0) goto L24
                java.lang.Object[] r0 = r0.getContent()
                r2 = 0
            L15:
                r3 = r0[r2]
                androidx.compose.ui.node.LayoutNode r3 = (androidx.compose.ui.node.LayoutNode) r3
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r3 = r3.getMeasurePassDelegate$ui_release()
                r5.invoke(r3)
                int r2 = r2 + 1
                if (r2 < r1) goto L15
            L24:
                return
        }

        private final void markNodeAndSubtreeAsPlaced() {
                r8 = this;
                boolean r0 = r8.isPlaced()
                r1 = 1
                r8.setPlaced$ui_release(r1)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r8.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                if (r0 != 0) goto L2f
                boolean r0 = r1.getMeasurePending$ui_release()
                if (r0 == 0) goto L20
                r6 = 6
                r7 = 0
                r3 = 1
                r4 = 0
                r5 = 0
                r2 = r1
                androidx.compose.ui.node.LayoutNode.requestRemeasure$ui_release$default(r2, r3, r4, r5, r6, r7)
                goto L2f
            L20:
                boolean r0 = r1.getLookaheadMeasurePending$ui_release()
                if (r0 == 0) goto L2f
                r6 = 6
                r7 = 0
                r3 = 1
                r4 = 0
                r5 = 0
                r2 = r1
                androidx.compose.ui.node.LayoutNode.requestLookaheadRemeasure$ui_release$default(r2, r3, r4, r5, r6, r7)
            L2f:
                androidx.compose.ui.node.NodeCoordinator r0 = r1.getOuterCoordinator$ui_release()
                androidx.compose.ui.node.NodeCoordinator r2 = r1.getInnerCoordinator$ui_release()
                androidx.compose.ui.node.NodeCoordinator r2 = r2.getWrapped$ui_release()
            L3b:
                boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
                if (r3 != 0) goto L51
                if (r0 == 0) goto L51
                boolean r3 = r0.getLastLayerDrawingWasSkipped$ui_release()
                if (r3 == 0) goto L4c
                r0.invalidateLayer()
            L4c:
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getWrapped$ui_release()
                goto L3b
            L51:
                androidx.compose.runtime.collection.MutableVector r0 = r1.get_children$ui_release()
                int r2 = r0.getSize()
                if (r2 <= 0) goto L7b
                java.lang.Object[] r0 = r0.getContent()
                r3 = 0
            L60:
                r4 = r0[r3]
                androidx.compose.ui.node.LayoutNode r4 = (androidx.compose.ui.node.LayoutNode) r4
                int r5 = r4.getPlaceOrder$ui_release()
                r6 = 2147483647(0x7fffffff, float:NaN)
                if (r5 == r6) goto L77
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r5 = r4.getMeasurePassDelegate$ui_release()
                r5.markNodeAndSubtreeAsPlaced()
                r1.rescheduleRemeasureOrRelayout$ui_release(r4)
            L77:
                int r3 = r3 + 1
                if (r3 < r2) goto L60
            L7b:
                return
        }

        private final void markSubtreeAsNotPlaced() {
                r4 = this;
                boolean r0 = r4.isPlaced()
                if (r0 == 0) goto L4f
                r0 = 0
                r4.setPlaced$ui_release(r0)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r4.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                androidx.compose.ui.node.NodeCoordinator r2 = r1.getOuterCoordinator$ui_release()
                androidx.compose.ui.node.NodeCoordinator r1 = r1.getInnerCoordinator$ui_release()
                androidx.compose.ui.node.NodeCoordinator r1 = r1.getWrapped$ui_release()
            L1c:
                boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
                if (r3 != 0) goto L2c
                if (r2 == 0) goto L2c
                r2.releaseLayer()
                androidx.compose.ui.node.NodeCoordinator r2 = r2.getWrapped$ui_release()
                goto L1c
            L2c:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r4.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                androidx.compose.runtime.collection.MutableVector r1 = r1.get_children$ui_release()
                int r2 = r1.getSize()
                if (r2 <= 0) goto L4f
                java.lang.Object[] r1 = r1.getContent()
            L40:
                r3 = r1[r0]
                androidx.compose.ui.node.LayoutNode r3 = (androidx.compose.ui.node.LayoutNode) r3
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r3 = r3.getMeasurePassDelegate$ui_release()
                r3.markSubtreeAsNotPlaced()
                int r0 = r0 + 1
                if (r0 < r2) goto L40
            L4f:
                return
        }

        private final void onBeforeLayoutChildren() {
                r11 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r11.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r11.this$0
                androidx.compose.runtime.collection.MutableVector r0 = r0.get_children$ui_release()
                int r2 = r0.getSize()
                if (r2 <= 0) goto L41
                java.lang.Object[] r0 = r0.getContent()
                r3 = 0
            L17:
                r4 = r0[r3]
                androidx.compose.ui.node.LayoutNode r4 = (androidx.compose.ui.node.LayoutNode) r4
                boolean r5 = r4.getMeasurePending$ui_release()
                if (r5 == 0) goto L3d
                androidx.compose.ui.node.LayoutNode$UsageByParent r5 = r4.getMeasuredByParent$ui_release()
                androidx.compose.ui.node.LayoutNode$UsageByParent r6 = androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock
                if (r5 != r6) goto L3d
                r5 = 0
                r6 = 1
                boolean r4 = androidx.compose.ui.node.LayoutNode.m5326remeasure_Sx5XlM$ui_release$default(r4, r5, r6, r5)
                if (r4 == 0) goto L3d
                androidx.compose.ui.node.LayoutNode r5 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                r9 = 7
                r10 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                androidx.compose.ui.node.LayoutNode.requestRemeasure$ui_release$default(r5, r6, r7, r8, r9, r10)
            L3d:
                int r3 = r3 + 1
                if (r3 < r2) goto L17
            L41:
                return
        }

        private final void onIntrinsicsQueried() {
                r7 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r7.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                r5 = 7
                r6 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                androidx.compose.ui.node.LayoutNode.requestRemeasure$ui_release$default(r1, r2, r3, r4, r5, r6)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r7.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
                if (r0 == 0) goto L4d
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r7.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                androidx.compose.ui.node.LayoutNode$UsageByParent r1 = r1.getIntrinsicsUsageByParent$ui_release()
                androidx.compose.ui.node.LayoutNode$UsageByParent r2 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                if (r1 != r2) goto L4d
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r7.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                androidx.compose.ui.node.LayoutNode$LayoutState r2 = r0.getLayoutState$ui_release()
                int[] r3 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.WhenMappings.$EnumSwitchMapping$0
                int r2 = r2.ordinal()
                r2 = r3[r2]
                r3 = 1
                if (r2 == r3) goto L48
                r3 = 2
                if (r2 == r3) goto L45
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r0.getIntrinsicsUsageByParent$ui_release()
                goto L4a
            L45:
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.InLayoutBlock
                goto L4a
            L48:
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock
            L4a:
                r1.setIntrinsicsUsageByParent$ui_release(r0)
            L4d:
                return
        }

        /* renamed from: placeOuterCoordinator-MLgxB_4  reason: not valid java name */
        private final void m5349placeOuterCoordinatorMLgxB_4(long r8, float r10, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r11, androidx.compose.ui.graphics.layer.GraphicsLayer r12) {
                r7 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r7.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                boolean r0 = r0.isDeactivated()
                if (r0 == 0) goto L11
                java.lang.String r0 = "place is called on a deactivated node"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
            L11:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r7.this$0
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.LayingOut
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setLayoutState$p(r0, r1)
                r7.lastPosition = r8
                r7.lastZIndex = r10
                r7.lastLayerBlock = r11
                r7.lastExplicitLayer = r12
                r0 = 1
                r7.placedOnce = r0
                r0 = 0
                r7.onNodePlacedCalled = r0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r7.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                androidx.compose.ui.node.Owner r1 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r1)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r7.this$0
                boolean r2 = r2.getLayoutPending$ui_release()
                if (r2 != 0) goto L4f
                boolean r2 = r7.isPlaced()
                if (r2 == 0) goto L4f
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r7.this$0
                androidx.compose.ui.node.NodeCoordinator r1 = r0.getOuterCoordinator()
                r2 = r8
                r4 = r10
                r5 = r11
                r6 = r12
                r1.m5400placeSelfApparentToRealOffsetMLgxB_4(r2, r4, r5, r6)
                r7.onNodePlaced$ui_release()
                goto L72
            L4f:
                androidx.compose.ui.node.AlignmentLines r2 = r7.getAlignmentLines()
                r2.setUsedByModifierLayout$ui_release(r0)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r7.this$0
                r2.setCoordinatesAccessedDuringModifierPlacement(r0)
                r7.placeOuterCoordinatorLayerBlock = r11
                r7.placeOuterCoordinatorPosition = r8
                r7.placeOuterCoordinatorZIndex = r10
                r7.placeOuterCoordinatorLayer = r12
                androidx.compose.ui.node.OwnerSnapshotObserver r8 = r1.getSnapshotObserver()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r9 = r7.this$0
                androidx.compose.ui.node.LayoutNode r9 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r9)
                kotlin.jvm.functions.Function0<kotlin.Unit> r10 = r7.placeOuterCoordinatorBlock
                r8.observeLayoutModifierSnapshotReads$ui_release(r9, r0, r10)
            L72:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r8 = r7.this$0
                androidx.compose.ui.node.LayoutNode$LayoutState r9 = androidx.compose.ui.node.LayoutNode.LayoutState.Idle
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setLayoutState$p(r8, r9)
                return
        }

        /* renamed from: placeSelf-MLgxB_4  reason: not valid java name */
        private final void m5350placeSelfMLgxB_4(long r11, float r13, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r14, androidx.compose.ui.graphics.layer.GraphicsLayer r15) {
                r10 = this;
                r0 = 1
                r10.isPlacedByParent = r0
                long r1 = r10.lastPosition
                boolean r1 = androidx.compose.ui.unit.IntOffset.m6426equalsimpl0(r11, r1)
                r2 = 0
                if (r1 == 0) goto L10
                boolean r1 = r10.needsCoordinatesUpdate
                if (r1 == 0) goto L2e
            L10:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r10.this$0
                boolean r1 = r1.getCoordinatesAccessedDuringModifierPlacement()
                if (r1 != 0) goto L24
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r10.this$0
                boolean r1 = r1.getCoordinatesAccessedDuringPlacement()
                if (r1 != 0) goto L24
                boolean r1 = r10.needsCoordinatesUpdate
                if (r1 == 0) goto L2b
            L24:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r10.this$0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setLayoutPending$p(r1, r0)
                r10.needsCoordinatesUpdate = r2
            L2b:
                r10.notifyChildrenUsingCoordinatesWhilePlacing()
            L2e:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r10.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                boolean r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegateKt.isOutMostLookaheadRoot(r1)
                if (r1 == 0) goto L8b
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r10.this$0
                androidx.compose.ui.node.NodeCoordinator r1 = r1.getOuterCoordinator()
                androidx.compose.ui.node.NodeCoordinator r1 = r1.getWrappedBy$ui_release()
                if (r1 == 0) goto L4c
                androidx.compose.ui.layout.Placeable$PlacementScope r1 = r1.getPlacementScope()
                if (r1 != 0) goto L5a
            L4c:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r10.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                androidx.compose.ui.node.Owner r1 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r1)
                androidx.compose.ui.layout.Placeable$PlacementScope r1 = r1.getPlacementScope()
            L5a:
                r3 = r1
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r10.this$0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r4 = r1.getLookaheadPassDelegate$ui_release()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                androidx.compose.ui.node.LayoutNode r1 = r1.getParent$ui_release()
                if (r1 == 0) goto L75
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r1.getLayoutDelegate$ui_release()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setNextChildLookaheadPlaceOrder$p(r1, r2)
            L75:
                r1 = 2147483647(0x7fffffff, float:NaN)
                r4.setPlaceOrder$ui_release(r1)
                androidx.compose.ui.layout.Placeable r4 = (androidx.compose.ui.layout.Placeable) r4
                int r5 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r11)
                int r6 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r11)
                r8 = 4
                r9 = 0
                r7 = 0
                androidx.compose.ui.layout.Placeable.PlacementScope.place$default(r3, r4, r5, r6, r7, r8, r9)
            L8b:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r10.this$0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r1 = r1.getLookaheadPassDelegate$ui_release()
                if (r1 == 0) goto L9a
                boolean r1 = r1.getPlacedOnce$ui_release()
                if (r1 != 0) goto L9a
                goto L9b
            L9a:
                r0 = r2
            L9b:
                if (r0 == 0) goto La2
                java.lang.String r0 = "Error: Placement happened before lookahead."
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
            La2:
                r10.m5349placeOuterCoordinatorMLgxB_4(r11, r13, r14, r15)
                return
        }

        private final void trackMeasurementByParent(androidx.compose.ui.node.LayoutNode r5) {
                r4 = this;
                androidx.compose.ui.node.LayoutNode r0 = r5.getParent$ui_release()
                if (r0 == 0) goto L50
                androidx.compose.ui.node.LayoutNode$UsageByParent r1 = r4.measuredByParent
                androidx.compose.ui.node.LayoutNode$UsageByParent r2 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                r3 = 1
                if (r1 == r2) goto L16
                boolean r5 = r5.getCanMultiMeasure$ui_release()
                if (r5 == 0) goto L14
                goto L16
            L14:
                r5 = 0
                goto L17
            L16:
                r5 = r3
            L17:
                if (r5 != 0) goto L1e
                java.lang.String r5 = "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r5)
            L1e:
                androidx.compose.ui.node.LayoutNode$LayoutState r5 = r0.getLayoutState$ui_release()
                int[] r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.WhenMappings.$EnumSwitchMapping$0
                int r5 = r5.ordinal()
                r5 = r1[r5]
                if (r5 == r3) goto L4b
                r1 = 2
                if (r5 != r1) goto L32
                androidx.compose.ui.node.LayoutNode$UsageByParent r5 = androidx.compose.ui.node.LayoutNode.UsageByParent.InLayoutBlock
                goto L4d
            L32:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "Measurable could be only measured from the parent's measure or layout block. Parents state is "
                r1.<init>(r2)
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = r0.getLayoutState$ui_release()
                java.lang.StringBuilder r0 = r1.append(r0)
                java.lang.String r0 = r0.toString()
                r5.<init>(r0)
                throw r5
            L4b:
                androidx.compose.ui.node.LayoutNode$UsageByParent r5 = androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock
            L4d:
                r4.measuredByParent = r5
                goto L54
            L50:
                androidx.compose.ui.node.LayoutNode$UsageByParent r5 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                r4.measuredByParent = r5
            L54:
                return
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public java.util.Map<androidx.compose.ui.layout.AlignmentLine, java.lang.Integer> calculateAlignmentLines() {
                r3 = this;
                boolean r0 = r3.duringAlignmentLinesQuery
                r1 = 1
                if (r0 != 0) goto L2d
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r3.this$0
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = r0.getLayoutState$ui_release()
                androidx.compose.ui.node.LayoutNode$LayoutState r2 = androidx.compose.ui.node.LayoutNode.LayoutState.Measuring
                if (r0 != r2) goto L26
                androidx.compose.ui.node.AlignmentLines r0 = r3.getAlignmentLines()
                r0.setUsedByModifierMeasurement$ui_release(r1)
                androidx.compose.ui.node.AlignmentLines r0 = r3.getAlignmentLines()
                boolean r0 = r0.getDirty$ui_release()
                if (r0 == 0) goto L2d
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r3.this$0
                r0.markLayoutPending$ui_release()
                goto L2d
            L26:
                androidx.compose.ui.node.AlignmentLines r0 = r3.getAlignmentLines()
                r0.setUsedByModifierLayout$ui_release(r1)
            L2d:
                androidx.compose.ui.node.NodeCoordinator r0 = r3.getInnerCoordinator()
                r0.setPlacingForAlignment$ui_release(r1)
                r3.layoutChildren()
                androidx.compose.ui.node.NodeCoordinator r0 = r3.getInnerCoordinator()
                r1 = 0
                r0.setPlacingForAlignment$ui_release(r1)
                androidx.compose.ui.node.AlignmentLines r0 = r3.getAlignmentLines()
                java.util.Map r0 = r0.getLastCalculation()
                return r0
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public void forEachChildAlignmentLinesOwner(kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.AlignmentLinesOwner, kotlin.Unit> r5) {
                r4 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r4.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.runtime.collection.MutableVector r0 = r0.get_children$ui_release()
                int r1 = r0.getSize()
                if (r1 <= 0) goto L28
                java.lang.Object[] r0 = r0.getContent()
                r2 = 0
            L15:
                r3 = r0[r2]
                androidx.compose.ui.node.LayoutNode r3 = (androidx.compose.ui.node.LayoutNode) r3
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r3 = r3.getLayoutDelegate$ui_release()
                androidx.compose.ui.node.AlignmentLinesOwner r3 = r3.getAlignmentLinesOwner$ui_release()
                r5.invoke(r3)
                int r2 = r2 + 1
                if (r2 < r1) goto L15
            L28:
                return
        }

        @Override // androidx.compose.ui.layout.Measured
        public int get(androidx.compose.ui.layout.AlignmentLine r5) {
                r4 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r4.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
                r1 = 0
                if (r0 == 0) goto L12
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = r0.getLayoutState$ui_release()
                goto L13
            L12:
                r0 = r1
            L13:
                androidx.compose.ui.node.LayoutNode$LayoutState r2 = androidx.compose.ui.node.LayoutNode.LayoutState.Measuring
                r3 = 1
                if (r0 != r2) goto L20
                androidx.compose.ui.node.AlignmentLines r0 = r4.getAlignmentLines()
                r0.setUsedDuringParentMeasurement$ui_release(r3)
                goto L3b
            L20:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r4.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
                if (r0 == 0) goto L30
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = r0.getLayoutState$ui_release()
            L30:
                androidx.compose.ui.node.LayoutNode$LayoutState r0 = androidx.compose.ui.node.LayoutNode.LayoutState.LayingOut
                if (r1 != r0) goto L3b
                androidx.compose.ui.node.AlignmentLines r0 = r4.getAlignmentLines()
                r0.setUsedDuringParentLayout$ui_release(r3)
            L3b:
                r4.duringAlignmentLinesQuery = r3
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r4.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                int r5 = r0.get(r5)
                r0 = 0
                r4.duringAlignmentLinesQuery = r0
                return r5
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public androidx.compose.ui.node.AlignmentLines getAlignmentLines() {
                r1 = this;
                androidx.compose.ui.node.AlignmentLines r0 = r1.alignmentLines
                return r0
        }

        public final java.util.List<androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate> getChildDelegates$ui_release() {
                r8 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r8.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                r0.updateChildrenIfDirty$ui_release()
                boolean r0 = r8.childDelegatesDirty
                if (r0 != 0) goto L14
                androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate> r0 = r8._childDelegates
                java.util.List r0 = r0.asMutableList()
                return r0
            L14:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r8.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate> r1 = r8._childDelegates
                androidx.compose.runtime.collection.MutableVector r2 = r0.get_children$ui_release()
                int r3 = r2.getSize()
                r4 = 0
                if (r3 <= 0) goto L51
                java.lang.Object[] r2 = r2.getContent()
                r5 = r4
            L2c:
                r6 = r2[r5]
                androidx.compose.ui.node.LayoutNode r6 = (androidx.compose.ui.node.LayoutNode) r6
                int r7 = r1.getSize()
                if (r7 > r5) goto L42
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r6 = r6.getLayoutDelegate$ui_release()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r6 = r6.getMeasurePassDelegate$ui_release()
                r1.add(r6)
                goto L4d
            L42:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r6 = r6.getLayoutDelegate$ui_release()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r6 = r6.getMeasurePassDelegate$ui_release()
                r1.set(r5, r6)
            L4d:
                int r5 = r5 + 1
                if (r5 < r3) goto L2c
            L51:
                java.util.List r0 = r0.getChildren$ui_release()
                int r0 = r0.size()
                int r2 = r1.getSize()
                r1.removeRange(r0, r2)
                r8.childDelegatesDirty = r4
                androidx.compose.runtime.collection.MutableVector<androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate> r0 = r8._childDelegates
                java.util.List r0 = r0.asMutableList()
                return r0
        }

        public final boolean getChildDelegatesDirty$ui_release() {
                r1 = this;
                boolean r0 = r1.childDelegatesDirty
                return r0
        }

        public final boolean getDuringAlignmentLinesQuery$ui_release() {
                r1 = this;
                boolean r0 = r1.duringAlignmentLinesQuery
                return r0
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public androidx.compose.ui.node.NodeCoordinator getInnerCoordinator() {
                r1 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getInnerCoordinator$ui_release()
                return r0
        }

        /* renamed from: getLastConstraints-DWUhwKw  reason: not valid java name */
        public final androidx.compose.ui.unit.Constraints m5351getLastConstraintsDWUhwKw() {
                r2 = this;
                boolean r0 = r2.measuredOnce
                if (r0 == 0) goto Ld
                long r0 = r2.m5235getMeasurementConstraintsmsEJaDk()
                androidx.compose.ui.unit.Constraints r0 = androidx.compose.ui.unit.Constraints.m6240boximpl(r0)
                goto Le
            Ld:
                r0 = 0
            Le:
                return r0
        }

        public final boolean getLayingOutChildren() {
                r1 = this;
                boolean r0 = r1.layingOutChildren
                return r0
        }

        public final androidx.compose.ui.node.LayoutNode.UsageByParent getMeasuredByParent$ui_release() {
                r1 = this;
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r1.measuredByParent
                return r0
        }

        @Override // androidx.compose.ui.layout.Placeable, androidx.compose.ui.layout.Measured
        public int getMeasuredHeight() {
                r1 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                int r0 = r0.getMeasuredHeight()
                return r0
        }

        @Override // androidx.compose.ui.layout.Placeable, androidx.compose.ui.layout.Measured
        public int getMeasuredWidth() {
                r1 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                int r0 = r0.getMeasuredWidth()
                return r0
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public androidx.compose.ui.node.AlignmentLinesOwner getParentAlignmentLinesOwner() {
                r1 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
                if (r0 == 0) goto L17
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r0.getLayoutDelegate$ui_release()
                if (r0 == 0) goto L17
                androidx.compose.ui.node.AlignmentLinesOwner r0 = r0.getAlignmentLinesOwner$ui_release()
                goto L18
            L17:
                r0 = 0
            L18:
                return r0
        }

        @Override // androidx.compose.ui.layout.Measured, androidx.compose.ui.layout.IntrinsicMeasurable
        public java.lang.Object getParentData() {
                r1 = this;
                java.lang.Object r0 = r1.parentData
                return r0
        }

        public final int getPlaceOrder$ui_release() {
                r1 = this;
                int r0 = r1.placeOrder
                return r0
        }

        public final int getPreviousPlaceOrder$ui_release() {
                r1 = this;
                int r0 = r1.previousPlaceOrder
                return r0
        }

        public final float getZIndex$ui_release() {
                r1 = this;
                float r0 = r1.zIndex
                return r0
        }

        public final void invalidateIntrinsicsParent(boolean r10) {
                r9 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r9.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r9.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                androidx.compose.ui.node.LayoutNode$UsageByParent r1 = r1.getIntrinsicsUsageByParent$ui_release()
                if (r0 == 0) goto L4d
                androidx.compose.ui.node.LayoutNode$UsageByParent r2 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                if (r1 == r2) goto L4d
            L1a:
                r3 = r0
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r3.getIntrinsicsUsageByParent$ui_release()
                if (r0 != r1) goto L27
                androidx.compose.ui.node.LayoutNode r0 = r3.getParent$ui_release()
                if (r0 != 0) goto L1a
            L27:
                int[] r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate.WhenMappings.$EnumSwitchMapping$1
                int r1 = r1.ordinal()
                r0 = r0[r1]
                r1 = 1
                if (r0 == r1) goto L45
                r1 = 2
                if (r0 != r1) goto L39
                r3.requestRelayout$ui_release(r10)
                goto L4d
            L39:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "Intrinsics isn't used by the parent"
                java.lang.String r0 = r0.toString()
                r10.<init>(r0)
                throw r10
            L45:
                r7 = 6
                r8 = 0
                r5 = 0
                r6 = 0
                r4 = r10
                androidx.compose.ui.node.LayoutNode.requestRemeasure$ui_release$default(r3, r4, r5, r6, r7, r8)
            L4d:
                return
        }

        public final void invalidateParentData() {
                r1 = this;
                r0 = 1
                r1.parentDataDirty = r0
                return
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public boolean isPlaced() {
                r1 = this;
                boolean r0 = r1.isPlaced
                return r0
        }

        public final boolean isPlacedByParent() {
                r1 = this;
                boolean r0 = r1.isPlacedByParent
                return r0
        }

        @Override // androidx.compose.ui.node.MotionReferencePlacementDelegate
        public boolean isPlacedUnderMotionFrameOfReference() {
                r1 = this;
                boolean r0 = r1.isPlacedUnderMotionFrameOfReference
                return r0
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public void layoutChildren() {
                r6 = this;
                r0 = 1
                r6.layingOutChildren = r0
                androidx.compose.ui.node.AlignmentLines r1 = r6.getAlignmentLines()
                r1.recalculateQueryOwner()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r6.this$0
                boolean r1 = r1.getLayoutPending$ui_release()
                if (r1 == 0) goto L15
                r6.onBeforeLayoutChildren()
            L15:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r6.this$0
                boolean r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutPendingForAlignment$p(r1)
                r2 = 0
                if (r1 != 0) goto L34
                boolean r1 = r6.duringAlignmentLinesQuery
                if (r1 != 0) goto L7d
                androidx.compose.ui.node.NodeCoordinator r1 = r6.getInnerCoordinator()
                boolean r1 = r1.isPlacingForAlignment$ui_release()
                if (r1 != 0) goto L7d
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r6.this$0
                boolean r1 = r1.getLayoutPending$ui_release()
                if (r1 == 0) goto L7d
            L34:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r6.this$0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setLayoutPending$p(r1, r2)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r6.this$0
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = r1.getLayoutState$ui_release()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r3 = r6.this$0
                androidx.compose.ui.node.LayoutNode$LayoutState r4 = androidx.compose.ui.node.LayoutNode.LayoutState.LayingOut
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setLayoutState$p(r3, r4)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r3 = r6.this$0
                r3.setCoordinatesAccessedDuringPlacement(r2)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r3 = r6.this$0
                androidx.compose.ui.node.LayoutNode r3 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r3)
                androidx.compose.ui.node.Owner r4 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r3)
                androidx.compose.ui.node.OwnerSnapshotObserver r4 = r4.getSnapshotObserver()
                kotlin.jvm.functions.Function0<kotlin.Unit> r5 = r6.layoutChildrenBlock
                r4.observeLayoutSnapshotReads$ui_release(r3, r2, r5)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r3 = r6.this$0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setLayoutState$p(r3, r1)
                androidx.compose.ui.node.NodeCoordinator r1 = r6.getInnerCoordinator()
                boolean r1 = r1.isPlacingForAlignment$ui_release()
                if (r1 == 0) goto L78
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r6.this$0
                boolean r1 = r1.getCoordinatesAccessedDuringPlacement()
                if (r1 == 0) goto L78
                r6.requestLayout()
            L78:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r6.this$0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setLayoutPendingForAlignment$p(r1, r2)
            L7d:
                androidx.compose.ui.node.AlignmentLines r1 = r6.getAlignmentLines()
                boolean r1 = r1.getUsedDuringParentLayout$ui_release()
                if (r1 == 0) goto L8e
                androidx.compose.ui.node.AlignmentLines r1 = r6.getAlignmentLines()
                r1.setPreviousUsedDuringParentLayout$ui_release(r0)
            L8e:
                androidx.compose.ui.node.AlignmentLines r0 = r6.getAlignmentLines()
                boolean r0 = r0.getDirty$ui_release()
                if (r0 == 0) goto La9
                androidx.compose.ui.node.AlignmentLines r0 = r6.getAlignmentLines()
                boolean r0 = r0.getRequired$ui_release()
                if (r0 == 0) goto La9
                androidx.compose.ui.node.AlignmentLines r0 = r6.getAlignmentLines()
                r0.recalculate()
            La9:
                r6.layingOutChildren = r2
                return
        }

        public final void markDetachedFromParentLookaheadPass$ui_release() {
                r2 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r2.this$0
                r1 = 1
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setDetachedFromParentLookaheadPass$p(r0, r1)
                return
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public int maxIntrinsicHeight(int r2) {
                r1 = this;
                r1.onIntrinsicsQueried()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                int r2 = r0.maxIntrinsicHeight(r2)
                return r2
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public int maxIntrinsicWidth(int r2) {
                r1 = this;
                r1.onIntrinsicsQueried()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                int r2 = r0.maxIntrinsicWidth(r2)
                return r2
        }

        @Override // androidx.compose.ui.layout.Measurable
        /* renamed from: measure-BRTryo0 */
        public androidx.compose.ui.layout.Placeable mo5175measureBRTryo0(long r3) {
                r2 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r2.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.LayoutNode$UsageByParent r0 = r0.getIntrinsicsUsageByParent$ui_release()
                androidx.compose.ui.node.LayoutNode$UsageByParent r1 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                if (r0 != r1) goto L17
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r2.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                r0.clearSubtreeIntrinsicsUsage$ui_release()
            L17:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r2.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                boolean r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegateKt.isOutMostLookaheadRoot(r0)
                if (r0 == 0) goto L34
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r2.this$0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r0.getLookaheadPassDelegate$ui_release()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                androidx.compose.ui.node.LayoutNode$UsageByParent r1 = androidx.compose.ui.node.LayoutNode.UsageByParent.NotUsed
                r0.setMeasuredByParent$ui_release(r1)
                r0.mo5175measureBRTryo0(r3)
            L34:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r2.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                r2.trackMeasurementByParent(r0)
                r2.m5352remeasureBRTryo0(r3)
                r3 = r2
                androidx.compose.ui.layout.Placeable r3 = (androidx.compose.ui.layout.Placeable) r3
                return r3
        }

        public final void measureBasedOnLookahead() {
                r4 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r4.this$0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r0.getLookaheadPassDelegate$ui_release()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r4.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                androidx.compose.ui.node.LayoutNode r1 = r1.getParent$ui_release()
                if (r1 == 0) goto L5d
                if (r0 == 0) goto L52
                androidx.compose.ui.node.LayoutNode$UsageByParent r2 = r0.getMeasuredByParent$ui_release()
                androidx.compose.ui.node.LayoutNode$UsageByParent r3 = androidx.compose.ui.node.LayoutNode.UsageByParent.InMeasureBlock
                if (r2 != r3) goto L33
                androidx.compose.ui.node.LayoutNode$LayoutState r2 = r1.getLayoutState$ui_release()
                androidx.compose.ui.node.LayoutNode$LayoutState r3 = androidx.compose.ui.node.LayoutNode.LayoutState.Measuring
                if (r2 != r3) goto L33
                androidx.compose.ui.unit.Constraints r0 = r0.m5346getLastConstraintsDWUhwKw()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                long r0 = r0.m6258unboximpl()
                r4.mo5175measureBRTryo0(r0)
                goto L51
            L33:
                androidx.compose.ui.node.LayoutNode$UsageByParent r2 = r0.getMeasuredByParent$ui_release()
                androidx.compose.ui.node.LayoutNode$UsageByParent r3 = androidx.compose.ui.node.LayoutNode.UsageByParent.InLayoutBlock
                if (r2 != r3) goto L51
                androidx.compose.ui.node.LayoutNode$LayoutState r1 = r1.getLayoutState$ui_release()
                androidx.compose.ui.node.LayoutNode$LayoutState r2 = androidx.compose.ui.node.LayoutNode.LayoutState.LayingOut
                if (r1 != r2) goto L51
                androidx.compose.ui.unit.Constraints r0 = r0.m5346getLastConstraintsDWUhwKw()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                long r0 = r0.m6258unboximpl()
                r4.mo5175measureBRTryo0(r0)
            L51:
                return
            L52:
                java.lang.String r0 = "invalid lookaheadDelegate"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r0)
                kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
                r0.<init>()
                throw r0
            L5d:
                java.lang.String r0 = "layoutNode parent is not set"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r0)
                kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
                r0.<init>()
                throw r0
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public int minIntrinsicHeight(int r2) {
                r1 = this;
                r1.onIntrinsicsQueried()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                int r2 = r0.minIntrinsicHeight(r2)
                return r2
        }

        @Override // androidx.compose.ui.layout.IntrinsicMeasurable
        public int minIntrinsicWidth(int r2) {
                r1 = this;
                r1.onIntrinsicsQueried()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r1.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                int r2 = r0.minIntrinsicWidth(r2)
                return r2
        }

        public final void notifyChildrenUsingCoordinatesWhilePlacing() {
                r8 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r8.this$0
                int r0 = r0.getChildrenAccessingCoordinatesDuringPlacement()
                if (r0 <= 0) goto L48
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r8.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.runtime.collection.MutableVector r0 = r0.get_children$ui_release()
                int r1 = r0.getSize()
                if (r1 <= 0) goto L48
                java.lang.Object[] r0 = r0.getContent()
                r2 = 0
                r3 = r2
            L1e:
                r4 = r0[r3]
                androidx.compose.ui.node.LayoutNode r4 = (androidx.compose.ui.node.LayoutNode) r4
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r5 = r4.getLayoutDelegate$ui_release()
                boolean r6 = r5.getCoordinatesAccessedDuringPlacement()
                if (r6 != 0) goto L32
                boolean r6 = r5.getCoordinatesAccessedDuringModifierPlacement()
                if (r6 == 0) goto L3d
            L32:
                boolean r6 = r5.getLayoutPending$ui_release()
                if (r6 != 0) goto L3d
                r6 = 0
                r7 = 1
                androidx.compose.ui.node.LayoutNode.requestRelayout$ui_release$default(r4, r2, r7, r6)
            L3d:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r4 = r5.getMeasurePassDelegate$ui_release()
                r4.notifyChildrenUsingCoordinatesWhilePlacing()
                int r3 = r3 + 1
                if (r3 < r1) goto L1e
            L48:
                return
        }

        public final void onNodeDetached() {
                r1 = this;
                r0 = 2147483647(0x7fffffff, float:NaN)
                r1.placeOrder = r0
                r1.previousPlaceOrder = r0
                r0 = 0
                r1.setPlaced$ui_release(r0)
                return
        }

        public final void onNodePlaced$ui_release() {
                r6 = this;
                r0 = 1
                r6.onNodePlacedCalled = r0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r6.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                androidx.compose.ui.node.LayoutNode r1 = r1.getParent$ui_release()
                androidx.compose.ui.node.NodeCoordinator r2 = r6.getInnerCoordinator()
                float r2 = r2.getZIndex()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r3 = r6.this$0
                androidx.compose.ui.node.LayoutNode r3 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r3)
                androidx.compose.ui.node.NodeCoordinator r4 = r3.getOuterCoordinator$ui_release()
                androidx.compose.ui.node.NodeCoordinator r3 = r3.getInnerCoordinator$ui_release()
            L23:
                if (r4 == r3) goto L36
                java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r5)
                androidx.compose.ui.node.LayoutModifierNodeCoordinator r4 = (androidx.compose.ui.node.LayoutModifierNodeCoordinator) r4
                float r5 = r4.getZIndex()
                float r2 = r2 + r5
                androidx.compose.ui.node.NodeCoordinator r4 = r4.getWrapped$ui_release()
                goto L23
            L36:
                float r3 = r6.zIndex
                int r3 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r3 != 0) goto L3d
                goto L49
            L3d:
                r6.zIndex = r2
                if (r1 == 0) goto L44
                r1.onZSortedChildrenInvalidated$ui_release()
            L44:
                if (r1 == 0) goto L49
                r1.invalidateLayer$ui_release()
            L49:
                boolean r2 = r6.isPlaced()
                r3 = 0
                if (r2 != 0) goto L62
                if (r1 == 0) goto L55
                r1.invalidateLayer$ui_release()
            L55:
                r6.markNodeAndSubtreeAsPlaced()
                boolean r2 = r6.relayoutWithoutParentInProgress
                if (r2 == 0) goto L62
                if (r1 == 0) goto L62
                r2 = 0
                androidx.compose.ui.node.LayoutNode.requestRelayout$ui_release$default(r1, r3, r0, r2)
            L62:
                if (r1 == 0) goto L96
                boolean r2 = r6.relayoutWithoutParentInProgress
                if (r2 != 0) goto L98
                androidx.compose.ui.node.LayoutNode$LayoutState r2 = r1.getLayoutState$ui_release()
                androidx.compose.ui.node.LayoutNode$LayoutState r4 = androidx.compose.ui.node.LayoutNode.LayoutState.LayingOut
                if (r2 != r4) goto L98
                int r2 = r6.placeOrder
                r4 = 2147483647(0x7fffffff, float:NaN)
                if (r2 != r4) goto L78
                r3 = r0
            L78:
                if (r3 != 0) goto L7f
                java.lang.String r2 = "Place was called on a node which was placed already"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r2)
            L7f:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r1.getLayoutDelegate$ui_release()
                int r2 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getNextChildPlaceOrder$p(r2)
                r6.placeOrder = r2
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r1.getLayoutDelegate$ui_release()
                int r2 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getNextChildPlaceOrder$p(r1)
                int r2 = r2 + r0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$setNextChildPlaceOrder$p(r1, r2)
                goto L98
            L96:
                r6.placeOrder = r3
            L98:
                r6.layoutChildren()
                return
        }

        @Override // androidx.compose.ui.layout.Placeable
        /* renamed from: placeAt-f8xVGno */
        protected void mo5236placeAtf8xVGno(long r7, float r9, androidx.compose.ui.graphics.layer.GraphicsLayer r10) {
                r6 = this;
                r4 = 0
                r0 = r6
                r1 = r7
                r3 = r9
                r5 = r10
                r0.m5350placeSelfMLgxB_4(r1, r3, r4, r5)
                return
        }

        @Override // androidx.compose.ui.layout.Placeable
        /* renamed from: placeAt-f8xVGno */
        protected void mo5176placeAtf8xVGno(long r7, float r9, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r10) {
                r6 = this;
                r5 = 0
                r0 = r6
                r1 = r7
                r3 = r9
                r4 = r10
                r0.m5350placeSelfMLgxB_4(r1, r3, r4, r5)
                return
        }

        public final void placeBasedOnLookahead() {
                r7 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r7.this$0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r0.getLookaheadPassDelegate$ui_release()
                if (r0 == 0) goto L1d
                long r2 = r0.m5347getLastPositionnOccac$ui_release()
                float r4 = r0.getLastZIndex$ui_release()
                kotlin.jvm.functions.Function1 r5 = r0.getLastLayerBlock$ui_release()
                androidx.compose.ui.graphics.layer.GraphicsLayer r6 = r0.getLastExplicitLayer$ui_release()
                r1 = r7
                r1.m5350placeSelfMLgxB_4(r2, r4, r5, r6)
                return
            L1d:
                java.lang.String r0 = "invalid lookaheadDelegate"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r0)
                kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
                r0.<init>()
                throw r0
        }

        /* renamed from: remeasure-BRTryo0  reason: not valid java name */
        public final boolean m5352remeasureBRTryo0(long r7) {
                r6 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r6.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                boolean r0 = r0.isDeactivated()
                if (r0 == 0) goto L11
                java.lang.String r0 = "measure is called on a deactivated node"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalArgumentException(r0)
            L11:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r6.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r0)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r6.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                androidx.compose.ui.node.LayoutNode r1 = r1.getParent$ui_release()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r6.this$0
                androidx.compose.ui.node.LayoutNode r2 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r2)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r3 = r6.this$0
                androidx.compose.ui.node.LayoutNode r3 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r3)
                boolean r3 = r3.getCanMultiMeasure$ui_release()
                r4 = 1
                r5 = 0
                if (r3 != 0) goto L44
                if (r1 == 0) goto L42
                boolean r1 = r1.getCanMultiMeasure$ui_release()
                if (r1 == 0) goto L42
                goto L44
            L42:
                r1 = r5
                goto L45
            L44:
                r1 = r4
            L45:
                r2.setCanMultiMeasure$ui_release(r1)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r6.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r1)
                boolean r1 = r1.getMeasurePending$ui_release()
                if (r1 != 0) goto L74
                long r1 = r6.m5235getMeasurementConstraintsmsEJaDk()
                boolean r1 = androidx.compose.ui.unit.Constraints.m6245equalsimpl0(r1, r7)
                if (r1 != 0) goto L5f
                goto L74
            L5f:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r7 = r6.this$0
                androidx.compose.ui.node.LayoutNode r7 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r7)
                r8 = 2
                r1 = 0
                androidx.compose.ui.node.Owner.forceMeasureTheSubtree$default(r0, r7, r5, r8, r1)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r7 = r6.this$0
                androidx.compose.ui.node.LayoutNode r7 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r7)
                r7.resetSubtreeIntrinsicsUsage$ui_release()
                return r5
            L74:
                androidx.compose.ui.node.AlignmentLines r0 = r6.getAlignmentLines()
                r0.setUsedByModifierMeasurement$ui_release(r5)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$remeasure$2 r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate$remeasure$2.INSTANCE
                kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
                r6.forEachChildAlignmentLinesOwner(r0)
                r6.measuredOnce = r4
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r6.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                long r0 = r0.mo5183getSizeYbymL2g()
                r6.m5238setMeasurementConstraintsBRTryo0(r7)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r6.this$0
                androidx.compose.ui.node.LayoutNodeLayoutDelegate.m5340access$performMeasureBRTryo0(r2, r7)
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r7 = r6.this$0
                androidx.compose.ui.node.NodeCoordinator r7 = r7.getOuterCoordinator()
                long r7 = r7.mo5183getSizeYbymL2g()
                boolean r7 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r7, r0)
                if (r7 == 0) goto Lc8
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r7 = r6.this$0
                androidx.compose.ui.node.NodeCoordinator r7 = r7.getOuterCoordinator()
                int r7 = r7.getWidth()
                int r8 = r6.getWidth()
                if (r7 != r8) goto Lc8
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r7 = r6.this$0
                androidx.compose.ui.node.NodeCoordinator r7 = r7.getOuterCoordinator()
                int r7 = r7.getHeight()
                int r8 = r6.getHeight()
                if (r7 == r8) goto Lc7
                goto Lc8
            Lc7:
                r4 = r5
            Lc8:
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r7 = r6.this$0
                androidx.compose.ui.node.NodeCoordinator r7 = r7.getOuterCoordinator()
                int r7 = r7.getWidth()
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r8 = r6.this$0
                androidx.compose.ui.node.NodeCoordinator r8 = r8.getOuterCoordinator()
                int r8 = r8.getHeight()
                long r7 = androidx.compose.ui.unit.IntSizeKt.IntSize(r7, r8)
                r6.m5237setMeasuredSizeozmzZPI(r7)
                return r4
        }

        public final void replace() {
                r9 = this;
                r0 = 1
                r1 = 0
                r9.relayoutWithoutParentInProgress = r0     // Catch: java.lang.Throwable -> L36
                boolean r2 = r9.placedOnce     // Catch: java.lang.Throwable -> L36
                if (r2 != 0) goto Ld
                java.lang.String r2 = "replace called on unplaced item"
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r2)     // Catch: java.lang.Throwable -> L36
            Ld:
                boolean r2 = r9.isPlaced()     // Catch: java.lang.Throwable -> L36
                long r4 = r9.lastPosition     // Catch: java.lang.Throwable -> L36
                float r6 = r9.lastZIndex     // Catch: java.lang.Throwable -> L36
                kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> r7 = r9.lastLayerBlock     // Catch: java.lang.Throwable -> L36
                androidx.compose.ui.graphics.layer.GraphicsLayer r8 = r9.lastExplicitLayer     // Catch: java.lang.Throwable -> L36
                r3 = r9
                r3.m5349placeOuterCoordinatorMLgxB_4(r4, r6, r7, r8)     // Catch: java.lang.Throwable -> L36
                if (r2 == 0) goto L33
                boolean r2 = r9.onNodePlacedCalled     // Catch: java.lang.Throwable -> L36
                if (r2 != 0) goto L33
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r2 = r9.this$0     // Catch: java.lang.Throwable -> L36
                androidx.compose.ui.node.LayoutNode r2 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r2)     // Catch: java.lang.Throwable -> L36
                androidx.compose.ui.node.LayoutNode r2 = r2.getParent$ui_release()     // Catch: java.lang.Throwable -> L36
                if (r2 == 0) goto L33
                r3 = 0
                androidx.compose.ui.node.LayoutNode.requestRelayout$ui_release$default(r2, r1, r0, r3)     // Catch: java.lang.Throwable -> L36
            L33:
                r9.relayoutWithoutParentInProgress = r1
                return
            L36:
                r0 = move-exception
                r9.relayoutWithoutParentInProgress = r1
                throw r0
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public void requestLayout() {
                r4 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r4.this$0
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                r1 = 1
                r2 = 0
                r3 = 0
                androidx.compose.ui.node.LayoutNode.requestRelayout$ui_release$default(r0, r3, r1, r2)
                return
        }

        @Override // androidx.compose.ui.node.AlignmentLinesOwner
        public void requestMeasure() {
                r7 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r7.this$0
                androidx.compose.ui.node.LayoutNode r1 = androidx.compose.ui.node.LayoutNodeLayoutDelegate.access$getLayoutNode$p(r0)
                r5 = 7
                r6 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                androidx.compose.ui.node.LayoutNode.requestRemeasure$ui_release$default(r1, r2, r3, r4, r5, r6)
                return
        }

        public final void setChildDelegatesDirty$ui_release(boolean r1) {
                r0 = this;
                r0.childDelegatesDirty = r1
                return
        }

        public final void setDuringAlignmentLinesQuery$ui_release(boolean r1) {
                r0 = this;
                r0.duringAlignmentLinesQuery = r1
                return
        }

        public final void setMeasuredByParent$ui_release(androidx.compose.ui.node.LayoutNode.UsageByParent r1) {
                r0 = this;
                r0.measuredByParent = r1
                return
        }

        public void setPlaced$ui_release(boolean r1) {
                r0 = this;
                r0.isPlaced = r1
                return
        }

        public final void setPlacedByParent$ui_release(boolean r1) {
                r0 = this;
                r0.isPlacedByParent = r1
                return
        }

        @Override // androidx.compose.ui.node.MotionReferencePlacementDelegate
        public void setPlacedUnderMotionFrameOfReference(boolean r3) {
                r2 = this;
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r2.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                boolean r0 = r0.isPlacedUnderMotionFrameOfReference()
                if (r3 == r0) goto L18
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r2.this$0
                androidx.compose.ui.node.NodeCoordinator r1 = r1.getOuterCoordinator()
                r1.setPlacedUnderMotionFrameOfReference(r0)
                r0 = 1
                r2.needsCoordinatesUpdate = r0
            L18:
                r2.isPlacedUnderMotionFrameOfReference = r3
                return
        }

        public final boolean updateParentData() {
                r2 = this;
                java.lang.Object r0 = r2.getParentData()
                r1 = 0
                if (r0 != 0) goto L14
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r2.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                java.lang.Object r0 = r0.getParentData()
                if (r0 != 0) goto L14
                return r1
            L14:
                boolean r0 = r2.parentDataDirty
                if (r0 != 0) goto L19
                return r1
            L19:
                r2.parentDataDirty = r1
                androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r2.this$0
                androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator()
                java.lang.Object r0 = r0.getParentData()
                r2.parentData = r0
                r0 = 1
                return r0
        }
    }

    static {
            return
    }

    public LayoutNodeLayoutDelegate(androidx.compose.ui.node.LayoutNode r7) {
            r6 = this;
            r6.<init>()
            r6.layoutNode = r7
            androidx.compose.ui.node.LayoutNode$LayoutState r7 = androidx.compose.ui.node.LayoutNode.LayoutState.Idle
            r6.layoutState = r7
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r7 = new androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate
            r7.<init>(r6)
            r6.measurePassDelegate = r7
            r4 = 15
            r5 = 0
            r0 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r0, r1, r2, r3, r4, r5)
            r6.performMeasureConstraints = r0
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$performMeasureBlock$1 r7 = new androidx.compose.ui.node.LayoutNodeLayoutDelegate$performMeasureBlock$1
            r7.<init>(r6)
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            r6.performMeasureBlock = r7
            return
    }

    public static final /* synthetic */ androidx.compose.ui.node.LayoutNode access$getLayoutNode$p(androidx.compose.ui.node.LayoutNodeLayoutDelegate r0) {
            androidx.compose.ui.node.LayoutNode r0 = r0.layoutNode
            return r0
    }

    public static final /* synthetic */ boolean access$getLayoutPendingForAlignment$p(androidx.compose.ui.node.LayoutNodeLayoutDelegate r0) {
            boolean r0 = r0.layoutPendingForAlignment
            return r0
    }

    public static final /* synthetic */ boolean access$getLookaheadLayoutPendingForAlignment$p(androidx.compose.ui.node.LayoutNodeLayoutDelegate r0) {
            boolean r0 = r0.lookaheadLayoutPendingForAlignment
            return r0
    }

    public static final /* synthetic */ int access$getNextChildLookaheadPlaceOrder$p(androidx.compose.ui.node.LayoutNodeLayoutDelegate r0) {
            int r0 = r0.nextChildLookaheadPlaceOrder
            return r0
    }

    public static final /* synthetic */ int access$getNextChildPlaceOrder$p(androidx.compose.ui.node.LayoutNodeLayoutDelegate r0) {
            int r0 = r0.nextChildPlaceOrder
            return r0
    }

    public static final /* synthetic */ long access$getPerformMeasureConstraints$p(androidx.compose.ui.node.LayoutNodeLayoutDelegate r2) {
            long r0 = r2.performMeasureConstraints
            return r0
    }

    /* renamed from: access$performLookaheadMeasure-BRTryo0  reason: not valid java name */
    public static final /* synthetic */ void m5339access$performLookaheadMeasureBRTryo0(androidx.compose.ui.node.LayoutNodeLayoutDelegate r0, long r1) {
            r0.m5341performLookaheadMeasureBRTryo0(r1)
            return
    }

    /* renamed from: access$performMeasure-BRTryo0  reason: not valid java name */
    public static final /* synthetic */ void m5340access$performMeasureBRTryo0(androidx.compose.ui.node.LayoutNodeLayoutDelegate r0, long r1) {
            r0.m5342performMeasureBRTryo0(r1)
            return
    }

    public static final /* synthetic */ void access$setDetachedFromParentLookaheadPass$p(androidx.compose.ui.node.LayoutNodeLayoutDelegate r0, boolean r1) {
            r0.detachedFromParentLookaheadPass = r1
            return
    }

    public static final /* synthetic */ void access$setLayoutPending$p(androidx.compose.ui.node.LayoutNodeLayoutDelegate r0, boolean r1) {
            r0.layoutPending = r1
            return
    }

    public static final /* synthetic */ void access$setLayoutPendingForAlignment$p(androidx.compose.ui.node.LayoutNodeLayoutDelegate r0, boolean r1) {
            r0.layoutPendingForAlignment = r1
            return
    }

    public static final /* synthetic */ void access$setLayoutState$p(androidx.compose.ui.node.LayoutNodeLayoutDelegate r0, androidx.compose.ui.node.LayoutNode.LayoutState r1) {
            r0.layoutState = r1
            return
    }

    public static final /* synthetic */ void access$setLookaheadLayoutPending$p(androidx.compose.ui.node.LayoutNodeLayoutDelegate r0, boolean r1) {
            r0.lookaheadLayoutPending = r1
            return
    }

    public static final /* synthetic */ void access$setLookaheadLayoutPendingForAlignment$p(androidx.compose.ui.node.LayoutNodeLayoutDelegate r0, boolean r1) {
            r0.lookaheadLayoutPendingForAlignment = r1
            return
    }

    public static final /* synthetic */ void access$setNextChildLookaheadPlaceOrder$p(androidx.compose.ui.node.LayoutNodeLayoutDelegate r0, int r1) {
            r0.nextChildLookaheadPlaceOrder = r1
            return
    }

    public static final /* synthetic */ void access$setNextChildPlaceOrder$p(androidx.compose.ui.node.LayoutNodeLayoutDelegate r0, int r1) {
            r0.nextChildPlaceOrder = r1
            return
    }

    /* renamed from: performLookaheadMeasure-BRTryo0  reason: not valid java name */
    private final void m5341performLookaheadMeasureBRTryo0(long r8) {
            r7 = this;
            androidx.compose.ui.node.LayoutNode$LayoutState r0 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadMeasuring
            r7.layoutState = r0
            r0 = 0
            r7.lookaheadMeasurePending = r0
            androidx.compose.ui.node.LayoutNode r0 = r7.layoutNode
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r0)
            androidx.compose.ui.node.OwnerSnapshotObserver r1 = r0.getSnapshotObserver()
            androidx.compose.ui.node.LayoutNode r2 = r7.layoutNode
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$performLookaheadMeasure$1 r0 = new androidx.compose.ui.node.LayoutNodeLayoutDelegate$performLookaheadMeasure$1
            r0.<init>(r7, r8)
            r4 = r0
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r5 = 2
            r6 = 0
            r3 = 0
            androidx.compose.ui.node.OwnerSnapshotObserver.observeMeasureSnapshotReads$ui_release$default(r1, r2, r3, r4, r5, r6)
            r7.markLookaheadLayoutPending$ui_release()
            androidx.compose.ui.node.LayoutNode r8 = r7.layoutNode
            boolean r8 = androidx.compose.ui.node.LayoutNodeLayoutDelegateKt.isOutMostLookaheadRoot(r8)
            if (r8 == 0) goto L30
            r7.markLayoutPending$ui_release()
            goto L33
        L30:
            r7.markMeasurePending$ui_release()
        L33:
            androidx.compose.ui.node.LayoutNode$LayoutState r8 = androidx.compose.ui.node.LayoutNode.LayoutState.Idle
            r7.layoutState = r8
            return
    }

    /* renamed from: performMeasure-BRTryo0  reason: not valid java name */
    private final void m5342performMeasureBRTryo0(long r4) {
            r3 = this;
            androidx.compose.ui.node.LayoutNode$LayoutState r0 = r3.layoutState
            androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.Idle
            r2 = 0
            if (r0 != r1) goto L9
            r0 = 1
            goto La
        L9:
            r0 = r2
        La:
            if (r0 != 0) goto L11
            java.lang.String r0 = "layout state is not idle before measure starts"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L11:
            androidx.compose.ui.node.LayoutNode$LayoutState r0 = androidx.compose.ui.node.LayoutNode.LayoutState.Measuring
            r3.layoutState = r0
            r3.measurePending = r2
            r3.performMeasureConstraints = r4
            androidx.compose.ui.node.LayoutNode r4 = r3.layoutNode
            androidx.compose.ui.node.Owner r4 = androidx.compose.ui.node.LayoutNodeKt.requireOwner(r4)
            androidx.compose.ui.node.OwnerSnapshotObserver r4 = r4.getSnapshotObserver()
            androidx.compose.ui.node.LayoutNode r5 = r3.layoutNode
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r3.performMeasureBlock
            r4.observeMeasureSnapshotReads$ui_release(r5, r2, r0)
            androidx.compose.ui.node.LayoutNode$LayoutState r4 = r3.layoutState
            androidx.compose.ui.node.LayoutNode$LayoutState r5 = androidx.compose.ui.node.LayoutNode.LayoutState.Measuring
            if (r4 != r5) goto L37
            r3.markLayoutPending$ui_release()
            androidx.compose.ui.node.LayoutNode$LayoutState r4 = androidx.compose.ui.node.LayoutNode.LayoutState.Idle
            r3.layoutState = r4
        L37:
            return
    }

    public final void ensureLookaheadDelegateCreated$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r1.lookaheadPassDelegate
            if (r0 != 0) goto Lb
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = new androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate
            r0.<init>(r1)
            r1.lookaheadPassDelegate = r0
        Lb:
            return
    }

    public final androidx.compose.ui.node.AlignmentLinesOwner getAlignmentLinesOwner$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r1.measurePassDelegate
            androidx.compose.ui.node.AlignmentLinesOwner r0 = (androidx.compose.ui.node.AlignmentLinesOwner) r0
            return r0
    }

    public final int getChildrenAccessingCoordinatesDuringPlacement() {
            r1 = this;
            int r0 = r1.childrenAccessingCoordinatesDuringPlacement
            return r0
    }

    public final int getChildrenAccessingLookaheadCoordinatesDuringPlacement() {
            r1 = this;
            int r0 = r1.childrenAccessingLookaheadCoordinatesDuringPlacement
            return r0
    }

    public final boolean getCoordinatesAccessedDuringModifierPlacement() {
            r1 = this;
            boolean r0 = r1.coordinatesAccessedDuringModifierPlacement
            return r0
    }

    public final boolean getCoordinatesAccessedDuringPlacement() {
            r1 = this;
            boolean r0 = r1.coordinatesAccessedDuringPlacement
            return r0
    }

    public final boolean getDetachedFromParentLookaheadPass$ui_release() {
            r1 = this;
            boolean r0 = r1.detachedFromParentLookaheadPass
            return r0
    }

    public final int getHeight$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r1.measurePassDelegate
            int r0 = r0.getHeight()
            return r0
    }

    /* renamed from: getLastConstraints-DWUhwKw  reason: not valid java name */
    public final androidx.compose.ui.unit.Constraints m5343getLastConstraintsDWUhwKw() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r1.measurePassDelegate
            androidx.compose.ui.unit.Constraints r0 = r0.m5351getLastConstraintsDWUhwKw()
            return r0
    }

    /* renamed from: getLastLookaheadConstraints-DWUhwKw  reason: not valid java name */
    public final androidx.compose.ui.unit.Constraints m5344getLastLookaheadConstraintsDWUhwKw() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r1.lookaheadPassDelegate
            if (r0 == 0) goto L9
            androidx.compose.ui.unit.Constraints r0 = r0.m5346getLastConstraintsDWUhwKw()
            goto La
        L9:
            r0 = 0
        La:
            return r0
    }

    public final boolean getLayoutPending$ui_release() {
            r1 = this;
            boolean r0 = r1.layoutPending
            return r0
    }

    public final androidx.compose.ui.node.LayoutNode.LayoutState getLayoutState$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode$LayoutState r0 = r1.layoutState
            return r0
    }

    public final androidx.compose.ui.node.AlignmentLinesOwner getLookaheadAlignmentLinesOwner$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r1.lookaheadPassDelegate
            androidx.compose.ui.node.AlignmentLinesOwner r0 = (androidx.compose.ui.node.AlignmentLinesOwner) r0
            return r0
    }

    public final boolean getLookaheadCoordinatesAccessedDuringModifierPlacement() {
            r1 = this;
            boolean r0 = r1.lookaheadCoordinatesAccessedDuringModifierPlacement
            return r0
    }

    public final boolean getLookaheadCoordinatesAccessedDuringPlacement() {
            r1 = this;
            boolean r0 = r1.lookaheadCoordinatesAccessedDuringPlacement
            return r0
    }

    public final boolean getLookaheadLayoutPending$ui_release() {
            r1 = this;
            boolean r0 = r1.lookaheadLayoutPending
            return r0
    }

    public final boolean getLookaheadMeasurePending$ui_release() {
            r1 = this;
            boolean r0 = r1.lookaheadMeasurePending
            return r0
    }

    public final androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate getLookaheadPassDelegate$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r1.lookaheadPassDelegate
            return r0
    }

    public final androidx.compose.ui.node.LayoutNodeLayoutDelegate.MeasurePassDelegate getMeasurePassDelegate$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r1.measurePassDelegate
            return r0
    }

    public final boolean getMeasurePending$ui_release() {
            r1 = this;
            boolean r0 = r1.measurePending
            return r0
    }

    public final androidx.compose.ui.node.NodeCoordinator getOuterCoordinator() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.layoutNode
            androidx.compose.ui.node.NodeChain r0 = r0.getNodes$ui_release()
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator$ui_release()
            return r0
    }

    public final int getWidth$ui_release() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r1.measurePassDelegate
            int r0 = r0.getWidth()
            return r0
    }

    public final void invalidateParentData() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r1.measurePassDelegate
            r0.invalidateParentData()
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r1.lookaheadPassDelegate
            if (r0 == 0) goto Lc
            r0.invalidateParentData()
        Lc:
            return
    }

    public final void markChildrenDirty() {
            r2 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r2.measurePassDelegate
            r1 = 1
            r0.setChildDelegatesDirty$ui_release(r1)
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r2.lookaheadPassDelegate
            if (r0 == 0) goto Ld
            r0.setChildDelegatesDirty$ui_release(r1)
        Ld:
            return
    }

    public final void markLayoutPending$ui_release() {
            r1 = this;
            r0 = 1
            r1.layoutPending = r0
            r1.layoutPendingForAlignment = r0
            return
    }

    public final void markLookaheadLayoutPending$ui_release() {
            r1 = this;
            r0 = 1
            r1.lookaheadLayoutPending = r0
            r1.lookaheadLayoutPendingForAlignment = r0
            return
    }

    public final void markLookaheadMeasurePending$ui_release() {
            r1 = this;
            r0 = 1
            r1.lookaheadMeasurePending = r0
            return
    }

    public final void markMeasurePending$ui_release() {
            r1 = this;
            r0 = 1
            r1.measurePending = r0
            return
    }

    public final void onCoordinatesUsed() {
            r3 = this;
            androidx.compose.ui.node.LayoutNode r0 = r3.layoutNode
            androidx.compose.ui.node.LayoutNode$LayoutState r0 = r0.getLayoutState$ui_release()
            androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.LayingOut
            r2 = 1
            if (r0 == r1) goto Lf
            androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadLayingOut
            if (r0 != r1) goto L1e
        Lf:
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r1 = r3.measurePassDelegate
            boolean r1 = r1.getLayingOutChildren()
            if (r1 == 0) goto L1b
            r3.setCoordinatesAccessedDuringPlacement(r2)
            goto L1e
        L1b:
            r3.setCoordinatesAccessedDuringModifierPlacement(r2)
        L1e:
            androidx.compose.ui.node.LayoutNode$LayoutState r1 = androidx.compose.ui.node.LayoutNode.LayoutState.LookaheadLayingOut
            if (r0 != r1) goto L33
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r3.lookaheadPassDelegate
            if (r0 == 0) goto L30
            boolean r0 = r0.getLayingOutChildren()
            if (r0 != r2) goto L30
            r3.setLookaheadCoordinatesAccessedDuringPlacement(r2)
            goto L33
        L30:
            r3.setLookaheadCoordinatesAccessedDuringModifierPlacement(r2)
        L33:
            return
    }

    public final void resetAlignmentLines() {
            r1 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r1.measurePassDelegate
            androidx.compose.ui.node.AlignmentLines r0 = r0.getAlignmentLines()
            r0.reset$ui_release()
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r1.lookaheadPassDelegate
            if (r0 == 0) goto L16
            androidx.compose.ui.node.AlignmentLines r0 = r0.getAlignmentLines()
            if (r0 == 0) goto L16
            r0.reset$ui_release()
        L16:
            return
    }

    public final void setChildrenAccessingCoordinatesDuringPlacement(int r4) {
            r3 = this;
            int r0 = r3.childrenAccessingCoordinatesDuringPlacement
            r3.childrenAccessingCoordinatesDuringPlacement = r4
            r1 = 0
            r2 = 1
            if (r0 != 0) goto La
            r0 = r2
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r4 != 0) goto Le
            r1 = r2
        Le:
            if (r0 == r1) goto L30
            androidx.compose.ui.node.LayoutNode r0 = r3.layoutNode
            androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
            if (r0 == 0) goto L1d
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r0.getLayoutDelegate$ui_release()
            goto L1e
        L1d:
            r0 = 0
        L1e:
            if (r0 == 0) goto L30
            if (r4 != 0) goto L2a
            int r4 = r0.childrenAccessingCoordinatesDuringPlacement
            int r4 = r4 + (-1)
            r0.setChildrenAccessingCoordinatesDuringPlacement(r4)
            goto L30
        L2a:
            int r4 = r0.childrenAccessingCoordinatesDuringPlacement
            int r4 = r4 + r2
            r0.setChildrenAccessingCoordinatesDuringPlacement(r4)
        L30:
            return
    }

    public final void setChildrenAccessingLookaheadCoordinatesDuringPlacement(int r4) {
            r3 = this;
            int r0 = r3.childrenAccessingLookaheadCoordinatesDuringPlacement
            r3.childrenAccessingLookaheadCoordinatesDuringPlacement = r4
            r1 = 0
            r2 = 1
            if (r0 != 0) goto La
            r0 = r2
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r4 != 0) goto Le
            r1 = r2
        Le:
            if (r0 == r1) goto L30
            androidx.compose.ui.node.LayoutNode r0 = r3.layoutNode
            androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
            if (r0 == 0) goto L1d
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r0 = r0.getLayoutDelegate$ui_release()
            goto L1e
        L1d:
            r0 = 0
        L1e:
            if (r0 == 0) goto L30
            if (r4 != 0) goto L2a
            int r4 = r0.childrenAccessingLookaheadCoordinatesDuringPlacement
            int r4 = r4 + (-1)
            r0.setChildrenAccessingLookaheadCoordinatesDuringPlacement(r4)
            goto L30
        L2a:
            int r4 = r0.childrenAccessingLookaheadCoordinatesDuringPlacement
            int r4 = r4 + r2
            r0.setChildrenAccessingLookaheadCoordinatesDuringPlacement(r4)
        L30:
            return
    }

    public final void setCoordinatesAccessedDuringModifierPlacement(boolean r2) {
            r1 = this;
            boolean r0 = r1.coordinatesAccessedDuringModifierPlacement
            if (r0 == r2) goto L21
            r1.coordinatesAccessedDuringModifierPlacement = r2
            if (r2 == 0) goto L14
            boolean r0 = r1.coordinatesAccessedDuringPlacement
            if (r0 != 0) goto L14
            int r2 = r1.childrenAccessingCoordinatesDuringPlacement
            int r2 = r2 + 1
            r1.setChildrenAccessingCoordinatesDuringPlacement(r2)
            goto L21
        L14:
            if (r2 != 0) goto L21
            boolean r2 = r1.coordinatesAccessedDuringPlacement
            if (r2 != 0) goto L21
            int r2 = r1.childrenAccessingCoordinatesDuringPlacement
            int r2 = r2 + (-1)
            r1.setChildrenAccessingCoordinatesDuringPlacement(r2)
        L21:
            return
    }

    public final void setCoordinatesAccessedDuringPlacement(boolean r2) {
            r1 = this;
            boolean r0 = r1.coordinatesAccessedDuringPlacement
            if (r0 == r2) goto L21
            r1.coordinatesAccessedDuringPlacement = r2
            if (r2 == 0) goto L14
            boolean r0 = r1.coordinatesAccessedDuringModifierPlacement
            if (r0 != 0) goto L14
            int r2 = r1.childrenAccessingCoordinatesDuringPlacement
            int r2 = r2 + 1
            r1.setChildrenAccessingCoordinatesDuringPlacement(r2)
            goto L21
        L14:
            if (r2 != 0) goto L21
            boolean r2 = r1.coordinatesAccessedDuringModifierPlacement
            if (r2 != 0) goto L21
            int r2 = r1.childrenAccessingCoordinatesDuringPlacement
            int r2 = r2 + (-1)
            r1.setChildrenAccessingCoordinatesDuringPlacement(r2)
        L21:
            return
    }

    public final void setLookaheadCoordinatesAccessedDuringModifierPlacement(boolean r2) {
            r1 = this;
            boolean r0 = r1.lookaheadCoordinatesAccessedDuringModifierPlacement
            if (r0 == r2) goto L21
            r1.lookaheadCoordinatesAccessedDuringModifierPlacement = r2
            if (r2 == 0) goto L14
            boolean r0 = r1.lookaheadCoordinatesAccessedDuringPlacement
            if (r0 != 0) goto L14
            int r2 = r1.childrenAccessingLookaheadCoordinatesDuringPlacement
            int r2 = r2 + 1
            r1.setChildrenAccessingLookaheadCoordinatesDuringPlacement(r2)
            goto L21
        L14:
            if (r2 != 0) goto L21
            boolean r2 = r1.lookaheadCoordinatesAccessedDuringPlacement
            if (r2 != 0) goto L21
            int r2 = r1.childrenAccessingLookaheadCoordinatesDuringPlacement
            int r2 = r2 + (-1)
            r1.setChildrenAccessingLookaheadCoordinatesDuringPlacement(r2)
        L21:
            return
    }

    public final void setLookaheadCoordinatesAccessedDuringPlacement(boolean r2) {
            r1 = this;
            boolean r0 = r1.lookaheadCoordinatesAccessedDuringPlacement
            if (r0 == r2) goto L21
            r1.lookaheadCoordinatesAccessedDuringPlacement = r2
            if (r2 == 0) goto L14
            boolean r0 = r1.lookaheadCoordinatesAccessedDuringModifierPlacement
            if (r0 != 0) goto L14
            int r2 = r1.childrenAccessingLookaheadCoordinatesDuringPlacement
            int r2 = r2 + 1
            r1.setChildrenAccessingLookaheadCoordinatesDuringPlacement(r2)
            goto L21
        L14:
            if (r2 != 0) goto L21
            boolean r2 = r1.lookaheadCoordinatesAccessedDuringModifierPlacement
            if (r2 != 0) goto L21
            int r2 = r1.childrenAccessingLookaheadCoordinatesDuringPlacement
            int r2 = r2 + (-1)
            r1.setChildrenAccessingLookaheadCoordinatesDuringPlacement(r2)
        L21:
            return
    }

    public final void updateParentData() {
            r7 = this;
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$MeasurePassDelegate r0 = r7.measurePassDelegate
            boolean r0 = r0.updateParentData()
            if (r0 == 0) goto L18
            androidx.compose.ui.node.LayoutNode r0 = r7.layoutNode
            androidx.compose.ui.node.LayoutNode r1 = r0.getParent$ui_release()
            if (r1 == 0) goto L18
            r5 = 7
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            androidx.compose.ui.node.LayoutNode.requestRemeasure$ui_release$default(r1, r2, r3, r4, r5, r6)
        L18:
            androidx.compose.ui.node.LayoutNodeLayoutDelegate$LookaheadPassDelegate r0 = r7.lookaheadPassDelegate
            if (r0 == 0) goto L4c
            boolean r0 = r0.updateParentData()
            r1 = 1
            if (r0 != r1) goto L4c
            androidx.compose.ui.node.LayoutNode r0 = r7.layoutNode
            boolean r0 = androidx.compose.ui.node.LayoutNodeLayoutDelegateKt.isOutMostLookaheadRoot(r0)
            if (r0 == 0) goto L3c
            androidx.compose.ui.node.LayoutNode r0 = r7.layoutNode
            androidx.compose.ui.node.LayoutNode r1 = r0.getParent$ui_release()
            if (r1 == 0) goto L4c
            r5 = 7
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            androidx.compose.ui.node.LayoutNode.requestRemeasure$ui_release$default(r1, r2, r3, r4, r5, r6)
            goto L4c
        L3c:
            androidx.compose.ui.node.LayoutNode r0 = r7.layoutNode
            androidx.compose.ui.node.LayoutNode r1 = r0.getParent$ui_release()
            if (r1 == 0) goto L4c
            r5 = 7
            r6 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            androidx.compose.ui.node.LayoutNode.requestLookaheadRemeasure$ui_release$default(r1, r2, r3, r4, r5, r6)
        L4c:
            return
    }
}
