package androidx.compose.ui.platform;
/* compiled from: AndroidComposeView.android.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
/* synthetic */ class AndroidComposeView$focusOwner$5 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<androidx.compose.ui.geometry.Rect> {
    AndroidComposeView$focusOwner$5(java.lang.Object r8) {
            r7 = this;
            java.lang.Class<androidx.compose.ui.platform.AndroidComposeView> r3 = androidx.compose.ui.platform.AndroidComposeView.class
            java.lang.String r5 = "onFetchFocusRect()Landroidx/compose/ui/geometry/Rect;"
            r6 = 0
            r1 = 0
            java.lang.String r4 = "onFetchFocusRect"
            r0 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final androidx.compose.ui.geometry.Rect invoke() {
            r1 = this;
            java.lang.Object r0 = r1.receiver
            androidx.compose.ui.platform.AndroidComposeView r0 = (androidx.compose.ui.platform.AndroidComposeView) r0
            androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.platform.AndroidComposeView.access$onFetchFocusRect(r0)
            return r0
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ androidx.compose.ui.geometry.Rect invoke() {
            r1 = this;
            androidx.compose.ui.geometry.Rect r0 = r1.invoke()
            return r0
    }
}
