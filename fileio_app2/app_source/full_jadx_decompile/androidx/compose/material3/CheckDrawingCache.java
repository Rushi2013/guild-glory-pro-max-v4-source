package androidx.compose.material3;
/* compiled from: Checkbox.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\r"}, d2 = {"Landroidx/compose/material3/CheckDrawingCache;", "", "checkPath", "Landroidx/compose/ui/graphics/Path;", "pathMeasure", "Landroidx/compose/ui/graphics/PathMeasure;", "pathToDraw", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/PathMeasure;Landroidx/compose/ui/graphics/Path;)V", "getCheckPath", "()Landroidx/compose/ui/graphics/Path;", "getPathMeasure", "()Landroidx/compose/ui/graphics/PathMeasure;", "getPathToDraw", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class CheckDrawingCache {
    private final androidx.compose.ui.graphics.Path checkPath;
    private final androidx.compose.ui.graphics.PathMeasure pathMeasure;
    private final androidx.compose.ui.graphics.Path pathToDraw;

    public CheckDrawingCache() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public CheckDrawingCache(androidx.compose.ui.graphics.Path r1, androidx.compose.ui.graphics.PathMeasure r2, androidx.compose.ui.graphics.Path r3) {
            r0 = this;
            r0.<init>()
            r0.checkPath = r1
            r0.pathMeasure = r2
            r0.pathToDraw = r3
            return
    }

    public /* synthetic */ CheckDrawingCache(androidx.compose.ui.graphics.Path r1, androidx.compose.ui.graphics.PathMeasure r2, androidx.compose.ui.graphics.Path r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r5 = r4 & 1
            if (r5 == 0) goto L8
            androidx.compose.ui.graphics.Path r1 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
        L8:
            r5 = r4 & 2
            if (r5 == 0) goto L10
            androidx.compose.ui.graphics.PathMeasure r2 = androidx.compose.ui.graphics.AndroidPathMeasure_androidKt.PathMeasure()
        L10:
            r4 = r4 & 4
            if (r4 == 0) goto L18
            androidx.compose.ui.graphics.Path r3 = androidx.compose.ui.graphics.AndroidPath_androidKt.Path()
        L18:
            r0.<init>(r1, r2, r3)
            return
    }

    public final androidx.compose.ui.graphics.Path getCheckPath() {
            r1 = this;
            androidx.compose.ui.graphics.Path r0 = r1.checkPath
            return r0
    }

    public final androidx.compose.ui.graphics.PathMeasure getPathMeasure() {
            r1 = this;
            androidx.compose.ui.graphics.PathMeasure r0 = r1.pathMeasure
            return r0
    }

    public final androidx.compose.ui.graphics.Path getPathToDraw() {
            r1 = this;
            androidx.compose.ui.graphics.Path r0 = r1.pathToDraw
            return r0
    }
}
