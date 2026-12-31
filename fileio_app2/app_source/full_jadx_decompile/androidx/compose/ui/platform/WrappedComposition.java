package androidx.compose.ui.platform;
/* compiled from: Wrapper.android.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0002\u0010\u0007J\b\u0010\u0019\u001a\u00020\u0012H\u0016J#\u0010\u001a\u001a\u0004\u0018\u0001H\u001b\"\u0004\b\u0000\u0010\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u001b0\u001dH\u0016¢\u0006\u0002\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J \u0010$\u001a\u00020\u00122\u0011\u0010%\u001a\r\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013H\u0016¢\u0006\u0002\u0010&R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000eR\u001b\u0010\u0010\u001a\r\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0002\b\u0013X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006'"}, d2 = {"Landroidx/compose/ui/platform/WrappedComposition;", "Landroidx/compose/runtime/Composition;", "Landroidx/lifecycle/LifecycleEventObserver;", "Landroidx/compose/runtime/CompositionServices;", "owner", "Landroidx/compose/ui/platform/AndroidComposeView;", "original", "(Landroidx/compose/ui/platform/AndroidComposeView;Landroidx/compose/runtime/Composition;)V", "addedToLifecycle", "Landroidx/lifecycle/Lifecycle;", "disposed", "", "hasInvalidations", "getHasInvalidations", "()Z", "isDisposed", "lastContent", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/jvm/functions/Function2;", "getOriginal", "()Landroidx/compose/runtime/Composition;", "getOwner", "()Landroidx/compose/ui/platform/AndroidComposeView;", "dispose", "getCompositionService", "T", "key", "Landroidx/compose/runtime/CompositionServiceKey;", "(Landroidx/compose/runtime/CompositionServiceKey;)Ljava/lang/Object;", "onStateChanged", "source", "Landroidx/lifecycle/LifecycleOwner;", "event", "Landroidx/lifecycle/Lifecycle$Event;", "setContent", "content", "(Lkotlin/jvm/functions/Function2;)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class WrappedComposition implements androidx.compose.runtime.Composition, androidx.lifecycle.LifecycleEventObserver, androidx.compose.runtime.CompositionServices {
    private androidx.lifecycle.Lifecycle addedToLifecycle;
    private boolean disposed;
    private kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> lastContent;
    private final androidx.compose.runtime.Composition original;
    private final androidx.compose.ui.platform.AndroidComposeView owner;

    public WrappedComposition(androidx.compose.ui.platform.AndroidComposeView r1, androidx.compose.runtime.Composition r2) {
            r0 = this;
            r0.<init>()
            r0.owner = r1
            r0.original = r2
            androidx.compose.ui.platform.ComposableSingletons$Wrapper_androidKt r1 = androidx.compose.ui.platform.ComposableSingletons$Wrapper_androidKt.INSTANCE
            kotlin.jvm.functions.Function2 r1 = r1.m5518getLambda1$ui_release()
            r0.lastContent = r1
            return
    }

    public static final /* synthetic */ androidx.lifecycle.Lifecycle access$getAddedToLifecycle$p(androidx.compose.ui.platform.WrappedComposition r0) {
            androidx.lifecycle.Lifecycle r0 = r0.addedToLifecycle
            return r0
    }

    public static final /* synthetic */ boolean access$getDisposed$p(androidx.compose.ui.platform.WrappedComposition r0) {
            boolean r0 = r0.disposed
            return r0
    }

    public static final /* synthetic */ void access$setAddedToLifecycle$p(androidx.compose.ui.platform.WrappedComposition r0, androidx.lifecycle.Lifecycle r1) {
            r0.addedToLifecycle = r1
            return
    }

    public static final /* synthetic */ void access$setLastContent$p(androidx.compose.ui.platform.WrappedComposition r0, kotlin.jvm.functions.Function2 r1) {
            r0.lastContent = r1
            return
    }

    @Override // androidx.compose.runtime.Composition
    public void dispose() {
            r3 = this;
            boolean r0 = r3.disposed
            if (r0 != 0) goto L1d
            r0 = 1
            r3.disposed = r0
            androidx.compose.ui.platform.AndroidComposeView r0 = r3.owner
            android.view.View r0 = r0.getView()
            int r1 = androidx.compose.ui.R.id.wrapped_composition_tag
            r2 = 0
            r0.setTag(r1, r2)
            androidx.lifecycle.Lifecycle r0 = r3.addedToLifecycle
            if (r0 == 0) goto L1d
            r1 = r3
            androidx.lifecycle.LifecycleObserver r1 = (androidx.lifecycle.LifecycleObserver) r1
            r0.removeObserver(r1)
        L1d:
            androidx.compose.runtime.Composition r0 = r3.original
            r0.dispose()
            return
    }

    @Override // androidx.compose.runtime.CompositionServices
    public <T> T getCompositionService(androidx.compose.runtime.CompositionServiceKey<T> r4) {
            r3 = this;
            androidx.compose.runtime.Composition r0 = r3.original
            boolean r1 = r0 instanceof androidx.compose.runtime.CompositionServices
            r2 = 0
            if (r1 == 0) goto La
            androidx.compose.runtime.CompositionServices r0 = (androidx.compose.runtime.CompositionServices) r0
            goto Lb
        La:
            r0 = r2
        Lb:
            if (r0 == 0) goto L11
            java.lang.Object r2 = r0.getCompositionService(r4)
        L11:
            return r2
    }

    @Override // androidx.compose.runtime.Composition
    public boolean getHasInvalidations() {
            r1 = this;
            androidx.compose.runtime.Composition r0 = r1.original
            boolean r0 = r0.getHasInvalidations()
            return r0
    }

    public final androidx.compose.runtime.Composition getOriginal() {
            r1 = this;
            androidx.compose.runtime.Composition r0 = r1.original
            return r0
    }

    public final androidx.compose.ui.platform.AndroidComposeView getOwner() {
            r1 = this;
            androidx.compose.ui.platform.AndroidComposeView r0 = r1.owner
            return r0
    }

    @Override // androidx.compose.runtime.Composition
    public boolean isDisposed() {
            r1 = this;
            androidx.compose.runtime.Composition r0 = r1.original
            boolean r0 = r0.isDisposed()
            return r0
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(androidx.lifecycle.LifecycleOwner r1, androidx.lifecycle.Lifecycle.Event r2) {
            r0 = this;
            androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_DESTROY
            if (r2 != r1) goto L8
            r0.dispose()
            goto L15
        L8:
            androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_CREATE
            if (r2 != r1) goto L15
            boolean r1 = r0.disposed
            if (r1 != 0) goto L15
            kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r1 = r0.lastContent
            r0.setContent(r1)
        L15:
            return
    }

    @Override // androidx.compose.runtime.Composition
    public void setContent(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r3) {
            r2 = this;
            androidx.compose.ui.platform.AndroidComposeView r0 = r2.owner
            androidx.compose.ui.platform.WrappedComposition$setContent$1 r1 = new androidx.compose.ui.platform.WrappedComposition$setContent$1
            r1.<init>(r2, r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.setOnViewTreeOwnersAvailable(r1)
            return
    }
}
