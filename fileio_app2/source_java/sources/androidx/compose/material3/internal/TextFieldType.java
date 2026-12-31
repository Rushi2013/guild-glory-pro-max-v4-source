package androidx.compose.material3.internal;
/* compiled from: TextFieldImpl.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/material3/internal/TextFieldType;", "", "(Ljava/lang/String;I)V", "Filled", "Outlined", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum TextFieldType extends java.lang.Enum<androidx.compose.material3.internal.TextFieldType> {
    private static final /* synthetic */ androidx.compose.material3.internal.TextFieldType[] $VALUES = null;
    public static final androidx.compose.material3.internal.TextFieldType Filled = null;
    public static final androidx.compose.material3.internal.TextFieldType Outlined = null;

    private static final /* synthetic */ androidx.compose.material3.internal.TextFieldType[] $values() {
            androidx.compose.material3.internal.TextFieldType r0 = androidx.compose.material3.internal.TextFieldType.Filled
            androidx.compose.material3.internal.TextFieldType r1 = androidx.compose.material3.internal.TextFieldType.Outlined
            androidx.compose.material3.internal.TextFieldType[] r0 = new androidx.compose.material3.internal.TextFieldType[]{r0, r1}
            return r0
    }

    static {
            androidx.compose.material3.internal.TextFieldType r0 = new androidx.compose.material3.internal.TextFieldType
            java.lang.String r1 = "Filled"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.material3.internal.TextFieldType.Filled = r0
            androidx.compose.material3.internal.TextFieldType r0 = new androidx.compose.material3.internal.TextFieldType
            java.lang.String r1 = "Outlined"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.material3.internal.TextFieldType.Outlined = r0
            androidx.compose.material3.internal.TextFieldType[] r0 = $values()
            androidx.compose.material3.internal.TextFieldType.$VALUES = r0
            return
    }

    TextFieldType(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.material3.internal.TextFieldType valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.material3.internal.TextFieldType> r0 = androidx.compose.material3.internal.TextFieldType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.material3.internal.TextFieldType r1 = (androidx.compose.material3.internal.TextFieldType) r1
            return r1
    }

    public static androidx.compose.material3.internal.TextFieldType[] values() {
            androidx.compose.material3.internal.TextFieldType[] r0 = androidx.compose.material3.internal.TextFieldType.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.material3.internal.TextFieldType[] r0 = (androidx.compose.material3.internal.TextFieldType[]) r0
            return r0
    }
}
