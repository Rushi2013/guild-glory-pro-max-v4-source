package androidx.compose.ui.graphics;
/* compiled from: AndroidPathIterator.android.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\t\u0010\u0017\u001a\u00020\u0016H\u0096\u0002J\t\u0010\u0018\u001a\u00020\u0019H\u0096\u0002J\u0018\u0010\u0018\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0014H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/graphics/AndroidPathIterator;", "Landroidx/compose/ui/graphics/PathIterator;", "path", "Landroidx/compose/ui/graphics/Path;", "conicEvaluation", "Landroidx/compose/ui/graphics/PathIterator$ConicEvaluation;", "tolerance", "", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/PathIterator$ConicEvaluation;F)V", "getConicEvaluation", "()Landroidx/compose/ui/graphics/PathIterator$ConicEvaluation;", "implementation", "Landroidx/graphics/path/PathIterator;", "getPath", "()Landroidx/compose/ui/graphics/Path;", "segmentPoints", "", "getTolerance", "()F", "calculateSize", "", "includeConvertedConics", "", "hasNext", "next", "Landroidx/compose/ui/graphics/PathSegment;", "Landroidx/compose/ui/graphics/PathSegment$Type;", "outPoints", "offset", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class AndroidPathIterator implements androidx.compose.ui.graphics.PathIterator {
    private final androidx.compose.ui.graphics.PathIterator.ConicEvaluation conicEvaluation;
    private final androidx.graphics.path.PathIterator implementation;
    private final androidx.compose.ui.graphics.Path path;
    private final float[] segmentPoints;
    private final float tolerance;

    /* compiled from: AndroidPathIterator.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1 = null;

        static {
                androidx.compose.ui.graphics.PathIterator$ConicEvaluation[] r0 = androidx.compose.ui.graphics.PathIterator.ConicEvaluation.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                androidx.compose.ui.graphics.PathIterator$ConicEvaluation r2 = androidx.compose.ui.graphics.PathIterator.ConicEvaluation.AsConic     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                androidx.compose.ui.graphics.PathIterator$ConicEvaluation r3 = androidx.compose.ui.graphics.PathIterator.ConicEvaluation.AsQuadratics     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.graphics.AndroidPathIterator.WhenMappings.$EnumSwitchMapping$0 = r0
                androidx.compose.ui.graphics.PathSegment$Type[] r0 = androidx.compose.ui.graphics.PathSegment.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.graphics.PathSegment$Type r3 = androidx.compose.ui.graphics.PathSegment.Type.Move     // Catch: java.lang.NoSuchFieldError -> L2a
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2a
                r0[r3] = r1     // Catch: java.lang.NoSuchFieldError -> L2a
            L2a:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Line     // Catch: java.lang.NoSuchFieldError -> L32
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L32
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L32
            L32:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Quadratic     // Catch: java.lang.NoSuchFieldError -> L3b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3b
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3b
            L3b:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Conic     // Catch: java.lang.NoSuchFieldError -> L44
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L44
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L44
            L44:
                androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.PathSegment.Type.Cubic     // Catch: java.lang.NoSuchFieldError -> L4d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4d
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L4d
            L4d:
                androidx.compose.ui.graphics.AndroidPathIterator.WhenMappings.$EnumSwitchMapping$1 = r0
                return
        }
    }

    public AndroidPathIterator(androidx.compose.ui.graphics.Path r2, androidx.compose.ui.graphics.PathIterator.ConicEvaluation r3, float r4) {
            r1 = this;
            r1.<init>()
            r1.path = r2
            r1.conicEvaluation = r3
            r1.tolerance = r4
            r2 = 8
            float[] r2 = new float[r2]
            r1.segmentPoints = r2
            androidx.graphics.path.PathIterator r2 = new androidx.graphics.path.PathIterator
            androidx.compose.ui.graphics.Path r3 = r1.getPath()
            boolean r4 = r3 instanceof androidx.compose.ui.graphics.AndroidPath
            if (r4 == 0) goto L46
            androidx.compose.ui.graphics.AndroidPath r3 = (androidx.compose.ui.graphics.AndroidPath) r3
            android.graphics.Path r3 = r3.getInternalPath()
            androidx.compose.ui.graphics.PathIterator$ConicEvaluation r4 = r1.getConicEvaluation()
            int[] r0 = androidx.compose.ui.graphics.AndroidPathIterator.WhenMappings.$EnumSwitchMapping$0
            int r4 = r4.ordinal()
            r4 = r0[r4]
            r0 = 1
            if (r4 == r0) goto L3a
            r0 = 2
            if (r4 != r0) goto L34
            androidx.graphics.path.PathIterator$ConicEvaluation r4 = androidx.graphics.path.PathIterator.ConicEvaluation.AsQuadratics
            goto L3c
        L34:
            kotlin.NoWhenBranchMatchedException r2 = new kotlin.NoWhenBranchMatchedException
            r2.<init>()
            throw r2
        L3a:
            androidx.graphics.path.PathIterator$ConicEvaluation r4 = androidx.graphics.path.PathIterator.ConicEvaluation.AsConic
        L3c:
            float r0 = r1.getTolerance()
            r2.<init>(r3, r4, r0)
            r1.implementation = r2
            return
        L46:
            java.lang.UnsupportedOperationException r2 = new java.lang.UnsupportedOperationException
            java.lang.String r3 = "Unable to obtain android.graphics.Path"
            r2.<init>(r3)
            throw r2
    }

    @Override // androidx.compose.ui.graphics.PathIterator
    public int calculateSize(boolean r2) {
            r1 = this;
            androidx.graphics.path.PathIterator r0 = r1.implementation
            int r2 = r0.calculateSize(r2)
            return r2
    }

    @Override // androidx.compose.ui.graphics.PathIterator
    public androidx.compose.ui.graphics.PathIterator.ConicEvaluation getConicEvaluation() {
            r1 = this;
            androidx.compose.ui.graphics.PathIterator$ConicEvaluation r0 = r1.conicEvaluation
            return r0
    }

    @Override // androidx.compose.ui.graphics.PathIterator
    public androidx.compose.ui.graphics.Path getPath() {
            r1 = this;
            androidx.compose.ui.graphics.Path r0 = r1.path
            return r0
    }

    @Override // androidx.compose.ui.graphics.PathIterator
    public float getTolerance() {
            r1 = this;
            float r0 = r1.tolerance
            return r0
    }

    @Override // androidx.compose.ui.graphics.PathIterator, java.util.Iterator
    public boolean hasNext() {
            r1 = this;
            androidx.graphics.path.PathIterator r0 = r1.implementation
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // androidx.compose.ui.graphics.PathIterator
    public androidx.compose.ui.graphics.PathSegment.Type next(float[] r2, int r3) {
            r1 = this;
            androidx.graphics.path.PathIterator r0 = r1.implementation
            androidx.graphics.path.PathSegment$Type r2 = r0.next(r2, r3)
            androidx.compose.ui.graphics.PathSegment$Type r2 = androidx.compose.ui.graphics.AndroidPathIterator_androidKt.access$toPathSegmentType(r2)
            return r2
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.graphics.PathIterator, java.util.Iterator
    public androidx.compose.ui.graphics.PathSegment next() {
            r11 = this;
            float[] r0 = r11.segmentPoints
            androidx.graphics.path.PathIterator r1 = r11.implementation
            r2 = 0
            androidx.graphics.path.PathSegment$Type r1 = r1.next(r0, r2)
            androidx.compose.ui.graphics.PathSegment$Type r1 = androidx.compose.ui.graphics.AndroidPathIterator_androidKt.access$toPathSegmentType(r1)
            androidx.compose.ui.graphics.PathSegment$Type r3 = androidx.compose.ui.graphics.PathSegment.Type.Done
            if (r1 != r3) goto L16
            androidx.compose.ui.graphics.PathSegment r0 = androidx.compose.ui.graphics.PathSegmentKt.getDoneSegment()
            return r0
        L16:
            androidx.compose.ui.graphics.PathSegment$Type r3 = androidx.compose.ui.graphics.PathSegment.Type.Close
            if (r1 != r3) goto L1f
            androidx.compose.ui.graphics.PathSegment r0 = androidx.compose.ui.graphics.PathSegmentKt.getCloseSegment()
            return r0
        L1f:
            int[] r3 = androidx.compose.ui.graphics.AndroidPathIterator.WhenMappings.$EnumSwitchMapping$1
            int r4 = r1.ordinal()
            r3 = r3[r4]
            r4 = 6
            r5 = 2
            r6 = 1
            if (r3 == r6) goto Laa
            r7 = 4
            r8 = 3
            if (r3 == r5) goto L97
            r9 = 5
            if (r3 == r8) goto L7c
            if (r3 == r7) goto L61
            if (r3 == r9) goto L3b
            float[] r2 = new float[r2]
            goto Lb5
        L3b:
            r3 = 8
            float[] r3 = new float[r3]
            r10 = r0[r2]
            r3[r2] = r10
            r2 = r0[r6]
            r3[r6] = r2
            r2 = r0[r5]
            r3[r5] = r2
            r2 = r0[r8]
            r3[r8] = r2
            r2 = r0[r7]
            r3[r7] = r2
            r2 = r0[r9]
            r3[r9] = r2
            r2 = r0[r4]
            r3[r4] = r2
            r2 = 7
            r5 = r0[r2]
            r3[r2] = r5
            goto Lb4
        L61:
            float[] r3 = new float[r4]
            r10 = r0[r2]
            r3[r2] = r10
            r2 = r0[r6]
            r3[r6] = r2
            r2 = r0[r5]
            r3[r5] = r2
            r2 = r0[r8]
            r3[r8] = r2
            r2 = r0[r7]
            r3[r7] = r2
            r2 = r0[r9]
            r3[r9] = r2
            goto Lb4
        L7c:
            float[] r3 = new float[r4]
            r10 = r0[r2]
            r3[r2] = r10
            r2 = r0[r6]
            r3[r6] = r2
            r2 = r0[r5]
            r3[r5] = r2
            r2 = r0[r8]
            r3[r8] = r2
            r2 = r0[r7]
            r3[r7] = r2
            r2 = r0[r9]
            r3[r9] = r2
            goto Lb4
        L97:
            float[] r3 = new float[r7]
            r7 = r0[r2]
            r3[r2] = r7
            r2 = r0[r6]
            r3[r6] = r2
            r2 = r0[r5]
            r3[r5] = r2
            r2 = r0[r8]
            r3[r8] = r2
            goto Lb4
        Laa:
            float[] r3 = new float[r5]
            r5 = r0[r2]
            r3[r2] = r5
            r2 = r0[r6]
            r3[r6] = r2
        Lb4:
            r2 = r3
        Lb5:
            androidx.compose.ui.graphics.PathSegment r3 = new androidx.compose.ui.graphics.PathSegment
            androidx.compose.ui.graphics.PathSegment$Type r5 = androidx.compose.ui.graphics.PathSegment.Type.Conic
            if (r1 != r5) goto Lbe
            r0 = r0[r4]
            goto Lbf
        Lbe:
            r0 = 0
        Lbf:
            r3.<init>(r1, r2, r0)
            return r3
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ androidx.compose.ui.graphics.PathSegment next() {
            r1 = this;
            androidx.compose.ui.graphics.PathSegment r0 = r1.next()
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
