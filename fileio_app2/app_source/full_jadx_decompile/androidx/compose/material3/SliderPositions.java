package androidx.compose.material3;
/* compiled from: Slider.kt */
@kotlin.Deprecated(message = "Not necessary with the introduction of Slider state")
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016R7\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR+\u0010\u0010\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00068F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001b"}, d2 = {"Landroidx/compose/material3/SliderPositions;", "", "initialActiveRange", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "initialTickFractions", "", "(Lkotlin/ranges/ClosedFloatingPointRange;[F)V", "<set-?>", "activeRange", "getActiveRange", "()Lkotlin/ranges/ClosedFloatingPointRange;", "setActiveRange$material3_release", "(Lkotlin/ranges/ClosedFloatingPointRange;)V", "activeRange$delegate", "Landroidx/compose/runtime/MutableState;", "tickFractions", "getTickFractions", "()[F", "setTickFractions$material3_release", "([F)V", "tickFractions$delegate", "equals", "", "other", "hashCode", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SliderPositions {
    public static final int $stable = 0;
    private final androidx.compose.runtime.MutableState activeRange$delegate;
    private final androidx.compose.runtime.MutableState tickFractions$delegate;

    static {
            return
    }

    public SliderPositions() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public SliderPositions(kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r3, float[] r4) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r1 = 2
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r0, r1, r0)
            r2.activeRange$delegate = r3
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r0, r1, r0)
            r2.tickFractions$delegate = r3
            return
    }

    public /* synthetic */ SliderPositions(kotlin.ranges.ClosedFloatingPointRange r1, float[] r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r4 = r3 & 1
            if (r4 == 0) goto Lb
            r1 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            kotlin.ranges.ClosedFloatingPointRange r1 = kotlin.ranges.RangesKt.rangeTo(r1, r4)
        Lb:
            r3 = r3 & 2
            if (r3 == 0) goto L12
            r2 = 0
            float[] r2 = new float[r2]
        L12:
            r0.<init>(r1, r2)
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.material3.SliderPositions
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            kotlin.ranges.ClosedFloatingPointRange r1 = r4.getActiveRange()
            androidx.compose.material3.SliderPositions r5 = (androidx.compose.material3.SliderPositions) r5
            kotlin.ranges.ClosedFloatingPointRange r3 = r5.getActiveRange()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L1b
            return r2
        L1b:
            float[] r1 = r4.getTickFractions()
            float[] r5 = r5.getTickFractions()
            boolean r5 = java.util.Arrays.equals(r1, r5)
            if (r5 != 0) goto L2a
            return r2
        L2a:
            return r0
    }

    public final kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> getActiveRange() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.activeRange$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            kotlin.ranges.ClosedFloatingPointRange r0 = (kotlin.ranges.ClosedFloatingPointRange) r0
            return r0
    }

    public final float[] getTickFractions() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.tickFractions$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            float[] r0 = (float[]) r0
            return r0
    }

    public int hashCode() {
            r2 = this;
            kotlin.ranges.ClosedFloatingPointRange r0 = r2.getActiveRange()
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            float[] r1 = r2.getTickFractions()
            int r1 = java.util.Arrays.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    public final void setActiveRange$material3_release(kotlin.ranges.ClosedFloatingPointRange<java.lang.Float> r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.activeRange$delegate
            r0.setValue(r2)
            return
    }

    public final void setTickFractions$material3_release(float[] r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.tickFractions$delegate
            r0.setValue(r2)
            return
    }
}
