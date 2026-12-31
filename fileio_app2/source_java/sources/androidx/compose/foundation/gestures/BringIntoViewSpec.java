package androidx.compose.foundation.gestures;
/* compiled from: BringIntoViewSpec.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\bg\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bJ \u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0016R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "", "scrollAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "getScrollAnimationSpec", "()Landroidx/compose/animation/core/AnimationSpec;", "calculateScrollDistance", "offset", "size", "containerSize", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface BringIntoViewSpec {
    public static final androidx.compose.foundation.gestures.BringIntoViewSpec.Companion Companion = null;

    /* compiled from: BringIntoViewSpec.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0000¢\u0006\u0002\b\u0010R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/gestures/BringIntoViewSpec$Companion;", "", "()V", "DefaultBringIntoViewSpec", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "getDefaultBringIntoViewSpec$foundation_release", "()Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "DefaultScrollAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "getDefaultScrollAnimationSpec", "()Landroidx/compose/animation/core/AnimationSpec;", "defaultCalculateScrollDistance", "offset", "size", "containerSize", "defaultCalculateScrollDistance$foundation_release", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.foundation.gestures.BringIntoViewSpec.Companion $$INSTANCE = null;
        private static final androidx.compose.foundation.gestures.BringIntoViewSpec DefaultBringIntoViewSpec = null;
        private static final androidx.compose.animation.core.AnimationSpec<java.lang.Float> DefaultScrollAnimationSpec = null;

        static {
                androidx.compose.foundation.gestures.BringIntoViewSpec$Companion r0 = new androidx.compose.foundation.gestures.BringIntoViewSpec$Companion
                r0.<init>()
                androidx.compose.foundation.gestures.BringIntoViewSpec.Companion.$$INSTANCE = r0
                r0 = 0
                r1 = 7
                r2 = 0
                androidx.compose.animation.core.SpringSpec r0 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r2, r2, r0, r1, r0)
                androidx.compose.animation.core.AnimationSpec r0 = (androidx.compose.animation.core.AnimationSpec) r0
                androidx.compose.foundation.gestures.BringIntoViewSpec.Companion.DefaultScrollAnimationSpec = r0
                androidx.compose.foundation.gestures.BringIntoViewSpec$Companion$DefaultBringIntoViewSpec$1 r0 = new androidx.compose.foundation.gestures.BringIntoViewSpec$Companion$DefaultBringIntoViewSpec$1
                r0.<init>()
                androidx.compose.foundation.gestures.BringIntoViewSpec r0 = (androidx.compose.foundation.gestures.BringIntoViewSpec) r0
                androidx.compose.foundation.gestures.BringIntoViewSpec.Companion.DefaultBringIntoViewSpec = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public final float defaultCalculateScrollDistance$foundation_release(float r3, float r4, float r5) {
                r2 = this;
                float r4 = r4 + r3
                r0 = 0
                int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r1 < 0) goto Lc
                int r1 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r1 > 0) goto Lc
            La:
                r3 = r0
                goto L24
            Lc:
                int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r1 >= 0) goto L15
                int r1 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r1 <= 0) goto L15
                goto La
            L15:
                float r0 = java.lang.Math.abs(r3)
                float r4 = r4 - r5
                float r5 = java.lang.Math.abs(r4)
                int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
                if (r5 >= 0) goto L23
                goto L24
            L23:
                r3 = r4
            L24:
                return r3
        }

        public final androidx.compose.foundation.gestures.BringIntoViewSpec getDefaultBringIntoViewSpec$foundation_release() {
                r1 = this;
                androidx.compose.foundation.gestures.BringIntoViewSpec r0 = androidx.compose.foundation.gestures.BringIntoViewSpec.Companion.DefaultBringIntoViewSpec
                return r0
        }

        public final androidx.compose.animation.core.AnimationSpec<java.lang.Float> getDefaultScrollAnimationSpec() {
                r1 = this;
                androidx.compose.animation.core.AnimationSpec<java.lang.Float> r0 = androidx.compose.foundation.gestures.BringIntoViewSpec.Companion.DefaultScrollAnimationSpec
                return r0
        }
    }

    static {
            androidx.compose.foundation.gestures.BringIntoViewSpec$Companion r0 = androidx.compose.foundation.gestures.BringIntoViewSpec.Companion.$$INSTANCE
            androidx.compose.foundation.gestures.BringIntoViewSpec.Companion = r0
            return
    }

    default float calculateScrollDistance(float r2, float r3, float r4) {
            r1 = this;
            androidx.compose.foundation.gestures.BringIntoViewSpec$Companion r0 = androidx.compose.foundation.gestures.BringIntoViewSpec.Companion
            float r2 = r0.defaultCalculateScrollDistance$foundation_release(r2, r3, r4)
            return r2
    }

    default androidx.compose.animation.core.AnimationSpec<java.lang.Float> getScrollAnimationSpec() {
            r1 = this;
            androidx.compose.foundation.gestures.BringIntoViewSpec$Companion r0 = androidx.compose.foundation.gestures.BringIntoViewSpec.Companion
            androidx.compose.animation.core.AnimationSpec r0 = r0.getDefaultScrollAnimationSpec()
            return r0
    }
}
