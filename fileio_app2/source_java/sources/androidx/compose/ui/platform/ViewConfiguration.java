package androidx.compose.ui.platform;
/* compiled from: ViewConfiguration.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0012\u0010\u000e\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u0014\u0010\u0010\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0005R\u0012\u0010\u0015\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000bø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/platform/ViewConfiguration;", "", "doubleTapMinTimeMillis", "", "getDoubleTapMinTimeMillis", "()J", "doubleTapTimeoutMillis", "getDoubleTapTimeoutMillis", "handwritingGestureLineMargin", "", "getHandwritingGestureLineMargin", "()F", "handwritingSlop", "getHandwritingSlop", "longPressTimeoutMillis", "getLongPressTimeoutMillis", "maximumFlingVelocity", "getMaximumFlingVelocity", "minimumTouchTargetSize", "Landroidx/compose/ui/unit/DpSize;", "getMinimumTouchTargetSize-MYxV2XQ", "touchSlop", "getTouchSlop", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface ViewConfiguration {

    /* compiled from: ViewConfiguration.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static float getHandwritingGestureLineMargin(androidx.compose.ui.platform.ViewConfiguration r0) {
                float r0 = androidx.compose.ui.platform.ViewConfiguration.access$getHandwritingGestureLineMargin$jd(r0)
                return r0
        }

        @java.lang.Deprecated
        public static float getHandwritingSlop(androidx.compose.ui.platform.ViewConfiguration r0) {
                float r0 = androidx.compose.ui.platform.ViewConfiguration.access$getHandwritingSlop$jd(r0)
                return r0
        }

        @java.lang.Deprecated
        public static float getMaximumFlingVelocity(androidx.compose.ui.platform.ViewConfiguration r0) {
                float r0 = androidx.compose.ui.platform.ViewConfiguration.access$getMaximumFlingVelocity$jd(r0)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: getMinimumTouchTargetSize-MYxV2XQ  reason: not valid java name */
        public static long m5572getMinimumTouchTargetSizeMYxV2XQ(androidx.compose.ui.platform.ViewConfiguration r2) {
                long r0 = androidx.compose.ui.platform.ViewConfiguration.m5571access$getMinimumTouchTargetSizeMYxV2XQ$jd(r2)
                return r0
        }
    }

    static /* synthetic */ float access$getHandwritingGestureLineMargin$jd(androidx.compose.ui.platform.ViewConfiguration r0) {
            float r0 = super.getHandwritingGestureLineMargin()
            return r0
    }

    static /* synthetic */ float access$getHandwritingSlop$jd(androidx.compose.ui.platform.ViewConfiguration r0) {
            float r0 = super.getHandwritingSlop()
            return r0
    }

    static /* synthetic */ float access$getMaximumFlingVelocity$jd(androidx.compose.ui.platform.ViewConfiguration r0) {
            float r0 = super.getMaximumFlingVelocity()
            return r0
    }

    /* renamed from: access$getMinimumTouchTargetSize-MYxV2XQ$jd  reason: not valid java name */
    static /* synthetic */ long m5571access$getMinimumTouchTargetSizeMYxV2XQ$jd(androidx.compose.ui.platform.ViewConfiguration r2) {
            long r0 = super.mo5331getMinimumTouchTargetSizeMYxV2XQ()
            return r0
    }

    long getDoubleTapMinTimeMillis();

    long getDoubleTapTimeoutMillis();

    default float getHandwritingGestureLineMargin() {
            r1 = this;
            r0 = 1098907648(0x41800000, float:16.0)
            return r0
    }

    default float getHandwritingSlop() {
            r1 = this;
            r0 = 1073741824(0x40000000, float:2.0)
            return r0
    }

    long getLongPressTimeoutMillis();

    default float getMaximumFlingVelocity() {
            r1 = this;
            r0 = 2139095039(0x7f7fffff, float:3.4028235E38)
            return r0
    }

    /* renamed from: getMinimumTouchTargetSize-MYxV2XQ */
    default long mo5331getMinimumTouchTargetSizeMYxV2XQ() {
            r2 = this;
            r0 = 48
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            long r0 = androidx.compose.ui.unit.DpKt.m6321DpSizeYgX7TsA(r1, r0)
            return r0
    }

    float getTouchSlop();
}
