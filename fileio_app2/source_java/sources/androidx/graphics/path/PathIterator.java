package androidx.graphics.path;
/* compiled from: PathIterator.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015J\t\u0010\u0016\u001a\u00020\u0015H\u0096\u0002J\t\u0010\u0017\u001a\u00020\u0002H\u0096\u0002J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0013H\u0007J\u0006\u0010\u001c\u001a\u00020\u0018R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Landroidx/graphics/path/PathIterator;", "", "Landroidx/graphics/path/PathSegment;", "path", "Landroid/graphics/Path;", "conicEvaluation", "Landroidx/graphics/path/PathIterator$ConicEvaluation;", "tolerance", "", "(Landroid/graphics/Path;Landroidx/graphics/path/PathIterator$ConicEvaluation;F)V", "getConicEvaluation", "()Landroidx/graphics/path/PathIterator$ConicEvaluation;", "implementation", "Landroidx/graphics/path/PathIteratorImpl;", "getPath", "()Landroid/graphics/Path;", "getTolerance", "()F", "calculateSize", "", "includeConvertedConics", "", "hasNext", "next", "Landroidx/graphics/path/PathSegment$Type;", "points", "", "offset", "peek", "ConicEvaluation", "graphics-path_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class PathIterator implements java.util.Iterator<androidx.graphics.path.PathSegment>, kotlin.jvm.internal.markers.KMappedMarker {
    private final androidx.graphics.path.PathIterator.ConicEvaluation conicEvaluation;
    private final androidx.graphics.path.PathIteratorImpl implementation;
    private final android.graphics.Path path;
    private final float tolerance;

    /* compiled from: PathIterator.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/graphics/path/PathIterator$ConicEvaluation;", "", "(Ljava/lang/String;I)V", "AsConic", "AsQuadratics", "graphics-path_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
    public enum ConicEvaluation extends java.lang.Enum<androidx.graphics.path.PathIterator.ConicEvaluation> {
        private static final /* synthetic */ androidx.graphics.path.PathIterator.ConicEvaluation[] $VALUES = null;
        public static final androidx.graphics.path.PathIterator.ConicEvaluation AsConic = null;
        public static final androidx.graphics.path.PathIterator.ConicEvaluation AsQuadratics = null;

        private static final /* synthetic */ androidx.graphics.path.PathIterator.ConicEvaluation[] $values() {
                androidx.graphics.path.PathIterator$ConicEvaluation r0 = androidx.graphics.path.PathIterator.ConicEvaluation.AsConic
                androidx.graphics.path.PathIterator$ConicEvaluation r1 = androidx.graphics.path.PathIterator.ConicEvaluation.AsQuadratics
                androidx.graphics.path.PathIterator$ConicEvaluation[] r0 = new androidx.graphics.path.PathIterator.ConicEvaluation[]{r0, r1}
                return r0
        }

        static {
                androidx.graphics.path.PathIterator$ConicEvaluation r0 = new androidx.graphics.path.PathIterator$ConicEvaluation
                java.lang.String r1 = "AsConic"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.graphics.path.PathIterator.ConicEvaluation.AsConic = r0
                androidx.graphics.path.PathIterator$ConicEvaluation r0 = new androidx.graphics.path.PathIterator$ConicEvaluation
                java.lang.String r1 = "AsQuadratics"
                r2 = 1
                r0.<init>(r1, r2)
                androidx.graphics.path.PathIterator.ConicEvaluation.AsQuadratics = r0
                androidx.graphics.path.PathIterator$ConicEvaluation[] r0 = $values()
                androidx.graphics.path.PathIterator.ConicEvaluation.$VALUES = r0
                return
        }

        ConicEvaluation(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static androidx.graphics.path.PathIterator.ConicEvaluation valueOf(java.lang.String r1) {
                java.lang.Class<androidx.graphics.path.PathIterator$ConicEvaluation> r0 = androidx.graphics.path.PathIterator.ConicEvaluation.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.graphics.path.PathIterator$ConicEvaluation r1 = (androidx.graphics.path.PathIterator.ConicEvaluation) r1
                return r1
        }

        public static androidx.graphics.path.PathIterator.ConicEvaluation[] values() {
                androidx.graphics.path.PathIterator$ConicEvaluation[] r0 = androidx.graphics.path.PathIterator.ConicEvaluation.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.graphics.path.PathIterator$ConicEvaluation[] r0 = (androidx.graphics.path.PathIterator.ConicEvaluation[]) r0
                return r0
        }
    }

    public PathIterator(android.graphics.Path r3, androidx.graphics.path.PathIterator.ConicEvaluation r4, float r5) {
            r2 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "conicEvaluation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r2.<init>()
            r2.path = r3
            r2.conicEvaluation = r4
            r2.tolerance = r5
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto L21
            androidx.graphics.path.PathIteratorApi34Impl r0 = new androidx.graphics.path.PathIteratorApi34Impl
            r0.<init>(r3, r4, r5)
            androidx.graphics.path.PathIteratorImpl r0 = (androidx.graphics.path.PathIteratorImpl) r0
            goto L28
        L21:
            androidx.graphics.path.PathIteratorPreApi34Impl r0 = new androidx.graphics.path.PathIteratorPreApi34Impl
            r0.<init>(r3, r4, r5)
            androidx.graphics.path.PathIteratorImpl r0 = (androidx.graphics.path.PathIteratorImpl) r0
        L28:
            r2.implementation = r0
            return
    }

    public /* synthetic */ PathIterator(android.graphics.Path r1, androidx.graphics.path.PathIterator.ConicEvaluation r2, float r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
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

    public static /* synthetic */ int calculateSize$default(androidx.graphics.path.PathIterator r0, boolean r1, int r2, java.lang.Object r3) {
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto L5
            r1 = r3
        L5:
            int r0 = r0.calculateSize(r1)
            return r0
    }

    public static /* synthetic */ androidx.graphics.path.PathSegment.Type next$default(androidx.graphics.path.PathIterator r0, float[] r1, int r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            androidx.graphics.path.PathSegment$Type r0 = r0.next(r1, r2)
            return r0
    }

    public final int calculateSize(boolean r2) {
            r1 = this;
            androidx.graphics.path.PathIteratorImpl r0 = r1.implementation
            int r2 = r0.calculateSize(r2)
            return r2
    }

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

    @Override // java.util.Iterator
    public boolean hasNext() {
            r1 = this;
            androidx.graphics.path.PathIteratorImpl r0 = r1.implementation
            boolean r0 = r0.hasNext()
            return r0
    }

    public final androidx.graphics.path.PathSegment.Type next(float[] r4) {
            r3 = this;
            java.lang.String r0 = "points"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 2
            r1 = 0
            r2 = 0
            androidx.graphics.path.PathSegment$Type r4 = next$default(r3, r4, r2, r0, r1)
            return r4
    }

    public final androidx.graphics.path.PathSegment.Type next(float[] r2, int r3) {
            r1 = this;
            java.lang.String r0 = "points"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            androidx.graphics.path.PathIteratorImpl r0 = r1.implementation
            androidx.graphics.path.PathSegment$Type r2 = r0.next(r2, r3)
            return r2
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public androidx.graphics.path.PathSegment next() {
            r1 = this;
            androidx.graphics.path.PathIteratorImpl r0 = r1.implementation
            androidx.graphics.path.PathSegment r0 = r0.next()
            return r0
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ androidx.graphics.path.PathSegment next() {
            r1 = this;
            androidx.graphics.path.PathSegment r0 = r1.next()
            return r0
    }

    public final androidx.graphics.path.PathSegment.Type peek() {
            r1 = this;
            androidx.graphics.path.PathIteratorImpl r0 = r1.implementation
            androidx.graphics.path.PathSegment$Type r0 = r0.peek()
            return r0
    }

    @Override // java.util.Iterator
    public void remove() {
            r2 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Operation is not supported for read-only collection"
            r0.<init>(r1)
            throw r0
    }
}
