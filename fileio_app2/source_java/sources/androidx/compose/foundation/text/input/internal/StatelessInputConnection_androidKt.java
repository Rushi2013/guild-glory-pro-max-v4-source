package androidx.compose.foundation.text.input.internal;
/* compiled from: StatelessInputConnection.android.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\b\u001a\u00020\t*\u00020\nH\u0002\u001a\u0016\u0010\u000b\u001a\u00020\f*\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0003\u001a\u00020\u00048\u0000X\u0081T¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0006\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"DEBUG_CLASS", "", "EXTRA_INPUT_CONTENT_INFO", "SIC_DEBUG", "", "getSIC_DEBUG$annotations", "()V", "STATELESS_TAG", "toExtractedText", "Landroid/view/inputmethod/ExtractedText;", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "toTransferableContent", "Landroidx/compose/foundation/content/TransferableContent;", "Landroidx/core/view/inputmethod/InputContentInfoCompat;", "extras", "Landroid/os/Bundle;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class StatelessInputConnection_androidKt {
    private static final java.lang.String DEBUG_CLASS = "StatelessInputConnection";
    private static final java.lang.String EXTRA_INPUT_CONTENT_INFO = "EXTRA_INPUT_CONTENT_INFO";
    public static final boolean SIC_DEBUG = false;
    private static final java.lang.String STATELESS_TAG = "StatelessIC";

    public static final /* synthetic */ android.view.inputmethod.ExtractedText access$toExtractedText(androidx.compose.foundation.text.input.TextFieldCharSequence r0) {
            android.view.inputmethod.ExtractedText r0 = toExtractedText(r0)
            return r0
    }

    public static /* synthetic */ void getSIC_DEBUG$annotations() {
            return
    }

    private static final android.view.inputmethod.ExtractedText toExtractedText(androidx.compose.foundation.text.input.TextFieldCharSequence r5) {
            android.view.inputmethod.ExtractedText r0 = new android.view.inputmethod.ExtractedText
            r0.<init>()
            r1 = r5
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r0.text = r1
            r2 = 0
            r0.startOffset = r2
            int r3 = r5.length()
            r0.partialEndOffset = r3
            r3 = -1
            r0.partialStartOffset = r3
            long r3 = r5.m1108getSelectiond9O1mEE()
            int r3 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r3)
            r0.selectionStart = r3
            long r3 = r5.m1108getSelectiond9O1mEE()
            int r5 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r3)
            r0.selectionEnd = r5
            r5 = 2
            r3 = 0
            r4 = 10
            boolean r5 = kotlin.text.StringsKt.contains$default(r1, r4, r2, r5, r3)
            r5 = r5 ^ 1
            r0.flags = r5
            return r0
    }

    public static final androidx.compose.foundation.content.TransferableContent toTransferableContent(androidx.core.view.inputmethod.InputContentInfoCompat r10, android.os.Bundle r11) {
            android.content.ClipData r0 = new android.content.ClipData
            android.content.ClipDescription r1 = r10.getDescription()
            android.content.ClipData$Item r2 = new android.content.ClipData$Item
            android.net.Uri r3 = r10.getContentUri()
            r2.<init>(r3)
            r0.<init>(r1, r2)
            androidx.compose.ui.platform.ClipEntry r5 = androidx.compose.ui.platform.AndroidClipboardManager_androidKt.toClipEntry(r0)
            androidx.compose.foundation.content.TransferableContent$Source$Companion r0 = androidx.compose.foundation.content.TransferableContent.Source.Companion
            int r7 = r0.m338getKeyboardkB6V9T0()
            android.content.ClipDescription r0 = r10.getDescription()
            androidx.compose.ui.platform.ClipMetadata r6 = androidx.compose.ui.platform.AndroidClipboardManager_androidKt.toClipMetadata(r0)
            androidx.compose.foundation.content.PlatformTransferableContent r8 = new androidx.compose.foundation.content.PlatformTransferableContent
            android.net.Uri r10 = r10.getLinkUri()
            if (r11 != 0) goto L2e
            android.os.Bundle r11 = android.os.Bundle.EMPTY
        L2e:
            r8.<init>(r10, r11)
            androidx.compose.foundation.content.TransferableContent r10 = new androidx.compose.foundation.content.TransferableContent
            r9 = 0
            r4 = r10
            r4.<init>(r5, r6, r7, r8, r9)
            return r10
    }
}
