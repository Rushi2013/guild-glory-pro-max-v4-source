package androidx.compose.foundation.lazy;
/* compiled from: LazyListLayoutInfo.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0012\u0010\u0012\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0005R\u0012\u0010\u0014\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0005R\u001a\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010\u001a\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0005R\u0018\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006!À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListLayoutInfo;", "", "afterContentPadding", "", "getAfterContentPadding", "()I", "beforeContentPadding", "getBeforeContentPadding", "mainAxisItemSpacing", "getMainAxisItemSpacing", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "reverseLayout", "", "getReverseLayout", "()Z", "totalItemsCount", "getTotalItemsCount", "viewportEndOffset", "getViewportEndOffset", "viewportSize", "Landroidx/compose/ui/unit/IntSize;", "getViewportSize-YbymL2g", "()J", "viewportStartOffset", "getViewportStartOffset", "visibleItemsInfo", "", "Landroidx/compose/foundation/lazy/LazyListItemInfo;", "getVisibleItemsInfo", "()Ljava/util/List;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface LazyListLayoutInfo {

    /* compiled from: LazyListLayoutInfo.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static int getAfterContentPadding(androidx.compose.foundation.lazy.LazyListLayoutInfo r0) {
                int r0 = androidx.compose.foundation.lazy.LazyListLayoutInfo.access$getAfterContentPadding$jd(r0)
                return r0
        }

        @java.lang.Deprecated
        public static int getBeforeContentPadding(androidx.compose.foundation.lazy.LazyListLayoutInfo r0) {
                int r0 = androidx.compose.foundation.lazy.LazyListLayoutInfo.access$getBeforeContentPadding$jd(r0)
                return r0
        }

        @java.lang.Deprecated
        public static int getMainAxisItemSpacing(androidx.compose.foundation.lazy.LazyListLayoutInfo r0) {
                int r0 = androidx.compose.foundation.lazy.LazyListLayoutInfo.access$getMainAxisItemSpacing$jd(r0)
                return r0
        }

        @java.lang.Deprecated
        public static androidx.compose.foundation.gestures.Orientation getOrientation(androidx.compose.foundation.lazy.LazyListLayoutInfo r0) {
                androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.lazy.LazyListLayoutInfo.access$getOrientation$jd(r0)
                return r0
        }

        @java.lang.Deprecated
        public static boolean getReverseLayout(androidx.compose.foundation.lazy.LazyListLayoutInfo r0) {
                boolean r0 = androidx.compose.foundation.lazy.LazyListLayoutInfo.access$getReverseLayout$jd(r0)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: getViewportSize-YbymL2g  reason: not valid java name */
        public static long m787getViewportSizeYbymL2g(androidx.compose.foundation.lazy.LazyListLayoutInfo r2) {
                long r0 = androidx.compose.foundation.lazy.LazyListLayoutInfo.m785access$getViewportSizeYbymL2g$jd(r2)
                return r0
        }
    }

    static /* synthetic */ int access$getAfterContentPadding$jd(androidx.compose.foundation.lazy.LazyListLayoutInfo r0) {
            int r0 = super.getAfterContentPadding()
            return r0
    }

    static /* synthetic */ int access$getBeforeContentPadding$jd(androidx.compose.foundation.lazy.LazyListLayoutInfo r0) {
            int r0 = super.getBeforeContentPadding()
            return r0
    }

    static /* synthetic */ int access$getMainAxisItemSpacing$jd(androidx.compose.foundation.lazy.LazyListLayoutInfo r0) {
            int r0 = super.getMainAxisItemSpacing()
            return r0
    }

    static /* synthetic */ androidx.compose.foundation.gestures.Orientation access$getOrientation$jd(androidx.compose.foundation.lazy.LazyListLayoutInfo r0) {
            androidx.compose.foundation.gestures.Orientation r0 = super.getOrientation()
            return r0
    }

    static /* synthetic */ boolean access$getReverseLayout$jd(androidx.compose.foundation.lazy.LazyListLayoutInfo r0) {
            boolean r0 = super.getReverseLayout()
            return r0
    }

    /* renamed from: access$getViewportSize-YbymL2g$jd  reason: not valid java name */
    static /* synthetic */ long m785access$getViewportSizeYbymL2g$jd(androidx.compose.foundation.lazy.LazyListLayoutInfo r2) {
            long r0 = super.mo786getViewportSizeYbymL2g()
            return r0
    }

    default int getAfterContentPadding() {
            r1 = this;
            r0 = 0
            return r0
    }

    default int getBeforeContentPadding() {
            r1 = this;
            r0 = 0
            return r0
    }

    default int getMainAxisItemSpacing() {
            r1 = this;
            r0 = 0
            return r0
    }

    default androidx.compose.foundation.gestures.Orientation getOrientation() {
            r1 = this;
            androidx.compose.foundation.gestures.Orientation r0 = androidx.compose.foundation.gestures.Orientation.Vertical
            return r0
    }

    default boolean getReverseLayout() {
            r1 = this;
            r0 = 0
            return r0
    }

    int getTotalItemsCount();

    int getViewportEndOffset();

    /* renamed from: getViewportSize-YbymL2g  reason: not valid java name */
    default long mo786getViewportSizeYbymL2g() {
            r2 = this;
            androidx.compose.ui.unit.IntSize$Companion r0 = androidx.compose.ui.unit.IntSize.Companion
            long r0 = r0.m6474getZeroYbymL2g()
            return r0
    }

    int getViewportStartOffset();

    java.util.List<androidx.compose.foundation.lazy.LazyListItemInfo> getVisibleItemsInfo();
}
