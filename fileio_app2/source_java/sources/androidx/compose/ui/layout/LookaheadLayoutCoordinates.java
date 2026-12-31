package androidx.compose.ui.layout;
/* compiled from: LookaheadLayoutCoordinates.kt */
@kotlin.Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0011\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001bH\u0096\u0002J\u0018\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00012\u0006\u0010'\u001a\u00020\nH\u0016J\"\u0010(\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b*\u0010+J*\u0010(\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u00012\u0006\u0010)\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u001a\u0010/\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b1\u00102J\u001a\u00103\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b4\u00102J\u001a\u00105\u001a\u00020\u00112\u0006\u00100\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b6\u00102J\u001a\u00107\u001a\u00020\u00112\u0006\u00108\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b9\u00102J\"\u0010:\u001a\u00020;2\u0006\u0010&\u001a\u00020\u00012\u0006\u0010<\u001a\u00020=H\u0016ø\u0001\u0000¢\u0006\u0004\b>\u0010?J\u001a\u0010@\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0016ø\u0001\u0000¢\u0006\u0004\bA\u0010BJ\u001a\u0010C\u001a\u00020\u00112\u0006\u0010D\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\bE\u00102R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u00118BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001f8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b \u0010\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006F"}, d2 = {"Landroidx/compose/ui/layout/LookaheadLayoutCoordinates;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "lookaheadDelegate", "Landroidx/compose/ui/node/LookaheadDelegate;", "(Landroidx/compose/ui/node/LookaheadDelegate;)V", "coordinator", "Landroidx/compose/ui/node/NodeCoordinator;", "getCoordinator", "()Landroidx/compose/ui/node/NodeCoordinator;", "introducesMotionFrameOfReference", "", "getIntroducesMotionFrameOfReference", "()Z", "isAttached", "getLookaheadDelegate", "()Landroidx/compose/ui/node/LookaheadDelegate;", "lookaheadOffset", "Landroidx/compose/ui/geometry/Offset;", "getLookaheadOffset-F1C5BW0", "()J", "parentCoordinates", "getParentCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "parentLayoutCoordinates", "getParentLayoutCoordinates", "providedAlignmentLines", "", "Landroidx/compose/ui/layout/AlignmentLine;", "getProvidedAlignmentLines", "()Ljava/util/Set;", "size", "Landroidx/compose/ui/unit/IntSize;", "getSize-YbymL2g", "get", "", "alignmentLine", "localBoundingBoxOf", "Landroidx/compose/ui/geometry/Rect;", "sourceCoordinates", "clipBounds", "localPositionOf", "relativeToSource", "localPositionOf-R5De75A", "(Landroidx/compose/ui/layout/LayoutCoordinates;J)J", "includeMotionFrameOfReference", "localPositionOf-S_NoaFU", "(Landroidx/compose/ui/layout/LayoutCoordinates;JZ)J", "localToRoot", "relativeToLocal", "localToRoot-MK-Hz9U", "(J)J", "localToScreen", "localToScreen-MK-Hz9U", "localToWindow", "localToWindow-MK-Hz9U", "screenToLocal", "relativeToScreen", "screenToLocal-MK-Hz9U", "transformFrom", "", "matrix", "Landroidx/compose/ui/graphics/Matrix;", "transformFrom-EL8BTi8", "(Landroidx/compose/ui/layout/LayoutCoordinates;[F)V", "transformToScreen", "transformToScreen-58bKbWc", "([F)V", "windowToLocal", "relativeToWindow", "windowToLocal-MK-Hz9U", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LookaheadLayoutCoordinates implements androidx.compose.ui.layout.LayoutCoordinates {
    public static final int $stable = 0;
    private final androidx.compose.ui.node.LookaheadDelegate lookaheadDelegate;

    static {
            return
    }

    public LookaheadLayoutCoordinates(androidx.compose.ui.node.LookaheadDelegate r1) {
            r0 = this;
            r0.<init>()
            r0.lookaheadDelegate = r1
            return
    }

    /* renamed from: getLookaheadOffset-F1C5BW0  reason: not valid java name */
    private final long m5202getLookaheadOffsetF1C5BW0() {
            r6 = this;
            androidx.compose.ui.node.LookaheadDelegate r0 = r6.lookaheadDelegate
            androidx.compose.ui.node.LookaheadDelegate r0 = androidx.compose.ui.layout.LookaheadLayoutCoordinatesKt.getRootLookaheadDelegate(r0)
            androidx.compose.ui.layout.LayoutCoordinates r1 = r0.getCoordinates()
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3615getZeroF1C5BW0()
            long r1 = r6.mo5184localPositionOfR5De75A(r1, r2)
            androidx.compose.ui.node.NodeCoordinator r3 = r6.getCoordinator()
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getCoordinator()
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            androidx.compose.ui.geometry.Offset$Companion r4 = androidx.compose.ui.geometry.Offset.Companion
            long r4 = r4.m3615getZeroF1C5BW0()
            long r3 = r3.mo5184localPositionOfR5De75A(r0, r4)
            long r0 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r1, r3)
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public int get(androidx.compose.ui.layout.AlignmentLine r2) {
            r1 = this;
            androidx.compose.ui.node.LookaheadDelegate r0 = r1.lookaheadDelegate
            int r2 = r0.get(r2)
            return r2
    }

    public final androidx.compose.ui.node.NodeCoordinator getCoordinator() {
            r1 = this;
            androidx.compose.ui.node.LookaheadDelegate r0 = r1.lookaheadDelegate
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getCoordinator()
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public boolean getIntroducesMotionFrameOfReference() {
            r1 = this;
            androidx.compose.ui.node.LookaheadDelegate r0 = r1.lookaheadDelegate
            boolean r0 = r0.isPlacedUnderMotionFrameOfReference()
            return r0
    }

    public final androidx.compose.ui.node.LookaheadDelegate getLookaheadDelegate() {
            r1 = this;
            androidx.compose.ui.node.LookaheadDelegate r0 = r1.lookaheadDelegate
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public androidx.compose.ui.layout.LayoutCoordinates getParentCoordinates() {
            r1 = this;
            boolean r0 = r1.isAttached()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "LayoutCoordinate operations are only valid when isAttached is true"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lb:
            androidx.compose.ui.node.NodeCoordinator r0 = r1.getCoordinator()
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getWrappedBy$ui_release()
            if (r0 == 0) goto L20
            androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
            if (r0 == 0) goto L20
            androidx.compose.ui.layout.LayoutCoordinates r0 = r0.getCoordinates()
            goto L21
        L20:
            r0 = 0
        L21:
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public androidx.compose.ui.layout.LayoutCoordinates getParentLayoutCoordinates() {
            r2 = this;
            boolean r0 = r2.isAttached()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "LayoutCoordinate operations are only valid when isAttached is true"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lb:
            androidx.compose.ui.node.NodeCoordinator r0 = r2.getCoordinator()
            androidx.compose.ui.node.LayoutNode r0 = r0.getLayoutNode()
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getOuterCoordinator$ui_release()
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getWrappedBy$ui_release()
            r1 = 0
            if (r0 == 0) goto L29
            androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
            if (r0 == 0) goto L29
            androidx.compose.ui.layout.LayoutCoordinates r0 = r0.getCoordinates()
            r1 = r0
        L29:
            return r1
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public java.util.Set<androidx.compose.ui.layout.AlignmentLine> getProvidedAlignmentLines() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.getCoordinator()
            java.util.Set r0 = r0.getProvidedAlignmentLines()
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: getSize-YbymL2g */
    public long mo5183getSizeYbymL2g() {
            r2 = this;
            androidx.compose.ui.node.LookaheadDelegate r0 = r2.lookaheadDelegate
            int r1 = r0.getWidth()
            int r0 = r0.getHeight()
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r1, r0)
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public boolean isAttached() {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.getCoordinator()
            boolean r0 = r0.isAttached()
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    public androidx.compose.ui.geometry.Rect localBoundingBoxOf(androidx.compose.ui.layout.LayoutCoordinates r2, boolean r3) {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.getCoordinator()
            androidx.compose.ui.geometry.Rect r2 = r0.localBoundingBoxOf(r2, r3)
            return r2
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localPositionOf-R5De75A */
    public long mo5184localPositionOfR5De75A(androidx.compose.ui.layout.LayoutCoordinates r2, long r3) {
            r1 = this;
            r0 = 1
            long r2 = r1.mo5185localPositionOfS_NoaFU(r2, r3, r0)
            return r2
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localPositionOf-S_NoaFU */
    public long mo5185localPositionOfS_NoaFU(androidx.compose.ui.layout.LayoutCoordinates r6, long r7, boolean r9) {
            r5 = this;
            boolean r0 = r6 instanceof androidx.compose.ui.layout.LookaheadLayoutCoordinates
            if (r0 == 0) goto La9
            androidx.compose.ui.layout.LookaheadLayoutCoordinates r6 = (androidx.compose.ui.layout.LookaheadLayoutCoordinates) r6
            androidx.compose.ui.node.LookaheadDelegate r6 = r6.lookaheadDelegate
            androidx.compose.ui.node.NodeCoordinator r0 = r6.getCoordinator()
            r0.onCoordinatesUsed$ui_release()
            androidx.compose.ui.node.NodeCoordinator r0 = r5.getCoordinator()
            androidx.compose.ui.node.NodeCoordinator r1 = r6.getCoordinator()
            androidx.compose.ui.node.NodeCoordinator r0 = r0.findCommonAncestor$ui_release(r1)
            androidx.compose.ui.node.LookaheadDelegate r0 = r0.getLookaheadDelegate()
            if (r0 == 0) goto L4a
            r1 = r9 ^ 1
            long r1 = r6.m5360positionIniSbpLlY$ui_release(r0, r1)
            long r6 = androidx.compose.ui.unit.IntOffsetKt.m6443roundk4lQ0M(r7)
            long r6 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r1, r6)
            androidx.compose.ui.node.LookaheadDelegate r8 = r5.lookaheadDelegate
            r9 = r9 ^ 1
            long r8 = r8.m5360positionIniSbpLlY$ui_release(r0, r9)
            long r6 = androidx.compose.ui.unit.IntOffset.m6430minusqkQi6aY(r6, r8)
            int r8 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r6)
            float r8 = (float) r8
            int r6 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r6)
            float r6 = (float) r6
            long r6 = androidx.compose.ui.geometry.OffsetKt.Offset(r8, r6)
            goto La8
        L4a:
            androidx.compose.ui.node.LookaheadDelegate r0 = androidx.compose.ui.layout.LookaheadLayoutCoordinatesKt.getRootLookaheadDelegate(r6)
            r1 = r9 ^ 1
            long r1 = r6.m5360positionIniSbpLlY$ui_release(r0, r1)
            long r3 = r0.mo5353getPositionnOccac()
            long r1 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r1, r3)
            long r6 = androidx.compose.ui.unit.IntOffsetKt.m6443roundk4lQ0M(r7)
            long r6 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r1, r6)
            androidx.compose.ui.node.LookaheadDelegate r8 = r5.lookaheadDelegate
            androidx.compose.ui.node.LookaheadDelegate r8 = androidx.compose.ui.layout.LookaheadLayoutCoordinatesKt.getRootLookaheadDelegate(r8)
            androidx.compose.ui.node.LookaheadDelegate r1 = r5.lookaheadDelegate
            r2 = r9 ^ 1
            long r1 = r1.m5360positionIniSbpLlY$ui_release(r8, r2)
            long r3 = r8.mo5353getPositionnOccac()
            long r1 = androidx.compose.ui.unit.IntOffset.m6431plusqkQi6aY(r1, r3)
            long r6 = androidx.compose.ui.unit.IntOffset.m6430minusqkQi6aY(r6, r1)
            int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r6)
            float r1 = (float) r1
            int r6 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r6)
            float r6 = (float) r6
            long r6 = androidx.compose.ui.geometry.OffsetKt.Offset(r1, r6)
            androidx.compose.ui.node.NodeCoordinator r8 = r8.getCoordinator()
            androidx.compose.ui.node.NodeCoordinator r8 = r8.getWrappedBy$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getCoordinator()
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getWrappedBy$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            long r6 = r8.mo5185localPositionOfS_NoaFU(r0, r6, r9)
        La8:
            return r6
        La9:
            androidx.compose.ui.node.LookaheadDelegate r0 = r5.lookaheadDelegate
            androidx.compose.ui.node.LookaheadDelegate r0 = androidx.compose.ui.layout.LookaheadLayoutCoordinatesKt.getRootLookaheadDelegate(r0)
            androidx.compose.ui.layout.LookaheadLayoutCoordinates r1 = r0.getLookaheadLayoutCoordinates()
            androidx.compose.ui.layout.LayoutCoordinates r1 = (androidx.compose.ui.layout.LayoutCoordinates) r1
            long r7 = r5.mo5185localPositionOfS_NoaFU(r1, r7, r9)
            androidx.compose.ui.node.NodeCoordinator r0 = r0.getCoordinator()
            androidx.compose.ui.layout.LayoutCoordinates r0 = r0.getCoordinates()
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
            long r0 = r0.mo5185localPositionOfS_NoaFU(r6, r1, r9)
            long r6 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r7, r0)
            return r6
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localToRoot-MK-Hz9U */
    public long mo5186localToRootMKHz9U(long r4) {
            r3 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r3.getCoordinator()
            long r1 = r3.m5202getLookaheadOffsetF1C5BW0()
            long r4 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r4, r1)
            long r4 = r0.mo5186localToRootMKHz9U(r4)
            return r4
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localToScreen-MK-Hz9U */
    public long mo5187localToScreenMKHz9U(long r4) {
            r3 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r3.getCoordinator()
            long r1 = r3.m5202getLookaheadOffsetF1C5BW0()
            long r4 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r4, r1)
            long r4 = r0.mo5187localToScreenMKHz9U(r4)
            return r4
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: localToWindow-MK-Hz9U */
    public long mo5188localToWindowMKHz9U(long r4) {
            r3 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r3.getCoordinator()
            long r1 = r3.m5202getLookaheadOffsetF1C5BW0()
            long r4 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r4, r1)
            long r4 = r0.mo5188localToWindowMKHz9U(r4)
            return r4
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: screenToLocal-MK-Hz9U */
    public long mo5189screenToLocalMKHz9U(long r3) {
            r2 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r2.getCoordinator()
            long r3 = r0.mo5189screenToLocalMKHz9U(r3)
            long r0 = r2.m5202getLookaheadOffsetF1C5BW0()
            long r3 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r3, r0)
            return r3
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: transformFrom-EL8BTi8 */
    public void mo5190transformFromEL8BTi8(androidx.compose.ui.layout.LayoutCoordinates r2, float[] r3) {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.getCoordinator()
            r0.mo5190transformFromEL8BTi8(r2, r3)
            return
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: transformToScreen-58bKbWc */
    public void mo5191transformToScreen58bKbWc(float[] r2) {
            r1 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r1.getCoordinator()
            r0.mo5191transformToScreen58bKbWc(r2)
            return
    }

    @Override // androidx.compose.ui.layout.LayoutCoordinates
    /* renamed from: windowToLocal-MK-Hz9U */
    public long mo5192windowToLocalMKHz9U(long r3) {
            r2 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r2.getCoordinator()
            long r3 = r0.mo5192windowToLocalMKHz9U(r3)
            long r0 = r2.m5202getLookaheadOffsetF1C5BW0()
            long r3 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r3, r0)
            return r3
    }
}
