package androidx.compose.foundation.contextmenu;
/* compiled from: ContextMenuPopupPositionProvider.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a*\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0001\u001a \u0010\b\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a \u0010\t\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a \u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a(\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a(\u0010\f\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0002¨\u0006\r"}, d2 = {"alignEndEdges", "", "popupLength", "windowLength", "closeAffinity", "", "alignPopupAxis", "position", "alignPopupEndEdgeToPosition", "alignPopupStartEdgeToPosition", "alignStartEdges", "popupFitsBetweenPositionAndEndEdge", "popupFitsBetweenPositionAndStartEdge", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContextMenuPopupPositionProvider_androidKt {
    private static final int alignEndEdges(int r0, int r1, boolean r2) {
            r2 = r2 ^ 1
            int r0 = alignStartEdges(r0, r1, r2)
            return r0
    }

    public static final int alignPopupAxis(int r1, int r2, int r3, boolean r4) {
            if (r2 < r3) goto L7
            int r1 = alignStartEdges(r2, r3, r4)
            goto L21
        L7:
            boolean r0 = popupFitsBetweenPositionAndEndEdge(r1, r2, r3, r4)
            if (r0 == 0) goto L12
            int r1 = alignPopupStartEdgeToPosition(r1, r2, r4)
            goto L21
        L12:
            boolean r0 = popupFitsBetweenPositionAndStartEdge(r1, r2, r3, r4)
            if (r0 == 0) goto L1d
            int r1 = alignPopupEndEdgeToPosition(r1, r2, r4)
            goto L21
        L1d:
            int r1 = alignEndEdges(r2, r3, r4)
        L21:
            return r1
    }

    public static /* synthetic */ int alignPopupAxis$default(int r0, int r1, int r2, boolean r3, int r4, java.lang.Object r5) {
            r4 = r4 & 8
            if (r4 == 0) goto L5
            r3 = 1
        L5:
            int r0 = alignPopupAxis(r0, r1, r2, r3)
            return r0
    }

    private static final int alignPopupEndEdgeToPosition(int r0, int r1, boolean r2) {
            r2 = r2 ^ 1
            int r0 = alignPopupStartEdgeToPosition(r0, r1, r2)
            return r0
    }

    private static final int alignPopupStartEdgeToPosition(int r0, int r1, boolean r2) {
            if (r2 == 0) goto L3
            goto L4
        L3:
            int r0 = r0 - r1
        L4:
            return r0
    }

    private static final int alignStartEdges(int r0, int r1, boolean r2) {
            if (r2 == 0) goto L4
            r0 = 0
            goto L6
        L4:
            int r0 = r1 - r0
        L6:
            return r0
    }

    private static final boolean popupFitsBetweenPositionAndEndEdge(int r0, int r1, int r2, boolean r3) {
            r3 = r3 ^ 1
            boolean r0 = popupFitsBetweenPositionAndStartEdge(r0, r1, r2, r3)
            return r0
    }

    private static final boolean popupFitsBetweenPositionAndStartEdge(int r2, int r3, int r4, boolean r5) {
            r0 = 1
            r1 = 0
            if (r5 == 0) goto L7
            if (r3 > r2) goto Lb
            goto Lc
        L7:
            int r4 = r4 - r3
            if (r4 <= r2) goto Lb
            goto Lc
        Lb:
            r0 = r1
        Lc:
            return r0
    }
}
