package androidx.compose.foundation.layout;
/* compiled from: FlowLayout.kt */
@androidx.compose.foundation.layout.LayoutScopeMarker
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/layout/FlowColumnScope;", "Landroidx/compose/foundation/layout/ColumnScope;", "fillMaxColumnWidth", "Landroidx/compose/ui/Modifier;", "fraction", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface FlowColumnScope extends androidx.compose.foundation.layout.ColumnScope {
    static /* synthetic */ androidx.compose.ui.Modifier fillMaxColumnWidth$default(androidx.compose.foundation.layout.FlowColumnScope r0, androidx.compose.ui.Modifier r1, float r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Ld
            r3 = r3 & 1
            if (r3 == 0) goto L8
            r2 = 1065353216(0x3f800000, float:1.0)
        L8:
            androidx.compose.ui.Modifier r0 = r0.fillMaxColumnWidth(r1, r2)
            return r0
        Ld:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: fillMaxColumnWidth"
            r0.<init>(r1)
            throw r0
    }

    androidx.compose.ui.Modifier fillMaxColumnWidth(androidx.compose.ui.Modifier r1, float r2);
}
