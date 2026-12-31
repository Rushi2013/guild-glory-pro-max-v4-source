package androidx.compose.animation;
/* compiled from: AnimatedVisibility.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J*\u0010\u0007\u001a\u00020\b*\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0016R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Landroidx/compose/animation/AnimatedVisibilityScope;", "", "transition", "Landroidx/compose/animation/core/Transition;", "Landroidx/compose/animation/EnterExitState;", "getTransition", "()Landroidx/compose/animation/core/Transition;", "animateEnterExit", "Landroidx/compose/ui/Modifier;", "enter", "Landroidx/compose/animation/EnterTransition;", "exit", "Landroidx/compose/animation/ExitTransition;", "label", "", "animation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface AnimatedVisibilityScope {

    /* compiled from: AnimatedVisibility.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static androidx.compose.ui.Modifier animateEnterExit(androidx.compose.animation.AnimatedVisibilityScope r0, androidx.compose.ui.Modifier r1, androidx.compose.animation.EnterTransition r2, androidx.compose.animation.ExitTransition r3, java.lang.String r4) {
                androidx.compose.ui.Modifier r0 = androidx.compose.animation.AnimatedVisibilityScope.access$animateEnterExit$jd(r0, r1, r2, r3, r4)
                return r0
        }

        public static /* synthetic */ androidx.compose.ui.Modifier animateEnterExit$default(androidx.compose.animation.AnimatedVisibilityScope r0, androidx.compose.ui.Modifier r1, androidx.compose.animation.EnterTransition r2, androidx.compose.animation.ExitTransition r3, java.lang.String r4, int r5, java.lang.Object r6) {
                androidx.compose.ui.Modifier r0 = androidx.compose.animation.AnimatedVisibilityScope.animateEnterExit$default(r0, r1, r2, r3, r4, r5, r6)
                return r0
        }
    }

    static /* synthetic */ androidx.compose.ui.Modifier access$animateEnterExit$jd(androidx.compose.animation.AnimatedVisibilityScope r0, androidx.compose.ui.Modifier r1, androidx.compose.animation.EnterTransition r2, androidx.compose.animation.ExitTransition r3, java.lang.String r4) {
            androidx.compose.ui.Modifier r0 = super.animateEnterExit(r1, r2, r3, r4)
            return r0
    }

    static /* synthetic */ androidx.compose.ui.Modifier animateEnterExit$default(androidx.compose.animation.AnimatedVisibilityScope r3, androidx.compose.ui.Modifier r4, androidx.compose.animation.EnterTransition r5, androidx.compose.animation.ExitTransition r6, java.lang.String r7, int r8, java.lang.Object r9) {
            if (r9 != 0) goto L20
            r9 = r8 & 1
            r0 = 3
            r1 = 0
            r2 = 0
            if (r9 == 0) goto Ld
            androidx.compose.animation.EnterTransition r5 = androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(r2, r1, r0, r2)
        Ld:
            r9 = r8 & 2
            if (r9 == 0) goto L15
            androidx.compose.animation.ExitTransition r6 = androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(r2, r1, r0, r2)
        L15:
            r8 = r8 & 4
            if (r8 == 0) goto L1b
            java.lang.String r7 = "animateEnterExit"
        L1b:
            androidx.compose.ui.Modifier r3 = r3.animateEnterExit(r4, r5, r6, r7)
            return r3
        L20:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            java.lang.String r4 = "Super calls with default arguments not supported in this target, function: animateEnterExit"
            r3.<init>(r4)
            throw r3
    }

    default androidx.compose.ui.Modifier animateEnterExit(androidx.compose.ui.Modifier r3, androidx.compose.animation.EnterTransition r4, androidx.compose.animation.ExitTransition r5, java.lang.String r6) {
            r2 = this;
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto Le
            androidx.compose.animation.AnimatedVisibilityScope$animateEnterExit$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.animation.AnimatedVisibilityScope$animateEnterExit$$inlined$debugInspectorInfo$1
            r0.<init>(r4, r5, r6)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L12
        Le:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L12:
            androidx.compose.animation.AnimatedVisibilityScope$animateEnterExit$2 r1 = new androidx.compose.animation.AnimatedVisibilityScope$animateEnterExit$2
            r1.<init>(r2, r4, r5, r6)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.ComposedModifierKt.composed(r3, r0, r1)
            return r3
    }

    androidx.compose.animation.core.Transition<androidx.compose.animation.EnterExitState> getTransition();
}
