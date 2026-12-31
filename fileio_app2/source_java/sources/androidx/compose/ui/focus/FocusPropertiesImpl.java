package androidx.compose.ui.focus;
/* compiled from: FocusProperties.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR,\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\u0013X\u0096\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0015\u0010\u0002\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R,\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\u0013X\u0096\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001b\u0010\u0002\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u000eR\u001a\u0010!\u001a\u00020\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000eR\u001a\u0010$\u001a\u00020\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\f\"\u0004\b&\u0010\u000eR\u001a\u0010'\u001a\u00020\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\f\"\u0004\b)\u0010\u000eR\u001a\u0010*\u001a\u00020\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\f\"\u0004\b,\u0010\u000eR\u001a\u0010-\u001a\u00020\nX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\f\"\u0004\b/\u0010\u000e¨\u00060"}, d2 = {"Landroidx/compose/ui/focus/FocusPropertiesImpl;", "Landroidx/compose/ui/focus/FocusProperties;", "()V", "canFocus", "", "getCanFocus", "()Z", "setCanFocus", "(Z)V", "down", "Landroidx/compose/ui/focus/FocusRequester;", "getDown", "()Landroidx/compose/ui/focus/FocusRequester;", "setDown", "(Landroidx/compose/ui/focus/FocusRequester;)V", "end", "getEnd", "setEnd", "enter", "Lkotlin/Function1;", "Landroidx/compose/ui/focus/FocusDirection;", "getEnter$annotations", "getEnter", "()Lkotlin/jvm/functions/Function1;", "setEnter", "(Lkotlin/jvm/functions/Function1;)V", "exit", "getExit$annotations", "getExit", "setExit", "left", "getLeft", "setLeft", "next", "getNext", "setNext", "previous", "getPrevious", "setPrevious", "right", "getRight", "setRight", "start", "getStart", "setStart", "up", "getUp", "setUp", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusPropertiesImpl implements androidx.compose.ui.focus.FocusProperties {
    public static final int $stable = 8;
    private boolean canFocus;
    private androidx.compose.ui.focus.FocusRequester down;
    private androidx.compose.ui.focus.FocusRequester end;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusDirection, androidx.compose.ui.focus.FocusRequester> enter;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusDirection, androidx.compose.ui.focus.FocusRequester> exit;
    private androidx.compose.ui.focus.FocusRequester left;
    private androidx.compose.ui.focus.FocusRequester next;
    private androidx.compose.ui.focus.FocusRequester previous;
    private androidx.compose.ui.focus.FocusRequester right;
    private androidx.compose.ui.focus.FocusRequester start;
    private androidx.compose.ui.focus.FocusRequester up;

    static {
            return
    }

    public FocusPropertiesImpl() {
            r1 = this;
            r1.<init>()
            r0 = 1
            r1.canFocus = r0
            androidx.compose.ui.focus.FocusRequester$Companion r0 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r0 = r0.getDefault()
            r1.next = r0
            androidx.compose.ui.focus.FocusRequester$Companion r0 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r0 = r0.getDefault()
            r1.previous = r0
            androidx.compose.ui.focus.FocusRequester$Companion r0 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r0 = r0.getDefault()
            r1.up = r0
            androidx.compose.ui.focus.FocusRequester$Companion r0 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r0 = r0.getDefault()
            r1.down = r0
            androidx.compose.ui.focus.FocusRequester$Companion r0 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r0 = r0.getDefault()
            r1.left = r0
            androidx.compose.ui.focus.FocusRequester$Companion r0 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r0 = r0.getDefault()
            r1.right = r0
            androidx.compose.ui.focus.FocusRequester$Companion r0 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r0 = r0.getDefault()
            r1.start = r0
            androidx.compose.ui.focus.FocusRequester$Companion r0 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r0 = r0.getDefault()
            r1.end = r0
            androidx.compose.ui.focus.FocusPropertiesImpl$enter$1 r0 = androidx.compose.ui.focus.FocusPropertiesImpl$enter$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r1.enter = r0
            androidx.compose.ui.focus.FocusPropertiesImpl$exit$1 r0 = androidx.compose.ui.focus.FocusPropertiesImpl$exit$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r1.exit = r0
            return
    }

    public static /* synthetic */ void getEnter$annotations() {
            return
    }

    public static /* synthetic */ void getExit$annotations() {
            return
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public boolean getCanFocus() {
            r1 = this;
            boolean r0 = r1.canFocus
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public androidx.compose.ui.focus.FocusRequester getDown() {
            r1 = this;
            androidx.compose.ui.focus.FocusRequester r0 = r1.down
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public androidx.compose.ui.focus.FocusRequester getEnd() {
            r1 = this;
            androidx.compose.ui.focus.FocusRequester r0 = r1.end
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public kotlin.jvm.functions.Function1<androidx.compose.ui.focus.FocusDirection, androidx.compose.ui.focus.FocusRequester> getEnter() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusDirection, androidx.compose.ui.focus.FocusRequester> r0 = r1.enter
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public kotlin.jvm.functions.Function1<androidx.compose.ui.focus.FocusDirection, androidx.compose.ui.focus.FocusRequester> getExit() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusDirection, androidx.compose.ui.focus.FocusRequester> r0 = r1.exit
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public androidx.compose.ui.focus.FocusRequester getLeft() {
            r1 = this;
            androidx.compose.ui.focus.FocusRequester r0 = r1.left
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public androidx.compose.ui.focus.FocusRequester getNext() {
            r1 = this;
            androidx.compose.ui.focus.FocusRequester r0 = r1.next
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public androidx.compose.ui.focus.FocusRequester getPrevious() {
            r1 = this;
            androidx.compose.ui.focus.FocusRequester r0 = r1.previous
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public androidx.compose.ui.focus.FocusRequester getRight() {
            r1 = this;
            androidx.compose.ui.focus.FocusRequester r0 = r1.right
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public androidx.compose.ui.focus.FocusRequester getStart() {
            r1 = this;
            androidx.compose.ui.focus.FocusRequester r0 = r1.start
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public androidx.compose.ui.focus.FocusRequester getUp() {
            r1 = this;
            androidx.compose.ui.focus.FocusRequester r0 = r1.up
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public void setCanFocus(boolean r1) {
            r0 = this;
            r0.canFocus = r1
            return
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public void setDown(androidx.compose.ui.focus.FocusRequester r1) {
            r0 = this;
            r0.down = r1
            return
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public void setEnd(androidx.compose.ui.focus.FocusRequester r1) {
            r0 = this;
            r0.end = r1
            return
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public void setEnter(kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusDirection, androidx.compose.ui.focus.FocusRequester> r1) {
            r0 = this;
            r0.enter = r1
            return
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public void setExit(kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusDirection, androidx.compose.ui.focus.FocusRequester> r1) {
            r0 = this;
            r0.exit = r1
            return
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public void setLeft(androidx.compose.ui.focus.FocusRequester r1) {
            r0 = this;
            r0.left = r1
            return
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public void setNext(androidx.compose.ui.focus.FocusRequester r1) {
            r0 = this;
            r0.next = r1
            return
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public void setPrevious(androidx.compose.ui.focus.FocusRequester r1) {
            r0 = this;
            r0.previous = r1
            return
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public void setRight(androidx.compose.ui.focus.FocusRequester r1) {
            r0 = this;
            r0.right = r1
            return
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public void setStart(androidx.compose.ui.focus.FocusRequester r1) {
            r0 = this;
            r0.start = r1
            return
    }

    @Override // androidx.compose.ui.focus.FocusProperties
    public void setUp(androidx.compose.ui.focus.FocusRequester r1) {
            r0 = this;
            r0.up = r1
            return
    }
}
