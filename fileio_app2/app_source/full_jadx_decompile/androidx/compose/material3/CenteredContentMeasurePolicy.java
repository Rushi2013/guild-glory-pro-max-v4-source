package androidx.compose.material3;
/* compiled from: ExpressiveNavigationBar.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, d2 = {"Landroidx/compose/material3/CenteredContentMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "()V", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CenteredContentMeasurePolicy implements androidx.compose.ui.layout.MeasurePolicy {
    public CenteredContentMeasurePolicy() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo38measure3p2s80s(androidx.compose.ui.layout.MeasureScope r17, java.util.List<? extends androidx.compose.ui.layout.Measurable> r18, long r19) {
            r16 = this;
            r0 = r18
            r1 = r19
            int r3 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r19)
            int r4 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r19)
            int r5 = r18.size()
            r6 = 1
            if (r5 >= r6) goto L28
            androidx.compose.material3.CenteredContentMeasurePolicy$measure$1 r0 = androidx.compose.material3.CenteredContentMeasurePolicy$measure$1.INSTANCE
            r5 = r0
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r6 = 4
            r7 = 0
            r8 = 0
            r0 = r17
            r1 = r3
            r2 = r4
            r3 = r8
            r4 = r5
            r5 = r6
            r6 = r7
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r0
        L28:
            kotlin.jvm.internal.Ref$IntRef r6 = new kotlin.jvm.internal.Ref$IntRef
            r6.<init>()
            boolean r7 = androidx.compose.ui.unit.Constraints.m6248getHasBoundedWidthimpl(r19)
            r8 = 0
            if (r7 != 0) goto L65
            java.util.ArrayList r5 = new java.util.ArrayList
            int r7 = r18.size()
            r5.<init>(r7)
            int r7 = r18.size()
        L41:
            if (r8 >= r7) goto L60
            java.lang.Object r9 = r0.get(r8)
            r10 = r5
            java.util.Collection r10 = (java.util.Collection) r10
            androidx.compose.ui.layout.Measurable r9 = (androidx.compose.ui.layout.Measurable) r9
            androidx.compose.ui.unit.Constraints$Companion r11 = androidx.compose.ui.unit.Constraints.Companion
            long r11 = r11.m6263fixedHeightOenEA2s(r4)
            long r11 = androidx.compose.ui.unit.ConstraintsKt.m6267constrainN9IONVI(r1, r11)
            androidx.compose.ui.layout.Placeable r9 = r9.mo5175measureBRTryo0(r11)
            r10.add(r9)
            int r8 = r8 + 1
            goto L41
        L60:
            java.util.List r5 = (java.util.List) r5
        L62:
            r2 = r4
            goto Lda
        L65:
            int r7 = r3 / r5
            int r9 = androidx.compose.material3.ExpressiveNavigationBarKt.access$calculateCenteredContentHorizontalPadding(r5, r3)
            r6.element = r9
            int r9 = r6.element
            int r9 = r9 * 2
            int r9 = r3 - r9
            int r9 = r9 / r5
            int r5 = r18.size()
            r10 = r8
        L79:
            if (r10 >= r5) goto L92
            java.lang.Object r11 = r0.get(r10)
            androidx.compose.ui.layout.Measurable r11 = (androidx.compose.ui.layout.Measurable) r11
            int r11 = r11.maxIntrinsicHeight(r9)
            if (r4 >= r11) goto L8f
            int r4 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r19)
            int r4 = kotlin.ranges.RangesKt.coerceAtMost(r11, r4)
        L8f:
            int r10 = r10 + 1
            goto L79
        L92:
            java.util.ArrayList r5 = new java.util.ArrayList
            int r10 = r18.size()
            r5.<init>(r10)
            int r10 = r18.size()
        L9f:
            if (r8 >= r10) goto Ld7
            java.lang.Object r11 = r0.get(r8)
            r12 = r5
            java.util.Collection r12 = (java.util.Collection) r12
            androidx.compose.ui.layout.Measurable r11 = (androidx.compose.ui.layout.Measurable) r11
            int r13 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r19)
            int r13 = r11.maxIntrinsicWidth(r13)
            if (r9 >= r13) goto Lc2
            int r13 = kotlin.ranges.RangesKt.coerceAtMost(r13, r7)
            int r14 = r6.element
            int r15 = r13 - r9
            int r15 = r15 / 2
            int r14 = r14 - r15
            r6.element = r14
            goto Lc3
        Lc2:
            r13 = r9
        Lc3:
            androidx.compose.ui.unit.Constraints$Companion r14 = androidx.compose.ui.unit.Constraints.Companion
            long r13 = r14.m6262fixedJhjzzOo(r13, r4)
            long r13 = androidx.compose.ui.unit.ConstraintsKt.m6267constrainN9IONVI(r1, r13)
            androidx.compose.ui.layout.Placeable r11 = r11.mo5175measureBRTryo0(r13)
            r12.add(r11)
            int r8 = r8 + 1
            goto L9f
        Ld7:
            java.util.List r5 = (java.util.List) r5
            goto L62
        Lda:
            androidx.compose.material3.CenteredContentMeasurePolicy$measure$5 r0 = new androidx.compose.material3.CenteredContentMeasurePolicy$measure$5
            r0.<init>(r6, r5)
            r4 = r0
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r5 = 4
            r6 = 0
            r7 = 0
            r0 = r17
            r1 = r3
            r3 = r7
            androidx.compose.ui.layout.MeasureResult r0 = androidx.compose.ui.layout.MeasureScope.layout$default(r0, r1, r2, r3, r4, r5, r6)
            return r0
    }
}
