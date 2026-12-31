package androidx.compose.ui.text.input;
/* compiled from: TextFieldValue.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0012\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"getSelectedText", "Landroidx/compose/ui/text/AnnotatedString;", "Landroidx/compose/ui/text/input/TextFieldValue;", "getTextAfterSelection", "maxChars", "", "getTextBeforeSelection", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldValueKt {
    public static final androidx.compose.ui.text.AnnotatedString getSelectedText(androidx.compose.ui.text.input.TextFieldValue r3) {
            androidx.compose.ui.text.AnnotatedString r0 = r3.getAnnotatedString()
            long r1 = r3.m6031getSelectiond9O1mEE()
            androidx.compose.ui.text.AnnotatedString r3 = r0.m5635subSequence5zctL8(r1)
            return r3
    }

    public static final androidx.compose.ui.text.AnnotatedString getTextAfterSelection(androidx.compose.ui.text.input.TextFieldValue r4, int r5) {
            androidx.compose.ui.text.AnnotatedString r0 = r4.getAnnotatedString()
            long r1 = r4.m6031getSelectiond9O1mEE()
            int r1 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r1)
            long r2 = r4.m6031getSelectiond9O1mEE()
            int r2 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r2)
            int r2 = r2 + r5
            java.lang.String r4 = r4.getText()
            int r4 = r4.length()
            int r4 = java.lang.Math.min(r2, r4)
            androidx.compose.ui.text.AnnotatedString r4 = r0.subSequence(r1, r4)
            return r4
    }

    public static final androidx.compose.ui.text.AnnotatedString getTextBeforeSelection(androidx.compose.ui.text.input.TextFieldValue r3, int r4) {
            androidx.compose.ui.text.AnnotatedString r0 = r3.getAnnotatedString()
            long r1 = r3.m6031getSelectiond9O1mEE()
            int r1 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r1)
            int r1 = r1 - r4
            r4 = 0
            int r4 = java.lang.Math.max(r4, r1)
            long r1 = r3.m6031getSelectiond9O1mEE()
            int r3 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r1)
            androidx.compose.ui.text.AnnotatedString r3 = r0.subSequence(r4, r3)
            return r3
    }
}
