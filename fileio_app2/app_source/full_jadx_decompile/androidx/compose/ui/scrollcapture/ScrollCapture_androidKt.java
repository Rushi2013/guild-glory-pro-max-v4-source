package androidx.compose.ui.scrollcapture;
/* compiled from: ScrollCapture.android.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u001a.\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00130\u0018H\u0002\u001a\u0012\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b*\u00020\u0002H\u0002\u001a!\u0010\u001c\u001a\u00020\u0013*\u00020\u00022\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0018H\u0082\b\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u001e\u0010\u0005\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0005\u0010\u0004\"E\u0010\b\u001a/\b\u0001\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"canScrollVertically", "", "Landroidx/compose/ui/semantics/SemanticsNode;", "getCanScrollVertically", "(Landroidx/compose/ui/semantics/SemanticsNode;)Z", "isVisible", "isVisible$annotations", "(Landroidx/compose/ui/semantics/SemanticsNode;)V", "scrollCaptureScrollByAction", "Lkotlin/Function2;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ParameterName;", "name", "offset", "Lkotlin/coroutines/Continuation;", "", "getScrollCaptureScrollByAction", "(Landroidx/compose/ui/semantics/SemanticsNode;)Lkotlin/jvm/functions/Function2;", "visitScrollCaptureCandidates", "", "fromNode", "depth", "", "onCandidate", "Lkotlin/Function1;", "Landroidx/compose/ui/scrollcapture/ScrollCaptureCandidate;", "getChildrenForSearch", "", "visitDescendants", "onNode", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ScrollCapture_androidKt {
    private static final boolean getCanScrollVertically(androidx.compose.ui.semantics.SemanticsNode r2) {
            kotlin.jvm.functions.Function2 r0 = getScrollCaptureScrollByAction(r2)
            androidx.compose.ui.semantics.SemanticsConfiguration r2 = r2.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r1 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r1 = r1.getVerticalScrollAxisRange()
            java.lang.Object r2 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r2, r1)
            androidx.compose.ui.semantics.ScrollAxisRange r2 = (androidx.compose.ui.semantics.ScrollAxisRange) r2
            if (r0 == 0) goto L2d
            if (r2 == 0) goto L2d
            kotlin.jvm.functions.Function0 r2 = r2.getMaxValue()
            java.lang.Object r2 = r2.invoke()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            r0 = 0
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 <= 0) goto L2d
            r2 = 1
            goto L2e
        L2d:
            r2 = 0
        L2e:
            return r2
    }

    private static final java.util.List<androidx.compose.ui.semantics.SemanticsNode> getChildrenForSearch(androidx.compose.ui.semantics.SemanticsNode r1) {
            r0 = 0
            java.util.List r1 = r1.getChildren$ui_release(r0, r0, r0)
            return r1
    }

    public static final kotlin.jvm.functions.Function2<androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super androidx.compose.ui.geometry.Offset>, java.lang.Object> getScrollCaptureScrollByAction(androidx.compose.ui.semantics.SemanticsNode r1) {
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r1.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsActions r0 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getScrollByOffset()
            java.lang.Object r1 = androidx.compose.ui.semantics.SemanticsConfigurationKt.getOrNull(r1, r0)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            return r1
    }

    private static final boolean isVisible(androidx.compose.ui.semantics.SemanticsNode r1) {
            boolean r0 = r1.isTransparent$ui_release()
            if (r0 != 0) goto L18
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r1.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r0 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = r0.getInvisibleToUser()
            boolean r1 = r1.contains(r0)
            if (r1 != 0) goto L18
            r1 = 1
            goto L19
        L18:
            r1 = 0
        L19:
            return r1
    }

    private static /* synthetic */ void isVisible$annotations(androidx.compose.ui.semantics.SemanticsNode r0) {
            return
    }

    private static final void visitDescendants(androidx.compose.ui.semantics.SemanticsNode r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.semantics.SemanticsNode, java.lang.Boolean> r4) {
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.ui.semantics.SemanticsNode[] r1 = new androidx.compose.ui.semantics.SemanticsNode[r1]
            r2 = 0
            r0.<init>(r1, r2)
            java.util.List r3 = getChildrenForSearch(r3)
            int r1 = r0.getSize()
            r0.addAll(r1, r3)
        L15:
            boolean r3 = r0.isNotEmpty()
            if (r3 == 0) goto L3f
            int r3 = r0.getSize()
            int r3 = r3 + (-1)
            java.lang.Object r3 = r0.removeAt(r3)
            androidx.compose.ui.semantics.SemanticsNode r3 = (androidx.compose.ui.semantics.SemanticsNode) r3
            java.lang.Object r1 = r4.invoke(r3)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L15
            java.util.List r3 = getChildrenForSearch(r3)
            int r1 = r0.getSize()
            r0.addAll(r1, r3)
            goto L15
        L3f:
            return
    }

    private static final void visitScrollCaptureCandidates(androidx.compose.ui.semantics.SemanticsNode r5, int r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.scrollcapture.ScrollCaptureCandidate, kotlin.Unit> r7) {
            androidx.compose.runtime.collection.MutableVector r0 = new androidx.compose.runtime.collection.MutableVector
            r1 = 16
            androidx.compose.ui.semantics.SemanticsNode[] r1 = new androidx.compose.ui.semantics.SemanticsNode[r1]
            r2 = 0
            r0.<init>(r1, r2)
            java.util.List r5 = getChildrenForSearch(r5)
        Le:
            int r1 = r0.getSize()
            r0.addAll(r1, r5)
        L15:
            boolean r5 = r0.isNotEmpty()
            if (r5 == 0) goto L7b
            int r5 = r0.getSize()
            int r5 = r5 + (-1)
            java.lang.Object r5 = r0.removeAt(r5)
            androidx.compose.ui.semantics.SemanticsNode r5 = (androidx.compose.ui.semantics.SemanticsNode) r5
            boolean r1 = isVisible(r5)
            if (r1 == 0) goto L15
            androidx.compose.ui.semantics.SemanticsConfiguration r1 = r5.getUnmergedConfig$ui_release()
            androidx.compose.ui.semantics.SemanticsProperties r2 = androidx.compose.ui.semantics.SemanticsProperties.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r2 = r2.getDisabled()
            boolean r1 = r1.contains(r2)
            if (r1 == 0) goto L3e
            goto L15
        L3e:
            androidx.compose.ui.node.NodeCoordinator r1 = r5.findCoordinatorToGetBounds$ui_release()
            if (r1 == 0) goto L70
            androidx.compose.ui.layout.LayoutCoordinates r1 = r1.getCoordinates()
            androidx.compose.ui.geometry.Rect r2 = androidx.compose.ui.layout.LayoutCoordinatesKt.boundsInWindow(r1)
            androidx.compose.ui.unit.IntRect r2 = androidx.compose.ui.unit.IntRectKt.roundToIntRect(r2)
            boolean r3 = r2.isEmpty()
            if (r3 == 0) goto L57
            goto L15
        L57:
            boolean r3 = getCanScrollVertically(r5)
            if (r3 != 0) goto L62
            java.util.List r5 = getChildrenForSearch(r5)
            goto Le
        L62:
            int r3 = r6 + 1
            androidx.compose.ui.scrollcapture.ScrollCaptureCandidate r4 = new androidx.compose.ui.scrollcapture.ScrollCaptureCandidate
            r4.<init>(r5, r3, r2, r1)
            r7.invoke(r4)
            visitScrollCaptureCandidates(r5, r3, r7)
            goto L15
        L70:
            java.lang.String r5 = "Expected semantics node to have a coordinator."
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r5)
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        L7b:
            return
    }

    static /* synthetic */ void visitScrollCaptureCandidates$default(androidx.compose.ui.semantics.SemanticsNode r0, int r1, kotlin.jvm.functions.Function1 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            visitScrollCaptureCandidates(r0, r1, r2)
            return
    }
}
