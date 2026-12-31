package androidx.compose.ui.platform;
/* compiled from: WindowRecomposer.android.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0017\u001a\u00020\u0002H\u0002\u001a\"\u0010\u0018\u001a\u00020\u0011*\u00020\b2\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007\u001a\f\u0010\u001d\u001a\u0004\u0018\u00010\u0006*\u00020\b\" \u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\",\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f\"\u0018\u0010\r\u001a\u00020\b*\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u001e\u0010\u0010\u001a\u00020\u0011*\u00020\b8@X\u0080\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001e"}, d2 = {"animationScale", "", "Landroid/content/Context;", "Lkotlinx/coroutines/flow/StateFlow;", "", "value", "Landroidx/compose/runtime/CompositionContext;", "compositionContext", "Landroid/view/View;", "getCompositionContext", "(Landroid/view/View;)Landroidx/compose/runtime/CompositionContext;", "setCompositionContext", "(Landroid/view/View;Landroidx/compose/runtime/CompositionContext;)V", "contentChild", "getContentChild", "(Landroid/view/View;)Landroid/view/View;", "windowRecomposer", "Landroidx/compose/runtime/Recomposer;", "getWindowRecomposer$annotations", "(Landroid/view/View;)V", "getWindowRecomposer", "(Landroid/view/View;)Landroidx/compose/runtime/Recomposer;", "getAnimationScaleFlowFor", "applicationContext", "createLifecycleAwareWindowRecomposer", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "findViewTreeCompositionContext", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class WindowRecomposer_androidKt {
    private static final java.util.Map<android.content.Context, kotlinx.coroutines.flow.StateFlow<java.lang.Float>> animationScale = null;

    static {
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.Map r0 = (java.util.Map) r0
            androidx.compose.ui.platform.WindowRecomposer_androidKt.animationScale = r0
            return
    }

    public static final /* synthetic */ kotlinx.coroutines.flow.StateFlow access$getAnimationScaleFlowFor(android.content.Context r0) {
            kotlinx.coroutines.flow.StateFlow r0 = getAnimationScaleFlowFor(r0)
            return r0
    }

    public static final androidx.compose.runtime.Recomposer createLifecycleAwareWindowRecomposer(android.view.View r9, kotlin.coroutines.CoroutineContext r10, androidx.lifecycle.Lifecycle r11) {
            kotlin.coroutines.ContinuationInterceptor$Key r0 = kotlin.coroutines.ContinuationInterceptor.Key
            kotlin.coroutines.CoroutineContext$Key r0 = (kotlin.coroutines.CoroutineContext.Key) r0
            kotlin.coroutines.CoroutineContext$Element r0 = r10.get(r0)
            if (r0 == 0) goto L14
            androidx.compose.runtime.MonotonicFrameClock$Key r0 = androidx.compose.runtime.MonotonicFrameClock.Key
            kotlin.coroutines.CoroutineContext$Key r0 = (kotlin.coroutines.CoroutineContext.Key) r0
            kotlin.coroutines.CoroutineContext$Element r0 = r10.get(r0)
            if (r0 != 0) goto L1e
        L14:
            androidx.compose.ui.platform.AndroidUiDispatcher$Companion r0 = androidx.compose.ui.platform.AndroidUiDispatcher.Companion
            kotlin.coroutines.CoroutineContext r0 = r0.getCurrentThread()
            kotlin.coroutines.CoroutineContext r10 = r0.plus(r10)
        L1e:
            androidx.compose.runtime.MonotonicFrameClock$Key r0 = androidx.compose.runtime.MonotonicFrameClock.Key
            kotlin.coroutines.CoroutineContext$Key r0 = (kotlin.coroutines.CoroutineContext.Key) r0
            kotlin.coroutines.CoroutineContext$Element r0 = r10.get(r0)
            androidx.compose.runtime.MonotonicFrameClock r0 = (androidx.compose.runtime.MonotonicFrameClock) r0
            r1 = 0
            if (r0 == 0) goto L35
            androidx.compose.runtime.PausableMonotonicFrameClock r2 = new androidx.compose.runtime.PausableMonotonicFrameClock
            r2.<init>(r0)
            r2.pause()
            r5 = r2
            goto L36
        L35:
            r5 = r1
        L36:
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            androidx.compose.ui.MotionDurationScale$Key r0 = androidx.compose.ui.MotionDurationScale.Key
            kotlin.coroutines.CoroutineContext$Key r0 = (kotlin.coroutines.CoroutineContext.Key) r0
            kotlin.coroutines.CoroutineContext$Element r0 = r10.get(r0)
            androidx.compose.ui.MotionDurationScale r0 = (androidx.compose.ui.MotionDurationScale) r0
            if (r0 != 0) goto L50
            androidx.compose.ui.platform.MotionDurationScaleImpl r0 = new androidx.compose.ui.platform.MotionDurationScaleImpl
            r0.<init>()
            r7.element = r0
            androidx.compose.ui.MotionDurationScale r0 = (androidx.compose.ui.MotionDurationScale) r0
        L50:
            if (r5 == 0) goto L56
            r2 = r5
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
            goto L5a
        L56:
            kotlin.coroutines.EmptyCoroutineContext r2 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r2 = (kotlin.coroutines.CoroutineContext) r2
        L5a:
            kotlin.coroutines.CoroutineContext r10 = r10.plus(r2)
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            kotlin.coroutines.CoroutineContext r10 = r10.plus(r0)
            androidx.compose.runtime.Recomposer r0 = new androidx.compose.runtime.Recomposer
            r0.<init>(r10)
            r0.pauseCompositionFrameClock()
            kotlinx.coroutines.CoroutineScope r4 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r10)
            if (r11 != 0) goto L7e
            androidx.lifecycle.LifecycleOwner r10 = androidx.lifecycle.ViewTreeLifecycleOwner.get(r9)
            if (r10 == 0) goto L7d
            androidx.lifecycle.Lifecycle r11 = r10.getLifecycle()
            goto L7e
        L7d:
            r11 = r1
        L7e:
            if (r11 == 0) goto L98
            androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$1 r10 = new androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$1
            r10.<init>(r9, r0)
            android.view.View$OnAttachStateChangeListener r10 = (android.view.View.OnAttachStateChangeListener) r10
            r9.addOnAttachStateChangeListener(r10)
            androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 r10 = new androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2
            r3 = r10
            r6 = r0
            r8 = r9
            r3.<init>(r4, r5, r6, r7, r8)
            androidx.lifecycle.LifecycleObserver r10 = (androidx.lifecycle.LifecycleObserver) r10
            r11.addObserver(r10)
            return r0
        L98:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "ViewTreeLifecycleOwner not found from "
            r10.<init>(r11)
            java.lang.StringBuilder r9 = r10.append(r9)
            java.lang.String r9 = r9.toString()
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r9)
            kotlin.KotlinNothingValueException r9 = new kotlin.KotlinNothingValueException
            r9.<init>()
            throw r9
    }

    public static /* synthetic */ androidx.compose.runtime.Recomposer createLifecycleAwareWindowRecomposer$default(android.view.View r0, kotlin.coroutines.CoroutineContext r1, androidx.lifecycle.Lifecycle r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L8
            kotlin.coroutines.EmptyCoroutineContext r1 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlin.coroutines.CoroutineContext r1 = (kotlin.coroutines.CoroutineContext) r1
        L8:
            r3 = r3 & 2
            if (r3 == 0) goto Ld
            r2 = 0
        Ld:
            androidx.compose.runtime.Recomposer r0 = createLifecycleAwareWindowRecomposer(r0, r1, r2)
            return r0
    }

    public static final androidx.compose.runtime.CompositionContext findViewTreeCompositionContext(android.view.View r2) {
            androidx.compose.runtime.CompositionContext r0 = getCompositionContext(r2)
            if (r0 == 0) goto L7
            return r0
        L7:
            android.view.ViewParent r2 = r2.getParent()
        Lb:
            if (r0 != 0) goto L1d
            boolean r1 = r2 instanceof android.view.View
            if (r1 == 0) goto L1d
            r0 = r2
            android.view.View r0 = (android.view.View) r0
            androidx.compose.runtime.CompositionContext r0 = getCompositionContext(r0)
            android.view.ViewParent r2 = r2.getParent()
            goto Lb
        L1d:
            return r0
    }

    private static final kotlinx.coroutines.flow.StateFlow<java.lang.Float> getAnimationScaleFlowFor(android.content.Context r10) {
            java.util.Map<android.content.Context, kotlinx.coroutines.flow.StateFlow<java.lang.Float>> r0 = androidx.compose.ui.platform.WindowRecomposer_androidKt.animationScale
            monitor-enter(r0)
            java.lang.Object r1 = r0.get(r10)     // Catch: java.lang.Throwable -> L60
            if (r1 != 0) goto L5c
            android.content.ContentResolver r3 = r10.getContentResolver()     // Catch: java.lang.Throwable -> L60
            java.lang.String r1 = "animator_duration_scale"
            android.net.Uri r4 = android.provider.Settings.Global.getUriFor(r1)     // Catch: java.lang.Throwable -> L60
            r1 = -1
            r2 = 6
            r5 = 0
            kotlinx.coroutines.channels.Channel r6 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r1, r5, r5, r2, r5)     // Catch: java.lang.Throwable -> L60
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> L60
            android.os.Handler r1 = androidx.core.os.HandlerCompat.createAsync(r1)     // Catch: java.lang.Throwable -> L60
            androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1 r5 = new androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$contentObserver$1     // Catch: java.lang.Throwable -> L60
            r5.<init>(r6, r1)     // Catch: java.lang.Throwable -> L60
            androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1 r1 = new androidx.compose.ui.platform.WindowRecomposer_androidKt$getAnimationScaleFlowFor$1$1$1     // Catch: java.lang.Throwable -> L60
            r8 = 0
            r2 = r1
            r7 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L60
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1     // Catch: java.lang.Throwable -> L60
            kotlinx.coroutines.flow.Flow r1 = kotlinx.coroutines.flow.FlowKt.flow(r1)     // Catch: java.lang.Throwable -> L60
            kotlinx.coroutines.CoroutineScope r2 = kotlinx.coroutines.CoroutineScopeKt.MainScope()     // Catch: java.lang.Throwable -> L60
            kotlinx.coroutines.flow.SharingStarted$Companion r3 = kotlinx.coroutines.flow.SharingStarted.Companion     // Catch: java.lang.Throwable -> L60
            r8 = 3
            r9 = 0
            r4 = 0
            r6 = 0
            kotlinx.coroutines.flow.SharingStarted r3 = kotlinx.coroutines.flow.SharingStarted.Companion.WhileSubscribed$default(r3, r4, r6, r8, r9)     // Catch: java.lang.Throwable -> L60
            android.content.ContentResolver r4 = r10.getContentResolver()     // Catch: java.lang.Throwable -> L60
            java.lang.String r5 = "animator_duration_scale"
            r6 = 1065353216(0x3f800000, float:1.0)
            float r4 = android.provider.Settings.Global.getFloat(r4, r5, r6)     // Catch: java.lang.Throwable -> L60
            java.lang.Float r4 = java.lang.Float.valueOf(r4)     // Catch: java.lang.Throwable -> L60
            kotlinx.coroutines.flow.StateFlow r1 = kotlinx.coroutines.flow.FlowKt.stateIn(r1, r2, r3, r4)     // Catch: java.lang.Throwable -> L60
            r0.put(r10, r1)     // Catch: java.lang.Throwable -> L60
        L5c:
            kotlinx.coroutines.flow.StateFlow r1 = (kotlinx.coroutines.flow.StateFlow) r1     // Catch: java.lang.Throwable -> L60
            monitor-exit(r0)
            return r1
        L60:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
    }

    public static final androidx.compose.runtime.CompositionContext getCompositionContext(android.view.View r1) {
            int r0 = androidx.compose.ui.R.id.androidx_compose_ui_view_composition_context
            java.lang.Object r1 = r1.getTag(r0)
            boolean r0 = r1 instanceof androidx.compose.runtime.CompositionContext
            if (r0 == 0) goto Ld
            androidx.compose.runtime.CompositionContext r1 = (androidx.compose.runtime.CompositionContext) r1
            goto Le
        Ld:
            r1 = 0
        Le:
            return r1
    }

    private static final android.view.View getContentChild(android.view.View r4) {
            android.view.ViewParent r0 = r4.getParent()
        L4:
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L1c
            android.view.View r0 = (android.view.View) r0
            int r1 = r0.getId()
            r2 = 16908290(0x1020002, float:2.3877235E-38)
            if (r1 != r2) goto L14
            return r4
        L14:
            android.view.ViewParent r4 = r0.getParent()
            r3 = r0
            r0 = r4
            r4 = r3
            goto L4
        L1c:
            return r4
    }

    public static final androidx.compose.runtime.Recomposer getWindowRecomposer(android.view.View r2) {
            boolean r0 = r2.isAttachedToWindow()
            if (r0 != 0) goto L1e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Cannot locate windowRecomposer; View "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r1 = " is not attached to a window"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        L1e:
            android.view.View r2 = getContentChild(r2)
            androidx.compose.runtime.CompositionContext r0 = getCompositionContext(r2)
            if (r0 != 0) goto L2f
            androidx.compose.ui.platform.WindowRecomposerPolicy r0 = androidx.compose.ui.platform.WindowRecomposerPolicy.INSTANCE
            androidx.compose.runtime.Recomposer r2 = r0.createAndInstallWindowRecomposer$ui_release(r2)
            goto L36
        L2f:
            boolean r2 = r0 instanceof androidx.compose.runtime.Recomposer
            if (r2 == 0) goto L37
            r2 = r0
            androidx.compose.runtime.Recomposer r2 = (androidx.compose.runtime.Recomposer) r2
        L36:
            return r2
        L37:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "root viewTreeParentCompositionContext is not a Recomposer"
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
    }

    public static /* synthetic */ void getWindowRecomposer$annotations(android.view.View r0) {
            return
    }

    public static final void setCompositionContext(android.view.View r1, androidx.compose.runtime.CompositionContext r2) {
            int r0 = androidx.compose.ui.R.id.androidx_compose_ui_view_composition_context
            r1.setTag(r0, r2)
            return
    }
}
