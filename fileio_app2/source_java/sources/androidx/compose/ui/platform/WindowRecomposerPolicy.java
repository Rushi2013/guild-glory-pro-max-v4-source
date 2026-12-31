package androidx.compose.ui.platform;
/* compiled from: WindowRecomposer.android.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0005H\u0001J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0000¢\u0006\u0002\b\rJ\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0005H\u0001J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0005J*\u0010\u0011\u001a\u0002H\u0012\"\u0004\b\u0000\u0010\u00122\u0006\u0010\u0003\u001a\u00020\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0014H\u0086\b¢\u0006\u0002\u0010\u0015R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/platform/WindowRecomposerPolicy;", "", "()V", "factory", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/ui/platform/WindowRecomposerFactory;", "compareAndSetFactory", "", "expected", "createAndInstallWindowRecomposer", "Landroidx/compose/runtime/Recomposer;", "rootView", "Landroid/view/View;", "createAndInstallWindowRecomposer$ui_release", "getAndSetFactory", "setFactory", "", "withFactory", "R", "block", "Lkotlin/Function0;", "(Landroidx/compose/ui/platform/WindowRecomposerFactory;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class WindowRecomposerPolicy {
    public static final int $stable = 0;
    public static final androidx.compose.ui.platform.WindowRecomposerPolicy INSTANCE = null;
    private static final java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.platform.WindowRecomposerFactory> factory = null;

    static {
            androidx.compose.ui.platform.WindowRecomposerPolicy r0 = new androidx.compose.ui.platform.WindowRecomposerPolicy
            r0.<init>()
            androidx.compose.ui.platform.WindowRecomposerPolicy.INSTANCE = r0
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            androidx.compose.ui.platform.WindowRecomposerFactory$Companion r1 = androidx.compose.ui.platform.WindowRecomposerFactory.Companion
            androidx.compose.ui.platform.WindowRecomposerFactory r1 = r1.getLifecycleAware()
            r0.<init>(r1)
            androidx.compose.ui.platform.WindowRecomposerPolicy.factory = r0
            r0 = 8
            androidx.compose.ui.platform.WindowRecomposerPolicy.$stable = r0
            return
    }

    private WindowRecomposerPolicy() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean compareAndSetFactory(androidx.compose.ui.platform.WindowRecomposerFactory r2, androidx.compose.ui.platform.WindowRecomposerFactory r3) {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.platform.WindowRecomposerFactory> r0 = androidx.compose.ui.platform.WindowRecomposerPolicy.factory
            boolean r2 = androidx.compose.animation.core.MutatorMutex$$ExternalSyntheticBackportWithForwarding0.m(r0, r2, r3)
            return r2
    }

    public final androidx.compose.runtime.Recomposer createAndInstallWindowRecomposer$ui_release(android.view.View r9) {
            r8 = this;
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.platform.WindowRecomposerFactory> r0 = androidx.compose.ui.platform.WindowRecomposerPolicy.factory
            java.lang.Object r0 = r0.get()
            androidx.compose.ui.platform.WindowRecomposerFactory r0 = (androidx.compose.ui.platform.WindowRecomposerFactory) r0
            androidx.compose.runtime.Recomposer r0 = r0.createRecomposer(r9)
            r1 = r0
            androidx.compose.runtime.CompositionContext r1 = (androidx.compose.runtime.CompositionContext) r1
            androidx.compose.ui.platform.WindowRecomposer_androidKt.setCompositionContext(r9, r1)
            kotlinx.coroutines.GlobalScope r1 = kotlinx.coroutines.GlobalScope.INSTANCE
            r2 = r1
            kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
            android.os.Handler r1 = r9.getHandler()
            java.lang.String r3 = "windowRecomposer cleanup"
            kotlinx.coroutines.android.HandlerDispatcher r1 = kotlinx.coroutines.android.HandlerDispatcherKt.from(r1, r3)
            kotlinx.coroutines.android.HandlerDispatcher r1 = r1.getImmediate()
            r3 = r1
            kotlin.coroutines.CoroutineContext r3 = (kotlin.coroutines.CoroutineContext) r3
            androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1 r1 = new androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1
            r4 = 0
            r1.<init>(r0, r9, r4)
            r5 = r1
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            r6 = 2
            r7 = 0
            kotlinx.coroutines.Job r1 = kotlinx.coroutines.BuildersKt.launch$default(r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$1 r2 = new androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$1
            r2.<init>(r1)
            android.view.View$OnAttachStateChangeListener r2 = (android.view.View.OnAttachStateChangeListener) r2
            r9.addOnAttachStateChangeListener(r2)
            return r0
    }

    public final androidx.compose.ui.platform.WindowRecomposerFactory getAndSetFactory(androidx.compose.ui.platform.WindowRecomposerFactory r2) {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.platform.WindowRecomposerFactory> r0 = androidx.compose.ui.platform.WindowRecomposerPolicy.factory
            java.lang.Object r2 = r0.getAndSet(r2)
            androidx.compose.ui.platform.WindowRecomposerFactory r2 = (androidx.compose.ui.platform.WindowRecomposerFactory) r2
            return r2
    }

    public final void setFactory(androidx.compose.ui.platform.WindowRecomposerFactory r2) {
            r1 = this;
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.platform.WindowRecomposerFactory> r0 = androidx.compose.ui.platform.WindowRecomposerPolicy.factory
            r0.set(r2)
            return
    }

    public final <R> R withFactory(androidx.compose.ui.platform.WindowRecomposerFactory r5, kotlin.jvm.functions.Function0<? extends R> r6) {
            r4 = this;
            java.lang.String r0 = "WindowRecomposerFactory was set to unexpected value; cannot safely restore old state"
            androidx.compose.ui.platform.WindowRecomposerFactory r1 = r4.getAndSetFactory(r5)
            r2 = 1
            java.lang.Object r6 = r6.invoke()     // Catch: java.lang.Throwable -> L1e
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            boolean r5 = r4.compareAndSetFactory(r5, r1)
            if (r5 == 0) goto L18
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            return r6
        L18:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            r5.<init>(r0)
            throw r5
        L1e:
            r6 = move-exception
            throw r6     // Catch: java.lang.Throwable -> L20
        L20:
            r3 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r2)
            boolean r5 = r4.compareAndSetFactory(r5, r1)
            if (r5 != 0) goto L35
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            r5.<init>(r0)
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            kotlin.ExceptionsKt.addSuppressed(r6, r5)
            throw r6
        L35:
            kotlin.jvm.internal.InlineMarker.finallyEnd(r2)
            throw r3
    }
}
