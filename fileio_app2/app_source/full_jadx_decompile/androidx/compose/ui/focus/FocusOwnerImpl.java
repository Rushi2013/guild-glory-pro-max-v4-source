package androidx.compose.ui.focus;
/* compiled from: FocusOwnerImpl.kt */
@kotlin.Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001Bª\u0001\u0012\u0018\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012:\u0010\u0006\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u0007\u0012!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u000e0\u0003\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0004\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004¢\u0006\u0002\u0010\u0014J\u0010\u0010+\u001a\u00020\u00052\u0006\u0010,\u001a\u00020\u000eH\u0016J2\u0010+\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\b/\u00100J\u001a\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u000203H\u0016ø\u0001\u0000¢\u0006\u0004\b4\u00105J(\u00106\u001a\u00020\u000e2\u0006\u00102\u001a\u0002032\f\u00107\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b8\u00109J\u0010\u0010:\u001a\u00020\u000e2\u0006\u0010;\u001a\u00020<H\u0016J:\u0010=\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000b\u001a\u00020\b2\b\u0010>\u001a\u0004\u0018\u00010\f2\u0012\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000e0\u0003H\u0016ø\u0001\u0000¢\u0006\u0004\b@\u0010AJ\n\u0010B\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010C\u001a\u00020\u0005H\u0002J\u001a\u0010D\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\bH\u0016ø\u0001\u0000¢\u0006\u0004\bE\u0010FJ\b\u0010G\u001a\u00020\u0005H\u0016J$\u0010H\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016ø\u0001\u0000¢\u0006\u0002\bIJ\u0010\u0010J\u001a\u00020\u00052\u0006\u0010K\u001a\u00020LH\u0016J\u0010\u0010J\u001a\u00020\u00052\u0006\u0010K\u001a\u00020MH\u0016J\u0010\u0010J\u001a\u00020\u00052\u0006\u0010K\u001a\u00020\"H\u0016J$\u0010N\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016ø\u0001\u0000¢\u0006\u0004\bO\u0010PJ\u001a\u0010Q\u001a\u00020\u000e2\u0006\u00102\u001a\u000203H\u0002ø\u0001\u0000¢\u0006\u0004\bR\u00105J\u000e\u0010S\u001a\u0004\u0018\u00010T*\u00020UH\u0002J3\u0010V\u001a\u0004\u0018\u0001HW\"\n\b\u0000\u0010W\u0018\u0001*\u00020X*\u00020U2\f\u0010Y\u001a\b\u0012\u0004\u0012\u0002HW0ZH\u0082\bø\u0001\u0000¢\u0006\u0004\b[\u0010\\Jg\u0010]\u001a\u00020\u0005\"\n\b\u0000\u0010W\u0018\u0001*\u00020U*\u00020U2\f\u0010Y\u001a\b\u0012\u0004\u0012\u0002HW0Z2\u0012\u0010^\u001a\u000e\u0012\u0004\u0012\u0002HW\u0012\u0004\u0012\u00020\u00050\u00032\f\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010`\u001a\u000e\u0012\u0004\u0012\u0002HW\u0012\u0004\u0012\u00020\u00050\u0003H\u0082\bø\u0001\u0000¢\u0006\u0004\ba\u0010bR\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\u00020\u001eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u000e0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000RB\u0010\u0006\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\u00020\"X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006c"}, d2 = {"Landroidx/compose/ui/focus/FocusOwnerImpl;", "Landroidx/compose/ui/focus/FocusOwner;", "onRequestApplyChangesListener", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "onRequestFocusForOwner", "Lkotlin/Function2;", "Landroidx/compose/ui/focus/FocusDirection;", "Lkotlin/ParameterName;", "name", "focusDirection", "Landroidx/compose/ui/geometry/Rect;", "previouslyFocusedRect", "", "onMoveFocusInterop", "onClearFocusForOwner", "onFocusRectInterop", "onLayoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "focusInvalidationManager", "Landroidx/compose/ui/focus/FocusInvalidationManager;", "focusTransactionManager", "Landroidx/compose/ui/focus/FocusTransactionManager;", "getFocusTransactionManager", "()Landroidx/compose/ui/focus/FocusTransactionManager;", "keysCurrentlyDown", "Landroidx/collection/MutableLongSet;", "modifier", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "rootFocusNode", "Landroidx/compose/ui/focus/FocusTargetNode;", "getRootFocusNode$ui_release", "()Landroidx/compose/ui/focus/FocusTargetNode;", "setRootFocusNode$ui_release", "(Landroidx/compose/ui/focus/FocusTargetNode;)V", "rootState", "Landroidx/compose/ui/focus/FocusState;", "getRootState", "()Landroidx/compose/ui/focus/FocusState;", "clearFocus", "force", "refreshFocusEvents", "clearOwnerFocus", "clearFocus-I7lrPNg", "(ZZZI)Z", "dispatchInterceptedSoftKeyboardEvent", "keyEvent", "Landroidx/compose/ui/input/key/KeyEvent;", "dispatchInterceptedSoftKeyboardEvent-ZmokQxo", "(Landroid/view/KeyEvent;)Z", "dispatchKeyEvent", "onFocusedItem", "dispatchKeyEvent-YhN2O0w", "(Landroid/view/KeyEvent;Lkotlin/jvm/functions/Function0;)Z", "dispatchRotaryEvent", "event", "Landroidx/compose/ui/input/rotary/RotaryScrollEvent;", "focusSearch", "focusedRect", "onFound", "focusSearch-ULY8qGw", "(ILandroidx/compose/ui/geometry/Rect;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", "getFocusRect", "invalidateOwnerFocusState", "moveFocus", "moveFocus-3ESFkO8", "(I)Z", "releaseFocus", "requestFocusForOwner", "requestFocusForOwner-7o62pno", "scheduleInvalidation", "node", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "takeFocus", "takeFocus-aToIllA", "(ILandroidx/compose/ui/geometry/Rect;)Z", "validateKeyEvent", "validateKeyEvent-ZmokQxo", "lastLocalKeyInputNode", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/DelegatableNode;", "nearestAncestorIncludingSelf", "T", "", "type", "Landroidx/compose/ui/node/NodeKind;", "nearestAncestorIncludingSelf-64DMado", "(Landroidx/compose/ui/node/DelegatableNode;I)Ljava/lang/Object;", "traverseAncestorsIncludingSelf", "onPreVisit", "onVisit", "onPostVisit", "traverseAncestorsIncludingSelf-QFhIj7k", "(Landroidx/compose/ui/node/DelegatableNode;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusOwnerImpl implements androidx.compose.ui.focus.FocusOwner {
    public static final int $stable = 8;
    private final androidx.compose.ui.focus.FocusInvalidationManager focusInvalidationManager;
    private final androidx.compose.ui.focus.FocusTransactionManager focusTransactionManager;
    private androidx.collection.MutableLongSet keysCurrentlyDown;
    private final androidx.compose.ui.Modifier modifier;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onClearFocusForOwner;
    private final kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> onFocusRectInterop;
    private final kotlin.jvm.functions.Function0<androidx.compose.ui.unit.LayoutDirection> onLayoutDirection;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.focus.FocusDirection, java.lang.Boolean> onMoveFocusInterop;
    private final kotlin.jvm.functions.Function2<androidx.compose.ui.focus.FocusDirection, androidx.compose.ui.geometry.Rect, java.lang.Boolean> onRequestFocusForOwner;
    private androidx.compose.ui.focus.FocusTargetNode rootFocusNode;

    /* compiled from: FocusOwnerImpl.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.focus.CustomDestinationResult[] r0 = androidx.compose.ui.focus.CustomDestinationResult.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.focus.CustomDestinationResult r1 = androidx.compose.ui.focus.CustomDestinationResult.Redirected     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.focus.CustomDestinationResult r1 = androidx.compose.ui.focus.CustomDestinationResult.Cancelled     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.focus.CustomDestinationResult r1 = androidx.compose.ui.focus.CustomDestinationResult.RedirectCancelled     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.ui.focus.CustomDestinationResult r1 = androidx.compose.ui.focus.CustomDestinationResult.None     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.ui.focus.FocusOwnerImpl.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            return
    }

    public FocusOwnerImpl(kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.focus.FocusDirection, ? super androidx.compose.ui.geometry.Rect, java.lang.Boolean> r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusDirection, java.lang.Boolean> r3, kotlin.jvm.functions.Function0<kotlin.Unit> r4, kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r5, kotlin.jvm.functions.Function0<? extends androidx.compose.ui.unit.LayoutDirection> r6) {
            r0 = this;
            r0.<init>()
            r0.onRequestFocusForOwner = r2
            r0.onMoveFocusInterop = r3
            r0.onClearFocusForOwner = r4
            r0.onFocusRectInterop = r5
            r0.onLayoutDirection = r6
            androidx.compose.ui.focus.FocusTargetNode r2 = new androidx.compose.ui.focus.FocusTargetNode
            r2.<init>()
            r0.rootFocusNode = r2
            androidx.compose.ui.focus.FocusInvalidationManager r2 = new androidx.compose.ui.focus.FocusInvalidationManager
            androidx.compose.ui.focus.FocusOwnerImpl$focusInvalidationManager$1 r3 = new androidx.compose.ui.focus.FocusOwnerImpl$focusInvalidationManager$1
            r3.<init>(r0)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r2.<init>(r1, r3)
            r0.focusInvalidationManager = r2
            androidx.compose.ui.focus.FocusTransactionManager r1 = new androidx.compose.ui.focus.FocusTransactionManager
            r1.<init>()
            r0.focusTransactionManager = r1
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            androidx.compose.ui.focus.FocusOwnerImpl$modifier$1 r2 = androidx.compose.ui.focus.FocusOwnerImpl$modifier$1.INSTANCE
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.focus.FocusPropertiesKt.focusProperties(r1, r2)
            androidx.compose.ui.focus.FocusOwnerImpl$modifier$2 r2 = new androidx.compose.ui.focus.FocusOwnerImpl$modifier$2
            r2.<init>(r0)
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            androidx.compose.ui.Modifier r1 = r1.then(r2)
            r0.modifier = r1
            return
    }

    public static final /* synthetic */ void access$invalidateOwnerFocusState(androidx.compose.ui.focus.FocusOwnerImpl r0) {
            r0.invalidateOwnerFocusState()
            return
    }

    private final void invalidateOwnerFocusState() {
            r2 = this;
            androidx.compose.ui.focus.FocusTargetNode r0 = r2.rootFocusNode
            androidx.compose.ui.focus.FocusStateImpl r0 = r0.getFocusState()
            androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Inactive
            if (r0 != r1) goto Lf
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r2.onClearFocusForOwner
            r0.invoke()
        Lf:
            return
    }

    private final androidx.compose.ui.Modifier.Node lastLocalKeyInputNode(androidx.compose.ui.node.DelegatableNode r6) {
            r5 = this;
            r0 = 1024(0x400, float:1.435E-42)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            r2 = 8192(0x2000, float:1.148E-41)
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            r1 = r1 | r2
            androidx.compose.ui.Modifier$Node r2 = r6.getNode()
            boolean r2 = r2.isAttached()
            if (r2 != 0) goto L1d
            java.lang.String r2 = "visitLocalDescendants called on an unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r2)
        L1d:
            androidx.compose.ui.Modifier$Node r6 = r6.getNode()
            int r2 = r6.getAggregateChildKindSet$ui_release()
            r2 = r2 & r1
            r3 = 0
            if (r2 == 0) goto L48
            androidx.compose.ui.Modifier$Node r6 = r6.getChild$ui_release()
        L2d:
            if (r6 == 0) goto L48
            int r2 = r6.getKindSet$ui_release()
            r2 = r2 & r1
            if (r2 == 0) goto L43
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            int r4 = r6.getKindSet$ui_release()
            r2 = r2 & r4
            if (r2 == 0) goto L42
            return r3
        L42:
            r3 = r6
        L43:
            androidx.compose.ui.Modifier$Node r6 = r6.getChild$ui_release()
            goto L2d
        L48:
            return r3
    }

    /* renamed from: nearestAncestorIncludingSelf-64DMado  reason: not valid java name */
    private final /* synthetic */ <T> T m3534nearestAncestorIncludingSelf64DMado(androidx.compose.ui.node.DelegatableNode r10, int r11) {
            r9 = this;
            androidx.compose.ui.Modifier$Node r0 = r10.getNode()
            boolean r0 = r0.isAttached()
            if (r0 == 0) goto Lbc
            androidx.compose.ui.Modifier$Node r0 = r10.getNode()
            androidx.compose.ui.node.LayoutNode r10 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r10)
        L12:
            r1 = 0
            if (r10 == 0) goto Lbb
            androidx.compose.ui.node.NodeChain r2 = r10.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r2 = r2.getHead$ui_release()
            int r2 = r2.getAggregateChildKindSet$ui_release()
            r2 = r2 & r11
            if (r2 == 0) goto La6
        L24:
            if (r0 == 0) goto La6
            int r2 = r0.getKindSet$ui_release()
            r2 = r2 & r11
            if (r2 == 0) goto La0
            r2 = r0
            androidx.compose.ui.Modifier$Node r2 = (androidx.compose.ui.Modifier.Node) r2
            r2 = r0
            r3 = r1
        L32:
            if (r2 == 0) goto La0
            r4 = 3
            java.lang.String r5 = "T"
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r4, r5)
            boolean r4 = r2 instanceof java.lang.Object
            if (r4 == 0) goto L3f
            return r2
        L3f:
            r4 = r2
            androidx.compose.ui.Modifier$Node r4 = (androidx.compose.ui.Modifier.Node) r4
            int r4 = r2.getKindSet$ui_release()
            r4 = r4 & r11
            if (r4 == 0) goto L98
            boolean r4 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r4 == 0) goto L98
            r4 = r2
            androidx.compose.ui.node.DelegatingNode r4 = (androidx.compose.ui.node.DelegatingNode) r4
            androidx.compose.ui.Modifier$Node r4 = r4.getDelegate$ui_release()
            r5 = 0
            r6 = r5
        L56:
            r7 = 1
            if (r4 == 0) goto L95
            r8 = r4
            androidx.compose.ui.Modifier$Node r8 = (androidx.compose.ui.Modifier.Node) r8
            int r8 = r4.getKindSet$ui_release()
            r8 = r8 & r11
            if (r8 == 0) goto L90
            int r6 = r6 + 1
            if (r6 != r7) goto L69
            r2 = r4
            goto L90
        L69:
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 != 0) goto L7a
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            r7 = 16
            androidx.compose.ui.Modifier$Node[] r7 = new androidx.compose.ui.Modifier.Node[r7]
            r3.<init>(r7, r5)
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
        L7a:
            r7 = r2
            androidx.compose.ui.Modifier$Node r7 = (androidx.compose.ui.Modifier.Node) r7
            if (r2 == 0) goto L88
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 == 0) goto L87
            r3.add(r2)
        L87:
            r2 = r1
        L88:
            r7 = r3
            androidx.compose.runtime.collection.MutableVector r7 = (androidx.compose.runtime.collection.MutableVector) r7
            if (r3 == 0) goto L90
            r3.add(r4)
        L90:
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            goto L56
        L95:
            if (r6 != r7) goto L98
            goto L32
        L98:
            r2 = r3
            androidx.compose.runtime.collection.MutableVector r2 = (androidx.compose.runtime.collection.MutableVector) r2
            androidx.compose.ui.Modifier$Node r2 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto L32
        La0:
            androidx.compose.ui.Modifier$Node r0 = r0.getParent$ui_release()
            goto L24
        La6:
            androidx.compose.ui.node.LayoutNode r10 = r10.getParent$ui_release()
            if (r10 == 0) goto Lb8
            androidx.compose.ui.node.NodeChain r0 = r10.getNodes$ui_release()
            if (r0 == 0) goto Lb8
            androidx.compose.ui.Modifier$Node r0 = r0.getTail$ui_release()
            goto L12
        Lb8:
            r0 = r1
            goto L12
        Lbb:
            return r1
        Lbc:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "visitAncestors called on an unattached node"
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
    }

    /* renamed from: traverseAncestorsIncludingSelf-QFhIj7k  reason: not valid java name */
    private final /* synthetic */ <T extends androidx.compose.ui.node.DelegatableNode> void m3535traverseAncestorsIncludingSelfQFhIj7k(androidx.compose.ui.node.DelegatableNode r17, int r18, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, kotlin.jvm.functions.Function1<? super T, kotlin.Unit> r21) {
            r16 = this;
            r0 = r19
            r1 = r21
            androidx.compose.ui.Modifier$Node r2 = r17.getNode()
            boolean r2 = r2.isAttached()
            if (r2 == 0) goto L1ea
            androidx.compose.ui.Modifier$Node r2 = r17.getNode()
            androidx.compose.ui.Modifier$Node r2 = r2.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r3 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r17)
            r4 = 0
            r5 = r4
        L1c:
            r6 = 16
            java.lang.String r7 = "T"
            r8 = 3
            r9 = 0
            r10 = 1
            if (r3 == 0) goto Ld7
            androidx.compose.ui.node.NodeChain r11 = r3.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r11 = r11.getHead$ui_release()
            int r11 = r11.getAggregateChildKindSet$ui_release()
            r11 = r11 & r18
            if (r11 == 0) goto Lc2
        L35:
            if (r2 == 0) goto Lc2
            int r11 = r2.getKindSet$ui_release()
            r11 = r11 & r18
            if (r11 == 0) goto Lbc
            r11 = r2
            androidx.compose.ui.Modifier$Node r11 = (androidx.compose.ui.Modifier.Node) r11
            r11 = r2
            r12 = r4
        L44:
            if (r11 == 0) goto Lbc
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r8, r7)
            boolean r13 = r11 instanceof java.lang.Object
            if (r13 == 0) goto L5d
            if (r5 != 0) goto L56
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.List r5 = (java.util.List) r5
        L56:
            r13 = r5
            java.util.List r13 = (java.util.List) r13
            r5.add(r11)
            goto Lb4
        L5d:
            r13 = r11
            androidx.compose.ui.Modifier$Node r13 = (androidx.compose.ui.Modifier.Node) r13
            int r13 = r11.getKindSet$ui_release()
            r13 = r13 & r18
            if (r13 == 0) goto Lb4
            boolean r13 = r11 instanceof androidx.compose.ui.node.DelegatingNode
            if (r13 == 0) goto Lb4
            r13 = r11
            androidx.compose.ui.node.DelegatingNode r13 = (androidx.compose.ui.node.DelegatingNode) r13
            androidx.compose.ui.Modifier$Node r13 = r13.getDelegate$ui_release()
            r14 = r9
        L74:
            if (r13 == 0) goto Lb1
            r15 = r13
            androidx.compose.ui.Modifier$Node r15 = (androidx.compose.ui.Modifier.Node) r15
            int r15 = r13.getKindSet$ui_release()
            r15 = r15 & r18
            if (r15 == 0) goto Lac
            int r14 = r14 + 1
            if (r14 != r10) goto L87
            r11 = r13
            goto Lac
        L87:
            r15 = r12
            androidx.compose.runtime.collection.MutableVector r15 = (androidx.compose.runtime.collection.MutableVector) r15
            if (r12 != 0) goto L96
            androidx.compose.runtime.collection.MutableVector r12 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r15 = new androidx.compose.ui.Modifier.Node[r6]
            r12.<init>(r15, r9)
            r15 = r12
            androidx.compose.runtime.collection.MutableVector r15 = (androidx.compose.runtime.collection.MutableVector) r15
        L96:
            r15 = r11
            androidx.compose.ui.Modifier$Node r15 = (androidx.compose.ui.Modifier.Node) r15
            if (r11 == 0) goto La4
            r15 = r12
            androidx.compose.runtime.collection.MutableVector r15 = (androidx.compose.runtime.collection.MutableVector) r15
            if (r12 == 0) goto La3
            r12.add(r11)
        La3:
            r11 = r4
        La4:
            r15 = r12
            androidx.compose.runtime.collection.MutableVector r15 = (androidx.compose.runtime.collection.MutableVector) r15
            if (r12 == 0) goto Lac
            r12.add(r13)
        Lac:
            androidx.compose.ui.Modifier$Node r13 = r13.getChild$ui_release()
            goto L74
        Lb1:
            if (r14 != r10) goto Lb4
            goto L44
        Lb4:
            r11 = r12
            androidx.compose.runtime.collection.MutableVector r11 = (androidx.compose.runtime.collection.MutableVector) r11
            androidx.compose.ui.Modifier$Node r11 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r12)
            goto L44
        Lbc:
            androidx.compose.ui.Modifier$Node r2 = r2.getParent$ui_release()
            goto L35
        Lc2:
            androidx.compose.ui.node.LayoutNode r3 = r3.getParent$ui_release()
            if (r3 == 0) goto Ld4
            androidx.compose.ui.node.NodeChain r2 = r3.getNodes$ui_release()
            if (r2 == 0) goto Ld4
            androidx.compose.ui.Modifier$Node r2 = r2.getTail$ui_release()
            goto L1c
        Ld4:
            r2 = r4
            goto L1c
        Ld7:
            r2 = r5
            java.util.List r2 = (java.util.List) r2
            if (r5 == 0) goto Lf2
            int r2 = r5.size()
            int r2 = r2 + (-1)
            if (r2 < 0) goto Lf2
        Le4:
            int r3 = r2 + (-1)
            java.lang.Object r2 = r5.get(r2)
            r0.invoke(r2)
            if (r3 >= 0) goto Lf0
            goto Lf2
        Lf0:
            r2 = r3
            goto Le4
        Lf2:
            androidx.compose.ui.Modifier$Node r2 = r17.getNode()
            r3 = r4
        Lf7:
            if (r2 == 0) goto L163
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r8, r7)
            boolean r11 = r2 instanceof java.lang.Object
            if (r11 == 0) goto L104
            r0.invoke(r2)
            goto L15b
        L104:
            r11 = r2
            androidx.compose.ui.Modifier$Node r11 = (androidx.compose.ui.Modifier.Node) r11
            int r11 = r2.getKindSet$ui_release()
            r11 = r11 & r18
            if (r11 == 0) goto L15b
            boolean r11 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r11 == 0) goto L15b
            r11 = r2
            androidx.compose.ui.node.DelegatingNode r11 = (androidx.compose.ui.node.DelegatingNode) r11
            androidx.compose.ui.Modifier$Node r11 = r11.getDelegate$ui_release()
            r12 = r9
        L11b:
            if (r11 == 0) goto L158
            r13 = r11
            androidx.compose.ui.Modifier$Node r13 = (androidx.compose.ui.Modifier.Node) r13
            int r13 = r11.getKindSet$ui_release()
            r13 = r13 & r18
            if (r13 == 0) goto L153
            int r12 = r12 + 1
            if (r12 != r10) goto L12e
            r2 = r11
            goto L153
        L12e:
            r13 = r3
            androidx.compose.runtime.collection.MutableVector r13 = (androidx.compose.runtime.collection.MutableVector) r13
            if (r3 != 0) goto L13d
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r13 = new androidx.compose.ui.Modifier.Node[r6]
            r3.<init>(r13, r9)
            r13 = r3
            androidx.compose.runtime.collection.MutableVector r13 = (androidx.compose.runtime.collection.MutableVector) r13
        L13d:
            r13 = r2
            androidx.compose.ui.Modifier$Node r13 = (androidx.compose.ui.Modifier.Node) r13
            if (r2 == 0) goto L14b
            r13 = r3
            androidx.compose.runtime.collection.MutableVector r13 = (androidx.compose.runtime.collection.MutableVector) r13
            if (r3 == 0) goto L14a
            r3.add(r2)
        L14a:
            r2 = r4
        L14b:
            r13 = r3
            androidx.compose.runtime.collection.MutableVector r13 = (androidx.compose.runtime.collection.MutableVector) r13
            if (r3 == 0) goto L153
            r3.add(r11)
        L153:
            androidx.compose.ui.Modifier$Node r11 = r11.getChild$ui_release()
            goto L11b
        L158:
            if (r12 != r10) goto L15b
            goto Lf7
        L15b:
            r2 = r3
            androidx.compose.runtime.collection.MutableVector r2 = (androidx.compose.runtime.collection.MutableVector) r2
            androidx.compose.ui.Modifier$Node r2 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto Lf7
        L163:
            r20.invoke()
            androidx.compose.ui.Modifier$Node r0 = r17.getNode()
            r2 = r4
        L16b:
            if (r0 == 0) goto L1d7
            kotlin.jvm.internal.Intrinsics.reifiedOperationMarker(r8, r7)
            boolean r3 = r0 instanceof java.lang.Object
            if (r3 == 0) goto L178
            r1.invoke(r0)
            goto L1cf
        L178:
            r3 = r0
            androidx.compose.ui.Modifier$Node r3 = (androidx.compose.ui.Modifier.Node) r3
            int r3 = r0.getKindSet$ui_release()
            r3 = r3 & r18
            if (r3 == 0) goto L1cf
            boolean r3 = r0 instanceof androidx.compose.ui.node.DelegatingNode
            if (r3 == 0) goto L1cf
            r3 = r0
            androidx.compose.ui.node.DelegatingNode r3 = (androidx.compose.ui.node.DelegatingNode) r3
            androidx.compose.ui.Modifier$Node r3 = r3.getDelegate$ui_release()
            r11 = r9
        L18f:
            if (r3 == 0) goto L1cc
            r12 = r3
            androidx.compose.ui.Modifier$Node r12 = (androidx.compose.ui.Modifier.Node) r12
            int r12 = r3.getKindSet$ui_release()
            r12 = r12 & r18
            if (r12 == 0) goto L1c7
            int r11 = r11 + 1
            if (r11 != r10) goto L1a2
            r0 = r3
            goto L1c7
        L1a2:
            r12 = r2
            androidx.compose.runtime.collection.MutableVector r12 = (androidx.compose.runtime.collection.MutableVector) r12
            if (r2 != 0) goto L1b1
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r12 = new androidx.compose.ui.Modifier.Node[r6]
            r2.<init>(r12, r9)
            r12 = r2
            androidx.compose.runtime.collection.MutableVector r12 = (androidx.compose.runtime.collection.MutableVector) r12
        L1b1:
            r12 = r0
            androidx.compose.ui.Modifier$Node r12 = (androidx.compose.ui.Modifier.Node) r12
            if (r0 == 0) goto L1bf
            r12 = r2
            androidx.compose.runtime.collection.MutableVector r12 = (androidx.compose.runtime.collection.MutableVector) r12
            if (r2 == 0) goto L1be
            r2.add(r0)
        L1be:
            r0 = r4
        L1bf:
            r12 = r2
            androidx.compose.runtime.collection.MutableVector r12 = (androidx.compose.runtime.collection.MutableVector) r12
            if (r2 == 0) goto L1c7
            r2.add(r3)
        L1c7:
            androidx.compose.ui.Modifier$Node r3 = r3.getChild$ui_release()
            goto L18f
        L1cc:
            if (r11 != r10) goto L1cf
            goto L16b
        L1cf:
            r0 = r2
            androidx.compose.runtime.collection.MutableVector r0 = (androidx.compose.runtime.collection.MutableVector) r0
            androidx.compose.ui.Modifier$Node r0 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r2)
            goto L16b
        L1d7:
            if (r5 == 0) goto L1e9
            int r0 = r5.size()
        L1dd:
            if (r9 >= r0) goto L1e9
            java.lang.Object r2 = r5.get(r9)
            r1.invoke(r2)
            int r9 = r9 + 1
            goto L1dd
        L1e9:
            return
        L1ea:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "visitAncestors called on an unattached node"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: validateKeyEvent-ZmokQxo  reason: not valid java name */
    private final boolean m3536validateKeyEventZmokQxo(android.view.KeyEvent r5) {
            r4 = this;
            long r0 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4904getKeyZmokQxo(r5)
            int r5 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4905getTypeZmokQxo(r5)
            androidx.compose.ui.input.key.KeyEventType$Companion r2 = androidx.compose.ui.input.key.KeyEventType.Companion
            int r2 = r2.m4901getKeyDownCS__XNY()
            boolean r2 = androidx.compose.ui.input.key.KeyEventType.m4897equalsimpl0(r5, r2)
            r3 = 1
            if (r2 == 0) goto L25
            androidx.collection.MutableLongSet r5 = r4.keysCurrentlyDown
            if (r5 != 0) goto L21
            androidx.collection.MutableLongSet r5 = new androidx.collection.MutableLongSet
            r2 = 3
            r5.<init>(r2)
            r4.keysCurrentlyDown = r5
        L21:
            r5.plusAssign(r0)
            goto L45
        L25:
            androidx.compose.ui.input.key.KeyEventType$Companion r2 = androidx.compose.ui.input.key.KeyEventType.Companion
            int r2 = r2.m4902getKeyUpCS__XNY()
            boolean r5 = androidx.compose.ui.input.key.KeyEventType.m4897equalsimpl0(r5, r2)
            if (r5 == 0) goto L45
            androidx.collection.MutableLongSet r5 = r4.keysCurrentlyDown
            if (r5 == 0) goto L43
            boolean r5 = r5.contains(r0)
            if (r5 != r3) goto L43
            androidx.collection.MutableLongSet r5 = r4.keysCurrentlyDown
            if (r5 == 0) goto L45
            r5.remove(r0)
            goto L45
        L43:
            r5 = 0
            return r5
        L45:
            return r3
    }

    @Override // androidx.compose.ui.focus.FocusManager
    public void clearFocus(boolean r3) {
            r2 = this;
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3519getExitdhqQ8s()
            r1 = 1
            r2.mo3528clearFocusI7lrPNg(r3, r1, r1, r0)
            return
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    /* renamed from: clearFocus-I7lrPNg */
    public boolean mo3528clearFocusI7lrPNg(boolean r4, boolean r5, boolean r6, int r7) {
            r3 = this;
            androidx.compose.ui.focus.FocusTransactionManager r0 = r3.getFocusTransactionManager()
            androidx.compose.ui.focus.FocusOwnerImpl$clearFocus$clearedFocusSuccessfully$1 r1 = androidx.compose.ui.focus.FocusOwnerImpl$clearFocus$clearedFocusSuccessfully$1.INSTANCE
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            boolean r2 = androidx.compose.ui.focus.FocusTransactionManager.access$getOngoingTransaction$p(r0)     // Catch: java.lang.Throwable -> L4c
            if (r2 == 0) goto L11
            androidx.compose.ui.focus.FocusTransactionManager.access$cancelTransaction(r0)     // Catch: java.lang.Throwable -> L4c
        L11:
            androidx.compose.ui.focus.FocusTransactionManager.access$beginTransaction(r0)     // Catch: java.lang.Throwable -> L4c
            if (r1 == 0) goto L1d
            androidx.compose.runtime.collection.MutableVector r2 = androidx.compose.ui.focus.FocusTransactionManager.access$getCancellationListener$p(r0)     // Catch: java.lang.Throwable -> L4c
            r2.add(r1)     // Catch: java.lang.Throwable -> L4c
        L1d:
            if (r4 != 0) goto L39
            androidx.compose.ui.focus.FocusTargetNode r1 = r3.rootFocusNode     // Catch: java.lang.Throwable -> L4c
            androidx.compose.ui.focus.CustomDestinationResult r7 = androidx.compose.ui.focus.FocusTransactionsKt.m3546performCustomClearFocusMxy_nc0(r1, r7)     // Catch: java.lang.Throwable -> L4c
            int[] r1 = androidx.compose.ui.focus.FocusOwnerImpl.WhenMappings.$EnumSwitchMapping$0     // Catch: java.lang.Throwable -> L4c
            int r7 = r7.ordinal()     // Catch: java.lang.Throwable -> L4c
            r7 = r1[r7]     // Catch: java.lang.Throwable -> L4c
            r1 = 1
            if (r7 == r1) goto L37
            r1 = 2
            if (r7 == r1) goto L37
            r1 = 3
            if (r7 == r1) goto L37
            goto L39
        L37:
            r4 = 0
            goto L3f
        L39:
            androidx.compose.ui.focus.FocusTargetNode r7 = r3.rootFocusNode     // Catch: java.lang.Throwable -> L4c
            boolean r4 = androidx.compose.ui.focus.FocusTransactionsKt.clearFocus(r7, r4, r5)     // Catch: java.lang.Throwable -> L4c
        L3f:
            androidx.compose.ui.focus.FocusTransactionManager.access$commitTransaction(r0)
            if (r4 == 0) goto L4b
            if (r6 == 0) goto L4b
            kotlin.jvm.functions.Function0<kotlin.Unit> r5 = r3.onClearFocusForOwner
            r5.invoke()
        L4b:
            return r4
        L4c:
            r4 = move-exception
            androidx.compose.ui.focus.FocusTransactionManager.access$commitTransaction(r0)
            throw r4
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    /* renamed from: dispatchInterceptedSoftKeyboardEvent-ZmokQxo */
    public boolean mo3529dispatchInterceptedSoftKeyboardEventZmokQxo(android.view.KeyEvent r15) {
            r14 = this;
            androidx.compose.ui.focus.FocusInvalidationManager r0 = r14.focusInvalidationManager
            boolean r0 = r0.hasPendingInvalidation()
            if (r0 != 0) goto L264
            androidx.compose.ui.focus.FocusTargetNode r0 = r14.rootFocusNode
            androidx.compose.ui.focus.FocusTargetNode r0 = androidx.compose.ui.focus.FocusTraversalKt.findActiveFocusNode(r0)
            java.lang.String r1 = "visitAncestors called on an unattached node"
            r2 = 131072(0x20000, float:1.83671E-40)
            r3 = 16
            r4 = 0
            r5 = 0
            r6 = 1
            if (r0 == 0) goto Lc2
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            int r7 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            androidx.compose.ui.Modifier$Node r8 = r0.getNode()
            boolean r8 = r8.isAttached()
            if (r8 == 0) goto Lb8
            androidx.compose.ui.Modifier$Node r8 = r0.getNode()
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
        L32:
            if (r0 == 0) goto Lb4
            androidx.compose.ui.node.NodeChain r9 = r0.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r9 = r9.getHead$ui_release()
            int r9 = r9.getAggregateChildKindSet$ui_release()
            r9 = r9 & r7
            if (r9 == 0) goto La0
        L43:
            if (r8 == 0) goto La0
            int r9 = r8.getKindSet$ui_release()
            r9 = r9 & r7
            if (r9 == 0) goto L9b
            r10 = r5
            r9 = r8
        L4e:
            if (r9 == 0) goto L9b
            boolean r11 = r9 instanceof androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode
            if (r11 == 0) goto L56
            goto Lb5
        L56:
            int r11 = r9.getKindSet$ui_release()
            r11 = r11 & r7
            if (r11 == 0) goto L96
            boolean r11 = r9 instanceof androidx.compose.ui.node.DelegatingNode
            if (r11 == 0) goto L96
            r11 = r9
            androidx.compose.ui.node.DelegatingNode r11 = (androidx.compose.ui.node.DelegatingNode) r11
            androidx.compose.ui.Modifier$Node r11 = r11.getDelegate$ui_release()
            r12 = r4
        L69:
            if (r11 == 0) goto L93
            int r13 = r11.getKindSet$ui_release()
            r13 = r13 & r7
            if (r13 == 0) goto L8e
            int r12 = r12 + 1
            if (r12 != r6) goto L78
            r9 = r11
            goto L8e
        L78:
            if (r10 != 0) goto L81
            androidx.compose.runtime.collection.MutableVector r10 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r13 = new androidx.compose.ui.Modifier.Node[r3]
            r10.<init>(r13, r4)
        L81:
            if (r9 == 0) goto L89
            if (r10 == 0) goto L88
            r10.add(r9)
        L88:
            r9 = r5
        L89:
            if (r10 == 0) goto L8e
            r10.add(r11)
        L8e:
            androidx.compose.ui.Modifier$Node r11 = r11.getChild$ui_release()
            goto L69
        L93:
            if (r12 != r6) goto L96
            goto L4e
        L96:
            androidx.compose.ui.Modifier$Node r9 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r10)
            goto L4e
        L9b:
            androidx.compose.ui.Modifier$Node r8 = r8.getParent$ui_release()
            goto L43
        La0:
            androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
            if (r0 == 0) goto Lb1
            androidx.compose.ui.node.NodeChain r8 = r0.getNodes$ui_release()
            if (r8 == 0) goto Lb1
            androidx.compose.ui.Modifier$Node r8 = r8.getTail$ui_release()
            goto L32
        Lb1:
            r8 = r5
            goto L32
        Lb4:
            r9 = r5
        Lb5:
            androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode r9 = (androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode) r9
            goto Lc3
        Lb8:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = r1.toString()
            r15.<init>(r0)
            throw r15
        Lc2:
            r9 = r5
        Lc3:
            if (r9 == 0) goto L263
            androidx.compose.ui.node.DelegatableNode r9 = (androidx.compose.ui.node.DelegatableNode) r9
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            androidx.compose.ui.Modifier$Node r2 = r9.getNode()
            boolean r2 = r2.isAttached()
            if (r2 == 0) goto L259
            androidx.compose.ui.Modifier$Node r1 = r9.getNode()
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r2 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r9)
            r7 = r5
        Le2:
            if (r2 == 0) goto L170
            androidx.compose.ui.node.NodeChain r8 = r2.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r8 = r8.getHead$ui_release()
            int r8 = r8.getAggregateChildKindSet$ui_release()
            r8 = r8 & r0
            if (r8 == 0) goto L15b
        Lf3:
            if (r1 == 0) goto L15b
            int r8 = r1.getKindSet$ui_release()
            r8 = r8 & r0
            if (r8 == 0) goto L156
            r8 = r1
            r10 = r5
        Lfe:
            if (r8 == 0) goto L156
            boolean r11 = r8 instanceof androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode
            if (r11 == 0) goto L111
            if (r7 != 0) goto L10d
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.List r7 = (java.util.List) r7
        L10d:
            r7.add(r8)
            goto L151
        L111:
            int r11 = r8.getKindSet$ui_release()
            r11 = r11 & r0
            if (r11 == 0) goto L151
            boolean r11 = r8 instanceof androidx.compose.ui.node.DelegatingNode
            if (r11 == 0) goto L151
            r11 = r8
            androidx.compose.ui.node.DelegatingNode r11 = (androidx.compose.ui.node.DelegatingNode) r11
            androidx.compose.ui.Modifier$Node r11 = r11.getDelegate$ui_release()
            r12 = r4
        L124:
            if (r11 == 0) goto L14e
            int r13 = r11.getKindSet$ui_release()
            r13 = r13 & r0
            if (r13 == 0) goto L149
            int r12 = r12 + 1
            if (r12 != r6) goto L133
            r8 = r11
            goto L149
        L133:
            if (r10 != 0) goto L13c
            androidx.compose.runtime.collection.MutableVector r10 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r13 = new androidx.compose.ui.Modifier.Node[r3]
            r10.<init>(r13, r4)
        L13c:
            if (r8 == 0) goto L144
            if (r10 == 0) goto L143
            r10.add(r8)
        L143:
            r8 = r5
        L144:
            if (r10 == 0) goto L149
            r10.add(r11)
        L149:
            androidx.compose.ui.Modifier$Node r11 = r11.getChild$ui_release()
            goto L124
        L14e:
            if (r12 != r6) goto L151
            goto Lfe
        L151:
            androidx.compose.ui.Modifier$Node r8 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r10)
            goto Lfe
        L156:
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            goto Lf3
        L15b:
            androidx.compose.ui.node.LayoutNode r2 = r2.getParent$ui_release()
            if (r2 == 0) goto L16d
            androidx.compose.ui.node.NodeChain r1 = r2.getNodes$ui_release()
            if (r1 == 0) goto L16d
            androidx.compose.ui.Modifier$Node r1 = r1.getTail$ui_release()
            goto Le2
        L16d:
            r1 = r5
            goto Le2
        L170:
            if (r7 == 0) goto L18e
            int r1 = r7.size()
            int r1 = r1 + (-1)
            if (r1 < 0) goto L18e
        L17a:
            int r2 = r1 + (-1)
            java.lang.Object r1 = r7.get(r1)
            androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode r1 = (androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode) r1
            boolean r1 = r1.mo4592onPreInterceptKeyBeforeSoftKeyboardZmokQxo(r15)
            if (r1 == 0) goto L189
            return r6
        L189:
            if (r2 >= 0) goto L18c
            goto L18e
        L18c:
            r1 = r2
            goto L17a
        L18e:
            androidx.compose.ui.Modifier$Node r1 = r9.getNode()
            r2 = r5
        L193:
            if (r1 == 0) goto L1e7
            boolean r8 = r1 instanceof androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode
            if (r8 == 0) goto L1a2
            androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode r1 = (androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode) r1
            boolean r1 = r1.mo4592onPreInterceptKeyBeforeSoftKeyboardZmokQxo(r15)
            if (r1 == 0) goto L1e2
            return r6
        L1a2:
            int r8 = r1.getKindSet$ui_release()
            r8 = r8 & r0
            if (r8 == 0) goto L1e2
            boolean r8 = r1 instanceof androidx.compose.ui.node.DelegatingNode
            if (r8 == 0) goto L1e2
            r8 = r1
            androidx.compose.ui.node.DelegatingNode r8 = (androidx.compose.ui.node.DelegatingNode) r8
            androidx.compose.ui.Modifier$Node r8 = r8.getDelegate$ui_release()
            r10 = r4
        L1b5:
            if (r8 == 0) goto L1df
            int r11 = r8.getKindSet$ui_release()
            r11 = r11 & r0
            if (r11 == 0) goto L1da
            int r10 = r10 + 1
            if (r10 != r6) goto L1c4
            r1 = r8
            goto L1da
        L1c4:
            if (r2 != 0) goto L1cd
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r11 = new androidx.compose.ui.Modifier.Node[r3]
            r2.<init>(r11, r4)
        L1cd:
            if (r1 == 0) goto L1d5
            if (r2 == 0) goto L1d4
            r2.add(r1)
        L1d4:
            r1 = r5
        L1d5:
            if (r2 == 0) goto L1da
            r2.add(r8)
        L1da:
            androidx.compose.ui.Modifier$Node r8 = r8.getChild$ui_release()
            goto L1b5
        L1df:
            if (r10 != r6) goto L1e2
            goto L193
        L1e2:
            androidx.compose.ui.Modifier$Node r1 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r2)
            goto L193
        L1e7:
            androidx.compose.ui.Modifier$Node r1 = r9.getNode()
            r2 = r5
        L1ec:
            if (r1 == 0) goto L240
            boolean r8 = r1 instanceof androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode
            if (r8 == 0) goto L1fb
            androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode r1 = (androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode) r1
            boolean r1 = r1.mo4591onInterceptKeyBeforeSoftKeyboardZmokQxo(r15)
            if (r1 == 0) goto L23b
            return r6
        L1fb:
            int r8 = r1.getKindSet$ui_release()
            r8 = r8 & r0
            if (r8 == 0) goto L23b
            boolean r8 = r1 instanceof androidx.compose.ui.node.DelegatingNode
            if (r8 == 0) goto L23b
            r8 = r1
            androidx.compose.ui.node.DelegatingNode r8 = (androidx.compose.ui.node.DelegatingNode) r8
            androidx.compose.ui.Modifier$Node r8 = r8.getDelegate$ui_release()
            r9 = r4
        L20e:
            if (r8 == 0) goto L238
            int r10 = r8.getKindSet$ui_release()
            r10 = r10 & r0
            if (r10 == 0) goto L233
            int r9 = r9 + 1
            if (r9 != r6) goto L21d
            r1 = r8
            goto L233
        L21d:
            if (r2 != 0) goto L226
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r10 = new androidx.compose.ui.Modifier.Node[r3]
            r2.<init>(r10, r4)
        L226:
            if (r1 == 0) goto L22e
            if (r2 == 0) goto L22d
            r2.add(r1)
        L22d:
            r1 = r5
        L22e:
            if (r2 == 0) goto L233
            r2.add(r8)
        L233:
            androidx.compose.ui.Modifier$Node r8 = r8.getChild$ui_release()
            goto L20e
        L238:
            if (r9 != r6) goto L23b
            goto L1ec
        L23b:
            androidx.compose.ui.Modifier$Node r1 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r2)
            goto L1ec
        L240:
            if (r7 == 0) goto L263
            int r0 = r7.size()
            r1 = r4
        L247:
            if (r1 >= r0) goto L263
            java.lang.Object r2 = r7.get(r1)
            androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode r2 = (androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode) r2
            boolean r2 = r2.mo4591onInterceptKeyBeforeSoftKeyboardZmokQxo(r15)
            if (r2 == 0) goto L256
            return r6
        L256:
            int r1 = r1 + 1
            goto L247
        L259:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = r1.toString()
            r15.<init>(r0)
            throw r15
        L263:
            return r4
        L264:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "Dispatching intercepted soft keyboard event while focus system is invalidated."
            java.lang.String r0 = r0.toString()
            r15.<init>(r0)
            throw r15
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    /* renamed from: dispatchKeyEvent-YhN2O0w */
    public boolean mo3530dispatchKeyEventYhN2O0w(android.view.KeyEvent r17, kotlin.jvm.functions.Function0<java.lang.Boolean> r18) {
            r16 = this;
            r0 = r16
            r1 = r17
            androidx.compose.ui.focus.FocusInvalidationManager r2 = r0.focusInvalidationManager
            boolean r2 = r2.hasPendingInvalidation()
            if (r2 != 0) goto L373
            boolean r2 = r16.m3536validateKeyEventZmokQxo(r17)
            r3 = 0
            if (r2 != 0) goto L14
            return r3
        L14:
            androidx.compose.ui.focus.FocusTargetNode r2 = r0.rootFocusNode
            androidx.compose.ui.focus.FocusTargetNode r2 = androidx.compose.ui.focus.FocusTraversalKt.findActiveFocusNode(r2)
            java.lang.String r4 = "visitAncestors called on an unattached node"
            r5 = 8192(0x2000, float:1.148E-41)
            r6 = 16
            r7 = 0
            r8 = 1
            if (r2 == 0) goto L2e
            r9 = r2
            androidx.compose.ui.node.DelegatableNode r9 = (androidx.compose.ui.node.DelegatableNode) r9
            androidx.compose.ui.Modifier$Node r9 = r0.lastLocalKeyInputNode(r9)
            if (r9 != 0) goto L19c
        L2e:
            if (r2 == 0) goto Le8
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            int r9 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r5)
            androidx.compose.ui.Modifier$Node r10 = r2.getNode()
            boolean r10 = r10.isAttached()
            if (r10 == 0) goto Lde
            androidx.compose.ui.Modifier$Node r10 = r2.getNode()
            androidx.compose.ui.node.LayoutNode r2 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r2)
        L48:
            if (r2 == 0) goto Ld3
            androidx.compose.ui.node.NodeChain r11 = r2.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r11 = r11.getHead$ui_release()
            int r11 = r11.getAggregateChildKindSet$ui_release()
            r11 = r11 & r9
            if (r11 == 0) goto Lbe
        L59:
            if (r10 == 0) goto Lbe
            int r11 = r10.getKindSet$ui_release()
            r11 = r11 & r9
            if (r11 == 0) goto Lb9
            r12 = r7
            r11 = r10
        L64:
            if (r11 == 0) goto Lb9
            boolean r13 = r11 instanceof androidx.compose.ui.input.key.KeyInputModifierNode
            if (r13 == 0) goto L6c
            goto Ld4
        L6c:
            int r13 = r11.getKindSet$ui_release()
            r13 = r13 & r9
            if (r13 == 0) goto Lb4
            boolean r13 = r11 instanceof androidx.compose.ui.node.DelegatingNode
            if (r13 == 0) goto Lb4
            r13 = r11
            androidx.compose.ui.node.DelegatingNode r13 = (androidx.compose.ui.node.DelegatingNode) r13
            androidx.compose.ui.Modifier$Node r13 = r13.getDelegate$ui_release()
            r14 = r3
        L7f:
            if (r13 == 0) goto Lb1
            int r15 = r13.getKindSet$ui_release()
            r15 = r15 & r9
            if (r15 == 0) goto Lac
            int r14 = r14 + 1
            if (r14 != r8) goto L8e
            r11 = r13
            goto Lac
        L8e:
            if (r12 != 0) goto L97
            androidx.compose.runtime.collection.MutableVector r12 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r15 = new androidx.compose.ui.Modifier.Node[r6]
            r12.<init>(r15, r3)
        L97:
            if (r11 == 0) goto La3
            if (r12 == 0) goto La2
            boolean r11 = r12.add(r11)
            java.lang.Boolean.valueOf(r11)
        La2:
            r11 = r7
        La3:
            if (r12 == 0) goto Lac
            boolean r15 = r12.add(r13)
            java.lang.Boolean.valueOf(r15)
        Lac:
            androidx.compose.ui.Modifier$Node r13 = r13.getChild$ui_release()
            goto L7f
        Lb1:
            if (r14 != r8) goto Lb4
            goto L64
        Lb4:
            androidx.compose.ui.Modifier$Node r11 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r12)
            goto L64
        Lb9:
            androidx.compose.ui.Modifier$Node r10 = r10.getParent$ui_release()
            goto L59
        Lbe:
            androidx.compose.ui.node.LayoutNode r2 = r2.getParent$ui_release()
            if (r2 == 0) goto Ld0
            androidx.compose.ui.node.NodeChain r10 = r2.getNodes$ui_release()
            if (r10 == 0) goto Ld0
            androidx.compose.ui.Modifier$Node r10 = r10.getTail$ui_release()
            goto L48
        Ld0:
            r10 = r7
            goto L48
        Ld3:
            r11 = r7
        Ld4:
            androidx.compose.ui.input.key.KeyInputModifierNode r11 = (androidx.compose.ui.input.key.KeyInputModifierNode) r11
            if (r11 == 0) goto Le8
            androidx.compose.ui.Modifier$Node r9 = r11.getNode()
            goto L19c
        Lde:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = r4.toString()
            r1.<init>(r2)
            throw r1
        Le8:
            androidx.compose.ui.focus.FocusTargetNode r2 = r0.rootFocusNode
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            int r9 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r5)
            androidx.compose.ui.Modifier$Node r10 = r2.getNode()
            boolean r10 = r10.isAttached()
            if (r10 == 0) goto L369
            androidx.compose.ui.Modifier$Node r10 = r2.getNode()
            androidx.compose.ui.Modifier$Node r10 = r10.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r2 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r2)
        L106:
            if (r2 == 0) goto L191
            androidx.compose.ui.node.NodeChain r11 = r2.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r11 = r11.getHead$ui_release()
            int r11 = r11.getAggregateChildKindSet$ui_release()
            r11 = r11 & r9
            if (r11 == 0) goto L17c
        L117:
            if (r10 == 0) goto L17c
            int r11 = r10.getKindSet$ui_release()
            r11 = r11 & r9
            if (r11 == 0) goto L177
            r12 = r7
            r11 = r10
        L122:
            if (r11 == 0) goto L177
            boolean r13 = r11 instanceof androidx.compose.ui.input.key.KeyInputModifierNode
            if (r13 == 0) goto L12a
            goto L192
        L12a:
            int r13 = r11.getKindSet$ui_release()
            r13 = r13 & r9
            if (r13 == 0) goto L172
            boolean r13 = r11 instanceof androidx.compose.ui.node.DelegatingNode
            if (r13 == 0) goto L172
            r13 = r11
            androidx.compose.ui.node.DelegatingNode r13 = (androidx.compose.ui.node.DelegatingNode) r13
            androidx.compose.ui.Modifier$Node r13 = r13.getDelegate$ui_release()
            r14 = r3
        L13d:
            if (r13 == 0) goto L16f
            int r15 = r13.getKindSet$ui_release()
            r15 = r15 & r9
            if (r15 == 0) goto L16a
            int r14 = r14 + 1
            if (r14 != r8) goto L14c
            r11 = r13
            goto L16a
        L14c:
            if (r12 != 0) goto L155
            androidx.compose.runtime.collection.MutableVector r12 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r15 = new androidx.compose.ui.Modifier.Node[r6]
            r12.<init>(r15, r3)
        L155:
            if (r11 == 0) goto L161
            if (r12 == 0) goto L160
            boolean r11 = r12.add(r11)
            java.lang.Boolean.valueOf(r11)
        L160:
            r11 = r7
        L161:
            if (r12 == 0) goto L16a
            boolean r15 = r12.add(r13)
            java.lang.Boolean.valueOf(r15)
        L16a:
            androidx.compose.ui.Modifier$Node r13 = r13.getChild$ui_release()
            goto L13d
        L16f:
            if (r14 != r8) goto L172
            goto L122
        L172:
            androidx.compose.ui.Modifier$Node r11 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r12)
            goto L122
        L177:
            androidx.compose.ui.Modifier$Node r10 = r10.getParent$ui_release()
            goto L117
        L17c:
            androidx.compose.ui.node.LayoutNode r2 = r2.getParent$ui_release()
            if (r2 == 0) goto L18e
            androidx.compose.ui.node.NodeChain r10 = r2.getNodes$ui_release()
            if (r10 == 0) goto L18e
            androidx.compose.ui.Modifier$Node r10 = r10.getTail$ui_release()
            goto L106
        L18e:
            r10 = r7
            goto L106
        L191:
            r11 = r7
        L192:
            androidx.compose.ui.input.key.KeyInputModifierNode r11 = (androidx.compose.ui.input.key.KeyInputModifierNode) r11
            if (r11 == 0) goto L19b
            androidx.compose.ui.Modifier$Node r9 = r11.getNode()
            goto L19c
        L19b:
            r9 = r7
        L19c:
            if (r9 == 0) goto L368
            androidx.compose.ui.node.DelegatableNode r9 = (androidx.compose.ui.node.DelegatableNode) r9
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r5)
            androidx.compose.ui.Modifier$Node r5 = r9.getNode()
            boolean r5 = r5.isAttached()
            if (r5 == 0) goto L35e
            androidx.compose.ui.Modifier$Node r4 = r9.getNode()
            androidx.compose.ui.Modifier$Node r4 = r4.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r5 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r9)
            r10 = r7
        L1bb:
            if (r5 == 0) goto L251
            androidx.compose.ui.node.NodeChain r11 = r5.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r11 = r11.getHead$ui_release()
            int r11 = r11.getAggregateChildKindSet$ui_release()
            r11 = r11 & r2
            if (r11 == 0) goto L23c
        L1cc:
            if (r4 == 0) goto L23c
            int r11 = r4.getKindSet$ui_release()
            r11 = r11 & r2
            if (r11 == 0) goto L237
            r11 = r4
            r12 = r7
        L1d7:
            if (r11 == 0) goto L237
            boolean r13 = r11 instanceof androidx.compose.ui.input.key.KeyInputModifierNode
            if (r13 == 0) goto L1ea
            if (r10 != 0) goto L1e6
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.List r10 = (java.util.List) r10
        L1e6:
            r10.add(r11)
            goto L232
        L1ea:
            int r13 = r11.getKindSet$ui_release()
            r13 = r13 & r2
            if (r13 == 0) goto L232
            boolean r13 = r11 instanceof androidx.compose.ui.node.DelegatingNode
            if (r13 == 0) goto L232
            r13 = r11
            androidx.compose.ui.node.DelegatingNode r13 = (androidx.compose.ui.node.DelegatingNode) r13
            androidx.compose.ui.Modifier$Node r13 = r13.getDelegate$ui_release()
            r14 = r3
        L1fd:
            if (r13 == 0) goto L22f
            int r15 = r13.getKindSet$ui_release()
            r15 = r15 & r2
            if (r15 == 0) goto L22a
            int r14 = r14 + 1
            if (r14 != r8) goto L20c
            r11 = r13
            goto L22a
        L20c:
            if (r12 != 0) goto L215
            androidx.compose.runtime.collection.MutableVector r12 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r15 = new androidx.compose.ui.Modifier.Node[r6]
            r12.<init>(r15, r3)
        L215:
            if (r11 == 0) goto L221
            if (r12 == 0) goto L220
            boolean r11 = r12.add(r11)
            java.lang.Boolean.valueOf(r11)
        L220:
            r11 = r7
        L221:
            if (r12 == 0) goto L22a
            boolean r15 = r12.add(r13)
            java.lang.Boolean.valueOf(r15)
        L22a:
            androidx.compose.ui.Modifier$Node r13 = r13.getChild$ui_release()
            goto L1fd
        L22f:
            if (r14 != r8) goto L232
            goto L1d7
        L232:
            androidx.compose.ui.Modifier$Node r11 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r12)
            goto L1d7
        L237:
            androidx.compose.ui.Modifier$Node r4 = r4.getParent$ui_release()
            goto L1cc
        L23c:
            androidx.compose.ui.node.LayoutNode r5 = r5.getParent$ui_release()
            if (r5 == 0) goto L24e
            androidx.compose.ui.node.NodeChain r4 = r5.getNodes$ui_release()
            if (r4 == 0) goto L24e
            androidx.compose.ui.Modifier$Node r4 = r4.getTail$ui_release()
            goto L1bb
        L24e:
            r4 = r7
            goto L1bb
        L251:
            if (r10 == 0) goto L271
            int r4 = r10.size()
            int r4 = r4 + (-1)
            if (r4 < 0) goto L26f
        L25b:
            int r5 = r4 + (-1)
            java.lang.Object r4 = r10.get(r4)
            androidx.compose.ui.input.key.KeyInputModifierNode r4 = (androidx.compose.ui.input.key.KeyInputModifierNode) r4
            boolean r4 = r4.mo210onPreKeyEventZmokQxo(r1)
            if (r4 == 0) goto L26a
            return r8
        L26a:
            if (r5 >= 0) goto L26d
            goto L26f
        L26d:
            r4 = r5
            goto L25b
        L26f:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
        L271:
            androidx.compose.ui.Modifier$Node r4 = r9.getNode()
            r5 = r7
        L276:
            if (r4 == 0) goto L2d2
            boolean r11 = r4 instanceof androidx.compose.ui.input.key.KeyInputModifierNode
            if (r11 == 0) goto L285
            androidx.compose.ui.input.key.KeyInputModifierNode r4 = (androidx.compose.ui.input.key.KeyInputModifierNode) r4
            boolean r4 = r4.mo210onPreKeyEventZmokQxo(r1)
            if (r4 == 0) goto L2cd
            return r8
        L285:
            int r11 = r4.getKindSet$ui_release()
            r11 = r11 & r2
            if (r11 == 0) goto L2cd
            boolean r11 = r4 instanceof androidx.compose.ui.node.DelegatingNode
            if (r11 == 0) goto L2cd
            r11 = r4
            androidx.compose.ui.node.DelegatingNode r11 = (androidx.compose.ui.node.DelegatingNode) r11
            androidx.compose.ui.Modifier$Node r11 = r11.getDelegate$ui_release()
            r12 = r3
        L298:
            if (r11 == 0) goto L2ca
            int r13 = r11.getKindSet$ui_release()
            r13 = r13 & r2
            if (r13 == 0) goto L2c5
            int r12 = r12 + 1
            if (r12 != r8) goto L2a7
            r4 = r11
            goto L2c5
        L2a7:
            if (r5 != 0) goto L2b0
            androidx.compose.runtime.collection.MutableVector r5 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r13 = new androidx.compose.ui.Modifier.Node[r6]
            r5.<init>(r13, r3)
        L2b0:
            if (r4 == 0) goto L2bc
            if (r5 == 0) goto L2bb
            boolean r4 = r5.add(r4)
            java.lang.Boolean.valueOf(r4)
        L2bb:
            r4 = r7
        L2bc:
            if (r5 == 0) goto L2c5
            boolean r13 = r5.add(r11)
            java.lang.Boolean.valueOf(r13)
        L2c5:
            androidx.compose.ui.Modifier$Node r11 = r11.getChild$ui_release()
            goto L298
        L2ca:
            if (r12 != r8) goto L2cd
            goto L276
        L2cd:
            androidx.compose.ui.Modifier$Node r4 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r5)
            goto L276
        L2d2:
            java.lang.Object r4 = r18.invoke()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L2df
            return r8
        L2df:
            androidx.compose.ui.Modifier$Node r4 = r9.getNode()
            r5 = r7
        L2e4:
            if (r4 == 0) goto L340
            boolean r9 = r4 instanceof androidx.compose.ui.input.key.KeyInputModifierNode
            if (r9 == 0) goto L2f3
            androidx.compose.ui.input.key.KeyInputModifierNode r4 = (androidx.compose.ui.input.key.KeyInputModifierNode) r4
            boolean r4 = r4.mo208onKeyEventZmokQxo(r1)
            if (r4 == 0) goto L33b
            return r8
        L2f3:
            int r9 = r4.getKindSet$ui_release()
            r9 = r9 & r2
            if (r9 == 0) goto L33b
            boolean r9 = r4 instanceof androidx.compose.ui.node.DelegatingNode
            if (r9 == 0) goto L33b
            r9 = r4
            androidx.compose.ui.node.DelegatingNode r9 = (androidx.compose.ui.node.DelegatingNode) r9
            androidx.compose.ui.Modifier$Node r9 = r9.getDelegate$ui_release()
            r11 = r3
        L306:
            if (r9 == 0) goto L338
            int r12 = r9.getKindSet$ui_release()
            r12 = r12 & r2
            if (r12 == 0) goto L333
            int r11 = r11 + 1
            if (r11 != r8) goto L315
            r4 = r9
            goto L333
        L315:
            if (r5 != 0) goto L31e
            androidx.compose.runtime.collection.MutableVector r5 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r12 = new androidx.compose.ui.Modifier.Node[r6]
            r5.<init>(r12, r3)
        L31e:
            if (r4 == 0) goto L32a
            if (r5 == 0) goto L329
            boolean r4 = r5.add(r4)
            java.lang.Boolean.valueOf(r4)
        L329:
            r4 = r7
        L32a:
            if (r5 == 0) goto L333
            boolean r12 = r5.add(r9)
            java.lang.Boolean.valueOf(r12)
        L333:
            androidx.compose.ui.Modifier$Node r9 = r9.getChild$ui_release()
            goto L306
        L338:
            if (r11 != r8) goto L33b
            goto L2e4
        L33b:
            androidx.compose.ui.Modifier$Node r4 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r5)
            goto L2e4
        L340:
            if (r10 == 0) goto L35b
            int r2 = r10.size()
            r4 = r3
        L347:
            if (r4 >= r2) goto L359
            java.lang.Object r5 = r10.get(r4)
            androidx.compose.ui.input.key.KeyInputModifierNode r5 = (androidx.compose.ui.input.key.KeyInputModifierNode) r5
            boolean r5 = r5.mo208onKeyEventZmokQxo(r1)
            if (r5 == 0) goto L356
            return r8
        L356:
            int r4 = r4 + 1
            goto L347
        L359:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L35b:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto L368
        L35e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = r4.toString()
            r1.<init>(r2)
            throw r1
        L368:
            return r3
        L369:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = r4.toString()
            r1.<init>(r2)
            throw r1
        L373:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Dispatching key event while focus system is invalidated."
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public boolean dispatchRotaryEvent(androidx.compose.ui.input.rotary.RotaryScrollEvent r15) {
            r14 = this;
            androidx.compose.ui.focus.FocusInvalidationManager r0 = r14.focusInvalidationManager
            boolean r0 = r0.hasPendingInvalidation()
            if (r0 != 0) goto L264
            androidx.compose.ui.focus.FocusTargetNode r0 = r14.rootFocusNode
            androidx.compose.ui.focus.FocusTargetNode r0 = androidx.compose.ui.focus.FocusTraversalKt.findActiveFocusNode(r0)
            java.lang.String r1 = "visitAncestors called on an unattached node"
            r2 = 16384(0x4000, float:2.2959E-41)
            r3 = 16
            r4 = 0
            r5 = 0
            r6 = 1
            if (r0 == 0) goto Lc2
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            int r7 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            androidx.compose.ui.Modifier$Node r8 = r0.getNode()
            boolean r8 = r8.isAttached()
            if (r8 == 0) goto Lb8
            androidx.compose.ui.Modifier$Node r8 = r0.getNode()
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
        L32:
            if (r0 == 0) goto Lb4
            androidx.compose.ui.node.NodeChain r9 = r0.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r9 = r9.getHead$ui_release()
            int r9 = r9.getAggregateChildKindSet$ui_release()
            r9 = r9 & r7
            if (r9 == 0) goto La0
        L43:
            if (r8 == 0) goto La0
            int r9 = r8.getKindSet$ui_release()
            r9 = r9 & r7
            if (r9 == 0) goto L9b
            r10 = r5
            r9 = r8
        L4e:
            if (r9 == 0) goto L9b
            boolean r11 = r9 instanceof androidx.compose.ui.input.rotary.RotaryInputModifierNode
            if (r11 == 0) goto L56
            goto Lb5
        L56:
            int r11 = r9.getKindSet$ui_release()
            r11 = r11 & r7
            if (r11 == 0) goto L96
            boolean r11 = r9 instanceof androidx.compose.ui.node.DelegatingNode
            if (r11 == 0) goto L96
            r11 = r9
            androidx.compose.ui.node.DelegatingNode r11 = (androidx.compose.ui.node.DelegatingNode) r11
            androidx.compose.ui.Modifier$Node r11 = r11.getDelegate$ui_release()
            r12 = r4
        L69:
            if (r11 == 0) goto L93
            int r13 = r11.getKindSet$ui_release()
            r13 = r13 & r7
            if (r13 == 0) goto L8e
            int r12 = r12 + 1
            if (r12 != r6) goto L78
            r9 = r11
            goto L8e
        L78:
            if (r10 != 0) goto L81
            androidx.compose.runtime.collection.MutableVector r10 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r13 = new androidx.compose.ui.Modifier.Node[r3]
            r10.<init>(r13, r4)
        L81:
            if (r9 == 0) goto L89
            if (r10 == 0) goto L88
            r10.add(r9)
        L88:
            r9 = r5
        L89:
            if (r10 == 0) goto L8e
            r10.add(r11)
        L8e:
            androidx.compose.ui.Modifier$Node r11 = r11.getChild$ui_release()
            goto L69
        L93:
            if (r12 != r6) goto L96
            goto L4e
        L96:
            androidx.compose.ui.Modifier$Node r9 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r10)
            goto L4e
        L9b:
            androidx.compose.ui.Modifier$Node r8 = r8.getParent$ui_release()
            goto L43
        La0:
            androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
            if (r0 == 0) goto Lb1
            androidx.compose.ui.node.NodeChain r8 = r0.getNodes$ui_release()
            if (r8 == 0) goto Lb1
            androidx.compose.ui.Modifier$Node r8 = r8.getTail$ui_release()
            goto L32
        Lb1:
            r8 = r5
            goto L32
        Lb4:
            r9 = r5
        Lb5:
            androidx.compose.ui.input.rotary.RotaryInputModifierNode r9 = (androidx.compose.ui.input.rotary.RotaryInputModifierNode) r9
            goto Lc3
        Lb8:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = r1.toString()
            r15.<init>(r0)
            throw r15
        Lc2:
            r9 = r5
        Lc3:
            if (r9 == 0) goto L263
            androidx.compose.ui.node.DelegatableNode r9 = (androidx.compose.ui.node.DelegatableNode) r9
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            androidx.compose.ui.Modifier$Node r2 = r9.getNode()
            boolean r2 = r2.isAttached()
            if (r2 == 0) goto L259
            androidx.compose.ui.Modifier$Node r1 = r9.getNode()
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r2 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r9)
            r7 = r5
        Le2:
            if (r2 == 0) goto L170
            androidx.compose.ui.node.NodeChain r8 = r2.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r8 = r8.getHead$ui_release()
            int r8 = r8.getAggregateChildKindSet$ui_release()
            r8 = r8 & r0
            if (r8 == 0) goto L15b
        Lf3:
            if (r1 == 0) goto L15b
            int r8 = r1.getKindSet$ui_release()
            r8 = r8 & r0
            if (r8 == 0) goto L156
            r8 = r1
            r10 = r5
        Lfe:
            if (r8 == 0) goto L156
            boolean r11 = r8 instanceof androidx.compose.ui.input.rotary.RotaryInputModifierNode
            if (r11 == 0) goto L111
            if (r7 != 0) goto L10d
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.List r7 = (java.util.List) r7
        L10d:
            r7.add(r8)
            goto L151
        L111:
            int r11 = r8.getKindSet$ui_release()
            r11 = r11 & r0
            if (r11 == 0) goto L151
            boolean r11 = r8 instanceof androidx.compose.ui.node.DelegatingNode
            if (r11 == 0) goto L151
            r11 = r8
            androidx.compose.ui.node.DelegatingNode r11 = (androidx.compose.ui.node.DelegatingNode) r11
            androidx.compose.ui.Modifier$Node r11 = r11.getDelegate$ui_release()
            r12 = r4
        L124:
            if (r11 == 0) goto L14e
            int r13 = r11.getKindSet$ui_release()
            r13 = r13 & r0
            if (r13 == 0) goto L149
            int r12 = r12 + 1
            if (r12 != r6) goto L133
            r8 = r11
            goto L149
        L133:
            if (r10 != 0) goto L13c
            androidx.compose.runtime.collection.MutableVector r10 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r13 = new androidx.compose.ui.Modifier.Node[r3]
            r10.<init>(r13, r4)
        L13c:
            if (r8 == 0) goto L144
            if (r10 == 0) goto L143
            r10.add(r8)
        L143:
            r8 = r5
        L144:
            if (r10 == 0) goto L149
            r10.add(r11)
        L149:
            androidx.compose.ui.Modifier$Node r11 = r11.getChild$ui_release()
            goto L124
        L14e:
            if (r12 != r6) goto L151
            goto Lfe
        L151:
            androidx.compose.ui.Modifier$Node r8 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r10)
            goto Lfe
        L156:
            androidx.compose.ui.Modifier$Node r1 = r1.getParent$ui_release()
            goto Lf3
        L15b:
            androidx.compose.ui.node.LayoutNode r2 = r2.getParent$ui_release()
            if (r2 == 0) goto L16d
            androidx.compose.ui.node.NodeChain r1 = r2.getNodes$ui_release()
            if (r1 == 0) goto L16d
            androidx.compose.ui.Modifier$Node r1 = r1.getTail$ui_release()
            goto Le2
        L16d:
            r1 = r5
            goto Le2
        L170:
            if (r7 == 0) goto L18e
            int r1 = r7.size()
            int r1 = r1 + (-1)
            if (r1 < 0) goto L18e
        L17a:
            int r2 = r1 + (-1)
            java.lang.Object r1 = r7.get(r1)
            androidx.compose.ui.input.rotary.RotaryInputModifierNode r1 = (androidx.compose.ui.input.rotary.RotaryInputModifierNode) r1
            boolean r1 = r1.onPreRotaryScrollEvent(r15)
            if (r1 == 0) goto L189
            return r6
        L189:
            if (r2 >= 0) goto L18c
            goto L18e
        L18c:
            r1 = r2
            goto L17a
        L18e:
            androidx.compose.ui.Modifier$Node r1 = r9.getNode()
            r2 = r5
        L193:
            if (r1 == 0) goto L1e7
            boolean r8 = r1 instanceof androidx.compose.ui.input.rotary.RotaryInputModifierNode
            if (r8 == 0) goto L1a2
            androidx.compose.ui.input.rotary.RotaryInputModifierNode r1 = (androidx.compose.ui.input.rotary.RotaryInputModifierNode) r1
            boolean r1 = r1.onPreRotaryScrollEvent(r15)
            if (r1 == 0) goto L1e2
            return r6
        L1a2:
            int r8 = r1.getKindSet$ui_release()
            r8 = r8 & r0
            if (r8 == 0) goto L1e2
            boolean r8 = r1 instanceof androidx.compose.ui.node.DelegatingNode
            if (r8 == 0) goto L1e2
            r8 = r1
            androidx.compose.ui.node.DelegatingNode r8 = (androidx.compose.ui.node.DelegatingNode) r8
            androidx.compose.ui.Modifier$Node r8 = r8.getDelegate$ui_release()
            r10 = r4
        L1b5:
            if (r8 == 0) goto L1df
            int r11 = r8.getKindSet$ui_release()
            r11 = r11 & r0
            if (r11 == 0) goto L1da
            int r10 = r10 + 1
            if (r10 != r6) goto L1c4
            r1 = r8
            goto L1da
        L1c4:
            if (r2 != 0) goto L1cd
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r11 = new androidx.compose.ui.Modifier.Node[r3]
            r2.<init>(r11, r4)
        L1cd:
            if (r1 == 0) goto L1d5
            if (r2 == 0) goto L1d4
            r2.add(r1)
        L1d4:
            r1 = r5
        L1d5:
            if (r2 == 0) goto L1da
            r2.add(r8)
        L1da:
            androidx.compose.ui.Modifier$Node r8 = r8.getChild$ui_release()
            goto L1b5
        L1df:
            if (r10 != r6) goto L1e2
            goto L193
        L1e2:
            androidx.compose.ui.Modifier$Node r1 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r2)
            goto L193
        L1e7:
            androidx.compose.ui.Modifier$Node r1 = r9.getNode()
            r2 = r5
        L1ec:
            if (r1 == 0) goto L240
            boolean r8 = r1 instanceof androidx.compose.ui.input.rotary.RotaryInputModifierNode
            if (r8 == 0) goto L1fb
            androidx.compose.ui.input.rotary.RotaryInputModifierNode r1 = (androidx.compose.ui.input.rotary.RotaryInputModifierNode) r1
            boolean r1 = r1.onRotaryScrollEvent(r15)
            if (r1 == 0) goto L23b
            return r6
        L1fb:
            int r8 = r1.getKindSet$ui_release()
            r8 = r8 & r0
            if (r8 == 0) goto L23b
            boolean r8 = r1 instanceof androidx.compose.ui.node.DelegatingNode
            if (r8 == 0) goto L23b
            r8 = r1
            androidx.compose.ui.node.DelegatingNode r8 = (androidx.compose.ui.node.DelegatingNode) r8
            androidx.compose.ui.Modifier$Node r8 = r8.getDelegate$ui_release()
            r9 = r4
        L20e:
            if (r8 == 0) goto L238
            int r10 = r8.getKindSet$ui_release()
            r10 = r10 & r0
            if (r10 == 0) goto L233
            int r9 = r9 + 1
            if (r9 != r6) goto L21d
            r1 = r8
            goto L233
        L21d:
            if (r2 != 0) goto L226
            androidx.compose.runtime.collection.MutableVector r2 = new androidx.compose.runtime.collection.MutableVector
            androidx.compose.ui.Modifier$Node[] r10 = new androidx.compose.ui.Modifier.Node[r3]
            r2.<init>(r10, r4)
        L226:
            if (r1 == 0) goto L22e
            if (r2 == 0) goto L22d
            r2.add(r1)
        L22d:
            r1 = r5
        L22e:
            if (r2 == 0) goto L233
            r2.add(r8)
        L233:
            androidx.compose.ui.Modifier$Node r8 = r8.getChild$ui_release()
            goto L20e
        L238:
            if (r9 != r6) goto L23b
            goto L1ec
        L23b:
            androidx.compose.ui.Modifier$Node r1 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r2)
            goto L1ec
        L240:
            if (r7 == 0) goto L263
            int r0 = r7.size()
            r1 = r4
        L247:
            if (r1 >= r0) goto L263
            java.lang.Object r2 = r7.get(r1)
            androidx.compose.ui.input.rotary.RotaryInputModifierNode r2 = (androidx.compose.ui.input.rotary.RotaryInputModifierNode) r2
            boolean r2 = r2.onRotaryScrollEvent(r15)
            if (r2 == 0) goto L256
            return r6
        L256:
            int r1 = r1 + 1
            goto L247
        L259:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = r1.toString()
            r15.<init>(r0)
            throw r15
        L263:
            return r4
        L264:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "Dispatching rotary event while focus system is invalidated."
            java.lang.String r0 = r0.toString()
            r15.<init>(r0)
            throw r15
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    /* renamed from: focusSearch-ULY8qGw */
    public java.lang.Boolean mo3531focusSearchULY8qGw(int r5, androidx.compose.ui.geometry.Rect r6, kotlin.jvm.functions.Function1<? super androidx.compose.ui.focus.FocusTargetNode, java.lang.Boolean> r7) {
            r4 = this;
            androidx.compose.ui.focus.FocusTargetNode r0 = r4.rootFocusNode
            androidx.compose.ui.focus.FocusTargetNode r0 = androidx.compose.ui.focus.FocusTraversalKt.findActiveFocusNode(r0)
            r1 = 0
            if (r0 == 0) goto L37
            kotlin.jvm.functions.Function0<androidx.compose.ui.unit.LayoutDirection> r2 = r4.onLayoutDirection
            java.lang.Object r2 = r2.invoke()
            androidx.compose.ui.unit.LayoutDirection r2 = (androidx.compose.ui.unit.LayoutDirection) r2
            androidx.compose.ui.focus.FocusRequester r2 = androidx.compose.ui.focus.FocusTraversalKt.m3551customFocusSearchOMvw8(r0, r5, r2)
            androidx.compose.ui.focus.FocusRequester$Companion r3 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r3 = r3.getCancel()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r3 == 0) goto L22
            return r1
        L22:
            androidx.compose.ui.focus.FocusRequester$Companion r1 = androidx.compose.ui.focus.FocusRequester.Companion
            androidx.compose.ui.focus.FocusRequester r1 = r1.getDefault()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 != 0) goto L38
            boolean r5 = r2.findFocusTargetNode$ui_release(r7)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            return r5
        L37:
            r0 = r1
        L38:
            androidx.compose.ui.focus.FocusTargetNode r1 = r4.rootFocusNode
            kotlin.jvm.functions.Function0<androidx.compose.ui.unit.LayoutDirection> r2 = r4.onLayoutDirection
            java.lang.Object r2 = r2.invoke()
            androidx.compose.ui.unit.LayoutDirection r2 = (androidx.compose.ui.unit.LayoutDirection) r2
            androidx.compose.ui.focus.FocusOwnerImpl$focusSearch$1 r3 = new androidx.compose.ui.focus.FocusOwnerImpl$focusSearch$1
            r3.<init>(r0, r4, r7)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            java.lang.Boolean r5 = androidx.compose.ui.focus.FocusTraversalKt.m3552focusSearch0X8WOeE(r1, r5, r2, r6, r3)
            return r5
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public androidx.compose.ui.geometry.Rect getFocusRect() {
            r1 = this;
            androidx.compose.ui.focus.FocusTargetNode r0 = r1.rootFocusNode
            androidx.compose.ui.focus.FocusTargetNode r0 = androidx.compose.ui.focus.FocusTraversalKt.findActiveFocusNode(r0)
            if (r0 == 0) goto Ld
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.focus.FocusTraversalKt.focusRect(r0)
            goto Le
        Ld:
            r0 = 0
        Le:
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public androidx.compose.ui.focus.FocusTransactionManager getFocusTransactionManager() {
            r1 = this;
            androidx.compose.ui.focus.FocusTransactionManager r0 = r1.focusTransactionManager
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public androidx.compose.ui.Modifier getModifier() {
            r1 = this;
            androidx.compose.ui.Modifier r0 = r1.modifier
            return r0
    }

    public final androidx.compose.ui.focus.FocusTargetNode getRootFocusNode$ui_release() {
            r1 = this;
            androidx.compose.ui.focus.FocusTargetNode r0 = r1.rootFocusNode
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public androidx.compose.ui.focus.FocusState getRootState() {
            r1 = this;
            androidx.compose.ui.focus.FocusTargetNode r0 = r1.rootFocusNode
            androidx.compose.ui.focus.FocusStateImpl r0 = r0.getFocusState()
            androidx.compose.ui.focus.FocusState r0 = (androidx.compose.ui.focus.FocusState) r0
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusManager
    /* renamed from: moveFocus-3ESFkO8 */
    public boolean mo3526moveFocus3ESFkO8(int r6) {
            r5 = this;
            kotlin.jvm.internal.Ref$ObjectRef r0 = new kotlin.jvm.internal.Ref$ObjectRef
            r0.<init>()
            r1 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            r0.element = r2
            kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> r2 = r5.onFocusRectInterop
            java.lang.Object r2 = r2.invoke()
            androidx.compose.ui.geometry.Rect r2 = (androidx.compose.ui.geometry.Rect) r2
            androidx.compose.ui.focus.FocusOwnerImpl$moveFocus$focusSearchSuccess$1 r3 = new androidx.compose.ui.focus.FocusOwnerImpl$moveFocus$focusSearchSuccess$1
            r3.<init>(r0, r6)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            java.lang.Boolean r2 = r5.mo3531focusSearchULY8qGw(r6, r2, r3)
            if (r2 == 0) goto L64
            T r3 = r0.element
            if (r3 != 0) goto L26
            goto L64
        L26:
            r3 = 1
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r4)
            if (r2 == 0) goto L3e
            T r0 = r0.element
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r3)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 == 0) goto L3e
            return r3
        L3e:
            boolean r0 = androidx.compose.ui.focus.FocusOwnerImplKt.m3537is1dFocusSearch3ESFkO8(r6)
            if (r0 == 0) goto L53
            boolean r0 = r5.mo3528clearFocusI7lrPNg(r1, r3, r1, r6)
            if (r0 == 0) goto L52
            r0 = 0
            boolean r6 = r5.mo3533takeFocusaToIllA(r6, r0)
            if (r6 == 0) goto L52
            r1 = r3
        L52:
            return r1
        L53:
            kotlin.jvm.functions.Function1<androidx.compose.ui.focus.FocusDirection, java.lang.Boolean> r0 = r5.onMoveFocusInterop
            androidx.compose.ui.focus.FocusDirection r6 = androidx.compose.ui.focus.FocusDirection.m3508boximpl(r6)
            java.lang.Object r6 = r0.invoke(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            return r6
        L64:
            return r1
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public void releaseFocus() {
            r3 = this;
            androidx.compose.ui.focus.FocusTransactionManager r0 = r3.getFocusTransactionManager()
            boolean r1 = androidx.compose.ui.focus.FocusTransactionManager.access$getOngoingTransaction$p(r0)
            r2 = 1
            if (r1 == 0) goto L11
            androidx.compose.ui.focus.FocusTargetNode r0 = r3.rootFocusNode
            androidx.compose.ui.focus.FocusTransactionsKt.clearFocus(r0, r2, r2)
            goto L1c
        L11:
            androidx.compose.ui.focus.FocusTransactionManager.access$beginTransaction(r0)     // Catch: java.lang.Throwable -> L1d
            androidx.compose.ui.focus.FocusTargetNode r1 = r3.rootFocusNode     // Catch: java.lang.Throwable -> L1d
            androidx.compose.ui.focus.FocusTransactionsKt.clearFocus(r1, r2, r2)     // Catch: java.lang.Throwable -> L1d
            androidx.compose.ui.focus.FocusTransactionManager.access$commitTransaction(r0)
        L1c:
            return
        L1d:
            r1 = move-exception
            androidx.compose.ui.focus.FocusTransactionManager.access$commitTransaction(r0)
            throw r1
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    /* renamed from: requestFocusForOwner-7o62pno */
    public boolean mo3532requestFocusForOwner7o62pno(androidx.compose.ui.focus.FocusDirection r2, androidx.compose.ui.geometry.Rect r3) {
            r1 = this;
            kotlin.jvm.functions.Function2<androidx.compose.ui.focus.FocusDirection, androidx.compose.ui.geometry.Rect, java.lang.Boolean> r0 = r1.onRequestFocusForOwner
            java.lang.Object r2 = r0.invoke(r2, r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            return r2
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public void scheduleInvalidation(androidx.compose.ui.focus.FocusEventModifierNode r2) {
            r1 = this;
            androidx.compose.ui.focus.FocusInvalidationManager r0 = r1.focusInvalidationManager
            r0.scheduleInvalidation(r2)
            return
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public void scheduleInvalidation(androidx.compose.ui.focus.FocusPropertiesModifierNode r2) {
            r1 = this;
            androidx.compose.ui.focus.FocusInvalidationManager r0 = r1.focusInvalidationManager
            r0.scheduleInvalidation(r2)
            return
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public void scheduleInvalidation(androidx.compose.ui.focus.FocusTargetNode r2) {
            r1 = this;
            androidx.compose.ui.focus.FocusInvalidationManager r0 = r1.focusInvalidationManager
            r0.scheduleInvalidation(r2)
            return
    }

    public final void setRootFocusNode$ui_release(androidx.compose.ui.focus.FocusTargetNode r1) {
            r0 = this;
            r0.rootFocusNode = r1
            return
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    /* renamed from: takeFocus-aToIllA */
    public boolean mo3533takeFocusaToIllA(int r2, androidx.compose.ui.geometry.Rect r3) {
            r1 = this;
            androidx.compose.ui.focus.FocusOwnerImpl$takeFocus$1 r0 = new androidx.compose.ui.focus.FocusOwnerImpl$takeFocus$1
            r0.<init>(r2)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            java.lang.Boolean r2 = r1.mo3531focusSearchULY8qGw(r2, r3, r0)
            if (r2 == 0) goto L12
            boolean r2 = r2.booleanValue()
            goto L13
        L12:
            r2 = 0
        L13:
            return r2
    }
}
