package androidx.compose.foundation;
/* compiled from: BasicMarquee.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\bç\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u001c\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/MarqueeSpacing;", "", "calculateSpacing", "", "Landroidx/compose/ui/unit/Density;", "contentWidth", "containerWidth", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface MarqueeSpacing {
    public static final androidx.compose.foundation.MarqueeSpacing.Companion Companion = null;

    /* compiled from: BasicMarquee.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/MarqueeSpacing$Companion;", "", "()V", "fractionOfContainer", "Landroidx/compose/foundation/MarqueeSpacing;", "fraction", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.foundation.MarqueeSpacing.Companion $$INSTANCE = null;

        public static /* synthetic */ int $r8$lambda$SBZMTxTgcJVX_wTtT7ap1LCg9xI(float r0, androidx.compose.ui.unit.Density r1, int r2, int r3) {
                int r0 = fractionOfContainer$lambda$0(r0, r1, r2, r3)
                return r0
        }

        static {
                androidx.compose.foundation.MarqueeSpacing$Companion r0 = new androidx.compose.foundation.MarqueeSpacing$Companion
                r0.<init>()
                androidx.compose.foundation.MarqueeSpacing.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        private static final int fractionOfContainer$lambda$0(float r0, androidx.compose.ui.unit.Density r1, int r2, int r3) {
                float r1 = (float) r3
                float r0 = r0 * r1
                int r0 = kotlin.math.MathKt.roundToInt(r0)
                return r0
        }

        public final androidx.compose.foundation.MarqueeSpacing fractionOfContainer(float r2) {
                r1 = this;
                androidx.compose.foundation.MarqueeSpacing$Companion$$ExternalSyntheticLambda0 r0 = new androidx.compose.foundation.MarqueeSpacing$Companion$$ExternalSyntheticLambda0
                r0.<init>(r2)
                return r0
        }
    }

    static {
            androidx.compose.foundation.MarqueeSpacing$Companion r0 = androidx.compose.foundation.MarqueeSpacing.Companion.$$INSTANCE
            androidx.compose.foundation.MarqueeSpacing.Companion = r0
            return
    }

    int calculateSpacing(androidx.compose.ui.unit.Density r1, int r2, int r3);
}
