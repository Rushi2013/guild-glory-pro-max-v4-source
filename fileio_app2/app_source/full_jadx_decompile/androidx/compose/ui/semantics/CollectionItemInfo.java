package androidx.compose.ui.semantics;
/* compiled from: SemanticsProperties.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Landroidx/compose/ui/semantics/CollectionItemInfo;", "", "rowIndex", "", "rowSpan", "columnIndex", "columnSpan", "(IIII)V", "getColumnIndex", "()I", "getColumnSpan", "getRowIndex", "getRowSpan", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CollectionItemInfo {
    public static final int $stable = 0;
    private final int columnIndex;
    private final int columnSpan;
    private final int rowIndex;
    private final int rowSpan;

    static {
            return
    }

    public CollectionItemInfo(int r1, int r2, int r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.rowIndex = r1
            r0.rowSpan = r2
            r0.columnIndex = r3
            r0.columnSpan = r4
            return
    }

    public final int getColumnIndex() {
            r1 = this;
            int r0 = r1.columnIndex
            return r0
    }

    public final int getColumnSpan() {
            r1 = this;
            int r0 = r1.columnSpan
            return r0
    }

    public final int getRowIndex() {
            r1 = this;
            int r0 = r1.rowIndex
            return r0
    }

    public final int getRowSpan() {
            r1 = this;
            int r0 = r1.rowSpan
            return r0
    }
}
