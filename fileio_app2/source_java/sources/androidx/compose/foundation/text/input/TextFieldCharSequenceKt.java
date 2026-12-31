package androidx.compose.foundation.text.input;
/* compiled from: TextFieldCharSequence.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\u0003\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u0014\u0010\u0006\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\u0007"}, d2 = {"getSelectedText", "", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "getTextAfterSelection", "maxChars", "", "getTextBeforeSelection", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldCharSequenceKt {
    public static final java.lang.CharSequence getSelectedText(androidx.compose.foundation.text.input.TextFieldCharSequence r3) {
            long r0 = r3.m1108getSelectiond9O1mEE()
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r0)
            long r1 = r3.m1108getSelectiond9O1mEE()
            int r1 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r1)
            java.lang.CharSequence r3 = r3.subSequence(r0, r1)
            return r3
    }

    public static final java.lang.CharSequence getTextAfterSelection(androidx.compose.foundation.text.input.TextFieldCharSequence r3, int r4) {
            long r0 = r3.m1108getSelectiond9O1mEE()
            int r0 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r0)
            long r1 = r3.m1108getSelectiond9O1mEE()
            int r1 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r1)
            int r1 = r1 + r4
            int r4 = r3.length()
            int r4 = java.lang.Math.min(r1, r4)
            java.lang.CharSequence r3 = r3.subSequence(r0, r4)
            return r3
    }

    public static final java.lang.CharSequence getTextBeforeSelection(androidx.compose.foundation.text.input.TextFieldCharSequence r2, int r3) {
            long r0 = r2.m1108getSelectiond9O1mEE()
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r0)
            int r0 = r0 - r3
            r3 = 0
            int r3 = java.lang.Math.max(r3, r0)
            long r0 = r2.m1108getSelectiond9O1mEE()
            int r0 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r0)
            java.lang.CharSequence r2 = r2.subSequence(r3, r0)
            return r2
    }
}
