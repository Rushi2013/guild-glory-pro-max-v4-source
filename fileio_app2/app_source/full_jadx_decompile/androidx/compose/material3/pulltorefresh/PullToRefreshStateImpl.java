package androidx.compose.material3.pulltorefresh;
/* compiled from: PullToRefresh.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u001b\b\u0002\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\u0010\u0007J\u000e\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u000e\u0010\u0011\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\u0016\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0005H\u0096@¢\u0006\u0002\u0010\u0014R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\r¨\u0006\u0016"}, d2 = {"Landroidx/compose/material3/pulltorefresh/PullToRefreshStateImpl;", "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "()V", "anim", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "(Landroidx/compose/animation/core/Animatable;)V", "distanceFraction", "getDistanceFraction", "()F", "isAnimating", "", "()Z", "animateToHidden", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateToThreshold", "snapTo", "targetValue", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PullToRefreshStateImpl implements androidx.compose.material3.pulltorefresh.PullToRefreshState {
    public static final int $stable = 0;
    public static final androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl.Companion Companion = null;
    private static final androidx.compose.runtime.saveable.Saver<androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl, java.lang.Float> Saver = null;
    private final androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> anim;

    /* compiled from: PullToRefresh.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/material3/pulltorefresh/PullToRefreshStateImpl$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material3/pulltorefresh/PullToRefreshStateImpl;", "", "getSaver", "()Landroidx/compose/runtime/saveable/Saver;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl, java.lang.Float> getSaver() {
                r1 = this;
                androidx.compose.runtime.saveable.Saver r0 = androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl.access$getSaver$cp()
                return r0
        }
    }

    static {
            androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$Companion r0 = new androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl.Companion = r0
            androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$Companion$Saver$1 r0 = androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$Companion$Saver$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$Companion$Saver$2 r1 = androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl$Companion$Saver$2.INSTANCE
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.saveable.Saver r0 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
            androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl.Saver = r0
            return
    }

    public PullToRefreshStateImpl() {
            r8 = this;
            androidx.compose.animation.core.Animatable r7 = new androidx.compose.animation.core.Animatable
            r0 = 0
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            kotlin.jvm.internal.FloatCompanionObject r0 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r2 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r0)
            r5 = 12
            r6 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r8.<init>(r7)
            return
    }

    private PullToRefreshStateImpl(androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r1) {
            r0 = this;
            r0.<init>()
            r0.anim = r1
            return
    }

    public /* synthetic */ PullToRefreshStateImpl(androidx.compose.animation.core.Animatable r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ androidx.compose.animation.core.Animatable access$getAnim$p(androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl r0) {
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r0.anim
            return r0
    }

    public static final /* synthetic */ androidx.compose.runtime.saveable.Saver access$getSaver$cp() {
            androidx.compose.runtime.saveable.Saver<androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl, java.lang.Float> r0 = androidx.compose.material3.pulltorefresh.PullToRefreshStateImpl.Saver
            return r0
    }

    @Override // androidx.compose.material3.pulltorefresh.PullToRefreshState
    public java.lang.Object animateToHidden(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            r8 = this;
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r8.anim
            r1 = 0
            java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
            r6 = 14
            r7 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = r9
            java.lang.Object r9 = androidx.compose.animation.core.Animatable.animateTo$default(r0, r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r9 != r0) goto L19
            return r9
        L19:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
    }

    @Override // androidx.compose.material3.pulltorefresh.PullToRefreshState
    public java.lang.Object animateToThreshold(kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
            r8 = this;
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r8.anim
            r1 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
            r6 = 14
            r7 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = r9
            java.lang.Object r9 = androidx.compose.animation.core.Animatable.animateTo$default(r0, r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r9 != r0) goto L1a
            return r9
        L1a:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
    }

    @Override // androidx.compose.material3.pulltorefresh.PullToRefreshState
    public float getDistanceFraction() {
            r1 = this;
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r1.anim
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    @Override // androidx.compose.material3.pulltorefresh.PullToRefreshState
    public boolean isAnimating() {
            r1 = this;
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r1.anim
            boolean r0 = r0.isRunning()
            return r0
    }

    @Override // androidx.compose.material3.pulltorefresh.PullToRefreshState
    public java.lang.Object snapTo(float r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r1 = this;
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r1.anim
            java.lang.Float r2 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r2)
            java.lang.Object r2 = r0.snapTo(r2, r3)
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto L11
            return r2
        L11:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }
}
