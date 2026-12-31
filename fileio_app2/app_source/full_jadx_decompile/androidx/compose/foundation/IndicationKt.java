package androidx.compose.foundation;
/* compiled from: Indication.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\b\u001a\u00020\t*\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"IndicationInstanceDeprecationMessage", "", "LocalIndication", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/foundation/Indication;", "getLocalIndication", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "RememberUpdatedInstanceDeprecationMessage", "indication", "Landroidx/compose/ui/Modifier;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class IndicationKt {
    private static final java.lang.String IndicationInstanceDeprecationMessage = "IndicationInstance has been deprecated along with the rememberUpdatedInstance that returns it. Indication implementations should instead use Modifier.Node APIs, and should be returned from IndicationNodeFactory#create. For a migration guide and background information, please visit developer.android.com";
    private static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.foundation.Indication> LocalIndication = null;
    private static final java.lang.String RememberUpdatedInstanceDeprecationMessage = "rememberUpdatedInstance has been deprecated - implementers should instead implement IndicationNodeFactory#create for improved performance and efficiency. Callers should check if the Indication is an IndicationNodeFactory, and call that API instead. For a migration guide and background information, please visit developer.android.com";

    static {
            androidx.compose.foundation.IndicationKt$LocalIndication$1 r0 = androidx.compose.foundation.IndicationKt$LocalIndication$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(r0)
            androidx.compose.foundation.IndicationKt.LocalIndication = r0
            return
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.foundation.Indication> getLocalIndication() {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.foundation.Indication> r0 = androidx.compose.foundation.IndicationKt.LocalIndication
            return r0
    }

    public static final androidx.compose.ui.Modifier indication(androidx.compose.ui.Modifier r2, androidx.compose.foundation.interaction.InteractionSource r3, androidx.compose.foundation.Indication r4) {
            if (r4 != 0) goto L3
            return r2
        L3:
            boolean r0 = r4 instanceof androidx.compose.foundation.IndicationNodeFactory
            if (r0 == 0) goto L15
            androidx.compose.foundation.IndicationModifierElement r0 = new androidx.compose.foundation.IndicationModifierElement
            androidx.compose.foundation.IndicationNodeFactory r4 = (androidx.compose.foundation.IndicationNodeFactory) r4
            r0.<init>(r3, r4)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r2 = r2.then(r0)
            return r2
        L15:
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto L23
            androidx.compose.foundation.IndicationKt$indication$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.IndicationKt$indication$$inlined$debugInspectorInfo$1
            r0.<init>(r3, r4)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L27
        L23:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L27:
            androidx.compose.foundation.IndicationKt$indication$2 r1 = new androidx.compose.foundation.IndicationKt$indication$2
            r1.<init>(r4, r3)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.composed(r2, r0, r1)
            return r2
    }
}
