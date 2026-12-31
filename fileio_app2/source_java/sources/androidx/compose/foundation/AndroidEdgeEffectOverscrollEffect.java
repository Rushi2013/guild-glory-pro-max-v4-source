package androidx.compose.foundation;
/* compiled from: AndroidOverscroll.android.kt */
@kotlin.Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010#\u001a\u00020\u001fH\u0002J?\u0010$\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020&2\"\u0010'\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0)\u0012\u0006\u0012\u0004\u0018\u00010*0(H\u0096@ø\u0001\u0000¢\u0006\u0004\b+\u0010,J6\u0010-\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020\u001c2\u0006\u0010/\u001a\u0002002\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c02H\u0016ø\u0001\u0000¢\u0006\u0004\b3\u00104J\u0015\u00105\u001a\u00020\u001cH\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u001fH\u0000¢\u0006\u0002\b9J\u001a\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020\u001cH\u0002ø\u0001\u0000¢\u0006\u0004\b=\u0010>J\u001a\u0010?\u001a\u00020;2\u0006\u0010<\u001a\u00020\u001cH\u0002ø\u0001\u0000¢\u0006\u0004\b@\u0010>J\u001a\u0010A\u001a\u00020;2\u0006\u0010<\u001a\u00020\u001cH\u0002ø\u0001\u0000¢\u0006\u0004\bB\u0010>J\u001a\u0010C\u001a\u00020;2\u0006\u0010<\u001a\u00020\u001cH\u0002ø\u0001\u0000¢\u0006\u0004\bD\u0010>J\u001a\u0010E\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u001cH\u0002ø\u0001\u0000¢\u0006\u0004\bF\u0010GJ\b\u0010H\u001a\u00020\u0011H\u0002J\u001a\u0010I\u001a\u00020\u001f2\u0006\u0010J\u001a\u00020\bH\u0000ø\u0001\u0000¢\u0006\u0004\bK\u0010LR\u0016\u0010\u0007\u001a\u00020\bX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\u00118\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0015R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006M"}, d2 = {"Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;", "Landroidx/compose/foundation/OverscrollEffect;", "context", "Landroid/content/Context;", "overscrollConfig", "Landroidx/compose/foundation/OverscrollConfiguration;", "(Landroid/content/Context;Landroidx/compose/foundation/OverscrollConfiguration;)V", "containerSize", "Landroidx/compose/ui/geometry/Size;", "J", "edgeEffectWrapper", "Landroidx/compose/foundation/EdgeEffectWrapper;", "effectModifier", "Landroidx/compose/ui/Modifier;", "getEffectModifier", "()Landroidx/compose/ui/Modifier;", "invalidationEnabled", "", "getInvalidationEnabled$foundation_release$annotations", "()V", "getInvalidationEnabled$foundation_release", "()Z", "setInvalidationEnabled$foundation_release", "(Z)V", "isInProgress", "pointerId", "Landroidx/compose/ui/input/pointer/PointerId;", "pointerPosition", "Landroidx/compose/ui/geometry/Offset;", "redrawSignal", "Landroidx/compose/runtime/MutableState;", "", "getRedrawSignal$foundation_release", "()Landroidx/compose/runtime/MutableState;", "scrollCycleInProgress", "animateToRelease", "applyToFling", "velocity", "Landroidx/compose/ui/unit/Velocity;", "performFling", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "applyToFling-BMRW4eQ", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyToScroll", "delta", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "performScroll", "Lkotlin/Function1;", "applyToScroll-Rhakbz0", "(JILkotlin/jvm/functions/Function1;)J", "displacement", "displacement-F1C5BW0$foundation_release", "()J", "invalidateOverscroll", "invalidateOverscroll$foundation_release", "pullBottom", "", "scroll", "pullBottom-k-4lQ0M", "(J)F", "pullLeft", "pullLeft-k-4lQ0M", "pullRight", "pullRight-k-4lQ0M", "pullTop", "pullTop-k-4lQ0M", "releaseOppositeOverscroll", "releaseOppositeOverscroll-k-4lQ0M", "(J)Z", "stopOverscrollAnimation", "updateSize", "size", "updateSize-uvyYCjk$foundation_release", "(J)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidEdgeEffectOverscrollEffect implements androidx.compose.foundation.OverscrollEffect {
    public static final int $stable = 0;
    private long containerSize;
    private final androidx.compose.foundation.EdgeEffectWrapper edgeEffectWrapper;
    private final androidx.compose.ui.Modifier effectModifier;
    private boolean invalidationEnabled;
    private androidx.compose.ui.input.pointer.PointerId pointerId;
    private androidx.compose.ui.geometry.Offset pointerPosition;
    private final androidx.compose.runtime.MutableState<kotlin.Unit> redrawSignal;
    private boolean scrollCycleInProgress;

    static {
            return
    }

    public AndroidEdgeEffectOverscrollEffect(android.content.Context r5, androidx.compose.foundation.OverscrollConfiguration r6) {
            r4 = this;
            r4.<init>()
            androidx.compose.foundation.EdgeEffectWrapper r0 = new androidx.compose.foundation.EdgeEffectWrapper
            long r1 = r6.m324getGlowColor0d7_KjU()
            int r1 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r1)
            r0.<init>(r5, r1)
            r4.edgeEffectWrapper = r0
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            androidx.compose.runtime.SnapshotMutationPolicy r1 = androidx.compose.runtime.SnapshotStateKt.neverEqualPolicy()
            androidx.compose.runtime.MutableState r5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r5, r1)
            r4.redrawSignal = r5
            r5 = 1
            r4.invalidationEnabled = r5
            androidx.compose.ui.geometry.Size$Companion r5 = androidx.compose.ui.geometry.Size.Companion
            long r1 = r5.m3677getZeroNHjbRc()
            r4.containerSize = r1
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r5 = (androidx.compose.ui.Modifier) r5
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$effectModifier$1 r2 = new androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$effectModifier$1
            r3 = 0
            r2.<init>(r4, r3)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r5, r1, r2)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r1 < r2) goto L59
            androidx.compose.foundation.DrawStretchOverscrollModifier r6 = new androidx.compose.foundation.DrawStretchOverscrollModifier
            boolean r1 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r1 == 0) goto L51
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$special$$inlined$debugInspectorInfo$1 r1 = new androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$special$$inlined$debugInspectorInfo$1
            r1.<init>(r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto L55
        L51:
            kotlin.jvm.functions.Function1 r1 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L55:
            r6.<init>(r4, r0, r1)
            goto L71
        L59:
            androidx.compose.foundation.DrawGlowOverscrollModifier r1 = new androidx.compose.foundation.DrawGlowOverscrollModifier
            boolean r2 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r2 == 0) goto L69
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$special$$inlined$debugInspectorInfo$2 r2 = new androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$special$$inlined$debugInspectorInfo$2
            r2.<init>(r4)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            goto L6d
        L69:
            kotlin.jvm.functions.Function1 r2 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L6d:
            r1.<init>(r4, r0, r6, r2)
            r6 = r1
        L71:
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            androidx.compose.ui.Modifier r5 = r5.then(r6)
            r4.effectModifier = r5
            return
    }

    public static final /* synthetic */ androidx.compose.ui.input.pointer.PointerId access$getPointerId$p(androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r0) {
            androidx.compose.ui.input.pointer.PointerId r0 = r0.pointerId
            return r0
    }

    public static final /* synthetic */ void access$setPointerId$p(androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r0, androidx.compose.ui.input.pointer.PointerId r1) {
            r0.pointerId = r1
            return
    }

    public static final /* synthetic */ void access$setPointerPosition$p(androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r0, androidx.compose.ui.geometry.Offset r1) {
            r0.pointerPosition = r1
            return
    }

    private final void animateToRelease() {
            r5 = this;
            androidx.compose.foundation.EdgeEffectWrapper r0 = r5.edgeEffectWrapper
            android.widget.EdgeEffect r1 = androidx.compose.foundation.EdgeEffectWrapper.access$getTopEffect$p(r0)
            r2 = 0
            if (r1 == 0) goto L11
            r1.onRelease()
            boolean r1 = r1.isFinished()
            goto L12
        L11:
            r1 = r2
        L12:
            android.widget.EdgeEffect r3 = androidx.compose.foundation.EdgeEffectWrapper.access$getBottomEffect$p(r0)
            r4 = 1
            if (r3 == 0) goto L28
            r3.onRelease()
            boolean r3 = r3.isFinished()
            if (r3 != 0) goto L27
            if (r1 == 0) goto L25
            goto L27
        L25:
            r1 = r2
            goto L28
        L27:
            r1 = r4
        L28:
            android.widget.EdgeEffect r3 = androidx.compose.foundation.EdgeEffectWrapper.access$getLeftEffect$p(r0)
            if (r3 == 0) goto L3d
            r3.onRelease()
            boolean r3 = r3.isFinished()
            if (r3 != 0) goto L3c
            if (r1 == 0) goto L3a
            goto L3c
        L3a:
            r1 = r2
            goto L3d
        L3c:
            r1 = r4
        L3d:
            android.widget.EdgeEffect r0 = androidx.compose.foundation.EdgeEffectWrapper.access$getRightEffect$p(r0)
            if (r0 == 0) goto L50
            r0.onRelease()
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto L4e
            if (r1 == 0) goto L4f
        L4e:
            r2 = r4
        L4f:
            r1 = r2
        L50:
            if (r1 == 0) goto L55
            r5.invalidateOverscroll$foundation_release()
        L55:
            return
    }

    public static /* synthetic */ void getInvalidationEnabled$foundation_release$annotations() {
            return
    }

    /* renamed from: pullBottom-k-4lQ0M  reason: not valid java name */
    private final float m212pullBottomk4lQ0M(long r6) {
            r5 = this;
            long r0 = r5.m219displacementF1C5BW0$foundation_release()
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r6)
            long r2 = r5.containerSize
            float r2 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r2)
            float r1 = r1 / r2
            androidx.compose.foundation.EdgeEffectWrapper r2 = r5.edgeEffectWrapper
            android.widget.EdgeEffect r2 = r2.getOrCreateBottomEffect()
            androidx.compose.foundation.EdgeEffectCompat r3 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            float r1 = -r1
            r4 = 1
            float r4 = (float) r4
            float r4 = r4 - r0
            float r0 = r3.onPullDistanceCompat(r2, r1, r4)
            float r0 = -r0
            long r3 = r5.containerSize
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r3)
            float r0 = r0 * r1
            androidx.compose.foundation.EdgeEffectCompat r1 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            float r1 = r1.getDistanceCompat(r2)
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L37
            goto L3b
        L37:
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r6)
        L3b:
            return r0
    }

    /* renamed from: pullLeft-k-4lQ0M  reason: not valid java name */
    private final float m213pullLeftk4lQ0M(long r6) {
            r5 = this;
            long r0 = r5.m219displacementF1C5BW0$foundation_release()
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
            long r2 = r5.containerSize
            float r2 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r2)
            float r1 = r1 / r2
            androidx.compose.foundation.EdgeEffectWrapper r2 = r5.edgeEffectWrapper
            android.widget.EdgeEffect r2 = r2.getOrCreateLeftEffect()
            androidx.compose.foundation.EdgeEffectCompat r3 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            r4 = 1
            float r4 = (float) r4
            float r4 = r4 - r0
            float r0 = r3.onPullDistanceCompat(r2, r1, r4)
            long r3 = r5.containerSize
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r3)
            float r0 = r0 * r1
            androidx.compose.foundation.EdgeEffectCompat r1 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            float r1 = r1.getDistanceCompat(r2)
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L35
            goto L39
        L35:
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
        L39:
            return r0
    }

    /* renamed from: pullRight-k-4lQ0M  reason: not valid java name */
    private final float m214pullRightk4lQ0M(long r6) {
            r5 = this;
            long r0 = r5.m219displacementF1C5BW0$foundation_release()
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
            long r2 = r5.containerSize
            float r2 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r2)
            float r1 = r1 / r2
            androidx.compose.foundation.EdgeEffectWrapper r2 = r5.edgeEffectWrapper
            android.widget.EdgeEffect r2 = r2.getOrCreateRightEffect()
            androidx.compose.foundation.EdgeEffectCompat r3 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            float r1 = -r1
            float r0 = r3.onPullDistanceCompat(r2, r1, r0)
            float r0 = -r0
            long r3 = r5.containerSize
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r3)
            float r0 = r0 * r1
            androidx.compose.foundation.EdgeEffectCompat r1 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            float r1 = r1.getDistanceCompat(r2)
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L34
            goto L38
        L34:
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r6)
        L38:
            return r0
    }

    /* renamed from: pullTop-k-4lQ0M  reason: not valid java name */
    private final float m215pullTopk4lQ0M(long r6) {
            r5 = this;
            long r0 = r5.m219displacementF1C5BW0$foundation_release()
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r6)
            long r2 = r5.containerSize
            float r2 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r2)
            float r1 = r1 / r2
            androidx.compose.foundation.EdgeEffectWrapper r2 = r5.edgeEffectWrapper
            android.widget.EdgeEffect r2 = r2.getOrCreateTopEffect()
            androidx.compose.foundation.EdgeEffectCompat r3 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            float r0 = r3.onPullDistanceCompat(r2, r1, r0)
            long r3 = r5.containerSize
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r3)
            float r0 = r0 * r1
            androidx.compose.foundation.EdgeEffectCompat r1 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            float r1 = r1.getDistanceCompat(r2)
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L32
            goto L36
        L32:
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r6)
        L36:
            return r0
    }

    /* renamed from: releaseOppositeOverscroll-k-4lQ0M  reason: not valid java name */
    private final boolean m216releaseOppositeOverscrollk4lQ0M(long r8) {
            r7 = this;
            androidx.compose.foundation.EdgeEffectWrapper r0 = r7.edgeEffectWrapper
            boolean r0 = r0.isLeftAnimating()
            r1 = 1
            r2 = 0
            r3 = 0
            if (r0 == 0) goto L2a
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r8)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L2a
            androidx.compose.foundation.EdgeEffectCompat r0 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            androidx.compose.foundation.EdgeEffectWrapper r4 = r7.edgeEffectWrapper
            android.widget.EdgeEffect r4 = r4.getOrCreateLeftEffect()
            float r5 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r8)
            r0.onReleaseWithOppositeDelta(r4, r5)
            androidx.compose.foundation.EdgeEffectWrapper r0 = r7.edgeEffectWrapper
            boolean r0 = r0.isLeftAnimating()
            r0 = r0 ^ r1
            goto L2b
        L2a:
            r0 = r3
        L2b:
            androidx.compose.foundation.EdgeEffectWrapper r4 = r7.edgeEffectWrapper
            boolean r4 = r4.isRightAnimating()
            if (r4 == 0) goto L58
            float r4 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r8)
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 <= 0) goto L58
            androidx.compose.foundation.EdgeEffectCompat r4 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            androidx.compose.foundation.EdgeEffectWrapper r5 = r7.edgeEffectWrapper
            android.widget.EdgeEffect r5 = r5.getOrCreateRightEffect()
            float r6 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r8)
            r4.onReleaseWithOppositeDelta(r5, r6)
            if (r0 != 0) goto L57
            androidx.compose.foundation.EdgeEffectWrapper r0 = r7.edgeEffectWrapper
            boolean r0 = r0.isRightAnimating()
            if (r0 != 0) goto L55
            goto L57
        L55:
            r0 = r3
            goto L58
        L57:
            r0 = r1
        L58:
            androidx.compose.foundation.EdgeEffectWrapper r4 = r7.edgeEffectWrapper
            boolean r4 = r4.isTopAnimating()
            if (r4 == 0) goto L85
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r8)
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 >= 0) goto L85
            androidx.compose.foundation.EdgeEffectCompat r4 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            androidx.compose.foundation.EdgeEffectWrapper r5 = r7.edgeEffectWrapper
            android.widget.EdgeEffect r5 = r5.getOrCreateTopEffect()
            float r6 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r8)
            r4.onReleaseWithOppositeDelta(r5, r6)
            if (r0 != 0) goto L84
            androidx.compose.foundation.EdgeEffectWrapper r0 = r7.edgeEffectWrapper
            boolean r0 = r0.isTopAnimating()
            if (r0 != 0) goto L82
            goto L84
        L82:
            r0 = r3
            goto L85
        L84:
            r0 = r1
        L85:
            androidx.compose.foundation.EdgeEffectWrapper r4 = r7.edgeEffectWrapper
            boolean r4 = r4.isBottomAnimating()
            if (r4 == 0) goto Lb1
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r8)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 <= 0) goto Lb1
            androidx.compose.foundation.EdgeEffectCompat r2 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            androidx.compose.foundation.EdgeEffectWrapper r4 = r7.edgeEffectWrapper
            android.widget.EdgeEffect r4 = r4.getOrCreateBottomEffect()
            float r8 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r8)
            r2.onReleaseWithOppositeDelta(r4, r8)
            if (r0 != 0) goto Lb0
            androidx.compose.foundation.EdgeEffectWrapper r8 = r7.edgeEffectWrapper
            boolean r8 = r8.isBottomAnimating()
            if (r8 != 0) goto Laf
            goto Lb0
        Laf:
            r1 = r3
        Lb0:
            r0 = r1
        Lb1:
            return r0
    }

    private final boolean stopOverscrollAnimation() {
            r4 = this;
            androidx.compose.foundation.EdgeEffectWrapper r0 = r4.edgeEffectWrapper
            boolean r0 = r0.isLeftStretched()
            r1 = 1
            if (r0 == 0) goto L14
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r0.m3615getZeroF1C5BW0()
            r4.m213pullLeftk4lQ0M(r2)
            r0 = r1
            goto L15
        L14:
            r0 = 0
        L15:
            androidx.compose.foundation.EdgeEffectWrapper r2 = r4.edgeEffectWrapper
            boolean r2 = r2.isRightStretched()
            if (r2 == 0) goto L27
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r0.m3615getZeroF1C5BW0()
            r4.m214pullRightk4lQ0M(r2)
            r0 = r1
        L27:
            androidx.compose.foundation.EdgeEffectWrapper r2 = r4.edgeEffectWrapper
            boolean r2 = r2.isTopStretched()
            if (r2 == 0) goto L39
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r0.m3615getZeroF1C5BW0()
            r4.m215pullTopk4lQ0M(r2)
            r0 = r1
        L39:
            androidx.compose.foundation.EdgeEffectWrapper r2 = r4.edgeEffectWrapper
            boolean r2 = r2.isBottomStretched()
            if (r2 == 0) goto L4b
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r0.m3615getZeroF1C5BW0()
            r4.m212pullBottomk4lQ0M(r2)
            goto L4c
        L4b:
            r1 = r0
        L4c:
            return r1
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    /* renamed from: applyToFling-BMRW4eQ  reason: not valid java name */
    public java.lang.Object mo217applyToFlingBMRW4eQ(long r11, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.Velocity, ? super kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity>, ? extends java.lang.Object> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
            r10 = this;
            boolean r0 = r14 instanceof androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$applyToFling$1
            if (r0 == 0) goto L14
            r0 = r14
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$applyToFling$1 r0 = (androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$applyToFling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r14 = r0.label
            int r14 = r14 - r2
            r0.label = r14
            goto L19
        L14:
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$applyToFling$1 r0 = new androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$applyToFling$1
            r0.<init>(r10, r14)
        L19:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L41
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            long r11 = r0.J$0
            java.lang.Object r13 = r0.L$0
            androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect r13 = (androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect) r13
            kotlin.ResultKt.throwOnFailure(r14)
            goto L129
        L35:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3d:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L59
        L41:
            kotlin.ResultKt.throwOnFailure(r14)
            long r6 = r10.containerSize
            boolean r14 = androidx.compose.ui.geometry.Size.m3670isEmptyimpl(r6)
            if (r14 == 0) goto L5c
            androidx.compose.ui.unit.Velocity r11 = androidx.compose.ui.unit.Velocity.m6527boximpl(r11)
            r0.label = r4
            java.lang.Object r11 = r13.invoke(r11, r0)
            if (r11 != r1) goto L59
            return r1
        L59:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L5c:
            float r14 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r11)
            int r14 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r14 <= 0) goto L84
            androidx.compose.foundation.EdgeEffectWrapper r14 = r10.edgeEffectWrapper
            boolean r14 = r14.isLeftStretched()
            if (r14 == 0) goto L84
            androidx.compose.foundation.EdgeEffectCompat r14 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            androidx.compose.foundation.EdgeEffectWrapper r2 = r10.edgeEffectWrapper
            android.widget.EdgeEffect r2 = r2.getOrCreateLeftEffect()
            float r4 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r11)
            int r4 = kotlin.math.MathKt.roundToInt(r4)
            r14.onAbsorbCompat(r2, r4)
            float r14 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r11)
            goto Lae
        L84:
            float r14 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r11)
            int r14 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r14 >= 0) goto Lad
            androidx.compose.foundation.EdgeEffectWrapper r14 = r10.edgeEffectWrapper
            boolean r14 = r14.isRightStretched()
            if (r14 == 0) goto Lad
            androidx.compose.foundation.EdgeEffectCompat r14 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            androidx.compose.foundation.EdgeEffectWrapper r2 = r10.edgeEffectWrapper
            android.widget.EdgeEffect r2 = r2.getOrCreateRightEffect()
            float r4 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r11)
            int r4 = kotlin.math.MathKt.roundToInt(r4)
            int r4 = -r4
            r14.onAbsorbCompat(r2, r4)
            float r14 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r11)
            goto Lae
        Lad:
            r14 = r5
        Lae:
            float r2 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r11)
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 <= 0) goto Ld6
            androidx.compose.foundation.EdgeEffectWrapper r2 = r10.edgeEffectWrapper
            boolean r2 = r2.isTopStretched()
            if (r2 == 0) goto Ld6
            androidx.compose.foundation.EdgeEffectCompat r2 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            androidx.compose.foundation.EdgeEffectWrapper r4 = r10.edgeEffectWrapper
            android.widget.EdgeEffect r4 = r4.getOrCreateTopEffect()
            float r6 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r11)
            int r6 = kotlin.math.MathKt.roundToInt(r6)
            r2.onAbsorbCompat(r4, r6)
            float r2 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r11)
            goto L100
        Ld6:
            float r2 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r11)
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 >= 0) goto Lff
            androidx.compose.foundation.EdgeEffectWrapper r2 = r10.edgeEffectWrapper
            boolean r2 = r2.isBottomStretched()
            if (r2 == 0) goto Lff
            androidx.compose.foundation.EdgeEffectCompat r2 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            androidx.compose.foundation.EdgeEffectWrapper r4 = r10.edgeEffectWrapper
            android.widget.EdgeEffect r4 = r4.getOrCreateBottomEffect()
            float r6 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r11)
            int r6 = kotlin.math.MathKt.roundToInt(r6)
            int r6 = -r6
            r2.onAbsorbCompat(r4, r6)
            float r2 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r11)
            goto L100
        Lff:
            r2 = r5
        L100:
            long r6 = androidx.compose.ui.unit.VelocityKt.Velocity(r14, r2)
            androidx.compose.ui.unit.Velocity$Companion r14 = androidx.compose.ui.unit.Velocity.Companion
            long r8 = r14.m6547getZero9UxMQ8M()
            boolean r14 = androidx.compose.ui.unit.Velocity.m6535equalsimpl0(r6, r8)
            if (r14 != 0) goto L113
            r10.invalidateOverscroll$foundation_release()
        L113:
            long r11 = androidx.compose.ui.unit.Velocity.m6539minusAH228Gc(r11, r6)
            androidx.compose.ui.unit.Velocity r14 = androidx.compose.ui.unit.Velocity.m6527boximpl(r11)
            r0.L$0 = r10
            r0.J$0 = r11
            r0.label = r3
            java.lang.Object r14 = r13.invoke(r14, r0)
            if (r14 != r1) goto L128
            return r1
        L128:
            r13 = r10
        L129:
            androidx.compose.ui.unit.Velocity r14 = (androidx.compose.ui.unit.Velocity) r14
            long r0 = r14.m6545unboximpl()
            long r11 = androidx.compose.ui.unit.Velocity.m6539minusAH228Gc(r11, r0)
            r14 = 0
            r13.scrollCycleInProgress = r14
            float r14 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r11)
            int r14 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r14 <= 0) goto L152
            androidx.compose.foundation.EdgeEffectCompat r14 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            androidx.compose.foundation.EdgeEffectWrapper r0 = r13.edgeEffectWrapper
            android.widget.EdgeEffect r0 = r0.getOrCreateLeftEffect()
            float r1 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r11)
            int r1 = kotlin.math.MathKt.roundToInt(r1)
            r14.onAbsorbCompat(r0, r1)
            goto L16e
        L152:
            float r14 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r11)
            int r14 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r14 >= 0) goto L16e
            androidx.compose.foundation.EdgeEffectCompat r14 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            androidx.compose.foundation.EdgeEffectWrapper r0 = r13.edgeEffectWrapper
            android.widget.EdgeEffect r0 = r0.getOrCreateRightEffect()
            float r1 = androidx.compose.ui.unit.Velocity.m6536getXimpl(r11)
            int r1 = kotlin.math.MathKt.roundToInt(r1)
            int r1 = -r1
            r14.onAbsorbCompat(r0, r1)
        L16e:
            float r14 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r11)
            int r14 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r14 <= 0) goto L18a
            androidx.compose.foundation.EdgeEffectCompat r14 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            androidx.compose.foundation.EdgeEffectWrapper r0 = r13.edgeEffectWrapper
            android.widget.EdgeEffect r0 = r0.getOrCreateTopEffect()
            float r1 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r11)
            int r1 = kotlin.math.MathKt.roundToInt(r1)
            r14.onAbsorbCompat(r0, r1)
            goto L1a6
        L18a:
            float r14 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r11)
            int r14 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r14 >= 0) goto L1a6
            androidx.compose.foundation.EdgeEffectCompat r14 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            androidx.compose.foundation.EdgeEffectWrapper r0 = r13.edgeEffectWrapper
            android.widget.EdgeEffect r0 = r0.getOrCreateBottomEffect()
            float r1 = androidx.compose.ui.unit.Velocity.m6537getYimpl(r11)
            int r1 = kotlin.math.MathKt.roundToInt(r1)
            int r1 = -r1
            r14.onAbsorbCompat(r0, r1)
        L1a6:
            androidx.compose.ui.unit.Velocity$Companion r14 = androidx.compose.ui.unit.Velocity.Companion
            long r0 = r14.m6547getZero9UxMQ8M()
            boolean r11 = androidx.compose.ui.unit.Velocity.m6535equalsimpl0(r11, r0)
            if (r11 != 0) goto L1b5
            r13.invalidateOverscroll$foundation_release()
        L1b5:
            r13.animateToRelease()
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    /* renamed from: applyToScroll-Rhakbz0  reason: not valid java name */
    public long mo218applyToScrollRhakbz0(long r11, int r13, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, androidx.compose.ui.geometry.Offset> r14) {
            r10 = this;
            long r0 = r10.containerSize
            boolean r0 = androidx.compose.ui.geometry.Size.m3670isEmptyimpl(r0)
            if (r0 == 0) goto L17
            androidx.compose.ui.geometry.Offset r11 = androidx.compose.ui.geometry.Offset.m3588boximpl(r11)
            java.lang.Object r11 = r14.invoke(r11)
            androidx.compose.ui.geometry.Offset r11 = (androidx.compose.ui.geometry.Offset) r11
            long r11 = r11.m3609unboximpl()
            return r11
        L17:
            boolean r0 = r10.scrollCycleInProgress
            r1 = 1
            if (r0 != 0) goto L21
            r10.stopOverscrollAnimation()
            r10.scrollCycleInProgress = r1
        L21:
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r11)
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L2c
        L2a:
            r0 = r2
            goto L67
        L2c:
            androidx.compose.foundation.EdgeEffectWrapper r0 = r10.edgeEffectWrapper
            boolean r0 = r0.isTopStretched()
            if (r0 == 0) goto L4a
            float r0 = r10.m215pullTopk4lQ0M(r11)
            androidx.compose.foundation.EdgeEffectWrapper r3 = r10.edgeEffectWrapper
            boolean r3 = r3.isTopStretched()
            if (r3 != 0) goto L67
            androidx.compose.foundation.EdgeEffectWrapper r3 = r10.edgeEffectWrapper
            android.widget.EdgeEffect r3 = r3.getOrCreateTopEffect()
            r3.onRelease()
            goto L67
        L4a:
            androidx.compose.foundation.EdgeEffectWrapper r0 = r10.edgeEffectWrapper
            boolean r0 = r0.isBottomStretched()
            if (r0 == 0) goto L2a
            float r0 = r10.m212pullBottomk4lQ0M(r11)
            androidx.compose.foundation.EdgeEffectWrapper r3 = r10.edgeEffectWrapper
            boolean r3 = r3.isBottomStretched()
            if (r3 != 0) goto L67
            androidx.compose.foundation.EdgeEffectWrapper r3 = r10.edgeEffectWrapper
            android.widget.EdgeEffect r3 = r3.getOrCreateBottomEffect()
            r3.onRelease()
        L67:
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r11)
            int r3 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r3 != 0) goto L70
            goto Lab
        L70:
            androidx.compose.foundation.EdgeEffectWrapper r3 = r10.edgeEffectWrapper
            boolean r3 = r3.isLeftStretched()
            if (r3 == 0) goto L8e
            float r2 = r10.m213pullLeftk4lQ0M(r11)
            androidx.compose.foundation.EdgeEffectWrapper r3 = r10.edgeEffectWrapper
            boolean r3 = r3.isLeftStretched()
            if (r3 != 0) goto Lab
            androidx.compose.foundation.EdgeEffectWrapper r3 = r10.edgeEffectWrapper
            android.widget.EdgeEffect r3 = r3.getOrCreateLeftEffect()
            r3.onRelease()
            goto Lab
        L8e:
            androidx.compose.foundation.EdgeEffectWrapper r3 = r10.edgeEffectWrapper
            boolean r3 = r3.isRightStretched()
            if (r3 == 0) goto Lab
            float r2 = r10.m214pullRightk4lQ0M(r11)
            androidx.compose.foundation.EdgeEffectWrapper r3 = r10.edgeEffectWrapper
            boolean r3 = r3.isRightStretched()
            if (r3 != 0) goto Lab
            androidx.compose.foundation.EdgeEffectWrapper r3 = r10.edgeEffectWrapper
            android.widget.EdgeEffect r3 = r3.getOrCreateRightEffect()
            r3.onRelease()
        Lab:
            long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r2, r0)
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r4 = r0.m3615getZeroF1C5BW0()
            boolean r0 = androidx.compose.ui.geometry.Offset.m3596equalsimpl0(r2, r4)
            if (r0 != 0) goto Lbe
            r10.invalidateOverscroll$foundation_release()
        Lbe:
            long r4 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r11, r2)
            androidx.compose.ui.geometry.Offset r0 = androidx.compose.ui.geometry.Offset.m3588boximpl(r4)
            java.lang.Object r14 = r14.invoke(r0)
            androidx.compose.ui.geometry.Offset r14 = (androidx.compose.ui.geometry.Offset) r14
            long r6 = r14.m3609unboximpl()
            long r4 = androidx.compose.ui.geometry.Offset.m3603minusMKHz9U(r4, r6)
            androidx.compose.ui.input.nestedscroll.NestedScrollSource$Companion r14 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion
            int r14 = r14.m4941getUserInputWNlRxjI()
            boolean r13 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.m4929equalsimpl0(r13, r14)
            r14 = 0
            if (r13 == 0) goto L120
            float r13 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            r0 = 1056964608(0x3f000000, float:0.5)
            int r13 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            r8 = -1090519040(0xffffffffbf000000, float:-0.5)
            if (r13 <= 0) goto Lf2
            r10.m213pullLeftk4lQ0M(r4)
        Lf0:
            r13 = r1
            goto Lff
        Lf2:
            float r13 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r4)
            int r13 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r13 >= 0) goto Lfe
            r10.m214pullRightk4lQ0M(r4)
            goto Lf0
        Lfe:
            r13 = r14
        Lff:
            float r9 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L10c
            r10.m215pullTopk4lQ0M(r4)
        L10a:
            r0 = r1
            goto L119
        L10c:
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r4)
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r0 >= 0) goto L118
            r10.m212pullBottomk4lQ0M(r4)
            goto L10a
        L118:
            r0 = r14
        L119:
            if (r13 != 0) goto L11f
            if (r0 == 0) goto L11e
            goto L11f
        L11e:
            r1 = r14
        L11f:
            r14 = r1
        L120:
            boolean r11 = r10.m216releaseOppositeOverscrollk4lQ0M(r11)
            if (r11 != 0) goto L128
            if (r14 == 0) goto L12b
        L128:
            r10.invalidateOverscroll$foundation_release()
        L12b:
            long r11 = androidx.compose.ui.geometry.Offset.m3604plusMKHz9U(r2, r6)
            return r11
    }

    /* renamed from: displacement-F1C5BW0$foundation_release  reason: not valid java name */
    public final long m219displacementF1C5BW0$foundation_release() {
            r5 = this;
            androidx.compose.ui.geometry.Offset r0 = r5.pointerPosition
            if (r0 == 0) goto L9
            long r0 = r0.m3609unboximpl()
            goto Lf
        L9:
            long r0 = r5.containerSize
            long r0 = androidx.compose.ui.geometry.SizeKt.m3678getCenteruvyYCjk(r0)
        Lf:
            float r2 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            long r3 = r5.containerSize
            float r3 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r3)
            float r2 = r2 / r3
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            long r3 = r5.containerSize
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r3)
            float r0 = r0 / r1
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r2, r0)
            return r0
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public androidx.compose.ui.Modifier getEffectModifier() {
            r1 = this;
            androidx.compose.ui.Modifier r0 = r1.effectModifier
            return r0
    }

    public final boolean getInvalidationEnabled$foundation_release() {
            r1 = this;
            boolean r0 = r1.invalidationEnabled
            return r0
    }

    public final androidx.compose.runtime.MutableState<kotlin.Unit> getRedrawSignal$foundation_release() {
            r1 = this;
            androidx.compose.runtime.MutableState<kotlin.Unit> r0 = r1.redrawSignal
            return r0
    }

    public final void invalidateOverscroll$foundation_release() {
            r2 = this;
            boolean r0 = r2.invalidationEnabled
            if (r0 == 0) goto Lb
            androidx.compose.runtime.MutableState<kotlin.Unit> r0 = r2.redrawSignal
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r0.setValue(r1)
        Lb:
            return
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public boolean isInProgress() {
            r5 = this;
            androidx.compose.foundation.EdgeEffectWrapper r0 = r5.edgeEffectWrapper
            android.widget.EdgeEffect r1 = androidx.compose.foundation.EdgeEffectWrapper.access$getTopEffect$p(r0)
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L16
            androidx.compose.foundation.EdgeEffectCompat r4 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            float r1 = r4.getDistanceCompat(r1)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L15
            goto L16
        L15:
            return r2
        L16:
            android.widget.EdgeEffect r1 = androidx.compose.foundation.EdgeEffectWrapper.access$getBottomEffect$p(r0)
            if (r1 == 0) goto L28
            androidx.compose.foundation.EdgeEffectCompat r4 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            float r1 = r4.getDistanceCompat(r1)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L27
            goto L28
        L27:
            return r2
        L28:
            android.widget.EdgeEffect r1 = androidx.compose.foundation.EdgeEffectWrapper.access$getLeftEffect$p(r0)
            if (r1 == 0) goto L3a
            androidx.compose.foundation.EdgeEffectCompat r4 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            float r1 = r4.getDistanceCompat(r1)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L39
            goto L3a
        L39:
            return r2
        L3a:
            android.widget.EdgeEffect r0 = androidx.compose.foundation.EdgeEffectWrapper.access$getRightEffect$p(r0)
            if (r0 == 0) goto L4c
            androidx.compose.foundation.EdgeEffectCompat r1 = androidx.compose.foundation.EdgeEffectCompat.INSTANCE
            float r0 = r1.getDistanceCompat(r0)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L4b
            goto L4c
        L4b:
            return r2
        L4c:
            r0 = 0
            return r0
    }

    public final void setInvalidationEnabled$foundation_release(boolean r1) {
            r0 = this;
            r0.invalidationEnabled = r1
            return
    }

    /* renamed from: updateSize-uvyYCjk$foundation_release  reason: not valid java name */
    public final void m220updateSizeuvyYCjk$foundation_release(long r5) {
            r4 = this;
            long r0 = r4.containerSize
            androidx.compose.ui.geometry.Size$Companion r2 = androidx.compose.ui.geometry.Size.Companion
            long r2 = r2.m3677getZeroNHjbRc()
            boolean r0 = androidx.compose.ui.geometry.Size.m3664equalsimpl0(r0, r2)
            long r1 = r4.containerSize
            boolean r1 = androidx.compose.ui.geometry.Size.m3664equalsimpl0(r5, r1)
            r4.containerSize = r5
            if (r1 != 0) goto L2f
            androidx.compose.foundation.EdgeEffectWrapper r2 = r4.edgeEffectWrapper
            float r3 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r5)
            int r3 = kotlin.math.MathKt.roundToInt(r3)
            float r5 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r5)
            int r5 = kotlin.math.MathKt.roundToInt(r5)
            long r5 = androidx.compose.ui.unit.IntSizeKt.IntSize(r3, r5)
            r2.m291setSizeozmzZPI(r5)
        L2f:
            if (r0 != 0) goto L39
            if (r1 != 0) goto L39
            r4.invalidateOverscroll$foundation_release()
            r4.animateToRelease()
        L39:
            return
    }
}
