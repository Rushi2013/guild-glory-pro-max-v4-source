package androidx.compose.material3;
/* compiled from: BottomSheetScaffold.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/material3/BottomSheetScaffoldState;", "", "bottomSheetState", "Landroidx/compose/material3/SheetState;", "snackbarHostState", "Landroidx/compose/material3/SnackbarHostState;", "(Landroidx/compose/material3/SheetState;Landroidx/compose/material3/SnackbarHostState;)V", "getBottomSheetState", "()Landroidx/compose/material3/SheetState;", "getSnackbarHostState", "()Landroidx/compose/material3/SnackbarHostState;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BottomSheetScaffoldState {
    public static final int $stable = 0;
    private final androidx.compose.material3.SheetState bottomSheetState;
    private final androidx.compose.material3.SnackbarHostState snackbarHostState;

    static {
            return
    }

    public BottomSheetScaffoldState(androidx.compose.material3.SheetState r1, androidx.compose.material3.SnackbarHostState r2) {
            r0 = this;
            r0.<init>()
            r0.bottomSheetState = r1
            r0.snackbarHostState = r2
            return
    }

    public final androidx.compose.material3.SheetState getBottomSheetState() {
            r1 = this;
            androidx.compose.material3.SheetState r0 = r1.bottomSheetState
            return r0
    }

    public final androidx.compose.material3.SnackbarHostState getSnackbarHostState() {
            r1 = this;
            androidx.compose.material3.SnackbarHostState r0 = r1.snackbarHostState
            return r0
    }
}
