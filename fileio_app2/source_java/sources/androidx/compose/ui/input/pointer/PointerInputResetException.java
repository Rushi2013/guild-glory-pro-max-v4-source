package androidx.compose.ui.input.pointer;
/* compiled from: SuspendingPointerInputFilter.jvm.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputResetException;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "()V", "fillInStackTrace", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerInputResetException extends java.util.concurrent.CancellationException {
    public static final int $stable = 0;

    static {
            return
    }

    public PointerInputResetException() {
            r1 = this;
            java.lang.String r0 = "Pointer input was reset"
            r1.<init>(r0)
            return
    }

    @Override // java.lang.Throwable
    public java.lang.Throwable fillInStackTrace() {
            r1 = this;
            java.lang.StackTraceElement[] r0 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilter_jvmKt.access$getEmptyStackTraceElements$p()
            r1.setStackTrace(r0)
            r0 = r1
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            return r0
    }
}
