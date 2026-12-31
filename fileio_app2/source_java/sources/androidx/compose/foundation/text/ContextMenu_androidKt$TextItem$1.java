package androidx.compose.foundation.text;
/* compiled from: ContextMenu.android.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "(Landroidx/compose/runtime/Composer;I)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0}, xi = 176)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContextMenu_androidKt$TextItem$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, java.lang.String> {
    final /* synthetic */ androidx.compose.foundation.text.TextContextMenuItems $label;

    public ContextMenu_androidKt$TextItem$1(androidx.compose.foundation.text.TextContextMenuItems r1) {
            r0 = this;
            r0.$label = r1
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.String invoke(androidx.compose.runtime.Composer r1, java.lang.Integer r2) {
            r0 = this;
            androidx.compose.runtime.Composer r1 = (androidx.compose.runtime.Composer) r1
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r1 = r0.invoke(r1, r2)
            return r1
    }

    public final java.lang.String invoke(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            r0 = -1451087197(0xffffffffa9822aa3, float:-5.780556E-14)
            r4.startReplaceGroup(r0)
            java.lang.String r1 = "C98@3354L16:ContextMenu.android.kt#423gt5"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r1)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L17
            r1 = -1
            java.lang.String r2 = "androidx.compose.foundation.text.TextItem.<anonymous> (ContextMenu.android.kt:98)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r5, r1, r2)
        L17:
            androidx.compose.foundation.text.TextContextMenuItems r5 = r3.$label
            r0 = 0
            java.lang.String r5 = r5.resolvedString(r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L27
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L27:
            r4.endReplaceGroup()
            return r5
    }
}
