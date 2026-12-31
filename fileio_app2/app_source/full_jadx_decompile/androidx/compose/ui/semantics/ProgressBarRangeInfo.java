package androidx.compose.ui.semantics;
/* compiled from: SemanticsProperties.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0007H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", "", "current", "", "range", "Lkotlin/ranges/ClosedFloatingPointRange;", "steps", "", "(FLkotlin/ranges/ClosedFloatingPointRange;I)V", "getCurrent", "()F", "getRange", "()Lkotlin/ranges/ClosedFloatingPointRange;", "getSteps", "()I", "equals", "", "other", "hashCode", "toString", "", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ProgressBarRangeInfo {
    public static final int $stable = 0;
    public static final androidx.compose.ui.semantics.ProgressBarRangeInfo.Companion Companion = null;
    private static final androidx.compose.ui.semantics.ProgressBarRangeInfo Indeterminate = null;
    private final float current;
    private final kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> range;
    private final int steps;

    /* compiled from: SemanticsProperties.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/semantics/ProgressBarRangeInfo$Companion;", "", "()V", "Indeterminate", "Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", "getIndeterminate", "()Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.ui.semantics.ProgressBarRangeInfo getIndeterminate() {
                r1 = this;
                androidx.compose.ui.semantics.ProgressBarRangeInfo r0 = androidx.compose.ui.semantics.ProgressBarRangeInfo.access$getIndeterminate$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.semantics.ProgressBarRangeInfo$Companion r0 = new androidx.compose.ui.semantics.ProgressBarRangeInfo$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.semantics.ProgressBarRangeInfo.Companion = r0
            androidx.compose.ui.semantics.ProgressBarRangeInfo r0 = new androidx.compose.ui.semantics.ProgressBarRangeInfo
            r1 = 0
            kotlin.ranges.ClosedFloatingPointRange r4 = kotlin.ranges.RangesKt.rangeTo(r1, r1)
            r6 = 4
            r7 = 0
            r3 = 0
            r5 = 0
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            androidx.compose.ui.semantics.ProgressBarRangeInfo.Indeterminate = r0
            return
    }

    public ProgressBarRangeInfo(float r1, kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.current = r1
            r0.range = r2
            r0.steps = r3
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto L10
            return
        L10:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "current must not be NaN"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    public /* synthetic */ ProgressBarRangeInfo(float r1, kotlin.ranges.ClosedFloatingPointRange r2, int r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            r0.<init>(r1, r2, r3)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.semantics.ProgressBarRangeInfo access$getIndeterminate$cp() {
            androidx.compose.ui.semantics.ProgressBarRangeInfo r0 = androidx.compose.ui.semantics.ProgressBarRangeInfo.Indeterminate
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.semantics.ProgressBarRangeInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            float r1 = r4.current
            androidx.compose.ui.semantics.ProgressBarRangeInfo r5 = (androidx.compose.ui.semantics.ProgressBarRangeInfo) r5
            float r3 = r5.current
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L27
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r1 = r4.range
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r3 = r5.range
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L1f
            return r2
        L1f:
            int r1 = r4.steps
            int r5 = r5.steps
            if (r1 == r5) goto L26
            return r2
        L26:
            return r0
        L27:
            return r2
    }

    public final float getCurrent() {
            r1 = this;
            float r0 = r1.current
            return r0
    }

    public final kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> getRange() {
            r1 = this;
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r0 = r1.range
            return r0
    }

    public final int getSteps() {
            r1 = this;
            int r0 = r1.steps
            return r0
    }

    public int hashCode() {
            r2 = this;
            float r0 = r2.current
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r1 = r2.range
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.steps
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ProgressBarRangeInfo(current="
            r0.<init>(r1)
            float r1 = r2.current
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", range="
            java.lang.StringBuilder r0 = r0.append(r1)
            kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r1 = r2.range
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", steps="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.steps
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
