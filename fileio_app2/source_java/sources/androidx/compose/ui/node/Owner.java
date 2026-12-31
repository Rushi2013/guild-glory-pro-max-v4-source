package androidx.compose.ui.node;
/* compiled from: Owner.kt */
@kotlin.Metadata(d1 = {"\u0000à\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u0000 º\u00012\u00020\u0001:\u0004º\u0001»\u0001J\u001a\u0010y\u001a\u00020z2\u0006\u0010{\u001a\u00020zH&ø\u0001\u0000¢\u0006\u0004\b|\u0010}J\u001b\u0010~\u001a\u00020z2\u0006\u0010\u007f\u001a\u00020zH&ø\u0001\u0000¢\u0006\u0005\b\u0080\u0001\u0010}Jn\u0010\u0081\u0001\u001a\u00030\u0082\u00012C\u0010\u0083\u0001\u001a>\u0012\u0017\u0012\u00150\u0085\u0001¢\u0006\u000f\b\u0086\u0001\u0012\n\b\u0087\u0001\u0012\u0005\b\b(\u0088\u0001\u0012\u0019\u0012\u0017\u0018\u00010\u0089\u0001¢\u0006\u000f\b\u0086\u0001\u0012\n\b\u0087\u0001\u0012\u0005\b\b(\u008a\u0001\u0012\u0005\u0012\u00030\u008b\u00010\u0084\u00012\u000f\u0010\u008c\u0001\u001a\n\u0012\u0005\u0012\u00030\u008b\u00010\u008d\u00012\f\b\u0002\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u0089\u0001H&J\u001e\u0010\u008f\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u0090\u0001\u001a\u00020O2\t\b\u0002\u0010\u0091\u0001\u001a\u00020[H&J\"\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0093\u00012\b\u0010\u0094\u0001\u001a\u00030\u0095\u0001H&ø\u0001\u0000¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J)\u0010\u0098\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u0090\u0001\u001a\u00020O2\b\u0010\u0099\u0001\u001a\u00030\u009a\u0001H&ø\u0001\u0000¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u0015\u0010\u0098\u0001\u001a\u00030\u008b\u00012\t\b\u0002\u0010\u009d\u0001\u001a\u00020[H&J\u0013\u0010\u009e\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u009f\u0001\u001a\u00020OH&J\u0013\u0010 \u0001\u001a\u00030\u008b\u00012\u0007\u0010\u009f\u0001\u001a\u00020OH&J\n\u0010¡\u0001\u001a\u00030\u008b\u0001H&J\u0019\u0010¢\u0001\u001a\u00030\u008b\u00012\r\u0010£\u0001\u001a\b0¤\u0001j\u0003`¥\u0001H'J\u0013\u0010¦\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u0090\u0001\u001a\u00020OH&J4\u0010§\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u0090\u0001\u001a\u00020O2\t\b\u0002\u0010\u0091\u0001\u001a\u00020[2\t\b\u0002\u0010¨\u0001\u001a\u00020[2\t\b\u0002\u0010©\u0001\u001a\u00020[H&J)\u0010ª\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u0090\u0001\u001a\u00020O2\t\b\u0002\u0010\u0091\u0001\u001a\u00020[2\t\b\u0002\u0010¨\u0001\u001a\u00020[H&J\n\u0010«\u0001\u001a\u00030\u008b\u0001H&J\u001b\u0010¬\u0001\u001a\u00030\u008b\u00012\u000f\u0010\u00ad\u0001\u001a\n\u0012\u0005\u0012\u00030\u008b\u00010\u008d\u0001H&J\u0014\u0010®\u0001\u001a\u00030\u008b\u00012\b\u0010\u00ad\u0001\u001a\u00030¯\u0001H&J\t\u0010°\u0001\u001a\u00020[H&J\u0013\u0010±\u0001\u001a\u00030\u008b\u00012\u0007\u0010\u0090\u0001\u001a\u00020OH&JA\u0010²\u0001\u001a\u00030³\u00012.\u0010´\u0001\u001a)\b\u0001\u0012\u0005\u0012\u00030µ\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030³\u00010¶\u0001\u0012\u0007\u0012\u0005\u0018\u00010·\u00010\u0084\u0001¢\u0006\u0003\b¸\u0001H¦@¢\u0006\u0003\u0010¹\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00078gX§\u0004¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\r8gX§\u0004¢\u0006\f\u0012\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u00020\u0012X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0012\u0010\u0015\u001a\u00020\u0016X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0012\u0010\u0019\u001a\u00020\u001aX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0012\u0010\u001d\u001a\u00020\u001eX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0012\u0010!\u001a\u00020\"X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0012\u0010%\u001a\u00020&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020*8&X§\u0004¢\u0006\f\u0012\u0004\b+\u0010\t\u001a\u0004\b,\u0010-R\u0012\u0010.\u001a\u00020/X¦\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0012\u00102\u001a\u000203X¦\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0012\u00106\u001a\u000207X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0012\u0010:\u001a\u00020;X¦\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0012\u0010>\u001a\u00020?X¦\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0012\u0010B\u001a\u00020CX¦\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u0014\u0010F\u001a\u00020G8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0012\u0010J\u001a\u00020KX¦\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0012\u0010N\u001a\u00020OX¦\u0004¢\u0006\u0006\u001a\u0004\bP\u0010QR\u0012\u0010R\u001a\u00020SX¦\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0012\u0010V\u001a\u00020WX¦\u0004¢\u0006\u0006\u001a\u0004\bX\u0010YR\"\u0010\\\u001a\u00020[2\u0006\u0010Z\u001a\u00020[@gX¦\u000e¢\u0006\f\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u0012\u0010a\u001a\u00020bX¦\u0004¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0012\u0010e\u001a\u00020fX¦\u0004¢\u0006\u0006\u001a\u0004\bg\u0010hR\u0012\u0010i\u001a\u00020jX¦\u0004¢\u0006\u0006\u001a\u0004\bk\u0010lR\u0012\u0010m\u001a\u00020nX¦\u0004¢\u0006\u0006\u001a\u0004\bo\u0010pR\u0012\u0010q\u001a\u00020rX¦\u0004¢\u0006\u0006\u001a\u0004\bs\u0010tR\u0012\u0010u\u001a\u00020vX¦\u0004¢\u0006\u0006\u001a\u0004\bw\u0010xø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006¼\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/Owner;", "Landroidx/compose/ui/input/pointer/PositionCalculator;", "accessibilityManager", "Landroidx/compose/ui/platform/AccessibilityManager;", "getAccessibilityManager", "()Landroidx/compose/ui/platform/AccessibilityManager;", "autofill", "Landroidx/compose/ui/autofill/Autofill;", "getAutofill$annotations", "()V", "getAutofill", "()Landroidx/compose/ui/autofill/Autofill;", "autofillTree", "Landroidx/compose/ui/autofill/AutofillTree;", "getAutofillTree$annotations", "getAutofillTree", "()Landroidx/compose/ui/autofill/AutofillTree;", "clipboardManager", "Landroidx/compose/ui/platform/ClipboardManager;", "getClipboardManager", "()Landroidx/compose/ui/platform/ClipboardManager;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "density", "Landroidx/compose/ui/unit/Density;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "dragAndDropManager", "Landroidx/compose/ui/draganddrop/DragAndDropManager;", "getDragAndDropManager", "()Landroidx/compose/ui/draganddrop/DragAndDropManager;", "focusOwner", "Landroidx/compose/ui/focus/FocusOwner;", "getFocusOwner", "()Landroidx/compose/ui/focus/FocusOwner;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "getFontFamilyResolver", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "fontLoader", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "getFontLoader$annotations", "getFontLoader", "()Landroidx/compose/ui/text/font/Font$ResourceLoader;", "graphicsContext", "Landroidx/compose/ui/graphics/GraphicsContext;", "getGraphicsContext", "()Landroidx/compose/ui/graphics/GraphicsContext;", "hapticFeedBack", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "getHapticFeedBack", "()Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "inputModeManager", "Landroidx/compose/ui/input/InputModeManager;", "getInputModeManager", "()Landroidx/compose/ui/input/InputModeManager;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "measureIteration", "", "getMeasureIteration", "()J", "modifierLocalManager", "Landroidx/compose/ui/modifier/ModifierLocalManager;", "getModifierLocalManager", "()Landroidx/compose/ui/modifier/ModifierLocalManager;", "placementScope", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "getPlacementScope", "()Landroidx/compose/ui/layout/Placeable$PlacementScope;", "pointerIconService", "Landroidx/compose/ui/input/pointer/PointerIconService;", "getPointerIconService", "()Landroidx/compose/ui/input/pointer/PointerIconService;", "root", "Landroidx/compose/ui/node/LayoutNode;", "getRoot", "()Landroidx/compose/ui/node/LayoutNode;", "rootForTest", "Landroidx/compose/ui/node/RootForTest;", "getRootForTest", "()Landroidx/compose/ui/node/RootForTest;", "sharedDrawScope", "Landroidx/compose/ui/node/LayoutNodeDrawScope;", "getSharedDrawScope", "()Landroidx/compose/ui/node/LayoutNodeDrawScope;", "<set-?>", "", "showLayoutBounds", "getShowLayoutBounds", "()Z", "setShowLayoutBounds", "(Z)V", "snapshotObserver", "Landroidx/compose/ui/node/OwnerSnapshotObserver;", "getSnapshotObserver", "()Landroidx/compose/ui/node/OwnerSnapshotObserver;", "softwareKeyboardController", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "getSoftwareKeyboardController", "()Landroidx/compose/ui/platform/SoftwareKeyboardController;", "textInputService", "Landroidx/compose/ui/text/input/TextInputService;", "getTextInputService", "()Landroidx/compose/ui/text/input/TextInputService;", "textToolbar", "Landroidx/compose/ui/platform/TextToolbar;", "getTextToolbar", "()Landroidx/compose/ui/platform/TextToolbar;", "viewConfiguration", "Landroidx/compose/ui/platform/ViewConfiguration;", "getViewConfiguration", "()Landroidx/compose/ui/platform/ViewConfiguration;", "windowInfo", "Landroidx/compose/ui/platform/WindowInfo;", "getWindowInfo", "()Landroidx/compose/ui/platform/WindowInfo;", "calculateLocalPosition", "Landroidx/compose/ui/geometry/Offset;", "positionInWindow", "calculateLocalPosition-MK-Hz9U", "(J)J", "calculatePositionInWindow", "localPosition", "calculatePositionInWindow-MK-Hz9U", "createLayer", "Landroidx/compose/ui/node/OwnedLayer;", "drawBlock", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/Canvas;", "Lkotlin/ParameterName;", "name", "canvas", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "parentLayer", "", "invalidateParentLayer", "Lkotlin/Function0;", "explicitLayer", "forceMeasureTheSubtree", "layoutNode", "affectsLookahead", "getFocusDirection", "Landroidx/compose/ui/focus/FocusDirection;", "keyEvent", "Landroidx/compose/ui/input/key/KeyEvent;", "getFocusDirection-P8AzH3I", "(Landroid/view/KeyEvent;)Landroidx/compose/ui/focus/FocusDirection;", "measureAndLayout", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measureAndLayout-0kLqBqw", "(Landroidx/compose/ui/node/LayoutNode;J)V", "sendPointerUpdate", "onAttach", "node", "onDetach", "onEndApplyChanges", "onInteropViewLayoutChange", "view", "Landroid/view/View;", "Landroidx/compose/ui/viewinterop/InteropView;", "onLayoutChange", "onRequestMeasure", "forceRequest", "scheduleMeasureAndLayout", "onRequestRelayout", "onSemanticsChange", "registerOnEndApplyChangesListener", "listener", "registerOnLayoutCompletedListener", "Landroidx/compose/ui/node/Owner$OnLayoutCompletedListener;", "requestFocus", "requestOnPositionedCallback", "textInputSession", "", "session", "Landroidx/compose/ui/platform/PlatformTextInputSessionScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "OnLayoutCompletedListener", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface Owner extends androidx.compose.ui.input.pointer.PositionCalculator {
    public static final androidx.compose.ui.node.Owner.Companion Companion = null;

    /* compiled from: Owner.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/node/Owner$Companion;", "", "()V", "enableExtraAssertions", "", "getEnableExtraAssertions", "()Z", "setEnableExtraAssertions", "(Z)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.ui.node.Owner.Companion $$INSTANCE = null;
        private static boolean enableExtraAssertions;

        static {
                androidx.compose.ui.node.Owner$Companion r0 = new androidx.compose.ui.node.Owner$Companion
                r0.<init>()
                androidx.compose.ui.node.Owner.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public final boolean getEnableExtraAssertions() {
                r1 = this;
                boolean r0 = androidx.compose.ui.node.Owner.Companion.enableExtraAssertions
                return r0
        }

        public final void setEnableExtraAssertions(boolean r1) {
                r0 = this;
                androidx.compose.ui.node.Owner.Companion.enableExtraAssertions = r1
                return
        }
    }

    /* compiled from: Owner.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/Owner$OnLayoutCompletedListener;", "", "onLayoutComplete", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface OnLayoutCompletedListener {
        void onLayoutComplete();
    }

    static {
            androidx.compose.ui.node.Owner$Companion r0 = androidx.compose.ui.node.Owner.Companion.$$INSTANCE
            androidx.compose.ui.node.Owner.Companion = r0
            return
    }

    static /* synthetic */ androidx.compose.ui.node.OwnedLayer createLayer$default(androidx.compose.ui.node.Owner r0, kotlin.jvm.functions.Function2 r1, kotlin.jvm.functions.Function0 r2, androidx.compose.ui.graphics.layer.GraphicsLayer r3, int r4, java.lang.Object r5) {
            if (r5 != 0) goto Lc
            r4 = r4 & 4
            if (r4 == 0) goto L7
            r3 = 0
        L7:
            androidx.compose.ui.node.OwnedLayer r0 = r0.createLayer(r1, r2, r3)
            return r0
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: createLayer"
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ void forceMeasureTheSubtree$default(androidx.compose.ui.node.Owner r0, androidx.compose.ui.node.LayoutNode r1, boolean r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lb
            r3 = r3 & 2
            if (r3 == 0) goto L7
            r2 = 0
        L7:
            r0.forceMeasureTheSubtree(r1, r2)
            return
        Lb:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: forceMeasureTheSubtree"
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ void getAutofill$annotations() {
            return
    }

    static /* synthetic */ void getAutofillTree$annotations() {
            return
    }

    @kotlin.Deprecated(message = "fontLoader is deprecated, use fontFamilyResolver", replaceWith = @kotlin.ReplaceWith(expression = "fontFamilyResolver", imports = {}))
    static /* synthetic */ void getFontLoader$annotations() {
            return
    }

    static /* synthetic */ void measureAndLayout$default(androidx.compose.ui.node.Owner r0, boolean r1, int r2, java.lang.Object r3) {
            if (r3 != 0) goto Lb
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto L7
            r1 = r3
        L7:
            r0.measureAndLayout(r1)
            return
        Lb:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: measureAndLayout"
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ void onRequestMeasure$default(androidx.compose.ui.node.Owner r1, androidx.compose.ui.node.LayoutNode r2, boolean r3, boolean r4, boolean r5, int r6, java.lang.Object r7) {
            if (r7 != 0) goto L16
            r7 = r6 & 2
            r0 = 0
            if (r7 == 0) goto L8
            r3 = r0
        L8:
            r7 = r6 & 4
            if (r7 == 0) goto Ld
            r4 = r0
        Ld:
            r6 = r6 & 8
            if (r6 == 0) goto L12
            r5 = 1
        L12:
            r1.onRequestMeasure(r2, r3, r4, r5)
            return
        L16:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Super calls with default arguments not supported in this target, function: onRequestMeasure"
            r1.<init>(r2)
            throw r1
    }

    static /* synthetic */ void onRequestRelayout$default(androidx.compose.ui.node.Owner r1, androidx.compose.ui.node.LayoutNode r2, boolean r3, boolean r4, int r5, java.lang.Object r6) {
            if (r6 != 0) goto L11
            r6 = r5 & 2
            r0 = 0
            if (r6 == 0) goto L8
            r3 = r0
        L8:
            r5 = r5 & 4
            if (r5 == 0) goto Ld
            r4 = r0
        Ld:
            r1.onRequestRelayout(r2, r3, r4)
            return
        L11:
            java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
            java.lang.String r2 = "Super calls with default arguments not supported in this target, function: onRequestRelayout"
            r1.<init>(r2)
            throw r1
    }

    /* renamed from: calculateLocalPosition-MK-Hz9U  reason: not valid java name */
    long mo5463calculateLocalPositionMKHz9U(long r1);

    /* renamed from: calculatePositionInWindow-MK-Hz9U  reason: not valid java name */
    long mo5464calculatePositionInWindowMKHz9U(long r1);

    androidx.compose.ui.node.OwnedLayer createLayer(kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.Canvas, ? super androidx.compose.ui.graphics.layer.GraphicsLayer, kotlin.Unit> r1, kotlin.jvm.functions.Function0<kotlin.Unit> r2, androidx.compose.ui.graphics.layer.GraphicsLayer r3);

    void forceMeasureTheSubtree(androidx.compose.ui.node.LayoutNode r1, boolean r2);

    androidx.compose.ui.platform.AccessibilityManager getAccessibilityManager();

    androidx.compose.ui.autofill.Autofill getAutofill();

    androidx.compose.ui.autofill.AutofillTree getAutofillTree();

    androidx.compose.ui.platform.ClipboardManager getClipboardManager();

    kotlin.coroutines.CoroutineContext getCoroutineContext();

    androidx.compose.ui.unit.Density getDensity();

    androidx.compose.ui.draganddrop.DragAndDropManager getDragAndDropManager();

    /* renamed from: getFocusDirection-P8AzH3I  reason: not valid java name */
    androidx.compose.ui.focus.FocusDirection mo5465getFocusDirectionP8AzH3I(android.view.KeyEvent r1);

    androidx.compose.ui.focus.FocusOwner getFocusOwner();

    androidx.compose.ui.text.font.FontFamily.Resolver getFontFamilyResolver();

    androidx.compose.ui.text.font.Font.ResourceLoader getFontLoader();

    androidx.compose.ui.graphics.GraphicsContext getGraphicsContext();

    androidx.compose.ui.hapticfeedback.HapticFeedback getHapticFeedBack();

    androidx.compose.ui.input.InputModeManager getInputModeManager();

    androidx.compose.ui.unit.LayoutDirection getLayoutDirection();

    long getMeasureIteration();

    androidx.compose.ui.modifier.ModifierLocalManager getModifierLocalManager();

    default androidx.compose.ui.layout.Placeable.PlacementScope getPlacementScope() {
            r1 = this;
            androidx.compose.ui.layout.Placeable$PlacementScope r0 = androidx.compose.ui.layout.PlaceableKt.PlacementScope(r1)
            return r0
    }

    androidx.compose.ui.input.pointer.PointerIconService getPointerIconService();

    androidx.compose.ui.node.LayoutNode getRoot();

    androidx.compose.ui.node.RootForTest getRootForTest();

    androidx.compose.ui.node.LayoutNodeDrawScope getSharedDrawScope();

    boolean getShowLayoutBounds();

    androidx.compose.ui.node.OwnerSnapshotObserver getSnapshotObserver();

    androidx.compose.ui.platform.SoftwareKeyboardController getSoftwareKeyboardController();

    androidx.compose.ui.text.input.TextInputService getTextInputService();

    androidx.compose.ui.platform.TextToolbar getTextToolbar();

    androidx.compose.ui.platform.ViewConfiguration getViewConfiguration();

    androidx.compose.ui.platform.WindowInfo getWindowInfo();

    void measureAndLayout(boolean r1);

    /* renamed from: measureAndLayout-0kLqBqw  reason: not valid java name */
    void mo5466measureAndLayout0kLqBqw(androidx.compose.ui.node.LayoutNode r1, long r2);

    void onAttach(androidx.compose.ui.node.LayoutNode r1);

    void onDetach(androidx.compose.ui.node.LayoutNode r1);

    void onEndApplyChanges();

    void onInteropViewLayoutChange(android.view.View r1);

    void onLayoutChange(androidx.compose.ui.node.LayoutNode r1);

    void onRequestMeasure(androidx.compose.ui.node.LayoutNode r1, boolean r2, boolean r3, boolean r4);

    void onRequestRelayout(androidx.compose.ui.node.LayoutNode r1, boolean r2, boolean r3);

    void onSemanticsChange();

    void registerOnEndApplyChangesListener(kotlin.jvm.functions.Function0<kotlin.Unit> r1);

    void registerOnLayoutCompletedListener(androidx.compose.ui.node.Owner.OnLayoutCompletedListener r1);

    boolean requestFocus();

    void requestOnPositionedCallback(androidx.compose.ui.node.LayoutNode r1);

    void setShowLayoutBounds(boolean r1);

    java.lang.Object textInputSession(kotlin.jvm.functions.Function2<? super androidx.compose.ui.platform.PlatformTextInputSessionScope, ? super kotlin.coroutines.Continuation<?>, ? extends java.lang.Object> r1, kotlin.coroutines.Continuation<?> r2);
}
