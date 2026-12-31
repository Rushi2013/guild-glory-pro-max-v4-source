package androidx.compose.foundation.text.input.internal;
/* compiled from: StatelessInputConnection.android.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/text/input/internal/Api34PerformHandwritingGestureImpl;", "", "()V", "performHandwritingGesture", "", "session", "Landroidx/compose/foundation/text/input/internal/TextInputSession;", "gesture", "Landroid/view/inputmethod/HandwritingGesture;", "executor", "Ljava/util/concurrent/Executor;", "intConsumer", "Ljava/util/function/IntConsumer;", "previewHandwritingGesture", "", "Landroid/view/inputmethod/PreviewableHandwritingGesture;", "cancellationSignal", "Landroid/os/CancellationSignal;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class Api34PerformHandwritingGestureImpl {
    public static final androidx.compose.foundation.text.input.internal.Api34PerformHandwritingGestureImpl INSTANCE = null;

    /* renamed from: $r8$lambda$45RPB-WRXTKb12BEC5JjhL0Ri18  reason: not valid java name */
    public static /* synthetic */ void m1138$r8$lambda$45RPBWRXTKb12BEC5JjhL0Ri18(java.util.function.IntConsumer r0, int r1) {
            performHandwritingGesture$lambda$0(r0, r1)
            return
    }

    static {
            androidx.compose.foundation.text.input.internal.Api34PerformHandwritingGestureImpl r0 = new androidx.compose.foundation.text.input.internal.Api34PerformHandwritingGestureImpl
            r0.<init>()
            androidx.compose.foundation.text.input.internal.Api34PerformHandwritingGestureImpl.INSTANCE = r0
            return
    }

    private Api34PerformHandwritingGestureImpl() {
            r0 = this;
            r0.<init>()
            return
    }

    private static final void performHandwritingGesture$lambda$0(java.util.function.IntConsumer r0, int r1) {
            r0.accept(r1)
            return
    }

    public final void performHandwritingGesture(androidx.compose.foundation.text.input.internal.TextInputSession r1, android.view.inputmethod.HandwritingGesture r2, java.util.concurrent.Executor r3, java.util.function.IntConsumer r4) {
            r0 = this;
            int r1 = r1.performHandwritingGesture(r2)
            if (r4 != 0) goto L7
            return
        L7:
            if (r3 == 0) goto L12
            androidx.compose.foundation.text.input.internal.Api34PerformHandwritingGestureImpl$$ExternalSyntheticLambda0 r2 = new androidx.compose.foundation.text.input.internal.Api34PerformHandwritingGestureImpl$$ExternalSyntheticLambda0
            r2.<init>(r4, r1)
            r3.execute(r2)
            goto L15
        L12:
            r4.accept(r1)
        L15:
            return
    }

    public final boolean previewHandwritingGesture(androidx.compose.foundation.text.input.internal.TextInputSession r1, android.view.inputmethod.PreviewableHandwritingGesture r2, android.os.CancellationSignal r3) {
            r0 = this;
            boolean r1 = r1.previewHandwritingGesture(r2, r3)
            return r1
    }
}
