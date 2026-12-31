package androidx.compose.ui.graphics;
/* compiled from: GraphicsLayerScope.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0006\u0010\u0007\u001a\u00020\b\u001a\r\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\u000b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\f"}, d2 = {"DefaultCameraDistance", "", "DefaultShadowColor", "Landroidx/compose/ui/graphics/Color;", "getDefaultShadowColor", "()J", "J", "GraphicsLayerScope", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "rememberGraphicsLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class GraphicsLayerScopeKt {
    public static final float DefaultCameraDistance = 8.0f;
    private static final long DefaultShadowColor = 0;

    static {
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            long r0 = r0.m3866getBlack0d7_KjU()
            androidx.compose.ui.graphics.GraphicsLayerScopeKt.DefaultShadowColor = r0
            return
    }

    public static final androidx.compose.ui.graphics.GraphicsLayerScope GraphicsLayerScope() {
            androidx.compose.ui.graphics.ReusableGraphicsLayerScope r0 = new androidx.compose.ui.graphics.ReusableGraphicsLayerScope
            r0.<init>()
            androidx.compose.ui.graphics.GraphicsLayerScope r0 = (androidx.compose.ui.graphics.GraphicsLayerScope) r0
            return r0
    }

    public static final long getDefaultShadowColor() {
            long r0 = androidx.compose.ui.graphics.GraphicsLayerScopeKt.DefaultShadowColor
            return r0
    }

    public static final androidx.compose.ui.graphics.layer.GraphicsLayer rememberGraphicsLayer(androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r0 = "C(rememberGraphicsLayer)257@10239L7,258@10258L53:GraphicsLayerScope.kt#aiphks"
            r1 = 158092365(0x96c4c4d, float:2.8443343E-33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.ui.graphics.rememberGraphicsLayer (GraphicsLayerScope.kt:256)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r4, r0, r2)
        L14:
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalGraphicsContext()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            r0 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r1)
            java.lang.Object r4 = r3.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.ui.graphics.GraphicsContext r4 = (androidx.compose.ui.graphics.GraphicsContext) r4
            r0 = 1099487492(0x4188d904, float:17.105965)
            java.lang.String r1 = "CC(remember):GraphicsLayerScope.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r1)
            java.lang.Object r0 = r3.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L47
            androidx.compose.ui.graphics.GraphicsContextObserver r0 = new androidx.compose.ui.graphics.GraphicsContextObserver
            r0.<init>(r4)
            r3.updateRememberedValue(r0)
        L47:
            androidx.compose.ui.graphics.GraphicsContextObserver r0 = (androidx.compose.ui.graphics.GraphicsContextObserver) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.ui.graphics.layer.GraphicsLayer r4 = r0.getGraphicsLayer()
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L59
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L59:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r4
    }
}
