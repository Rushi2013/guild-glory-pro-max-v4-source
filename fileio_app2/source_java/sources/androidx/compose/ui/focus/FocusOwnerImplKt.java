package androidx.compose.ui.focus;
/* compiled from: FocusOwnerImpl.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0005"}, d2 = {"is1dFocusSearch", "", "Landroidx/compose/ui/focus/FocusDirection;", "is1dFocusSearch-3ESFkO8", "(I)Z", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FocusOwnerImplKt {
    /* renamed from: is1dFocusSearch-3ESFkO8  reason: not valid java name */
    public static final boolean m3537is1dFocusSearch3ESFkO8(int r1) {
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3521getNextdhqQ8s()
            boolean r0 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r1, r0)
            if (r0 == 0) goto Le
            r1 = 1
            goto L18
        Le:
            androidx.compose.ui.focus.FocusDirection$Companion r0 = androidx.compose.ui.focus.FocusDirection.Companion
            int r0 = r0.m3522getPreviousdhqQ8s()
            boolean r1 = androidx.compose.ui.focus.FocusDirection.m3511equalsimpl0(r1, r0)
        L18:
            return r1
    }
}
