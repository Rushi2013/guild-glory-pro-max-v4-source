package androidx.compose.ui.input.pointer;
/* compiled from: PointerIcon.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u000e\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f\u001a\u000e\u0010\n\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0004\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\"\u0014\u0010\u0006\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0003\"\u0014\u0010\b\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0003¨\u0006\u000f"}, d2 = {"pointerIconCrosshair", "Landroidx/compose/ui/input/pointer/PointerIcon;", "getPointerIconCrosshair", "()Landroidx/compose/ui/input/pointer/PointerIcon;", "pointerIconDefault", "getPointerIconDefault", "pointerIconHand", "getPointerIconHand", "pointerIconText", "getPointerIconText", "PointerIcon", "pointerIcon", "Landroid/view/PointerIcon;", "pointerIconType", "", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerIcon_androidKt {
    private static final androidx.compose.ui.input.pointer.PointerIcon pointerIconCrosshair = null;
    private static final androidx.compose.ui.input.pointer.PointerIcon pointerIconDefault = null;
    private static final androidx.compose.ui.input.pointer.PointerIcon pointerIconHand = null;
    private static final androidx.compose.ui.input.pointer.PointerIcon pointerIconText = null;

    static {
            androidx.compose.ui.input.pointer.AndroidPointerIconType r0 = new androidx.compose.ui.input.pointer.AndroidPointerIconType
            r1 = 1000(0x3e8, float:1.401E-42)
            r0.<init>(r1)
            androidx.compose.ui.input.pointer.PointerIcon r0 = (androidx.compose.ui.input.pointer.PointerIcon) r0
            androidx.compose.ui.input.pointer.PointerIcon_androidKt.pointerIconDefault = r0
            androidx.compose.ui.input.pointer.AndroidPointerIconType r0 = new androidx.compose.ui.input.pointer.AndroidPointerIconType
            r1 = 1007(0x3ef, float:1.411E-42)
            r0.<init>(r1)
            androidx.compose.ui.input.pointer.PointerIcon r0 = (androidx.compose.ui.input.pointer.PointerIcon) r0
            androidx.compose.ui.input.pointer.PointerIcon_androidKt.pointerIconCrosshair = r0
            androidx.compose.ui.input.pointer.AndroidPointerIconType r0 = new androidx.compose.ui.input.pointer.AndroidPointerIconType
            r1 = 1008(0x3f0, float:1.413E-42)
            r0.<init>(r1)
            androidx.compose.ui.input.pointer.PointerIcon r0 = (androidx.compose.ui.input.pointer.PointerIcon) r0
            androidx.compose.ui.input.pointer.PointerIcon_androidKt.pointerIconText = r0
            androidx.compose.ui.input.pointer.AndroidPointerIconType r0 = new androidx.compose.ui.input.pointer.AndroidPointerIconType
            r1 = 1002(0x3ea, float:1.404E-42)
            r0.<init>(r1)
            androidx.compose.ui.input.pointer.PointerIcon r0 = (androidx.compose.ui.input.pointer.PointerIcon) r0
            androidx.compose.ui.input.pointer.PointerIcon_androidKt.pointerIconHand = r0
            return
    }

    public static final androidx.compose.ui.input.pointer.PointerIcon PointerIcon(int r1) {
            androidx.compose.ui.input.pointer.AndroidPointerIconType r0 = new androidx.compose.ui.input.pointer.AndroidPointerIconType
            r0.<init>(r1)
            androidx.compose.ui.input.pointer.PointerIcon r0 = (androidx.compose.ui.input.pointer.PointerIcon) r0
            return r0
    }

    public static final androidx.compose.ui.input.pointer.PointerIcon PointerIcon(android.view.PointerIcon r1) {
            androidx.compose.ui.input.pointer.AndroidPointerIcon r0 = new androidx.compose.ui.input.pointer.AndroidPointerIcon
            r0.<init>(r1)
            androidx.compose.ui.input.pointer.PointerIcon r0 = (androidx.compose.ui.input.pointer.PointerIcon) r0
            return r0
    }

    public static final androidx.compose.ui.input.pointer.PointerIcon getPointerIconCrosshair() {
            androidx.compose.ui.input.pointer.PointerIcon r0 = androidx.compose.ui.input.pointer.PointerIcon_androidKt.pointerIconCrosshair
            return r0
    }

    public static final androidx.compose.ui.input.pointer.PointerIcon getPointerIconDefault() {
            androidx.compose.ui.input.pointer.PointerIcon r0 = androidx.compose.ui.input.pointer.PointerIcon_androidKt.pointerIconDefault
            return r0
    }

    public static final androidx.compose.ui.input.pointer.PointerIcon getPointerIconHand() {
            androidx.compose.ui.input.pointer.PointerIcon r0 = androidx.compose.ui.input.pointer.PointerIcon_androidKt.pointerIconHand
            return r0
    }

    public static final androidx.compose.ui.input.pointer.PointerIcon getPointerIconText() {
            androidx.compose.ui.input.pointer.PointerIcon r0 = androidx.compose.ui.input.pointer.PointerIcon_androidKt.pointerIconText
            return r0
    }
}
