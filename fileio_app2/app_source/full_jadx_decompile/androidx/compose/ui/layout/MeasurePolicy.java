package androidx.compose.ui.layout;
/* compiled from: MeasurePolicy.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bç\u0080\u0001\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u0003H\u0016J\"\u0010\t\u001a\u00020\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\u0003H\u0016J%\u0010\u000b\u001a\u00020\f*\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00062\u0006\u0010\u000f\u001a\u00020\u0010H&ø\u0001\u0000J\"\u0010\u0011\u001a\u00020\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u0003H\u0016J\"\u0010\u0012\u001a\u00020\u0003*\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\u0003H\u0016ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/MeasurePolicy;", "", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurables", "", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "minIntrinsicHeight", "minIntrinsicWidth", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface MeasurePolicy {

    /* compiled from: MeasurePolicy.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static int maxIntrinsicHeight(androidx.compose.ui.layout.MeasurePolicy r0, androidx.compose.ui.layout.IntrinsicMeasureScope r1, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r2, int r3) {
                int r0 = androidx.compose.ui.layout.MeasurePolicy.access$maxIntrinsicHeight$jd(r0, r1, r2, r3)
                return r0
        }

        @java.lang.Deprecated
        public static int maxIntrinsicWidth(androidx.compose.ui.layout.MeasurePolicy r0, androidx.compose.ui.layout.IntrinsicMeasureScope r1, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r2, int r3) {
                int r0 = androidx.compose.ui.layout.MeasurePolicy.access$maxIntrinsicWidth$jd(r0, r1, r2, r3)
                return r0
        }

        @java.lang.Deprecated
        public static int minIntrinsicHeight(androidx.compose.ui.layout.MeasurePolicy r0, androidx.compose.ui.layout.IntrinsicMeasureScope r1, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r2, int r3) {
                int r0 = androidx.compose.ui.layout.MeasurePolicy.access$minIntrinsicHeight$jd(r0, r1, r2, r3)
                return r0
        }

        @java.lang.Deprecated
        public static int minIntrinsicWidth(androidx.compose.ui.layout.MeasurePolicy r0, androidx.compose.ui.layout.IntrinsicMeasureScope r1, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r2, int r3) {
                int r0 = androidx.compose.ui.layout.MeasurePolicy.access$minIntrinsicWidth$jd(r0, r1, r2, r3)
                return r0
        }
    }

    static /* synthetic */ int access$maxIntrinsicHeight$jd(androidx.compose.ui.layout.MeasurePolicy r0, androidx.compose.ui.layout.IntrinsicMeasureScope r1, java.util.List r2, int r3) {
            int r0 = super.maxIntrinsicHeight(r1, r2, r3)
            return r0
    }

    static /* synthetic */ int access$maxIntrinsicWidth$jd(androidx.compose.ui.layout.MeasurePolicy r0, androidx.compose.ui.layout.IntrinsicMeasureScope r1, java.util.List r2, int r3) {
            int r0 = super.maxIntrinsicWidth(r1, r2, r3)
            return r0
    }

    static /* synthetic */ int access$minIntrinsicHeight$jd(androidx.compose.ui.layout.MeasurePolicy r0, androidx.compose.ui.layout.IntrinsicMeasureScope r1, java.util.List r2, int r3) {
            int r0 = super.minIntrinsicHeight(r1, r2, r3)
            return r0
    }

    static /* synthetic */ int access$minIntrinsicWidth$jd(androidx.compose.ui.layout.MeasurePolicy r0, androidx.compose.ui.layout.IntrinsicMeasureScope r1, java.util.List r2, int r3) {
            int r0 = super.minIntrinsicWidth(r1, r2, r3)
            return r0
    }

    default int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r9, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r10, int r11) {
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r10.size()
            r0.<init>(r1)
            int r1 = r10.size()
            r2 = 0
        Le:
            if (r2 >= r1) goto L28
            java.lang.Object r3 = r10.get(r2)
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            androidx.compose.ui.layout.IntrinsicMeasurable r3 = (androidx.compose.ui.layout.IntrinsicMeasurable) r3
            androidx.compose.ui.layout.DefaultIntrinsicMeasurable r5 = new androidx.compose.ui.layout.DefaultIntrinsicMeasurable
            androidx.compose.ui.layout.IntrinsicMinMax r6 = androidx.compose.ui.layout.IntrinsicMinMax.Max
            androidx.compose.ui.layout.IntrinsicWidthHeight r7 = androidx.compose.ui.layout.IntrinsicWidthHeight.Height
            r5.<init>(r3, r6, r7)
            r4.add(r5)
            int r2 = r2 + 1
            goto Le
        L28:
            java.util.List r0 = (java.util.List) r0
            r5 = 13
            r6 = 0
            r1 = 0
            r3 = 0
            r4 = 0
            r2 = r11
            long r10 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.layout.IntrinsicsMeasureScope r1 = new androidx.compose.ui.layout.IntrinsicsMeasureScope
            androidx.compose.ui.unit.LayoutDirection r2 = r9.getLayoutDirection()
            r1.<init>(r9, r2)
            androidx.compose.ui.layout.MeasureScope r1 = (androidx.compose.ui.layout.MeasureScope) r1
            androidx.compose.ui.layout.MeasureResult r9 = r8.mo38measure3p2s80s(r1, r0, r10)
            int r9 = r9.getHeight()
            return r9
    }

    default int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r9, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r10, int r11) {
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r10.size()
            r0.<init>(r1)
            int r1 = r10.size()
            r2 = 0
        Le:
            if (r2 >= r1) goto L28
            java.lang.Object r3 = r10.get(r2)
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            androidx.compose.ui.layout.IntrinsicMeasurable r3 = (androidx.compose.ui.layout.IntrinsicMeasurable) r3
            androidx.compose.ui.layout.DefaultIntrinsicMeasurable r5 = new androidx.compose.ui.layout.DefaultIntrinsicMeasurable
            androidx.compose.ui.layout.IntrinsicMinMax r6 = androidx.compose.ui.layout.IntrinsicMinMax.Max
            androidx.compose.ui.layout.IntrinsicWidthHeight r7 = androidx.compose.ui.layout.IntrinsicWidthHeight.Width
            r5.<init>(r3, r6, r7)
            r4.add(r5)
            int r2 = r2 + 1
            goto Le
        L28:
            java.util.List r0 = (java.util.List) r0
            r5 = 7
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = r11
            long r10 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.layout.IntrinsicsMeasureScope r1 = new androidx.compose.ui.layout.IntrinsicsMeasureScope
            androidx.compose.ui.unit.LayoutDirection r2 = r9.getLayoutDirection()
            r1.<init>(r9, r2)
            androidx.compose.ui.layout.MeasureScope r1 = (androidx.compose.ui.layout.MeasureScope) r1
            androidx.compose.ui.layout.MeasureResult r9 = r8.mo38measure3p2s80s(r1, r0, r10)
            int r9 = r9.getWidth()
            return r9
    }

    /* renamed from: measure-3p2s80s */
    androidx.compose.ui.layout.MeasureResult mo38measure3p2s80s(androidx.compose.ui.layout.MeasureScope r1, java.util.List<? extends androidx.compose.ui.layout.Measurable> r2, long r3);

    default int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r9, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r10, int r11) {
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r10.size()
            r0.<init>(r1)
            int r1 = r10.size()
            r2 = 0
        Le:
            if (r2 >= r1) goto L28
            java.lang.Object r3 = r10.get(r2)
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            androidx.compose.ui.layout.IntrinsicMeasurable r3 = (androidx.compose.ui.layout.IntrinsicMeasurable) r3
            androidx.compose.ui.layout.DefaultIntrinsicMeasurable r5 = new androidx.compose.ui.layout.DefaultIntrinsicMeasurable
            androidx.compose.ui.layout.IntrinsicMinMax r6 = androidx.compose.ui.layout.IntrinsicMinMax.Min
            androidx.compose.ui.layout.IntrinsicWidthHeight r7 = androidx.compose.ui.layout.IntrinsicWidthHeight.Height
            r5.<init>(r3, r6, r7)
            r4.add(r5)
            int r2 = r2 + 1
            goto Le
        L28:
            java.util.List r0 = (java.util.List) r0
            r5 = 13
            r6 = 0
            r1 = 0
            r3 = 0
            r4 = 0
            r2 = r11
            long r10 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.layout.IntrinsicsMeasureScope r1 = new androidx.compose.ui.layout.IntrinsicsMeasureScope
            androidx.compose.ui.unit.LayoutDirection r2 = r9.getLayoutDirection()
            r1.<init>(r9, r2)
            androidx.compose.ui.layout.MeasureScope r1 = (androidx.compose.ui.layout.MeasureScope) r1
            androidx.compose.ui.layout.MeasureResult r9 = r8.mo38measure3p2s80s(r1, r0, r10)
            int r9 = r9.getHeight()
            return r9
    }

    default int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r9, java.util.List<? extends androidx.compose.ui.layout.IntrinsicMeasurable> r10, int r11) {
            r8 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r10.size()
            r0.<init>(r1)
            int r1 = r10.size()
            r2 = 0
        Le:
            if (r2 >= r1) goto L28
            java.lang.Object r3 = r10.get(r2)
            r4 = r0
            java.util.Collection r4 = (java.util.Collection) r4
            androidx.compose.ui.layout.IntrinsicMeasurable r3 = (androidx.compose.ui.layout.IntrinsicMeasurable) r3
            androidx.compose.ui.layout.DefaultIntrinsicMeasurable r5 = new androidx.compose.ui.layout.DefaultIntrinsicMeasurable
            androidx.compose.ui.layout.IntrinsicMinMax r6 = androidx.compose.ui.layout.IntrinsicMinMax.Min
            androidx.compose.ui.layout.IntrinsicWidthHeight r7 = androidx.compose.ui.layout.IntrinsicWidthHeight.Width
            r5.<init>(r3, r6, r7)
            r4.add(r5)
            int r2 = r2 + 1
            goto Le
        L28:
            java.util.List r0 = (java.util.List) r0
            r5 = 7
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = r11
            long r10 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.layout.IntrinsicsMeasureScope r1 = new androidx.compose.ui.layout.IntrinsicsMeasureScope
            androidx.compose.ui.unit.LayoutDirection r2 = r9.getLayoutDirection()
            r1.<init>(r9, r2)
            androidx.compose.ui.layout.MeasureScope r1 = (androidx.compose.ui.layout.MeasureScope) r1
            androidx.compose.ui.layout.MeasureResult r9 = r8.mo38measure3p2s80s(r1, r0, r10)
            int r9 = r9.getWidth()
            return r9
    }
}
