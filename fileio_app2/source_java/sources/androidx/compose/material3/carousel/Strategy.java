package androidx.compose.material3.carousel;
/* compiled from: Strategy.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u0000 +2\u00020\u0001:\u0001+B/\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\tBK\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0002\u0010\rJ\u0013\u0010\"\u001a\u00020\u001a2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J'\u0010$\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\b\b\u0002\u0010'\u001a\u00020\u001aH\u0000¢\u0006\u0002\b(J\b\u0010)\u001a\u00020*H\u0016R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000fR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u000e\u0010 \u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Landroidx/compose/material3/carousel/Strategy;", "", "defaultKeylines", "Landroidx/compose/material3/carousel/KeylineList;", "availableSpace", "", "itemSpacing", "beforeContentPadding", "afterContentPadding", "(Landroidx/compose/material3/carousel/KeylineList;FFFF)V", "startKeylineSteps", "", "endKeylineSteps", "(Landroidx/compose/material3/carousel/KeylineList;Ljava/util/List;Ljava/util/List;FFFF)V", "getAfterContentPadding", "()F", "getAvailableSpace", "getBeforeContentPadding", "getDefaultKeylines", "()Landroidx/compose/material3/carousel/KeylineList;", "getEndKeylineSteps", "()Ljava/util/List;", "endShiftDistance", "endShiftPoints", "Landroidx/collection/FloatList;", "isValid", "", "()Z", "itemMainAxisSize", "getItemMainAxisSize", "getItemSpacing", "getStartKeylineSteps", "startShiftDistance", "startShiftPoints", "equals", "other", "getKeylineListForScrollOffset", "scrollOffset", "maxScrollOffset", "roundToNearestStep", "getKeylineListForScrollOffset$material3_release", "hashCode", "", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Strategy {
    public static final int $stable = 0;
    public static final androidx.compose.material3.carousel.Strategy.Companion Companion = null;
    private static final androidx.compose.material3.carousel.Strategy Empty = null;
    private final float afterContentPadding;
    private final float availableSpace;
    private final float beforeContentPadding;
    private final androidx.compose.material3.carousel.KeylineList defaultKeylines;
    private final java.util.List<androidx.compose.material3.carousel.KeylineList> endKeylineSteps;
    private final float endShiftDistance;
    private final androidx.collection.FloatList endShiftPoints;
    private final boolean isValid;
    private final float itemSpacing;
    private final java.util.List<androidx.compose.material3.carousel.KeylineList> startKeylineSteps;
    private final float startShiftDistance;
    private final androidx.collection.FloatList startShiftPoints;

    /* compiled from: Strategy.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/material3/carousel/Strategy$Companion;", "", "()V", "Empty", "Landroidx/compose/material3/carousel/Strategy;", "getEmpty", "()Landroidx/compose/material3/carousel/Strategy;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.material3.carousel.Strategy getEmpty() {
                r1 = this;
                androidx.compose.material3.carousel.Strategy r0 = androidx.compose.material3.carousel.Strategy.access$getEmpty$cp()
                return r0
        }
    }

    static {
            androidx.compose.material3.carousel.Strategy$Companion r0 = new androidx.compose.material3.carousel.Strategy$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.carousel.Strategy.Companion = r0
            r0 = 8
            androidx.compose.material3.carousel.Strategy.$stable = r0
            androidx.compose.material3.carousel.Strategy r0 = new androidx.compose.material3.carousel.Strategy
            androidx.compose.material3.carousel.KeylineList r2 = androidx.compose.material3.carousel.KeylineListKt.emptyKeylineList()
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
            r7 = 0
            r8 = 0
            r5 = 0
            r6 = 0
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.material3.carousel.Strategy.Empty = r0
            return
    }

    public Strategy(androidx.compose.material3.carousel.KeylineList r9, float r10, float r11, float r12, float r13) {
            r8 = this;
            java.util.List r2 = androidx.compose.material3.carousel.StrategyKt.access$getStartKeylineSteps(r9, r10, r11, r12)
            java.util.List r3 = androidx.compose.material3.carousel.StrategyKt.access$getEndKeylineSteps(r9, r10, r11, r13)
            r0 = r8
            r1 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    private Strategy(androidx.compose.material3.carousel.KeylineList r1, java.util.List<androidx.compose.material3.carousel.KeylineList> r2, java.util.List<androidx.compose.material3.carousel.KeylineList> r3, float r4, float r5, float r6, float r7) {
            r0 = this;
            r0.<init>()
            r0.defaultKeylines = r1
            r0.startKeylineSteps = r2
            r0.endKeylineSteps = r3
            r0.availableSpace = r4
            r0.itemSpacing = r5
            r0.beforeContentPadding = r6
            r0.afterContentPadding = r7
            float r5 = androidx.compose.material3.carousel.StrategyKt.access$getStartShiftDistance(r2, r6)
            r0.startShiftDistance = r5
            float r6 = androidx.compose.material3.carousel.StrategyKt.access$getEndShiftDistance(r3, r7)
            r0.endShiftDistance = r6
            r7 = 1
            androidx.collection.FloatList r2 = androidx.compose.material3.carousel.StrategyKt.access$getStepInterpolationPoints(r5, r2, r7)
            r0.startShiftPoints = r2
            r2 = 0
            androidx.collection.FloatList r3 = androidx.compose.material3.carousel.StrategyKt.access$getStepInterpolationPoints(r6, r3, r2)
            r0.endShiftPoints = r3
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L41
            r1 = 0
            int r3 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r3 != 0) goto L39
            goto L41
        L39:
            float r3 = r0.getItemMainAxisSize()
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L42
        L41:
            r7 = r2
        L42:
            r0.isValid = r7
            return
    }

    public static final /* synthetic */ androidx.compose.material3.carousel.Strategy access$getEmpty$cp() {
            androidx.compose.material3.carousel.Strategy r0 = androidx.compose.material3.carousel.Strategy.Empty
            return r0
    }

    public static /* synthetic */ androidx.compose.material3.carousel.KeylineList getKeylineListForScrollOffset$material3_release$default(androidx.compose.material3.carousel.Strategy r0, float r1, float r2, boolean r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            androidx.compose.material3.carousel.KeylineList r0 = r0.getKeylineListForScrollOffset$material3_release(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.material3.carousel.Strategy
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            boolean r1 = r4.isValid
            if (r1 != 0) goto L16
            r3 = r5
            androidx.compose.material3.carousel.Strategy r3 = (androidx.compose.material3.carousel.Strategy) r3
            boolean r3 = r3.isValid
            if (r3 != 0) goto L16
            return r0
        L16:
            androidx.compose.material3.carousel.Strategy r5 = (androidx.compose.material3.carousel.Strategy) r5
            boolean r3 = r5.isValid
            if (r1 == r3) goto L1d
            return r2
        L1d:
            float r1 = r4.availableSpace
            float r3 = r5.availableSpace
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L7b
            float r1 = r4.itemSpacing
            float r3 = r5.itemSpacing
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L7b
            float r1 = r4.beforeContentPadding
            float r3 = r5.beforeContentPadding
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L7b
            float r1 = r4.afterContentPadding
            float r3 = r5.afterContentPadding
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L7b
            float r1 = r4.getItemMainAxisSize()
            float r3 = r5.getItemMainAxisSize()
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L7b
            float r1 = r4.startShiftDistance
            float r3 = r5.startShiftDistance
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L7b
            float r1 = r4.endShiftDistance
            float r3 = r5.endShiftDistance
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L7b
            androidx.collection.FloatList r1 = r4.startShiftPoints
            androidx.collection.FloatList r3 = r5.startShiftPoints
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            androidx.collection.FloatList r1 = r4.endShiftPoints
            androidx.collection.FloatList r3 = r5.endShiftPoints
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L6f
            return r2
        L6f:
            androidx.compose.material3.carousel.KeylineList r1 = r4.defaultKeylines
            androidx.compose.material3.carousel.KeylineList r5 = r5.defaultKeylines
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L7a
            return r2
        L7a:
            return r0
        L7b:
            return r2
    }

    public final float getAfterContentPadding() {
            r1 = this;
            float r0 = r1.afterContentPadding
            return r0
    }

    public final float getAvailableSpace() {
            r1 = this;
            float r0 = r1.availableSpace
            return r0
    }

    public final float getBeforeContentPadding() {
            r1 = this;
            float r0 = r1.beforeContentPadding
            return r0
    }

    public final androidx.compose.material3.carousel.KeylineList getDefaultKeylines() {
            r1 = this;
            androidx.compose.material3.carousel.KeylineList r0 = r1.defaultKeylines
            return r0
    }

    public final java.util.List<androidx.compose.material3.carousel.KeylineList> getEndKeylineSteps() {
            r1 = this;
            java.util.List<androidx.compose.material3.carousel.KeylineList> r0 = r1.endKeylineSteps
            return r0
    }

    public final float getItemMainAxisSize() {
            r1 = this;
            androidx.compose.material3.carousel.KeylineList r0 = r1.defaultKeylines
            androidx.compose.material3.carousel.Keyline r0 = r0.getFirstFocal()
            float r0 = r0.getSize()
            return r0
    }

    public final float getItemSpacing() {
            r1 = this;
            float r0 = r1.itemSpacing
            return r0
    }

    public final androidx.compose.material3.carousel.KeylineList getKeylineListForScrollOffset$material3_release(float r8, float r9, boolean r10) {
            r7 = this;
            r0 = 0
            float r8 = java.lang.Math.max(r0, r8)
            float r1 = r7.startShiftDistance
            float r2 = r7.endShiftDistance
            float r2 = r9 - r2
            float r2 = java.lang.Math.max(r0, r2)
            int r3 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r3 > 0) goto L1a
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 > 0) goto L1a
            androidx.compose.material3.carousel.KeylineList r8 = r7.defaultKeylines
            return r8
        L1a:
            r3 = 1065353216(0x3f800000, float:1.0)
            float r1 = androidx.compose.material3.carousel.StrategyKt.access$lerp(r3, r0, r0, r1, r8)
            androidx.collection.FloatList r4 = r7.startShiftPoints
            java.util.List<androidx.compose.material3.carousel.KeylineList> r5 = r7.startKeylineSteps
            int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r6 <= 0) goto L30
            float r1 = androidx.compose.material3.carousel.StrategyKt.access$lerp(r0, r3, r2, r9, r8)
            androidx.collection.FloatList r4 = r7.endShiftPoints
            java.util.List<androidx.compose.material3.carousel.KeylineList> r5 = r7.endKeylineSteps
        L30:
            int r8 = r5.size()
            androidx.compose.material3.carousel.ShiftPointRange r8 = androidx.compose.material3.carousel.StrategyKt.access$getShiftPointRange(r8, r4, r1)
            if (r10 == 0) goto L54
            float r9 = r8.getSteppedInterpolation()
            int r9 = kotlin.math.MathKt.roundToInt(r9)
            if (r9 != 0) goto L49
            int r8 = r8.getFromStepIndex()
            goto L4d
        L49:
            int r8 = r8.getToStepIndex()
        L4d:
            java.lang.Object r8 = r5.get(r8)
            androidx.compose.material3.carousel.KeylineList r8 = (androidx.compose.material3.carousel.KeylineList) r8
            return r8
        L54:
            int r9 = r8.getFromStepIndex()
            java.lang.Object r9 = r5.get(r9)
            androidx.compose.material3.carousel.KeylineList r9 = (androidx.compose.material3.carousel.KeylineList) r9
            int r10 = r8.getToStepIndex()
            java.lang.Object r10 = r5.get(r10)
            androidx.compose.material3.carousel.KeylineList r10 = (androidx.compose.material3.carousel.KeylineList) r10
            float r8 = r8.getSteppedInterpolation()
            androidx.compose.material3.carousel.KeylineList r8 = androidx.compose.material3.carousel.KeylineListKt.lerp(r9, r10, r8)
            return r8
    }

    public final java.util.List<androidx.compose.material3.carousel.KeylineList> getStartKeylineSteps() {
            r1 = this;
            java.util.List<androidx.compose.material3.carousel.KeylineList> r0 = r1.startKeylineSteps
            return r0
    }

    public int hashCode() {
            r2 = this;
            boolean r0 = r2.isValid
            if (r0 != 0) goto L9
            int r0 = java.lang.Boolean.hashCode(r0)
            return r0
        L9:
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r2.availableSpace
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.itemSpacing
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.beforeContentPadding
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.afterContentPadding
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.getItemMainAxisSize()
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.startShiftDistance
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.endShiftDistance
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.collection.FloatList r1 = r2.startShiftPoints
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.collection.FloatList r1 = r2.endShiftPoints
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.material3.carousel.KeylineList r1 = r2.defaultKeylines
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public final boolean isValid() {
            r1 = this;
            boolean r0 = r1.isValid
            return r0
    }
}
