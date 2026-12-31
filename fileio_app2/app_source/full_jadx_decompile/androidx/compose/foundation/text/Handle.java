package androidx.compose.foundation.text;
/* compiled from: CoreTextField.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/Handle;", "", "(Ljava/lang/String;I)V", "Cursor", "SelectionStart", "SelectionEnd", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum Handle extends java.lang.Enum<androidx.compose.foundation.text.Handle> {
    private static final /* synthetic */ androidx.compose.foundation.text.Handle[] $VALUES = null;
    public static final androidx.compose.foundation.text.Handle Cursor = null;
    public static final androidx.compose.foundation.text.Handle SelectionEnd = null;
    public static final androidx.compose.foundation.text.Handle SelectionStart = null;

    private static final /* synthetic */ androidx.compose.foundation.text.Handle[] $values() {
            androidx.compose.foundation.text.Handle r0 = androidx.compose.foundation.text.Handle.Cursor
            androidx.compose.foundation.text.Handle r1 = androidx.compose.foundation.text.Handle.SelectionStart
            androidx.compose.foundation.text.Handle r2 = androidx.compose.foundation.text.Handle.SelectionEnd
            androidx.compose.foundation.text.Handle[] r0 = new androidx.compose.foundation.text.Handle[]{r0, r1, r2}
            return r0
    }

    static {
            androidx.compose.foundation.text.Handle r0 = new androidx.compose.foundation.text.Handle
            java.lang.String r1 = "Cursor"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.Handle.Cursor = r0
            androidx.compose.foundation.text.Handle r0 = new androidx.compose.foundation.text.Handle
            java.lang.String r1 = "SelectionStart"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.Handle.SelectionStart = r0
            androidx.compose.foundation.text.Handle r0 = new androidx.compose.foundation.text.Handle
            java.lang.String r1 = "SelectionEnd"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.Handle.SelectionEnd = r0
            androidx.compose.foundation.text.Handle[] r0 = $values()
            androidx.compose.foundation.text.Handle.$VALUES = r0
            return
    }

    Handle(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.foundation.text.Handle valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.foundation.text.Handle> r0 = androidx.compose.foundation.text.Handle.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.foundation.text.Handle r1 = (androidx.compose.foundation.text.Handle) r1
            return r1
    }

    public static androidx.compose.foundation.text.Handle[] values() {
            androidx.compose.foundation.text.Handle[] r0 = androidx.compose.foundation.text.Handle.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.foundation.text.Handle[] r0 = (androidx.compose.foundation.text.Handle[]) r0
            return r0
    }
}
