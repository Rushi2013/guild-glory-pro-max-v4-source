package androidx.compose.ui.node;
/* compiled from: BackwardsCompatNode.kt */
@kotlin.Metadata(d1 = {"\u0000\u0082\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000fB\r\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\u0010\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>H\u0016J\u0010\u0010?\u001a\u00020<2\u0006\u0010@\u001a\u00020\u001eH\u0002J\b\u0010A\u001a\u00020\u001eH\u0016J\b\u0010B\u001a\u00020<H\u0016J\b\u0010C\u001a\u00020<H\u0016J\b\u0010D\u001a\u00020<H\u0016J\r\u0010E\u001a\u00020<H\u0000¢\u0006\u0002\bFJ\u0010\u0010G\u001a\u00020<2\u0006\u0010H\u001a\u00020IH\u0016J\u0010\u0010J\u001a\u00020<2\u0006\u0010K\u001a\u00020\"H\u0016J\b\u0010L\u001a\u00020<H\u0016J\u0010\u0010M\u001a\u00020<2\u0006\u0010K\u001a\u00020\"H\u0016J*\u0010N\u001a\u00020<2\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020TH\u0016ø\u0001\u0000¢\u0006\u0004\bU\u0010VJ\u001a\u0010W\u001a\u00020<2\u0006\u00103\u001a\u00020TH\u0016ø\u0001\u0000¢\u0006\u0004\bX\u0010YJ\b\u0010Z\u001a\u00020\u001eH\u0016J\b\u0010[\u001a\u00020\\H\u0016J\b\u0010]\u001a\u00020<H\u0002J\b\u0010^\u001a\u00020<H\u0002J\u0006\u0010_\u001a\u00020<J\u0014\u0010`\u001a\u00020<2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030aH\u0002J\f\u0010b\u001a\u00020<*\u00020cH\u0016J\f\u0010d\u001a\u00020<*\u00020eH\u0016J\u001c\u0010f\u001a\u00020g*\u00020h2\u0006\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020gH\u0016J\u001c\u0010l\u001a\u00020g*\u00020h2\u0006\u0010i\u001a\u00020j2\u0006\u0010m\u001a\u00020gH\u0016J&\u0010n\u001a\u00020o*\u00020p2\u0006\u0010i\u001a\u00020q2\u0006\u0010r\u001a\u00020sH\u0016ø\u0001\u0000¢\u0006\u0004\bt\u0010uJ\u001c\u0010v\u001a\u00020g*\u00020h2\u0006\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020gH\u0016J\u001c\u0010w\u001a\u00020g*\u00020h2\u0006\u0010i\u001a\u00020j2\u0006\u0010m\u001a\u00020gH\u0016J\u0018\u0010x\u001a\u0004\u0018\u00010y*\u00020\u00162\b\u0010z\u001a\u0004\u0018\u00010yH\u0016R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u0012R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020(8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R2\u0010+\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030-0,j\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030-`.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00103\u001a\u0002048VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b5\u00106R$\u00107\u001a\u0002H8\"\u0004\b\u0000\u00108*\b\u0012\u0004\u0012\u0002H80-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006{"}, d2 = {"Landroidx/compose/ui/node/BackwardsCompatNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/modifier/ModifierLocalReadScope;", "Landroidx/compose/ui/node/ParentDataModifierNode;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "Landroidx/compose/ui/focus/FocusRequesterModifierNode;", "Landroidx/compose/ui/node/OwnerScope;", "Landroidx/compose/ui/draw/BuildDrawCacheParams;", "Landroidx/compose/ui/Modifier$Node;", "element", "Landroidx/compose/ui/Modifier$Element;", "(Landroidx/compose/ui/Modifier$Element;)V", "_providedValues", "Landroidx/compose/ui/modifier/BackwardsCompatLocalMap;", "density", "Landroidx/compose/ui/unit/Density;", "getDensity", "()Landroidx/compose/ui/unit/Density;", "value", "getElement", "()Landroidx/compose/ui/Modifier$Element;", "setElement", "invalidateCache", "", "isValidOwnerScope", "()Z", "lastOnPlacedCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "providedValues", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "getProvidedValues", "()Landroidx/compose/ui/modifier/ModifierLocalMap;", "readValues", "Ljava/util/HashSet;", "Landroidx/compose/ui/modifier/ModifierLocal;", "Lkotlin/collections/HashSet;", "getReadValues", "()Ljava/util/HashSet;", "setReadValues", "(Ljava/util/HashSet;)V", "size", "Landroidx/compose/ui/geometry/Size;", "getSize-NH-jbRc", "()J", "current", "T", "getCurrent", "(Landroidx/compose/ui/modifier/ModifierLocal;)Ljava/lang/Object;", "applyFocusProperties", "", "focusProperties", "Landroidx/compose/ui/focus/FocusProperties;", "initializeModifier", "duringAttach", "interceptOutOfBoundsChildEvents", "onAttach", "onCancelPointerInput", "onDetach", "onDrawCacheReadsChanged", "onDrawCacheReadsChanged$ui_release", "onFocusEvent", "focusState", "Landroidx/compose/ui/focus/FocusState;", "onGloballyPositioned", "coordinates", "onMeasureResultChanged", "onPlaced", "onPointerEvent", "pointerEvent", "Landroidx/compose/ui/input/pointer/PointerEvent;", "pass", "Landroidx/compose/ui/input/pointer/PointerEventPass;", "bounds", "Landroidx/compose/ui/unit/IntSize;", "onPointerEvent-H0pRuoY", "(Landroidx/compose/ui/input/pointer/PointerEvent;Landroidx/compose/ui/input/pointer/PointerEventPass;J)V", "onRemeasured", "onRemeasured-ozmzZPI", "(J)V", "sharePointerInputWithSiblings", "toString", "", "unInitializeModifier", "updateDrawCache", "updateModifierLocalConsumer", "updateModifierLocalProvider", "Landroidx/compose/ui/modifier/ModifierLocalProvider;", "applySemantics", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "draw", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "modifyParentData", "", "parentData", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BackwardsCompatNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutModifierNode, androidx.compose.ui.node.DrawModifierNode, androidx.compose.ui.node.SemanticsModifierNode, androidx.compose.ui.node.PointerInputModifierNode, androidx.compose.ui.modifier.ModifierLocalModifierNode, androidx.compose.ui.modifier.ModifierLocalReadScope, androidx.compose.ui.node.ParentDataModifierNode, androidx.compose.ui.node.LayoutAwareModifierNode, androidx.compose.ui.node.GlobalPositionAwareModifierNode, androidx.compose.ui.focus.FocusEventModifierNode, androidx.compose.ui.focus.FocusPropertiesModifierNode, androidx.compose.ui.focus.FocusRequesterModifierNode, androidx.compose.ui.node.OwnerScope, androidx.compose.ui.draw.BuildDrawCacheParams {
    public static final int $stable = 8;
    private androidx.compose.ui.modifier.BackwardsCompatLocalMap _providedValues;
    private androidx.compose.ui.Modifier.Element element;
    private boolean invalidateCache;
    private androidx.compose.ui.layout.LayoutCoordinates lastOnPlacedCoordinates;
    private java.util.HashSet<androidx.compose.ui.modifier.ModifierLocal<?>> readValues;

    static {
            return
    }

    public BackwardsCompatNode(androidx.compose.ui.Modifier.Element r2) {
            r1 = this;
            r1.<init>()
            int r0 = androidx.compose.ui.node.NodeKindKt.calculateNodeKindSetFrom(r2)
            r1.setKindSet$ui_release(r0)
            r1.element = r2
            r2 = 1
            r1.invalidateCache = r2
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            r1.readValues = r2
            return
    }

    public static final /* synthetic */ androidx.compose.ui.layout.LayoutCoordinates access$getLastOnPlacedCoordinates$p(androidx.compose.ui.node.BackwardsCompatNode r0) {
            androidx.compose.ui.layout.LayoutCoordinates r0 = r0.lastOnPlacedCoordinates
            return r0
    }

    private final void initializeModifier(boolean r6) {
            r5 = this;
            boolean r0 = r5.isAttached()
            if (r0 != 0) goto Lb
            java.lang.String r0 = "initializeModifier called on unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lb:
            androidx.compose.ui.Modifier$Element r0 = r5.element
            r1 = r5
            androidx.compose.ui.Modifier$Node r1 = (androidx.compose.ui.Modifier.Node) r1
            r2 = 32
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            int r3 = r1.getKindSet$ui_release()
            r2 = r2 & r3
            if (r2 == 0) goto L35
            boolean r2 = r0 instanceof androidx.compose.ui.modifier.ModifierLocalConsumer
            if (r2 == 0) goto L2b
            androidx.compose.ui.node.BackwardsCompatNode$initializeModifier$2 r2 = new androidx.compose.ui.node.BackwardsCompatNode$initializeModifier$2
            r2.<init>(r5)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            r5.sideEffect(r2)
        L2b:
            boolean r2 = r0 instanceof androidx.compose.ui.modifier.ModifierLocalProvider
            if (r2 == 0) goto L35
            r2 = r0
            androidx.compose.ui.modifier.ModifierLocalProvider r2 = (androidx.compose.ui.modifier.ModifierLocalProvider) r2
            r5.updateModifierLocalProvider(r2)
        L35:
            r2 = 4
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            int r3 = r1.getKindSet$ui_release()
            r2 = r2 & r3
            if (r2 == 0) goto L50
            boolean r2 = r0 instanceof androidx.compose.ui.draw.DrawCacheModifier
            if (r2 == 0) goto L48
            r2 = 1
            r5.invalidateCache = r2
        L48:
            if (r6 != 0) goto L50
            r2 = r5
            androidx.compose.ui.node.LayoutModifierNode r2 = (androidx.compose.ui.node.LayoutModifierNode) r2
            androidx.compose.ui.node.LayoutModifierNodeKt.invalidateLayer(r2)
        L50:
            r2 = 2
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            int r3 = r1.getKindSet$ui_release()
            r2 = r2 & r3
            if (r2 == 0) goto L87
            boolean r2 = androidx.compose.ui.node.BackwardsCompatNodeKt.access$isChainUpdate(r5)
            if (r2 == 0) goto L75
            androidx.compose.ui.node.NodeCoordinator r2 = r5.getCoordinator$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r3 = r2
            androidx.compose.ui.node.LayoutModifierNodeCoordinator r3 = (androidx.compose.ui.node.LayoutModifierNodeCoordinator) r3
            r4 = r5
            androidx.compose.ui.node.LayoutModifierNode r4 = (androidx.compose.ui.node.LayoutModifierNode) r4
            r3.setLayoutModifierNode$ui_release(r4)
            r2.onLayoutModifierNodeChanged()
        L75:
            if (r6 != 0) goto L87
            r6 = r5
            androidx.compose.ui.node.LayoutModifierNode r6 = (androidx.compose.ui.node.LayoutModifierNode) r6
            androidx.compose.ui.node.LayoutModifierNodeKt.invalidateLayer(r6)
            r6 = r5
            androidx.compose.ui.node.DelegatableNode r6 = (androidx.compose.ui.node.DelegatableNode) r6
            androidx.compose.ui.node.LayoutNode r6 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r6)
            r6.invalidateMeasurements$ui_release()
        L87:
            boolean r6 = r0 instanceof androidx.compose.ui.layout.RemeasurementModifier
            if (r6 == 0) goto L9a
            r6 = r0
            androidx.compose.ui.layout.RemeasurementModifier r6 = (androidx.compose.ui.layout.RemeasurementModifier) r6
            r2 = r5
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            androidx.compose.ui.node.LayoutNode r2 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r2)
            androidx.compose.ui.layout.Remeasurement r2 = (androidx.compose.ui.layout.Remeasurement) r2
            r6.onRemeasurementAvailable(r2)
        L9a:
            r6 = 128(0x80, float:1.8E-43)
            int r6 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r6)
            int r2 = r1.getKindSet$ui_release()
            r6 = r6 & r2
            if (r6 == 0) goto Ld9
            boolean r6 = r0 instanceof androidx.compose.ui.layout.OnRemeasuredModifier
            if (r6 == 0) goto Lbb
            boolean r6 = androidx.compose.ui.node.BackwardsCompatNodeKt.access$isChainUpdate(r5)
            if (r6 == 0) goto Lbb
            r6 = r5
            androidx.compose.ui.node.DelegatableNode r6 = (androidx.compose.ui.node.DelegatableNode) r6
            androidx.compose.ui.node.LayoutNode r6 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r6)
            r6.invalidateMeasurements$ui_release()
        Lbb:
            boolean r6 = r0 instanceof androidx.compose.ui.layout.OnPlacedModifier
            if (r6 == 0) goto Ld9
            r6 = 0
            r5.lastOnPlacedCoordinates = r6
            boolean r6 = androidx.compose.ui.node.BackwardsCompatNodeKt.access$isChainUpdate(r5)
            if (r6 == 0) goto Ld9
            r6 = r5
            androidx.compose.ui.node.DelegatableNode r6 = (androidx.compose.ui.node.DelegatableNode) r6
            androidx.compose.ui.node.Owner r6 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r6)
            androidx.compose.ui.node.BackwardsCompatNode$initializeModifier$3 r2 = new androidx.compose.ui.node.BackwardsCompatNode$initializeModifier$3
            r2.<init>(r5)
            androidx.compose.ui.node.Owner$OnLayoutCompletedListener r2 = (androidx.compose.ui.node.Owner.OnLayoutCompletedListener) r2
            r6.registerOnLayoutCompletedListener(r2)
        Ld9:
            r6 = 256(0x100, float:3.59E-43)
            int r6 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r6)
            int r2 = r1.getKindSet$ui_release()
            r6 = r6 & r2
            if (r6 == 0) goto Lfa
            boolean r6 = r0 instanceof androidx.compose.ui.layout.OnGloballyPositionedModifier
            if (r6 == 0) goto Lfa
            boolean r6 = androidx.compose.ui.node.BackwardsCompatNodeKt.access$isChainUpdate(r5)
            if (r6 == 0) goto Lfa
            r6 = r5
            androidx.compose.ui.node.DelegatableNode r6 = (androidx.compose.ui.node.DelegatableNode) r6
            androidx.compose.ui.node.LayoutNode r6 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r6)
            r6.invalidateMeasurements$ui_release()
        Lfa:
            boolean r6 = r0 instanceof androidx.compose.ui.focus.FocusRequesterModifier
            if (r6 == 0) goto L10c
            r6 = r0
            androidx.compose.ui.focus.FocusRequesterModifier r6 = (androidx.compose.ui.focus.FocusRequesterModifier) r6
            androidx.compose.ui.focus.FocusRequester r6 = r6.getFocusRequester()
            androidx.compose.runtime.collection.MutableVector r6 = r6.getFocusRequesterNodes$ui_release()
            r6.add(r5)
        L10c:
            r6 = 16
            int r6 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r6)
            int r2 = r1.getKindSet$ui_release()
            r6 = r6 & r2
            if (r6 == 0) goto L12c
            boolean r6 = r0 instanceof androidx.compose.ui.input.pointer.PointerInputModifier
            if (r6 == 0) goto L12c
            androidx.compose.ui.input.pointer.PointerInputModifier r0 = (androidx.compose.ui.input.pointer.PointerInputModifier) r0
            androidx.compose.ui.input.pointer.PointerInputFilter r6 = r0.getPointerInputFilter()
            androidx.compose.ui.node.NodeCoordinator r0 = r5.getCoordinator$ui_release()
            androidx.compose.ui.layout.LayoutCoordinates r0 = (androidx.compose.ui.layout.LayoutCoordinates) r0
            r6.setLayoutCoordinates$ui_release(r0)
        L12c:
            r6 = 8
            int r6 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r6)
            int r0 = r1.getKindSet$ui_release()
            r6 = r6 & r0
            if (r6 == 0) goto L143
            r6 = r5
            androidx.compose.ui.node.DelegatableNode r6 = (androidx.compose.ui.node.DelegatableNode) r6
            androidx.compose.ui.node.Owner r6 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r6)
            r6.onSemanticsChange()
        L143:
            return
    }

    private final void unInitializeModifier() {
            r4 = this;
            boolean r0 = r4.isAttached()
            if (r0 != 0) goto Lc
            java.lang.String r0 = "unInitializeModifier called on unattached node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r0)
        Lc:
            androidx.compose.ui.Modifier$Element r0 = r4.element
            r1 = r4
            androidx.compose.ui.Modifier$Node r1 = (androidx.compose.ui.Modifier.Node) r1
            r2 = 32
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            int r3 = r1.getKindSet$ui_release()
            r2 = r2 & r3
            if (r2 == 0) goto L49
            boolean r2 = r0 instanceof androidx.compose.ui.modifier.ModifierLocalProvider
            if (r2 == 0) goto L39
            r2 = r4
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            androidx.compose.ui.node.Owner r2 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r2)
            androidx.compose.ui.modifier.ModifierLocalManager r2 = r2.getModifierLocalManager()
            r3 = r0
            androidx.compose.ui.modifier.ModifierLocalProvider r3 = (androidx.compose.ui.modifier.ModifierLocalProvider) r3
            androidx.compose.ui.modifier.ProvidableModifierLocal r3 = r3.getKey()
            androidx.compose.ui.modifier.ModifierLocal r3 = (androidx.compose.ui.modifier.ModifierLocal) r3
            r2.removedProvider(r4, r3)
        L39:
            boolean r2 = r0 instanceof androidx.compose.ui.modifier.ModifierLocalConsumer
            if (r2 == 0) goto L49
            r2 = r0
            androidx.compose.ui.modifier.ModifierLocalConsumer r2 = (androidx.compose.ui.modifier.ModifierLocalConsumer) r2
            androidx.compose.ui.node.BackwardsCompatNodeKt$DetachedModifierLocalReadScope$1 r3 = androidx.compose.ui.node.BackwardsCompatNodeKt.access$getDetachedModifierLocalReadScope$p()
            androidx.compose.ui.modifier.ModifierLocalReadScope r3 = (androidx.compose.ui.modifier.ModifierLocalReadScope) r3
            r2.onModifierLocalsUpdated(r3)
        L49:
            r2 = 8
            int r2 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r2)
            int r1 = r1.getKindSet$ui_release()
            r1 = r1 & r2
            if (r1 == 0) goto L60
            r1 = r4
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.node.Owner r1 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r1)
            r1.onSemanticsChange()
        L60:
            boolean r1 = r0 instanceof androidx.compose.ui.focus.FocusRequesterModifier
            if (r1 == 0) goto L71
            androidx.compose.ui.focus.FocusRequesterModifier r0 = (androidx.compose.ui.focus.FocusRequesterModifier) r0
            androidx.compose.ui.focus.FocusRequester r0 = r0.getFocusRequester()
            androidx.compose.runtime.collection.MutableVector r0 = r0.getFocusRequesterNodes$ui_release()
            r0.remove(r4)
        L71:
            return
    }

    private final void updateDrawCache() {
            r5 = this;
            androidx.compose.ui.Modifier$Element r0 = r5.element
            boolean r1 = r0 instanceof androidx.compose.ui.draw.DrawCacheModifier
            if (r1 == 0) goto L22
            r1 = r5
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.node.Owner r1 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r1)
            androidx.compose.ui.node.OwnerSnapshotObserver r1 = r1.getSnapshotObserver()
            r2 = r5
            androidx.compose.ui.node.OwnerScope r2 = (androidx.compose.ui.node.OwnerScope) r2
            kotlin.jvm.functions.Function1 r3 = androidx.compose.ui.node.BackwardsCompatNodeKt.access$getOnDrawCacheReadsChanged$p()
            androidx.compose.ui.node.BackwardsCompatNode$updateDrawCache$1 r4 = new androidx.compose.ui.node.BackwardsCompatNode$updateDrawCache$1
            r4.<init>(r0, r5)
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r1.observeReads$ui_release(r2, r3, r4)
        L22:
            r0 = 0
            r5.invalidateCache = r0
            return
    }

    private final void updateModifierLocalProvider(androidx.compose.ui.modifier.ModifierLocalProvider<?> r3) {
            r2 = this;
            androidx.compose.ui.modifier.BackwardsCompatLocalMap r0 = r2._providedValues
            if (r0 == 0) goto L28
            androidx.compose.ui.modifier.ProvidableModifierLocal r1 = r3.getKey()
            androidx.compose.ui.modifier.ModifierLocal r1 = (androidx.compose.ui.modifier.ModifierLocal) r1
            boolean r1 = r0.contains$ui_release(r1)
            if (r1 == 0) goto L28
            r0.setElement(r3)
            r0 = r2
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r0)
            androidx.compose.ui.modifier.ModifierLocalManager r0 = r0.getModifierLocalManager()
            androidx.compose.ui.modifier.ProvidableModifierLocal r3 = r3.getKey()
            androidx.compose.ui.modifier.ModifierLocal r3 = (androidx.compose.ui.modifier.ModifierLocal) r3
            r0.updatedProvider(r2, r3)
            goto L49
        L28:
            androidx.compose.ui.modifier.BackwardsCompatLocalMap r0 = new androidx.compose.ui.modifier.BackwardsCompatLocalMap
            r0.<init>(r3)
            r2._providedValues = r0
            boolean r0 = androidx.compose.ui.node.BackwardsCompatNodeKt.access$isChainUpdate(r2)
            if (r0 == 0) goto L49
            r0 = r2
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r0)
            androidx.compose.ui.modifier.ModifierLocalManager r0 = r0.getModifierLocalManager()
            androidx.compose.ui.modifier.ProvidableModifierLocal r3 = r3.getKey()
            androidx.compose.ui.modifier.ModifierLocal r3 = (androidx.compose.ui.modifier.ModifierLocal) r3
            r0.insertedProvider(r2, r3)
        L49:
            return
    }

    @Override // androidx.compose.ui.focus.FocusPropertiesModifierNode
    public void applyFocusProperties(androidx.compose.ui.focus.FocusProperties r3) {
            r2 = this;
            androidx.compose.ui.Modifier$Element r0 = r2.element
            boolean r1 = r0 instanceof androidx.compose.ui.focus.FocusOrderModifier
            if (r1 != 0) goto Lb
            java.lang.String r1 = "applyFocusProperties called on wrong node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r1)
        Lb:
            androidx.compose.ui.focus.FocusOrderModifier r0 = (androidx.compose.ui.focus.FocusOrderModifier) r0
            androidx.compose.ui.focus.FocusOrder r1 = new androidx.compose.ui.focus.FocusOrder
            r1.<init>(r3)
            r0.populateFocusOrder(r1)
            return
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(androidx.compose.ui.semantics.SemanticsPropertyReceiver r3) {
            r2 = this;
            androidx.compose.ui.Modifier$Element r0 = r2.element
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.ui.semantics.SemanticsModifier r0 = (androidx.compose.ui.semantics.SemanticsModifier) r0
            androidx.compose.ui.semantics.SemanticsConfiguration r0 = r0.getSemanticsConfiguration()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r1)
            androidx.compose.ui.semantics.SemanticsConfiguration r3 = (androidx.compose.ui.semantics.SemanticsConfiguration) r3
            r3.collapsePeer$ui_release(r0)
            return
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r4) {
            r3 = this;
            androidx.compose.ui.Modifier$Element r0 = r3.element
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            r1 = r0
            androidx.compose.ui.draw.DrawModifier r1 = (androidx.compose.ui.draw.DrawModifier) r1
            boolean r2 = r3.invalidateCache
            if (r2 == 0) goto L15
            boolean r0 = r0 instanceof androidx.compose.ui.draw.DrawCacheModifier
            if (r0 == 0) goto L15
            r3.updateDrawCache()
        L15:
            r1.draw(r4)
            return
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode, androidx.compose.ui.modifier.ModifierLocalReadScope
    public <T> T getCurrent(androidx.compose.ui.modifier.ModifierLocal<T> r12) {
            r11 = this;
            java.util.HashSet<androidx.compose.ui.modifier.ModifierLocal<?>> r0 = r11.readValues
            r0.add(r12)
            r0 = r11
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r1 = 32
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            androidx.compose.ui.Modifier$Node r2 = r0.getNode()
            boolean r2 = r2.isAttached()
            if (r2 == 0) goto Lc8
            androidx.compose.ui.Modifier$Node r2 = r0.getNode()
            androidx.compose.ui.Modifier$Node r2 = r2.getParent$ui_release()
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
        L24:
            if (r0 == 0) goto Lbf
            androidx.compose.ui.node.NodeChain r3 = r0.getNodes$ui_release()
            androidx.compose.ui.Modifier$Node r3 = r3.getHead$ui_release()
            int r3 = r3.getAggregateChildKindSet$ui_release()
            r3 = r3 & r1
            r4 = 0
            if (r3 == 0) goto Laa
        L36:
            if (r2 == 0) goto Laa
            int r3 = r2.getKindSet$ui_release()
            r3 = r3 & r1
            if (r3 == 0) goto La5
            r3 = r2
            r5 = r4
        L41:
            if (r3 == 0) goto La5
            boolean r6 = r3 instanceof androidx.compose.ui.modifier.ModifierLocalModifierNode
            if (r6 == 0) goto L5c
            androidx.compose.ui.modifier.ModifierLocalModifierNode r3 = (androidx.compose.ui.modifier.ModifierLocalModifierNode) r3
            androidx.compose.ui.modifier.ModifierLocalMap r6 = r3.getProvidedValues()
            boolean r6 = r6.contains$ui_release(r12)
            if (r6 == 0) goto La0
            androidx.compose.ui.modifier.ModifierLocalMap r0 = r3.getProvidedValues()
            java.lang.Object r12 = r0.get$ui_release(r12)
            return r12
        L5c:
            int r6 = r3.getKindSet$ui_release()
            r6 = r6 & r1
            if (r6 == 0) goto La0
            boolean r6 = r3 instanceof androidx.compose.ui.node.DelegatingNode
            if (r6 == 0) goto La0
            r6 = r3
            androidx.compose.ui.node.DelegatingNode r6 = (androidx.compose.ui.node.DelegatingNode) r6
            androidx.compose.ui.Modifier$Node r6 = r6.getDelegate$ui_release()
            r7 = 0
            r8 = r7
        L70:
            r9 = 1
            if (r6 == 0) goto L9d
            int r10 = r6.getKindSet$ui_release()
            r10 = r10 & r1
            if (r10 == 0) goto L98
            int r8 = r8 + 1
            if (r8 != r9) goto L80
            r3 = r6
            goto L98
        L80:
            if (r5 != 0) goto L8b
            androidx.compose.runtime.collection.MutableVector r5 = new androidx.compose.runtime.collection.MutableVector
            r9 = 16
            androidx.compose.ui.Modifier$Node[] r9 = new androidx.compose.ui.Modifier.Node[r9]
            r5.<init>(r9, r7)
        L8b:
            if (r3 == 0) goto L93
            if (r5 == 0) goto L92
            r5.add(r3)
        L92:
            r3 = r4
        L93:
            if (r5 == 0) goto L98
            r5.add(r6)
        L98:
            androidx.compose.ui.Modifier$Node r6 = r6.getChild$ui_release()
            goto L70
        L9d:
            if (r8 != r9) goto La0
            goto L41
        La0:
            androidx.compose.ui.Modifier$Node r3 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r5)
            goto L41
        La5:
            androidx.compose.ui.Modifier$Node r2 = r2.getParent$ui_release()
            goto L36
        Laa:
            androidx.compose.ui.node.LayoutNode r0 = r0.getParent$ui_release()
            if (r0 == 0) goto Lbc
            androidx.compose.ui.node.NodeChain r2 = r0.getNodes$ui_release()
            if (r2 == 0) goto Lbc
            androidx.compose.ui.Modifier$Node r2 = r2.getTail$ui_release()
            goto L24
        Lbc:
            r2 = r4
            goto L24
        Lbf:
            kotlin.jvm.functions.Function0 r12 = r12.getDefaultFactory$ui_release()
            java.lang.Object r12 = r12.invoke()
            return r12
        Lc8:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitAncestors called on an unattached node"
            java.lang.String r0 = r0.toString()
            r12.<init>(r0)
            throw r12
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public androidx.compose.ui.unit.Density getDensity() {
            r1 = this;
            r0 = r1
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
            androidx.compose.ui.unit.Density r0 = r0.getDensity()
            return r0
    }

    public final androidx.compose.ui.Modifier.Element getElement() {
            r1 = this;
            androidx.compose.ui.Modifier$Element r0 = r1.element
            return r0
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    public androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
            r1 = this;
            r0 = r1
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.LayoutNode r0 = androidx.compose.ui.node.DelegatableNodeKt.requireLayoutNode(r0)
            androidx.compose.ui.unit.LayoutDirection r0 = r0.getLayoutDirection()
            return r0
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    public androidx.compose.ui.modifier.ModifierLocalMap getProvidedValues() {
            r1 = this;
            androidx.compose.ui.modifier.BackwardsCompatLocalMap r0 = r1._providedValues
            if (r0 == 0) goto L7
            androidx.compose.ui.modifier.ModifierLocalMap r0 = (androidx.compose.ui.modifier.ModifierLocalMap) r0
            goto Lb
        L7:
            androidx.compose.ui.modifier.ModifierLocalMap r0 = androidx.compose.ui.modifier.ModifierLocalModifierNodeKt.modifierLocalMapOf()
        Lb:
            return r0
    }

    public final java.util.HashSet<androidx.compose.ui.modifier.ModifierLocal<?>> getReadValues() {
            r1 = this;
            java.util.HashSet<androidx.compose.ui.modifier.ModifierLocal<?>> r0 = r1.readValues
            return r0
    }

    @Override // androidx.compose.ui.draw.BuildDrawCacheParams
    /* renamed from: getSize-NH-jbRc */
    public long mo3487getSizeNHjbRc() {
            r2 = this;
            r0 = r2
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r1 = 128(0x80, float:1.8E-43)
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            androidx.compose.ui.node.NodeCoordinator r0 = androidx.compose.ui.node.DelegatableNodeKt.m5297requireCoordinator64DMado(r0, r1)
            long r0 = r0.mo5183getSizeYbymL2g()
            long r0 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r0)
            return r0
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public boolean interceptOutOfBoundsChildEvents() {
            r2 = this;
            androidx.compose.ui.Modifier$Element r0 = r2.element
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.ui.input.pointer.PointerInputModifier r0 = (androidx.compose.ui.input.pointer.PointerInputModifier) r0
            androidx.compose.ui.input.pointer.PointerInputFilter r0 = r0.getPointerInputFilter()
            boolean r0 = r0.getInterceptOutOfBoundsChildEvents()
            return r0
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public boolean isValidOwnerScope() {
            r1 = this;
            boolean r0 = r1.isAttached()
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r3, androidx.compose.ui.layout.IntrinsicMeasurable r4, int r5) {
            r2 = this;
            androidx.compose.ui.Modifier$Element r0 = r2.element
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.ui.layout.LayoutModifier r0 = (androidx.compose.ui.layout.LayoutModifier) r0
            int r3 = r0.maxIntrinsicHeight(r3, r4, r5)
            return r3
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r3, androidx.compose.ui.layout.IntrinsicMeasurable r4, int r5) {
            r2 = this;
            androidx.compose.ui.Modifier$Element r0 = r2.element
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.ui.layout.LayoutModifier r0 = (androidx.compose.ui.layout.LayoutModifier) r0
            int r3 = r0.maxIntrinsicWidth(r3, r4, r5)
            return r3
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r3, androidx.compose.ui.layout.Measurable r4, long r5) {
            r2 = this;
            androidx.compose.ui.Modifier$Element r0 = r2.element
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.ui.layout.LayoutModifier r0 = (androidx.compose.ui.layout.LayoutModifier) r0
            androidx.compose.ui.layout.MeasureResult r3 = r0.mo64measure3p2s80s(r3, r4, r5)
            return r3
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r3, androidx.compose.ui.layout.IntrinsicMeasurable r4, int r5) {
            r2 = this;
            androidx.compose.ui.Modifier$Element r0 = r2.element
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.ui.layout.LayoutModifier r0 = (androidx.compose.ui.layout.LayoutModifier) r0
            int r3 = r0.minIntrinsicHeight(r3, r4, r5)
            return r3
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r3, androidx.compose.ui.layout.IntrinsicMeasurable r4, int r5) {
            r2 = this;
            androidx.compose.ui.Modifier$Element r0 = r2.element
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.ui.layout.LayoutModifier r0 = (androidx.compose.ui.layout.LayoutModifier) r0
            int r3 = r0.minIntrinsicWidth(r3, r4, r5)
            return r3
    }

    @Override // androidx.compose.ui.node.ParentDataModifierNode
    public java.lang.Object modifyParentData(androidx.compose.ui.unit.Density r3, java.lang.Object r4) {
            r2 = this;
            androidx.compose.ui.Modifier$Element r0 = r2.element
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.ui.layout.ParentDataModifier r0 = (androidx.compose.ui.layout.ParentDataModifier) r0
            java.lang.Object r3 = r0.modifyParentData(r3, r4)
            return r3
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r1 = this;
            r0 = 1
            r1.initializeModifier(r0)
            return
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public void onCancelPointerInput() {
            r2 = this;
            androidx.compose.ui.Modifier$Element r0 = r2.element
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.ui.input.pointer.PointerInputModifier r0 = (androidx.compose.ui.input.pointer.PointerInputModifier) r0
            androidx.compose.ui.input.pointer.PointerInputFilter r0 = r0.getPointerInputFilter()
            r0.onCancel()
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r0 = this;
            r0.unInitializeModifier()
            return
    }

    public final void onDrawCacheReadsChanged$ui_release() {
            r1 = this;
            r0 = 1
            r1.invalidateCache = r0
            r0 = r1
            androidx.compose.ui.node.DrawModifierNode r0 = (androidx.compose.ui.node.DrawModifierNode) r0
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r0)
            return
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public void onFocusEvent(androidx.compose.ui.focus.FocusState r3) {
            r2 = this;
            androidx.compose.ui.Modifier$Element r0 = r2.element
            boolean r1 = r0 instanceof androidx.compose.ui.focus.FocusEventModifier
            if (r1 != 0) goto Lb
            java.lang.String r1 = "onFocusEvent called on wrong node"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateException(r1)
        Lb:
            androidx.compose.ui.focus.FocusEventModifier r0 = (androidx.compose.ui.focus.FocusEventModifier) r0
            r0.onFocusEvent(r3)
            return
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public void onGloballyPositioned(androidx.compose.ui.layout.LayoutCoordinates r3) {
            r2 = this;
            androidx.compose.ui.Modifier$Element r0 = r2.element
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.ui.layout.OnGloballyPositionedModifier r0 = (androidx.compose.ui.layout.OnGloballyPositionedModifier) r0
            r0.onGloballyPositioned(r3)
            return
    }

    @Override // androidx.compose.ui.node.DrawModifierNode
    public void onMeasureResultChanged() {
            r1 = this;
            r0 = 1
            r1.invalidateCache = r0
            r0 = r1
            androidx.compose.ui.node.DrawModifierNode r0 = (androidx.compose.ui.node.DrawModifierNode) r0
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r0)
            return
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    public void onPlaced(androidx.compose.ui.layout.LayoutCoordinates r3) {
            r2 = this;
            r2.lastOnPlacedCoordinates = r3
            androidx.compose.ui.Modifier$Element r0 = r2.element
            boolean r1 = r0 instanceof androidx.compose.ui.layout.OnPlacedModifier
            if (r1 == 0) goto Ld
            androidx.compose.ui.layout.OnPlacedModifier r0 = (androidx.compose.ui.layout.OnPlacedModifier) r0
            r0.onPlaced(r3)
        Ld:
            return
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: onPointerEvent-H0pRuoY */
    public void mo209onPointerEventH0pRuoY(androidx.compose.ui.input.pointer.PointerEvent r3, androidx.compose.ui.input.pointer.PointerEventPass r4, long r5) {
            r2 = this;
            androidx.compose.ui.Modifier$Element r0 = r2.element
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.ui.input.pointer.PointerInputModifier r0 = (androidx.compose.ui.input.pointer.PointerInputModifier) r0
            androidx.compose.ui.input.pointer.PointerInputFilter r0 = r0.getPointerInputFilter()
            r0.mo5070onPointerEventH0pRuoY(r3, r4, r5)
            return
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    /* renamed from: onRemeasured-ozmzZPI */
    public void mo363onRemeasuredozmzZPI(long r3) {
            r2 = this;
            androidx.compose.ui.Modifier$Element r0 = r2.element
            boolean r1 = r0 instanceof androidx.compose.ui.layout.OnRemeasuredModifier
            if (r1 == 0) goto Lb
            androidx.compose.ui.layout.OnRemeasuredModifier r0 = (androidx.compose.ui.layout.OnRemeasuredModifier) r0
            r0.m5229onRemeasuredozmzZPI(r3)
        Lb:
            return
    }

    public final void setElement(androidx.compose.ui.Modifier.Element r2) {
            r1 = this;
            boolean r0 = r1.isAttached()
            if (r0 == 0) goto L9
            r1.unInitializeModifier()
        L9:
            r1.element = r2
            int r2 = androidx.compose.ui.node.NodeKindKt.calculateNodeKindSetFrom(r2)
            r1.setKindSet$ui_release(r2)
            boolean r2 = r1.isAttached()
            if (r2 == 0) goto L1c
            r2 = 0
            r1.initializeModifier(r2)
        L1c:
            return
    }

    public final void setReadValues(java.util.HashSet<androidx.compose.ui.modifier.ModifierLocal<?>> r1) {
            r0 = this;
            r0.readValues = r1
            return
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public boolean sharePointerInputWithSiblings() {
            r2 = this;
            androidx.compose.ui.Modifier$Element r0 = r2.element
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r1)
            androidx.compose.ui.input.pointer.PointerInputModifier r0 = (androidx.compose.ui.input.pointer.PointerInputModifier) r0
            androidx.compose.ui.input.pointer.PointerInputFilter r0 = r0.getPointerInputFilter()
            boolean r0 = r0.getShareWithSiblings()
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            androidx.compose.ui.Modifier$Element r0 = r1.element
            java.lang.String r0 = r0.toString()
            return r0
    }

    public final void updateModifierLocalConsumer() {
            r4 = this;
            boolean r0 = r4.isAttached()
            if (r0 == 0) goto L27
            java.util.HashSet<androidx.compose.ui.modifier.ModifierLocal<?>> r0 = r4.readValues
            r0.clear()
            r0 = r4
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            androidx.compose.ui.node.Owner r0 = androidx.compose.ui.node.DelegatableNodeKt.requireOwner(r0)
            androidx.compose.ui.node.OwnerSnapshotObserver r0 = r0.getSnapshotObserver()
            r1 = r4
            androidx.compose.ui.node.OwnerScope r1 = (androidx.compose.ui.node.OwnerScope) r1
            kotlin.jvm.functions.Function1 r2 = androidx.compose.ui.node.BackwardsCompatNodeKt.access$getUpdateModifierLocalConsumer$p()
            androidx.compose.ui.node.BackwardsCompatNode$updateModifierLocalConsumer$1 r3 = new androidx.compose.ui.node.BackwardsCompatNode$updateModifierLocalConsumer$1
            r3.<init>(r4)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            r0.observeReads$ui_release(r1, r2, r3)
        L27:
            return
    }
}
