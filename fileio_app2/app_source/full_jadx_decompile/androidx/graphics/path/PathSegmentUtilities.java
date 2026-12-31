package androidx.graphics.path;
/* compiled from: PathSegment.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"CloseSegment", "Landroidx/graphics/path/PathSegment;", "getCloseSegment", "()Landroidx/graphics/path/PathSegment;", "DoneSegment", "getDoneSegment", "graphics-path_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class PathSegmentUtilities {
    private static final androidx.graphics.path.PathSegment CloseSegment = null;
    private static final androidx.graphics.path.PathSegment DoneSegment = null;

    static {
            androidx.graphics.path.PathSegment r0 = new androidx.graphics.path.PathSegment
            androidx.graphics.path.PathSegment$Type r1 = androidx.graphics.path.PathSegment.Type.Done
            r2 = 0
            android.graphics.PointF[] r3 = new android.graphics.PointF[r2]
            r4 = 0
            r0.<init>(r1, r3, r4)
            androidx.graphics.path.PathSegmentUtilities.DoneSegment = r0
            androidx.graphics.path.PathSegment r0 = new androidx.graphics.path.PathSegment
            androidx.graphics.path.PathSegment$Type r1 = androidx.graphics.path.PathSegment.Type.Close
            android.graphics.PointF[] r2 = new android.graphics.PointF[r2]
            r0.<init>(r1, r2, r4)
            androidx.graphics.path.PathSegmentUtilities.CloseSegment = r0
            return
    }

    public static final androidx.graphics.path.PathSegment getCloseSegment() {
            androidx.graphics.path.PathSegment r0 = androidx.graphics.path.PathSegmentUtilities.CloseSegment
            return r0
    }

    public static final androidx.graphics.path.PathSegment getDoneSegment() {
            androidx.graphics.path.PathSegment r0 = androidx.graphics.path.PathSegmentUtilities.DoneSegment
            return r0
    }
}
