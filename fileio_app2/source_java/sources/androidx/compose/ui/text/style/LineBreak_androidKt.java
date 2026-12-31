package androidx.compose.ui.text.style;
/* compiled from: LineBreak.android.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¨\u0006\t"}, d2 = {"packBytes", "", "i1", "i2", "i3", "unpackByte1", "mask", "unpackByte2", "unpackByte3", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LineBreak_androidKt {
    public static final /* synthetic */ int access$packBytes(int r0, int r1, int r2) {
            int r0 = packBytes(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ int access$unpackByte1(int r0) {
            int r0 = unpackByte1(r0)
            return r0
    }

    public static final /* synthetic */ int access$unpackByte2(int r0) {
            int r0 = unpackByte2(r0)
            return r0
    }

    public static final /* synthetic */ int access$unpackByte3(int r0) {
            int r0 = unpackByte3(r0)
            return r0
    }

    private static final int packBytes(int r0, int r1, int r2) {
            int r1 = r1 << 8
            r0 = r0 | r1
            int r1 = r2 << 16
            r0 = r0 | r1
            return r0
    }

    private static final int unpackByte1(int r0) {
            r0 = r0 & 255(0xff, float:3.57E-43)
            return r0
    }

    private static final int unpackByte2(int r0) {
            int r0 = r0 >> 8
            r0 = r0 & 255(0xff, float:3.57E-43)
            return r0
    }

    private static final int unpackByte3(int r0) {
            int r0 = r0 >> 16
            r0 = r0 & 255(0xff, float:3.57E-43)
            return r0
    }
}
