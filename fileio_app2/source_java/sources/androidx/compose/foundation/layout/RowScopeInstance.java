package androidx.compose.foundation.layout;
/* compiled from: Row.kt */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0017J \u0010\u0007\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016J\u0014\u0010\u0007\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0017J\f\u0010\u000e\u001a\u00020\u0004*\u00020\u0004H\u0017J\u001c\u0010\u000f\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0017¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/layout/RowScopeInstance;", "Landroidx/compose/foundation/layout/RowScope;", "()V", "align", "Landroidx/compose/ui/Modifier;", "alignment", "Landroidx/compose/ui/Alignment$Vertical;", "alignBy", "alignmentLineBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/Measured;", "", "alignmentLine", "Landroidx/compose/ui/layout/HorizontalAlignmentLine;", "alignByBaseline", "weight", "", "fill", "", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RowScopeInstance implements androidx.compose.foundation.layout.RowScope {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.layout.RowScopeInstance INSTANCE = null;

    static {
            androidx.compose.foundation.layout.RowScopeInstance r0 = new androidx.compose.foundation.layout.RowScopeInstance
            r0.<init>()
            androidx.compose.foundation.layout.RowScopeInstance.INSTANCE = r0
            return
    }

    private RowScopeInstance() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.foundation.layout.RowScope
    public androidx.compose.ui.Modifier align(androidx.compose.ui.Modifier r2, androidx.compose.ui.Alignment.Vertical r3) {
            r1 = this;
            androidx.compose.foundation.layout.VerticalAlignElement r0 = new androidx.compose.foundation.layout.VerticalAlignElement
            r0.<init>(r3)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r2 = r2.then(r0)
            return r2
    }

    @Override // androidx.compose.foundation.layout.RowScope
    public androidx.compose.ui.Modifier alignBy(androidx.compose.ui.Modifier r2, androidx.compose.ui.layout.HorizontalAlignmentLine r3) {
            r1 = this;
            androidx.compose.foundation.layout.WithAlignmentLineElement r0 = new androidx.compose.foundation.layout.WithAlignmentLineElement
            androidx.compose.ui.layout.AlignmentLine r3 = (androidx.compose.ui.layout.AlignmentLine) r3
            r0.<init>(r3)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r2 = r2.then(r0)
            return r2
    }

    @Override // androidx.compose.foundation.layout.RowScope
    public androidx.compose.ui.Modifier alignBy(androidx.compose.ui.Modifier r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.layout.Measured, java.lang.Integer> r3) {
            r1 = this;
            androidx.compose.foundation.layout.WithAlignmentLineBlockElement r0 = new androidx.compose.foundation.layout.WithAlignmentLineBlockElement
            r0.<init>(r3)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r2 = r2.then(r0)
            return r2
    }

    @Override // androidx.compose.foundation.layout.RowScope
    public androidx.compose.ui.Modifier alignByBaseline(androidx.compose.ui.Modifier r2) {
            r1 = this;
            androidx.compose.ui.layout.HorizontalAlignmentLine r0 = androidx.compose.ui.layout.AlignmentLineKt.getFirstBaseline()
            androidx.compose.ui.Modifier r2 = r1.alignBy(r2, r0)
            return r2
    }

    @Override // androidx.compose.foundation.layout.RowScope
    public androidx.compose.ui.Modifier weight(androidx.compose.ui.Modifier r5, float r6, boolean r7) {
            r4 = this;
            double r0 = (double) r6
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L1a
            androidx.compose.foundation.layout.LayoutWeightElement r0 = new androidx.compose.foundation.layout.LayoutWeightElement
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            float r6 = kotlin.ranges.RangesKt.coerceAtMost(r6, r1)
            r0.<init>(r6, r7)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r5 = r5.then(r0)
            return r5
        L1a:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "invalid weight "
            r5.<init>(r7)
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r6 = "; must be greater than zero"
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
    }
}
