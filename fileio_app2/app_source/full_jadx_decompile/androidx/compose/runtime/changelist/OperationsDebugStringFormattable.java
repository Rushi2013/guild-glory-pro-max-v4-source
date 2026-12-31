package androidx.compose.runtime.changelist;
/* compiled from: Operations.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b \u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0004H&¨\u0006\u0006"}, d2 = {"Landroidx/compose/runtime/changelist/OperationsDebugStringFormattable;", "", "()V", "toDebugString", "", "linePrefix", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class OperationsDebugStringFormattable {
    public static final int $stable = 0;

    static {
            return
    }

    public OperationsDebugStringFormattable() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ java.lang.String toDebugString$default(androidx.compose.runtime.changelist.OperationsDebugStringFormattable r0, java.lang.String r1, int r2, java.lang.Object r3) {
            if (r3 != 0) goto Ld
            r2 = r2 & 1
            if (r2 == 0) goto L8
            java.lang.String r1 = "  "
        L8:
            java.lang.String r0 = r0.toDebugString(r1)
            return r0
        Ld:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: toDebugString"
            r0.<init>(r1)
            throw r0
    }

    public abstract java.lang.String toDebugString(java.lang.String r1);
}
