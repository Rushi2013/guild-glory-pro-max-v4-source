package androidx.compose.foundation.text.input.internal.undo;
/* compiled from: TextUndoOperation.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/input/internal/undo/TextDeleteType;", "", "(Ljava/lang/String;I)V", "Start", "End", "Inner", "NotByUser", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum TextDeleteType extends java.lang.Enum<androidx.compose.foundation.text.input.internal.undo.TextDeleteType> {
    private static final /* synthetic */ androidx.compose.foundation.text.input.internal.undo.TextDeleteType[] $VALUES = null;
    public static final androidx.compose.foundation.text.input.internal.undo.TextDeleteType End = null;
    public static final androidx.compose.foundation.text.input.internal.undo.TextDeleteType Inner = null;
    public static final androidx.compose.foundation.text.input.internal.undo.TextDeleteType NotByUser = null;
    public static final androidx.compose.foundation.text.input.internal.undo.TextDeleteType Start = null;

    private static final /* synthetic */ androidx.compose.foundation.text.input.internal.undo.TextDeleteType[] $values() {
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r0 = androidx.compose.foundation.text.input.internal.undo.TextDeleteType.Start
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r1 = androidx.compose.foundation.text.input.internal.undo.TextDeleteType.End
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r2 = androidx.compose.foundation.text.input.internal.undo.TextDeleteType.Inner
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r3 = androidx.compose.foundation.text.input.internal.undo.TextDeleteType.NotByUser
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType[] r0 = new androidx.compose.foundation.text.input.internal.undo.TextDeleteType[]{r0, r1, r2, r3}
            return r0
    }

    static {
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r0 = new androidx.compose.foundation.text.input.internal.undo.TextDeleteType
            java.lang.String r1 = "Start"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType.Start = r0
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r0 = new androidx.compose.foundation.text.input.internal.undo.TextDeleteType
            java.lang.String r1 = "End"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType.End = r0
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r0 = new androidx.compose.foundation.text.input.internal.undo.TextDeleteType
            java.lang.String r1 = "Inner"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType.Inner = r0
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r0 = new androidx.compose.foundation.text.input.internal.undo.TextDeleteType
            java.lang.String r1 = "NotByUser"
            r2 = 3
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType.NotByUser = r0
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType[] r0 = $values()
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType.$VALUES = r0
            return
    }

    TextDeleteType(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.foundation.text.input.internal.undo.TextDeleteType valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.foundation.text.input.internal.undo.TextDeleteType> r0 = androidx.compose.foundation.text.input.internal.undo.TextDeleteType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType r1 = (androidx.compose.foundation.text.input.internal.undo.TextDeleteType) r1
            return r1
    }

    public static androidx.compose.foundation.text.input.internal.undo.TextDeleteType[] values() {
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType[] r0 = androidx.compose.foundation.text.input.internal.undo.TextDeleteType.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.foundation.text.input.internal.undo.TextDeleteType[] r0 = (androidx.compose.foundation.text.input.internal.undo.TextDeleteType[]) r0
            return r0
    }
}
