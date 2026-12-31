package androidx.compose.ui.text.input;
/* compiled from: TextInputService.kt */
@kotlin.Deprecated(message = "Use PlatformTextInputModifierNode instead.")
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0007J\b\u0010\u000e\u001a\u00020\rH\u0007J\b\u0010\u000f\u001a\u00020\rH\u0007JF\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0018\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\u0004\u0012\u00020\r0\u00152\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r0\u0015H\u0016J\b\u0010\u001a\u001a\u00020\rH\u0007J\u0010\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0007H\u0016R\"\u0010\u0005\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/text/input/TextInputService;", "", "platformTextInputService", "Landroidx/compose/ui/text/input/PlatformTextInputService;", "(Landroidx/compose/ui/text/input/PlatformTextInputService;)V", "_currentInputSession", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/ui/text/input/TextInputSession;", "Landroidx/compose/ui/text/AtomicReference;", "currentInputSession", "getCurrentInputSession$ui_text_release", "()Landroidx/compose/ui/text/input/TextInputSession;", "hideSoftwareKeyboard", "", "showSoftwareKeyboard", "startInput", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "imeOptions", "Landroidx/compose/ui/text/input/ImeOptions;", "onEditCommand", "Lkotlin/Function1;", "", "Landroidx/compose/ui/text/input/EditCommand;", "onImeActionPerformed", "Landroidx/compose/ui/text/input/ImeAction;", "stopInput", "session", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class TextInputService {
    public static final int $stable = 8;
    private final java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.text.input.TextInputSession> _currentInputSession;
    private final androidx.compose.ui.text.input.PlatformTextInputService platformTextInputService;

    static {
            return
    }

    public TextInputService(androidx.compose.ui.text.input.PlatformTextInputService r2) {
            r1 = this;
            r1.<init>()
            r1.platformTextInputService = r2
            java.util.concurrent.atomic.AtomicReference r2 = new java.util.concurrent.atomic.AtomicReference
            r0 = 0
            r2.<init>(r0)
            r1._currentInputSession = r2
            return
    }

    public final androidx.compose.ui.text.input.TextInputSession getCurrentInputSession$ui_text_release() {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.text.input.TextInputSession> r0 = r1._currentInputSession
            java.lang.Object r0 = r0.get()
            androidx.compose.ui.text.input.TextInputSession r0 = (androidx.compose.ui.text.input.TextInputSession) r0
            return r0
    }

    @kotlin.Deprecated(message = "Use SoftwareKeyboardController.hide or TextInputSession.hideSoftwareKeyboard instead.", replaceWith = @kotlin.ReplaceWith(expression = "textInputSession.hideSoftwareKeyboard()", imports = {}))
    public final void hideSoftwareKeyboard() {
            r1 = this;
            androidx.compose.ui.text.input.PlatformTextInputService r0 = r1.platformTextInputService
            r0.hideSoftwareKeyboard()
            return
    }

    @kotlin.Deprecated(message = "Use SoftwareKeyboardController.show or TextInputSession.showSoftwareKeyboard instead.", replaceWith = @kotlin.ReplaceWith(expression = "textInputSession.showSoftwareKeyboard()", imports = {}))
    public final void showSoftwareKeyboard() {
            r1 = this;
            androidx.compose.ui.text.input.TextInputSession r0 = r1.getCurrentInputSession$ui_text_release()
            if (r0 == 0) goto Lb
            androidx.compose.ui.text.input.PlatformTextInputService r0 = r1.platformTextInputService
            r0.showSoftwareKeyboard()
        Lb:
            return
    }

    public androidx.compose.ui.text.input.TextInputSession startInput(androidx.compose.ui.text.input.TextFieldValue r2, androidx.compose.ui.text.input.ImeOptions r3, kotlin.jvm.functions.Function1<? super java.util.List<? extends androidx.compose.ui.text.input.EditCommand>, kotlin.Unit> r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.ImeAction, kotlin.Unit> r5) {
            r1 = this;
            androidx.compose.ui.text.input.PlatformTextInputService r0 = r1.platformTextInputService
            r0.startInput(r2, r3, r4, r5)
            androidx.compose.ui.text.input.TextInputSession r2 = new androidx.compose.ui.text.input.TextInputSession
            androidx.compose.ui.text.input.PlatformTextInputService r3 = r1.platformTextInputService
            r2.<init>(r1, r3)
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.text.input.TextInputSession> r3 = r1._currentInputSession
            r3.set(r2)
            return r2
    }

    public final void startInput() {
            r2 = this;
            androidx.compose.ui.text.input.PlatformTextInputService r0 = r2.platformTextInputService
            r0.startInput()
            androidx.compose.ui.text.input.TextInputSession r0 = new androidx.compose.ui.text.input.TextInputSession
            androidx.compose.ui.text.input.PlatformTextInputService r1 = r2.platformTextInputService
            r0.<init>(r2, r1)
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.text.input.TextInputSession> r1 = r2._currentInputSession
            r1.set(r0)
            return
    }

    public final void stopInput() {
            r1 = this;
            androidx.compose.ui.text.input.PlatformTextInputService r0 = r1.platformTextInputService
            r0.stopInput()
            return
    }

    public void stopInput(androidx.compose.ui.text.input.TextInputSession r3) {
            r2 = this;
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.text.input.TextInputSession> r0 = r2._currentInputSession
            r1 = 0
            boolean r3 = androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(r0, r3, r1)
            if (r3 == 0) goto Le
            androidx.compose.ui.text.input.PlatformTextInputService r3 = r2.platformTextInputService
            r3.stopInput()
        Le:
            return
    }
}
