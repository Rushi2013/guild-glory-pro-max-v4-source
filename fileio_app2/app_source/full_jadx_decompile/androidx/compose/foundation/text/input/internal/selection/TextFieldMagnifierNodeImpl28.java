package androidx.compose.foundation.text.input.internal.selection;
/* compiled from: AndroidTextFieldMagnifier.android.kt */
@kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u001eH\u0002J(\u0010#\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\f\u0010$\u001a\u00020\u001e*\u00020%H\u0016J\f\u0010&\u001a\u00020\u001e*\u00020'H\u0016R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R1\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00158B@BX\u0082\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006("}, d2 = {"Landroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNodeImpl28;", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "visible", "", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;Landroidx/compose/foundation/text/input/internal/TextLayoutState;Z)V", "animatable", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/animation/core/AnimationVector2D;", "animationJob", "Lkotlinx/coroutines/Job;", "magnifierNode", "Landroidx/compose/foundation/MagnifierNode;", "<set-?>", "Landroidx/compose/ui/unit/IntSize;", "magnifierSize", "getMagnifierSize-YbymL2g", "()J", "setMagnifierSize-ozmzZPI", "(J)V", "magnifierSize$delegate", "Landroidx/compose/runtime/MutableState;", "onAttach", "", "onGloballyPositioned", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "restartAnimationJob", "update", "applySemantics", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "draw", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldMagnifierNodeImpl28 extends androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode implements androidx.compose.ui.node.CompositionLocalConsumerModifierNode {
    public static final int $stable = 0;
    private final androidx.compose.animation.core.Animatable<androidx.compose.ui.geometry.Offset, androidx.compose.animation.core.AnimationVector2D> animatable;
    private kotlinx.coroutines.Job animationJob;
    private final androidx.compose.foundation.MagnifierNode magnifierNode;
    private final androidx.compose.runtime.MutableState magnifierSize$delegate;
    private androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState textFieldSelectionState;
    private androidx.compose.foundation.text.input.internal.TransformedTextFieldState textFieldState;
    private androidx.compose.foundation.text.input.internal.TextLayoutState textLayoutState;
    private boolean visible;

    static {
            return
    }

    public TextFieldMagnifierNodeImpl28(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r24, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r25, androidx.compose.foundation.text.input.internal.TextLayoutState r26, boolean r27) {
            r23 = this;
            r0 = r23
            r23.<init>()
            r1 = r24
            r0.textFieldState = r1
            r1 = r25
            r0.textFieldSelectionState = r1
            r1 = r26
            r0.textLayoutState = r1
            r1 = r27
            r0.visible = r1
            androidx.compose.ui.unit.IntSize$Companion r1 = androidx.compose.ui.unit.IntSize.Companion
            long r1 = r1.m6474getZeroYbymL2g()
            androidx.compose.ui.unit.IntSize r1 = androidx.compose.ui.unit.IntSize.m6461boximpl(r1)
            r2 = 0
            r3 = 2
            androidx.compose.runtime.MutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1, r2, r3, r2)
            r0.magnifierSize$delegate = r1
            androidx.compose.animation.core.Animatable r1 = new androidx.compose.animation.core.Animatable
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2 = r0.textFieldState
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r3 = r0.textFieldSelectionState
            androidx.compose.foundation.text.input.internal.TextLayoutState r4 = r0.textLayoutState
            long r5 = r23.m1248getMagnifierSizeYbymL2g()
            long r2 = androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierKt.m1245calculateSelectionMagnifierCenterAndroidhUlJWOE(r2, r3, r4, r5)
            androidx.compose.ui.geometry.Offset r3 = androidx.compose.ui.geometry.Offset.m3588boximpl(r2)
            androidx.compose.animation.core.TwoWayConverter r4 = androidx.compose.foundation.text.selection.SelectionMagnifierKt.getUnspecifiedSafeOffsetVectorConverter()
            long r5 = androidx.compose.foundation.text.selection.SelectionMagnifierKt.getOffsetDisplacementThreshold()
            androidx.compose.ui.geometry.Offset r5 = androidx.compose.ui.geometry.Offset.m3588boximpl(r5)
            r7 = 8
            r8 = 0
            r6 = 0
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r0.animatable = r1
            androidx.compose.foundation.MagnifierNode r1 = new androidx.compose.foundation.MagnifierNode
            androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$magnifierNode$1 r2 = new androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$magnifierNode$1
            r2.<init>(r0)
            r10 = r2
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$magnifierNode$2 r2 = new androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$magnifierNode$2
            r2.<init>(r0)
            r12 = r2
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            r21 = 1002(0x3ea, float:1.404E-42)
            r22 = 0
            r11 = 0
            r13 = 0
            r14 = 1
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r9 = r1
            r9.<init>(r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22)
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.node.DelegatableNode r1 = r0.delegate(r1)
            androidx.compose.foundation.MagnifierNode r1 = (androidx.compose.foundation.MagnifierNode) r1
            r0.magnifierNode = r1
            return
    }

    public static final /* synthetic */ androidx.compose.animation.core.Animatable access$getAnimatable$p(androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28 r0) {
            androidx.compose.animation.core.Animatable<androidx.compose.ui.geometry.Offset, androidx.compose.animation.core.AnimationVector2D> r0 = r0.animatable
            return r0
    }

    /* renamed from: access$getMagnifierSize-YbymL2g  reason: not valid java name */
    public static final /* synthetic */ long m1246access$getMagnifierSizeYbymL2g(androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28 r2) {
            long r0 = r2.m1248getMagnifierSizeYbymL2g()
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState access$getTextFieldSelectionState$p(androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28 r0) {
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r0 = r0.textFieldSelectionState
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.TransformedTextFieldState access$getTextFieldState$p(androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28 r0) {
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r0.textFieldState
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.input.internal.TextLayoutState access$getTextLayoutState$p(androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28 r0) {
            androidx.compose.foundation.text.input.internal.TextLayoutState r0 = r0.textLayoutState
            return r0
    }

    public static final /* synthetic */ boolean access$getVisible$p(androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28 r0) {
            boolean r0 = r0.visible
            return r0
    }

    /* renamed from: access$setMagnifierSize-ozmzZPI  reason: not valid java name */
    public static final /* synthetic */ void m1247access$setMagnifierSizeozmzZPI(androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28 r0, long r1) {
            r0.m1249setMagnifierSizeozmzZPI(r1)
            return
    }

    /* renamed from: getMagnifierSize-YbymL2g  reason: not valid java name */
    private final long m1248getMagnifierSizeYbymL2g() {
            r2 = this;
            androidx.compose.runtime.MutableState r0 = r2.magnifierSize$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.ui.unit.IntSize r0 = (androidx.compose.ui.unit.IntSize) r0
            long r0 = r0.m6473unboximpl()
            return r0
    }

    private final void restartAnimationJob() {
            r9 = this;
            kotlinx.coroutines.Job r0 = r9.animationJob
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L9
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r2, r1, r2)
        L9:
            r9.animationJob = r2
            r0 = 0
            boolean r0 = androidx.compose.foundation.Magnifier_androidKt.isPlatformMagnifierSupported$default(r0, r1, r2)
            if (r0 != 0) goto L13
            return
        L13:
            kotlinx.coroutines.CoroutineScope r3 = r9.getCoroutineScope()
            androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28$restartAnimationJob$1
            r0.<init>(r9, r2)
            r6 = r0
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            r7 = 3
            r8 = 0
            r4 = 0
            r5 = 0
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
            r9.animationJob = r0
            return
    }

    /* renamed from: setMagnifierSize-ozmzZPI  reason: not valid java name */
    private final void m1249setMagnifierSizeozmzZPI(long r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.magnifierSize$delegate
            androidx.compose.ui.unit.IntSize r2 = androidx.compose.ui.unit.IntSize.m6461boximpl(r2)
            r0.setValue(r2)
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode, androidx.compose.ui.node.SemanticsModifierNode
    public void applySemantics(androidx.compose.ui.semantics.SemanticsPropertyReceiver r2) {
            r1 = this;
            androidx.compose.foundation.MagnifierNode r0 = r1.magnifierNode
            r0.applySemantics(r2)
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode, androidx.compose.ui.node.DrawModifierNode
    public void draw(androidx.compose.ui.graphics.drawscope.ContentDrawScope r2) {
            r1 = this;
            r2.drawContent()
            androidx.compose.foundation.MagnifierNode r0 = r1.magnifierNode
            r0.draw(r2)
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onAttach() {
            r0 = this;
            r0.restartAnimationJob()
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode, androidx.compose.ui.layout.OnGloballyPositionedModifier
    public void onGloballyPositioned(androidx.compose.ui.layout.LayoutCoordinates r2) {
            r1 = this;
            androidx.compose.foundation.MagnifierNode r0 = r1.magnifierNode
            r0.onGloballyPositioned(r2)
            return
    }

    @Override // androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode
    public void update(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r5, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r6, androidx.compose.foundation.text.input.internal.TextLayoutState r7, boolean r8) {
            r4 = this;
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r4.textFieldState
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r1 = r4.textFieldSelectionState
            androidx.compose.foundation.text.input.internal.TextLayoutState r2 = r4.textLayoutState
            boolean r3 = r4.visible
            r4.textFieldState = r5
            r4.textFieldSelectionState = r6
            r4.textLayoutState = r7
            r4.visible = r8
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r5 == 0) goto L24
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r5 == 0) goto L24
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
            if (r5 == 0) goto L24
            if (r8 == r3) goto L27
        L24:
            r4.restartAnimationJob()
        L27:
            return
    }
}
