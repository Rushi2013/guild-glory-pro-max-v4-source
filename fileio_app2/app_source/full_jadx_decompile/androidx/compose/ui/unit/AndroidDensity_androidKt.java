package androidx.compose.ui.unit;
/* compiled from: AndroidDensity.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"Density", "Landroidx/compose/ui/unit/Density;", "context", "Landroid/content/Context;", "ui-unit_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidDensity_androidKt {
    public static final androidx.compose.ui.unit.Density Density(android.content.Context r3) {
            android.content.res.Resources r0 = r3.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            float r0 = r0.fontScale
            androidx.compose.ui.unit.DensityWithConverter r1 = new androidx.compose.ui.unit.DensityWithConverter
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            float r3 = r3.density
            androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory r2 = androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory.INSTANCE
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r2 = r2.forScale(r0)
            if (r2 != 0) goto L25
            androidx.compose.ui.unit.LinearFontScaleConverter r2 = new androidx.compose.ui.unit.LinearFontScaleConverter
            r2.<init>(r0)
            androidx.compose.ui.unit.fontscaling.FontScaleConverter r2 = (androidx.compose.ui.unit.fontscaling.FontScaleConverter) r2
        L25:
            r1.<init>(r3, r0, r2)
            androidx.compose.ui.unit.Density r1 = (androidx.compose.ui.unit.Density) r1
            return r1
    }
}
