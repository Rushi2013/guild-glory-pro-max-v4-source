package androidx.compose.foundation.text.input.internal;
/* compiled from: LegacyPlatformTextInputServiceAdapter.android.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\f\u001a\u00020\rH\u0000\u001a\f\u0010\u000e\u001a\u00020\u000f*\u00020\u0010H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"0\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0011"}, d2 = {"DEBUG_CLASS", "", "inputMethodManagerFactory", "Lkotlin/Function1;", "Landroid/view/View;", "Landroidx/compose/foundation/text/input/internal/InputMethodManager;", "getInputMethodManagerFactory$annotations", "()V", "getInputMethodManagerFactory", "()Lkotlin/jvm/functions/Function1;", "setInputMethodManagerFactory", "(Lkotlin/jvm/functions/Function1;)V", "createLegacyPlatformTextInputServiceAdapter", "Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter;", "updateWithEmojiCompat", "", "Landroid/view/inputmethod/EditorInfo;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LegacyPlatformTextInputServiceAdapter_androidKt {
    private static final java.lang.String DEBUG_CLASS = "AndroidLegacyPlatformTextInputServiceAdapter";
    private static kotlin.jvm.functions.Function1<? super android.view.View, ? extends androidx.compose.foundation.text.input.internal.InputMethodManager> inputMethodManagerFactory;

    static {
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1 r0 = androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter_androidKt.inputMethodManagerFactory = r0
            return
    }

    public static final /* synthetic */ void access$updateWithEmojiCompat(android.view.inputmethod.EditorInfo r0) {
            updateWithEmojiCompat(r0)
            return
    }

    public static final androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter createLegacyPlatformTextInputServiceAdapter() {
            androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter r0 = new androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter
            r0.<init>()
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter r0 = (androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter) r0
            return r0
    }

    public static final kotlin.jvm.functions.Function1<android.view.View, androidx.compose.foundation.text.input.internal.InputMethodManager> getInputMethodManagerFactory() {
            kotlin.jvm.functions.Function1<? super android.view.View, ? extends androidx.compose.foundation.text.input.internal.InputMethodManager> r0 = androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter_androidKt.inputMethodManagerFactory
            return r0
    }

    public static /* synthetic */ void getInputMethodManagerFactory$annotations() {
            return
    }

    public static final void setInputMethodManagerFactory(kotlin.jvm.functions.Function1<? super android.view.View, ? extends androidx.compose.foundation.text.input.internal.InputMethodManager> r0) {
            androidx.compose.foundation.text.input.internal.LegacyPlatformTextInputServiceAdapter_androidKt.inputMethodManagerFactory = r0
            return
    }

    private static final void updateWithEmojiCompat(android.view.inputmethod.EditorInfo r1) {
            boolean r0 = androidx.emoji2.text.EmojiCompat.isConfigured()
            if (r0 != 0) goto L7
            return
        L7:
            androidx.emoji2.text.EmojiCompat r0 = androidx.emoji2.text.EmojiCompat.get()
            r0.updateEditorInfo(r1)
            return
    }
}
