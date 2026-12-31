package androidx.compose.ui.text;
/* compiled from: TextInclusionStrategy.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/TextInclusionStrategy;", "", "isIncluded", "", "textBounds", "Landroidx/compose/ui/geometry/Rect;", "rect", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface TextInclusionStrategy {
    public static final androidx.compose.ui.text.TextInclusionStrategy.Companion Companion = null;

    /* compiled from: TextInclusionStrategy.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/text/TextInclusionStrategy$Companion;", "", "()V", "AnyOverlap", "Landroidx/compose/ui/text/TextInclusionStrategy;", "getAnyOverlap", "()Landroidx/compose/ui/text/TextInclusionStrategy;", "ContainsAll", "getContainsAll", "ContainsCenter", "getContainsCenter", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.ui.text.TextInclusionStrategy.Companion $$INSTANCE = null;
        private static final androidx.compose.ui.text.TextInclusionStrategy AnyOverlap = null;
        private static final androidx.compose.ui.text.TextInclusionStrategy ContainsAll = null;
        private static final androidx.compose.ui.text.TextInclusionStrategy ContainsCenter = null;

        public static /* synthetic */ boolean $r8$lambda$2X1CuRkunX7FBBmytqSKk6vS6sQ(androidx.compose.ui.geometry.Rect r0, androidx.compose.ui.geometry.Rect r1) {
                boolean r0 = ContainsAll$lambda$1(r0, r1)
                return r0
        }

        public static /* synthetic */ boolean $r8$lambda$SHDbA_wDSJbtBuVzHOW4V5oymjs(androidx.compose.ui.geometry.Rect r0, androidx.compose.ui.geometry.Rect r1) {
                boolean r0 = ContainsCenter$lambda$2(r0, r1)
                return r0
        }

        public static /* synthetic */ boolean $r8$lambda$mp9rjJu0uaONMo14IZlDWVI4Ljc(androidx.compose.ui.geometry.Rect r0, androidx.compose.ui.geometry.Rect r1) {
                boolean r0 = AnyOverlap$lambda$0(r0, r1)
                return r0
        }

        static {
                androidx.compose.ui.text.TextInclusionStrategy$Companion r0 = new androidx.compose.ui.text.TextInclusionStrategy$Companion
                r0.<init>()
                androidx.compose.ui.text.TextInclusionStrategy.Companion.$$INSTANCE = r0
                androidx.compose.ui.text.TextInclusionStrategy$Companion$$ExternalSyntheticLambda0 r0 = new androidx.compose.ui.text.TextInclusionStrategy$Companion$$ExternalSyntheticLambda0
                r0.<init>()
                androidx.compose.ui.text.TextInclusionStrategy.Companion.AnyOverlap = r0
                androidx.compose.ui.text.TextInclusionStrategy$Companion$$ExternalSyntheticLambda1 r0 = new androidx.compose.ui.text.TextInclusionStrategy$Companion$$ExternalSyntheticLambda1
                r0.<init>()
                androidx.compose.ui.text.TextInclusionStrategy.Companion.ContainsAll = r0
                androidx.compose.ui.text.TextInclusionStrategy$Companion$$ExternalSyntheticLambda2 r0 = new androidx.compose.ui.text.TextInclusionStrategy$Companion$$ExternalSyntheticLambda2
                r0.<init>()
                androidx.compose.ui.text.TextInclusionStrategy.Companion.ContainsCenter = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        private static final boolean AnyOverlap$lambda$0(androidx.compose.ui.geometry.Rect r0, androidx.compose.ui.geometry.Rect r1) {
                boolean r0 = r0.overlaps(r1)
                return r0
        }

        private static final boolean ContainsAll$lambda$1(androidx.compose.ui.geometry.Rect r2, androidx.compose.ui.geometry.Rect r3) {
                boolean r0 = r3.isEmpty()
                if (r0 != 0) goto L38
                float r0 = r2.getLeft()
                float r1 = r3.getLeft()
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 < 0) goto L38
                float r0 = r2.getRight()
                float r1 = r3.getRight()
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 > 0) goto L38
                float r0 = r2.getTop()
                float r1 = r3.getTop()
                int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
                if (r0 < 0) goto L38
                float r2 = r2.getBottom()
                float r3 = r3.getBottom()
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                if (r2 > 0) goto L38
                r2 = 1
                goto L39
            L38:
                r2 = 0
            L39:
                return r2
        }

        private static final boolean ContainsCenter$lambda$2(androidx.compose.ui.geometry.Rect r2, androidx.compose.ui.geometry.Rect r3) {
                long r0 = r2.m3629getCenterF1C5BW0()
                boolean r2 = r3.m3625containsk4lQ0M(r0)
                return r2
        }

        public final androidx.compose.ui.text.TextInclusionStrategy getAnyOverlap() {
                r1 = this;
                androidx.compose.ui.text.TextInclusionStrategy r0 = androidx.compose.ui.text.TextInclusionStrategy.Companion.AnyOverlap
                return r0
        }

        public final androidx.compose.ui.text.TextInclusionStrategy getContainsAll() {
                r1 = this;
                androidx.compose.ui.text.TextInclusionStrategy r0 = androidx.compose.ui.text.TextInclusionStrategy.Companion.ContainsAll
                return r0
        }

        public final androidx.compose.ui.text.TextInclusionStrategy getContainsCenter() {
                r1 = this;
                androidx.compose.ui.text.TextInclusionStrategy r0 = androidx.compose.ui.text.TextInclusionStrategy.Companion.ContainsCenter
                return r0
        }
    }

    static {
            androidx.compose.ui.text.TextInclusionStrategy$Companion r0 = androidx.compose.ui.text.TextInclusionStrategy.Companion.$$INSTANCE
            androidx.compose.ui.text.TextInclusionStrategy.Companion = r0
            return
    }

    boolean isIncluded(androidx.compose.ui.geometry.Rect r1, androidx.compose.ui.geometry.Rect r2);
}
