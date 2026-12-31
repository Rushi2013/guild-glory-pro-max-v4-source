package androidx.compose.foundation.text;
/* compiled from: TextLayoutResultProxy.kt */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0006"}, d2 = {"coerceIn", "Landroidx/compose/ui/geometry/Offset;", "rect", "Landroidx/compose/ui/geometry/Rect;", "coerceIn-3MmeM6k", "(JLandroidx/compose/ui/geometry/Rect;)J", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextLayoutResultProxyKt {
    /* renamed from: access$coerceIn-3MmeM6k  reason: not valid java name */
    public static final /* synthetic */ long m1095access$coerceIn3MmeM6k(long r0, androidx.compose.ui.geometry.Rect r2) {
            long r0 = m1096coerceIn3MmeM6k(r0, r2)
            return r0
    }

    /* renamed from: coerceIn-3MmeM6k  reason: not valid java name */
    private static final long m1096coerceIn3MmeM6k(long r3, androidx.compose.ui.geometry.Rect r5) {
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r1 = r5.getLeft()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L11
            float r0 = r5.getLeft()
            goto L26
        L11:
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            float r1 = r5.getRight()
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L22
            float r0 = r5.getRight()
            goto L26
        L22:
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
        L26:
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            float r2 = r5.getTop()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L37
            float r3 = r5.getTop()
            goto L4c
        L37:
            float r1 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            float r2 = r5.getBottom()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 <= 0) goto L48
            float r3 = r5.getBottom()
            goto L4c
        L48:
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
        L4c:
            long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r3)
            return r3
    }
}
