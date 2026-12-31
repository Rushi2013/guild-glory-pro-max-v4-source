package androidx.compose.foundation.layout;
/* compiled from: Row.kt */
@androidx.compose.foundation.layout.LayoutScopeMarker
@kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J \u0010\u0006\u001a\u00020\u0003*\u00020\u00032\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH'J\u0014\u0010\u0006\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH'J\f\u0010\r\u001a\u00020\u0003*\u00020\u0003H'J \u0010\u000e\u001a\u00020\u0003*\u00020\u00032\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H'ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/RowScope;", "", "align", "Landroidx/compose/ui/Modifier;", "alignment", "Landroidx/compose/ui/Alignment$Vertical;", "alignBy", "alignmentLineBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Measured;", "", "alignmentLine", "Landroidx/compose/ui/layout/HorizontalAlignmentLine;", "alignByBaseline", "weight", "", "fill", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface RowScope {

    /* compiled from: Row.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ androidx.compose.ui.Modifier weight$default(androidx.compose.foundation.layout.RowScope r0, androidx.compose.ui.Modifier r1, float r2, boolean r3, int r4, java.lang.Object r5) {
                androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.RowScope.weight$default(r0, r1, r2, r3, r4, r5)
                return r0
        }
    }

    static /* synthetic */ androidx.compose.ui.Modifier weight$default(androidx.compose.foundation.layout.RowScope r0, androidx.compose.ui.Modifier r1, float r2, boolean r3, int r4, java.lang.Object r5) {
            if (r5 != 0) goto Lc
            r4 = r4 & 2
            if (r4 == 0) goto L7
            r3 = 1
        L7:
            androidx.compose.ui.Modifier r0 = r0.weight(r1, r2, r3)
            return r0
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: weight"
            r0.<init>(r1)
            throw r0
    }

    androidx.compose.ui.Modifier align(androidx.compose.ui.Modifier r1, androidx.compose.ui.Alignment.Vertical r2);

    androidx.compose.ui.Modifier alignBy(androidx.compose.ui.Modifier r1, androidx.compose.ui.layout.HorizontalAlignmentLine r2);

    androidx.compose.ui.Modifier alignBy(androidx.compose.ui.Modifier r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Measured, java.lang.Integer> r2);

    androidx.compose.ui.Modifier alignByBaseline(androidx.compose.ui.Modifier r1);

    androidx.compose.ui.Modifier weight(androidx.compose.ui.Modifier r1, float r2, boolean r3);
}
