package androidx.compose.material3.carousel;
/* compiled from: Carousel.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001BM\u00126\u0010\u0002\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0003\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0002\u0010\fJ\u001c\u0010\u0018\u001a\u00020\u0019*\u00020\u001a2\u0006\u0010\u0007\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0016R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R>\u0010\u0002\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R+\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Landroidx/compose/material3/carousel/CarouselPageSize;", "Landroidx/compose/foundation/pager/PageSize;", "keylineList", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "availableSpace", "itemSpacing", "Landroidx/compose/material3/carousel/KeylineList;", "beforeContentPadding", "afterContentPadding", "(Lkotlin/jvm/functions/Function2;FF)V", "strategy", "Landroidx/compose/material3/carousel/Strategy;", "getStrategy", "()Landroidx/compose/material3/carousel/Strategy;", "<set-?>", "strategyState", "getStrategyState", "setStrategyState", "(Landroidx/compose/material3/carousel/Strategy;)V", "strategyState$delegate", "Landroidx/compose/runtime/MutableState;", "calculateMainAxisPageSize", "", "Landroidx/compose/ui/unit/Density;", "pageSpacing", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CarouselPageSize implements androidx.compose.foundation.pager.PageSize {
    public static final int $stable = 0;
    private final float afterContentPadding;
    private final float beforeContentPadding;
    private final kotlin.jvm.functions.Function2<java.lang.Float, java.lang.Float, androidx.compose.material3.carousel.KeylineList> keylineList;
    private final androidx.compose.runtime.MutableState strategyState$delegate;

    static {
            return
    }

    public CarouselPageSize(kotlin.jvm.functions.Function2<? super java.lang.Float, ? super java.lang.Float, androidx.compose.material3.carousel.KeylineList> r1, float r2, float r3) {
            r0 = this;
            r0.<init>()
            r0.keylineList = r1
            r0.beforeContentPadding = r2
            r0.afterContentPadding = r3
            androidx.compose.material3.carousel.Strategy$Companion r1 = androidx.compose.material3.carousel.Strategy.Companion
            androidx.compose.material3.carousel.Strategy r1 = r1.getEmpty()
            r2 = 0
            r3 = 2
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r2, r3, r2)
            r0.strategyState$delegate = r1
            return
    }

    private final androidx.compose.material3.carousel.Strategy getStrategyState() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.strategyState$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.material3.carousel.Strategy r0 = (androidx.compose.material3.carousel.Strategy) r0
            return r0
    }

    private final void setStrategyState(androidx.compose.material3.carousel.Strategy r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.strategyState$delegate
            r0.setValue(r2)
            return
    }

    @Override // androidx.compose.foundation.pager.PageSize
    public int calculateMainAxisPageSize(androidx.compose.ui.unit.Density r7, int r8, int r9) {
            r6 = this;
            kotlin.jvm.functions.Function2<java.lang.Float, java.lang.Float, androidx.compose.material3.carousel.KeylineList> r7 = r6.keylineList
            float r2 = (float) r8
            java.lang.Float r0 = java.lang.Float.valueOf(r2)
            float r3 = (float) r9
            java.lang.Float r9 = java.lang.Float.valueOf(r3)
            java.lang.Object r7 = r7.invoke(r0, r9)
            r1 = r7
            androidx.compose.material3.carousel.KeylineList r1 = (androidx.compose.material3.carousel.KeylineList) r1
            androidx.compose.material3.carousel.Strategy r7 = new androidx.compose.material3.carousel.Strategy
            float r4 = r6.beforeContentPadding
            float r5 = r6.afterContentPadding
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r6.setStrategyState(r7)
            androidx.compose.material3.carousel.Strategy r7 = r6.getStrategy()
            boolean r7 = r7.isValid()
            if (r7 == 0) goto L36
            androidx.compose.material3.carousel.Strategy r7 = r6.getStrategy()
            float r7 = r7.getItemMainAxisSize()
            int r8 = kotlin.math.MathKt.roundToInt(r7)
        L36:
            return r8
    }

    public final androidx.compose.material3.carousel.Strategy getStrategy() {
            r1 = this;
            androidx.compose.material3.carousel.Strategy r0 = r1.getStrategyState()
            return r0
    }
}
