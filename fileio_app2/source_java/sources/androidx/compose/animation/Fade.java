package androidx.compose.animation;
/* compiled from: EnterExitTransition.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Landroidx/compose/animation/Fade;", "", "alpha", "", "animationSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "(FLandroidx/compose/animation/core/FiniteAnimationSpec;)V", "getAlpha", "()F", "getAnimationSpec", "()Landroidx/compose/animation/core/FiniteAnimationSpec;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Fade {
    public static final int $stable = 0;
    private final float alpha;
    private final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> animationSpec;

    static {
            return
    }

    public Fade(float r1, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r2) {
            r0 = this;
            r0.<init>()
            r0.alpha = r1
            r0.animationSpec = r2
            return
    }

    public static /* synthetic */ androidx.compose.animation.Fade copy$default(androidx.compose.animation.Fade r0, float r1, androidx.compose.animation.core.FiniteAnimationSpec r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            float r1 = r0.alpha
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r2 = r0.animationSpec
        Lc:
            androidx.compose.animation.Fade r0 = r0.copy(r1, r2)
            return r0
    }

    public final float component1() {
            r1 = this;
            float r0 = r1.alpha
            return r0
    }

    public final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> component2() {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r0 = r1.animationSpec
            return r0
    }

    public final androidx.compose.animation.Fade copy(float r2, androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r3) {
            r1 = this;
            androidx.compose.animation.Fade r0 = new androidx.compose.animation.Fade
            r0.<init>(r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.animation.Fade
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.animation.Fade r5 = (androidx.compose.animation.Fade) r5
            float r1 = r4.alpha
            float r3 = r5.alpha
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L17
            return r2
        L17:
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1 = r4.animationSpec
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r5 = r5.animationSpec
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final float getAlpha() {
            r1 = this;
            float r0 = r1.alpha
            return r0
    }

    public final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> getAnimationSpec() {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r0 = r1.animationSpec
            return r0
    }

    public int hashCode() {
            r2 = this;
            float r0 = r2.alpha
            int r0 = java.lang.Float.hashCode(r0)
            int r0 = r0 * 31
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1 = r2.animationSpec
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Fade(alpha="
            r0.<init>(r1)
            float r1 = r2.alpha
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", animationSpec="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1 = r2.animationSpec
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
