package androidx.compose.animation;
/* compiled from: AnimatedContent.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001#JO\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112#\b\u0002\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00150\u0014H&ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJO\u0010\u001b\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112#\b\u0002\u0010\u001c\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00150\u0014H&ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020 *\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H¦\u0004R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u00020\b*\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0001$ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006%À\u0006\u0001"}, d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScope;", "S", "Landroidx/compose/animation/core/Transition$Segment;", "contentAlignment", "Landroidx/compose/ui/Alignment;", "getContentAlignment", "()Landroidx/compose/ui/Alignment;", "KeepUntilTransitionsFinished", "Landroidx/compose/animation/ExitTransition;", "Landroidx/compose/animation/ExitTransition$Companion;", "getKeepUntilTransitionsFinished", "(Landroidx/compose/animation/ExitTransition$Companion;)Landroidx/compose/animation/ExitTransition;", "slideIntoContainer", "Landroidx/compose/animation/EnterTransition;", "towards", "Landroidx/compose/animation/AnimatedContentTransitionScope$SlideDirection;", "animationSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Landroidx/compose/ui/unit/IntOffset;", "initialOffset", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "offsetForFullSlide", "slideIntoContainer-mOhB8PU", "(ILandroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/EnterTransition;", "slideOutOfContainer", "targetOffset", "slideOutOfContainer-mOhB8PU", "(ILandroidx/compose/animation/core/FiniteAnimationSpec;Lkotlin/jvm/functions/Function1;)Landroidx/compose/animation/ExitTransition;", "using", "Landroidx/compose/animation/ContentTransform;", "sizeTransform", "Landroidx/compose/animation/SizeTransform;", "SlideDirection", "Landroidx/compose/animation/AnimatedContentTransitionScopeImpl;", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface AnimatedContentTransitionScope<S> extends androidx.compose.animation.core.Transition.Segment<S> {

    /* compiled from: AnimatedContent.kt */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScope$SlideDirection;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @kotlin.jvm.JvmInline
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class SlideDirection {
        public static final androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Companion Companion = null;
        private static final int Down = 0;
        private static final int End = 0;
        private static final int Left = 0;
        private static final int Right = 0;
        private static final int Start = 0;
        private static final int Up = 0;
        private final int value;

        /* compiled from: AnimatedContent.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000f\u0010\u0006R\u0019\u0010\u0010\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0011\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0012"}, d2 = {"Landroidx/compose/animation/AnimatedContentTransitionScope$SlideDirection$Companion;", "", "()V", "Down", "Landroidx/compose/animation/AnimatedContentTransitionScope$SlideDirection;", "getDown-DKzdypw", "()I", "I", "End", "getEnd-DKzdypw", "Left", "getLeft-DKzdypw", "Right", "getRight-DKzdypw", "Start", "getStart-DKzdypw", "Up", "getUp-DKzdypw", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

            /* renamed from: getDown-DKzdypw  reason: not valid java name */
            public final int m50getDownDKzdypw() {
                    r1 = this;
                    int r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.access$getDown$cp()
                    return r0
            }

            /* renamed from: getEnd-DKzdypw  reason: not valid java name */
            public final int m51getEndDKzdypw() {
                    r1 = this;
                    int r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.access$getEnd$cp()
                    return r0
            }

            /* renamed from: getLeft-DKzdypw  reason: not valid java name */
            public final int m52getLeftDKzdypw() {
                    r1 = this;
                    int r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.access$getLeft$cp()
                    return r0
            }

            /* renamed from: getRight-DKzdypw  reason: not valid java name */
            public final int m53getRightDKzdypw() {
                    r1 = this;
                    int r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.access$getRight$cp()
                    return r0
            }

            /* renamed from: getStart-DKzdypw  reason: not valid java name */
            public final int m54getStartDKzdypw() {
                    r1 = this;
                    int r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.access$getStart$cp()
                    return r0
            }

            /* renamed from: getUp-DKzdypw  reason: not valid java name */
            public final int m55getUpDKzdypw() {
                    r1 = this;
                    int r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.access$getUp$cp()
                    return r0
            }
        }

        static {
                androidx.compose.animation.AnimatedContentTransitionScope$SlideDirection$Companion r0 = new androidx.compose.animation.AnimatedContentTransitionScope$SlideDirection$Companion
                r1 = 0
                r0.<init>(r1)
                androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Companion = r0
                r0 = 0
                int r0 = m44constructorimpl(r0)
                androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Left = r0
                r0 = 1
                int r0 = m44constructorimpl(r0)
                androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Right = r0
                r0 = 2
                int r0 = m44constructorimpl(r0)
                androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Up = r0
                r0 = 3
                int r0 = m44constructorimpl(r0)
                androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Down = r0
                r0 = 4
                int r0 = m44constructorimpl(r0)
                androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Start = r0
                r0 = 5
                int r0 = m44constructorimpl(r0)
                androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.End = r0
                return
        }

        private /* synthetic */ SlideDirection(int r1) {
                r0 = this;
                r0.<init>()
                r0.value = r1
                return
        }

        public static final /* synthetic */ int access$getDown$cp() {
                int r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Down
                return r0
        }

        public static final /* synthetic */ int access$getEnd$cp() {
                int r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.End
                return r0
        }

        public static final /* synthetic */ int access$getLeft$cp() {
                int r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Left
                return r0
        }

        public static final /* synthetic */ int access$getRight$cp() {
                int r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Right
                return r0
        }

        public static final /* synthetic */ int access$getStart$cp() {
                int r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Start
                return r0
        }

        public static final /* synthetic */ int access$getUp$cp() {
                int r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Up
                return r0
        }

        /* renamed from: box-impl  reason: not valid java name */
        public static final /* synthetic */ androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection m43boximpl(int r1) {
                androidx.compose.animation.AnimatedContentTransitionScope$SlideDirection r0 = new androidx.compose.animation.AnimatedContentTransitionScope$SlideDirection
                r0.<init>(r1)
                return r0
        }

        /* renamed from: constructor-impl  reason: not valid java name */
        public static int m44constructorimpl(int r0) {
                return r0
        }

        /* renamed from: equals-impl  reason: not valid java name */
        public static boolean m45equalsimpl(int r2, java.lang.Object r3) {
                boolean r0 = r3 instanceof androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection
                r1 = 0
                if (r0 != 0) goto L6
                return r1
            L6:
                androidx.compose.animation.AnimatedContentTransitionScope$SlideDirection r3 = (androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection) r3
                int r3 = r3.m49unboximpl()
                if (r2 == r3) goto Lf
                return r1
            Lf:
                r2 = 1
                return r2
        }

        /* renamed from: equals-impl0  reason: not valid java name */
        public static final boolean m46equalsimpl0(int r0, int r1) {
                if (r0 != r1) goto L4
                r0 = 1
                goto L5
            L4:
                r0 = 0
            L5:
                return r0
        }

        /* renamed from: hashCode-impl  reason: not valid java name */
        public static int m47hashCodeimpl(int r0) {
                int r0 = java.lang.Integer.hashCode(r0)
                return r0
        }

        /* renamed from: toString-impl  reason: not valid java name */
        public static java.lang.String m48toStringimpl(int r1) {
                int r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Left
                boolean r0 = m46equalsimpl0(r1, r0)
                if (r0 == 0) goto Lb
                java.lang.String r1 = "Left"
                goto L44
            Lb:
                int r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Right
                boolean r0 = m46equalsimpl0(r1, r0)
                if (r0 == 0) goto L16
                java.lang.String r1 = "Right"
                goto L44
            L16:
                int r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Up
                boolean r0 = m46equalsimpl0(r1, r0)
                if (r0 == 0) goto L21
                java.lang.String r1 = "Up"
                goto L44
            L21:
                int r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Down
                boolean r0 = m46equalsimpl0(r1, r0)
                if (r0 == 0) goto L2c
                java.lang.String r1 = "Down"
                goto L44
            L2c:
                int r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.Start
                boolean r0 = m46equalsimpl0(r1, r0)
                if (r0 == 0) goto L37
                java.lang.String r1 = "Start"
                goto L44
            L37:
                int r0 = androidx.compose.animation.AnimatedContentTransitionScope.SlideDirection.End
                boolean r1 = m46equalsimpl0(r1, r0)
                if (r1 == 0) goto L42
                java.lang.String r1 = "End"
                goto L44
            L42:
                java.lang.String r1 = "Invalid"
            L44:
                return r1
        }

        public boolean equals(java.lang.Object r2) {
                r1 = this;
                int r0 = r1.value
                boolean r2 = m45equalsimpl(r0, r2)
                return r2
        }

        public int hashCode() {
                r1 = this;
                int r0 = r1.value
                int r0 = m47hashCodeimpl(r0)
                return r0
        }

        public java.lang.String toString() {
                r1 = this;
                int r0 = r1.value
                java.lang.String r0 = m48toStringimpl(r0)
                return r0
        }

        /* renamed from: unbox-impl  reason: not valid java name */
        public final /* synthetic */ int m49unboximpl() {
                r1 = this;
                int r0 = r1.value
                return r0
        }
    }

    /* renamed from: slideIntoContainer-mOhB8PU$default  reason: not valid java name */
    static /* synthetic */ androidx.compose.animation.EnterTransition m39slideIntoContainermOhB8PU$default(androidx.compose.animation.AnimatedContentTransitionScope r2, int r3, androidx.compose.animation.core.FiniteAnimationSpec r4, kotlin.jvm.functions.Function1 r5, int r6, java.lang.Object r7) {
            if (r7 != 0) goto L26
            r7 = r6 & 2
            if (r7 == 0) goto L19
            androidx.compose.ui.unit.IntOffset$Companion r4 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r4)
            androidx.compose.ui.unit.IntOffset r4 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r0)
            r7 = 3
            r0 = 0
            r1 = 0
            androidx.compose.animation.core.SpringSpec r4 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r1, r4, r7, r0)
            androidx.compose.animation.core.FiniteAnimationSpec r4 = (androidx.compose.animation.core.FiniteAnimationSpec) r4
        L19:
            r6 = r6 & 4
            if (r6 == 0) goto L21
            androidx.compose.animation.AnimatedContentTransitionScope$slideIntoContainer$1 r5 = androidx.compose.animation.AnimatedContentTransitionScope$slideIntoContainer$1.INSTANCE
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
        L21:
            androidx.compose.animation.EnterTransition r2 = r2.mo41slideIntoContainermOhB8PU(r3, r4, r5)
            return r2
        L26:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r3 = "Super calls with default arguments not supported in this target, function: slideIntoContainer-mOhB8PU"
            r2.<init>(r3)
            throw r2
    }

    /* renamed from: slideOutOfContainer-mOhB8PU$default  reason: not valid java name */
    static /* synthetic */ androidx.compose.animation.ExitTransition m40slideOutOfContainermOhB8PU$default(androidx.compose.animation.AnimatedContentTransitionScope r2, int r3, androidx.compose.animation.core.FiniteAnimationSpec r4, kotlin.jvm.functions.Function1 r5, int r6, java.lang.Object r7) {
            if (r7 != 0) goto L26
            r7 = r6 & 2
            if (r7 == 0) goto L19
            androidx.compose.ui.unit.IntOffset$Companion r4 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = androidx.compose.animation.core.VisibilityThresholdsKt.getVisibilityThreshold(r4)
            androidx.compose.ui.unit.IntOffset r4 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r0)
            r7 = 3
            r0 = 0
            r1 = 0
            androidx.compose.animation.core.SpringSpec r4 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r1, r1, r4, r7, r0)
            androidx.compose.animation.core.FiniteAnimationSpec r4 = (androidx.compose.animation.core.FiniteAnimationSpec) r4
        L19:
            r6 = r6 & 4
            if (r6 == 0) goto L21
            androidx.compose.animation.AnimatedContentTransitionScope$slideOutOfContainer$1 r5 = androidx.compose.animation.AnimatedContentTransitionScope$slideOutOfContainer$1.INSTANCE
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
        L21:
            androidx.compose.animation.ExitTransition r2 = r2.mo42slideOutOfContainermOhB8PU(r3, r4, r5)
            return r2
        L26:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r3 = "Super calls with default arguments not supported in this target, function: slideOutOfContainer-mOhB8PU"
            r2.<init>(r3)
            throw r2
    }

    androidx.compose.ui.Alignment getContentAlignment();

    default androidx.compose.animation.ExitTransition getKeepUntilTransitionsFinished(androidx.compose.animation.ExitTransition.Companion r1) {
            r0 = this;
            androidx.compose.animation.ExitTransition r1 = r1.getKeepUntilTransitionsFinished$animation_release()
            return r1
    }

    /* renamed from: slideIntoContainer-mOhB8PU  reason: not valid java name */
    androidx.compose.animation.EnterTransition mo41slideIntoContainermOhB8PU(int r1, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r2, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r3);

    /* renamed from: slideOutOfContainer-mOhB8PU  reason: not valid java name */
    androidx.compose.animation.ExitTransition mo42slideOutOfContainermOhB8PU(int r1, androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntOffset> r2, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Integer> r3);

    androidx.compose.animation.ContentTransform using(androidx.compose.animation.ContentTransform r1, androidx.compose.animation.SizeTransform r2);
}
