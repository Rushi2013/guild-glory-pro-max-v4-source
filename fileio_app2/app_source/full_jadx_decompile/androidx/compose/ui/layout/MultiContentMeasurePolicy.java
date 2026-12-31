package androidx.compose.ui.layout;
/* compiled from: MultiContentMeasurePolicy.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bç\u0080\u0001\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00062\u0006\u0010\b\u001a\u00020\u0003H\u0016J(\u0010\t\u001a\u00020\u0003*\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00062\u0006\u0010\n\u001a\u00020\u0003H\u0016J2\u0010\u000b\u001a\u00020\f*\u00020\r2\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00060\u00062\u0006\u0010\u000f\u001a\u00020\u0010H&ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J(\u0010\u0013\u001a\u00020\u0003*\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00062\u0006\u0010\b\u001a\u00020\u0003H\u0016J(\u0010\u0014\u001a\u00020\u0003*\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00062\u0006\u0010\n\u001a\u00020\u0003H\u0016ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/MultiContentMeasurePolicy;", "", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface MultiContentMeasurePolicy {
    default int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r16, java.util.List<? extends java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable>> r17, int r18) {
            r15 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r17.size()
            r0.<init>(r1)
            int r1 = r17.size()
            r2 = 0
            r3 = r2
        Lf:
            if (r3 >= r1) goto L4c
            r4 = r17
            java.lang.Object r5 = r4.get(r3)
            r6 = r0
            java.util.Collection r6 = (java.util.Collection) r6
            java.util.List r5 = (java.util.List) r5
            java.util.ArrayList r7 = new java.util.ArrayList
            int r8 = r5.size()
            r7.<init>(r8)
            int r8 = r5.size()
            r9 = r2
        L2a:
            if (r9 >= r8) goto L44
            java.lang.Object r10 = r5.get(r9)
            r11 = r7
            java.util.Collection r11 = (java.util.Collection) r11
            androidx.compose.ui.layout.IntrinsicMeasurable r10 = (androidx.compose.ui.layout.IntrinsicMeasurable) r10
            androidx.compose.ui.layout.DefaultIntrinsicMeasurable r12 = new androidx.compose.ui.layout.DefaultIntrinsicMeasurable
            androidx.compose.ui.layout.IntrinsicMinMax r13 = androidx.compose.ui.layout.IntrinsicMinMax.Max
            androidx.compose.ui.layout.IntrinsicWidthHeight r14 = androidx.compose.ui.layout.IntrinsicWidthHeight.Height
            r12.<init>(r10, r13, r14)
            r11.add(r12)
            int r9 = r9 + 1
            goto L2a
        L44:
            java.util.List r7 = (java.util.List) r7
            r6.add(r7)
            int r3 = r3 + 1
            goto Lf
        L4c:
            java.util.List r0 = (java.util.List) r0
            r5 = 13
            r6 = 0
            r1 = 0
            r3 = 0
            r4 = 0
            r2 = r18
            long r1 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.layout.IntrinsicsMeasureScope r3 = new androidx.compose.ui.layout.IntrinsicsMeasureScope
            androidx.compose.ui.unit.LayoutDirection r4 = r16.getLayoutDirection()
            r5 = r16
            r3.<init>(r5, r4)
            androidx.compose.ui.layout.MeasureScope r3 = (androidx.compose.ui.layout.MeasureScope) r3
            r4 = r15
            androidx.compose.ui.layout.MeasureResult r0 = r15.mo629measure3p2s80s(r3, r0, r1)
            int r0 = r0.getHeight()
            return r0
    }

    default int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r16, java.util.List<? extends java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable>> r17, int r18) {
            r15 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r17.size()
            r0.<init>(r1)
            int r1 = r17.size()
            r2 = 0
            r3 = r2
        Lf:
            if (r3 >= r1) goto L4c
            r4 = r17
            java.lang.Object r5 = r4.get(r3)
            r6 = r0
            java.util.Collection r6 = (java.util.Collection) r6
            java.util.List r5 = (java.util.List) r5
            java.util.ArrayList r7 = new java.util.ArrayList
            int r8 = r5.size()
            r7.<init>(r8)
            int r8 = r5.size()
            r9 = r2
        L2a:
            if (r9 >= r8) goto L44
            java.lang.Object r10 = r5.get(r9)
            r11 = r7
            java.util.Collection r11 = (java.util.Collection) r11
            androidx.compose.ui.layout.IntrinsicMeasurable r10 = (androidx.compose.ui.layout.IntrinsicMeasurable) r10
            androidx.compose.ui.layout.DefaultIntrinsicMeasurable r12 = new androidx.compose.ui.layout.DefaultIntrinsicMeasurable
            androidx.compose.ui.layout.IntrinsicMinMax r13 = androidx.compose.ui.layout.IntrinsicMinMax.Max
            androidx.compose.ui.layout.IntrinsicWidthHeight r14 = androidx.compose.ui.layout.IntrinsicWidthHeight.Width
            r12.<init>(r10, r13, r14)
            r11.add(r12)
            int r9 = r9 + 1
            goto L2a
        L44:
            java.util.List r7 = (java.util.List) r7
            r6.add(r7)
            int r3 = r3 + 1
            goto Lf
        L4c:
            java.util.List r0 = (java.util.List) r0
            r5 = 7
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = r18
            long r1 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.layout.IntrinsicsMeasureScope r3 = new androidx.compose.ui.layout.IntrinsicsMeasureScope
            androidx.compose.ui.unit.LayoutDirection r4 = r16.getLayoutDirection()
            r5 = r16
            r3.<init>(r5, r4)
            androidx.compose.ui.layout.MeasureScope r3 = (androidx.compose.ui.layout.MeasureScope) r3
            r4 = r15
            androidx.compose.ui.layout.MeasureResult r0 = r15.mo629measure3p2s80s(r3, r0, r1)
            int r0 = r0.getWidth()
            return r0
    }

    /* renamed from: measure-3p2s80s */
    androidx.compose.ui.layout.MeasureResult mo629measure3p2s80s(androidx.compose.ui.layout.MeasureScope r1, java.util.List<? extends java.util.List<? extends androidx.compose.ui.layout.Measurable>> r2, long r3);

    default int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r16, java.util.List<? extends java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable>> r17, int r18) {
            r15 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r17.size()
            r0.<init>(r1)
            int r1 = r17.size()
            r2 = 0
            r3 = r2
        Lf:
            if (r3 >= r1) goto L4c
            r4 = r17
            java.lang.Object r5 = r4.get(r3)
            r6 = r0
            java.util.Collection r6 = (java.util.Collection) r6
            java.util.List r5 = (java.util.List) r5
            java.util.ArrayList r7 = new java.util.ArrayList
            int r8 = r5.size()
            r7.<init>(r8)
            int r8 = r5.size()
            r9 = r2
        L2a:
            if (r9 >= r8) goto L44
            java.lang.Object r10 = r5.get(r9)
            r11 = r7
            java.util.Collection r11 = (java.util.Collection) r11
            androidx.compose.ui.layout.IntrinsicMeasurable r10 = (androidx.compose.ui.layout.IntrinsicMeasurable) r10
            androidx.compose.ui.layout.DefaultIntrinsicMeasurable r12 = new androidx.compose.ui.layout.DefaultIntrinsicMeasurable
            androidx.compose.ui.layout.IntrinsicMinMax r13 = androidx.compose.ui.layout.IntrinsicMinMax.Min
            androidx.compose.ui.layout.IntrinsicWidthHeight r14 = androidx.compose.ui.layout.IntrinsicWidthHeight.Height
            r12.<init>(r10, r13, r14)
            r11.add(r12)
            int r9 = r9 + 1
            goto L2a
        L44:
            java.util.List r7 = (java.util.List) r7
            r6.add(r7)
            int r3 = r3 + 1
            goto Lf
        L4c:
            java.util.List r0 = (java.util.List) r0
            r5 = 13
            r6 = 0
            r1 = 0
            r3 = 0
            r4 = 0
            r2 = r18
            long r1 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.layout.IntrinsicsMeasureScope r3 = new androidx.compose.ui.layout.IntrinsicsMeasureScope
            androidx.compose.ui.unit.LayoutDirection r4 = r16.getLayoutDirection()
            r5 = r16
            r3.<init>(r5, r4)
            androidx.compose.ui.layout.MeasureScope r3 = (androidx.compose.ui.layout.MeasureScope) r3
            r4 = r15
            androidx.compose.ui.layout.MeasureResult r0 = r15.mo629measure3p2s80s(r3, r0, r1)
            int r0 = r0.getHeight()
            return r0
    }

    default int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r16, java.util.List<? extends java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable>> r17, int r18) {
            r15 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r17.size()
            r0.<init>(r1)
            int r1 = r17.size()
            r2 = 0
            r3 = r2
        Lf:
            if (r3 >= r1) goto L4c
            r4 = r17
            java.lang.Object r5 = r4.get(r3)
            r6 = r0
            java.util.Collection r6 = (java.util.Collection) r6
            java.util.List r5 = (java.util.List) r5
            java.util.ArrayList r7 = new java.util.ArrayList
            int r8 = r5.size()
            r7.<init>(r8)
            int r8 = r5.size()
            r9 = r2
        L2a:
            if (r9 >= r8) goto L44
            java.lang.Object r10 = r5.get(r9)
            r11 = r7
            java.util.Collection r11 = (java.util.Collection) r11
            androidx.compose.ui.layout.IntrinsicMeasurable r10 = (androidx.compose.ui.layout.IntrinsicMeasurable) r10
            androidx.compose.ui.layout.DefaultIntrinsicMeasurable r12 = new androidx.compose.ui.layout.DefaultIntrinsicMeasurable
            androidx.compose.ui.layout.IntrinsicMinMax r13 = androidx.compose.ui.layout.IntrinsicMinMax.Min
            androidx.compose.ui.layout.IntrinsicWidthHeight r14 = androidx.compose.ui.layout.IntrinsicWidthHeight.Width
            r12.<init>(r10, r13, r14)
            r11.add(r12)
            int r9 = r9 + 1
            goto L2a
        L44:
            java.util.List r7 = (java.util.List) r7
            r6.add(r7)
            int r3 = r3 + 1
            goto Lf
        L4c:
            java.util.List r0 = (java.util.List) r0
            r5 = 7
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = r18
            long r1 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.layout.IntrinsicsMeasureScope r3 = new androidx.compose.ui.layout.IntrinsicsMeasureScope
            androidx.compose.ui.unit.LayoutDirection r4 = r16.getLayoutDirection()
            r5 = r16
            r3.<init>(r5, r4)
            androidx.compose.ui.layout.MeasureScope r3 = (androidx.compose.ui.layout.MeasureScope) r3
            r4 = r15
            androidx.compose.ui.layout.MeasureResult r0 = r15.mo629measure3p2s80s(r3, r0, r1)
            int r0 = r0.getWidth()
            return r0
    }
}
