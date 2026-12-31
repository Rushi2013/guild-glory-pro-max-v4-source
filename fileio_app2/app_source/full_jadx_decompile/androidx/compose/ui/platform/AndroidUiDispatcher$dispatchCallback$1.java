package androidx.compose.ui.platform;
/* compiled from: AndroidUiDispatcher.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"androidx/compose/ui/platform/AndroidUiDispatcher$dispatchCallback$1", "Landroid/view/Choreographer$FrameCallback;", "Ljava/lang/Runnable;", "doFrame", "", "frameTimeNanos", "", "run", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidUiDispatcher$dispatchCallback$1 implements android.view.Choreographer.FrameCallback, java.lang.Runnable {
    final /* synthetic */ androidx.compose.ui.platform.AndroidUiDispatcher this$0;

    AndroidUiDispatcher$dispatchCallback$1(androidx.compose.ui.platform.AndroidUiDispatcher r1) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>()
            return
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long r3) {
            r2 = this;
            androidx.compose.ui.platform.AndroidUiDispatcher r0 = r2.this$0
            android.os.Handler r0 = androidx.compose.ui.platform.AndroidUiDispatcher.access$getHandler$p(r0)
            r1 = r2
            java.lang.Runnable r1 = (java.lang.Runnable) r1
            r0.removeCallbacks(r1)
            androidx.compose.ui.platform.AndroidUiDispatcher r0 = r2.this$0
            androidx.compose.ui.platform.AndroidUiDispatcher.access$performTrampolineDispatch(r0)
            androidx.compose.ui.platform.AndroidUiDispatcher r0 = r2.this$0
            androidx.compose.ui.platform.AndroidUiDispatcher.access$performFrameDispatch(r0, r3)
            return
    }

    @Override // java.lang.Runnable
    public void run() {
            r4 = this;
            androidx.compose.ui.platform.AndroidUiDispatcher r0 = r4.this$0
            androidx.compose.ui.platform.AndroidUiDispatcher.access$performTrampolineDispatch(r0)
            androidx.compose.ui.platform.AndroidUiDispatcher r0 = r4.this$0
            java.lang.Object r0 = androidx.compose.ui.platform.AndroidUiDispatcher.access$getLock$p(r0)
            androidx.compose.ui.platform.AndroidUiDispatcher r1 = r4.this$0
            monitor-enter(r0)
            java.util.List r2 = androidx.compose.ui.platform.AndroidUiDispatcher.access$getToRunOnFrame$p(r1)     // Catch: java.lang.Throwable -> L2a
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L2a
            if (r2 == 0) goto L26
            android.view.Choreographer r2 = r1.getChoreographer()     // Catch: java.lang.Throwable -> L2a
            r3 = r4
            android.view.Choreographer$FrameCallback r3 = (android.view.Choreographer.FrameCallback) r3     // Catch: java.lang.Throwable -> L2a
            r2.removeFrameCallback(r3)     // Catch: java.lang.Throwable -> L2a
            r2 = 0
            androidx.compose.ui.platform.AndroidUiDispatcher.access$setScheduledFrameDispatch$p(r1, r2)     // Catch: java.lang.Throwable -> L2a
        L26:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r0)
            return
        L2a:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }
}
