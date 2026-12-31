package androidx.compose.foundation.text;
/* compiled from: BasicText.kt */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u0003¢\u0006\u0002\u0010\bJ,\u0010\t\u001a\u00020\n*\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u000e\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0005\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, d2 = {"Landroidx/compose/foundation/text/TextMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "shouldMeasureLinks", "Lkotlin/Function0;", "", "placements", "", "Landroidx/compose/ui/geometry/Rect;", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurables", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Ljava/util/List;J)Landroidx/compose/ui/layout/MeasureResult;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TextMeasurePolicy implements androidx.compose.ui.layout.MeasurePolicy {
    private final kotlin.jvm.functions.Function0<java.util.List<androidx.compose.ui.geometry.Rect>> placements;
    private final kotlin.jvm.functions.Function0<java.lang.Boolean> shouldMeasureLinks;

    public TextMeasurePolicy(kotlin.jvm.functions.Function0<java.lang.Boolean> r1, kotlin.jvm.functions.Function0<? extends java.util.List<androidx.compose.ui.geometry.Rect>> r2) {
            r0 = this;
            r0.<init>()
            r0.shouldMeasureLinks = r1
            r0.placements = r2
            return
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo38measure3p2s80s(androidx.compose.ui.layout.MeasureScope r20, java.util.List<? extends androidx.compose.ui.layout.Measurable> r21, long r22) {
            r19 = this;
            r0 = r19
            r1 = r21
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r21.size()
            r2.<init>(r3)
            int r3 = r21.size()
            r4 = 0
            r5 = r4
        L13:
            if (r5 >= r3) goto L2d
            java.lang.Object r6 = r1.get(r5)
            r7 = r6
            androidx.compose.ui.layout.Measurable r7 = (androidx.compose.ui.layout.Measurable) r7
            java.lang.Object r7 = r7.getParentData()
            boolean r7 = r7 instanceof androidx.compose.foundation.text.TextRangeLayoutModifier
            if (r7 != 0) goto L2a
            r7 = r2
            java.util.Collection r7 = (java.util.Collection) r7
            r7.add(r6)
        L2a:
            int r5 = r5 + 1
            goto L13
        L2d:
            java.util.List r2 = (java.util.List) r2
            kotlin.jvm.functions.Function0<java.util.List<androidx.compose.ui.geometry.Rect>> r3 = r0.placements
            java.lang.Object r3 = r3.invoke()
            java.util.List r3 = (java.util.List) r3
            r5 = 0
            if (r3 == 0) goto Lab
            java.util.ArrayList r6 = new java.util.ArrayList
            int r7 = r3.size()
            r6.<init>(r7)
            int r7 = r3.size()
            r8 = r4
        L48:
            if (r8 >= r7) goto La8
            java.lang.Object r9 = r3.get(r8)
            androidx.compose.ui.geometry.Rect r9 = (androidx.compose.ui.geometry.Rect) r9
            if (r9 == 0) goto L9c
            kotlin.Pair r10 = new kotlin.Pair
            java.lang.Object r11 = r2.get(r8)
            androidx.compose.ui.layout.Measurable r11 = (androidx.compose.ui.layout.Measurable) r11
            float r12 = r9.getWidth()
            double r12 = (double) r12
            double r12 = java.lang.Math.floor(r12)
            float r12 = (float) r12
            int r14 = (int) r12
            float r12 = r9.getHeight()
            double r12 = (double) r12
            double r12 = java.lang.Math.floor(r12)
            float r12 = (float) r12
            int r12 = (int) r12
            r17 = 5
            r18 = 0
            r13 = 0
            r15 = 0
            r16 = r12
            long r12 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r13, r14, r15, r16, r17, r18)
            androidx.compose.ui.layout.Placeable r11 = r11.mo5175measureBRTryo0(r12)
            float r12 = r9.getLeft()
            int r12 = java.lang.Math.round(r12)
            float r9 = r9.getTop()
            int r9 = java.lang.Math.round(r9)
            long r12 = androidx.compose.ui.unit.IntOffsetKt.IntOffset(r12, r9)
            androidx.compose.ui.unit.IntOffset r9 = androidx.compose.ui.unit.IntOffset.m6418boximpl(r12)
            r10.<init>(r11, r9)
            goto L9d
        L9c:
            r10 = r5
        L9d:
            if (r10 == 0) goto La5
            r9 = r6
            java.util.Collection r9 = (java.util.Collection) r9
            r9.add(r10)
        La5:
            int r8 = r8 + 1
            goto L48
        La8:
            r5 = r6
            java.util.List r5 = (java.util.List) r5
        Lab:
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r21.size()
            r2.<init>(r3)
            int r3 = r21.size()
        Lb8:
            if (r4 >= r3) goto Ld2
            java.lang.Object r6 = r1.get(r4)
            r7 = r6
            androidx.compose.ui.layout.Measurable r7 = (androidx.compose.ui.layout.Measurable) r7
            java.lang.Object r7 = r7.getParentData()
            boolean r7 = r7 instanceof androidx.compose.foundation.text.TextRangeLayoutModifier
            if (r7 == 0) goto Lcf
            r7 = r2
            java.util.Collection r7 = (java.util.Collection) r7
            r7.add(r6)
        Lcf:
            int r4 = r4 + 1
            goto Lb8
        Ld2:
            java.util.List r2 = (java.util.List) r2
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r0.shouldMeasureLinks
            java.util.List r1 = androidx.compose.foundation.text.BasicTextKt.access$measureWithTextRangeMeasureConstraints(r2, r1)
            int r7 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r22)
            int r8 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r22)
            androidx.compose.foundation.text.TextMeasurePolicy$measure$1 r2 = new androidx.compose.foundation.text.TextMeasurePolicy$measure$1
            r2.<init>(r5, r1)
            r10 = r2
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            r11 = 4
            r12 = 0
            r9 = 0
            r6 = r20
            androidx.compose.ui.layout.MeasureResult r1 = androidx.compose.ui.layout.MeasureScope.layout$default(r6, r7, r8, r9, r10, r11, r12)
            return r1
    }
}
