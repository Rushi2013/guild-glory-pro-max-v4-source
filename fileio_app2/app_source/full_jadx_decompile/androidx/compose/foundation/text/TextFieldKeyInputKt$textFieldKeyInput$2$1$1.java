package androidx.compose.foundation.text;
/* compiled from: TextFieldKeyInput.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
/* synthetic */ class TextFieldKeyInputKt$textFieldKeyInput$2$1$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<androidx.compose.ui.input.key.KeyEvent, java.lang.Boolean> {
    TextFieldKeyInputKt$textFieldKeyInput$2$1$1(java.lang.Object r8) {
            r7 = this;
            java.lang.Class<androidx.compose.foundation.text.TextFieldKeyInput> r3 = androidx.compose.foundation.text.TextFieldKeyInput.class
            java.lang.String r5 = "process-ZmokQxo(Landroid/view/KeyEvent;)Z"
            r6 = 0
            r1 = 1
            java.lang.String r4 = "process"
            r0 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ java.lang.Boolean invoke(androidx.compose.ui.input.key.KeyEvent r1) {
            r0 = this;
            androidx.compose.ui.input.key.KeyEvent r1 = (androidx.compose.ui.input.key.KeyEvent) r1
            android.view.KeyEvent r1 = r1.m4893unboximpl()
            java.lang.Boolean r1 = r0.m1078invokeZmokQxo(r1)
            return r1
    }

    /* renamed from: invoke-ZmokQxo  reason: not valid java name */
    public final java.lang.Boolean m1078invokeZmokQxo(android.view.KeyEvent r2) {
            r1 = this;
            java.lang.Object r0 = r1.receiver
            androidx.compose.foundation.text.TextFieldKeyInput r0 = (androidx.compose.foundation.text.TextFieldKeyInput) r0
            boolean r2 = r0.m1075processZmokQxo(r2)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
