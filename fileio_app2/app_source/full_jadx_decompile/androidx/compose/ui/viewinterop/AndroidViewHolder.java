package androidx.compose.ui.viewinterop;
/* compiled from: AndroidViewHolder.android.kt */
@kotlin.Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0007\n\u0002\b\u001a\b\u0010\u0018\u0000 \u009a\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u009a\u0001B7\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\u0012\u0010\\\u001a\u00020\u001a2\b\u0010]\u001a\u0004\u0018\u00010^H\u0016J\b\u0010_\u001a\u00020`H\u0016J\u000e\u0010a\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`bJ\n\u0010c\u001a\u0004\u0018\u00010dH\u0016J\b\u0010e\u001a\u00020\nH\u0016J\u001e\u0010f\u001a\u0004\u0018\u00010g2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010h\u001a\u0004\u0018\u00010iH\u0016J\u0006\u0010j\u001a\u000206J\b\u0010k\u001a\u00020\u001aH\u0016J \u0010l\u001a\u00020\n2\u0006\u0010m\u001a\u00020\n2\u0006\u0010n\u001a\u00020\n2\u0006\u0010o\u001a\u00020\nH\u0002J\b\u0010p\u001a\u000206H\u0014J\b\u0010q\u001a\u000206H\u0016J\u0018\u0010r\u001a\u0002062\u0006\u0010s\u001a\u00020\u000e2\u0006\u0010t\u001a\u00020\u000eH\u0016J\b\u0010u\u001a\u000206H\u0014J0\u0010v\u001a\u0002062\u0006\u0010w\u001a\u00020\u001a2\u0006\u0010x\u001a\u00020\n2\u0006\u0010y\u001a\u00020\n2\u0006\u0010z\u001a\u00020\n2\u0006\u0010{\u001a\u00020\nH\u0014J\u0018\u0010|\u001a\u0002062\u0006\u0010}\u001a\u00020\n2\u0006\u0010~\u001a\u00020\nH\u0014J-\u0010\u007f\u001a\u00020\u001a2\u0006\u0010t\u001a\u00020\u000e2\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\b\u0010\u0082\u0001\u001a\u00030\u0081\u00012\u0007\u0010\u0083\u0001\u001a\u00020\u001aH\u0016J%\u0010\u0084\u0001\u001a\u00020\u001a2\u0006\u0010t\u001a\u00020\u000e2\b\u0010\u0080\u0001\u001a\u00030\u0081\u00012\b\u0010\u0082\u0001\u001a\u00030\u0081\u0001H\u0016J5\u0010\u0085\u0001\u001a\u0002062\u0006\u0010t\u001a\u00020\u000e2\u0007\u0010\u0086\u0001\u001a\u00020\n2\u0007\u0010\u0087\u0001\u001a\u00020\n2\u0007\u0010\u0083\u0001\u001a\u00020+2\u0007\u0010\u0088\u0001\u001a\u00020\nH\u0016J>\u0010\u0089\u0001\u001a\u0002062\u0006\u0010t\u001a\u00020\u000e2\u0007\u0010\u008a\u0001\u001a\u00020\n2\u0007\u0010\u008b\u0001\u001a\u00020\n2\u0007\u0010\u008c\u0001\u001a\u00020\n2\u0007\u0010\u008d\u0001\u001a\u00020\n2\u0007\u0010\u0088\u0001\u001a\u00020\nH\u0016JG\u0010\u0089\u0001\u001a\u0002062\u0006\u0010t\u001a\u00020\u000e2\u0007\u0010\u008a\u0001\u001a\u00020\n2\u0007\u0010\u008b\u0001\u001a\u00020\n2\u0007\u0010\u008c\u0001\u001a\u00020\n2\u0007\u0010\u008d\u0001\u001a\u00020\n2\u0007\u0010\u0088\u0001\u001a\u00020\n2\u0007\u0010\u0083\u0001\u001a\u00020+H\u0016J+\u0010\u008e\u0001\u001a\u0002062\u0006\u0010s\u001a\u00020\u000e2\u0006\u0010t\u001a\u00020\u000e2\u0007\u0010\u008f\u0001\u001a\u00020\n2\u0007\u0010\u0088\u0001\u001a\u00020\nH\u0016J\t\u0010\u0090\u0001\u001a\u000206H\u0016J\t\u0010\u0091\u0001\u001a\u000206H\u0016J+\u0010\u0092\u0001\u001a\u00020\u001a2\u0006\u0010s\u001a\u00020\u000e2\u0006\u0010t\u001a\u00020\u000e2\u0007\u0010\u008f\u0001\u001a\u00020\n2\u0007\u0010\u0088\u0001\u001a\u00020\nH\u0016J\u001a\u0010\u0093\u0001\u001a\u0002062\u0006\u0010t\u001a\u00020\u000e2\u0007\u0010\u0088\u0001\u001a\u00020\nH\u0016J\u0012\u0010\u0094\u0001\u001a\u0002062\u0007\u0010\u0095\u0001\u001a\u00020\nH\u0014J\u0007\u0010\u0096\u0001\u001a\u000206J\u0012\u0010\u0097\u0001\u001a\u0002062\u0007\u0010\u0098\u0001\u001a\u00020\u001aH\u0016J\t\u0010\u0099\u0001\u001a\u00020\u001aH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010 \u001a\u00020!¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R(\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u0012\u001a\u0004\u0018\u00010$@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010-\u001a\u00020,2\u0006\u0010\u0012\u001a\u00020,@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R(\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u000206\u0018\u000105X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R(\u0010;\u001a\u0010\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u000206\u0018\u000105X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u00108\"\u0004\b=\u0010:R(\u0010>\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u000206\u0018\u000105X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u00108\"\u0004\b@\u0010:R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010C\u001a\b\u0012\u0004\u0012\u0002060B2\f\u0010A\u001a\b\u0012\u0004\u0012\u0002060B@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR0\u0010H\u001a\b\u0012\u0004\u0012\u0002060B2\f\u0010A\u001a\b\u0012\u0004\u0012\u0002060B@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010E\"\u0004\bJ\u0010GR\u0014\u0010K\u001a\b\u0012\u0004\u0012\u0002060BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010L\u001a\b\u0012\u0004\u0012\u0002060BX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010N\u001a\u0004\u0018\u00010M2\b\u0010\u0012\u001a\u0004\u0018\u00010M@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0014\u0010S\u001a\u00020T8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010VR0\u0010W\u001a\b\u0012\u0004\u0012\u0002060B2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002060B@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010E\"\u0004\bY\u0010GR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010[¨\u0006\u009b\u0001"}, d2 = {"Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroid/view/ViewGroup;", "Landroidx/core/view/NestedScrollingParent3;", "Landroidx/compose/runtime/ComposeNodeLifecycleCallback;", "Landroidx/compose/ui/node/OwnerScope;", "context", "Landroid/content/Context;", "parentContext", "Landroidx/compose/runtime/CompositionContext;", "compositeKeyHash", "", "dispatcher", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "view", "Landroid/view/View;", "owner", "Landroidx/compose/ui/node/Owner;", "(Landroid/content/Context;Landroidx/compose/runtime/CompositionContext;ILandroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;Landroid/view/View;Landroidx/compose/ui/node/Owner;)V", "value", "Landroidx/compose/ui/unit/Density;", "density", "getDensity", "()Landroidx/compose/ui/unit/Density;", "setDensity", "(Landroidx/compose/ui/unit/Density;)V", "hasUpdateBlock", "", "isDrawing", "isValidOwnerScope", "()Z", "lastHeightMeasureSpec", "lastWidthMeasureSpec", "layoutNode", "Landroidx/compose/ui/node/LayoutNode;", "getLayoutNode", "()Landroidx/compose/ui/node/LayoutNode;", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "getLifecycleOwner", "()Landroidx/lifecycle/LifecycleOwner;", "setLifecycleOwner", "(Landroidx/lifecycle/LifecycleOwner;)V", "location", "", "Landroidx/compose/ui/Modifier;", "modifier", "getModifier", "()Landroidx/compose/ui/Modifier;", "setModifier", "(Landroidx/compose/ui/Modifier;)V", "nestedScrollingParentHelper", "Landroidx/core/view/NestedScrollingParentHelper;", "onDensityChanged", "Lkotlin/Function1;", "", "getOnDensityChanged$ui_release", "()Lkotlin/jvm/functions/Function1;", "setOnDensityChanged$ui_release", "(Lkotlin/jvm/functions/Function1;)V", "onModifierChanged", "getOnModifierChanged$ui_release", "setOnModifierChanged$ui_release", "onRequestDisallowInterceptTouchEvent", "getOnRequestDisallowInterceptTouchEvent$ui_release", "setOnRequestDisallowInterceptTouchEvent$ui_release", "<set-?>", "Lkotlin/Function0;", "release", "getRelease", "()Lkotlin/jvm/functions/Function0;", "setRelease", "(Lkotlin/jvm/functions/Function0;)V", "reset", "getReset", "setReset", "runInvalidate", "runUpdate", "Landroidx/savedstate/SavedStateRegistryOwner;", "savedStateRegistryOwner", "getSavedStateRegistryOwner", "()Landroidx/savedstate/SavedStateRegistryOwner;", "setSavedStateRegistryOwner", "(Landroidx/savedstate/SavedStateRegistryOwner;)V", "snapshotObserver", "Landroidx/compose/ui/node/OwnerSnapshotObserver;", "getSnapshotObserver", "()Landroidx/compose/ui/node/OwnerSnapshotObserver;", "update", "getUpdate", "setUpdate", "getView", "()Landroid/view/View;", "gatherTransparentRegion", "region", "Landroid/graphics/Region;", "getAccessibilityClassName", "", "getInteropView", "Landroidx/compose/ui/viewinterop/InteropView;", "getLayoutParams", "Landroid/view/ViewGroup$LayoutParams;", "getNestedScrollAxes", "invalidateChildInParent", "Landroid/view/ViewParent;", "dirty", "Landroid/graphics/Rect;", "invalidateOrDefer", "isNestedScrollingEnabled", "obtainMeasureSpec", "min", "max", "preferred", "onAttachedToWindow", "onDeactivate", "onDescendantInvalidated", "child", "target", "onDetachedFromWindow", "onLayout", "changed", "l", "t", "r", "b", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onNestedFling", "velocityX", "", "velocityY", "consumed", "onNestedPreFling", "onNestedPreScroll", "dx", "dy", "type", "onNestedScroll", "dxConsumed", "dyConsumed", "dxUnconsumed", "dyUnconsumed", "onNestedScrollAccepted", "axes", "onRelease", "onReuse", "onStartNestedScroll", "onStopNestedScroll", "onWindowVisibilityChanged", "visibility", "remeasure", "requestDisallowInterceptTouchEvent", "disallowIntercept", "shouldDelayChildPressedState", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public class AndroidViewHolder extends android.view.ViewGroup implements androidx.core.view.NestedScrollingParent3, androidx.compose.runtime.ComposeNodeLifecycleCallback, androidx.compose.ui.node.OwnerScope {
    public static final int $stable = 0;
    public static final androidx.compose.ui.viewinterop.AndroidViewHolder.Companion Companion = null;
    private static final kotlin.jvm.functions.Function1<androidx.compose.ui.viewinterop.AndroidViewHolder, kotlin.Unit> OnCommitAffectingUpdate = null;
    private final int compositeKeyHash;
    private androidx.compose.ui.unit.Density density;
    private final androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher dispatcher;
    private boolean hasUpdateBlock;
    private boolean isDrawing;
    private int lastHeightMeasureSpec;
    private int lastWidthMeasureSpec;
    private final androidx.compose.ui.node.LayoutNode layoutNode;
    private androidx.lifecycle.LifecycleOwner lifecycleOwner;
    private final int[] location;
    private androidx.compose.ui.Modifier modifier;
    private final androidx.core.view.NestedScrollingParentHelper nestedScrollingParentHelper;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, kotlin.Unit> onDensityChanged;
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier, kotlin.Unit> onModifierChanged;
    private kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> onRequestDisallowInterceptTouchEvent;
    private final androidx.compose.ui.node.Owner owner;
    private kotlin.jvm.functions.Function0<kotlin.Unit> release;
    private kotlin.jvm.functions.Function0<kotlin.Unit> reset;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> runInvalidate;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> runUpdate;
    private androidx.savedstate.SavedStateRegistryOwner savedStateRegistryOwner;
    private kotlin.jvm.functions.Function0<kotlin.Unit> update;
    private final android.view.View view;

    /* compiled from: AndroidViewHolder.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/viewinterop/AndroidViewHolder$Companion;", "", "()V", "OnCommitAffectingUpdate", "Lkotlin/Function1;", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    public static /* synthetic */ void $r8$lambda$CDYlMSaQ0i2rQTpZsC6cOjKryZY(kotlin.jvm.functions.Function0 r0) {
            invalidateOrDefer$lambda$2(r0)
            return
    }

    static {
            androidx.compose.ui.viewinterop.AndroidViewHolder$Companion r0 = new androidx.compose.ui.viewinterop.AndroidViewHolder$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.viewinterop.AndroidViewHolder.Companion = r0
            r0 = 8
            androidx.compose.ui.viewinterop.AndroidViewHolder.$stable = r0
            androidx.compose.ui.viewinterop.AndroidViewHolder$Companion$OnCommitAffectingUpdate$1 r0 = androidx.compose.ui.viewinterop.AndroidViewHolder$Companion$OnCommitAffectingUpdate$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.viewinterop.AndroidViewHolder.OnCommitAffectingUpdate = r0
            return
    }

    public AndroidViewHolder(android.content.Context r1, androidx.compose.runtime.CompositionContext r2, int r3, androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r4, android.view.View r5, androidx.compose.ui.node.Owner r6) {
            r0 = this;
            r0.<init>(r1)
            r0.compositeKeyHash = r3
            r0.dispatcher = r4
            r0.view = r5
            r0.owner = r6
            if (r2 == 0) goto L13
            r1 = r0
            android.view.View r1 = (android.view.View) r1
            androidx.compose.ui.platform.WindowRecomposer_androidKt.setCompositionContext(r1, r2)
        L13:
            r1 = 0
            r0.setSaveFromParentEnabled(r1)
            r0.addView(r5)
            androidx.compose.ui.viewinterop.AndroidViewHolder$update$1 r2 = androidx.compose.ui.viewinterop.AndroidViewHolder$update$1.INSTANCE
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r0.update = r2
            androidx.compose.ui.viewinterop.AndroidViewHolder$reset$1 r2 = androidx.compose.ui.viewinterop.AndroidViewHolder$reset$1.INSTANCE
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r0.reset = r2
            androidx.compose.ui.viewinterop.AndroidViewHolder$release$1 r2 = androidx.compose.ui.viewinterop.AndroidViewHolder$release$1.INSTANCE
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r0.release = r2
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            r0.modifier = r2
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 0
            r4 = 2
            r5 = 0
            androidx.compose.ui.unit.Density r2 = androidx.compose.ui.unit.DensityKt.Density$default(r2, r3, r4, r5)
            r0.density = r2
            androidx.compose.ui.viewinterop.AndroidViewHolder$runUpdate$1 r2 = new androidx.compose.ui.viewinterop.AndroidViewHolder$runUpdate$1
            r2.<init>(r0)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r0.runUpdate = r2
            androidx.compose.ui.viewinterop.AndroidViewHolder$runInvalidate$1 r2 = new androidx.compose.ui.viewinterop.AndroidViewHolder$runInvalidate$1
            r2.<init>(r0)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r0.runInvalidate = r2
            int[] r2 = new int[r4]
            r0.location = r2
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.lastWidthMeasureSpec = r2
            r0.lastHeightMeasureSpec = r2
            androidx.core.view.NestedScrollingParentHelper r2 = new androidx.core.view.NestedScrollingParentHelper
            r3 = r0
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            r2.<init>(r3)
            r0.nestedScrollingParentHelper = r2
            r2 = r0
            androidx.compose.ui.viewinterop.AndroidViewHolder r2 = (androidx.compose.ui.viewinterop.AndroidViewHolder) r2
            androidx.compose.ui.node.LayoutNode r2 = new androidx.compose.ui.node.LayoutNode
            r3 = 3
            r2.<init>(r1, r1, r3, r5)
            r2.setInteropViewFactoryHolder$ui_release(r0)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt$NoOpScrollConnection$1 r3 = androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.access$getNoOpScrollConnection$p()
            androidx.compose.ui.input.nestedscroll.NestedScrollConnection r3 = (androidx.compose.ui.input.nestedscroll.NestedScrollConnection) r3
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r4 = r0.dispatcher
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt.nestedScroll(r1, r3, r4)
            androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$coreModifier$1 r3 = androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$coreModifier$1.INSTANCE
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r4 = 1
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r1, r4, r3)
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt.pointerInteropFilter(r1, r0)
            androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$coreModifier$2 r3 = new androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$coreModifier$2
            r3.<init>(r0, r2, r0)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.draw.DrawModifierKt.drawBehind(r1, r3)
            androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$coreModifier$3 r3 = new androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$coreModifier$3
            r3.<init>(r0, r2)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.layout.OnGloballyPositionedModifierKt.onGloballyPositioned(r1, r3)
            int r3 = r0.compositeKeyHash
            r2.setCompositeKeyHash(r3)
            androidx.compose.ui.Modifier r3 = r0.modifier
            androidx.compose.ui.Modifier r3 = r3.then(r1)
            r2.setModifier(r3)
            androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$1 r3 = new androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$1
            r3.<init>(r2, r1)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r0.onModifierChanged = r3
            androidx.compose.ui.unit.Density r1 = r0.density
            r2.setDensity(r1)
            androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$2 r1 = new androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$2
            r1.<init>(r2)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.onDensityChanged = r1
            androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$3 r1 = new androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$3
            r1.<init>(r0, r2)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r2.setOnAttach$ui_release(r1)
            androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$4 r1 = new androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$4
            r1.<init>(r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r2.setOnDetach$ui_release(r1)
            androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$5 r1 = new androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$5
            r1.<init>(r0, r2)
            androidx.compose.ui.layout.MeasurePolicy r1 = (androidx.compose.ui.layout.MeasurePolicy) r1
            r2.setMeasurePolicy(r1)
            r0.layoutNode = r2
            return
    }

    public static final /* synthetic */ androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher access$getDispatcher$p(androidx.compose.ui.viewinterop.AndroidViewHolder r0) {
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = r0.dispatcher
            return r0
    }

    public static final /* synthetic */ boolean access$getHasUpdateBlock$p(androidx.compose.ui.viewinterop.AndroidViewHolder r0) {
            boolean r0 = r0.hasUpdateBlock
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getOnCommitAffectingUpdate$cp() {
            kotlin.jvm.functions.Function1<androidx.compose.ui.viewinterop.AndroidViewHolder, kotlin.Unit> r0 = androidx.compose.ui.viewinterop.AndroidViewHolder.OnCommitAffectingUpdate
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.node.Owner access$getOwner$p(androidx.compose.ui.viewinterop.AndroidViewHolder r0) {
            androidx.compose.ui.node.Owner r0 = r0.owner
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function0 access$getRunUpdate$p(androidx.compose.ui.viewinterop.AndroidViewHolder r0) {
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.runUpdate
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.node.OwnerSnapshotObserver access$getSnapshotObserver(androidx.compose.ui.viewinterop.AndroidViewHolder r0) {
            androidx.compose.ui.node.OwnerSnapshotObserver r0 = r0.getSnapshotObserver()
            return r0
    }

    public static final /* synthetic */ int access$obtainMeasureSpec(androidx.compose.ui.viewinterop.AndroidViewHolder r0, int r1, int r2, int r3) {
            int r0 = r0.obtainMeasureSpec(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ void access$setDrawing$p(androidx.compose.ui.viewinterop.AndroidViewHolder r0, boolean r1) {
            r0.isDrawing = r1
            return
    }

    private final androidx.compose.ui.node.OwnerSnapshotObserver getSnapshotObserver() {
            r1 = this;
            boolean r0 = r1.isAttachedToWindow()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "Expected AndroidViewHolder to be attached when observing reads."
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lb:
            androidx.compose.ui.node.Owner r0 = r1.owner
            androidx.compose.ui.node.OwnerSnapshotObserver r0 = r0.getSnapshotObserver()
            return r0
    }

    private static final void invalidateOrDefer$lambda$2(kotlin.jvm.functions.Function0 r0) {
            r0.invoke()
            return
    }

    private final int obtainMeasureSpec(int r3, int r4, int r5) {
            r2 = this;
            r0 = 1073741824(0x40000000, float:2.0)
            if (r5 >= 0) goto L26
            if (r3 != r4) goto L7
            goto L26
        L7:
            r3 = -2
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r5 != r3) goto L16
            if (r4 == r1) goto L16
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r3)
            goto L2e
        L16:
            r3 = -1
            if (r5 != r3) goto L20
            if (r4 == r1) goto L20
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r0)
            goto L2e
        L20:
            r3 = 0
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)
            goto L2e
        L26:
            int r3 = kotlin.ranges.RangesKt.coerceIn(r5, r3, r4)
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r0)
        L2e:
            return r3
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean gatherTransparentRegion(android.graphics.Region r10) {
            r9 = this;
            r0 = 1
            if (r10 != 0) goto L4
            return r0
        L4:
            int[] r1 = r9.location
            r9.getLocationInWindow(r1)
            int[] r1 = r9.location
            r2 = 0
            r4 = r1[r2]
            r5 = r1[r0]
            int r1 = r9.getWidth()
            int r6 = r4 + r1
            int[] r1 = r9.location
            r1 = r1[r0]
            int r2 = r9.getHeight()
            int r7 = r1 + r2
            android.graphics.Region$Op r8 = android.graphics.Region.Op.DIFFERENCE
            r3 = r10
            r3.op(r4, r5, r6, r7, r8)
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    public java.lang.CharSequence getAccessibilityClassName() {
            r1 = this;
            java.lang.Class r0 = r1.getClass()
            java.lang.String r0 = r0.getName()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            return r0
    }

    public final androidx.compose.ui.unit.Density getDensity() {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = r1.density
            return r0
    }

    public final android.view.View getInteropView() {
            r1 = this;
            android.view.View r0 = r1.view
            return r0
    }

    public final androidx.compose.ui.node.LayoutNode getLayoutNode() {
            r1 = this;
            androidx.compose.ui.node.LayoutNode r0 = r1.layoutNode
            return r0
    }

    @Override // android.view.View
    public android.view.ViewGroup.LayoutParams getLayoutParams() {
            r2 = this;
            android.view.View r0 = r2.view
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            if (r0 != 0) goto Le
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r1 = -1
            r0.<init>(r1, r1)
        Le:
            return r0
    }

    public final androidx.lifecycle.LifecycleOwner getLifecycleOwner() {
            r1 = this;
            androidx.lifecycle.LifecycleOwner r0 = r1.lifecycleOwner
            return r0
    }

    public final androidx.compose.ui.Modifier getModifier() {
            r1 = this;
            androidx.compose.ui.Modifier r0 = r1.modifier
            return r0
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
            r1 = this;
            androidx.core.view.NestedScrollingParentHelper r0 = r1.nestedScrollingParentHelper
            int r0 = r0.getNestedScrollAxes()
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Density, kotlin.Unit> getOnDensityChanged$ui_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, kotlin.Unit> r0 = r1.onDensityChanged
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.Modifier, kotlin.Unit> getOnModifierChanged$ui_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier, kotlin.Unit> r0 = r1.onModifierChanged
            return r0
    }

    public final kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> getOnRequestDisallowInterceptTouchEvent$ui_release() {
            r1 = this;
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r0 = r1.onRequestDisallowInterceptTouchEvent
            return r0
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getRelease() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.release
            return r0
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getReset() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.reset
            return r0
    }

    public final androidx.savedstate.SavedStateRegistryOwner getSavedStateRegistryOwner() {
            r1 = this;
            androidx.savedstate.SavedStateRegistryOwner r0 = r1.savedStateRegistryOwner
            return r0
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getUpdate() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.update
            return r0
    }

    public final android.view.View getView() {
            r1 = this;
            android.view.View r0 = r1.view
            return r0
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public android.view.ViewParent invalidateChildInParent(int[] r1, android.graphics.Rect r2) {
            r0 = this;
            super.invalidateChildInParent(r1, r2)
            r0.invalidateOrDefer()
            r1 = 0
            return r1
    }

    public final void invalidateOrDefer() {
            r3 = this;
            boolean r0 = r3.isDrawing
            if (r0 == 0) goto L11
            android.view.View r0 = r3.view
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r3.runInvalidate
            androidx.compose.ui.viewinterop.AndroidViewHolder$$ExternalSyntheticLambda0 r2 = new androidx.compose.ui.viewinterop.AndroidViewHolder$$ExternalSyntheticLambda0
            r2.<init>(r1)
            r0.postOnAnimation(r2)
            goto L16
        L11:
            androidx.compose.ui.node.LayoutNode r0 = r3.layoutNode
            r0.invalidateLayer$ui_release()
        L16:
            return
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
            r1 = this;
            android.view.View r0 = r1.view
            boolean r0 = r0.isNestedScrollingEnabled()
            return r0
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public boolean isValidOwnerScope() {
            r1 = this;
            boolean r0 = r1.isAttachedToWindow()
            return r0
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
            r1 = this;
            super.onAttachedToWindow()
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.runUpdate
            r0.invoke()
            return
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public void onDeactivate() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.reset
            r0.invoke()
            r1.removeAllViewsInLayout()
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(android.view.View r1, android.view.View r2) {
            r0 = this;
            super.onDescendantInvalidated(r1, r2)
            r0.invalidateOrDefer()
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
            r1 = this;
            super.onDetachedFromWindow()
            androidx.compose.ui.node.OwnerSnapshotObserver r0 = r1.getSnapshotObserver()
            r0.clear$ui_release(r1)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            android.view.View r1 = r0.view
            int r4 = r4 - r2
            int r5 = r5 - r3
            r2 = 0
            r1.layout(r2, r2, r4, r5)
            return
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
            r2 = this;
            android.view.View r0 = r2.view
            android.view.ViewParent r0 = r0.getParent()
            if (r0 == r2) goto L14
            int r3 = android.view.View.MeasureSpec.getSize(r3)
            int r4 = android.view.View.MeasureSpec.getSize(r4)
            r2.setMeasuredDimension(r3, r4)
            return
        L14:
            android.view.View r0 = r2.view
            int r0 = r0.getVisibility()
            r1 = 8
            if (r0 != r1) goto L23
            r3 = 0
            r2.setMeasuredDimension(r3, r3)
            return
        L23:
            android.view.View r0 = r2.view
            r0.measure(r3, r4)
            android.view.View r0 = r2.view
            int r0 = r0.getMeasuredWidth()
            android.view.View r1 = r2.view
            int r1 = r1.getMeasuredHeight()
            r2.setMeasuredDimension(r0, r1)
            r2.lastWidthMeasureSpec = r3
            r2.lastHeightMeasureSpec = r4
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(android.view.View r15, float r16, float r17, boolean r18) {
            r14 = this;
            boolean r0 = r14.isNestedScrollingEnabled()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            float r0 = androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.access$toComposeVelocity(r16)
            float r2 = androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.access$toComposeVelocity(r17)
            long r6 = androidx.compose.ui.unit.VelocityKt.Velocity(r0, r2)
            r0 = r14
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r2 = r0.dispatcher
            kotlinx.coroutines.CoroutineScope r2 = r2.getCoroutineScope()
            androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1 r9 = new androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedFling$1
            r8 = 0
            r3 = r9
            r4 = r18
            r5 = r14
            r3.<init>(r4, r5, r6, r8)
            r11 = r9
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            r12 = 3
            r13 = 0
            r9 = 0
            r10 = 0
            r8 = r2
            kotlinx.coroutines.BuildersKt.launch$default(r8, r9, r10, r11, r12, r13)
            return r1
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(android.view.View r8, float r9, float r10) {
            r7 = this;
            boolean r8 = r7.isNestedScrollingEnabled()
            r0 = 0
            if (r8 != 0) goto L8
            return r0
        L8:
            float r8 = androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.access$toComposeVelocity(r9)
            float r9 = androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.access$toComposeVelocity(r10)
            long r8 = androidx.compose.ui.unit.VelocityKt.Velocity(r8, r9)
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r10 = r7.dispatcher
            kotlinx.coroutines.CoroutineScope r1 = r10.getCoroutineScope()
            androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedPreFling$1 r10 = new androidx.compose.ui.viewinterop.AndroidViewHolder$onNestedPreFling$1
            r2 = 0
            r10.<init>(r7, r8, r2)
            r4 = r10
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = 3
            r6 = 0
            r3 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(android.view.View r1, int r2, int r3, int[] r4, int r5) {
            r0 = this;
            boolean r1 = r0.isNestedScrollingEnabled()
            if (r1 != 0) goto L7
            return
        L7:
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r1 = r0.dispatcher
            float r2 = androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.access$toComposeOffset(r2)
            float r3 = androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.access$toComposeOffset(r3)
            long r2 = androidx.compose.ui.geometry.OffsetKt.Offset(r2, r3)
            int r5 = androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.access$toNestedScrollSource(r5)
            long r1 = r1.m4925dispatchPreScrollOzD1aCk(r2, r5)
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r1)
            int r3 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.composeToViewOffset(r3)
            r5 = 0
            r4[r5] = r3
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r1)
            int r1 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.composeToViewOffset(r1)
            r2 = 1
            r4[r2] = r1
            return
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScroll(android.view.View r7, int r8, int r9, int r10, int r11, int r12) {
            r6 = this;
            boolean r7 = r6.isNestedScrollingEnabled()
            if (r7 != 0) goto L7
            return
        L7:
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = r6.dispatcher
            float r7 = androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.access$toComposeOffset(r8)
            float r8 = androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.access$toComposeOffset(r9)
            long r1 = androidx.compose.ui.geometry.OffsetKt.Offset(r7, r8)
            float r7 = androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.access$toComposeOffset(r10)
            float r8 = androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.access$toComposeOffset(r11)
            long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r7, r8)
            int r5 = androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.access$toNestedScrollSource(r12)
            r0.m4923dispatchPostScrollDzOQY0M(r1, r3, r5)
            return
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public void onNestedScroll(android.view.View r7, int r8, int r9, int r10, int r11, int r12, int[] r13) {
            r6 = this;
            boolean r7 = r6.isNestedScrollingEnabled()
            if (r7 != 0) goto L7
            return
        L7:
            androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r0 = r6.dispatcher
            float r7 = androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.access$toComposeOffset(r8)
            float r8 = androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.access$toComposeOffset(r9)
            long r1 = androidx.compose.ui.geometry.OffsetKt.Offset(r7, r8)
            float r7 = androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.access$toComposeOffset(r10)
            float r8 = androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.access$toComposeOffset(r11)
            long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r7, r8)
            int r5 = androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.access$toNestedScrollSource(r12)
            long r7 = r0.m4923dispatchPostScrollDzOQY0M(r1, r3, r5)
            float r9 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r7)
            int r9 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.composeToViewOffset(r9)
            r10 = 0
            r13[r10] = r9
            float r7 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r7)
            int r7 = androidx.compose.ui.platform.NestedScrollInteropConnectionKt.composeToViewOffset(r7)
            r8 = 1
            r13[r8] = r7
            return
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onNestedScrollAccepted(android.view.View r2, android.view.View r3, int r4, int r5) {
            r1 = this;
            androidx.core.view.NestedScrollingParentHelper r0 = r1.nestedScrollingParentHelper
            r0.onNestedScrollAccepted(r2, r3, r4, r5)
            return
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public void onRelease() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.release
            r0.invoke()
            return
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public void onReuse() {
            r1 = this;
            android.view.View r0 = r1.view
            android.view.ViewParent r0 = r0.getParent()
            if (r0 == r1) goto Le
            android.view.View r0 = r1.view
            r1.addView(r0)
            goto L13
        Le:
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.reset
            r0.invoke()
        L13:
            return
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public boolean onStartNestedScroll(android.view.View r1, android.view.View r2, int r3, int r4) {
            r0 = this;
            r1 = r3 & 2
            r2 = 1
            if (r1 != 0) goto Lb
            r1 = r3 & 1
            if (r1 == 0) goto La
            goto Lb
        La:
            r2 = 0
        Lb:
            return r2
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(android.view.View r2, int r3) {
            r1 = this;
            androidx.core.view.NestedScrollingParentHelper r0 = r1.nestedScrollingParentHelper
            r0.onStopNestedScroll(r2, r3)
            return
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int r1) {
            r0 = this;
            super.onWindowVisibilityChanged(r1)
            return
    }

    public final void remeasure() {
            r3 = this;
            int r0 = r3.lastWidthMeasureSpec
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == r1) goto Le
            int r2 = r3.lastHeightMeasureSpec
            if (r2 != r1) goto Lb
            goto Le
        Lb:
            r3.measure(r0, r2)
        Le:
            return
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean r3) {
            r2 = this;
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r0 = r2.onRequestDisallowInterceptTouchEvent
            if (r0 == 0) goto Lb
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
            r0.invoke(r1)
        Lb:
            super.requestDisallowInterceptTouchEvent(r3)
            return
    }

    public final void setDensity(androidx.compose.ui.unit.Density r2) {
            r1 = this;
            androidx.compose.ui.unit.Density r0 = r1.density
            if (r2 == r0) goto Ld
            r1.density = r2
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, kotlin.Unit> r0 = r1.onDensityChanged
            if (r0 == 0) goto Ld
            r0.invoke(r2)
        Ld:
            return
    }

    public final void setLifecycleOwner(androidx.lifecycle.LifecycleOwner r2) {
            r1 = this;
            androidx.lifecycle.LifecycleOwner r0 = r1.lifecycleOwner
            if (r2 == r0) goto Lc
            r1.lifecycleOwner = r2
            r0 = r1
            android.view.View r0 = (android.view.View) r0
            androidx.lifecycle.ViewTreeLifecycleOwner.set(r0, r2)
        Lc:
            return
    }

    public final void setModifier(androidx.compose.ui.Modifier r2) {
            r1 = this;
            androidx.compose.ui.Modifier r0 = r1.modifier
            if (r2 == r0) goto Ld
            r1.modifier = r2
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier, kotlin.Unit> r0 = r1.onModifierChanged
            if (r0 == 0) goto Ld
            r0.invoke(r2)
        Ld:
            return
    }

    public final void setOnDensityChanged$ui_release(kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, kotlin.Unit> r1) {
            r0 = this;
            r0.onDensityChanged = r1
            return
    }

    public final void setOnModifierChanged$ui_release(kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier, kotlin.Unit> r1) {
            r0 = this;
            r0.onModifierChanged = r1
            return
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r1) {
            r0 = this;
            r0.onRequestDisallowInterceptTouchEvent = r1
            return
    }

    protected final void setRelease(kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
            r0 = this;
            r0.release = r1
            return
    }

    protected final void setReset(kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
            r0 = this;
            r0.reset = r1
            return
    }

    public final void setSavedStateRegistryOwner(androidx.savedstate.SavedStateRegistryOwner r2) {
            r1 = this;
            androidx.savedstate.SavedStateRegistryOwner r0 = r1.savedStateRegistryOwner
            if (r2 == r0) goto Lc
            r1.savedStateRegistryOwner = r2
            r0 = r1
            android.view.View r0 = (android.view.View) r0
            androidx.savedstate.ViewTreeSavedStateRegistryOwner.set(r0, r2)
        Lc:
            return
    }

    protected final void setUpdate(kotlin.jvm.functions.Function0<kotlin.Unit> r1) {
            r0 = this;
            r0.update = r1
            r1 = 1
            r0.hasUpdateBlock = r1
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r0.runUpdate
            r1.invoke()
            return
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
            r1 = this;
            r0 = 1
            return r0
    }
}
