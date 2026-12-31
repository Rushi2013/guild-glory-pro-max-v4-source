package androidx.compose.ui.platform;
/* compiled from: AndroidComposeView.android.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
/* synthetic */ class AndroidComposeView$focusOwner$4 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function0<kotlin.Unit> {
    AndroidComposeView$focusOwner$4(java.lang.Object r8) {
            r7 = this;
            java.lang.Class<androidx.compose.ui.platform.AndroidComposeView> r3 = androidx.compose.ui.platform.AndroidComposeView.class
            java.lang.String r5 = "onClearFocusForOwner()V"
            r6 = 0
            r1 = 0
            java.lang.String r4 = "onClearFocusForOwner"
            r0 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
            r1 = this;
            r1.invoke2()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
            r1 = this;
            java.lang.Object r0 = r1.receiver
            androidx.compose.ui.platform.AndroidComposeView r0 = (androidx.compose.ui.platform.AndroidComposeView) r0
            androidx.compose.ui.platform.AndroidComposeView.access$onClearFocusForOwner(r0)
            return
    }
}
