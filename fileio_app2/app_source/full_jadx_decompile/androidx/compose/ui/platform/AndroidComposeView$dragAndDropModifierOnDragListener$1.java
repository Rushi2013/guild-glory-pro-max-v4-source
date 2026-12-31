package androidx.compose.ui.platform;
/* compiled from: AndroidComposeView.android.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
/* synthetic */ class AndroidComposeView$dragAndDropModifierOnDragListener$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function3<androidx.compose.ui.draganddrop.DragAndDropTransferData, androidx.compose.ui.geometry.Size, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? extends kotlin.Unit>, java.lang.Boolean> {
    AndroidComposeView$dragAndDropModifierOnDragListener$1(java.lang.Object r8) {
            r7 = this;
            java.lang.Class<androidx.compose.ui.platform.AndroidComposeView> r3 = androidx.compose.ui.platform.AndroidComposeView.class
            java.lang.String r5 = "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z"
            r6 = 0
            r1 = 3
            java.lang.String r4 = "startDrag"
            r0 = r7
            r2 = r8
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ java.lang.Boolean invoke(androidx.compose.ui.draganddrop.DragAndDropTransferData r3, androidx.compose.ui.geometry.Size r4, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? extends kotlin.Unit> r5) {
            r2 = this;
            androidx.compose.ui.draganddrop.DragAndDropTransferData r3 = (androidx.compose.ui.draganddrop.DragAndDropTransferData) r3
            androidx.compose.ui.geometry.Size r4 = (androidx.compose.ui.geometry.Size) r4
            long r0 = r4.m3673unboximpl()
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Boolean r3 = r2.m5500invoke12SF9DM(r3, r0, r5)
            return r3
    }

    /* renamed from: invoke-12SF9DM  reason: not valid java name */
    public final java.lang.Boolean m5500invoke12SF9DM(androidx.compose.ui.draganddrop.DragAndDropTransferData r2, long r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r5) {
            r1 = this;
            java.lang.Object r0 = r1.receiver
            androidx.compose.ui.platform.AndroidComposeView r0 = (androidx.compose.ui.platform.AndroidComposeView) r0
            boolean r2 = androidx.compose.ui.platform.AndroidComposeView.m5489access$startDrag12SF9DM(r0, r2, r3, r5)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
    }
}
