package androidx.compose.ui.input.pointer;
/* compiled from: PointerIcon.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"pointerHoverIcon", "Landroidx/compose/ui/Modifier;", "icon", "Landroidx/compose/ui/input/pointer/PointerIcon;", "overrideDescendants", "", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PointerIconKt {
    public static final androidx.compose.ui.Modifier pointerHoverIcon(androidx.compose.ui.Modifier r1, androidx.compose.ui.input.pointer.PointerIcon r2, boolean r3) {
            androidx.compose.ui.input.pointer.PointerHoverIconModifierElement r0 = new androidx.compose.ui.input.pointer.PointerHoverIconModifierElement
            r0.<init>(r2, r3)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            return r1
    }

    public static /* synthetic */ androidx.compose.ui.Modifier pointerHoverIcon$default(androidx.compose.ui.Modifier r0, androidx.compose.ui.input.pointer.PointerIcon r1, boolean r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            androidx.compose.ui.Modifier r0 = pointerHoverIcon(r0, r1, r2)
            return r0
    }
}
