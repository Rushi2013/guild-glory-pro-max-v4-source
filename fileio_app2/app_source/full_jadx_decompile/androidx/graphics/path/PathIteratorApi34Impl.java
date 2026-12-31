package androidx.graphics.path;
/* compiled from: PathIteratorImpl.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000eH\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Landroidx/graphics/path/PathIteratorApi34Impl;", "Landroidx/graphics/path/PathIteratorImpl;", "path", "Landroid/graphics/Path;", "conicEvaluation", "Landroidx/graphics/path/PathIterator$ConicEvaluation;", "tolerance", "", "(Landroid/graphics/Path;Landroidx/graphics/path/PathIterator$ConicEvaluation;F)V", "conicConverter", "Landroidx/graphics/path/ConicConverter;", "platformIterator", "Landroid/graphics/PathIterator;", "calculateSize", "", "includeConvertedConics", "", "hasNext", "next", "Landroidx/graphics/path/PathSegment$Type;", "points", "", "offset", "peek", "graphics-path_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class PathIteratorApi34Impl extends androidx.graphics.path.PathIteratorImpl {
    private final androidx.graphics.path.ConicConverter conicConverter;
    private final android.graphics.PathIterator platformIterator;

    public PathIteratorApi34Impl(android.graphics.Path r2, androidx.graphics.path.PathIterator.ConicEvaluation r3, float r4) {
            r1 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "conicEvaluation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r1.<init>(r2, r3, r4)
            android.graphics.PathIterator r2 = r2.getPathIterator()
            java.lang.String r3 = "path.pathIterator"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            r1.platformIterator = r2
            androidx.graphics.path.ConicConverter r2 = new androidx.graphics.path.ConicConverter
            r2.<init>()
            r1.conicConverter = r2
            return
    }

    public /* synthetic */ PathIteratorApi34Impl(android.graphics.Path r1, androidx.graphics.path.PathIterator.ConicEvaluation r2, float r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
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

    @Override // androidx.graphics.path.PathIteratorImpl
    public int calculateSize(boolean r13) {
            r12 = this;
            r0 = 0
            if (r13 == 0) goto Ld
            androidx.graphics.path.PathIterator$ConicEvaluation r13 = r12.getConicEvaluation()
            androidx.graphics.path.PathIterator$ConicEvaluation r1 = androidx.graphics.path.PathIterator.ConicEvaluation.AsQuadratics
            if (r13 != r1) goto Ld
            r13 = 1
            goto Le
        Ld:
            r13 = r0
        Le:
            android.graphics.Path r1 = r12.getPath()
            android.graphics.PathIterator r1 = r1.getPathIterator()
            java.lang.String r2 = "path.pathIterator"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            r2 = 8
            float[] r2 = new float[r2]
            r10 = r0
        L20:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L4a
            int r3 = r1.next(r2, r0)
            r4 = 3
            if (r3 != r4) goto L47
            if (r13 == 0) goto L47
            androidx.graphics.path.ConicConverter r11 = r12.conicConverter
            r3 = 6
            r5 = r2[r3]
            float r6 = r12.getTolerance()
            r8 = 8
            r9 = 0
            r7 = 0
            r3 = r11
            r4 = r2
            androidx.graphics.path.ConicConverter.convert$default(r3, r4, r5, r6, r7, r8, r9)
            int r3 = r11.getQuadraticCount()
            int r10 = r10 + r3
            goto L20
        L47:
            int r10 = r10 + 1
            goto L20
        L4a:
            return r10
    }

    @Override // androidx.graphics.path.PathIteratorImpl
    public boolean hasNext() {
            r1 = this;
            android.graphics.PathIterator r0 = r1.platformIterator
            boolean r0 = r0.hasNext()
            return r0
    }

    @Override // androidx.graphics.path.PathIteratorImpl
    public androidx.graphics.path.PathSegment.Type next(float[] r4, int r5) {
            r3 = this;
            java.lang.String r0 = "points"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            androidx.graphics.path.ConicConverter r0 = r3.conicConverter
            int r0 = r0.getCurrentQuadratic()
            androidx.graphics.path.ConicConverter r1 = r3.conicConverter
            int r1 = r1.getQuadraticCount()
            if (r0 >= r1) goto L1b
            androidx.graphics.path.ConicConverter r0 = r3.conicConverter
            r0.nextQuadratic(r4, r5)
            androidx.graphics.path.PathSegment$Type r4 = androidx.graphics.path.PathSegment.Type.Quadratic
            return r4
        L1b:
            android.graphics.PathIterator r0 = r3.platformIterator
            int r0 = r0.next(r4, r5)
            androidx.graphics.path.PathSegment$Type r0 = androidx.graphics.path.PathIteratorImplKt.access$platformToAndroidXSegmentType(r0)
            androidx.graphics.path.PathSegment$Type r1 = androidx.graphics.path.PathSegment.Type.Conic
            if (r0 != r1) goto L4a
            androidx.graphics.path.PathIterator$ConicEvaluation r1 = r3.getConicEvaluation()
            androidx.graphics.path.PathIterator$ConicEvaluation r2 = androidx.graphics.path.PathIterator.ConicEvaluation.AsQuadratics
            if (r1 != r2) goto L4a
            androidx.graphics.path.ConicConverter r0 = r3.conicConverter
            int r1 = r5 + 6
            r1 = r4[r1]
            float r2 = r3.getTolerance()
            r0.convert(r4, r1, r2, r5)
            int r1 = r0.getQuadraticCount()
            if (r1 <= 0) goto L47
            r0.nextQuadratic(r4, r5)
        L47:
            androidx.graphics.path.PathSegment$Type r4 = androidx.graphics.path.PathSegment.Type.Quadratic
            return r4
        L4a:
            return r0
    }

    @Override // androidx.graphics.path.PathIteratorImpl
    public androidx.graphics.path.PathSegment.Type peek() {
            r1 = this;
            android.graphics.PathIterator r0 = r1.platformIterator
            int r0 = r0.peek()
            androidx.graphics.path.PathSegment$Type r0 = androidx.graphics.path.PathIteratorImplKt.access$platformToAndroidXSegmentType(r0)
            return r0
    }
}
