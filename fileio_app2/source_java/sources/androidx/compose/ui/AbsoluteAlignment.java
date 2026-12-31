package androidx.compose.ui;
/* compiled from: Alignment.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0007R\u001c\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u0007R\u001c\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0007R\u001c\u0010\u0011\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0002\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0002\u001a\u0004\b\u0018\u0010\u0015R\u001c\u0010\u0019\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001a\u0010\u0002\u001a\u0004\b\u001b\u0010\u0007R\u001c\u0010\u001c\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001d\u0010\u0002\u001a\u0004\b\u001e\u0010\u0007¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/AbsoluteAlignment;", "", "()V", "BottomLeft", "Landroidx/compose/ui/Alignment;", "getBottomLeft$annotations", "getBottomLeft", "()Landroidx/compose/ui/Alignment;", "BottomRight", "getBottomRight$annotations", "getBottomRight", "CenterLeft", "getCenterLeft$annotations", "getCenterLeft", "CenterRight", "getCenterRight$annotations", "getCenterRight", "Left", "Landroidx/compose/ui/Alignment$Horizontal;", "getLeft$annotations", "getLeft", "()Landroidx/compose/ui/Alignment$Horizontal;", "Right", "getRight$annotations", "getRight", "TopLeft", "getTopLeft$annotations", "getTopLeft", "TopRight", "getTopRight$annotations", "getTopRight", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AbsoluteAlignment {
    public static final int $stable = 0;
    private static final androidx.compose.ui.Alignment BottomLeft = null;
    private static final androidx.compose.ui.Alignment BottomRight = null;
    private static final androidx.compose.ui.Alignment CenterLeft = null;
    private static final androidx.compose.ui.Alignment CenterRight = null;
    public static final androidx.compose.ui.AbsoluteAlignment INSTANCE = null;
    private static final androidx.compose.ui.Alignment.Horizontal Left = null;
    private static final androidx.compose.ui.Alignment.Horizontal Right = null;
    private static final androidx.compose.ui.Alignment TopLeft = null;
    private static final androidx.compose.ui.Alignment TopRight = null;

    static {
            androidx.compose.ui.AbsoluteAlignment r0 = new androidx.compose.ui.AbsoluteAlignment
            r0.<init>()
            androidx.compose.ui.AbsoluteAlignment.INSTANCE = r0
            androidx.compose.ui.BiasAbsoluteAlignment r0 = new androidx.compose.ui.BiasAbsoluteAlignment
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.<init>(r1, r1)
            androidx.compose.ui.Alignment r0 = (androidx.compose.ui.Alignment) r0
            androidx.compose.ui.AbsoluteAlignment.TopLeft = r0
            androidx.compose.ui.BiasAbsoluteAlignment r0 = new androidx.compose.ui.BiasAbsoluteAlignment
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r2, r1)
            androidx.compose.ui.Alignment r0 = (androidx.compose.ui.Alignment) r0
            androidx.compose.ui.AbsoluteAlignment.TopRight = r0
            androidx.compose.ui.BiasAbsoluteAlignment r0 = new androidx.compose.ui.BiasAbsoluteAlignment
            r3 = 0
            r0.<init>(r1, r3)
            androidx.compose.ui.Alignment r0 = (androidx.compose.ui.Alignment) r0
            androidx.compose.ui.AbsoluteAlignment.CenterLeft = r0
            androidx.compose.ui.BiasAbsoluteAlignment r0 = new androidx.compose.ui.BiasAbsoluteAlignment
            r0.<init>(r2, r3)
            androidx.compose.ui.Alignment r0 = (androidx.compose.ui.Alignment) r0
            androidx.compose.ui.AbsoluteAlignment.CenterRight = r0
            androidx.compose.ui.BiasAbsoluteAlignment r0 = new androidx.compose.ui.BiasAbsoluteAlignment
            r0.<init>(r1, r2)
            androidx.compose.ui.Alignment r0 = (androidx.compose.ui.Alignment) r0
            androidx.compose.ui.AbsoluteAlignment.BottomLeft = r0
            androidx.compose.ui.BiasAbsoluteAlignment r0 = new androidx.compose.ui.BiasAbsoluteAlignment
            r0.<init>(r2, r2)
            androidx.compose.ui.Alignment r0 = (androidx.compose.ui.Alignment) r0
            androidx.compose.ui.AbsoluteAlignment.BottomRight = r0
            androidx.compose.ui.BiasAbsoluteAlignment$Horizontal r0 = new androidx.compose.ui.BiasAbsoluteAlignment$Horizontal
            r0.<init>(r1)
            androidx.compose.ui.Alignment$Horizontal r0 = (androidx.compose.ui.Alignment.Horizontal) r0
            androidx.compose.ui.AbsoluteAlignment.Left = r0
            androidx.compose.ui.BiasAbsoluteAlignment$Horizontal r0 = new androidx.compose.ui.BiasAbsoluteAlignment$Horizontal
            r0.<init>(r2)
            androidx.compose.ui.Alignment$Horizontal r0 = (androidx.compose.ui.Alignment.Horizontal) r0
            androidx.compose.ui.AbsoluteAlignment.Right = r0
            return
    }

    private AbsoluteAlignment() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ void getBottomLeft$annotations() {
            return
    }

    public static /* synthetic */ void getBottomRight$annotations() {
            return
    }

    public static /* synthetic */ void getCenterLeft$annotations() {
            return
    }

    public static /* synthetic */ void getCenterRight$annotations() {
            return
    }

    public static /* synthetic */ void getLeft$annotations() {
            return
    }

    public static /* synthetic */ void getRight$annotations() {
            return
    }

    public static /* synthetic */ void getTopLeft$annotations() {
            return
    }

    public static /* synthetic */ void getTopRight$annotations() {
            return
    }

    public final androidx.compose.ui.Alignment getBottomLeft() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = androidx.compose.ui.AbsoluteAlignment.BottomLeft
            return r0
    }

    public final androidx.compose.ui.Alignment getBottomRight() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = androidx.compose.ui.AbsoluteAlignment.BottomRight
            return r0
    }

    public final androidx.compose.ui.Alignment getCenterLeft() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = androidx.compose.ui.AbsoluteAlignment.CenterLeft
            return r0
    }

    public final androidx.compose.ui.Alignment getCenterRight() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = androidx.compose.ui.AbsoluteAlignment.CenterRight
            return r0
    }

    public final androidx.compose.ui.Alignment.Horizontal getLeft() {
            r1 = this;
            androidx.compose.ui.Alignment$Horizontal r0 = androidx.compose.ui.AbsoluteAlignment.Left
            return r0
    }

    public final androidx.compose.ui.Alignment.Horizontal getRight() {
            r1 = this;
            androidx.compose.ui.Alignment$Horizontal r0 = androidx.compose.ui.AbsoluteAlignment.Right
            return r0
    }

    public final androidx.compose.ui.Alignment getTopLeft() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = androidx.compose.ui.AbsoluteAlignment.TopLeft
            return r0
    }

    public final androidx.compose.ui.Alignment getTopRight() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = androidx.compose.ui.AbsoluteAlignment.TopRight
            return r0
    }
}
