package androidx.compose.ui.layout;
/* compiled from: Ruler.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J%\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0010¢\u0006\u0002\b\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/layout/HorizontalRuler;", "Landroidx/compose/ui/layout/Ruler;", "()V", "calculateCoordinate", "", "coordinate", "sourceCoordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "targetCoordinates", "calculateCoordinate$ui_release", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class HorizontalRuler extends androidx.compose.ui.layout.Ruler {
    public static final int $stable = 0;

    static {
            return
    }

    public HorizontalRuler() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    @Override // androidx.compose.ui.layout.Ruler
    public float calculateCoordinate$ui_release(float r3, androidx.compose.ui.layout.LayoutCoordinates r4, androidx.compose.ui.layout.LayoutCoordinates r5) {
            r2 = this;
            long r0 = r4.mo5183getSizeYbymL2g()
            int r0 = androidx.compose.ui.unit.IntSize.m6469getWidthimpl(r0)
            float r0 = (float) r0
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r3)
            long r3 = r5.mo5184localPositionOfR5De75A(r4, r0)
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
            return r3
    }
}
