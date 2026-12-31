package androidx.compose.foundation.content;
/* compiled from: ReceiveContent.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0005R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0006¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/content/ReceiveContentNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "receiveContentListener", "Landroidx/compose/foundation/content/ReceiveContentListener;", "(Landroidx/compose/foundation/content/ReceiveContentListener;)V", "providedValues", "Landroidx/compose/ui/modifier/ModifierLocalMap;", "getProvidedValues", "()Landroidx/compose/ui/modifier/ModifierLocalMap;", "receiveContentConfiguration", "Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration;", "getReceiveContentListener", "()Landroidx/compose/foundation/content/ReceiveContentListener;", "setReceiveContentListener", "updateNode", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ReceiveContentNode extends androidx.compose.ui.node.DelegatingNode implements androidx.compose.ui.modifier.ModifierLocalModifierNode, androidx.compose.ui.node.CompositionLocalConsumerModifierNode {
    public static final int $stable = 8;
    private final androidx.compose.ui.modifier.ModifierLocalMap providedValues;
    private final androidx.compose.foundation.content.internal.ReceiveContentConfiguration receiveContentConfiguration;
    private androidx.compose.foundation.content.ReceiveContentListener receiveContentListener;


    static {
            return
    }

    public ReceiveContentNode(androidx.compose.foundation.content.ReceiveContentListener r2) {
            r1 = this;
            r1.<init>()
            r1.receiveContentListener = r2
            androidx.compose.foundation.content.internal.DynamicReceiveContentConfiguration r2 = new androidx.compose.foundation.content.internal.DynamicReceiveContentConfiguration
            r2.<init>(r1)
            androidx.compose.foundation.content.internal.ReceiveContentConfiguration r2 = (androidx.compose.foundation.content.internal.ReceiveContentConfiguration) r2
            r1.receiveContentConfiguration = r2
            androidx.compose.ui.modifier.ProvidableModifierLocal r0 = androidx.compose.foundation.content.internal.ReceiveContentConfigurationKt.getModifierLocalReceiveContent()
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r2)
            androidx.compose.ui.modifier.ModifierLocalMap r0 = androidx.compose.ui.modifier.ModifierLocalModifierNodeKt.modifierLocalMapOf(r0)
            r1.providedValues = r0
            androidx.compose.foundation.content.ReceiveContentNode$1 r0 = new androidx.compose.foundation.content.ReceiveContentNode$1
            r0.<init>(r1)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r2 = androidx.compose.foundation.content.internal.ReceiveContentDragAndDropNode_androidKt.ReceiveContentDragAndDropNode(r2, r0)
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            r1.delegate(r2)
            return
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    public androidx.compose.ui.modifier.ModifierLocalMap getProvidedValues() {
            r1 = this;
            androidx.compose.ui.modifier.ModifierLocalMap r0 = r1.providedValues
            return r0
    }

    public final androidx.compose.foundation.content.ReceiveContentListener getReceiveContentListener() {
            r1 = this;
            androidx.compose.foundation.content.ReceiveContentListener r0 = r1.receiveContentListener
            return r0
    }

    public final void setReceiveContentListener(androidx.compose.foundation.content.ReceiveContentListener r1) {
            r0 = this;
            r0.receiveContentListener = r1
            return
    }

    public final void updateNode(androidx.compose.foundation.content.ReceiveContentListener r1) {
            r0 = this;
            r0.receiveContentListener = r1
            return
    }
}
