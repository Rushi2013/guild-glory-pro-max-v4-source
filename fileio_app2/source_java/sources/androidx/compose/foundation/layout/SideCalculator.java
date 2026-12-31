package androidx.compose.foundation.layout;
/* compiled from: WindowInsetsConnection.android.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\bc\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016J\u0018\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH&J\u0018\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0016J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0003H&ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u001aÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/layout/SideCalculator;", "", "adjustInsets", "Landroid/graphics/Insets;", "oldInsets", "newValue", "", "consumedOffsets", "Landroidx/compose/ui/geometry/Offset;", "available", "consumedOffsets-MK-Hz9U", "(J)J", "consumedVelocity", "Landroidx/compose/ui/unit/Velocity;", "remaining", "", "consumedVelocity-QWom1Mo", "(JF)J", "hideMotion", "x", "y", "motionOf", "showMotion", "valueOf", "insets", "Companion", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
interface SideCalculator {
    public static final androidx.compose.foundation.layout.SideCalculator.Companion Companion = null;

    /* compiled from: WindowInsetsConnection.android.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0004\u0004\u0007\n\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005R\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/layout/SideCalculator$Companion;", "", "()V", "BottomSideCalculator", "androidx/compose/foundation/layout/SideCalculator$Companion$BottomSideCalculator$1", "Landroidx/compose/foundation/layout/SideCalculator$Companion$BottomSideCalculator$1;", "LeftSideCalculator", "androidx/compose/foundation/layout/SideCalculator$Companion$LeftSideCalculator$1", "Landroidx/compose/foundation/layout/SideCalculator$Companion$LeftSideCalculator$1;", "RightSideCalculator", "androidx/compose/foundation/layout/SideCalculator$Companion$RightSideCalculator$1", "Landroidx/compose/foundation/layout/SideCalculator$Companion$RightSideCalculator$1;", "TopSideCalculator", "androidx/compose/foundation/layout/SideCalculator$Companion$TopSideCalculator$1", "Landroidx/compose/foundation/layout/SideCalculator$Companion$TopSideCalculator$1;", "chooseCalculator", "Landroidx/compose/foundation/layout/SideCalculator;", "side", "Landroidx/compose/foundation/layout/WindowInsetsSides;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "chooseCalculator-ni1skBw", "(ILandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/foundation/layout/SideCalculator;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.foundation.layout.SideCalculator.Companion $$INSTANCE = null;
        private static final androidx.compose.foundation.layout.SideCalculator$Companion$BottomSideCalculator$1 BottomSideCalculator = null;
        private static final androidx.compose.foundation.layout.SideCalculator$Companion$LeftSideCalculator$1 LeftSideCalculator = null;
        private static final androidx.compose.foundation.layout.SideCalculator$Companion$RightSideCalculator$1 RightSideCalculator = null;
        private static final androidx.compose.foundation.layout.SideCalculator$Companion$TopSideCalculator$1 TopSideCalculator = null;

        static {
                androidx.compose.foundation.layout.SideCalculator$Companion r0 = new androidx.compose.foundation.layout.SideCalculator$Companion
                r0.<init>()
                androidx.compose.foundation.layout.SideCalculator.Companion.$$INSTANCE = r0
                androidx.compose.foundation.layout.SideCalculator$Companion$LeftSideCalculator$1 r0 = new androidx.compose.foundation.layout.SideCalculator$Companion$LeftSideCalculator$1
                r0.<init>()
                androidx.compose.foundation.layout.SideCalculator.Companion.LeftSideCalculator = r0
                androidx.compose.foundation.layout.SideCalculator$Companion$TopSideCalculator$1 r0 = new androidx.compose.foundation.layout.SideCalculator$Companion$TopSideCalculator$1
                r0.<init>()
                androidx.compose.foundation.layout.SideCalculator.Companion.TopSideCalculator = r0
                androidx.compose.foundation.layout.SideCalculator$Companion$RightSideCalculator$1 r0 = new androidx.compose.foundation.layout.SideCalculator$Companion$RightSideCalculator$1
                r0.<init>()
                androidx.compose.foundation.layout.SideCalculator.Companion.RightSideCalculator = r0
                androidx.compose.foundation.layout.SideCalculator$Companion$BottomSideCalculator$1 r0 = new androidx.compose.foundation.layout.SideCalculator$Companion$BottomSideCalculator$1
                r0.<init>()
                androidx.compose.foundation.layout.SideCalculator.Companion.BottomSideCalculator = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        /* renamed from: chooseCalculator-ni1skBw  reason: not valid java name */
        public final androidx.compose.foundation.layout.SideCalculator m709chooseCalculatorni1skBw(int r2, androidx.compose.ui.unit.LayoutDirection r3) {
                r1 = this;
                androidx.compose.foundation.layout.WindowInsetsSides$Companion r0 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
                int r0 = r0.m775getLeftJoeWqyM()
                boolean r0 = androidx.compose.foundation.layout.WindowInsetsSides.m761equalsimpl0(r2, r0)
                if (r0 == 0) goto L11
                androidx.compose.foundation.layout.SideCalculator$Companion$LeftSideCalculator$1 r2 = androidx.compose.foundation.layout.SideCalculator.Companion.LeftSideCalculator
                androidx.compose.foundation.layout.SideCalculator r2 = (androidx.compose.foundation.layout.SideCalculator) r2
                goto L77
            L11:
                androidx.compose.foundation.layout.WindowInsetsSides$Companion r0 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
                int r0 = r0.m778getTopJoeWqyM()
                boolean r0 = androidx.compose.foundation.layout.WindowInsetsSides.m761equalsimpl0(r2, r0)
                if (r0 == 0) goto L22
                androidx.compose.foundation.layout.SideCalculator$Companion$TopSideCalculator$1 r2 = androidx.compose.foundation.layout.SideCalculator.Companion.TopSideCalculator
                androidx.compose.foundation.layout.SideCalculator r2 = (androidx.compose.foundation.layout.SideCalculator) r2
                goto L77
            L22:
                androidx.compose.foundation.layout.WindowInsetsSides$Companion r0 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
                int r0 = r0.m776getRightJoeWqyM()
                boolean r0 = androidx.compose.foundation.layout.WindowInsetsSides.m761equalsimpl0(r2, r0)
                if (r0 == 0) goto L33
                androidx.compose.foundation.layout.SideCalculator$Companion$RightSideCalculator$1 r2 = androidx.compose.foundation.layout.SideCalculator.Companion.RightSideCalculator
                androidx.compose.foundation.layout.SideCalculator r2 = (androidx.compose.foundation.layout.SideCalculator) r2
                goto L77
            L33:
                androidx.compose.foundation.layout.WindowInsetsSides$Companion r0 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
                int r0 = r0.m772getBottomJoeWqyM()
                boolean r0 = androidx.compose.foundation.layout.WindowInsetsSides.m761equalsimpl0(r2, r0)
                if (r0 == 0) goto L44
                androidx.compose.foundation.layout.SideCalculator$Companion$BottomSideCalculator$1 r2 = androidx.compose.foundation.layout.SideCalculator.Companion.BottomSideCalculator
                androidx.compose.foundation.layout.SideCalculator r2 = (androidx.compose.foundation.layout.SideCalculator) r2
                goto L77
            L44:
                androidx.compose.foundation.layout.WindowInsetsSides$Companion r0 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
                int r0 = r0.m777getStartJoeWqyM()
                boolean r0 = androidx.compose.foundation.layout.WindowInsetsSides.m761equalsimpl0(r2, r0)
                if (r0 == 0) goto L5e
                androidx.compose.ui.unit.LayoutDirection r2 = androidx.compose.ui.unit.LayoutDirection.Ltr
                if (r3 != r2) goto L59
                androidx.compose.foundation.layout.SideCalculator$Companion$LeftSideCalculator$1 r2 = androidx.compose.foundation.layout.SideCalculator.Companion.LeftSideCalculator
                androidx.compose.foundation.layout.SideCalculator r2 = (androidx.compose.foundation.layout.SideCalculator) r2
                goto L77
            L59:
                androidx.compose.foundation.layout.SideCalculator$Companion$RightSideCalculator$1 r2 = androidx.compose.foundation.layout.SideCalculator.Companion.RightSideCalculator
                androidx.compose.foundation.layout.SideCalculator r2 = (androidx.compose.foundation.layout.SideCalculator) r2
                goto L77
            L5e:
                androidx.compose.foundation.layout.WindowInsetsSides$Companion r0 = androidx.compose.foundation.layout.WindowInsetsSides.Companion
                int r0 = r0.m773getEndJoeWqyM()
                boolean r2 = androidx.compose.foundation.layout.WindowInsetsSides.m761equalsimpl0(r2, r0)
                if (r2 == 0) goto L78
                androidx.compose.ui.unit.LayoutDirection r2 = androidx.compose.ui.unit.LayoutDirection.Ltr
                if (r3 != r2) goto L73
                androidx.compose.foundation.layout.SideCalculator$Companion$RightSideCalculator$1 r2 = androidx.compose.foundation.layout.SideCalculator.Companion.RightSideCalculator
                androidx.compose.foundation.layout.SideCalculator r2 = (androidx.compose.foundation.layout.SideCalculator) r2
                goto L77
            L73:
                androidx.compose.foundation.layout.SideCalculator$Companion$LeftSideCalculator$1 r2 = androidx.compose.foundation.layout.SideCalculator.Companion.LeftSideCalculator
                androidx.compose.foundation.layout.SideCalculator r2 = (androidx.compose.foundation.layout.SideCalculator) r2
            L77:
                return r2
            L78:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.String r3 = "Only Left, Top, Right, Bottom, Start and End are allowed"
                java.lang.String r3 = r3.toString()
                r2.<init>(r3)
                throw r2
        }
    }

    static {
            androidx.compose.foundation.layout.SideCalculator$Companion r0 = androidx.compose.foundation.layout.SideCalculator.Companion.$$INSTANCE
            androidx.compose.foundation.layout.SideCalculator.Companion = r0
            return
    }

    android.graphics.Insets adjustInsets(android.graphics.Insets r1, int r2);

    /* renamed from: consumedOffsets-MK-Hz9U  reason: not valid java name */
    long mo707consumedOffsetsMKHz9U(long r1);

    /* renamed from: consumedVelocity-QWom1Mo  reason: not valid java name */
    long mo708consumedVelocityQWom1Mo(long r1, float r3);

    default float hideMotion(float r1, float r2) {
            r0 = this;
            float r1 = r0.motionOf(r1, r2)
            r2 = 0
            float r1 = kotlin.ranges.RangesKt.coerceAtMost(r1, r2)
            return r1
    }

    float motionOf(float r1, float r2);

    default float showMotion(float r1, float r2) {
            r0 = this;
            float r1 = r0.motionOf(r1, r2)
            r2 = 0
            float r1 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r2)
            return r1
    }

    int valueOf(android.graphics.Insets r1);
}
