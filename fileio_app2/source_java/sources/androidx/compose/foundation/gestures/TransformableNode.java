package androidx.compose.foundation.gestures;
/* compiled from: Transformable.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\nJ2\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/gestures/TransformableNode;", "Landroidx/compose/ui/node/DelegatingNode;", "state", "Landroidx/compose/foundation/gestures/TransformableState;", "canPan", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Offset;", "", "lockRotationOnZoomPan", "enabled", "(Landroidx/compose/foundation/gestures/TransformableState;Lkotlin/jvm/functions/Function1;ZZ)V", "channel", "Lkotlinx/coroutines/channels/Channel;", "Landroidx/compose/foundation/gestures/TransformEvent;", "pointerInputNode", "Landroidx/compose/ui/input/pointer/SuspendingPointerInputModifierNode;", "updatedCanPan", "update", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TransformableNode extends androidx.compose.ui.node.DelegatingNode {
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, java.lang.Boolean> canPan;
    private final kotlinx.coroutines.channels.Channel<androidx.compose.foundation.gestures.TransformEvent> channel;
    private boolean enabled;
    private boolean lockRotationOnZoomPan;
    private final androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode pointerInputNode;
    private androidx.compose.foundation.gestures.TransformableState state;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, java.lang.Boolean> updatedCanPan;

    public TransformableNode(androidx.compose.foundation.gestures.TransformableState r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, java.lang.Boolean> r2, boolean r3, boolean r4) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.canPan = r2
            r0.lockRotationOnZoomPan = r3
            r0.enabled = r4
            androidx.compose.foundation.gestures.TransformableNode$updatedCanPan$1 r1 = new androidx.compose.foundation.gestures.TransformableNode$updatedCanPan$1
            r1.<init>(r0)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r0.updatedCanPan = r1
            r1 = 6
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 0
            kotlinx.coroutines.channels.Channel r1 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r2, r3, r3, r1, r3)
            r0.channel = r1
            androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1 r1 = new androidx.compose.foundation.gestures.TransformableNode$pointerInputNode$1
            r1.<init>(r0, r3)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r1 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.SuspendingPointerInputModifierNode(r1)
            androidx.compose.ui.node.DelegatableNode r1 = (androidx.compose.ui.node.DelegatableNode) r1
            androidx.compose.ui.node.DelegatableNode r1 = r0.delegate(r1)
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r1 = (androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode) r1
            r0.pointerInputNode = r1
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getCanPan$p(androidx.compose.foundation.gestures.TransformableNode r0) {
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, java.lang.Boolean> r0 = r0.canPan
            return r0
    }

    public static final /* synthetic */ kotlinx.coroutines.channels.Channel access$getChannel$p(androidx.compose.foundation.gestures.TransformableNode r0) {
            kotlinx.coroutines.channels.Channel<androidx.compose.foundation.gestures.TransformEvent> r0 = r0.channel
            return r0
    }

    public static final /* synthetic */ boolean access$getEnabled$p(androidx.compose.foundation.gestures.TransformableNode r0) {
            boolean r0 = r0.enabled
            return r0
    }

    public static final /* synthetic */ boolean access$getLockRotationOnZoomPan$p(androidx.compose.foundation.gestures.TransformableNode r0) {
            boolean r0 = r0.lockRotationOnZoomPan
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.gestures.TransformableState access$getState$p(androidx.compose.foundation.gestures.TransformableNode r0) {
            androidx.compose.foundation.gestures.TransformableState r0 = r0.state
            return r0
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function1 access$getUpdatedCanPan$p(androidx.compose.foundation.gestures.TransformableNode r0) {
            kotlin.jvm.functions.Function1<androidx.compose.ui.geometry.Offset, java.lang.Boolean> r0 = r0.updatedCanPan
            return r0
    }

    public final void update(androidx.compose.foundation.gestures.TransformableState r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, java.lang.Boolean> r2, boolean r3, boolean r4) {
            r0 = this;
            r0.canPan = r2
            androidx.compose.foundation.gestures.TransformableState r2 = r0.state
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r2 == 0) goto L12
            boolean r2 = r0.enabled
            if (r2 != r4) goto L12
            boolean r2 = r0.lockRotationOnZoomPan
            if (r2 == r3) goto L1d
        L12:
            r0.state = r1
            r0.enabled = r4
            r0.lockRotationOnZoomPan = r3
            androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode r1 = r0.pointerInputNode
            r1.resetPointerInputHandler()
        L1d:
            return
    }
}
