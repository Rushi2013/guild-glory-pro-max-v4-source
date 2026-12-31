package androidx.compose.foundation.text.input.internal;
/* compiled from: RecordingInputConnection.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0005\u001a\u00020\u0006*\u00020\u0007H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0080T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"DEBUG", "", "DEBUG_CLASS", "", "TAG", "toExtractedText", "Landroid/view/inputmethod/ExtractedText;", "Landroidx/compose/ui/text/input/TextFieldValue;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RecordingInputConnection_androidKt {
    public static final boolean DEBUG = false;
    private static final java.lang.String DEBUG_CLASS = "RecordingInputConnection";
    public static final java.lang.String TAG = "RecordingIC";

    public static final /* synthetic */ android.view.inputmethod.ExtractedText access$toExtractedText(androidx.compose.ui.text.input.TextFieldValue r0) {
            android.view.inputmethod.ExtractedText r0 = toExtractedText(r0)
            return r0
    }

    private static final android.view.inputmethod.ExtractedText toExtractedText(androidx.compose.ui.text.input.TextFieldValue r5) {
            android.view.inputmethod.ExtractedText r0 = new android.view.inputmethod.ExtractedText
            r0.<init>()
            java.lang.String r1 = r5.getText()
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r0.text = r1
            r1 = 0
            r0.startOffset = r1
            java.lang.String r2 = r5.getText()
            int r2 = r2.length()
            r0.partialEndOffset = r2
            r2 = -1
            r0.partialStartOffset = r2
            long r2 = r5.m6031getSelectiond9O1mEE()
            int r2 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r2)
            r0.selectionStart = r2
            long r2 = r5.m6031getSelectiond9O1mEE()
            int r2 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r2)
            r0.selectionEnd = r2
            java.lang.String r5 = r5.getText()
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r2 = 2
            r3 = 0
            r4 = 10
            boolean r5 = kotlin.text.StringsKt.contains$default(r5, r4, r1, r2, r3)
            r5 = r5 ^ 1
            r0.flags = r5
            return r0
    }
}
