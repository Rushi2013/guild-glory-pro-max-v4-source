package androidx.compose.ui.node;
/* compiled from: LayoutNodeDrawScope.kt */
@kotlin.Metadata(d1 = {"\u0000\u008e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J<\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u0014\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0000ø\u0001\u0000¢\u0006\u0004\b(\u0010)Jq\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u0002002\b\b\u0002\u00101\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u00102\u001a\u00020\r2\b\b\u0002\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u00107\u001a\u000208H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b9\u0010:Jq\u0010*\u001a\u00020 2\u0006\u0010;\u001a\u00020<2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u0002002\b\b\u0002\u00101\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u00102\u001a\u00020\r2\b\b\u0002\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u00107\u001a\u000208H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b=\u0010>JY\u0010?\u001a\u00020 2\u0006\u0010+\u001a\u00020,2\b\b\u0002\u0010@\u001a\u00020\r2\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0003\u00102\u001a\u00020\r2\b\b\u0002\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u00107\u001a\u000208H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bA\u0010BJY\u0010?\u001a\u00020 2\u0006\u0010;\u001a\u00020<2\b\b\u0002\u0010@\u001a\u00020\r2\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0003\u00102\u001a\u00020\r2\b\b\u0002\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u00107\u001a\u000208H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bC\u0010DJ\b\u0010E\u001a\u00020 H\u0016J<\u0010F\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010&\u001a\u0004\u0018\u00010'H\u0000ø\u0001\u0000¢\u0006\u0004\bG\u0010HJO\u0010I\u001a\u00020 2\u0006\u0010J\u001a\u00020K2\b\b\u0002\u00101\u001a\u00020\t2\b\b\u0003\u00102\u001a\u00020\r2\b\b\u0002\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u00107\u001a\u000208H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bL\u0010MJm\u0010I\u001a\u00020 2\u0006\u0010J\u001a\u00020K2\b\b\u0002\u0010N\u001a\u00020O2\b\b\u0002\u0010P\u001a\u00020Q2\b\b\u0002\u0010R\u001a\u00020O2\b\b\u0002\u0010S\u001a\u00020Q2\b\b\u0003\u00102\u001a\u00020\r2\b\b\u0002\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u00107\u001a\u000208H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\bT\u0010UJw\u0010I\u001a\u00020 2\u0006\u0010J\u001a\u00020K2\b\b\u0002\u0010N\u001a\u00020O2\b\b\u0002\u0010P\u001a\u00020Q2\b\b\u0002\u0010R\u001a\u00020O2\b\b\u0002\u0010S\u001a\u00020Q2\b\b\u0003\u00102\u001a\u00020\r2\b\b\u0002\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u00107\u001a\u0002082\b\b\u0002\u0010V\u001a\u00020WH\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bX\u0010YJk\u0010Z\u001a\u00020 2\u0006\u0010+\u001a\u00020,2\u0006\u0010[\u001a\u00020\t2\u0006\u0010\\\u001a\u00020\t2\b\b\u0002\u0010]\u001a\u00020\r2\b\b\u0002\u0010^\u001a\u00020_2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010a2\b\b\u0003\u00102\u001a\u00020\r2\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u00107\u001a\u000208H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bb\u0010cJk\u0010Z\u001a\u00020 2\u0006\u0010;\u001a\u00020<2\u0006\u0010[\u001a\u00020\t2\u0006\u0010\\\u001a\u00020\t2\b\b\u0002\u0010]\u001a\u00020\r2\b\b\u0002\u0010^\u001a\u00020_2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010a2\b\b\u0003\u00102\u001a\u00020\r2\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u00107\u001a\u000208H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bd\u0010eJY\u0010f\u001a\u00020 2\u0006\u0010+\u001a\u00020,2\b\b\u0002\u00101\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u00102\u001a\u00020\r2\b\b\u0002\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u00107\u001a\u000208H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bg\u0010hJY\u0010f\u001a\u00020 2\u0006\u0010;\u001a\u00020<2\b\b\u0002\u00101\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u00102\u001a\u00020\r2\b\b\u0002\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u00107\u001a\u000208H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bi\u0010jJM\u0010k\u001a\u00020 2\u0006\u0010l\u001a\u00020m2\u0006\u0010+\u001a\u00020,2\b\b\u0003\u00102\u001a\u00020\r2\b\b\u0002\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u00107\u001a\u000208H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bn\u0010oJM\u0010k\u001a\u00020 2\u0006\u0010l\u001a\u00020m2\u0006\u0010;\u001a\u00020<2\b\b\u0003\u00102\u001a\u00020\r2\b\b\u0002\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u00107\u001a\u000208H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bp\u0010qJq\u0010r\u001a\u00020 2\f\u0010s\u001a\b\u0012\u0004\u0012\u00020\t0t2\u0006\u0010u\u001a\u00020v2\u0006\u0010+\u001a\u00020,2\b\b\u0002\u0010]\u001a\u00020\r2\b\b\u0002\u0010^\u001a\u00020_2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010a2\b\b\u0003\u00102\u001a\u00020\r2\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u00107\u001a\u000208H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\bw\u0010xJq\u0010r\u001a\u00020 2\f\u0010s\u001a\b\u0012\u0004\u0012\u00020\t0t2\u0006\u0010u\u001a\u00020v2\u0006\u0010;\u001a\u00020<2\b\b\u0002\u0010]\u001a\u00020\r2\b\b\u0002\u0010^\u001a\u00020_2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010a2\b\b\u0003\u00102\u001a\u00020\r2\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u00107\u001a\u000208H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\by\u0010zJY\u0010{\u001a\u00020 2\u0006\u0010+\u001a\u00020,2\b\b\u0002\u00101\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u00102\u001a\u00020\r2\b\b\u0002\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u00107\u001a\u000208H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b|\u0010hJY\u0010{\u001a\u00020 2\u0006\u0010;\u001a\u00020<2\b\b\u0002\u00101\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0003\u00102\u001a\u00020\r2\b\b\u0002\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u00107\u001a\u000208H\u0096\u0001ø\u0001\u0000¢\u0006\u0004\b}\u0010jJf\u0010~\u001a\u00020 2\u0006\u0010+\u001a\u00020,2\b\b\u0002\u00101\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\t\b\u0002\u0010\u007f\u001a\u00030\u0080\u00012\b\b\u0003\u00102\u001a\u00020\r2\b\b\u0002\u00103\u001a\u0002042\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u00107\u001a\u000208H\u0096\u0001ø\u0001\u0000¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001Jf\u0010~\u001a\u00020 2\u0006\u0010;\u001a\u00020<2\b\b\u0002\u00101\u001a\u00020\t2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\t\b\u0002\u0010\u007f\u001a\u00030\u0080\u00012\b\b\u0002\u00103\u001a\u0002042\b\b\u0003\u00102\u001a\u00020\r2\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\b\b\u0002\u00107\u001a\u000208H\u0096\u0001ø\u0001\u0000¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u001d\u0010\u0085\u0001\u001a\u00020 *\u00020\u00152\u0006\u0010!\u001a\u00020\"2\b\u0010&\u001a\u0004\u0018\u00010'J@\u0010\u0086\u0001\u001a\u00020 *\u00020'2\b\b\u0002\u0010\u001c\u001a\u00020Q2\u001a\u0010\u0087\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020 0\u0088\u0001¢\u0006\u0003\b\u0089\u0001H\u0096\u0001ø\u0001\u0000¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001c\u0010\u008c\u0001\u001a\u00030\u008d\u0001*\u00030\u008e\u0001H\u0097\u0001ø\u0001\u0000¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J\u001c\u0010\u008c\u0001\u001a\u00030\u008d\u0001*\u00030\u0091\u0001H\u0097\u0001ø\u0001\u0000¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J\u001c\u0010\u0094\u0001\u001a\u00030\u008e\u0001*\u00030\u0091\u0001H\u0097\u0001ø\u0001\u0000¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u001e\u0010\u0094\u0001\u001a\u00030\u008e\u0001*\u00020\rH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u001f\u0010\u0094\u0001\u001a\u00030\u008e\u0001*\u00030\u008d\u0001H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\b\u0097\u0001\u0010\u0099\u0001J\u001b\u0010\u009a\u0001\u001a\u00030\u009b\u0001*\u00020\u001dH\u0097\u0001ø\u0001\u0000¢\u0006\u0006\b\u009c\u0001\u0010\u009d\u0001J\u001b\u0010\u009e\u0001\u001a\u00020\r*\u00030\u008e\u0001H\u0097\u0001ø\u0001\u0000¢\u0006\u0006\b\u009f\u0001\u0010\u0098\u0001J\u001b\u0010\u009e\u0001\u001a\u00020\r*\u00030\u0091\u0001H\u0097\u0001ø\u0001\u0000¢\u0006\u0006\b \u0001\u0010\u0096\u0001J\u0010\u0010¡\u0001\u001a\u00030¢\u0001*\u00030£\u0001H\u0097\u0001J\u001b\u0010¤\u0001\u001a\u00020\u001d*\u00030\u009b\u0001H\u0097\u0001ø\u0001\u0000¢\u0006\u0006\b¥\u0001\u0010\u009d\u0001J\u001c\u0010¦\u0001\u001a\u00030\u0091\u0001*\u00030\u008e\u0001H\u0097\u0001ø\u0001\u0000¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u001e\u0010¦\u0001\u001a\u00030\u0091\u0001*\u00020\rH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\b©\u0001\u0010¨\u0001J\u001f\u0010¦\u0001\u001a\u00030\u0091\u0001*\u00030\u008d\u0001H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\b©\u0001\u0010ª\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\t8VX\u0096\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\r8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000fR\u0012\u0010\u0018\u001a\u00020\u0019X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001d8VX\u0096\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006«\u0001"}, d2 = {"Landroidx/compose/ui/node/LayoutNodeDrawScope;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "canvasDrawScope", "Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "(Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;)V", "getCanvasDrawScope", "()Landroidx/compose/ui/graphics/drawscope/CanvasDrawScope;", "center", "Landroidx/compose/ui/geometry/Offset;", "getCenter-F1C5BW0", "()J", "density", "", "getDensity", "()F", "drawContext", "Landroidx/compose/ui/graphics/drawscope/DrawContext;", "getDrawContext", "()Landroidx/compose/ui/graphics/drawscope/DrawContext;", "drawNode", "Landroidx/compose/ui/node/DrawModifierNode;", "fontScale", "getFontScale", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "size", "Landroidx/compose/ui/geometry/Size;", "getSize-NH-jbRc", "draw", "", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "coordinator", "Landroidx/compose/ui/node/NodeCoordinator;", "Landroidx/compose/ui/Modifier$Node;", "layer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "draw-eZhPAX0$ui_release", "(Landroidx/compose/ui/graphics/Canvas;JLandroidx/compose/ui/node/NodeCoordinator;Landroidx/compose/ui/Modifier$Node;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "drawArc", "brush", "Landroidx/compose/ui/graphics/Brush;", "startAngle", "sweepAngle", "useCenter", "", "topLeft", "alpha", "style", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "drawArc-illE91I", "(Landroidx/compose/ui/graphics/Brush;FFZJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "color", "Landroidx/compose/ui/graphics/Color;", "drawArc-yD3GUKo", "(JFFZJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawCircle", "radius", "drawCircle-V9BoPsw", "(Landroidx/compose/ui/graphics/Brush;FJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawCircle-VaOC9Bg", "(JFJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawContent", "drawDirect", "drawDirect-eZhPAX0$ui_release", "(Landroidx/compose/ui/graphics/Canvas;JLandroidx/compose/ui/node/NodeCoordinator;Landroidx/compose/ui/node/DrawModifierNode;Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", "drawImage", "image", "Landroidx/compose/ui/graphics/ImageBitmap;", "drawImage-gbVJVH8", "(Landroidx/compose/ui/graphics/ImageBitmap;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "srcOffset", "Landroidx/compose/ui/unit/IntOffset;", "srcSize", "Landroidx/compose/ui/unit/IntSize;", "dstOffset", "dstSize", "drawImage-9jGpkUE", "(Landroidx/compose/ui/graphics/ImageBitmap;JJJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "filterQuality", "Landroidx/compose/ui/graphics/FilterQuality;", "drawImage-AZ2fEMs", "(Landroidx/compose/ui/graphics/ImageBitmap;JJJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;II)V", "drawLine", "start", "end", "strokeWidth", "cap", "Landroidx/compose/ui/graphics/StrokeCap;", "pathEffect", "Landroidx/compose/ui/graphics/PathEffect;", "drawLine-1RTmtNc", "(Landroidx/compose/ui/graphics/Brush;JJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "drawLine-NGM6Ib0", "(JJJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "drawOval", "drawOval-AsUm42w", "(Landroidx/compose/ui/graphics/Brush;JJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawOval-n-J9OG0", "(JJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawPath", "path", "Landroidx/compose/ui/graphics/Path;", "drawPath-GBMwjPU", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawPath-LG529CI", "(Landroidx/compose/ui/graphics/Path;JFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawPoints", "points", "", "pointMode", "Landroidx/compose/ui/graphics/PointMode;", "drawPoints-Gsft0Ws", "(Ljava/util/List;ILandroidx/compose/ui/graphics/Brush;FILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "drawPoints-F8ZwMP8", "(Ljava/util/List;IJFILandroidx/compose/ui/graphics/PathEffect;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "drawRect", "drawRect-AsUm42w", "drawRect-n-J9OG0", "drawRoundRect", "cornerRadius", "Landroidx/compose/ui/geometry/CornerRadius;", "drawRoundRect-ZuiqVtQ", "(Landroidx/compose/ui/graphics/Brush;JJJFLandroidx/compose/ui/graphics/drawscope/DrawStyle;Landroidx/compose/ui/graphics/ColorFilter;I)V", "drawRoundRect-u-Aw5IA", "(JJJJLandroidx/compose/ui/graphics/drawscope/DrawStyle;FLandroidx/compose/ui/graphics/ColorFilter;I)V", "performDraw", "record", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "record-JVtK1S4", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;JLkotlin/jvm/functions/Function1;)V", "roundToPx", "", "Landroidx/compose/ui/unit/Dp;", "roundToPx-0680j_4", "(F)I", "Landroidx/compose/ui/unit/TextUnit;", "roundToPx--R2X_6o", "(J)I", "toDp", "toDp-GaN1DYA", "(J)F", "toDp-u2uoSUM", "(F)F", "(I)F", "toDpSize", "Landroidx/compose/ui/unit/DpSize;", "toDpSize-k-rfVVM", "(J)J", "toPx", "toPx-0680j_4", "toPx--R2X_6o", "toRect", "Landroidx/compose/ui/geometry/Rect;", "Landroidx/compose/ui/unit/DpRect;", "toSize", "toSize-XkaWNTQ", "toSp", "toSp-0xMU5do", "(F)J", "toSp-kPz2Gy4", "(I)J", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutNodeDrawScope implements androidx.compose.ui.graphics.drawscope.DrawScope, androidx.compose.ui.graphics.drawscope.ContentDrawScope {
    public static final int $stable = 0;
    private final androidx.compose.ui.graphics.drawscope.CanvasDrawScope canvasDrawScope;
    private androidx.compose.ui.node.DrawModifierNode drawNode;

    static {
            return
    }

    public LayoutNodeDrawScope() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public LayoutNodeDrawScope(androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1) {
            r0 = this;
            r0.<init>()
            r0.canvasDrawScope = r1
            return
    }

    public /* synthetic */ LayoutNodeDrawScope(androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1, int r2, kotlin.jvm.internal.DefaultConstructorMarker r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L9
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = new androidx.compose.ui.graphics.drawscope.CanvasDrawScope
            r1.<init>()
        L9:
            r0.<init>(r1)
            return
    }

    /* renamed from: draw-eZhPAX0$ui_release  reason: not valid java name */
    public final void m5337draweZhPAX0$ui_release(androidx.compose.ui.graphics.Canvas r13, long r14, androidx.compose.ui.node.NodeCoordinator r16, androidx.compose.ui.Modifier.Node r17, androidx.compose.ui.graphics.layer.GraphicsLayer r18) {
            r12 = this;
            r0 = 4
            int r0 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r0)
            r1 = 0
            r2 = r17
            r3 = r1
        L9:
            if (r2 == 0) goto L66
            boolean r4 = r2 instanceof androidx.compose.ui.node.DrawModifierNode
            if (r4 == 0) goto L1d
            r10 = r2
            androidx.compose.ui.node.DrawModifierNode r10 = (androidx.compose.ui.node.DrawModifierNode) r10
            r5 = r12
            r6 = r13
            r7 = r14
            r9 = r16
            r11 = r18
            r5.m5338drawDirecteZhPAX0$ui_release(r6, r7, r9, r10, r11)
            goto L61
        L1d:
            int r4 = r2.getKindSet$ui_release()
            r4 = r4 & r0
            if (r4 == 0) goto L61
            boolean r4 = r2 instanceof androidx.compose.ui.node.DelegatingNode
            if (r4 == 0) goto L61
            r4 = r2
            androidx.compose.ui.node.DelegatingNode r4 = (androidx.compose.ui.node.DelegatingNode) r4
            androidx.compose.ui.Modifier$Node r4 = r4.getDelegate$ui_release()
            r5 = 0
            r6 = r5
        L31:
            r7 = 1
            if (r4 == 0) goto L5e
            int r8 = r4.getKindSet$ui_release()
            r8 = r8 & r0
            if (r8 == 0) goto L59
            int r6 = r6 + 1
            if (r6 != r7) goto L41
            r2 = r4
            goto L59
        L41:
            if (r3 != 0) goto L4c
            androidx.compose.runtime.collection.MutableVector r3 = new androidx.compose.runtime.collection.MutableVector
            r7 = 16
            androidx.compose.ui.Modifier$Node[] r7 = new androidx.compose.ui.Modifier.Node[r7]
            r3.<init>(r7, r5)
        L4c:
            if (r2 == 0) goto L54
            if (r3 == 0) goto L53
            r3.add(r2)
        L53:
            r2 = r1
        L54:
            if (r3 == 0) goto L59
            r3.add(r4)
        L59:
            androidx.compose.ui.Modifier$Node r4 = r4.getChild$ui_release()
            goto L31
        L5e:
            if (r6 != r7) goto L61
            goto L9
        L61:
            androidx.compose.ui.Modifier$Node r2 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r3)
            goto L9
        L66:
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawArc-illE91I */
    public void mo4293drawArcillE91I(androidx.compose.ui.graphics.Brush r15, float r16, float r17, boolean r18, long r19, long r21, float r23, androidx.compose.ui.graphics.drawscope.DrawStyle r24, androidx.compose.ui.graphics.ColorFilter r25, int r26) {
            r14 = this;
            r0 = r14
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = r0.canvasDrawScope
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r8 = r21
            r10 = r23
            r11 = r24
            r12 = r25
            r13 = r26
            r1.mo4293drawArcillE91I(r2, r3, r4, r5, r6, r8, r10, r11, r12, r13)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawArc-yD3GUKo */
    public void mo4294drawArcyD3GUKo(long r16, float r18, float r19, boolean r20, long r21, long r23, float r25, androidx.compose.ui.graphics.drawscope.DrawStyle r26, androidx.compose.ui.graphics.ColorFilter r27, int r28) {
            r15 = this;
            r0 = r15
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = r0.canvasDrawScope
            r2 = r16
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r9 = r23
            r11 = r25
            r12 = r26
            r13 = r27
            r14 = r28
            r1.mo4294drawArcyD3GUKo(r2, r4, r5, r6, r7, r9, r11, r12, r13, r14)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawCircle-V9BoPsw */
    public void mo4295drawCircleV9BoPsw(androidx.compose.ui.graphics.Brush r11, float r12, long r13, float r15, androidx.compose.ui.graphics.drawscope.DrawStyle r16, androidx.compose.ui.graphics.ColorFilter r17, int r18) {
            r10 = this;
            r0 = r10
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = r0.canvasDrawScope
            r2 = r11
            r3 = r12
            r4 = r13
            r6 = r15
            r7 = r16
            r8 = r17
            r9 = r18
            r1.mo4295drawCircleV9BoPsw(r2, r3, r4, r6, r7, r8, r9)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawCircle-VaOC9Bg */
    public void mo4296drawCircleVaOC9Bg(long r12, float r14, long r15, float r17, androidx.compose.ui.graphics.drawscope.DrawStyle r18, androidx.compose.ui.graphics.ColorFilter r19, int r20) {
            r11 = this;
            r0 = r11
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = r0.canvasDrawScope
            r2 = r12
            r4 = r14
            r5 = r15
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r1.mo4296drawCircleVaOC9Bg(r2, r4, r5, r7, r8, r9, r10)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.ContentDrawScope
    public void drawContent() {
            r10 = this;
            r0 = r10
            androidx.compose.ui.graphics.drawscope.DrawScope r0 = (androidx.compose.ui.graphics.drawscope.DrawScope) r0
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r0.getDrawContext()
            androidx.compose.ui.graphics.Canvas r0 = r0.getCanvas()
            androidx.compose.ui.node.DrawModifierNode r1 = r10.drawNode
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r2 = r1
            androidx.compose.ui.node.DelegatableNode r2 = (androidx.compose.ui.node.DelegatableNode) r2
            androidx.compose.ui.Modifier$Node r3 = androidx.compose.ui.node.LayoutNodeDrawScopeKt.access$nextDrawNode(r2)
            r4 = 4
            if (r3 == 0) goto L7d
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r4)
            r2 = 0
            r4 = r2
        L20:
            if (r3 == 0) goto La1
            boolean r5 = r3 instanceof androidx.compose.ui.node.DrawModifierNode
            if (r5 == 0) goto L34
            androidx.compose.ui.node.DrawModifierNode r3 = (androidx.compose.ui.node.DrawModifierNode) r3
            androidx.compose.ui.graphics.drawscope.DrawContext r5 = r10.getDrawContext()
            androidx.compose.ui.graphics.layer.GraphicsLayer r5 = r5.getGraphicsLayer()
            r10.performDraw(r3, r0, r5)
            goto L78
        L34:
            int r5 = r3.getKindSet$ui_release()
            r5 = r5 & r1
            if (r5 == 0) goto L78
            boolean r5 = r3 instanceof androidx.compose.ui.node.DelegatingNode
            if (r5 == 0) goto L78
            r5 = r3
            androidx.compose.ui.node.DelegatingNode r5 = (androidx.compose.ui.node.DelegatingNode) r5
            androidx.compose.ui.Modifier$Node r5 = r5.getDelegate$ui_release()
            r6 = 0
            r7 = r6
        L48:
            r8 = 1
            if (r5 == 0) goto L75
            int r9 = r5.getKindSet$ui_release()
            r9 = r9 & r1
            if (r9 == 0) goto L70
            int r7 = r7 + 1
            if (r7 != r8) goto L58
            r3 = r5
            goto L70
        L58:
            if (r4 != 0) goto L63
            androidx.compose.runtime.collection.MutableVector r4 = new androidx.compose.runtime.collection.MutableVector
            r8 = 16
            androidx.compose.ui.Modifier$Node[] r8 = new androidx.compose.ui.Modifier.Node[r8]
            r4.<init>(r8, r6)
        L63:
            if (r3 == 0) goto L6b
            if (r4 == 0) goto L6a
            r4.add(r3)
        L6a:
            r3 = r2
        L6b:
            if (r4 == 0) goto L70
            r4.add(r5)
        L70:
            androidx.compose.ui.Modifier$Node r5 = r5.getChild$ui_release()
            goto L48
        L75:
            if (r7 != r8) goto L78
            goto L20
        L78:
            androidx.compose.ui.Modifier$Node r3 = androidx.compose.ui.node.DelegatableNodeKt.access$pop(r4)
            goto L20
        L7d:
            int r3 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r4)
            androidx.compose.ui.node.NodeCoordinator r2 = androidx.compose.ui.node.DelegatableNodeKt.m5297requireCoordinator64DMado(r2, r3)
            androidx.compose.ui.Modifier$Node r3 = r2.getTail()
            androidx.compose.ui.Modifier$Node r1 = r1.getNode()
            if (r3 != r1) goto L96
            androidx.compose.ui.node.NodeCoordinator r2 = r2.getWrapped$ui_release()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
        L96:
            androidx.compose.ui.graphics.drawscope.DrawContext r1 = r10.getDrawContext()
            androidx.compose.ui.graphics.layer.GraphicsLayer r1 = r1.getGraphicsLayer()
            r2.performDraw(r0, r1)
        La1:
            return
    }

    /* renamed from: drawDirect-eZhPAX0$ui_release  reason: not valid java name */
    public final void m5338drawDirecteZhPAX0$ui_release(androidx.compose.ui.graphics.Canvas r15, long r16, androidx.compose.ui.node.NodeCoordinator r18, androidx.compose.ui.node.DrawModifierNode r19, androidx.compose.ui.graphics.layer.GraphicsLayer r20) {
            r14 = this;
            r1 = r14
            r0 = r19
            androidx.compose.ui.node.DrawModifierNode r2 = r1.drawNode
            r1.drawNode = r0
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r3 = r1.canvasDrawScope
            androidx.compose.ui.graphics.drawscope.DrawScope r3 = (androidx.compose.ui.graphics.drawscope.DrawScope) r3
            androidx.compose.ui.unit.LayoutDirection r4 = r18.getLayoutDirection()
            androidx.compose.ui.graphics.drawscope.DrawContext r5 = r3.getDrawContext()
            androidx.compose.ui.unit.Density r5 = r5.getDensity()
            androidx.compose.ui.graphics.drawscope.DrawContext r6 = r3.getDrawContext()
            androidx.compose.ui.unit.LayoutDirection r6 = r6.getLayoutDirection()
            androidx.compose.ui.graphics.drawscope.DrawContext r7 = r3.getDrawContext()
            androidx.compose.ui.graphics.Canvas r7 = r7.getCanvas()
            androidx.compose.ui.graphics.drawscope.DrawContext r8 = r3.getDrawContext()
            long r8 = r8.mo4317getSizeNHjbRc()
            androidx.compose.ui.graphics.drawscope.DrawContext r10 = r3.getDrawContext()
            androidx.compose.ui.graphics.layer.GraphicsLayer r10 = r10.getGraphicsLayer()
            androidx.compose.ui.graphics.drawscope.DrawContext r11 = r3.getDrawContext()
            r12 = r18
            androidx.compose.ui.unit.Density r12 = (androidx.compose.ui.unit.Density) r12
            r11.setDensity(r12)
            r11.setLayoutDirection(r4)
            r4 = r15
            r11.setCanvas(r15)
            r12 = r16
            r11.mo4318setSizeuvyYCjk(r12)
            r12 = r20
            r11.setGraphicsLayer(r12)
            r15.save()
            r11 = r1
            androidx.compose.ui.graphics.drawscope.ContentDrawScope r11 = (androidx.compose.ui.graphics.drawscope.ContentDrawScope) r11     // Catch: java.lang.Throwable -> L75
            r0.draw(r11)     // Catch: java.lang.Throwable -> L75
            r15.restore()
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r3.getDrawContext()
            r0.setDensity(r5)
            r0.setLayoutDirection(r6)
            r0.setCanvas(r7)
            r0.mo4318setSizeuvyYCjk(r8)
            r0.setGraphicsLayer(r10)
            r1.drawNode = r2
            return
        L75:
            r0 = move-exception
            r15.restore()
            androidx.compose.ui.graphics.drawscope.DrawContext r2 = r3.getDrawContext()
            r2.setDensity(r5)
            r2.setLayoutDirection(r6)
            r2.setCanvas(r7)
            r2.mo4318setSizeuvyYCjk(r8)
            r2.setGraphicsLayer(r10)
            throw r0
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Prefer usage of drawImage that consumes an optional FilterQuality parameter", replaceWith = @kotlin.ReplaceWith(expression = "drawImage(image, srcOffset, srcSize, dstOffset, dstSize, alpha, style, colorFilter, blendMode, FilterQuality.Low)", imports = {"androidx.compose.ui.graphics.drawscope", "androidx.compose.ui.graphics.FilterQuality"}))
    /* renamed from: drawImage-9jGpkUE */
    public /* synthetic */ void mo4297drawImage9jGpkUE(androidx.compose.ui.graphics.ImageBitmap r16, long r17, long r19, long r21, long r23, float r25, androidx.compose.ui.graphics.drawscope.DrawStyle r26, androidx.compose.ui.graphics.ColorFilter r27, int r28) {
            r15 = this;
            r0 = r15
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = r0.canvasDrawScope
            r2 = r16
            r3 = r17
            r5 = r19
            r7 = r21
            r9 = r23
            r11 = r25
            r12 = r26
            r13 = r27
            r14 = r28
            r1.mo4297drawImage9jGpkUE(r2, r3, r5, r7, r9, r11, r12, r13, r14)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawImage-AZ2fEMs */
    public void mo4298drawImageAZ2fEMs(androidx.compose.ui.graphics.ImageBitmap r17, long r18, long r20, long r22, long r24, float r26, androidx.compose.ui.graphics.drawscope.DrawStyle r27, androidx.compose.ui.graphics.ColorFilter r28, int r29, int r30) {
            r16 = this;
            r0 = r16
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = r0.canvasDrawScope
            r2 = r17
            r3 = r18
            r5 = r20
            r7 = r22
            r9 = r24
            r11 = r26
            r12 = r27
            r13 = r28
            r14 = r29
            r15 = r30
            r1.mo4298drawImageAZ2fEMs(r2, r3, r5, r7, r9, r11, r12, r13, r14, r15)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawImage-gbVJVH8 */
    public void mo4299drawImagegbVJVH8(androidx.compose.ui.graphics.ImageBitmap r9, long r10, float r12, androidx.compose.ui.graphics.drawscope.DrawStyle r13, androidx.compose.ui.graphics.ColorFilter r14, int r15) {
            r8 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r8.canvasDrawScope
            r1 = r9
            r2 = r10
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r0.mo4299drawImagegbVJVH8(r1, r2, r4, r5, r6, r7)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawLine-1RTmtNc */
    public void mo4300drawLine1RTmtNc(androidx.compose.ui.graphics.Brush r14, long r15, long r17, float r19, int r20, androidx.compose.ui.graphics.PathEffect r21, float r22, androidx.compose.ui.graphics.ColorFilter r23, int r24) {
            r13 = this;
            r0 = r13
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = r0.canvasDrawScope
            r2 = r14
            r3 = r15
            r5 = r17
            r7 = r19
            r8 = r20
            r9 = r21
            r10 = r22
            r11 = r23
            r12 = r24
            r1.mo4300drawLine1RTmtNc(r2, r3, r5, r7, r8, r9, r10, r11, r12)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawLine-NGM6Ib0 */
    public void mo4301drawLineNGM6Ib0(long r15, long r17, long r19, float r21, int r22, androidx.compose.ui.graphics.PathEffect r23, float r24, androidx.compose.ui.graphics.ColorFilter r25, int r26) {
            r14 = this;
            r0 = r14
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = r0.canvasDrawScope
            r2 = r15
            r4 = r17
            r6 = r19
            r8 = r21
            r9 = r22
            r10 = r23
            r11 = r24
            r12 = r25
            r13 = r26
            r1.mo4301drawLineNGM6Ib0(r2, r4, r6, r8, r9, r10, r11, r12, r13)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawOval-AsUm42w */
    public void mo4302drawOvalAsUm42w(androidx.compose.ui.graphics.Brush r12, long r13, long r15, float r17, androidx.compose.ui.graphics.drawscope.DrawStyle r18, androidx.compose.ui.graphics.ColorFilter r19, int r20) {
            r11 = this;
            r0 = r11
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = r0.canvasDrawScope
            r2 = r12
            r3 = r13
            r5 = r15
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r1.mo4302drawOvalAsUm42w(r2, r3, r5, r7, r8, r9, r10)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawOval-n-J9OG0 */
    public void mo4303drawOvalnJ9OG0(long r13, long r15, long r17, float r19, androidx.compose.ui.graphics.drawscope.DrawStyle r20, androidx.compose.ui.graphics.ColorFilter r21, int r22) {
            r12 = this;
            r0 = r12
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = r0.canvasDrawScope
            r2 = r13
            r4 = r15
            r6 = r17
            r8 = r19
            r9 = r20
            r10 = r21
            r11 = r22
            r1.mo4303drawOvalnJ9OG0(r2, r4, r6, r8, r9, r10, r11)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawPath-GBMwjPU */
    public void mo4304drawPathGBMwjPU(androidx.compose.ui.graphics.Path r8, androidx.compose.ui.graphics.Brush r9, float r10, androidx.compose.ui.graphics.drawscope.DrawStyle r11, androidx.compose.ui.graphics.ColorFilter r12, int r13) {
            r7 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r7.canvasDrawScope
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r0.mo4304drawPathGBMwjPU(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawPath-LG529CI */
    public void mo4305drawPathLG529CI(androidx.compose.ui.graphics.Path r9, long r10, float r12, androidx.compose.ui.graphics.drawscope.DrawStyle r13, androidx.compose.ui.graphics.ColorFilter r14, int r15) {
            r8 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r8.canvasDrawScope
            r1 = r9
            r2 = r10
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r0.mo4305drawPathLG529CI(r1, r2, r4, r5, r6, r7)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawPoints-F8ZwMP8 */
    public void mo4306drawPointsF8ZwMP8(java.util.List<androidx.compose.ui.geometry.Offset> r13, int r14, long r15, float r17, int r18, androidx.compose.ui.graphics.PathEffect r19, float r20, androidx.compose.ui.graphics.ColorFilter r21, int r22) {
            r12 = this;
            r0 = r12
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = r0.canvasDrawScope
            r2 = r13
            r3 = r14
            r4 = r15
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            r11 = r22
            r1.mo4306drawPointsF8ZwMP8(r2, r3, r4, r6, r7, r8, r9, r10, r11)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawPoints-Gsft0Ws */
    public void mo4307drawPointsGsft0Ws(java.util.List<androidx.compose.ui.geometry.Offset> r12, int r13, androidx.compose.ui.graphics.Brush r14, float r15, int r16, androidx.compose.ui.graphics.PathEffect r17, float r18, androidx.compose.ui.graphics.ColorFilter r19, int r20) {
            r11 = this;
            r0 = r11
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = r0.canvasDrawScope
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r1.mo4307drawPointsGsft0Ws(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawRect-AsUm42w */
    public void mo4308drawRectAsUm42w(androidx.compose.ui.graphics.Brush r12, long r13, long r15, float r17, androidx.compose.ui.graphics.drawscope.DrawStyle r18, androidx.compose.ui.graphics.ColorFilter r19, int r20) {
            r11 = this;
            r0 = r11
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = r0.canvasDrawScope
            r2 = r12
            r3 = r13
            r5 = r15
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r1.mo4308drawRectAsUm42w(r2, r3, r5, r7, r8, r9, r10)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawRect-n-J9OG0 */
    public void mo4309drawRectnJ9OG0(long r13, long r15, long r17, float r19, androidx.compose.ui.graphics.drawscope.DrawStyle r20, androidx.compose.ui.graphics.ColorFilter r21, int r22) {
            r12 = this;
            r0 = r12
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = r0.canvasDrawScope
            r2 = r13
            r4 = r15
            r6 = r17
            r8 = r19
            r9 = r20
            r10 = r21
            r11 = r22
            r1.mo4309drawRectnJ9OG0(r2, r4, r6, r8, r9, r10, r11)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawRoundRect-ZuiqVtQ */
    public void mo4310drawRoundRectZuiqVtQ(androidx.compose.ui.graphics.Brush r14, long r15, long r17, long r19, float r21, androidx.compose.ui.graphics.drawscope.DrawStyle r22, androidx.compose.ui.graphics.ColorFilter r23, int r24) {
            r13 = this;
            r0 = r13
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = r0.canvasDrawScope
            r2 = r14
            r3 = r15
            r5 = r17
            r7 = r19
            r9 = r21
            r10 = r22
            r11 = r23
            r12 = r24
            r1.mo4310drawRoundRectZuiqVtQ(r2, r3, r5, r7, r9, r10, r11, r12)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: drawRoundRect-u-Aw5IA */
    public void mo4311drawRoundRectuAw5IA(long r15, long r17, long r19, long r21, androidx.compose.ui.graphics.drawscope.DrawStyle r23, float r24, androidx.compose.ui.graphics.ColorFilter r25, int r26) {
            r14 = this;
            r0 = r14
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r1 = r0.canvasDrawScope
            r2 = r15
            r4 = r17
            r6 = r19
            r8 = r21
            r10 = r23
            r11 = r24
            r12 = r25
            r13 = r26
            r1.mo4311drawRoundRectuAw5IA(r2, r4, r6, r8, r10, r11, r12, r13)
            return
    }

    public final androidx.compose.ui.graphics.drawscope.CanvasDrawScope getCanvasDrawScope() {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r1.canvasDrawScope
            return r0
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: getCenter-F1C5BW0 */
    public long mo4395getCenterF1C5BW0() {
            r2 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r2.canvasDrawScope
            long r0 = r0.mo4395getCenterF1C5BW0()
            return r0
    }

    @Override // androidx.compose.ui.unit.Density
    public float getDensity() {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r1.canvasDrawScope
            float r0 = r0.getDensity()
            return r0
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public androidx.compose.ui.graphics.drawscope.DrawContext getDrawContext() {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r1.canvasDrawScope
            androidx.compose.ui.graphics.drawscope.DrawContext r0 = r0.getDrawContext()
            return r0
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public float getFontScale() {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r1.canvasDrawScope
            float r0 = r0.getFontScale()
            return r0
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    public androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r1.canvasDrawScope
            androidx.compose.ui.unit.LayoutDirection r0 = r0.getLayoutDirection()
            return r0
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: getSize-NH-jbRc */
    public long mo4396getSizeNHjbRc() {
            r2 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r2.canvasDrawScope
            long r0 = r0.mo4396getSizeNHjbRc()
            return r0
    }

    public final void performDraw(androidx.compose.ui.node.DrawModifierNode r10, androidx.compose.ui.graphics.Canvas r11, androidx.compose.ui.graphics.layer.GraphicsLayer r12) {
            r9 = this;
            r0 = r10
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            r1 = 4
            int r1 = androidx.compose.ui.node.NodeKind.m5410constructorimpl(r1)
            androidx.compose.ui.node.NodeCoordinator r6 = androidx.compose.ui.node.DelegatableNodeKt.m5297requireCoordinator64DMado(r0, r1)
            long r0 = r6.mo5183getSizeYbymL2g()
            long r4 = androidx.compose.ui.unit.IntSizeKt.m6481toSizeozmzZPI(r0)
            androidx.compose.ui.node.LayoutNode r0 = r6.getLayoutNode()
            androidx.compose.ui.node.LayoutNodeDrawScope r2 = r0.getMDrawScope$ui_release()
            r3 = r11
            r7 = r10
            r8 = r12
            r2.m5338drawDirecteZhPAX0$ui_release(r3, r4, r6, r7, r8)
            return
    }

    @Override // androidx.compose.ui.graphics.drawscope.DrawScope
    /* renamed from: record-JVtK1S4 */
    public void mo4397recordJVtK1S4(androidx.compose.ui.graphics.layer.GraphicsLayer r2, long r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r5) {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r1.canvasDrawScope
            r0.mo4397recordJVtK1S4(r2, r3, r5)
            return
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: roundToPx--R2X_6o */
    public int mo366roundToPxR2X_6o(long r2) {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r1.canvasDrawScope
            int r2 = r0.mo366roundToPxR2X_6o(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: roundToPx-0680j_4 */
    public int mo367roundToPx0680j_4(float r2) {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r1.canvasDrawScope
            int r2 = r0.mo367roundToPx0680j_4(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toDp-GaN1DYA */
    public float mo368toDpGaN1DYA(long r2) {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r1.canvasDrawScope
            float r2 = r0.mo368toDpGaN1DYA(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    public float mo369toDpu2uoSUM(float r2) {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r1.canvasDrawScope
            float r2 = r0.mo369toDpu2uoSUM(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDp-u2uoSUM */
    public float mo370toDpu2uoSUM(int r2) {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r1.canvasDrawScope
            float r2 = r0.mo370toDpu2uoSUM(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toDpSize-k-rfVVM */
    public long mo371toDpSizekrfVVM(long r2) {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r1.canvasDrawScope
            long r2 = r0.mo371toDpSizekrfVVM(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx--R2X_6o */
    public float mo372toPxR2X_6o(long r2) {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r1.canvasDrawScope
            float r2 = r0.mo372toPxR2X_6o(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toPx-0680j_4 */
    public float mo373toPx0680j_4(float r2) {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r1.canvasDrawScope
            float r2 = r0.mo373toPx0680j_4(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    public androidx.compose.ui.geometry.Rect toRect(androidx.compose.ui.unit.DpRect r2) {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r1.canvasDrawScope
            androidx.compose.ui.geometry.Rect r2 = r0.toRect(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSize-XkaWNTQ */
    public long mo374toSizeXkaWNTQ(long r2) {
            r1 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r1.canvasDrawScope
            long r2 = r0.mo374toSizeXkaWNTQ(r2)
            return r2
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* renamed from: toSp-0xMU5do */
    public long mo375toSp0xMU5do(float r3) {
            r2 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r2.canvasDrawScope
            long r0 = r0.mo375toSp0xMU5do(r3)
            return r0
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSp-kPz2Gy4 */
    public long mo376toSpkPz2Gy4(float r3) {
            r2 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r2.canvasDrawScope
            long r0 = r0.mo376toSpkPz2Gy4(r3)
            return r0
    }

    @Override // androidx.compose.ui.unit.Density
    /* renamed from: toSp-kPz2Gy4 */
    public long mo377toSpkPz2Gy4(int r3) {
            r2 = this;
            androidx.compose.ui.graphics.drawscope.CanvasDrawScope r0 = r2.canvasDrawScope
            long r0 = r0.mo377toSpkPz2Gy4(r3)
            return r0
    }
}
