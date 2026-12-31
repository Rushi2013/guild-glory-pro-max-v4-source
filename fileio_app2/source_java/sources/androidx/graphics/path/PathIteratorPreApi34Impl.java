package androidx.graphics.path;
/* compiled from: PathIteratorImpl.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J!\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0082 J\u0011\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\nH\u0082 J\b\u0010\u0012\u001a\u00020\u0011H\u0004J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u0011\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\nH\u0083 J!\u0010\u0015\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fH\u0083 J\u0011\u0010\u0019\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0083 J\u0011\u0010\u001a\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0083 J\u0011\u0010\u001b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\nH\u0083 J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fH\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Landroidx/graphics/path/PathIteratorPreApi34Impl;", "Landroidx/graphics/path/PathIteratorImpl;", "path", "Landroid/graphics/Path;", "conicEvaluation", "Landroidx/graphics/path/PathIterator$ConicEvaluation;", "tolerance", "", "(Landroid/graphics/Path;Landroidx/graphics/path/PathIterator$ConicEvaluation;F)V", "internalPathIterator", "", "calculateSize", "", "includeConvertedConics", "", "createInternalPathIterator", "destroyInternalPathIterator", "", "finalize", "hasNext", "internalPathIteratorHasNext", "internalPathIteratorNext", "points", "", "offset", "internalPathIteratorPeek", "internalPathIteratorRawSize", "internalPathIteratorSize", "next", "Landroidx/graphics/path/PathSegment$Type;", "peek", "graphics-path_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class PathIteratorPreApi34Impl extends androidx.graphics.path.PathIteratorImpl {
    private final long internalPathIterator;

    public PathIteratorPreApi34Impl(android.graphics.Path r2, androidx.graphics.path.PathIterator.ConicEvaluation r3, float r4) {
            r1 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "conicEvaluation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r1.<init>(r2, r3, r4)
            int r3 = r3.ordinal()
            long r2 = r1.createInternalPathIterator(r2, r3, r4)
            r1.internalPathIterator = r2
            return
    }

    public /* synthetic */ PathIteratorPreApi34Impl(android.graphics.Path r1, androidx.graphics.path.PathIterator.ConicEvaluation r2, float r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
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

    private final native long createInternalPathIterator(android.graphics.Path r1, int r2, float r3);

    private final native void destroyInternalPathIterator(long r1);

    @dalvik.annotation.optimization.FastNative
    private final native boolean internalPathIteratorHasNext(long r1);

    @dalvik.annotation.optimization.FastNative
    private final native int internalPathIteratorNext(long r1, float[] r3, int r4);

    @dalvik.annotation.optimization.FastNative
    private final native int internalPathIteratorPeek(long r1);

    @dalvik.annotation.optimization.FastNative
    private final native int internalPathIteratorRawSize(long r1);

    @dalvik.annotation.optimization.FastNative
    private final native int internalPathIteratorSize(long r1);

    @Override // androidx.graphics.path.PathIteratorImpl
    public int calculateSize(boolean r3) {
            r2 = this;
            if (r3 == 0) goto L12
            androidx.graphics.path.PathIterator$ConicEvaluation r3 = r2.getConicEvaluation()
            androidx.graphics.path.PathIterator$ConicEvaluation r0 = androidx.graphics.path.PathIterator.ConicEvaluation.AsConic
            if (r3 != r0) goto Lb
            goto L12
        Lb:
            long r0 = r2.internalPathIterator
            int r3 = r2.internalPathIteratorSize(r0)
            goto L18
        L12:
            long r0 = r2.internalPathIterator
            int r3 = r2.internalPathIteratorRawSize(r0)
        L18:
            return r3
    }

    protected final void finalize() {
            r2 = this;
            long r0 = r2.internalPathIterator
            r2.destroyInternalPathIterator(r0)
            return
    }

    @Override // androidx.graphics.path.PathIteratorImpl
    public boolean hasNext() {
            r2 = this;
            long r0 = r2.internalPathIterator
            boolean r0 = r2.internalPathIteratorHasNext(r0)
            return r0
    }

    @Override // androidx.graphics.path.PathIteratorImpl
    public androidx.graphics.path.PathSegment.Type next(float[] r4, int r5) {
            r3 = this;
            java.lang.String r0 = "points"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            androidx.graphics.path.PathSegment$Type[] r0 = androidx.graphics.path.PathIteratorImplKt.access$getPathSegmentTypes$p()
            long r1 = r3.internalPathIterator
            int r4 = r3.internalPathIteratorNext(r1, r4, r5)
            r4 = r0[r4]
            return r4
    }

    @Override // androidx.graphics.path.PathIteratorImpl
    public androidx.graphics.path.PathSegment.Type peek() {
            r3 = this;
            androidx.graphics.path.PathSegment$Type[] r0 = androidx.graphics.path.PathIteratorImplKt.access$getPathSegmentTypes$p()
            long r1 = r3.internalPathIterator
            int r1 = r3.internalPathIteratorPeek(r1)
            r0 = r0[r1]
            return r0
    }
}
