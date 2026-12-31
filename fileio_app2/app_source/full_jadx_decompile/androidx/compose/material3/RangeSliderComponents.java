package androidx.compose.material3;
/* compiled from: Slider.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/RangeSliderComponents;", "", "(Ljava/lang/String;I)V", "ENDTHUMB", "STARTTHUMB", "TRACK", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
enum RangeSliderComponents extends java.lang.Enum<androidx.compose.material3.RangeSliderComponents> {
    private static final /* synthetic */ androidx.compose.material3.RangeSliderComponents[] $VALUES = null;
    public static final androidx.compose.material3.RangeSliderComponents ENDTHUMB = null;
    public static final androidx.compose.material3.RangeSliderComponents STARTTHUMB = null;
    public static final androidx.compose.material3.RangeSliderComponents TRACK = null;

    private static final /* synthetic */ androidx.compose.material3.RangeSliderComponents[] $values() {
            androidx.compose.material3.RangeSliderComponents r0 = androidx.compose.material3.RangeSliderComponents.ENDTHUMB
            androidx.compose.material3.RangeSliderComponents r1 = androidx.compose.material3.RangeSliderComponents.STARTTHUMB
            androidx.compose.material3.RangeSliderComponents r2 = androidx.compose.material3.RangeSliderComponents.TRACK
            androidx.compose.material3.RangeSliderComponents[] r0 = new androidx.compose.material3.RangeSliderComponents[]{r0, r1, r2}
            return r0
    }

    static {
            androidx.compose.material3.RangeSliderComponents r0 = new androidx.compose.material3.RangeSliderComponents
            java.lang.String r1 = "ENDTHUMB"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.material3.RangeSliderComponents.ENDTHUMB = r0
            androidx.compose.material3.RangeSliderComponents r0 = new androidx.compose.material3.RangeSliderComponents
            java.lang.String r1 = "STARTTHUMB"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.material3.RangeSliderComponents.STARTTHUMB = r0
            androidx.compose.material3.RangeSliderComponents r0 = new androidx.compose.material3.RangeSliderComponents
            java.lang.String r1 = "TRACK"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.material3.RangeSliderComponents.TRACK = r0
            androidx.compose.material3.RangeSliderComponents[] r0 = $values()
            androidx.compose.material3.RangeSliderComponents.$VALUES = r0
            return
    }

    RangeSliderComponents(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.material3.RangeSliderComponents valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.material3.RangeSliderComponents> r0 = androidx.compose.material3.RangeSliderComponents.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.material3.RangeSliderComponents r1 = (androidx.compose.material3.RangeSliderComponents) r1
            return r1
    }

    public static androidx.compose.material3.RangeSliderComponents[] values() {
            androidx.compose.material3.RangeSliderComponents[] r0 = androidx.compose.material3.RangeSliderComponents.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.material3.RangeSliderComponents[] r0 = (androidx.compose.material3.RangeSliderComponents[]) r0
            return r0
    }
}
