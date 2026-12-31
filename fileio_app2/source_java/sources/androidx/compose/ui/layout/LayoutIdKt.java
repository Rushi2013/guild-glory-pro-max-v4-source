package androidx.compose.ui.layout;
/* compiled from: LayoutId.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0000\u001a\u00020\u0001H\u0007\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"layoutId", "", "Landroidx/compose/ui/layout/Measurable;", "getLayoutId", "(Landroidx/compose/ui/layout/Measurable;)Ljava/lang/Object;", "Landroidx/compose/ui/Modifier;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutIdKt {
    public static final java.lang.Object getLayoutId(androidx.compose.ui.layout.Measurable r2) {
            java.lang.Object r2 = r2.getParentData()
            boolean r0 = r2 instanceof androidx.compose.ui.layout.LayoutIdParentData
            r1 = 0
            if (r0 == 0) goto Lc
            androidx.compose.ui.layout.LayoutIdParentData r2 = (androidx.compose.ui.layout.LayoutIdParentData) r2
            goto Ld
        Lc:
            r2 = r1
        Ld:
            if (r2 == 0) goto L13
            java.lang.Object r1 = r2.getLayoutId()
        L13:
            return r1
    }

    public static final androidx.compose.ui.Modifier layoutId(androidx.compose.ui.Modifier r1, java.lang.Object r2) {
            androidx.compose.ui.layout.LayoutIdElement r0 = new androidx.compose.ui.layout.LayoutIdElement
            r0.<init>(r2)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
            return r1
    }
}
