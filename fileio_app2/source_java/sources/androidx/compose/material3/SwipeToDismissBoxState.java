package androidx.compose.material3;
/* compiled from: SwipeToDismissBox.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)BN\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007\u0012!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0002\u0010\u000eJ\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010$J\u0006\u0010%\u001a\u00020\nJ\u000e\u0010&\u001a\u00020\"H\u0086@¢\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u0003H\u0086@¢\u0006\u0002\u0010$R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b \u0010\u0015¨\u0006*"}, d2 = {"Landroidx/compose/material3/SwipeToDismissBoxState;", "", "initialValue", "Landroidx/compose/material3/SwipeToDismissBoxValue;", "density", "Landroidx/compose/ui/unit/Density;", "confirmValueChange", "Lkotlin/Function1;", "", "positionalThreshold", "", "Lkotlin/ParameterName;", "name", "totalDistance", "(Landroidx/compose/material3/SwipeToDismissBoxValue;Landroidx/compose/ui/unit/Density;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "anchoredDraggableState", "Landroidx/compose/material3/internal/AnchoredDraggableState;", "getAnchoredDraggableState$material3_release", "()Landroidx/compose/material3/internal/AnchoredDraggableState;", "currentValue", "getCurrentValue", "()Landroidx/compose/material3/SwipeToDismissBoxValue;", "getDensity$material3_release", "()Landroidx/compose/ui/unit/Density;", "dismissDirection", "getDismissDirection", "offset", "getOffset$material3_release", "()F", "progress", "getProgress", "targetValue", "getTargetValue", "dismiss", "", "direction", "(Landroidx/compose/material3/SwipeToDismissBoxValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requireOffset", "reset", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "snapTo", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SwipeToDismissBoxState {
    public static final int $stable = 0;
    public static final androidx.compose.material3.SwipeToDismissBoxState.Companion Companion = null;
    private final androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SwipeToDismissBoxValue> anchoredDraggableState;
    private final androidx.compose.ui.unit.Density density;


    /* compiled from: SwipeToDismissBox.kt */
    @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JQ\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b2!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010\u000f\u001a\u00020\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/material3/SwipeToDismissBoxState$Companion;", "", "()V", "Saver", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/material3/SwipeToDismissBoxState;", "Landroidx/compose/material3/SwipeToDismissBoxValue;", "confirmValueChange", "Lkotlin/Function1;", "", "positionalThreshold", "", "Lkotlin/ParameterName;", "name", "totalDistance", "density", "Landroidx/compose/ui/unit/Density;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.runtime.saveable.Saver<androidx.compose.material3.SwipeToDismissBoxState, androidx.compose.material3.SwipeToDismissBoxValue> Saver(kotlin.jvm.functions.Function1<? super androidx.compose.material3.SwipeToDismissBoxValue, java.lang.Boolean> r3, kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Float> r4, androidx.compose.ui.unit.Density r5) {
                r2 = this;
                androidx.compose.material3.SwipeToDismissBoxState$Companion$Saver$1 r0 = androidx.compose.material3.SwipeToDismissBoxState$Companion$Saver$1.INSTANCE
                kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
                androidx.compose.material3.SwipeToDismissBoxState$Companion$Saver$2 r1 = new androidx.compose.material3.SwipeToDismissBoxState$Companion$Saver$2
                r1.<init>(r5, r3, r4)
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                androidx.compose.runtime.saveable.Saver r3 = androidx.compose.runtime.saveable.SaverKt.Saver(r0, r1)
                return r3
        }
    }

    static {
            androidx.compose.material3.SwipeToDismissBoxState$Companion r0 = new androidx.compose.material3.SwipeToDismissBoxState$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.SwipeToDismissBoxState.Companion = r0
            return
    }

    public SwipeToDismissBoxState(androidx.compose.material3.SwipeToDismissBoxValue r8, androidx.compose.ui.unit.Density r9, kotlin.jvm.functions.Function1<? super androidx.compose.material3.SwipeToDismissBoxValue, java.lang.Boolean> r10, kotlin.jvm.functions.Function1<? super java.lang.Float, java.lang.Float> r11) {
            r7 = this;
            r7.<init>()
            r7.density = r9
            androidx.compose.material3.internal.AnchoredDraggableDefaults r9 = androidx.compose.material3.internal.AnchoredDraggableDefaults.INSTANCE
            androidx.compose.animation.core.SpringSpec r9 = r9.getAnimationSpec()
            androidx.compose.material3.internal.AnchoredDraggableState r6 = new androidx.compose.material3.internal.AnchoredDraggableState
            androidx.compose.material3.SwipeToDismissBoxState$anchoredDraggableState$1 r0 = new androidx.compose.material3.SwipeToDismissBoxState$anchoredDraggableState$1
            r0.<init>(r7)
            r3 = r0
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r4 = r9
            androidx.compose.animation.core.AnimationSpec r4 = (androidx.compose.animation.core.AnimationSpec) r4
            r0 = r6
            r1 = r8
            r2 = r11
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            r7.anchoredDraggableState = r6
            return
    }

    public /* synthetic */ SwipeToDismissBoxState(androidx.compose.material3.SwipeToDismissBoxValue r1, androidx.compose.ui.unit.Density r2, kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function1 r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r5 = r5 & 4
            if (r5 == 0) goto L8
            androidx.compose.material3.SwipeToDismissBoxState$1 r3 = androidx.compose.material3.SwipeToDismissBoxState.AnonymousClass1.INSTANCE
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
        L8:
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public final java.lang.Object dismiss(androidx.compose.material3.SwipeToDismissBoxValue r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
            r6 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SwipeToDismissBoxValue> r0 = r6.anchoredDraggableState
            r4 = 2
            r5 = 0
            r2 = 0
            r1 = r7
            r3 = r8
            java.lang.Object r7 = androidx.compose.material3.internal.AnchoredDraggableKt.animateTo$default(r0, r1, r2, r3, r4, r5)
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r7 != r8) goto L12
            return r7
        L12:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
    }

    public final androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SwipeToDismissBoxValue> getAnchoredDraggableState$material3_release() {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SwipeToDismissBoxValue> r0 = r1.anchoredDraggableState
            return r0
    }

    public final androidx.compose.material3.SwipeToDismissBoxValue getCurrentValue() {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SwipeToDismissBoxValue> r0 = r1.anchoredDraggableState
            java.lang.Object r0 = r0.getCurrentValue()
            androidx.compose.material3.SwipeToDismissBoxValue r0 = (androidx.compose.material3.SwipeToDismissBoxValue) r0
            return r0
    }

    public final androidx.compose.ui.unit.Density getDensity$material3_release() {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = r1.density
            return r0
    }

    public final androidx.compose.material3.SwipeToDismissBoxValue getDismissDirection() {
            r2 = this;
            float r0 = r2.getOffset$material3_release()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto La
            goto L14
        La:
            float r0 = r2.getOffset$material3_release()
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 == 0) goto L17
        L14:
            androidx.compose.material3.SwipeToDismissBoxValue r0 = androidx.compose.material3.SwipeToDismissBoxValue.Settled
            goto L24
        L17:
            float r0 = r2.getOffset$material3_release()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L22
            androidx.compose.material3.SwipeToDismissBoxValue r0 = androidx.compose.material3.SwipeToDismissBoxValue.StartToEnd
            goto L24
        L22:
            androidx.compose.material3.SwipeToDismissBoxValue r0 = androidx.compose.material3.SwipeToDismissBoxValue.EndToStart
        L24:
            return r0
    }

    public final float getOffset$material3_release() {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SwipeToDismissBoxValue> r0 = r1.anchoredDraggableState
            float r0 = r0.getOffset()
            return r0
    }

    public final float getProgress() {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SwipeToDismissBoxValue> r0 = r1.anchoredDraggableState
            float r0 = r0.getProgress()
            return r0
    }

    public final androidx.compose.material3.SwipeToDismissBoxValue getTargetValue() {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SwipeToDismissBoxValue> r0 = r1.anchoredDraggableState
            java.lang.Object r0 = r0.getTargetValue()
            androidx.compose.material3.SwipeToDismissBoxValue r0 = (androidx.compose.material3.SwipeToDismissBoxValue) r0
            return r0
    }

    public final float requireOffset() {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SwipeToDismissBoxValue> r0 = r1.anchoredDraggableState
            float r0 = r0.requireOffset()
            return r0
    }

    public final java.lang.Object reset(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            r6 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SwipeToDismissBoxValue> r0 = r6.anchoredDraggableState
            androidx.compose.material3.SwipeToDismissBoxValue r1 = androidx.compose.material3.SwipeToDismissBoxValue.Settled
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

    public final java.lang.Object snapTo(androidx.compose.material3.SwipeToDismissBoxValue r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r1 = this;
            androidx.compose.material3.internal.AnchoredDraggableState<androidx.compose.material3.SwipeToDismissBoxValue> r0 = r1.anchoredDraggableState
            java.lang.Object r2 = androidx.compose.material3.internal.AnchoredDraggableKt.snapTo(r0, r2, r3)
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r3) goto Ld
            return r2
        Ld:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
    }
}
