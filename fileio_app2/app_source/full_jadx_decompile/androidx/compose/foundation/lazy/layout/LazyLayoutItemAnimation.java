package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayoutItemAnimation.kt */
@kotlin.Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 L2\u00020\u0001:\u0001LB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\u0006\u0010C\u001a\u00020\bJ\u0006\u0010D\u001a\u00020\bJ \u0010E\u001a\u00020\b2\u0006\u0010F\u001a\u00020\u00152\u0006\u0010G\u001a\u00020\u001cø\u0001\u0000¢\u0006\u0004\bH\u0010IJ\u0006\u0010J\u001a\u00020\bJ\u0006\u0010K\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\"\u0010\u0014\u001a\u00020\u0015X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R+\u0010#\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\"\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R+\u0010&\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010\"\u001a\u0004\b&\u0010\u001e\"\u0004\b'\u0010 R+\u0010)\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010\"\u001a\u0004\b)\u0010\u001e\"\u0004\b*\u0010 R\u001e\u0010,\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001eR\"\u0010.\u001a\u0004\u0018\u00010-2\b\u0010\u001b\u001a\u0004\u0018\u00010-@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\"\u00101\u001a\u00020\u0015X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b2\u0010\u0017\"\u0004\b3\u0010\u0019R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R1\u00104\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00158F@BX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b7\u0010\"\u001a\u0004\b5\u0010\u0017\"\u0004\b6\u0010\u0019R\u001a\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020:09X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u000e\"\u0004\b=\u0010\u0010R\"\u0010>\u001a\u00020\u0015X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b?\u0010\u0017\"\u0004\b@\u0010\u0019R\u001a\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020B09X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006M"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation;", "", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "onLayerPropertyChanged", "Lkotlin/Function0;", "", "(Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/graphics/GraphicsContext;Lkotlin/jvm/functions/Function0;)V", "fadeInSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "getFadeInSpec", "()Landroidx/compose/animation/core/FiniteAnimationSpec;", "setFadeInSpec", "(Landroidx/compose/animation/core/FiniteAnimationSpec;)V", "fadeOutSpec", "getFadeOutSpec", "setFadeOutSpec", "finalOffset", "Landroidx/compose/ui/unit/IntOffset;", "getFinalOffset-nOcc-ac", "()J", "setFinalOffset--gyyYBs", "(J)V", "J", "<set-?>", "", "isAppearanceAnimationInProgress", "()Z", "setAppearanceAnimationInProgress", "(Z)V", "isAppearanceAnimationInProgress$delegate", "Landroidx/compose/runtime/MutableState;", "isDisappearanceAnimationFinished", "setDisappearanceAnimationFinished", "isDisappearanceAnimationFinished$delegate", "isDisappearanceAnimationInProgress", "setDisappearanceAnimationInProgress", "isDisappearanceAnimationInProgress$delegate", "isPlacementAnimationInProgress", "setPlacementAnimationInProgress", "isPlacementAnimationInProgress$delegate", "isRunningMovingAwayAnimation", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "layer", "getLayer", "()Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "lookaheadOffset", "getLookaheadOffset-nOcc-ac", "setLookaheadOffset--gyyYBs", "placementDelta", "getPlacementDelta-nOcc-ac", "setPlacementDelta--gyyYBs", "placementDelta$delegate", "placementDeltaAnimation", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector2D;", "placementSpec", "getPlacementSpec", "setPlacementSpec", "rawOffset", "getRawOffset-nOcc-ac", "setRawOffset--gyyYBs", "visibilityAnimation", "Landroidx/compose/animation/core/AnimationVector1D;", "animateAppearance", "animateDisappearance", "animatePlacementDelta", "delta", "isMovingAway", "animatePlacementDelta-ar5cAso", "(JZ)V", "cancelPlacementAnimation", "release", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyLayoutItemAnimation {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.Companion Companion = null;
    private static final long NotInitialized = 0;
    private final kotlinx.coroutines.CoroutineScope coroutineScope;
    private androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> fadeInSpec;
    private androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> fadeOutSpec;
    private long finalOffset;
    private final androidx.compose.ui.graphics.GraphicsContext graphicsContext;
    private final androidx.compose.runtime.MutableState isAppearanceAnimationInProgress$delegate;
    private final androidx.compose.runtime.MutableState isDisappearanceAnimationFinished$delegate;
    private final androidx.compose.runtime.MutableState isDisappearanceAnimationInProgress$delegate;
    private final androidx.compose.runtime.MutableState isPlacementAnimationInProgress$delegate;
    private boolean isRunningMovingAwayAnimation;
    private androidx.compose.ui.graphics.layer.GraphicsLayer layer;
    private long lookaheadOffset;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onLayerPropertyChanged;
    private final androidx.compose.runtime.MutableState placementDelta$delegate;
    private final androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> placementDeltaAnimation;
    private androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> placementSpec;
    private long rawOffset;
    private final androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> visibilityAnimation;


    /* compiled from: LazyLayoutItemAnimation.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimation$Companion;", "", "()V", "NotInitialized", "Landroidx/compose/ui/unit/IntOffset;", "getNotInitialized-nOcc-ac", "()J", "J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getNotInitialized-nOcc-ac  reason: not valid java name */
        public final long m845getNotInitializednOccac() {
                r2 = this;
                long r0 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.access$getNotInitialized$cp()
                return r0
        }
    }

    static {
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$Companion r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.Companion = r0
            r0 = 8
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.$stable = r0
            r0 = 2147483647(0x7fffffff, float:NaN)
            long r0 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r0)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.NotInitialized = r0
            return
    }

    public LazyLayoutItemAnimation(kotlinx.coroutines.CoroutineScope r22, androidx.compose.ui.graphics.GraphicsContext r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24) {
            r21 = this;
            r0 = r21
            r1 = r23
            r21.<init>()
            r2 = r22
            r0.coroutineScope = r2
            r0.graphicsContext = r1
            r2 = r24
            r0.onLayerPropertyChanged = r2
            r2 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r3 = 0
            r4 = 2
            androidx.compose.runtime.MutableState r5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r3, r4, r3)
            r0.isPlacementAnimationInProgress$delegate = r5
            androidx.compose.runtime.MutableState r5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r3, r4, r3)
            r0.isAppearanceAnimationInProgress$delegate = r5
            androidx.compose.runtime.MutableState r5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r3, r4, r3)
            r0.isDisappearanceAnimationInProgress$delegate = r5
            androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r3, r4, r3)
            r0.isDisappearanceAnimationFinished$delegate = r2
            long r5 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.NotInitialized
            r0.rawOffset = r5
            androidx.compose.ui.unit.IntOffset$Companion r2 = androidx.compose.ui.unit.IntOffset.Companion
            long r7 = r2.m6437getZeronOccac()
            r0.finalOffset = r7
            if (r1 == 0) goto L43
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r23.createGraphicsLayer()
            goto L44
        L43:
            r1 = r3
        L44:
            r0.layer = r1
            androidx.compose.animation.core.Animatable r1 = new androidx.compose.animation.core.Animatable
            androidx.compose.ui.unit.IntOffset$Companion r2 = androidx.compose.ui.unit.IntOffset.Companion
            long r7 = r2.m6437getZeronOccac()
            androidx.compose.ui.unit.IntOffset r8 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r7)
            androidx.compose.ui.unit.IntOffset$Companion r2 = androidx.compose.ui.unit.IntOffset.Companion
            androidx.compose.animation.core.TwoWayConverter r9 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r2)
            r12 = 12
            r13 = 0
            r10 = 0
            r11 = 0
            r7 = r1
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r0.placementDeltaAnimation = r1
            androidx.compose.animation.core.Animatable r1 = new androidx.compose.animation.core.Animatable
            r2 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r15 = java.lang.Float.valueOf(r2)
            kotlin.jvm.internal.FloatCompanionObject r2 = kotlin.jvm.internal.FloatCompanionObject.INSTANCE
            androidx.compose.animation.core.TwoWayConverter r16 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r2)
            r19 = 12
            r20 = 0
            r17 = 0
            r18 = 0
            r14 = r1
            r14.<init>(r15, r16, r17, r18, r19, r20)
            r0.visibilityAnimation = r1
            androidx.compose.ui.unit.IntOffset$Companion r1 = androidx.compose.ui.unit.IntOffset.Companion
            long r1 = r1.m6437getZeronOccac()
            androidx.compose.ui.unit.IntOffset r1 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r1)
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r3, r4, r3)
            r0.placementDelta$delegate = r1
            r0.lookaheadOffset = r5
            return
    }

    public /* synthetic */ LazyLayoutItemAnimation(kotlinx.coroutines.CoroutineScope r1, androidx.compose.ui.graphics.GraphicsContext r2, kotlin.jvm.functions.Function0 r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r5 = r4 & 2
            if (r5 == 0) goto L5
            r2 = 0
        L5:
            r4 = r4 & 4
            if (r4 == 0) goto Ld
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$1 r3 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.AnonymousClass1.INSTANCE
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
        Ld:
            r0.<init>(r1, r2, r3)
            return
    }

    public static final /* synthetic */ long access$getNotInitialized$cp() {
            long r0 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.NotInitialized
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function0 access$getOnLayerPropertyChanged$p(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r0) {
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.onLayerPropertyChanged
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.Animatable access$getPlacementDeltaAnimation$p(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r0) {
            androidx.compose.animation.core.Animatable<androidx.compose.ui.unit.IntOffset, androidx.compose.animation.core.AnimationVector2D> r0 = r0.placementDeltaAnimation
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.Animatable access$getVisibilityAnimation$p(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r0) {
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r0 = r0.visibilityAnimation
            return r0
    }

    public static final /* synthetic */ void access$setAppearanceAnimationInProgress(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r0, boolean r1) {
            r0.setAppearanceAnimationInProgress(r1)
            return
    }

    public static final /* synthetic */ void access$setDisappearanceAnimationFinished(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r0, boolean r1) {
            r0.setDisappearanceAnimationFinished(r1)
            return
    }

    public static final /* synthetic */ void access$setDisappearanceAnimationInProgress(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r0, boolean r1) {
            r0.setDisappearanceAnimationInProgress(r1)
            return
    }

    public static final /* synthetic */ void access$setPlacementAnimationInProgress(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r0, boolean r1) {
            r0.setPlacementAnimationInProgress(r1)
            return
    }

    /* renamed from: access$setPlacementDelta--gyyYBs  reason: not valid java name */
    public static final /* synthetic */ void m835access$setPlacementDeltagyyYBs(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r0, long r1) {
            r0.m836setPlacementDeltagyyYBs(r1)
            return
    }

    public static final /* synthetic */ void access$setRunningMovingAwayAnimation$p(androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation r0, boolean r1) {
            r0.isRunningMovingAwayAnimation = r1
            return
    }

    private final void setAppearanceAnimationInProgress(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isAppearanceAnimationInProgress$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    private final void setDisappearanceAnimationFinished(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isDisappearanceAnimationFinished$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    private final void setDisappearanceAnimationInProgress(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isDisappearanceAnimationInProgress$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    private final void setPlacementAnimationInProgress(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isPlacementAnimationInProgress$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    /* renamed from: setPlacementDelta--gyyYBs  reason: not valid java name */
    private final void m836setPlacementDeltagyyYBs(long r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.placementDelta$delegate
            androidx.compose.ui.unit.IntOffset r2 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r2)
            r0.setValue(r2)
            return
    }

    public final void animateAppearance() {
            r11 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayer r4 = r11.layer
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r3 = r11.fadeInSpec
            boolean r0 = r11.isAppearanceAnimationInProgress()
            if (r0 != 0) goto L36
            if (r3 == 0) goto L36
            if (r4 != 0) goto Lf
            goto L36
        Lf:
            r0 = 1
            r11.setAppearanceAnimationInProgress(r0)
            boolean r0 = r11.isDisappearanceAnimationInProgress()
            r1 = r0 ^ 1
            if (r0 != 0) goto L1f
            r0 = 0
            r4.setAlpha(r0)
        L1f:
            kotlinx.coroutines.CoroutineScope r6 = r11.coroutineScope
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2 r7 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2
            r5 = 0
            r0 = r7
            r2 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r8 = r7
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r9 = 3
            r10 = 0
            r0 = 0
            r7 = 0
            r5 = r6
            r6 = r0
            kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
            return
        L36:
            boolean r0 = r11.isDisappearanceAnimationInProgress()
            if (r0 == 0) goto L56
            if (r4 != 0) goto L3f
            goto L44
        L3f:
            r0 = 1065353216(0x3f800000, float:1.0)
            r4.setAlpha(r0)
        L44:
            kotlinx.coroutines.CoroutineScope r5 = r11.coroutineScope
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$1 r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$1
            r1 = 0
            r0.<init>(r11, r1)
            r8 = r0
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r9 = 3
            r10 = 0
            r6 = 0
            r7 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
        L56:
            return
    }

    public final void animateDisappearance() {
            r9 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r9.layer
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1 = r9.fadeOutSpec
            if (r0 == 0) goto L24
            boolean r2 = r9.isDisappearanceAnimationInProgress()
            if (r2 != 0) goto L24
            if (r1 != 0) goto Lf
            goto L24
        Lf:
            r2 = 1
            r9.setDisappearanceAnimationInProgress(r2)
            kotlinx.coroutines.CoroutineScope r3 = r9.coroutineScope
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1 r2 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateDisappearance$1
            r4 = 0
            r2.<init>(r9, r1, r0, r4)
            r6 = r2
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 3
            r8 = 0
            r5 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
        L24:
            return
    }

    /* renamed from: animatePlacementDelta-ar5cAso  reason: not valid java name */
    public final void m837animatePlacementDeltaar5cAso(long r12, boolean r14) {
            r11 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r2 = r11.placementSpec
            if (r2 != 0) goto L5
            return
        L5:
            long r0 = r11.m840getPlacementDeltanOccac()
            long r3 = androidx.compose.ui.unit.IntOffset.m6430minusqkQi6aY(r0, r12)
            r11.m836setPlacementDeltagyyYBs(r3)
            r12 = 1
            r11.setPlacementAnimationInProgress(r12)
            r11.isRunningMovingAwayAnimation = r14
            kotlinx.coroutines.CoroutineScope r12 = r11.coroutineScope
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1 r13 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1
            r5 = 0
            r0 = r13
            r1 = r11
            r0.<init>(r1, r2, r3, r5)
            r8 = r13
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r9 = 3
            r10 = 0
            r6 = 0
            r7 = 0
            r5 = r12
            kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
            return
    }

    public final void cancelPlacementAnimation() {
            r7 = this;
            boolean r0 = r7.isPlacementAnimationInProgress()
            if (r0 == 0) goto L17
            kotlinx.coroutines.CoroutineScope r1 = r7.coroutineScope
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$cancelPlacementAnimation$1 r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$cancelPlacementAnimation$1
            r2 = 0
            r0.<init>(r7, r2)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 3
            r6 = 0
            r3 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
        L17:
            return
    }

    public final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> getFadeInSpec() {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r0 = r1.fadeInSpec
            return r0
    }

    public final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> getFadeOutSpec() {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r0 = r1.fadeOutSpec
            return r0
    }

    /* renamed from: getFinalOffset-nOcc-ac  reason: not valid java name */
    public final long m838getFinalOffsetnOccac() {
            r2 = this;
            long r0 = r2.finalOffset
            return r0
    }

    public final androidx.compose.ui.graphics.layer.GraphicsLayer getLayer() {
            r1 = this;
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r1.layer
            return r0
    }

    /* renamed from: getLookaheadOffset-nOcc-ac  reason: not valid java name */
    public final long m839getLookaheadOffsetnOccac() {
            r2 = this;
            long r0 = r2.lookaheadOffset
            return r0
    }

    /* renamed from: getPlacementDelta-nOcc-ac  reason: not valid java name */
    public final long m840getPlacementDeltanOccac() {
            r2 = this;
            androidx.compose.runtime.MutableState r0 = r2.placementDelta$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.unit.IntOffset r0 = (androidx.compose.ui.unit.IntOffset) r0
            long r0 = r0.m6436unboximpl()
            return r0
    }

    public final androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> getPlacementSpec() {
            r1 = this;
            androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r0 = r1.placementSpec
            return r0
    }

    /* renamed from: getRawOffset-nOcc-ac  reason: not valid java name */
    public final long m841getRawOffsetnOccac() {
            r2 = this;
            long r0 = r2.rawOffset
            return r0
    }

    public final boolean isAppearanceAnimationInProgress() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isAppearanceAnimationInProgress$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final boolean isDisappearanceAnimationFinished() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isDisappearanceAnimationFinished$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final boolean isDisappearanceAnimationInProgress() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isDisappearanceAnimationInProgress$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final boolean isPlacementAnimationInProgress() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isPlacementAnimationInProgress$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final boolean isRunningMovingAwayAnimation() {
            r1 = this;
            boolean r0 = r1.isRunningMovingAwayAnimation
            return r0
    }

    public final void release() {
            r9 = this;
            boolean r0 = r9.isPlacementAnimationInProgress()
            r1 = 0
            r2 = 0
            if (r0 == 0) goto L1c
            r9.setPlacementAnimationInProgress(r1)
            kotlinx.coroutines.CoroutineScope r3 = r9.coroutineScope
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$1 r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$1
            r0.<init>(r9, r2)
            r6 = r0
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
        L1c:
            boolean r0 = r9.isAppearanceAnimationInProgress()
            if (r0 == 0) goto L36
            r9.setAppearanceAnimationInProgress(r1)
            kotlinx.coroutines.CoroutineScope r3 = r9.coroutineScope
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$2 r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$2
            r0.<init>(r9, r2)
            r6 = r0
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
        L36:
            boolean r0 = r9.isDisappearanceAnimationInProgress()
            if (r0 == 0) goto L50
            r9.setDisappearanceAnimationInProgress(r1)
            kotlinx.coroutines.CoroutineScope r3 = r9.coroutineScope
            androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$3 r0 = new androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$release$3
            r0.<init>(r9, r2)
            r6 = r0
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
        L50:
            r9.isRunningMovingAwayAnimation = r1
            androidx.compose.ui.unit.IntOffset$Companion r0 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = r0.m6437getZeronOccac()
            r9.m836setPlacementDeltagyyYBs(r0)
            long r0 = androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation.NotInitialized
            r9.rawOffset = r0
            androidx.compose.ui.graphics.layer.GraphicsLayer r0 = r9.layer
            if (r0 == 0) goto L6a
            androidx.compose.ui.graphics.GraphicsContext r1 = r9.graphicsContext
            if (r1 == 0) goto L6a
            r1.releaseGraphicsLayer(r0)
        L6a:
            r9.layer = r2
            r9.fadeInSpec = r2
            r9.fadeOutSpec = r2
            r9.placementSpec = r2
            return
    }

    public final void setFadeInSpec(androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1) {
            r0 = this;
            r0.fadeInSpec = r1
            return
    }

    public final void setFadeOutSpec(androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r1) {
            r0 = this;
            r0.fadeOutSpec = r1
            return
    }

    /* renamed from: setFinalOffset--gyyYBs  reason: not valid java name */
    public final void m842setFinalOffsetgyyYBs(long r1) {
            r0 = this;
            r0.finalOffset = r1
            return
    }

    /* renamed from: setLookaheadOffset--gyyYBs  reason: not valid java name */
    public final void m843setLookaheadOffsetgyyYBs(long r1) {
            r0 = this;
            r0.lookaheadOffset = r1
            return
    }

    public final void setPlacementSpec(androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r1) {
            r0 = this;
            r0.placementSpec = r1
            return
    }

    /* renamed from: setRawOffset--gyyYBs  reason: not valid java name */
    public final void m844setRawOffsetgyyYBs(long r1) {
            r0 = this;
            r0.rawOffset = r1
            return
    }
}
