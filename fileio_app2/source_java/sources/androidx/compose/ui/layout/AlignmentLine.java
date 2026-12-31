package androidx.compose.ui.layout;
/* compiled from: AlignmentLine.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \b2\u00020\u0001:\u0001\bB!\b\u0004\u0012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005R&\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\t\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/layout/AlignmentLine;", "", "merger", "Lkotlin/Function2;", "", "(Lkotlin/jvm/functions/Function2;)V", "getMerger$ui_release", "()Lkotlin/jvm/functions/Function2;", "Companion", "Landroidx/compose/ui/layout/HorizontalAlignmentLine;", "Landroidx/compose/ui/layout/VerticalAlignmentLine;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class AlignmentLine {
    public static final int $stable = 0;
    public static final androidx.compose.ui.layout.AlignmentLine.Companion Companion = null;
    public static final int Unspecified = Integer.MIN_VALUE;
    private final kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.Integer, java.lang.Integer> merger;

    /* compiled from: AlignmentLine.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/layout/AlignmentLine$Companion;", "", "()V", "Unspecified", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            androidx.compose.ui.layout.AlignmentLine$Companion r0 = new androidx.compose.ui.layout.AlignmentLine$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.layout.AlignmentLine.Companion = r0
            return
    }

    private AlignmentLine(kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, java.lang.Integer> r1) {
            r0 = this;
            r0.<init>()
            r0.merger = r1
            return
    }

    public /* synthetic */ AlignmentLine(kotlin.jvm.functions.Function2 r1, kotlin.jvm.internal.DefaultConstructorMarker r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public final kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.Integer, java.lang.Integer> getMerger$ui_release() {
            r1 = this;
            kotlin.jvm.functions.Function2<java.lang.Integer, java.lang.Integer, java.lang.Integer> r0 = r1.merger
            return r0
    }
}
