package androidx.compose.ui.input.pointer;
/* compiled from: PointerInteropFilter.android.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R(\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInteropFilter;", "Landroidx/compose/ui/input/pointer/PointerInputModifier;", "()V", "disallowIntercept", "", "getDisallowIntercept$ui_release", "()Z", "setDisallowIntercept$ui_release", "(Z)V", "onTouchEvent", "Lkotlin/Function1;", "Landroid/view/MotionEvent;", "getOnTouchEvent", "()Lkotlin/jvm/functions/Function1;", "setOnTouchEvent", "(Lkotlin/jvm/functions/Function1;)V", "pointerInputFilter", "Landroidx/compose/ui/input/pointer/PointerInputFilter;", "getPointerInputFilter", "()Landroidx/compose/ui/input/pointer/PointerInputFilter;", "value", "Landroidx/compose/ui/input/pointer/RequestDisallowInterceptTouchEvent;", "requestDisallowInterceptTouchEvent", "getRequestDisallowInterceptTouchEvent", "()Landroidx/compose/ui/input/pointer/RequestDisallowInterceptTouchEvent;", "setRequestDisallowInterceptTouchEvent", "(Landroidx/compose/ui/input/pointer/RequestDisallowInterceptTouchEvent;)V", "DispatchToViewState", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerInteropFilter implements androidx.compose.ui.input.pointer.PointerInputModifier {
    public static final int $stable = 0;
    private boolean disallowIntercept;
    public kotlin.jvm.functions.Function1<? super android.view.MotionEvent, java.lang.Boolean> onTouchEvent;
    private final androidx.compose.ui.input.pointer.PointerInputFilter pointerInputFilter;
    private androidx.compose.ui.input.pointer.RequestDisallowInterceptTouchEvent requestDisallowInterceptTouchEvent;

    /* compiled from: PointerInteropFilter.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInteropFilter$DispatchToViewState;", "", "(Ljava/lang/String;I)V", "Unknown", "Dispatching", "NotDispatching", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private enum DispatchToViewState extends java.lang.Enum<androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState> {
        private static final /* synthetic */ androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState[] $VALUES = null;
        public static final androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState Dispatching = null;
        public static final androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState NotDispatching = null;
        public static final androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState Unknown = null;

        private static final /* synthetic */ androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState[] $values() {
                androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState r0 = androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState.Unknown
                androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState r1 = androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState.Dispatching
                androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState r2 = androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState.NotDispatching
                androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState[] r0 = new androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState[]{r0, r1, r2}
                return r0
        }

        static {
                androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState r0 = new androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState
                java.lang.String r1 = "Unknown"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState.Unknown = r0
                androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState r0 = new androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState
                java.lang.String r1 = "Dispatching"
                r2 = 1
                r0.<init>(r1, r2)
                androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState.Dispatching = r0
                androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState r0 = new androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState
                java.lang.String r1 = "NotDispatching"
                r2 = 2
                r0.<init>(r1, r2)
                androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState.NotDispatching = r0
                androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState[] r0 = $values()
                androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState.$VALUES = r0
                return
        }

        DispatchToViewState(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState valueOf(java.lang.String r1) {
                java.lang.Class<androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState> r0 = androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState r1 = (androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState) r1
                return r1
        }

        public static androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState[] values() {
                androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState[] r0 = androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.compose.ui.input.pointer.PointerInteropFilter$DispatchToViewState[] r0 = (androidx.compose.ui.input.pointer.PointerInteropFilter.DispatchToViewState[]) r0
                return r0
        }
    }

    static {
            return
    }

    public PointerInteropFilter() {
            r1 = this;
            r1.<init>()
            androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1 r0 = new androidx.compose.ui.input.pointer.PointerInteropFilter$pointerInputFilter$1
            r0.<init>(r1)
            androidx.compose.ui.input.pointer.PointerInputFilter r0 = (androidx.compose.ui.input.pointer.PointerInputFilter) r0
            r1.pointerInputFilter = r0
            return
    }

    public final boolean getDisallowIntercept$ui_release() {
            r1 = this;
            boolean r0 = r1.disallowIntercept
            return r0
    }

    public final kotlin.jvm.functions.Function1<android.view.MotionEvent, java.lang.Boolean> getOnTouchEvent() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super android.view.MotionEvent, java.lang.Boolean> r0 = r1.onTouchEvent
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "onTouchEvent"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputModifier
    public androidx.compose.ui.input.pointer.PointerInputFilter getPointerInputFilter() {
            r1 = this;
            androidx.compose.ui.input.pointer.PointerInputFilter r0 = r1.pointerInputFilter
            return r0
    }

    public final androidx.compose.ui.input.pointer.RequestDisallowInterceptTouchEvent getRequestDisallowInterceptTouchEvent() {
            r1 = this;
            androidx.compose.ui.input.pointer.RequestDisallowInterceptTouchEvent r0 = r1.requestDisallowInterceptTouchEvent
            return r0
    }

    public final void setDisallowIntercept$ui_release(boolean r1) {
            r0 = this;
            r0.disallowIntercept = r1
            return
    }

    public final void setOnTouchEvent(kotlin.jvm.functions.Function1<? super android.view.MotionEvent, java.lang.Boolean> r1) {
            r0 = this;
            r0.onTouchEvent = r1
            return
    }

    public final void setRequestDisallowInterceptTouchEvent(androidx.compose.ui.input.pointer.RequestDisallowInterceptTouchEvent r3) {
            r2 = this;
            androidx.compose.ui.input.pointer.RequestDisallowInterceptTouchEvent r0 = r2.requestDisallowInterceptTouchEvent
            if (r0 != 0) goto L5
            goto L9
        L5:
            r1 = 0
            r0.setPointerInteropFilter$ui_release(r1)
        L9:
            r2.requestDisallowInterceptTouchEvent = r3
            if (r3 != 0) goto Le
            goto L11
        Le:
            r3.setPointerInteropFilter$ui_release(r2)
        L11:
            return
    }
}
