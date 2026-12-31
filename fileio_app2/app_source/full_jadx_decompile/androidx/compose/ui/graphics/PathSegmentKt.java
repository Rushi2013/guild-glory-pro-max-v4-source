package androidx.compose.ui.graphics;
/* compiled from: PathSegment.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"CloseSegment", "Landroidx/compose/ui/graphics/PathSegment;", "getCloseSegment", "()Landroidx/compose/ui/graphics/PathSegment;", "DoneSegment", "getDoneSegment", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PathSegmentKt {
    private static final androidx.compose.ui.graphics.PathSegment CloseSegment = null;
    private static final androidx.compose.ui.graphics.PathSegment DoneSegment = null;

    static {
            androidx.compose.ui.graphics.PathSegment r0 = new androidx.compose.ui.graphics.PathSegment
            androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Done
            r2 = 0
            float[] r3 = new float[r2]
            r4 = 0
            r0.<init>(r1, r3, r4)
            androidx.compose.ui.graphics.PathSegmentKt.DoneSegment = r0
            androidx.compose.ui.graphics.PathSegment r0 = new androidx.compose.ui.graphics.PathSegment
            androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Close
            float[] r2 = new float[r2]
            r0.<init>(r1, r2, r4)
            androidx.compose.ui.graphics.PathSegmentKt.CloseSegment = r0
            return
    }

    public static final androidx.compose.ui.graphics.PathSegment getCloseSegment() {
            androidx.compose.ui.graphics.PathSegment r0 = androidx.compose.ui.graphics.PathSegmentKt.CloseSegment
            return r0
    }

    public static final androidx.compose.ui.graphics.PathSegment getDoneSegment() {
            androidx.compose.ui.graphics.PathSegment r0 = androidx.compose.ui.graphics.PathSegmentKt.DoneSegment
            return r0
    }
}
