package androidx.compose.foundation.content.internal;
/* compiled from: ReceiveContentConfiguration.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u0002*\u00020\u0006H\u0000\"\u001c\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"ModifierLocalReceiveContent", "Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "Landroidx/compose/foundation/content/internal/ReceiveContentConfiguration;", "getModifierLocalReceiveContent", "()Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "getReceiveContentConfiguration", "Landroidx/compose/ui/modifier/ModifierLocalModifierNode;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ReceiveContentConfigurationKt {
    private static final androidx.compose.ui.modifier.ProvidableModifierLocal<androidx.compose.foundation.content.internal.ReceiveContentConfiguration> ModifierLocalReceiveContent = null;

    static {
            androidx.compose.foundation.content.internal.ReceiveContentConfigurationKt$ModifierLocalReceiveContent$1 r0 = androidx.compose.foundation.content.internal.ReceiveContentConfigurationKt$ModifierLocalReceiveContent$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.ui.modifier.ProvidableModifierLocal r0 = androidx.compose.ui.modifier.ModifierLocalKt.modifierLocalOf(r0)
            androidx.compose.foundation.content.internal.ReceiveContentConfigurationKt.ModifierLocalReceiveContent = r0
            return
    }

    public static final androidx.compose.ui.modifier.ProvidableModifierLocal<androidx.compose.foundation.content.internal.ReceiveContentConfiguration> getModifierLocalReceiveContent() {
            androidx.compose.ui.modifier.ProvidableModifierLocal<androidx.compose.foundation.content.internal.ReceiveContentConfiguration> r0 = androidx.compose.foundation.content.internal.ReceiveContentConfigurationKt.ModifierLocalReceiveContent
            return r0
    }

    public static final androidx.compose.foundation.content.internal.ReceiveContentConfiguration getReceiveContentConfiguration(androidx.compose.ui.modifier.ModifierLocalModifierNode r1) {
            androidx.compose.ui.Modifier$Node r0 = r1.getNode()
            boolean r0 = r0.isAttached()
            if (r0 == 0) goto L15
            androidx.compose.ui.modifier.ProvidableModifierLocal<androidx.compose.foundation.content.internal.ReceiveContentConfiguration> r0 = androidx.compose.foundation.content.internal.ReceiveContentConfigurationKt.ModifierLocalReceiveContent
            androidx.compose.ui.modifier.ModifierLocal r0 = (androidx.compose.ui.modifier.ModifierLocal) r0
            java.lang.Object r1 = r1.getCurrent(r0)
            androidx.compose.foundation.content.internal.ReceiveContentConfiguration r1 = (androidx.compose.foundation.content.internal.ReceiveContentConfiguration) r1
            goto L16
        L15:
            r1 = 0
        L16:
            return r1
    }
}
