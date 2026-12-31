package androidx.compose.foundation.text.input.internal;
/* compiled from: TransformedTextFieldState.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/foundation/text/input/internal/IndexTransformationType;", "", "(Ljava/lang/String;I)V", "Untransformed", "Insertion", "Replacement", "Deletion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum IndexTransformationType extends java.lang.Enum<androidx.compose.foundation.text.input.internal.IndexTransformationType> {
    private static final /* synthetic */ androidx.compose.foundation.text.input.internal.IndexTransformationType[] $VALUES = null;
    public static final androidx.compose.foundation.text.input.internal.IndexTransformationType Deletion = null;
    public static final androidx.compose.foundation.text.input.internal.IndexTransformationType Insertion = null;
    public static final androidx.compose.foundation.text.input.internal.IndexTransformationType Replacement = null;
    public static final androidx.compose.foundation.text.input.internal.IndexTransformationType Untransformed = null;

    private static final /* synthetic */ androidx.compose.foundation.text.input.internal.IndexTransformationType[] $values() {
            androidx.compose.foundation.text.input.internal.IndexTransformationType r0 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Untransformed
            androidx.compose.foundation.text.input.internal.IndexTransformationType r1 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Insertion
            androidx.compose.foundation.text.input.internal.IndexTransformationType r2 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Replacement
            androidx.compose.foundation.text.input.internal.IndexTransformationType r3 = androidx.compose.foundation.text.input.internal.IndexTransformationType.Deletion
            androidx.compose.foundation.text.input.internal.IndexTransformationType[] r0 = new androidx.compose.foundation.text.input.internal.IndexTransformationType[]{r0, r1, r2, r3}
            return r0
    }

    static {
            androidx.compose.foundation.text.input.internal.IndexTransformationType r0 = new androidx.compose.foundation.text.input.internal.IndexTransformationType
            java.lang.String r1 = "Untransformed"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.input.internal.IndexTransformationType.Untransformed = r0
            androidx.compose.foundation.text.input.internal.IndexTransformationType r0 = new androidx.compose.foundation.text.input.internal.IndexTransformationType
            java.lang.String r1 = "Insertion"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.input.internal.IndexTransformationType.Insertion = r0
            androidx.compose.foundation.text.input.internal.IndexTransformationType r0 = new androidx.compose.foundation.text.input.internal.IndexTransformationType
            java.lang.String r1 = "Replacement"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.input.internal.IndexTransformationType.Replacement = r0
            androidx.compose.foundation.text.input.internal.IndexTransformationType r0 = new androidx.compose.foundation.text.input.internal.IndexTransformationType
            java.lang.String r1 = "Deletion"
            r2 = 3
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.input.internal.IndexTransformationType.Deletion = r0
            androidx.compose.foundation.text.input.internal.IndexTransformationType[] r0 = $values()
            androidx.compose.foundation.text.input.internal.IndexTransformationType.$VALUES = r0
            return
    }

    IndexTransformationType(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.foundation.text.input.internal.IndexTransformationType valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.foundation.text.input.internal.IndexTransformationType> r0 = androidx.compose.foundation.text.input.internal.IndexTransformationType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.foundation.text.input.internal.IndexTransformationType r1 = (androidx.compose.foundation.text.input.internal.IndexTransformationType) r1
            return r1
    }

    public static androidx.compose.foundation.text.input.internal.IndexTransformationType[] values() {
            androidx.compose.foundation.text.input.internal.IndexTransformationType[] r0 = androidx.compose.foundation.text.input.internal.IndexTransformationType.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.foundation.text.input.internal.IndexTransformationType[] r0 = (androidx.compose.foundation.text.input.internal.IndexTransformationType[]) r0
            return r0
    }
}
