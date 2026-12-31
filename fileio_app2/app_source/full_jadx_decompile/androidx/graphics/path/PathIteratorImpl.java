package androidx.graphics.path;
/* compiled from: PathIteratorImpl.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u0000 !2\u00020\u0001:\u0001!B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H&J#\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002¢\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u0014H&J\u0006\u0010\u001c\u001a\u00020\u001dJ\u001a\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u000e2\b\b\u0002\u0010\u001f\u001a\u00020\u0012H&J\b\u0010 \u001a\u00020\u0019H&R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\""}, d2 = {"Landroidx/graphics/path/PathIteratorImpl;", "", "path", "Landroid/graphics/Path;", "conicEvaluation", "Landroidx/graphics/path/PathIterator$ConicEvaluation;", "tolerance", "", "(Landroid/graphics/Path;Landroidx/graphics/path/PathIterator$ConicEvaluation;F)V", "getConicEvaluation", "()Landroidx/graphics/path/PathIterator$ConicEvaluation;", "getPath", "()Landroid/graphics/Path;", "pointsData", "", "getTolerance", "()F", "calculateSize", "", "includeConvertedConics", "", "floatsToPoints", "", "Landroid/graphics/PointF;", "type", "Landroidx/graphics/path/PathSegment$Type;", "([FLandroidx/graphics/path/PathSegment$Type;)[Landroid/graphics/PointF;", "hasNext", "next", "Landroidx/graphics/path/PathSegment;", "points", "offset", "peek", "Companion", "graphics-path_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public abstract class PathIteratorImpl {
    private static final androidx.graphics.path.PathIteratorImpl.Companion Companion = null;
    private final androidx.graphics.path.PathIterator.ConicEvaluation conicEvaluation;
    private final android.graphics.Path path;
    private final float[] pointsData;
    private final float tolerance;

    /* compiled from: PathIteratorImpl.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/graphics/path/PathIteratorImpl$Companion;", "", "()V", "graphics-path_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    private static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* compiled from: PathIteratorImpl.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.graphics.path.PathSegment$Type[] r0 = androidx.graphics.path.PathSegment.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.graphics.path.PathSegment$Type r1 = androidx.graphics.path.PathSegment.Type.Move     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.graphics.path.PathSegment$Type r1 = androidx.graphics.path.PathSegment.Type.Line     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.graphics.path.PathSegment$Type r1 = androidx.graphics.path.PathSegment.Type.Quadratic     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.graphics.path.PathSegment$Type r1 = androidx.graphics.path.PathSegment.Type.Conic     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.graphics.path.PathSegment$Type r1 = androidx.graphics.path.PathSegment.Type.Cubic     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                androidx.graphics.path.PathIteratorImpl.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            androidx.graphics.path.PathIteratorImpl$Companion r0 = new androidx.graphics.path.PathIteratorImpl$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.graphics.path.PathIteratorImpl.Companion = r0
            java.lang.String r0 = "androidx.graphics.path"
            java.lang.System.loadLibrary(r0)
            return
    }

    public PathIteratorImpl(android.graphics.Path r2, androidx.graphics.path.PathIterator.ConicEvaluation r3, float r4) {
            r1 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "conicEvaluation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r1.<init>()
            r1.path = r2
            r1.conicEvaluation = r3
            r1.tolerance = r4
            r2 = 8
            float[] r2 = new float[r2]
            r1.pointsData = r2
            return
    }

    public /* synthetic */ PathIteratorImpl(android.graphics.Path r1, androidx.graphics.path.PathIterator.ConicEvaluation r2, float r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r5 = r4 & 2
            if (r5 == 0) goto L6
            androidx.graphics.path.PathIterator$ConicEvaluation r2 = androidx.graphics.path.PathIterator.ConicEvaluation.AsQuadratics
        L6:
            r4 = r4 & 4
            if (r4 == 0) goto Lc
            r3 = 1048576000(0x3e800000, float:0.25)
        Lc:
            r0.<init>(r1, r2, r3)
            return
    }

    private final android.graphics.PointF[] floatsToPoints(float[] r10, androidx.graphics.path.PathSegment.Type r11) {
            r9 = this;
            int[] r0 = androidx.graphics.path.PathIteratorImpl.WhenMappings.$EnumSwitchMapping$0
            int r11 = r11.ordinal()
            r11 = r0[r11]
            r0 = 0
            r1 = 1
            if (r11 == r1) goto L8a
            r2 = 3
            r3 = 2
            if (r11 == r3) goto L71
            r4 = 5
            r5 = 4
            if (r11 == r2) goto L4d
            if (r11 == r5) goto L4d
            if (r11 == r4) goto L1c
            android.graphics.PointF[] r10 = new android.graphics.PointF[r0]
            goto L98
        L1c:
            android.graphics.PointF[] r11 = new android.graphics.PointF[r5]
            android.graphics.PointF r6 = new android.graphics.PointF
            r7 = r10[r0]
            r8 = r10[r1]
            r6.<init>(r7, r8)
            r11[r0] = r6
            android.graphics.PointF r0 = new android.graphics.PointF
            r6 = r10[r3]
            r7 = r10[r2]
            r0.<init>(r6, r7)
            r11[r1] = r0
            android.graphics.PointF r0 = new android.graphics.PointF
            r1 = r10[r5]
            r4 = r10[r4]
            r0.<init>(r1, r4)
            r11[r3] = r0
            android.graphics.PointF r0 = new android.graphics.PointF
            r1 = 6
            r1 = r10[r1]
            r3 = 7
            r10 = r10[r3]
            r0.<init>(r1, r10)
            r11[r2] = r0
            goto L97
        L4d:
            android.graphics.PointF[] r11 = new android.graphics.PointF[r2]
            android.graphics.PointF r6 = new android.graphics.PointF
            r7 = r10[r0]
            r8 = r10[r1]
            r6.<init>(r7, r8)
            r11[r0] = r6
            android.graphics.PointF r0 = new android.graphics.PointF
            r6 = r10[r3]
            r2 = r10[r2]
            r0.<init>(r6, r2)
            r11[r1] = r0
            android.graphics.PointF r0 = new android.graphics.PointF
            r1 = r10[r5]
            r10 = r10[r4]
            r0.<init>(r1, r10)
            r11[r3] = r0
            goto L97
        L71:
            android.graphics.PointF[] r11 = new android.graphics.PointF[r3]
            android.graphics.PointF r4 = new android.graphics.PointF
            r5 = r10[r0]
            r6 = r10[r1]
            r4.<init>(r5, r6)
            r11[r0] = r4
            android.graphics.PointF r0 = new android.graphics.PointF
            r3 = r10[r3]
            r10 = r10[r2]
            r0.<init>(r3, r10)
            r11[r1] = r0
            goto L97
        L8a:
            android.graphics.PointF[] r11 = new android.graphics.PointF[r1]
            android.graphics.PointF r2 = new android.graphics.PointF
            r3 = r10[r0]
            r10 = r10[r1]
            r2.<init>(r3, r10)
            r11[r0] = r2
        L97:
            r10 = r11
        L98:
            return r10
    }

    public static /* synthetic */ androidx.graphics.path.PathSegment.Type next$default(androidx.graphics.path.PathIteratorImpl r0, float[] r1, int r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lc
            r3 = r3 & 2
            if (r3 == 0) goto L7
            r2 = 0
        L7:
            androidx.graphics.path.PathSegment$Type r0 = r0.next(r1, r2)
            return r0
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: next"
            r0.<init>(r1)
            throw r0
    }

    public abstract int calculateSize(boolean r1);

    public final androidx.graphics.path.PathIterator.ConicEvaluation getConicEvaluation() {
            r1 = this;
            androidx.graphics.path.PathIterator$ConicEvaluation r0 = r1.conicEvaluation
            return r0
    }

    public final android.graphics.Path getPath() {
            r1 = this;
            android.graphics.Path r0 = r1.path
            return r0
    }

    public final float getTolerance() {
            r1 = this;
            float r0 = r1.tolerance
            return r0
    }

    public abstract boolean hasNext();

    public abstract androidx.graphics.path.PathSegment.Type next(float[] r1, int r2);

    public final androidx.graphics.path.PathSegment next() {
            r4 = this;
            float[] r0 = r4.pointsData
            r1 = 0
            androidx.graphics.path.PathSegment$Type r0 = r4.next(r0, r1)
            androidx.graphics.path.PathSegment$Type r1 = androidx.graphics.path.PathSegment.Type.Done
            if (r0 != r1) goto L10
            androidx.graphics.path.PathSegment r0 = androidx.graphics.path.PathSegmentUtilities.getDoneSegment()
            return r0
        L10:
            androidx.graphics.path.PathSegment$Type r1 = androidx.graphics.path.PathSegment.Type.Close
            if (r0 != r1) goto L19
            androidx.graphics.path.PathSegment r0 = androidx.graphics.path.PathSegmentUtilities.getCloseSegment()
            return r0
        L19:
            androidx.graphics.path.PathSegment$Type r1 = androidx.graphics.path.PathSegment.Type.Conic
            if (r0 != r1) goto L23
            float[] r1 = r4.pointsData
            r2 = 6
            r1 = r1[r2]
            goto L24
        L23:
            r1 = 0
        L24:
            androidx.graphics.path.PathSegment r2 = new androidx.graphics.path.PathSegment
            float[] r3 = r4.pointsData
            android.graphics.PointF[] r3 = r4.floatsToPoints(r3, r0)
            r2.<init>(r0, r3, r1)
            return r2
    }

    public abstract androidx.graphics.path.PathSegment.Type peek();
}
