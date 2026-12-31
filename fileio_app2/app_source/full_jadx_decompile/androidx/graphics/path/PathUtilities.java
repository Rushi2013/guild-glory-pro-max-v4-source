package androidx.graphics.path;
/* compiled from: PathIterator.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\u001a\r\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0086\u0002\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"iterator", "Landroidx/graphics/path/PathIterator;", "Landroid/graphics/Path;", "conicEvaluation", "Landroidx/graphics/path/PathIterator$ConicEvaluation;", "tolerance", "", "graphics-path_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class PathUtilities {
    public static final androidx.graphics.path.PathIterator iterator(android.graphics.Path r7) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            androidx.graphics.path.PathIterator r0 = new androidx.graphics.path.PathIterator
            r5 = 6
            r6 = 0
            r3 = 0
            r4 = 0
            r1 = r0
            r2 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            return r0
    }

    public static final androidx.graphics.path.PathIterator iterator(android.graphics.Path r1, androidx.graphics.path.PathIterator.ConicEvaluation r2, float r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "conicEvaluation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            androidx.graphics.path.PathIterator r0 = new androidx.graphics.path.PathIterator
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static /* synthetic */ androidx.graphics.path.PathIterator iterator$default(android.graphics.Path r0, androidx.graphics.path.PathIterator.ConicEvaluation r1, float r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L6
            r2 = 1048576000(0x3e800000, float:0.25)
        L6:
            androidx.graphics.path.PathIterator r0 = iterator(r0, r1, r2)
            return r0
    }
}
