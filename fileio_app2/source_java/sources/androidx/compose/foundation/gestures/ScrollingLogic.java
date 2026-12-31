package androidx.compose.foundation.gestures;
/* compiled from: Scrollable.kt */
@kotlin.Metadata(d1 = {"\u0000\u0083\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u000f*\u0001\u0013\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u001b\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0086@ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u0006\u0010\"\u001a\u00020\u000bJ\u001b\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001eH\u0086@ø\u0001\u0000¢\u0006\u0004\b&\u0010!J\u0018\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u0019ø\u0001\u0000¢\u0006\u0004\b)\u0010*JA\u0010(\u001a\u00020$2\b\b\u0002\u0010+\u001a\u00020,2'\u0010-\u001a#\b\u0001\u0012\u0004\u0012\u00020/\u0012\n\u0012\b\u0012\u0004\u0012\u00020$00\u0012\u0006\u0012\u0004\u0018\u00010\u00010.¢\u0006\u0002\b1H\u0086@¢\u0006\u0002\u00102J\u0006\u00103\u001a\u00020\u000bJ8\u00104\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rJ&\u00105\u001a\u00020\u0019*\u00020\u00162\u0006\u00106\u001a\u00020\u00192\u0006\u00107\u001a\u00020\u0010H\u0002ø\u0001\u0000¢\u0006\u0004\b8\u00109J\u0014\u0010:\u001a\u00020\u0019*\u00020\u0019ø\u0001\u0000¢\u0006\u0004\b;\u0010*J\n\u0010:\u001a\u00020<*\u00020<J\u0014\u0010=\u001a\u00020\u0019*\u00020\u0019ø\u0001\u0000¢\u0006\u0004\b>\u0010*J\u0016\u0010?\u001a\u00020\u001e*\u00020\u001eH\u0002ø\u0001\u0000¢\u0006\u0004\b@\u0010*J\u0014\u0010A\u001a\u00020<*\u00020\u0019ø\u0001\u0000¢\u0006\u0004\bB\u0010CJ\u0016\u0010A\u001a\u00020<*\u00020\u001eH\u0002ø\u0001\u0000¢\u0006\u0004\bD\u0010CJ\u0017\u0010E\u001a\u00020\u0019*\u00020<ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\bF\u0010GJ\u001e\u00104\u001a\u00020\u001e*\u00020\u001e2\u0006\u0010H\u001a\u00020<H\u0002ø\u0001\u0000¢\u0006\u0004\bI\u0010JR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\u00020\u0010X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006K"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollingLogic;", "", "scrollableState", "Landroidx/compose/foundation/gestures/ScrollableState;", "overscrollEffect", "Landroidx/compose/foundation/OverscrollEffect;", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "reverseDirection", "", "nestedScrollDispatcher", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "(Landroidx/compose/foundation/gestures/ScrollableState;Landroidx/compose/foundation/OverscrollEffect;Landroidx/compose/foundation/gestures/FlingBehavior;Landroidx/compose/foundation/gestures/Orientation;ZLandroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;)V", "latestScrollSource", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "I", "nestedScrollScope", "androidx/compose/foundation/gestures/ScrollingLogic$nestedScrollScope$1", "Landroidx/compose/foundation/gestures/ScrollingLogic$nestedScrollScope$1;", "outerStateScope", "Landroidx/compose/foundation/gestures/ScrollScope;", "performScrollForOverscroll", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Offset;", "shouldDispatchOverscroll", "getShouldDispatchOverscroll", "()Z", "doFlingAnimation", "Landroidx/compose/ui/unit/Velocity;", "available", "doFlingAnimation-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isVertical", "onDragStopped", "", "initialVelocity", "onDragStopped-sF-c-tU", "performRawScroll", "scroll", "performRawScroll-MK-Hz9U", "(J)J", "scrollPriority", "Landroidx/compose/foundation/MutatePriority;", "block", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/NestedScrollScope;", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shouldScrollImmediately", "update", "performScroll", "delta", "source", "performScroll-3eAAhYA", "(Landroidx/compose/foundation/gestures/ScrollScope;JI)J", "reverseIfNeeded", "reverseIfNeeded-MK-Hz9U", "", "singleAxisOffset", "singleAxisOffset-MK-Hz9U", "singleAxisVelocity", "singleAxisVelocity-AH228Gc", "toFloat", "toFloat-k-4lQ0M", "(J)F", "toFloat-TH1AsA0", "toOffset", "toOffset-tuRUvjQ", "(F)J", "newValue", "update-QWom1Mo", "(JF)J", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ScrollingLogic {
    public static final int $stable = 8;
    private androidx.compose.foundation.gestures.FlingBehavior flingBehavior;
    private int latestScrollSource;
    private androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher nestedScrollDispatcher;
    private final androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1 nestedScrollScope;
    private androidx.compose.foundation.gestures.Orientation orientation;
    private androidx.compose.foundation.gestures.ScrollScope outerStateScope;
    private androidx.compose.foundation.OverscrollEffect overscrollEffect;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, androidx.compose.ui.geometry.Offset> performScrollForOverscroll;
    private boolean reverseDirection;
    private androidx.compose.foundation.gestures.ScrollableState scrollableState;

    static {
            return
    }

    public ScrollingLogic(androidx.compose.foundation.gestures.ScrollableState r1, androidx.compose.foundation.OverscrollEffect r2, androidx.compose.foundation.gestures.FlingBehavior r3, androidx.compose.foundation.gestures.Orientation r4, boolean r5, androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r6) {
            r0 = this;
            r0.<init>()
            r0.scrollableState = r1
            r0.overscrollEffect = r2
            r0.flingBehavior = r3
            r0.orientation = r4
            r0.reverseDirection = r5
            r0.nestedScrollDispatcher = r6
            androidx.compose.ui.input.nestedscroll.NestedScrollSource$Companion r1 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion
            int r1 = r1.m4941getUserInputWNlRxjI()
            r0.latestScrollSource = r1
            androidx.compose.foundation.gestures.ScrollScope r1 = androidx.compose.foundation.gestures.ScrollableKt.access$getNoOpScrollScope$p()
            r0.outerStateScope = r1
            androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1 r1 = new androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1
            r1.<init>(r0)
            r0.nestedScrollScope = r1
            androidx.compose.foundation.gestures.ScrollingLogic$performScrollForOverscroll$1 r1 = new androidx.compose.foundation.gestures.ScrollingLogic$performScrollForOverscroll$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.performScrollForOverscroll = r1
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.FlingBehavior access$getFlingBehavior$p(androidx.compose.foundation.gestures.ScrollingLogic r0) {
            androidx.compose.foundation.gestures.FlingBehavior r0 = r0.flingBehavior
            return r0
    }

    public static final /* synthetic */ int access$getLatestScrollSource$p(androidx.compose.foundation.gestures.ScrollingLogic r0) {
            int r0 = r0.latestScrollSource
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher access$getNestedScrollDispatcher$p(androidx.compose.foundation.gestures.ScrollingLogic r0) {
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = r0.nestedScrollDispatcher
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1 access$getNestedScrollScope$p(androidx.compose.foundation.gestures.ScrollingLogic r0) {
            androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1 r0 = r0.nestedScrollScope
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.ScrollScope access$getOuterStateScope$p(androidx.compose.foundation.gestures.ScrollingLogic r0) {
            androidx.compose.foundation.gestures.ScrollScope r0 = r0.outerStateScope
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.OverscrollEffect access$getOverscrollEffect$p(androidx.compose.foundation.gestures.ScrollingLogic r0) {
            androidx.compose.foundation.OverscrollEffect r0 = r0.overscrollEffect
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getPerformScrollForOverscroll$p(androidx.compose.foundation.gestures.ScrollingLogic r0) {
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, androidx.compose.ui.geometry.Offset> r0 = r0.performScrollForOverscroll
            return r0
    }

    public static final /* synthetic */ boolean access$getShouldDispatchOverscroll(androidx.compose.foundation.gestures.ScrollingLogic r0) {
            boolean r0 = r0.getShouldDispatchOverscroll()
            return r0
    }

    /* renamed from: access$performScroll-3eAAhYA  reason: not valid java name */
    public static final /* synthetic */ long m486access$performScroll3eAAhYA(androidx.compose.foundation.gestures.ScrollingLogic r0, androidx.compose.foundation.gestures.ScrollScope r1, long r2, int r4) {
            long r0 = r0.m489performScroll3eAAhYA(r1, r2, r4)
            return r0
    }

    public static final /* synthetic */ void access$setLatestScrollSource$p(androidx.compose.foundation.gestures.ScrollingLogic r0, int r1) {
            r0.latestScrollSource = r1
            return
    }

    public static final /* synthetic */ void access$setOuterStateScope$p(androidx.compose.foundation.gestures.ScrollingLogic r0, androidx.compose.foundation.gestures.ScrollScope r1) {
            r0.outerStateScope = r1
            return
    }

    /* renamed from: access$toFloat-TH1AsA0  reason: not valid java name */
    public static final /* synthetic */ float m487access$toFloatTH1AsA0(androidx.compose.foundation.gestures.ScrollingLogic r0, long r1) {
            float r0 = r0.m491toFloatTH1AsA0(r1)
            return r0
    }

    /* renamed from: access$update-QWom1Mo  reason: not valid java name */
    public static final /* synthetic */ long m488access$updateQWom1Mo(androidx.compose.foundation.gestures.ScrollingLogic r0, long r1, float r3) {
            long r0 = r0.m492updateQWom1Mo(r1, r3)
            return r0
    }

    private final boolean getShouldDispatchOverscroll() {
            r1 = this;
            androidx.compose.foundation.gestures.ScrollableState r0 = r1.scrollableState
            boolean r0 = r0.getCanScrollForward()
            if (r0 != 0) goto L13
            androidx.compose.foundation.gestures.ScrollableState r0 = r1.scrollableState
            boolean r0 = r0.getCanScrollBackward()
            if (r0 == 0) goto L11
            goto L13
        L11:
            r0 = 0
            goto L14
        L13:
            r0 = 1
        L14:
            return r0
    }

    /* renamed from: performScroll-3eAAhYA  reason: not valid java name */
    private final long m489performScroll3eAAhYA(androidx.compose.foundation.gestures.ScrollScope r11, long r12, int r14) {
            r10 = this;
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = r10.nestedScrollDispatcher
            long r0 = r0.m4925dispatchPreScrollOzD1aCk(r12, r14)
            long r12 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r12, r0)
            long r2 = r10.m497singleAxisOffsetMKHz9U(r12)
            long r2 = r10.m496reverseIfNeededMKHz9U(r2)
            float r2 = r10.m498toFloatk4lQ0M(r2)
            float r11 = r11.scrollBy(r2)
            long r2 = r10.m499toOffsettuRUvjQ(r11)
            long r2 = r10.m496reverseIfNeededMKHz9U(r2)
            long r7 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r12, r2)
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r4 = r10.nestedScrollDispatcher
            r5 = r2
            r9 = r14
            long r11 = r4.m4923dispatchPostScrollDzOQY0M(r5, r7, r9)
            long r13 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r0, r2)
            long r11 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r13, r11)
            return r11
    }

    public static /* synthetic */ java.lang.Object scroll$default(androidx.compose.foundation.gestures.ScrollingLogic r0, androidx.compose.foundation.MutatePriority r1, kotlin.jvm.functions.Function2 r2, kotlin.coroutines.Continuation r3, int r4, java.lang.Object r5) {
            r4 = r4 & 1
            if (r4 == 0) goto L6
            androidx.compose.foundation.MutatePriority r1 = androidx.compose.foundation.MutatePriority.Default
        L6:
            java.lang.Object r0 = r0.scroll(r1, r2, r3)
            return r0
    }

    /* renamed from: singleAxisVelocity-AH228Gc  reason: not valid java name */
    private final long m490singleAxisVelocityAH228Gc(long r9) {
            r8 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r8.orientation
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r0 != r1) goto L10
            r6 = 1
            r7 = 0
            r4 = 0
            r5 = 0
            r2 = r9
            long r9 = androidx.compose.ui.unit.Velocity.m6532copyOhffZ5M$default(r2, r4, r5, r6, r7)
            goto L19
        L10:
            r4 = 2
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r9
            long r9 = androidx.compose.ui.unit.Velocity.m6532copyOhffZ5M$default(r0, r2, r3, r4, r5)
        L19:
            return r9
    }

    /* renamed from: toFloat-TH1AsA0  reason: not valid java name */
    private final float m491toFloatTH1AsA0(long r3) {
            r2 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r2.orientation
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r0 != r1) goto Lb
            float r3 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r3)
            goto Lf
        Lb:
            float r3 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r3)
        Lf:
            return r3
    }

    /* renamed from: update-QWom1Mo  reason: not valid java name */
    private final long m492updateQWom1Mo(long r9, float r11) {
            r8 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r8.orientation
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r0 != r1) goto L10
            r6 = 2
            r7 = 0
            r5 = 0
            r2 = r9
            r4 = r11
            long r9 = androidx.compose.ui.unit.Velocity.m6532copyOhffZ5M$default(r2, r4, r5, r6, r7)
            goto L19
        L10:
            r4 = 1
            r5 = 0
            r2 = 0
            r0 = r9
            r3 = r11
            long r9 = androidx.compose.ui.unit.Velocity.m6532copyOhffZ5M$default(r0, r2, r3, r4, r5)
        L19:
            return r9
    }

    /* renamed from: doFlingAnimation-QWom1Mo  reason: not valid java name */
    public final java.lang.Object m493doFlingAnimationQWom1Mo(long r12, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r14) {
            r11 = this;
            boolean r0 = r14 instanceof androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1
            if (r0 == 0) goto L14
            r0 = r14
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1 r0 = (androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r14 = r0.label
            int r14 = r14 - r2
            r0.label = r14
            goto L19
        L14:
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1 r0 = new androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$1
            r0.<init>(r11, r14)
        L19:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r12 = r0.L$0
            kotlin.jvm.internal.Ref$LongRef r12 = (kotlin.jvm.internal.Ref.LongRef) r12
            kotlin.ResultKt.throwOnFailure(r14)
            goto L5a
        L2e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L36:
            kotlin.ResultKt.throwOnFailure(r14)
            kotlin.jvm.internal.Ref$LongRef r14 = new kotlin.jvm.internal.Ref$LongRef
            r14.<init>()
            r14.element = r12
            androidx.compose.foundation.MutatePriority r2 = androidx.compose.foundation.MutatePriority.Default
            androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2 r10 = new androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2
            r9 = 0
            r4 = r10
            r5 = r11
            r6 = r14
            r7 = r12
            r4.<init>(r5, r6, r7, r9)
            kotlin.jvm.functions.Function2 r10 = (kotlin.jvm.functions.Function2) r10
            r0.L$0 = r14
            r0.label = r3
            java.lang.Object r12 = r11.scroll(r2, r10, r0)
            if (r12 != r1) goto L59
            return r1
        L59:
            r12 = r14
        L5a:
            long r12 = r12.element
            androidx.compose.ui.unit.Velocity r12 = androidx.compose.ui.unit.Velocity.m6527boximpl(r12)
            return r12
    }

    public final boolean isVertical() {
            r2 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r2.orientation
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Vertical
            if (r0 != r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    /* renamed from: onDragStopped-sF-c-tU  reason: not valid java name */
    public final java.lang.Object m494onDragStoppedsFctU(long r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r3 = this;
            long r4 = r3.m490singleAxisVelocityAH228Gc(r4)
            androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1 r0 = new androidx.compose.foundation.gestures.ScrollingLogic$onDragStopped$performFling$1
            r1 = 0
            r0.<init>(r3, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.foundation.OverscrollEffect r1 = r3.overscrollEffect
            if (r1 == 0) goto L24
            boolean r2 = r3.getShouldDispatchOverscroll()
            if (r2 == 0) goto L24
            java.lang.Object r4 = r1.mo217applyToFlingBMRW4eQ(r4, r0, r6)
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r5) goto L21
            return r4
        L21:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L24:
            androidx.compose.ui.unit.Velocity r4 = androidx.compose.ui.unit.Velocity.m6527boximpl(r4)
            java.lang.Object r4 = r0.invoke(r4, r6)
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r5) goto L33
            return r4
        L33:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
    }

    /* renamed from: performRawScroll-MK-Hz9U  reason: not valid java name */
    public final long m495performRawScrollMKHz9U(long r2) {
            r1 = this;
            androidx.compose.foundation.gestures.ScrollableState r0 = r1.scrollableState
            boolean r0 = r0.isScrollInProgress()
            if (r0 == 0) goto Lf
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3615getZeroF1C5BW0()
            goto L25
        Lf:
            androidx.compose.foundation.gestures.ScrollableState r0 = r1.scrollableState
            float r2 = r1.m498toFloatk4lQ0M(r2)
            float r2 = r1.reverseIfNeeded(r2)
            float r2 = r0.dispatchRawDelta(r2)
            float r2 = r1.reverseIfNeeded(r2)
            long r2 = r1.m499toOffsettuRUvjQ(r2)
        L25:
            return r2
    }

    public final float reverseIfNeeded(float r2) {
            r1 = this;
            boolean r0 = r1.reverseDirection
            if (r0 == 0) goto L7
            r0 = -1
            float r0 = (float) r0
            float r2 = r2 * r0
        L7:
            return r2
    }

    /* renamed from: reverseIfNeeded-MK-Hz9U  reason: not valid java name */
    public final long m496reverseIfNeededMKHz9U(long r2) {
            r1 = this;
            boolean r0 = r1.reverseDirection
            if (r0 == 0) goto La
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            long r2 = androidx.compose.ui.geometry.Offset.m3606timestuRUvjQ(r2, r0)
        La:
            return r2
    }

    public final java.lang.Object scroll(androidx.compose.foundation.MutatePriority r4, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.NestedScrollScope, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
            r3 = this;
            androidx.compose.foundation.gestures.ScrollableState r0 = r3.scrollableState
            androidx.compose.foundation.gestures.ScrollingLogic$scroll$2 r1 = new androidx.compose.foundation.gestures.ScrollingLogic$scroll$2
            r2 = 0
            r1.<init>(r3, r5, r2)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.Object r4 = r0.scroll(r4, r1, r6)
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r5) goto L15
            return r4
        L15:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
    }

    public final boolean shouldScrollImmediately() {
            r2 = this;
            androidx.compose.foundation.gestures.ScrollableState r0 = r2.scrollableState
            boolean r0 = r0.isScrollInProgress()
            if (r0 != 0) goto L15
            androidx.compose.foundation.OverscrollEffect r0 = r2.overscrollEffect
            r1 = 0
            if (r0 == 0) goto L12
            boolean r0 = r0.isInProgress()
            goto L13
        L12:
            r0 = r1
        L13:
            if (r0 == 0) goto L16
        L15:
            r1 = 1
        L16:
            return r1
    }

    /* renamed from: singleAxisOffset-MK-Hz9U  reason: not valid java name */
    public final long m497singleAxisOffsetMKHz9U(long r9) {
            r8 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r8.orientation
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r0 != r1) goto L10
            r6 = 1
            r7 = 0
            r4 = 0
            r5 = 0
            r2 = r9
            long r9 = androidx.compose.ui.geometry.Offset.m3593copydBAh8RU$default(r2, r4, r5, r6, r7)
            goto L19
        L10:
            r4 = 2
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r9
            long r9 = androidx.compose.ui.geometry.Offset.m3593copydBAh8RU$default(r0, r2, r3, r4, r5)
        L19:
            return r9
    }

    /* renamed from: toFloat-k-4lQ0M  reason: not valid java name */
    public final float m498toFloatk4lQ0M(long r3) {
            r2 = this;
            androidx.compose.foundation.gestures.Orientation r0 = r2.orientation
            androidx.compose.foundation.gestures.Orientation r1 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r0 != r1) goto Lb
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            goto Lf
        Lb:
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
        Lf:
            return r3
    }

    /* renamed from: toOffset-tuRUvjQ  reason: not valid java name */
    public final long m499toOffsettuRUvjQ(float r4) {
            r3 = this;
            r0 = 0
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r1 != 0) goto Lc
            androidx.compose.ui.geometry.Offset$Companion r4 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r4.m3615getZeroF1C5BW0()
            goto L1b
        Lc:
            androidx.compose.foundation.gestures.Orientation r1 = r3.orientation
            androidx.compose.foundation.gestures.Orientation r2 = androidx.compose.foundation.gestures.Orientation.Horizontal
            if (r1 != r2) goto L17
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r4, r0)
            goto L1b
        L17:
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r4)
        L1b:
            return r0
    }

    public final boolean update(androidx.compose.foundation.gestures.ScrollableState r3, androidx.compose.foundation.gestures.Orientation r4, androidx.compose.foundation.OverscrollEffect r5, boolean r6, androidx.compose.foundation.gestures.FlingBehavior r7, androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r8) {
            r2 = this;
            androidx.compose.foundation.gestures.ScrollableState r0 = r2.scrollableState
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            r1 = 1
            if (r0 != 0) goto Ld
            r2.scrollableState = r3
            r3 = r1
            goto Le
        Ld:
            r3 = 0
        Le:
            r2.overscrollEffect = r5
            androidx.compose.foundation.gestures.Orientation r5 = r2.orientation
            if (r5 == r4) goto L17
            r2.orientation = r4
            r3 = r1
        L17:
            boolean r4 = r2.reverseDirection
            if (r4 == r6) goto L1e
            r2.reverseDirection = r6
            goto L1f
        L1e:
            r1 = r3
        L1f:
            r2.flingBehavior = r7
            r2.nestedScrollDispatcher = r8
            return r1
    }
}
