package androidx.compose.ui.graphics;
/* compiled from: PathIterator.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019J\u0012\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H&J\t\u0010\u0013\u001a\u00020\u0012H¦\u0002J\t\u0010\u0014\u001a\u00020\u0002H¦\u0002J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0010H&R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001aÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/graphics/PathIterator;", "", "Landroidx/compose/ui/graphics/PathSegment;", "conicEvaluation", "Landroidx/compose/ui/graphics/PathIterator$ConicEvaluation;", "getConicEvaluation", "()Landroidx/compose/ui/graphics/PathIterator$ConicEvaluation;", "path", "Landroidx/compose/ui/graphics/Path;", "getPath", "()Landroidx/compose/ui/graphics/Path;", "tolerance", "", "getTolerance", "()F", "calculateSize", "", "includeConvertedConics", "", "hasNext", "next", "Landroidx/compose/ui/graphics/PathSegment$Type;", "outPoints", "", "offset", "ConicEvaluation", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface PathIterator extends java.util.Iterator<androidx.compose.ui.graphics.PathSegment>, kotlin.jvm.internal.markers.KMappedMarker {

    /* compiled from: PathIterator.kt */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/graphics/PathIterator$ConicEvaluation;", "", "(Ljava/lang/String;I)V", "AsConic", "AsQuadratics", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public enum ConicEvaluation extends java.lang.Enum<androidx.compose.ui.graphics.PathIterator.ConicEvaluation> {
        private static final /* synthetic */ androidx.compose.ui.graphics.PathIterator.ConicEvaluation[] $VALUES = null;
        public static final androidx.compose.ui.graphics.PathIterator.ConicEvaluation AsConic = null;
        public static final androidx.compose.ui.graphics.PathIterator.ConicEvaluation AsQuadratics = null;

        private static final /* synthetic */ androidx.compose.ui.graphics.PathIterator.ConicEvaluation[] $values() {
                androidx.compose.ui.graphics.PathIterator$ConicEvaluation r0 = androidx.compose.ui.graphics.PathIterator.ConicEvaluation.AsConic
                androidx.compose.ui.graphics.PathIterator$ConicEvaluation r1 = androidx.compose.ui.graphics.PathIterator.ConicEvaluation.AsQuadratics
                androidx.compose.ui.graphics.PathIterator$ConicEvaluation[] r0 = new androidx.compose.ui.graphics.PathIterator.ConicEvaluation[]{r0, r1}
                return r0
        }

        static {
                androidx.compose.ui.graphics.PathIterator$ConicEvaluation r0 = new androidx.compose.ui.graphics.PathIterator$ConicEvaluation
                java.lang.String r1 = "AsConic"
                r2 = 0
                r0.<init>(r1, r2)
                androidx.compose.ui.graphics.PathIterator.ConicEvaluation.AsConic = r0
                androidx.compose.ui.graphics.PathIterator$ConicEvaluation r0 = new androidx.compose.ui.graphics.PathIterator$ConicEvaluation
                java.lang.String r1 = "AsQuadratics"
                r2 = 1
                r0.<init>(r1, r2)
                androidx.compose.ui.graphics.PathIterator.ConicEvaluation.AsQuadratics = r0
                androidx.compose.ui.graphics.PathIterator$ConicEvaluation[] r0 = $values()
                androidx.compose.ui.graphics.PathIterator.ConicEvaluation.$VALUES = r0
                return
        }

        ConicEvaluation(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static androidx.compose.ui.graphics.PathIterator.ConicEvaluation valueOf(java.lang.String r1) {
                java.lang.Class<androidx.compose.ui.graphics.PathIterator$ConicEvaluation> r0 = androidx.compose.ui.graphics.PathIterator.ConicEvaluation.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                androidx.compose.ui.graphics.PathIterator$ConicEvaluation r1 = (androidx.compose.ui.graphics.PathIterator.ConicEvaluation) r1
                return r1
        }

        public static androidx.compose.ui.graphics.PathIterator.ConicEvaluation[] values() {
                androidx.compose.ui.graphics.PathIterator$ConicEvaluation[] r0 = androidx.compose.ui.graphics.PathIterator.ConicEvaluation.$VALUES
                java.lang.Object r0 = r0.clone()
                androidx.compose.ui.graphics.PathIterator$ConicEvaluation[] r0 = (androidx.compose.ui.graphics.PathIterator.ConicEvaluation[]) r0
                return r0
        }
    }

    static /* synthetic */ int calculateSize$default(androidx.compose.ui.graphics.PathIterator r0, boolean r1, int r2, java.lang.Object r3) {
            if (r3 != 0) goto Lc
            r3 = 1
            r2 = r2 & r3
            if (r2 == 0) goto L7
            r1 = r3
        L7:
            int r0 = r0.calculateSize(r1)
            return r0
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: calculateSize"
            r0.<init>(r1)
            throw r0
    }

    static /* synthetic */ androidx.compose.ui.graphics.PathSegment.Type next$default(androidx.compose.ui.graphics.PathIterator r0, float[] r1, int r2, int r3, java.lang.Object r4) {
            if (r4 != 0) goto Lc
            r3 = r3 & 2
            if (r3 == 0) goto L7
            r2 = 0
        L7:
            androidx.compose.ui.graphics.PathSegment$Type r0 = r0.next(r1, r2)
            return r0
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: next"
            r0.<init>(r1)
            throw r0
    }

    int calculateSize(boolean r1);

    androidx.compose.ui.graphics.PathIterator.ConicEvaluation getConicEvaluation();

    androidx.compose.ui.graphics.Path getPath();

    float getTolerance();

    @Override // java.util.Iterator
    boolean hasNext();

    androidx.compose.ui.graphics.PathSegment.Type next(float[] r1, int r2);

    @Override // java.util.Iterator
    androidx.compose.ui.graphics.PathSegment next();
}
