package androidx.compose.animation;
/* compiled from: AnimatedContent.kt */
@kotlin.Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0002UVB%\b\u0000\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\"\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b8\u00109J\u0017\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=H\u0001¢\u0006\u0004\b>\u0010?JK\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u0002002\f\u0010C\u001a\b\u0012\u0004\u0012\u0002060D2!\u0010E\u001a\u001d\u0012\u0013\u0012\u00110G¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(J\u0012\u0004\u0012\u00020G0FH\u0016ø\u0001\u0000¢\u0006\u0004\bK\u0010LJK\u0010M\u001a\u00020N2\u0006\u0010B\u001a\u0002002\f\u0010C\u001a\b\u0012\u0004\u0012\u0002060D2!\u0010O\u001a\u001d\u0012\u0013\u0012\u00110G¢\u0006\f\bH\u0012\b\bI\u0012\u0004\b\b(J\u0012\u0004\u0012\u00020G0FH\u0016ø\u0001\u0000¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020=*\u00020=2\b\u0010S\u001a\u0004\u0018\u00010TH\u0096\u0004R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\f8BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR1\u0010 \u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f8@@@X\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b!\u0010\u0017\"\u0004\b\"\u0010#R&\u0010&\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0'X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u001aR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0018\u0010.\u001a\u00020/*\u0002008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R\u0018\u00103\u001a\u00020/*\u0002008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00102\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006W²\u0006\u0010\u0010X\u001a\u00020/\"\u0004\b\u0000\u0010\u0001X\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "S", "Landroidx/compose/animation/AnimatedContentTransitionScope;", "transition", "Landroidx/compose/animation/core/Transition;", "contentAlignment", "Landroidx/compose/ui/Alignment;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "(Landroidx/compose/animation/core/Transition;Landroidx/compose/ui/Alignment;Landroidx/compose/ui/unit/LayoutDirection;)V", "animatedSize", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/unit/IntSize;", "getAnimatedSize$animation_release", "()Landroidx/compose/runtime/State;", "setAnimatedSize$animation_release", "(Landroidx/compose/runtime/State;)V", "getContentAlignment", "()Landroidx/compose/ui/Alignment;", "setContentAlignment", "(Landroidx/compose/ui/Alignment;)V", "currentSize", "getCurrentSize-YbymL2g", "()J", "initialState", "getInitialState", "()Ljava/lang/Object;", "getLayoutDirection$animation_release", "()Landroidx/compose/ui/unit/LayoutDirection;", "setLayoutDirection$animation_release", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "<set-?>", "measuredSize", "getMeasuredSize-YbymL2g$animation_release", "setMeasuredSize-ozmzZPI$animation_release", "(J)V", "measuredSize$delegate", "Landroidx/compose/runtime/MutableState;", "targetSizeMap", "Landroidx/collection/MutableScatterMap;", "getTargetSizeMap$animation_release", "()Landroidx/collection/MutableScatterMap;", "targetState", "getTargetState", "getTransition$animation_release", "()Landroidx/compose/animation/core/Transition;", "isLeft", "", "Landroidx/compose/animation/AnimatedContentTransitionScope$SlideDirection;", "isLeft-gWo6LJ4", "(I)Z", "isRight", "isRight-gWo6LJ4", "calculateOffset", "Landroidx/compose/ui/unit/IntOffset;", "fullSize", "calculateOffset-emnUabE", "(JJ)J", "createSizeAnimationModifier", "Landroidx/compose/ui/Modifier;", "contentTransform", "Landroidx/compose/animation/ContentTransform;", "createSizeAnimationModifier$animation_release", "(Landroidx/compose/animation/ContentTransform;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "slideIntoContainer", "Landroidx/compose/animation/EnterTransition;", "towards", "animationSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "initialOffset", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "offsetForFullSlide", "slideIntoContainer-mOhB8PU", "(ILandroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/EnterTransition;", "slideOutOfContainer", "Landroidx/compose/animation/ExitTransition;", "targetOffset", "slideOutOfContainer-mOhB8PU", "(ILandroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/ExitTransition;", "using", "sizeTransform", "Landroidx/compose/animation/SizeTransform;", "ChildData", "SizeModifier", "animation_release", "shouldAnimateSize"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AnimatedContentTransitionScopeImpl<S> implements androidx.compose.animation.AnimatedContentTransitionScope<S> {
    public static final int $stable = 8;
    private androidx.compose.runtime.State<androidx.compose.ui.unit.IntSize> animatedSize;
    private androidx.compose.ui.Alignment contentAlignment;
    private androidx.compose.ui.unit.LayoutDirection layoutDirection;
    private final androidx.compose.runtime.MutableState measuredSize$delegate;
    private final androidx.collection.MutableScatterMap<S, androidx.compose.runtime.State<androidx.compose.ui.unit.IntSize>> targetSizeMap;
    private final androidx.compose.animation.core.Transition<S> transition;

    /* compiled from: AnimatedContent.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\n\u001a\u00020\u000b*\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0016R+\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00038F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\u0002\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u000e"}, d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$ChildData;", "Landroidx/compose/ui/layout/ParentDataModifier;", "isTarget", "", "(Z)V", "<set-?>", "()Z", "setTarget", "isTarget$delegate", "Landroidx/compose/runtime/MutableState;", "modifyParentData", "", "Landroidx/compose/ui/unit/Density;", "parentData", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class ChildData implements androidx.compose.ui.layout.ParentDataModifier {
        public static final int $stable = 0;
        private final androidx.compose.runtime.MutableState isTarget$delegate;

        static {
                return
        }

        public ChildData(boolean r3) {
                r2 = this;
                r2.<init>()
                java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
                r0 = 0
                r1 = 2
                androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r0, r1, r0)
                r2.isTarget$delegate = r3
                return
        }

        public final boolean isTarget() {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = r1.isTarget$delegate
                androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
                java.lang.Object r0 = r0.getValue()
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                return r0
        }

        @Override // androidx.compose.ui.layout.ParentDataModifier
        public java.lang.Object modifyParentData(androidx.compose.ui.unit.Density r1, java.lang.Object r2) {
                r0 = this;
                return r0
        }

        public final void setTarget(boolean r2) {
                r1 = this;
                androidx.compose.runtime.MutableState r0 = r1.isTarget$delegate
                java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
                r0.setValue(r2)
                return
        }
    }

    /* compiled from: AnimatedContent.kt */
    @kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B3\u0012\u001c\u0010\u0002\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003R\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0002\u0010\nJ&\u0010\u000f\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017R'\u0010\u0002\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003R\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScopeImpl$SizeModifier;", "Landroidx/compose/animation/LayoutModifierWithPassThroughIntrinsics;", "sizeAnimation", "Landroidx/compose/animation/core/Transition$DeferredAnimation;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/animation/core/AnimationVector2D;", "Landroidx/compose/animation/core/Transition;", "sizeTransform", "Landroidx/compose/runtime/State;", "Landroidx/compose/animation/SizeTransform;", "(Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;Landroidx/compose/animation/core/Transition$DeferredAnimation;Landroidx/compose/runtime/State;)V", "getSizeAnimation", "()Landroidx/compose/animation/core/Transition$DeferredAnimation;", "getSizeTransform", "()Landroidx/compose/runtime/State;", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private final class SizeModifier extends androidx.compose.animation.LayoutModifierWithPassThroughIntrinsics {
        private final androidx.compose.animation.core.Transition<S>.DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> sizeAnimation;
        private final androidx.compose.runtime.State<androidx.compose.animation.SizeTransform> sizeTransform;
        final /* synthetic */ androidx.compose.animation.AnimatedContentTransitionScopeImpl<S> this$0;

        public SizeModifier(androidx.compose.animation.AnimatedContentTransitionScopeImpl r1, androidx.compose.animation.core.Transition<S>.DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r2, androidx.compose.runtime.State<? extends androidx.compose.animation.SizeTransform> r3) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                r0.sizeAnimation = r2
                r0.sizeTransform = r3
                return
        }

        public final androidx.compose.animation.core.Transition<S>.DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> getSizeAnimation() {
                r1 = this;
                androidx.compose.animation.core.Transition<S>$DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r0 = r1.sizeAnimation
                return r0
        }

        public final androidx.compose.runtime.State<androidx.compose.animation.SizeTransform> getSizeTransform() {
                r1 = this;
                androidx.compose.runtime.State<androidx.compose.animation.SizeTransform> r0 = r1.sizeTransform
                return r0
        }

        @Override // androidx.compose.ui.layout.LayoutModifier
        /* renamed from: measure-3p2s80s  reason: not valid java name */
        public androidx.compose.ui.layout.MeasureResult mo64measure3p2s80s(androidx.compose.ui.layout.MeasureScope r8, androidx.compose.ui.layout.Measurable r9, long r10) {
                r7 = this;
                androidx.compose.ui.layout.Placeable r9 = r9.mo5175measureBRTryo0(r10)
                androidx.compose.animation.core.Transition<S>$DeferredAnimation<androidx.compose.ui.unit.IntSize, androidx.compose.animation.core.AnimationVector2D> r10 = r7.sizeAnimation
                androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier$measure$size$1 r11 = new androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier$measure$size$1
                androidx.compose.animation.AnimatedContentTransitionScopeImpl<S> r0 = r7.this$0
                r11.<init>(r0, r7)
                kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
                androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier$measure$size$2 r0 = new androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier$measure$size$2
                androidx.compose.animation.AnimatedContentTransitionScopeImpl<S> r1 = r7.this$0
                r0.<init>(r1)
                kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
                androidx.compose.runtime.State r10 = r10.animate(r11, r0)
                androidx.compose.animation.AnimatedContentTransitionScopeImpl<S> r11 = r7.this$0
                r11.setAnimatedSize$animation_release(r10)
                boolean r11 = r8.isLookingAhead()
                if (r11 == 0) goto L34
                int r10 = r9.getWidth()
                int r11 = r9.getHeight()
                long r10 = androidx.compose.ui.unit.IntSizeKt.IntSize(r10, r11)
                goto L3e
            L34:
                java.lang.Object r10 = r10.getValue()
                androidx.compose.ui.unit.IntSize r10 = (androidx.compose.ui.unit.IntSize) r10
                long r10 = r10.m6473unboximpl()
            L3e:
                int r1 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r10)
                int r2 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r10)
                androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier$measure$1 r0 = new androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier$measure$1
                androidx.compose.animation.AnimatedContentTransitionScopeImpl<S> r3 = r7.this$0
                r0.<init>(r3, r9, r10)
                r4 = r0
                kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
                r5 = 4
                r6 = 0
                r3 = 0
                r0 = r8
                androidx.compose.ui.layout.MeasureResult r8 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
                return r8
        }
    }

    static {
            return
    }

    public AnimatedContentTransitionScopeImpl(androidx.compose.animation.core.Transition<S> r1, androidx.compose.ui.Alignment r2, androidx.compose.ui.unit.LayoutDirection r3) {
            r0 = this;
            r0.<init>()
            r0.transition = r1
            r0.contentAlignment = r2
            r0.layoutDirection = r3
            androidx.compose.ui.unit.IntSize$Companion r1 = androidx.compose.ui.unit.IntSize.Companion
            long r1 = r1.m6474getZeroYbymL2g()
            androidx.compose.ui.unit.IntSize r1 = androidx.compose.ui.unit.IntSize.m6461boximpl(r1)
            r2 = 0
            r3 = 2
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r2, r3, r2)
            r0.measuredSize$delegate = r1
            androidx.collection.MutableScatterMap r1 = androidx.collection.ScatterMapKt.mutableScatterMapOf()
            r0.targetSizeMap = r1
            return
    }

    /* renamed from: access$calculateOffset-emnUabE  reason: not valid java name */
    public static final /* synthetic */ long m56access$calculateOffsetemnUabE(androidx.compose.animation.AnimatedContentTransitionScopeImpl r0, long r1, long r3) {
            long r0 = r0.m58calculateOffsetemnUabE(r1, r3)
            return r0
    }

    /* renamed from: access$getCurrentSize-YbymL2g  reason: not valid java name */
    public static final /* synthetic */ long m57access$getCurrentSizeYbymL2g(androidx.compose.animation.AnimatedContentTransitionScopeImpl r2) {
            long r0 = r2.m59getCurrentSizeYbymL2g()
            return r0
    }

    /* renamed from: calculateOffset-emnUabE  reason: not valid java name */
    private final long m58calculateOffsetemnUabE(long r7, long r9) {
            r6 = this;
            androidx.compose.ui.Alignment r0 = r6.getContentAlignment()
            androidx.compose.ui.unit.LayoutDirection r5 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r1 = r7
            r3 = r9
            long r7 = r0.mo3445alignKFBX0sM(r1, r3, r5)
            return r7
    }

    private static final boolean createSizeAnimationModifier$lambda$2(androidx.compose.runtime.MutableState<java.lang.Boolean> r0) {
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private static final void createSizeAnimationModifier$lambda$3(androidx.compose.runtime.MutableState<java.lang.Boolean> r0, boolean r1) {
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.setValue(r1)
            return
    }

    /* renamed from: getCurrentSize-YbymL2g  reason: not valid java name */
    private final long m59getCurrentSizeYbymL2g() {
            r2 = this;
            androidx.compose.runtime.State<androidx.compose.ui.unit.IntSize> r0 = r2.animatedSize
            if (r0 == 0) goto Lf
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.unit.IntSize r0 = (androidx.compose.ui.unit.IntSize) r0
            long r0 = r0.m6473unboximpl()
            goto L13
        Lf:
            long r0 = r2.m62getMeasuredSizeYbymL2g$animation_release()
        L13:
            return r0
    }

    /* renamed from: isLeft-gWo6LJ4  reason: not valid java name */
    private final boolean m60isLeftgWo6LJ4(int r3) {
            r2 = this;
            androidx.compose.animation.AnimatedContentTransitionScope$SlideDirection$Companion r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Companion
            int r0 = r0.m52getLeftDKzdypw()
            boolean r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.m46equalsimpl0(r3, r0)
            if (r0 != 0) goto L33
            androidx.compose.animation.AnimatedContentTransitionScope$SlideDirection$Companion r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Companion
            int r0 = r0.m54getStartDKzdypw()
            boolean r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.m46equalsimpl0(r3, r0)
            if (r0 == 0) goto L1e
            androidx.compose.ui.unit.LayoutDirection r0 = r2.layoutDirection
            androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Ltr
            if (r0 == r1) goto L33
        L1e:
            androidx.compose.animation.AnimatedContentTransitionScope$SlideDirection$Companion r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Companion
            int r0 = r0.m51getEndDKzdypw()
            boolean r3 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.m46equalsimpl0(r3, r0)
            if (r3 == 0) goto L31
            androidx.compose.ui.unit.LayoutDirection r3 = r2.layoutDirection
            androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.unit.LayoutDirection.Rtl
            if (r3 != r0) goto L31
            goto L33
        L31:
            r3 = 0
            goto L34
        L33:
            r3 = 1
        L34:
            return r3
    }

    /* renamed from: isRight-gWo6LJ4  reason: not valid java name */
    private final boolean m61isRightgWo6LJ4(int r3) {
            r2 = this;
            androidx.compose.animation.AnimatedContentTransitionScope$SlideDirection$Companion r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Companion
            int r0 = r0.m53getRightDKzdypw()
            boolean r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.m46equalsimpl0(r3, r0)
            if (r0 != 0) goto L33
            androidx.compose.animation.AnimatedContentTransitionScope$SlideDirection$Companion r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Companion
            int r0 = r0.m54getStartDKzdypw()
            boolean r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.m46equalsimpl0(r3, r0)
            if (r0 == 0) goto L1e
            androidx.compose.ui.unit.LayoutDirection r0 = r2.layoutDirection
            androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Rtl
            if (r0 == r1) goto L33
        L1e:
            androidx.compose.animation.AnimatedContentTransitionScope$SlideDirection$Companion r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Companion
            int r0 = r0.m51getEndDKzdypw()
            boolean r3 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.m46equalsimpl0(r3, r0)
            if (r3 == 0) goto L31
            androidx.compose.ui.unit.LayoutDirection r3 = r2.layoutDirection
            androidx.compose.ui.unit.LayoutDirection r0 = androidx.compose.ui.unit.LayoutDirection.Ltr
            if (r3 != r0) goto L31
            goto L33
        L31:
            r3 = 0
            goto L34
        L33:
            r3 = 1
        L34:
            return r3
    }

    public final androidx.compose.ui.Modifier createSizeAnimationModifier$animation_release(androidx.compose.animation.ContentTransform r8, androidx.compose.runtime.Composer r9, int r10) {
            r7 = this;
            java.lang.String r0 = "C(createSizeAnimationModifier)574@27302L40,575@27371L52:AnimatedContent.kt#xbi5r1"
            r1 = 93755870(0x59699de, float:1.4162454E-35)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.animation.AnimatedContentTransitionScopeImpl.createSizeAnimationModifier (AnimatedContent.kt:573)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r10, r0, r2)
        L14:
            r10 = -546171924(0xffffffffdf7213ec, float:-1.7443545E19)
            java.lang.String r0 = "CC(remember):AnimatedContent.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r10, r0)
            boolean r10 = r9.changed(r7)
            java.lang.Object r1 = r9.rememberedValue()
            r2 = 0
            r3 = 0
            if (r10 != 0) goto L30
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r1 != r10) goto L3c
        L30:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r3)
            r1 = 2
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r10, r2, r1, r2)
            r9.updateRememberedValue(r1)
        L3c:
            androidx.compose.runtime.MutableState r1 = (androidx.compose.runtime.MutableState) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            androidx.compose.animation.SizeTransform r8 = r8.getSizeTransform()
            androidx.compose.runtime.State r8 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r8, r9, r3)
            androidx.compose.animation.core.Transition<S> r10 = r7.transition
            java.lang.Object r10 = r10.getCurrentState()
            androidx.compose.animation.core.Transition<S> r4 = r7.transition
            java.lang.Object r4 = r4.getTargetState()
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r4)
            if (r10 == 0) goto L5f
            createSizeAnimationModifier$lambda$3(r1, r3)
            goto L69
        L5f:
            java.lang.Object r10 = r8.getValue()
            if (r10 == 0) goto L69
            r10 = 1
            createSizeAnimationModifier$lambda$3(r1, r10)
        L69:
            boolean r10 = createSizeAnimationModifier$lambda$2(r1)
            if (r10 == 0) goto Ld4
            r10 = 249037309(0xed801fd, float:5.3250026E-30)
            r9.startReplaceGroup(r10)
            java.lang.String r10 = "585@27840L48,586@27901L205"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r10)
            androidx.compose.animation.core.Transition<S> r1 = r7.transition
            androidx.compose.ui.unit.IntSize$Companion r10 = androidx.compose.ui.unit.IntSize.Companion
            androidx.compose.animation.core.TwoWayConverter r2 = androidx.compose.animation.core.VectorConvertersKt.getVectorConverter(r10)
            r5 = 0
            r6 = 2
            r3 = 0
            r4 = r9
            androidx.compose.animation.core.Transition$DeferredAnimation r10 = androidx.compose.animation.core.TransitionKt.createDeferredAnimation(r1, r2, r3, r4, r5, r6)
            r1 = -546152591(0xffffffffdf725f71, float:-1.7464802E19)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r9, r1, r0)
            boolean r0 = r9.changed(r10)
            java.lang.Object r1 = r9.rememberedValue()
            if (r0 != 0) goto La2
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto Lcb
        La2:
            java.lang.Object r0 = r8.getValue()
            androidx.compose.animation.SizeTransform r0 = (androidx.compose.animation.SizeTransform) r0
            if (r0 == 0) goto Lb5
            boolean r0 = r0.getClip()
            if (r0 != 0) goto Lb5
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto Lbd
        Lb5:
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.draw.ClipKt.clipToBounds(r0)
        Lbd:
            androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier r1 = new androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifier
            r1.<init>(r7, r10, r8)
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.ui.Modifier r1 = r0.then(r1)
            r9.updateRememberedValue(r1)
        Lcb:
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            r9.endReplaceGroup()
            goto Le4
        Ld4:
            r8 = 249353726(0xedcd5fe, float:5.4440254E-30)
            r9.startReplaceGroup(r8)
            r9.endReplaceGroup()
            r7.animatedSize = r2
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            r1 = r8
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
        Le4:
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto Led
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Led:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r9)
            return r1
    }

    public final androidx.compose.runtime.State<androidx.compose.ui.unit.IntSize> getAnimatedSize$animation_release() {
            r1 = this;
            androidx.compose.runtime.State<androidx.compose.ui.unit.IntSize> r0 = r1.animatedSize
            return r0
    }

    @Override // androidx.compose.animation.AnimatedContentTransitionScope
    public androidx.compose.ui.Alignment getContentAlignment() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = r1.contentAlignment
            return r0
    }

    @Override // androidx.compose.animation.core.Transition.Segment
    public S getInitialState() {
            r1 = this;
            androidx.compose.animation.core.Transition<S> r0 = r1.transition
            androidx.compose.animation.core.Transition$Segment r0 = r0.getSegment()
            java.lang.Object r0 = r0.getInitialState()
            return r0
    }

    public final androidx.compose.ui.unit.LayoutDirection getLayoutDirection$animation_release() {
            r1 = this;
            androidx.compose.ui.unit.LayoutDirection r0 = r1.layoutDirection
            return r0
    }

    /* renamed from: getMeasuredSize-YbymL2g$animation_release  reason: not valid java name */
    public final long m62getMeasuredSizeYbymL2g$animation_release() {
            r2 = this;
            androidx.compose.runtime.MutableState r0 = r2.measuredSize$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.unit.IntSize r0 = (androidx.compose.ui.unit.IntSize) r0
            long r0 = r0.m6473unboximpl()
            return r0
    }

    public final androidx.collection.MutableScatterMap<S, androidx.compose.runtime.State<androidx.compose.ui.unit.IntSize>> getTargetSizeMap$animation_release() {
            r1 = this;
            androidx.collection.MutableScatterMap<S, androidx.compose.runtime.State<androidx.compose.ui.unit.IntSize>> r0 = r1.targetSizeMap
            return r0
    }

    @Override // androidx.compose.animation.core.Transition.Segment
    public S getTargetState() {
            r1 = this;
            androidx.compose.animation.core.Transition<S> r0 = r1.transition
            androidx.compose.animation.core.Transition$Segment r0 = r0.getSegment()
            java.lang.Object r0 = r0.getTargetState()
            return r0
    }

    public final androidx.compose.animation.core.Transition<S> getTransition$animation_release() {
            r1 = this;
            androidx.compose.animation.core.Transition<S> r0 = r1.transition
            return r0
    }

    public final void setAnimatedSize$animation_release(androidx.compose.runtime.State<androidx.compose.ui.unit.IntSize> r1) {
            r0 = this;
            r0.animatedSize = r1
            return
    }

    public void setContentAlignment(androidx.compose.ui.Alignment r1) {
            r0 = this;
            r0.contentAlignment = r1
            return
    }

    public final void setLayoutDirection$animation_release(androidx.compose.ui.unit.LayoutDirection r1) {
            r0 = this;
            r0.layoutDirection = r1
            return
    }

    /* renamed from: setMeasuredSize-ozmzZPI$animation_release  reason: not valid java name */
    public final void m63setMeasuredSizeozmzZPI$animation_release(long r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.measuredSize$delegate
            androidx.compose.ui.unit.IntSize r2 = androidx.compose.ui.unit.IntSize.m6461boximpl(r2)
            r0.setValue(r2)
            return
    }

    @Override // androidx.compose.animation.AnimatedContentTransitionScope
    /* renamed from: slideIntoContainer-mOhB8PU */
    public androidx.compose.animation.EnterTransition mo41slideIntoContainermOhB8PU(int r2, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r3, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r4) {
            r1 = this;
            boolean r0 = r1.m60isLeftgWo6LJ4(r2)
            if (r0 == 0) goto L12
            androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideIntoContainer$1 r2 = new androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideIntoContainer$1
            r2.<init>(r4, r1)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.animation.EnterTransition r2 = androidx.compose.animation.EnterExitTransitionKt.slideInHorizontally(r3, r2)
            goto L5a
        L12:
            boolean r0 = r1.m61isRightgWo6LJ4(r2)
            if (r0 == 0) goto L24
            androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideIntoContainer$2 r2 = new androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideIntoContainer$2
            r2.<init>(r4, r1)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.animation.EnterTransition r2 = androidx.compose.animation.EnterExitTransitionKt.slideInHorizontally(r3, r2)
            goto L5a
        L24:
            androidx.compose.animation.AnimatedContentTransitionScope$SlideDirection$Companion r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Companion
            int r0 = r0.m55getUpDKzdypw()
            boolean r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.m46equalsimpl0(r2, r0)
            if (r0 == 0) goto L3c
            androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideIntoContainer$3 r2 = new androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideIntoContainer$3
            r2.<init>(r4, r1)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.animation.EnterTransition r2 = androidx.compose.animation.EnterExitTransitionKt.slideInVertically(r3, r2)
            goto L5a
        L3c:
            androidx.compose.animation.AnimatedContentTransitionScope$SlideDirection$Companion r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Companion
            int r0 = r0.m50getDownDKzdypw()
            boolean r2 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.m46equalsimpl0(r2, r0)
            if (r2 == 0) goto L54
            androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideIntoContainer$4 r2 = new androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideIntoContainer$4
            r2.<init>(r4, r1)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.animation.EnterTransition r2 = androidx.compose.animation.EnterExitTransitionKt.slideInVertically(r3, r2)
            goto L5a
        L54:
            androidx.compose.animation.EnterTransition$Companion r2 = androidx.compose.animation.EnterTransition.Companion
            androidx.compose.animation.EnterTransition r2 = r2.getNone()
        L5a:
            return r2
    }

    @Override // androidx.compose.animation.AnimatedContentTransitionScope
    /* renamed from: slideOutOfContainer-mOhB8PU */
    public androidx.compose.animation.ExitTransition mo42slideOutOfContainermOhB8PU(int r2, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r3, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r4) {
            r1 = this;
            boolean r0 = r1.m60isLeftgWo6LJ4(r2)
            if (r0 == 0) goto L12
            androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideOutOfContainer$1 r2 = new androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideOutOfContainer$1
            r2.<init>(r1, r4)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.animation.ExitTransition r2 = androidx.compose.animation.EnterExitTransitionKt.slideOutHorizontally(r3, r2)
            goto L5a
        L12:
            boolean r0 = r1.m61isRightgWo6LJ4(r2)
            if (r0 == 0) goto L24
            androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideOutOfContainer$2 r2 = new androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideOutOfContainer$2
            r2.<init>(r1, r4)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.animation.ExitTransition r2 = androidx.compose.animation.EnterExitTransitionKt.slideOutHorizontally(r3, r2)
            goto L5a
        L24:
            androidx.compose.animation.AnimatedContentTransitionScope$SlideDirection$Companion r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Companion
            int r0 = r0.m55getUpDKzdypw()
            boolean r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.m46equalsimpl0(r2, r0)
            if (r0 == 0) goto L3c
            androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideOutOfContainer$3 r2 = new androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideOutOfContainer$3
            r2.<init>(r1, r4)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.animation.ExitTransition r2 = androidx.compose.animation.EnterExitTransitionKt.slideOutVertically(r3, r2)
            goto L5a
        L3c:
            androidx.compose.animation.AnimatedContentTransitionScope$SlideDirection$Companion r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Companion
            int r0 = r0.m50getDownDKzdypw()
            boolean r2 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.m46equalsimpl0(r2, r0)
            if (r2 == 0) goto L54
            androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideOutOfContainer$4 r2 = new androidx.compose.animation.AnimatedContentTransitionScopeImpl$slideOutOfContainer$4
            r2.<init>(r1, r4)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.animation.ExitTransition r2 = androidx.compose.animation.EnterExitTransitionKt.slideOutVertically(r3, r2)
            goto L5a
        L54:
            androidx.compose.animation.ExitTransition$Companion r2 = androidx.compose.animation.ExitTransition.Companion
            androidx.compose.animation.ExitTransition r2 = r2.getNone()
        L5a:
            return r2
    }

    @Override // androidx.compose.animation.AnimatedContentTransitionScope
    public androidx.compose.animation.ContentTransform using(androidx.compose.animation.ContentTransform r1, androidx.compose.animation.SizeTransform r2) {
            r0 = this;
            r1.setSizeTransform$animation_release(r2)
            return r1
    }
}
