package androidx.compose.foundation.gestures;
/* compiled from: Scrollable.kt */
@kotlin.Metadata(d1 = {"\u0000c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\r\u001a^\u0010\u000f\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0007\u001aH\u0010\u000f\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007\u001a\u001f\u0010\u001f\u001a\u00020 *\u00020!2\u0006\u0010\"\u001a\u00020 H\u0082@ø\u0001\u0000¢\u0006\u0004\b#\u0010$\"\u001a\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006%"}, d2 = {"CanDragCalculation", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "", "DefaultScrollMotionDurationScale", "Landroidx/compose/ui/MotionDurationScale;", "getDefaultScrollMotionDurationScale", "()Landroidx/compose/ui/MotionDurationScale;", "DefaultScrollMotionDurationScaleFactor", "", "NoOpScrollScope", "Landroidx/compose/foundation/gestures/ScrollScope;", "UnityDensity", "androidx/compose/foundation/gestures/ScrollableKt$UnityDensity$1", "Landroidx/compose/foundation/gestures/ScrollableKt$UnityDensity$1;", "scrollable", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/gestures/ScrollableState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "enabled", "reverseDirection", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "bringIntoViewSpec", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "semanticsScrollBy", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/foundation/gestures/ScrollingLogic;", "offset", "semanticsScrollBy-d-4ec7I", "(Landroidx/compose/foundation/gestures/ScrollingLogic;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ScrollableKt {
    private static final kotlin.jvm.functions.Function1<androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> CanDragCalculation = null;
    private static final androidx.compose.ui.MotionDurationScale DefaultScrollMotionDurationScale = null;
    private static final float DefaultScrollMotionDurationScaleFactor = 1.0f;
    private static final androidx.compose.foundation.gestures.ScrollScope NoOpScrollScope = null;
    private static final androidx.compose.foundation.gestures.ScrollableKt$UnityDensity$1 UnityDensity = null;

    static {
            androidx.compose.foundation.gestures.ScrollableKt$CanDragCalculation$1 r0 = androidx.compose.foundation.gestures.ScrollableKt$CanDragCalculation$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.foundation.gestures.ScrollableKt.CanDragCalculation = r0
            androidx.compose.foundation.gestures.ScrollableKt$NoOpScrollScope$1 r0 = new androidx.compose.foundation.gestures.ScrollableKt$NoOpScrollScope$1
            r0.<init>()
            androidx.compose.foundation.gestures.ScrollScope r0 = (androidx.compose.foundation.gestures.ScrollScope) r0
            androidx.compose.foundation.gestures.ScrollableKt.NoOpScrollScope = r0
            androidx.compose.foundation.gestures.ScrollableKt$DefaultScrollMotionDurationScale$1 r0 = new androidx.compose.foundation.gestures.ScrollableKt$DefaultScrollMotionDurationScale$1
            r0.<init>()
            androidx.compose.ui.MotionDurationScale r0 = (androidx.compose.ui.MotionDurationScale) r0
            androidx.compose.foundation.gestures.ScrollableKt.DefaultScrollMotionDurationScale = r0
            androidx.compose.foundation.gestures.ScrollableKt$UnityDensity$1 r0 = new androidx.compose.foundation.gestures.ScrollableKt$UnityDensity$1
            r0.<init>()
            androidx.compose.foundation.gestures.ScrollableKt.UnityDensity = r0
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getCanDragCalculation$p() {
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> r0 = androidx.compose.foundation.gestures.ScrollableKt.CanDragCalculation
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.ScrollScope access$getNoOpScrollScope$p() {
            androidx.compose.foundation.gestures.ScrollScope r0 = androidx.compose.foundation.gestures.ScrollableKt.NoOpScrollScope
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.ScrollableKt$UnityDensity$1 access$getUnityDensity$p() {
            androidx.compose.foundation.gestures.ScrollableKt$UnityDensity$1 r0 = androidx.compose.foundation.gestures.ScrollableKt.UnityDensity
            return r0
    }

    /* renamed from: access$semanticsScrollBy-d-4ec7I  reason: not valid java name */
    public static final /* synthetic */ java.lang.Object m480access$semanticsScrollByd4ec7I(androidx.compose.foundation.gestures.ScrollingLogic r0, long r1, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = m481semanticsScrollByd4ec7I(r0, r1, r3)
            return r0
    }

    public static final androidx.compose.ui.MotionDurationScale getDefaultScrollMotionDurationScale() {
            androidx.compose.ui.MotionDurationScale r0 = androidx.compose.foundation.gestures.ScrollableKt.DefaultScrollMotionDurationScale
            return r0
    }

    public static final androidx.compose.ui.Modifier scrollable(androidx.compose.ui.Modifier r10, androidx.compose.foundation.gestures.ScrollableState r11, androidx.compose.foundation.gestures.Orientation r12, androidx.compose.foundation.OverscrollEffect r13, boolean r14, boolean r15, androidx.compose.foundation.gestures.FlingBehavior r16, androidx.compose.foundation.interaction.MutableInteractionSource r17, androidx.compose.foundation.gestures.BringIntoViewSpec r18) {
            androidx.compose.foundation.gestures.ScrollableElement r9 = new androidx.compose.foundation.gestures.ScrollableElement
            r0 = r9
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            r0 = r10
            androidx.compose.ui.Modifier r0 = r10.then(r9)
            return r0
    }

    public static final androidx.compose.ui.Modifier scrollable(androidx.compose.ui.Modifier r11, androidx.compose.foundation.gestures.ScrollableState r12, androidx.compose.foundation.gestures.Orientation r13, boolean r14, boolean r15, androidx.compose.foundation.gestures.FlingBehavior r16, androidx.compose.foundation.interaction.MutableInteractionSource r17) {
            r9 = 128(0x80, float:1.8E-43)
            r10 = 0
            r3 = 0
            r8 = 0
            r0 = r11
            r1 = r12
            r2 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            androidx.compose.ui.Modifier r0 = scrollable$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.Modifier scrollable$default(androidx.compose.ui.Modifier r11, androidx.compose.foundation.gestures.ScrollableState r12, androidx.compose.foundation.gestures.Orientation r13, androidx.compose.foundation.OverscrollEffect r14, boolean r15, boolean r16, androidx.compose.foundation.gestures.FlingBehavior r17, androidx.compose.foundation.interaction.MutableInteractionSource r18, androidx.compose.foundation.gestures.BringIntoViewSpec r19, int r20, java.lang.Object r21) {
            r0 = r20
            r1 = r0 & 8
            if (r1 == 0) goto L9
            r1 = 1
            r6 = r1
            goto La
        L9:
            r6 = r15
        La:
            r1 = r0 & 16
            if (r1 == 0) goto L11
            r1 = 0
            r7 = r1
            goto L13
        L11:
            r7 = r16
        L13:
            r1 = r0 & 32
            r2 = 0
            if (r1 == 0) goto L1a
            r8 = r2
            goto L1c
        L1a:
            r8 = r17
        L1c:
            r1 = r0 & 64
            if (r1 == 0) goto L22
            r9 = r2
            goto L24
        L22:
            r9 = r18
        L24:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L2a
            r10 = r2
            goto L2c
        L2a:
            r10 = r19
        L2c:
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            androidx.compose.ui.Modifier r0 = scrollable(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.Modifier scrollable$default(androidx.compose.ui.Modifier r7, androidx.compose.foundation.gestures.ScrollableState r8, androidx.compose.foundation.gestures.Orientation r9, boolean r10, boolean r11, androidx.compose.foundation.gestures.FlingBehavior r12, androidx.compose.foundation.interaction.MutableInteractionSource r13, int r14, java.lang.Object r15) {
            r15 = r14 & 4
            if (r15 == 0) goto L5
            r10 = 1
        L5:
            r3 = r10
            r10 = r14 & 8
            if (r10 == 0) goto Lb
            r11 = 0
        Lb:
            r4 = r11
            r10 = r14 & 16
            r11 = 0
            if (r10 == 0) goto L13
            r5 = r11
            goto L14
        L13:
            r5 = r12
        L14:
            r10 = r14 & 32
            if (r10 == 0) goto L1a
            r6 = r11
            goto L1b
        L1a:
            r6 = r13
        L1b:
            r0 = r7
            r1 = r8
            r2 = r9
            androidx.compose.ui.Modifier r7 = scrollable(r0, r1, r2, r3, r4, r5, r6)
            return r7
    }

    /* renamed from: semanticsScrollBy-d-4ec7I  reason: not valid java name */
    private static final java.lang.Object m481semanticsScrollByd4ec7I(androidx.compose.foundation.gestures.ScrollingLogic r11, long r12, kotlin.coroutines.Continuation<? super androidx.compose.ui.geometry.Offset> r14) {
            boolean r0 = r14 instanceof androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$1
            if (r0 == 0) goto L14
            r0 = r14
            androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$1 r0 = (androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r14 = r0.label
            int r14 = r14 - r2
            r0.label = r14
            goto L19
        L14:
            androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$1 r0 = new androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$1
            r0.<init>(r14)
        L19:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r11 = r0.L$1
            kotlin.jvm.internal.Ref$FloatRef r11 = (kotlin.jvm.internal.Ref.FloatRef) r11
            java.lang.Object r12 = r0.L$0
            androidx.compose.foundation.gestures.ScrollingLogic r12 = (androidx.compose.foundation.gestures.ScrollingLogic) r12
            kotlin.ResultKt.throwOnFailure(r14)
            r14 = r11
            r11 = r12
            goto L5f
        L34:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3c:
            kotlin.ResultKt.throwOnFailure(r14)
            kotlin.jvm.internal.Ref$FloatRef r14 = new kotlin.jvm.internal.Ref$FloatRef
            r14.<init>()
            androidx.compose.foundation.MutatePriority r2 = androidx.compose.foundation.MutatePriority.Default
            androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2 r10 = new androidx.compose.foundation.gestures.ScrollableKt$semanticsScrollBy$2
            r9 = 0
            r4 = r10
            r5 = r11
            r6 = r12
            r8 = r14
            r4.<init>(r5, r6, r8, r9)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r0.L$0 = r11
            r0.L$1 = r14
            r0.label = r3
            java.lang.Object r12 = r11.scroll(r2, r10, r0)
            if (r12 != r1) goto L5f
            return r1
        L5f:
            float r12 = r14.element
            long r11 = r11.m499toOffsettuRUvjQ(r12)
            androidx.compose.ui.geometry.Offset r11 = androidx.compose.ui.geometry.Offset.m3588boximpl(r11)
            return r11
    }
}
