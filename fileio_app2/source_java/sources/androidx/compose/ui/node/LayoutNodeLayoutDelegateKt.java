package androidx.compose.ui.node;
/* compiled from: LayoutNodeLayoutDelegate.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0002\u001a\u00020\u0003*\u00020\u0004H\u0000\u001a9\u0010\u0005\u001a\u00020\u0006\"\b\b\u0000\u0010\u0007*\u00020\b*\u00020\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00070\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00070\fH\u0082\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"MeasuredTwiceErrorMessage", "", "isOutMostLookaheadRoot", "", "Landroidx/compose/ui/node/LayoutNode;", "updateChildMeasurables", "", "T", "Landroidx/compose/ui/layout/Measurable;", "destination", "Landroidx/compose/runtime/collection/MutableVector;", "transform", "Lkotlin/Function1;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutNodeLayoutDelegateKt {
    private static final java.lang.String MeasuredTwiceErrorMessage = "measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()";

    public static final boolean isOutMostLookaheadRoot(androidx.compose.ui.node.LayoutNode r1) {
            androidx.compose.ui.node.LayoutNode r0 = r1.getLookaheadRoot$ui_release()
            if (r0 == 0) goto L20
            androidx.compose.ui.node.LayoutNode r0 = r1.getParent$ui_release()
            if (r0 == 0) goto L11
            androidx.compose.ui.node.LayoutNode r0 = r0.getLookaheadRoot$ui_release()
            goto L12
        L11:
            r0 = 0
        L12:
            if (r0 == 0) goto L1e
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r1.getLayoutDelegate$ui_release()
            boolean r1 = r1.getDetachedFromParentLookaheadPass$ui_release()
            if (r1 == 0) goto L20
        L1e:
            r1 = 1
            goto L21
        L20:
            r1 = 0
        L21:
            return r1
    }

    private static final <T extends androidx.compose.ui.layout.Measurable> void updateChildMeasurables(androidx.compose.ui.node.LayoutNode r5, androidx.compose.runtime.collection.MutableVector<T> r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.node.LayoutNode, ? extends T> r7) {
            androidx.compose.runtime.collection.MutableVector r0 = r5.get_children$ui_release()
            int r1 = r0.getSize()
            if (r1 <= 0) goto L2c
            java.lang.Object[] r0 = r0.getContent()
            r2 = 0
        Lf:
            r3 = r0[r2]
            androidx.compose.ui.node.LayoutNode r3 = (androidx.compose.ui.node.LayoutNode) r3
            int r4 = r6.getSize()
            if (r4 > r2) goto L21
            java.lang.Object r3 = r7.invoke(r3)
            r6.add(r3)
            goto L28
        L21:
            java.lang.Object r3 = r7.invoke(r3)
            r6.set(r2, r3)
        L28:
            int r2 = r2 + 1
            if (r2 < r1) goto Lf
        L2c:
            java.util.List r5 = r5.getChildren$ui_release()
            int r5 = r5.size()
            int r7 = r6.getSize()
            r6.removeRange(r5, r7)
            return
    }
}
