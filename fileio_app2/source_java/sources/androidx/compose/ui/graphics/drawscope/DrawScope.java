package androidx.compose.ui.graphics.drawscope;
/* compiled from: DrawScope.kt */
@androidx.compose.ui.graphics.drawscope.DrawScopeMarker
@kotlin.Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000 u2\u00020\u0001:\u0001uJp\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\b\"\u0010#Jp\u0010\u0011\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\b&\u0010'JX\u0010(\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010)\u001a\u00020\u00162\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\b*\u0010+JX\u0010(\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010)\u001a\u00020\u00162\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\b,\u0010-JN\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u0002002\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\b1\u00102Jl\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u0002002\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u0002062\b\b\u0002\u00107\u001a\u0002042\b\b\u0002\u00108\u001a\u0002062\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H'ø\u0001\u0000¢\u0006\u0004\b9\u0010:Jv\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u0002002\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u0002062\b\b\u0002\u00107\u001a\u0002042\b\b\u0002\u00108\u001a\u0002062\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!2\b\b\u0002\u0010;\u001a\u00020<H\u0016ø\u0001\u0000¢\u0006\u0004\b=\u0010>Jj\u0010?\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00032\u0006\u0010A\u001a\u00020\u00032\b\b\u0002\u0010B\u001a\u00020\u00162\b\b\u0002\u0010C\u001a\u00020D2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010F2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\bG\u0010HJj\u0010?\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%2\u0006\u0010@\u001a\u00020\u00032\u0006\u0010A\u001a\u00020\u00032\b\b\u0002\u0010B\u001a\u00020\u00162\b\b\u0002\u0010C\u001a\u00020D2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010F2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\bI\u0010JJX\u0010K\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\bL\u0010MJX\u0010K\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\bN\u0010OJL\u0010P\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020R2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\bS\u0010TJL\u0010P\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020R2\u0006\u0010$\u001a\u00020%2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\bU\u0010VJp\u0010W\u001a\u00020\u00122\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00030Y2\u0006\u0010Z\u001a\u00020[2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010B\u001a\u00020\u00162\b\b\u0002\u0010C\u001a\u00020D2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010F2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\b\\\u0010]Jp\u0010W\u001a\u00020\u00122\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00030Y2\u0006\u0010Z\u001a\u00020[2\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010B\u001a\u00020\u00162\b\b\u0002\u0010C\u001a\u00020D2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010F2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\b^\u0010_JX\u0010`\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\ba\u0010MJX\u0010`\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\bb\u0010OJb\u0010c\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010d\u001a\u00020e2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\bf\u0010gJb\u0010c\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010d\u001a\u00020e2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u0010\u001b\u001a\u00020\u00162\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\b\u0002\u0010 \u001a\u00020!H&ø\u0001\u0000¢\u0006\u0004\bh\u0010iJ\u001e\u0010j\u001a\u00020\u000f*\u00020\u000f2\u0006\u0010k\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\bl\u0010mJ9\u0010n\u001a\u00020\u0012*\u00020o2\b\b\u0002\u0010\u000e\u001a\u0002062\u0017\u0010p\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00120q¢\u0006\u0002\brH\u0016ø\u0001\u0000¢\u0006\u0004\bs\u0010tR\u001a\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0005ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006vÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/unit/Density;", "center", "Landroidx/compose/ui/geometry/Offset;", "getCenter-F1C5BW0", "()J", "drawContext", "Landroidx/compose/ui/graphics/drawscope/DrawContext;", "getDrawContext", "()Landroidx/compose/ui/graphics/drawscope/DrawContext;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "size", "Landroidx/compose/ui/geometry/Size;", "getSize-NH-jbRc", "drawArc", "", "brush", "Landroidx/compose/ui/graphics/Brush;", "startAngle", "", "sweepAngle", "useCenter", "", "topLeft", "alpha", "style", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "drawArc-illE91I", "(Landroidx/compose/ui/graphics/Brush;FFZJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "color", "Landroidx/compose/ui/graphics/Color;", "drawArc-yD3GUKo", "(JFFZJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawCircle", "radius", "drawCircle-V9BoPsw", "(Landroidx/compose/ui/graphics/Brush;FJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawCircle-VaOC9Bg", "(JFJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawImage", "image", "Landroidx/compose/ui/graphics/ImageBitmap;", "drawImage-gbVJVH8", "(Landroidx/compose/ui/graphics/ImageBitmap;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "srcOffset", "Landroidx/compose/ui/unit/IntOffset;", "srcSize", "Landroidx/compose/ui/unit/IntSize;", "dstOffset", "dstSize", "drawImage-9jGpkUE", "(Landroidx/compose/ui/graphics/ImageBitmap;JJJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "filterQuality", "Landroidx/compose/ui/graphics/FilterQuality;", "drawImage-AZ2fEMs", "(Landroidx/compose/ui/graphics/ImageBitmap;JJJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;II)V", "drawLine", "start", "end", "strokeWidth", "cap", "Landroidx/compose/ui/graphics/StrokeCap;", "pathEffect", "Landroidx/compose/ui/graphics/PathEffect;", "drawLine-1RTmtNc", "(Landroidx/compose/ui/graphics/Brush;JJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "drawLine-NGM6Ib0", "(JJJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "drawOval", "drawOval-AsUm42w", "(Landroidx/compose/ui/graphics/Brush;JJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawOval-n-J9OG0", "(JJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawPath", "path", "Landroidx/compose/ui/graphics/Path;", "drawPath-GBMwjPU", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawPath-LG529CI", "(Landroidx/compose/ui/graphics/Path;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawPoints", "points", "", "pointMode", "Landroidx/compose/ui/graphics/PointMode;", "drawPoints-Gsft0Ws", "(Ljava/util/List;ILandroidx/compose/ui/graphics/Brush;FILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "drawPoints-F8ZwMP8", "(Ljava/util/List;IJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "drawRect", "drawRect-AsUm42w", "drawRect-n-J9OG0", "drawRoundRect", "cornerRadius", "Landroidx/compose/ui/geometry/CornerRadius;", "drawRoundRect-ZuiqVtQ", "(Landroidx/compose/ui/graphics/Brush;JJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawRoundRect-u-Aw5IA", "(JJJJLandroidx/compose/ui/graphics/drawscope/DrawStyle;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "offsetSize", "offset", "offsetSize-PENXr5M", "(JJ)J", "record", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "record-JVtK1S4", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;JLkotlin/jvm/functions/Function1;)V", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface DrawScope extends androidx.compose.ui.unit.Density {
    public static final androidx.compose.ui.graphics.drawscope.DrawScope.Companion Companion = null;

    /* compiled from: DrawScope.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\tø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\n\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawScope$Companion;", "", "()V", "DefaultBlendMode", "Landroidx/compose/ui/graphics/BlendMode;", "getDefaultBlendMode-0nO6VwU", "()I", "I", "DefaultFilterQuality", "Landroidx/compose/ui/graphics/FilterQuality;", "getDefaultFilterQuality-f-v9h1I", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.ui.graphics.drawscope.DrawScope.Companion $$INSTANCE = null;
        private static final int DefaultBlendMode = 0;
        private static final int DefaultFilterQuality = 0;

        static {
                androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = new androidx.compose.ui.graphics.drawscope.DrawScope$Companion
                r0.<init>()
                androidx.compose.ui.graphics.drawscope.DrawScope.Companion.$$INSTANCE = r0
                androidx.compose.ui.graphics.BlendMode$Companion r0 = androidx.compose.ui.graphics.BlendMode.Companion
                int r0 = r0.m3782getSrcOver0nO6VwU()
                androidx.compose.ui.graphics.drawscope.DrawScope.Companion.DefaultBlendMode = r0
                androidx.compose.ui.graphics.FilterQuality$Companion r0 = androidx.compose.ui.graphics.FilterQuality.Companion
                int r0 = r0.m3940getLowfv9h1I()
                androidx.compose.ui.graphics.drawscope.DrawScope.Companion.DefaultFilterQuality = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        /* renamed from: getDefaultBlendMode-0nO6VwU  reason: not valid java name */
        public final int m4398getDefaultBlendMode0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion.DefaultBlendMode
                return r0
        }

        /* renamed from: getDefaultFilterQuality-f-v9h1I  reason: not valid java name */
        public final int m4399getDefaultFilterQualityfv9h1I() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion.DefaultFilterQuality
                return r0
        }
    }

    /* compiled from: DrawScope.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DefaultImpls {
        /* renamed from: drawArc-illE91I$default  reason: not valid java name */
        public static /* synthetic */ void m4400drawArcillE91I$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.graphics.Brush r1, float r2, float r3, boolean r4, long r5, long r7, float r9, androidx.compose.ui.graphics.drawscope.DrawStyle r10, androidx.compose.ui.graphics.ColorFilter r11, int r12, int r13, java.lang.Object r14) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4374drawArcillE91I$default(r0, r1, r2, r3, r4, r5, r7, r9, r10, r11, r12, r13, r14)
                return
        }

        /* renamed from: drawArc-yD3GUKo$default  reason: not valid java name */
        public static /* synthetic */ void m4401drawArcyD3GUKo$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1, float r3, float r4, boolean r5, long r6, long r8, float r10, androidx.compose.ui.graphics.drawscope.DrawStyle r11, androidx.compose.ui.graphics.ColorFilter r12, int r13, int r14, java.lang.Object r15) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4375drawArcyD3GUKo$default(r0, r1, r3, r4, r5, r6, r8, r10, r11, r12, r13, r14, r15)
                return
        }

        /* renamed from: drawCircle-V9BoPsw$default  reason: not valid java name */
        public static /* synthetic */ void m4402drawCircleV9BoPsw$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.graphics.Brush r1, float r2, long r3, float r5, androidx.compose.ui.graphics.drawscope.DrawStyle r6, androidx.compose.ui.graphics.ColorFilter r7, int r8, int r9, java.lang.Object r10) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4376drawCircleV9BoPsw$default(r0, r1, r2, r3, r5, r6, r7, r8, r9, r10)
                return
        }

        /* renamed from: drawCircle-VaOC9Bg$default  reason: not valid java name */
        public static /* synthetic */ void m4403drawCircleVaOC9Bg$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1, float r3, long r4, float r6, androidx.compose.ui.graphics.drawscope.DrawStyle r7, androidx.compose.ui.graphics.ColorFilter r8, int r9, int r10, java.lang.Object r11) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4377drawCircleVaOC9Bg$default(r0, r1, r3, r4, r6, r7, r8, r9, r10, r11)
                return
        }

        /* renamed from: drawImage-9jGpkUE$default  reason: not valid java name */
        public static /* synthetic */ void m4404drawImage9jGpkUE$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.graphics.ImageBitmap r1, long r2, long r4, long r6, long r8, float r10, androidx.compose.ui.graphics.drawscope.DrawStyle r11, androidx.compose.ui.graphics.ColorFilter r12, int r13, int r14, java.lang.Object r15) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4378drawImage9jGpkUE$default(r0, r1, r2, r4, r6, r8, r10, r11, r12, r13, r14, r15)
                return
        }

        @java.lang.Deprecated
        /* renamed from: drawImage-AZ2fEMs  reason: not valid java name */
        public static void m4405drawImageAZ2fEMs(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.graphics.ImageBitmap r1, long r2, long r4, long r6, long r8, float r10, androidx.compose.ui.graphics.drawscope.DrawStyle r11, androidx.compose.ui.graphics.ColorFilter r12, int r13, int r14) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4358access$drawImageAZ2fEMs$jd(r0, r1, r2, r4, r6, r8, r10, r11, r12, r13, r14)
                return
        }

        /* renamed from: drawImage-AZ2fEMs$default  reason: not valid java name */
        public static /* synthetic */ void m4406drawImageAZ2fEMs$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.graphics.ImageBitmap r1, long r2, long r4, long r6, long r8, float r10, androidx.compose.ui.graphics.drawscope.DrawStyle r11, androidx.compose.ui.graphics.ColorFilter r12, int r13, int r14, int r15, java.lang.Object r16) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4379drawImageAZ2fEMs$default(r0, r1, r2, r4, r6, r8, r10, r11, r12, r13, r14, r15, r16)
                return
        }

        /* renamed from: drawImage-gbVJVH8$default  reason: not valid java name */
        public static /* synthetic */ void m4407drawImagegbVJVH8$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.graphics.ImageBitmap r1, long r2, float r4, androidx.compose.ui.graphics.drawscope.DrawStyle r5, androidx.compose.ui.graphics.ColorFilter r6, int r7, int r8, java.lang.Object r9) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4380drawImagegbVJVH8$default(r0, r1, r2, r4, r5, r6, r7, r8, r9)
                return
        }

        /* renamed from: drawLine-1RTmtNc$default  reason: not valid java name */
        public static /* synthetic */ void m4408drawLine1RTmtNc$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.graphics.Brush r1, long r2, long r4, float r6, int r7, androidx.compose.ui.graphics.PathEffect r8, float r9, androidx.compose.ui.graphics.ColorFilter r10, int r11, int r12, java.lang.Object r13) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4381drawLine1RTmtNc$default(r0, r1, r2, r4, r6, r7, r8, r9, r10, r11, r12, r13)
                return
        }

        /* renamed from: drawLine-NGM6Ib0$default  reason: not valid java name */
        public static /* synthetic */ void m4409drawLineNGM6Ib0$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1, long r3, long r5, float r7, int r8, androidx.compose.ui.graphics.PathEffect r9, float r10, androidx.compose.ui.graphics.ColorFilter r11, int r12, int r13, java.lang.Object r14) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4382drawLineNGM6Ib0$default(r0, r1, r3, r5, r7, r8, r9, r10, r11, r12, r13, r14)
                return
        }

        /* renamed from: drawOval-AsUm42w$default  reason: not valid java name */
        public static /* synthetic */ void m4410drawOvalAsUm42w$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.graphics.Brush r1, long r2, long r4, float r6, androidx.compose.ui.graphics.drawscope.DrawStyle r7, androidx.compose.ui.graphics.ColorFilter r8, int r9, int r10, java.lang.Object r11) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4383drawOvalAsUm42w$default(r0, r1, r2, r4, r6, r7, r8, r9, r10, r11)
                return
        }

        /* renamed from: drawOval-n-J9OG0$default  reason: not valid java name */
        public static /* synthetic */ void m4411drawOvalnJ9OG0$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1, long r3, long r5, float r7, androidx.compose.ui.graphics.drawscope.DrawStyle r8, androidx.compose.ui.graphics.ColorFilter r9, int r10, int r11, java.lang.Object r12) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4384drawOvalnJ9OG0$default(r0, r1, r3, r5, r7, r8, r9, r10, r11, r12)
                return
        }

        /* renamed from: drawPath-GBMwjPU$default  reason: not valid java name */
        public static /* synthetic */ void m4412drawPathGBMwjPU$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.graphics.Path r1, androidx.compose.ui.graphics.Brush r2, float r3, androidx.compose.ui.graphics.drawscope.DrawStyle r4, androidx.compose.ui.graphics.ColorFilter r5, int r6, int r7, java.lang.Object r8) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4385drawPathGBMwjPU$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
                return
        }

        /* renamed from: drawPath-LG529CI$default  reason: not valid java name */
        public static /* synthetic */ void m4413drawPathLG529CI$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.graphics.Path r1, long r2, float r4, androidx.compose.ui.graphics.drawscope.DrawStyle r5, androidx.compose.ui.graphics.ColorFilter r6, int r7, int r8, java.lang.Object r9) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4386drawPathLG529CI$default(r0, r1, r2, r4, r5, r6, r7, r8, r9)
                return
        }

        /* renamed from: drawPoints-F8ZwMP8$default  reason: not valid java name */
        public static /* synthetic */ void m4414drawPointsF8ZwMP8$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, java.util.List r1, int r2, long r3, float r5, int r6, androidx.compose.ui.graphics.PathEffect r7, float r8, androidx.compose.ui.graphics.ColorFilter r9, int r10, int r11, java.lang.Object r12) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4387drawPointsF8ZwMP8$default(r0, r1, r2, r3, r5, r6, r7, r8, r9, r10, r11, r12)
                return
        }

        /* renamed from: drawPoints-Gsft0Ws$default  reason: not valid java name */
        public static /* synthetic */ void m4415drawPointsGsft0Ws$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, java.util.List r1, int r2, androidx.compose.ui.graphics.Brush r3, float r4, int r5, androidx.compose.ui.graphics.PathEffect r6, float r7, androidx.compose.ui.graphics.ColorFilter r8, int r9, int r10, java.lang.Object r11) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4388drawPointsGsft0Ws$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
                return
        }

        /* renamed from: drawRect-AsUm42w$default  reason: not valid java name */
        public static /* synthetic */ void m4416drawRectAsUm42w$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.graphics.Brush r1, long r2, long r4, float r6, androidx.compose.ui.graphics.drawscope.DrawStyle r7, androidx.compose.ui.graphics.ColorFilter r8, int r9, int r10, java.lang.Object r11) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4389drawRectAsUm42w$default(r0, r1, r2, r4, r6, r7, r8, r9, r10, r11)
                return
        }

        /* renamed from: drawRect-n-J9OG0$default  reason: not valid java name */
        public static /* synthetic */ void m4417drawRectnJ9OG0$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1, long r3, long r5, float r7, androidx.compose.ui.graphics.drawscope.DrawStyle r8, androidx.compose.ui.graphics.ColorFilter r9, int r10, int r11, java.lang.Object r12) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4390drawRectnJ9OG0$default(r0, r1, r3, r5, r7, r8, r9, r10, r11, r12)
                return
        }

        /* renamed from: drawRoundRect-ZuiqVtQ$default  reason: not valid java name */
        public static /* synthetic */ void m4418drawRoundRectZuiqVtQ$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.graphics.Brush r1, long r2, long r4, long r6, float r8, androidx.compose.ui.graphics.drawscope.DrawStyle r9, androidx.compose.ui.graphics.ColorFilter r10, int r11, int r12, java.lang.Object r13) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4391drawRoundRectZuiqVtQ$default(r0, r1, r2, r4, r6, r8, r9, r10, r11, r12, r13)
                return
        }

        /* renamed from: drawRoundRect-u-Aw5IA$default  reason: not valid java name */
        public static /* synthetic */ void m4419drawRoundRectuAw5IA$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1, long r3, long r5, long r7, androidx.compose.ui.graphics.drawscope.DrawStyle r9, float r10, androidx.compose.ui.graphics.ColorFilter r11, int r12, int r13, java.lang.Object r14) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4392drawRoundRectuAw5IA$default(r0, r1, r3, r5, r7, r9, r10, r11, r12, r13, r14)
                return
        }

        @java.lang.Deprecated
        /* renamed from: getCenter-F1C5BW0  reason: not valid java name */
        public static long m4420getCenterF1C5BW0(androidx.compose.ui.graphics.drawscope.DrawScope r2) {
                long r0 = androidx.compose.ui.graphics.drawscope.DrawScope.m4359access$getCenterF1C5BW0$jd(r2)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: getSize-NH-jbRc  reason: not valid java name */
        public static long m4421getSizeNHjbRc(androidx.compose.ui.graphics.drawscope.DrawScope r2) {
                long r0 = androidx.compose.ui.graphics.drawscope.DrawScope.m4360access$getSizeNHjbRc$jd(r2)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: record-JVtK1S4  reason: not valid java name */
        public static void m4422recordJVtK1S4(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.graphics.layer.GraphicsLayer r1, long r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r4) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4361access$recordJVtK1S4$jd(r0, r1, r2, r4)
                return
        }

        /* renamed from: record-JVtK1S4$default  reason: not valid java name */
        public static /* synthetic */ void m4423recordJVtK1S4$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.graphics.layer.GraphicsLayer r1, long r2, kotlin.jvm.functions.Function1 r4, int r5, java.lang.Object r6) {
                androidx.compose.ui.graphics.drawscope.DrawScope.m4394recordJVtK1S4$default(r0, r1, r2, r4, r5, r6)
                return
        }

        @java.lang.Deprecated
        /* renamed from: roundToPx--R2X_6o  reason: not valid java name */
        public static int m4424roundToPxR2X_6o(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1) {
                int r0 = androidx.compose.ui.graphics.drawscope.DrawScope.m4362access$roundToPxR2X_6o$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: roundToPx-0680j_4  reason: not valid java name */
        public static int m4425roundToPx0680j_4(androidx.compose.ui.graphics.drawscope.DrawScope r0, float r1) {
                int r0 = androidx.compose.ui.graphics.drawscope.DrawScope.m4363access$roundToPx0680j_4$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDp-GaN1DYA  reason: not valid java name */
        public static float m4426toDpGaN1DYA(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1) {
                float r0 = androidx.compose.ui.graphics.drawscope.DrawScope.m4364access$toDpGaN1DYA$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDp-u2uoSUM  reason: not valid java name */
        public static float m4427toDpu2uoSUM(androidx.compose.ui.graphics.drawscope.DrawScope r0, float r1) {
                float r0 = androidx.compose.ui.graphics.drawscope.DrawScope.m4365access$toDpu2uoSUM$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDp-u2uoSUM  reason: not valid java name */
        public static float m4428toDpu2uoSUM(androidx.compose.ui.graphics.drawscope.DrawScope r0, int r1) {
                float r0 = androidx.compose.ui.graphics.drawscope.DrawScope.m4366access$toDpu2uoSUM$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toDpSize-k-rfVVM  reason: not valid java name */
        public static long m4429toDpSizekrfVVM(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1) {
                long r0 = androidx.compose.ui.graphics.drawscope.DrawScope.m4367access$toDpSizekrfVVM$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toPx--R2X_6o  reason: not valid java name */
        public static float m4430toPxR2X_6o(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1) {
                float r0 = androidx.compose.ui.graphics.drawscope.DrawScope.m4368access$toPxR2X_6o$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toPx-0680j_4  reason: not valid java name */
        public static float m4431toPx0680j_4(androidx.compose.ui.graphics.drawscope.DrawScope r0, float r1) {
                float r0 = androidx.compose.ui.graphics.drawscope.DrawScope.m4369access$toPx0680j_4$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        public static androidx.compose.ui.geometry.Rect toRect(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.unit.DpRect r1) {
                androidx.compose.ui.geometry.Rect r0 = androidx.compose.ui.graphics.drawscope.DrawScope.access$toRect$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSize-XkaWNTQ  reason: not valid java name */
        public static long m4432toSizeXkaWNTQ(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1) {
                long r0 = androidx.compose.ui.graphics.drawscope.DrawScope.m4370access$toSizeXkaWNTQ$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSp-0xMU5do  reason: not valid java name */
        public static long m4433toSp0xMU5do(androidx.compose.ui.graphics.drawscope.DrawScope r0, float r1) {
                long r0 = androidx.compose.ui.graphics.drawscope.DrawScope.m4371access$toSp0xMU5do$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSp-kPz2Gy4  reason: not valid java name */
        public static long m4434toSpkPz2Gy4(androidx.compose.ui.graphics.drawscope.DrawScope r0, float r1) {
                long r0 = androidx.compose.ui.graphics.drawscope.DrawScope.m4372access$toSpkPz2Gy4$jd(r0, r1)
                return r0
        }

        @java.lang.Deprecated
        /* renamed from: toSp-kPz2Gy4  reason: not valid java name */
        public static long m4435toSpkPz2Gy4(androidx.compose.ui.graphics.drawscope.DrawScope r0, int r1) {
                long r0 = androidx.compose.ui.graphics.drawscope.DrawScope.m4373access$toSpkPz2Gy4$jd(r0, r1)
                return r0
        }
    }

    static {
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion.$$INSTANCE
            androidx.compose.ui.graphics.drawscope.DrawScope.Companion = r0
            return
    }

    /* renamed from: access$drawImage-AZ2fEMs$jd  reason: not valid java name */
    static /* synthetic */ void m4358access$drawImageAZ2fEMs$jd(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.graphics.ImageBitmap r1, long r2, long r4, long r6, long r8, float r10, androidx.compose.ui.graphics.drawscope.DrawStyle r11, androidx.compose.ui.graphics.ColorFilter r12, int r13, int r14) {
            super.mo4298drawImageAZ2fEMs(r1, r2, r4, r6, r8, r10, r11, r12, r13, r14)
            return
    }

    /* renamed from: access$getCenter-F1C5BW0$jd  reason: not valid java name */
    static /* synthetic */ long m4359access$getCenterF1C5BW0$jd(androidx.compose.ui.graphics.drawscope.DrawScope r2) {
            long r0 = super.mo4395getCenterF1C5BW0()
            return r0
    }

    /* renamed from: access$getSize-NH-jbRc$jd  reason: not valid java name */
    static /* synthetic */ long m4360access$getSizeNHjbRc$jd(androidx.compose.ui.graphics.drawscope.DrawScope r2) {
            long r0 = super.mo4396getSizeNHjbRc()
            return r0
    }

    /* renamed from: access$record-JVtK1S4$jd  reason: not valid java name */
    static /* synthetic */ void m4361access$recordJVtK1S4$jd(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.graphics.layer.GraphicsLayer r1, long r2, kotlin.jvm.functions.Function1 r4) {
            super.mo4397recordJVtK1S4(r1, r2, r4)
            return
    }

    /* renamed from: access$roundToPx--R2X_6o$jd  reason: not valid java name */
    static /* synthetic */ int m4362access$roundToPxR2X_6o$jd(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1) {
            int r0 = super.mo366roundToPxR2X_6o(r1)
            return r0
    }

    /* renamed from: access$roundToPx-0680j_4$jd  reason: not valid java name */
    static /* synthetic */ int m4363access$roundToPx0680j_4$jd(androidx.compose.ui.graphics.drawscope.DrawScope r0, float r1) {
            int r0 = super.mo367roundToPx0680j_4(r1)
            return r0
    }

    /* renamed from: access$toDp-GaN1DYA$jd  reason: not valid java name */
    static /* synthetic */ float m4364access$toDpGaN1DYA$jd(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1) {
            float r0 = super.mo368toDpGaN1DYA(r1)
            return r0
    }

    /* renamed from: access$toDp-u2uoSUM$jd  reason: not valid java name */
    static /* synthetic */ float m4365access$toDpu2uoSUM$jd(androidx.compose.ui.graphics.drawscope.DrawScope r0, float r1) {
            float r0 = super.mo369toDpu2uoSUM(r1)
            return r0
    }

    /* renamed from: access$toDp-u2uoSUM$jd  reason: not valid java name */
    static /* synthetic */ float m4366access$toDpu2uoSUM$jd(androidx.compose.ui.graphics.drawscope.DrawScope r0, int r1) {
            float r0 = super.mo370toDpu2uoSUM(r1)
            return r0
    }

    /* renamed from: access$toDpSize-k-rfVVM$jd  reason: not valid java name */
    static /* synthetic */ long m4367access$toDpSizekrfVVM$jd(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1) {
            long r0 = super.mo371toDpSizekrfVVM(r1)
            return r0
    }

    /* renamed from: access$toPx--R2X_6o$jd  reason: not valid java name */
    static /* synthetic */ float m4368access$toPxR2X_6o$jd(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1) {
            float r0 = super.mo372toPxR2X_6o(r1)
            return r0
    }

    /* renamed from: access$toPx-0680j_4$jd  reason: not valid java name */
    static /* synthetic */ float m4369access$toPx0680j_4$jd(androidx.compose.ui.graphics.drawscope.DrawScope r0, float r1) {
            float r0 = super.mo373toPx0680j_4(r1)
            return r0
    }

    static /* synthetic */ androidx.compose.ui.geometry.Rect access$toRect$jd(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.unit.DpRect r1) {
            androidx.compose.ui.geometry.Rect r0 = super.toRect(r1)
            return r0
    }

    /* renamed from: access$toSize-XkaWNTQ$jd  reason: not valid java name */
    static /* synthetic */ long m4370access$toSizeXkaWNTQ$jd(androidx.compose.ui.graphics.drawscope.DrawScope r0, long r1) {
            long r0 = super.mo374toSizeXkaWNTQ(r1)
            return r0
    }

    /* renamed from: access$toSp-0xMU5do$jd  reason: not valid java name */
    static /* synthetic */ long m4371access$toSp0xMU5do$jd(androidx.compose.ui.graphics.drawscope.DrawScope r0, float r1) {
            long r0 = super.mo375toSp0xMU5do(r1)
            return r0
    }

    /* renamed from: access$toSp-kPz2Gy4$jd  reason: not valid java name */
    static /* synthetic */ long m4372access$toSpkPz2Gy4$jd(androidx.compose.ui.graphics.drawscope.DrawScope r0, float r1) {
            long r0 = super.mo376toSpkPz2Gy4(r1)
            return r0
    }

    /* renamed from: access$toSp-kPz2Gy4$jd  reason: not valid java name */
    static /* synthetic */ long m4373access$toSpkPz2Gy4$jd(androidx.compose.ui.graphics.drawscope.DrawScope r0, int r1) {
            long r0 = super.mo377toSpkPz2Gy4(r1)
            return r0
    }

    /* renamed from: drawArc-illE91I$default  reason: not valid java name */
    static /* synthetic */ void m4374drawArcillE91I$default(androidx.compose.ui.graphics.drawscope.DrawScope r16, androidx.compose.ui.graphics.Brush r17, float r18, float r19, boolean r20, long r21, long r23, float r25, androidx.compose.ui.graphics.drawscope.DrawStyle r26, androidx.compose.ui.graphics.ColorFilter r27, int r28, int r29, java.lang.Object r30) {
            r0 = r29
            if (r30 != 0) goto L61
            r1 = r0 & 16
            if (r1 == 0) goto L10
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
            r8 = r1
            goto L12
        L10:
            r8 = r21
        L12:
            r1 = r0 & 32
            if (r1 == 0) goto L22
            long r1 = r16.mo4396getSizeNHjbRc()
            r3 = r16
            long r1 = r3.m4393offsetSizePENXr5M(r1, r8)
            r10 = r1
            goto L26
        L22:
            r3 = r16
            r10 = r23
        L26:
            r1 = r0 & 64
            if (r1 == 0) goto L2e
            r1 = 1065353216(0x3f800000, float:1.0)
            r12 = r1
            goto L30
        L2e:
            r12 = r25
        L30:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L3a
            androidx.compose.ui.graphics.drawscope.Fill r1 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            androidx.compose.ui.graphics.drawscope.DrawStyle r1 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r1
            r13 = r1
            goto L3c
        L3a:
            r13 = r26
        L3c:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L43
            r1 = 0
            r14 = r1
            goto L45
        L43:
            r14 = r27
        L45:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L51
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            r15 = r0
            goto L53
        L51:
            r15 = r28
        L53:
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r3.mo4293drawArcillE91I(r4, r5, r6, r7, r8, r10, r12, r13, r14, r15)
            return
        L61:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: drawArc-illE91I"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: drawArc-yD3GUKo$default  reason: not valid java name */
    static /* synthetic */ void m4375drawArcyD3GUKo$default(androidx.compose.ui.graphics.drawscope.DrawScope r17, long r18, float r20, float r21, boolean r22, long r23, long r25, float r27, androidx.compose.ui.graphics.drawscope.DrawStyle r28, androidx.compose.ui.graphics.ColorFilter r29, int r30, int r31, java.lang.Object r32) {
            r0 = r31
            if (r32 != 0) goto L62
            r1 = r0 & 16
            if (r1 == 0) goto L10
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
            r9 = r1
            goto L12
        L10:
            r9 = r23
        L12:
            r1 = r0 & 32
            if (r1 == 0) goto L22
            long r1 = r17.mo4396getSizeNHjbRc()
            r3 = r17
            long r1 = r3.m4393offsetSizePENXr5M(r1, r9)
            r11 = r1
            goto L26
        L22:
            r3 = r17
            r11 = r25
        L26:
            r1 = r0 & 64
            if (r1 == 0) goto L2e
            r1 = 1065353216(0x3f800000, float:1.0)
            r13 = r1
            goto L30
        L2e:
            r13 = r27
        L30:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L3a
            androidx.compose.ui.graphics.drawscope.Fill r1 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            androidx.compose.ui.graphics.drawscope.DrawStyle r1 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r1
            r14 = r1
            goto L3c
        L3a:
            r14 = r28
        L3c:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L43
            r1 = 0
            r15 = r1
            goto L45
        L43:
            r15 = r29
        L45:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L52
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            r16 = r0
            goto L54
        L52:
            r16 = r30
        L54:
            r3 = r17
            r4 = r18
            r6 = r20
            r7 = r21
            r8 = r22
            r3.mo4294drawArcyD3GUKo(r4, r6, r7, r8, r9, r11, r13, r14, r15, r16)
            return
        L62:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: drawArc-yD3GUKo"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: drawCircle-V9BoPsw$default  reason: not valid java name */
    static /* synthetic */ void m4376drawCircleV9BoPsw$default(androidx.compose.ui.graphics.drawscope.DrawScope r7, androidx.compose.ui.graphics.Brush r8, float r9, long r10, float r12, androidx.compose.ui.graphics.drawscope.DrawStyle r13, androidx.compose.ui.graphics.ColorFilter r14, int r15, int r16, java.lang.Object r17) {
            if (r17 != 0) goto L50
            r0 = r16 & 2
            if (r0 == 0) goto L12
            long r0 = r7.mo4396getSizeNHjbRc()
            float r0 = androidx.compose.ui.geometry.Size.m3667getMinDimensionimpl(r0)
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            goto L13
        L12:
            r0 = r9
        L13:
            r1 = r16 & 4
            if (r1 == 0) goto L1c
            long r1 = r7.mo4395getCenterF1C5BW0()
            goto L1d
        L1c:
            r1 = r10
        L1d:
            r3 = r16 & 8
            if (r3 == 0) goto L24
            r3 = 1065353216(0x3f800000, float:1.0)
            goto L25
        L24:
            r3 = r12
        L25:
            r4 = r16 & 16
            if (r4 == 0) goto L2e
            androidx.compose.ui.graphics.drawscope.Fill r4 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            androidx.compose.ui.graphics.drawscope.DrawStyle r4 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r4
            goto L2f
        L2e:
            r4 = r13
        L2f:
            r5 = r16 & 32
            if (r5 == 0) goto L35
            r5 = 0
            goto L36
        L35:
            r5 = r14
        L36:
            r6 = r16 & 64
            if (r6 == 0) goto L41
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r6 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r6 = r6.m4398getDefaultBlendMode0nO6VwU()
            goto L42
        L41:
            r6 = r15
        L42:
            r9 = r7
            r10 = r8
            r11 = r0
            r12 = r1
            r14 = r3
            r15 = r4
            r16 = r5
            r17 = r6
            r9.mo4295drawCircleV9BoPsw(r10, r11, r12, r14, r15, r16, r17)
            return
        L50:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: drawCircle-V9BoPsw"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: drawCircle-VaOC9Bg$default  reason: not valid java name */
    static /* synthetic */ void m4377drawCircleVaOC9Bg$default(androidx.compose.ui.graphics.drawscope.DrawScope r11, long r12, float r14, long r15, float r17, androidx.compose.ui.graphics.drawscope.DrawStyle r18, androidx.compose.ui.graphics.ColorFilter r19, int r20, int r21, java.lang.Object r22) {
            if (r22 != 0) goto L52
            r0 = r21 & 2
            if (r0 == 0) goto L13
            long r0 = r11.mo4396getSizeNHjbRc()
            float r0 = androidx.compose.ui.geometry.Size.m3667getMinDimensionimpl(r0)
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            r4 = r0
            goto L14
        L13:
            r4 = r14
        L14:
            r0 = r21 & 4
            if (r0 == 0) goto L1e
            long r0 = r11.mo4395getCenterF1C5BW0()
            r5 = r0
            goto L1f
        L1e:
            r5 = r15
        L1f:
            r0 = r21 & 8
            if (r0 == 0) goto L27
            r0 = 1065353216(0x3f800000, float:1.0)
            r7 = r0
            goto L29
        L27:
            r7 = r17
        L29:
            r0 = r21 & 16
            if (r0 == 0) goto L33
            androidx.compose.ui.graphics.drawscope.Fill r0 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r0
            r8 = r0
            goto L35
        L33:
            r8 = r18
        L35:
            r0 = r21 & 32
            if (r0 == 0) goto L3c
            r0 = 0
            r9 = r0
            goto L3e
        L3c:
            r9 = r19
        L3e:
            r0 = r21 & 64
            if (r0 == 0) goto L4a
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            r10 = r0
            goto L4c
        L4a:
            r10 = r20
        L4c:
            r1 = r11
            r2 = r12
            r1.mo4296drawCircleVaOC9Bg(r2, r4, r5, r7, r8, r9, r10)
            return
        L52:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: drawCircle-VaOC9Bg"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: drawImage-9jGpkUE$default  reason: not valid java name */
    static /* synthetic */ void m4378drawImage9jGpkUE$default(androidx.compose.ui.graphics.drawscope.DrawScope r12, androidx.compose.ui.graphics.ImageBitmap r13, long r14, long r16, long r18, long r20, float r22, androidx.compose.ui.graphics.drawscope.DrawStyle r23, androidx.compose.ui.graphics.ColorFilter r24, int r25, int r26, java.lang.Object r27) {
            r0 = r26
            if (r27 != 0) goto L77
            r1 = r0 & 2
            if (r1 == 0) goto Lf
            androidx.compose.ui.unit.IntOffset$Companion r1 = androidx.compose.ui.unit.IntOffset.Companion
            long r1 = r1.m6437getZeronOccac()
            goto L10
        Lf:
            r1 = r14
        L10:
            r3 = r0 & 4
            if (r3 == 0) goto L21
            int r3 = r13.getWidth()
            int r4 = r13.getHeight()
            long r3 = androidx.compose.ui.unit.IntSizeKt.IntSize(r3, r4)
            goto L23
        L21:
            r3 = r16
        L23:
            r5 = r0 & 8
            if (r5 == 0) goto L2e
            androidx.compose.ui.unit.IntOffset$Companion r5 = androidx.compose.ui.unit.IntOffset.Companion
            long r5 = r5.m6437getZeronOccac()
            goto L30
        L2e:
            r5 = r18
        L30:
            r7 = r0 & 16
            if (r7 == 0) goto L36
            r7 = r3
            goto L38
        L36:
            r7 = r20
        L38:
            r9 = r0 & 32
            if (r9 == 0) goto L3f
            r9 = 1065353216(0x3f800000, float:1.0)
            goto L41
        L3f:
            r9 = r22
        L41:
            r10 = r0 & 64
            if (r10 == 0) goto L4a
            androidx.compose.ui.graphics.drawscope.Fill r10 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            androidx.compose.ui.graphics.drawscope.DrawStyle r10 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r10
            goto L4c
        L4a:
            r10 = r23
        L4c:
            r11 = r0 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L52
            r11 = 0
            goto L54
        L52:
            r11 = r24
        L54:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L5f
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            goto L61
        L5f:
            r0 = r25
        L61:
            r14 = r12
            r15 = r13
            r16 = r1
            r18 = r3
            r20 = r5
            r22 = r7
            r24 = r9
            r25 = r10
            r26 = r11
            r27 = r0
            r14.mo4297drawImage9jGpkUE(r15, r16, r18, r20, r22, r24, r25, r26, r27)
            return
        L77:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: drawImage-9jGpkUE"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: drawImage-AZ2fEMs$default  reason: not valid java name */
    static /* synthetic */ void m4379drawImageAZ2fEMs$default(androidx.compose.ui.graphics.drawscope.DrawScope r13, androidx.compose.ui.graphics.ImageBitmap r14, long r15, long r17, long r19, long r21, float r23, androidx.compose.ui.graphics.drawscope.DrawStyle r24, androidx.compose.ui.graphics.ColorFilter r25, int r26, int r27, int r28, java.lang.Object r29) {
            r0 = r28
            if (r29 != 0) goto L87
            r1 = r0 & 2
            if (r1 == 0) goto Lf
            androidx.compose.ui.unit.IntOffset$Companion r1 = androidx.compose.ui.unit.IntOffset.Companion
            long r1 = r1.m6437getZeronOccac()
            goto L10
        Lf:
            r1 = r15
        L10:
            r3 = r0 & 4
            if (r3 == 0) goto L21
            int r3 = r14.getWidth()
            int r4 = r14.getHeight()
            long r3 = androidx.compose.ui.unit.IntSizeKt.IntSize(r3, r4)
            goto L23
        L21:
            r3 = r17
        L23:
            r5 = r0 & 8
            if (r5 == 0) goto L2e
            androidx.compose.ui.unit.IntOffset$Companion r5 = androidx.compose.ui.unit.IntOffset.Companion
            long r5 = r5.m6437getZeronOccac()
            goto L30
        L2e:
            r5 = r19
        L30:
            r7 = r0 & 16
            if (r7 == 0) goto L36
            r7 = r3
            goto L38
        L36:
            r7 = r21
        L38:
            r9 = r0 & 32
            if (r9 == 0) goto L3f
            r9 = 1065353216(0x3f800000, float:1.0)
            goto L41
        L3f:
            r9 = r23
        L41:
            r10 = r0 & 64
            if (r10 == 0) goto L4a
            androidx.compose.ui.graphics.drawscope.Fill r10 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            androidx.compose.ui.graphics.drawscope.DrawStyle r10 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r10
            goto L4c
        L4a:
            r10 = r24
        L4c:
            r11 = r0 & 128(0x80, float:1.8E-43)
            if (r11 == 0) goto L52
            r11 = 0
            goto L54
        L52:
            r11 = r25
        L54:
            r12 = r0 & 256(0x100, float:3.59E-43)
            if (r12 == 0) goto L5f
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r12 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r12 = r12.m4398getDefaultBlendMode0nO6VwU()
            goto L61
        L5f:
            r12 = r26
        L61:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L6c
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4399getDefaultFilterQualityfv9h1I()
            goto L6e
        L6c:
            r0 = r27
        L6e:
            r15 = r13
            r16 = r14
            r17 = r1
            r19 = r3
            r21 = r5
            r23 = r7
            r25 = r9
            r26 = r10
            r27 = r11
            r28 = r12
            r29 = r0
            r15.mo4298drawImageAZ2fEMs(r16, r17, r19, r21, r23, r25, r26, r27, r28, r29)
            return
        L87:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: drawImage-AZ2fEMs"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: drawImage-gbVJVH8$default  reason: not valid java name */
    static /* synthetic */ void m4380drawImagegbVJVH8$default(androidx.compose.ui.graphics.drawscope.DrawScope r6, androidx.compose.ui.graphics.ImageBitmap r7, long r8, float r10, androidx.compose.ui.graphics.drawscope.DrawStyle r11, androidx.compose.ui.graphics.ColorFilter r12, int r13, int r14, java.lang.Object r15) {
            if (r15 != 0) goto L3e
            r0 = r14 & 2
            if (r0 == 0) goto Ld
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            goto Le
        Ld:
            r0 = r8
        Le:
            r2 = r14 & 4
            if (r2 == 0) goto L15
            r2 = 1065353216(0x3f800000, float:1.0)
            goto L16
        L15:
            r2 = r10
        L16:
            r3 = r14 & 8
            if (r3 == 0) goto L1f
            androidx.compose.ui.graphics.drawscope.Fill r3 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            androidx.compose.ui.graphics.drawscope.DrawStyle r3 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r3
            goto L20
        L1f:
            r3 = r11
        L20:
            r4 = r14 & 16
            if (r4 == 0) goto L26
            r4 = 0
            goto L27
        L26:
            r4 = r12
        L27:
            r5 = r14 & 32
            if (r5 == 0) goto L32
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r5 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r5 = r5.m4398getDefaultBlendMode0nO6VwU()
            goto L33
        L32:
            r5 = r13
        L33:
            r8 = r6
            r9 = r7
            r10 = r0
            r12 = r2
            r13 = r3
            r14 = r4
            r15 = r5
            r8.mo4299drawImagegbVJVH8(r9, r10, r12, r13, r14, r15)
            return
        L3e:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: drawImage-gbVJVH8"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: drawLine-1RTmtNc$default  reason: not valid java name */
    static /* synthetic */ void m4381drawLine1RTmtNc$default(androidx.compose.ui.graphics.drawscope.DrawScope r14, androidx.compose.ui.graphics.Brush r15, long r16, long r18, float r20, int r21, androidx.compose.ui.graphics.PathEffect r22, float r23, androidx.compose.ui.graphics.ColorFilter r24, int r25, int r26, java.lang.Object r27) {
            r0 = r26
            if (r27 != 0) goto L4e
            r1 = r0 & 8
            if (r1 == 0) goto Lb
            r1 = 0
            r8 = r1
            goto Ld
        Lb:
            r8 = r20
        Ld:
            r1 = r0 & 16
            if (r1 == 0) goto L19
            androidx.compose.ui.graphics.drawscope.Stroke$Companion r1 = androidx.compose.ui.graphics.drawscope.Stroke.Companion
            int r1 = r1.m4467getDefaultCapKaPHkGw()
            r9 = r1
            goto L1b
        L19:
            r9 = r21
        L1b:
            r1 = r0 & 32
            r2 = 0
            if (r1 == 0) goto L22
            r10 = r2
            goto L24
        L22:
            r10 = r22
        L24:
            r1 = r0 & 64
            if (r1 == 0) goto L2c
            r1 = 1065353216(0x3f800000, float:1.0)
            r11 = r1
            goto L2e
        L2c:
            r11 = r23
        L2e:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L34
            r12 = r2
            goto L36
        L34:
            r12 = r24
        L36:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L42
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            r13 = r0
            goto L44
        L42:
            r13 = r25
        L44:
            r2 = r14
            r3 = r15
            r4 = r16
            r6 = r18
            r2.mo4300drawLine1RTmtNc(r3, r4, r6, r8, r9, r10, r11, r12, r13)
            return
        L4e:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: drawLine-1RTmtNc"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: drawLine-NGM6Ib0$default  reason: not valid java name */
    static /* synthetic */ void m4382drawLineNGM6Ib0$default(androidx.compose.ui.graphics.drawscope.DrawScope r15, long r16, long r18, long r20, float r22, int r23, androidx.compose.ui.graphics.PathEffect r24, float r25, androidx.compose.ui.graphics.ColorFilter r26, int r27, int r28, java.lang.Object r29) {
            r0 = r28
            if (r29 != 0) goto L4f
            r1 = r0 & 8
            if (r1 == 0) goto Lb
            r1 = 0
            r9 = r1
            goto Ld
        Lb:
            r9 = r22
        Ld:
            r1 = r0 & 16
            if (r1 == 0) goto L19
            androidx.compose.ui.graphics.drawscope.Stroke$Companion r1 = androidx.compose.ui.graphics.drawscope.Stroke.Companion
            int r1 = r1.m4467getDefaultCapKaPHkGw()
            r10 = r1
            goto L1b
        L19:
            r10 = r23
        L1b:
            r1 = r0 & 32
            r2 = 0
            if (r1 == 0) goto L22
            r11 = r2
            goto L24
        L22:
            r11 = r24
        L24:
            r1 = r0 & 64
            if (r1 == 0) goto L2c
            r1 = 1065353216(0x3f800000, float:1.0)
            r12 = r1
            goto L2e
        L2c:
            r12 = r25
        L2e:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L34
            r13 = r2
            goto L36
        L34:
            r13 = r26
        L36:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L42
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            r14 = r0
            goto L44
        L42:
            r14 = r27
        L44:
            r2 = r15
            r3 = r16
            r5 = r18
            r7 = r20
            r2.mo4301drawLineNGM6Ib0(r3, r5, r7, r9, r10, r11, r12, r13, r14)
            return
        L4f:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: drawLine-NGM6Ib0"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: drawOval-AsUm42w$default  reason: not valid java name */
    static /* synthetic */ void m4383drawOvalAsUm42w$default(androidx.compose.ui.graphics.drawscope.DrawScope r9, androidx.compose.ui.graphics.Brush r10, long r11, long r13, float r15, androidx.compose.ui.graphics.drawscope.DrawStyle r16, androidx.compose.ui.graphics.ColorFilter r17, int r18, int r19, java.lang.Object r20) {
            if (r20 != 0) goto L56
            r0 = r19 & 2
            if (r0 == 0) goto Ld
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            goto Le
        Ld:
            r0 = r11
        Le:
            r2 = r19 & 4
            if (r2 == 0) goto L1c
            long r2 = r9.mo4396getSizeNHjbRc()
            r4 = r9
            long r2 = r9.m4393offsetSizePENXr5M(r2, r0)
            goto L1e
        L1c:
            r4 = r9
            r2 = r13
        L1e:
            r5 = r19 & 8
            if (r5 == 0) goto L25
            r5 = 1065353216(0x3f800000, float:1.0)
            goto L26
        L25:
            r5 = r15
        L26:
            r6 = r19 & 16
            if (r6 == 0) goto L2f
            androidx.compose.ui.graphics.drawscope.Fill r6 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            androidx.compose.ui.graphics.drawscope.DrawStyle r6 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r6
            goto L31
        L2f:
            r6 = r16
        L31:
            r7 = r19 & 32
            if (r7 == 0) goto L37
            r7 = 0
            goto L39
        L37:
            r7 = r17
        L39:
            r8 = r19 & 64
            if (r8 == 0) goto L44
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r8 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r8 = r8.m4398getDefaultBlendMode0nO6VwU()
            goto L46
        L44:
            r8 = r18
        L46:
            r11 = r9
            r12 = r10
            r13 = r0
            r15 = r2
            r17 = r5
            r18 = r6
            r19 = r7
            r20 = r8
            r11.mo4302drawOvalAsUm42w(r12, r13, r15, r17, r18, r19, r20)
            return
        L56:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: drawOval-AsUm42w"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: drawOval-n-J9OG0$default  reason: not valid java name */
    static /* synthetic */ void m4384drawOvalnJ9OG0$default(androidx.compose.ui.graphics.drawscope.DrawScope r13, long r14, long r16, long r18, float r20, androidx.compose.ui.graphics.drawscope.DrawStyle r21, androidx.compose.ui.graphics.ColorFilter r22, int r23, int r24, java.lang.Object r25) {
            if (r25 != 0) goto L55
            r0 = r24 & 2
            if (r0 == 0) goto Le
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            r5 = r0
            goto L10
        Le:
            r5 = r16
        L10:
            r0 = r24 & 4
            if (r0 == 0) goto L1f
            long r0 = r13.mo4396getSizeNHjbRc()
            r2 = r13
            long r0 = r13.m4393offsetSizePENXr5M(r0, r5)
            r7 = r0
            goto L22
        L1f:
            r2 = r13
            r7 = r18
        L22:
            r0 = r24 & 8
            if (r0 == 0) goto L2a
            r0 = 1065353216(0x3f800000, float:1.0)
            r9 = r0
            goto L2c
        L2a:
            r9 = r20
        L2c:
            r0 = r24 & 16
            if (r0 == 0) goto L36
            androidx.compose.ui.graphics.drawscope.Fill r0 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r0
            r10 = r0
            goto L38
        L36:
            r10 = r21
        L38:
            r0 = r24 & 32
            if (r0 == 0) goto L3f
            r0 = 0
            r11 = r0
            goto L41
        L3f:
            r11 = r22
        L41:
            r0 = r24 & 64
            if (r0 == 0) goto L4d
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            r12 = r0
            goto L4f
        L4d:
            r12 = r23
        L4f:
            r2 = r13
            r3 = r14
            r2.mo4303drawOvalnJ9OG0(r3, r5, r7, r9, r10, r11, r12)
            return
        L55:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: drawOval-n-J9OG0"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: drawPath-GBMwjPU$default  reason: not valid java name */
    static /* synthetic */ void m4385drawPathGBMwjPU$default(androidx.compose.ui.graphics.drawscope.DrawScope r7, androidx.compose.ui.graphics.Path r8, androidx.compose.ui.graphics.Brush r9, float r10, androidx.compose.ui.graphics.drawscope.DrawStyle r11, androidx.compose.ui.graphics.ColorFilter r12, int r13, int r14, java.lang.Object r15) {
            if (r15 != 0) goto L2b
            r15 = r14 & 4
            if (r15 == 0) goto L8
            r10 = 1065353216(0x3f800000, float:1.0)
        L8:
            r3 = r10
            r10 = r14 & 8
            if (r10 == 0) goto L12
            androidx.compose.ui.graphics.drawscope.Fill r10 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            r11 = r10
            androidx.compose.ui.graphics.drawscope.DrawStyle r11 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r11
        L12:
            r4 = r11
            r10 = r14 & 16
            if (r10 == 0) goto L18
            r12 = 0
        L18:
            r5 = r12
            r10 = r14 & 32
            if (r10 == 0) goto L23
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r10 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r13 = r10.m4398getDefaultBlendMode0nO6VwU()
        L23:
            r6 = r13
            r0 = r7
            r1 = r8
            r2 = r9
            r0.mo4304drawPathGBMwjPU(r1, r2, r3, r4, r5, r6)
            return
        L2b:
            java.lang.UnsupportedOperationException r7 = new java.lang.UnsupportedOperationException
            java.lang.String r8 = "Super calls with default arguments not supported in this target, function: drawPath-GBMwjPU"
            r7.<init>(r8)
            throw r7
    }

    /* renamed from: drawPath-LG529CI$default  reason: not valid java name */
    static /* synthetic */ void m4386drawPathLG529CI$default(androidx.compose.ui.graphics.drawscope.DrawScope r9, androidx.compose.ui.graphics.Path r10, long r11, float r13, androidx.compose.ui.graphics.drawscope.DrawStyle r14, androidx.compose.ui.graphics.ColorFilter r15, int r16, int r17, java.lang.Object r18) {
            if (r18 != 0) goto L33
            r0 = r17 & 4
            if (r0 == 0) goto La
            r0 = 1065353216(0x3f800000, float:1.0)
            r5 = r0
            goto Lb
        La:
            r5 = r13
        Lb:
            r0 = r17 & 8
            if (r0 == 0) goto L15
            androidx.compose.ui.graphics.drawscope.Fill r0 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r0
            r6 = r0
            goto L16
        L15:
            r6 = r14
        L16:
            r0 = r17 & 16
            if (r0 == 0) goto L1d
            r0 = 0
            r7 = r0
            goto L1e
        L1d:
            r7 = r15
        L1e:
            r0 = r17 & 32
            if (r0 == 0) goto L2a
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            r8 = r0
            goto L2c
        L2a:
            r8 = r16
        L2c:
            r1 = r9
            r2 = r10
            r3 = r11
            r1.mo4305drawPathLG529CI(r2, r3, r5, r6, r7, r8)
            return
        L33:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: drawPath-LG529CI"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: drawPoints-F8ZwMP8$default  reason: not valid java name */
    static /* synthetic */ void m4387drawPointsF8ZwMP8$default(androidx.compose.ui.graphics.drawscope.DrawScope r13, java.util.List r14, int r15, long r16, float r18, int r19, androidx.compose.ui.graphics.PathEffect r20, float r21, androidx.compose.ui.graphics.ColorFilter r22, int r23, int r24, java.lang.Object r25) {
            r0 = r24
            if (r25 != 0) goto L4d
            r1 = r0 & 8
            if (r1 == 0) goto Lb
            r1 = 0
            r7 = r1
            goto Ld
        Lb:
            r7 = r18
        Ld:
            r1 = r0 & 16
            if (r1 == 0) goto L19
            androidx.compose.ui.graphics.StrokeCap$Companion r1 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r1 = r1.m4193getButtKaPHkGw()
            r8 = r1
            goto L1b
        L19:
            r8 = r19
        L1b:
            r1 = r0 & 32
            r2 = 0
            if (r1 == 0) goto L22
            r9 = r2
            goto L24
        L22:
            r9 = r20
        L24:
            r1 = r0 & 64
            if (r1 == 0) goto L2c
            r1 = 1065353216(0x3f800000, float:1.0)
            r10 = r1
            goto L2e
        L2c:
            r10 = r21
        L2e:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L34
            r11 = r2
            goto L36
        L34:
            r11 = r22
        L36:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L42
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            r12 = r0
            goto L44
        L42:
            r12 = r23
        L44:
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r2.mo4306drawPointsF8ZwMP8(r3, r4, r5, r7, r8, r9, r10, r11, r12)
            return
        L4d:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: drawPoints-F8ZwMP8"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: drawPoints-Gsft0Ws$default  reason: not valid java name */
    static /* synthetic */ void m4388drawPointsGsft0Ws$default(androidx.compose.ui.graphics.drawscope.DrawScope r12, java.util.List r13, int r14, androidx.compose.ui.graphics.Brush r15, float r16, int r17, androidx.compose.ui.graphics.PathEffect r18, float r19, androidx.compose.ui.graphics.ColorFilter r20, int r21, int r22, java.lang.Object r23) {
            r0 = r22
            if (r23 != 0) goto L4c
            r1 = r0 & 8
            if (r1 == 0) goto Lb
            r1 = 0
            r6 = r1
            goto Ld
        Lb:
            r6 = r16
        Ld:
            r1 = r0 & 16
            if (r1 == 0) goto L19
            androidx.compose.ui.graphics.StrokeCap$Companion r1 = androidx.compose.ui.graphics.StrokeCap.Companion
            int r1 = r1.m4193getButtKaPHkGw()
            r7 = r1
            goto L1b
        L19:
            r7 = r17
        L1b:
            r1 = r0 & 32
            r2 = 0
            if (r1 == 0) goto L22
            r8 = r2
            goto L24
        L22:
            r8 = r18
        L24:
            r1 = r0 & 64
            if (r1 == 0) goto L2c
            r1 = 1065353216(0x3f800000, float:1.0)
            r9 = r1
            goto L2e
        L2c:
            r9 = r19
        L2e:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L34
            r10 = r2
            goto L36
        L34:
            r10 = r20
        L36:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L42
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            r11 = r0
            goto L44
        L42:
            r11 = r21
        L44:
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r2.mo4307drawPointsGsft0Ws(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        L4c:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: drawPoints-Gsft0Ws"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: drawRect-AsUm42w$default  reason: not valid java name */
    static /* synthetic */ void m4389drawRectAsUm42w$default(androidx.compose.ui.graphics.drawscope.DrawScope r9, androidx.compose.ui.graphics.Brush r10, long r11, long r13, float r15, androidx.compose.ui.graphics.drawscope.DrawStyle r16, androidx.compose.ui.graphics.ColorFilter r17, int r18, int r19, java.lang.Object r20) {
            if (r20 != 0) goto L56
            r0 = r19 & 2
            if (r0 == 0) goto Ld
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            goto Le
        Ld:
            r0 = r11
        Le:
            r2 = r19 & 4
            if (r2 == 0) goto L1c
            long r2 = r9.mo4396getSizeNHjbRc()
            r4 = r9
            long r2 = r9.m4393offsetSizePENXr5M(r2, r0)
            goto L1e
        L1c:
            r4 = r9
            r2 = r13
        L1e:
            r5 = r19 & 8
            if (r5 == 0) goto L25
            r5 = 1065353216(0x3f800000, float:1.0)
            goto L26
        L25:
            r5 = r15
        L26:
            r6 = r19 & 16
            if (r6 == 0) goto L2f
            androidx.compose.ui.graphics.drawscope.Fill r6 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            androidx.compose.ui.graphics.drawscope.DrawStyle r6 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r6
            goto L31
        L2f:
            r6 = r16
        L31:
            r7 = r19 & 32
            if (r7 == 0) goto L37
            r7 = 0
            goto L39
        L37:
            r7 = r17
        L39:
            r8 = r19 & 64
            if (r8 == 0) goto L44
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r8 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r8 = r8.m4398getDefaultBlendMode0nO6VwU()
            goto L46
        L44:
            r8 = r18
        L46:
            r11 = r9
            r12 = r10
            r13 = r0
            r15 = r2
            r17 = r5
            r18 = r6
            r19 = r7
            r20 = r8
            r11.mo4308drawRectAsUm42w(r12, r13, r15, r17, r18, r19, r20)
            return
        L56:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: drawRect-AsUm42w"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: drawRect-n-J9OG0$default  reason: not valid java name */
    static /* synthetic */ void m4390drawRectnJ9OG0$default(androidx.compose.ui.graphics.drawscope.DrawScope r13, long r14, long r16, long r18, float r20, androidx.compose.ui.graphics.drawscope.DrawStyle r21, androidx.compose.ui.graphics.ColorFilter r22, int r23, int r24, java.lang.Object r25) {
            if (r25 != 0) goto L55
            r0 = r24 & 2
            if (r0 == 0) goto Le
            androidx.compose.ui.geometry.Offset$Companion r0 = androidx.compose.ui.geometry.Offset.Companion
            long r0 = r0.m3615getZeroF1C5BW0()
            r5 = r0
            goto L10
        Le:
            r5 = r16
        L10:
            r0 = r24 & 4
            if (r0 == 0) goto L1f
            long r0 = r13.mo4396getSizeNHjbRc()
            r2 = r13
            long r0 = r13.m4393offsetSizePENXr5M(r0, r5)
            r7 = r0
            goto L22
        L1f:
            r2 = r13
            r7 = r18
        L22:
            r0 = r24 & 8
            if (r0 == 0) goto L2a
            r0 = 1065353216(0x3f800000, float:1.0)
            r9 = r0
            goto L2c
        L2a:
            r9 = r20
        L2c:
            r0 = r24 & 16
            if (r0 == 0) goto L36
            androidx.compose.ui.graphics.drawscope.Fill r0 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            androidx.compose.ui.graphics.drawscope.DrawStyle r0 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r0
            r10 = r0
            goto L38
        L36:
            r10 = r21
        L38:
            r0 = r24 & 32
            if (r0 == 0) goto L3f
            r0 = 0
            r11 = r0
            goto L41
        L3f:
            r11 = r22
        L41:
            r0 = r24 & 64
            if (r0 == 0) goto L4d
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            r12 = r0
            goto L4f
        L4d:
            r12 = r23
        L4f:
            r2 = r13
            r3 = r14
            r2.mo4309drawRectnJ9OG0(r3, r5, r7, r9, r10, r11, r12)
            return
        L55:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: drawRect-n-J9OG0"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: drawRoundRect-ZuiqVtQ$default  reason: not valid java name */
    static /* synthetic */ void m4391drawRoundRectZuiqVtQ$default(androidx.compose.ui.graphics.drawscope.DrawScope r11, androidx.compose.ui.graphics.Brush r12, long r13, long r15, long r17, float r19, androidx.compose.ui.graphics.drawscope.DrawStyle r20, androidx.compose.ui.graphics.ColorFilter r21, int r22, int r23, java.lang.Object r24) {
            r0 = r23
            if (r24 != 0) goto L69
            r1 = r0 & 2
            if (r1 == 0) goto Lf
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
            goto L10
        Lf:
            r1 = r13
        L10:
            r3 = r0 & 4
            if (r3 == 0) goto L1e
            long r3 = r11.mo4396getSizeNHjbRc()
            r5 = r11
            long r3 = r11.m4393offsetSizePENXr5M(r3, r1)
            goto L20
        L1e:
            r5 = r11
            r3 = r15
        L20:
            r6 = r0 & 8
            if (r6 == 0) goto L2b
            androidx.compose.ui.geometry.CornerRadius$Companion r6 = androidx.compose.ui.geometry.CornerRadius.Companion
            long r6 = r6.m3584getZerokKHJgLs()
            goto L2d
        L2b:
            r6 = r17
        L2d:
            r8 = r0 & 16
            if (r8 == 0) goto L34
            r8 = 1065353216(0x3f800000, float:1.0)
            goto L36
        L34:
            r8 = r19
        L36:
            r9 = r0 & 32
            if (r9 == 0) goto L3f
            androidx.compose.ui.graphics.drawscope.Fill r9 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            androidx.compose.ui.graphics.drawscope.DrawStyle r9 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r9
            goto L41
        L3f:
            r9 = r20
        L41:
            r10 = r0 & 64
            if (r10 == 0) goto L47
            r10 = 0
            goto L49
        L47:
            r10 = r21
        L49:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L54
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            goto L56
        L54:
            r0 = r22
        L56:
            r13 = r11
            r14 = r12
            r15 = r1
            r17 = r3
            r19 = r6
            r21 = r8
            r22 = r9
            r23 = r10
            r24 = r0
            r13.mo4310drawRoundRectZuiqVtQ(r14, r15, r17, r19, r21, r22, r23, r24)
            return
        L69:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: drawRoundRect-ZuiqVtQ"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: drawRoundRect-u-Aw5IA$default  reason: not valid java name */
    static /* synthetic */ void m4392drawRoundRectuAw5IA$default(androidx.compose.ui.graphics.drawscope.DrawScope r16, long r17, long r19, long r21, long r23, androidx.compose.ui.graphics.drawscope.DrawStyle r25, float r26, androidx.compose.ui.graphics.ColorFilter r27, int r28, int r29, java.lang.Object r30) {
            r0 = r29
            if (r30 != 0) goto L69
            r1 = r0 & 2
            if (r1 == 0) goto L10
            androidx.compose.ui.geometry.Offset$Companion r1 = androidx.compose.ui.geometry.Offset.Companion
            long r1 = r1.m3615getZeroF1C5BW0()
            r6 = r1
            goto L12
        L10:
            r6 = r19
        L12:
            r1 = r0 & 4
            if (r1 == 0) goto L22
            long r1 = r16.mo4396getSizeNHjbRc()
            r3 = r16
            long r1 = r3.m4393offsetSizePENXr5M(r1, r6)
            r8 = r1
            goto L26
        L22:
            r3 = r16
            r8 = r21
        L26:
            r1 = r0 & 8
            if (r1 == 0) goto L32
            androidx.compose.ui.geometry.CornerRadius$Companion r1 = androidx.compose.ui.geometry.CornerRadius.Companion
            long r1 = r1.m3584getZerokKHJgLs()
            r10 = r1
            goto L34
        L32:
            r10 = r23
        L34:
            r1 = r0 & 16
            if (r1 == 0) goto L3e
            androidx.compose.ui.graphics.drawscope.Fill r1 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            androidx.compose.ui.graphics.drawscope.DrawStyle r1 = (androidx.compose.ui.graphics.drawscope.DrawStyle) r1
            r12 = r1
            goto L40
        L3e:
            r12 = r25
        L40:
            r1 = r0 & 32
            if (r1 == 0) goto L48
            r1 = 1065353216(0x3f800000, float:1.0)
            r13 = r1
            goto L4a
        L48:
            r13 = r26
        L4a:
            r1 = r0 & 64
            if (r1 == 0) goto L51
            r1 = 0
            r14 = r1
            goto L53
        L51:
            r14 = r27
        L53:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L5f
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4398getDefaultBlendMode0nO6VwU()
            r15 = r0
            goto L61
        L5f:
            r15 = r28
        L61:
            r3 = r16
            r4 = r17
            r3.mo4311drawRoundRectuAw5IA(r4, r6, r8, r10, r12, r13, r14, r15)
            return
        L69:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: drawRoundRect-u-Aw5IA"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: offsetSize-PENXr5M  reason: not valid java name */
    private default long m4393offsetSizePENXr5M(long r3, long r5) {
            r2 = this;
            float r0 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r3)
            float r1 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r5)
            float r0 = r0 - r1
            float r3 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r3)
            float r4 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r5)
            float r3 = r3 - r4
            long r3 = androidx.compose.ui.geometry.SizeKt.Size(r0, r3)
            return r3
    }

    /* renamed from: record-JVtK1S4$default  reason: not valid java name */
    static /* synthetic */ void m4394recordJVtK1S4$default(androidx.compose.ui.graphics.drawscope.DrawScope r0, androidx.compose.ui.graphics.layer.GraphicsLayer r1, long r2, kotlin.jvm.functions.Function1 r4, int r5, java.lang.Object r6) {
            if (r6 != 0) goto L12
            r5 = r5 & 1
            if (r5 == 0) goto Le
            long r2 = r0.mo4396getSizeNHjbRc()
            long r2 = androidx.compose.ui.unit.IntSizeKt.m6480toIntSizeuvyYCjk(r2)
        Le:
            r0.mo4397recordJVtK1S4(r1, r2, r4)
            return
        L12:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: record-JVtK1S4"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: drawArc-illE91I */
    void mo4293drawArcillE91I(androidx.compose.ui.graphics.Brush r1, float r2, float r3, boolean r4, long r5, long r7, float r9, androidx.compose.ui.graphics.drawscope.DrawStyle r10, androidx.compose.ui.graphics.ColorFilter r11, int r12);

    /* renamed from: drawArc-yD3GUKo */
    void mo4294drawArcyD3GUKo(long r1, float r3, float r4, boolean r5, long r6, long r8, float r10, androidx.compose.ui.graphics.drawscope.DrawStyle r11, androidx.compose.ui.graphics.ColorFilter r12, int r13);

    /* renamed from: drawCircle-V9BoPsw */
    void mo4295drawCircleV9BoPsw(androidx.compose.ui.graphics.Brush r1, float r2, long r3, float r5, androidx.compose.ui.graphics.drawscope.DrawStyle r6, androidx.compose.ui.graphics.ColorFilter r7, int r8);

    /* renamed from: drawCircle-VaOC9Bg */
    void mo4296drawCircleVaOC9Bg(long r1, float r3, long r4, float r6, androidx.compose.ui.graphics.drawscope.DrawStyle r7, androidx.compose.ui.graphics.ColorFilter r8, int r9);

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Prefer usage of drawImage that consumes an optional FilterQuality parameter", replaceWith = @kotlin.ReplaceWith(expression = "drawImage(image, srcOffset, srcSize, dstOffset, dstSize, alpha, style, colorFilter, blendMode, FilterQuality.Low)", imports = {"androidx.compose.ui.graphics.drawscope", "androidx.compose.ui.graphics.FilterQuality"}))
    /* renamed from: drawImage-9jGpkUE */
    /* synthetic */ void mo4297drawImage9jGpkUE(androidx.compose.ui.graphics.ImageBitmap r1, long r2, long r4, long r6, long r8, float r10, androidx.compose.ui.graphics.drawscope.DrawStyle r11, androidx.compose.ui.graphics.ColorFilter r12, int r13);

    /* renamed from: drawImage-AZ2fEMs */
    default void mo4298drawImageAZ2fEMs(androidx.compose.ui.graphics.ImageBitmap r18, long r19, long r21, long r23, long r25, float r27, androidx.compose.ui.graphics.drawscope.DrawStyle r28, androidx.compose.ui.graphics.ColorFilter r29, int r30, int r31) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r4 = r21
            r6 = r23
            r8 = r25
            r10 = r27
            r11 = r28
            r12 = r29
            r13 = r30
            r15 = 512(0x200, float:7.17E-43)
            r16 = 0
            r14 = 0
            m4379drawImageAZ2fEMs$default(r0, r1, r2, r4, r6, r8, r10, r11, r12, r13, r14, r15, r16)
            return
    }

    /* renamed from: drawImage-gbVJVH8 */
    void mo4299drawImagegbVJVH8(androidx.compose.ui.graphics.ImageBitmap r1, long r2, float r4, androidx.compose.ui.graphics.drawscope.DrawStyle r5, androidx.compose.ui.graphics.ColorFilter r6, int r7);

    /* renamed from: drawLine-1RTmtNc */
    void mo4300drawLine1RTmtNc(androidx.compose.ui.graphics.Brush r1, long r2, long r4, float r6, int r7, androidx.compose.ui.graphics.PathEffect r8, float r9, androidx.compose.ui.graphics.ColorFilter r10, int r11);

    /* renamed from: drawLine-NGM6Ib0 */
    void mo4301drawLineNGM6Ib0(long r1, long r3, long r5, float r7, int r8, androidx.compose.ui.graphics.PathEffect r9, float r10, androidx.compose.ui.graphics.ColorFilter r11, int r12);

    /* renamed from: drawOval-AsUm42w */
    void mo4302drawOvalAsUm42w(androidx.compose.ui.graphics.Brush r1, long r2, long r4, float r6, androidx.compose.ui.graphics.drawscope.DrawStyle r7, androidx.compose.ui.graphics.ColorFilter r8, int r9);

    /* renamed from: drawOval-n-J9OG0 */
    void mo4303drawOvalnJ9OG0(long r1, long r3, long r5, float r7, androidx.compose.ui.graphics.drawscope.DrawStyle r8, androidx.compose.ui.graphics.ColorFilter r9, int r10);

    /* renamed from: drawPath-GBMwjPU */
    void mo4304drawPathGBMwjPU(androidx.compose.ui.graphics.Path r1, androidx.compose.ui.graphics.Brush r2, float r3, androidx.compose.ui.graphics.drawscope.DrawStyle r4, androidx.compose.ui.graphics.ColorFilter r5, int r6);

    /* renamed from: drawPath-LG529CI */
    void mo4305drawPathLG529CI(androidx.compose.ui.graphics.Path r1, long r2, float r4, androidx.compose.ui.graphics.drawscope.DrawStyle r5, androidx.compose.ui.graphics.ColorFilter r6, int r7);

    /* renamed from: drawPoints-F8ZwMP8 */
    void mo4306drawPointsF8ZwMP8(java.util.List<androidx.compose.ui.geometry.Offset> r1, int r2, long r3, float r5, int r6, androidx.compose.ui.graphics.PathEffect r7, float r8, androidx.compose.ui.graphics.ColorFilter r9, int r10);

    /* renamed from: drawPoints-Gsft0Ws */
    void mo4307drawPointsGsft0Ws(java.util.List<androidx.compose.ui.geometry.Offset> r1, int r2, androidx.compose.ui.graphics.Brush r3, float r4, int r5, androidx.compose.ui.graphics.PathEffect r6, float r7, androidx.compose.ui.graphics.ColorFilter r8, int r9);

    /* renamed from: drawRect-AsUm42w */
    void mo4308drawRectAsUm42w(androidx.compose.ui.graphics.Brush r1, long r2, long r4, float r6, androidx.compose.ui.graphics.drawscope.DrawStyle r7, androidx.compose.ui.graphics.ColorFilter r8, int r9);

    /* renamed from: drawRect-n-J9OG0 */
    void mo4309drawRectnJ9OG0(long r1, long r3, long r5, float r7, androidx.compose.ui.graphics.drawscope.DrawStyle r8, androidx.compose.ui.graphics.ColorFilter r9, int r10);

    /* renamed from: drawRoundRect-ZuiqVtQ */
    void mo4310drawRoundRectZuiqVtQ(androidx.compose.ui.graphics.Brush r1, long r2, long r4, long r6, float r8, androidx.compose.ui.graphics.drawscope.DrawStyle r9, androidx.compose.ui.graphics.ColorFilter r10, int r11);

    /* renamed from: drawRoundRect-u-Aw5IA */
    void mo4311drawRoundRectuAw5IA(long r1, long r3, long r5, long r7, androidx.compose.ui.graphics.drawscope.DrawStyle r9, float r10, androidx.compose.ui.graphics.ColorFilter r11, int r12);

    /* renamed from: getCenter-F1C5BW0  reason: not valid java name */
    default long mo4395getCenterF1C5BW0() {
            r2 = this;
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r2.getDrawContext()
            long r0 = r0.mo4317getSizeNHjbRc()
            long r0 = androidx.compose.ui.geometry.SizeKt.m3678getCenteruvyYCjk(r0)
            return r0
    }

    androidx.compose.ui.graphics.drawscope.DrawContext getDrawContext();

    androidx.compose.ui.unit.LayoutDirection getLayoutDirection();

    /* renamed from: getSize-NH-jbRc  reason: not valid java name */
    default long mo4396getSizeNHjbRc() {
            r2 = this;
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r2.getDrawContext()
            long r0 = r0.mo4317getSizeNHjbRc()
            return r0
    }

    /* renamed from: record-JVtK1S4  reason: not valid java name */
    default void mo4397recordJVtK1S4(androidx.compose.ui.graphics.layer.GraphicsLayer r7, long r8, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r10) {
            r6 = this;
            r1 = r6
            androidx.compose.ui.unit.Density r1 = (androidx.compose.ui.unit.Density) r1
            androidx.compose.ui.unit.LayoutDirection r2 = r6.getLayoutDirection()
            androidx.compose.ui.graphics.drawscope.DrawScope$record$1 r0 = new androidx.compose.ui.graphics.drawscope.DrawScope$record$1
            r0.<init>(r6, r10)
            r5 = r0
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            r0 = r7
            r3 = r8
            r0.m4490recordmLhObY(r1, r2, r3, r5)
            return
    }
}
