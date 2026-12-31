package androidx.graphics.path;
/* compiled from: PathIteratorImpl.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u001a\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\"\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"PathSegmentTypes", "", "Landroidx/graphics/path/PathSegment$Type;", "[Landroidx/graphics/path/PathSegment$Type;", "platformToAndroidXSegmentType", "platformType", "", "graphics-path_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class PathIteratorImplKt {
    private static final androidx.graphics.path.PathSegment.Type[] PathSegmentTypes = null;

    static {
            androidx.graphics.path.PathSegment$Type[] r0 = androidx.graphics.path.PathSegment.Type.values()
            androidx.graphics.path.PathIteratorImplKt.PathSegmentTypes = r0
            return
    }

    public static final /* synthetic */ androidx.graphics.path.PathSegment.Type[] access$getPathSegmentTypes$p() {
            androidx.graphics.path.PathSegment$Type[] r0 = androidx.graphics.path.PathIteratorImplKt.PathSegmentTypes
            return r0
    }

    public static final /* synthetic */ androidx.graphics.path.PathSegment.Type access$platformToAndroidXSegmentType(int r0) {
            androidx.graphics.path.PathSegment$Type r0 = platformToAndroidXSegmentType(r0)
            return r0
    }

    private static final androidx.graphics.path.PathSegment.Type platformToAndroidXSegmentType(int r3) {
            switch(r3) {
                case 0: goto L2a;
                case 1: goto L27;
                case 2: goto L24;
                case 3: goto L21;
                case 4: goto L1e;
                case 5: goto L1b;
                case 6: goto L18;
                default: goto L3;
            }
        L3:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown path segment type "
            r1.<init>(r2)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
        L18:
            androidx.graphics.path.PathSegment$Type r3 = androidx.graphics.path.PathSegment.Type.Done
            goto L2c
        L1b:
            androidx.graphics.path.PathSegment$Type r3 = androidx.graphics.path.PathSegment.Type.Close
            goto L2c
        L1e:
            androidx.graphics.path.PathSegment$Type r3 = androidx.graphics.path.PathSegment.Type.Cubic
            goto L2c
        L21:
            androidx.graphics.path.PathSegment$Type r3 = androidx.graphics.path.PathSegment.Type.Conic
            goto L2c
        L24:
            androidx.graphics.path.PathSegment$Type r3 = androidx.graphics.path.PathSegment.Type.Quadratic
            goto L2c
        L27:
            androidx.graphics.path.PathSegment$Type r3 = androidx.graphics.path.PathSegment.Type.Line
            goto L2c
        L2a:
            androidx.graphics.path.PathSegment$Type r3 = androidx.graphics.path.PathSegment.Type.Move
        L2c:
            return r3
    }
}
