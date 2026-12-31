package androidx.compose.material3.carousel;
/* compiled from: CarouselItemScope.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0015\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0017¢\u0006\u0002\u0010\fJ!\u0010\r\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0017¢\u0006\u0002\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010\n\u001a\u00020\u000bH\u0017¢\u0006\u0002\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Landroidx/compose/material3/carousel/CarouselItemScopeImpl;", "Landroidx/compose/material3/carousel/CarouselItemScope;", "itemInfo", "Landroidx/compose/material3/carousel/CarouselItemInfo;", "(Landroidx/compose/material3/carousel/CarouselItemInfo;)V", "carouselItemInfo", "getCarouselItemInfo", "()Landroidx/compose/material3/carousel/CarouselItemInfo;", "rememberMaskShape", "Landroidx/compose/foundation/shape/GenericShape;", "shape", "Landroidx/compose/ui/graphics/Shape;", "(Landroidx/compose/ui/graphics/Shape;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/shape/GenericShape;", "maskBorder", "Landroidx/compose/ui/Modifier;", "border", "Landroidx/compose/foundation/BorderStroke;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "maskClip", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CarouselItemScopeImpl implements androidx.compose.material3.carousel.CarouselItemScope {
    public static final int $stable = 8;
    private final androidx.compose.material3.carousel.CarouselItemInfo itemInfo;

    static {
            return
    }

    public CarouselItemScopeImpl(androidx.compose.material3.carousel.CarouselItemInfo r1) {
            r0 = this;
            r0.<init>()
            r0.itemInfo = r1
            return
    }

    @Override // androidx.compose.material3.carousel.CarouselItemScope
    public androidx.compose.material3.carousel.CarouselItemInfo getCarouselItemInfo() {
            r1 = this;
            androidx.compose.material3.carousel.CarouselItemInfo r0 = r1.itemInfo
            return r0
    }

    @Override // androidx.compose.material3.carousel.CarouselItemScope
    public androidx.compose.ui.Modifier maskBorder(androidx.compose.ui.Modifier r4, androidx.compose.foundation.BorderStroke r5, androidx.compose.ui.graphics.Shape r6, androidx.compose.runtime.Composer r7, int r8) {
            r3 = this;
            r0 = 610897768(0x24698f68, float:5.064529E-17)
            r7.startReplaceGroup(r0)
            java.lang.String r1 = "C(maskBorder)84@3397L32:CarouselItemScope.kt#dcf9yb"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.carousel.CarouselItemScopeImpl.maskBorder (CarouselItemScope.kt:84)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r8, r1, r2)
        L17:
            int r8 = r8 >> 6
            r8 = r8 & 126(0x7e, float:1.77E-43)
            androidx.compose.foundation.shape.GenericShape r6 = r3.rememberMaskShape(r6, r7, r8)
            androidx.compose.ui.graphics.Shape r6 = (androidx.compose.ui.graphics.Shape) r6
            androidx.compose.ui.Modifier r4 = androidx.compose.foundation.BorderKt.border(r4, r5, r6)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L2e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2e:
            r7.endReplaceGroup()
            return r4
    }

    @Override // androidx.compose.material3.carousel.CarouselItemScope
    public androidx.compose.ui.Modifier maskClip(androidx.compose.ui.Modifier r4, androidx.compose.ui.graphics.Shape r5, androidx.compose.runtime.Composer r6, int r7) {
            r3 = this;
            r0 = 440683050(0x1a444a2a, float:4.059176E-23)
            r6.startReplaceGroup(r0)
            java.lang.String r1 = "C(maskClip)80@3238L32:CarouselItemScope.kt#dcf9yb"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.carousel.CarouselItemScopeImpl.maskClip (CarouselItemScope.kt:80)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r7, r1, r2)
        L17:
            int r7 = r7 >> 3
            r7 = r7 & 126(0x7e, float:1.77E-43)
            androidx.compose.foundation.shape.GenericShape r5 = r3.rememberMaskShape(r5, r6, r7)
            androidx.compose.ui.graphics.Shape r5 = (androidx.compose.ui.graphics.Shape) r5
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.draw.ClipKt.clip(r4, r5)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L2e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2e:
            r6.endReplaceGroup()
            return r4
    }

    @Override // androidx.compose.material3.carousel.CarouselItemScope
    public androidx.compose.foundation.shape.GenericShape rememberMaskShape(androidx.compose.ui.graphics.Shape r4, androidx.compose.runtime.Composer r5, int r6) {
            r3 = this;
            r0 = 152582312(0x91838a8, float:1.8322974E-33)
            r5.startReplaceGroup(r0)
            java.lang.String r1 = "C(rememberMaskShape)88@3548L7,89@3571L319:CarouselItemScope.kt#dcf9yb"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.carousel.CarouselItemScopeImpl.rememberMaskShape (CarouselItemScope.kt:87)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r6, r1, r2)
        L17:
            androidx.compose.runtime.ProvidableCompositionLocal r6 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r6 = (androidx.compose.runtime.CompositionLocal) r6
            r0 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r0, r1)
            java.lang.Object r6 = r5.consume(r6)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            androidx.compose.ui.unit.Density r6 = (androidx.compose.ui.unit.Density) r6
            androidx.compose.material3.carousel.CarouselItemInfo r0 = r3.getCarouselItemInfo()
            r1 = 332766031(0x13d59b4f, float:5.3921905E-27)
            java.lang.String r2 = "CC(remember):CarouselItemScope.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r1, r2)
            boolean r0 = r5.changed(r0)
            boolean r1 = r5.changed(r6)
            r0 = r0 | r1
            java.lang.Object r1 = r5.rememberedValue()
            if (r0 != 0) goto L51
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L60
        L51:
            androidx.compose.foundation.shape.GenericShape r1 = new androidx.compose.foundation.shape.GenericShape
            androidx.compose.material3.carousel.CarouselItemScopeImpl$rememberMaskShape$1$1 r0 = new androidx.compose.material3.carousel.CarouselItemScopeImpl$rememberMaskShape$1$1
            r0.<init>(r3, r4, r6)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            r1.<init>(r0)
            r5.updateRememberedValue(r1)
        L60:
            androidx.compose.foundation.shape.GenericShape r1 = (androidx.compose.foundation.shape.GenericShape) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L6e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L6e:
            r5.endReplaceGroup()
            return r1
    }
}
