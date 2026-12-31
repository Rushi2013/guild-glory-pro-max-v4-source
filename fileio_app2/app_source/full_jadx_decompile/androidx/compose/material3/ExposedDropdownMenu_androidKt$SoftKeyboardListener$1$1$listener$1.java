package androidx.compose.material3;
/* compiled from: ExposedDropdownMenu.android.kt */
@kotlin.Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\u0006H\u0002J\b\u0010\r\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"androidx/compose/material3/ExposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$listener$1", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "isListeningToGlobalLayout", "", "dispose", "", "onGlobalLayout", "onViewAttachedToWindow", "p0", "Landroid/view/View;", "onViewDetachedFromWindow", "registerOnGlobalLayoutListener", "unregisterOnGlobalLayoutListener", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ExposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$listener$1 implements android.view.View.OnAttachStateChangeListener, android.view.ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ kotlin.jvm.functions.Function0<kotlin.Unit> $onKeyboardVisibilityChange;
    final /* synthetic */ android.view.View $view;
    private boolean isListeningToGlobalLayout;

    ExposedDropdownMenu_androidKt$SoftKeyboardListener$1$1$listener$1(android.view.View r1, kotlin.jvm.functions.Function0<kotlin.Unit> r2) {
            r0 = this;
            r0.$view = r1
            r0.$onKeyboardVisibilityChange = r2
            r0.<init>()
            r2 = r0
            android.view.View$OnAttachStateChangeListener r2 = (android.view.View.OnAttachStateChangeListener) r2
            r1.addOnAttachStateChangeListener(r2)
            r0.registerOnGlobalLayoutListener()
            return
    }

    private final void registerOnGlobalLayoutListener() {
            r2 = this;
            boolean r0 = r2.isListeningToGlobalLayout
            if (r0 != 0) goto L1c
            android.view.View r0 = r2.$view
            boolean r0 = r0.isAttachedToWindow()
            if (r0 != 0) goto Ld
            goto L1c
        Ld:
            android.view.View r0 = r2.$view
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            r1 = r2
            android.view.ViewTreeObserver$OnGlobalLayoutListener r1 = (android.view.ViewTreeObserver.OnGlobalLayoutListener) r1
            r0.addOnGlobalLayoutListener(r1)
            r0 = 1
            r2.isListeningToGlobalLayout = r0
        L1c:
            return
    }

    private final void unregisterOnGlobalLayoutListener() {
            r2 = this;
            boolean r0 = r2.isListeningToGlobalLayout
            if (r0 != 0) goto L5
            return
        L5:
            android.view.View r0 = r2.$view
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            r1 = r2
            android.view.ViewTreeObserver$OnGlobalLayoutListener r1 = (android.view.ViewTreeObserver.OnGlobalLayoutListener) r1
            r0.removeOnGlobalLayoutListener(r1)
            r0 = 0
            r2.isListeningToGlobalLayout = r0
            return
    }

    public final void dispose() {
            r2 = this;
            r2.unregisterOnGlobalLayoutListener()
            android.view.View r0 = r2.$view
            r1 = r2
            android.view.View$OnAttachStateChangeListener r1 = (android.view.View.OnAttachStateChangeListener) r1
            r0.removeOnAttachStateChangeListener(r1)
            return
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.$onKeyboardVisibilityChange
            r0.invoke()
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(android.view.View r1) {
            r0 = this;
            r0.registerOnGlobalLayoutListener()
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(android.view.View r1) {
            r0 = this;
            r0.unregisterOnGlobalLayoutListener()
            return
    }
}
