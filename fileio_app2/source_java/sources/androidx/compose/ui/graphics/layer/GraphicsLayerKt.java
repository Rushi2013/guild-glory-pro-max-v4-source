package androidx.compose.ui.graphics.layer;
/* compiled from: GraphicsLayer.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0012\u0010\u0007\u001a\u00020\u0003*\u00020\u00062\u0006\u0010\b\u001a\u00020\t\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"DefaultCameraDistance", "", "drawLayer", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "graphicsLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "setOutline", "outline", "Landroidx/compose/ui/graphics/Outline;", "ui-graphics_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class GraphicsLayerKt {
    public static final float DefaultCameraDistance = 8.0f;

    public static final void drawLayer(androidx.compose.ui.graphics.drawscope.DrawScope r1, androidx.compose.ui.graphics.layer.GraphicsLayer r2) {
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r1.getDrawContext()
            androidx.compose.ui.graphics.Canvas r0 = r0.getCanvas()
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r1.getDrawContext()
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r1.getGraphicsLayer()
            r2.draw$ui_graphics_release(r0, r1)
            return
    }

    public static final void setOutline(androidx.compose.ui.graphics.layer.GraphicsLayer r8, androidx.compose.ui.graphics.Outline r9) {
            boolean r0 = r9 instanceof androidx.compose.ui.graphics.Outline.Rectangle
            if (r0 == 0) goto L32
            androidx.compose.ui.graphics.Outline$Rectangle r9 = (androidx.compose.ui.graphics.Outline.Rectangle) r9
            androidx.compose.ui.geometry.Rect r0 = r9.getRect()
            float r0 = r0.getLeft()
            androidx.compose.ui.geometry.Rect r1 = r9.getRect()
            float r1 = r1.getTop()
            long r0 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            androidx.compose.ui.geometry.Rect r2 = r9.getRect()
            float r2 = r2.getWidth()
            androidx.compose.ui.geometry.Rect r9 = r9.getRect()
            float r9 = r9.getHeight()
            long r2 = androidx.compose.ui.geometry.SizeKt.Size(r2, r9)
            r8.m4495setRectOutlinetz77jQw(r0, r2)
            goto L7c
        L32:
            boolean r0 = r9 instanceof androidx.compose.ui.graphics.Outline.Generic
            if (r0 == 0) goto L40
            androidx.compose.ui.graphics.Outline$Generic r9 = (androidx.compose.ui.graphics.Outline.Generic) r9
            androidx.compose.ui.graphics.Path r9 = r9.getPath()
            r8.setPathOutline(r9)
            goto L7c
        L40:
            boolean r0 = r9 instanceof androidx.compose.ui.graphics.Outline.Rounded
            if (r0 == 0) goto L7c
            androidx.compose.ui.graphics.Outline$Rounded r9 = (androidx.compose.ui.graphics.Outline.Rounded) r9
            androidx.compose.ui.graphics.Path r0 = r9.getRoundRectPath$ui_graphics_release()
            if (r0 == 0) goto L54
            androidx.compose.ui.graphics.Path r9 = r9.getRoundRectPath$ui_graphics_release()
            r8.setPathOutline(r9)
            goto L7c
        L54:
            androidx.compose.ui.geometry.RoundRect r9 = r9.getRoundRect()
            float r0 = r9.getLeft()
            float r1 = r9.getTop()
            long r3 = androidx.compose.ui.geometry.OffsetKt.Offset(r0, r1)
            float r0 = r9.getWidth()
            float r1 = r9.getHeight()
            long r5 = androidx.compose.ui.geometry.SizeKt.Size(r0, r1)
            long r0 = r9.m3647getBottomLeftCornerRadiuskKHJgLs()
            float r7 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r0)
            r2 = r8
            r2.m4496setRoundRectOutlineTNW_H78(r3, r5, r7)
        L7c:
            return
    }
}
