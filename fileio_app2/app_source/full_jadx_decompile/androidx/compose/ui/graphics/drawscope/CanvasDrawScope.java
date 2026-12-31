package androidx.compose.ui.graphics.drawscope;
/* compiled from: CanvasDrawScope.kt */
@kotlin.Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0002\u0092\u0001B\u0005¢\u0006\u0002\u0010\u0002JJ\u0010\u0019\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0001\u0010\u001e\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$H\u0002ø\u0001\u0000¢\u0006\u0004\b%\u0010&JH\u0010\u0019\u001a\u00020\u00112\u0006\u0010'\u001a\u00020(2\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0001\u0010\u001e\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$H\u0002ø\u0001\u0000¢\u0006\u0004\b)\u0010*Jl\u0010+\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u0001032\b\b\u0001\u0010\u001e\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$H\u0002ø\u0001\u0000¢\u0006\u0004\b4\u00105Jj\u0010+\u001a\u00020\u00112\u0006\u0010'\u001a\u00020(2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u0001032\b\b\u0001\u0010\u001e\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020$H\u0002ø\u0001\u0000¢\u0006\u0004\b6\u00107JL\u00108\u001a\u0002092\u0006\u0010\u0003\u001a\u00020:2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0017\u0010?\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u0002090@¢\u0006\u0002\bAH\u0086\bø\u0001\u0000¢\u0006\u0004\bB\u0010CJf\u0010D\u001a\u0002092\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010E\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\u00042\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010=\u001a\u00020>2\b\b\u0001\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0004\bK\u0010LJf\u0010D\u001a\u0002092\u0006\u0010'\u001a\u00020(2\u0006\u0010E\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\u00042\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010=\u001a\u00020>2\b\b\u0001\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0004\bM\u0010NJN\u0010O\u001a\u0002092\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010P\u001a\u00020\u00042\u0006\u0010Q\u001a\u00020J2\b\b\u0001\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0004\bR\u0010SJN\u0010O\u001a\u0002092\u0006\u0010'\u001a\u00020(2\u0006\u0010P\u001a\u00020\u00042\u0006\u0010Q\u001a\u00020J2\b\b\u0001\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0004\bT\u0010UJF\u0010V\u001a\u0002092\u0006\u0010W\u001a\u00020X2\u0006\u0010I\u001a\u00020J2\b\b\u0001\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0004\bY\u0010ZJ^\u0010V\u001a\u0002092\u0006\u0010W\u001a\u00020X2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u00020\\2\u0006\u0010`\u001a\u00020^2\b\b\u0001\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0017ø\u0001\u0000¢\u0006\u0004\ba\u0010bJf\u0010V\u001a\u0002092\u0006\u0010W\u001a\u00020X2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u00020\\2\u0006\u0010`\u001a\u00020^2\b\b\u0001\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016ø\u0001\u0000¢\u0006\u0004\bc\u0010dJ`\u0010e\u001a\u0002092\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010f\u001a\u00020J2\u0006\u0010g\u001a\u00020J2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010.\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u0001032\b\b\u0001\u0010\u001e\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0004\bh\u0010iJ`\u0010e\u001a\u0002092\u0006\u0010'\u001a\u00020(2\u0006\u0010f\u001a\u00020J2\u0006\u0010g\u001a\u00020J2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010.\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u0001032\b\b\u0001\u0010\u001e\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0004\bj\u0010kJN\u0010l\u001a\u0002092\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010I\u001a\u00020J2\u0006\u0010=\u001a\u00020>2\b\b\u0001\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0004\bm\u0010nJN\u0010l\u001a\u0002092\u0006\u0010'\u001a\u00020(2\u0006\u0010I\u001a\u00020J2\u0006\u0010=\u001a\u00020>2\b\b\u0001\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0004\bo\u0010pJF\u0010q\u001a\u0002092\u0006\u0010r\u001a\u00020s2\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0001\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0004\bt\u0010uJF\u0010q\u001a\u0002092\u0006\u0010r\u001a\u00020s2\u0006\u0010'\u001a\u00020(2\b\b\u0001\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0004\bv\u0010wJf\u0010x\u001a\u0002092\f\u0010y\u001a\b\u0012\u0004\u0012\u00020J0z2\u0006\u0010{\u001a\u00020|2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010.\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u0001032\b\b\u0001\u0010\u001e\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0004\b}\u0010~Jg\u0010x\u001a\u0002092\f\u0010y\u001a\b\u0012\u0004\u0012\u00020J0z2\u0006\u0010{\u001a\u00020|2\u0006\u0010'\u001a\u00020(2\u0006\u0010,\u001a\u00020\u00042\u0006\u0010.\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u0001032\b\b\u0001\u0010\u001e\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0005\b\u007f\u0010\u0080\u0001JP\u0010\u0081\u0001\u001a\u0002092\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010I\u001a\u00020J2\u0006\u0010=\u001a\u00020>2\b\b\u0001\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0005\b\u0082\u0001\u0010nJP\u0010\u0081\u0001\u001a\u0002092\u0006\u0010'\u001a\u00020(2\u0006\u0010I\u001a\u00020J2\u0006\u0010=\u001a\u00020>2\b\b\u0001\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0005\b\u0083\u0001\u0010pJ[\u0010\u0084\u0001\u001a\u0002092\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010I\u001a\u00020J2\u0006\u0010=\u001a\u00020>2\b\u0010\u0085\u0001\u001a\u00030\u0086\u00012\b\b\u0001\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J[\u0010\u0084\u0001\u001a\u0002092\u0006\u0010'\u001a\u00020(2\u0006\u0010I\u001a\u00020J2\u0006\u0010=\u001a\u00020>2\b\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u0006\u0010\u001c\u001a\u00020\u001d2\b\b\u0001\u0010\u001e\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0016ø\u0001\u0000¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\t\u0010\u008b\u0001\u001a\u00020\u0011H\u0002J\t\u0010\u008c\u0001\u001a\u00020\u0011H\u0002J\u0012\u0010\u008d\u0001\u001a\u00020\u00112\u0007\u0010\u008e\u0001\u001a\u00020\u001dH\u0002J!\u0010\u008f\u0001\u001a\u00020(*\u00020(2\u0006\u0010\u001e\u001a\u00020\u0004H\u0002ø\u0001\u0000¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u00020\f8\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u0002\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0006R\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0093\u0001"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "()V", "density", "", "getDensity", "()F", "drawContext", "Landroidx/compose/ui/graphics/drawscope/DrawContext;", "getDrawContext", "()Landroidx/compose/ui/graphics/drawscope/DrawContext;", "drawParams", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams;", "getDrawParams$annotations", "getDrawParams", "()Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams;", "fillPaint", "Landroidx/compose/ui/graphics/Paint;", "fontScale", "getFontScale", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "strokePaint", "configurePaint", "brush", "Landroidx/compose/ui/graphics/Brush;", "style", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "alpha", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "filterQuality", "Landroidx/compose/ui/graphics/FilterQuality;", "configurePaint-swdJneE", "(Landroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/drawscope/DrawStyle;FLandroidx/compose/ui/graphics/ColorFilter;II)Landroidx/compose/ui/graphics/Paint;", "color", "Landroidx/compose/ui/graphics/Color;", "configurePaint-2qPWKa0", "(JLandroidx/compose/ui/graphics/drawscope/DrawStyle;FLandroidx/compose/ui/graphics/ColorFilter;II)Landroidx/compose/ui/graphics/Paint;", "configureStrokePaint", "strokeWidth", "miter", "cap", "Landroidx/compose/ui/graphics/StrokeCap;", "join", "Landroidx/compose/ui/graphics/StrokeJoin;", "pathEffect", "Landroidx/compose/ui/graphics/PathEffect;", "configureStrokePaint-ho4zsrM", "(Landroidx/compose/ui/graphics/Brush;FFIILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;II)Landroidx/compose/ui/graphics/Paint;", "configureStrokePaint-Q_0CZUI", "(JFFIILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;II)Landroidx/compose/ui/graphics/Paint;", "draw", "", "Landroidx/compose/ui/unit/Density;", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "size", "Landroidx/compose/ui/geometry/Size;", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "draw-yzxVdVo", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/graphics/Canvas;JLkotlin/jvm/functions/Function1;)V", "drawArc", "startAngle", "sweepAngle", "useCenter", "", "topLeft", "Landroidx/compose/ui/geometry/Offset;", "drawArc-illE91I", "(Landroidx/compose/ui/graphics/Brush;FFZJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawArc-yD3GUKo", "(JFFZJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawCircle", "radius", "center", "drawCircle-V9BoPsw", "(Landroidx/compose/ui/graphics/Brush;FJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawCircle-VaOC9Bg", "(JFJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawImage", "image", "Landroidx/compose/ui/graphics/ImageBitmap;", "drawImage-gbVJVH8", "(Landroidx/compose/ui/graphics/ImageBitmap;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "srcOffset", "Landroidx/compose/ui/unit/IntOffset;", "srcSize", "Landroidx/compose/ui/unit/IntSize;", "dstOffset", "dstSize", "drawImage-9jGpkUE", "(Landroidx/compose/ui/graphics/ImageBitmap;JJJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawImage-AZ2fEMs", "(Landroidx/compose/ui/graphics/ImageBitmap;JJJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;II)V", "drawLine", "start", "end", "drawLine-1RTmtNc", "(Landroidx/compose/ui/graphics/Brush;JJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "drawLine-NGM6Ib0", "(JJJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "drawOval", "drawOval-AsUm42w", "(Landroidx/compose/ui/graphics/Brush;JJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawOval-n-J9OG0", "(JJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawPath", "path", "Landroidx/compose/ui/graphics/Path;", "drawPath-GBMwjPU", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawPath-LG529CI", "(Landroidx/compose/ui/graphics/Path;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawPoints", "points", "", "pointMode", "Landroidx/compose/ui/graphics/PointMode;", "drawPoints-Gsft0Ws", "(Ljava/util/List;ILandroidx/compose/ui/graphics/Brush;FILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "drawPoints-F8ZwMP8", "(Ljava/util/List;IJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "drawRect", "drawRect-AsUm42w", "drawRect-n-J9OG0", "drawRoundRect", "cornerRadius", "Landroidx/compose/ui/geometry/CornerRadius;", "drawRoundRect-ZuiqVtQ", "(Landroidx/compose/ui/graphics/Brush;JJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawRoundRect-u-Aw5IA", "(JJJJLandroidx/compose/ui/graphics/drawscope/DrawStyle;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "obtainFillPaint", "obtainStrokePaint", "selectPaint", "drawStyle", "modulate", "modulate-5vOe2sY", "(JF)J", "DrawParams", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CanvasDrawScope implements androidx.compose.ui.graphics.drawscope.DrawScope {
    private final androidx.compose.ui.graphics.drawscope.DrawContext drawContext;
    private final androidx.compose.ui.graphics.drawscope.CanvasDrawScope.DrawParams drawParams;
    private androidx.compose.ui.graphics.Paint fillPaint;
    private androidx.compose.ui.graphics.Paint strokePaint;

    /* compiled from: CanvasDrawScope.kt */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u0016\u0010\u001f\u001a\u00020\tHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b \u0010\u0018J;\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\b\u001a\u00020\tX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006+"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams;", "", "density", "Landroidx/compose/ui/unit/Density;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "size", "Landroidx/compose/ui/geometry/Size;", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/graphics/Canvas;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getCanvas", "()Landroidx/compose/ui/graphics/Canvas;", "setCanvas", "(Landroidx/compose/ui/graphics/Canvas;)V", "getDensity", "()Landroidx/compose/ui/unit/Density;", "setDensity", "(Landroidx/compose/ui/unit/Density;)V", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "setLayoutDirection", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "getSize-NH-jbRc", "()J", "setSize-uvyYCjk", "(J)V", "J", "component1", "component2", "component3", "component4", "component4-NH-jbRc", "copy", "copy-Ug5Nnss", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/graphics/Canvas;J)Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope$DrawParams;", "equals", "", "other", "hashCode", "", "toString", "", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class DrawParams {
        private androidx.compose.ui.graphics.Canvas canvas;
        private androidx.compose.ui.unit.Density density;
        private androidx.compose.ui.unit.LayoutDirection layoutDirection;
        private long size;

        private DrawParams(androidx.compose.ui.unit.Density r1, androidx.compose.ui.unit.LayoutDirection r2, androidx.compose.ui.graphics.Canvas r3, long r4) {
                r0 = this;
                r0.<init>()
                r0.density = r1
                r0.layoutDirection = r2
                r0.canvas = r3
                r0.size = r4
                return
        }

        public /* synthetic */ DrawParams(androidx.compose.ui.unit.Density r8, androidx.compose.ui.unit.LayoutDirection r9, androidx.compose.ui.graphics.Canvas r10, long r11, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
                r7 = this;
                r14 = r13 & 1
                if (r14 == 0) goto L8
                androidx.compose.ui.unit.Density r8 = androidx.compose.ui.graphics.drawscope.DrawContextKt.getDefaultDensity()
            L8:
                r1 = r8
                r8 = r13 & 2
                if (r8 == 0) goto Lf
                androidx.compose.ui.unit.LayoutDirection r9 = androidx.compose.ui.unit.LayoutDirection.Ltr
            Lf:
                r2 = r9
                r8 = r13 & 4
                if (r8 == 0) goto L1c
                androidx.compose.ui.graphics.drawscope.EmptyCanvas r8 = new androidx.compose.ui.graphics.drawscope.EmptyCanvas
                r8.<init>()
                r10 = r8
                androidx.compose.ui.graphics.Canvas r10 = (androidx.compose.ui.graphics.Canvas) r10
            L1c:
                r3 = r10
                r8 = r13 & 8
                if (r8 == 0) goto L27
                androidx.compose.ui.geometry.Size$Companion r8 = androidx.compose.ui.geometry.Size.Companion
                long r11 = r8.m3677getZeroNHjbRc()
            L27:
                r4 = r11
                r6 = 0
                r0 = r7
                r0.<init>(r1, r2, r3, r4, r6)
                return
        }

        public /* synthetic */ DrawParams(androidx.compose.ui.unit.Density r1, androidx.compose.ui.unit.LayoutDirection r2, androidx.compose.ui.graphics.Canvas r3, long r4, kotlin.jvm.internal.DefaultConstructorMarker r6) {
                r0 = this;
                r0.<init>(r1, r2, r3, r4)
                return
        }

        /* renamed from: copy-Ug5Nnss$default  reason: not valid java name */
        public static /* synthetic */ androidx.compose.ui.graphics.drawscope.CanvasDrawScope.DrawParams m4312copyUg5Nnss$default(androidx.compose.ui.graphics.drawscope.CanvasDrawScope.DrawParams r3, androidx.compose.ui.unit.Density r4, androidx.compose.ui.unit.LayoutDirection r5, androidx.compose.ui.graphics.Canvas r6, long r7, int r9, java.lang.Object r10) {
                r10 = r9 & 1
                if (r10 == 0) goto L6
                androidx.compose.ui.unit.Density r4 = r3.density
            L6:
                r10 = r9 & 2
                if (r10 == 0) goto Lc
                androidx.compose.ui.unit.LayoutDirection r5 = r3.layoutDirection
            Lc:
                r10 = r5
                r5 = r9 & 4
                if (r5 == 0) goto L13
                androidx.compose.ui.graphics.Canvas r6 = r3.canvas
            L13:
                r0 = r6
                r5 = r9 & 8
                if (r5 == 0) goto L1a
                long r7 = r3.size
            L1a:
                r1 = r7
                r5 = r3
                r6 = r4
                r7 = r10
                r8 = r0
                r9 = r1
                androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r3 = r5.m4314copyUg5Nnss(r6, r7, r8, r9)
                return r3
        }

        public final androidx.compose.ui.unit.Density component1() {
                r1 = this;
                androidx.compose.ui.unit.Density r0 = r1.density
                return r0
        }

        public final androidx.compose.ui.unit.LayoutDirection component2() {
                r1 = this;
                androidx.compose.ui.unit.LayoutDirection r0 = r1.layoutDirection
                return r0
        }

        public final androidx.compose.ui.graphics.Canvas component3() {
                r1 = this;
                androidx.compose.ui.graphics.Canvas r0 = r1.canvas
                return r0
        }

        /* renamed from: component4-NH-jbRc  reason: not valid java name */
        public final long m4313component4NHjbRc() {
                r2 = this;
                long r0 = r2.size
                return r0
        }

        /* renamed from: copy-Ug5Nnss  reason: not valid java name */
        public final androidx.compose.ui.graphics.drawscope.CanvasDrawScope.DrawParams m4314copyUg5Nnss(androidx.compose.ui.unit.Density r9, androidx.compose.ui.unit.LayoutDirection r10, androidx.compose.ui.graphics.Canvas r11, long r12) {
                r8 = this;
                androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r7 = new androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams
                r6 = 0
                r0 = r7
                r1 = r9
                r2 = r10
                r3 = r11
                r4 = r12
                r0.<init>(r1, r2, r3, r4, r6)
                return r7
        }

        public boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof androidx.compose.ui.graphics.drawscope.CanvasDrawScope.DrawParams
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r8 = (androidx.compose.ui.graphics.drawscope.CanvasDrawScope.DrawParams) r8
                androidx.compose.ui.unit.Density r1 = r7.density
                androidx.compose.ui.unit.Density r3 = r8.density
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                androidx.compose.ui.unit.LayoutDirection r1 = r7.layoutDirection
                androidx.compose.ui.unit.LayoutDirection r3 = r8.layoutDirection
                if (r1 == r3) goto L1e
                return r2
            L1e:
                androidx.compose.ui.graphics.Canvas r1 = r7.canvas
                androidx.compose.ui.graphics.Canvas r3 = r8.canvas
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L29
                return r2
            L29:
                long r3 = r7.size
                long r5 = r8.size
                boolean r8 = androidx.compose.ui.geometry.Size.m3664equalsimpl0(r3, r5)
                if (r8 != 0) goto L34
                return r2
            L34:
                return r0
        }

        public final androidx.compose.ui.graphics.Canvas getCanvas() {
                r1 = this;
                androidx.compose.ui.graphics.Canvas r0 = r1.canvas
                return r0
        }

        public final androidx.compose.ui.unit.Density getDensity() {
                r1 = this;
                androidx.compose.ui.unit.Density r0 = r1.density
                return r0
        }

        public final androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
                r1 = this;
                androidx.compose.ui.unit.LayoutDirection r0 = r1.layoutDirection
                return r0
        }

        /* renamed from: getSize-NH-jbRc  reason: not valid java name */
        public final long m4315getSizeNHjbRc() {
                r2 = this;
                long r0 = r2.size
                return r0
        }

        public int hashCode() {
                r3 = this;
                androidx.compose.ui.unit.Density r0 = r3.density
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                androidx.compose.ui.unit.LayoutDirection r1 = r3.layoutDirection
                int r1 = r1.hashCode()
                int r0 = r0 + r1
                int r0 = r0 * 31
                androidx.compose.ui.graphics.Canvas r1 = r3.canvas
                int r1 = r1.hashCode()
                int r0 = r0 + r1
                int r0 = r0 * 31
                long r1 = r3.size
                int r1 = androidx.compose.ui.geometry.Size.m3669hashCodeimpl(r1)
                int r0 = r0 + r1
                return r0
        }

        public final void setCanvas(androidx.compose.ui.graphics.Canvas r1) {
                r0 = this;
                r0.canvas = r1
                return
        }

        public final void setDensity(androidx.compose.ui.unit.Density r1) {
                r0 = this;
                r0.density = r1
                return
        }

        public final void setLayoutDirection(androidx.compose.ui.unit.LayoutDirection r1) {
                r0 = this;
                r0.layoutDirection = r1
                return
        }

        /* renamed from: setSize-uvyYCjk  reason: not valid java name */
        public final void m4316setSizeuvyYCjk(long r1) {
                r0 = this;
                r0.size = r1
                return
        }

        public java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "DrawParams(density="
                r0.<init>(r1)
                androidx.compose.ui.unit.Density r1 = r3.density
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", layoutDirection="
                java.lang.StringBuilder r0 = r0.append(r1)
                androidx.compose.ui.unit.LayoutDirection r1 = r3.layoutDirection
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", canvas="
                java.lang.StringBuilder r0 = r0.append(r1)
                androidx.compose.ui.graphics.Canvas r1 = r3.canvas
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", size="
                java.lang.StringBuilder r0 = r0.append(r1)
                long r1 = r3.size
                java.lang.String r1 = androidx.compose.ui.geometry.Size.m3672toStringimpl(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    public CanvasDrawScope() {
            r9 = this;
            r9.<init>()
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r8 = new androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams
            r6 = 15
            r7 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r8
            r0.<init>(r1, r2, r3, r4, r6, r7)
            r9.drawParams = r8
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1 r0 = new androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1
            r0.<init>(r9)
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = (androidx.compose.ui.graphics.drawscope.DrawContext) r0
            r9.drawContext = r0
            return
    }

    /* renamed from: configurePaint-2qPWKa0  reason: not valid java name */
    private final androidx.compose.ui.graphics.Paint m4283configurePaint2qPWKa0(long r3, androidx.compose.ui.graphics.drawscope.DrawStyle r5, float r6, androidx.compose.ui.graphics.ColorFilter r7, int r8, int r9) {
            r2 = this;
            androidx.compose.ui.graphics.Paint r5 = r2.selectPaint(r5)
            long r3 = r2.m4291modulate5vOe2sY(r3, r6)
            long r0 = r5.mo3713getColor0d7_KjU()
            boolean r6 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r0, r3)
            if (r6 != 0) goto L15
            r5.mo3719setColor8_81llA(r3)
        L15:
            android.graphics.Shader r3 = r5.getShader()
            if (r3 == 0) goto L1f
            r3 = 0
            r5.setShader(r3)
        L1f:
            androidx.compose.ui.graphics.ColorFilter r3 = r5.getColorFilter()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r7)
            if (r3 != 0) goto L2c
            r5.setColorFilter(r7)
        L2c:
            int r3 = r5.mo3712getBlendMode0nO6VwU()
            boolean r3 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r3, r8)
            if (r3 != 0) goto L39
            r5.mo3718setBlendModes9anfk8(r8)
        L39:
            int r3 = r5.mo3714getFilterQualityfv9h1I()
            boolean r3 = androidx.compose.ui.graphics.FilterQuality.m3935equalsimpl0(r3, r9)
            if (r3 != 0) goto L46
            r5.mo3720setFilterQualityvDHp3xo(r9)
        L46:
            return r5
    }

    /* renamed from: configurePaint-2qPWKa0$default  reason: not valid java name */
    static /* synthetic */ androidx.compose.ui.graphics.Paint m4284configurePaint2qPWKa0$default(androidx.compose.ui.graphics.drawscope.CanvasDrawScope r9, long r10, androidx.compose.ui.graphics.drawscope.DrawStyle r12, float r13, androidx.compose.ui.graphics.ColorFilter r14, int r15, int r16, int r17, java.lang.Object r18) {
            r0 = r17 & 32
            if (r0 == 0) goto Lc
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4399getDefaultFilterQualityfv9h1I()
            r8 = r0
            goto Le
        Lc:
            r8 = r16
        Le:
            r1 = r9
            r2 = r10
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            androidx.compose.ui.graphics.Paint r0 = r1.m4283configurePaint2qPWKa0(r2, r4, r5, r6, r7, r8)
            return r0
    }

    /* renamed from: configurePaint-swdJneE  reason: not valid java name */
    private final androidx.compose.ui.graphics.Paint m4285configurePaintswdJneE(androidx.compose.ui.graphics.Brush r5, androidx.compose.ui.graphics.drawscope.DrawStyle r6, float r7, androidx.compose.ui.graphics.ColorFilter r8, int r9, int r10) {
            r4 = this;
            androidx.compose.ui.graphics.Paint r6 = r4.selectPaint(r6)
            if (r5 == 0) goto Le
            long r0 = r4.mo4396getSizeNHjbRc()
            r5.mo3787applyToPq9zytI(r0, r6, r7)
            goto L3d
        Le:
            android.graphics.Shader r5 = r6.getShader()
            if (r5 == 0) goto L18
            r5 = 0
            r6.setShader(r5)
        L18:
            long r0 = r6.mo3713getColor0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r5 = androidx.compose.ui.graphics.Color.Companion
            long r2 = r5.m3866getBlack0d7_KjU()
            boolean r5 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r0, r2)
            if (r5 != 0) goto L31
            androidx.compose.ui.graphics.Color$Companion r5 = androidx.compose.ui.graphics.Color.Companion
            long r0 = r5.m3866getBlack0d7_KjU()
            r6.mo3719setColor8_81llA(r0)
        L31:
            float r5 = r6.getAlpha()
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 != 0) goto L3a
            goto L3d
        L3a:
            r6.setAlpha(r7)
        L3d:
            androidx.compose.ui.graphics.ColorFilter r5 = r6.getColorFilter()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r8)
            if (r5 != 0) goto L4a
            r6.setColorFilter(r8)
        L4a:
            int r5 = r6.mo3712getBlendMode0nO6VwU()
            boolean r5 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r5, r9)
            if (r5 != 0) goto L57
            r6.mo3718setBlendModes9anfk8(r9)
        L57:
            int r5 = r6.mo3714getFilterQualityfv9h1I()
            boolean r5 = androidx.compose.ui.graphics.FilterQuality.m3935equalsimpl0(r5, r10)
            if (r5 != 0) goto L64
            r6.mo3720setFilterQualityvDHp3xo(r10)
        L64:
            return r6
    }

    /* renamed from: configurePaint-swdJneE$default  reason: not valid java name */
    static /* synthetic */ androidx.compose.ui.graphics.Paint m4286configurePaintswdJneE$default(androidx.compose.ui.graphics.drawscope.CanvasDrawScope r7, androidx.compose.ui.graphics.Brush r8, androidx.compose.ui.graphics.drawscope.DrawStyle r9, float r10, androidx.compose.ui.graphics.ColorFilter r11, int r12, int r13, int r14, java.lang.Object r15) {
            r14 = r14 & 32
            if (r14 == 0) goto La
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r13 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r13 = r13.m4399getDefaultFilterQualityfv9h1I()
        La:
            r6 = r13
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            androidx.compose.ui.graphics.Paint r7 = r0.m4285configurePaintswdJneE(r1, r2, r3, r4, r5, r6)
            return r7
    }

    /* renamed from: configureStrokePaint-Q_0CZUI  reason: not valid java name */
    private final androidx.compose.ui.graphics.Paint m4287configureStrokePaintQ_0CZUI(long r4, float r6, float r7, int r8, int r9, androidx.compose.ui.graphics.PathEffect r10, float r11, androidx.compose.ui.graphics.ColorFilter r12, int r13, int r14) {
            r3 = this;
            androidx.compose.ui.graphics.Paint r0 = r3.obtainStrokePaint()
            long r4 = r3.m4291modulate5vOe2sY(r4, r11)
            long r1 = r0.mo3713getColor0d7_KjU()
            boolean r11 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r1, r4)
            if (r11 != 0) goto L15
            r0.mo3719setColor8_81llA(r4)
        L15:
            android.graphics.Shader r4 = r0.getShader()
            if (r4 == 0) goto L1f
            r4 = 0
            r0.setShader(r4)
        L1f:
            androidx.compose.ui.graphics.ColorFilter r4 = r0.getColorFilter()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r12)
            if (r4 != 0) goto L2c
            r0.setColorFilter(r12)
        L2c:
            int r4 = r0.mo3712getBlendMode0nO6VwU()
            boolean r4 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r4, r13)
            if (r4 != 0) goto L39
            r0.mo3718setBlendModes9anfk8(r13)
        L39:
            float r4 = r0.getStrokeWidth()
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L42
            goto L45
        L42:
            r0.setStrokeWidth(r6)
        L45:
            float r4 = r0.getStrokeMiterLimit()
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 != 0) goto L4e
            goto L51
        L4e:
            r0.setStrokeMiterLimit(r7)
        L51:
            int r4 = r0.mo3715getStrokeCapKaPHkGw()
            boolean r4 = androidx.compose.ui.graphics.StrokeCap.m4189equalsimpl0(r4, r8)
            if (r4 != 0) goto L5e
            r0.mo3721setStrokeCapBeK7IIE(r8)
        L5e:
            int r4 = r0.mo3716getStrokeJoinLxFBmk8()
            boolean r4 = androidx.compose.ui.graphics.StrokeJoin.m4199equalsimpl0(r4, r9)
            if (r4 != 0) goto L6b
            r0.mo3722setStrokeJoinWw9F2mQ(r9)
        L6b:
            androidx.compose.ui.graphics.PathEffect r4 = r0.getPathEffect()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r10)
            if (r4 != 0) goto L78
            r0.setPathEffect(r10)
        L78:
            int r4 = r0.mo3714getFilterQualityfv9h1I()
            boolean r4 = androidx.compose.ui.graphics.FilterQuality.m3935equalsimpl0(r4, r14)
            if (r4 != 0) goto L85
            r0.mo3720setFilterQualityvDHp3xo(r14)
        L85:
            return r0
    }

    /* renamed from: configureStrokePaint-Q_0CZUI$default  reason: not valid java name */
    static /* synthetic */ androidx.compose.ui.graphics.Paint m4288configureStrokePaintQ_0CZUI$default(androidx.compose.ui.graphics.drawscope.CanvasDrawScope r13, long r14, float r16, float r17, int r18, int r19, androidx.compose.ui.graphics.PathEffect r20, float r21, androidx.compose.ui.graphics.ColorFilter r22, int r23, int r24, int r25, java.lang.Object r26) {
            r0 = r25
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto Le
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4399getDefaultFilterQualityfv9h1I()
            r12 = r0
            goto L10
        Le:
            r12 = r24
        L10:
            r1 = r13
            r2 = r14
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r21
            r10 = r22
            r11 = r23
            androidx.compose.ui.graphics.Paint r0 = r1.m4287configureStrokePaintQ_0CZUI(r2, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r0
    }

    /* renamed from: configureStrokePaint-ho4zsrM  reason: not valid java name */
    private final androidx.compose.ui.graphics.Paint m4289configureStrokePaintho4zsrM(androidx.compose.ui.graphics.Brush r4, float r5, float r6, int r7, int r8, androidx.compose.ui.graphics.PathEffect r9, float r10, androidx.compose.ui.graphics.ColorFilter r11, int r12, int r13) {
            r3 = this;
            androidx.compose.ui.graphics.Paint r0 = r3.obtainStrokePaint()
            if (r4 == 0) goto Le
            long r1 = r3.mo4396getSizeNHjbRc()
            r4.mo3787applyToPq9zytI(r1, r0, r10)
            goto L1a
        Le:
            float r4 = r0.getAlpha()
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 != 0) goto L17
            goto L1a
        L17:
            r0.setAlpha(r10)
        L1a:
            androidx.compose.ui.graphics.ColorFilter r4 = r0.getColorFilter()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r11)
            if (r4 != 0) goto L27
            r0.setColorFilter(r11)
        L27:
            int r4 = r0.mo3712getBlendMode0nO6VwU()
            boolean r4 = androidx.compose.ui.graphics.BlendMode.m3751equalsimpl0(r4, r12)
            if (r4 != 0) goto L34
            r0.mo3718setBlendModes9anfk8(r12)
        L34:
            float r4 = r0.getStrokeWidth()
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L3d
            goto L40
        L3d:
            r0.setStrokeWidth(r5)
        L40:
            float r4 = r0.getStrokeMiterLimit()
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 != 0) goto L49
            goto L4c
        L49:
            r0.setStrokeMiterLimit(r6)
        L4c:
            int r4 = r0.mo3715getStrokeCapKaPHkGw()
            boolean r4 = androidx.compose.ui.graphics.StrokeCap.m4189equalsimpl0(r4, r7)
            if (r4 != 0) goto L59
            r0.mo3721setStrokeCapBeK7IIE(r7)
        L59:
            int r4 = r0.mo3716getStrokeJoinLxFBmk8()
            boolean r4 = androidx.compose.ui.graphics.StrokeJoin.m4199equalsimpl0(r4, r8)
            if (r4 != 0) goto L66
            r0.mo3722setStrokeJoinWw9F2mQ(r8)
        L66:
            androidx.compose.ui.graphics.PathEffect r4 = r0.getPathEffect()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r9)
            if (r4 != 0) goto L73
            r0.setPathEffect(r9)
        L73:
            int r4 = r0.mo3714getFilterQualityfv9h1I()
            boolean r4 = androidx.compose.ui.graphics.FilterQuality.m3935equalsimpl0(r4, r13)
            if (r4 != 0) goto L80
            r0.mo3720setFilterQualityvDHp3xo(r13)
        L80:
            return r0
    }

    /* renamed from: configureStrokePaint-ho4zsrM$default  reason: not valid java name */
    static /* synthetic */ androidx.compose.ui.graphics.Paint m4290configureStrokePaintho4zsrM$default(androidx.compose.ui.graphics.drawscope.CanvasDrawScope r12, androidx.compose.ui.graphics.Brush r13, float r14, float r15, int r16, int r17, androidx.compose.ui.graphics.PathEffect r18, float r19, androidx.compose.ui.graphics.ColorFilter r20, int r21, int r22, int r23, java.lang.Object r24) {
            r0 = r23
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto Le
            androidx.compose.ui.graphics.drawscope.DrawScope$Companion r0 = androidx.compose.ui.graphics.drawscope.DrawScope.Companion
            int r0 = r0.m4399getDefaultFilterQualityfv9h1I()
            r11 = r0
            goto L10
        Le:
            r11 = r22
        L10:
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            androidx.compose.ui.graphics.Paint r0 = r1.m4289configureStrokePaintho4zsrM(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }

    public static /* synthetic */ void getDrawParams$annotations() {
            return
    }

    /* renamed from: modulate-5vOe2sY  reason: not valid java name */
    private final long m4291modulate5vOe2sY(long r10, float r12) {
            r9 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r0 != 0) goto L7
            goto L18
        L7:
            float r0 = androidx.compose.ui.graphics.Color.m3842getAlphaimpl(r10)
            float r3 = r0 * r12
            r7 = 14
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r1 = r10
            long r10 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r1, r3, r4, r5, r6, r7, r8)
        L18:
            return r10
    }

    private final androidx.compose.ui.graphics.Paint obtainFillPaint() {
            r2 = this;
            androidx.compose.ui.graphics.Paint r0 = r2.fillPaint
            if (r0 != 0) goto L13
            androidx.compose.ui.graphics.Paint r0 = androidx.compose.ui.graphics.AndroidPaint_androidKt.Paint()
            androidx.compose.ui.graphics.PaintingStyle$Companion r1 = androidx.compose.ui.graphics.PaintingStyle.Companion
            int r1 = r1.m4107getFillTiuSbCo()
            r0.mo3723setStylek9PVt8s(r1)
            r2.fillPaint = r0
        L13:
            return r0
    }

    private final androidx.compose.ui.graphics.Paint obtainStrokePaint() {
            r2 = this;
            androidx.compose.ui.graphics.Paint r0 = r2.strokePaint
            if (r0 != 0) goto L13
            androidx.compose.ui.graphics.Paint r0 = androidx.compose.ui.graphics.AndroidPaint_androidKt.Paint()
            androidx.compose.ui.graphics.PaintingStyle$Companion r1 = androidx.compose.ui.graphics.PaintingStyle.Companion
            int r1 = r1.m4108getStrokeTiuSbCo()
            r0.mo3723setStylek9PVt8s(r1)
            r2.strokePaint = r0
        L13:
            return r0
    }

    private final androidx.compose.ui.graphics.Paint selectPaint(androidx.compose.ui.graphics.drawscope.DrawStyle r4) {
            r3 = this;
            androidx.compose.ui.graphics.drawscope.Fill r0 = androidx.compose.ui.graphics.drawscope.Fill.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto Le
            androidx.compose.ui.graphics.Paint r4 = r3.obtainFillPaint()
            goto L80
        Le:
            boolean r0 = r4 instanceof androidx.compose.ui.graphics.drawscope.Stroke
            if (r0 == 0) goto L81
            androidx.compose.ui.graphics.Paint r0 = r3.obtainStrokePaint()
            float r1 = r0.getStrokeWidth()
            androidx.compose.ui.graphics.drawscope.Stroke r4 = (androidx.compose.ui.graphics.drawscope.Stroke) r4
            float r2 = r4.getWidth()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L25
            goto L2c
        L25:
            float r1 = r4.getWidth()
            r0.setStrokeWidth(r1)
        L2c:
            int r1 = r0.mo3715getStrokeCapKaPHkGw()
            int r2 = r4.m4465getCapKaPHkGw()
            boolean r1 = androidx.compose.ui.graphics.StrokeCap.m4189equalsimpl0(r1, r2)
            if (r1 != 0) goto L41
            int r1 = r4.m4465getCapKaPHkGw()
            r0.mo3721setStrokeCapBeK7IIE(r1)
        L41:
            float r1 = r0.getStrokeMiterLimit()
            float r2 = r4.getMiter()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L4e
            goto L55
        L4e:
            float r1 = r4.getMiter()
            r0.setStrokeMiterLimit(r1)
        L55:
            int r1 = r0.mo3716getStrokeJoinLxFBmk8()
            int r2 = r4.m4466getJoinLxFBmk8()
            boolean r1 = androidx.compose.ui.graphics.StrokeJoin.m4199equalsimpl0(r1, r2)
            if (r1 != 0) goto L6a
            int r1 = r4.m4466getJoinLxFBmk8()
            r0.mo3722setStrokeJoinWw9F2mQ(r1)
        L6a:
            androidx.compose.ui.graphics.PathEffect r1 = r0.getPathEffect()
            androidx.compose.ui.graphics.PathEffect r2 = r4.getPathEffect()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L7f
            androidx.compose.ui.graphics.PathEffect r4 = r4.getPathEffect()
            r0.setPathEffect(r4)
        L7f:
            r4 = r0
        L80:
            return r4
        L81:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
    }

    /* renamed from: draw-yzxVdVo  reason: not valid java name */
    public final void m4292drawyzxVdVo(androidx.compose.ui.unit.Density r7, androidx.compose.ui.unit.LayoutDirection r8, androidx.compose.ui.graphics.Canvas r9, long r10, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r12) {
            r6 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r6.getDrawParams()
            androidx.compose.ui.unit.Density r1 = r0.component1()
            androidx.compose.ui.unit.LayoutDirection r2 = r0.component2()
            androidx.compose.ui.graphics.Canvas r3 = r0.component3()
            long r4 = r0.m4313component4NHjbRc()
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r6.getDrawParams()
            r0.setDensity(r7)
            r0.setLayoutDirection(r8)
            r0.setCanvas(r9)
            r0.m4316setSizeuvyYCjk(r10)
            r9.save()
            r12.invoke(r6)
            r9.restore()
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r7 = r6.getDrawParams()
            r7.setDensity(r1)
            r7.setLayoutDirection(r2)
            r7.setCanvas(r3)
            r7.m4316setSizeuvyYCjk(r4)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawArc-illE91I  reason: not valid java name */
    public void mo4293drawArcillE91I(androidx.compose.ui.graphics.Brush r20, float r21, float r22, boolean r23, long r24, long r26, float r28, androidx.compose.ui.graphics.drawscope.DrawStyle r29, androidx.compose.ui.graphics.ColorFilter r30, int r31) {
            r19 = this;
            r9 = r19
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r9.drawParams
            androidx.compose.ui.graphics.Canvas r10 = r0.getCanvas()
            float r11 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r24)
            float r12 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r24)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r24)
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r26)
            float r13 = r0 + r1
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r24)
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r26)
            float r14 = r0 + r1
            r7 = 32
            r8 = 0
            r6 = 0
            r0 = r19
            r1 = r20
            r2 = r29
            r3 = r28
            r4 = r30
            r5 = r31
            androidx.compose.ui.graphics.Paint r18 = m4286configurePaintswdJneE$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r15 = r21
            r16 = r22
            r17 = r23
            r10.drawArc(r11, r12, r13, r14, r15, r16, r17, r18)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawArc-yD3GUKo  reason: not valid java name */
    public void mo4294drawArcyD3GUKo(long r17, float r19, float r20, boolean r21, long r22, long r24, float r26, androidx.compose.ui.graphics.drawscope.DrawStyle r27, androidx.compose.ui.graphics.ColorFilter r28, int r29) {
            r16 = this;
            r10 = r16
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r10.drawParams
            androidx.compose.ui.graphics.Canvas r11 = r0.getCanvas()
            float r12 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r22)
            float r13 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r22)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r22)
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r24)
            float r14 = r0 + r1
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r22)
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r24)
            float r15 = r0 + r1
            r8 = 32
            r9 = 0
            r7 = 0
            r0 = r16
            r1 = r17
            r3 = r27
            r4 = r26
            r5 = r28
            r6 = r29
            androidx.compose.ui.graphics.Paint r9 = m4284configurePaint2qPWKa0$default(r0, r1, r3, r4, r5, r6, r7, r8, r9)
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r19
            r7 = r20
            r8 = r21
            r1.drawArc(r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawCircle-V9BoPsw  reason: not valid java name */
    public void mo4295drawCircleV9BoPsw(androidx.compose.ui.graphics.Brush r12, float r13, long r14, float r16, androidx.compose.ui.graphics.drawscope.DrawStyle r17, androidx.compose.ui.graphics.ColorFilter r18, int r19) {
            r11 = this;
            r9 = r11
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r9.drawParams
            androidx.compose.ui.graphics.Canvas r10 = r0.getCanvas()
            r7 = 32
            r8 = 0
            r6 = 0
            r0 = r11
            r1 = r12
            r2 = r17
            r3 = r16
            r4 = r18
            r5 = r19
            androidx.compose.ui.graphics.Paint r0 = m4286configurePaintswdJneE$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r1 = r13
            r2 = r14
            r10.mo3696drawCircle9KIMszo(r14, r13, r0)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawCircle-VaOC9Bg  reason: not valid java name */
    public void mo4296drawCircleVaOC9Bg(long r13, float r15, long r16, float r18, androidx.compose.ui.graphics.drawscope.DrawStyle r19, androidx.compose.ui.graphics.ColorFilter r20, int r21) {
            r12 = this;
            r10 = r12
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r10.drawParams
            androidx.compose.ui.graphics.Canvas r11 = r0.getCanvas()
            r8 = 32
            r9 = 0
            r7 = 0
            r0 = r12
            r1 = r13
            r3 = r19
            r4 = r18
            r5 = r20
            r6 = r21
            androidx.compose.ui.graphics.Paint r0 = m4284configurePaint2qPWKa0$default(r0, r1, r3, r4, r5, r6, r7, r8, r9)
            r1 = r15
            r2 = r16
            r11.mo3696drawCircle9KIMszo(r2, r15, r0)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Prefer usage of drawImage that consumes an optional FilterQuality parameter", replaceWith = @kotlin.ReplaceWith(expression = "drawImage(image, srcOffset, srcSize, dstOffset, dstSize, alpha, style, colorFilter, blendMode, FilterQuality.Low)", imports = {"androidx.compose.ui.graphics.drawscope", "androidx.compose.ui.graphics.FilterQuality"}))
    /* renamed from: drawImage-9jGpkUE  reason: not valid java name */
    public /* synthetic */ void mo4297drawImage9jGpkUE(androidx.compose.ui.graphics.ImageBitmap r22, long r23, long r25, long r27, long r29, float r31, androidx.compose.ui.graphics.drawscope.DrawStyle r32, androidx.compose.ui.graphics.ColorFilter r33, int r34) {
            r21 = this;
            r9 = r21
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r9.drawParams
            androidx.compose.ui.graphics.Canvas r10 = r0.getCanvas()
            r7 = 32
            r8 = 0
            r1 = 0
            r6 = 0
            r0 = r21
            r2 = r32
            r3 = r31
            r4 = r33
            r5 = r34
            androidx.compose.ui.graphics.Paint r20 = m4286configurePaintswdJneE$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r11 = r22
            r12 = r23
            r14 = r25
            r16 = r27
            r18 = r29
            r10.mo3698drawImageRectHPBpro0(r11, r12, r14, r16, r18, r20)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawImage-AZ2fEMs  reason: not valid java name */
    public void mo4298drawImageAZ2fEMs(androidx.compose.ui.graphics.ImageBitmap r20, long r21, long r23, long r25, long r27, float r29, androidx.compose.ui.graphics.drawscope.DrawStyle r30, androidx.compose.ui.graphics.ColorFilter r31, int r32, int r33) {
            r19 = this;
            r7 = r19
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r7.drawParams
            androidx.compose.ui.graphics.Canvas r8 = r0.getCanvas()
            r1 = 0
            r0 = r19
            r2 = r30
            r3 = r29
            r4 = r31
            r5 = r32
            r6 = r33
            androidx.compose.ui.graphics.Paint r18 = r0.m4285configurePaintswdJneE(r1, r2, r3, r4, r5, r6)
            r9 = r20
            r10 = r21
            r12 = r23
            r14 = r25
            r16 = r27
            r8.mo3698drawImageRectHPBpro0(r9, r10, r12, r14, r16, r18)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawImage-gbVJVH8  reason: not valid java name */
    public void mo4299drawImagegbVJVH8(androidx.compose.ui.graphics.ImageBitmap r12, long r13, float r15, androidx.compose.ui.graphics.drawscope.DrawStyle r16, androidx.compose.ui.graphics.ColorFilter r17, int r18) {
            r11 = this;
            r9 = r11
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r9.drawParams
            androidx.compose.ui.graphics.Canvas r10 = r0.getCanvas()
            r7 = 32
            r8 = 0
            r1 = 0
            r6 = 0
            r0 = r11
            r2 = r16
            r3 = r15
            r4 = r17
            r5 = r18
            androidx.compose.ui.graphics.Paint r0 = m4286configurePaintswdJneE$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r1 = r12
            r2 = r13
            r10.mo3697drawImaged4ec7I(r12, r13, r0)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawLine-1RTmtNc  reason: not valid java name */
    public void mo4300drawLine1RTmtNc(androidx.compose.ui.graphics.Brush r16, long r17, long r19, float r21, int r22, androidx.compose.ui.graphics.PathEffect r23, float r24, androidx.compose.ui.graphics.ColorFilter r25, int r26) {
            r15 = this;
            r13 = r15
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r13.drawParams
            androidx.compose.ui.graphics.Canvas r14 = r0.getCanvas()
            androidx.compose.ui.graphics.StrokeJoin$Companion r0 = androidx.compose.ui.graphics.StrokeJoin.Companion
            int r5 = r0.m4204getMiterLxFBmk8()
            r11 = 512(0x200, float:7.17E-43)
            r12 = 0
            r3 = 1082130432(0x40800000, float:4.0)
            r10 = 0
            r0 = r15
            r1 = r16
            r2 = r21
            r4 = r22
            r6 = r23
            r7 = r24
            r8 = r25
            r9 = r26
            androidx.compose.ui.graphics.Paint r0 = m4290configureStrokePaintho4zsrM$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r21 = r14
            r22 = r17
            r24 = r19
            r26 = r0
            r21.mo3699drawLineWko1d7g(r22, r24, r26)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawLine-NGM6Ib0  reason: not valid java name */
    public void mo4301drawLineNGM6Ib0(long r17, long r19, long r21, float r23, int r24, androidx.compose.ui.graphics.PathEffect r25, float r26, androidx.compose.ui.graphics.ColorFilter r27, int r28) {
            r16 = this;
            r14 = r16
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r14.drawParams
            androidx.compose.ui.graphics.Canvas r15 = r0.getCanvas()
            androidx.compose.ui.graphics.StrokeJoin$Companion r0 = androidx.compose.ui.graphics.StrokeJoin.Companion
            int r6 = r0.m4204getMiterLxFBmk8()
            r12 = 512(0x200, float:7.17E-43)
            r13 = 0
            r4 = 1082130432(0x40800000, float:4.0)
            r11 = 0
            r0 = r16
            r1 = r17
            r3 = r23
            r5 = r24
            r7 = r25
            r8 = r26
            r9 = r27
            r10 = r28
            androidx.compose.ui.graphics.Paint r0 = m4288configureStrokePaintQ_0CZUI$default(r0, r1, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r23 = r15
            r24 = r19
            r26 = r21
            r28 = r0
            r23.mo3699drawLineWko1d7g(r24, r26, r28)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawOval-AsUm42w  reason: not valid java name */
    public void mo4302drawOvalAsUm42w(androidx.compose.ui.graphics.Brush r16, long r17, long r19, float r21, androidx.compose.ui.graphics.drawscope.DrawStyle r22, androidx.compose.ui.graphics.ColorFilter r23, int r24) {
            r15 = this;
            r9 = r15
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r9.drawParams
            androidx.compose.ui.graphics.Canvas r10 = r0.getCanvas()
            float r11 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r17)
            float r12 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r17)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r17)
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r19)
            float r13 = r0 + r1
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r17)
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r19)
            float r14 = r0 + r1
            r7 = 32
            r8 = 0
            r6 = 0
            r0 = r15
            r1 = r16
            r2 = r22
            r3 = r21
            r4 = r23
            r5 = r24
            androidx.compose.ui.graphics.Paint r0 = m4286configurePaintswdJneE$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r16 = r10
            r17 = r11
            r18 = r12
            r19 = r13
            r20 = r14
            r21 = r0
            r16.drawOval(r17, r18, r19, r20, r21)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawOval-n-J9OG0  reason: not valid java name */
    public void mo4303drawOvalnJ9OG0(long r17, long r19, long r21, float r23, androidx.compose.ui.graphics.drawscope.DrawStyle r24, androidx.compose.ui.graphics.ColorFilter r25, int r26) {
            r16 = this;
            r10 = r16
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r10.drawParams
            androidx.compose.ui.graphics.Canvas r11 = r0.getCanvas()
            float r12 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r19)
            float r13 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r19)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r19)
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r21)
            float r14 = r0 + r1
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r19)
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r21)
            float r15 = r0 + r1
            r8 = 32
            r9 = 0
            r7 = 0
            r0 = r16
            r1 = r17
            r3 = r24
            r4 = r23
            r5 = r25
            r6 = r26
            androidx.compose.ui.graphics.Paint r0 = m4284configurePaint2qPWKa0$default(r0, r1, r3, r4, r5, r6, r7, r8, r9)
            r17 = r11
            r18 = r12
            r19 = r13
            r20 = r14
            r21 = r15
            r22 = r0
            r17.drawOval(r18, r19, r20, r21, r22)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawPath-GBMwjPU  reason: not valid java name */
    public void mo4304drawPathGBMwjPU(androidx.compose.ui.graphics.Path r12, androidx.compose.ui.graphics.Brush r13, float r14, androidx.compose.ui.graphics.drawscope.DrawStyle r15, androidx.compose.ui.graphics.ColorFilter r16, int r17) {
            r11 = this;
            r9 = r11
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r9.drawParams
            androidx.compose.ui.graphics.Canvas r10 = r0.getCanvas()
            r7 = 32
            r8 = 0
            r6 = 0
            r0 = r11
            r1 = r13
            r2 = r15
            r3 = r14
            r4 = r16
            r5 = r17
            androidx.compose.ui.graphics.Paint r0 = m4286configurePaintswdJneE$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r1 = r12
            r10.drawPath(r12, r0)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawPath-LG529CI  reason: not valid java name */
    public void mo4305drawPathLG529CI(androidx.compose.ui.graphics.Path r13, long r14, float r16, androidx.compose.ui.graphics.drawscope.DrawStyle r17, androidx.compose.ui.graphics.ColorFilter r18, int r19) {
            r12 = this;
            r10 = r12
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r10.drawParams
            androidx.compose.ui.graphics.Canvas r11 = r0.getCanvas()
            r8 = 32
            r9 = 0
            r7 = 0
            r0 = r12
            r1 = r14
            r3 = r17
            r4 = r16
            r5 = r18
            r6 = r19
            androidx.compose.ui.graphics.Paint r0 = m4284configurePaint2qPWKa0$default(r0, r1, r3, r4, r5, r6, r7, r8, r9)
            r1 = r13
            r11.drawPath(r13, r0)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawPoints-F8ZwMP8  reason: not valid java name */
    public void mo4306drawPointsF8ZwMP8(java.util.List<androidx.compose.ui.geometry.Offset> r17, int r18, long r19, float r21, int r22, androidx.compose.ui.graphics.PathEffect r23, float r24, androidx.compose.ui.graphics.ColorFilter r25, int r26) {
            r16 = this;
            r14 = r16
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r14.drawParams
            androidx.compose.ui.graphics.Canvas r15 = r0.getCanvas()
            androidx.compose.ui.graphics.StrokeJoin$Companion r0 = androidx.compose.ui.graphics.StrokeJoin.Companion
            int r6 = r0.m4204getMiterLxFBmk8()
            r12 = 512(0x200, float:7.17E-43)
            r13 = 0
            r4 = 1082130432(0x40800000, float:4.0)
            r11 = 0
            r0 = r16
            r1 = r19
            r3 = r21
            r5 = r22
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r26
            androidx.compose.ui.graphics.Paint r0 = m4288configureStrokePaintQ_0CZUI$default(r0, r1, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r1 = r17
            r2 = r18
            r15.mo3700drawPointsO7TthRY(r2, r1, r0)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawPoints-Gsft0Ws  reason: not valid java name */
    public void mo4307drawPointsGsft0Ws(java.util.List<androidx.compose.ui.geometry.Offset> r16, int r17, androidx.compose.ui.graphics.Brush r18, float r19, int r20, androidx.compose.ui.graphics.PathEffect r21, float r22, androidx.compose.ui.graphics.ColorFilter r23, int r24) {
            r15 = this;
            r13 = r15
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r13.drawParams
            androidx.compose.ui.graphics.Canvas r14 = r0.getCanvas()
            androidx.compose.ui.graphics.StrokeJoin$Companion r0 = androidx.compose.ui.graphics.StrokeJoin.Companion
            int r5 = r0.m4204getMiterLxFBmk8()
            r11 = 512(0x200, float:7.17E-43)
            r12 = 0
            r3 = 1082130432(0x40800000, float:4.0)
            r10 = 0
            r0 = r15
            r1 = r18
            r2 = r19
            r4 = r20
            r6 = r21
            r7 = r22
            r8 = r23
            r9 = r24
            androidx.compose.ui.graphics.Paint r0 = m4290configureStrokePaintho4zsrM$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r1 = r16
            r2 = r17
            r14.mo3700drawPointsO7TthRY(r2, r1, r0)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawRect-AsUm42w  reason: not valid java name */
    public void mo4308drawRectAsUm42w(androidx.compose.ui.graphics.Brush r16, long r17, long r19, float r21, androidx.compose.ui.graphics.drawscope.DrawStyle r22, androidx.compose.ui.graphics.ColorFilter r23, int r24) {
            r15 = this;
            r9 = r15
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r9.drawParams
            androidx.compose.ui.graphics.Canvas r10 = r0.getCanvas()
            float r11 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r17)
            float r12 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r17)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r17)
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r19)
            float r13 = r0 + r1
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r17)
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r19)
            float r14 = r0 + r1
            r7 = 32
            r8 = 0
            r6 = 0
            r0 = r15
            r1 = r16
            r2 = r22
            r3 = r21
            r4 = r23
            r5 = r24
            androidx.compose.ui.graphics.Paint r0 = m4286configurePaintswdJneE$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r16 = r10
            r17 = r11
            r18 = r12
            r19 = r13
            r20 = r14
            r21 = r0
            r16.drawRect(r17, r18, r19, r20, r21)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawRect-n-J9OG0  reason: not valid java name */
    public void mo4309drawRectnJ9OG0(long r17, long r19, long r21, float r23, androidx.compose.ui.graphics.drawscope.DrawStyle r24, androidx.compose.ui.graphics.ColorFilter r25, int r26) {
            r16 = this;
            r10 = r16
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r10.drawParams
            androidx.compose.ui.graphics.Canvas r11 = r0.getCanvas()
            float r12 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r19)
            float r13 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r19)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r19)
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r21)
            float r14 = r0 + r1
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r19)
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r21)
            float r15 = r0 + r1
            r8 = 32
            r9 = 0
            r7 = 0
            r0 = r16
            r1 = r17
            r3 = r24
            r4 = r23
            r5 = r25
            r6 = r26
            androidx.compose.ui.graphics.Paint r0 = m4284configurePaint2qPWKa0$default(r0, r1, r3, r4, r5, r6, r7, r8, r9)
            r17 = r11
            r18 = r12
            r19 = r13
            r20 = r14
            r21 = r15
            r22 = r0
            r17.drawRect(r18, r19, r20, r21, r22)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawRoundRect-ZuiqVtQ  reason: not valid java name */
    public void mo4310drawRoundRectZuiqVtQ(androidx.compose.ui.graphics.Brush r18, long r19, long r21, long r23, float r25, androidx.compose.ui.graphics.drawscope.DrawStyle r26, androidx.compose.ui.graphics.ColorFilter r27, int r28) {
            r17 = this;
            r9 = r17
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r9.drawParams
            androidx.compose.ui.graphics.Canvas r10 = r0.getCanvas()
            float r11 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r19)
            float r12 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r19)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r19)
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r21)
            float r13 = r0 + r1
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r19)
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r21)
            float r14 = r0 + r1
            float r15 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r23)
            float r16 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r23)
            r7 = 32
            r8 = 0
            r6 = 0
            r0 = r17
            r1 = r18
            r2 = r26
            r3 = r25
            r4 = r27
            r5 = r28
            androidx.compose.ui.graphics.Paint r0 = m4286configurePaintswdJneE$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            r18 = r10
            r19 = r11
            r20 = r12
            r21 = r13
            r22 = r14
            r23 = r15
            r24 = r16
            r25 = r0
            r18.drawRoundRect(r19, r20, r21, r22, r23, r24, r25)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawRoundRect-u-Aw5IA  reason: not valid java name */
    public void mo4311drawRoundRectuAw5IA(long r19, long r21, long r23, long r25, androidx.compose.ui.graphics.drawscope.DrawStyle r27, float r28, androidx.compose.ui.graphics.ColorFilter r29, int r30) {
            r18 = this;
            r10 = r18
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r10.drawParams
            androidx.compose.ui.graphics.Canvas r11 = r0.getCanvas()
            float r12 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r21)
            float r13 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r21)
            float r0 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r21)
            float r1 = androidx.compose.ui.geometry.Size.m3668getWidthimpl(r23)
            float r14 = r0 + r1
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r21)
            float r1 = androidx.compose.ui.geometry.Size.m3665getHeightimpl(r23)
            float r15 = r0 + r1
            float r16 = androidx.compose.ui.geometry.CornerRadius.m3574getXimpl(r25)
            float r17 = androidx.compose.ui.geometry.CornerRadius.m3575getYimpl(r25)
            r8 = 32
            r9 = 0
            r7 = 0
            r0 = r18
            r1 = r19
            r3 = r27
            r4 = r28
            r5 = r29
            r6 = r30
            androidx.compose.ui.graphics.Paint r0 = m4284configurePaint2qPWKa0$default(r0, r1, r3, r4, r5, r6, r7, r8, r9)
            r19 = r11
            r20 = r12
            r21 = r13
            r22 = r14
            r23 = r15
            r24 = r16
            r25 = r17
            r26 = r0
            r19.drawRoundRect(r20, r21, r22, r23, r24, r25, r26)
            return
    }

    @Override // androidx.compose.ui.unit.Density
    public float getDensity() {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r1.drawParams
            androidx.compose.ui.unit.Density r0 = r0.getDensity()
            float r0 = r0.getDensity()
            return r0
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public androidx.compose.ui.graphics.drawscope.DrawContext getDrawContext() {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r1.drawContext
            return r0
    }

    public final androidx.compose.ui.graphics.drawscope.CanvasDrawScope.DrawParams getDrawParams() {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r1.drawParams
            return r0
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r1.drawParams
            androidx.compose.ui.unit.Density r0 = r0.getDensity()
            float r0 = r0.getFontScale()
            return r0
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope$DrawParams r0 = r1.drawParams
            androidx.compose.ui.unit.LayoutDirection r0 = r0.getLayoutDirection()
            return r0
    }
}
