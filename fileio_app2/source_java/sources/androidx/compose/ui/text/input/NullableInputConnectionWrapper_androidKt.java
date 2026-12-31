package androidx.compose.ui.text.input;
/* compiled from: NullableInputConnectionWrapper.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u001a$\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¨\u0006\u0007"}, d2 = {"NullableInputConnectionWrapper", "Landroidx/compose/ui/text/input/NullableInputConnectionWrapper;", "delegate", "Landroid/view/inputmethod/InputConnection;", "onConnectionClosed", "Lkotlin/Function1;", "", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NullableInputConnectionWrapper_androidKt {
    public static final androidx.compose.ui.text.input.NullableInputConnectionWrapper NullableInputConnectionWrapper(android.view.inputmethod.InputConnection r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.NullableInputConnectionWrapper, kotlin.Unit> r3) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Le
            androidx.compose.ui.text.input.NullableInputConnectionWrapperApi34 r0 = new androidx.compose.ui.text.input.NullableInputConnectionWrapperApi34
            r0.<init>(r2, r3)
            androidx.compose.ui.text.input.NullableInputConnectionWrapper r0 = (androidx.compose.ui.text.input.NullableInputConnectionWrapper) r0
            goto L23
        Le:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 25
            if (r0 < r1) goto L1c
            androidx.compose.ui.text.input.NullableInputConnectionWrapperApi25 r0 = new androidx.compose.ui.text.input.NullableInputConnectionWrapperApi25
            r0.<init>(r2, r3)
            androidx.compose.ui.text.input.NullableInputConnectionWrapper r0 = (androidx.compose.ui.text.input.NullableInputConnectionWrapper) r0
            goto L23
        L1c:
            androidx.compose.ui.text.input.NullableInputConnectionWrapperApi24 r0 = new androidx.compose.ui.text.input.NullableInputConnectionWrapperApi24
            r0.<init>(r2, r3)
            androidx.compose.ui.text.input.NullableInputConnectionWrapper r0 = (androidx.compose.ui.text.input.NullableInputConnectionWrapper) r0
        L23:
            return r0
    }
}
