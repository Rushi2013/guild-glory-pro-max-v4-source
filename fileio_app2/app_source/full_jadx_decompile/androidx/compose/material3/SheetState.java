package androidx.compose.material3;
/* compiled from: SheetDefaults.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 42\u00020\u0001:\u00014B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\"\u0010#\u001a\u00020$2\u0006\u0010!\u001a\u00020\u00072\b\b\u0002\u0010%\u001a\u00020\u001cH\u0080@¢\u0006\u0004\b&\u0010'J\u000e\u0010(\u001a\u00020$H\u0086@¢\u0006\u0002\u0010)J\u000e\u0010*\u001a\u00020$H\u0086@¢\u0006\u0002\u0010)J\u000e\u0010+\u001a\u00020$H\u0086@¢\u0006\u0002\u0010)J\u0006\u0010,\u001a\u00020\u001cJ\u0018\u0010-\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001cH\u0080@¢\u0006\u0004\b.\u0010/J\u000e\u00100\u001a\u00020$H\u0086@¢\u0006\u0002\u0010)J\u0018\u00101\u001a\u00020$2\u0006\u0010!\u001a\u00020\u0007H\u0080@¢\u0006\u0004\b2\u00103R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001c8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\n\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0011\u0010!\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0014¨\u00065"}, d2 = {"Landroidx/compose/material3/SheetState;", "", "skipPartiallyExpanded", "", "density", "Landroidx/compose/ui/unit/Density;", "initialValue", "Landroidx/compose/material3/SheetValue;", "confirmValueChange", "Lkotlin/Function1;", "skipHiddenState", "(ZLandroidx/compose/ui/unit/Density;Landroidx/compose/material3/SheetValue;Lkotlin/jvm/functions/Function1;Z)V", "anchoredDraggableState", "Landroidx/compose/material3/internal/AnchoredDraggableState;", "getAnchoredDraggableState$material3_release", "()Landroidx/compose/material3/internal/AnchoredDraggableState;", "setAnchoredDraggableState$material3_release", "(Landroidx/compose/material3/internal/AnchoredDraggableState;)V", "currentValue", "getCurrentValue", "()Landroidx/compose/material3/SheetValue;", "hasExpandedState", "getHasExpandedState", "()Z", "hasPartiallyExpandedState", "getHasPartiallyExpandedState", "isVisible", "offset", "", "getOffset$material3_release", "()Ljava/lang/Float;", "getSkipHiddenState$material3_release", "getSkipPartiallyExpanded$material3_release", "targetValue", "getTargetValue", "animateTo", "", "velocity", "animateTo$material3_release", "(Landroidx/compose/material3/SheetValue;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expand", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hide", "partialExpand", "requireOffset", "settle", "settle$material3_release", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "show", "snapTo", "snapTo$material3_release", "(Landroidx/compose/material3/SheetValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SheetState {
    public static final int $stable = 0;
    public static final androidx.compose.material3.SheetState.Companion Companion = null;
    private androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SheetValue> anchoredDraggableState;
    private final boolean skipHiddenState;
    private final boolean skipPartiallyExpanded;


    /* compiled from: SheetDefaults.kt */
    @kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J>\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b¨\u0006\u000e"}, d2 = {"Landroidx/compose/material3/SheetState$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material3/SheetState;", "Landroidx/compose/material3/SheetValue;", "skipPartiallyExpanded", "", "confirmValueChange", "Lkotlin/Function1;", "density", "Landroidx/compose/ui/unit/Density;", "skipHiddenState", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.material3.SheetState, androidx.compose.material3.SheetValue> Saver(boolean r3, kotlin.jvm.functions.Function1<? super androidx.compose.material3.SheetValue, java.lang.Boolean> r4, androidx.compose.ui.unit.Density r5, boolean r6) {
                r2 = this;
                androidx.compose.material3.SheetState$Companion$Saver$1 r0 = androidx.compose.material3.SheetState$Companion$Saver$1.INSTANCE
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                androidx.compose.material3.SheetState$Companion$Saver$2 r1 = new androidx.compose.material3.SheetState$Companion$Saver$2
                r1.<init>(r3, r5, r4, r6)
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                androidx.compose.runtime.saveable.Saver r3 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
                return r3
        }
    }

    static {
            androidx.compose.material3.SheetState$Companion r0 = new androidx.compose.material3.SheetState$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.SheetState.Companion = r0
            return
    }

    public SheetState(boolean r7, androidx.compose.ui.unit.Density r8, androidx.compose.material3.SheetValue r9, kotlin.jvm.functions.Function1<? super androidx.compose.material3.SheetValue, java.lang.Boolean> r10, boolean r11) {
            r6 = this;
            r6.<init>()
            r6.skipPartiallyExpanded = r7
            r6.skipHiddenState = r11
            if (r7 == 0) goto L1a
            androidx.compose.material3.SheetValue r7 = androidx.compose.material3.SheetValue.PartiallyExpanded
            if (r9 == r7) goto Le
            goto L1a
        Le:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true."
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L1a:
            if (r11 == 0) goto L2d
            androidx.compose.material3.SheetValue r7 = androidx.compose.material3.SheetValue.Hidden
            if (r9 == r7) goto L21
            goto L2d
        L21:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "The initial value must not be set to Hidden if skipHiddenState is set to true."
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L2d:
            androidx.compose.animation.core.AnimationSpec r4 = androidx.compose.material3.SheetDefaultsKt.access$getBottomSheetAnimationSpec$p()
            androidx.compose.material3.internal.AnchoredDraggableState r7 = new androidx.compose.material3.internal.AnchoredDraggableState
            androidx.compose.material3.SheetState$anchoredDraggableState$1 r11 = new androidx.compose.material3.SheetState$anchoredDraggableState$1
            r11.<init>(r8)
            r2 = r11
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.material3.SheetState$anchoredDraggableState$2 r11 = new androidx.compose.material3.SheetState$anchoredDraggableState$2
            r11.<init>(r8)
            r3 = r11
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r0 = r7
            r1 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            r6.anchoredDraggableState = r7
            return
    }

    public /* synthetic */ SheetState(boolean r7, androidx.compose.ui.unit.Density r8, androidx.compose.material3.SheetValue r9, kotlin.jvm.functions.Function1 r10, boolean r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            r6 = this;
            r13 = r12 & 4
            if (r13 == 0) goto L6
            androidx.compose.material3.SheetValue r9 = androidx.compose.material3.SheetValue.Hidden
        L6:
            r3 = r9
            r9 = r12 & 8
            if (r9 == 0) goto L10
            androidx.compose.material3.SheetState$1 r9 = androidx.compose.material3.SheetState.AnonymousClass1.INSTANCE
            r10 = r9
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
        L10:
            r4 = r10
            r9 = r12 & 16
            if (r9 == 0) goto L16
            r11 = 0
        L16:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ java.lang.Object animateTo$material3_release$default(androidx.compose.material3.SheetState r0, androidx.compose.material3.SheetValue r1, float r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto La
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SheetValue> r2 = r0.anchoredDraggableState
            float r2 = r2.getLastVelocity()
        La:
            java.lang.Object r0 = r0.animateTo$material3_release(r1, r2, r3)
            return r0
    }

    public final java.lang.Object animateTo$material3_release(androidx.compose.material3.SheetValue r2, float r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SheetValue> r0 = r1.anchoredDraggableState
            java.lang.Object r2 = androidx.compose.material3.internal.AnchoredDraggableKt.animateTo(r0, r2, r3, r4)
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto Ld
            return r2
        Ld:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    public final java.lang.Object expand(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r6 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SheetValue> r0 = r6.anchoredDraggableState
            androidx.compose.material3.SheetValue r1 = androidx.compose.material3.SheetValue.Expanded
            r4 = 2
            r5 = 0
            r2 = 0
            r3 = r7
            java.lang.Object r7 = androidx.compose.material3.internal.AnchoredDraggableKt.animateTo$default(r0, r1, r2, r3, r4, r5)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r7 != r0) goto L13
            return r7
        L13:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }

    public final androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SheetValue> getAnchoredDraggableState$material3_release() {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SheetValue> r0 = r1.anchoredDraggableState
            return r0
    }

    public final androidx.compose.material3.SheetValue getCurrentValue() {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SheetValue> r0 = r1.anchoredDraggableState
            java.lang.Object r0 = r0.getCurrentValue()
            androidx.compose.material3.SheetValue r0 = (androidx.compose.material3.SheetValue) r0
            return r0
    }

    public final boolean getHasExpandedState() {
            r2 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SheetValue> r0 = r2.anchoredDraggableState
            androidx.compose.material3.internal.DraggableAnchors r0 = r0.getAnchors()
            androidx.compose.material3.SheetValue r1 = androidx.compose.material3.SheetValue.Expanded
            boolean r0 = r0.hasAnchorFor(r1)
            return r0
    }

    public final boolean getHasPartiallyExpandedState() {
            r2 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SheetValue> r0 = r2.anchoredDraggableState
            androidx.compose.material3.internal.DraggableAnchors r0 = r0.getAnchors()
            androidx.compose.material3.SheetValue r1 = androidx.compose.material3.SheetValue.PartiallyExpanded
            boolean r0 = r0.hasAnchorFor(r1)
            return r0
    }

    public final java.lang.Float getOffset$material3_release() {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SheetValue> r0 = r1.anchoredDraggableState
            float r0 = r0.getOffset()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
    }

    public final boolean getSkipHiddenState$material3_release() {
            r1 = this;
            boolean r0 = r1.skipHiddenState
            return r0
    }

    public final boolean getSkipPartiallyExpanded$material3_release() {
            r1 = this;
            boolean r0 = r1.skipPartiallyExpanded
            return r0
    }

    public final androidx.compose.material3.SheetValue getTargetValue() {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SheetValue> r0 = r1.anchoredDraggableState
            java.lang.Object r0 = r0.getTargetValue()
            androidx.compose.material3.SheetValue r0 = (androidx.compose.material3.SheetValue) r0
            return r0
    }

    public final java.lang.Object hide(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r7 = this;
            boolean r0 = r7.skipHiddenState
            if (r0 != 0) goto L19
            androidx.compose.material3.SheetValue r2 = androidx.compose.material3.SheetValue.Hidden
            r5 = 2
            r6 = 0
            r3 = 0
            r1 = r7
            r4 = r8
            java.lang.Object r8 = animateTo$material3_release$default(r1, r2, r3, r4, r5, r6)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r0) goto L16
            return r8
        L16:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L19:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function."
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
    }

    public final boolean isVisible() {
            r2 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SheetValue> r0 = r2.anchoredDraggableState
            java.lang.Object r0 = r0.getCurrentValue()
            androidx.compose.material3.SheetValue r1 = androidx.compose.material3.SheetValue.Hidden
            if (r0 == r1) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            return r0
    }

    public final java.lang.Object partialExpand(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r7 = this;
            boolean r0 = r7.skipPartiallyExpanded
            if (r0 != 0) goto L19
            androidx.compose.material3.SheetValue r2 = androidx.compose.material3.SheetValue.PartiallyExpanded
            r5 = 2
            r6 = 0
            r3 = 0
            r1 = r7
            r4 = r8
            java.lang.Object r8 = animateTo$material3_release$default(r1, r2, r3, r4, r5, r6)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r0) goto L16
            return r8
        L16:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L19:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function."
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
    }

    public final float requireOffset() {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SheetValue> r0 = r1.anchoredDraggableState
            float r0 = r0.requireOffset()
            return r0
    }

    public final void setAnchoredDraggableState$material3_release(androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SheetValue> r1) {
            r0 = this;
            r0.anchoredDraggableState = r1
            return
    }

    public final java.lang.Object settle$material3_release(float r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SheetValue> r0 = r1.anchoredDraggableState
            java.lang.Object r2 = r0.settle(r2, r3)
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto Ld
            return r2
        Ld:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }

    public final java.lang.Object show(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r7 = this;
            boolean r0 = r7.getHasPartiallyExpandedState()
            if (r0 == 0) goto L9
            androidx.compose.material3.SheetValue r0 = androidx.compose.material3.SheetValue.PartiallyExpanded
            goto Lb
        L9:
            androidx.compose.material3.SheetValue r0 = androidx.compose.material3.SheetValue.Expanded
        Lb:
            r2 = r0
            r5 = 2
            r6 = 0
            r3 = 0
            r1 = r7
            r4 = r8
            java.lang.Object r8 = animateTo$material3_release$default(r1, r2, r3, r4, r5, r6)
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r8 != r0) goto L1c
            return r8
        L1c:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
    }

    public final java.lang.Object snapTo$material3_release(androidx.compose.material3.SheetValue r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SheetValue> r0 = r1.anchoredDraggableState
            java.lang.Object r2 = androidx.compose.material3.internal.AnchoredDraggableKt.snapTo(r0, r2, r3)
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto Ld
            return r2
        Ld:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }
}
