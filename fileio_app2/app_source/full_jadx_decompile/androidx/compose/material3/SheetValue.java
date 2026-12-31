package androidx.compose.material3;
/* compiled from: SheetDefaults.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/SheetValue;", "", "(Ljava/lang/String;I)V", "Hidden", "Expanded", "PartiallyExpanded", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum SheetValue extends java.lang.Enum<androidx.compose.material3.SheetValue> {
    private static final /* synthetic */ androidx.compose.material3.SheetValue[] $VALUES = null;
    public static final androidx.compose.material3.SheetValue Expanded = null;
    public static final androidx.compose.material3.SheetValue Hidden = null;
    public static final androidx.compose.material3.SheetValue PartiallyExpanded = null;

    private static final /* synthetic */ androidx.compose.material3.SheetValue[] $values() {
            androidx.compose.material3.SheetValue r0 = androidx.compose.material3.SheetValue.Hidden
            androidx.compose.material3.SheetValue r1 = androidx.compose.material3.SheetValue.Expanded
            androidx.compose.material3.SheetValue r2 = androidx.compose.material3.SheetValue.PartiallyExpanded
            androidx.compose.material3.SheetValue[] r0 = new androidx.compose.material3.SheetValue[]{r0, r1, r2}
            return r0
    }

    static {
            androidx.compose.material3.SheetValue r0 = new androidx.compose.material3.SheetValue
            java.lang.String r1 = "Hidden"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.material3.SheetValue.Hidden = r0
            androidx.compose.material3.SheetValue r0 = new androidx.compose.material3.SheetValue
            java.lang.String r1 = "Expanded"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.material3.SheetValue.Expanded = r0
            androidx.compose.material3.SheetValue r0 = new androidx.compose.material3.SheetValue
            java.lang.String r1 = "PartiallyExpanded"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.material3.SheetValue.PartiallyExpanded = r0
            androidx.compose.material3.SheetValue[] r0 = $values()
            androidx.compose.material3.SheetValue.$VALUES = r0
            return
    }

    SheetValue(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.material3.SheetValue valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.material3.SheetValue> r0 = androidx.compose.material3.SheetValue.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.material3.SheetValue r1 = (androidx.compose.material3.SheetValue) r1
            return r1
    }

    public static androidx.compose.material3.SheetValue[] values() {
            androidx.compose.material3.SheetValue[] r0 = androidx.compose.material3.SheetValue.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.material3.SheetValue[] r0 = (androidx.compose.material3.SheetValue[]) r0
            return r0
    }
}
