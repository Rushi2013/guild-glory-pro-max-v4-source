package androidx.compose.foundation.layout;
/* compiled from: WindowInsetsPadding.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007\u001a\u0014\u0010\u0005\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H\u0007\u001a/\u0010\n\u001a\u00020\u0006*\u00020\u00062!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\fH\u0007\u001a\u0014\u0010\u0011\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H\u0007\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0012"}, d2 = {"ModifierLocalConsumedWindowInsets", "Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "Landroidx/compose/foundation/layout/WindowInsets;", "getModifierLocalConsumedWindowInsets", "()Landroidx/compose/ui/modifier/ProvidableModifierLocal;", "consumeWindowInsets", "Landroidx/compose/ui/Modifier;", "paddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "insets", "onConsumedWindowInsetsChanged", "block", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "consumedWindowInsets", "", "windowInsetsPadding", "foundation-layout_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class WindowInsetsPaddingKt {
    private static final androidx.compose.ui.modifier.ProvidableModifierLocal<androidx.compose.foundation.layout.WindowInsets> ModifierLocalConsumedWindowInsets = null;

    static {
            androidx.compose.foundation.layout.WindowInsetsPaddingKt$ModifierLocalConsumedWindowInsets$1 r0 = androidx.compose.foundation.layout.WindowInsetsPaddingKt$ModifierLocalConsumedWindowInsets$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.ui.modifier.ProvidableModifierLocal r0 = androidx.compose.ui.modifier.ModifierLocalKt.modifierLocalOf(r0)
            androidx.compose.foundation.layout.WindowInsetsPaddingKt.ModifierLocalConsumedWindowInsets = r0
            return
    }

    public static final androidx.compose.ui.Modifier consumeWindowInsets(androidx.compose.ui.Modifier r2, androidx.compose.foundation.layout.PaddingValues r3) {
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto Le
            androidx.compose.foundation.layout.WindowInsetsPaddingKt$consumeWindowInsets$$inlined$debugInspectorInfo$2 r0 = new androidx.compose.foundation.layout.WindowInsetsPaddingKt$consumeWindowInsets$$inlined$debugInspectorInfo$2
            r0.<init>(r3)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L12
        Le:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L12:
            androidx.compose.foundation.layout.WindowInsetsPaddingKt$consumeWindowInsets$4 r1 = new androidx.compose.foundation.layout.WindowInsetsPaddingKt$consumeWindowInsets$4
            r1.<init>(r3)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.composed(r2, r0, r1)
            return r2
    }

    public static final androidx.compose.ui.Modifier consumeWindowInsets(androidx.compose.ui.Modifier r2, androidx.compose.foundation.layout.WindowInsets r3) {
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto Le
            androidx.compose.foundation.layout.WindowInsetsPaddingKt$consumeWindowInsets$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.WindowInsetsPaddingKt$consumeWindowInsets$$inlined$debugInspectorInfo$1
            r0.<init>(r3)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L12
        Le:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L12:
            androidx.compose.foundation.layout.WindowInsetsPaddingKt$consumeWindowInsets$2 r1 = new androidx.compose.foundation.layout.WindowInsetsPaddingKt$consumeWindowInsets$2
            r1.<init>(r3)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.composed(r2, r0, r1)
            return r2
    }

    public static final androidx.compose.ui.modifier.ProvidableModifierLocal<androidx.compose.foundation.layout.WindowInsets> getModifierLocalConsumedWindowInsets() {
            androidx.compose.ui.modifier.ProvidableModifierLocal<androidx.compose.foundation.layout.WindowInsets> r0 = androidx.compose.foundation.layout.WindowInsetsPaddingKt.ModifierLocalConsumedWindowInsets
            return r0
    }

    public static final androidx.compose.ui.Modifier onConsumedWindowInsetsChanged(androidx.compose.ui.Modifier r2, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.layout.WindowInsets, kotlin.Unit> r3) {
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto Le
            androidx.compose.foundation.layout.WindowInsetsPaddingKt$onConsumedWindowInsetsChanged$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.WindowInsetsPaddingKt$onConsumedWindowInsetsChanged$$inlined$debugInspectorInfo$1
            r0.<init>(r3)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L12
        Le:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L12:
            androidx.compose.foundation.layout.WindowInsetsPaddingKt$onConsumedWindowInsetsChanged$2 r1 = new androidx.compose.foundation.layout.WindowInsetsPaddingKt$onConsumedWindowInsetsChanged$2
            r1.<init>(r3)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.composed(r2, r0, r1)
            return r2
    }

    public static final androidx.compose.ui.Modifier windowInsetsPadding(androidx.compose.ui.Modifier r2, androidx.compose.foundation.layout.WindowInsets r3) {
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto Le
            androidx.compose.foundation.layout.WindowInsetsPaddingKt$windowInsetsPadding$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.layout.WindowInsetsPaddingKt$windowInsetsPadding$$inlined$debugInspectorInfo$1
            r0.<init>(r3)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L12
        Le:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L12:
            androidx.compose.foundation.layout.WindowInsetsPaddingKt$windowInsetsPadding$2 r1 = new androidx.compose.foundation.layout.WindowInsetsPaddingKt$windowInsetsPadding$2
            r1.<init>(r3)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.composed(r2, r0, r1)
            return r2
    }
}
