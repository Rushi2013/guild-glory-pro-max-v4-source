package androidx.compose.ui.focus;
/* compiled from: FocusTransactions.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/focus/CustomDestinationResult;", "", "(Ljava/lang/String;I)V", "None", "Cancelled", "Redirected", "RedirectCancelled", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum CustomDestinationResult extends java.lang.Enum<androidx.compose.ui.focus.CustomDestinationResult> {
    private static final /* synthetic */ androidx.compose.ui.focus.CustomDestinationResult[] $VALUES = null;
    public static final androidx.compose.ui.focus.CustomDestinationResult Cancelled = null;
    public static final androidx.compose.ui.focus.CustomDestinationResult None = null;
    public static final androidx.compose.ui.focus.CustomDestinationResult RedirectCancelled = null;
    public static final androidx.compose.ui.focus.CustomDestinationResult Redirected = null;

    private static final /* synthetic */ androidx.compose.ui.focus.CustomDestinationResult[] $values() {
            androidx.compose.ui.focus.CustomDestinationResult r0 = androidx.compose.ui.focus.CustomDestinationResult.None
            androidx.compose.ui.focus.CustomDestinationResult r1 = androidx.compose.ui.focus.CustomDestinationResult.Cancelled
            androidx.compose.ui.focus.CustomDestinationResult r2 = androidx.compose.ui.focus.CustomDestinationResult.Redirected
            androidx.compose.ui.focus.CustomDestinationResult r3 = androidx.compose.ui.focus.CustomDestinationResult.RedirectCancelled
            androidx.compose.ui.focus.CustomDestinationResult[] r0 = new androidx.compose.ui.focus.CustomDestinationResult[]{r0, r1, r2, r3}
            return r0
    }

    static {
            androidx.compose.ui.focus.CustomDestinationResult r0 = new androidx.compose.ui.focus.CustomDestinationResult
            java.lang.String r1 = "None"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.ui.focus.CustomDestinationResult.None = r0
            androidx.compose.ui.focus.CustomDestinationResult r0 = new androidx.compose.ui.focus.CustomDestinationResult
            java.lang.String r1 = "Cancelled"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.ui.focus.CustomDestinationResult.Cancelled = r0
            androidx.compose.ui.focus.CustomDestinationResult r0 = new androidx.compose.ui.focus.CustomDestinationResult
            java.lang.String r1 = "Redirected"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.ui.focus.CustomDestinationResult.Redirected = r0
            androidx.compose.ui.focus.CustomDestinationResult r0 = new androidx.compose.ui.focus.CustomDestinationResult
            java.lang.String r1 = "RedirectCancelled"
            r2 = 3
            r0.<init>(r1, r2)
            androidx.compose.ui.focus.CustomDestinationResult.RedirectCancelled = r0
            androidx.compose.ui.focus.CustomDestinationResult[] r0 = $values()
            androidx.compose.ui.focus.CustomDestinationResult.$VALUES = r0
            return
    }

    CustomDestinationResult(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.ui.focus.CustomDestinationResult valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.ui.focus.CustomDestinationResult> r0 = androidx.compose.ui.focus.CustomDestinationResult.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.ui.focus.CustomDestinationResult r1 = (androidx.compose.ui.focus.CustomDestinationResult) r1
            return r1
    }

    public static androidx.compose.ui.focus.CustomDestinationResult[] values() {
            androidx.compose.ui.focus.CustomDestinationResult[] r0 = androidx.compose.ui.focus.CustomDestinationResult.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.ui.focus.CustomDestinationResult[] r0 = (androidx.compose.ui.focus.CustomDestinationResult[]) r0
            return r0
    }
}
