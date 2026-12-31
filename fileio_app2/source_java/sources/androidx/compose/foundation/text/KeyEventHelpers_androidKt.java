package androidx.compose.foundation.text;
/* compiled from: KeyEventHelpers.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000\u001a\u0016\u0010\u0002\u001a\u00020\u0003*\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0007"}, d2 = {"showCharacterPalette", "", "cancelsTextSelection", "", "Landroidx/compose/ui/input/key/KeyEvent;", "cancelsTextSelection-ZmokQxo", "(Landroid/view/KeyEvent;)Z", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class KeyEventHelpers_androidKt {
    /* renamed from: cancelsTextSelection-ZmokQxo  reason: not valid java name */
    public static final boolean m996cancelsTextSelectionZmokQxo(android.view.KeyEvent r2) {
            int r0 = r2.getKeyCode()
            r1 = 4
            if (r0 != r1) goto L19
            int r2 = androidx.compose.ui.input.key.KeyEvent_androidKt.m4905getTypeZmokQxo(r2)
            androidx.compose.ui.input.key.KeyEventType$Companion r0 = androidx.compose.ui.input.key.KeyEventType.Companion
            int r0 = r0.m4902getKeyUpCS__XNY()
            boolean r2 = androidx.compose.ui.input.key.KeyEventType.m4897equalsimpl0(r2, r0)
            if (r2 == 0) goto L19
            r2 = 1
            goto L1a
        L19:
            r2 = 0
        L1a:
            return r2
    }

    public static final void showCharacterPalette() {
            return
    }
}
