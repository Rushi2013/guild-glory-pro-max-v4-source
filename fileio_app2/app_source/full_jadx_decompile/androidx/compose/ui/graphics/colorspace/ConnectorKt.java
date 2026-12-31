package androidx.compose.ui.graphics.colorspace;
/* compiled from: Connector.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nH\u0080\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, d2 = {"Connectors", "Landroidx/collection/MutableIntObjectMap;", "Landroidx/compose/ui/graphics/colorspace/Connector;", "getConnectors", "()Landroidx/collection/MutableIntObjectMap;", "connectorKey", "", "src", "dst", "renderIntent", "Landroidx/compose/ui/graphics/colorspace/RenderIntent;", "connectorKey-YBCOT_4", "(III)I", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ConnectorKt {
    private static final androidx.collection.MutableIntObjectMap<androidx.compose.ui.graphics.colorspace.Connector> Connectors = null;

    static {
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r0 = r0.getSrgb()
            int r0 = r0.getId$ui_graphics_release()
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r1 = r1.getSrgb()
            int r1 = r1.getId$ui_graphics_release()
            androidx.compose.ui.graphics.colorspace.RenderIntent$Companion r2 = androidx.compose.ui.graphics.colorspace.RenderIntent.Companion
            int r2 = r2.m4275getPerceptualuksYyKA()
            int r1 = r1 << 6
            r0 = r0 | r1
            int r1 = r2 << 12
            r2 = r0 | r1
            androidx.compose.ui.graphics.colorspace.Connector$Companion r0 = androidx.compose.ui.graphics.colorspace.Connector.Companion
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r1 = r1.getSrgb()
            androidx.compose.ui.graphics.colorspace.ColorSpace r1 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r1
            androidx.compose.ui.graphics.colorspace.Connector r3 = r0.identity$ui_graphics_release(r1)
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r0 = r0.getSrgb()
            int r0 = r0.getId$ui_graphics_release()
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.ColorSpace r1 = r1.getOklab()
            int r1 = r1.getId$ui_graphics_release()
            androidx.compose.ui.graphics.colorspace.RenderIntent$Companion r4 = androidx.compose.ui.graphics.colorspace.RenderIntent.Companion
            int r4 = r4.m4275getPerceptualuksYyKA()
            int r1 = r1 << 6
            r0 = r0 | r1
            int r1 = r4 << 12
            r4 = r0 | r1
            androidx.compose.ui.graphics.colorspace.Connector r5 = new androidx.compose.ui.graphics.colorspace.Connector
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r0 = r0.getSrgb()
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r0
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.ColorSpace r1 = r1.getOklab()
            androidx.compose.ui.graphics.colorspace.RenderIntent$Companion r6 = androidx.compose.ui.graphics.colorspace.RenderIntent.Companion
            int r6 = r6.m4275getPerceptualuksYyKA()
            r7 = 0
            r5.<init>(r0, r1, r6, r7)
            androidx.compose.ui.graphics.colorspace.ColorSpaces r0 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.ColorSpace r0 = r0.getOklab()
            int r0 = r0.getId$ui_graphics_release()
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r1 = r1.getSrgb()
            int r1 = r1.getId$ui_graphics_release()
            androidx.compose.ui.graphics.colorspace.RenderIntent$Companion r6 = androidx.compose.ui.graphics.colorspace.RenderIntent.Companion
            int r6 = r6.m4275getPerceptualuksYyKA()
            int r1 = r1 << 6
            r0 = r0 | r1
            int r1 = r6 << 12
            r6 = r0 | r1
            androidx.compose.ui.graphics.colorspace.Connector r0 = new androidx.compose.ui.graphics.colorspace.Connector
            androidx.compose.ui.graphics.colorspace.ColorSpaces r1 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.ColorSpace r1 = r1.getOklab()
            androidx.compose.ui.graphics.colorspace.ColorSpaces r8 = androidx.compose.ui.graphics.colorspace.ColorSpaces.INSTANCE
            androidx.compose.ui.graphics.colorspace.Rgb r8 = r8.getSrgb()
            androidx.compose.ui.graphics.colorspace.ColorSpace r8 = (androidx.compose.ui.graphics.colorspace.ColorSpace) r8
            androidx.compose.ui.graphics.colorspace.RenderIntent$Companion r9 = androidx.compose.ui.graphics.colorspace.RenderIntent.Companion
            int r9 = r9.m4275getPerceptualuksYyKA()
            r0.<init>(r1, r8, r9, r7)
            r7 = r0
            androidx.collection.MutableIntObjectMap r0 = androidx.collection.IntObjectMapKt.mutableIntObjectMapOf(r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.graphics.colorspace.ConnectorKt.Connectors = r0
            return
    }

    /* renamed from: connectorKey-YBCOT_4  reason: not valid java name */
    public static final int m4266connectorKeyYBCOT_4(int r0, int r1, int r2) {
            int r1 = r1 << 6
            r0 = r0 | r1
            int r1 = r2 << 12
            r0 = r0 | r1
            return r0
    }

    public static final androidx.collection.MutableIntObjectMap<androidx.compose.ui.graphics.colorspace.Connector> getConnectors() {
            androidx.collection.MutableIntObjectMap<androidx.compose.ui.graphics.colorspace.Connector> r0 = androidx.compose.ui.graphics.colorspace.ConnectorKt.Connectors
            return r0
    }
}
