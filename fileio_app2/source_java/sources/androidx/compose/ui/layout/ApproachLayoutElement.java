package androidx.compose.ui.layout;
/* compiled from: LookaheadScope.kt */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u008c\u0001\u0012A\u0010\u0003\u001a=\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0004¢\u0006\u0002\b\r\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f\u0012.\b\u0002\u0010\u0012\u001a(\u0012\u0004\u0012\u00020\u0014\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\r¢\u0006\u0002\u0010\u0017JD\u0010\u001c\u001a=\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0004¢\u0006\u0002\b\rHÆ\u0003J\u0015\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fHÆ\u0003J/\u0010\u001e\u001a(\u0012\u0004\u0012\u00020\u0014\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\rHÆ\u0003J\u0094\u0001\u0010\u001f\u001a\u00020\u00002C\b\u0002\u0010\u0003\u001a=\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0004¢\u0006\u0002\b\r2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2.\b\u0002\u0010\u0012\u001a(\u0012\u0004\u0012\u00020\u0014\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\rHÆ\u0001J\b\u0010 \u001a\u00020\u0002H\u0016J\u0013\u0010!\u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u0002H\u0016J\f\u0010+\u001a\u00020)*\u00020,H\u0016RL\u0010\u0003\u001a=\u0012\u0004\u0012\u00020\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\u0004¢\u0006\u0002\b\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001aR7\u0010\u0012\u001a(\u0012\u0004\u0012\u00020\u0014\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\r¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u001b¨\u0006-"}, d2 = {"Landroidx/compose/ui/layout/ApproachLayoutElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/layout/ApproachLayoutModifierNodeImpl;", "approachMeasure", "Lkotlin/Function3;", "Landroidx/compose/ui/layout/ApproachMeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "Lkotlin/ParameterName;", "name", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "Lkotlin/ExtensionFunctionType;", "isMeasurementApproachInProgress", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/IntSize;", "", "isPlacementApproachInProgress", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "lookaheadCoordinates", "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "getApproachMeasure", "()Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function2;", "component1", "component2", "component3", "copy", "create", "equals", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ApproachLayoutElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.ui.layout.ApproachLayoutModifierNodeImpl> {
    private final kotlin.jvm.functions.Function3<androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> approachMeasure;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, java.lang.Boolean> isMeasurementApproachInProgress;
    private final kotlin.jvm.functions.Function2<androidx.compose.ui.layout.Placeable.PlacementScope, androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> isPlacementApproachInProgress;

    public ApproachLayoutElement(kotlin.jvm.functions.Function3<? super androidx.compose.ui.layout.ApproachMeasureScope, ? super androidx.compose.ui.layout.Measurable, ? super androidx.compose.ui.unit.Constraints, ? extends androidx.compose.ui.layout.MeasureResult> r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntSize, java.lang.Boolean> r2, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.Placeable.PlacementScope, ? super androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> r3) {
            r0 = this;
            r0.<init>()
            r0.approachMeasure = r1
            r0.isMeasurementApproachInProgress = r2
            r0.isPlacementApproachInProgress = r3
            return
    }

    public /* synthetic */ ApproachLayoutElement(kotlin.jvm.functions.Function3 r1, kotlin.jvm.functions.Function1 r2, kotlin.jvm.functions.Function2 r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L8
            kotlin.jvm.functions.Function2 r3 = androidx.compose.ui.layout.LookaheadScopeKt.access$getDefaultPlacementApproachInProgress$p()
        L8:
            r0.<init>(r1, r2, r3)
            return
    }

    public static /* synthetic */ androidx.compose.ui.layout.ApproachLayoutElement copy$default(androidx.compose.ui.layout.ApproachLayoutElement r0, kotlin.jvm.functions.Function3 r1, kotlin.jvm.functions.Function1 r2, kotlin.jvm.functions.Function2 r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            kotlin.jvm.functions.Function3<androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> r1 = r0.approachMeasure
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, java.lang.Boolean> r2 = r0.isMeasurementApproachInProgress
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            kotlin.jvm.functions.Function2<androidx.compose.ui.layout.Placeable$PlacementScope, androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> r3 = r0.isPlacementApproachInProgress
        L12:
            androidx.compose.ui.layout.ApproachLayoutElement r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final kotlin.jvm.functions.Function3<androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> component1() {
            r1 = this;
            kotlin.jvm.functions.Function3<androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> r0 = r1.approachMeasure
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, java.lang.Boolean> component2() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, java.lang.Boolean> r0 = r1.isMeasurementApproachInProgress
            return r0
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.layout.Placeable.PlacementScope, androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> component3() {
            r1 = this;
            kotlin.jvm.functions.Function2<androidx.compose.ui.layout.Placeable$PlacementScope, androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> r0 = r1.isPlacementApproachInProgress
            return r0
    }

    public final androidx.compose.ui.layout.ApproachLayoutElement copy(kotlin.jvm.functions.Function3<? super androidx.compose.ui.layout.ApproachMeasureScope, ? super androidx.compose.ui.layout.Measurable, ? super androidx.compose.ui.unit.Constraints, ? extends androidx.compose.ui.layout.MeasureResult> r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntSize, java.lang.Boolean> r3, kotlin.jvm.functions.Function2<? super androidx.compose.ui.layout.Placeable.PlacementScope, ? super androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> r4) {
            r1 = this;
            androidx.compose.ui.layout.ApproachLayoutElement r0 = new androidx.compose.ui.layout.ApproachLayoutElement
            r0.<init>(r2, r3, r4)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.ui.layout.ApproachLayoutModifierNodeImpl create() {
            r1 = this;
            androidx.compose.ui.layout.ApproachLayoutModifierNodeImpl r0 = r1.create2()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    /* renamed from: create  reason: avoid collision after fix types in other method */
    public androidx.compose.ui.layout.ApproachLayoutModifierNodeImpl create2() {
            r4 = this;
            androidx.compose.ui.layout.ApproachLayoutModifierNodeImpl r0 = new androidx.compose.ui.layout.ApproachLayoutModifierNodeImpl
            kotlin.jvm.functions.Function3<androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> r1 = r4.approachMeasure
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, java.lang.Boolean> r2 = r4.isMeasurementApproachInProgress
            kotlin.jvm.functions.Function2<androidx.compose.ui.layout.Placeable$PlacementScope, androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> r3 = r4.isPlacementApproachInProgress
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.layout.ApproachLayoutElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.layout.ApproachLayoutElement r5 = (androidx.compose.ui.layout.ApproachLayoutElement) r5
            kotlin.jvm.functions.Function3<androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> r1 = r4.approachMeasure
            kotlin.jvm.functions.Function3<androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> r3 = r5.approachMeasure
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, java.lang.Boolean> r1 = r4.isMeasurementApproachInProgress
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, java.lang.Boolean> r3 = r5.isMeasurementApproachInProgress
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            kotlin.jvm.functions.Function2<androidx.compose.ui.layout.Placeable$PlacementScope, androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> r1 = r4.isPlacementApproachInProgress
            kotlin.jvm.functions.Function2<androidx.compose.ui.layout.Placeable$PlacementScope, androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> r5 = r5.isPlacementApproachInProgress
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final kotlin.jvm.functions.Function3<androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> getApproachMeasure() {
            r1 = this;
            kotlin.jvm.functions.Function3<androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> r0 = r1.approachMeasure
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            kotlin.jvm.functions.Function3<androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> r0 = r2.approachMeasure
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, java.lang.Boolean> r1 = r2.isMeasurementApproachInProgress
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.jvm.functions.Function2<androidx.compose.ui.layout.Placeable$PlacementScope, androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> r1 = r2.isPlacementApproachInProgress
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "approachLayout"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "approachMeasure"
            kotlin.jvm.functions.Function3<androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> r2 = r3.approachMeasure
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "isMeasurementApproachInProgress"
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, java.lang.Boolean> r2 = r3.isMeasurementApproachInProgress
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            java.lang.String r0 = "isPlacementApproachInProgress"
            kotlin.jvm.functions.Function2<androidx.compose.ui.layout.Placeable$PlacementScope, androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> r1 = r3.isPlacementApproachInProgress
            r4.set(r0, r1)
            return
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, java.lang.Boolean> isMeasurementApproachInProgress() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, java.lang.Boolean> r0 = r1.isMeasurementApproachInProgress
            return r0
    }

    public final kotlin.jvm.functions.Function2<androidx.compose.ui.layout.Placeable.PlacementScope, androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> isPlacementApproachInProgress() {
            r1 = this;
            kotlin.jvm.functions.Function2<androidx.compose.ui.layout.Placeable$PlacementScope, androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> r0 = r1.isPlacementApproachInProgress
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ApproachLayoutElement(approachMeasure="
            r0.<init>(r1)
            kotlin.jvm.functions.Function3<androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> r1 = r2.approachMeasure
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", isMeasurementApproachInProgress="
            java.lang.StringBuilder r0 = r0.append(r1)
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, java.lang.Boolean> r1 = r2.isMeasurementApproachInProgress
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", isPlacementApproachInProgress="
            java.lang.StringBuilder r0 = r0.append(r1)
            kotlin.jvm.functions.Function2<androidx.compose.ui.layout.Placeable$PlacementScope, androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> r1 = r2.isPlacementApproachInProgress
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.ui.layout.ApproachLayoutModifierNodeImpl r1) {
            r0 = this;
            androidx.compose.ui.layout.ApproachLayoutModifierNodeImpl r1 = (androidx.compose.ui.layout.ApproachLayoutModifierNodeImpl) r1
            r0.update2(r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.ui.layout.ApproachLayoutModifierNodeImpl r2) {
            r1 = this;
            kotlin.jvm.functions.Function3<androidx.compose.ui.layout.ApproachMeasureScope, androidx.compose.ui.layout.Measurable, androidx.compose.ui.unit.Constraints, androidx.compose.ui.layout.MeasureResult> r0 = r1.approachMeasure
            r2.setMeasureBlock(r0)
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.IntSize, java.lang.Boolean> r0 = r1.isMeasurementApproachInProgress
            r2.setMeasurementApproachInProgress(r0)
            kotlin.jvm.functions.Function2<androidx.compose.ui.layout.Placeable$PlacementScope, androidx.compose.ui.layout.LayoutCoordinates, java.lang.Boolean> r0 = r1.isPlacementApproachInProgress
            r2.setPlacementApproachInProgress(r0)
            return
    }
}
