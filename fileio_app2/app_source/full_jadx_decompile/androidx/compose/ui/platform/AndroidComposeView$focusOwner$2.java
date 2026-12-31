package androidx.compose.ui.platform;
/* compiled from: AndroidComposeView.android.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
/* synthetic */ class AndroidComposeView$focusOwner$2 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function2<androidx.compose.ui.focus.FocusDirection, androidx.compose.ui.geometry.Rect, java.lang.Boolean> {
    AndroidComposeView$focusOwner$2(java.lang.Object r8) {
            r7 = this;
            java.lang.Class<androidx.compose.ui.platform.AndroidComposeView> r3 = androidx.compose.ui.platform.AndroidComposeView.class
            java.lang.String r5 = "onRequestFocusForOwner-7o62pno(Landroidx/compose/ui/focus/FocusDirection;Landroidx/compose/ui/geometry/Rect;)Z"
            r6 = 0
            r1 = 2
            java.lang.String r4 = "onRequestFocusForOwner"
            r0 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Boolean invoke(androidx.compose.ui.focus.FocusDirection r1, androidx.compose.ui.geometry.Rect r2) {
            r0 = this;
            androidx.compose.ui.focus.FocusDirection r1 = (androidx.compose.ui.focus.FocusDirection) r1
            androidx.compose.ui.geometry.Rect r2 = (androidx.compose.ui.geometry.Rect) r2
            java.lang.Boolean r1 = r0.m5501invoke7o62pno(r1, r2)
            return r1
    }

    /* renamed from: invoke-7o62pno  reason: not valid java name */
    public final java.lang.Boolean m5501invoke7o62pno(androidx.compose.ui.focus.FocusDirection r2, androidx.compose.ui.geometry.Rect r3) {
            r1 = this;
            java.lang.Object r0 = r1.receiver
            androidx.compose.ui.platform.AndroidComposeView r0 = (androidx.compose.ui.platform.AndroidComposeView) r0
            boolean r2 = androidx.compose.ui.platform.AndroidComposeView.m5488access$onRequestFocusForOwner7o62pno(r0, r2, r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
