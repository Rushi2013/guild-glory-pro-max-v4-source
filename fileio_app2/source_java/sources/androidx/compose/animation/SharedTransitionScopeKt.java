package androidx.compose.animation;
/* compiled from: SharedTransitionScope.kt */
@kotlin.Metadata(d1 = {"\u0000t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0018\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001cH\u0003\u001a5\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020)2\u001c\u0010*\u001a\u0018\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020'0+¢\u0006\u0002\b-¢\u0006\u0002\b.H\u0007¢\u0006\u0002\u0010/\u001a1\u00100\u001a\u00020'2\"\u0010*\u001a\u001e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020'0\u0005¢\u0006\u0002\b-¢\u0006\u0002\b.H\u0007¢\u0006\u0002\u00101\u001a\"\u00102\u001a\u00020)*\u00020)2\u0006\u00103\u001a\u00020\u001d2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002\"\u0016\u0010\u0000\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\"\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u000f\u001a\u00020\u00108\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0011\u0010\u0003\"\u001b\u0010\u0012\u001a\u00020\u00138@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015\"\u000e\u0010\u0018\u001a\u00020\u000bX\u0080T¢\u0006\u0002\n\u0000\".\u0010\u0019\u001a\u001a\u0012\u0004\u0012\u00020\u001b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001a0\u001a8\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u001e\u0010\u0003\"\u0018\u0010\u001f\u001a\u00020\u000b*\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!\"\u0018\u0010\u001f\u001a\u00020\u000b*\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010\"¨\u00065"}, d2 = {"DefaultBoundsTransform", "Landroidx/compose/animation/BoundsTransform;", "getDefaultBoundsTransform$annotations", "()V", "DefaultClipInOverlayDuringTransition", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/graphics/Path;", "DefaultEnabled", "Lkotlin/Function0;", "", "DefaultSpring", "Landroidx/compose/animation/core/SpringSpec;", "Landroidx/compose/ui/geometry/Rect;", "ParentClip", "Landroidx/compose/animation/SharedTransitionScope$OverlayClip;", "getParentClip$annotations", "SharedTransitionObserver", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "getSharedTransitionObserver", "()Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "SharedTransitionObserver$delegate", "Lkotlin/Lazy;", "VisualDebugging", "cachedScaleToBoundsImplMap", "Landroidx/collection/MutableScatterMap;", "Landroidx/compose/ui/layout/ContentScale;", "Landroidx/compose/ui/Alignment;", "Landroidx/compose/animation/ScaleToBoundsImpl;", "getCachedScaleToBoundsImplMap$annotations", "shouldCache", "getShouldCache", "(Landroidx/compose/ui/Alignment;)Z", "(Landroidx/compose/ui/layout/ContentScale;)Z", "ScaleToBoundsCached", "contentScale", "alignment", "SharedTransitionLayout", "", "modifier", "Landroidx/compose/ui/Modifier;", "content", "Lkotlin/Function1;", "Landroidx/compose/animation/SharedTransitionScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "SharedTransitionScope", "(Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)V", "createContentScaleModifier", "scaleToBounds", "isEnabled", "animation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SharedTransitionScopeKt {
    private static final androidx.compose.animation.BoundsTransform DefaultBoundsTransform = null;
    private static final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.Density, androidx.compose.ui.graphics.Path> DefaultClipInOverlayDuringTransition = null;
    private static final kotlin.jvm.functions.Function0<java.lang.Boolean> DefaultEnabled = null;
    private static final androidx.compose.animation.core.SpringSpec<androidx.compose.ui.geometry.Rect> DefaultSpring = null;
    private static final androidx.compose.animation.SharedTransitionScope.OverlayClip ParentClip = null;
    private static final kotlin.Lazy SharedTransitionObserver$delegate = null;
    public static final boolean VisualDebugging = false;
    private static final androidx.collection.MutableScatterMap<androidx.compose.ui.layout.ContentScale, androidx.collection.MutableScatterMap<androidx.compose.ui.Alignment, androidx.compose.animation.ScaleToBoundsImpl>> cachedScaleToBoundsImplMap = null;

    /* renamed from: $r8$lambda$X-h2M7dI1ZfJFWUnZAfDmKErRWg  reason: not valid java name */
    public static /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec m110$r8$lambda$Xh2M7dI1ZfJFWUnZAfDmKErRWg(androidx.compose.ui.geometry.Rect r0, androidx.compose.ui.geometry.Rect r1) {
            androidx.compose.animation.core.FiniteAnimationSpec r0 = DefaultBoundsTransform$lambda$0(r0, r1)
            return r0
    }

    static {
            androidx.compose.animation.SharedTransitionScopeKt$DefaultEnabled$1 r0 = androidx.compose.animation.SharedTransitionScopeKt$DefaultEnabled$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.animation.SharedTransitionScopeKt.DefaultEnabled = r0
            androidx.compose.ui.geometry.Rect$Companion r0 = androidx.compose.ui.geometry.Rect.Companion
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r0)
            r1 = 0
            r2 = 1137180672(0x43c80000, float:400.0)
            r3 = 1
            r4 = 0
            androidx.compose.animation.core.SpringSpec r0 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r2, r0, r3, r4)
            androidx.compose.animation.SharedTransitionScopeKt.DefaultSpring = r0
            androidx.compose.animation.SharedTransitionScopeKt$ParentClip$1 r0 = new androidx.compose.animation.SharedTransitionScopeKt$ParentClip$1
            r0.<init>()
            androidx.compose.animation.SharedTransitionScope$OverlayClip r0 = (androidx.compose.animation.SharedTransitionScope.OverlayClip) r0
            androidx.compose.animation.SharedTransitionScopeKt.ParentClip = r0
            androidx.compose.animation.SharedTransitionScopeKt$DefaultClipInOverlayDuringTransition$1 r0 = androidx.compose.animation.SharedTransitionScopeKt$DefaultClipInOverlayDuringTransition$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.animation.SharedTransitionScopeKt.DefaultClipInOverlayDuringTransition = r0
            androidx.compose.animation.SharedTransitionScopeKt$$ExternalSyntheticLambda0 r0 = new androidx.compose.animation.SharedTransitionScopeKt$$ExternalSyntheticLambda0
            r0.<init>()
            androidx.compose.animation.SharedTransitionScopeKt.DefaultBoundsTransform = r0
            kotlin.LazyThreadSafetyMode r0 = kotlin.LazyThreadSafetyMode.NONE
            androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionObserver$2 r1 = androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionObserver$2.INSTANCE
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            kotlin.Lazy r0 = kotlin.LazyKt.lazy(r0, r1)
            androidx.compose.animation.SharedTransitionScopeKt.SharedTransitionObserver$delegate = r0
            androidx.collection.MutableScatterMap r0 = new androidx.collection.MutableScatterMap
            r1 = 0
            r0.<init>(r1, r3, r4)
            androidx.compose.animation.SharedTransitionScopeKt.cachedScaleToBoundsImplMap = r0
            return
    }

    private static final androidx.compose.animation.core.FiniteAnimationSpec DefaultBoundsTransform$lambda$0(androidx.compose.ui.geometry.Rect r0, androidx.compose.ui.geometry.Rect r1) {
            androidx.compose.animation.core.SpringSpec<androidx.compose.ui.geometry.Rect> r0 = androidx.compose.animation.SharedTransitionScopeKt.DefaultSpring
            androidx.compose.animation.core.FiniteAnimationSpec r0 = (androidx.compose.animation.core.FiniteAnimationSpec) r0
            return r0
    }

    private static final androidx.compose.animation.ScaleToBoundsImpl ScaleToBoundsCached(androidx.compose.ui.layout.ContentScale r5, androidx.compose.ui.Alignment r6) {
            boolean r0 = getShouldCache(r5)
            if (r0 == 0) goto L32
            boolean r0 = getShouldCache(r6)
            if (r0 == 0) goto L32
            androidx.collection.MutableScatterMap<androidx.compose.ui.layout.ContentScale, androidx.collection.MutableScatterMap<androidx.compose.ui.Alignment, androidx.compose.animation.ScaleToBoundsImpl>> r0 = androidx.compose.animation.SharedTransitionScopeKt.cachedScaleToBoundsImplMap
            java.lang.Object r1 = r0.get(r5)
            if (r1 != 0) goto L1f
            androidx.collection.MutableScatterMap r1 = new androidx.collection.MutableScatterMap
            r2 = 1
            r3 = 0
            r4 = 0
            r1.<init>(r4, r2, r3)
            r0.set(r5, r1)
        L1f:
            androidx.collection.MutableScatterMap r1 = (androidx.collection.MutableScatterMap) r1
            java.lang.Object r0 = r1.get(r6)
            if (r0 != 0) goto L2f
            androidx.compose.animation.ScaleToBoundsImpl r0 = new androidx.compose.animation.ScaleToBoundsImpl
            r0.<init>(r5, r6)
            r1.set(r6, r0)
        L2f:
            androidx.compose.animation.ScaleToBoundsImpl r0 = (androidx.compose.animation.ScaleToBoundsImpl) r0
            return r0
        L32:
            androidx.compose.animation.ScaleToBoundsImpl r0 = new androidx.compose.animation.ScaleToBoundsImpl
            r0.<init>(r5, r6)
            return r0
    }

    public static final void SharedTransitionLayout(androidx.compose.ui.Modifier r5, kotlin.jvm.functions.Function3<? super androidx.compose.animation.SharedTransitionScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r6, androidx.compose.runtime.Composer r7, int r8, int r9) {
            r0 = 2043053727(0x79c6869f, float:1.2885065E35)
            androidx.compose.runtime.Composer r7 = r7.startRestartGroup(r0)
            java.lang.String r1 = "C(SharedTransitionLayout)P(1)112@5418L299,112@5396L321:SharedTransitionScope.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r7, r1)
            r1 = r9 & 1
            if (r1 == 0) goto L13
            r2 = r8 | 6
            goto L23
        L13:
            r2 = r8 & 6
            if (r2 != 0) goto L22
            boolean r2 = r7.changed(r5)
            if (r2 == 0) goto L1f
            r2 = 4
            goto L20
        L1f:
            r2 = 2
        L20:
            r2 = r2 | r8
            goto L23
        L22:
            r2 = r8
        L23:
            r3 = r9 & 2
            if (r3 == 0) goto L2a
            r2 = r2 | 48
            goto L3a
        L2a:
            r3 = r8 & 48
            if (r3 != 0) goto L3a
            boolean r3 = r7.changedInstance(r6)
            if (r3 == 0) goto L37
            r3 = 32
            goto L39
        L37:
            r3 = 16
        L39:
            r2 = r2 | r3
        L3a:
            r3 = r2 & 19
            r4 = 18
            if (r3 != r4) goto L4b
            boolean r3 = r7.getSkipping()
            if (r3 != 0) goto L47
            goto L4b
        L47:
            r7.skipToGroupEnd()
            goto L7b
        L4b:
            if (r1 == 0) goto L51
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
        L51:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L5d
            r1 = -1
            java.lang.String r3 = "androidx.compose.animation.SharedTransitionLayout (SharedTransitionScope.kt:111)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r2, r1, r3)
        L5d:
            androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionLayout$1 r0 = new androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionLayout$1
            r0.<init>(r5, r6)
            r1 = 54
            r2 = -130587847(0xfffffffff8376339, float:-1.4878169E34)
            r3 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r3, r0, r7, r1)
            kotlin.jvm.functions.Function4 r0 = (kotlin.jvm.functions.Function4) r0
            r1 = 6
            SharedTransitionScope(r0, r7, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L7b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L7b:
            androidx.compose.runtime.ScopeUpdateScope r7 = r7.endRestartGroup()
            if (r7 == 0) goto L8b
            androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionLayout$2 r0 = new androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionLayout$2
            r0.<init>(r5, r6, r8, r9)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r7.updateScope(r0)
        L8b:
            return
    }

    public static final void SharedTransitionScope(kotlin.jvm.functions.Function4<? super androidx.compose.animation.SharedTransitionScope, ? super androidx.compose.ui.Modifier, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r4, androidx.compose.runtime.Composer r5, int r6) {
            r0 = -2093217917(0xffffffff833c0783, float:-5.5256858E-37)
            androidx.compose.runtime.Composer r5 = r5.startRestartGroup(r0)
            java.lang.String r1 = "C(SharedTransitionScope)139@6613L1099,139@6598L1114:SharedTransitionScope.kt#xbi5r1"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r1)
            r1 = r6 & 6
            r2 = 2
            if (r1 != 0) goto L1c
            boolean r1 = r5.changedInstance(r4)
            if (r1 == 0) goto L19
            r1 = 4
            goto L1a
        L19:
            r1 = r2
        L1a:
            r1 = r1 | r6
            goto L1d
        L1c:
            r1 = r6
        L1d:
            r3 = r1 & 3
            if (r3 != r2) goto L2c
            boolean r2 = r5.getSkipping()
            if (r2 != 0) goto L28
            goto L2c
        L28:
            r5.skipToGroupEnd()
            goto L56
        L2c:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L38
            r2 = -1
            java.lang.String r3 = "androidx.compose.animation.SharedTransitionScope (SharedTransitionScope.kt:138)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L38:
            androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1 r0 = new androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1
            r0.<init>(r4)
            r1 = 54
            r2 = -863967934(0xffffffffcc80e542, float:-6.757838E7)
            r3 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r2, r3, r0, r5, r1)
            kotlin.jvm.functions.Function3 r0 = (kotlin.jvm.functions.Function3) r0
            r1 = 6
            androidx.compose.ui.layout.LookaheadScopeKt.LookaheadScope(r0, r5, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L56
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L56:
            androidx.compose.runtime.ScopeUpdateScope r5 = r5.endRestartGroup()
            if (r5 == 0) goto L66
            androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$2 r0 = new androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$2
            r0.<init>(r4, r6)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r5.updateScope(r0)
        L66:
            return
    }

    public static final /* synthetic */ androidx.compose.animation.ScaleToBoundsImpl access$ScaleToBoundsCached(androidx.compose.ui.layout.ContentScale r0, androidx.compose.ui.Alignment r1) {
            androidx.compose.animation.ScaleToBoundsImpl r0 = ScaleToBoundsCached(r0, r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.Modifier access$createContentScaleModifier(androidx.compose.ui.Modifier r0, androidx.compose.animation.ScaleToBoundsImpl r1, kotlin.jvm.functions.Function0 r2) {
            androidx.compose.ui.Modifier r0 = createContentScaleModifier(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.BoundsTransform access$getDefaultBoundsTransform$p() {
            androidx.compose.animation.BoundsTransform r0 = androidx.compose.animation.SharedTransitionScopeKt.DefaultBoundsTransform
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function2 access$getDefaultClipInOverlayDuringTransition$p() {
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.Density, androidx.compose.ui.graphics.Path> r0 = androidx.compose.animation.SharedTransitionScopeKt.DefaultClipInOverlayDuringTransition
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function0 access$getDefaultEnabled$p() {
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = androidx.compose.animation.SharedTransitionScopeKt.DefaultEnabled
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.SharedTransitionScope.OverlayClip access$getParentClip$p() {
            androidx.compose.animation.SharedTransitionScope$OverlayClip r0 = androidx.compose.animation.SharedTransitionScopeKt.ParentClip
            return r0
    }

    private static final androidx.compose.ui.Modifier createContentScaleModifier(androidx.compose.ui.Modifier r2, androidx.compose.animation.ScaleToBoundsImpl r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            androidx.compose.ui.layout.ContentScale r0 = r3.getContentScale()
            androidx.compose.ui.layout.ContentScale$Companion r1 = androidx.compose.ui.layout.ContentScale.Companion
            androidx.compose.ui.layout.ContentScale r1 = r1.getCrop()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L20
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.animation.SharedTransitionScopeKt$createContentScaleModifier$1 r1 = new androidx.compose.animation.SharedTransitionScopeKt$createContentScaleModifier$1
            r1.<init>(r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r0, r1)
            goto L24
        L20:
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
        L24:
            androidx.compose.ui.Modifier r2 = r2.then(r0)
            androidx.compose.animation.SkipToLookaheadElement r0 = new androidx.compose.animation.SkipToLookaheadElement
            r0.<init>(r3, r4)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r2 = r2.then(r0)
            return r2
    }

    private static /* synthetic */ void getCachedScaleToBoundsImplMap$annotations() {
            return
    }

    private static /* synthetic */ void getDefaultBoundsTransform$annotations() {
            return
    }

    private static /* synthetic */ void getParentClip$annotations() {
            return
    }

    public static final androidx.compose.runtime.snapshots.SnapshotStateObserver getSharedTransitionObserver() {
            kotlin.Lazy r0 = androidx.compose.animation.SharedTransitionScopeKt.SharedTransitionObserver$delegate
            java.lang.Object r0 = r0.getValue()
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = (androidx.compose.runtime.snapshots.SnapshotStateObserver) r0
            return r0
    }

    private static final boolean getShouldCache(androidx.compose.ui.Alignment r1) {
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r0 = r0.getTopStart()
            if (r1 == r0) goto L4b
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r0 = r0.getTopCenter()
            if (r1 == r0) goto L4b
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r0 = r0.getTopEnd()
            if (r1 == r0) goto L4b
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r0 = r0.getCenterStart()
            if (r1 == r0) goto L4b
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r0 = r0.getCenter()
            if (r1 == r0) goto L4b
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r0 = r0.getCenterEnd()
            if (r1 == r0) goto L4b
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r0 = r0.getBottomStart()
            if (r1 == r0) goto L4b
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r0 = r0.getBottomCenter()
            if (r1 == r0) goto L4b
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r0 = r0.getBottomEnd()
            if (r1 != r0) goto L49
            goto L4b
        L49:
            r1 = 0
            goto L4c
        L4b:
            r1 = 1
        L4c:
            return r1
    }

    private static final boolean getShouldCache(androidx.compose.ui.layout.ContentScale r1) {
            androidx.compose.ui.layout.ContentScale$Companion r0 = androidx.compose.ui.layout.ContentScale.Companion
            androidx.compose.ui.layout.ContentScale r0 = r0.getFillWidth()
            if (r1 == r0) goto L3b
            androidx.compose.ui.layout.ContentScale$Companion r0 = androidx.compose.ui.layout.ContentScale.Companion
            androidx.compose.ui.layout.ContentScale r0 = r0.getFillHeight()
            if (r1 == r0) goto L3b
            androidx.compose.ui.layout.ContentScale$Companion r0 = androidx.compose.ui.layout.ContentScale.Companion
            androidx.compose.ui.layout.ContentScale r0 = r0.getFillBounds()
            if (r1 == r0) goto L3b
            androidx.compose.ui.layout.ContentScale$Companion r0 = androidx.compose.ui.layout.ContentScale.Companion
            androidx.compose.ui.layout.ContentScale r0 = r0.getFit()
            if (r1 == r0) goto L3b
            androidx.compose.ui.layout.ContentScale$Companion r0 = androidx.compose.ui.layout.ContentScale.Companion
            androidx.compose.ui.layout.ContentScale r0 = r0.getCrop()
            if (r1 == r0) goto L3b
            androidx.compose.ui.layout.ContentScale$Companion r0 = androidx.compose.ui.layout.ContentScale.Companion
            androidx.compose.ui.layout.FixedScale r0 = r0.getNone()
            if (r1 == r0) goto L3b
            androidx.compose.ui.layout.ContentScale$Companion r0 = androidx.compose.ui.layout.ContentScale.Companion
            androidx.compose.ui.layout.ContentScale r0 = r0.getInside()
            if (r1 != r0) goto L39
            goto L3b
        L39:
            r1 = 0
            goto L3c
        L3b:
            r1 = 1
        L3c:
            return r1
    }
}
