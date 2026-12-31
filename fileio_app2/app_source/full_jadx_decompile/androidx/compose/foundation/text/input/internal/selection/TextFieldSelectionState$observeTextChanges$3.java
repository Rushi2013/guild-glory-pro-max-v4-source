package androidx.compose.foundation.text.input.internal.selection;
/* compiled from: TextFieldSelectionState.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
/* synthetic */ class TextFieldSelectionState$observeTextChanges$3 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function2<androidx.compose.foundation.text.input.TextFieldCharSequence, java.lang.CharSequence, java.lang.Boolean> {
    public static final androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextChanges$3 INSTANCE = null;

    static {
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextChanges$3 r0 = new androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextChanges$3
            r0.<init>()
            androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState$observeTextChanges$3.INSTANCE = r0
            return
    }

    TextFieldSelectionState$observeTextChanges$3() {
            r6 = this;
            java.lang.Class<androidx.compose.foundation.text.input.TextFieldCharSequence> r2 = androidx.compose.foundation.text.input.TextFieldCharSequence.class
            java.lang.String r4 = "contentEquals(Ljava/lang/CharSequence;)Z"
            r5 = 0
            r1 = 2
            java.lang.String r3 = "contentEquals"
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final java.lang.Boolean invoke2(androidx.compose.foundation.text.input.TextFieldCharSequence r1, java.lang.CharSequence r2) {
            r0 = this;
            boolean r1 = r1.contentEquals(r2)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Boolean invoke(androidx.compose.foundation.text.input.TextFieldCharSequence r1, java.lang.CharSequence r2) {
            r0 = this;
            androidx.compose.foundation.text.input.TextFieldCharSequence r1 = (androidx.compose.foundation.text.input.TextFieldCharSequence) r1
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            java.lang.Boolean r1 = r0.invoke2(r1, r2)
            return r1
    }
}
