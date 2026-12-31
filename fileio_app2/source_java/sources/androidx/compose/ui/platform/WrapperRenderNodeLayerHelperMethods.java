package androidx.compose.ui.platform;
/* compiled from: RenderNodeLayer.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/platform/WrapperRenderNodeLayerHelperMethods;", "", "()V", "onDescendantInvalidated", "", "ownerView", "Landroidx/compose/ui/platform/AndroidComposeView;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class WrapperRenderNodeLayerHelperMethods {
    public static final int $stable = 0;
    public static final androidx.compose.ui.platform.WrapperRenderNodeLayerHelperMethods INSTANCE = null;

    static {
            androidx.compose.ui.platform.WrapperRenderNodeLayerHelperMethods r0 = new androidx.compose.ui.platform.WrapperRenderNodeLayerHelperMethods
            r0.<init>()
            androidx.compose.ui.platform.WrapperRenderNodeLayerHelperMethods.INSTANCE = r0
            return
    }

    private WrapperRenderNodeLayerHelperMethods() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void onDescendantInvalidated(androidx.compose.ui.platform.AndroidComposeView r2) {
            r1 = this;
            android.view.ViewParent r0 = r2.getParent()
            if (r0 == 0) goto Lb
            android.view.View r2 = (android.view.View) r2
            r0.onDescendantInvalidated(r2, r2)
        Lb:
            return
    }
}
