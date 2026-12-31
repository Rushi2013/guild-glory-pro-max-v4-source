package androidx.compose.ui.window;
/* compiled from: AndroidPopup.android.kt */
@kotlin.Metadata(d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u0000 \u0087\u00012\u00020\u00012\u00020\u0002:\u0002\u0087\u0001BO\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014J\r\u0010a\u001a\u00020\u0005H\u0017¢\u0006\u0002\u0010bJ\b\u0010c\u001a\u000202H\u0002J\u0006\u0010d\u001a\u00020\u0005J\u0010\u0010e\u001a\u00020\u00182\u0006\u0010f\u001a\u00020gH\u0016J5\u0010h\u001a\u00020\u00052\u0006\u0010i\u001a\u00020\u00182\u0006\u0010j\u001a\u00020'2\u0006\u0010k\u001a\u00020'2\u0006\u0010l\u001a\u00020'2\u0006\u0010m\u001a\u00020'H\u0010¢\u0006\u0002\bnJ\u001d\u0010o\u001a\u00020\u00052\u0006\u0010p\u001a\u00020'2\u0006\u0010q\u001a\u00020'H\u0010¢\u0006\u0002\brJ\b\u0010s\u001a\u00020\u0005H\u0002J\b\u0010t\u001a\u00020\u0005H\u0002J\b\u0010u\u001a\u00020\u0005H\u0014J\b\u0010v\u001a\u00020\u0005H\u0014J\u0012\u0010w\u001a\u00020\u00182\b\u0010f\u001a\u0004\u0018\u00010xH\u0016J\u0006\u0010y\u001a\u00020\u0005J&\u0010\"\u001a\u00020\u00052\u0006\u0010z\u001a\u00020{2\u0011\u0010\u001f\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u001e¢\u0006\u0002\u0010|J\u0010\u0010}\u001a\u00020\u00052\u0006\u0010~\u001a\u00020'H\u0016J\u0006\u0010\u007f\u001a\u00020\u0005J\u0011\u0010\u0080\u0001\u001a\u00020\u00052\u0006\u0010~\u001a\u00020AH\u0002J/\u0010\u0081\u0001\u001a\u00020\u00052\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010~\u001a\u00020AJ\u000f\u0010\u0082\u0001\u001a\u00020\u0005H\u0001¢\u0006\u0003\b\u0083\u0001J\u000f\u0010\u0084\u0001\u001a\u00020\u00052\u0006\u0010:\u001a\u000209J\u0011\u0010\u0085\u0001\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0007\u0010\u0086\u0001\u001a\u00020\u0005R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000RA\u0010\u001f\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u001e2\u0011\u0010\u001d\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u001e8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010)R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010.\u001a\u00020/X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u00100R\u0016\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00101\u001a\u0002028\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0010\u00107\u001a\u0004\u0018\u000108X\u0082\u000e¢\u0006\u0002\n\u0000R/\u0010:\u001a\u0004\u0018\u0001092\b\u0010\u001d\u001a\u0004\u0018\u0001098B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b?\u0010%\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001a\u0010@\u001a\u00020AX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER5\u0010G\u001a\u0004\u0018\u00010F2\b\u0010\u001d\u001a\u0004\u0018\u00010F8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bL\u0010%\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010M\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u000e\u0010R\u001a\u00020SX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010T\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0018@RX\u0094\u000e¢\u0006\b\n\u0000\u001a\u0004\bU\u0010\u001aR\u000e\u0010V\u001a\u00020WX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010X\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u000e\u0010_\u001a\u00020`X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0088\u0001"}, d2 = {"Landroidx/compose/ui/window/PopupLayout;", "Landroidx/compose/ui/platform/AbstractComposeView;", "Landroidx/compose/ui/platform/ViewRootForInspector;", "onDismissRequest", "Lkotlin/Function0;", "", "properties", "Landroidx/compose/ui/window/PopupProperties;", "testTag", "", "composeView", "Landroid/view/View;", "density", "Landroidx/compose/ui/unit/Density;", "initialPositionProvider", "Landroidx/compose/ui/window/PopupPositionProvider;", "popupId", "Ljava/util/UUID;", "popupLayoutHelper", "Landroidx/compose/ui/window/PopupLayoutHelper;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/PopupProperties;Ljava/lang/String;Landroid/view/View;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/window/PopupPositionProvider;Ljava/util/UUID;Landroidx/compose/ui/window/PopupLayoutHelper;)V", "backCallback", "", "canCalculatePosition", "", "getCanCalculatePosition", "()Z", "canCalculatePosition$delegate", "Landroidx/compose/runtime/State;", "<set-?>", "Landroidx/compose/runtime/Composable;", "content", "getContent", "()Lkotlin/jvm/functions/Function2;", "setContent", "(Lkotlin/jvm/functions/Function2;)V", "content$delegate", "Landroidx/compose/runtime/MutableState;", "displayHeight", "", "getDisplayHeight", "()I", "displayWidth", "getDisplayWidth", "locationOnScreen", "", "maxSupportedElevation", "Landroidx/compose/ui/unit/Dp;", "F", "params", "Landroid/view/WindowManager$LayoutParams;", "getParams$ui_release$annotations", "()V", "getParams$ui_release", "()Landroid/view/WindowManager$LayoutParams;", "parentBounds", "Landroidx/compose/ui/unit/IntRect;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "parentLayoutCoordinates", "getParentLayoutCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "setParentLayoutCoordinates", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "parentLayoutCoordinates$delegate", "parentLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getParentLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "setParentLayoutDirection", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "Landroidx/compose/ui/unit/IntSize;", "popupContentSize", "getPopupContentSize-bOM6tXw", "()Landroidx/compose/ui/unit/IntSize;", "setPopupContentSize-fhxjrPA", "(Landroidx/compose/ui/unit/IntSize;)V", "popupContentSize$delegate", "positionProvider", "getPositionProvider", "()Landroidx/compose/ui/window/PopupPositionProvider;", "setPositionProvider", "(Landroidx/compose/ui/window/PopupPositionProvider;)V", "previousWindowVisibleFrame", "Landroid/graphics/Rect;", "shouldCreateCompositionOnAttachedToWindow", "getShouldCreateCompositionOnAttachedToWindow", "snapshotStateObserver", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "subCompositionView", "getSubCompositionView", "()Landroidx/compose/ui/platform/AbstractComposeView;", "getTestTag", "()Ljava/lang/String;", "setTestTag", "(Ljava/lang/String;)V", "windowManager", "Landroid/view/WindowManager;", "Content", "(Landroidx/compose/runtime/Composer;I)V", "createLayoutParams", "dismiss", "dispatchKeyEvent", "event", "Landroid/view/KeyEvent;", "internalOnLayout", "changed", "left", "top", "right", "bottom", "internalOnLayout$ui_release", "internalOnMeasure", "widthMeasureSpec", "heightMeasureSpec", "internalOnMeasure$ui_release", "maybeRegisterBackCallback", "maybeUnregisterBackCallback", "onAttachedToWindow", "onDetachedFromWindow", "onTouchEvent", "Landroid/view/MotionEvent;", "pollForLocationOnScreenChange", "parent", "Landroidx/compose/runtime/CompositionContext;", "(Landroidx/compose/runtime/CompositionContext;Lkotlin/jvm/functions/Function2;)V", "setLayoutDirection", "layoutDirection", "show", "superSetLayoutDirection", "updateParameters", "updateParentBounds", "updateParentBounds$ui_release", "updateParentLayoutCoordinates", "updatePopupProperties", "updatePosition", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PopupLayout extends androidx.compose.ui.platform.AbstractComposeView implements androidx.compose.ui.platform.ViewRootForInspector {
    public static final int $stable = 0;
    private static final androidx.compose.ui.window.PopupLayout.Companion Companion = null;
    private static final kotlin.jvm.functions.Function1<androidx.compose.ui.window.PopupLayout, kotlin.Unit> onCommitAffectingPopupPosition = null;
    private java.lang.Object backCallback;
    private final androidx.compose.runtime.State canCalculatePosition$delegate;
    private final android.view.View composeView;
    private final androidx.compose.runtime.MutableState content$delegate;
    private final int[] locationOnScreen;
    private final float maxSupportedElevation;
    private kotlin.jvm.functions.Function0<kotlin.Unit> onDismissRequest;
    private final android.view.WindowManager.LayoutParams params;
    private androidx.compose.ui.unit.IntRect parentBounds;
    private final androidx.compose.runtime.MutableState parentLayoutCoordinates$delegate;
    private androidx.compose.ui.unit.LayoutDirection parentLayoutDirection;
    private final androidx.compose.runtime.MutableState popupContentSize$delegate;
    private final androidx.compose.ui.window.PopupLayoutHelper popupLayoutHelper;
    private androidx.compose.ui.window.PopupPositionProvider positionProvider;
    private final android.graphics.Rect previousWindowVisibleFrame;
    private androidx.compose.ui.window.PopupProperties properties;
    private boolean shouldCreateCompositionOnAttachedToWindow;
    private final androidx.compose.runtime.snapshots.SnapshotStateObserver snapshotStateObserver;
    private java.lang.String testTag;
    private final android.view.WindowManager windowManager;


    /* compiled from: AndroidPopup.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/window/PopupLayout$Companion;", "", "()V", "onCommitAffectingPopupPosition", "Lkotlin/Function1;", "Landroidx/compose/ui/window/PopupLayout;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class Companion {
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

    /* compiled from: AndroidPopup.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.unit.LayoutDirection[] r0 = androidx.compose.ui.unit.LayoutDirection.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Ltr     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.unit.LayoutDirection r1 = androidx.compose.ui.unit.LayoutDirection.Rtl     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.window.PopupLayout.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            androidx.compose.ui.window.PopupLayout$Companion r0 = new androidx.compose.ui.window.PopupLayout$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.window.PopupLayout.Companion = r0
            r0 = 8
            androidx.compose.ui.window.PopupLayout.$stable = r0
            androidx.compose.ui.window.PopupLayout$Companion$onCommitAffectingPopupPosition$1 r0 = androidx.compose.ui.window.PopupLayout$Companion$onCommitAffectingPopupPosition$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.window.PopupLayout.onCommitAffectingPopupPosition = r0
            return
    }

    public PopupLayout(kotlin.jvm.functions.Function0<kotlin.Unit> r7, androidx.compose.ui.window.PopupProperties r8, java.lang.String r9, android.view.View r10, androidx.compose.ui.unit.Density r11, androidx.compose.ui.window.PopupPositionProvider r12, java.util.UUID r13, androidx.compose.ui.window.PopupLayoutHelper r14) {
            r6 = this;
            android.content.Context r1 = r10.getContext()
            r4 = 6
            r5 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            r6.onDismissRequest = r7
            r6.properties = r8
            r6.testTag = r9
            r6.composeView = r10
            r6.popupLayoutHelper = r14
            android.content.Context r7 = r10.getContext()
            java.lang.String r8 = "window"
            java.lang.Object r7 = r7.getSystemService(r8)
            java.lang.String r8 = "null cannot be cast to non-null type android.view.WindowManager"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r8)
            android.view.WindowManager r7 = (android.view.WindowManager) r7
            r6.windowManager = r7
            android.view.WindowManager$LayoutParams r7 = r6.createLayoutParams()
            r6.params = r7
            r6.positionProvider = r12
            androidx.compose.ui.unit.LayoutDirection r7 = androidx.compose.ui.unit.LayoutDirection.Ltr
            r6.parentLayoutDirection = r7
            r7 = 0
            r8 = 2
            androidx.compose.runtime.MutableState r9 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r7, r7, r8, r7)
            r6.popupContentSize$delegate = r9
            androidx.compose.runtime.MutableState r9 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r7, r7, r8, r7)
            r6.parentLayoutCoordinates$delegate = r9
            androidx.compose.ui.window.PopupLayout$canCalculatePosition$2 r9 = new androidx.compose.ui.window.PopupLayout$canCalculatePosition$2
            r9.<init>(r6)
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            androidx.compose.runtime.State r9 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r9)
            r6.canCalculatePosition$delegate = r9
            r9 = 8
            float r9 = (float) r9
            float r9 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r9)
            r6.maxSupportedElevation = r9
            android.graphics.Rect r12 = new android.graphics.Rect
            r12.<init>()
            r6.previousWindowVisibleFrame = r12
            androidx.compose.runtime.snapshots.SnapshotStateObserver r12 = new androidx.compose.runtime.snapshots.SnapshotStateObserver
            androidx.compose.ui.window.PopupLayout$snapshotStateObserver$1 r14 = new androidx.compose.ui.window.PopupLayout$snapshotStateObserver$1
            r14.<init>(r6)
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            r12.<init>(r14)
            r6.snapshotStateObserver = r12
            r12 = 16908290(0x1020002, float:2.3877235E-38)
            r6.setId(r12)
            r12 = r6
            android.view.View r12 = (android.view.View) r12
            androidx.lifecycle.LifecycleOwner r14 = androidx.lifecycle.ViewTreeLifecycleOwner.get(r10)
            androidx.lifecycle.ViewTreeLifecycleOwner.set(r12, r14)
            androidx.lifecycle.ViewModelStoreOwner r14 = androidx.lifecycle.ViewTreeViewModelStoreOwner.get(r10)
            androidx.lifecycle.ViewTreeViewModelStoreOwner.set(r12, r14)
            androidx.savedstate.SavedStateRegistryOwner r10 = androidx.savedstate.ViewTreeSavedStateRegistryOwner.get(r10)
            androidx.savedstate.ViewTreeSavedStateRegistryOwner.set(r12, r10)
            int r10 = androidx.compose.ui.R.id.compose_view_saveable_id_tag
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r14 = "Popup:"
            r12.<init>(r14)
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.String r12 = r12.toString()
            r6.setTag(r10, r12)
            r10 = 0
            r6.setClipChildren(r10)
            float r9 = r11.mo373toPx0680j_4(r9)
            r6.setElevation(r9)
            androidx.compose.ui.window.PopupLayout$2 r9 = new androidx.compose.ui.window.PopupLayout$2
            r9.<init>()
            android.view.ViewOutlineProvider r9 = (android.view.ViewOutlineProvider) r9
            r6.setOutlineProvider(r9)
            androidx.compose.ui.window.ComposableSingletons$AndroidPopup_androidKt r9 = androidx.compose.ui.window.ComposableSingletons$AndroidPopup_androidKt.INSTANCE
            kotlin.jvm.functions.Function2 r9 = r9.m6557getLambda1$ui_release()
            androidx.compose.runtime.MutableState r7 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r9, r7, r8, r7)
            r6.content$delegate = r7
            int[] r7 = new int[r8]
            r6.locationOnScreen = r7
            return
    }

    public /* synthetic */ PopupLayout(kotlin.jvm.functions.Function0 r11, androidx.compose.ui.window.PopupProperties r12, java.lang.String r13, android.view.View r14, androidx.compose.ui.unit.Density r15, androidx.compose.ui.window.PopupPositionProvider r16, java.util.UUID r17, androidx.compose.ui.window.PopupLayoutHelper r18, int r19, kotlin.jvm.internal.DefaultConstructorMarker r20) {
            r10 = this;
            r0 = r19
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L1d
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L14
            androidx.compose.ui.window.PopupLayoutHelperImpl29 r0 = new androidx.compose.ui.window.PopupLayoutHelperImpl29
            r0.<init>()
            androidx.compose.ui.window.PopupLayoutHelper r0 = (androidx.compose.ui.window.PopupLayoutHelper) r0
            goto L1b
        L14:
            androidx.compose.ui.window.PopupLayoutHelperImpl r0 = new androidx.compose.ui.window.PopupLayoutHelperImpl
            r0.<init>()
            androidx.compose.ui.window.PopupLayoutHelper r0 = (androidx.compose.ui.window.PopupLayoutHelper) r0
        L1b:
            r9 = r0
            goto L1f
        L1d:
            r9 = r18
        L1f:
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.layout.LayoutCoordinates access$getParentLayoutCoordinates(androidx.compose.ui.window.PopupLayout r0) {
            androidx.compose.ui.layout.LayoutCoordinates r0 = r0.getParentLayoutCoordinates()
            return r0
    }

    private final android.view.WindowManager.LayoutParams createLayoutParams() {
            r3 = this;
            android.view.WindowManager$LayoutParams r0 = new android.view.WindowManager$LayoutParams
            r0.<init>()
            r1 = 8388659(0x800033, float:1.1755015E-38)
            r0.gravity = r1
            androidx.compose.ui.window.PopupProperties r1 = r3.properties
            android.view.View r2 = r3.composeView
            boolean r2 = androidx.compose.ui.window.AndroidPopup_androidKt.isFlagSecureEnabled(r2)
            int r1 = androidx.compose.ui.window.AndroidPopup_androidKt.access$flagsWithSecureFlagInherited(r1, r2)
            r0.flags = r1
            r1 = 1002(0x3ea, float:1.404E-42)
            r0.type = r1
            android.view.View r1 = r3.composeView
            android.os.IBinder r1 = r1.getApplicationWindowToken()
            r0.token = r1
            r1 = -2
            r0.width = r1
            r0.height = r1
            r1 = -3
            r0.format = r1
            android.view.View r1 = r3.composeView
            android.content.Context r1 = r1.getContext()
            android.content.res.Resources r1 = r1.getResources()
            int r2 = androidx.compose.ui.R.string.default_popup_window_title
            java.lang.String r1 = r1.getString(r2)
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r0.setTitle(r1)
            return r0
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

    public static /* synthetic */ void getParams$ui_release$annotations() {
            return
    }

    private final androidx.compose.ui.layout.LayoutCoordinates getParentLayoutCoordinates() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.parentLayoutCoordinates$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            return r0
    }

    private final void maybeRegisterBackCallback() {
            r2 = this;
            androidx.compose.ui.window.PopupProperties r0 = r2.properties
            boolean r0 = r0.getDismissOnBackPress()
            if (r0 == 0) goto L23
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 >= r1) goto Lf
            goto L23
        Lf:
            java.lang.Object r0 = r2.backCallback
            if (r0 != 0) goto L1b
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r2.onDismissRequest
            android.window.OnBackInvokedCallback r0 = androidx.compose.ui.window.Api33Impl.createBackCallback(r0)
            r2.backCallback = r0
        L1b:
            r0 = r2
            android.view.View r0 = (android.view.View) r0
            java.lang.Object r1 = r2.backCallback
            androidx.compose.ui.window.Api33Impl.maybeRegisterBackCallback(r0, r1)
        L23:
            return
    }

    private final void maybeUnregisterBackCallback() {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto Le
            r0 = r2
            android.view.View r0 = (android.view.View) r0
            java.lang.Object r1 = r2.backCallback
            androidx.compose.ui.window.Api33Impl.maybeUnregisterBackCallback(r0, r1)
        Le:
            r0 = 0
            r2.backCallback = r0
            return
    }

    private final void setContent(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.content$delegate
            r0.setValue(r2)
            return
    }

    private final void setParentLayoutCoordinates(androidx.compose.ui.layout.LayoutCoordinates r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.parentLayoutCoordinates$delegate
            r0.setValue(r2)
            return
    }

    private final void superSetLayoutDirection(androidx.compose.ui.unit.LayoutDirection r3) {
            r2 = this;
            int[] r0 = androidx.compose.ui.window.PopupLayout.WhenMappings.$EnumSwitchMapping$0
            int r3 = r3.ordinal()
            r3 = r0[r3]
            r0 = 1
            if (r3 == r0) goto L15
            r1 = 2
            if (r3 != r1) goto Lf
            goto L16
        Lf:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L15:
            r0 = 0
        L16:
            super.setLayoutDirection(r0)
            return
    }

    private final void updatePopupProperties(androidx.compose.ui.window.PopupProperties r4) {
            r3 = this;
            androidx.compose.ui.window.PopupProperties r0 = r3.properties
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L9
            return
        L9:
            boolean r0 = r4.getUsePlatformDefaultWidth()
            if (r0 == 0) goto L20
            androidx.compose.ui.window.PopupProperties r0 = r3.properties
            boolean r0 = r0.getUsePlatformDefaultWidth()
            if (r0 != 0) goto L20
            android.view.WindowManager$LayoutParams r0 = r3.params
            r1 = -2
            r0.width = r1
            android.view.WindowManager$LayoutParams r0 = r3.params
            r0.height = r1
        L20:
            r3.properties = r4
            android.view.WindowManager$LayoutParams r0 = r3.params
            android.view.View r1 = r3.composeView
            boolean r1 = androidx.compose.ui.window.AndroidPopup_androidKt.isFlagSecureEnabled(r1)
            int r4 = androidx.compose.ui.window.AndroidPopup_androidKt.access$flagsWithSecureFlagInherited(r4, r1)
            r0.flags = r4
            androidx.compose.ui.window.PopupLayoutHelper r4 = r3.popupLayoutHelper
            android.view.WindowManager r0 = r3.windowManager
            r1 = r3
            android.view.View r1 = (android.view.View) r1
            android.view.WindowManager$LayoutParams r2 = r3.params
            android.view.ViewGroup$LayoutParams r2 = (android.view.ViewGroup.LayoutParams) r2
            r4.updateViewLayout(r0, r1, r2)
            return
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void Content(androidx.compose.runtime.Composer r5, int r6) {
            r4 = this;
            r0 = -857613600(0xffffffffcce1dae0, float:-1.1841306E8)
            androidx.compose.runtime.Composer r5 = r5.startRestartGroup(r0)
            java.lang.String r1 = "C(Content)573@23861L9:AndroidPopup.android.kt#2oxthz"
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
            java.lang.String r3 = "androidx.compose.ui.window.PopupLayout.Content (AndroidPopup.android.kt:572)"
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
            androidx.compose.ui.window.PopupLayout$Content$4 r0 = new androidx.compose.ui.window.PopupLayout$Content$4
            r0.<init>(r4, r6)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r5.updateScope(r0)
        L5d:
            return
    }

    public final void dismiss() {
            r2 = this;
            r0 = r2
            android.view.View r0 = (android.view.View) r0
            r1 = 0
            androidx.lifecycle.ViewTreeLifecycleOwner.set(r0, r1)
            android.view.WindowManager r1 = r2.windowManager
            r1.removeViewImmediate(r0)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(android.view.KeyEvent r3) {
            r2 = this;
            int r0 = r3.getKeyCode()
            r1 = 4
            if (r0 != r1) goto L51
            androidx.compose.ui.window.PopupProperties r0 = r2.properties
            boolean r0 = r0.getDismissOnBackPress()
            if (r0 == 0) goto L51
            android.view.KeyEvent$DispatcherState r0 = r2.getKeyDispatcherState()
            if (r0 != 0) goto L1a
            boolean r3 = super.dispatchKeyEvent(r3)
            return r3
        L1a:
            int r0 = r3.getAction()
            r1 = 1
            if (r0 != 0) goto L31
            int r0 = r3.getRepeatCount()
            if (r0 != 0) goto L31
            android.view.KeyEvent$DispatcherState r0 = r2.getKeyDispatcherState()
            if (r0 == 0) goto L30
            r0.startTracking(r3, r2)
        L30:
            return r1
        L31:
            int r0 = r3.getAction()
            if (r0 != r1) goto L51
            android.view.KeyEvent$DispatcherState r0 = r2.getKeyDispatcherState()
            if (r0 == 0) goto L51
            boolean r0 = r0.isTracking(r3)
            if (r0 == 0) goto L51
            boolean r0 = r3.isCanceled()
            if (r0 != 0) goto L51
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r2.onDismissRequest
            if (r3 == 0) goto L50
            r3.invoke()
        L50:
            return r1
        L51:
            boolean r3 = super.dispatchKeyEvent(r3)
            return r3
    }

    public final boolean getCanCalculatePosition() {
            r1 = this;
            androidx.compose.runtime.State r0 = r1.canCalculatePosition$delegate
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final android.view.WindowManager.LayoutParams getParams$ui_release() {
            r1 = this;
            android.view.WindowManager$LayoutParams r0 = r1.params
            return r0
    }

    public final androidx.compose.ui.unit.LayoutDirection getParentLayoutDirection() {
            r1 = this;
            androidx.compose.ui.unit.LayoutDirection r0 = r1.parentLayoutDirection
            return r0
    }

    /* renamed from: getPopupContentSize-bOM6tXw  reason: not valid java name */
    public final androidx.compose.ui.unit.IntSize m6558getPopupContentSizebOM6tXw() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.popupContentSize$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.unit.IntSize r0 = (androidx.compose.ui.unit.IntSize) r0
            return r0
    }

    public final androidx.compose.ui.window.PopupPositionProvider getPositionProvider() {
            r1 = this;
            androidx.compose.ui.window.PopupPositionProvider r0 = r1.positionProvider
            return r0
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    protected boolean getShouldCreateCompositionOnAttachedToWindow() {
            r1 = this;
            boolean r0 = r1.shouldCreateCompositionOnAttachedToWindow
            return r0
    }

    @Override // androidx.compose.ui.platform.ViewRootForInspector
    public androidx.compose.ui.platform.AbstractComposeView getSubCompositionView() {
            r1 = this;
            r0 = r1
            androidx.compose.ui.platform.AbstractComposeView r0 = (androidx.compose.ui.platform.AbstractComposeView) r0
            return r0
    }

    public final java.lang.String getTestTag() {
            r1 = this;
            java.lang.String r0 = r1.testTag
            return r0
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void internalOnLayout$ui_release(boolean r1, int r2, int r3, int r4, int r5) {
            r0 = this;
            super.internalOnLayout$ui_release(r1, r2, r3, r4, r5)
            androidx.compose.ui.window.PopupProperties r1 = r0.properties
            boolean r1 = r1.getUsePlatformDefaultWidth()
            if (r1 != 0) goto L31
            r1 = 0
            android.view.View r1 = r0.getChildAt(r1)
            if (r1 != 0) goto L13
            return
        L13:
            android.view.WindowManager$LayoutParams r2 = r0.params
            int r3 = r1.getMeasuredWidth()
            r2.width = r3
            android.view.WindowManager$LayoutParams r2 = r0.params
            int r1 = r1.getMeasuredHeight()
            r2.height = r1
            androidx.compose.ui.window.PopupLayoutHelper r1 = r0.popupLayoutHelper
            android.view.WindowManager r2 = r0.windowManager
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            android.view.WindowManager$LayoutParams r4 = r0.params
            android.view.ViewGroup$LayoutParams r4 = (android.view.ViewGroup.LayoutParams) r4
            r1.updateViewLayout(r2, r3, r4)
        L31:
            return
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public void internalOnMeasure$ui_release(int r2, int r3) {
            r1 = this;
            androidx.compose.ui.window.PopupProperties r0 = r1.properties
            boolean r0 = r0.getUsePlatformDefaultWidth()
            if (r0 == 0) goto Lc
            super.internalOnMeasure$ui_release(r2, r3)
            goto L21
        Lc:
            int r2 = r1.getDisplayWidth()
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r3)
            int r0 = r1.getDisplayHeight()
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r3)
            super.internalOnMeasure$ui_release(r2, r3)
        L21:
            return
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
            r1 = this;
            super.onAttachedToWindow()
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = r1.snapshotStateObserver
            r0.start()
            r1.maybeRegisterBackCallback()
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
            r1 = this;
            super.onDetachedFromWindow()
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = r1.snapshotStateObserver
            r0.stop()
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = r1.snapshotStateObserver
            r0.clear()
            r1.maybeUnregisterBackCallback()
            return
    }

    @Override // android.view.View
    public boolean onTouchEvent(android.view.MotionEvent r5) {
            r4 = this;
            androidx.compose.ui.window.PopupProperties r0 = r4.properties
            boolean r0 = r0.getDismissOnClickOutside()
            if (r0 != 0) goto Ld
            boolean r5 = super.onTouchEvent(r5)
            return r5
        Ld:
            r0 = 1
            if (r5 == 0) goto L49
            int r1 = r5.getAction()
            if (r1 != 0) goto L49
            float r1 = r5.getX()
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L41
            float r1 = r5.getX()
            int r3 = r4.getWidth()
            float r3 = (float) r3
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L41
            float r1 = r5.getY()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L41
            float r1 = r5.getY()
            int r2 = r4.getHeight()
            float r2 = (float) r2
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 < 0) goto L49
        L41:
            kotlin.jvm.functions.Function0<kotlin.Unit> r5 = r4.onDismissRequest
            if (r5 == 0) goto L48
            r5.invoke()
        L48:
            return r0
        L49:
            if (r5 == 0) goto L5a
            int r1 = r5.getAction()
            r2 = 4
            if (r1 != r2) goto L5a
            kotlin.jvm.functions.Function0<kotlin.Unit> r5 = r4.onDismissRequest
            if (r5 == 0) goto L59
            r5.invoke()
        L59:
            return r0
        L5a:
            boolean r5 = super.onTouchEvent(r5)
            return r5
    }

    public final void pollForLocationOnScreenChange() {
            r6 = this;
            int[] r0 = r6.locationOnScreen
            r1 = 0
            r2 = r0[r1]
            r3 = 1
            r4 = r0[r3]
            android.view.View r5 = r6.composeView
            r5.getLocationOnScreen(r0)
            int[] r0 = r6.locationOnScreen
            r1 = r0[r1]
            if (r2 != r1) goto L17
            r0 = r0[r3]
            if (r4 == r0) goto L1a
        L17:
            r6.updateParentBounds$ui_release()
        L1a:
            return
    }

    public final void setContent(androidx.compose.runtime.CompositionContext r1, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r2) {
            r0 = this;
            r0.setParentCompositionContext(r1)
            r0.setContent(r2)
            r1 = 1
            r0.shouldCreateCompositionOnAttachedToWindow = r1
            return
    }

    @Override // android.view.View
    public void setLayoutDirection(int r1) {
            r0 = this;
            return
    }

    public final void setParentLayoutDirection(androidx.compose.ui.unit.LayoutDirection r1) {
            r0 = this;
            r0.parentLayoutDirection = r1
            return
    }

    /* renamed from: setPopupContentSize-fhxjrPA  reason: not valid java name */
    public final void m6559setPopupContentSizefhxjrPA(androidx.compose.ui.unit.IntSize r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.popupContentSize$delegate
            r0.setValue(r2)
            return
    }

    public final void setPositionProvider(androidx.compose.ui.window.PopupPositionProvider r1) {
            r0 = this;
            r0.positionProvider = r1
            return
    }

    public final void setTestTag(java.lang.String r1) {
            r0 = this;
            r0.testTag = r1
            return
    }

    public final void show() {
            r3 = this;
            android.view.WindowManager r0 = r3.windowManager
            r1 = r3
            android.view.View r1 = (android.view.View) r1
            android.view.WindowManager$LayoutParams r2 = r3.params
            android.view.ViewGroup$LayoutParams r2 = (android.view.ViewGroup.LayoutParams) r2
            r0.addView(r1, r2)
            return
    }

    public final void updateParameters(kotlin.jvm.functions.Function0<kotlin.Unit> r1, androidx.compose.ui.window.PopupProperties r2, java.lang.String r3, androidx.compose.ui.unit.LayoutDirection r4) {
            r0 = this;
            r0.onDismissRequest = r1
            r0.testTag = r3
            r0.updatePopupProperties(r2)
            r0.superSetLayoutDirection(r4)
            return
    }

    public final void updateParentBounds$ui_release() {
            r5 = this;
            androidx.compose.ui.layout.LayoutCoordinates r0 = r5.getParentLayoutCoordinates()
            if (r0 == 0) goto L3e
            boolean r1 = r0.isAttached()
            if (r1 == 0) goto Ld
            goto Le
        Ld:
            r0 = 0
        Le:
            if (r0 != 0) goto L11
            goto L3e
        L11:
            long r1 = r0.mo5183getSizeYbymL2g()
            long r3 = androidx.compose.ui.layout.LayoutCoordinatesKt.positionInWindow(r0)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            int r0 = java.lang.Math.round(r0)
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            int r3 = java.lang.Math.round(r3)
            long r3 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r0, r3)
            androidx.compose.ui.unit.IntRect r0 = androidx.compose.ui.unit.IntRectKt.m6459IntRectVbeCjmY(r3, r1)
            androidx.compose.ui.unit.IntRect r1 = r5.parentBounds
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 != 0) goto L3e
            r5.parentBounds = r0
            r5.updatePosition()
        L3e:
            return
    }

    public final void updateParentLayoutCoordinates(androidx.compose.ui.layout.LayoutCoordinates r1) {
            r0 = this;
            r0.setParentLayoutCoordinates(r1)
            r0.updateParentBounds$ui_release()
            return
    }

    public final void updatePosition() {
            r14 = this;
            androidx.compose.ui.unit.IntRect r3 = r14.parentBounds
            if (r3 != 0) goto L5
            return
        L5:
            androidx.compose.ui.unit.IntSize r0 = r14.m6558getPopupContentSizebOM6tXw()
            if (r0 == 0) goto L81
            long r6 = r0.m6473unboximpl()
            android.graphics.Rect r0 = r14.previousWindowVisibleFrame
            androidx.compose.ui.window.PopupLayoutHelper r1 = r14.popupLayoutHelper
            android.view.View r2 = r14.composeView
            r1.getWindowVisibleDisplayFrame(r2, r0)
            androidx.compose.ui.unit.IntRect r0 = androidx.compose.ui.window.AndroidPopup_androidKt.access$toIntBounds(r0)
            int r1 = r0.getWidth()
            int r0 = r0.getHeight()
            long r8 = androidx.compose.ui.unit.IntSizeKt.IntSize(r1, r0)
            kotlin.jvm.internal.Ref$LongRef r10 = new kotlin.jvm.internal.Ref$LongRef
            r10.<init>()
            androidx.compose.ui.unit.IntOffset$Companion r0 = androidx.compose.ui.unit.IntOffset.Companion
            long r0 = r0.m6437getZeronOccac()
            r10.element = r0
            androidx.compose.runtime.snapshots.SnapshotStateObserver r11 = r14.snapshotStateObserver
            kotlin.jvm.functions.Function1<androidx.compose.ui.window.PopupLayout, kotlin.Unit> r12 = androidx.compose.ui.window.PopupLayout.onCommitAffectingPopupPosition
            androidx.compose.ui.window.PopupLayout$updatePosition$1 r13 = new androidx.compose.ui.window.PopupLayout$updatePosition$1
            r0 = r13
            r1 = r10
            r2 = r14
            r4 = r8
            r0.<init>(r1, r2, r3, r4, r6)
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            r11.observeReads(r14, r12, r13)
            android.view.WindowManager$LayoutParams r0 = r14.params
            long r1 = r10.element
            int r1 = androidx.compose.ui.unit.IntOffset.m6427getXimpl(r1)
            r0.x = r1
            android.view.WindowManager$LayoutParams r0 = r14.params
            long r1 = r10.element
            int r1 = androidx.compose.ui.unit.IntOffset.m6428getYimpl(r1)
            r0.y = r1
            androidx.compose.ui.window.PopupProperties r0 = r14.properties
            boolean r0 = r0.getExcludeFromSystemGesture()
            if (r0 == 0) goto L73
            androidx.compose.ui.window.PopupLayoutHelper r0 = r14.popupLayoutHelper
            r1 = r14
            android.view.View r1 = (android.view.View) r1
            int r2 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r8)
            int r3 = androidx.compose.ui.unit.IntSize.m6468getHeightimpl(r8)
            r0.setGestureExclusionRects(r1, r2, r3)
        L73:
            androidx.compose.ui.window.PopupLayoutHelper r0 = r14.popupLayoutHelper
            android.view.WindowManager r1 = r14.windowManager
            r2 = r14
            android.view.View r2 = (android.view.View) r2
            android.view.WindowManager$LayoutParams r3 = r14.params
            android.view.ViewGroup$LayoutParams r3 = (android.view.ViewGroup.LayoutParams) r3
            r0.updateViewLayout(r1, r2, r3)
        L81:
            return
    }
}
