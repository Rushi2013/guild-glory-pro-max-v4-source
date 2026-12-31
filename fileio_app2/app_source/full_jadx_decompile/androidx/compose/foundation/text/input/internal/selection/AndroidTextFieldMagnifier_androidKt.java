package androidx.compose.foundation.text.input.internal.selection;
/* compiled from: AndroidTextFieldMagnifier.android.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0001¨\u0006\n"}, d2 = {"textFieldMagnifierNode", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldMagnifierNode;", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textFieldSelectionState", "Landroidx/compose/foundation/text/input/internal/selection/TextFieldSelectionState;", "textLayoutState", "Landroidx/compose/foundation/text/input/internal/TextLayoutState;", "visible", "", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidTextFieldMagnifier_androidKt {
    public static final androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode textFieldMagnifierNode(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r3, androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState r4, androidx.compose.foundation.text.input.internal.TextLayoutState r5, boolean r6) {
            r0 = 1
            r1 = 0
            r2 = 0
            boolean r0 = androidx.compose.foundation.Magnifier_androidKt.isPlatformMagnifierSupported$default(r2, r0, r1)
            if (r0 == 0) goto L11
            androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNodeImpl28
            r0.<init>(r3, r4, r5, r6)
            androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode) r0
            goto L19
        L11:
            androidx.compose.foundation.text.input.internal.selection.AndroidTextFieldMagnifier_androidKt$textFieldMagnifierNode$1 r3 = new androidx.compose.foundation.text.input.internal.selection.AndroidTextFieldMagnifier_androidKt$textFieldMagnifierNode$1
            r3.<init>()
            r0 = r3
            androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode r0 = (androidx.compose.foundation.text.input.internal.selection.TextFieldMagnifierNode) r0
        L19:
            return r0
    }
}
