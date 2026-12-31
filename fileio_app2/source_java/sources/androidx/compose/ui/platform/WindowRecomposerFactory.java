package androidx.compose.ui.platform;
/* compiled from: WindowRecomposer.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bç\u0080\u0001\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/platform/WindowRecomposerFactory;", "", "createRecomposer", "Landroidx/compose/runtime/Recomposer;", "windowRootView", "Landroid/view/View;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface WindowRecomposerFactory {
    public static final androidx.compose.ui.platform.WindowRecomposerFactory.Companion Companion = null;

    /* compiled from: WindowRecomposer.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\u00020\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/platform/WindowRecomposerFactory$Companion;", "", "()V", "LifecycleAware", "Landroidx/compose/ui/platform/WindowRecomposerFactory;", "getLifecycleAware$annotations", "getLifecycleAware", "()Landroidx/compose/ui/platform/WindowRecomposerFactory;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.ui.platform.WindowRecomposerFactory.Companion $$INSTANCE = null;
        private static final androidx.compose.ui.platform.WindowRecomposerFactory LifecycleAware = null;

        public static /* synthetic */ androidx.compose.runtime.Recomposer $r8$lambda$FWAPLXs0qWMqekhMr83xkKattCY(android.view.View r0) {
                androidx.compose.runtime.Recomposer r0 = LifecycleAware$lambda$0(r0)
                return r0
        }

        static {
                androidx.compose.ui.platform.WindowRecomposerFactory$Companion r0 = new androidx.compose.ui.platform.WindowRecomposerFactory$Companion
                r0.<init>()
                androidx.compose.ui.platform.WindowRecomposerFactory.Companion.$$INSTANCE = r0
                androidx.compose.ui.platform.WindowRecomposerFactory$Companion$$ExternalSyntheticLambda0 r0 = new androidx.compose.ui.platform.WindowRecomposerFactory$Companion$$ExternalSyntheticLambda0
                r0.<init>()
                androidx.compose.ui.platform.WindowRecomposerFactory.Companion.LifecycleAware = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        private static final androidx.compose.runtime.Recomposer LifecycleAware$lambda$0(android.view.View r2) {
                r0 = 0
                r1 = 3
                androidx.compose.runtime.Recomposer r2 = androidx.compose.ui.platform.WindowRecomposer_androidKt.createLifecycleAwareWindowRecomposer$default(r2, r0, r0, r1, r0)
                return r2
        }

        public static /* synthetic */ void getLifecycleAware$annotations() {
                return
        }

        public final androidx.compose.ui.platform.WindowRecomposerFactory getLifecycleAware() {
                r1 = this;
                androidx.compose.ui.platform.WindowRecomposerFactory r0 = androidx.compose.ui.platform.WindowRecomposerFactory.Companion.LifecycleAware
                return r0
        }
    }

    static {
            androidx.compose.ui.platform.WindowRecomposerFactory$Companion r0 = androidx.compose.ui.platform.WindowRecomposerFactory.Companion.$$INSTANCE
            androidx.compose.ui.platform.WindowRecomposerFactory.Companion = r0
            return
    }

    androidx.compose.runtime.Recomposer createRecomposer(android.view.View r1);
}
