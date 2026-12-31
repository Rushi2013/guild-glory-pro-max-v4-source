package androidx.compose.material3;
/* compiled from: ExpressiveNavigationBar.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, d2 = {"Landroidx/compose/material3/EqualWeightContentMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "()V", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class EqualWeightContentMeasurePolicy implements androidx.compose.ui.layout.MeasurePolicy {
    public EqualWeightContentMeasurePolicy() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo38measure3p2s80s(androidx.compose.ui.layout.MeasureScope r11, java.util.List<? extends androidx.compose.ui.layout.Measurable> r12, long r13) {
            r10 = this;
            int r1 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r13)
            int r2 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r13)
            int r0 = r12.size()
            r3 = 1
            if (r0 >= r3) goto L1d
            androidx.compose.material3.EqualWeightContentMeasurePolicy$measure$1 r12 = androidx.compose.material3.EqualWeightContentMeasurePolicy$measure$1.INSTANCE
            r4 = r12
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r11
            androidx.compose.ui.layout.MeasureResult r11 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r11
        L1d:
            boolean r3 = androidx.compose.ui.unit.Constraints.m6248getHasBoundedWidthimpl(r13)
            r4 = 0
            if (r3 != 0) goto L53
            java.util.ArrayList r0 = new java.util.ArrayList
            int r3 = r12.size()
            r0.<init>(r3)
            int r3 = r12.size()
        L31:
            if (r4 >= r3) goto L50
            java.lang.Object r5 = r12.get(r4)
            r6 = r0
            java.util.Collection r6 = (java.util.Collection) r6
            androidx.compose.ui.layout.Measurable r5 = (androidx.compose.ui.layout.Measurable) r5
            androidx.compose.ui.unit.Constraints$Companion r7 = androidx.compose.ui.unit.Constraints.Companion
            long r7 = r7.m6263fixedHeightOenEA2s(r2)
            long r7 = androidx.compose.ui.unit.ConstraintsKt.m6267constrainN9IONVI(r13, r7)
            androidx.compose.ui.layout.Placeable r5 = r5.mo5175measureBRTryo0(r7)
            r6.add(r5)
            int r4 = r4 + 1
            goto L31
        L50:
            java.util.List r0 = (java.util.List) r0
            goto La2
        L53:
            int r0 = r1 / r0
            int r3 = r12.size()
            r5 = r4
        L5a:
            if (r5 >= r3) goto L73
            java.lang.Object r6 = r12.get(r5)
            androidx.compose.ui.layout.Measurable r6 = (androidx.compose.ui.layout.Measurable) r6
            int r6 = r6.maxIntrinsicHeight(r0)
            if (r2 >= r6) goto L70
            int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r13)
            int r2 = kotlin.ranges.RangesKt.coerceAtMost(r6, r2)
        L70:
            int r5 = r5 + 1
            goto L5a
        L73:
            java.util.ArrayList r3 = new java.util.ArrayList
            int r5 = r12.size()
            r3.<init>(r5)
            int r5 = r12.size()
        L80:
            if (r4 >= r5) goto L9f
            java.lang.Object r6 = r12.get(r4)
            r7 = r3
            java.util.Collection r7 = (java.util.Collection) r7
            androidx.compose.ui.layout.Measurable r6 = (androidx.compose.ui.layout.Measurable) r6
            androidx.compose.ui.unit.Constraints$Companion r8 = androidx.compose.ui.unit.Constraints.Companion
            long r8 = r8.m6262fixedJhjzzOo(r0, r2)
            long r8 = androidx.compose.ui.unit.ConstraintsKt.m6267constrainN9IONVI(r13, r8)
            androidx.compose.ui.layout.Placeable r6 = r6.mo5175measureBRTryo0(r8)
            r7.add(r6)
            int r4 = r4 + 1
            goto L80
        L9f:
            r0 = r3
            java.util.List r0 = (java.util.List) r0
        La2:
            androidx.compose.material3.EqualWeightContentMeasurePolicy$measure$5 r12 = new androidx.compose.material3.EqualWeightContentMeasurePolicy$measure$5
            r12.<init>(r0)
            r4 = r12
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r3 = 0
            r0 = r11
            androidx.compose.ui.layout.MeasureResult r11 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r11
    }
}
