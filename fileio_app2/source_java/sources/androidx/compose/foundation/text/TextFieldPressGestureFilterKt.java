package androidx.compose.foundation.text;
/* compiled from: TextFieldPressGestureFilter.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a4\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0000¨\u0006\n"}, d2 = {"tapPressTextFieldModifier", "Landroidx/compose/ui/Modifier;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "enabled", "", "onTap", "Lkotlin/Function1;", "Landroidx/compose/ui/geometry/Offset;", "", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldPressGestureFilterKt {
    public static final androidx.compose.ui.Modifier tapPressTextFieldModifier(androidx.compose.ui.Modifier r0, androidx.compose.foundation.interaction.MutableInteractionSource r1, boolean r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, kotlin.Unit> r3) {
            if (r2 == 0) goto Lf
            androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1 r2 = new androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1
            r2.<init>(r3, r1)
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            r1 = 1
            r3 = 0
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.composed$default(r0, r3, r2, r1, r3)
        Lf:
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.Modifier tapPressTextFieldModifier$default(androidx.compose.ui.Modifier r0, androidx.compose.foundation.interaction.MutableInteractionSource r1, boolean r2, kotlin.jvm.functions.Function1 r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L5
            r2 = 1
        L5:
            androidx.compose.ui.Modifier r0 = tapPressTextFieldModifier(r0, r1, r2, r3)
            return r0
    }
}
