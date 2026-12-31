package androidx.compose.ui.layout;
/* compiled from: LayoutModifier.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\u001c\u0010\b\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0003H\u0016J&\u0010\n\u001a\u00020\u000b*\u00020\f2\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH&ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0012\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0003H\u0016J\u001c\u0010\u0013\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0003H\u0016ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/layout/LayoutModifier;", "Landroidx/compose/ui/Modifier$Element;", "maxIntrinsicHeight", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "measurable", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "width", "maxIntrinsicWidth", "height", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicHeight", "minIntrinsicWidth", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface LayoutModifier extends androidx.compose.ui.Modifier.Element {

    /* compiled from: LayoutModifier.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        @java.lang.Deprecated
        public static boolean all(androidx.compose.ui.layout.LayoutModifier r0, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Element, java.lang.Boolean> r1) {
                boolean r0 = androidx.compose.ui.layout.LayoutModifier.access$all$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static boolean any(androidx.compose.ui.layout.LayoutModifier r0, kotlin.jvm.functions.Function1<? super androidx.compose.ui.Modifier.Element, java.lang.Boolean> r1) {
                boolean r0 = androidx.compose.ui.layout.LayoutModifier.access$any$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static <R> R foldIn(androidx.compose.ui.layout.LayoutModifier r0, R r1, kotlin.jvm.functions.Function2<? super R, ? super androidx.compose.ui.Modifier.Element, ? extends R> r2) {
                java.lang.Object r0 = androidx.compose.ui.layout.LayoutModifier.access$foldIn$jd(r0, r1, r2)
                return r0
        }

        @java.lang.Deprecated
        public static <R> R foldOut(androidx.compose.ui.layout.LayoutModifier r0, R r1, kotlin.jvm.functions.Function2<? super androidx.compose.ui.Modifier.Element, ? super R, ? extends R> r2) {
                java.lang.Object r0 = androidx.compose.ui.layout.LayoutModifier.access$foldOut$jd(r0, r1, r2)
                return r0
        }

        @java.lang.Deprecated
        public static int maxIntrinsicHeight(androidx.compose.ui.layout.LayoutModifier r0, androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
                int r0 = androidx.compose.ui.layout.LayoutModifier.access$maxIntrinsicHeight$jd(r0, r1, r2, r3)
                return r0
        }

        @java.lang.Deprecated
        public static int maxIntrinsicWidth(androidx.compose.ui.layout.LayoutModifier r0, androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
                int r0 = androidx.compose.ui.layout.LayoutModifier.access$maxIntrinsicWidth$jd(r0, r1, r2, r3)
                return r0
        }

        @java.lang.Deprecated
        public static int minIntrinsicHeight(androidx.compose.ui.layout.LayoutModifier r0, androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
                int r0 = androidx.compose.ui.layout.LayoutModifier.access$minIntrinsicHeight$jd(r0, r1, r2, r3)
                return r0
        }

        @java.lang.Deprecated
        public static int minIntrinsicWidth(androidx.compose.ui.layout.LayoutModifier r0, androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
                int r0 = androidx.compose.ui.layout.LayoutModifier.access$minIntrinsicWidth$jd(r0, r1, r2, r3)
                return r0
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.Modifier then(androidx.compose.ui.layout.LayoutModifier r0, androidx.compose.ui.Modifier r1) {
                androidx.compose.ui.Modifier r0 = androidx.compose.ui.layout.LayoutModifier.access$then$jd(r0, r1)
                return r0
        }
    }

    static /* synthetic */ boolean access$all$jd(androidx.compose.ui.layout.LayoutModifier r0, kotlin.jvm.functions.Function1 r1) {
            boolean r0 = super.all(r1)
            return r0
    }

    static /* synthetic */ boolean access$any$jd(androidx.compose.ui.layout.LayoutModifier r0, kotlin.jvm.functions.Function1 r1) {
            boolean r0 = super.any(r1)
            return r0
    }

    static /* synthetic */ java.lang.Object access$foldIn$jd(androidx.compose.ui.layout.LayoutModifier r0, java.lang.Object r1, kotlin.jvm.functions.Function2 r2) {
            java.lang.Object r0 = super.foldIn(r1, r2)
            return r0
    }

    static /* synthetic */ java.lang.Object access$foldOut$jd(androidx.compose.ui.layout.LayoutModifier r0, java.lang.Object r1, kotlin.jvm.functions.Function2 r2) {
            java.lang.Object r0 = super.foldOut(r1, r2)
            return r0
    }

    static /* synthetic */ int access$maxIntrinsicHeight$jd(androidx.compose.ui.layout.LayoutModifier r0, androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            int r0 = super.maxIntrinsicHeight(r1, r2, r3)
            return r0
    }

    static /* synthetic */ int access$maxIntrinsicWidth$jd(androidx.compose.ui.layout.LayoutModifier r0, androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            int r0 = super.maxIntrinsicWidth(r1, r2, r3)
            return r0
    }

    static /* synthetic */ int access$minIntrinsicHeight$jd(androidx.compose.ui.layout.LayoutModifier r0, androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            int r0 = super.minIntrinsicHeight(r1, r2, r3)
            return r0
    }

    static /* synthetic */ int access$minIntrinsicWidth$jd(androidx.compose.ui.layout.LayoutModifier r0, androidx.compose.ui.layout.IntrinsicMeasureScope r1, androidx.compose.ui.layout.IntrinsicMeasurable r2, int r3) {
            int r0 = super.minIntrinsicWidth(r1, r2, r3)
            return r0
    }

    static /* synthetic */ androidx.compose.ui.Modifier access$then$jd(androidx.compose.ui.layout.LayoutModifier r0, androidx.compose.ui.Modifier r1) {
            androidx.compose.ui.Modifier r0 = super.then(r1)
            return r0
    }

    default int maxIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r2, androidx.compose.ui.layout.IntrinsicMeasurable r3, int r4) {
            r1 = this;
            androidx.compose.ui.layout.MeasuringIntrinsics r0 = androidx.compose.ui.layout.MeasuringIntrinsics.INSTANCE
            int r2 = r0.maxHeight(r1, r2, r3, r4)
            return r2
    }

    default int maxIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r2, androidx.compose.ui.layout.IntrinsicMeasurable r3, int r4) {
            r1 = this;
            androidx.compose.ui.layout.MeasuringIntrinsics r0 = androidx.compose.ui.layout.MeasuringIntrinsics.INSTANCE
            int r2 = r0.maxWidth(r1, r2, r3, r4)
            return r2
    }

    /* renamed from: measure-3p2s80s */
    androidx.compose.ui.layout.MeasureResult mo64measure3p2s80s(androidx.compose.ui.layout.MeasureScope r1, androidx.compose.ui.layout.Measurable r2, long r3);

    default int minIntrinsicHeight(androidx.compose.ui.layout.IntrinsicMeasureScope r2, androidx.compose.ui.layout.IntrinsicMeasurable r3, int r4) {
            r1 = this;
            androidx.compose.ui.layout.MeasuringIntrinsics r0 = androidx.compose.ui.layout.MeasuringIntrinsics.INSTANCE
            int r2 = r0.minHeight(r1, r2, r3, r4)
            return r2
    }

    default int minIntrinsicWidth(androidx.compose.ui.layout.IntrinsicMeasureScope r2, androidx.compose.ui.layout.IntrinsicMeasurable r3, int r4) {
            r1 = this;
            androidx.compose.ui.layout.MeasuringIntrinsics r0 = androidx.compose.ui.layout.MeasuringIntrinsics.INSTANCE
            int r2 = r0.minWidth(r1, r2, r3, r4)
            return r2
    }
}
