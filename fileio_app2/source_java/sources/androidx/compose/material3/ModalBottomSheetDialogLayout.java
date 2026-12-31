package androidx.compose.material3;
/* compiled from: ModalBottomSheet.android.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0002-.BG\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\r\u0010$\u001a\u00020\u000bH\u0017¢\u0006\u0002\u0010%J\b\u0010&\u001a\u00020\u000bH\u0002J\b\u0010'\u001a\u00020\u000bH\u0002J\b\u0010(\u001a\u00020\u000bH\u0014J\b\u0010)\u001a\u00020\u000bH\u0014J&\u0010\u001a\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020+2\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\u0016¢\u0006\u0002\u0010,R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000RA\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\u00162\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\b\u00168B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b@RX\u0094\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006/"}, d2 = {"Landroidx/compose/material3/ModalBottomSheetDialogLayout;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroidx/compose/ui/window/DialogWindowProvider;", "context", "Landroid/content/Context;", "window", "Landroid/view/Window;", "shouldDismissOnBackPress", "", "onDismissRequest", "Lkotlin/Function0;", "", "predictiveBackProgress", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "(Landroid/content/Context;Landroid/view/Window;ZLkotlin/jvm/functions/Function0;Landroidx/compose/animation/core/Animatable;Lkotlinx/coroutines/CoroutineScope;)V", "backCallback", "", "<set-?>", "Landroidx/compose/runtime/Composable;", "content", "getContent", "()Lkotlin/jvm/functions/Function2;", "setContent", "(Lkotlin/jvm/functions/Function2;)V", "content$delegate", "Landroidx/compose/runtime/MutableState;", "shouldCreateCompositionOnAttachedToWindow", "getShouldCreateCompositionOnAttachedToWindow", "()Z", "getShouldDismissOnBackPress", "getWindow", "()Landroid/view/Window;", "Content", "(Landroidx/compose/runtime/Composer;I)V", "maybeRegisterBackCallback", "maybeUnregisterBackCallback", "onAttachedToWindow", "onDetachedFromWindow", "parent", "Landroidx/compose/runtime/CompositionContext;", "(Landroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;)V", "Api33Impl", "Api34Impl", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ModalBottomSheetDialogLayout extends androidx.compose.ui.platform.AbstractComposeView implements androidx.compose.ui.window.DialogWindowProvider {
    private java.lang.Object backCallback;
    private final androidx.compose.runtime.MutableState content$delegate;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onDismissRequest;
    private final androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> predictiveBackProgress;
    private final kotlinx.coroutines.CoroutineScope scope;
    private boolean shouldCreateCompositionOnAttachedToWindow;
    private final boolean shouldDismissOnBackPress;
    private final android.view.Window window;

    /* compiled from: ModalBottomSheet.android.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007J\u001a\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0007J\u001a\u0010\f\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0007¨\u0006\r"}, d2 = {"Landroidx/compose/material3/ModalBottomSheetDialogLayout$Api33Impl;", "", "()V", "createBackCallback", "Landroid/window/OnBackInvokedCallback;", "onDismissRequest", "Lkotlin/Function0;", "", "maybeRegisterBackCallback", "view", "Landroid/view/View;", "backCallback", "maybeUnregisterBackCallback", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class Api33Impl {
        public static final androidx.compose.material3.ModalBottomSheetDialogLayout.Api33Impl INSTANCE = null;

        public static /* synthetic */ void $r8$lambda$J7jBSJk1SbYX5oOGgmqmloYqatw(kotlin.jvm.functions.Function0 r0) {
                createBackCallback$lambda$0(r0)
                return
        }

        static {
                androidx.compose.material3.ModalBottomSheetDialogLayout$Api33Impl r0 = new androidx.compose.material3.ModalBottomSheetDialogLayout$Api33Impl
                r0.<init>()
                androidx.compose.material3.ModalBottomSheetDialogLayout.Api33Impl.INSTANCE = r0
                return
        }

        private Api33Impl() {
                r0 = this;
                r0.<init>()
                return
        }

        @kotlin.jvm.JvmStatic
        public static final android.window.OnBackInvokedCallback createBackCallback(kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
                androidx.compose.material3.ModalBottomSheetDialogLayout$Api33Impl$$ExternalSyntheticLambda0 r0 = new androidx.compose.material3.ModalBottomSheetDialogLayout$Api33Impl$$ExternalSyntheticLambda0
                r0.<init>(r1)
                return r0
        }

        private static final void createBackCallback$lambda$0(kotlin.jvm.functions.Function0 r0) {
                r0.invoke()
                return
        }

        @kotlin.jvm.JvmStatic
        public static final void maybeRegisterBackCallback(android.view.View r1, java.lang.Object r2) {
                boolean r0 = r2 instanceof android.window.OnBackInvokedCallback
                if (r0 == 0) goto L12
                android.window.OnBackInvokedDispatcher r1 = r1.findOnBackInvokedDispatcher()
                if (r1 == 0) goto L12
                r0 = 1000000(0xf4240, float:1.401298E-39)
                android.window.OnBackInvokedCallback r2 = (android.window.OnBackInvokedCallback) r2
                r1.registerOnBackInvokedCallback(r0, r2)
            L12:
                return
        }

        @kotlin.jvm.JvmStatic
        public static final void maybeUnregisterBackCallback(android.view.View r1, java.lang.Object r2) {
                boolean r0 = r2 instanceof android.window.OnBackInvokedCallback
                if (r0 == 0) goto Lf
                android.window.OnBackInvokedDispatcher r1 = r1.findOnBackInvokedDispatcher()
                if (r1 == 0) goto Lf
                android.window.OnBackInvokedCallback r2 = (android.window.OnBackInvokedCallback) r2
                r1.unregisterOnBackInvokedCallback(r2)
            Lf:
                return
        }
    }

    /* compiled from: ModalBottomSheet.android.kt */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J2\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\rH\u0007¨\u0006\u000e"}, d2 = {"Landroidx/compose/material3/ModalBottomSheetDialogLayout$Api34Impl;", "", "()V", "createBackCallback", "Landroid/window/OnBackAnimationCallback;", "onDismissRequest", "Lkotlin/Function0;", "", "predictiveBackProgress", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class Api34Impl {
        public static final androidx.compose.material3.ModalBottomSheetDialogLayout.Api34Impl INSTANCE = null;

        static {
                androidx.compose.material3.ModalBottomSheetDialogLayout$Api34Impl r0 = new androidx.compose.material3.ModalBottomSheetDialogLayout$Api34Impl
                r0.<init>()
                androidx.compose.material3.ModalBottomSheetDialogLayout.Api34Impl.INSTANCE = r0
                return
        }

        private Api34Impl() {
                r0 = this;
                r0.<init>()
                return
        }

        @kotlin.jvm.JvmStatic
        public static final android.window.OnBackAnimationCallback createBackCallback(kotlin.jvm.functions.Function0<kotlin.Unit> r1, androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r2, kotlinx.coroutines.CoroutineScope r3) {
                androidx.compose.material3.ModalBottomSheetDialogLayout$Api34Impl$createBackCallback$1 r0 = new androidx.compose.material3.ModalBottomSheetDialogLayout$Api34Impl$createBackCallback$1
                r0.<init>(r3, r2, r1)
                android.window.OnBackAnimationCallback r0 = (android.window.OnBackAnimationCallback) r0
                return r0
        }
    }

    public ModalBottomSheetDialogLayout(android.content.Context r7, android.view.Window r8, boolean r9, kotlin.jvm.functions.Function0<kotlin.Unit> r10, androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r11, kotlinx.coroutines.CoroutineScope r12) {
            r6 = this;
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r6.window = r8
            r6.shouldDismissOnBackPress = r9
            r6.onDismissRequest = r10
            r6.predictiveBackProgress = r11
            r6.scope = r12
            androidx.compose.material3.ComposableSingletons$ModalBottomSheet_androidKt r7 = androidx.compose.material3.ComposableSingletons$ModalBottomSheet_androidKt.INSTANCE
            kotlin.jvm.functions.Function2 r7 = r7.m1652getLambda2$material3_release()
            r8 = 0
            r9 = 2
            androidx.compose.runtime.MutableState r7 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r7, r8, r9, r8)
            r6.content$delegate = r7
            return
    }

    private final kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> getContent() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.content$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            return r0
    }

    private final void maybeRegisterBackCallback() {
            r3 = this;
            boolean r0 = r3.shouldDismissOnBackPress
            if (r0 == 0) goto L32
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 >= r1) goto Lb
            goto L32
        Lb:
            java.lang.Object r0 = r3.backCallback
            if (r0 != 0) goto L2a
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L22
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r3.onDismissRequest
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r1 = r3.predictiveBackProgress
            kotlinx.coroutines.CoroutineScope r2 = r3.scope
            android.window.OnBackAnimationCallback r0 = androidx.compose.material3.ModalBottomSheetDialogLayout.Api34Impl.createBackCallback(r0, r1, r2)
            android.window.OnBackInvokedCallback r0 = (android.window.OnBackInvokedCallback) r0
            goto L28
        L22:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r3.onDismissRequest
            android.window.OnBackInvokedCallback r0 = androidx.compose.material3.ModalBottomSheetDialogLayout.Api33Impl.createBackCallback(r0)
        L28:
            r3.backCallback = r0
        L2a:
            r0 = r3
            android.view.View r0 = (android.view.View) r0
            java.lang.Object r1 = r3.backCallback
            androidx.compose.material3.ModalBottomSheetDialogLayout.Api33Impl.maybeRegisterBackCallback(r0, r1)
        L32:
            return
    }

    private final void maybeUnregisterBackCallback() {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto Le
            r0 = r2
            android.view.View r0 = (android.view.View) r0
            java.lang.Object r1 = r2.backCallback
            androidx.compose.material3.ModalBottomSheetDialogLayout.Api33Impl.maybeUnregisterBackCallback(r0, r1)
        Le:
            r0 = 0
            r2.backCallback = r0
            return
    }

    private final void setContent(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.content$delegate
            r0.setValue(r2)
            return
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void Content(androidx.compose.runtime.Composer r5, int r6) {
            r4 = this;
            r0 = 576708319(0x225fdedf, float:3.0340123E-18)
            androidx.compose.runtime.Composer r5 = r5.startRestartGroup(r0)
            java.lang.String r1 = "C(Content)353@14383L9:ModalBottomSheet.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r1)
            r1 = r6 & 6
            r2 = 2
            if (r1 != 0) goto L1c
            boolean r1 = r5.changedInstance(r4)
            if (r1 == 0) goto L19
            r1 = 4
            goto L1a
        L19:
            r1 = r2
        L1a:
            r1 = r1 | r6
            goto L1d
        L1c:
            r1 = r6
        L1d:
            r3 = r1 & 3
            if (r3 != r2) goto L2c
            boolean r2 = r5.getSkipping()
            if (r2 != 0) goto L28
            goto L2c
        L28:
            r5.skipToGroupEnd()
            goto L4d
        L2c:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L38
            r2 = -1
            java.lang.String r3 = "androidx.compose.material3.ModalBottomSheetDialogLayout.Content (ModalBottomSheet.android.kt:352)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L38:
            kotlin.jvm.functions.Function2 r0 = r4.getContent()
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.invoke(r5, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L4d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4d:
            androidx.compose.runtime.ScopeUpdateScope r5 = r5.endRestartGroup()
            if (r5 == 0) goto L5d
            androidx.compose.material3.ModalBottomSheetDialogLayout$Content$4 r0 = new androidx.compose.material3.ModalBottomSheetDialogLayout$Content$4
            r0.<init>(r4, r6)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r5.updateScope(r0)
        L5d:
            return
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    protected boolean getShouldCreateCompositionOnAttachedToWindow() {
            r1 = this;
            boolean r0 = r1.shouldCreateCompositionOnAttachedToWindow
            return r0
    }

    public final boolean getShouldDismissOnBackPress() {
            r1 = this;
            boolean r0 = r1.shouldDismissOnBackPress
            return r0
    }

    @Override // androidx.compose.ui.window.DialogWindowProvider
    public android.view.Window getWindow() {
            r1 = this;
            android.view.Window r0 = r1.window
            return r0
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
            r0 = this;
            super.onAttachedToWindow()
            r0.maybeRegisterBackCallback()
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
            r0 = this;
            super.onDetachedFromWindow()
            r0.maybeUnregisterBackCallback()
            return
    }

    public final void setContent(androidx.compose.runtime.CompositionContext r1, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r2) {
            r0 = this;
            r0.setParentCompositionContext(r1)
            r0.setContent(r2)
            r1 = 1
            r0.shouldCreateCompositionOnAttachedToWindow = r1
            r0.createComposition()
            return
    }
}
