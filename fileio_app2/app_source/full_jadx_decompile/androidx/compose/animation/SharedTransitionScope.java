package androidx.compose.animation;
/* compiled from: SharedTransitionScope.kt */
@kotlin.Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bg\u0018\u00002\u00020\u0001:\u0004\u0005345J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH'¢\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0017J\u001c\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u0017JD\u0010\u0016\u001a\u00020\u0017*\u00020\u00172\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\u001c\b\u0002\u0010\u001c\u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010 0\u001dH&Jl\u0010!\u001a\u00020\u0017*\u00020\u00172\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020\u000f2\b\b\u0002\u0010&\u001a\u00020\u00152\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u0006H&JN\u0010.\u001a\u00020\u0017*\u00020\u00172\u0006\u0010/\u001a\u00020\n2\u0006\u0010#\u001a\u00020$2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u0006H&JN\u00100\u001a\u00020\u0017*\u00020\u00172\u0006\u0010\"\u001a\u00020\n2\u0006\u00101\u001a\u00020\u00032\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u0006H&J\f\u00102\u001a\u00020\u0017*\u00020\u0017H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00066À\u0006\u0001"}, d2 = {"Landroidx/compose/animation/SharedTransitionScope;", "Landroidx/compose/ui/layout/LookaheadScope;", "isTransitionActive", "", "()Z", "OverlayClip", "Landroidx/compose/animation/SharedTransitionScope$OverlayClip;", "clipShape", "Landroidx/compose/ui/graphics/Shape;", "rememberSharedContentState", "Landroidx/compose/animation/SharedTransitionScope$SharedContentState;", "key", "", "(Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)Landroidx/compose/animation/SharedTransitionScope$SharedContentState;", "scaleInSharedContentToBounds", "Landroidx/compose/animation/EnterTransition;", "contentScale", "Landroidx/compose/ui/layout/ContentScale;", "alignment", "Landroidx/compose/ui/Alignment;", "scaleOutSharedContentToBounds", "Landroidx/compose/animation/ExitTransition;", "renderInSharedTransitionScopeOverlay", "Landroidx/compose/ui/Modifier;", "renderInOverlay", "Lkotlin/Function0;", "zIndexInOverlay", "", "clipInOverlayDuringTransition", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/graphics/Path;", "sharedBounds", "sharedContentState", "animatedVisibilityScope", "Landroidx/compose/animation/AnimatedVisibilityScope;", "enter", "exit", "boundsTransform", "Landroidx/compose/animation/BoundsTransform;", "resizeMode", "Landroidx/compose/animation/SharedTransitionScope$ResizeMode;", "placeHolderSize", "Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;", "renderInOverlayDuringTransition", "sharedElement", "state", "sharedElementWithCallerManagedVisibility", "visible", "skipToLookaheadSize", "PlaceHolderSize", "ResizeMode", "SharedContentState", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface SharedTransitionScope extends androidx.compose.ui.layout.LookaheadScope {

    /* compiled from: SharedTransitionScope.kt */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Landroidx/compose/animation/SharedTransitionScope$OverlayClip;", "", "getClipPath", "Landroidx/compose/ui/graphics/Path;", "state", "Landroidx/compose/animation/SharedTransitionScope$SharedContentState;", "bounds", "Landroidx/compose/ui/geometry/Rect;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "density", "Landroidx/compose/ui/unit/Density;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface OverlayClip {
        androidx.compose.ui.graphics.Path getClipPath(androidx.compose.animation.SharedTransitionScope.SharedContentState r1, androidx.compose.ui.geometry.Rect r2, androidx.compose.ui.unit.LayoutDirection r3, androidx.compose.ui.unit.Density r4);
    }

    /* compiled from: SharedTransitionScope.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bæ\u0080\u0001\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;", "", "calculateSize", "Landroidx/compose/ui/unit/IntSize;", "contentSize", "animatedSize", "calculateSize-JyjRU_E", "(JJ)J", "Companion", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface PlaceHolderSize {
        public static final androidx.compose.animation.SharedTransitionScope.PlaceHolderSize.Companion Companion = null;

        /* compiled from: SharedTransitionScope.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize$Companion;", "", "()V", "animatedSize", "Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;", "getAnimatedSize", "()Landroidx/compose/animation/SharedTransitionScope$PlaceHolderSize;", "contentSize", "getContentSize", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public static final class Companion {
            static final /* synthetic */ androidx.compose.animation.SharedTransitionScope.PlaceHolderSize.Companion $$INSTANCE = null;
            private static final androidx.compose.animation.SharedTransitionScope.PlaceHolderSize animatedSize = null;
            private static final androidx.compose.animation.SharedTransitionScope.PlaceHolderSize contentSize = null;

            static {
                    androidx.compose.animation.SharedTransitionScope$PlaceHolderSize$Companion r0 = new androidx.compose.animation.SharedTransitionScope$PlaceHolderSize$Companion
                    r0.<init>()
                    androidx.compose.animation.SharedTransitionScope.PlaceHolderSize.Companion.$$INSTANCE = r0
                    androidx.compose.animation.SharedTransitionScope$PlaceHolderSize$Companion$animatedSize$1 r0 = androidx.compose.animation.SharedTransitionScope$PlaceHolderSize$Companion$animatedSize$1.INSTANCE
                    androidx.compose.animation.SharedTransitionScope$PlaceHolderSize r0 = (androidx.compose.animation.SharedTransitionScope.PlaceHolderSize) r0
                    androidx.compose.animation.SharedTransitionScope.PlaceHolderSize.Companion.animatedSize = r0
                    androidx.compose.animation.SharedTransitionScope$PlaceHolderSize$Companion$contentSize$1 r0 = androidx.compose.animation.SharedTransitionScope$PlaceHolderSize$Companion$contentSize$1.INSTANCE
                    androidx.compose.animation.SharedTransitionScope$PlaceHolderSize r0 = (androidx.compose.animation.SharedTransitionScope.PlaceHolderSize) r0
                    androidx.compose.animation.SharedTransitionScope.PlaceHolderSize.Companion.contentSize = r0
                    return
            }

            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final androidx.compose.animation.SharedTransitionScope.PlaceHolderSize getAnimatedSize() {
                    r1 = this;
                    androidx.compose.animation.SharedTransitionScope$PlaceHolderSize r0 = androidx.compose.animation.SharedTransitionScope.PlaceHolderSize.Companion.animatedSize
                    return r0
            }

            public final androidx.compose.animation.SharedTransitionScope.PlaceHolderSize getContentSize() {
                    r1 = this;
                    androidx.compose.animation.SharedTransitionScope$PlaceHolderSize r0 = androidx.compose.animation.SharedTransitionScope.PlaceHolderSize.Companion.contentSize
                    return r0
            }
        }

        static {
                androidx.compose.animation.SharedTransitionScope$PlaceHolderSize$Companion r0 = androidx.compose.animation.SharedTransitionScope.PlaceHolderSize.Companion.$$INSTANCE
                androidx.compose.animation.SharedTransitionScope.PlaceHolderSize.Companion = r0
                return
        }

        /* renamed from: calculateSize-JyjRU_E  reason: not valid java name */
        long mo108calculateSizeJyjRU_E(long r1, long r3);
    }

    /* compiled from: SharedTransitionScope.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002\u0082\u0001\u0002\u0003\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Landroidx/compose/animation/SharedTransitionScope$ResizeMode;", "", "Companion", "Landroidx/compose/animation/RemeasureImpl;", "Landroidx/compose/animation/ScaleToBoundsImpl;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface ResizeMode {
        public static final androidx.compose.animation.SharedTransitionScope.ResizeMode.Companion Companion = null;

        /* compiled from: SharedTransitionScope.kt */
        @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\f"}, d2 = {"Landroidx/compose/animation/SharedTransitionScope$ResizeMode$Companion;", "", "()V", "RemeasureToBounds", "Landroidx/compose/animation/SharedTransitionScope$ResizeMode;", "getRemeasureToBounds", "()Landroidx/compose/animation/SharedTransitionScope$ResizeMode;", "ScaleToBounds", "contentScale", "Landroidx/compose/ui/layout/ContentScale;", "alignment", "Landroidx/compose/ui/Alignment;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
        public static final class Companion {
            static final /* synthetic */ androidx.compose.animation.SharedTransitionScope.ResizeMode.Companion $$INSTANCE = null;
            private static final androidx.compose.animation.SharedTransitionScope.ResizeMode RemeasureToBounds = null;

            static {
                    androidx.compose.animation.SharedTransitionScope$ResizeMode$Companion r0 = new androidx.compose.animation.SharedTransitionScope$ResizeMode$Companion
                    r0.<init>()
                    androidx.compose.animation.SharedTransitionScope.ResizeMode.Companion.$$INSTANCE = r0
                    androidx.compose.animation.RemeasureImpl r0 = androidx.compose.animation.RemeasureImpl.INSTANCE
                    androidx.compose.animation.SharedTransitionScope$ResizeMode r0 = (androidx.compose.animation.SharedTransitionScope.ResizeMode) r0
                    androidx.compose.animation.SharedTransitionScope.ResizeMode.Companion.RemeasureToBounds = r0
                    return
            }

            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public static /* synthetic */ androidx.compose.animation.SharedTransitionScope.ResizeMode ScaleToBounds$default(androidx.compose.animation.SharedTransitionScope.ResizeMode.Companion r0, androidx.compose.ui.layout.ContentScale r1, androidx.compose.ui.Alignment r2, int r3, java.lang.Object r4) {
                    r4 = r3 & 1
                    if (r4 == 0) goto La
                    androidx.compose.ui.layout.ContentScale$Companion r1 = androidx.compose.ui.layout.ContentScale.Companion
                    androidx.compose.ui.layout.ContentScale r1 = r1.getFillWidth()
                La:
                    r3 = r3 & 2
                    if (r3 == 0) goto L14
                    androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
                    androidx.compose.ui.Alignment r2 = r2.getCenter()
                L14:
                    androidx.compose.animation.SharedTransitionScope$ResizeMode r0 = r0.ScaleToBounds(r1, r2)
                    return r0
            }

            public final androidx.compose.animation.SharedTransitionScope.ResizeMode ScaleToBounds(androidx.compose.ui.layout.ContentScale r1, androidx.compose.ui.Alignment r2) {
                    r0 = this;
                    androidx.compose.animation.ScaleToBoundsImpl r1 = androidx.compose.animation.SharedTransitionScopeKt.access$ScaleToBoundsCached(r1, r2)
                    androidx.compose.animation.SharedTransitionScope$ResizeMode r1 = (androidx.compose.animation.SharedTransitionScope.ResizeMode) r1
                    return r1
            }

            public final androidx.compose.animation.SharedTransitionScope.ResizeMode getRemeasureToBounds() {
                    r1 = this;
                    androidx.compose.animation.SharedTransitionScope$ResizeMode r0 = androidx.compose.animation.SharedTransitionScope.ResizeMode.Companion.RemeasureToBounds
                    return r0
            }
        }

        static {
                androidx.compose.animation.SharedTransitionScope$ResizeMode$Companion r0 = androidx.compose.animation.SharedTransitionScope.ResizeMode.Companion.$$INSTANCE
                androidx.compose.animation.SharedTransitionScope.ResizeMode.Companion = r0
                return
        }
    }

    /* compiled from: SharedTransitionScope.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R/\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\fR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/compose/animation/SharedTransitionScope$SharedContentState;", "", "key", "(Ljava/lang/Object;)V", "clipPathInOverlay", "Landroidx/compose/ui/graphics/Path;", "getClipPathInOverlay", "()Landroidx/compose/ui/graphics/Path;", "<set-?>", "Landroidx/compose/animation/SharedElementInternalState;", "internalState", "getInternalState$animation_release", "()Landroidx/compose/animation/SharedElementInternalState;", "setInternalState$animation_release", "(Landroidx/compose/animation/SharedElementInternalState;)V", "internalState$delegate", "Landroidx/compose/runtime/MutableState;", "isMatchFound", "", "()Z", "getKey", "()Ljava/lang/Object;", "nonNullInternalState", "getNonNullInternalState", "parentSharedContentState", "getParentSharedContentState", "()Landroidx/compose/animation/SharedTransitionScope$SharedContentState;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class SharedContentState {
        public static final int $stable = 8;
        private final androidx.compose.runtime.MutableState internalState$delegate;
        private final java.lang.Object key;

        static {
                return
        }

        public SharedContentState(java.lang.Object r2) {
                r1 = this;
                r1.<init>()
                r1.key = r2
                r2 = 0
                r0 = 2
                androidx.compose.runtime.MutableState r2 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r2, r0, r2)
                r1.internalState$delegate = r2
                return
        }

        private final androidx.compose.animation.SharedElementInternalState getNonNullInternalState() {
                r2 = this;
                androidx.compose.animation.SharedElementInternalState r0 = r2.getInternalState$animation_release()
                if (r0 == 0) goto L7
                return r0
            L7:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Error: SharedContentState has not been added to a sharedElement/sharedBoundsmodifier yet. Therefore the internal state has not bee initialized."
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                throw r0
        }

        public final androidx.compose.ui.graphics.Path getClipPathInOverlay() {
                r1 = this;
                androidx.compose.animation.SharedElementInternalState r0 = r1.getNonNullInternalState()
                androidx.compose.ui.graphics.Path r0 = r0.getClipPathInOverlay$animation_release()
                return r0
        }

        public final androidx.compose.animation.SharedElementInternalState getInternalState$animation_release() {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = r1.internalState$delegate
                androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
                java.lang.Object r0 = r0.getValue()
                androidx.compose.animation.SharedElementInternalState r0 = (androidx.compose.animation.SharedElementInternalState) r0
                return r0
        }

        public final java.lang.Object getKey() {
                r1 = this;
                java.lang.Object r0 = r1.key
                return r0
        }

        public final androidx.compose.animation.SharedTransitionScope.SharedContentState getParentSharedContentState() {
                r1 = this;
                androidx.compose.animation.SharedElementInternalState r0 = r1.getNonNullInternalState()
                androidx.compose.animation.SharedElementInternalState r0 = r0.getParentState()
                if (r0 == 0) goto Lf
                androidx.compose.animation.SharedTransitionScope$SharedContentState r0 = r0.getUserState()
                goto L10
            Lf:
                r0 = 0
            L10:
                return r0
        }

        public final boolean isMatchFound() {
                r1 = this;
                androidx.compose.animation.SharedElementInternalState r0 = r1.getInternalState$animation_release()
                if (r0 == 0) goto L11
                androidx.compose.animation.SharedElement r0 = r0.getSharedElement()
                if (r0 == 0) goto L11
                boolean r0 = r0.getFoundMatch()
                goto L12
            L11:
                r0 = 0
            L12:
                return r0
        }

        public final void setInternalState$animation_release(androidx.compose.animation.SharedElementInternalState r2) {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = r1.internalState$delegate
                r0.setValue(r2)
                return
        }
    }

    static /* synthetic */ androidx.compose.ui.Modifier renderInSharedTransitionScopeOverlay$default(androidx.compose.animation.SharedTransitionScope r0, androidx.compose.ui.Modifier r1, kotlin.jvm.functions.Function0 r2, float r3, kotlin.jvm.functions.Function2 r4, int r5, java.lang.Object r6) {
            if (r6 != 0) goto L1f
            r6 = r5 & 1
            if (r6 == 0) goto Ld
            androidx.compose.animation.SharedTransitionScope$renderInSharedTransitionScopeOverlay$1 r2 = new androidx.compose.animation.SharedTransitionScope$renderInSharedTransitionScopeOverlay$1
            r2.<init>(r0)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
        Ld:
            r6 = r5 & 2
            if (r6 == 0) goto L12
            r3 = 0
        L12:
            r5 = r5 & 4
            if (r5 == 0) goto L1a
            kotlin.jvm.functions.Function2 r4 = androidx.compose.animation.SharedTransitionScopeKt.access$getDefaultClipInOverlayDuringTransition$p()
        L1a:
            androidx.compose.ui.Modifier r0 = r0.renderInSharedTransitionScopeOverlay(r1, r2, r3, r4)
            return r0
        L1f:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: renderInSharedTransitionScopeOverlay"
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ androidx.compose.animation.EnterTransition scaleInSharedContentToBounds$default(androidx.compose.animation.SharedTransitionScope r0, androidx.compose.ui.layout.ContentScale r1, androidx.compose.ui.Alignment r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto L1b
            r4 = r3 & 1
            if (r4 == 0) goto Lc
            androidx.compose.ui.layout.ContentScale$Companion r1 = androidx.compose.ui.layout.ContentScale.Companion
            androidx.compose.ui.layout.ContentScale r1 = r1.getFit()
        Lc:
            r3 = r3 & 2
            if (r3 == 0) goto L16
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r2 = r2.getCenter()
        L16:
            androidx.compose.animation.EnterTransition r0 = r0.scaleInSharedContentToBounds(r1, r2)
            return r0
        L1b:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: scaleInSharedContentToBounds"
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ androidx.compose.animation.ExitTransition scaleOutSharedContentToBounds$default(androidx.compose.animation.SharedTransitionScope r0, androidx.compose.ui.layout.ContentScale r1, androidx.compose.ui.Alignment r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto L1b
            r4 = r3 & 1
            if (r4 == 0) goto Lc
            androidx.compose.ui.layout.ContentScale$Companion r1 = androidx.compose.ui.layout.ContentScale.Companion
            androidx.compose.ui.layout.ContentScale r1 = r1.getFit()
        Lc:
            r3 = r3 & 2
            if (r3 == 0) goto L16
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r2 = r2.getCenter()
        L16:
            androidx.compose.animation.ExitTransition r0 = r0.scaleOutSharedContentToBounds(r1, r2)
            return r0
        L1b:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: scaleOutSharedContentToBounds"
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ androidx.compose.ui.Modifier sharedBounds$default(androidx.compose.animation.SharedTransitionScope r17, androidx.compose.ui.Modifier r18, androidx.compose.animation.SharedTransitionScope.SharedContentState r19, androidx.compose.animation.AnimatedVisibilityScope r20, androidx.compose.animation.EnterTransition r21, androidx.compose.animation.ExitTransition r22, androidx.compose.animation.BoundsTransform r23, androidx.compose.animation.SharedTransitionScope.ResizeMode r24, androidx.compose.animation.SharedTransitionScope.PlaceHolderSize r25, boolean r26, float r27, androidx.compose.animation.SharedTransitionScope.OverlayClip r28, int r29, java.lang.Object r30) {
            r0 = r29
            if (r30 != 0) goto L7e
            r1 = r0 & 4
            r2 = 3
            r3 = 0
            r4 = 0
            if (r1 == 0) goto L11
            androidx.compose.animation.EnterTransition r1 = androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(r4, r3, r2, r4)
            r9 = r1
            goto L13
        L11:
            r9 = r21
        L13:
            r1 = r0 & 8
            if (r1 == 0) goto L1d
            androidx.compose.animation.ExitTransition r1 = androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(r4, r3, r2, r4)
            r10 = r1
            goto L1f
        L1d:
            r10 = r22
        L1f:
            r1 = r0 & 16
            if (r1 == 0) goto L29
            androidx.compose.animation.BoundsTransform r1 = androidx.compose.animation.SharedTransitionScopeKt.access$getDefaultBoundsTransform$p()
            r11 = r1
            goto L2b
        L29:
            r11 = r23
        L2b:
            r1 = r0 & 32
            if (r1 == 0) goto L43
            androidx.compose.animation.SharedTransitionScope$ResizeMode$Companion r1 = androidx.compose.animation.SharedTransitionScope.ResizeMode.Companion
            androidx.compose.ui.layout.ContentScale$Companion r2 = androidx.compose.ui.layout.ContentScale.Companion
            androidx.compose.ui.layout.ContentScale r2 = r2.getFillWidth()
            androidx.compose.ui.Alignment$Companion r4 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r4 = r4.getCenter()
            androidx.compose.animation.SharedTransitionScope$ResizeMode r1 = r1.ScaleToBounds(r2, r4)
            r12 = r1
            goto L45
        L43:
            r12 = r24
        L45:
            r1 = r0 & 64
            if (r1 == 0) goto L51
            androidx.compose.animation.SharedTransitionScope$PlaceHolderSize$Companion r1 = androidx.compose.animation.SharedTransitionScope.PlaceHolderSize.Companion
            androidx.compose.animation.SharedTransitionScope$PlaceHolderSize r1 = r1.getContentSize()
            r13 = r1
            goto L53
        L51:
            r13 = r25
        L53:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L5a
            r1 = 1
            r14 = r1
            goto L5c
        L5a:
            r14 = r26
        L5c:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L62
            r15 = r3
            goto L64
        L62:
            r15 = r27
        L64:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L6f
            androidx.compose.animation.SharedTransitionScope$OverlayClip r0 = androidx.compose.animation.SharedTransitionScopeKt.access$getParentClip$p()
            r16 = r0
            goto L71
        L6f:
            r16 = r28
        L71:
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            androidx.compose.ui.Modifier r0 = r5.sharedBounds(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r0
        L7e:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: sharedBounds"
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ androidx.compose.ui.Modifier sharedElement$default(androidx.compose.animation.SharedTransitionScope r10, androidx.compose.ui.Modifier r11, androidx.compose.animation.SharedTransitionScope.SharedContentState r12, androidx.compose.animation.AnimatedVisibilityScope r13, androidx.compose.animation.BoundsTransform r14, androidx.compose.animation.SharedTransitionScope.PlaceHolderSize r15, boolean r16, float r17, androidx.compose.animation.SharedTransitionScope.OverlayClip r18, int r19, java.lang.Object r20) {
            if (r20 != 0) goto L41
            r0 = r19 & 4
            if (r0 == 0) goto Lc
            androidx.compose.animation.BoundsTransform r0 = androidx.compose.animation.SharedTransitionScopeKt.access$getDefaultBoundsTransform$p()
            r5 = r0
            goto Ld
        Lc:
            r5 = r14
        Ld:
            r0 = r19 & 8
            if (r0 == 0) goto L19
            androidx.compose.animation.SharedTransitionScope$PlaceHolderSize$Companion r0 = androidx.compose.animation.SharedTransitionScope.PlaceHolderSize.Companion
            androidx.compose.animation.SharedTransitionScope$PlaceHolderSize r0 = r0.getContentSize()
            r6 = r0
            goto L1a
        L19:
            r6 = r15
        L1a:
            r0 = r19 & 16
            if (r0 == 0) goto L21
            r0 = 1
            r7 = r0
            goto L23
        L21:
            r7 = r16
        L23:
            r0 = r19 & 32
            if (r0 == 0) goto L2a
            r0 = 0
            r8 = r0
            goto L2c
        L2a:
            r8 = r17
        L2c:
            r0 = r19 & 64
            if (r0 == 0) goto L36
            androidx.compose.animation.SharedTransitionScope$OverlayClip r0 = androidx.compose.animation.SharedTransitionScopeKt.access$getParentClip$p()
            r9 = r0
            goto L38
        L36:
            r9 = r18
        L38:
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            androidx.compose.ui.Modifier r0 = r1.sharedElement(r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
        L41:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: sharedElement"
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ androidx.compose.ui.Modifier sharedElementWithCallerManagedVisibility$default(androidx.compose.animation.SharedTransitionScope r10, androidx.compose.ui.Modifier r11, androidx.compose.animation.SharedTransitionScope.SharedContentState r12, boolean r13, androidx.compose.animation.BoundsTransform r14, androidx.compose.animation.SharedTransitionScope.PlaceHolderSize r15, boolean r16, float r17, androidx.compose.animation.SharedTransitionScope.OverlayClip r18, int r19, java.lang.Object r20) {
            if (r20 != 0) goto L41
            r0 = r19 & 4
            if (r0 == 0) goto Lc
            androidx.compose.animation.BoundsTransform r0 = androidx.compose.animation.SharedTransitionScopeKt.access$getDefaultBoundsTransform$p()
            r5 = r0
            goto Ld
        Lc:
            r5 = r14
        Ld:
            r0 = r19 & 8
            if (r0 == 0) goto L19
            androidx.compose.animation.SharedTransitionScope$PlaceHolderSize$Companion r0 = androidx.compose.animation.SharedTransitionScope.PlaceHolderSize.Companion
            androidx.compose.animation.SharedTransitionScope$PlaceHolderSize r0 = r0.getContentSize()
            r6 = r0
            goto L1a
        L19:
            r6 = r15
        L1a:
            r0 = r19 & 16
            if (r0 == 0) goto L21
            r0 = 1
            r7 = r0
            goto L23
        L21:
            r7 = r16
        L23:
            r0 = r19 & 32
            if (r0 == 0) goto L2a
            r0 = 0
            r8 = r0
            goto L2c
        L2a:
            r8 = r17
        L2c:
            r0 = r19 & 64
            if (r0 == 0) goto L36
            androidx.compose.animation.SharedTransitionScope$OverlayClip r0 = androidx.compose.animation.SharedTransitionScopeKt.access$getParentClip$p()
            r9 = r0
            goto L38
        L36:
            r9 = r18
        L38:
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            androidx.compose.ui.Modifier r0 = r1.sharedElementWithCallerManagedVisibility(r2, r3, r4, r5, r6, r7, r8, r9)
            return r0
        L41:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: sharedElementWithCallerManagedVisibility"
            r0.<init>(r1)
            throw r0
    }

    androidx.compose.animation.SharedTransitionScope.OverlayClip OverlayClip(androidx.compose.ui.graphics.Shape r1);

    boolean isTransitionActive();

    androidx.compose.animation.SharedTransitionScope.SharedContentState rememberSharedContentState(java.lang.Object r1, androidx.compose.runtime.Composer r2, int r3);

    androidx.compose.ui.Modifier renderInSharedTransitionScopeOverlay(androidx.compose.ui.Modifier r1, kotlin.jvm.functions.Function0<java.lang.Boolean> r2, float r3, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.LayoutDirection, ? super androidx.compose.ui.unit.Density, ? extends androidx.compose.ui.graphics.Path> r4);

    @kotlin.Deprecated(message = "This EnterTransition has been deprecated. Please replace the usage with resizeMode = ScaleToBounds(...) in sharedBounds to achieve the scale-to-bounds effect.")
    default androidx.compose.animation.EnterTransition scaleInSharedContentToBounds(androidx.compose.ui.layout.ContentScale r3, androidx.compose.ui.Alignment r4) {
            r2 = this;
            androidx.compose.animation.EnterTransition$Companion r0 = androidx.compose.animation.EnterTransition.Companion
            androidx.compose.animation.EnterTransition r0 = r0.getNone()
            androidx.compose.animation.ContentScaleTransitionEffect r1 = new androidx.compose.animation.ContentScaleTransitionEffect
            r1.<init>(r3, r4)
            androidx.compose.animation.TransitionEffect r1 = (androidx.compose.animation.TransitionEffect) r1
            androidx.compose.animation.EnterTransition r3 = androidx.compose.animation.EnterExitTransitionKt.withEffect(r0, r1)
            return r3
    }

    @kotlin.Deprecated(message = "This ExitTransition has been deprecated.  Please replace the usage with resizeMode = ScaleToBounds(...) in sharedBounds to achieve the scale-to-bounds effect.")
    default androidx.compose.animation.ExitTransition scaleOutSharedContentToBounds(androidx.compose.ui.layout.ContentScale r3, androidx.compose.ui.Alignment r4) {
            r2 = this;
            androidx.compose.animation.ExitTransition$Companion r0 = androidx.compose.animation.ExitTransition.Companion
            androidx.compose.animation.ExitTransition r0 = r0.getNone()
            androidx.compose.animation.ContentScaleTransitionEffect r1 = new androidx.compose.animation.ContentScaleTransitionEffect
            r1.<init>(r3, r4)
            androidx.compose.animation.TransitionEffect r1 = (androidx.compose.animation.TransitionEffect) r1
            androidx.compose.animation.ExitTransition r3 = androidx.compose.animation.EnterExitTransitionKt.withEffect(r0, r1)
            return r3
    }

    androidx.compose.ui.Modifier sharedBounds(androidx.compose.ui.Modifier r1, androidx.compose.animation.SharedTransitionScope.SharedContentState r2, androidx.compose.animation.AnimatedVisibilityScope r3, androidx.compose.animation.EnterTransition r4, androidx.compose.animation.ExitTransition r5, androidx.compose.animation.BoundsTransform r6, androidx.compose.animation.SharedTransitionScope.ResizeMode r7, androidx.compose.animation.SharedTransitionScope.PlaceHolderSize r8, boolean r9, float r10, androidx.compose.animation.SharedTransitionScope.OverlayClip r11);

    androidx.compose.ui.Modifier sharedElement(androidx.compose.ui.Modifier r1, androidx.compose.animation.SharedTransitionScope.SharedContentState r2, androidx.compose.animation.AnimatedVisibilityScope r3, androidx.compose.animation.BoundsTransform r4, androidx.compose.animation.SharedTransitionScope.PlaceHolderSize r5, boolean r6, float r7, androidx.compose.animation.SharedTransitionScope.OverlayClip r8);

    androidx.compose.ui.Modifier sharedElementWithCallerManagedVisibility(androidx.compose.ui.Modifier r1, androidx.compose.animation.SharedTransitionScope.SharedContentState r2, boolean r3, androidx.compose.animation.BoundsTransform r4, androidx.compose.animation.SharedTransitionScope.PlaceHolderSize r5, boolean r6, float r7, androidx.compose.animation.SharedTransitionScope.OverlayClip r8);

    androidx.compose.ui.Modifier skipToLookaheadSize(androidx.compose.ui.Modifier r1);
}
