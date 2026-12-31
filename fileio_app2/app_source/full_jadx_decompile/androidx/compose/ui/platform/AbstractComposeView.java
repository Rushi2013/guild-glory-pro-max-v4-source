package androidx.compose.ui.platform;
/* compiled from: ComposeView.android.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\r\u0010*\u001a\u00020\u0012H'¢\u0006\u0002\u0010+J\u0012\u0010,\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u001c\u0010,\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u001a\u0010,\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u00101\u001a\u00020\u0007H\u0016J$\u0010,\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u00101\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\"\u0010,\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u0007H\u0016J$\u00104\u001a\u00020\u000f2\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u00101\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u000100H\u0014J,\u00104\u001a\u00020\u000f2\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u00101\u001a\u00020\u00072\b\u0010/\u001a\u0004\u0018\u0001002\u0006\u00105\u001a\u00020\u000fH\u0014J\b\u00106\u001a\u00020\u0012H\u0002J\u0006\u00107\u001a\u00020\u0012J\u0006\u00108\u001a\u00020\u0012J\b\u00109\u001a\u00020\u0012H\u0002J5\u0010:\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u00072\u0006\u0010?\u001a\u00020\u0007H\u0010¢\u0006\u0002\b@J\u001d\u0010A\u001a\u00020\u00122\u0006\u0010B\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u0007H\u0010¢\u0006\u0002\bDJ\b\u0010E\u001a\u00020\u000fH\u0016J\b\u0010F\u001a\u00020\u0012H\u0014J0\u0010G\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u00072\u0006\u0010?\u001a\u00020\u0007H\u0004J\u0018\u0010H\u001a\u00020\u00122\u0006\u0010B\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u0007H\u0004J\u0010\u0010I\u001a\u00020\u00122\u0006\u0010J\u001a\u00020\u0007H\u0016J\b\u0010K\u001a\u00020\u000bH\u0002J\u0010\u0010L\u001a\u00020\u00122\b\u0010M\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010N\u001a\u00020\u00122\u0006\u0010E\u001a\u00020\u000fH\u0016J\u000e\u0010O\u001a\u00020\u00122\u0006\u0010P\u001a\u00020QJ\b\u0010R\u001a\u00020\u000fH\u0016J\f\u0010S\u001a\u00020\u000b*\u00020\u000bH\u0002R\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001d@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u000f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0017R,\u0010#\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f8F@FX\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b$\u0010\u0014\u001a\u0004\b%\u0010\u0017\"\u0004\b&\u0010'R\u0018\u0010(\u001a\u00020\u000f*\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006T"}, d2 = {"Landroidx/compose/ui/platform/AbstractComposeView;", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "cachedViewTreeCompositionContext", "Ljava/lang/ref/WeakReference;", "Landroidx/compose/runtime/CompositionContext;", "composition", "Landroidx/compose/runtime/Composition;", "creatingComposition", "", "disposeViewCompositionStrategy", "Lkotlin/Function0;", "", "getDisposeViewCompositionStrategy$annotations", "()V", "hasComposition", "getHasComposition", "()Z", "isTransitionGroupSet", "value", "parentContext", "setParentContext", "(Landroidx/compose/runtime/CompositionContext;)V", "Landroid/os/IBinder;", "previousAttachedWindowToken", "setPreviousAttachedWindowToken", "(Landroid/os/IBinder;)V", "shouldCreateCompositionOnAttachedToWindow", "getShouldCreateCompositionOnAttachedToWindow", "showLayoutBounds", "getShowLayoutBounds$annotations", "getShowLayoutBounds", "setShowLayoutBounds", "(Z)V", "isAlive", "(Landroidx/compose/runtime/CompositionContext;)Z", "Content", "(Landroidx/compose/runtime/Composer;I)V", "addView", "child", "Landroid/view/View;", "params", "Landroid/view/ViewGroup$LayoutParams;", "index", "width", "height", "addViewInLayout", "preventRequestLayout", "checkAddView", "createComposition", "disposeComposition", "ensureCompositionCreated", "internalOnLayout", "changed", "left", "top", "right", "bottom", "internalOnLayout$ui_release", "internalOnMeasure", "widthMeasureSpec", "heightMeasureSpec", "internalOnMeasure$ui_release", "isTransitionGroup", "onAttachedToWindow", "onLayout", "onMeasure", "onRtlPropertiesChanged", "layoutDirection", "resolveParentCompositionContext", "setParentCompositionContext", "parent", "setTransitionGroup", "setViewCompositionStrategy", "strategy", "Landroidx/compose/ui/platform/ViewCompositionStrategy;", "shouldDelayChildPressedState", "cacheIfAlive", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class AbstractComposeView extends android.view.ViewGroup {
    public static final int $stable = 8;
    private java.lang.ref.WeakReference<androidx.compose.runtime.CompositionContext> cachedViewTreeCompositionContext;
    private androidx.compose.runtime.Composition composition;
    private boolean creatingComposition;
    private kotlin.jvm.functions.Function0<kotlin.Unit> disposeViewCompositionStrategy;
    private boolean isTransitionGroupSet;
    private androidx.compose.runtime.CompositionContext parentContext;
    private android.os.IBinder previousAttachedWindowToken;
    private boolean showLayoutBounds;

    static {
            return
    }

    public AbstractComposeView(android.content.Context r7) {
            r6 = this;
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public AbstractComposeView(android.content.Context r7, android.util.AttributeSet r8) {
            r6 = this;
            r4 = 4
            r5 = 0
            r3 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public AbstractComposeView(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            r1 = 0
            r0.setClipChildren(r1)
            r0.setClipToPadding(r1)
            androidx.compose.ui.platform.ViewCompositionStrategy$Companion r1 = androidx.compose.ui.platform.ViewCompositionStrategy.Companion
            androidx.compose.ui.platform.ViewCompositionStrategy r1 = r1.getDefault()
            kotlin.jvm.functions.Function0 r1 = r1.installFor(r0)
            r0.disposeViewCompositionStrategy = r1
            return
    }

    public /* synthetic */ AbstractComposeView(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r5 = r4 & 2
            if (r5 == 0) goto L5
            r2 = 0
        L5:
            r4 = r4 & 4
            if (r4 == 0) goto La
            r3 = 0
        La:
            r0.<init>(r1, r2, r3)
            return
    }

    private final androidx.compose.runtime.CompositionContext cacheIfAlive(androidx.compose.runtime.CompositionContext r3) {
            r2 = this;
            boolean r0 = r2.isAlive(r3)
            if (r0 == 0) goto L8
            r0 = r3
            goto L9
        L8:
            r0 = 0
        L9:
            if (r0 == 0) goto L12
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference
            r1.<init>(r0)
            r2.cachedViewTreeCompositionContext = r1
        L12:
            return r3
    }

    private final void checkAddView() {
            r3 = this;
            boolean r0 = r3.creatingComposition
            if (r0 == 0) goto L5
            return
        L5:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Cannot add views to "
            r1.<init>(r2)
            java.lang.Class r2 = r3.getClass()
            java.lang.String r2 = r2.getSimpleName()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = "; only Compose content is supported"
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    private final void ensureCompositionCreated() {
            r5 = this;
            androidx.compose.runtime.Composition r0 = r5.composition
            if (r0 != 0) goto L27
            r0 = 0
            r1 = 1
            r5.creatingComposition = r1     // Catch: java.lang.Throwable -> L23
            androidx.compose.runtime.CompositionContext r2 = r5.resolveParentCompositionContext()     // Catch: java.lang.Throwable -> L23
            androidx.compose.ui.platform.AbstractComposeView$ensureCompositionCreated$1 r3 = new androidx.compose.ui.platform.AbstractComposeView$ensureCompositionCreated$1     // Catch: java.lang.Throwable -> L23
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L23
            r4 = -656146368(0xffffffffd8e40040, float:-2.0055178E15)
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r4, r1, r3)     // Catch: java.lang.Throwable -> L23
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1     // Catch: java.lang.Throwable -> L23
            androidx.compose.runtime.Composition r1 = androidx.compose.ui.platform.Wrapper_androidKt.setContent(r5, r2, r1)     // Catch: java.lang.Throwable -> L23
            r5.composition = r1     // Catch: java.lang.Throwable -> L23
            r5.creatingComposition = r0
            goto L27
        L23:
            r1 = move-exception
            r5.creatingComposition = r0
            throw r1
        L27:
            return
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
            return
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
            return
    }

    private final boolean isAlive(androidx.compose.runtime.CompositionContext r2) {
            r1 = this;
            boolean r0 = r2 instanceof androidx.compose.runtime.Recomposer
            if (r0 == 0) goto L1d
            androidx.compose.runtime.Recomposer r2 = (androidx.compose.runtime.Recomposer) r2
            kotlinx.coroutines.flow.StateFlow r2 = r2.getCurrentState()
            java.lang.Object r2 = r2.getValue()
            androidx.compose.runtime.Recomposer$State r2 = (androidx.compose.runtime.Recomposer.State) r2
            androidx.compose.runtime.Recomposer$State r0 = androidx.compose.runtime.Recomposer.State.ShuttingDown
            java.lang.Enum r0 = (java.lang.Enum) r0
            int r2 = r2.compareTo(r0)
            if (r2 <= 0) goto L1b
            goto L1d
        L1b:
            r2 = 0
            goto L1e
        L1d:
            r2 = 1
        L1e:
            return r2
    }

    private final androidx.compose.runtime.CompositionContext resolveParentCompositionContext() {
            r4 = this;
            androidx.compose.runtime.CompositionContext r0 = r4.parentContext
            if (r0 != 0) goto L39
            r0 = r4
            android.view.View r0 = (android.view.View) r0
            androidx.compose.runtime.CompositionContext r1 = androidx.compose.ui.platform.WindowRecomposer_androidKt.findViewTreeCompositionContext(r0)
            r2 = 0
            if (r1 == 0) goto L13
            androidx.compose.runtime.CompositionContext r1 = r4.cacheIfAlive(r1)
            goto L14
        L13:
            r1 = r2
        L14:
            if (r1 != 0) goto L38
            java.lang.ref.WeakReference<androidx.compose.runtime.CompositionContext> r1 = r4.cachedViewTreeCompositionContext
            if (r1 == 0) goto L29
            java.lang.Object r1 = r1.get()
            androidx.compose.runtime.CompositionContext r1 = (androidx.compose.runtime.CompositionContext) r1
            if (r1 == 0) goto L29
            boolean r3 = r4.isAlive(r1)
            if (r3 == 0) goto L29
            r2 = r1
        L29:
            if (r2 != 0) goto L36
            androidx.compose.runtime.Recomposer r0 = androidx.compose.ui.platform.WindowRecomposer_androidKt.getWindowRecomposer(r0)
            androidx.compose.runtime.CompositionContext r0 = (androidx.compose.runtime.CompositionContext) r0
            androidx.compose.runtime.CompositionContext r0 = r4.cacheIfAlive(r0)
            goto L39
        L36:
            r0 = r2
            goto L39
        L38:
            r0 = r1
        L39:
            return r0
    }

    private final void setParentContext(androidx.compose.runtime.CompositionContext r2) {
            r1 = this;
            androidx.compose.runtime.CompositionContext r0 = r1.parentContext
            if (r0 == r2) goto L1d
            r1.parentContext = r2
            r0 = 0
            if (r2 == 0) goto Lb
            r1.cachedViewTreeCompositionContext = r0
        Lb:
            androidx.compose.runtime.Composition r2 = r1.composition
            if (r2 == 0) goto L1d
            r2.dispose()
            r1.composition = r0
            boolean r2 = r1.isAttachedToWindow()
            if (r2 == 0) goto L1d
            r1.ensureCompositionCreated()
        L1d:
            return
    }

    private final void setPreviousAttachedWindowToken(android.os.IBinder r2) {
            r1 = this;
            android.os.IBinder r0 = r1.previousAttachedWindowToken
            if (r0 == r2) goto L9
            r1.previousAttachedWindowToken = r2
            r2 = 0
            r1.cachedViewTreeCompositionContext = r2
        L9:
            return
    }

    public abstract void Content(androidx.compose.runtime.Composer r1, int r2);

    @Override // android.view.ViewGroup
    public void addView(android.view.View r1) {
            r0 = this;
            r0.checkAddView()
            super.addView(r1)
            return
    }

    @Override // android.view.ViewGroup
    public void addView(android.view.View r1, int r2) {
            r0 = this;
            r0.checkAddView()
            super.addView(r1, r2)
            return
    }

    @Override // android.view.ViewGroup
    public void addView(android.view.View r1, int r2, int r3) {
            r0 = this;
            r0.checkAddView()
            super.addView(r1, r2, r3)
            return
    }

    @Override // android.view.ViewGroup
    public void addView(android.view.View r1, int r2, android.view.ViewGroup.LayoutParams r3) {
            r0 = this;
            r0.checkAddView()
            super.addView(r1, r2, r3)
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(android.view.View r1, android.view.ViewGroup.LayoutParams r2) {
            r0 = this;
            r0.checkAddView()
            super.addView(r1, r2)
            return
    }

    @Override // android.view.ViewGroup
    protected boolean addViewInLayout(android.view.View r1, int r2, android.view.ViewGroup.LayoutParams r3) {
            r0 = this;
            r0.checkAddView()
            boolean r1 = super.addViewInLayout(r1, r2, r3)
            return r1
    }

    @Override // android.view.ViewGroup
    protected boolean addViewInLayout(android.view.View r1, int r2, android.view.ViewGroup.LayoutParams r3, boolean r4) {
            r0 = this;
            r0.checkAddView()
            boolean r1 = super.addViewInLayout(r1, r2, r3, r4)
            return r1
    }

    public final void createComposition() {
            r2 = this;
            androidx.compose.runtime.CompositionContext r0 = r2.parentContext
            if (r0 != 0) goto L17
            boolean r0 = r2.isAttachedToWindow()
            if (r0 == 0) goto Lb
            goto L17
        Lb:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L17:
            r2.ensureCompositionCreated()
            return
    }

    public final void disposeComposition() {
            r1 = this;
            androidx.compose.runtime.Composition r0 = r1.composition
            if (r0 == 0) goto L7
            r0.dispose()
        L7:
            r0 = 0
            r1.composition = r0
            r1.requestLayout()
            return
    }

    public final boolean getHasComposition() {
            r1 = this;
            androidx.compose.runtime.Composition r0 = r1.composition
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    protected boolean getShouldCreateCompositionOnAttachedToWindow() {
            r1 = this;
            r0 = 1
            return r0
    }

    public final boolean getShowLayoutBounds() {
            r1 = this;
            boolean r0 = r1.showLayoutBounds
            return r0
    }

    public void internalOnLayout$ui_release(boolean r3, int r4, int r5, int r6, int r7) {
            r2 = this;
            r3 = 0
            android.view.View r3 = r2.getChildAt(r3)
            if (r3 == 0) goto L1e
            int r0 = r2.getPaddingLeft()
            int r1 = r2.getPaddingTop()
            int r6 = r6 - r4
            int r4 = r2.getPaddingRight()
            int r6 = r6 - r4
            int r7 = r7 - r5
            int r4 = r2.getPaddingBottom()
            int r7 = r7 - r4
            r3.layout(r0, r1, r6, r7)
        L1e:
            return
    }

    public void internalOnMeasure$ui_release(int r6, int r7) {
            r5 = this;
            r0 = 0
            android.view.View r1 = r5.getChildAt(r0)
            if (r1 != 0) goto Lb
            super.onMeasure(r6, r7)
            return
        Lb:
            int r2 = android.view.View.MeasureSpec.getSize(r6)
            int r3 = r5.getPaddingLeft()
            int r2 = r2 - r3
            int r3 = r5.getPaddingRight()
            int r2 = r2 - r3
            int r2 = java.lang.Math.max(r0, r2)
            int r3 = android.view.View.MeasureSpec.getSize(r7)
            int r4 = r5.getPaddingTop()
            int r3 = r3 - r4
            int r4 = r5.getPaddingBottom()
            int r3 = r3 - r4
            int r0 = java.lang.Math.max(r0, r3)
            int r6 = android.view.View.MeasureSpec.getMode(r6)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r6)
            int r7 = android.view.View.MeasureSpec.getMode(r7)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r7)
            r1.measure(r6, r7)
            int r6 = r1.getMeasuredWidth()
            int r7 = r5.getPaddingLeft()
            int r6 = r6 + r7
            int r7 = r5.getPaddingRight()
            int r6 = r6 + r7
            int r7 = r1.getMeasuredHeight()
            int r0 = r5.getPaddingTop()
            int r7 = r7 + r0
            int r0 = r5.getPaddingBottom()
            int r7 = r7 + r0
            r5.setMeasuredDimension(r6, r7)
            return
    }

    @Override // android.view.ViewGroup
    public boolean isTransitionGroup() {
            r1 = this;
            boolean r0 = r1.isTransitionGroupSet
            if (r0 == 0) goto Ld
            boolean r0 = super.isTransitionGroup()
            if (r0 == 0) goto Lb
            goto Ld
        Lb:
            r0 = 0
            goto Le
        Ld:
            r0 = 1
        Le:
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
            r1 = this;
            super.onAttachedToWindow()
            android.os.IBinder r0 = r1.getWindowToken()
            r1.setPreviousAttachedWindowToken(r0)
            boolean r0 = r1.getShouldCreateCompositionOnAttachedToWindow()
            if (r0 == 0) goto L13
            r1.ensureCompositionCreated()
        L13:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            r0.internalOnLayout$ui_release(r1, r2, r3, r4, r5)
            return
    }

    @Override // android.view.View
    protected final void onMeasure(int r1, int r2) {
            r0 = this;
            r0.ensureCompositionCreated()
            r0.internalOnMeasure$ui_release(r1, r2)
            return
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int r2) {
            r1 = this;
            r0 = 0
            android.view.View r0 = r1.getChildAt(r0)
            if (r0 != 0) goto L8
            goto Lb
        L8:
            r0.setLayoutDirection(r2)
        Lb:
            return
    }

    public final void setParentCompositionContext(androidx.compose.runtime.CompositionContext r1) {
            r0 = this;
            r0.setParentContext(r1)
            return
    }

    public final void setShowLayoutBounds(boolean r2) {
            r1 = this;
            r1.showLayoutBounds = r2
            r0 = 0
            android.view.View r0 = r1.getChildAt(r0)
            if (r0 == 0) goto Le
            androidx.compose.ui.node.Owner r0 = (androidx.compose.ui.node.Owner) r0
            r0.setShowLayoutBounds(r2)
        Le:
            return
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean r1) {
            r0 = this;
            super.setTransitionGroup(r1)
            r1 = 1
            r0.isTransitionGroupSet = r1
            return
    }

    public final void setViewCompositionStrategy(androidx.compose.ui.platform.ViewCompositionStrategy r2) {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.disposeViewCompositionStrategy
            if (r0 == 0) goto L7
            r0.invoke()
        L7:
            kotlin.jvm.functions.Function0 r2 = r2.installFor(r1)
            r1.disposeViewCompositionStrategy = r2
            return
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
            r1 = this;
            r0 = 0
            return r0
    }
}
