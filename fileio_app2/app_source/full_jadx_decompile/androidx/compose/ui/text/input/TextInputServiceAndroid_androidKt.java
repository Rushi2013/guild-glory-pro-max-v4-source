package androidx.compose.ui.text.input;
/* compiled from: TextInputServiceAndroid.android.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\tH\u0000\u001a\u001c\u0010\n\u001a\u00020\u000b*\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000\u001a\f\u0010\u0011\u001a\u00020\u000b*\u00020\fH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"DEBUG_CLASS", "", "hasFlag", "", "bits", "", "flag", "asExecutor", "Ljava/util/concurrent/Executor;", "Landroid/view/Choreographer;", "update", "", "Landroid/view/inputmethod/EditorInfo;", "imeOptions", "Landroidx/compose/ui/text/input/ImeOptions;", "textFieldValue", "Landroidx/compose/ui/text/input/TextFieldValue;", "updateWithEmojiCompat", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextInputServiceAndroid_androidKt {
    private static final java.lang.String DEBUG_CLASS = "TextInputServiceAndroid";

    public static /* synthetic */ void $r8$lambda$nEtFUEU03rhWZ7PGABg9OjqaO2E(java.lang.Runnable r0, long r1) {
            asExecutor$lambda$2$lambda$1(r0, r1)
            return
    }

    public static /* synthetic */ void $r8$lambda$qQ8zHHsFvyXcidaMIrvwPglQwQQ(android.view.Choreographer r0, java.lang.Runnable r1) {
            asExecutor$lambda$2(r0, r1)
            return
    }

    public static final /* synthetic */ void access$updateWithEmojiCompat(android.view.inputmethod.EditorInfo r0) {
            updateWithEmojiCompat(r0)
            return
    }

    public static final java.util.concurrent.Executor asExecutor(android.view.Choreographer r1) {
            androidx.compose.ui.text.input.TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda1 r0 = new androidx.compose.ui.text.input.TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda1
            r0.<init>(r1)
            return r0
    }

    private static final void asExecutor$lambda$2(android.view.Choreographer r1, java.lang.Runnable r2) {
            androidx.compose.ui.text.input.TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda0 r0 = new androidx.compose.ui.text.input.TextInputServiceAndroid_androidKt$$ExternalSyntheticLambda0
            r0.<init>(r2)
            r1.postFrameCallback(r0)
            return
    }

    private static final void asExecutor$lambda$2$lambda$1(java.lang.Runnable r0, long r1) {
            r0.run()
            return
    }

    private static final boolean hasFlag(int r0, int r1) {
            r0 = r0 & r1
            if (r0 != r1) goto L5
            r0 = 1
            goto L6
        L5:
            r0 = 0
        L6:
            return r0
    }

    public static final void update(android.view.inputmethod.EditorInfo r6, androidx.compose.ui.text.input.ImeOptions r7, androidx.compose.ui.text.input.TextFieldValue r8) {
            int r0 = r7.m5978getImeActioneUduSuo()
            androidx.compose.ui.text.input.ImeAction$Companion r1 = androidx.compose.ui.text.input.ImeAction.Companion
            int r1 = r1.m5962getDefaulteUduSuo()
            boolean r1 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r0, r1)
            r2 = 3
            r3 = 2
            r4 = 6
            r5 = 1
            if (r1 == 0) goto L1e
            boolean r0 = r7.getSingleLine()
            if (r0 == 0) goto L1c
            goto L7e
        L1c:
            r4 = 0
            goto L7e
        L1e:
            androidx.compose.ui.text.input.ImeAction$Companion r1 = androidx.compose.ui.text.input.ImeAction.Companion
            int r1 = r1.m5966getNoneeUduSuo()
            boolean r1 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r0, r1)
            if (r1 == 0) goto L2c
            r4 = r5
            goto L7e
        L2c:
            androidx.compose.ui.text.input.ImeAction$Companion r1 = androidx.compose.ui.text.input.ImeAction.Companion
            int r1 = r1.m5964getGoeUduSuo()
            boolean r1 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r0, r1)
            if (r1 == 0) goto L3a
            r4 = r3
            goto L7e
        L3a:
            androidx.compose.ui.text.input.ImeAction$Companion r1 = androidx.compose.ui.text.input.ImeAction.Companion
            int r1 = r1.m5965getNexteUduSuo()
            boolean r1 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r0, r1)
            if (r1 == 0) goto L48
            r4 = 5
            goto L7e
        L48:
            androidx.compose.ui.text.input.ImeAction$Companion r1 = androidx.compose.ui.text.input.ImeAction.Companion
            int r1 = r1.m5967getPreviouseUduSuo()
            boolean r1 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r0, r1)
            if (r1 == 0) goto L56
            r4 = 7
            goto L7e
        L56:
            androidx.compose.ui.text.input.ImeAction$Companion r1 = androidx.compose.ui.text.input.ImeAction.Companion
            int r1 = r1.m5968getSearcheUduSuo()
            boolean r1 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r0, r1)
            if (r1 == 0) goto L64
            r4 = r2
            goto L7e
        L64:
            androidx.compose.ui.text.input.ImeAction$Companion r1 = androidx.compose.ui.text.input.ImeAction.Companion
            int r1 = r1.m5969getSendeUduSuo()
            boolean r1 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r0, r1)
            if (r1 == 0) goto L72
            r4 = 4
            goto L7e
        L72:
            androidx.compose.ui.text.input.ImeAction$Companion r1 = androidx.compose.ui.text.input.ImeAction.Companion
            int r1 = r1.m5963getDoneeUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r0, r1)
            if (r0 == 0) goto L1da
        L7e:
            r6.imeOptions = r4
            androidx.compose.ui.text.input.PlatformImeOptions r0 = r7.getPlatformImeOptions()
            if (r0 == 0) goto L8e
            java.lang.String r0 = r0.getPrivateImeOptions()
            if (r0 == 0) goto L8e
            r6.privateImeOptions = r0
        L8e:
            int r0 = r7.m5979getKeyboardTypePjHm6EE()
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r1 = r1.m6023getTextPjHm6EE()
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r0, r1)
            if (r1 == 0) goto La2
            r6.inputType = r5
            goto L12b
        La2:
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r1 = r1.m6016getAsciiPjHm6EE()
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r0, r1)
            if (r1 == 0) goto Lb9
            r6.inputType = r5
            int r0 = r6.imeOptions
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r1
            r6.imeOptions = r0
            goto L12b
        Lb9:
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r1 = r1.m6019getNumberPjHm6EE()
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r0, r1)
            if (r1 == 0) goto Lc8
            r6.inputType = r3
            goto L12b
        Lc8:
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r1 = r1.m6022getPhonePjHm6EE()
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r0, r1)
            if (r1 == 0) goto Ld7
            r6.inputType = r2
            goto L12b
        Ld7:
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r1 = r1.m6025getUriPjHm6EE()
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r0, r1)
            if (r1 == 0) goto Le8
            r0 = 17
            r6.inputType = r0
            goto L12b
        Le8:
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r1 = r1.m6018getEmailPjHm6EE()
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r0, r1)
            if (r1 == 0) goto Lf9
            r0 = 33
            r6.inputType = r0
            goto L12b
        Lf9:
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r1 = r1.m6021getPasswordPjHm6EE()
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r0, r1)
            if (r1 == 0) goto L10a
            r0 = 129(0x81, float:1.81E-43)
            r6.inputType = r0
            goto L12b
        L10a:
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r1 = r1.m6020getNumberPasswordPjHm6EE()
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r0, r1)
            if (r1 == 0) goto L11b
            r0 = 18
            r6.inputType = r0
            goto L12b
        L11b:
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r1 = r1.m6017getDecimalPjHm6EE()
            boolean r0 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r0, r1)
            if (r0 == 0) goto L1ce
            r0 = 8194(0x2002, float:1.1482E-41)
            r6.inputType = r0
        L12b:
            boolean r0 = r7.getSingleLine()
            if (r0 != 0) goto L157
            int r0 = r6.inputType
            boolean r0 = hasFlag(r0, r5)
            if (r0 == 0) goto L157
            int r0 = r6.inputType
            r1 = 131072(0x20000, float:1.83671E-40)
            r0 = r0 | r1
            r6.inputType = r0
            int r0 = r7.m5978getImeActioneUduSuo()
            androidx.compose.ui.text.input.ImeAction$Companion r1 = androidx.compose.ui.text.input.ImeAction.Companion
            int r1 = r1.m5962getDefaulteUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r0, r1)
            if (r0 == 0) goto L157
            int r0 = r6.imeOptions
            r1 = 1073741824(0x40000000, float:2.0)
            r0 = r0 | r1
            r6.imeOptions = r0
        L157:
            int r0 = r6.inputType
            boolean r0 = hasFlag(r0, r5)
            if (r0 == 0) goto L1a9
            int r0 = r7.m5977getCapitalizationIUNYP9k()
            androidx.compose.ui.text.input.KeyboardCapitalization$Companion r1 = androidx.compose.ui.text.input.KeyboardCapitalization.Companion
            int r1 = r1.m5994getCharactersIUNYP9k()
            boolean r1 = androidx.compose.ui.text.input.KeyboardCapitalization.m5985equalsimpl0(r0, r1)
            if (r1 == 0) goto L176
            int r0 = r6.inputType
            r0 = r0 | 4096(0x1000, float:5.74E-42)
            r6.inputType = r0
            goto L19b
        L176:
            androidx.compose.ui.text.input.KeyboardCapitalization$Companion r1 = androidx.compose.ui.text.input.KeyboardCapitalization.Companion
            int r1 = r1.m5998getWordsIUNYP9k()
            boolean r1 = androidx.compose.ui.text.input.KeyboardCapitalization.m5985equalsimpl0(r0, r1)
            if (r1 == 0) goto L189
            int r0 = r6.inputType
            r0 = r0 | 8192(0x2000, float:1.148E-41)
            r6.inputType = r0
            goto L19b
        L189:
            androidx.compose.ui.text.input.KeyboardCapitalization$Companion r1 = androidx.compose.ui.text.input.KeyboardCapitalization.Companion
            int r1 = r1.m5996getSentencesIUNYP9k()
            boolean r0 = androidx.compose.ui.text.input.KeyboardCapitalization.m5985equalsimpl0(r0, r1)
            if (r0 == 0) goto L19b
            int r0 = r6.inputType
            r0 = r0 | 16384(0x4000, float:2.2959E-41)
            r6.inputType = r0
        L19b:
            boolean r7 = r7.getAutoCorrect()
            if (r7 == 0) goto L1a9
            int r7 = r6.inputType
            r0 = 32768(0x8000, float:4.5918E-41)
            r7 = r7 | r0
            r6.inputType = r7
        L1a9:
            long r0 = r8.m6031getSelectiond9O1mEE()
            int r7 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r0)
            r6.initialSelStart = r7
            long r0 = r8.m6031getSelectiond9O1mEE()
            int r7 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r0)
            r6.initialSelEnd = r7
            java.lang.String r7 = r8.getText()
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            androidx.core.view.inputmethod.EditorInfoCompat.setInitialSurroundingText(r6, r7)
            int r7 = r6.imeOptions
            r8 = 33554432(0x2000000, float:9.403955E-38)
            r7 = r7 | r8
            r6.imeOptions = r7
            return
        L1ce:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Invalid Keyboard Type"
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L1da:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "invalid ImeAction"
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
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
