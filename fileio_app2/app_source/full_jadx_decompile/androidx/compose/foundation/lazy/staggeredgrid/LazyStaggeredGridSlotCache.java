package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridDsl.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B$\u0012\u001d\u0010\u0002\u001a\u0019\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0002\b\u0007¢\u0006\u0002\u0010\bJ\"\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0005H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\t\u001a\u00020\u0005X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R%\u0010\u0002\u001a\u0019\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0002\b\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlotCache;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyGridStaggeredGridSlotsProvider;", "calculation", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;)V", "cachedConstraints", "J", "cachedDensity", "", "cachedSizes", "invoke", "density", "constraints", "invoke-0kLqBqw", "(Landroidx/compose/ui/unit/Density;J)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LazyStaggeredGridSlotCache implements androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider {
    private long cachedConstraints;
    private float cachedDensity;
    private androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots cachedSizes;
    private final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.Density, androidx.compose.ui.unit.Constraints, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots> calculation;

    public LazyStaggeredGridSlotCache(kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.Density, ? super androidx.compose.ui.unit.Constraints, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots> r7) {
            r6 = this;
            r6.<init>()
            r6.calculation = r7
            r4 = 15
            r5 = 0
            r0 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r0, r1, r2, r3, r4, r5)
            r6.cachedConstraints = r0
            return
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyGridStaggeredGridSlotsProvider
    /* renamed from: invoke-0kLqBqw */
    public androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots mo875invoke0kLqBqw(androidx.compose.ui.unit.Density r3, long r4) {
            r2 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r0 = r2.cachedSizes
            if (r0 == 0) goto L1c
            long r0 = r2.cachedConstraints
            boolean r0 = androidx.compose.ui.unit.Constraints.m6245equalsimpl0(r0, r4)
            if (r0 == 0) goto L1c
            float r0 = r2.cachedDensity
            float r1 = r3.getDensity()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L1c
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r3 = r2.cachedSizes
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            return r3
        L1c:
            r2.cachedConstraints = r4
            float r0 = r3.getDensity()
            r2.cachedDensity = r0
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.Density, androidx.compose.ui.unit.Constraints, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots> r0 = r2.calculation
            androidx.compose.ui.unit.Constraints r4 = androidx.compose.ui.unit.Constraints.m6240boximpl(r4)
            java.lang.Object r3 = r0.invoke(r3, r4)
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots r3 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSlots) r3
            r2.cachedSizes = r3
            return r3
    }
}
