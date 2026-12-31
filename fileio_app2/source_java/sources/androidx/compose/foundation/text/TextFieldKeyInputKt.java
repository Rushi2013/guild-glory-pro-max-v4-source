package androidx.compose.foundation.text;
/* compiled from: TextFieldKeyInput.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001al\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, d2 = {"textFieldKeyInput", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/text/LegacyTextFieldState;", "manager", "Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "", "editable", "", "singleLine", "offsetMapping", "Landroidx/compose/ui/text/input/OffsetMapping;", "undoManager", "Landroidx/compose/foundation/text/UndoManager;", "imeAction", "Landroidx/compose/ui/text/input/ImeAction;", "textFieldKeyInput-2WJ9YEU", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/LegacyTextFieldState;Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;ZZLandroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/foundation/text/UndoManager;I)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldKeyInputKt {
    /* renamed from: textFieldKeyInput-2WJ9YEU  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m1076textFieldKeyInput2WJ9YEU(androidx.compose.ui.Modifier r11, androidx.compose.foundation.text.LegacyTextFieldState r12, androidx.compose.foundation.text.selection.TextFieldSelectionManager r13, androidx.compose.ui.text.input.TextFieldValue r14, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r15, boolean r16, boolean r17, androidx.compose.ui.text.input.OffsetMapping r18, androidx.compose.foundation.text.UndoManager r19, int r20) {
            androidx.compose.foundation.text.TextFieldKeyInputKt$textFieldKeyInput$2 r10 = new androidx.compose.foundation.text.TextFieldKeyInputKt$textFieldKeyInput$2
            r0 = r10
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r15
            r9 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function3 r10 = (kotlin.jvm.functions.Function3) r10
            r0 = 1
            r1 = 0
            r2 = r11
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.composed$default(r11, r1, r10, r0, r1)
            return r0
    }

    /* renamed from: textFieldKeyInput-2WJ9YEU$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m1077textFieldKeyInput2WJ9YEU$default(androidx.compose.ui.Modifier r11, androidx.compose.foundation.text.LegacyTextFieldState r12, androidx.compose.foundation.text.selection.TextFieldSelectionManager r13, androidx.compose.ui.text.input.TextFieldValue r14, kotlin.jvm.functions.Function1 r15, boolean r16, boolean r17, androidx.compose.ui.text.input.OffsetMapping r18, androidx.compose.foundation.text.UndoManager r19, int r20, int r21, java.lang.Object r22) {
            r0 = r21 & 8
            if (r0 == 0) goto La
            androidx.compose.foundation.text.TextFieldKeyInputKt$textFieldKeyInput$1 r0 = androidx.compose.foundation.text.TextFieldKeyInputKt$textFieldKeyInput$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r5 = r0
            goto Lb
        La:
            r5 = r15
        Lb:
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            androidx.compose.ui.Modifier r0 = m1076textFieldKeyInput2WJ9YEU(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }
}
