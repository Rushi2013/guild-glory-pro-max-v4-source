package androidx.compose.foundation.layout;
/* compiled from: WindowInsetsConnection.android.kt */
@kotlin.Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0019H\u0002J\b\u0010#\u001a\u00020!H\u0002J\u0006\u0010$\u001a\u00020!J+\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020\u0017H\u0082@ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u0004\u0018\u00010\rH\u0082@¢\u0006\u0002\u0010-J\u0012\u0010.\u001a\u00020!2\b\u0010/\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u00100\u001a\u00020!2\u0006\u0010/\u001a\u00020\rH\u0016J#\u00101\u001a\u00020&2\u0006\u00102\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0096@ø\u0001\u0000¢\u0006\u0004\b3\u00104J*\u00105\u001a\u0002062\u0006\u00102\u001a\u0002062\u0006\u0010'\u001a\u0002062\u0006\u00107\u001a\u000208H\u0016ø\u0001\u0000¢\u0006\u0004\b9\u0010:J\u001b\u0010;\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0096@ø\u0001\u0000¢\u0006\u0004\b<\u0010=J\"\u0010>\u001a\u0002062\u0006\u0010'\u001a\u0002062\u0006\u00107\u001a\u000208H\u0016ø\u0001\u0000¢\u0006\u0004\b?\u0010@J\u0018\u0010A\u001a\u00020!2\u0006\u0010/\u001a\u00020\r2\u0006\u0010B\u001a\u00020CH\u0016J\b\u0010D\u001a\u00020!H\u0002J\"\u0010E\u001a\u0002062\u0006\u0010'\u001a\u0002062\u0006\u0010F\u001a\u00020\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\bG\u0010HR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006I"}, d2 = {"Landroidx/compose/foundation/layout/WindowInsetsNestedScrollConnection;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroid/view/WindowInsetsAnimationControlListener;", "windowInsets", "Landroidx/compose/foundation/layout/AndroidWindowInsets;", "view", "Landroid/view/View;", "sideCalculator", "Landroidx/compose/foundation/layout/SideCalculator;", "density", "Landroidx/compose/ui/unit/Density;", "(Landroidx/compose/foundation/layout/AndroidWindowInsets;Landroid/view/View;Landroidx/compose/foundation/layout/SideCalculator;Landroidx/compose/ui/unit/Density;)V", "animationController", "Landroid/view/WindowInsetsAnimationController;", "animationJob", "Lkotlinx/coroutines/Job;", "cancellationSignal", "Landroid/os/CancellationSignal;", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "isControllerRequested", "", "partialConsumption", "", "getSideCalculator", "()Landroidx/compose/foundation/layout/SideCalculator;", "getView", "()Landroid/view/View;", "getWindowInsets", "()Landroidx/compose/foundation/layout/AndroidWindowInsets;", "adjustInsets", "", "inset", "animationEnded", "dispose", "fling", "Landroidx/compose/ui/unit/Velocity;", "available", "flingAmount", "towardShown", "fling-huYlsQE", "(JFZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAnimationController", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCancelled", "controller", "onFinished", "onPostFling", "consumed", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostScroll", "Landroidx/compose/ui/geometry/Offset;", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPostScroll-DzOQY0M", "(JJI)J", "onPreFling", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreScroll", "onPreScroll-OzD1aCk", "(JI)J", "onReady", "types", "", "requestAnimationController", "scroll", "scrollAmount", "scroll-8S9VItk", "(JF)J", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class WindowInsetsNestedScrollConnection implements androidx.compose.ui.input.nestedscroll.NestedScrollConnection, android.view.WindowInsetsAnimationControlListener {
    private android.view.WindowInsetsAnimationController animationController;
    private kotlinx.coroutines.Job animationJob;
    private final android.os.CancellationSignal cancellationSignal;
    private kotlinx.coroutines.CancellableContinuation<? super android.view.WindowInsetsAnimationController> continuation;
    private final androidx.compose.ui.unit.Density density;
    private boolean isControllerRequested;
    private float partialConsumption;
    private final androidx.compose.foundation.layout.SideCalculator sideCalculator;
    private final android.view.View view;
    private final androidx.compose.foundation.layout.AndroidWindowInsets windowInsets;

    public WindowInsetsNestedScrollConnection(androidx.compose.foundation.layout.AndroidWindowInsets r1, android.view.View r2, androidx.compose.foundation.layout.SideCalculator r3, androidx.compose.ui.unit.Density r4) {
            r0 = this;
            r0.<init>()
            r0.windowInsets = r1
            r0.view = r2
            r0.sideCalculator = r3
            r0.density = r4
            android.os.CancellationSignal r1 = new android.os.CancellationSignal
            r1.<init>()
            r0.cancellationSignal = r1
            return
    }

    public static final /* synthetic */ void access$adjustInsets(androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r0, float r1) {
            r0.adjustInsets(r1)
            return
    }

    /* renamed from: access$fling-huYlsQE  reason: not valid java name */
    public static final /* synthetic */ java.lang.Object m753access$flinghuYlsQE(androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r0, long r1, float r3, boolean r4, kotlin.coroutines.Continuation r5) {
            java.lang.Object r0 = r0.m754flinghuYlsQE(r1, r3, r4, r5)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$getAnimationController(androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.getAnimationController(r1)
            return r0
    }

    public static final /* synthetic */ kotlinx.coroutines.Job access$getAnimationJob$p(androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r0) {
            kotlinx.coroutines.Job r0 = r0.animationJob
            return r0
    }

    public static final /* synthetic */ void access$requestAnimationController(androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r0) {
            r0.requestAnimationController()
            return
    }

    public static final /* synthetic */ void access$setAnimationController$p(androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r0, android.view.WindowInsetsAnimationController r1) {
            r0.animationController = r1
            return
    }

    public static final /* synthetic */ void access$setAnimationJob$p(androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r0, kotlinx.coroutines.Job r1) {
            r0.animationJob = r1
            return
    }

    public static final /* synthetic */ void access$setContinuation$p(androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r0, kotlinx.coroutines.CancellableContinuation r1) {
            r0.continuation = r1
            return
    }

    private final void adjustInsets(float r4) {
            r3 = this;
            android.view.WindowInsetsAnimationController r0 = r3.animationController
            if (r0 == 0) goto L18
            android.graphics.Insets r1 = r0.getCurrentInsets()
            androidx.compose.foundation.layout.SideCalculator r2 = r3.sideCalculator
            int r4 = java.lang.Math.round(r4)
            android.graphics.Insets r4 = r2.adjustInsets(r1, r4)
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 0
            r0.setInsetsAndAlpha(r4, r1, r2)
        L18:
            return
    }

    private final void animationEnded() {
            r3 = this;
            android.view.WindowInsetsAnimationController r0 = r3.animationController
            if (r0 == 0) goto L18
            boolean r0 = r0.isReady()
            r1 = 1
            if (r0 != r1) goto L18
            android.view.WindowInsetsAnimationController r0 = r3.animationController
            if (r0 == 0) goto L18
            androidx.compose.foundation.layout.AndroidWindowInsets r1 = r3.windowInsets
            boolean r1 = r1.isVisible()
            r0.finish(r1)
        L18:
            r0 = 0
            r3.animationController = r0
            kotlinx.coroutines.CancellableContinuation<? super android.view.WindowInsetsAnimationController> r1 = r3.continuation
            if (r1 == 0) goto L26
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$animationEnded$1 r2 = androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$animationEnded$1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1.resume(r0, r2)
        L26:
            r3.continuation = r0
            kotlinx.coroutines.Job r1 = r3.animationJob
            if (r1 == 0) goto L36
            androidx.compose.foundation.layout.WindowInsetsAnimationCancelledException r2 = new androidx.compose.foundation.layout.WindowInsetsAnimationCancelledException
            r2.<init>()
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
            r1.cancel(r2)
        L36:
            r3.animationJob = r0
            r0 = 0
            r3.partialConsumption = r0
            r0 = 0
            r3.isControllerRequested = r0
            return
    }

    /* renamed from: fling-huYlsQE  reason: not valid java name */
    private final java.lang.Object m754flinghuYlsQE(long r26, float r28, boolean r29, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r30) {
            r25 = this;
            r0 = r25
            r1 = r28
            r2 = r29
            r3 = r30
            boolean r4 = r3 instanceof androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$1
            if (r4 == 0) goto L1c
            r4 = r3
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$1 r4 = (androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$1) r4
            int r5 = r4.label
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r5 & r6
            if (r5 == 0) goto L1c
            int r3 = r4.label
            int r3 = r3 - r6
            r4.label = r3
            goto L21
        L1c:
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$1 r4 = new androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$1
            r4.<init>(r0, r3)
        L21:
            java.lang.Object r3 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r6 = r4.label
            r7 = 0
            r8 = 3
            r9 = 2
            r10 = 1
            r11 = 0
            if (r6 == 0) goto L64
            if (r6 == r10) goto L58
            if (r6 == r9) goto L49
            if (r6 != r8) goto L41
            long r1 = r4.J$0
            java.lang.Object r4 = r4.L$0
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r4 = (androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection) r4
            kotlin.ResultKt.throwOnFailure(r3)
            goto L14f
        L41:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L49:
            long r1 = r4.J$0
            java.lang.Object r5 = r4.L$1
            kotlin.jvm.internal.Ref$FloatRef r5 = (kotlin.jvm.internal.Ref.FloatRef) r5
            java.lang.Object r4 = r4.L$0
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r4 = (androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection) r4
            kotlin.ResultKt.throwOnFailure(r3)
            goto L18d
        L58:
            float r1 = r4.F$0
            long r12 = r4.J$0
            java.lang.Object r2 = r4.L$0
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection r2 = (androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection) r2
            kotlin.ResultKt.throwOnFailure(r3)
            goto Laa
        L64:
            kotlin.ResultKt.throwOnFailure(r3)
            kotlinx.coroutines.Job r3 = r0.animationJob
            if (r3 == 0) goto L75
            androidx.compose.foundation.layout.WindowInsetsAnimationCancelledException r6 = new androidx.compose.foundation.layout.WindowInsetsAnimationCancelledException
            r6.<init>()
            java.util.concurrent.CancellationException r6 = (java.util.concurrent.CancellationException) r6
            r3.cancel(r6)
        L75:
            r0.animationJob = r7
            r0.partialConsumption = r11
            int r3 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r3 != 0) goto L7f
            if (r2 == 0) goto L8b
        L7f:
            android.view.WindowInsetsAnimationController r3 = r0.animationController
            if (r3 != 0) goto L96
            androidx.compose.foundation.layout.AndroidWindowInsets r3 = r0.windowInsets
            boolean r3 = r3.isVisible()
            if (r3 != r2) goto L96
        L8b:
            androidx.compose.ui.unit.Velocity$Companion r1 = androidx.compose.ui.unit.Velocity.Companion
            long r1 = r1.m6547getZero9UxMQ8M()
            androidx.compose.ui.unit.Velocity r1 = androidx.compose.ui.unit.Velocity.m6527boximpl(r1)
            return r1
        L96:
            r4.L$0 = r0
            r2 = r26
            r4.J$0 = r2
            r4.F$0 = r1
            r4.label = r10
            java.lang.Object r6 = r0.getAnimationController(r4)
            if (r6 != r5) goto La7
            return r5
        La7:
            r12 = r2
            r3 = r6
            r2 = r0
        Laa:
            android.view.WindowInsetsAnimationController r3 = (android.view.WindowInsetsAnimationController) r3
            if (r3 != 0) goto Lb9
            androidx.compose.ui.unit.Velocity$Companion r1 = androidx.compose.ui.unit.Velocity.Companion
            long r1 = r1.m6547getZero9UxMQ8M()
            androidx.compose.ui.unit.Velocity r1 = androidx.compose.ui.unit.Velocity.m6527boximpl(r1)
            return r1
        Lb9:
            androidx.compose.foundation.layout.SideCalculator r6 = r2.sideCalculator
            android.graphics.Insets r14 = r3.getHiddenStateInsets()
            int r6 = r6.valueOf(r14)
            androidx.compose.foundation.layout.SideCalculator r14 = r2.sideCalculator
            android.graphics.Insets r15 = r3.getShownStateInsets()
            int r15 = r14.valueOf(r15)
            android.graphics.Insets r14 = r3.getCurrentInsets()
            androidx.compose.foundation.layout.SideCalculator r10 = r2.sideCalculator
            int r10 = r10.valueOf(r14)
            int r14 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            r16 = 0
            if (r14 > 0) goto Ldf
            if (r10 == r6) goto Le5
        Ldf:
            int r14 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r14 < 0) goto Lfb
            if (r10 != r15) goto Lfb
        Le5:
            if (r10 != r15) goto Le9
            r10 = 1
            goto Leb
        Le9:
            r10 = r16
        Leb:
            r3.finish(r10)
            r2.animationController = r7
            androidx.compose.ui.unit.Velocity$Companion r1 = androidx.compose.ui.unit.Velocity.Companion
            long r1 = r1.m6547getZero9UxMQ8M()
            androidx.compose.ui.unit.Velocity r1 = androidx.compose.ui.unit.Velocity.m6527boximpl(r1)
            return r1
        Lfb:
            androidx.compose.foundation.layout.SplineBasedFloatDecayAnimationSpec r7 = new androidx.compose.foundation.layout.SplineBasedFloatDecayAnimationSpec
            androidx.compose.ui.unit.Density r14 = r2.density
            r7.<init>(r14)
            float r14 = (float) r10
            float r17 = r7.flingDistance(r1)
            float r14 = r14 + r17
            float r9 = (float) r6
            float r17 = r14 - r9
            int r11 = r15 - r6
            float r11 = (float) r11
            float r17 = r17 / r11
            r11 = 1056964608(0x3f000000, float:0.5)
            int r11 = (r17 > r11 ? 1 : (r17 == r11 ? 0 : -1))
            if (r11 <= 0) goto L11a
            r23 = 1
            goto L11c
        L11a:
            r23 = r16
        L11c:
            if (r23 == 0) goto L121
            r17 = r15
            goto L123
        L121:
            r17 = r6
        L123:
            float r11 = (float) r15
            int r11 = (r14 > r11 ? 1 : (r14 == r11 ? 0 : -1))
            if (r11 > 0) goto L15b
            int r9 = (r14 > r9 ? 1 : (r14 == r9 ? 0 : -1))
            if (r9 >= 0) goto L12d
            goto L15b
        L12d:
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3 r6 = new androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3
            r21 = 0
            r14 = r6
            r15 = r2
            r16 = r10
            r18 = r1
            r19 = r3
            r20 = r23
            r14.<init>(r15, r16, r17, r18, r19, r20, r21)
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r4.L$0 = r2
            r4.J$0 = r12
            r4.label = r8
            java.lang.Object r1 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r6, r4)
            if (r1 != r5) goto L14d
            return r5
        L14d:
            r4 = r2
            r1 = r12
        L14f:
            androidx.compose.foundation.layout.SideCalculator r3 = r4.sideCalculator
            r4 = 0
            long r1 = r3.mo708consumedVelocityQWom1Mo(r1, r4)
            androidx.compose.ui.unit.Velocity r1 = androidx.compose.ui.unit.Velocity.m6527boximpl(r1)
            return r1
        L15b:
            kotlin.jvm.internal.Ref$FloatRef r8 = new kotlin.jvm.internal.Ref$FloatRef
            r8.<init>()
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2 r9 = new androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2
            r24 = 0
            r14 = r9
            r11 = r15
            r15 = r2
            r16 = r10
            r17 = r1
            r18 = r7
            r19 = r6
            r20 = r11
            r21 = r8
            r22 = r3
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24)
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r4.L$0 = r2
            r4.L$1 = r8
            r4.J$0 = r12
            r1 = 2
            r4.label = r1
            java.lang.Object r1 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r9, r4)
            if (r1 != r5) goto L18a
            return r5
        L18a:
            r4 = r2
            r5 = r8
            r1 = r12
        L18d:
            androidx.compose.foundation.layout.SideCalculator r3 = r4.sideCalculator
            float r4 = r5.element
            long r1 = r3.mo708consumedVelocityQWom1Mo(r1, r4)
            androidx.compose.ui.unit.Velocity r1 = androidx.compose.ui.unit.Velocity.m6527boximpl(r1)
            return r1
    }

    private final java.lang.Object getAnimationController(kotlin.coroutines.Continuation<? super android.view.WindowInsetsAnimationController> r4) {
            r3 = this;
            android.view.WindowInsetsAnimationController r0 = r3.animationController
            if (r0 != 0) goto L27
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r4)
            r2 = 1
            r0.<init>(r1, r2)
            r0.initCancellability()
            r1 = r0
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1
            access$setContinuation$p(r3, r1)
            access$requestAnimationController(r3)
            java.lang.Object r0 = r0.getResult()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L27
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r4)
        L27:
            return r0
    }

    private final void requestAnimationController() {
            r8 = this;
            boolean r0 = r8.isControllerRequested
            if (r0 != 0) goto L20
            r0 = 1
            r8.isControllerRequested = r0
            android.view.View r0 = r8.view
            android.view.WindowInsetsController r1 = r0.getWindowInsetsController()
            if (r1 == 0) goto L20
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r8.windowInsets
            int r2 = r0.getType$foundation_layout_release()
            android.os.CancellationSignal r6 = r8.cancellationSignal
            r7 = r8
            android.view.WindowInsetsAnimationControlListener r7 = (android.view.WindowInsetsAnimationControlListener) r7
            r3 = -1
            r5 = 0
            r1.controlWindowInsetsAnimation(r2, r3, r5, r6, r7)
        L20:
            return
    }

    /* renamed from: scroll-8S9VItk  reason: not valid java name */
    private final long m755scroll8S9VItk(long r8, float r10) {
            r7 = this;
            kotlinx.coroutines.Job r0 = r7.animationJob
            if (r0 == 0) goto L11
            androidx.compose.foundation.layout.WindowInsetsAnimationCancelledException r1 = new androidx.compose.foundation.layout.WindowInsetsAnimationCancelledException
            r1.<init>()
            java.util.concurrent.CancellationException r1 = (java.util.concurrent.CancellationException) r1
            r0.cancel(r1)
            r0 = 0
            r7.animationJob = r0
        L11:
            android.view.WindowInsetsAnimationController r0 = r7.animationController
            r1 = 0
            int r2 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r2 != 0) goto L19
            goto L2a
        L19:
            androidx.compose.foundation.layout.AndroidWindowInsets r2 = r7.windowInsets
            boolean r2 = r2.isVisible()
            int r3 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r3 <= 0) goto L25
            r4 = 1
            goto L26
        L25:
            r4 = 0
        L26:
            if (r2 != r4) goto L31
            if (r0 != 0) goto L31
        L2a:
            androidx.compose.ui.geometry.Offset$Companion r8 = androidx.compose.ui.geometry.Offset.Companion
            long r8 = r8.m3615getZeroF1C5BW0()
            return r8
        L31:
            if (r0 != 0) goto L3f
            r7.partialConsumption = r1
            r7.requestAnimationController()
            androidx.compose.foundation.layout.SideCalculator r10 = r7.sideCalculator
            long r8 = r10.mo707consumedOffsetsMKHz9U(r8)
            return r8
        L3f:
            androidx.compose.foundation.layout.SideCalculator r2 = r7.sideCalculator
            android.graphics.Insets r4 = r0.getHiddenStateInsets()
            int r2 = r2.valueOf(r4)
            androidx.compose.foundation.layout.SideCalculator r4 = r7.sideCalculator
            android.graphics.Insets r5 = r0.getShownStateInsets()
            int r4 = r4.valueOf(r5)
            android.graphics.Insets r5 = r0.getCurrentInsets()
            androidx.compose.foundation.layout.SideCalculator r6 = r7.sideCalculator
            int r6 = r6.valueOf(r5)
            if (r3 <= 0) goto L61
            r3 = r4
            goto L62
        L61:
            r3 = r2
        L62:
            if (r6 != r3) goto L6d
            r7.partialConsumption = r1
            androidx.compose.ui.geometry.Offset$Companion r8 = androidx.compose.ui.geometry.Offset.Companion
            long r8 = r8.m3615getZeroF1C5BW0()
            return r8
        L6d:
            float r3 = (float) r6
            float r3 = r3 + r10
            float r10 = r7.partialConsumption
            float r3 = r3 + r10
            int r10 = java.lang.Math.round(r3)
            int r10 = kotlin.ranges.RangesKt.coerceIn(r10, r2, r4)
            int r2 = java.lang.Math.round(r3)
            float r2 = (float) r2
            float r3 = r3 - r2
            r7.partialConsumption = r3
            if (r10 == r6) goto L8f
            androidx.compose.foundation.layout.SideCalculator r2 = r7.sideCalculator
            android.graphics.Insets r10 = r2.adjustInsets(r5, r10)
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.setInsetsAndAlpha(r10, r2, r1)
        L8f:
            androidx.compose.foundation.layout.SideCalculator r10 = r7.sideCalculator
            long r8 = r10.mo707consumedOffsetsMKHz9U(r8)
            return r8
    }

    public final void dispose() {
            r4 = this;
            kotlinx.coroutines.CancellableContinuation<? super android.view.WindowInsetsAnimationController> r0 = r4.continuation
            r1 = 0
            if (r0 == 0) goto Lc
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$dispose$1 r2 = androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$dispose$1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r0.resume(r1, r2)
        Lc:
            kotlinx.coroutines.Job r0 = r4.animationJob
            r2 = 1
            if (r0 == 0) goto L14
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r1, r2, r1)
        L14:
            android.view.WindowInsetsAnimationController r0 = r4.animationController
            if (r0 == 0) goto L28
            android.graphics.Insets r1 = r0.getCurrentInsets()
            android.graphics.Insets r3 = r0.getHiddenStateInsets()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            r1 = r1 ^ r2
            r0.finish(r1)
        L28:
            return
    }

    public final androidx.compose.ui.unit.Density getDensity() {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = r1.density
            return r0
    }

    public final androidx.compose.foundation.layout.SideCalculator getSideCalculator() {
            r1 = this;
            androidx.compose.foundation.layout.SideCalculator r0 = r1.sideCalculator
            return r0
    }

    public final android.view.View getView() {
            r1 = this;
            android.view.View r0 = r1.view
            return r0
    }

    public final androidx.compose.foundation.layout.AndroidWindowInsets getWindowInsets() {
            r1 = this;
            androidx.compose.foundation.layout.AndroidWindowInsets r0 = r1.windowInsets
            return r0
    }

    @Override // android.view.WindowInsetsAnimationControlListener
    public void onCancelled(android.view.WindowInsetsAnimationController r1) {
            r0 = this;
            r0.animationEnded()
            return
    }

    @Override // android.view.WindowInsetsAnimationControlListener
    public void onFinished(android.view.WindowInsetsAnimationController r1) {
            r0 = this;
            r0.animationEnded()
            return
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostFling-RZ2iAVY */
    public java.lang.Object mo482onPostFlingRZ2iAVY(long r8, long r10, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r12) {
            r7 = this;
            androidx.compose.foundation.layout.SideCalculator r8 = r7.sideCalculator
            float r9 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r10)
            float r0 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r10)
            float r4 = r8.showMotion(r9, r0)
            r5 = 1
            r1 = r7
            r2 = r10
            r6 = r12
            java.lang.Object r8 = r1.m754flinghuYlsQE(r2, r4, r5, r6)
            return r8
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public long mo483onPostScrollDzOQY0M(long r1, long r3, int r5) {
            r0 = this;
            androidx.compose.foundation.layout.SideCalculator r1 = r0.sideCalculator
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r5 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            float r1 = r1.showMotion(r2, r5)
            long r1 = r0.m755scroll8S9VItk(r3, r1)
            return r1
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo  reason: not valid java name */
    public java.lang.Object mo756onPreFlingQWom1Mo(long r10, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r12) {
            r9 = this;
            androidx.compose.foundation.layout.SideCalculator r0 = r9.sideCalculator
            float r1 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r10)
            float r2 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r10)
            float r6 = r0.hideMotion(r1, r2)
            r7 = 0
            r3 = r9
            r4 = r10
            r8 = r12
            java.lang.Object r10 = r3.m754flinghuYlsQE(r4, r6, r7, r8)
            return r10
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk  reason: not valid java name */
    public long mo757onPreScrollOzD1aCk(long r3, int r5) {
            r2 = this;
            androidx.compose.foundation.layout.SideCalculator r5 = r2.sideCalculator
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            float r5 = r5.hideMotion(r0, r1)
            long r3 = r2.m755scroll8S9VItk(r3, r5)
            return r3
    }

    @Override // android.view.WindowInsetsAnimationControlListener
    public void onReady(android.view.WindowInsetsAnimationController r2, int r3) {
            r1 = this;
            r1.animationController = r2
            r3 = 0
            r1.isControllerRequested = r3
            kotlinx.coroutines.CancellableContinuation<? super android.view.WindowInsetsAnimationController> r3 = r1.continuation
            if (r3 == 0) goto L10
            androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$onReady$1 r0 = androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$onReady$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r3.resume(r2, r0)
        L10:
            r2 = 0
            r1.continuation = r2
            return
    }
}
