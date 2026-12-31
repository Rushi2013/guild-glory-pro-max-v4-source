package androidx.compose.ui.graphics;
/* compiled from: PathMeasure.kt */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJ*\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\fH&J\u001d\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0013\u0010\nJ\u001a\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0017\u001a\u00020\fH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0002\u0082\u0002\u0011\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/PathMeasure;", "", "length", "", "getLength", "()F", "getPosition", "Landroidx/compose/ui/geometry/Offset;", "distance", "getPosition-tuRUvjQ", "(F)J", "getSegment", "", "startDistance", "stopDistance", "destination", "Landroidx/compose/ui/graphics/Path;", "startWithMoveTo", "getTangent", "getTangent-tuRUvjQ", "setPath", "", "path", "forceClosed", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface PathMeasure {

    /* compiled from: PathMeasure.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ boolean getSegment$default(androidx.compose.ui.graphics.PathMeasure r0, float r1, float r2, androidx.compose.ui.graphics.Path r3, boolean r4, int r5, java.lang.Object r6) {
                boolean r0 = androidx.compose.ui.graphics.PathMeasure.getSegment$default(r0, r1, r2, r3, r4, r5, r6)
                return r0
        }
    }

    static /* synthetic */ boolean getSegment$default(androidx.compose.ui.graphics.PathMeasure r0, float r1, float r2, androidx.compose.ui.graphics.Path r3, boolean r4, int r5, java.lang.Object r6) {
            if (r6 != 0) goto Lc
            r5 = r5 & 8
            if (r5 == 0) goto L7
            r4 = 1
        L7:
            boolean r0 = r0.getSegment(r1, r2, r3, r4)
            return r0
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: getSegment"
            r0.<init>(r1)
            throw r0
    }

    float getLength();

    /* renamed from: getPosition-tuRUvjQ */
    long mo3738getPositiontuRUvjQ(float r1);

    boolean getSegment(float r1, float r2, androidx.compose.ui.graphics.Path r3, boolean r4);

    /* renamed from: getTangent-tuRUvjQ */
    long mo3739getTangenttuRUvjQ(float r1);

    void setPath(androidx.compose.ui.graphics.Path r1, boolean r2);
}
