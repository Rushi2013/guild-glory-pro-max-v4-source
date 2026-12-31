package androidx.compose.ui.node;
/* compiled from: HitTestResult.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"DistanceAndInLayer", "Landroidx/compose/ui/node/DistanceAndInLayer;", "distance", "", "isInLayer", "", "(FZ)J", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class HitTestResultKt {
    private static final long DistanceAndInLayer(float r4, boolean r5) {
            int r4 = java.lang.Float.floatToIntBits(r4)
            long r0 = (long) r4
            if (r5 == 0) goto La
            r4 = 1
            goto Lc
        La:
            r4 = 0
        Lc:
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            long r4 = androidx.compose.ui.node.DistanceAndInLayer.m5310constructorimpl(r4)
            return r4
    }

    public static final /* synthetic */ long access$DistanceAndInLayer(float r0, boolean r1) {
            long r0 = DistanceAndInLayer(r0, r1)
            return r0
    }
}
