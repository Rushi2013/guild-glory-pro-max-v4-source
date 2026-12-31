package androidx.compose.material3;
/* compiled from: NavigationDrawer.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 82\u00020\u0001:\u00018B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J$\u0010(\u001a\u00020)2\u0006\u0010&\u001a\u00020\u00032\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0+H\u0087@¢\u0006\u0002\u0010,J0\u0010(\u001a\u00020)2\u0006\u0010&\u001a\u00020\u00032\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020\r0+2\b\b\u0002\u0010.\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010/J\u000e\u00100\u001a\u00020)H\u0086@¢\u0006\u0002\u00101J\u000e\u00102\u001a\u00020)H\u0086@¢\u0006\u0002\u00101J\b\u00103\u001a\u00020\u0014H\u0002J\r\u00104\u001a\u00020\rH\u0000¢\u0006\u0002\b5J\u0016\u00106\u001a\u00020)2\u0006\u0010&\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u00107R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R/\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u00148@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001c\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u001f\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u001dR\"\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0!8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b'\u0010\u0012¨\u00069"}, d2 = {"Landroidx/compose/material3/DrawerState;", "", "initialValue", "Landroidx/compose/material3/DrawerValue;", "confirmStateChange", "Lkotlin/Function1;", "", "(Landroidx/compose/material3/DrawerValue;Lkotlin/jvm/functions/Function1;)V", "anchoredDraggableState", "Landroidx/compose/material3/internal/AnchoredDraggableState;", "getAnchoredDraggableState$material3_release", "()Landroidx/compose/material3/internal/AnchoredDraggableState;", "currentOffset", "", "getCurrentOffset", "()F", "currentValue", "getCurrentValue", "()Landroidx/compose/material3/DrawerValue;", "<set-?>", "Landroidx/compose/ui/unit/Density;", "density", "getDensity$material3_release", "()Landroidx/compose/ui/unit/Density;", "setDensity$material3_release", "(Landroidx/compose/ui/unit/Density;)V", "density$delegate", "Landroidx/compose/runtime/MutableState;", "isAnimationRunning", "()Z", "isClosed", "isOpen", "offset", "Landroidx/compose/runtime/State;", "getOffset$annotations", "()V", "getOffset", "()Landroidx/compose/runtime/State;", "targetValue", "getTargetValue", "animateTo", "", "anim", "Landroidx/compose/animation/core/AnimationSpec;", "(Landroidx/compose/material3/DrawerValue;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animationSpec", "velocity", "(Landroidx/compose/material3/DrawerValue;Landroidx/compose/animation/core/AnimationSpec;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "open", "requireDensity", "requireOffset", "requireOffset$material3_release", "snapTo", "(Landroidx/compose/material3/DrawerValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DrawerState {
    public static final int $stable = 0;
    public static final androidx.compose.material3.DrawerState.Companion Companion = null;
    private final androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.DrawerValue> anchoredDraggableState;
    private final androidx.compose.runtime.MutableState density$delegate;
    private final androidx.compose.runtime.State<java.lang.Float> offset;


    /* compiled from: NavigationDrawer.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b¨\u0006\n"}, d2 = {"Landroidx/compose/material3/DrawerState$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material3/DrawerState;", "Landroidx/compose/material3/DrawerValue;", "confirmStateChange", "Lkotlin/Function1;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.material3.DrawerState, androidx.compose.material3.DrawerValue> Saver(kotlin.jvm.functions.Function1<? super androidx.compose.material3.DrawerValue, java.lang.Boolean> r3) {
                r2 = this;
                androidx.compose.material3.DrawerState$Companion$Saver$1 r0 = androidx.compose.material3.DrawerState$Companion$Saver$1.INSTANCE
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                androidx.compose.material3.DrawerState$Companion$Saver$2 r1 = new androidx.compose.material3.DrawerState$Companion$Saver$2
                r1.<init>(r3)
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                androidx.compose.runtime.saveable.Saver r3 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
                return r3
        }
    }

    static {
            androidx.compose.material3.DrawerState$Companion r0 = new androidx.compose.material3.DrawerState$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.DrawerState.Companion = r0
            return
    }

    public DrawerState(androidx.compose.material3.DrawerValue r9, kotlin.jvm.functions.Function1<? super androidx.compose.material3.DrawerValue, java.lang.Boolean> r10) {
            r8 = this;
            r8.<init>()
            androidx.compose.animation.core.TweenSpec r0 = androidx.compose.material3.NavigationDrawerKt.access$getAnimationSpec$p()
            androidx.compose.material3.internal.AnchoredDraggableState r7 = new androidx.compose.material3.internal.AnchoredDraggableState
            androidx.compose.material3.DrawerState$anchoredDraggableState$1 r1 = androidx.compose.material3.DrawerState$anchoredDraggableState$1.INSTANCE
            r3 = r1
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.material3.DrawerState$anchoredDraggableState$2 r1 = new androidx.compose.material3.DrawerState$anchoredDraggableState$2
            r1.<init>(r8)
            r4 = r1
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r5 = r0
            androidx.compose.animation.core.AnimationSpec r5 = (androidx.compose.animation.core.AnimationSpec) r5
            r1 = r7
            r2 = r9
            r6 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            r8.anchoredDraggableState = r7
            androidx.compose.material3.DrawerState$offset$1 r9 = new androidx.compose.material3.DrawerState$offset$1
            r9.<init>(r8)
            androidx.compose.runtime.State r9 = (androidx.compose.runtime.State) r9
            r8.offset = r9
            r9 = 0
            r10 = 2
            androidx.compose.runtime.MutableState r9 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r9, r9, r10, r9)
            r8.density$delegate = r9
            return
    }

    public /* synthetic */ DrawerState(androidx.compose.material3.DrawerValue r1, kotlin.jvm.functions.Function1 r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L8
            androidx.compose.material3.DrawerState$1 r2 = androidx.compose.material3.DrawerState.AnonymousClass1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
        L8:
            r0.<init>(r1, r2)
            return
    }

    public static final /* synthetic */ java.lang.Object access$animateTo(androidx.compose.material3.DrawerState r0, androidx.compose.material3.DrawerValue r1, androidx.compose.animation.core.AnimationSpec r2, float r3, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = r0.animateTo(r1, r2, r3, r4)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.unit.Density access$requireDensity(androidx.compose.material3.DrawerState r0) {
            androidx.compose.ui.unit.Density r0 = r0.requireDensity()
            return r0
    }

    private final java.lang.Object animateTo(androidx.compose.material3.DrawerValue r8, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r9, float r10, kotlin.coroutines.Continuation<? super kotlin.Unit> r11) {
            r7 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.DrawerValue> r0 = r7.anchoredDraggableState
            androidx.compose.material3.DrawerState$animateTo$3 r1 = new androidx.compose.material3.DrawerState$animateTo$3
            r2 = 0
            r1.<init>(r7, r10, r9, r2)
            r3 = r1
            kotlin.jvm.functions.Function4 r3 = (kotlin.jvm.functions.Function4) r3
            r5 = 2
            r6 = 0
            r1 = r8
            r4 = r11
            java.lang.Object r8 = androidx.compose.material3.internal.AnchoredDraggableState.anchoredDrag$default(r0, r1, r2, r3, r4, r5, r6)
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r9) goto L1a
            return r8
        L1a:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    static /* synthetic */ java.lang.Object animateTo$default(androidx.compose.material3.DrawerState r0, androidx.compose.material3.DrawerValue r1, androidx.compose.animation.core.AnimationSpec r2, float r3, kotlin.coroutines.Continuation r4, int r5, java.lang.Object r6) {
            r6 = r5 & 2
            if (r6 == 0) goto La
            androidx.compose.animation.core.TweenSpec r2 = androidx.compose.material3.NavigationDrawerKt.access$getAnimationSpec$p()
            androidx.compose.animation.core.AnimationSpec r2 = (androidx.compose.animation.core.AnimationSpec) r2
        La:
            r5 = r5 & 4
            if (r5 == 0) goto L14
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.DrawerValue> r3 = r0.anchoredDraggableState
            float r3 = r3.getLastVelocity()
        L14:
            java.lang.Object r0 = r0.animateTo(r1, r2, r3, r4)
            return r0
    }

    @kotlin.Deprecated(message = "Please access the offset through currentOffset, which returns the value directly instead of wrapping it in a state object.", replaceWith = @kotlin.ReplaceWith(expression = "currentOffset", imports = {}))
    public static /* synthetic */ void getOffset$annotations() {
            return
    }

    private final androidx.compose.ui.unit.Density requireDensity() {
            r2 = this;
            androidx.compose.ui.unit.Density r0 = r2.getDensity$material3_release()
            if (r0 == 0) goto L7
            return r0
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "The density on DrawerState ("
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r1 = ") was not set. Did you use DrawerState with the ModalNavigationDrawer or DismissibleNavigationDrawer composables?"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
    }

    @kotlin.Deprecated(message = "This method has been replaced by the open and close methods. The animation spec is now an implementation detail of ModalDrawer.")
    public final java.lang.Object animateTo(androidx.compose.material3.DrawerValue r8, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
            r7 = this;
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r4 = r10
            java.lang.Object r8 = animateTo$default(r0, r1, r2, r3, r4, r5, r6)
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r9) goto L12
            return r8
        L12:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    public final java.lang.Object close(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r7 = this;
            androidx.compose.material3.DrawerValue r1 = androidx.compose.material3.DrawerValue.Closed
            r5 = 6
            r6 = 0
            r2 = 0
            r3 = 0
            r0 = r7
            r4 = r8
            java.lang.Object r8 = animateTo$default(r0, r1, r2, r3, r4, r5, r6)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r0) goto L13
            return r8
        L13:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    public final androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.DrawerValue> getAnchoredDraggableState$material3_release() {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.DrawerValue> r0 = r1.anchoredDraggableState
            return r0
    }

    public final float getCurrentOffset() {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.DrawerValue> r0 = r1.anchoredDraggableState
            float r0 = r0.getOffset()
            return r0
    }

    public final androidx.compose.material3.DrawerValue getCurrentValue() {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.DrawerValue> r0 = r1.anchoredDraggableState
            java.lang.Object r0 = r0.getCurrentValue()
            androidx.compose.material3.DrawerValue r0 = (androidx.compose.material3.DrawerValue) r0
            return r0
    }

    public final androidx.compose.ui.unit.Density getDensity$material3_release() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.density$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.unit.Density r0 = (androidx.compose.ui.unit.Density) r0
            return r0
    }

    public final androidx.compose.runtime.State<java.lang.Float> getOffset() {
            r1 = this;
            androidx.compose.runtime.State<java.lang.Float> r0 = r1.offset
            return r0
    }

    public final androidx.compose.material3.DrawerValue getTargetValue() {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.DrawerValue> r0 = r1.anchoredDraggableState
            java.lang.Object r0 = r0.getTargetValue()
            androidx.compose.material3.DrawerValue r0 = (androidx.compose.material3.DrawerValue) r0
            return r0
    }

    public final boolean isAnimationRunning() {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.DrawerValue> r0 = r1.anchoredDraggableState
            boolean r0 = r0.isAnimationRunning()
            return r0
    }

    public final boolean isClosed() {
            r2 = this;
            androidx.compose.material3.DrawerValue r0 = r2.getCurrentValue()
            androidx.compose.material3.DrawerValue r1 = androidx.compose.material3.DrawerValue.Closed
            if (r0 != r1) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            return r0
    }

    public final boolean isOpen() {
            r2 = this;
            androidx.compose.material3.DrawerValue r0 = r2.getCurrentValue()
            androidx.compose.material3.DrawerValue r1 = androidx.compose.material3.DrawerValue.Open
            if (r0 != r1) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            return r0
    }

    public final java.lang.Object open(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r7 = this;
            androidx.compose.material3.DrawerValue r1 = androidx.compose.material3.DrawerValue.Open
            r5 = 6
            r6 = 0
            r2 = 0
            r3 = 0
            r0 = r7
            r4 = r8
            java.lang.Object r8 = animateTo$default(r0, r1, r2, r3, r4, r5, r6)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r0) goto L13
            return r8
        L13:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    public final float requireOffset$material3_release() {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.DrawerValue> r0 = r1.anchoredDraggableState
            float r0 = r0.requireOffset()
            return r0
    }

    public final void setDensity$material3_release(androidx.compose.ui.unit.Density r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.density$delegate
            r0.setValue(r2)
            return
    }

    public final java.lang.Object snapTo(androidx.compose.material3.DrawerValue r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.DrawerValue> r0 = r1.anchoredDraggableState
            java.lang.Object r2 = androidx.compose.material3.internal.AnchoredDraggableKt.snapTo(r0, r2, r3)
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto Ld
            return r2
        Ld:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }
}
