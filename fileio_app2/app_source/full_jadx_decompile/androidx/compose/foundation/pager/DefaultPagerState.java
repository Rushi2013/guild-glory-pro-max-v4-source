package androidx.compose.foundation.pager;
/* compiled from: PagerState.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\u0010\bR\u0014\u0010\t\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR&\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00070\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/pager/DefaultPagerState;", "Landroidx/compose/foundation/pager/PagerState;", "currentPage", "", "currentPageOffsetFraction", "", "updatedPageCount", "Lkotlin/Function0;", "(IFLkotlin/jvm/functions/Function0;)V", "pageCount", "getPageCount", "()I", "pageCountState", "Landroidx/compose/runtime/MutableState;", "getPageCountState", "()Landroidx/compose/runtime/MutableState;", "setPageCountState", "(Landroidx/compose/runtime/MutableState;)V", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DefaultPagerState extends androidx.compose.foundation.pager.PagerState {
    public static final androidx.compose.foundation.pager.DefaultPagerState.Companion Companion = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.pager.DefaultPagerState, ?> Saver = null;
    private androidx.compose.runtime.MutableState<kotlin.jvm.functions.Function0<java.lang.Integer>> pageCountState;

    /* compiled from: PagerState.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/pager/DefaultPagerState$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/pager/DefaultPagerState;", "getSaver", "()Landroidx/compose/runtime/saveable/Saver;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.pager.DefaultPagerState, ?> getSaver() {
                r1 = this;
                androidx.compose.runtime.saveable.Saver r0 = androidx.compose.foundation.pager.DefaultPagerState.access$getSaver$cp()
                return r0
        }
    }

    static {
            androidx.compose.foundation.pager.DefaultPagerState$Companion r0 = new androidx.compose.foundation.pager.DefaultPagerState$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.pager.DefaultPagerState.Companion = r0
            androidx.compose.foundation.pager.DefaultPagerState$Companion$Saver$1 r0 = androidx.compose.foundation.pager.DefaultPagerState$Companion$Saver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.foundation.pager.DefaultPagerState$Companion$Saver$2 r1 = androidx.compose.foundation.pager.DefaultPagerState$Companion$Saver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.ListSaverKt.listSaver(r0, r1)
            androidx.compose.foundation.pager.DefaultPagerState.Saver = r0
            return
    }

    public DefaultPagerState(int r1, float r2, kotlin.jvm.functions.Function0<java.lang.Integer> r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r1 = 0
            r2 = 2
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r1, r2, r1)
            r0.pageCountState = r1
            return
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.Saver access$getSaver$cp() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.foundation.pager.DefaultPagerState, ?> r0 = androidx.compose.foundation.pager.DefaultPagerState.Saver
            return r0
    }

    @Override // androidx.compose.foundation.pager.PagerState
    public int getPageCount() {
            r1 = this;
            androidx.compose.runtime.MutableState<kotlin.jvm.functions.Function0<java.lang.Integer>> r0 = r1.pageCountState
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            return r0
    }

    public final androidx.compose.runtime.MutableState<kotlin.jvm.functions.Function0<java.lang.Integer>> getPageCountState() {
            r1 = this;
            androidx.compose.runtime.MutableState<kotlin.jvm.functions.Function0<java.lang.Integer>> r0 = r1.pageCountState
            return r0
    }

    public final void setPageCountState(androidx.compose.runtime.MutableState<kotlin.jvm.functions.Function0<java.lang.Integer>> r1) {
            r0 = this;
            r0.pageCountState = r1
            return
    }
}
