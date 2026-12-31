package androidx.compose.ui.platform;
/* compiled from: AndroidPlatformTextInputSession.android.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0006R$\u0010\b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\f0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/platform/InputMethodSession;", "", "request", "Landroidx/compose/ui/platform/PlatformTextInputMethodRequest;", "onAllConnectionsClosed", "Lkotlin/Function0;", "", "(Landroidx/compose/ui/platform/PlatformTextInputMethodRequest;Lkotlin/jvm/functions/Function0;)V", "connections", "Landroidx/compose/runtime/collection/MutableVector;", "Ljava/lang/ref/WeakReference;", "Landroidx/compose/ui/text/input/NullableInputConnectionWrapper;", "Landroidx/compose/ui/node/WeakReference;", "disposed", "", "isActive", "()Z", "lock", "createInputConnection", "Landroid/view/inputmethod/InputConnection;", "outAttrs", "Landroid/view/inputmethod/EditorInfo;", "dispose", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class InputMethodSession {
    private androidx.compose.runtime.collection.MutableVector<java.lang.ref.WeakReference<androidx.compose.ui.text.input.NullableInputConnectionWrapper>> connections;
    private boolean disposed;
    private final java.lang.Object lock;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onAllConnectionsClosed;
    private final androidx.compose.ui.platform.PlatformTextInputMethodRequest request;

    public InputMethodSession(androidx.compose.ui.platform.PlatformTextInputMethodRequest r2, kotlin.jvm.functions.Function0<kotlin.Unit> r3) {
            r1 = this;
            r1.<init>()
            r1.request = r2
            r1.onAllConnectionsClosed = r3
            java.lang.Object r2 = new java.lang.Object
            r2.<init>()
            r1.lock = r2
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            r3 = 16
            java.lang.ref.WeakReference[] r3 = new java.lang.ref.WeakReference[r3]
            r0 = 0
            r2.<init>(r3, r0)
            r1.connections = r2
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.collection.MutableVector access$getConnections$p(androidx.compose.ui.platform.InputMethodSession r0) {
            androidx.compose.runtime.collection.MutableVector<java.lang.ref.WeakReference<androidx.compose.ui.text.input.NullableInputConnectionWrapper>> r0 = r0.connections
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function0 access$getOnAllConnectionsClosed$p(androidx.compose.ui.platform.InputMethodSession r0) {
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.onAllConnectionsClosed
            return r0
    }

    public final android.view.inputmethod.InputConnection createInputConnection(android.view.inputmethod.EditorInfo r4) {
            r3 = this;
            java.lang.Object r0 = r3.lock
            monitor-enter(r0)
            boolean r1 = r3.disposed     // Catch: java.lang.Throwable -> L29
            if (r1 == 0) goto La
            monitor-exit(r0)
            r4 = 0
            return r4
        La:
            androidx.compose.ui.platform.PlatformTextInputMethodRequest r1 = r3.request     // Catch: java.lang.Throwable -> L29
            android.view.inputmethod.InputConnection r4 = r1.createInputConnection(r4)     // Catch: java.lang.Throwable -> L29
            androidx.compose.ui.platform.InputMethodSession$createInputConnection$1$1 r1 = new androidx.compose.ui.platform.InputMethodSession$createInputConnection$1$1     // Catch: java.lang.Throwable -> L29
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L29
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1     // Catch: java.lang.Throwable -> L29
            androidx.compose.ui.text.input.NullableInputConnectionWrapper r4 = androidx.compose.ui.text.input.NullableInputConnectionWrapper_androidKt.NullableInputConnectionWrapper(r4, r1)     // Catch: java.lang.Throwable -> L29
            androidx.compose.runtime.collection.MutableVector<java.lang.ref.WeakReference<androidx.compose.ui.text.input.NullableInputConnectionWrapper>> r1 = r3.connections     // Catch: java.lang.Throwable -> L29
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> L29
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L29
            r1.add(r2)     // Catch: java.lang.Throwable -> L29
            android.view.inputmethod.InputConnection r4 = (android.view.inputmethod.InputConnection) r4     // Catch: java.lang.Throwable -> L29
            monitor-exit(r0)
            return r4
        L29:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
    }

    public final void dispose() {
            r5 = this;
            java.lang.Object r0 = r5.lock
            monitor-enter(r0)
            r1 = 1
            r5.disposed = r1     // Catch: java.lang.Throwable -> L2f
            androidx.compose.runtime.collection.MutableVector<java.lang.ref.WeakReference<androidx.compose.ui.text.input.NullableInputConnectionWrapper>> r1 = r5.connections     // Catch: java.lang.Throwable -> L2f
            int r2 = r1.getSize()     // Catch: java.lang.Throwable -> L2f
            if (r2 <= 0) goto L26
            java.lang.Object[] r1 = r1.getContent()     // Catch: java.lang.Throwable -> L2f
            r3 = 0
        L13:
            r4 = r1[r3]     // Catch: java.lang.Throwable -> L2f
            java.lang.ref.WeakReference r4 = (java.lang.ref.WeakReference) r4     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r4 = r4.get()     // Catch: java.lang.Throwable -> L2f
            androidx.compose.ui.text.input.NullableInputConnectionWrapper r4 = (androidx.compose.ui.text.input.NullableInputConnectionWrapper) r4     // Catch: java.lang.Throwable -> L2f
            if (r4 == 0) goto L22
            r4.disposeDelegate()     // Catch: java.lang.Throwable -> L2f
        L22:
            int r3 = r3 + 1
            if (r3 < r2) goto L13
        L26:
            androidx.compose.runtime.collection.MutableVector<java.lang.ref.WeakReference<androidx.compose.ui.text.input.NullableInputConnectionWrapper>> r1 = r5.connections     // Catch: java.lang.Throwable -> L2f
            r1.clear()     // Catch: java.lang.Throwable -> L2f
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2f
            monitor-exit(r0)
            return
        L2f:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public final boolean isActive() {
            r1 = this;
            boolean r0 = r1.disposed
            r0 = r0 ^ 1
            return r0
    }
}
