package androidx.compose.foundation;
/* compiled from: RectListNode.android.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b \u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0002\u0010\u0007J\u0018\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0006H\u0002J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0014H&J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0005H\u0016J\u0012\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\tH\u0002J\u0016\u0010\u001b\u001a\u00020\u00162\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u0014H&R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R(\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\u0007R\u0014\u0010\r\u001a\u00020\u000e8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/RectListNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "rect", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/geometry/Rect;", "(Lkotlin/jvm/functions/Function1;)V", "androidRect", "Landroid/graphics/Rect;", "getRect", "()Lkotlin/jvm/functions/Function1;", "setRect", "view", "Landroid/view/View;", "getView", "()Landroid/view/View;", "calcBounds", "layoutCoordinates", "currentRects", "Landroidx/compose/runtime/collection/MutableVector;", "onDetach", "", "onGloballyPositioned", "coordinates", "replaceRect", "newRect", "updateRects", "rects", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class RectListNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.GlobalPositionAwareModifierNode {
    public static final int $stable = 8;
    private android.graphics.Rect androidRect;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.geometry.Rect> rect;

    static {
            return
    }

    public RectListNode(kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.geometry.Rect> r1) {
            r0 = this;
            r0.<init>()
            r0.rect = r1
            return
    }

    private final android.graphics.Rect calcBounds(androidx.compose.ui.layout.LayoutCoordinates r19, androidx.compose.ui.geometry.Rect r20) {
            r18 = this;
            r0 = r19
            androidx.compose.ui.layout.LayoutCoordinates r1 = androidx.compose.ui.layout.LayoutCoordinatesKt.findRootCoordinates(r19)
            long r2 = r20.m3634getTopLeftF1C5BW0()
            long r2 = r1.mo5184localPositionOfR5De75A(r0, r2)
            long r4 = r20.m3635getTopRightF1C5BW0()
            long r4 = r1.mo5184localPositionOfR5De75A(r0, r4)
            long r6 = r20.m3627getBottomLeftF1C5BW0()
            long r6 = r1.mo5184localPositionOfR5De75A(r0, r6)
            long r8 = r20.m3628getBottomRightF1C5BW0()
            long r0 = r1.mo5184localPositionOfR5De75A(r0, r8)
            float r8 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            float r9 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            float r10 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
            float r11 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            r12 = 3
            float[] r13 = new float[r12]
            r14 = 0
            r13[r14] = r9
            r9 = 1
            r13[r9] = r10
            r10 = 2
            r13[r10] = r11
            float r8 = kotlin.comparisons.ComparisonsKt.minOf(r8, r13)
            float r11 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            float r13 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            float r15 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r6)
            float r16 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            float[] r10 = new float[r12]
            r10[r14] = r13
            r10[r9] = r15
            r13 = 2
            r10[r13] = r16
            float r10 = kotlin.comparisons.ComparisonsKt.minOf(r11, r10)
            float r11 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r2)
            float r15 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            float r16 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
            float r17 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            float[] r13 = new float[r12]
            r13[r14] = r15
            r13[r9] = r16
            r15 = 2
            r13[r15] = r17
            float r11 = kotlin.comparisons.ComparisonsKt.maxOf(r11, r13)
            float r2 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r6)
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            float[] r1 = new float[r12]
            r1[r14] = r3
            r1[r9] = r4
            r1[r15] = r0
            float r0 = kotlin.comparisons.ComparisonsKt.maxOf(r2, r1)
            android.graphics.Rect r1 = new android.graphics.Rect
            int r2 = kotlin.math.MathKt.roundToInt(r8)
            int r3 = kotlin.math.MathKt.roundToInt(r10)
            int r4 = kotlin.math.MathKt.roundToInt(r11)
            int r0 = kotlin.math.MathKt.roundToInt(r0)
            r1.<init>(r2, r3, r4, r0)
            return r1
    }

    private final void replaceRect(android.graphics.Rect r3) {
            r2 = this;
            androidx.compose.runtime.collection.MutableVector r0 = r2.currentRects()
            android.graphics.Rect r1 = r2.androidRect
            if (r1 == 0) goto Lb
            r0.remove(r1)
        Lb:
            if (r3 == 0) goto L16
            boolean r1 = r3.isEmpty()
            if (r1 != 0) goto L16
            r0.add(r3)
        L16:
            r2.updateRects(r0)
            r2.androidRect = r3
            return
    }

    public abstract androidx.compose.runtime.collection.MutableVector<android.graphics.Rect> currentRects();

    public kotlin.jvm.functions.Function1<androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.geometry.Rect> getRect() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.geometry.Rect> r0 = r1.rect
            return r0
    }

    protected final android.view.View getView() {
            r1 = this;
            r0 = r1
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            android.view.View r0 = androidx.compose.ui.node.DelegatableNode_androidKt.requireView(r0)
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r1 = this;
            super.onDetach()
            r0 = 0
            r1.replaceRect(r0)
            return
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public void onGloballyPositioned(androidx.compose.ui.layout.LayoutCoordinates r5) {
            r4 = this;
            kotlin.jvm.functions.Function1 r0 = r4.getRect()
            if (r0 != 0) goto L30
            androidx.compose.ui.geometry.Rect r5 = androidx.compose.ui.layout.LayoutCoordinatesKt.boundsInRoot(r5)
            android.graphics.Rect r0 = new android.graphics.Rect
            float r1 = r5.getLeft()
            int r1 = kotlin.math.MathKt.roundToInt(r1)
            float r2 = r5.getTop()
            int r2 = kotlin.math.MathKt.roundToInt(r2)
            float r3 = r5.getRight()
            int r3 = kotlin.math.MathKt.roundToInt(r3)
            float r5 = r5.getBottom()
            int r5 = kotlin.math.MathKt.roundToInt(r5)
            r0.<init>(r1, r2, r3, r5)
            goto L41
        L30:
            kotlin.jvm.functions.Function1 r0 = r4.getRect()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.invoke(r5)
            androidx.compose.ui.geometry.Rect r0 = (androidx.compose.ui.geometry.Rect) r0
            android.graphics.Rect r0 = r4.calcBounds(r5, r0)
        L41:
            r4.replaceRect(r0)
            return
    }

    public void setRect(kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.LayoutCoordinates, androidx.compose.ui.geometry.Rect> r1) {
            r0 = this;
            r0.rect = r1
            return
    }

    public abstract void updateRects(androidx.compose.runtime.collection.MutableVector<android.graphics.Rect> r1);
}
