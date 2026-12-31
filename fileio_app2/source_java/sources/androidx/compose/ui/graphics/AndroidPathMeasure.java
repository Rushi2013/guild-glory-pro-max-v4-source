package androidx.compose.ui.graphics;
/* compiled from: AndroidPathMeasure.android.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001d\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0012H\u0016J\u001d\u0010\u0018\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u0010J\u001a\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001d\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, d2 = {"Landroidx/compose/ui/graphics/AndroidPathMeasure;", "Landroidx/compose/ui/graphics/PathMeasure;", "internalPathMeasure", "Landroid/graphics/PathMeasure;", "(Landroid/graphics/PathMeasure;)V", "length", "", "getLength", "()F", "positionArray", "", "tangentArray", "getPosition", "Landroidx/compose/ui/geometry/Offset;", "distance", "getPosition-tuRUvjQ", "(F)J", "getSegment", "", "startDistance", "stopDistance", "destination", "Landroidx/compose/ui/graphics/Path;", "startWithMoveTo", "getTangent", "getTangent-tuRUvjQ", "setPath", "", "path", "forceClosed", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidPathMeasure implements androidx.compose.ui.graphics.PathMeasure {
    private final android.graphics.PathMeasure internalPathMeasure;
    private float[] positionArray;
    private float[] tangentArray;

    public AndroidPathMeasure(android.graphics.PathMeasure r1) {
            r0 = this;
            r0.<init>()
            r0.internalPathMeasure = r1
            return
    }

    @Override // androidx.compose.ui.graphics.PathMeasure
    public float getLength() {
            r1 = this;
            android.graphics.PathMeasure r0 = r1.internalPathMeasure
            float r0 = r0.getLength()
            return r0
    }

    @Override // androidx.compose.ui.graphics.PathMeasure
    /* renamed from: getPosition-tuRUvjQ  reason: not valid java name */
    public long mo3738getPositiontuRUvjQ(float r4) {
            r3 = this;
            float[] r0 = r3.positionArray
            r1 = 2
            if (r0 != 0) goto L9
            float[] r0 = new float[r1]
            r3.positionArray = r0
        L9:
            float[] r0 = r3.tangentArray
            if (r0 != 0) goto L11
            float[] r0 = new float[r1]
            r3.tangentArray = r0
        L11:
            android.graphics.PathMeasure r0 = r3.internalPathMeasure
            float[] r1 = r3.positionArray
            float[] r2 = r3.tangentArray
            boolean r4 = r0.getPosTan(r4, r1, r2)
            if (r4 == 0) goto L32
            float[] r4 = r3.positionArray
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r0 = 0
            r4 = r4[r0]
            float[] r0 = r3.positionArray
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1 = 1
            r0 = r0[r1]
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r4, r0)
            goto L38
        L32:
            androidx.compose.ui.geometry.Offset$Companion r4 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r4.m3614getUnspecifiedF1C5BW0()
        L38:
            return r0
    }

    @Override // androidx.compose.ui.graphics.PathMeasure
    public boolean getSegment(float r3, float r4, androidx.compose.ui.graphics.Path r5, boolean r6) {
            r2 = this;
            android.graphics.PathMeasure r0 = r2.internalPathMeasure
            boolean r1 = r5 instanceof androidx.compose.ui.graphics.AndroidPath
            if (r1 == 0) goto L11
            androidx.compose.ui.graphics.AndroidPath r5 = (androidx.compose.ui.graphics.AndroidPath) r5
            android.graphics.Path r5 = r5.getInternalPath()
            boolean r3 = r0.getSegment(r3, r4, r5, r6)
            return r3
        L11:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            java.lang.String r4 = "Unable to obtain android.graphics.Path"
            r3.<init>(r4)
            throw r3
    }

    @Override // androidx.compose.ui.graphics.PathMeasure
    /* renamed from: getTangent-tuRUvjQ  reason: not valid java name */
    public long mo3739getTangenttuRUvjQ(float r4) {
            r3 = this;
            float[] r0 = r3.positionArray
            r1 = 2
            if (r0 != 0) goto L9
            float[] r0 = new float[r1]
            r3.positionArray = r0
        L9:
            float[] r0 = r3.tangentArray
            if (r0 != 0) goto L11
            float[] r0 = new float[r1]
            r3.tangentArray = r0
        L11:
            android.graphics.PathMeasure r0 = r3.internalPathMeasure
            float[] r1 = r3.positionArray
            float[] r2 = r3.tangentArray
            boolean r4 = r0.getPosTan(r4, r1, r2)
            if (r4 == 0) goto L32
            float[] r4 = r3.tangentArray
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r0 = 0
            r4 = r4[r0]
            float[] r0 = r3.tangentArray
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1 = 1
            r0 = r0[r1]
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r4, r0)
            goto L38
        L32:
            androidx.compose.ui.geometry.Offset$Companion r4 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r4.m3614getUnspecifiedF1C5BW0()
        L38:
            return r0
    }

    @Override // androidx.compose.ui.graphics.PathMeasure
    public void setPath(androidx.compose.ui.graphics.Path r3, boolean r4) {
            r2 = this;
            android.graphics.PathMeasure r0 = r2.internalPathMeasure
            if (r3 == 0) goto L17
            boolean r1 = r3 instanceof androidx.compose.ui.graphics.AndroidPath
            if (r1 == 0) goto Lf
            androidx.compose.ui.graphics.AndroidPath r3 = (androidx.compose.ui.graphics.AndroidPath) r3
            android.graphics.Path r3 = r3.getInternalPath()
            goto L18
        Lf:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            java.lang.String r4 = "Unable to obtain android.graphics.Path"
            r3.<init>(r4)
            throw r3
        L17:
            r3 = 0
        L18:
            r0.setPath(r3, r4)
            return
    }
}
