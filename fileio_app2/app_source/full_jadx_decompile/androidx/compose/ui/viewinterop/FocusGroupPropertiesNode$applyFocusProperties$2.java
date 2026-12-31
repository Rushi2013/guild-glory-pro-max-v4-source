package androidx.compose.ui.viewinterop;
/* compiled from: FocusGroupNode.android.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
/* synthetic */ class FocusGroupPropertiesNode$applyFocusProperties$2 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1<androidx.compose.ui.focus.FocusDirection, androidx.compose.ui.focus.FocusRequester> {
    FocusGroupPropertiesNode$applyFocusProperties$2(java.lang.Object r8) {
            r7 = this;
            java.lang.Class<androidx.compose.ui.viewinterop.FocusGroupPropertiesNode> r3 = androidx.compose.ui.viewinterop.FocusGroupPropertiesNode.class
            java.lang.String r5 = "onExit-3ESFkO8(I)Landroidx/compose/ui/focus/FocusRequester;"
            r6 = 0
            r1 = 1
            java.lang.String r4 = "onExit"
            r0 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ androidx.compose.ui.focus.FocusRequester invoke(androidx.compose.ui.focus.FocusDirection r1) {
            r0 = this;
            androidx.compose.ui.focus.FocusDirection r1 = (androidx.compose.ui.focus.FocusDirection) r1
            int r1 = r1.m3514unboximpl()
            androidx.compose.ui.focus.FocusRequester r1 = r0.m6552invoke3ESFkO8(r1)
            return r1
    }

    /* renamed from: invoke-3ESFkO8  reason: not valid java name */
    public final androidx.compose.ui.focus.FocusRequester m6552invoke3ESFkO8(int r2) {
            r1 = this;
            java.lang.Object r0 = r1.receiver
            androidx.compose.ui.viewinterop.FocusGroupPropertiesNode r0 = (androidx.compose.ui.viewinterop.FocusGroupPropertiesNode) r0
            androidx.compose.ui.focus.FocusRequester r2 = r0.m6550onExit3ESFkO8(r2)
            return r2
    }
}
