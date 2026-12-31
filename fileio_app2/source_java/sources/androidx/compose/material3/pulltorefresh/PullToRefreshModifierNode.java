package androidx.compose.material3.pulltorefresh;
/* compiled from: PullToRefresh.kt */
@kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B3\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u000e\u00106\u001a\u00020\bH\u0082@¢\u0006\u0002\u00107J\u000e\u00108\u001a\u00020\bH\u0082@¢\u0006\u0002\u00107J\b\u00109\u001a\u00020\u0010H\u0002J\u001a\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020;H\u0002ø\u0001\u0000¢\u0006\u0004\b=\u0010>J\b\u0010?\u001a\u00020\bH\u0016J*\u0010@\u001a\u00020;2\u0006\u0010A\u001a\u00020;2\u0006\u0010<\u001a\u00020;2\u0006\u0010B\u001a\u00020CH\u0016ø\u0001\u0000¢\u0006\u0004\bD\u0010EJ\u001b\u0010F\u001a\u00020G2\u0006\u0010<\u001a\u00020GH\u0096@ø\u0001\u0000¢\u0006\u0004\bH\u0010IJ\"\u0010J\u001a\u00020;2\u0006\u0010<\u001a\u00020;2\u0006\u0010B\u001a\u00020CH\u0016ø\u0001\u0000¢\u0006\u0004\bK\u0010LJ\u0016\u0010M\u001a\u00020\u00102\u0006\u0010N\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010OJ\u0006\u0010P\u001a\u00020\bR\u0014\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R+\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u001b\"\u0004\b\u001e\u0010\u001dR\u000e\u0010\u001f\u001a\u00020 X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\u0012R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\f\u001a\u00020\rX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010-\u001a\u0004\b+\u0010\u0012\"\u0004\b,\u0010\u0017R\u0014\u0010.\u001a\u00020/8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R+\u00102\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b5\u0010\u0019\u001a\u0004\b3\u0010\u0012\"\u0004\b4\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Q"}, d2 = {"Landroidx/compose/material3/pulltorefresh/PullToRefreshModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "isRefreshing", "", "onRefresh", "Lkotlin/Function0;", "", "enabled", "state", "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "threshold", "Landroidx/compose/ui/unit/Dp;", "(ZLkotlin/jvm/functions/Function0;ZLandroidx/compose/material3/pulltorefresh/PullToRefreshState;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "adjustedDistancePulled", "", "getAdjustedDistancePulled", "()F", "<set-?>", "distancePulled", "getDistancePulled", "setDistancePulled", "(F)V", "distancePulled$delegate", "Landroidx/compose/runtime/MutableFloatState;", "getEnabled", "()Z", "setEnabled", "(Z)V", "setRefreshing", "nestedScrollNode", "Landroidx/compose/ui/node/DelegatableNode;", "getOnRefresh", "()Lkotlin/jvm/functions/Function0;", "setOnRefresh", "(Lkotlin/jvm/functions/Function0;)V", "progress", "getProgress", "getState", "()Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "setState", "(Landroidx/compose/material3/pulltorefresh/PullToRefreshState;)V", "getThreshold-D9Ej5fM", "setThreshold-0680j_4", "F", "thresholdPx", "", "getThresholdPx", "()I", "verticalOffset", "getVerticalOffset", "setVerticalOffset", "verticalOffset$delegate", "animateToHidden", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "animateToThreshold", "calculateVerticalOffset", "consumeAvailableOffset", "Landroidx/compose/ui/geometry/Offset;", "available", "consumeAvailableOffset-MK-Hz9U", "(J)J", "onAttach", "onPostScroll", "consumed", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPostScroll-DzOQY0M", "(JJI)J", "onPreFling", "Landroidx/compose/ui/unit/Velocity;", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreScroll", "onPreScroll-OzD1aCk", "(JI)J", "onRelease", "velocity", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "update", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PullToRefreshModifierNode extends androidx.compose.ui.node.DelegatingNode implements androidx.compose.ui.node.CompositionLocalConsumerModifierNode, androidx.compose.ui.input.nestedscroll.NestedScrollConnection {
    public static final int $stable = 8;
    private final androidx.compose.runtime.MutableFloatState distancePulled$delegate;
    private boolean enabled;
    private boolean isRefreshing;
    private androidx.compose.ui.node.DelegatableNode nestedScrollNode;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onRefresh;
    private androidx.compose.material3.pulltorefresh.PullToRefreshState state;
    private float threshold;
    private final androidx.compose.runtime.MutableFloatState verticalOffset$delegate;

    static {
            return
    }

    private PullToRefreshModifierNode(boolean r1, kotlin.jvm.functions.Function0<kotlin.Unit> r2, boolean r3, androidx.compose.material3.pulltorefresh.PullToRefreshState r4, float r5) {
            r0 = this;
            r0.<init>()
            r0.isRefreshing = r1
            r0.onRefresh = r2
            r0.enabled = r3
            r0.state = r4
            r0.threshold = r5
            r1 = r0
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r1 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) r1
            r2 = 0
            androidx.compose.ui.node.DelegatableNode r1 = androidx.compose.ui.input.nestedscroll.NestedScrollNodeKt.nestedScrollModifierNode(r1, r2)
            r0.nestedScrollNode = r1
            r1 = 0
            androidx.compose.runtime.MutableFloatState r2 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r1)
            r0.verticalOffset$delegate = r2
            androidx.compose.runtime.MutableFloatState r1 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r1)
            r0.distancePulled$delegate = r1
            return
    }

    public /* synthetic */ PullToRefreshModifierNode(boolean r1, kotlin.jvm.functions.Function0 r2, boolean r3, androidx.compose.material3.pulltorefresh.PullToRefreshState r4, float r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ java.lang.Object access$animateToHidden(androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.animateToHidden(r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$animateToThreshold(androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode r0, kotlin.coroutines.Continuation r1) {
            java.lang.Object r0 = r0.animateToThreshold(r1)
            return r0
    }

    public static final /* synthetic */ int access$getThresholdPx(androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode r0) {
            int r0 = r0.getThresholdPx()
            return r0
    }

    public static final /* synthetic */ float access$getVerticalOffset(androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode r0) {
            float r0 = r0.getVerticalOffset()
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$onRelease(androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode r0, float r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = r0.onRelease(r1, r2)
            return r0
    }

    private final java.lang.Object animateToHidden(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$animateToHidden$1
            if (r0 == 0) goto L14
            r0 = r5
            androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$animateToHidden$1 r0 = (androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$animateToHidden$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$animateToHidden$1 r0 = new androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$animateToHidden$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode r0 = (androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L47
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            androidx.compose.material3.pulltorefresh.PullToRefreshState r5 = r4.state
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r5.animateToHidden(r0)
            if (r5 != r1) goto L46
            return r1
        L46:
            r0 = r4
        L47:
            r5 = 0
            r0.setDistancePulled(r5)
            r0.setVerticalOffset(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
    }

    private final java.lang.Object animateToThreshold(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$animateToThreshold$1
            if (r0 == 0) goto L14
            r0 = r5
            androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$animateToThreshold$1 r0 = (androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$animateToThreshold$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$animateToThreshold$1 r0 = new androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$animateToThreshold$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode r0 = (androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L47
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            androidx.compose.material3.pulltorefresh.PullToRefreshState r5 = r4.state
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r5.animateToThreshold(r0)
            if (r5 != r1) goto L46
            return r1
        L46:
            r0 = r4
        L47:
            int r5 = r0.getThresholdPx()
            float r5 = (float) r5
            r0.setDistancePulled(r5)
            int r5 = r0.getThresholdPx()
            float r5 = (float) r5
            r0.setVerticalOffset(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
    }

    private final float calculateVerticalOffset() {
            r5 = this;
            float r0 = r5.getAdjustedDistancePulled()
            int r1 = r5.getThresholdPx()
            float r1 = (float) r1
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L12
            float r0 = r5.getAdjustedDistancePulled()
            goto L3c
        L12:
            float r0 = r5.getProgress()
            float r0 = java.lang.Math.abs(r0)
            r1 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 - r1
            r1 = 0
            r2 = 1073741824(0x40000000, float:2.0)
            float r0 = kotlin.ranges.RangesKt.coerceIn(r0, r1, r2)
            double r1 = (double) r0
            r3 = 2
            double r3 = (double) r3
            double r1 = java.lang.Math.pow(r1, r3)
            float r1 = (float) r1
            r2 = 4
            float r2 = (float) r2
            float r1 = r1 / r2
            float r0 = r0 - r1
            int r1 = r5.getThresholdPx()
            float r1 = (float) r1
            float r1 = r1 * r0
            int r0 = r5.getThresholdPx()
            float r0 = (float) r0
            float r0 = r0 + r1
        L3c:
            return r0
    }

    /* renamed from: consumeAvailableOffset-MK-Hz9U  reason: not valid java name */
    private final long m2681consumeAvailableOffsetMKHz9U(long r3) {
            r2 = this;
            boolean r0 = r2.isRefreshing
            r1 = 0
            if (r0 == 0) goto L7
            r4 = r1
            goto L24
        L7:
            float r0 = r2.getDistancePulled()
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            float r0 = r0 + r3
            float r3 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r1)
            float r4 = r2.getDistancePulled()
            float r4 = r3 - r4
            r2.setDistancePulled(r3)
            float r3 = r2.calculateVerticalOffset()
            r2.setVerticalOffset(r3)
        L24:
            long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r1, r4)
            return r3
    }

    private final float getAdjustedDistancePulled() {
            r2 = this;
            float r0 = r2.getDistancePulled()
            r1 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 * r1
            return r0
    }

    private final float getDistancePulled() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.distancePulled$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    private final float getProgress() {
            r2 = this;
            float r0 = r2.getAdjustedDistancePulled()
            int r1 = r2.getThresholdPx()
            float r1 = (float) r1
            float r0 = r0 / r1
            return r0
    }

    private final int getThresholdPx() {
            r2 = this;
            r0 = r2
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r0 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r0
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            java.lang.Object r0 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r0, r1)
            androidx.compose.ui.unit.Density r0 = (androidx.compose.ui.unit.Density) r0
            float r1 = r2.threshold
            int r0 = r0.mo367roundToPx0680j_4(r1)
            return r0
    }

    private final float getVerticalOffset() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.verticalOffset$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    private final java.lang.Object onRelease(float r7, kotlin.coroutines.Continuation<? super java.lang.Float> r8) {
            r6 = this;
            boolean r0 = r8 instanceof androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onRelease$1
            if (r0 == 0) goto L14
            r0 = r8
            androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onRelease$1 r0 = (androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onRelease$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onRelease$1 r0 = new androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onRelease$1
            r0.<init>(r6, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L46
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            float r7 = r0.F$0
            java.lang.Object r0 = r0.L$0
            androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode r0 = (androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L81
        L34:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3c:
            float r7 = r0.F$0
            java.lang.Object r0 = r0.L$0
            androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode r0 = (androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6d
        L46:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r6.isRefreshing
            if (r8 == 0) goto L52
            java.lang.Float r7 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r5)
            return r7
        L52:
            float r8 = r6.getAdjustedDistancePulled()
            int r2 = r6.getThresholdPx()
            float r2 = (float) r2
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r8 <= 0) goto L73
            r0.L$0 = r6
            r0.F$0 = r7
            r0.label = r4
            java.lang.Object r8 = r6.animateToThreshold(r0)
            if (r8 != r1) goto L6c
            return r1
        L6c:
            r0 = r6
        L6d:
            kotlin.jvm.functions.Function0<kotlin.Unit> r8 = r0.onRefresh
            r8.invoke()
            goto L81
        L73:
            r0.L$0 = r6
            r0.F$0 = r7
            r0.label = r3
            java.lang.Object r8 = r6.animateToHidden(r0)
            if (r8 != r1) goto L80
            return r1
        L80:
            r0 = r6
        L81:
            float r8 = r0.getDistancePulled()
            int r8 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r8 != 0) goto L8b
        L89:
            r7 = r5
            goto L90
        L8b:
            int r8 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r8 >= 0) goto L90
            goto L89
        L90:
            r0.setDistancePulled(r5)
            java.lang.Float r7 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r7)
            return r7
    }

    private final void setDistancePulled(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.distancePulled$delegate
            r0.setFloatValue(r2)
            return
    }

    private final void setVerticalOffset(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.verticalOffset$delegate
            r0.setFloatValue(r2)
            return
    }

    public final boolean getEnabled() {
            r1 = this;
            boolean r0 = r1.enabled
            return r0
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getOnRefresh() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onRefresh
            return r0
    }

    public final androidx.compose.material3.pulltorefresh.PullToRefreshState getState() {
            r1 = this;
            androidx.compose.material3.pulltorefresh.PullToRefreshState r0 = r1.state
            return r0
    }

    /* renamed from: getThreshold-D9Ej5fM  reason: not valid java name */
    public final float m2682getThresholdD9Ej5fM() {
            r1 = this;
            float r0 = r1.threshold
            return r0
    }

    public final boolean isRefreshing() {
            r1 = this;
            boolean r0 = r1.isRefreshing
            return r0
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r7 = this;
            androidx.compose.ui.node.DelegatableNode r0 = r7.nestedScrollNode
            r7.delegate(r0)
            kotlinx.coroutines.CoroutineScope r1 = r7.getCoroutineScope()
            androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onAttach$1 r0 = new androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onAttach$1
            r2 = 0
            r0.<init>(r7, r2)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 3
            r6 = 0
            r3 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPostScroll-DzOQY0M */
    public long mo483onPostScrollDzOQY0M(long r7, long r9, int r11) {
            r6 = this;
            androidx.compose.material3.pulltorefresh.PullToRefreshState r7 = r6.state
            boolean r7 = r7.isAnimating()
            if (r7 == 0) goto Lf
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3615getZeroF1C5BW0()
            goto L45
        Lf:
            boolean r7 = r6.enabled
            if (r7 != 0) goto L1a
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3615getZeroF1C5BW0()
            goto L45
        L1a:
            androidx.compose.ui.input.nestedscroll.NestedScrollSource$Companion r7 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion
            int r7 = r7.m4941getUserInputWNlRxjI()
            boolean r7 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.m4929equalsimpl0(r11, r7)
            if (r7 == 0) goto L3f
            long r7 = r6.m2681consumeAvailableOffsetMKHz9U(r9)
            kotlinx.coroutines.CoroutineScope r0 = r6.getCoroutineScope()
            androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onPostScroll$1 r9 = new androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onPostScroll$1
            r10 = 0
            r9.<init>(r6, r10)
            r3 = r9
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = 3
            r5 = 0
            r1 = 0
            r2 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            goto L45
        L3f:
            androidx.compose.ui.geometry.Offset$Companion r7 = androidx.compose.ui.geometry.Offset.Companion
            long r7 = r7.m3615getZeroF1C5BW0()
        L45:
            return r7
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreFling-QWom1Mo */
    public java.lang.Object mo756onPreFlingQWom1Mo(long r5, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r7) {
            r4 = this;
            boolean r0 = r7 instanceof androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onPreFling$1
            if (r0 == 0) goto L14
            r0 = r7
            androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onPreFling$1 r0 = (androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onPreFling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onPreFling$1 r0 = new androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$onPreFling$1
            r0.<init>(r4, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            float r5 = r0.F$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L48
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            float r5 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r5)
            r6 = 0
            r0.F$0 = r6
            r0.label = r3
            java.lang.Object r7 = r4.onRelease(r5, r0)
            if (r7 != r1) goto L47
            return r1
        L47:
            r5 = r6
        L48:
            java.lang.Number r7 = (java.lang.Number) r7
            float r6 = r7.floatValue()
            long r5 = androidx.compose.ui.unit.VelocityKt.Velocity(r5, r6)
            androidx.compose.ui.unit.Velocity r5 = androidx.compose.ui.unit.Velocity.m6527boximpl(r5)
            return r5
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    /* renamed from: onPreScroll-OzD1aCk */
    public long mo757onPreScrollOzD1aCk(long r2, int r4) {
            r1 = this;
            androidx.compose.material3.pulltorefresh.PullToRefreshState r0 = r1.state
            boolean r0 = r0.isAnimating()
            if (r0 == 0) goto Lf
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3615getZeroF1C5BW0()
            goto L3a
        Lf:
            boolean r0 = r1.enabled
            if (r0 != 0) goto L1a
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3615getZeroF1C5BW0()
            goto L3a
        L1a:
            androidx.compose.ui.input.nestedscroll.NestedScrollSource$Companion r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion
            int r0 = r0.m4941getUserInputWNlRxjI()
            boolean r4 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.m4929equalsimpl0(r4, r0)
            if (r4 == 0) goto L34
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r2)
            r0 = 0
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 >= 0) goto L34
            long r2 = r1.m2681consumeAvailableOffsetMKHz9U(r2)
            goto L3a
        L34:
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3615getZeroF1C5BW0()
        L3a:
            return r2
    }

    public final void setEnabled(boolean r1) {
            r0 = this;
            r0.enabled = r1
            return
    }

    public final void setOnRefresh(kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
            r0 = this;
            r0.onRefresh = r1
            return
    }

    public final void setRefreshing(boolean r1) {
            r0 = this;
            r0.isRefreshing = r1
            return
    }

    public final void setState(androidx.compose.material3.pulltorefresh.PullToRefreshState r1) {
            r0 = this;
            r0.state = r1
            return
    }

    /* renamed from: setThreshold-0680j_4  reason: not valid java name */
    public final void m2683setThreshold0680j_4(float r1) {
            r0 = this;
            r0.threshold = r1
            return
    }

    public final void update() {
            r6 = this;
            kotlinx.coroutines.CoroutineScope r0 = r6.getCoroutineScope()
            androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$update$1 r1 = new androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode$update$1
            r2 = 0
            r1.<init>(r6, r2)
            r3 = r1
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = 3
            r5 = 0
            r1 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            return
    }
}
