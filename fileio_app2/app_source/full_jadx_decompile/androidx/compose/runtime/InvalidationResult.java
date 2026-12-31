package androidx.compose.runtime;
/* compiled from: Composer.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/InvalidationResult;", "", "(Ljava/lang/String;I)V", "IGNORED", "SCHEDULED", "DEFERRED", "IMMINENT", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum InvalidationResult extends java.lang.Enum<androidx.compose.runtime.InvalidationResult> {
    private static final /* synthetic */ androidx.compose.runtime.InvalidationResult[] $VALUES = null;
    public static final androidx.compose.runtime.InvalidationResult DEFERRED = null;
    public static final androidx.compose.runtime.InvalidationResult IGNORED = null;
    public static final androidx.compose.runtime.InvalidationResult IMMINENT = null;
    public static final androidx.compose.runtime.InvalidationResult SCHEDULED = null;

    private static final /* synthetic */ androidx.compose.runtime.InvalidationResult[] $values() {
            androidx.compose.runtime.InvalidationResult r0 = androidx.compose.runtime.InvalidationResult.IGNORED
            androidx.compose.runtime.InvalidationResult r1 = androidx.compose.runtime.InvalidationResult.SCHEDULED
            androidx.compose.runtime.InvalidationResult r2 = androidx.compose.runtime.InvalidationResult.DEFERRED
            androidx.compose.runtime.InvalidationResult r3 = androidx.compose.runtime.InvalidationResult.IMMINENT
            androidx.compose.runtime.InvalidationResult[] r0 = new androidx.compose.runtime.InvalidationResult[]{r0, r1, r2, r3}
            return r0
    }

    static {
            androidx.compose.runtime.InvalidationResult r0 = new androidx.compose.runtime.InvalidationResult
            java.lang.String r1 = "IGNORED"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.runtime.InvalidationResult.IGNORED = r0
            androidx.compose.runtime.InvalidationResult r0 = new androidx.compose.runtime.InvalidationResult
            java.lang.String r1 = "SCHEDULED"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.runtime.InvalidationResult.SCHEDULED = r0
            androidx.compose.runtime.InvalidationResult r0 = new androidx.compose.runtime.InvalidationResult
            java.lang.String r1 = "DEFERRED"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.runtime.InvalidationResult.DEFERRED = r0
            androidx.compose.runtime.InvalidationResult r0 = new androidx.compose.runtime.InvalidationResult
            java.lang.String r1 = "IMMINENT"
            r2 = 3
            r0.<init>(r1, r2)
            androidx.compose.runtime.InvalidationResult.IMMINENT = r0
            androidx.compose.runtime.InvalidationResult[] r0 = $values()
            androidx.compose.runtime.InvalidationResult.$VALUES = r0
            return
    }

    InvalidationResult(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.runtime.InvalidationResult valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.runtime.InvalidationResult> r0 = androidx.compose.runtime.InvalidationResult.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.runtime.InvalidationResult r1 = (androidx.compose.runtime.InvalidationResult) r1
            return r1
    }

    public static androidx.compose.runtime.InvalidationResult[] values() {
            androidx.compose.runtime.InvalidationResult[] r0 = androidx.compose.runtime.InvalidationResult.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.runtime.InvalidationResult[] r0 = (androidx.compose.runtime.InvalidationResult[]) r0
            return r0
    }
}
