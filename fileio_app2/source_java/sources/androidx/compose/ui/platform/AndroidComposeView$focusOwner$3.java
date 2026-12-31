package androidx.compose.ui.platform;
/* compiled from: AndroidComposeView.android.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
/* synthetic */ class AndroidComposeView$focusOwner$3 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<androidx.compose.ui.focus.FocusDirection, java.lang.Boolean> {
    AndroidComposeView$focusOwner$3(java.lang.Object r8) {
            r7 = this;
            java.lang.Class<androidx.compose.ui.platform.AndroidComposeView> r3 = androidx.compose.ui.platform.AndroidComposeView.class
            java.lang.String r5 = "onMoveFocusInChildren-3ESFkO8(I)Z"
            r6 = 0
            r1 = 1
            java.lang.String r4 = "onMoveFocusInChildren"
            r0 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ java.lang.Boolean invoke(androidx.compose.ui.focus.FocusDirection r1) {
            r0 = this;
            androidx.compose.ui.focus.FocusDirection r1 = (androidx.compose.ui.focus.FocusDirection) r1
            int r1 = r1.m3514unboximpl()
            java.lang.Boolean r1 = r0.m5502invoke3ESFkO8(r1)
            return r1
    }

    /* renamed from: invoke-3ESFkO8  reason: not valid java name */
    public final java.lang.Boolean m5502invoke3ESFkO8(int r2) {
            r1 = this;
            java.lang.Object r0 = r1.receiver
            androidx.compose.ui.platform.AndroidComposeView r0 = (androidx.compose.ui.platform.AndroidComposeView) r0
            boolean r2 = androidx.compose.ui.platform.AndroidComposeView.m5487access$onMoveFocusInChildren3ESFkO8(r0, r2)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
