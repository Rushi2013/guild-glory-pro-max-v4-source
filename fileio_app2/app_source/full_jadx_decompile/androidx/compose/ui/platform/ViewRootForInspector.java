package androidx.compose.ui.platform;
/* compiled from: ViewRootForInspector.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/platform/ViewRootForInspector;", "", "subCompositionView", "Landroidx/compose/ui/platform/AbstractComposeView;", "getSubCompositionView", "()Landroidx/compose/ui/platform/AbstractComposeView;", "viewRoot", "Landroid/view/View;", "getViewRoot", "()Landroid/view/View;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface ViewRootForInspector {

    /* compiled from: ViewRootForInspector.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static androidx.compose.ui.platform.AbstractComposeView getSubCompositionView(androidx.compose.ui.platform.ViewRootForInspector r0) {
                androidx.compose.ui.platform.AbstractComposeView r0 = androidx.compose.ui.platform.ViewRootForInspector.access$getSubCompositionView$jd(r0)
                return r0
        }

        @java.lang.Deprecated
        public static android.view.View getViewRoot(androidx.compose.ui.platform.ViewRootForInspector r0) {
                android.view.View r0 = androidx.compose.ui.platform.ViewRootForInspector.access$getViewRoot$jd(r0)
                return r0
        }
    }

    static /* synthetic */ androidx.compose.ui.platform.AbstractComposeView access$getSubCompositionView$jd(androidx.compose.ui.platform.ViewRootForInspector r0) {
            androidx.compose.ui.platform.AbstractComposeView r0 = super.getSubCompositionView()
            return r0
    }

    static /* synthetic */ android.view.View access$getViewRoot$jd(androidx.compose.ui.platform.ViewRootForInspector r0) {
            android.view.View r0 = super.getViewRoot()
            return r0
    }

    default androidx.compose.ui.platform.AbstractComposeView getSubCompositionView() {
            r1 = this;
            r0 = 0
            return r0
    }

    default android.view.View getViewRoot() {
            r1 = this;
            r0 = 0
            return r0
    }
}
