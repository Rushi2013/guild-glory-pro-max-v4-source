package androidx.compose.foundation.text.input;
/* compiled from: TextFieldState.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a&\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\n\u0010\u000b\u001a\u00020\f*\u00020\u0001\u001a\u0012\u0010\r\u001a\u00020\f*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0006\u001a\u0012\u0010\u000f\u001a\u00020\f*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, d2 = {"TextFieldState", "Landroidx/compose/foundation/text/input/TextFieldState;", "initialValue", "Landroidx/compose/ui/text/input/TextFieldValue;", "rememberTextFieldState", "initialText", "", "initialSelection", "Landroidx/compose/ui/text/TextRange;", "rememberTextFieldState-Le-punE", "(Ljava/lang/String;JLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/text/input/TextFieldState;", "clearText", "", "setTextAndPlaceCursorAtEnd", "text", "setTextAndSelectAll", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldStateKt {
    public static final androidx.compose.foundation.text.input.TextFieldState TextFieldState(androidx.compose.ui.text.input.TextFieldValue r4) {
            androidx.compose.foundation.text.input.TextFieldState r0 = new androidx.compose.foundation.text.input.TextFieldState
            java.lang.String r1 = r4.getText()
            long r2 = r4.m6031getSelectiond9O1mEE()
            r4 = 0
            r0.<init>(r1, r2, r4)
            return r0
    }

    public static final void clearText(androidx.compose.foundation.text.input.TextFieldState r3) {
            androidx.compose.foundation.text.input.TextFieldBuffer r0 = r3.startEdit()
            int r1 = r0.getLength()     // Catch: java.lang.Throwable -> L16
            r2 = 0
            androidx.compose.foundation.text.input.TextFieldBufferKt.delete(r0, r2, r1)     // Catch: java.lang.Throwable -> L16
            androidx.compose.foundation.text.input.TextFieldBufferKt.placeCursorAtEnd(r0)     // Catch: java.lang.Throwable -> L16
            r3.commitEdit(r0)     // Catch: java.lang.Throwable -> L16
            r3.finishEditing()
            return
        L16:
            r0 = move-exception
            r3.finishEditing()
            throw r0
    }

    /* renamed from: rememberTextFieldState-Le-punE  reason: not valid java name */
    public static final androidx.compose.foundation.text.input.TextFieldState m1112rememberTextFieldStateLepunE(java.lang.String r7, long r8, androidx.compose.runtime.Composer r10, int r11, int r12) {
            java.lang.String r0 = "C(rememberTextFieldState)P(1,0:c#ui.text.TextRange)620@26335L53,620@26288L100:TextFieldState.kt#hp9ohv"
            r1 = 1125389485(0x431414ad, float:148.08076)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r1, r0)
            r0 = r12 & 1
            if (r0 == 0) goto Le
            java.lang.String r7 = ""
        Le:
            r12 = r12 & 2
            if (r12 == 0) goto L1a
            int r8 = r7.length()
            long r8 = androidx.compose.ui.text.TextRangeKt.TextRange(r8)
        L1a:
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L26
            r12 = -1
            java.lang.String r0 = "androidx.compose.foundation.text.input.rememberTextFieldState (TextFieldState.kt:620)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r11, r12, r0)
        L26:
            r12 = 0
            java.lang.Object[] r0 = new java.lang.Object[r12]
            androidx.compose.foundation.text.input.TextFieldState$Saver r1 = androidx.compose.foundation.text.input.TextFieldState.Saver.INSTANCE
            androidx.compose.runtime.saveable.Saver r1 = (androidx.compose.runtime.saveable.Saver) r1
            r2 = 975793873(0x3a296ed1, float:6.4633513E-4)
            java.lang.String r3 = "CC(remember):TextFieldState.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r10, r2, r3)
            r2 = r11 & 14
            r2 = r2 ^ 6
            r3 = 4
            r4 = 1
            if (r2 <= r3) goto L43
            boolean r2 = r10.changed(r7)
            if (r2 != 0) goto L47
        L43:
            r2 = r11 & 6
            if (r2 != r3) goto L49
        L47:
            r2 = r4
            goto L4a
        L49:
            r2 = r12
        L4a:
            r3 = r11 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r5 = 32
            if (r3 <= r5) goto L58
            boolean r3 = r10.changed(r8)
            if (r3 != 0) goto L5c
        L58:
            r11 = r11 & 48
            if (r11 != r5) goto L5d
        L5c:
            r12 = r4
        L5d:
            r11 = r2 | r12
            java.lang.Object r12 = r10.rememberedValue()
            if (r11 != 0) goto L6d
            androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r11 = r11.getEmpty()
            if (r12 != r11) goto L78
        L6d:
            androidx.compose.foundation.text.input.TextFieldStateKt$rememberTextFieldState$1$1 r11 = new androidx.compose.foundation.text.input.TextFieldStateKt$rememberTextFieldState$1$1
            r11.<init>(r7, r8)
            r12 = r11
            kotlin.jvm.functions.Function0 r12 = (kotlin.jvm.functions.Function0) r12
            r10.updateRememberedValue(r12)
        L78:
            r3 = r12
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            r5 = 48
            r6 = 4
            r2 = 0
            r4 = r10
            java.lang.Object r7 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r0, r1, r2, r3, r4, r5, r6)
            androidx.compose.foundation.text.input.TextFieldState r7 = (androidx.compose.foundation.text.input.TextFieldState) r7
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L92
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L92:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r10)
            return r7
    }

    public static final void setTextAndPlaceCursorAtEnd(androidx.compose.foundation.text.input.TextFieldState r3, java.lang.String r4) {
            androidx.compose.foundation.text.input.TextFieldBuffer r0 = r3.startEdit()
            int r1 = r0.getLength()     // Catch: java.lang.Throwable -> L18
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: java.lang.Throwable -> L18
            r2 = 0
            r0.replace(r2, r1, r4)     // Catch: java.lang.Throwable -> L18
            androidx.compose.foundation.text.input.TextFieldBufferKt.placeCursorAtEnd(r0)     // Catch: java.lang.Throwable -> L18
            r3.commitEdit(r0)     // Catch: java.lang.Throwable -> L18
            r3.finishEditing()
            return
        L18:
            r4 = move-exception
            r3.finishEditing()
            throw r4
    }

    public static final void setTextAndSelectAll(androidx.compose.foundation.text.input.TextFieldState r3, java.lang.String r4) {
            androidx.compose.foundation.text.input.TextFieldBuffer r0 = r3.startEdit()
            int r1 = r0.getLength()     // Catch: java.lang.Throwable -> L18
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: java.lang.Throwable -> L18
            r2 = 0
            r0.replace(r2, r1, r4)     // Catch: java.lang.Throwable -> L18
            androidx.compose.foundation.text.input.TextFieldBufferKt.selectAll(r0)     // Catch: java.lang.Throwable -> L18
            r3.commitEdit(r0)     // Catch: java.lang.Throwable -> L18
            r3.finishEditing()
            return
        L18:
            r4 = move-exception
            r3.finishEditing()
            throw r4
    }
}
