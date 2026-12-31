package androidx.compose.foundation.text.input.internal;
/* compiled from: EditorInfo.android.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002\u001a@\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, d2 = {"hasFlag", "", "bits", "", "flag", "update", "", "Landroid/view/inputmethod/EditorInfo;", "text", "", "selection", "Landroidx/compose/ui/text/TextRange;", "imeOptions", "Landroidx/compose/ui/text/input/ImeOptions;", "contentMimeTypes", "", "", "update-pLxbY9I", "(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;JLandroidx/compose/ui/text/input/ImeOptions;[Ljava/lang/String;)V", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class EditorInfo_androidKt {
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

    /* renamed from: update-pLxbY9I  reason: not valid java name */
    public static final void m1145updatepLxbY9I(android.view.inputmethod.EditorInfo r7, java.lang.CharSequence r8, long r9, androidx.compose.ui.text.input.ImeOptions r11, java.lang.String[] r12) {
            int r0 = r11.m5978getImeActioneUduSuo()
            androidx.compose.ui.text.input.ImeAction$Companion r1 = androidx.compose.ui.text.input.ImeAction.Companion
            int r1 = r1.m5962getDefaulteUduSuo()
            boolean r1 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r0, r1)
            r2 = 3
            r3 = 2
            r4 = 6
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L1f
            boolean r0 = r11.getSingleLine()
            if (r0 == 0) goto L1d
            goto L7f
        L1d:
            r4 = r5
            goto L7f
        L1f:
            androidx.compose.ui.text.input.ImeAction$Companion r1 = androidx.compose.ui.text.input.ImeAction.Companion
            int r1 = r1.m5966getNoneeUduSuo()
            boolean r1 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r0, r1)
            if (r1 == 0) goto L2d
            r4 = r6
            goto L7f
        L2d:
            androidx.compose.ui.text.input.ImeAction$Companion r1 = androidx.compose.ui.text.input.ImeAction.Companion
            int r1 = r1.m5964getGoeUduSuo()
            boolean r1 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r0, r1)
            if (r1 == 0) goto L3b
            r4 = r3
            goto L7f
        L3b:
            androidx.compose.ui.text.input.ImeAction$Companion r1 = androidx.compose.ui.text.input.ImeAction.Companion
            int r1 = r1.m5965getNexteUduSuo()
            boolean r1 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r0, r1)
            if (r1 == 0) goto L49
            r4 = 5
            goto L7f
        L49:
            androidx.compose.ui.text.input.ImeAction$Companion r1 = androidx.compose.ui.text.input.ImeAction.Companion
            int r1 = r1.m5967getPreviouseUduSuo()
            boolean r1 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r0, r1)
            if (r1 == 0) goto L57
            r4 = 7
            goto L7f
        L57:
            androidx.compose.ui.text.input.ImeAction$Companion r1 = androidx.compose.ui.text.input.ImeAction.Companion
            int r1 = r1.m5968getSearcheUduSuo()
            boolean r1 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r0, r1)
            if (r1 == 0) goto L65
            r4 = r2
            goto L7f
        L65:
            androidx.compose.ui.text.input.ImeAction$Companion r1 = androidx.compose.ui.text.input.ImeAction.Companion
            int r1 = r1.m5969getSendeUduSuo()
            boolean r1 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r0, r1)
            if (r1 == 0) goto L73
            r4 = 4
            goto L7f
        L73:
            androidx.compose.ui.text.input.ImeAction$Companion r1 = androidx.compose.ui.text.input.ImeAction.Companion
            int r1 = r1.m5963getDoneeUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r0, r1)
            if (r0 == 0) goto L1fe
        L7f:
            r7.imeOptions = r4
            androidx.compose.ui.text.input.PlatformImeOptions r0 = r11.getPlatformImeOptions()
            if (r0 == 0) goto L8f
            java.lang.String r0 = r0.getPrivateImeOptions()
            if (r0 == 0) goto L8f
            r7.privateImeOptions = r0
        L8f:
            androidx.compose.foundation.text.input.internal.LocaleListHelper r0 = androidx.compose.foundation.text.input.internal.LocaleListHelper.INSTANCE
            androidx.compose.ui.text.intl.LocaleList r1 = r11.getHintLocales()
            r0.setHintLocales(r7, r1)
            int r0 = r11.m5979getKeyboardTypePjHm6EE()
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r1 = r1.m6023getTextPjHm6EE()
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r0, r1)
            if (r1 == 0) goto Lab
        La8:
            r2 = r6
            goto L124
        Lab:
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r1 = r1.m6016getAsciiPjHm6EE()
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r0, r1)
            if (r1 == 0) goto Lbf
            int r0 = r7.imeOptions
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 | r1
            r7.imeOptions = r0
            goto La8
        Lbf:
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r1 = r1.m6019getNumberPjHm6EE()
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r0, r1)
            if (r1 == 0) goto Lcd
            r2 = r3
            goto L124
        Lcd:
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r1 = r1.m6022getPhonePjHm6EE()
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r0, r1)
            if (r1 == 0) goto Lda
            goto L124
        Lda:
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r1 = r1.m6025getUriPjHm6EE()
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r0, r1)
            if (r1 == 0) goto Le9
            r2 = 17
            goto L124
        Le9:
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r1 = r1.m6018getEmailPjHm6EE()
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r0, r1)
            if (r1 == 0) goto Lf8
            r2 = 33
            goto L124
        Lf8:
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r1 = r1.m6021getPasswordPjHm6EE()
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r0, r1)
            if (r1 == 0) goto L107
            r2 = 129(0x81, float:1.81E-43)
            goto L124
        L107:
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r1 = r1.m6020getNumberPasswordPjHm6EE()
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r0, r1)
            if (r1 == 0) goto L116
            r2 = 18
            goto L124
        L116:
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r1 = r1.m6017getDecimalPjHm6EE()
            boolean r0 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r0, r1)
            if (r0 == 0) goto L1f2
            r2 = 8194(0x2002, float:1.1482E-41)
        L124:
            r7.inputType = r2
            boolean r0 = r11.getSingleLine()
            if (r0 != 0) goto L152
            int r0 = r7.inputType
            boolean r0 = hasFlag(r0, r6)
            if (r0 == 0) goto L152
            int r0 = r7.inputType
            r1 = 131072(0x20000, float:1.83671E-40)
            r0 = r0 | r1
            r7.inputType = r0
            int r0 = r11.m5978getImeActioneUduSuo()
            androidx.compose.ui.text.input.ImeAction$Companion r1 = androidx.compose.ui.text.input.ImeAction.Companion
            int r1 = r1.m5962getDefaulteUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r0, r1)
            if (r0 == 0) goto L152
            int r0 = r7.imeOptions
            r1 = 1073741824(0x40000000, float:2.0)
            r0 = r0 | r1
            r7.imeOptions = r0
        L152:
            int r0 = r7.inputType
            boolean r0 = hasFlag(r0, r6)
            if (r0 == 0) goto L1a4
            int r0 = r11.m5977getCapitalizationIUNYP9k()
            androidx.compose.ui.text.input.KeyboardCapitalization$Companion r1 = androidx.compose.ui.text.input.KeyboardCapitalization.Companion
            int r1 = r1.m5994getCharactersIUNYP9k()
            boolean r1 = androidx.compose.ui.text.input.KeyboardCapitalization.m5985equalsimpl0(r0, r1)
            if (r1 == 0) goto L171
            int r0 = r7.inputType
            r0 = r0 | 4096(0x1000, float:5.74E-42)
            r7.inputType = r0
            goto L196
        L171:
            androidx.compose.ui.text.input.KeyboardCapitalization$Companion r1 = androidx.compose.ui.text.input.KeyboardCapitalization.Companion
            int r1 = r1.m5998getWordsIUNYP9k()
            boolean r1 = androidx.compose.ui.text.input.KeyboardCapitalization.m5985equalsimpl0(r0, r1)
            if (r1 == 0) goto L184
            int r0 = r7.inputType
            r0 = r0 | 8192(0x2000, float:1.148E-41)
            r7.inputType = r0
            goto L196
        L184:
            androidx.compose.ui.text.input.KeyboardCapitalization$Companion r1 = androidx.compose.ui.text.input.KeyboardCapitalization.Companion
            int r1 = r1.m5996getSentencesIUNYP9k()
            boolean r0 = androidx.compose.ui.text.input.KeyboardCapitalization.m5985equalsimpl0(r0, r1)
            if (r0 == 0) goto L196
            int r0 = r7.inputType
            r0 = r0 | 16384(0x4000, float:2.2959E-41)
            r7.inputType = r0
        L196:
            boolean r0 = r11.getAutoCorrect()
            if (r0 == 0) goto L1a4
            int r0 = r7.inputType
            r1 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 | r1
            r7.inputType = r0
        L1a4:
            int r0 = androidx.compose.ui.text.TextRange.m5784getStartimpl(r9)
            r7.initialSelStart = r0
            int r9 = androidx.compose.ui.text.TextRange.m5779getEndimpl(r9)
            r7.initialSelEnd = r9
            androidx.core.view.inputmethod.EditorInfoCompat.setInitialSurroundingText(r7, r8)
            if (r12 == 0) goto L1b8
            androidx.core.view.inputmethod.EditorInfoCompat.setContentMimeTypes(r7, r12)
        L1b8:
            int r8 = r7.imeOptions
            r9 = 33554432(0x2000000, float:9.403955E-38)
            r8 = r8 | r9
            r7.imeOptions = r8
            boolean r8 = androidx.compose.foundation.text.handwriting.StylusHandwriting_androidKt.isStylusHandwritingSupported()
            if (r8 == 0) goto L1ee
            int r8 = r11.m5979getKeyboardTypePjHm6EE()
            androidx.compose.ui.text.input.KeyboardType$Companion r9 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r9 = r9.m6021getPasswordPjHm6EE()
            boolean r8 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r8, r9)
            if (r8 != 0) goto L1ee
            int r8 = r11.m5979getKeyboardTypePjHm6EE()
            androidx.compose.ui.text.input.KeyboardType$Companion r9 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r9 = r9.m6020getNumberPasswordPjHm6EE()
            boolean r8 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r8, r9)
            if (r8 != 0) goto L1ee
            androidx.core.view.inputmethod.EditorInfoCompat.setStylusHandwritingEnabled(r7, r6)
            androidx.compose.foundation.text.input.internal.EditorInfoApi34 r8 = androidx.compose.foundation.text.input.internal.EditorInfoApi34.INSTANCE
            r8.setHandwritingGestures(r7)
            goto L1f1
        L1ee:
            androidx.core.view.inputmethod.EditorInfoCompat.setStylusHandwritingEnabled(r7, r5)
        L1f1:
            return
        L1f2:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Invalid Keyboard Type"
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L1fe:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "invalid ImeAction"
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
    }

    /* renamed from: update-pLxbY9I$default  reason: not valid java name */
    public static /* synthetic */ void m1146updatepLxbY9I$default(android.view.inputmethod.EditorInfo r6, java.lang.CharSequence r7, long r8, androidx.compose.ui.text.input.ImeOptions r10, java.lang.String[] r11, int r12, java.lang.Object r13) {
            r12 = r12 & 8
            if (r12 == 0) goto L5
            r11 = 0
        L5:
            r5 = r11
            r0 = r6
            r1 = r7
            r2 = r8
            r4 = r10
            m1145updatepLxbY9I(r0, r1, r2, r4, r5)
            return
    }
}
