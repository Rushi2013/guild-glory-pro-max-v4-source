package androidx.compose.ui.layout;
/* compiled from: RootMeasurePolicy.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, d2 = {"Landroidx/compose/ui/layout/RootMeasurePolicy;", "Landroidx/compose/ui/node/LayoutNode$NoIntrinsicsMeasurePolicy;", "()V", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RootMeasurePolicy extends androidx.compose.ui.node.LayoutNode.NoIntrinsicsMeasurePolicy {
    public static final int $stable = 0;
    public static final androidx.compose.ui.layout.RootMeasurePolicy INSTANCE = null;

    static {
            androidx.compose.ui.layout.RootMeasurePolicy r0 = new androidx.compose.ui.layout.RootMeasurePolicy
            r0.<init>()
            androidx.compose.ui.layout.RootMeasurePolicy.INSTANCE = r0
            return
    }

    private RootMeasurePolicy() {
            r1 = this;
            java.lang.String r0 = "Undefined intrinsics block and it is required"
            r1.<init>(r0)
            return
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo38measure3p2s80s(androidx.compose.ui.layout.MeasureScope r12, java.util.List<? extends androidx.compose.ui.layout.Measurable> r13, long r14) {
            r11 = this;
            boolean r0 = r13.isEmpty()
            if (r0 == 0) goto L1d
            int r2 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r14)
            int r3 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r14)
            androidx.compose.ui.layout.RootMeasurePolicy$measure$1 r13 = androidx.compose.ui.layout.RootMeasurePolicy$measure$1.INSTANCE
            r5 = r13
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r6 = 4
            r7 = 0
            r4 = 0
            r1 = r12
            androidx.compose.ui.layout.MeasureResult r12 = androidx.compose.ui.layout.MeasureScope.layout$default(r1, r2, r3, r4, r5, r6, r7)
            goto Lae
        L1d:
            int r0 = r13.size()
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L50
            java.lang.Object r13 = r13.get(r2)
            androidx.compose.ui.layout.Measurable r13 = (androidx.compose.ui.layout.Measurable) r13
            androidx.compose.ui.layout.Placeable r13 = r13.mo5175measureBRTryo0(r14)
            int r0 = r13.getWidth()
            int r2 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r14, r0)
            int r0 = r13.getHeight()
            int r3 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r14, r0)
            androidx.compose.ui.layout.RootMeasurePolicy$measure$2 r14 = new androidx.compose.ui.layout.RootMeasurePolicy$measure$2
            r14.<init>(r13)
            r5 = r14
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r6 = 4
            r7 = 0
            r4 = 0
            r1 = r12
            androidx.compose.ui.layout.MeasureResult r12 = androidx.compose.ui.layout.MeasureScope.layout$default(r1, r2, r3, r4, r5, r6, r7)
            goto Lae
        L50:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r13.size()
            r0.<init>(r1)
            int r1 = r13.size()
            r3 = r2
        L5e:
            if (r3 >= r1) goto L73
            java.lang.Object r4 = r13.get(r3)
            r5 = r0
            java.util.Collection r5 = (java.util.Collection) r5
            androidx.compose.ui.layout.Measurable r4 = (androidx.compose.ui.layout.Measurable) r4
            androidx.compose.ui.layout.Placeable r4 = r4.mo5175measureBRTryo0(r14)
            r5.add(r4)
            int r3 = r3 + 1
            goto L5e
        L73:
            java.util.List r0 = (java.util.List) r0
            int r13 = r0.size()
            r1 = r2
            r3 = r1
        L7b:
            if (r2 >= r13) goto L96
            java.lang.Object r4 = r0.get(r2)
            androidx.compose.ui.layout.Placeable r4 = (androidx.compose.ui.layout.Placeable) r4
            int r5 = r4.getWidth()
            int r1 = java.lang.Math.max(r5, r1)
            int r4 = r4.getHeight()
            int r3 = java.lang.Math.max(r4, r3)
            int r2 = r2 + 1
            goto L7b
        L96:
            int r5 = androidx.compose.ui.unit.ConstraintsKt.m6269constrainWidthK40F9xA(r14, r1)
            int r6 = androidx.compose.ui.unit.ConstraintsKt.m6268constrainHeightK40F9xA(r14, r3)
            androidx.compose.ui.layout.RootMeasurePolicy$measure$4 r13 = new androidx.compose.ui.layout.RootMeasurePolicy$measure$4
            r13.<init>(r0)
            r8 = r13
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r9 = 4
            r10 = 0
            r7 = 0
            r4 = r12
            androidx.compose.ui.layout.MeasureResult r12 = androidx.compose.ui.layout.MeasureScope.layout$default(r4, r5, r6, r7, r8, r9, r10)
        Lae:
            return r12
    }
}
