package androidx.compose.ui.graphics;
/* compiled from: Vertices.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\n\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005¢\u0006\u0002\u0010\fJ\u0016\u0010\u001a\u001a\u00020\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H\u0002J\u0016\u0010\u001b\u001a\u00020\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002R\u0011\u0010\b\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/graphics/Vertices;", "", "vertexMode", "Landroidx/compose/ui/graphics/VertexMode;", "positions", "", "Landroidx/compose/ui/geometry/Offset;", "textureCoordinates", "colors", "Landroidx/compose/ui/graphics/Color;", "indices", "", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "getColors", "()[I", "", "getIndices", "()[S", "", "getPositions", "()[F", "getTextureCoordinates", "getVertexMode-c2xauaI", "()I", "I", "encodeColorList", "encodePointList", "points", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Vertices {
    private final int[] colors;
    private final short[] indices;
    private final float[] positions;
    private final float[] textureCoordinates;
    private final int vertexMode;

    private Vertices(int r5, java.util.List<androidx.compose.ui.geometry.Offset> r6, java.util.List<androidx.compose.ui.geometry.Offset> r7, java.util.List<androidx.compose.ui.graphics.Color> r8, java.util.List<java.lang.Integer> r9) {
            r4 = this;
            r4.<init>()
            r4.vertexMode = r5
            androidx.compose.ui.graphics.Vertices$outOfBounds$1 r5 = new androidx.compose.ui.graphics.Vertices$outOfBounds$1
            r5.<init>(r6)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            int r0 = r7.size()
            int r1 = r6.size()
            if (r0 != r1) goto L78
            int r0 = r8.size()
            int r1 = r6.size()
            if (r0 != r1) goto L70
            int r0 = r9.size()
            r1 = 0
            r2 = r1
        L26:
            if (r2 >= r0) goto L43
            java.lang.Object r3 = r9.get(r2)
            java.lang.Object r3 = r5.invoke(r3)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L3b
            int r2 = r2 + 1
            goto L26
        L3b:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "indices values must be valid indices in the positions list."
            r5.<init>(r6)
            throw r5
        L43:
            float[] r5 = r4.encodePointList(r6)
            r4.positions = r5
            float[] r5 = r4.encodePointList(r7)
            r4.textureCoordinates = r5
            int[] r5 = r4.encodeColorList(r8)
            r4.colors = r5
            int r5 = r9.size()
            short[] r6 = new short[r5]
        L5b:
            if (r1 >= r5) goto L6d
            java.lang.Object r7 = r9.get(r1)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            short r7 = (short) r7
            r6[r1] = r7
            int r1 = r1 + 1
            goto L5b
        L6d:
            r4.indices = r6
            return
        L70:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "positions and colors lengths must match."
            r5.<init>(r6)
            throw r5
        L78:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "positions and textureCoordinates lengths must match."
            r5.<init>(r6)
            throw r5
    }

    public /* synthetic */ Vertices(int r1, java.util.List r2, java.util.List r3, java.util.List r4, java.util.List r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    private final int[] encodeColorList(java.util.List<androidx.compose.ui.graphics.Color> r6) {
            r5 = this;
            int r0 = r6.size()
            int[] r1 = new int[r0]
            r2 = 0
        L7:
            if (r2 >= r0) goto L1c
            java.lang.Object r3 = r6.get(r2)
            androidx.compose.ui.graphics.Color r3 = (androidx.compose.ui.graphics.Color) r3
            long r3 = r3.m3850unboximpl()
            int r3 = androidx.compose.ui.graphics.ColorKt.m3894toArgb8_81llA(r3)
            r1[r2] = r3
            int r2 = r2 + 1
            goto L7
        L1c:
            return r1
    }

    private final float[] encodePointList(java.util.List<androidx.compose.ui.geometry.Offset> r7) {
            r6 = this;
            int r0 = r7.size()
            int r0 = r0 * 2
            float[] r1 = new float[r0]
            r2 = 0
        L9:
            if (r2 >= r0) goto L29
            int r3 = r2 / 2
            java.lang.Object r3 = r7.get(r3)
            androidx.compose.ui.geometry.Offset r3 = (androidx.compose.ui.geometry.Offset) r3
            long r3 = r3.m3609unboximpl()
            int r5 = r2 % 2
            if (r5 != 0) goto L20
            float r3 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r3)
            goto L24
        L20:
            float r3 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r3)
        L24:
            r1[r2] = r3
            int r2 = r2 + 1
            goto L9
        L29:
            return r1
    }

    public final int[] getColors() {
            r1 = this;
            int[] r0 = r1.colors
            return r0
    }

    public final short[] getIndices() {
            r1 = this;
            short[] r0 = r1.indices
            return r0
    }

    public final float[] getPositions() {
            r1 = this;
            float[] r0 = r1.positions
            return r0
    }

    public final float[] getTextureCoordinates() {
            r1 = this;
            float[] r0 = r1.textureCoordinates
            return r0
    }

    /* renamed from: getVertexMode-c2xauaI  reason: not valid java name */
    public final int m4242getVertexModec2xauaI() {
            r1 = this;
            int r0 = r1.vertexMode
            return r0
    }
}
