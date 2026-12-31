package androidx.compose.foundation.text.input.internal;
/* compiled from: RecordingInputConnection.android.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JV\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00040\u0012H\u0007J.\u0010\u0014\u001a\u00020\u00152\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0007¨\u0006\u0019"}, d2 = {"Landroidx/compose/foundation/text/input/internal/Api34LegacyPerformHandwritingGestureImpl;", "", "()V", "performHandwritingGesture", "", "legacyTextFieldState", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "textFieldSelectionManager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "gesture", "Landroid/view/inputmethod/HandwritingGesture;", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "executor", "Ljava/util/concurrent/Executor;", "consumer", "Ljava/util/function/IntConsumer;", "editCommandConsumer", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/EditCommand;", "previewHandwritingGesture", "", "Landroid/view/inputmethod/PreviewableHandwritingGesture;", "cancellationSignal", "Landroid/os/CancellationSignal;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class Api34LegacyPerformHandwritingGestureImpl {
    public static final androidx.compose.foundation.text.input.internal.Api34LegacyPerformHandwritingGestureImpl INSTANCE = null;

    /* renamed from: $r8$lambda$aGp0jeiOUY8Ac53b9z6I_BIj-So  reason: not valid java name */
    public static /* synthetic */ void m1137$r8$lambda$aGp0jeiOUY8Ac53b9z6I_BIjSo(java.util.function.IntConsumer r0, int r1) {
            performHandwritingGesture$lambda$0(r0, r1)
            return
    }

    static {
            androidx.compose.foundation.text.input.internal.Api34LegacyPerformHandwritingGestureImpl r0 = new androidx.compose.foundation.text.input.internal.Api34LegacyPerformHandwritingGestureImpl
            r0.<init>()
            androidx.compose.foundation.text.input.internal.Api34LegacyPerformHandwritingGestureImpl.INSTANCE = r0
            return
    }

    private Api34LegacyPerformHandwritingGestureImpl() {
            r0 = this;
            r0.<init>()
            return
    }

    private static final void performHandwritingGesture$lambda$0(java.util.function.IntConsumer r0, int r1) {
            r0.accept(r1)
            return
    }

    public final void performHandwritingGesture(androidx.compose.foundation.text.LegacyTextFieldState r7, androidx.compose.foundation.text.selection.TextFieldSelectionManager r8, android.view.inputmethod.HandwritingGesture r9, androidx.compose.ui.platform.ViewConfiguration r10, java.util.concurrent.Executor r11, java.util.function.IntConsumer r12, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.EditCommand, kotlin.Unit> r13) {
            r6 = this;
            if (r7 == 0) goto Le
            androidx.compose.foundation.text.input.internal.HandwritingGestureApi34 r0 = androidx.compose.foundation.text.input.internal.HandwritingGestureApi34.INSTANCE
            r1 = r7
            r2 = r9
            r3 = r8
            r4 = r10
            r5 = r13
            int r7 = r0.performHandwritingGesture$foundation_release(r1, r2, r3, r4, r5)
            goto Lf
        Le:
            r7 = 3
        Lf:
            if (r12 != 0) goto L12
            return
        L12:
            if (r11 == 0) goto L1d
            androidx.compose.foundation.text.input.internal.Api34LegacyPerformHandwritingGestureImpl$$ExternalSyntheticLambda0 r8 = new androidx.compose.foundation.text.input.internal.Api34LegacyPerformHandwritingGestureImpl$$ExternalSyntheticLambda0
            r8.<init>(r12, r7)
            r11.execute(r8)
            goto L20
        L1d:
            r12.accept(r7)
        L20:
            return
    }

    public final boolean previewHandwritingGesture(androidx.compose.foundation.text.LegacyTextFieldState r2, androidx.compose.foundation.text.selection.TextFieldSelectionManager r3, android.view.inputmethod.PreviewableHandwritingGesture r4, android.os.CancellationSignal r5) {
            r1 = this;
            if (r2 == 0) goto L9
            androidx.compose.foundation.text.input.internal.HandwritingGestureApi34 r0 = androidx.compose.foundation.text.input.internal.HandwritingGestureApi34.INSTANCE
            boolean r2 = r0.previewHandwritingGesture$foundation_release(r2, r4, r3, r5)
            goto La
        L9:
            r2 = 0
        La:
            return r2
    }
}
