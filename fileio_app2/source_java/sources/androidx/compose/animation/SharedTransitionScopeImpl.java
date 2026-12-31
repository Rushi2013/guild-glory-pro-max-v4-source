package androidx.compose.animation;
/* compiled from: SharedTransitionScope.kt */
@kotlin.Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002:\u0001uB\u0017\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0016J\u0015\u00100\u001a\u00020\u001b2\u0006\u00101\u001a\u000202H\u0000¢\u0006\u0002\b3J\u0015\u00104\u001a\u00020\u001b2\u0006\u00105\u001a\u00020\u001eH\u0000¢\u0006\u0002\b6J\u0015\u00107\u001a\u00020\u001b2\u0006\u00105\u001a\u00020\u001eH\u0000¢\u0006\u0002\b8J\u0015\u00109\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020;H\u0000¢\u0006\u0002\b<J\u0015\u0010=\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020;H\u0000¢\u0006\u0002\b>J\u0015\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020$H\u0017¢\u0006\u0002\u0010BJM\u0010C\u001a\u00020;2\u0006\u0010D\u001a\u00020%2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\n2\u0006\u0010J\u001a\u00020@2\u0006\u0010K\u001a\u00020-2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\nH\u0003¢\u0006\u0002\u0010OJ\u0010\u0010P\u001a\u00020%2\u0006\u0010A\u001a\u00020$H\u0002J\b\u0010&\u001a\u00020\u001bH\u0002J3\u0010Q\u001a\u00020R*\u00020\u00122\u0006\u0010S\u001a\u00020\u00122\b\b\u0002\u0010T\u001a\u00020R2\b\b\u0002\u0010U\u001a\u00020\nH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bV\u0010WJ>\u0010X\u001a\u00020Y*\u00020Y2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020\n0\u001a2\u0006\u0010L\u001a\u00020M2\u001a\u0010K\u001a\u0016\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020]\u0012\u0006\u0012\u0004\u0018\u00010^0[H\u0016J\\\u0010_\u001a\u00020Y*\u00020Y2\u0006\u0010J\u001a\u00020@2\u0006\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020e2\u0006\u0010f\u001a\u00020g2\u0006\u0010h\u001a\u00020i2\u0006\u0010G\u001a\u00020H2\u0006\u0010N\u001a\u00020\n2\u0006\u0010L\u001a\u00020M2\u0006\u0010K\u001a\u00020-H\u0016Jp\u0010j\u001a\u00020Y\"\u0004\b\u0000\u0010k*\u00020Y2\u0006\u0010J\u001a\u00020@2\u000e\u0010l\u001a\n\u0012\u0004\u0012\u0002Hk\u0018\u00010m2\u0012\u0010n\u001a\u000e\u0012\u0004\u0012\u0002Hk\u0012\u0004\u0012\u00020\n0'2\u0006\u0010f\u001a\u00020g2\b\b\u0002\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\n2\u0006\u0010N\u001a\u00020\n2\u0006\u0010L\u001a\u00020M2\u0006\u0010K\u001a\u00020-H\u0002JS\u0010o\u001a\u00020Y*\u00020Y2\u0006\u0010J\u001a\u00020@2\u0006\u0010n\u001a\u00020\n2\b\b\u0002\u0010f\u001a\u00020g2\b\b\u0002\u0010G\u001a\u00020H2\b\b\u0002\u0010N\u001a\u00020\n2\b\b\u0002\u0010L\u001a\u00020M2\b\b\u0002\u0010K\u001a\u00020-H\u0000¢\u0006\u0002\bpJD\u0010D\u001a\u00020Y*\u00020Y2\u0006\u0010q\u001a\u00020@2\u0006\u0010`\u001a\u00020a2\u0006\u0010f\u001a\u00020g2\u0006\u0010G\u001a\u00020H2\u0006\u0010N\u001a\u00020\n2\u0006\u0010L\u001a\u00020M2\u0006\u0010K\u001a\u00020-H\u0016JD\u0010r\u001a\u00020Y*\u00020Y2\u0006\u0010J\u001a\u00020@2\u0006\u0010n\u001a\u00020\n2\u0006\u0010f\u001a\u00020g2\u0006\u0010G\u001a\u00020H2\u0006\u0010N\u001a\u00020\n2\u0006\u0010L\u001a\u00020M2\u0006\u0010K\u001a\u00020-H\u0016J\f\u0010s\u001a\u00020Y*\u00020YH\u0016J\r\u0010t\u001a\u00020\u0012*\u00020\u0012H\u0096\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR+\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n8V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0014\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u00020\u0012X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u0018R\u001a\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u001b0'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010(\u001a\u00020\u0012*\u00020)X\u0096\u0005¢\u0006\u0006\u001a\u0004\b*\u0010+\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006v"}, d2 = {"Landroidx/compose/animation/SharedTransitionScopeImpl;", "Landroidx/compose/animation/SharedTransitionScope;", "Landroidx/compose/ui/layout/LookaheadScope;", "lookaheadScope", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "(Landroidx/compose/ui/layout/LookaheadScope;Lkotlinx/coroutines/CoroutineScope;)V", "getCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "<set-?>", "", "isTransitionActive", "()Z", "setTransitionActive", "(Z)V", "isTransitionActive$delegate", "Landroidx/compose/runtime/MutableState;", "lookaheadRoot", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getLookaheadRoot$animation_release", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "nullableLookaheadRoot", "getNullableLookaheadRoot$animation_release", "setNullableLookaheadRoot$animation_release", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "observeAnimatingBlock", "Lkotlin/Function0;", "", "renderers", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Landroidx/compose/animation/LayerRenderer;", "root", "getRoot$animation_release", "setRoot$animation_release", "sharedElements", "Landroidx/collection/MutableScatterMap;", "", "Landroidx/compose/animation/SharedElement;", "updateTransitionActiveness", "Lkotlin/Function1;", "lookaheadScopeCoordinates", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "getLookaheadScopeCoordinates", "(Landroidx/compose/ui/layout/Placeable$PlacementScope;)Landroidx/compose/ui/layout/LayoutCoordinates;", "OverlayClip", "Landroidx/compose/animation/SharedTransitionScope$OverlayClip;", "clipShape", "Landroidx/compose/ui/graphics/Shape;", "drawInOverlay", "scope", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "drawInOverlay$animation_release", "onLayerRendererCreated", "renderer", "onLayerRendererCreated$animation_release", "onLayerRendererRemoved", "onLayerRendererRemoved$animation_release", "onStateAdded", "sharedElementState", "Landroidx/compose/animation/SharedElementInternalState;", "onStateAdded$animation_release", "onStateRemoved", "onStateRemoved$animation_release", "rememberSharedContentState", "Landroidx/compose/animation/SharedTransitionScope$SharedContentState;", "key", "(Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/SharedTransitionScope$SharedContentState;", "rememberSharedElementState", "sharedElement", "boundsAnimation", "Landroidx/compose/animation/BoundsAnimation;", "placeHolderSize", "Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;", "renderOnlyWhenVisible", "sharedContentState", "clipInOverlayDuringTransition", "zIndexInOverlay", "", "renderInOverlayDuringTransition", "(Landroidx/compose/animation/SharedElement;Landroidx/compose/animation/BoundsAnimation;Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;ZLandroidx/compose/animation/SharedTransitionScope$SharedContentState;Landroidx/compose/animation/SharedTransitionScope$OverlayClip;FZLandroidx/compose/runtime/Composer;I)Landroidx/compose/animation/SharedElementInternalState;", "sharedElementsFor", "localLookaheadPositionOf", "Landroidx/compose/ui/geometry/Offset;", "sourceCoordinates", "relativeToSource", "includeMotionFrameOfReference", "localLookaheadPositionOf-au-aQtc", "(Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/layout/LayoutCoordinates;JZ)J", "renderInSharedTransitionScopeOverlay", "Landroidx/compose/ui/Modifier;", "renderInOverlay", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/graphics/Path;", "sharedBounds", "animatedVisibilityScope", "Landroidx/compose/animation/AnimatedVisibilityScope;", "enter", "Landroidx/compose/animation/EnterTransition;", "exit", "Landroidx/compose/animation/ExitTransition;", "boundsTransform", "Landroidx/compose/animation/BoundsTransform;", "resizeMode", "Landroidx/compose/animation/SharedTransitionScope$ResizeMode;", "sharedBoundsImpl", "T", "parentTransition", "Landroidx/compose/animation/core/Transition;", "visible", "sharedBoundsWithCallerManagedVisibility", "sharedBoundsWithCallerManagedVisibility$animation_release", "state", "sharedElementWithCallerManagedVisibility", "skipToLookaheadSize", "toLookaheadCoordinates", "ShapeBasedClip", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SharedTransitionScopeImpl implements androidx.compose.animation.SharedTransitionScope, androidx.compose.ui.layout.LookaheadScope {
    public static final int $stable = 0;
    private final /* synthetic */ androidx.compose.ui.layout.LookaheadScope $$delegate_0;
    private final kotlinx.coroutines.CoroutineScope coroutineScope;
    private final androidx.compose.runtime.MutableState isTransitionActive$delegate;
    private androidx.compose.ui.layout.LayoutCoordinates nullableLookaheadRoot;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> observeAnimatingBlock;
    private final androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.LayerRenderer> renderers;
    public androidx.compose.ui.layout.LayoutCoordinates root;
    private final androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.animation.SharedElement> sharedElements;
    private final kotlin.jvm.functions.Function1<androidx.compose.animation.SharedTransitionScope, kotlin.Unit> updateTransitionActiveness;

    /* compiled from: SharedTransitionScope.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J(\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Landroidx/compose/animation/SharedTransitionScopeImpl$ShapeBasedClip;", "Landroidx/compose/animation/SharedTransitionScope$OverlayClip;", "clipShape", "Landroidx/compose/ui/graphics/Shape;", "(Landroidx/compose/ui/graphics/Shape;)V", "getClipShape", "()Landroidx/compose/ui/graphics/Shape;", "path", "Landroidx/compose/ui/graphics/Path;", "getClipPath", "state", "Landroidx/compose/animation/SharedTransitionScope$SharedContentState;", "bounds", "Landroidx/compose/ui/geometry/Rect;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "density", "Landroidx/compose/ui/unit/Density;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class ShapeBasedClip implements androidx.compose.animation.SharedTransitionScope.OverlayClip {
        private final androidx.compose.ui.graphics.Shape clipShape;
        private final androidx.compose.ui.graphics.Path path;

        public ShapeBasedClip(androidx.compose.ui.graphics.Shape r1) {
                r0 = this;
                r0.<init>()
                r0.clipShape = r1
                androidx.compose.ui.graphics.Path r1 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
                r0.path = r1
                return
        }

        @Override // androidx.compose.animation.SharedTransitionScope.OverlayClip
        public androidx.compose.ui.graphics.Path getClipPath(androidx.compose.animation.SharedTransitionScope.SharedContentState r4, androidx.compose.ui.geometry.Rect r5, androidx.compose.ui.unit.LayoutDirection r6, androidx.compose.ui.unit.Density r7) {
                r3 = this;
                androidx.compose.ui.graphics.Path r4 = r3.path
                r4.reset()
                androidx.compose.ui.graphics.Path r4 = r3.path
                androidx.compose.ui.graphics.Shape r0 = r3.clipShape
                long r1 = r5.m3632getSizeNHjbRc()
                androidx.compose.ui.graphics.Outline r6 = r0.mo284createOutlinePq9zytI(r1, r6, r7)
                androidx.compose.ui.graphics.OutlineKt.addOutline(r4, r6)
                androidx.compose.ui.graphics.Path r4 = r3.path
                long r5 = r5.m3634getTopLeftF1C5BW0()
                r4.mo3735translatek4lQ0M(r5)
                androidx.compose.ui.graphics.Path r4 = r3.path
                return r4
        }

        public final androidx.compose.ui.graphics.Shape getClipShape() {
                r1 = this;
                androidx.compose.ui.graphics.Shape r0 = r1.clipShape
                return r0
        }
    }

    static {
            return
    }

    public SharedTransitionScopeImpl(androidx.compose.ui.layout.LookaheadScope r3, kotlinx.coroutines.CoroutineScope r4) {
            r2 = this;
            r2.<init>()
            r2.coroutineScope = r4
            r2.$$delegate_0 = r3
            r3 = 0
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            r0 = 2
            r1 = 0
            androidx.compose.runtime.MutableState r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r4, r1, r0, r1)
            r2.isTransitionActive$delegate = r4
            androidx.compose.animation.SharedTransitionScopeImpl$observeAnimatingBlock$1 r4 = new androidx.compose.animation.SharedTransitionScopeImpl$observeAnimatingBlock$1
            r4.<init>(r2)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r2.observeAnimatingBlock = r4
            androidx.compose.animation.SharedTransitionScopeImpl$updateTransitionActiveness$1 r4 = new androidx.compose.animation.SharedTransitionScopeImpl$updateTransitionActiveness$1
            r4.<init>(r2)
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r2.updateTransitionActiveness = r4
            androidx.compose.runtime.snapshots.SnapshotStateList r4 = androidx.compose.runtime.SnapshotStateKt.mutableStateListOf()
            r2.renderers = r4
            androidx.collection.MutableScatterMap r4 = new androidx.collection.MutableScatterMap
            r0 = 1
            r4.<init>(r3, r0, r1)
            r2.sharedElements = r4
            return
    }

    public static final /* synthetic */ androidx.collection.MutableScatterMap access$getSharedElements$p(androidx.compose.animation.SharedTransitionScopeImpl r0) {
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.animation.SharedElement> r0 = r0.sharedElements
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.SharedElementInternalState access$rememberSharedElementState(androidx.compose.animation.SharedTransitionScopeImpl r0, androidx.compose.animation.SharedElement r1, androidx.compose.animation.BoundsAnimation r2, androidx.compose.animation.SharedTransitionScope.PlaceHolderSize r3, boolean r4, androidx.compose.animation.SharedTransitionScope.SharedContentState r5, androidx.compose.animation.SharedTransitionScope.OverlayClip r6, float r7, boolean r8, androidx.compose.runtime.Composer r9, int r10) {
            androidx.compose.animation.SharedElementInternalState r0 = r0.rememberSharedElementState(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.SharedElement access$sharedElementsFor(androidx.compose.animation.SharedTransitionScopeImpl r0, java.lang.Object r1) {
            androidx.compose.animation.SharedElement r0 = r0.sharedElementsFor(r1)
            return r0
    }

    public static final /* synthetic */ void access$updateTransitionActiveness(androidx.compose.animation.SharedTransitionScopeImpl r0) {
            r0.updateTransitionActiveness()
            return
    }

    private final androidx.compose.animation.SharedElementInternalState rememberSharedElementState(androidx.compose.animation.SharedElement r13, androidx.compose.animation.BoundsAnimation r14, androidx.compose.animation.SharedTransitionScope.PlaceHolderSize r15, boolean r16, androidx.compose.animation.SharedTransitionScope.SharedContentState r17, androidx.compose.animation.SharedTransitionScope.OverlayClip r18, float r19, boolean r20, androidx.compose.runtime.Composer r21, int r22) {
            r12 = this;
            r9 = r17
            r10 = r21
            java.lang.String r0 = "C(rememberSharedElementState)P(6!1,2,4,5!1,7)*1032@54440L467:SharedTransitionScope.kt#xbi5r1"
            r1 = 2066772852(0x7b307374, float:9.161859E35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1a
            r0 = -1
            java.lang.String r2 = "androidx.compose.animation.SharedTransitionScopeImpl.rememberSharedElementState (SharedTransitionScope.kt:1032)"
            r3 = r22
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r3, r0, r2)
        L1a:
            r0 = -663265575(0xffffffffd8775ed9, float:-1.08794696E15)
            java.lang.String r1 = "CC(remember):SharedTransitionScope.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r0, r1)
            java.lang.Object r0 = r21.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L44
            androidx.compose.animation.SharedElementInternalState r11 = new androidx.compose.animation.SharedElementInternalState
            r0 = r11
            r1 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r18
            r6 = r20
            r7 = r17
            r8 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r10.updateRememberedValue(r11)
        L44:
            androidx.compose.animation.SharedElementInternalState r0 = (androidx.compose.animation.SharedElementInternalState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r21)
            r9.setInternalState$animation_release(r0)
            r1 = r13
            r0.setSharedElement(r13)
            r1 = r16
            r0.setRenderOnlyWhenVisible(r1)
            r1 = r14
            r0.setBoundsAnimation(r14)
            r1 = r15
            r0.setPlaceHolderSize(r15)
            r1 = r18
            r0.setOverlayClip(r1)
            r1 = r19
            r0.setZIndex(r1)
            r1 = r20
            r0.setRenderInOverlayDuringTransition(r1)
            r0.setUserState(r9)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L78
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L78:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r21)
            return r0
    }

    private void setTransitionActive(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isTransitionActive$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    private final <T> androidx.compose.ui.Modifier sharedBoundsImpl(androidx.compose.ui.Modifier r13, androidx.compose.animation.SharedTransitionScope.SharedContentState r14, androidx.compose.animation.core.Transition<T> r15, kotlin.jvm.functions.Function1<? super T, java.lang.Boolean> r16, androidx.compose.animation.BoundsTransform r17, androidx.compose.animation.SharedTransitionScope.PlaceHolderSize r18, boolean r19, boolean r20, float r21, androidx.compose.animation.SharedTransitionScope.OverlayClip r22) {
            r12 = this;
            androidx.compose.animation.SharedTransitionScopeImpl$sharedBoundsImpl$1 r11 = new androidx.compose.animation.SharedTransitionScopeImpl$sharedBoundsImpl$1
            r0 = r11
            r1 = r14
            r2 = r15
            r3 = r16
            r4 = r12
            r5 = r18
            r6 = r19
            r7 = r22
            r8 = r21
            r9 = r20
            r10 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function3 r11 = (kotlin.jvm.functions.Function3) r11
            r0 = 1
            r1 = 0
            r2 = r13
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.composed$default(r13, r1, r11, r0, r1)
            return r0
    }

    static /* synthetic */ androidx.compose.ui.Modifier sharedBoundsImpl$default(androidx.compose.animation.SharedTransitionScopeImpl r12, androidx.compose.ui.Modifier r13, androidx.compose.animation.SharedTransitionScope.SharedContentState r14, androidx.compose.animation.core.Transition r15, kotlin.jvm.functions.Function1 r16, androidx.compose.animation.BoundsTransform r17, androidx.compose.animation.SharedTransitionScope.PlaceHolderSize r18, boolean r19, boolean r20, float r21, androidx.compose.animation.SharedTransitionScope.OverlayClip r22, int r23, java.lang.Object r24) {
            r0 = r23 & 16
            if (r0 == 0) goto Lc
            androidx.compose.animation.SharedTransitionScope$PlaceHolderSize$Companion r0 = androidx.compose.animation.SharedTransitionScope.PlaceHolderSize.Companion
            androidx.compose.animation.SharedTransitionScope$PlaceHolderSize r0 = r0.getContentSize()
            r7 = r0
            goto Le
        Lc:
            r7 = r18
        Le:
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r8 = r19
            r9 = r20
            r10 = r21
            r11 = r22
            androidx.compose.ui.Modifier r0 = r1.sharedBoundsImpl(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.Modifier sharedBoundsWithCallerManagedVisibility$animation_release$default(androidx.compose.animation.SharedTransitionScopeImpl r10, androidx.compose.ui.Modifier r11, androidx.compose.animation.SharedTransitionScope.SharedContentState r12, boolean r13, androidx.compose.animation.BoundsTransform r14, androidx.compose.animation.SharedTransitionScope.PlaceHolderSize r15, boolean r16, float r17, androidx.compose.animation.SharedTransitionScope.OverlayClip r18, int r19, java.lang.Object r20) {
            r0 = r19 & 4
            if (r0 == 0) goto La
            androidx.compose.animation.BoundsTransform r0 = androidx.compose.animation.SharedTransitionScopeKt.access$getDefaultBoundsTransform$p()
            r5 = r0
            goto Lb
        La:
            r5 = r14
        Lb:
            r0 = r19 & 8
            if (r0 == 0) goto L17
            androidx.compose.animation.SharedTransitionScope$PlaceHolderSize$Companion r0 = androidx.compose.animation.SharedTransitionScope.PlaceHolderSize.Companion
            androidx.compose.animation.SharedTransitionScope$PlaceHolderSize r0 = r0.getContentSize()
            r6 = r0
            goto L18
        L17:
            r6 = r15
        L18:
            r0 = r19 & 16
            if (r0 == 0) goto L1f
            r0 = 1
            r7 = r0
            goto L21
        L1f:
            r7 = r16
        L21:
            r0 = r19 & 32
            if (r0 == 0) goto L28
            r0 = 0
            r8 = r0
            goto L2a
        L28:
            r8 = r17
        L2a:
            r0 = r19 & 64
            if (r0 == 0) goto L34
            androidx.compose.animation.SharedTransitionScope$OverlayClip r0 = androidx.compose.animation.SharedTransitionScopeKt.access$getParentClip$p()
            r9 = r0
            goto L36
        L34:
            r9 = r18
        L36:
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            androidx.compose.ui.Modifier r0 = r1.sharedBoundsWithCallerManagedVisibility$animation_release(r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
    }

    private final androidx.compose.animation.SharedElement sharedElementsFor(java.lang.Object r3) {
            r2 = this;
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.animation.SharedElement> r0 = r2.sharedElements
            java.lang.Object r0 = r0.get(r3)
            androidx.compose.animation.SharedElement r0 = (androidx.compose.animation.SharedElement) r0
            if (r0 != 0) goto L14
            androidx.compose.animation.SharedElement r0 = new androidx.compose.animation.SharedElement
            r0.<init>(r3, r2)
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.animation.SharedElement> r1 = r2.sharedElements
            r1.set(r3, r0)
        L14:
            return r0
    }

    private final void updateTransitionActiveness() {
            r21 = this;
            r0 = r21
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.animation.SharedElement> r1 = r0.sharedElements
            androidx.collection.ScatterMap r1 = (androidx.collection.ScatterMap) r1
            java.lang.Object[] r2 = r1.keys
            java.lang.Object[] r3 = r1.values
            long[] r1 = r1.metadata
            int r4 = r1.length
            int r4 = r4 + (-2)
            r9 = 7
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r12 = 8
            if (r4 < 0) goto L55
            r14 = 0
        L1a:
            r5 = r1[r14]
            long r7 = ~r5
            long r7 = r7 << r9
            long r7 = r7 & r5
            long r7 = r7 & r10
            int r7 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r7 == 0) goto L50
            int r7 = r14 - r4
            int r7 = ~r7
            int r7 = r7 >>> 31
            int r7 = 8 - r7
            r8 = 0
        L2c:
            if (r8 >= r7) goto L4e
            r17 = 255(0xff, double:1.26E-321)
            long r19 = r5 & r17
            r15 = 128(0x80, double:6.3E-322)
            int r19 = (r19 > r15 ? 1 : (r19 == r15 ? 0 : -1))
            if (r19 >= 0) goto L4a
            int r19 = r14 << 3
            int r19 = r19 + r8
            r20 = r2[r19]
            r19 = r3[r19]
            androidx.compose.animation.SharedElement r19 = (androidx.compose.animation.SharedElement) r19
            boolean r19 = r19.isAnimating()
            if (r19 == 0) goto L4a
            r1 = 1
            goto L56
        L4a:
            long r5 = r5 >> r12
            int r8 = r8 + 1
            goto L2c
        L4e:
            if (r7 != r12) goto L55
        L50:
            if (r14 == r4) goto L55
            int r14 = r14 + 1
            goto L1a
        L55:
            r1 = 0
        L56:
            boolean r2 = r21.isTransitionActive()
            if (r1 == r2) goto La7
            r0.setTransitionActive(r1)
            if (r1 != 0) goto La7
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.animation.SharedElement> r1 = r0.sharedElements
            androidx.collection.ScatterMap r1 = (androidx.collection.ScatterMap) r1
            java.lang.Object[] r2 = r1.keys
            java.lang.Object[] r3 = r1.values
            long[] r1 = r1.metadata
            int r4 = r1.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto La7
            r5 = 0
        L71:
            r6 = r1[r5]
            long r13 = ~r6
            long r13 = r13 << r9
            long r13 = r13 & r6
            long r13 = r13 & r10
            int r13 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r13 == 0) goto La2
            int r13 = r5 - r4
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = 0
        L83:
            if (r14 >= r13) goto La0
            r17 = 255(0xff, double:1.26E-321)
            long r19 = r6 & r17
            r15 = 128(0x80, double:6.3E-322)
            int r19 = (r19 > r15 ? 1 : (r19 == r15 ? 0 : -1))
            if (r19 >= 0) goto L9c
            int r19 = r5 << 3
            int r19 = r19 + r14
            r20 = r2[r19]
            r19 = r3[r19]
            androidx.compose.animation.SharedElement r19 = (androidx.compose.animation.SharedElement) r19
            r19.onSharedTransitionFinished()
        L9c:
            long r6 = r6 >> r12
            int r14 = r14 + 1
            goto L83
        La0:
            if (r13 != r12) goto La7
        La2:
            if (r5 == r4) goto La7
            int r5 = r5 + 1
            goto L71
        La7:
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.compose.animation.SharedElement> r1 = r0.sharedElements
            androidx.collection.ScatterMap r1 = (androidx.collection.ScatterMap) r1
            java.lang.Object[] r2 = r1.keys
            java.lang.Object[] r3 = r1.values
            long[] r1 = r1.metadata
            int r4 = r1.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto Lf6
            r5 = 0
        Lb7:
            r6 = r1[r5]
            long r13 = ~r6
            long r13 = r13 << r9
            long r13 = r13 & r6
            long r13 = r13 & r10
            int r13 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            if (r13 == 0) goto Led
            int r13 = r5 - r4
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = 0
        Lc9:
            if (r14 >= r13) goto Le6
            r17 = 255(0xff, double:1.26E-321)
            long r19 = r6 & r17
            r15 = 128(0x80, double:6.3E-322)
            int r19 = (r19 > r15 ? 1 : (r19 == r15 ? 0 : -1))
            if (r19 >= 0) goto Le2
            int r19 = r5 << 3
            int r19 = r19 + r14
            r20 = r2[r19]
            r19 = r3[r19]
            androidx.compose.animation.SharedElement r19 = (androidx.compose.animation.SharedElement) r19
            r19.updateMatch()
        Le2:
            long r6 = r6 >> r12
            int r14 = r14 + 1
            goto Lc9
        Le6:
            r15 = 128(0x80, double:6.3E-322)
            r17 = 255(0xff, double:1.26E-321)
            if (r13 != r12) goto Lf6
            goto Lf1
        Led:
            r15 = 128(0x80, double:6.3E-322)
            r17 = 255(0xff, double:1.26E-321)
        Lf1:
            if (r5 == r4) goto Lf6
            int r5 = r5 + 1
            goto Lb7
        Lf6:
            androidx.compose.runtime.snapshots.SnapshotStateObserver r1 = androidx.compose.animation.SharedTransitionScopeKt.getSharedTransitionObserver()
            kotlin.jvm.functions.Function1<androidx.compose.animation.SharedTransitionScope, kotlin.Unit> r2 = r0.updateTransitionActiveness
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r0.observeAnimatingBlock
            r1.observeReads(r0, r2, r3)
            return
    }

    @Override // androidx.compose.animation.SharedTransitionScope
    public androidx.compose.animation.SharedTransitionScope.OverlayClip OverlayClip(androidx.compose.ui.graphics.Shape r2) {
            r1 = this;
            androidx.compose.animation.SharedTransitionScopeImpl$ShapeBasedClip r0 = new androidx.compose.animation.SharedTransitionScopeImpl$ShapeBasedClip
            r0.<init>(r2)
            androidx.compose.animation.SharedTransitionScope$OverlayClip r0 = (androidx.compose.animation.SharedTransitionScope.OverlayClip) r0
            return r0
    }

    public final void drawInOverlay$animation_release(androidx.compose.ui.graphics.drawscope.ContentDrawScope r6) {
            r5 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.LayerRenderer> r0 = r5.renderers
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            r2 = 1
            if (r1 <= r2) goto L15
            androidx.compose.animation.SharedTransitionScopeImpl$drawInOverlay$$inlined$sortBy$1 r1 = new androidx.compose.animation.SharedTransitionScopeImpl$drawInOverlay$$inlined$sortBy$1
            r1.<init>()
            java.util.Comparator r1 = (java.util.Comparator) r1
            kotlin.collections.CollectionsKt.sortWith(r0, r1)
        L15:
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.LayerRenderer> r0 = r5.renderers
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            r2 = 0
        L1e:
            if (r2 >= r1) goto L2f
            java.lang.Object r3 = r0.get(r2)
            androidx.compose.animation.LayerRenderer r3 = (androidx.compose.animation.LayerRenderer) r3
            r4 = r6
            androidx.compose.ui.graphics.drawscope.DrawScope r4 = (androidx.compose.ui.graphics.drawscope.DrawScope) r4
            r3.drawInOverlay(r4)
            int r2 = r2 + 1
            goto L1e
        L2f:
            return
    }

    public final kotlinx.coroutines.CoroutineScope getCoroutineScope() {
            r1 = this;
            kotlinx.coroutines.CoroutineScope r0 = r1.coroutineScope
            return r0
    }

    public final androidx.compose.ui.layout.LayoutCoordinates getLookaheadRoot$animation_release() {
            r2 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r2.nullableLookaheadRoot
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Error: Uninitialized LayoutCoordinates. Please make sure when using the SharedTransitionScope composable function, the modifier passed to the child content is being used, or use SharedTransitionLayout instead."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    @Override // androidx.compose.ui.layout.LookaheadScope
    public androidx.compose.ui.layout.LayoutCoordinates getLookaheadScopeCoordinates(androidx.compose.ui.layout.Placeable.PlacementScope r2) {
            r1 = this;
            androidx.compose.ui.layout.LookaheadScope r0 = r1.$$delegate_0
            androidx.compose.ui.layout.LayoutCoordinates r2 = r0.getLookaheadScopeCoordinates(r2)
            return r2
    }

    public final androidx.compose.ui.layout.LayoutCoordinates getNullableLookaheadRoot$animation_release() {
            r1 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r1.nullableLookaheadRoot
            return r0
    }

    public final androidx.compose.ui.layout.LayoutCoordinates getRoot$animation_release() {
            r1 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r1.root
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "root"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
    }

    @Override // androidx.compose.animation.SharedTransitionScope
    public boolean isTransitionActive() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.isTransitionActive$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    @Override // androidx.compose.ui.layout.LookaheadScope
    /* renamed from: localLookaheadPositionOf-au-aQtc  reason: not valid java name */
    public long mo109localLookaheadPositionOfauaQtc(androidx.compose.ui.layout.LayoutCoordinates r7, androidx.compose.ui.layout.LayoutCoordinates r8, long r9, boolean r11) {
            r6 = this;
            androidx.compose.ui.layout.LookaheadScope r0 = r6.$$delegate_0
            r1 = r7
            r2 = r8
            r3 = r9
            r5 = r11
            long r7 = r0.mo109localLookaheadPositionOfauaQtc(r1, r2, r3, r5)
            return r7
    }

    public final void onLayerRendererCreated$animation_release(androidx.compose.animation.LayerRenderer r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.LayerRenderer> r0 = r1.renderers
            r0.add(r2)
            return
    }

    public final void onLayerRendererRemoved$animation_release(androidx.compose.animation.LayerRenderer r2) {
            r1 = this;
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.LayerRenderer> r0 = r1.renderers
            r0.remove(r2)
            return
    }

    public final void onStateAdded$animation_release(androidx.compose.animation.SharedElementInternalState r7) {
            r6 = this;
            androidx.compose.animation.SharedElement r0 = r7.getSharedElement()
            r0.addState(r7)
            kotlin.jvm.functions.Function1<androidx.compose.animation.SharedTransitionScope, kotlin.Unit> r1 = r6.updateTransitionActiveness
            r1.invoke(r6)
            androidx.compose.runtime.snapshots.SnapshotStateObserver r1 = androidx.compose.animation.SharedTransitionScopeKt.getSharedTransitionObserver()
            androidx.compose.animation.SharedTransitionScopeImpl r0 = r0.getScope()
            kotlin.jvm.functions.Function1<androidx.compose.animation.SharedTransitionScope, kotlin.Unit> r2 = r6.updateTransitionActiveness
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r6.observeAnimatingBlock
            r1.observeReads(r0, r2, r3)
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.LayerRenderer> r0 = r6.renderers
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L24:
            boolean r2 = r0.hasNext()
            r3 = -1
            if (r2 == 0) goto L4e
            java.lang.Object r2 = r0.next()
            androidx.compose.animation.LayerRenderer r2 = (androidx.compose.animation.LayerRenderer) r2
            boolean r4 = r2 instanceof androidx.compose.animation.SharedElementInternalState
            r5 = 0
            if (r4 == 0) goto L39
            androidx.compose.animation.SharedElementInternalState r2 = (androidx.compose.animation.SharedElementInternalState) r2
            goto L3a
        L39:
            r2 = r5
        L3a:
            if (r2 == 0) goto L40
            androidx.compose.animation.SharedElement r5 = r2.getSharedElement()
        L40:
            androidx.compose.animation.SharedElement r2 = r7.getSharedElement()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
            if (r2 == 0) goto L4b
            goto L4f
        L4b:
            int r1 = r1 + 1
            goto L24
        L4e:
            r1 = r3
        L4f:
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.LayerRenderer> r0 = r6.renderers
            int r0 = r0.size()
            int r0 = r0 + (-1)
            if (r1 == r0) goto L64
            if (r1 != r3) goto L5c
            goto L64
        L5c:
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.LayerRenderer> r0 = r6.renderers
            int r1 = r1 + 1
            r0.add(r1, r7)
            goto L69
        L64:
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.LayerRenderer> r0 = r6.renderers
            r0.add(r7)
        L69:
            return
    }

    public final void onStateRemoved$animation_release(androidx.compose.animation.SharedElementInternalState r8) {
            r7 = this;
            androidx.compose.animation.SharedElement r0 = r8.getSharedElement()
            r0.removeState(r8)
            kotlin.jvm.functions.Function1<androidx.compose.animation.SharedTransitionScope, kotlin.Unit> r1 = r7.updateTransitionActiveness
            r1.invoke(r7)
            androidx.compose.runtime.snapshots.SnapshotStateObserver r1 = androidx.compose.animation.SharedTransitionScopeKt.getSharedTransitionObserver()
            androidx.compose.animation.SharedTransitionScopeImpl r2 = r0.getScope()
            kotlin.jvm.functions.Function1<androidx.compose.animation.SharedTransitionScope, kotlin.Unit> r3 = r7.updateTransitionActiveness
            kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r7.observeAnimatingBlock
            r1.observeReads(r2, r3, r4)
            androidx.compose.runtime.snapshots.SnapshotStateList<androidx.compose.animation.LayerRenderer> r1 = r7.renderers
            r1.remove(r8)
            androidx.compose.runtime.snapshots.SnapshotStateList r8 = r0.getStates()
            boolean r8 = r8.isEmpty()
            if (r8 == 0) goto L3f
            androidx.compose.animation.SharedTransitionScopeImpl r8 = r0.getScope()
            kotlinx.coroutines.CoroutineScope r1 = r8.coroutineScope
            androidx.compose.animation.SharedTransitionScopeImpl$onStateRemoved$1$1 r8 = new androidx.compose.animation.SharedTransitionScopeImpl$onStateRemoved$1$1
            r2 = 0
            r8.<init>(r0, r2)
            r4 = r8
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 3
            r6 = 0
            r3 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
        L3f:
            return
    }

    @Override // androidx.compose.animation.SharedTransitionScope
    public androidx.compose.animation.SharedTransitionScope.SharedContentState rememberSharedContentState(java.lang.Object r4, androidx.compose.runtime.Composer r5, int r6) {
            r3 = this;
            r0 = 799702514(0x2faa7df2, float:3.101231E-10)
            r5.startReplaceGroup(r0)
            java.lang.String r1 = "C(rememberSharedContentState)912@49465L53:SharedTransitionScope.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.animation.SharedTransitionScopeImpl.rememberSharedContentState (SharedTransitionScope.kt:912)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r6, r1, r2)
        L17:
            r6 = 935469886(0x37c2233e, float:2.3143013E-5)
            java.lang.String r0 = "CC(remember):SharedTransitionScope.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r6, r0)
            boolean r6 = r5.changed(r4)
            java.lang.Object r0 = r5.rememberedValue()
            if (r6 != 0) goto L31
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r6.getEmpty()
            if (r0 != r6) goto L39
        L31:
            androidx.compose.animation.SharedTransitionScope$SharedContentState r0 = new androidx.compose.animation.SharedTransitionScope$SharedContentState
            r0.<init>(r4)
            r5.updateRememberedValue(r0)
        L39:
            androidx.compose.animation.SharedTransitionScope$SharedContentState r0 = (androidx.compose.animation.SharedTransitionScope.SharedContentState) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r5)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L47
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L47:
            r5.endReplaceGroup()
            return r0
    }

    @Override // androidx.compose.animation.SharedTransitionScope
    public androidx.compose.ui.Modifier renderInSharedTransitionScopeOverlay(androidx.compose.ui.Modifier r2, kotlin.jvm.functions.Function0<java.lang.Boolean> r3, float r4, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.LayoutDirection, ? super androidx.compose.ui.unit.Density, ? extends androidx.compose.ui.graphics.Path> r5) {
            r1 = this;
            androidx.compose.animation.RenderInTransitionOverlayNodeElement r0 = new androidx.compose.animation.RenderInTransitionOverlayNodeElement
            r0.<init>(r1, r3, r4, r5)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r2 = r2.then(r0)
            return r2
    }

    public final void setNullableLookaheadRoot$animation_release(androidx.compose.ui.layout.LayoutCoordinates r1) {
            r0 = this;
            r0.nullableLookaheadRoot = r1
            return
    }

    public final void setRoot$animation_release(androidx.compose.ui.layout.LayoutCoordinates r1) {
            r0 = this;
            r0.root = r1
            return
    }

    @Override // androidx.compose.animation.SharedTransitionScope
    public androidx.compose.ui.Modifier sharedBounds(androidx.compose.ui.Modifier r12, androidx.compose.animation.SharedTransitionScope.SharedContentState r13, androidx.compose.animation.AnimatedVisibilityScope r14, androidx.compose.animation.EnterTransition r15, androidx.compose.animation.ExitTransition r16, androidx.compose.animation.BoundsTransform r17, androidx.compose.animation.SharedTransitionScope.ResizeMode r18, androidx.compose.animation.SharedTransitionScope.PlaceHolderSize r19, boolean r20, float r21, androidx.compose.animation.SharedTransitionScope.OverlayClip r22) {
            r11 = this;
            androidx.compose.animation.core.Transition r3 = r14.getTransition()
            androidx.compose.animation.SharedTransitionScopeImpl$sharedBounds$1 r0 = androidx.compose.animation.SharedTransitionScopeImpl$sharedBounds$1.INSTANCE
            r4 = r0
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r7 = 0
            r0 = r11
            r1 = r12
            r2 = r13
            r5 = r17
            r6 = r19
            r8 = r20
            r9 = r21
            r10 = r22
            androidx.compose.ui.Modifier r0 = r0.sharedBoundsImpl(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            androidx.compose.animation.SharedTransitionScopeImpl$sharedBounds$2 r7 = new androidx.compose.animation.SharedTransitionScopeImpl$sharedBounds$2
            r1 = r7
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r13
            r6 = r18
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function3 r7 = (kotlin.jvm.functions.Function3) r7
            r1 = 1
            r2 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.composed$default(r0, r2, r7, r1, r2)
            return r0
    }

    public final androidx.compose.ui.Modifier sharedBoundsWithCallerManagedVisibility$animation_release(androidx.compose.ui.Modifier r13, androidx.compose.animation.SharedTransitionScope.SharedContentState r14, boolean r15, androidx.compose.animation.BoundsTransform r16, androidx.compose.animation.SharedTransitionScope.PlaceHolderSize r17, boolean r18, float r19, androidx.compose.animation.SharedTransitionScope.OverlayClip r20) {
            r12 = this;
            androidx.compose.animation.SharedTransitionScopeImpl$sharedBoundsWithCallerManagedVisibility$1 r0 = new androidx.compose.animation.SharedTransitionScopeImpl$sharedBoundsWithCallerManagedVisibility$1
            r1 = r15
            r0.<init>(r15)
            r5 = r0
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r8 = 0
            r4 = 0
            r1 = r12
            r2 = r13
            r3 = r14
            r6 = r16
            r7 = r17
            r9 = r18
            r10 = r19
            r11 = r20
            androidx.compose.ui.Modifier r0 = r1.sharedBoundsImpl(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }

    @Override // androidx.compose.animation.SharedTransitionScope
    public androidx.compose.ui.Modifier sharedElement(androidx.compose.ui.Modifier r12, androidx.compose.animation.SharedTransitionScope.SharedContentState r13, androidx.compose.animation.AnimatedVisibilityScope r14, androidx.compose.animation.BoundsTransform r15, androidx.compose.animation.SharedTransitionScope.PlaceHolderSize r16, boolean r17, float r18, androidx.compose.animation.SharedTransitionScope.OverlayClip r19) {
            r11 = this;
            androidx.compose.animation.core.Transition r3 = r14.getTransition()
            androidx.compose.animation.SharedTransitionScopeImpl$sharedElement$1 r0 = androidx.compose.animation.SharedTransitionScopeImpl$sharedElement$1.INSTANCE
            r4 = r0
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r7 = 1
            r0 = r11
            r1 = r12
            r2 = r13
            r5 = r15
            r6 = r16
            r8 = r17
            r9 = r18
            r10 = r19
            androidx.compose.ui.Modifier r0 = r0.sharedBoundsImpl(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    @Override // androidx.compose.animation.SharedTransitionScope
    public androidx.compose.ui.Modifier sharedElementWithCallerManagedVisibility(androidx.compose.ui.Modifier r13, androidx.compose.animation.SharedTransitionScope.SharedContentState r14, boolean r15, androidx.compose.animation.BoundsTransform r16, androidx.compose.animation.SharedTransitionScope.PlaceHolderSize r17, boolean r18, float r19, androidx.compose.animation.SharedTransitionScope.OverlayClip r20) {
            r12 = this;
            androidx.compose.animation.SharedTransitionScopeImpl$sharedElementWithCallerManagedVisibility$1 r0 = new androidx.compose.animation.SharedTransitionScopeImpl$sharedElementWithCallerManagedVisibility$1
            r1 = r15
            r0.<init>(r15)
            r5 = r0
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r8 = 1
            r4 = 0
            r1 = r12
            r2 = r13
            r3 = r14
            r6 = r16
            r7 = r17
            r9 = r18
            r10 = r19
            r11 = r20
            androidx.compose.ui.Modifier r0 = r1.sharedBoundsImpl(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }

    @Override // androidx.compose.animation.SharedTransitionScope
    public androidx.compose.ui.Modifier skipToLookaheadSize(androidx.compose.ui.Modifier r4) {
            r3 = this;
            androidx.compose.animation.SkipToLookaheadElement r0 = new androidx.compose.animation.SkipToLookaheadElement
            r1 = 0
            r2 = 3
            r0.<init>(r1, r1, r2, r1)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r4 = r4.then(r0)
            return r4
    }

    @Override // androidx.compose.ui.layout.LookaheadScope
    public androidx.compose.ui.layout.LayoutCoordinates toLookaheadCoordinates(androidx.compose.ui.layout.LayoutCoordinates r2) {
            r1 = this;
            androidx.compose.ui.layout.LookaheadScope r0 = r1.$$delegate_0
            androidx.compose.ui.layout.LayoutCoordinates r2 = r0.toLookaheadCoordinates(r2)
            return r2
    }
}
