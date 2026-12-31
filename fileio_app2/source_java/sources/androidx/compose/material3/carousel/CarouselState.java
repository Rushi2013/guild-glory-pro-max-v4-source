package androidx.compose.material3.carousel;
/* compiled from: CarouselState.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0016J?\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2'\u0010\u001e\u001a#\b\u0001\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0!\u0012\u0006\u0012\u0004\u0018\u00010\"0\u001f¢\u0006\u0002\b#H\u0096@¢\u0006\u0002\u0010$R\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR&\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00070\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Landroidx/compose/material3/carousel/CarouselState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "currentItem", "", "currentItemOffsetFraction", "", "itemCount", "Lkotlin/Function0;", "(IFLkotlin/jvm/functions/Function0;)V", "isScrollInProgress", "", "()Z", "itemCountState", "Landroidx/compose/runtime/MutableState;", "getItemCountState", "()Landroidx/compose/runtime/MutableState;", "setItemCountState", "(Landroidx/compose/runtime/MutableState;)V", "pagerState", "Landroidx/compose/foundation/pager/PagerState;", "getPagerState$material3_release", "()Landroidx/compose/foundation/pager/PagerState;", "setPagerState$material3_release", "(Landroidx/compose/foundation/pager/PagerState;)V", "dispatchRawDelta", "delta", "scroll", "", "scrollPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CarouselState implements androidx.compose.foundation.gestures.ScrollableState {
    public static final int $stable = 0;
    public static final androidx.compose.material3.carousel.CarouselState.Companion Companion = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.material3.carousel.CarouselState, ?> Saver = null;
    private androidx.compose.runtime.MutableState<kotlin.jvm.functions.Function0<java.lang.Integer>> itemCountState;
    private androidx.compose.foundation.pager.PagerState pagerState;

    /* compiled from: CarouselState.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/material3/carousel/CarouselState$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material3/carousel/CarouselState;", "getSaver", "()Landroidx/compose/runtime/saveable/Saver;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.material3.carousel.CarouselState, ?> getSaver() {
                r1 = this;
                androidx.compose.runtime.saveable.Saver r0 = androidx.compose.material3.carousel.CarouselState.access$getSaver$cp()
                return r0
        }
    }

    static {
            androidx.compose.material3.carousel.CarouselState$Companion r0 = new androidx.compose.material3.carousel.CarouselState$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.carousel.CarouselState.Companion = r0
            r0 = 8
            androidx.compose.material3.carousel.CarouselState.$stable = r0
            androidx.compose.material3.carousel.CarouselState$Companion$Saver$1 r0 = androidx.compose.material3.carousel.CarouselState$Companion$Saver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.material3.carousel.CarouselState$Companion$Saver$2 r1 = androidx.compose.material3.carousel.CarouselState$Companion$Saver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.ListSaverKt.listSaver(r0, r1)
            androidx.compose.material3.carousel.CarouselState.Saver = r0
            return
    }

    public CarouselState(int r3, float r4, kotlin.jvm.functions.Function0<java.lang.Integer> r5) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r1 = 2
            androidx.compose.runtime.MutableState r5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5, r0, r1, r0)
            r2.itemCountState = r5
            java.lang.Object r5 = r5.getValue()
            kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
            androidx.compose.foundation.pager.PagerState r3 = androidx.compose.foundation.pager.PagerStateKt.PagerState(r3, r4, r5)
            r2.pagerState = r3
            return
    }

    public /* synthetic */ CarouselState(int r1, float r2, kotlin.jvm.functions.Function0 r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r5 = r4 & 1
            if (r5 == 0) goto L5
            r1 = 0
        L5:
            r4 = r4 & 2
            if (r4 == 0) goto La
            r2 = 0
        La:
            r0.<init>(r1, r2, r3)
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.Saver access$getSaver$cp() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.material3.carousel.CarouselState, ?> r0 = androidx.compose.material3.carousel.CarouselState.Saver
            return r0
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public float dispatchRawDelta(float r2) {
            r1 = this;
            androidx.compose.foundation.pager.PagerState r0 = r1.pagerState
            float r2 = r0.dispatchRawDelta(r2)
            return r2
    }

    public final androidx.compose.runtime.MutableState<kotlin.jvm.functions.Function0<java.lang.Integer>> getItemCountState() {
            r1 = this;
            androidx.compose.runtime.MutableState<kotlin.jvm.functions.Function0<java.lang.Integer>> r0 = r1.itemCountState
            return r0
    }

    public final androidx.compose.foundation.pager.PagerState getPagerState$material3_release() {
            r1 = this;
            androidx.compose.foundation.pager.PagerState r0 = r1.pagerState
            return r0
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public boolean isScrollInProgress() {
            r1 = this;
            androidx.compose.foundation.pager.PagerState r0 = r1.pagerState
            boolean r0 = r0.isScrollInProgress()
            return r0
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public java.lang.Object scroll(androidx.compose.foundation.MutatePriority r2, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.ScrollScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r1 = this;
            androidx.compose.foundation.pager.PagerState r0 = r1.pagerState
            java.lang.Object r2 = r0.scroll(r2, r3, r4)
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto Ld
            return r2
        Ld:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    public final void setItemCountState(androidx.compose.runtime.MutableState<kotlin.jvm.functions.Function0<java.lang.Integer>> r1) {
            r0 = this;
            r0.itemCountState = r1
            return
    }

    public final void setPagerState$material3_release(androidx.compose.foundation.pager.PagerState r1) {
            r0 = this;
            r0.pagerState = r1
            return
    }
}
