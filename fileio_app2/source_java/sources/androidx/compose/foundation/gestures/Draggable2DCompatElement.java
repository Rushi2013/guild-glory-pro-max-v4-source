package androidx.compose.foundation.gestures;
/* compiled from: Draggable2D.kt */
@kotlin.Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B«\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012<\u0010\n\u001a8\b\u0001\u0012\u0004\u0012\u00020\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000b¢\u0006\u0002\b\u0014\u0012<\u0010\u0015\u001a8\b\u0001\u0012\u0004\u0012\u00020\f\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000b¢\u0006\u0002\b\u0014\u0012\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0002\u0010\u0019J\b\u0010\u001b\u001a\u00020\u0002H\u0016J\u0013\u0010\u001c\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u0013H\u0096\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0002H\u0016J\f\u0010\"\u001a\u00020\u0012*\u00020#H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000RF\u0010\n\u001a8\b\u0001\u0012\u0004\u0012\u00020\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000b¢\u0006\u0002\b\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aRF\u0010\u0015\u001a8\b\u0001\u0012\u0004\u0012\u00020\f\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000b¢\u0006\u0002\b\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u000e\u0010\u0018\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Landroidx/compose/foundation/gestures/Draggable2DCompatElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/gestures/Draggable2DNode;", "state", "Landroidx/compose/foundation/gestures/Draggable2DState;", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "startDragImmediately", "onDragStarted", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ParameterName;", "name", "startedPosition", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "onDragStopped", "Landroidx/compose/ui/unit/Velocity;", "velocity", "reverseDirection", "(Landroidx/compose/foundation/gestures/Draggable2DState;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;ZLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Z)V", "Lkotlin/jvm/functions/Function3;", "create", "equals", "other", "hashCode", "", "update", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Draggable2DCompatElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.gestures.Draggable2DNode> {
    public static final int $stable = 0;
    private static final kotlin.jvm.functions.Function1<androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> CanDrag = null;
    public static final androidx.compose.foundation.gestures.Draggable2DCompatElement.Companion Companion = null;
    private final boolean enabled;
    private final androidx.compose.foundation.interaction.MutableInteractionSource interactionSource;
    private final kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> onDragStarted;
    private final kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.unit.Velocity, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> onDragStopped;
    private final boolean reverseDirection;
    private final boolean startDragImmediately;
    private final androidx.compose.foundation.gestures.Draggable2DState state;

    /* compiled from: Draggable2D.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/gestures/Draggable2DCompatElement$Companion;", "", "()V", "CanDrag", "Lkotlin/Function1;", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "", "getCanDrag", "()Lkotlin/jvm/functions/Function1;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final kotlin.jvm.functions.Function1<androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> getCanDrag() {
                r1 = this;
                kotlin.jvm.functions.Function1 r0 = androidx.compose.foundation.gestures.Draggable2DCompatElement.access$getCanDrag$cp()
                return r0
        }
    }

    static {
            androidx.compose.foundation.gestures.Draggable2DCompatElement$Companion r0 = new androidx.compose.foundation.gestures.Draggable2DCompatElement$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.gestures.Draggable2DCompatElement.Companion = r0
            androidx.compose.foundation.gestures.Draggable2DCompatElement$Companion$CanDrag$1 r0 = androidx.compose.foundation.gestures.Draggable2DCompatElement$Companion$CanDrag$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.foundation.gestures.Draggable2DCompatElement.CanDrag = r0
            return
    }

    public Draggable2DCompatElement(androidx.compose.foundation.gestures.Draggable2DState r1, boolean r2, androidx.compose.foundation.interaction.MutableInteractionSource r3, boolean r4, kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.geometry.Offset, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r5, kotlin.jvm.functions.Function3<? super kotlinx.coroutines.CoroutineScope, ? super androidx.compose.ui.unit.Velocity, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r6, boolean r7) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.enabled = r2
            r0.interactionSource = r3
            r0.startDragImmediately = r4
            r0.onDragStarted = r5
            r0.onDragStopped = r6
            r0.reverseDirection = r7
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getCanDrag$cp() {
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> r0 = androidx.compose.foundation.gestures.Draggable2DCompatElement.CanDrag
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.gestures.Draggable2DNode create() {
            r14 = this;
            androidx.compose.foundation.gestures.Draggable2DNode r13 = new androidx.compose.foundation.gestures.Draggable2DNode
            androidx.compose.foundation.gestures.Draggable2DState r1 = r14.state
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> r2 = androidx.compose.foundation.gestures.Draggable2DCompatElement.CanDrag
            boolean r3 = r14.enabled
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = r14.interactionSource
            boolean r5 = r14.startDragImmediately
            boolean r6 = r14.reverseDirection
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r7 = r14.onDragStarted
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.unit.Velocity, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r9 = r14.onDragStopped
            r11 = 640(0x280, float:8.97E-43)
            r12 = 0
            r8 = 0
            r10 = 0
            r0 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r13
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.gestures.Draggable2DNode create() {
            r1 = this;
            androidx.compose.foundation.gestures.Draggable2DNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 != 0) goto L8
            return r1
        L8:
            java.lang.Class r2 = r4.getClass()
            java.lang.Class r3 = r5.getClass()
            if (r2 == r3) goto L13
            return r1
        L13:
            androidx.compose.foundation.gestures.Draggable2DCompatElement r5 = (androidx.compose.foundation.gestures.Draggable2DCompatElement) r5
            androidx.compose.foundation.gestures.Draggable2DState r2 = r4.state
            androidx.compose.foundation.gestures.Draggable2DState r3 = r5.state
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L20
            return r1
        L20:
            boolean r2 = r4.enabled
            boolean r3 = r5.enabled
            if (r2 == r3) goto L27
            return r1
        L27:
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r4.interactionSource
            androidx.compose.foundation.interaction.MutableInteractionSource r3 = r5.interactionSource
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            if (r2 != 0) goto L32
            return r1
        L32:
            boolean r2 = r4.startDragImmediately
            boolean r3 = r5.startDragImmediately
            if (r2 == r3) goto L39
            return r1
        L39:
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r4.onDragStarted
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r3 = r5.onDragStarted
            if (r2 == r3) goto L40
            return r1
        L40:
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.unit.Velocity, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r4.onDragStopped
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.unit.Velocity, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r3 = r5.onDragStopped
            if (r2 == r3) goto L47
            return r1
        L47:
            boolean r2 = r4.reverseDirection
            boolean r5 = r5.reverseDirection
            if (r2 == r5) goto L4e
            return r1
        L4e:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.gestures.Draggable2DState r0 = r2.state
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r2.enabled
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.foundation.interaction.MutableInteractionSource r1 = r2.interactionSource
            if (r1 == 0) goto L1a
            int r1 = r1.hashCode()
            goto L1b
        L1a:
            r1 = 0
        L1b:
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.startDragImmediately
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r2.onDragStarted
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.unit.Velocity, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r2.onDragStopped
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.reverseDirection
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "draggable2D"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            boolean r1 = r3.enabled
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "enabled"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "interactionSource"
            androidx.compose.foundation.interaction.MutableInteractionSource r2 = r3.interactionSource
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            boolean r1 = r3.startDragImmediately
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "startDragImmediately"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "onDragStarted"
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r3.onDragStarted
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "onDragStopped"
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.unit.Velocity, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r3.onDragStopped
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            boolean r1 = r3.reverseDirection
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "reverseDirection"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            java.lang.String r0 = "state"
            androidx.compose.foundation.gestures.Draggable2DState r1 = r3.state
            r4.set(r0, r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.gestures.Draggable2DNode r14) {
            r13 = this;
            androidx.compose.foundation.gestures.Draggable2DState r1 = r13.state
            kotlin.jvm.functions.Function1<androidx.compose.ui.input.pointer.PointerInputChange, java.lang.Boolean> r2 = androidx.compose.foundation.gestures.Draggable2DCompatElement.CanDrag
            boolean r3 = r13.enabled
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = r13.interactionSource
            boolean r5 = r13.startDragImmediately
            boolean r6 = r13.reverseDirection
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.geometry.Offset, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r7 = r13.onDragStarted
            kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, androidx.compose.ui.unit.Velocity, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r8 = r13.onDragStopped
            r11 = 768(0x300, float:1.076E-42)
            r12 = 0
            r9 = 0
            r10 = 0
            r0 = r14
            androidx.compose.foundation.gestures.Draggable2DNode.update$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.gestures.Draggable2DNode r1) {
            r0 = this;
            androidx.compose.foundation.gestures.Draggable2DNode r1 = (androidx.compose.foundation.gestures.Draggable2DNode) r1
            r0.update2(r1)
            return
    }
}
