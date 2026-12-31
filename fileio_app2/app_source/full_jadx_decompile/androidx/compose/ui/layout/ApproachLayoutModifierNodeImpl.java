package androidx.compose.ui.layout;
/* compiled from: LookaheadScope.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B{\u0012A\u0010\u0003\u001a=\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0004¢\u0006\u0002\b\r\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f\u0012\u001d\u0010\u0012\u001a\u0019\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\r¢\u0006\u0002\u0010\u0016J\u001a\u0010\u000e\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J&\u0010$\u001a\u00020\f*\u00020\u00052\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u0014\u0010\u0012\u001a\u00020\u0011*\u00020\u00142\u0006\u0010'\u001a\u00020\u0015H\u0016R&\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0017\"\u0004\b\u0018\u0010\u0019R1\u0010\u0012\u001a\u0019\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u001a\"\u0004\b\u001b\u0010\u001cRU\u0010\u0003\u001a=\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0004¢\u0006\u0002\b\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 \u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006("}, d2 = {"Landroidx/compose/ui/layout/ApproachLayoutModifierNodeImpl;", "Landroidx/compose/ui/layout/ApproachLayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "measureBlock", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/ApproachMeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Lkotlin/ParameterName;", "name", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "Lkotlin/ExtensionFunctionType;", "isMeasurementApproachInProgress", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/IntSize;", "", "isPlacementApproachInProgress", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "()Lkotlin/jvm/functions/Function1;", "setMeasurementApproachInProgress", "(Lkotlin/jvm/functions/Function1;)V", "()Lkotlin/jvm/functions/Function2;", "setPlacementApproachInProgress", "(Lkotlin/jvm/functions/Function2;)V", "getMeasureBlock", "()Lkotlin/jvm/functions/Function3;", "setMeasureBlock", "(Lkotlin/jvm/functions/Function3;)V", "lookaheadSize", "isMeasurementApproachInProgress-ozmzZPI", "(J)Z", "approachMeasure", "approachMeasure-3p2s80s", "(Landroidx/compose/ui/layout/ApproachMeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "lookaheadCoordinates", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ApproachLayoutModifierNodeImpl extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.layout.ApproachLayoutModifierNode {
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntSize, java.lang.Boolean> isMeasurementApproachInProgress;
    private kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.Placeable.PlacementScope, ? super androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> isPlacementApproachInProgress;
    private kotlin.jvm.functions.Function3<? super androidx.compose.ui.layout.ApproachMeasureScope, ? super androidx.compose.ui.layout.Measurable, ? super androidx.compose.ui.unit.Constraints, ? extends androidx.compose.ui.layout.MeasureResult> measureBlock;

    public ApproachLayoutModifierNodeImpl(kotlin.jvm.functions.Function3<? super androidx.compose.ui.layout.ApproachMeasureScope, ? super androidx.compose.ui.layout.Measurable, ? super androidx.compose.ui.unit.Constraints, ? extends androidx.compose.ui.layout.MeasureResult> r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntSize, java.lang.Boolean> r2, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.Placeable.PlacementScope, ? super androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> r3) {
            r0 = this;
            r0.<init>()
            r0.measureBlock = r1
            r0.isMeasurementApproachInProgress = r2
            r0.isPlacementApproachInProgress = r3
            return
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* renamed from: approachMeasure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo103approachMeasure3p2s80s(androidx.compose.ui.layout.ApproachMeasureScope r2, androidx.compose.ui.layout.Measurable r3, long r4) {
            r1 = this;
            kotlin.jvm.functions.Function3<? super androidx.compose.ui.layout.ApproachMeasureScope, ? super androidx.compose.ui.layout.Measurable, ? super androidx.compose.ui.unit.Constraints, ? extends androidx.compose.ui.layout.MeasureResult> r0 = r1.measureBlock
            androidx.compose.ui.unit.Constraints r4 = androidx.compose.ui.unit.Constraints.m6240boximpl(r4)
            java.lang.Object r2 = r0.invoke(r2, r3, r4)
            androidx.compose.ui.layout.MeasureResult r2 = (androidx.compose.ui.layout.MeasureResult) r2
            return r2
    }

    public final kotlin.jvm.functions.Function3<androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> getMeasureBlock() {
            r1 = this;
            kotlin.jvm.functions.Function3<? super androidx.compose.ui.layout.ApproachMeasureScope, ? super androidx.compose.ui.layout.Measurable, ? super androidx.compose.ui.unit.Constraints, ? extends androidx.compose.ui.layout.MeasureResult> r0 = r1.measureBlock
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, java.lang.Boolean> isMeasurementApproachInProgress() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntSize, java.lang.Boolean> r0 = r1.isMeasurementApproachInProgress
            return r0
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    /* renamed from: isMeasurementApproachInProgress-ozmzZPI */
    public boolean mo104isMeasurementApproachInProgressozmzZPI(long r2) {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntSize, java.lang.Boolean> r0 = r1.isMeasurementApproachInProgress
            androidx.compose.ui.unit.IntSize r2 = androidx.compose.ui.unit.IntSize.m6461boximpl(r2)
            java.lang.Object r2 = r0.invoke(r2)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            return r2
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.layout.Placeable.PlacementScope, androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> isPlacementApproachInProgress() {
            r1 = this;
            kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.Placeable$PlacementScope, ? super androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> r0 = r1.isPlacementApproachInProgress
            return r0
    }

    @Override // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public boolean isPlacementApproachInProgress(androidx.compose.ui.layout.Placeable.PlacementScope r2, androidx.compose.ui.layout.LayoutCoordinates r3) {
            r1 = this;
            kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.Placeable$PlacementScope, ? super androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> r0 = r1.isPlacementApproachInProgress
            java.lang.Object r2 = r0.invoke(r2, r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            return r2
    }

    public final void setMeasureBlock(kotlin.jvm.functions.Function3<? super androidx.compose.ui.layout.ApproachMeasureScope, ? super androidx.compose.ui.layout.Measurable, ? super androidx.compose.ui.unit.Constraints, ? extends androidx.compose.ui.layout.MeasureResult> r1) {
            r0 = this;
            r0.measureBlock = r1
            return
    }

    public final void setMeasurementApproachInProgress(kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntSize, java.lang.Boolean> r1) {
            r0 = this;
            r0.isMeasurementApproachInProgress = r1
            return
    }

    public final void setPlacementApproachInProgress(kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.Placeable.PlacementScope, ? super androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> r1) {
            r0 = this;
            r0.isPlacementApproachInProgress = r1
            return
    }
}
