package androidx.compose.animation.core;
/* compiled from: AnimationSpec.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0006H\u0016J,\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00190\u0018\"\b\b\u0001\u0010\u0019*\u00020\u001a2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\u00190\u001cH\u0016R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0010\u0010\f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d"}, d2 = {"Landroidx/compose/animation/core/ArcAnimationSpec;", "T", "Landroidx/compose/animation/core/DurationBasedAnimationSpec;", "mode", "Landroidx/compose/animation/core/ArcMode;", "durationMillis", "", "delayMillis", "easing", "Landroidx/compose/animation/core/Easing;", "(IIILandroidx/compose/animation/core/Easing;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getDelayMillis", "()I", "getDurationMillis", "getEasing", "()Landroidx/compose/animation/core/Easing;", "getMode--9T-Mq4", "I", "equals", "", "other", "", "hashCode", "vectorize", "Landroidx/compose/animation/core/VectorizedDurationBasedAnimationSpec;", "V", "Landroidx/compose/animation/core/AnimationVector;", "converter", "Landroidx/compose/animation/core/TwoWayConverter;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ArcAnimationSpec<T> implements androidx.compose.animation.core.DurationBasedAnimationSpec<T> {
    public static final int $stable = 0;
    private final int delayMillis;
    private final int durationMillis;
    private final androidx.compose.animation.core.Easing easing;
    private final int mode;

    static {
            return
    }

    private ArcAnimationSpec(int r1, int r2, int r3, androidx.compose.animation.core.Easing r4) {
            r0 = this;
            r0.<init>()
            r0.mode = r1
            r0.durationMillis = r2
            r0.delayMillis = r3
            r0.easing = r4
            return
    }

    public /* synthetic */ ArcAnimationSpec(int r7, int r8, int r9, androidx.compose.animation.core.Easing r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            r6 = this;
            r12 = r11 & 1
            if (r12 == 0) goto La
            androidx.compose.animation.core.ArcMode$Companion r7 = androidx.compose.animation.core.ArcMode.Companion
            int r7 = r7.m151getArcBelow9TMq4()
        La:
            r1 = r7
            r7 = r11 & 2
            if (r7 == 0) goto L11
            r8 = 300(0x12c, float:4.2E-43)
        L11:
            r2 = r8
            r7 = r11 & 4
            if (r7 == 0) goto L17
            r9 = 0
        L17:
            r3 = r9
            r7 = r11 & 8
            if (r7 == 0) goto L20
            androidx.compose.animation.core.Easing r10 = androidx.compose.animation.core.EasingKt.getFastOutSlowInEasing()
        L20:
            r4 = r10
            r5 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public /* synthetic */ ArcAnimationSpec(int r1, int r2, int r3, androidx.compose.animation.core.Easing r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            if (r3 != r4) goto L4
            r4 = 1
            return r4
        L4:
            boolean r0 = r4 instanceof androidx.compose.animation.core.ArcAnimationSpec
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            int r0 = r3.mode
            androidx.compose.animation.core.ArcAnimationSpec r4 = (androidx.compose.animation.core.ArcAnimationSpec) r4
            int r2 = r4.mode
            boolean r0 = androidx.compose.animation.core.ArcMode.m146equalsimpl0(r0, r2)
            if (r0 != 0) goto L17
            return r1
        L17:
            int r0 = r3.durationMillis
            int r2 = r4.durationMillis
            if (r0 == r2) goto L1e
            return r1
        L1e:
            int r0 = r3.delayMillis
            int r2 = r4.delayMillis
            if (r0 == r2) goto L25
            return r1
        L25:
            androidx.compose.animation.core.Easing r0 = r3.easing
            androidx.compose.animation.core.Easing r4 = r4.easing
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            return r4
    }

    public final int getDelayMillis() {
            r1 = this;
            int r0 = r1.delayMillis
            return r0
    }

    public final int getDurationMillis() {
            r1 = this;
            int r0 = r1.durationMillis
            return r0
    }

    public final androidx.compose.animation.core.Easing getEasing() {
            r1 = this;
            androidx.compose.animation.core.Easing r0 = r1.easing
            return r0
    }

    /* renamed from: getMode--9T-Mq4  reason: not valid java name */
    public final int m142getMode9TMq4() {
            r1 = this;
            int r0 = r1.mode
            return r0
    }

    public int hashCode() {
            r2 = this;
            int r0 = r2.mode
            int r0 = androidx.compose.animation.core.ArcMode.m147hashCodeimpl(r0)
            int r0 = r0 * 31
            int r1 = r2.durationMillis
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.delayMillis
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.animation.core.Easing r1 = r2.easing
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.animation.core.AnimationSpec
    public /* bridge */ /* synthetic */ androidx.compose.animation.core.VectorizedAnimationSpec vectorize(androidx.compose.animation.core.TwoWayConverter r1) {
            r0 = this;
            androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r1 = r0.vectorize(r1)
            androidx.compose.animation.core.VectorizedAnimationSpec r1 = (androidx.compose.animation.core.VectorizedAnimationSpec) r1
            return r1
    }

    @Override // androidx.compose.animation.core.DurationBasedAnimationSpec, androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.AnimationSpec
    public <V extends androidx.compose.animation.core.AnimationVector> androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec<V> vectorize(androidx.compose.animation.core.TwoWayConverter<T, V> r9) {
            r8 = this;
            androidx.compose.animation.core.VectorizedKeyframesSpec r9 = new androidx.compose.animation.core.VectorizedKeyframesSpec
            r0 = 0
            int r1 = r8.durationMillis
            androidx.collection.IntList r1 = androidx.collection.IntListKt.intListOf(r0, r1)
            androidx.collection.IntObjectMap r2 = androidx.collection.IntObjectMapKt.emptyIntObjectMap()
            int r3 = r8.durationMillis
            int r4 = r8.delayMillis
            androidx.compose.animation.core.Easing r5 = r8.easing
            int r6 = r8.mode
            r7 = 0
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r9 = (androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec) r9
            return r9
    }

    @Override // androidx.compose.animation.core.FiniteAnimationSpec, androidx.compose.animation.core.AnimationSpec
    public /* bridge */ /* synthetic */ androidx.compose.animation.core.VectorizedFiniteAnimationSpec vectorize(androidx.compose.animation.core.TwoWayConverter r1) {
            r0 = this;
            androidx.compose.animation.core.VectorizedDurationBasedAnimationSpec r1 = r0.vectorize(r1)
            androidx.compose.animation.core.VectorizedFiniteAnimationSpec r1 = (androidx.compose.animation.core.VectorizedFiniteAnimationSpec) r1
            return r1
    }
}
