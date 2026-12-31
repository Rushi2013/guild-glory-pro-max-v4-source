package androidx.compose.ui.platform;
/* compiled from: ViewCompositionStrategy.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \u00072\u00020\u0001:\u0005\u0007\b\t\n\u000bJ\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/platform/ViewCompositionStrategy;", "", "installFor", "Lkotlin/Function0;", "", "view", "Landroidx/compose/ui/platform/AbstractComposeView;", "Companion", "DisposeOnDetachedFromWindow", "DisposeOnDetachedFromWindowOrReleasedFromPool", "DisposeOnLifecycleDestroyed", "DisposeOnViewTreeLifecycleDestroyed", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface ViewCompositionStrategy {
    public static final androidx.compose.ui.platform.ViewCompositionStrategy.Companion Companion = null;

    /* compiled from: ViewCompositionStrategy.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/platform/ViewCompositionStrategy$Companion;", "", "()V", "Default", "Landroidx/compose/ui/platform/ViewCompositionStrategy;", "getDefault", "()Landroidx/compose/ui/platform/ViewCompositionStrategy;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.ui.platform.ViewCompositionStrategy.Companion $$INSTANCE = null;

        static {
                androidx.compose.ui.platform.ViewCompositionStrategy$Companion r0 = new androidx.compose.ui.platform.ViewCompositionStrategy$Companion
                r0.<init>()
                androidx.compose.ui.platform.ViewCompositionStrategy.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.ui.platform.ViewCompositionStrategy getDefault() {
                r1 = this;
                androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool r0 = androidx.compose.ui.platform.ViewCompositionStrategy.DisposeOnDetachedFromWindowOrReleasedFromPool.INSTANCE
                androidx.compose.ui.platform.ViewCompositionStrategy r0 = (androidx.compose.ui.platform.ViewCompositionStrategy) r0
                return r0
        }
    }

    /* compiled from: ViewCompositionStrategy.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindow;", "Landroidx/compose/ui/platform/ViewCompositionStrategy;", "()V", "installFor", "Lkotlin/Function0;", "", "view", "Landroidx/compose/ui/platform/AbstractComposeView;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DisposeOnDetachedFromWindow implements androidx.compose.ui.platform.ViewCompositionStrategy {
        public static final int $stable = 0;
        public static final androidx.compose.ui.platform.ViewCompositionStrategy.DisposeOnDetachedFromWindow INSTANCE = null;

        static {
                androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindow r0 = new androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindow
                r0.<init>()
                androidx.compose.ui.platform.ViewCompositionStrategy.DisposeOnDetachedFromWindow.INSTANCE = r0
                return
        }

        private DisposeOnDetachedFromWindow() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // androidx.compose.ui.platform.ViewCompositionStrategy
        public kotlin.jvm.functions.Function0<kotlin.Unit> installFor(androidx.compose.ui.platform.AbstractComposeView r3) {
                r2 = this;
                androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindow$installFor$listener$1 r0 = new androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindow$installFor$listener$1
                r0.<init>(r3)
                r1 = r0
                android.view.View$OnAttachStateChangeListener r1 = (android.view.View.OnAttachStateChangeListener) r1
                r3.addOnAttachStateChangeListener(r1)
                androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindow$installFor$1 r1 = new androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindow$installFor$1
                r1.<init>(r3, r0)
                kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
                return r1
        }
    }

    /* compiled from: ViewCompositionStrategy.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool;", "Landroidx/compose/ui/platform/ViewCompositionStrategy;", "()V", "installFor", "Lkotlin/Function0;", "", "view", "Landroidx/compose/ui/platform/AbstractComposeView;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DisposeOnDetachedFromWindowOrReleasedFromPool implements androidx.compose.ui.platform.ViewCompositionStrategy {
        public static final int $stable = 0;
        public static final androidx.compose.ui.platform.ViewCompositionStrategy.DisposeOnDetachedFromWindowOrReleasedFromPool INSTANCE = null;

        /* renamed from: $r8$lambda$1EnlY-0mfWTWqOp5qrEZy4cqUPk  reason: not valid java name */
        public static /* synthetic */ void m5569$r8$lambda$1EnlY0mfWTWqOp5qrEZy4cqUPk(androidx.compose.ui.platform.AbstractComposeView r0) {
                installFor$lambda$0(r0)
                return
        }

        static {
                androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool r0 = new androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool
                r0.<init>()
                androidx.compose.ui.platform.ViewCompositionStrategy.DisposeOnDetachedFromWindowOrReleasedFromPool.INSTANCE = r0
                return
        }

        private DisposeOnDetachedFromWindowOrReleasedFromPool() {
                r0 = this;
                r0.<init>()
                return
        }

        private static final void installFor$lambda$0(androidx.compose.ui.platform.AbstractComposeView r0) {
                r0.disposeComposition()
                return
        }

        @Override // androidx.compose.ui.platform.ViewCompositionStrategy
        public kotlin.jvm.functions.Function0<kotlin.Unit> installFor(androidx.compose.ui.platform.AbstractComposeView r4) {
                r3 = this;
                androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$listener$1 r0 = new androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$listener$1
                r0.<init>(r4)
                r1 = r0
                android.view.View$OnAttachStateChangeListener r1 = (android.view.View.OnAttachStateChangeListener) r1
                r4.addOnAttachStateChangeListener(r1)
                androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0 r1 = new androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$$ExternalSyntheticLambda0
                r1.<init>(r4)
                r2 = r4
                android.view.View r2 = (android.view.View) r2
                androidx.customview.poolingcontainer.PoolingContainer.addPoolingContainerListener(r2, r1)
                androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$1 r2 = new androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnDetachedFromWindowOrReleasedFromPool$installFor$1
                r2.<init>(r4, r0, r1)
                kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
                return r2
        }
    }

    /* compiled from: ViewCompositionStrategy.android.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnLifecycleDestroyed;", "Landroidx/compose/ui/platform/ViewCompositionStrategy;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "(Landroidx/lifecycle/LifecycleOwner;)V", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "(Landroidx/lifecycle/Lifecycle;)V", "installFor", "Lkotlin/Function0;", "", "view", "Landroidx/compose/ui/platform/AbstractComposeView;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DisposeOnLifecycleDestroyed implements androidx.compose.ui.platform.ViewCompositionStrategy {
        public static final int $stable = 8;
        private final androidx.lifecycle.Lifecycle lifecycle;

        static {
                return
        }

        public DisposeOnLifecycleDestroyed(androidx.lifecycle.Lifecycle r1) {
                r0 = this;
                r0.<init>()
                r0.lifecycle = r1
                return
        }

        public DisposeOnLifecycleDestroyed(androidx.lifecycle.LifecycleOwner r1) {
                r0 = this;
                androidx.lifecycle.Lifecycle r1 = r1.getLifecycle()
                r0.<init>(r1)
                return
        }

        @Override // androidx.compose.ui.platform.ViewCompositionStrategy
        public kotlin.jvm.functions.Function0<kotlin.Unit> installFor(androidx.compose.ui.platform.AbstractComposeView r2) {
                r1 = this;
                androidx.lifecycle.Lifecycle r0 = r1.lifecycle
                kotlin.jvm.functions.Function0 r2 = androidx.compose.ui.platform.ViewCompositionStrategy_androidKt.access$installForLifecycle(r2, r0)
                return r2
        }
    }

    /* compiled from: ViewCompositionStrategy.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Landroidx/compose/ui/platform/ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed;", "Landroidx/compose/ui/platform/ViewCompositionStrategy;", "()V", "installFor", "Lkotlin/Function0;", "", "view", "Landroidx/compose/ui/platform/AbstractComposeView;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DisposeOnViewTreeLifecycleDestroyed implements androidx.compose.ui.platform.ViewCompositionStrategy {
        public static final int $stable = 0;
        public static final androidx.compose.ui.platform.ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed INSTANCE = null;

        static {
                androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed r0 = new androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed
                r0.<init>()
                androidx.compose.ui.platform.ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE = r0
                return
        }

        private DisposeOnViewTreeLifecycleDestroyed() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // androidx.compose.ui.platform.ViewCompositionStrategy
        public kotlin.jvm.functions.Function0<kotlin.Unit> installFor(androidx.compose.ui.platform.AbstractComposeView r4) {
                r3 = this;
                boolean r0 = r4.isAttachedToWindow()
                if (r0 == 0) goto L36
                r0 = r4
                android.view.View r0 = (android.view.View) r0
                androidx.lifecycle.LifecycleOwner r0 = androidx.lifecycle.ViewTreeLifecycleOwner.get(r0)
                if (r0 == 0) goto L18
                androidx.lifecycle.Lifecycle r0 = r0.getLifecycle()
                kotlin.jvm.functions.Function0 r4 = androidx.compose.ui.platform.ViewCompositionStrategy_androidKt.access$installForLifecycle(r4, r0)
                return r4
            L18:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "View tree for "
                r0.<init>(r1)
                java.lang.StringBuilder r4 = r0.append(r4)
                java.lang.String r0 = " has no ViewTreeLifecycleOwner"
                java.lang.StringBuilder r4 = r4.append(r0)
                java.lang.String r4 = r4.toString()
                androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r4)
                kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
                r4.<init>()
                throw r4
            L36:
                kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
                r0.<init>()
                androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$listener$1 r1 = new androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$listener$1
                r1.<init>(r4, r0)
                r2 = r1
                android.view.View$OnAttachStateChangeListener r2 = (android.view.View.OnAttachStateChangeListener) r2
                r4.addOnAttachStateChangeListener(r2)
                androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$1 r2 = new androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$1
                r2.<init>(r4, r1)
                r0.element = r2
                androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$2 r4 = new androidx.compose.ui.platform.ViewCompositionStrategy$DisposeOnViewTreeLifecycleDestroyed$installFor$2
                r4.<init>(r0)
                kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
                return r4
        }
    }

    static {
            androidx.compose.ui.platform.ViewCompositionStrategy$Companion r0 = androidx.compose.ui.platform.ViewCompositionStrategy.Companion.$$INSTANCE
            androidx.compose.ui.platform.ViewCompositionStrategy.Companion = r0
            return
    }

    kotlin.jvm.functions.Function0<kotlin.Unit> installFor(androidx.compose.ui.platform.AbstractComposeView r1);
}
