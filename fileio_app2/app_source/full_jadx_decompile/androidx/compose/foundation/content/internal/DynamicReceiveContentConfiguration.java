package androidx.compose.foundation.content.internal;
/* compiled from: ReceiveContentConfiguration.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0002R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Landroidx/compose/foundation/content/internal/DynamicReceiveContentConfiguration;", "Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration;", "receiveContentNode", "Landroidx/compose/foundation/content/ReceiveContentNode;", "(Landroidx/compose/foundation/content/ReceiveContentNode;)V", "receiveContentListener", "Landroidx/compose/foundation/content/ReceiveContentListener;", "getReceiveContentListener", "()Landroidx/compose/foundation/content/ReceiveContentListener;", "getReceiveContentNode", "()Landroidx/compose/foundation/content/ReceiveContentNode;", "getParentReceiveContentListener", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DynamicReceiveContentConfiguration extends androidx.compose.foundation.content.internal.ReceiveContentConfiguration {
    public static final int $stable = 8;
    private final androidx.compose.foundation.content.ReceiveContentListener receiveContentListener;
    private final androidx.compose.foundation.content.ReceiveContentNode receiveContentNode;

    static {
            return
    }

    public DynamicReceiveContentConfiguration(androidx.compose.foundation.content.ReceiveContentNode r1) {
            r0 = this;
            r0.<init>()
            r0.receiveContentNode = r1
            androidx.compose.foundation.content.internal.DynamicReceiveContentConfiguration$receiveContentListener$1 r1 = new androidx.compose.foundation.content.internal.DynamicReceiveContentConfiguration$receiveContentListener$1
            r1.<init>(r0)
            androidx.compose.foundation.content.ReceiveContentListener r1 = (androidx.compose.foundation.content.ReceiveContentListener) r1
            r0.receiveContentListener = r1
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.content.ReceiveContentListener access$getParentReceiveContentListener(androidx.compose.foundation.content.internal.DynamicReceiveContentConfiguration r0) {
            androidx.compose.foundation.content.ReceiveContentListener r0 = r0.getParentReceiveContentListener()
            return r0
    }

    private final androidx.compose.foundation.content.ReceiveContentListener getParentReceiveContentListener() {
            r1 = this;
            androidx.compose.foundation.content.ReceiveContentNode r0 = r1.receiveContentNode
            androidx.compose.ui.modifier.ModifierLocalModifierNode r0 = (androidx.compose.ui.modifier.ModifierLocalModifierNode) r0
            androidx.compose.foundation.content.internal.ReceiveContentConfiguration r0 = androidx.compose.foundation.content.internal.ReceiveContentConfigurationKt.getReceiveContentConfiguration(r0)
            if (r0 == 0) goto Lf
            androidx.compose.foundation.content.ReceiveContentListener r0 = r0.getReceiveContentListener()
            goto L10
        Lf:
            r0 = 0
        L10:
            return r0
    }

    @Override // androidx.compose.foundation.content.internal.ReceiveContentConfiguration
    public androidx.compose.foundation.content.ReceiveContentListener getReceiveContentListener() {
            r1 = this;
            androidx.compose.foundation.content.ReceiveContentListener r0 = r1.receiveContentListener
            return r0
    }

    public final androidx.compose.foundation.content.ReceiveContentNode getReceiveContentNode() {
            r1 = this;
            androidx.compose.foundation.content.ReceiveContentNode r0 = r1.receiveContentNode
            return r0
    }
}
