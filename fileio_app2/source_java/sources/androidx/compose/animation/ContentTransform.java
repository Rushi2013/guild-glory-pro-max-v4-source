package androidx.compose.animation;
/* compiled from: AnimatedContent.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR(\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\t@@X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R+\u0010\u0006\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Landroidx/compose/animation/ContentTransform;", "", "targetContentEnter", "Landroidx/compose/animation/EnterTransition;", "initialContentExit", "Landroidx/compose/animation/ExitTransition;", "targetContentZIndex", "", "sizeTransform", "Landroidx/compose/animation/SizeTransform;", "(Landroidx/compose/animation/EnterTransition;Landroidx/compose/animation/ExitTransition;FLandroidx/compose/animation/SizeTransform;)V", "getInitialContentExit", "()Landroidx/compose/animation/ExitTransition;", "<set-?>", "getSizeTransform", "()Landroidx/compose/animation/SizeTransform;", "setSizeTransform$animation_release", "(Landroidx/compose/animation/SizeTransform;)V", "getTargetContentEnter", "()Landroidx/compose/animation/EnterTransition;", "getTargetContentZIndex", "()F", "setTargetContentZIndex", "(F)V", "targetContentZIndex$delegate", "Landroidx/compose/runtime/MutableFloatState;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContentTransform {
    public static final int $stable = 8;
    private final androidx.compose.animation.ExitTransition initialContentExit;
    private androidx.compose.animation.SizeTransform sizeTransform;
    private final androidx.compose.animation.EnterTransition targetContentEnter;
    private final androidx.compose.runtime.MutableFloatState targetContentZIndex$delegate;

    static {
            return
    }

    public ContentTransform(androidx.compose.animation.EnterTransition r1, androidx.compose.animation.ExitTransition r2, float r3, androidx.compose.animation.SizeTransform r4) {
            r0 = this;
            r0.<init>()
            r0.targetContentEnter = r1
            r0.initialContentExit = r2
            androidx.compose.runtime.MutableFloatState r1 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r3)
            r0.targetContentZIndex$delegate = r1
            r0.sizeTransform = r4
            return
    }

    public /* synthetic */ ContentTransform(androidx.compose.animation.EnterTransition r1, androidx.compose.animation.ExitTransition r2, float r3, androidx.compose.animation.SizeTransform r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r6 = r5 & 4
            if (r6 == 0) goto L5
            r3 = 0
        L5:
            r5 = r5 & 8
            if (r5 == 0) goto L10
            r4 = 0
            r5 = 3
            r6 = 0
            androidx.compose.animation.SizeTransform r4 = androidx.compose.animation.AnimatedContentKt.SizeTransform$default(r4, r6, r5, r6)
        L10:
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public final androidx.compose.animation.ExitTransition getInitialContentExit() {
            r1 = this;
            androidx.compose.animation.ExitTransition r0 = r1.initialContentExit
            return r0
    }

    public final androidx.compose.animation.SizeTransform getSizeTransform() {
            r1 = this;
            androidx.compose.animation.SizeTransform r0 = r1.sizeTransform
            return r0
    }

    public final androidx.compose.animation.EnterTransition getTargetContentEnter() {
            r1 = this;
            androidx.compose.animation.EnterTransition r0 = r1.targetContentEnter
            return r0
    }

    public final float getTargetContentZIndex() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.targetContentZIndex$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    public final void setSizeTransform$animation_release(androidx.compose.animation.SizeTransform r1) {
            r0 = this;
            r0.sizeTransform = r1
            return
    }

    public final void setTargetContentZIndex(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.targetContentZIndex$delegate
            r0.setFloatValue(r2)
            return
    }
}
