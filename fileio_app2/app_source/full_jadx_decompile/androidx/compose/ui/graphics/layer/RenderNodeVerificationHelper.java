package androidx.compose.ui.graphics.layer;
/* compiled from: GraphicsLayerV29.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/ui/graphics/layer/RenderNodeVerificationHelper;", "", "()V", "setRenderEffect", "", "renderNode", "Landroid/graphics/RenderNode;", "target", "Landroidx/compose/ui/graphics/RenderEffect;", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RenderNodeVerificationHelper {
    public static final androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper INSTANCE = null;

    static {
            androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper r0 = new androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper
            r0.<init>()
            androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper.INSTANCE = r0
            return
    }

    private RenderNodeVerificationHelper() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void setRenderEffect(android.graphics.RenderNode r1, androidx.compose.ui.graphics.RenderEffect r2) {
            r0 = this;
            if (r2 == 0) goto L7
            android.graphics.RenderEffect r2 = r2.asAndroidRenderEffect()
            goto L8
        L7:
            r2 = 0
        L8:
            r1.setRenderEffect(r2)
            return
    }
}
