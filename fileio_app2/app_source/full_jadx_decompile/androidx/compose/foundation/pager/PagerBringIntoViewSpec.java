package androidx.compose.foundation.pager;
/* compiled from: LazyLayoutPager.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0002\u0010\u0005J \u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0016J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0002R\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/pager/PagerBringIntoViewSpec;", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "pagerState", "Landroidx/compose/foundation/pager/PagerState;", "defaultBringIntoViewSpec", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/gestures/BringIntoViewSpec;)V", "getDefaultBringIntoViewSpec", "()Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "getPagerState", "()Landroidx/compose/foundation/pager/PagerState;", "scrollAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "getScrollAnimationSpec", "()Landroidx/compose/animation/core/AnimationSpec;", "calculateScrollDistance", "offset", "size", "containerSize", "overrideProposedOffsetMove", "proposedOffsetMove", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class PagerBringIntoViewSpec implements androidx.compose.foundation.gestures.BringIntoViewSpec {
    private final androidx.compose.foundation.gestures.BringIntoViewSpec defaultBringIntoViewSpec;
    private final androidx.compose.foundation.pager.PagerState pagerState;
    private final androidx.compose.animation.core.AnimationSpec<java.lang.Float> scrollAnimationSpec;

    public PagerBringIntoViewSpec(androidx.compose.foundation.pager.PagerState r1, androidx.compose.foundation.gestures.BringIntoViewSpec r2) {
            r0 = this;
            r0.<init>()
            r0.pagerState = r1
            r0.defaultBringIntoViewSpec = r2
            androidx.compose.animation.core.AnimationSpec r1 = r2.getScrollAnimationSpec()
            r0.scrollAnimationSpec = r1
            return
    }

    private final float overrideProposedOffsetMove(float r4) {
            r3 = this;
            androidx.compose.foundation.pager.PagerState r0 = r3.pagerState
            int r0 = r0.getFirstVisiblePageOffset$foundation_release()
            float r0 = (float) r0
            r1 = -1
            float r1 = (float) r1
            float r0 = r0 * r1
        La:
            r1 = 0
            int r2 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r2 <= 0) goto L1c
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 >= 0) goto L1c
            androidx.compose.foundation.pager.PagerState r1 = r3.pagerState
            int r1 = r1.getPageSizeWithSpacing$foundation_release()
            float r1 = (float) r1
            float r0 = r0 + r1
            goto La
        L1c:
            int r2 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r2 >= 0) goto L2d
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 <= 0) goto L2d
            androidx.compose.foundation.pager.PagerState r2 = r3.pagerState
            int r2 = r2.getPageSizeWithSpacing$foundation_release()
            float r2 = (float) r2
            float r0 = r0 - r2
            goto L1c
        L2d:
            return r0
    }

    @Override // androidx.compose.foundation.gestures.BringIntoViewSpec
    public float calculateScrollDistance(float r2, float r3, float r4) {
            r1 = this;
            androidx.compose.foundation.gestures.BringIntoViewSpec r0 = r1.defaultBringIntoViewSpec
            float r2 = r0.calculateScrollDistance(r2, r3, r4)
            r3 = 0
            int r0 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r0 != 0) goto L34
            androidx.compose.foundation.pager.PagerState r2 = r1.pagerState
            int r2 = r2.getFirstVisiblePageOffset$foundation_release()
            if (r2 != 0) goto L14
            goto L38
        L14:
            androidx.compose.foundation.pager.PagerState r2 = r1.pagerState
            int r2 = r2.getFirstVisiblePageOffset$foundation_release()
            float r2 = (float) r2
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r2 = r2 * r3
            androidx.compose.foundation.pager.PagerState r3 = r1.pagerState
            boolean r3 = r3.getLastScrolledForward()
            if (r3 == 0) goto L2e
            androidx.compose.foundation.pager.PagerState r3 = r1.pagerState
            int r3 = r3.getPageSizeWithSpacing$foundation_release()
            float r3 = (float) r3
            float r2 = r2 + r3
        L2e:
            float r3 = -r4
            float r3 = kotlin.ranges.RangesKt.coerceIn(r2, r3, r4)
            goto L38
        L34:
            float r3 = r1.overrideProposedOffsetMove(r2)
        L38:
            return r3
    }

    public final androidx.compose.foundation.gestures.BringIntoViewSpec getDefaultBringIntoViewSpec() {
            r1 = this;
            androidx.compose.foundation.gestures.BringIntoViewSpec r0 = r1.defaultBringIntoViewSpec
            return r0
    }

    public final androidx.compose.foundation.pager.PagerState getPagerState() {
            r1 = this;
            androidx.compose.foundation.pager.PagerState r0 = r1.pagerState
            return r0
    }

    @Override // androidx.compose.foundation.gestures.BringIntoViewSpec
    public androidx.compose.animation.core.AnimationSpec<java.lang.Float> getScrollAnimationSpec() {
            r1 = this;
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r0 = r1.scrollAnimationSpec
            return r0
    }
}
