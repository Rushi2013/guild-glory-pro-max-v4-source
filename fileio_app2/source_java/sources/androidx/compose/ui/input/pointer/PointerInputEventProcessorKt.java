package androidx.compose.ui.input.pointer;
/* compiled from: PointerInputEventProcessor.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0002\u0010\u0005¨\u0006\u0006"}, d2 = {"ProcessResult", "Landroidx/compose/ui/input/pointer/ProcessResult;", "dispatchedToAPointerInputModifier", "", "anyMovementConsumed", "(ZZ)I", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerInputEventProcessorKt {
    public static final int ProcessResult(boolean r0, boolean r1) {
            if (r1 == 0) goto L4
            r1 = 2
            goto L5
        L4:
            r1 = 0
        L5:
            r0 = r0 | r1
            int r0 = androidx.compose.ui.input.pointer.ProcessResult.m5131constructorimpl(r0)
            return r0
    }
}
