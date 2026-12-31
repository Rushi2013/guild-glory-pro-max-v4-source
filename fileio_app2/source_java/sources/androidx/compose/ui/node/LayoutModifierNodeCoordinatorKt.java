package androidx.compose.ui.node;
/* compiled from: LayoutModifierNodeCoordinator.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0002¨\u0006\u0005"}, d2 = {"calculateAlignmentAndPlaceChildAsNeeded", "", "Landroidx/compose/ui/node/LookaheadCapablePlaceable;", "alignmentLine", "Landroidx/compose/ui/layout/AlignmentLine;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutModifierNodeCoordinatorKt {
    public static final /* synthetic */ int access$calculateAlignmentAndPlaceChildAsNeeded(androidx.compose.ui.node.LookaheadCapablePlaceable r0, androidx.compose.ui.layout.AlignmentLine r1) {
            int r0 = calculateAlignmentAndPlaceChildAsNeeded(r0, r1)
            return r0
    }

    private static final int calculateAlignmentAndPlaceChildAsNeeded(androidx.compose.ui.node.LookaheadCapablePlaceable r5, androidx.compose.ui.layout.AlignmentLine r6) {
            androidx.compose.ui.node.LookaheadCapablePlaceable r0 = r5.getChild()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto La
            r3 = r1
            goto Lb
        La:
            r3 = r2
        Lb:
            if (r3 != 0) goto L25
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Child of "
            r3.<init>(r4)
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.String r4 = " cannot be null when calculating alignment line"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r3)
        L25:
            androidx.compose.ui.layout.MeasureResult r3 = r5.getMeasureResult$ui_release()
            java.util.Map r3 = r3.getAlignmentLines()
            boolean r3 = r3.containsKey(r6)
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 == 0) goto L4a
            androidx.compose.ui.layout.MeasureResult r5 = r5.getMeasureResult$ui_release()
            java.util.Map r5 = r5.getAlignmentLines()
            java.lang.Object r5 = r5.get(r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L49
            int r4 = r5.intValue()
        L49:
            return r4
        L4a:
            int r3 = r0.get(r6)
            if (r3 != r4) goto L51
            return r4
        L51:
            r0.setShallowPlacing$ui_release(r1)
            r5.setPlacingForAlignment$ui_release(r1)
            r5.replace$ui_release()
            r0.setShallowPlacing$ui_release(r2)
            r5.setPlacingForAlignment$ui_release(r2)
            boolean r5 = r6 instanceof androidx.compose.ui.layout.HorizontalAlignmentLine
            if (r5 == 0) goto L6d
            long r5 = r0.mo5353getPositionnOccac()
            int r5 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r5)
            goto L75
        L6d:
            long r5 = r0.mo5353getPositionnOccac()
            int r5 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r5)
        L75:
            int r3 = r3 + r5
            return r3
    }
}
