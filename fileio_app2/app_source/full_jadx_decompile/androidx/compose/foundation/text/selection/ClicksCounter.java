package androidx.compose.foundation.text.selection;
/* compiled from: SelectionGestures.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fJ\u0016\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fJ\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/text/selection/ClicksCounter;", "", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "(Landroidx/compose/ui/platform/ViewConfiguration;)V", "clicks", "", "getClicks", "()I", "setClicks", "(I)V", "prevClick", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "getPrevClick", "()Landroidx/compose/ui/input/pointer/PointerInputChange;", "setPrevClick", "(Landroidx/compose/ui/input/pointer/PointerInputChange;)V", "positionIsTolerable", "", "newClick", "timeIsTolerable", "update", "", "event", "Landroidx/compose/ui/input/pointer/PointerEvent;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ClicksCounter {
    private int clicks;
    private androidx.compose.ui.input.pointer.PointerInputChange prevClick;
    private final androidx.compose.ui.platform.ViewConfiguration viewConfiguration;

    public ClicksCounter(androidx.compose.ui.platform.ViewConfiguration r1) {
            r0 = this;
            r0.<init>()
            r0.viewConfiguration = r1
            return
    }

    public final int getClicks() {
            r1 = this;
            int r0 = r1.clicks
            return r0
    }

    public final androidx.compose.ui.input.pointer.PointerInputChange getPrevClick() {
            r1 = this;
            androidx.compose.ui.input.pointer.PointerInputChange r0 = r1.prevClick
            return r0
    }

    public final boolean positionIsTolerable(androidx.compose.ui.input.pointer.PointerInputChange r2, androidx.compose.ui.input.pointer.PointerInputChange r3) {
            r1 = this;
            androidx.compose.ui.platform.ViewConfiguration r0 = r1.viewConfiguration
            boolean r2 = androidx.compose.foundation.text.selection.SelectionGesturesKt.access$distanceIsTolerable(r0, r2, r3)
            return r2
    }

    public final void setClicks(int r1) {
            r0 = this;
            r0.clicks = r1
            return
    }

    public final void setPrevClick(androidx.compose.ui.input.pointer.PointerInputChange r1) {
            r0 = this;
            r0.prevClick = r1
            return
    }

    public final boolean timeIsTolerable(androidx.compose.ui.input.pointer.PointerInputChange r3, androidx.compose.ui.input.pointer.PointerInputChange r4) {
            r2 = this;
            long r0 = r4.getUptimeMillis()
            long r3 = r3.getUptimeMillis()
            long r0 = r0 - r3
            androidx.compose.ui.platform.ViewConfiguration r3 = r2.viewConfiguration
            long r3 = r3.getDoubleTapTimeoutMillis()
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 >= 0) goto L15
            r3 = 1
            goto L16
        L15:
            r3 = 0
        L16:
            return r3
    }

    public final void update(androidx.compose.ui.input.pointer.PointerEvent r4) {
            r3 = this;
            androidx.compose.ui.input.pointer.PointerInputChange r0 = r3.prevClick
            java.util.List r4 = r4.getChanges()
            r1 = 0
            java.lang.Object r4 = r4.get(r1)
            androidx.compose.ui.input.pointer.PointerInputChange r4 = (androidx.compose.ui.input.pointer.PointerInputChange) r4
            r1 = 1
            if (r0 == 0) goto L22
            boolean r2 = r3.timeIsTolerable(r0, r4)
            if (r2 == 0) goto L22
            boolean r0 = r3.positionIsTolerable(r0, r4)
            if (r0 == 0) goto L22
            int r0 = r3.clicks
            int r0 = r0 + r1
            r3.clicks = r0
            goto L24
        L22:
            r3.clicks = r1
        L24:
            r3.prevClick = r4
            return
    }
}
