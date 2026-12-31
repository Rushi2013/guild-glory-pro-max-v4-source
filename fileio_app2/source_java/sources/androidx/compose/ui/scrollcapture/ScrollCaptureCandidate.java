package androidx.compose.ui.scrollcapture;
/* compiled from: ScrollCapture.android.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/scrollcapture/ScrollCaptureCandidate;", "", "node", "Landroidx/compose/ui/semantics/SemanticsNode;", "depth", "", "viewportBoundsInWindow", "Landroidx/compose/ui/unit/IntRect;", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "(Landroidx/compose/ui/semantics/SemanticsNode;ILandroidx/compose/ui/unit/IntRect;Landroidx/compose/ui/layout/LayoutCoordinates;)V", "getCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "getDepth", "()I", "getNode", "()Landroidx/compose/ui/semantics/SemanticsNode;", "getViewportBoundsInWindow", "()Landroidx/compose/ui/unit/IntRect;", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ScrollCaptureCandidate {
    private final androidx.compose.ui.layout.LayoutCoordinates coordinates;
    private final int depth;
    private final androidx.compose.ui.semantics.SemanticsNode node;
    private final androidx.compose.ui.unit.IntRect viewportBoundsInWindow;

    public ScrollCaptureCandidate(androidx.compose.ui.semantics.SemanticsNode r1, int r2, androidx.compose.ui.unit.IntRect r3, androidx.compose.ui.layout.LayoutCoordinates r4) {
            r0 = this;
            r0.<init>()
            r0.node = r1
            r0.depth = r2
            r0.viewportBoundsInWindow = r3
            r0.coordinates = r4
            return
    }

    public final androidx.compose.ui.layout.LayoutCoordinates getCoordinates() {
            r1 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r1.coordinates
            return r0
    }

    public final int getDepth() {
            r1 = this;
            int r0 = r1.depth
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsNode getNode() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsNode r0 = r1.node
            return r0
    }

    public final androidx.compose.ui.unit.IntRect getViewportBoundsInWindow() {
            r1 = this;
            androidx.compose.ui.unit.IntRect r0 = r1.viewportBoundsInWindow
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ScrollCaptureCandidate(node="
            r0.<init>(r1)
            androidx.compose.ui.semantics.SemanticsNode r1 = r2.node
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", depth="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.depth
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", viewportBoundsInWindow="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.unit.IntRect r1 = r2.viewportBoundsInWindow
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", coordinates="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.layout.LayoutCoordinates r1 = r2.coordinates
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
