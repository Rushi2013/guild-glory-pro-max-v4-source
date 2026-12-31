package androidx.compose.animation;
/* compiled from: EnterExitTransition.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0016\u0010\u0011\u001a\u00020\u0005HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u000eJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, d2 = {"Landroidx/compose/animation/Scale;", "", "scale", "", "transformOrigin", "Landroidx/compose/ui/graphics/TransformOrigin;", "animationSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "(FJLandroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAnimationSpec", "()Landroidx/compose/animation/core/FiniteAnimationSpec;", "getScale", "()F", "getTransformOrigin-SzJe1aQ", "()J", "J", "component1", "component2", "component2-SzJe1aQ", "component3", "copy", "copy-bnNdC4k", "(FJLandroidx/compose/animation/core/FiniteAnimationSpec;)Landroidx/compose/animation/Scale;", "equals", "", "other", "hashCode", "", "toString", "", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Scale {
    public static final int $stable = 0;
    private final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> animationSpec;
    private final float scale;
    private final long transformOrigin;

    static {
            return
    }

    private Scale(float r1, long r2, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r4) {
            r0 = this;
            r0.<init>()
            r0.scale = r1
            r0.transformOrigin = r2
            r0.animationSpec = r4
            return
    }

    public /* synthetic */ Scale(float r1, long r2, androidx.compose.animation.core.FiniteAnimationSpec r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r4)
            return
    }

    /* renamed from: copy-bnNdC4k$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.animation.Scale m99copybnNdC4k$default(androidx.compose.animation.Scale r0, float r1, long r2, androidx.compose.animation.core.FiniteAnimationSpec r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            float r1 = r0.scale
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            long r2 = r0.transformOrigin
        Lc:
            r5 = r5 & 4
            if (r5 == 0) goto L12
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r4 = r0.animationSpec
        L12:
            androidx.compose.animation.Scale r0 = r0.m101copybnNdC4k(r1, r2, r4)
            return r0
    }

    public final float component1() {
            r1 = this;
            float r0 = r1.scale
            return r0
    }

    /* renamed from: component2-SzJe1aQ  reason: not valid java name */
    public final long m100component2SzJe1aQ() {
            r2 = this;
            long r0 = r2.transformOrigin
            return r0
    }

    public final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> component3() {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r0 = r1.animationSpec
            return r0
    }

    /* renamed from: copy-bnNdC4k  reason: not valid java name */
    public final androidx.compose.animation.Scale m101copybnNdC4k(float r8, long r9, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r11) {
            r7 = this;
            androidx.compose.animation.Scale r6 = new androidx.compose.animation.Scale
            r5 = 0
            r0 = r6
            r1 = r8
            r2 = r9
            r4 = r11
            r0.<init>(r1, r2, r4, r5)
            return r6
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.animation.Scale
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.animation.Scale r8 = (androidx.compose.animation.Scale) r8
            float r1 = r7.scale
            float r3 = r8.scale
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L17
            return r2
        L17:
            long r3 = r7.transformOrigin
            long r5 = r8.transformOrigin
            boolean r1 = androidx.compose.ui.graphics.TransformOrigin.m4225equalsimpl0(r3, r5)
            if (r1 != 0) goto L22
            return r2
        L22:
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1 = r7.animationSpec
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r8 = r8.animationSpec
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r8 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> getAnimationSpec() {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r0 = r1.animationSpec
            return r0
    }

    public final float getScale() {
            r1 = this;
            float r0 = r1.scale
            return r0
    }

    /* renamed from: getTransformOrigin-SzJe1aQ  reason: not valid java name */
    public final long m102getTransformOriginSzJe1aQ() {
            r2 = this;
            long r0 = r2.transformOrigin
            return r0
    }

    public int hashCode() {
            r3 = this;
            float r0 = r3.scale
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            long r1 = r3.transformOrigin
            int r1 = androidx.compose.ui.graphics.TransformOrigin.m4228hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1 = r3.animationSpec
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Scale(scale="
            r0.<init>(r1)
            float r1 = r3.scale
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", transformOrigin="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.transformOrigin
            java.lang.String r1 = androidx.compose.ui.graphics.TransformOrigin.m4229toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", animationSpec="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1 = r3.animationSpec
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
