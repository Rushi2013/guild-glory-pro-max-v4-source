package androidx.compose.ui.layout;
/* compiled from: LookaheadScope.kt */
@kotlin.Metadata(d1 = {"\u0000j\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a0\u0010\t\u001a\u00020\n2!\u0010\u000b\u001a\u001d\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\f¢\u0006\u0002\b\u000e¢\u0006\u0002\b\u000f¢\u0006\u0002\b\bH\u0007¢\u0006\u0002\u0010\u0010\u001a \u0001\u0010\u0011\u001a\u00020\u0012*\u00020\u00122!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00070\f2.\b\u0002\u0010\u0016\u001a(\u0012\u0004\u0012\u00020\u0002\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0001¢\u0006\u0002\b\b2A\u0010\u0017\u001a=\u0012\u0004\u0012\u00020\u0019\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u001b\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e0\u0018¢\u0006\u0002\b\b\u001a6\u0010\u001f\u001a\u00020 *\u00020\r2\u0006\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020\u0007H\u0000ø\u0001\u0000¢\u0006\u0004\b%\u0010&\"4\u0010\u0000\u001a(\u0012\u0004\u0012\u00020\u0002\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0001¢\u0006\u0002\b\bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006'"}, d2 = {"defaultPlacementApproachInProgress", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Lkotlin/ParameterName;", "name", "lookaheadCoordinates", "", "Lkotlin/ExtensionFunctionType;", "LookaheadScope", "", "content", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/LookaheadScope;", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/ui/UiComposable;", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "approachLayout", "Landroidx/compose/ui/Modifier;", "isMeasurementApproachInProgress", "Landroidx/compose/ui/unit/IntSize;", "lookaheadSize", "isPlacementApproachInProgress", "approachMeasure", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/ApproachMeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "localLookaheadPositionOf", "Landroidx/compose/ui/geometry/Offset;", "coordinates", "sourceCoordinates", "relativeToSource", "includeMotionFrameOfReference", "localLookaheadPositionOf-Fgt4K4Q", "(Landroidx/compose/ui/layout/LookaheadScope;Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/layout/LayoutCoordinates;JZ)J", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LookaheadScopeKt {
    private static final kotlin.jvm.functions.Function2<androidx.compose.ui.layout.Placeable.PlacementScope, androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> defaultPlacementApproachInProgress = null;

    static {
            androidx.compose.ui.layout.LookaheadScopeKt$defaultPlacementApproachInProgress$1 r0 = androidx.compose.ui.layout.LookaheadScopeKt$defaultPlacementApproachInProgress$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.layout.LookaheadScopeKt.defaultPlacementApproachInProgress = r0
            return
    }

    public static final void LookaheadScope(kotlin.jvm.functions.Function3<? super androidx.compose.ui.layout.LookaheadScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r5, androidx.compose.runtime.Composer r6, int r7) {
            r0 = -1078066484(0xffffffffbfbe02cc, float:-1.4844604)
            androidx.compose.runtime.Composer r6 = r6.startRestartGroup(r0)
            java.lang.String r1 = "C(LookaheadScope)51@2069L33,52@2107L484:LookaheadScope.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r1)
            r1 = r7 & 6
            r2 = 2
            if (r1 != 0) goto L1c
            boolean r1 = r6.changedInstance(r5)
            if (r1 == 0) goto L19
            r1 = 4
            goto L1a
        L19:
            r1 = r2
        L1a:
            r1 = r1 | r7
            goto L1d
        L1c:
            r1 = r7
        L1d:
            r3 = r1 & 3
            if (r3 != r2) goto L2d
            boolean r2 = r6.getSkipping()
            if (r2 != 0) goto L28
            goto L2d
        L28:
            r6.skipToGroupEnd()
            goto Lba
        L2d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L39
            r2 = -1
            java.lang.String r3 = "androidx.compose.ui.layout.LookaheadScope (LookaheadScope.kt:50)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L39:
            r0 = 2062858814(0x7af4ba3e, float:6.3534894E35)
            java.lang.String r2 = "CC(remember):LookaheadScope.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r0, r2)
            java.lang.Object r0 = r6.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r0 != r2) goto L57
            androidx.compose.ui.layout.LookaheadScopeImpl r0 = new androidx.compose.ui.layout.LookaheadScopeImpl
            r2 = 1
            r3 = 0
            r0.<init>(r3, r2, r3)
            r6.updateRememberedValue(r0)
        L57:
            androidx.compose.ui.layout.LookaheadScopeImpl r0 = (androidx.compose.ui.layout.LookaheadScopeImpl) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            androidx.compose.ui.layout.LookaheadScopeKt$LookaheadScope$1 r2 = androidx.compose.ui.layout.LookaheadScopeKt$LookaheadScope$1.INSTANCE
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r3 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r4 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r3, r4)
            androidx.compose.runtime.Applier r3 = r6.getApplier()
            boolean r3 = r3 instanceof androidx.compose.runtime.Applier
            if (r3 != 0) goto L73
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L73:
            r6.startReusableNode()
            boolean r3 = r6.getInserting()
            if (r3 == 0) goto L80
            r6.createNode(r2)
            goto L83
        L80:
            r6.useNode()
        L83:
            androidx.compose.runtime.Composer r2 = androidx.compose.runtime.Updater.m3333constructorimpl(r6)
            androidx.compose.ui.layout.LookaheadScopeKt$LookaheadScope$2$1 r3 = androidx.compose.ui.layout.LookaheadScopeKt$LookaheadScope$2$1.INSTANCE
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.runtime.Updater.m3337initimpl(r2, r3)
            androidx.compose.ui.layout.LookaheadScopeKt$LookaheadScope$2$2 r3 = androidx.compose.ui.layout.LookaheadScopeKt$LookaheadScope$2$2.INSTANCE
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            androidx.compose.runtime.Updater.m3340setimpl(r2, r0, r3)
            r2 = 1405016920(0x53bedb58, float:1.6394475E12)
            java.lang.String r3 = "C64@2566L9:LookaheadScope.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r6, r2, r3)
            int r1 = r1 << 3
            r1 = r1 & 112(0x70, float:1.57E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r5.invoke(r0, r6, r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            r6.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r6)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lba
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lba:
            androidx.compose.runtime.ScopeUpdateScope r6 = r6.endRestartGroup()
            if (r6 == 0) goto Lca
            androidx.compose.ui.layout.LookaheadScopeKt$LookaheadScope$4 r0 = new androidx.compose.ui.layout.LookaheadScopeKt$LookaheadScope$4
            r0.<init>(r5, r7)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r6.updateScope(r0)
        Lca:
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function2 access$getDefaultPlacementApproachInProgress$p() {
            kotlin.jvm.functions.Function2<androidx.compose.ui.layout.Placeable$PlacementScope, androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> r0 = androidx.compose.ui.layout.LookaheadScopeKt.defaultPlacementApproachInProgress
            return r0
    }

    public static final androidx.compose.ui.Modifier approachLayout(androidx.compose.ui.Modifier r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntSize, java.lang.Boolean> r2, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.Placeable.PlacementScope, ? super androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> r3, kotlin.jvm.functions.Function3<? super androidx.compose.ui.layout.ApproachMeasureScope, ? super androidx.compose.ui.layout.Measurable, ? super androidx.compose.ui.unit.Constraints, ? extends androidx.compose.ui.layout.MeasureResult> r4) {
            androidx.compose.ui.layout.ApproachLayoutElement r0 = new androidx.compose.ui.layout.ApproachLayoutElement
            r0.<init>(r4, r2, r3)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            return r1
    }

    public static /* synthetic */ androidx.compose.ui.Modifier approachLayout$default(androidx.compose.ui.Modifier r0, kotlin.jvm.functions.Function1 r1, kotlin.jvm.functions.Function2 r2, kotlin.jvm.functions.Function3 r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L6
            kotlin.jvm.functions.Function2<androidx.compose.ui.layout.Placeable$PlacementScope, androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> r2 = androidx.compose.ui.layout.LookaheadScopeKt.defaultPlacementApproachInProgress
        L6:
            androidx.compose.ui.Modifier r0 = approachLayout(r0, r1, r2, r3)
            return r0
    }

    /* renamed from: localLookaheadPositionOf-Fgt4K4Q  reason: not valid java name */
    public static final long m5204localLookaheadPositionOfFgt4K4Q(androidx.compose.ui.layout.LookaheadScope r0, androidx.compose.ui.layout.LayoutCoordinates r1, androidx.compose.ui.layout.LayoutCoordinates r2, long r3, boolean r5) {
            androidx.compose.ui.layout.LayoutCoordinates r1 = r0.toLookaheadCoordinates(r1)
            androidx.compose.ui.layout.LayoutCoordinates r0 = r0.toLookaheadCoordinates(r2)
            boolean r2 = r1 instanceof androidx.compose.ui.layout.LookaheadLayoutCoordinates
            if (r2 == 0) goto L11
            long r0 = r1.mo5185localPositionOfS_NoaFU(r0, r3, r5)
            goto L22
        L11:
            boolean r2 = r0 instanceof androidx.compose.ui.layout.LookaheadLayoutCoordinates
            if (r2 == 0) goto L1e
            long r0 = r0.mo5185localPositionOfS_NoaFU(r1, r3, r5)
            long r0 = androidx.compose.ui.geometry.Offset.m3608unaryMinusF1C5BW0(r0)
            goto L22
        L1e:
            long r0 = r1.mo5185localPositionOfS_NoaFU(r1, r3, r5)
        L22:
            return r0
    }
}
