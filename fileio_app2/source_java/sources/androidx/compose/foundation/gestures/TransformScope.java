package androidx.compose.foundation.gestures;
/* compiled from: TransformableState.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0005H&ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/TransformScope;", "", "transformBy", "", "zoomChange", "", "panChange", "Landroidx/compose/ui/geometry/Offset;", "rotationChange", "transformBy-d-4ec7I", "(FJF)V", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface TransformScope {

    /* compiled from: TransformableState.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        /* renamed from: transformBy-d-4ec7I$default  reason: not valid java name */
        public static /* synthetic */ void m510transformByd4ec7I$default(androidx.compose.foundation.gestures.TransformScope r0, float r1, long r2, float r4, int r5, java.lang.Object r6) {
                androidx.compose.foundation.gestures.TransformScope.m509transformByd4ec7I$default(r0, r1, r2, r4, r5, r6)
                return
        }
    }

    /* renamed from: transformBy-d-4ec7I$default  reason: not valid java name */
    static /* synthetic */ void m509transformByd4ec7I$default(androidx.compose.foundation.gestures.TransformScope r0, float r1, long r2, float r4, int r5, java.lang.Object r6) {
            if (r6 != 0) goto L1b
            r6 = r5 & 1
            if (r6 == 0) goto L8
            r1 = 1065353216(0x3f800000, float:1.0)
        L8:
            r6 = r5 & 2
            if (r6 == 0) goto L12
            androidx.compose.ui.geometry.Offset$Companion r2 = androidx.compose.ui.geometry.Offset.Companion
            long r2 = r2.m3615getZeroF1C5BW0()
        L12:
            r5 = r5 & 4
            if (r5 == 0) goto L17
            r4 = 0
        L17:
            r0.mo404transformByd4ec7I(r1, r2, r4)
            return
        L1b:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: transformBy-d-4ec7I"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: transformBy-d-4ec7I */
    void mo404transformByd4ec7I(float r1, long r2, float r4);
}
