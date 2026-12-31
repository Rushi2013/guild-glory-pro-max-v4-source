package androidx.compose.material3;
/* compiled from: AppBar.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/compose/material3/ExitUntilCollapsedScrollBehavior;", "Landroidx/compose/material3/TopAppBarScrollBehavior;", "state", "Landroidx/compose/material3/TopAppBarState;", "snapAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "flingAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "canScroll", "Lkotlin/Function0;", "", "(Landroidx/compose/material3/TopAppBarState;Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/animation/core/DecayAnimationSpec;Lkotlin/jvm/functions/Function0;)V", "getCanScroll", "()Lkotlin/jvm/functions/Function0;", "getFlingAnimationSpec", "()Landroidx/compose/animation/core/DecayAnimationSpec;", "isPinned", "()Z", "nestedScrollConnection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "getNestedScrollConnection", "()Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "setNestedScrollConnection", "(Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;)V", "getSnapAnimationSpec", "()Landroidx/compose/animation/core/AnimationSpec;", "getState", "()Landroidx/compose/material3/TopAppBarState;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class ExitUntilCollapsedScrollBehavior implements androidx.compose.material3.TopAppBarScrollBehavior {
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> canScroll;
    private final androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> flingAnimationSpec;
    private final boolean isPinned;
    private androidx.compose.ui.input.nestedscroll.NestedScrollConnection nestedScrollConnection;
    private final androidx.compose.animation.core.AnimationSpec<java.lang.Float> snapAnimationSpec;
    private final androidx.compose.material3.TopAppBarState state;


    public ExitUntilCollapsedScrollBehavior(androidx.compose.material3.TopAppBarState r1, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r2, androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.snapAnimationSpec = r2
            r0.flingAnimationSpec = r3
            r0.canScroll = r4
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1 r1 = new androidx.compose.material3.ExitUntilCollapsedScrollBehavior$nestedScrollConnection$1
            r1.<init>(r0)
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r1 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) r1
            r0.nestedScrollConnection = r1
            return
    }

    public /* synthetic */ ExitUntilCollapsedScrollBehavior(androidx.compose.material3.TopAppBarState r1, androidx.compose.animation.core.AnimationSpec r2, androidx.compose.animation.core.DecayAnimationSpec r3, kotlin.jvm.functions.Function0 r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r5 = r5 & 8
            if (r5 == 0) goto L8
            androidx.compose.material3.ExitUntilCollapsedScrollBehavior$1 r4 = androidx.compose.material3.ExitUntilCollapsedScrollBehavior.AnonymousClass1.INSTANCE
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
        L8:
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public final kotlin.jvm.functions.Function0<java.lang.Boolean> getCanScroll() {
            r1 = this;
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r1.canScroll
            return r0
    }

    @Override // androidx.compose.material3.TopAppBarScrollBehavior
    public androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> getFlingAnimationSpec() {
            r1 = this;
            androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r0 = r1.flingAnimationSpec
            return r0
    }

    @Override // androidx.compose.material3.TopAppBarScrollBehavior
    public androidx.compose.ui.input.nestedscroll.NestedScrollConnection getNestedScrollConnection() {
            r1 = this;
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r0 = r1.nestedScrollConnection
            return r0
    }

    @Override // androidx.compose.material3.TopAppBarScrollBehavior
    public androidx.compose.animation.core.AnimationSpec<java.lang.Float> getSnapAnimationSpec() {
            r1 = this;
            androidx.compose.animation.core.AnimationSpec<java.lang.Float> r0 = r1.snapAnimationSpec
            return r0
    }

    @Override // androidx.compose.material3.TopAppBarScrollBehavior
    public androidx.compose.material3.TopAppBarState getState() {
            r1 = this;
            androidx.compose.material3.TopAppBarState r0 = r1.state
            return r0
    }

    @Override // androidx.compose.material3.TopAppBarScrollBehavior
    public boolean isPinned() {
            r1 = this;
            boolean r0 = r1.isPinned
            return r0
    }

    public void setNestedScrollConnection(androidx.compose.ui.input.nestedscroll.NestedScrollConnection r1) {
            r0 = this;
            r0.nestedScrollConnection = r1
            return
    }
}
