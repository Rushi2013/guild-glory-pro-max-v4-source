package androidx.compose.ui.graphics.layer;
/* compiled from: GraphicsLayerV23.android.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H\u0007J\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0004H\u0007¨\u0006\f"}, d2 = {"Landroidx/compose/ui/graphics/layer/RenderNodeVerificationHelper28;", "", "()V", "getAmbientShadowColor", "", "renderNode", "Landroid/view/RenderNode;", "getSpotShadowColor", "setAmbientShadowColor", "", "target", "setSpotShadowColor", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class RenderNodeVerificationHelper28 {
    public static final androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper28 INSTANCE = null;

    static {
            androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper28 r0 = new androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper28
            r0.<init>()
            androidx.compose.ui.graphics.layer.RenderNodeVerificationHelper28.INSTANCE = r0
            return
    }

    private RenderNodeVerificationHelper28() {
            r0 = this;
            r0.<init>()
            return
    }

    public final int getAmbientShadowColor(android.view.RenderNode r1) {
            r0 = this;
            int r1 = r1.getAmbientShadowColor()
            return r1
    }

    public final int getSpotShadowColor(android.view.RenderNode r1) {
            r0 = this;
            int r1 = r1.getSpotShadowColor()
            return r1
    }

    public final void setAmbientShadowColor(android.view.RenderNode r1, int r2) {
            r0 = this;
            r1.setAmbientShadowColor(r2)
            return
    }

    public final void setSpotShadowColor(android.view.RenderNode r1, int r2) {
            r0 = this;
            r1.setSpotShadowColor(r2)
            return
    }
}
