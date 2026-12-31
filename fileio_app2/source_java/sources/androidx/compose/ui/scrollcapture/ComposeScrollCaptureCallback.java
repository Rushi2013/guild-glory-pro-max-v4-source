package androidx.compose.ui.scrollcapture;
/* compiled from: ComposeScrollCaptureCallback.android.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0001\"B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J.\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u001bH\u0016J\u001e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0005H\u0082@¢\u0006\u0002\u0010\u001cJ\u001e\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00190\u001bH\u0016J \u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\f\u0010\u001f\u001a\u00020\u0010*\u00020 H\u0002J\f\u0010!\u001a\u00020\u0010*\u00020 H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Landroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback;", "Landroid/view/ScrollCaptureCallback;", "node", "Landroidx/compose/ui/semantics/SemanticsNode;", "viewportBoundsInWindow", "Landroidx/compose/ui/unit/IntRect;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "listener", "Landroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback$ScrollCaptureSessionListener;", "(Landroidx/compose/ui/semantics/SemanticsNode;Landroidx/compose/ui/unit/IntRect;Lkotlinx/coroutines/CoroutineScope;Landroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback$ScrollCaptureSessionListener;)V", "requestCount", "", "scrollTracker", "Landroidx/compose/ui/scrollcapture/RelativeScroller;", "onScrollCaptureEnd", "", "onReady", "Ljava/lang/Runnable;", "onScrollCaptureImageRequest", "session", "Landroid/view/ScrollCaptureSession;", "signal", "Landroid/os/CancellationSignal;", "captureArea", "Landroid/graphics/Rect;", "onComplete", "Ljava/util/function/Consumer;", "(Landroid/view/ScrollCaptureSession;Landroidx/compose/ui/unit/IntRect;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onScrollCaptureSearch", "onScrollCaptureStart", "drawDebugBackground", "Landroid/graphics/Canvas;", "drawDebugOverlay", "ScrollCaptureSessionListener", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ComposeScrollCaptureCallback implements android.view.ScrollCaptureCallback {
    public static final int $stable = 8;
    private final kotlinx.coroutines.CoroutineScope coroutineScope;
    private final androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback.ScrollCaptureSessionListener listener;
    private final androidx.compose.ui.semantics.SemanticsNode node;
    private int requestCount;
    private final androidx.compose.ui.scrollcapture.RelativeScroller scrollTracker;
    private final androidx.compose.ui.unit.IntRect viewportBoundsInWindow;

    /* compiled from: ComposeScrollCaptureCallback.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/scrollcapture/ComposeScrollCaptureCallback$ScrollCaptureSessionListener;", "", "onSessionEnded", "", "onSessionStarted", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface ScrollCaptureSessionListener {
        void onSessionEnded();

        void onSessionStarted();
    }

    static {
            return
    }

    public ComposeScrollCaptureCallback(androidx.compose.ui.semantics.SemanticsNode r1, androidx.compose.ui.unit.IntRect r2, kotlinx.coroutines.CoroutineScope r3, androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback.ScrollCaptureSessionListener r4) {
            r0 = this;
            r0.<init>()
            r0.node = r1
            r0.viewportBoundsInWindow = r2
            r0.listener = r4
            androidx.compose.ui.scrollcapture.DisableAnimationMotionDurationScale r1 = androidx.compose.ui.scrollcapture.DisableAnimationMotionDurationScale.INSTANCE
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            kotlinx.coroutines.CoroutineScope r1 = kotlinx.coroutines.CoroutineScopeKt.plus(r3, r1)
            r0.coroutineScope = r1
            androidx.compose.ui.scrollcapture.RelativeScroller r1 = new androidx.compose.ui.scrollcapture.RelativeScroller
            int r2 = r2.getHeight()
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$scrollTracker$1 r3 = new androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$scrollTracker$1
            r4 = 0
            r3.<init>(r0, r4)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r1.<init>(r2, r3)
            r0.scrollTracker = r1
            return
    }

    public static final /* synthetic */ androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback.ScrollCaptureSessionListener access$getListener$p(androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback r0) {
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$ScrollCaptureSessionListener r0 = r0.listener
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.semantics.SemanticsNode access$getNode$p(androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback r0) {
            androidx.compose.ui.semantics.SemanticsNode r0 = r0.node
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.scrollcapture.RelativeScroller access$getScrollTracker$p(androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback r0) {
            androidx.compose.ui.scrollcapture.RelativeScroller r0 = r0.scrollTracker
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$onScrollCaptureImageRequest(androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback r0, android.view.ScrollCaptureSession r1, androidx.compose.ui.unit.IntRect r2, kotlin.coroutines.Continuation r3) {
            java.lang.Object r0 = r0.onScrollCaptureImageRequest(r1, r2, r3)
            return r0
    }

    private final void drawDebugBackground(android.graphics.Canvas r9) {
            r8 = this;
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            kotlin.random.Random$Default r1 = kotlin.random.Random.Default
            float r1 = r1.nextFloat()
            r2 = 1135869952(0x43b40000, float:360.0)
            float r1 = r1 * r2
            r6 = 16
            r7 = 0
            r2 = 1061158912(0x3f400000, float:0.75)
            r3 = 1056964608(0x3f000000, float:0.5)
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            long r0 = androidx.compose.ui.graphics.Color.Companion.m3864hslJlNiLsg$default(r0, r1, r2, r3, r4, r5, r6, r7)
            int r0 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r0)
            r9.drawColor(r0)
            return
    }

    private final void drawDebugOverlay(android.graphics.Canvas r6) {
            r5 = this;
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r1 = -65536(0xffffffffffff0000, float:NaN)
            r0.setColor(r1)
            r1 = 1111490560(0x42400000, float:48.0)
            r0.setTextSize(r1)
            r1 = 0
            r2 = 1101004800(0x41a00000, float:20.0)
            r6.drawCircle(r1, r1, r2, r0)
            int r3 = r6.getWidth()
            float r3 = (float) r3
            r6.drawCircle(r3, r1, r2, r0)
            int r3 = r6.getWidth()
            float r3 = (float) r3
            int r4 = r6.getHeight()
            float r4 = (float) r4
            r6.drawCircle(r3, r4, r2, r0)
            int r3 = r6.getHeight()
            float r3 = (float) r3
            r6.drawCircle(r1, r3, r2, r0)
            int r1 = r5.requestCount
            java.lang.String r1 = java.lang.String.valueOf(r1)
            int r2 = r6.getWidth()
            float r2 = (float) r2
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            int r4 = r6.getHeight()
            float r4 = (float) r4
            float r4 = r4 / r3
            r6.drawText(r1, r2, r4, r0)
            int r6 = r5.requestCount
            int r6 = r6 + 1
            r5.requestCount = r6
            return
    }

    private final java.lang.Object onScrollCaptureImageRequest(android.view.ScrollCaptureSession r9, androidx.compose.ui.unit.IntRect r10, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.IntRect> r11) {
            r8 = this;
            boolean r0 = r11 instanceof androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$2
            if (r0 == 0) goto L14
            r0 = r11
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$2 r0 = (androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r11 = r0.label
            int r11 = r11 - r2
            r0.label = r11
            goto L19
        L14:
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$2 r0 = new androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$2
            r0.<init>(r8, r11)
        L19:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L5e
            if (r2 == r4) goto L46
            if (r2 != r3) goto L3e
            int r9 = r0.I$1
            int r10 = r0.I$0
            java.lang.Object r1 = r0.L$2
            androidx.compose.ui.unit.IntRect r1 = (androidx.compose.ui.unit.IntRect) r1
            java.lang.Object r2 = r0.L$1
            android.view.ScrollCaptureSession r2 = (android.view.ScrollCaptureSession) r2
            java.lang.Object r0 = r0.L$0
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback r0 = (androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback) r0
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = r2
            goto L9b
        L3e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L46:
            int r9 = r0.I$1
            int r10 = r0.I$0
            java.lang.Object r2 = r0.L$2
            androidx.compose.ui.unit.IntRect r2 = (androidx.compose.ui.unit.IntRect) r2
            java.lang.Object r4 = r0.L$1
            android.view.ScrollCaptureSession r4 = (android.view.ScrollCaptureSession) r4
            java.lang.Object r5 = r0.L$0
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback r5 = (androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback) r5
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = r10
            r10 = r2
            r2 = r9
            r9 = r4
            goto L7f
        L5e:
            kotlin.ResultKt.throwOnFailure(r11)
            int r11 = r10.getTop()
            int r2 = r10.getBottom()
            androidx.compose.ui.scrollcapture.RelativeScroller r5 = r8.scrollTracker
            r0.L$0 = r8
            r0.L$1 = r9
            r0.L$2 = r10
            r0.I$0 = r11
            r0.I$1 = r2
            r0.label = r4
            java.lang.Object r4 = r5.scrollRangeIntoView(r11, r2, r0)
            if (r4 != r1) goto L7e
            return r1
        L7e:
            r5 = r8
        L7f:
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$3 r4 = androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$3.INSTANCE
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r0.L$0 = r5
            r0.L$1 = r9
            r0.L$2 = r10
            r0.I$0 = r11
            r0.I$1 = r2
            r0.label = r3
            java.lang.Object r0 = androidx.compose.runtime.MonotonicFrameClockKt.withFrameNanos(r4, r0)
            if (r0 != r1) goto L96
            return r1
        L96:
            r1 = r10
            r10 = r11
            r0 = r5
            r11 = r9
            r9 = r2
        L9b:
            androidx.compose.ui.scrollcapture.RelativeScroller r2 = r0.scrollTracker
            int r10 = r2.mapOffsetToViewport(r10)
            androidx.compose.ui.scrollcapture.RelativeScroller r2 = r0.scrollTracker
            int r9 = r2.mapOffsetToViewport(r9)
            r6 = 5
            r7 = 0
            r2 = 0
            r4 = 0
            r3 = r10
            r5 = r9
            androidx.compose.ui.unit.IntRect r1 = androidx.compose.ui.unit.IntRect.copy$default(r1, r2, r3, r4, r5, r6, r7)
            if (r10 != r9) goto Lba
            androidx.compose.ui.unit.IntRect$Companion r9 = androidx.compose.ui.unit.IntRect.Companion
            androidx.compose.ui.unit.IntRect r9 = r9.getZero()
            return r9
        Lba:
            androidx.compose.ui.semantics.SemanticsNode r9 = r0.node
            androidx.compose.ui.node.NodeCoordinator r9 = r9.findCoordinatorToGetBounds$ui_release()
            if (r9 == 0) goto L106
            android.view.Surface r10 = r11.getSurface()
            android.graphics.Canvas r10 = r10.lockHardwareCanvas()
            android.graphics.BlendMode r2 = android.graphics.BlendMode.CLEAR     // Catch: java.lang.Throwable -> Lfd
            r3 = 0
            r10.drawColor(r3, r2)     // Catch: java.lang.Throwable -> Lfd
            androidx.compose.ui.graphics.Canvas r2 = androidx.compose.ui.graphics.AndroidCanvas_androidKt.Canvas(r10)     // Catch: java.lang.Throwable -> Lfd
            int r4 = r1.getLeft()     // Catch: java.lang.Throwable -> Lfd
            float r4 = (float) r4     // Catch: java.lang.Throwable -> Lfd
            float r4 = -r4
            int r5 = r1.getTop()     // Catch: java.lang.Throwable -> Lfd
            float r5 = (float) r5     // Catch: java.lang.Throwable -> Lfd
            float r5 = -r5
            r2.translate(r4, r5)     // Catch: java.lang.Throwable -> Lfd
            r4 = 0
            r9.draw(r2, r4)     // Catch: java.lang.Throwable -> Lfd
            android.view.Surface r9 = r11.getSurface()
            r9.unlockCanvasAndPost(r10)
            androidx.compose.ui.scrollcapture.RelativeScroller r9 = r0.scrollTracker
            float r9 = r9.getScrollAmount()
            int r9 = kotlin.math.MathKt.roundToInt(r9)
            androidx.compose.ui.unit.IntRect r9 = r1.translate(r3, r9)
            return r9
        Lfd:
            r9 = move-exception
            android.view.Surface r11 = r11.getSurface()
            r11.unlockCanvasAndPost(r10)
            throw r9
        L106:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Could not find coordinator for semantics node."
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
    }

    @Override // android.view.ScrollCaptureCallback
    public void onScrollCaptureEnd(java.lang.Runnable r7) {
            r6 = this;
            kotlinx.coroutines.CoroutineScope r0 = r6.coroutineScope
            kotlinx.coroutines.NonCancellable r1 = kotlinx.coroutines.NonCancellable.INSTANCE
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureEnd$1 r2 = new androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureEnd$1
            r3 = 0
            r2.<init>(r6, r7, r3)
            r3 = r2
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r4 = 2
            r5 = 0
            r2 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r0, r1, r2, r3, r4, r5)
            return
    }

    @Override // android.view.ScrollCaptureCallback
    public void onScrollCaptureImageRequest(android.view.ScrollCaptureSession r9, android.os.CancellationSignal r10, android.graphics.Rect r11, java.util.function.Consumer<android.graphics.Rect> r12) {
            r8 = this;
            kotlinx.coroutines.CoroutineScope r0 = r8.coroutineScope
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1 r7 = new androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1
            r6 = 0
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r11
            r5 = r12
            r1.<init>(r2, r3, r4, r5, r6)
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback_androidKt.access$launchWithCancellationSignal(r0, r10, r7)
            return
    }

    @Override // android.view.ScrollCaptureCallback
    public void onScrollCaptureSearch(android.os.CancellationSignal r1, java.util.function.Consumer<android.graphics.Rect> r2) {
            r0 = this;
            androidx.compose.ui.unit.IntRect r1 = r0.viewportBoundsInWindow
            android.graphics.Rect r1 = androidx.compose.ui.graphics.RectHelper_androidKt.toAndroidRect(r1)
            r2.accept(r1)
            return
    }

    @Override // android.view.ScrollCaptureCallback
    public void onScrollCaptureStart(android.view.ScrollCaptureSession r1, android.os.CancellationSignal r2, java.lang.Runnable r3) {
            r0 = this;
            androidx.compose.ui.scrollcapture.RelativeScroller r1 = r0.scrollTracker
            r1.reset()
            r1 = 0
            r0.requestCount = r1
            androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$ScrollCaptureSessionListener r1 = r0.listener
            r1.onSessionStarted()
            r3.run()
            return
    }
}
