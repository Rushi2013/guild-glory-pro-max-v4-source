package androidx.compose.foundation.layout;
/* compiled from: WindowInsetsPadding.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0096\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016J&\u0010\"\u001a\u00020#*\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016ø\u0001\u0000¢\u0006\u0004\b)\u0010*R+\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0006R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R+\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0016\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006+"}, d2 = {"Landroidx/compose/foundation/layout/InsetsPaddingModifier;", "Landroidx/compose/ui/layout/LayoutModifier;", "Landroidx/compose/ui/modifier/ModifierLocalConsumer;", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", "Landroidx/compose/foundation/layout/WindowInsets;", "insets", "(Landroidx/compose/foundation/layout/WindowInsets;)V", "<set-?>", "consumedInsets", "getConsumedInsets", "()Landroidx/compose/foundation/layout/WindowInsets;", "setConsumedInsets", "consumedInsets$delegate", "Landroidx/compose/runtime/MutableState;", "key", "Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "getKey", "()Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "unconsumedInsets", "getUnconsumedInsets", "setUnconsumedInsets", "unconsumedInsets$delegate", "value", "getValue", "equals", "", "other", "", "hashCode", "", "onModifierLocalsUpdated", "", "scope", "Landroidx/compose/ui/modifier/ModifierLocalReadScope;", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InsetsPaddingModifier implements androidx.compose.ui.layout.LayoutModifier, androidx.compose.ui.modifier.ModifierLocalConsumer, androidx.compose.ui.modifier.ModifierLocalProvider<androidx.compose.foundation.layout.WindowInsets> {
    public static final int $stable = 0;
    private final androidx.compose.runtime.MutableState consumedInsets$delegate;
    private final androidx.compose.foundation.layout.WindowInsets insets;
    private final androidx.compose.runtime.MutableState unconsumedInsets$delegate;

    static {
            return
    }

    public InsetsPaddingModifier(androidx.compose.foundation.layout.WindowInsets r4) {
            r3 = this;
            r3.<init>()
            r3.insets = r4
            r0 = 0
            r1 = 2
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r0, r1, r0)
            r3.unconsumedInsets$delegate = r2
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r0, r1, r0)
            r3.consumedInsets$delegate = r4
            return
    }

    private final androidx.compose.foundation.layout.WindowInsets getConsumedInsets() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.consumedInsets$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.layout.WindowInsets r0 = (androidx.compose.foundation.layout.WindowInsets) r0
            return r0
    }

    private final androidx.compose.foundation.layout.WindowInsets getUnconsumedInsets() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.unconsumedInsets$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.layout.WindowInsets r0 = (androidx.compose.foundation.layout.WindowInsets) r0
            return r0
    }

    private final void setConsumedInsets(androidx.compose.foundation.layout.WindowInsets r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.consumedInsets$delegate
            r0.setValue(r2)
            return
    }

    private final void setUnconsumedInsets(androidx.compose.foundation.layout.WindowInsets r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.unconsumedInsets$delegate
            r0.setValue(r2)
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r2 instanceof androidx.compose.foundation.layout.InsetsPaddingModifier
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            androidx.compose.foundation.layout.InsetsPaddingModifier r2 = (androidx.compose.foundation.layout.InsetsPaddingModifier) r2
            androidx.compose.foundation.layout.WindowInsets r2 = r2.insets
            androidx.compose.foundation.layout.WindowInsets r0 = r1.insets
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            return r2
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    public androidx.compose.ui.modifier.ProvidableModifierLocal<androidx.compose.foundation.layout.WindowInsets> getKey() {
            r1 = this;
            androidx.compose.ui.modifier.ProvidableModifierLocal r0 = androidx.compose.foundation.layout.WindowInsetsPaddingKt.getModifierLocalConsumedWindowInsets()
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    public androidx.compose.foundation.layout.WindowInsets getValue() {
            r1 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r1.getConsumedInsets()
            return r0
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalProvider
    public /* bridge */ /* synthetic */ androidx.compose.foundation.layout.WindowInsets getValue() {
            r1 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r1.getValue()
            return r0
    }

    public int hashCode() {
            r1 = this;
            androidx.compose.foundation.layout.WindowInsets r0 = r1.insets
            int r0 = r0.hashCode()
            return r0
    }

    @Override // androidx.compose.ui.layout.LayoutModifier
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo64measure3p2s80s(androidx.compose.ui.layout.MeasureScope r11, androidx.compose.ui.layout.Measurable r12, long r13) {
            r10 = this;
            androidx.compose.foundation.layout.WindowInsets r2 = r10.getUnconsumedInsets()
            r3 = r11
            androidx.compose.ui.unit.Density r3 = (androidx.compose.ui.unit.Density) r3
            androidx.compose.ui.unit.LayoutDirection r4 = r11.getLayoutDirection()
            int r2 = r2.getLeft(r3, r4)
            androidx.compose.foundation.layout.WindowInsets r4 = r10.getUnconsumedInsets()
            int r4 = r4.getTop(r3)
            androidx.compose.foundation.layout.WindowInsets r5 = r10.getUnconsumedInsets()
            androidx.compose.ui.unit.LayoutDirection r6 = r11.getLayoutDirection()
            int r5 = r5.getRight(r3, r6)
            androidx.compose.foundation.layout.WindowInsets r6 = r10.getUnconsumedInsets()
            int r3 = r6.getBottom(r3)
            int r5 = r5 + r2
            int r3 = r3 + r4
            int r6 = -r5
            int r7 = -r3
            long r6 = androidx.compose.ui.unit.ConstraintsKt.m6271offsetNN6EwU(r13, r6, r7)
            androidx.compose.ui.layout.Placeable r6 = r12.mo5175measureBRTryo0(r6)
            int r7 = r6.getWidth()
            int r7 = r7 + r5
            int r5 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r13, r7)
            int r7 = r6.getHeight()
            int r7 = r7 + r3
            int r0 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r13, r7)
            androidx.compose.foundation.layout.InsetsPaddingModifier$measure$1 r1 = new androidx.compose.foundation.layout.InsetsPaddingModifier$measure$1
            r1.<init>(r6, r2, r4)
            r7 = r1
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r8 = 4
            r9 = 0
            r6 = 0
            r3 = r11
            r4 = r5
            r5 = r0
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalConsumer
    public void onModifierLocalsUpdated(androidx.compose.ui.modifier.ModifierLocalReadScope r2) {
            r1 = this;
            androidx.compose.ui.modifier.ProvidableModifierLocal r0 = androidx.compose.foundation.layout.WindowInsetsPaddingKt.getModifierLocalConsumedWindowInsets()
            androidx.compose.ui.modifier.ModifierLocal r0 = (androidx.compose.ui.modifier.ModifierLocal) r0
            java.lang.Object r2 = r2.getCurrent(r0)
            androidx.compose.foundation.layout.WindowInsets r2 = (androidx.compose.foundation.layout.WindowInsets) r2
            androidx.compose.foundation.layout.WindowInsets r0 = r1.insets
            androidx.compose.foundation.layout.WindowInsets r0 = androidx.compose.foundation.layout.WindowInsetsKt.exclude(r0, r2)
            r1.setUnconsumedInsets(r0)
            androidx.compose.foundation.layout.WindowInsets r0 = r1.insets
            androidx.compose.foundation.layout.WindowInsets r2 = androidx.compose.foundation.layout.WindowInsetsKt.union(r2, r0)
            r1.setConsumedInsets(r2)
            return
    }
}
