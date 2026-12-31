package androidx.compose.foundation.layout;
/* compiled from: WindowInsetsSize.kt */
@kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BE\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n\u0012\u001d\u0010\u000b\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\n¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0096\u0002J\b\u0010\u001c\u001a\u00020\u000eH\u0016J\u0010\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J&\u0010 \u001a\u00020!*\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016ø\u0001\u0000¢\u0006\u0004\b'\u0010(R%\u0010\u000b\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006)"}, d2 = {"Landroidx/compose/foundation/layout/DerivedHeightModifier;", "Landroidx/compose/ui/layout/LayoutModifier;", "Landroidx/compose/ui/modifier/ModifierLocalConsumer;", "Landroidx/compose/ui/platform/InspectorValueInfo;", "insets", "Landroidx/compose/foundation/layout/WindowInsets;", "inspectorInfo", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "heightCalc", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/Density;", "", "(Landroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "<set-?>", "unconsumedInsets", "getUnconsumedInsets", "()Landroidx/compose/foundation/layout/WindowInsets;", "setUnconsumedInsets", "(Landroidx/compose/foundation/layout/WindowInsets;)V", "unconsumedInsets$delegate", "Landroidx/compose/runtime/MutableState;", "equals", "", "other", "", "hashCode", "onModifierLocalsUpdated", "scope", "Landroidx/compose/ui/modifier/ModifierLocalReadScope;", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DerivedHeightModifier extends androidx.compose.ui.platform.InspectorValueInfo implements androidx.compose.ui.layout.LayoutModifier, androidx.compose.ui.modifier.ModifierLocalConsumer {
    private final kotlin.jvm.functions.Function2<androidx.compose.foundation.layout.WindowInsets, androidx.compose.ui.unit.Density, java.lang.Integer> heightCalc;
    private final androidx.compose.foundation.layout.WindowInsets insets;
    private final androidx.compose.runtime.MutableState unconsumedInsets$delegate;

    public DerivedHeightModifier(androidx.compose.foundation.layout.WindowInsets r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r2, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.layout.WindowInsets, ? super androidx.compose.ui.unit.Density, java.lang.Integer> r3) {
            r0 = this;
            r0.<init>(r2)
            r0.insets = r1
            r0.heightCalc = r3
            r2 = 0
            r3 = 2
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r2, r3, r2)
            r0.unconsumedInsets$delegate = r1
            return
    }

    private final androidx.compose.foundation.layout.WindowInsets getUnconsumedInsets() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.unconsumedInsets$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.layout.WindowInsets r0 = (androidx.compose.foundation.layout.WindowInsets) r0
            return r0
    }

    private final void setUnconsumedInsets(androidx.compose.foundation.layout.WindowInsets r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.unconsumedInsets$delegate
            r0.setValue(r2)
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.DerivedHeightModifier
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.layout.WindowInsets r1 = r4.insets
            androidx.compose.foundation.layout.DerivedHeightModifier r5 = (androidx.compose.foundation.layout.DerivedHeightModifier) r5
            androidx.compose.foundation.layout.WindowInsets r3 = r5.insets
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto L1d
            kotlin.jvm.functions.Function2<androidx.compose.foundation.layout.WindowInsets, androidx.compose.ui.unit.Density, java.lang.Integer> r1 = r4.heightCalc
            kotlin.jvm.functions.Function2<androidx.compose.foundation.layout.WindowInsets, androidx.compose.ui.unit.Density, java.lang.Integer> r5 = r5.heightCalc
            if (r1 != r5) goto L1d
            goto L1e
        L1d:
            r0 = r2
        L1e:
            return r0
    }

    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r2.insets
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            kotlin.jvm.functions.Function2<androidx.compose.foundation.layout.WindowInsets, androidx.compose.ui.unit.Density, java.lang.Integer> r1 = r2.heightCalc
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo64measure3p2s80s(androidx.compose.ui.layout.MeasureScope r10, androidx.compose.ui.layout.Measurable r11, long r12) {
            r9 = this;
            kotlin.jvm.functions.Function2<androidx.compose.foundation.layout.WindowInsets, androidx.compose.ui.unit.Density, java.lang.Integer> r0 = r9.heightCalc
            androidx.compose.foundation.layout.WindowInsets r1 = r9.getUnconsumedInsets()
            java.lang.Object r0 = r0.invoke(r1, r10)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != 0) goto L22
            androidx.compose.foundation.layout.DerivedHeightModifier$measure$1 r11 = androidx.compose.foundation.layout.DerivedHeightModifier$measure$1.INSTANCE
            r4 = r11
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r10
            androidx.compose.ui.layout.MeasureResult r10 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r10
        L22:
            r7 = 3
            r8 = 0
            r3 = 0
            r4 = 0
            r1 = r12
            r5 = r0
            r6 = r0
            long r12 = androidx.compose.ui.unit.Constraints.m6243copyZbe2FdA$default(r1, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.layout.Placeable r11 = r11.mo5175measureBRTryo0(r12)
            int r2 = r11.getWidth()
            androidx.compose.foundation.layout.DerivedHeightModifier$measure$2 r12 = new androidx.compose.foundation.layout.DerivedHeightModifier$measure$2
            r12.<init>(r11)
            r5 = r12
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r6 = 4
            r7 = 0
            r4 = 0
            r1 = r10
            r3 = r0
            androidx.compose.ui.layout.MeasureResult r10 = androidx.compose.ui.layout.MeasureScope.layout$default(r1, r2, r3, r4, r5, r6, r7)
            return r10
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalConsumer
    public void onModifierLocalsUpdated(androidx.compose.ui.modifier.ModifierLocalReadScope r3) {
            r2 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r2.insets
            androidx.compose.ui.modifier.ProvidableModifierLocal r1 = androidx.compose.foundation.layout.WindowInsetsPaddingKt.getModifierLocalConsumedWindowInsets()
            androidx.compose.ui.modifier.ModifierLocal r1 = (androidx.compose.ui.modifier.ModifierLocal) r1
            java.lang.Object r3 = r3.getCurrent(r1)
            androidx.compose.foundation.layout.WindowInsets r3 = (androidx.compose.foundation.layout.WindowInsets) r3
            androidx.compose.foundation.layout.WindowInsets r3 = androidx.compose.foundation.layout.WindowInsetsKt.exclude(r0, r3)
            r2.setUnconsumedInsets(r3)
            return
    }
}
