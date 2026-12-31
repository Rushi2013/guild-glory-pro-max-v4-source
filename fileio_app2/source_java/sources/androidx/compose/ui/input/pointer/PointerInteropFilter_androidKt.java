package androidx.compose.ui.input.pointer;
/* compiled from: PointerInteropFilter.android.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a/\u0010\u0000\u001a\u00020\u0001*\u00020\u00012!\u0010\u0002\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003H\u0007\u001a,\u0010\t\u001a\u00020\u0001*\u00020\u00012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\u0003H\u0007\u001a\u0014\u0010\t\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000fH\u0001¨\u0006\u0010"}, d2 = {"motionEventSpy", "Landroidx/compose/ui/Modifier;", "watcher", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "Lkotlin/ParameterName;", "name", "motionEvent", "", "pointerInteropFilter", "requestDisallowInterceptTouchEvent", "Landroidx/compose/ui/input/pointer/RequestDisallowInterceptTouchEvent;", "onTouchEvent", "", "view", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerInteropFilter_androidKt {
    public static final androidx.compose.ui.Modifier motionEventSpy(androidx.compose.ui.Modifier r2, kotlin.jvm.functions.Function1<? super android.view.MotionEvent, kotlin.Unit> r3) {
            androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt$motionEventSpy$1 r0 = new androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt$motionEventSpy$1
            r1 = 0
            r0.<init>(r3, r1)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r2, r3, r0)
            return r2
    }

    public static final androidx.compose.ui.Modifier pointerInteropFilter(androidx.compose.ui.Modifier r2, androidx.compose.ui.input.pointer.RequestDisallowInterceptTouchEvent r3, kotlin.jvm.functions.Function1<? super android.view.MotionEvent, java.lang.Boolean> r4) {
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto Le
            androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt$pointerInteropFilter$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt$pointerInteropFilter$$inlined$debugInspectorInfo$1
            r0.<init>(r3, r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L12
        Le:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L12:
            androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt$pointerInteropFilter$2 r1 = new androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt$pointerInteropFilter$2
            r1.<init>(r4, r3)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.composed(r2, r0, r1)
            return r2
    }

    public static final androidx.compose.ui.Modifier pointerInteropFilter(androidx.compose.ui.Modifier r2, androidx.compose.ui.viewinterop.AndroidViewHolder r3) {
            androidx.compose.ui.input.pointer.PointerInteropFilter r0 = new androidx.compose.ui.input.pointer.PointerInteropFilter
            r0.<init>()
            androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt$pointerInteropFilter$3 r1 = new androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt$pointerInteropFilter$3
            r1.<init>(r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.setOnTouchEvent(r1)
            androidx.compose.ui.input.pointer.RequestDisallowInterceptTouchEvent r1 = new androidx.compose.ui.input.pointer.RequestDisallowInterceptTouchEvent
            r1.<init>()
            r0.setRequestDisallowInterceptTouchEvent(r1)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r3.setOnRequestDisallowInterceptTouchEvent$ui_release(r1)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r2 = r2.then(r0)
            return r2
    }

    public static /* synthetic */ androidx.compose.ui.Modifier pointerInteropFilter$default(androidx.compose.ui.Modifier r0, androidx.compose.ui.input.pointer.RequestDisallowInterceptTouchEvent r1, kotlin.jvm.functions.Function1 r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto L5
            r1 = 0
        L5:
            androidx.compose.ui.Modifier r0 = pointerInteropFilter(r0, r1, r2)
            return r0
    }
}
