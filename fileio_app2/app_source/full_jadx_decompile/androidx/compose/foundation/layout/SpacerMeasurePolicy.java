package androidx.compose.foundation.layout;
/* compiled from: Spacer.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/layout/SpacerMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "()V", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class SpacerMeasurePolicy implements androidx.compose.ui.layout.MeasurePolicy {
    public static final androidx.compose.foundation.layout.SpacerMeasurePolicy INSTANCE = null;

    static {
            androidx.compose.foundation.layout.SpacerMeasurePolicy r0 = new androidx.compose.foundation.layout.SpacerMeasurePolicy
            r0.<init>()
            androidx.compose.foundation.layout.SpacerMeasurePolicy.INSTANCE = r0
            return
    }

    private SpacerMeasurePolicy() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo38measure3p2s80s(androidx.compose.ui.layout.MeasureScope r9, java.util.List<? extends androidx.compose.ui.layout.Measurable> r10, long r11) {
            r8 = this;
            boolean r10 = androidx.compose.ui.unit.Constraints.m6250getHasFixedWidthimpl(r11)
            r0 = 0
            if (r10 == 0) goto Ld
            int r10 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r11)
            r2 = r10
            goto Le
        Ld:
            r2 = r0
        Le:
            boolean r10 = androidx.compose.ui.unit.Constraints.m6249getHasFixedHeightimpl(r11)
            if (r10 == 0) goto L18
            int r0 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r11)
        L18:
            r3 = r0
            androidx.compose.foundation.layout.SpacerMeasurePolicy$measure$1$1 r10 = androidx.compose.foundation.layout.SpacerMeasurePolicy$measure$1$1.INSTANCE
            r5 = r10
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r6 = 4
            r7 = 0
            r4 = 0
            r1 = r9
            androidx.compose.ui.layout.MeasureResult r9 = androidx.compose.ui.layout.MeasureScope.layout$default(r1, r2, r3, r4, r5, r6, r7)
            return r9
    }
}
