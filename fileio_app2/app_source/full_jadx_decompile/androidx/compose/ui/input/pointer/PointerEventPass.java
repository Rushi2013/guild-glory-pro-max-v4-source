package androidx.compose.ui.input.pointer;
/* compiled from: PointerEvent.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerEventPass;", "", "(Ljava/lang/String;I)V", "Initial", "Main", "Final", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum PointerEventPass extends java.lang.Enum<androidx.compose.ui.input.pointer.PointerEventPass> {
    private static final /* synthetic */ androidx.compose.ui.input.pointer.PointerEventPass[] $VALUES = null;
    public static final androidx.compose.ui.input.pointer.PointerEventPass Final = null;
    public static final androidx.compose.ui.input.pointer.PointerEventPass Initial = null;
    public static final androidx.compose.ui.input.pointer.PointerEventPass Main = null;

    private static final /* synthetic */ androidx.compose.ui.input.pointer.PointerEventPass[] $values() {
            androidx.compose.ui.input.pointer.PointerEventPass r0 = androidx.compose.ui.input.pointer.PointerEventPass.Initial
            androidx.compose.ui.input.pointer.PointerEventPass r1 = androidx.compose.ui.input.pointer.PointerEventPass.Main
            androidx.compose.ui.input.pointer.PointerEventPass r2 = androidx.compose.ui.input.pointer.PointerEventPass.Final
            androidx.compose.ui.input.pointer.PointerEventPass[] r0 = new androidx.compose.ui.input.pointer.PointerEventPass[]{r0, r1, r2}
            return r0
    }

    static {
            androidx.compose.ui.input.pointer.PointerEventPass r0 = new androidx.compose.ui.input.pointer.PointerEventPass
            java.lang.String r1 = "Initial"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.ui.input.pointer.PointerEventPass.Initial = r0
            androidx.compose.ui.input.pointer.PointerEventPass r0 = new androidx.compose.ui.input.pointer.PointerEventPass
            java.lang.String r1 = "Main"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.ui.input.pointer.PointerEventPass.Main = r0
            androidx.compose.ui.input.pointer.PointerEventPass r0 = new androidx.compose.ui.input.pointer.PointerEventPass
            java.lang.String r1 = "Final"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.ui.input.pointer.PointerEventPass.Final = r0
            androidx.compose.ui.input.pointer.PointerEventPass[] r0 = $values()
            androidx.compose.ui.input.pointer.PointerEventPass.$VALUES = r0
            return
    }

    PointerEventPass(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.ui.input.pointer.PointerEventPass valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.ui.input.pointer.PointerEventPass> r0 = androidx.compose.ui.input.pointer.PointerEventPass.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.ui.input.pointer.PointerEventPass r1 = (androidx.compose.ui.input.pointer.PointerEventPass) r1
            return r1
    }

    public static androidx.compose.ui.input.pointer.PointerEventPass[] values() {
            androidx.compose.ui.input.pointer.PointerEventPass[] r0 = androidx.compose.ui.input.pointer.PointerEventPass.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.ui.input.pointer.PointerEventPass[] r0 = (androidx.compose.ui.input.pointer.PointerEventPass[]) r0
            return r0
    }
}
