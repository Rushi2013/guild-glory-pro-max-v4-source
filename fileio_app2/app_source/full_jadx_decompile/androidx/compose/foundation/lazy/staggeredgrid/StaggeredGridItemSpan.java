package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridSpan.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridItemSpan;", "", "value", "", "(I)V", "getValue$foundation_release", "()I", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class StaggeredGridItemSpan {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan.Companion Companion = null;
    private static final androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan FullLine = null;
    private static final androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan SingleLane = null;
    private final int value;

    /* compiled from: LazyStaggeredGridSpan.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridItemSpan$Companion;", "", "()V", "FullLine", "Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridItemSpan;", "getFullLine", "()Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridItemSpan;", "SingleLane", "getSingleLane", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan getFullLine() {
                r1 = this;
                androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan r0 = androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan.access$getFullLine$cp()
                return r0
        }

        public final androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan getSingleLane() {
                r1 = this;
                androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan r0 = androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan.access$getSingleLane$cp()
                return r0
        }
    }

    static {
            androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan$Companion r0 = new androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan.Companion = r0
            androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan r0 = new androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan.FullLine = r0
            androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan r0 = new androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan
            r1 = 1
            r0.<init>(r1)
            androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan.SingleLane = r0
            return
    }

    private StaggeredGridItemSpan(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan access$getFullLine$cp() {
            androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan r0 = androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan.FullLine
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan access$getSingleLane$cp() {
            androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan r0 = androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridItemSpan.SingleLane
            return r0
    }

    public final int getValue$foundation_release() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
