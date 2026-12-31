package androidx.compose.ui.window;
/* compiled from: AndroidDialog.android.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\r\u0010#\u001a\u00020\nH\u0017¢\u0006\u0002\u0010$J5\u0010%\u001a\u00020\n2\u0006\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\u00142\u0006\u0010)\u001a\u00020\u00142\u0006\u0010*\u001a\u00020\u0014H\u0010¢\u0006\u0002\b+J\u001d\u0010,\u001a\u00020\n2\u0006\u0010-\u001a\u00020\u00142\u0006\u0010.\u001a\u00020\u0014H\u0010¢\u0006\u0002\b/J&\u0010\u000f\u001a\u00020\n2\u0006\u00100\u001a\u0002012\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000b¢\u0006\u0002\u00102RA\u0010\f\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000b2\u0011\u0010\b\u001a\r\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\b\u000b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u001e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u0019@RX\u0094\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001c\"\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00063"}, d2 = {"Landroidx/compose/ui/window/DialogLayout;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroidx/compose/ui/window/DialogWindowProvider;", "context", "Landroid/content/Context;", "window", "Landroid/view/Window;", "(Landroid/content/Context;Landroid/view/Window;)V", "<set-?>", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "content", "getContent", "()Lkotlin/jvm/functions/Function2;", "setContent", "(Lkotlin/jvm/functions/Function2;)V", "content$delegate", "Landroidx/compose/runtime/MutableState;", "displayHeight", "", "getDisplayHeight", "()I", "displayWidth", "getDisplayWidth", "", "shouldCreateCompositionOnAttachedToWindow", "getShouldCreateCompositionOnAttachedToWindow", "()Z", "usePlatformDefaultWidth", "getUsePlatformDefaultWidth", "setUsePlatformDefaultWidth", "(Z)V", "getWindow", "()Landroid/view/Window;", "Content", "(Landroidx/compose/runtime/Composer;I)V", "internalOnLayout", "changed", "left", "top", "right", "bottom", "internalOnLayout$ui_release", "internalOnMeasure", "widthMeasureSpec", "heightMeasureSpec", "internalOnMeasure$ui_release", "parent", "Landroidx/compose/runtime/CompositionContext;", "(Landroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DialogLayout extends androidx.compose.ui.platform.AbstractComposeView implements androidx.compose.ui.window.DialogWindowProvider {
    private final androidx.compose.runtime.MutableState content$delegate;
    private boolean shouldCreateCompositionOnAttachedToWindow;
    private boolean usePlatformDefaultWidth;
    private final android.view.Window window;

    public DialogLayout(android.content.Context r7, android.view.Window r8) {
            r6 = this;
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r6.window = r8
            androidx.compose.ui.window.ComposableSingletons$AndroidDialog_androidKt r7 = androidx.compose.ui.window.ComposableSingletons$AndroidDialog_androidKt.INSTANCE
            kotlin.jvm.functions.Function2 r7 = r7.m6556getLambda1$ui_release()
            r8 = 0
            r0 = 2
            androidx.compose.runtime.MutableState r7 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r7, r8, r0, r8)
            r6.content$delegate = r7
            return
    }

    private final kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> getContent() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.content$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            return r0
    }

    private final int getDisplayHeight() {
            r2 = this;
            android.content.Context r0 = r2.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            android.content.Context r1 = r2.getContext()
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.screenHeightDp
            float r1 = (float) r1
            float r1 = r1 * r0
            int r0 = java.lang.Math.round(r1)
            return r0
    }

    private final int getDisplayWidth() {
            r2 = this;
            android.content.Context r0 = r2.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            android.content.Context r1 = r2.getContext()
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            int r1 = r1.screenWidthDp
            float r1 = (float) r1
            float r1 = r1 * r0
            int r0 = java.lang.Math.round(r1)
            return r0
    }

    private final void setContent(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.content$delegate
            r0.setValue(r2)
            return
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void Content(androidx.compose.runtime.Composer r5, int r6) {
            r4 = this;
            r0 = 1735448596(0x6770d814, float:1.1373539E24)
            androidx.compose.runtime.Composer r5 = r5.startRestartGroup(r0)
            java.lang.String r1 = "C(Content)281@11015L9:AndroidDialog.android.kt#2oxthz"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r1)
            r1 = r6 & 6
            r2 = 2
            if (r1 != 0) goto L1c
            boolean r1 = r5.changedInstance(r4)
            if (r1 == 0) goto L19
            r1 = 4
            goto L1a
        L19:
            r1 = r2
        L1a:
            r1 = r1 | r6
            goto L1d
        L1c:
            r1 = r6
        L1d:
            r3 = r1 & 3
            if (r3 != r2) goto L2c
            boolean r2 = r5.getSkipping()
            if (r2 != 0) goto L28
            goto L2c
        L28:
            r5.skipToGroupEnd()
            goto L4d
        L2c:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L38
            r2 = -1
            java.lang.String r3 = "androidx.compose.ui.window.DialogLayout.Content (AndroidDialog.android.kt:280)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L38:
            kotlin.jvm.functions.Function2 r0 = r4.getContent()
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.invoke(r5, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L4d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4d:
            androidx.compose.runtime.ScopeUpdateScope r5 = r5.endRestartGroup()
            if (r5 == 0) goto L5d
            androidx.compose.ui.window.DialogLayout$Content$4 r0 = new androidx.compose.ui.window.DialogLayout$Content$4
            r0.<init>(r4, r6)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r5.updateScope(r0)
        L5d:
            return
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    protected boolean getShouldCreateCompositionOnAttachedToWindow() {
            r1 = this;
            boolean r0 = r1.shouldCreateCompositionOnAttachedToWindow
            return r0
    }

    public final boolean getUsePlatformDefaultWidth() {
            r1 = this;
            boolean r0 = r1.usePlatformDefaultWidth
            return r0
    }

    @Override // androidx.compose.ui.window.DialogWindowProvider
    public android.view.Window getWindow() {
            r1 = this;
            android.view.Window r0 = r1.window
            return r0
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void internalOnLayout$ui_release(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            super.internalOnLayout$ui_release(r1, r2, r3, r4, r5)
            boolean r1 = r0.usePlatformDefaultWidth
            if (r1 != 0) goto L1e
            r1 = 0
            android.view.View r1 = r0.getChildAt(r1)
            if (r1 != 0) goto Lf
            return
        Lf:
            android.view.Window r2 = r0.getWindow()
            int r3 = r1.getMeasuredWidth()
            int r1 = r1.getMeasuredHeight()
            r2.setLayout(r3, r1)
        L1e:
            return
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void internalOnMeasure$ui_release(int r2, int r3) {
            r1 = this;
            boolean r0 = r1.usePlatformDefaultWidth
            if (r0 == 0) goto L8
            super.internalOnMeasure$ui_release(r2, r3)
            goto L1d
        L8:
            int r2 = r1.getDisplayWidth()
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r3)
            int r0 = r1.getDisplayHeight()
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            super.internalOnMeasure$ui_release(r2, r3)
        L1d:
            return
    }

    public final void setContent(androidx.compose.runtime.CompositionContext r1, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r2) {
            r0 = this;
            r0.setParentCompositionContext(r1)
            r0.setContent(r2)
            r1 = 1
            r0.shouldCreateCompositionOnAttachedToWindow = r1
            r0.createComposition()
            return
    }

    public final void setUsePlatformDefaultWidth(boolean r1) {
            r0 = this;
            r0.usePlatformDefaultWidth = r1
            return
    }
}
