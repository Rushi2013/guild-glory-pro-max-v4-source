package androidx.compose.material3;
/* compiled from: ListItem.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
/* synthetic */ class ListItemMeasurePolicy$minIntrinsicHeight$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function2<androidx.compose.ui.layout.IntrinsicMeasurable, java.lang.Integer, java.lang.Integer> {
    public static final androidx.compose.material3.ListItemMeasurePolicy$minIntrinsicHeight$1 INSTANCE = null;

    static {
            androidx.compose.material3.ListItemMeasurePolicy$minIntrinsicHeight$1 r0 = new androidx.compose.material3.ListItemMeasurePolicy$minIntrinsicHeight$1
            r0.<init>()
            androidx.compose.material3.ListItemMeasurePolicy$minIntrinsicHeight$1.INSTANCE = r0
            return
    }

    ListItemMeasurePolicy$minIntrinsicHeight$1() {
            r6 = this;
            java.lang.Class<androidx.compose.ui.layout.IntrinsicMeasurable> r2 = androidx.compose.ui.layout.IntrinsicMeasurable.class
            java.lang.String r4 = "minIntrinsicHeight(I)I"
            r5 = 0
            r1 = 2
            java.lang.String r3 = "minIntrinsicHeight"
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public final java.lang.Integer invoke(androidx.compose.ui.layout.IntrinsicMeasurable r1, int r2) {
            r0 = this;
            int r1 = r1.minIntrinsicHeight(r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ java.lang.Integer invoke(androidx.compose.ui.layout.IntrinsicMeasurable r1, java.lang.Integer r2) {
            r0 = this;
            androidx.compose.ui.layout.IntrinsicMeasurable r1 = (androidx.compose.ui.layout.IntrinsicMeasurable) r1
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Integer r1 = r0.invoke(r1, r2)
            return r1
    }
}
