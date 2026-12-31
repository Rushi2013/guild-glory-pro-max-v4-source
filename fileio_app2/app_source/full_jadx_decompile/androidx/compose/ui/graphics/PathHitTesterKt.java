package androidx.compose.ui.graphics;
/* compiled from: PathHitTester.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\b\b\u0003\u0010\u0005\u001a\u00020\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"EmptyPath", "Landroidx/compose/ui/graphics/Path;", "PathHitTester", "Landroidx/compose/ui/graphics/PathHitTester;", "path", "tolerance", "", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PathHitTesterKt {
    private static final androidx.compose.ui.graphics.Path EmptyPath = null;

    static {
            androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
            androidx.compose.ui.graphics.PathHitTesterKt.EmptyPath = r0
            return
    }

    public static final androidx.compose.ui.graphics.PathHitTester PathHitTester(androidx.compose.ui.graphics.Path r1, float r2) {
            androidx.compose.ui.graphics.PathHitTester r0 = new androidx.compose.ui.graphics.PathHitTester
            r0.<init>()
            r0.updatePath(r1, r2)
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.graphics.PathHitTester PathHitTester$default(androidx.compose.ui.graphics.Path r0, float r1, int r2, java.lang.Object r3) {
            r2 = r2 & 2
            if (r2 == 0) goto L6
            r1 = 1056964608(0x3f000000, float:0.5)
        L6:
            androidx.compose.ui.graphics.PathHitTester r0 = PathHitTester(r0, r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.ui.graphics.Path access$getEmptyPath$p() {
            androidx.compose.ui.graphics.Path r0 = androidx.compose.ui.graphics.PathHitTesterKt.EmptyPath
            return r0
    }
}
