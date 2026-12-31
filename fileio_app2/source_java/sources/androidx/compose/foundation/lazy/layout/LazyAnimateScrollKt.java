package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyAnimateScroll.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0082\b\u001a2\u0010\f\u001a\u00020\b*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0080@¢\u0006\u0002\u0010\u0014\u001a\u0014\u0010\u0015\u001a\u00020\u0004*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002¨\u0006\u0016"}, d2 = {"BoundDistance", "Landroidx/compose/ui/unit/Dp;", "F", "DEBUG", "", "MinimumDistance", "TargetDistance", "debugLog", "", "generateMsg", "Lkotlin/Function0;", "", "animateScrollToItem", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;", "index", "", "scrollOffset", "numOfItemsForTeleport", "density", "Landroidx/compose/ui/unit/Density;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;IIILandroidx/compose/ui/unit/Density;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isItemVisible", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyAnimateScrollKt {
    private static final float BoundDistance = 0.0f;
    private static final boolean DEBUG = false;
    private static final float MinimumDistance = 0.0f;
    private static final float TargetDistance = 0.0f;

    static {
            r0 = 2500(0x9c4, float:3.503E-42)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.TargetDistance = r0
            r0 = 1500(0x5dc, float:2.102E-42)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.BoundDistance = r0
            r0 = 50
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.MinimumDistance = r0
            return
    }

    public static final /* synthetic */ float access$getBoundDistance$p() {
            float r0 = androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.BoundDistance
            return r0
    }

    public static final /* synthetic */ float access$getMinimumDistance$p() {
            float r0 = androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.MinimumDistance
            return r0
    }

    public static final /* synthetic */ float access$getTargetDistance$p() {
            float r0 = androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt.TargetDistance
            return r0
    }

    public static final java.lang.Object animateScrollToItem(androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r8, int r9, int r10, int r11, androidx.compose.ui.unit.Density r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
            androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2 r7 = new androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2
            r6 = 0
            r0 = r7
            r1 = r9
            r2 = r12
            r3 = r8
            r4 = r10
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r8 = r8.scroll(r7, r13)
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r9) goto L19
            return r8
        L19:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    private static final void debugLog(kotlin.jvm.functions.Function0<java.lang.String> r0) {
            return
    }

    public static final boolean isItemVisible(androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope r2, int r3) {
            int r0 = r2.getFirstVisibleItemIndex()
            int r2 = r2.getLastVisibleItemIndex()
            r1 = 0
            if (r3 > r2) goto Le
            if (r0 > r3) goto Le
            r1 = 1
        Le:
            return r1
    }
}
