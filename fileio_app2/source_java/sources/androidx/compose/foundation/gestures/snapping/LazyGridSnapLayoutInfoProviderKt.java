package androidx.compose.foundation.gestures.snapping;
/* compiled from: LazyGridSnapLayoutInfoProvider.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n\u001a\u001f\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\u0010\r\u001a\u0014\u0010\u000e\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0000\u001a\u0014\u0010\u0012\u001a\u00020\u0001*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0013"}, d2 = {"singleAxisViewportSize", "", "Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", "getSingleAxisViewportSize", "(Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;)I", "SnapLayoutInfoProvider", "Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;", "lazyGridState", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "snapPosition", "Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "rememberSnapFlingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;Landroidx/compose/foundation/gestures/snapping/SnapPosition;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/gestures/FlingBehavior;", "offsetOnMainAxis", "Landroidx/compose/foundation/lazy/grid/LazyGridItemInfo;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "sizeOnMainAxis", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyGridSnapLayoutInfoProviderKt {
    public static final androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider SnapLayoutInfoProvider(androidx.compose.foundation.lazy.grid.LazyGridState r1, androidx.compose.foundation.gestures.snapping.SnapPosition r2) {
            androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1 r0 = new androidx.compose.foundation.gestures.snapping.LazyGridSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1
            r0.<init>(r1, r2)
            androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider r0 = (androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider) r0
            return r0
    }

    public static /* synthetic */ androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider SnapLayoutInfoProvider$default(androidx.compose.foundation.lazy.grid.LazyGridState r0, androidx.compose.foundation.gestures.snapping.SnapPosition r1, int r2, java.lang.Object r3) {
            r2 = r2 & 2
            if (r2 == 0) goto L8
            androidx.compose.foundation.gestures.snapping.SnapPosition$Center r1 = androidx.compose.foundation.gestures.snapping.SnapPosition.Center.INSTANCE
            androidx.compose.foundation.gestures.snapping.SnapPosition r1 = (androidx.compose.foundation.gestures.snapping.SnapPosition) r1
        L8:
            androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider r0 = SnapLayoutInfoProvider(r0, r1)
            return r0
    }

    public static final int getSingleAxisViewportSize(androidx.compose.foundation.lazy.grid.LazyGridLayoutInfo r2) {
            androidx.compose.foundation.gestures.Orientation r0 = r2.getOrientation()
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r0 != r1) goto L11
            long r0 = r2.mo821getViewportSizeYbymL2g()
            int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r0)
            goto L19
        L11:
            long r0 = r2.mo821getViewportSizeYbymL2g()
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
        L19:
            return r2
    }

    public static final int offsetOnMainAxis(androidx.compose.foundation.lazy.grid.LazyGridItemInfo r1, androidx.compose.foundation.gestures.Orientation r2) {
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r2 != r0) goto Ld
            long r1 = r1.mo817getOffsetnOccac()
            int r1 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r1)
            goto L15
        Ld:
            long r1 = r1.mo817getOffsetnOccac()
            int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r1)
        L15:
            return r1
    }

    public static final androidx.compose.foundation.gestures.FlingBehavior rememberSnapFlingBehavior(androidx.compose.foundation.lazy.grid.LazyGridState r2, androidx.compose.foundation.gestures.snapping.SnapPosition r3, androidx.compose.runtime.Composer r4, int r5, int r6) {
            java.lang.String r0 = "C(rememberSnapFlingBehavior)118@4715L79,119@4806L41:LazyGridSnapLayoutInfoProvider.kt#ppz6w6"
            r1 = -234434234(0xfffffffff206d146, float:-2.6703352E30)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            r6 = r6 & 2
            if (r6 == 0) goto L10
            androidx.compose.foundation.gestures.snapping.SnapPosition$Center r3 = androidx.compose.foundation.gestures.snapping.SnapPosition.Center.INSTANCE
            androidx.compose.foundation.gestures.snapping.SnapPosition r3 = (androidx.compose.foundation.gestures.snapping.SnapPosition) r3
        L10:
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto L1c
            r6 = -1
            java.lang.String r0 = "androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior (LazyGridSnapLayoutInfoProvider.kt:116)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r6, r0)
        L1c:
            r6 = 962531774(0x395f11be, float:2.1273547E-4)
            java.lang.String r0 = "CC(remember):LazyGridSnapLayoutInfoProvider.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r6, r0)
            r6 = r5 & 14
            r6 = r6 ^ 6
            r0 = 0
            r1 = 4
            if (r6 <= r1) goto L32
            boolean r6 = r4.changed(r2)
            if (r6 != 0) goto L36
        L32:
            r5 = r5 & 6
            if (r5 != r1) goto L38
        L36:
            r5 = 1
            goto L39
        L38:
            r5 = r0
        L39:
            java.lang.Object r6 = r4.rememberedValue()
            if (r5 != 0) goto L47
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r6 != r5) goto L4e
        L47:
            androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider r6 = SnapLayoutInfoProvider(r2, r3)
            r4.updateRememberedValue(r6)
        L4e:
            androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider r6 = (androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider) r6
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.foundation.gestures.TargetedFlingBehavior r2 = androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt.rememberSnapFlingBehavior(r6, r4, r0)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L60
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L60:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            androidx.compose.foundation.gestures.FlingBehavior r2 = (androidx.compose.foundation.gestures.FlingBehavior) r2
            return r2
    }

    public static final int sizeOnMainAxis(androidx.compose.foundation.lazy.grid.LazyGridItemInfo r1, androidx.compose.foundation.gestures.Orientation r2) {
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r2 != r0) goto Ld
            long r1 = r1.mo818getSizeYbymL2g()
            int r1 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r1)
            goto L15
        Ld:
            long r1 = r1.mo818getSizeYbymL2g()
            int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r1)
        L15:
            return r1
    }
}
