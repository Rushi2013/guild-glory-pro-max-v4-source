package androidx.compose.animation.core;
/* compiled from: PathEasing.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Landroidx/compose/animation/core/PathEasing;", "Landroidx/compose/animation/core/Easing;", "path", "Landroidx/compose/ui/graphics/Path;", "(Landroidx/compose/ui/graphics/Path;)V", "intervals", "Landroidx/compose/ui/graphics/IntervalTree;", "Landroidx/compose/ui/graphics/PathSegment;", "initializeEasing", "", "transform", "", "fraction", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PathEasing implements androidx.compose.animation.core.Easing {
    public static final int $stable = 0;
    private androidx.compose.ui.graphics.IntervalTree<androidx.compose.ui.graphics.PathSegment> intervals;
    private final androidx.compose.ui.graphics.Path path;

    static {
            return
    }

    public PathEasing(androidx.compose.ui.graphics.Path r1) {
            r0 = this;
            r0.<init>()
            r0.path = r1
            return
    }

    private final void initializeEasing() {
            r9 = this;
            r0 = 5
            float[] r0 = new float[r0]
            androidx.compose.ui.graphics.IntervalTree r1 = new androidx.compose.ui.graphics.IntervalTree
            r1.<init>()
            androidx.compose.ui.graphics.Path r2 = r9.path
            androidx.compose.ui.graphics.PathIterator$ConicEvaluation r3 = androidx.compose.ui.graphics.PathIterator.ConicEvaluation.AsQuadratics
            r4 = 961656599(0x3951b717, float:2.0E-4)
            androidx.compose.ui.graphics.PathIterator r2 = r2.iterator(r3, r4)
        L13:
            boolean r3 = r2.hasNext()
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L5e
            androidx.compose.ui.graphics.PathSegment r3 = r2.next()
            androidx.compose.ui.graphics.PathSegment$Type r6 = r3.getType()
            androidx.compose.ui.graphics.PathSegment$Type r7 = androidx.compose.ui.graphics.PathSegment.Type.Close
            if (r6 == r7) goto L28
            goto L29
        L28:
            r4 = r5
        L29:
            if (r4 != 0) goto L30
            java.lang.String r4 = "The path cannot contain a close() command."
            androidx.compose.animation.core.PreconditionsKt.throwIllegalArgumentException(r4)
        L30:
            androidx.compose.ui.graphics.PathSegment$Type r4 = r3.getType()
            androidx.compose.ui.graphics.PathSegment$Type r6 = androidx.compose.ui.graphics.PathSegment.Type.Move
            if (r4 == r6) goto L13
            androidx.compose.ui.graphics.PathSegment$Type r4 = r3.getType()
            androidx.compose.ui.graphics.PathSegment$Type r6 = androidx.compose.ui.graphics.PathSegment.Type.Done
            if (r4 == r6) goto L13
            r4 = 4
            r6 = 0
            long r4 = androidx.compose.ui.graphics.BezierKt.computeHorizontalBounds$default(r3, r0, r5, r4, r6)
            r6 = 32
            long r6 = r4 >> r6
            int r6 = (int) r6
            float r6 = java.lang.Float.intBitsToFloat(r6)
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r7
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r1.addInterval(r6, r4, r3)
            goto L13
        L5e:
            r0 = 0
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L6e
            r0 = 1065353216(0x3f800000, float:1.0)
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L6e
            goto L6f
        L6e:
            r4 = r5
        L6f:
            if (r4 != 0) goto L76
            java.lang.String r0 = "The easing path must start at 0.0f and end at 1.0f."
            androidx.compose.animation.core.PreconditionsKt.throwIllegalArgumentException(r0)
        L76:
            r9.intervals = r1
            return
    }

    @Override // androidx.compose.animation.core.Easing
    public float transform(float r5) {
            r4 = this;
            r0 = 0
            int r1 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r1 > 0) goto L6
            return r0
        L6:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r2 < 0) goto Ld
            return r1
        Ld:
            androidx.compose.ui.graphics.IntervalTree<androidx.compose.ui.graphics.PathSegment> r1 = r4.intervals
            if (r1 != 0) goto L14
            r4.initializeEasing()
        L14:
            androidx.compose.ui.graphics.IntervalTree<androidx.compose.ui.graphics.PathSegment> r1 = r4.intervals
            r2 = 0
            if (r1 != 0) goto L1f
            java.lang.String r1 = "intervals"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = r2
        L1f:
            r3 = 2
            androidx.compose.ui.graphics.Interval r0 = androidx.compose.ui.graphics.IntervalTree.findFirstOverlap$default(r1, r5, r0, r3, r2)
            java.lang.Object r0 = r0.getData()
            if (r0 == 0) goto L40
            androidx.compose.ui.graphics.PathSegment r0 = (androidx.compose.ui.graphics.PathSegment) r0
            float r5 = androidx.compose.ui.graphics.BezierKt.findFirstRoot(r0, r5)
            boolean r1 = java.lang.Float.isNaN(r5)
            if (r1 == 0) goto L3b
            java.lang.String r1 = "The easing path is invalid. Make sure it does not contain NaN/Infinity values."
            androidx.compose.animation.core.PreconditionsKt.throwIllegalStateException(r1)
        L3b:
            float r5 = androidx.compose.ui.graphics.BezierKt.evaluateY(r0, r5)
            return r5
        L40:
            java.lang.String r5 = "The easing path is invalid. Make sure it is continuous on the x axis."
            androidx.compose.animation.core.PreconditionsKt.throwIllegalStateExceptionForNullCheck(r5)
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
    }
}
