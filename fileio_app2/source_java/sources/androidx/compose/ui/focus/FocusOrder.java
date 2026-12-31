package androidx.compose.ui.focus;
/* compiled from: FocusOrderModifier.kt */
@kotlin.Deprecated(message = "Use FocusProperties instead")
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR$\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR$\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u000bR$\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\t\"\u0004\b\u001a\u0010\u000bR$\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\t\"\u0004\b\u001d\u0010\u000bR$\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010\t\"\u0004\b \u0010\u000b¨\u0006!"}, d2 = {"Landroidx/compose/ui/focus/FocusOrder;", "", "()V", "focusProperties", "Landroidx/compose/ui/focus/FocusProperties;", "(Landroidx/compose/ui/focus/FocusProperties;)V", "down", "Landroidx/compose/ui/focus/FocusRequester;", "getDown", "()Landroidx/compose/ui/focus/FocusRequester;", "setDown", "(Landroidx/compose/ui/focus/FocusRequester;)V", "end", "getEnd", "setEnd", "left", "getLeft", "setLeft", "next", "getNext", "setNext", "previous", "getPrevious", "setPrevious", "right", "getRight", "setRight", "start", "getStart", "setStart", "up", "getUp", "setUp", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusOrder {
    public static final int $stable = 8;
    private final androidx.compose.ui.focus.FocusProperties focusProperties;

    static {
            return
    }

    public FocusOrder() {
            r1 = this;
            androidx.compose.ui.focus.FocusPropertiesImpl r0 = new androidx.compose.ui.focus.FocusPropertiesImpl
            r0.<init>()
            androidx.compose.ui.focus.FocusProperties r0 = (androidx.compose.ui.focus.FocusProperties) r0
            r1.<init>(r0)
            return
    }

    public FocusOrder(androidx.compose.ui.focus.FocusProperties r1) {
            r0 = this;
            r0.<init>()
            r0.focusProperties = r1
            return
    }

    public final androidx.compose.ui.focus.FocusRequester getDown() {
            r1 = this;
            androidx.compose.ui.focus.FocusProperties r0 = r1.focusProperties
            androidx.compose.ui.focus.FocusRequester r0 = r0.getDown()
            return r0
    }

    public final androidx.compose.ui.focus.FocusRequester getEnd() {
            r1 = this;
            androidx.compose.ui.focus.FocusProperties r0 = r1.focusProperties
            androidx.compose.ui.focus.FocusRequester r0 = r0.getEnd()
            return r0
    }

    public final androidx.compose.ui.focus.FocusRequester getLeft() {
            r1 = this;
            androidx.compose.ui.focus.FocusProperties r0 = r1.focusProperties
            androidx.compose.ui.focus.FocusRequester r0 = r0.getLeft()
            return r0
    }

    public final androidx.compose.ui.focus.FocusRequester getNext() {
            r1 = this;
            androidx.compose.ui.focus.FocusProperties r0 = r1.focusProperties
            androidx.compose.ui.focus.FocusRequester r0 = r0.getNext()
            return r0
    }

    public final androidx.compose.ui.focus.FocusRequester getPrevious() {
            r1 = this;
            androidx.compose.ui.focus.FocusProperties r0 = r1.focusProperties
            androidx.compose.ui.focus.FocusRequester r0 = r0.getPrevious()
            return r0
    }

    public final androidx.compose.ui.focus.FocusRequester getRight() {
            r1 = this;
            androidx.compose.ui.focus.FocusProperties r0 = r1.focusProperties
            androidx.compose.ui.focus.FocusRequester r0 = r0.getRight()
            return r0
    }

    public final androidx.compose.ui.focus.FocusRequester getStart() {
            r1 = this;
            androidx.compose.ui.focus.FocusProperties r0 = r1.focusProperties
            androidx.compose.ui.focus.FocusRequester r0 = r0.getStart()
            return r0
    }

    public final androidx.compose.ui.focus.FocusRequester getUp() {
            r1 = this;
            androidx.compose.ui.focus.FocusProperties r0 = r1.focusProperties
            androidx.compose.ui.focus.FocusRequester r0 = r0.getUp()
            return r0
    }

    public final void setDown(androidx.compose.ui.focus.FocusRequester r2) {
            r1 = this;
            androidx.compose.ui.focus.FocusProperties r0 = r1.focusProperties
            r0.setDown(r2)
            return
    }

    public final void setEnd(androidx.compose.ui.focus.FocusRequester r2) {
            r1 = this;
            androidx.compose.ui.focus.FocusProperties r0 = r1.focusProperties
            r0.setEnd(r2)
            return
    }

    public final void setLeft(androidx.compose.ui.focus.FocusRequester r2) {
            r1 = this;
            androidx.compose.ui.focus.FocusProperties r0 = r1.focusProperties
            r0.setLeft(r2)
            return
    }

    public final void setNext(androidx.compose.ui.focus.FocusRequester r2) {
            r1 = this;
            androidx.compose.ui.focus.FocusProperties r0 = r1.focusProperties
            r0.setNext(r2)
            return
    }

    public final void setPrevious(androidx.compose.ui.focus.FocusRequester r2) {
            r1 = this;
            androidx.compose.ui.focus.FocusProperties r0 = r1.focusProperties
            r0.setPrevious(r2)
            return
    }

    public final void setRight(androidx.compose.ui.focus.FocusRequester r2) {
            r1 = this;
            androidx.compose.ui.focus.FocusProperties r0 = r1.focusProperties
            r0.setRight(r2)
            return
    }

    public final void setStart(androidx.compose.ui.focus.FocusRequester r2) {
            r1 = this;
            androidx.compose.ui.focus.FocusProperties r0 = r1.focusProperties
            r0.setStart(r2)
            return
    }

    public final void setUp(androidx.compose.ui.focus.FocusRequester r2) {
            r1 = this;
            androidx.compose.ui.focus.FocusProperties r0 = r1.focusProperties
            r0.setUp(r2)
            return
    }
}
