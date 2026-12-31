package androidx.compose.ui.input.nestedscroll;
/* compiled from: NestedScrollModifier.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¨\u0006\u0006"}, d2 = {"nestedScroll", "Landroidx/compose/ui/Modifier;", "connection", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "dispatcher", "Landroidx/compose/ui/input/nestedscroll/NestedScrollDispatcher;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class NestedScrollModifierKt {
    public static final androidx.compose.ui.Modifier nestedScroll(androidx.compose.ui.Modifier r1, androidx.compose.ui.input.nestedscroll.NestedScrollConnection r2, androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r3) {
            androidx.compose.ui.input.nestedscroll.NestedScrollElement r0 = new androidx.compose.ui.input.nestedscroll.NestedScrollElement
            r0.<init>(r2, r3)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            return r1
    }

    public static /* synthetic */ androidx.compose.ui.Modifier nestedScroll$default(androidx.compose.ui.Modifier r0, androidx.compose.ui.input.nestedscroll.NestedScrollConnection r1, androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            androidx.compose.ui.Modifier r0 = nestedScroll(r0, r1, r2)
            return r0
    }
}
