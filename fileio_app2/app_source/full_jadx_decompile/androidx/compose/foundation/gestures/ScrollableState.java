package androidx.compose.foundation.gestures;
/* compiled from: ScrollableState.kt */
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH&JA\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132'\u0010\u0014\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015¢\u0006\u0002\b\u0018H¦@¢\u0006\u0002\u0010\u0019R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0005R\u0014\u0010\u000b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableState;", "", "canScrollBackward", "", "getCanScrollBackward", "()Z", "canScrollForward", "getCanScrollForward", "isScrollInProgress", "lastScrolledBackward", "getLastScrolledBackward", "lastScrolledForward", "getLastScrolledForward", "dispatchRawDelta", "", "delta", "scroll", "", "scrollPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface ScrollableState {

    /* compiled from: ScrollableState.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static boolean getCanScrollBackward(androidx.compose.foundation.gestures.ScrollableState r0) {
                boolean r0 = androidx.compose.foundation.gestures.ScrollableState.access$getCanScrollBackward$jd(r0)
                return r0
        }

        @java.lang.Deprecated
        public static boolean getCanScrollForward(androidx.compose.foundation.gestures.ScrollableState r0) {
                boolean r0 = androidx.compose.foundation.gestures.ScrollableState.access$getCanScrollForward$jd(r0)
                return r0
        }

        @java.lang.Deprecated
        public static boolean getLastScrolledBackward(androidx.compose.foundation.gestures.ScrollableState r0) {
                boolean r0 = androidx.compose.foundation.gestures.ScrollableState.access$getLastScrolledBackward$jd(r0)
                return r0
        }

        @java.lang.Deprecated
        public static boolean getLastScrolledForward(androidx.compose.foundation.gestures.ScrollableState r0) {
                boolean r0 = androidx.compose.foundation.gestures.ScrollableState.access$getLastScrolledForward$jd(r0)
                return r0
        }

        public static /* synthetic */ java.lang.Object scroll$default(androidx.compose.foundation.gestures.ScrollableState r0, androidx.compose.foundation.MutatePriority r1, kotlin.jvm.functions.Function2 r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
                java.lang.Object r0 = androidx.compose.foundation.gestures.ScrollableState.scroll$default(r0, r1, r2, r3, r4, r5)
                return r0
        }
    }

    static /* synthetic */ boolean access$getCanScrollBackward$jd(androidx.compose.foundation.gestures.ScrollableState r0) {
            boolean r0 = super.getCanScrollBackward()
            return r0
    }

    static /* synthetic */ boolean access$getCanScrollForward$jd(androidx.compose.foundation.gestures.ScrollableState r0) {
            boolean r0 = super.getCanScrollForward()
            return r0
    }

    static /* synthetic */ boolean access$getLastScrolledBackward$jd(androidx.compose.foundation.gestures.ScrollableState r0) {
            boolean r0 = super.getLastScrolledBackward()
            return r0
    }

    static /* synthetic */ boolean access$getLastScrolledForward$jd(androidx.compose.foundation.gestures.ScrollableState r0) {
            boolean r0 = super.getLastScrolledForward()
            return r0
    }

    static /* synthetic */ java.lang.Object scroll$default(androidx.compose.foundation.gestures.ScrollableState r0, androidx.compose.foundation.MutatePriority r1, kotlin.jvm.functions.Function2 r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            if (r5 != 0) goto Ld
            r4 = r4 & 1
            if (r4 == 0) goto L8
            androidx.compose.foundation.MutatePriority r1 = androidx.compose.foundation.MutatePriority.Default
        L8:
            java.lang.Object r0 = r0.scroll(r1, r2, r3)
            return r0
        Ld:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: scroll"
            r0.<init>(r1)
            throw r0
    }

    float dispatchRawDelta(float r1);

    default boolean getCanScrollBackward() {
            r1 = this;
            r0 = 1
            return r0
    }

    default boolean getCanScrollForward() {
            r1 = this;
            r0 = 1
            return r0
    }

    default boolean getLastScrolledBackward() {
            r1 = this;
            r0 = 0
            return r0
    }

    default boolean getLastScrolledForward() {
            r1 = this;
            r0 = 0
            return r0
    }

    boolean isScrollInProgress();

    java.lang.Object scroll(androidx.compose.foundation.MutatePriority r1, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.ScrollScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3);
}
