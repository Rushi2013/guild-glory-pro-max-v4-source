package androidx.compose.foundation.text;
/* compiled from: BasicText.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\b\u001a\u00020\t*\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/text/EmptyMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "()V", "placementBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "", "Lkotlin/ExtensionFunctionType;", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class EmptyMeasurePolicy implements androidx.compose.ui.layout.MeasurePolicy {
    public static final androidx.compose.foundation.text.EmptyMeasurePolicy INSTANCE = null;
    private static final kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable.PlacementScope, kotlin.Unit> placementBlock = null;

    static {
            androidx.compose.foundation.text.EmptyMeasurePolicy r0 = new androidx.compose.foundation.text.EmptyMeasurePolicy
            r0.<init>()
            androidx.compose.foundation.text.EmptyMeasurePolicy.INSTANCE = r0
            androidx.compose.foundation.text.EmptyMeasurePolicy$placementBlock$1 r0 = androidx.compose.foundation.text.EmptyMeasurePolicy$placementBlock$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.foundation.text.EmptyMeasurePolicy.placementBlock = r0
            return
    }

    private EmptyMeasurePolicy() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo38measure3p2s80s(androidx.compose.ui.layout.MeasureScope r8, java.util.List<? extends androidx.compose.ui.layout.Measurable> r9, long r10) {
            r7 = this;
            int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r10)
            int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r10)
            kotlin.jvm.functions.Function1<androidx.compose.ui.layout.Placeable$PlacementScope, kotlin.Unit> r4 = androidx.compose.foundation.text.EmptyMeasurePolicy.placementBlock
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r8
            androidx.compose.ui.layout.MeasureResult r8 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r8
    }
}
