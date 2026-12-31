package androidx.compose.foundation.text.input.internal;
/* compiled from: LegacyAdaptingPlatformTextInputModifierNode.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¨\u0006\b"}, d2 = {"legacyTextInputAdapter", "Landroidx/compose/ui/Modifier;", "serviceAdapter", "Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter;", "legacyTextFieldState", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "textFieldSelectionManager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LegacyAdaptingPlatformTextInputModifierNodeKt {
    public static final androidx.compose.ui.Modifier legacyTextInputAdapter(androidx.compose.ui.Modifier r1, androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r2, androidx.compose.foundation.text.LegacyTextFieldState r3, androidx.compose.foundation.text.selection.TextFieldSelectionManager r4) {
            androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifier r0 = new androidx.compose.foundation.text.input.internal.LegacyAdaptingPlatformTextInputModifier
            r0.<init>(r2, r3, r4)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            return r1
    }
}
