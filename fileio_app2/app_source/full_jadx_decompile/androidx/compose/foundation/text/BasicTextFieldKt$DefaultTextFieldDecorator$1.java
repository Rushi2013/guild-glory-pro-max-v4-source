package androidx.compose.foundation.text;
/* compiled from: BasicTextField.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0004H\u000b"}, d2 = {"<anonymous>", "", "it", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BasicTextFieldKt$DefaultTextFieldDecorator$1 implements androidx.compose.foundation.text.input.TextFieldDecorator {
    public static final androidx.compose.foundation.text.BasicTextFieldKt$DefaultTextFieldDecorator$1 INSTANCE = null;

    static {
            androidx.compose.foundation.text.BasicTextFieldKt$DefaultTextFieldDecorator$1 r0 = new androidx.compose.foundation.text.BasicTextFieldKt$DefaultTextFieldDecorator$1
            r0.<init>()
            androidx.compose.foundation.text.BasicTextFieldKt$DefaultTextFieldDecorator$1.INSTANCE = r0
            return
    }

    BasicTextFieldKt$DefaultTextFieldDecorator$1() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.foundation.text.input.TextFieldDecorator
    public final void Decoration(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r5, androidx.compose.runtime.Composer r6, int r7) {
            r4 = this;
            r0 = -1669748801(0xffffffff9c79a7bf, float:-8.2603996E-22)
            androidx.compose.runtime.Composer r6 = r6.startRestartGroup(r0)
            java.lang.String r1 = "C(Decoration)488@23314L4:BasicTextField.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r6, r1)
            r1 = r7 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r6.changedInstance(r5)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r7
            goto L1c
        L1b:
            r1 = r7
        L1c:
            r2 = r7 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r6.changed(r4)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r1 & 19
            r3 = 18
            if (r2 != r3) goto L3d
            boolean r2 = r6.getSkipping()
            if (r2 != 0) goto L39
            goto L3d
        L39:
            r6.skipToGroupEnd()
            goto L5b
        L3d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L49
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.text.DefaultTextFieldDecorator.<no name provided>.Decoration (BasicTextField.kt:488)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L49:
            r0 = r1 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5.invoke(r6, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L5b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L5b:
            androidx.compose.runtime.ScopeUpdateScope r6 = r6.endRestartGroup()
            if (r6 == 0) goto L6b
            androidx.compose.foundation.text.BasicTextFieldKt$DefaultTextFieldDecorator$1$Decoration$1 r0 = new androidx.compose.foundation.text.BasicTextFieldKt$DefaultTextFieldDecorator$1$Decoration$1
            r0.<init>(r4, r5, r7)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r6.updateScope(r0)
        L6b:
            return
    }
}
