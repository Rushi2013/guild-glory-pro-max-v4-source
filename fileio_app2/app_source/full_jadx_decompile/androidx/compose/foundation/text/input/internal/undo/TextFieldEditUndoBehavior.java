package androidx.compose.foundation.text.input.internal.undo;
/* compiled from: TextUndoOperation.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/input/internal/undo/TextFieldEditUndoBehavior;", "", "(Ljava/lang/String;I)V", "MergeIfPossible", "ClearHistory", "NeverMerge", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum TextFieldEditUndoBehavior extends java.lang.Enum<androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior> {
    private static final /* synthetic */ androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior[] $VALUES = null;
    public static final androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior ClearHistory = null;
    public static final androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior MergeIfPossible = null;
    public static final androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior NeverMerge = null;

    private static final /* synthetic */ androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior[] $values() {
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r0 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r1 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.ClearHistory
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r2 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.NeverMerge
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior[] r0 = new androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior[]{r0, r1, r2}
            return r0
    }

    static {
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r0 = new androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior
            java.lang.String r1 = "MergeIfPossible"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.MergeIfPossible = r0
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r0 = new androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior
            java.lang.String r1 = "ClearHistory"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.ClearHistory = r0
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r0 = new androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior
            java.lang.String r1 = "NeverMerge"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.NeverMerge = r0
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior[] r0 = $values()
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.$VALUES = r0
            return
    }

    TextFieldEditUndoBehavior(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior> r0 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior r1 = (androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior) r1
            return r1
    }

    public static androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior[] values() {
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior[] r0 = androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior[] r0 = (androidx.compose.foundation.text.input.internal.undo.TextFieldEditUndoBehavior[]) r0
            return r0
    }
}
