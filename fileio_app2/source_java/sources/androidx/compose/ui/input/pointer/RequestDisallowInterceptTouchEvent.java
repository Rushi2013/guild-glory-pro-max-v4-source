package androidx.compose.ui.input.pointer;
/* compiled from: PointerInteropFilter.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0011\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0096\u0002R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Landroidx/compose/ui/input/pointer/RequestDisallowInterceptTouchEvent;", "Lkotlin/Function1;", "", "", "()V", "pointerInteropFilter", "Landroidx/compose/ui/input/pointer/PointerInteropFilter;", "getPointerInteropFilter$ui_release", "()Landroidx/compose/ui/input/pointer/PointerInteropFilter;", "setPointerInteropFilter$ui_release", "(Landroidx/compose/ui/input/pointer/PointerInteropFilter;)V", "invoke", "disallowIntercept", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RequestDisallowInterceptTouchEvent implements kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> {
    public static final int $stable = 8;
    private androidx.compose.ui.input.pointer.PointerInteropFilter pointerInteropFilter;

    static {
            return
    }

    public RequestDisallowInterceptTouchEvent() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.ui.input.pointer.PointerInteropFilter getPointerInteropFilter$ui_release() {
            r1 = this;
            androidx.compose.ui.input.pointer.PointerInteropFilter r0 = r1.pointerInteropFilter
            return r0
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r0.invoke(r1)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
    }

    public void invoke(boolean r2) {
            r1 = this;
            androidx.compose.ui.input.pointer.PointerInteropFilter r0 = r1.pointerInteropFilter
            if (r0 != 0) goto L5
            goto L8
        L5:
            r0.setDisallowIntercept$ui_release(r2)
        L8:
            return
    }

    public final void setPointerInteropFilter$ui_release(androidx.compose.ui.input.pointer.PointerInteropFilter r1) {
            r0 = this;
            r0.pointerInteropFilter = r1
            return
    }
}
