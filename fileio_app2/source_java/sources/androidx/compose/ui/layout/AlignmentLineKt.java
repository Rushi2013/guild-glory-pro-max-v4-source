package androidx.compose.ui.layout;
/* compiled from: AlignmentLine.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0000\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003¨\u0006\u000b"}, d2 = {"FirstBaseline", "Landroidx/compose/ui/layout/HorizontalAlignmentLine;", "getFirstBaseline", "()Landroidx/compose/ui/layout/HorizontalAlignmentLine;", "LastBaseline", "getLastBaseline", "merge", "", "Landroidx/compose/ui/layout/AlignmentLine;", "position1", "position2", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AlignmentLineKt {
    private static final androidx.compose.ui.layout.HorizontalAlignmentLine FirstBaseline = null;
    private static final androidx.compose.ui.layout.HorizontalAlignmentLine LastBaseline = null;

    static {
            androidx.compose.ui.layout.HorizontalAlignmentLine r0 = new androidx.compose.ui.layout.HorizontalAlignmentLine
            androidx.compose.ui.layout.AlignmentLineKt$FirstBaseline$1 r1 = androidx.compose.ui.layout.AlignmentLineKt$FirstBaseline$1.INSTANCE
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r0.<init>(r1)
            androidx.compose.ui.layout.AlignmentLineKt.FirstBaseline = r0
            androidx.compose.ui.layout.HorizontalAlignmentLine r0 = new androidx.compose.ui.layout.HorizontalAlignmentLine
            androidx.compose.ui.layout.AlignmentLineKt$LastBaseline$1 r1 = androidx.compose.ui.layout.AlignmentLineKt$LastBaseline$1.INSTANCE
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r0.<init>(r1)
            androidx.compose.ui.layout.AlignmentLineKt.LastBaseline = r0
            return
    }

    public static final androidx.compose.ui.layout.HorizontalAlignmentLine getFirstBaseline() {
            androidx.compose.ui.layout.HorizontalAlignmentLine r0 = androidx.compose.ui.layout.AlignmentLineKt.FirstBaseline
            return r0
    }

    public static final androidx.compose.ui.layout.HorizontalAlignmentLine getLastBaseline() {
            androidx.compose.ui.layout.HorizontalAlignmentLine r0 = androidx.compose.ui.layout.AlignmentLineKt.LastBaseline
            return r0
    }

    public static final int merge(androidx.compose.ui.layout.AlignmentLine r0, int r1, int r2) {
            kotlin.jvm.functions.Function2 r0 = r0.getMerger$ui_release()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r0 = r0.invoke(r1, r2)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            return r0
    }
}
