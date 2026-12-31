package androidx.compose.material3;
/* compiled from: AppBar.kt */
@kotlin.Metadata(d1 = {"\u0000¶\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0083\u0001\u0010\u0010\u001a\u00020\u00112\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001a¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"H\u0007ø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a\u008f\u0001\u0010\u0010\u001a\u00020\u00112\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001a¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&H\u0007ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001al\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\u001c\u0010)\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b*\u0010+\u001ax\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u001e\u001a\u00020\u00012\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010&2\u001c\u0010)\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u0016H\u0007ø\u0001\u0000¢\u0006\u0004\b,\u0010-\u001a \u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u000201H\u0007\u001a\u007f\u00104\u001a\u00020\u00112\u0011\u00105\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0013\b\u0002\u00106\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\u001e\b\u0002\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u00162\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u00107\u001a\u0002082\n\b\u0002\u0010%\u001a\u0004\u0018\u000109H\u0007¢\u0006\u0002\u0010:\u001a\u008e\u0001\u00104\u001a\u00020\u00112\u0011\u00105\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0013\b\u0002\u00106\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\u001e\b\u0002\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u00162\b\b\u0002\u0010;\u001a\u00020\u00012\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u00107\u001a\u0002082\n\b\u0002\u0010%\u001a\u0004\u0018\u000109H\u0007ø\u0001\u0000¢\u0006\u0004\b<\u0010=\u001a\u007f\u0010>\u001a\u00020\u00112\u0011\u00105\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0013\b\u0002\u00106\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\u001e\b\u0002\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u00162\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u00107\u001a\u0002082\n\b\u0002\u0010%\u001a\u0004\u0018\u000109H\u0007¢\u0006\u0002\u0010:\u001a\u0098\u0001\u0010>\u001a\u00020\u00112\u0011\u00105\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0013\b\u0002\u00106\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\u001e\b\u0002\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u00162\b\b\u0002\u0010?\u001a\u00020\u00012\b\b\u0002\u0010;\u001a\u00020\u00012\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u00107\u001a\u0002082\n\b\u0002\u0010%\u001a\u0004\u0018\u000109H\u0007ø\u0001\u0000¢\u0006\u0004\b@\u0010A\u001a\u007f\u0010B\u001a\u00020\u00112\u0011\u00105\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0013\b\u0002\u00106\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\u001e\b\u0002\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u00162\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u00107\u001a\u0002082\n\b\u0002\u0010%\u001a\u0004\u0018\u000109H\u0007¢\u0006\u0002\u0010:\u001a\u0098\u0001\u0010B\u001a\u00020\u00112\u0011\u00105\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0013\b\u0002\u00106\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\u001e\b\u0002\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u00162\b\b\u0002\u0010?\u001a\u00020\u00012\b\b\u0002\u0010;\u001a\u00020\u00012\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u00107\u001a\u0002082\n\b\u0002\u0010%\u001a\u0004\u0018\u000109H\u0007ø\u0001\u0000¢\u0006\u0004\bC\u0010A\u001a\u0092\u0001\u0010D\u001a\u00020\u00112\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0011\u00105\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020H2\u0011\u00106\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u00162\u0006\u0010;\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\"2\u0006\u00107\u001a\u0002082\b\u0010%\u001a\u0004\u0018\u000109H\u0003ø\u0001\u0000¢\u0006\u0004\bI\u0010J\u001a\u007f\u0010K\u001a\u00020\u00112\u0011\u00105\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0013\b\u0002\u00106\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\u001e\b\u0002\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u00162\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u00107\u001a\u0002082\n\b\u0002\u0010%\u001a\u0004\u0018\u000109H\u0007¢\u0006\u0002\u0010:\u001a\u008e\u0001\u0010K\u001a\u00020\u00112\u0011\u00105\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0013\b\u0002\u00106\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\u001e\b\u0002\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u00162\b\b\u0002\u0010;\u001a\u00020\u00012\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u00107\u001a\u0002082\n\b\u0002\u0010%\u001a\u0004\u0018\u000109H\u0007ø\u0001\u0000¢\u0006\u0004\bL\u0010=\u001a£\u0001\u0010M\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020\u001c2\u0006\u0010Q\u001a\u00020\u001c2\u0006\u0010R\u001a\u00020\u001c2\u0011\u00105\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\u0006\u0010E\u001a\u00020F2\u0006\u0010S\u001a\u0002012\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020H2\u0011\u00106\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u0015H\u0003ø\u0001\u0000¢\u0006\u0004\b[\u0010\\\u001aµ\u0001\u0010]\u001a\u00020\u00112\b\b\u0002\u0010\u0017\u001a\u00020\u00182\u0011\u00105\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\u0006\u0010E\u001a\u00020F2\u0006\u0010X\u001a\u00020\u00012\u0011\u0010^\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\u0006\u0010_\u001a\u00020F2\u0011\u00106\u001a\r\u0012\u0004\u0012\u00020\u00110\u001a¢\u0006\u0002\b\u00152\u001c\u0010\u0012\u001a\u0018\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u0013¢\u0006\u0002\b\u0015¢\u0006\u0002\b\u00162\u0006\u0010?\u001a\u00020\u00012\u0006\u0010;\u001a\u00020\u00012\u0006\u0010!\u001a\u00020\"2\u0006\u00107\u001a\u0002082\b\u0010%\u001a\u0004\u0018\u000109H\u0003ø\u0001\u0000¢\u0006\u0004\b`\u0010a\u001a+\u0010b\u001a\u00020/2\b\b\u0002\u00100\u001a\u0002012\b\b\u0002\u00102\u001a\u0002012\b\b\u0002\u00103\u001a\u000201H\u0007¢\u0006\u0002\u0010c\u001a+\u0010d\u001a\u00020e2\b\b\u0002\u00100\u001a\u0002012\b\b\u0002\u00102\u001a\u0002012\b\b\u0002\u00103\u001a\u000201H\u0007¢\u0006\u0002\u0010f\u001a>\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020e2\u0006\u0010j\u001a\u0002012\u000e\u0010k\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010l2\u000e\u0010m\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010nH\u0082@¢\u0006\u0002\u0010o\u001a>\u0010p\u001a\u00020h2\u0006\u0010i\u001a\u00020/2\u0006\u0010j\u001a\u0002012\u000e\u0010k\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010l2\u000e\u0010m\u001a\n\u0012\u0004\u0012\u000201\u0018\u00010nH\u0082@¢\u0006\u0002\u0010q\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0016\u0010\u0003\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0002\u001a\u0004\b\u0004\u0010\u0005\"\u0010\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\t\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006r²\u0006\n\u0010s\u001a\u000201X\u008a\u0084\u0002²\u0006\n\u0010t\u001a\u00020\u001cX\u008a\u0084\u0002"}, d2 = {"BottomAppBarHorizontalPadding", "Landroidx/compose/ui/unit/Dp;", "F", "BottomAppBarVerticalPadding", "getBottomAppBarVerticalPadding", "()F", "FABHorizontalPadding", "FABVerticalPadding", "LargeTitleBottomPadding", "MediumTitleBottomPadding", "TopAppBarHorizontalPadding", "TopAppBarTitleInset", "TopTitleAlphaEasing", "Landroidx/compose/animation/core/CubicBezierEasing;", "getTopTitleAlphaEasing", "()Landroidx/compose/animation/core/CubicBezierEasing;", "BottomAppBar", "", "actions", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/RowScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "modifier", "Landroidx/compose/ui/Modifier;", "floatingActionButton", "Lkotlin/Function0;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "contentColor", "tonalElevation", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "BottomAppBar-Snr_uVM", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;JJFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/runtime/Composer;II)V", "scrollBehavior", "Landroidx/compose/material3/BottomAppBarScrollBehavior;", "BottomAppBar-qhFBPw4", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;JJFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/BottomAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V", "content", "BottomAppBar-1oL4kX8", "(Landroidx/compose/ui/Modifier;JJFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "BottomAppBar-e-3WI5M", "(Landroidx/compose/ui/Modifier;JJFLandroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/BottomAppBarScrollBehavior;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "BottomAppBarState", "Landroidx/compose/material3/BottomAppBarState;", "initialHeightOffsetLimit", "", "initialHeightOffset", "initialContentOffset", "CenterAlignedTopAppBar", "title", "navigationIcon", "colors", "Landroidx/compose/material3/TopAppBarColors;", "Landroidx/compose/material3/TopAppBarScrollBehavior;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V", "expandedHeight", "CenterAlignedTopAppBar-GHTll3U", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V", "LargeTopAppBar", "collapsedHeight", "LargeTopAppBar-oKE7A98", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V", "MediumTopAppBar", "MediumTopAppBar-oKE7A98", "SingleRowTopAppBar", "titleTextStyle", "Landroidx/compose/ui/text/TextStyle;", "centeredTitle", "", "SingleRowTopAppBar-cJHQLPU", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/TextStyle;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;II)V", "TopAppBar", "TopAppBar-GHTll3U", "TopAppBarLayout", "scrolledOffset", "Landroidx/compose/material3/ScrolledOffset;", "navigationIconContentColor", "titleContentColor", "actionIconContentColor", "titleAlpha", "titleVerticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "titleHorizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "titleBottomPadding", "", "hideTitleSemantics", "TopAppBarLayout-kXwM9vE", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/ScrolledOffset;JJJLkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/TextStyle;FLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/foundation/layout/Arrangement$Horizontal;IZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "TwoRowsTopAppBar", "smallTitle", "smallTitleTextStyle", "TwoRowsTopAppBar-nS6u9G4", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/TextStyle;FLkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/material3/TopAppBarColors;Landroidx/compose/material3/TopAppBarScrollBehavior;Landroidx/compose/runtime/Composer;III)V", "rememberBottomAppBarState", "(FFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/BottomAppBarState;", "rememberTopAppBarState", "Landroidx/compose/material3/TopAppBarState;", "(FFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/TopAppBarState;", "settleAppBar", "Landroidx/compose/ui/unit/Velocity;", "state", "velocity", "flingAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "snapAnimationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "(Landroidx/compose/material3/TopAppBarState;FLandroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "settleAppBarBottom", "(Landroidx/compose/material3/BottomAppBarState;FLandroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3_release", "colorTransitionFraction", "appBarContainerColor"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AppBarKt {
    private static final float BottomAppBarHorizontalPadding = 0.0f;
    private static final float BottomAppBarVerticalPadding = 0.0f;
    private static final float FABHorizontalPadding = 0.0f;
    private static final float FABVerticalPadding = 0.0f;
    private static final float LargeTitleBottomPadding = 0.0f;
    private static final float MediumTitleBottomPadding = 0.0f;
    private static final float TopAppBarHorizontalPadding = 0.0f;
    private static final float TopAppBarTitleInset = 0.0f;
    private static final androidx.compose.animation.core.CubicBezierEasing TopTitleAlphaEasing = null;

    static {
            r0 = 16
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r2 = 12
            float r2 = (float) r2
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            float r1 = r1 - r3
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.AppBarKt.BottomAppBarHorizontalPadding = r1
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            float r3 = r3 - r4
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
            androidx.compose.material3.AppBarKt.BottomAppBarVerticalPadding = r3
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r4 = r4 - r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
            androidx.compose.material3.AppBarKt.FABHorizontalPadding = r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            float r1 = r1 - r3
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.AppBarKt.FABVerticalPadding = r1
            androidx.compose.animation.core.CubicBezierEasing r1 = new androidx.compose.animation.core.CubicBezierEasing
            r2 = 0
            r3 = 1041865114(0x3e19999a, float:0.15)
            r4 = 1061997773(0x3f4ccccd, float:0.8)
            r1.<init>(r4, r2, r4, r3)
            androidx.compose.material3.AppBarKt.TopTitleAlphaEasing = r1
            r1 = 24
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.AppBarKt.MediumTitleBottomPadding = r1
            r1 = 28
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.AppBarKt.LargeTitleBottomPadding = r1
            r1 = 4
            float r1 = (float) r1
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r1)
            androidx.compose.material3.AppBarKt.TopAppBarHorizontalPadding = r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            float r0 = r0 - r1
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.AppBarKt.TopAppBarTitleInset = r0
            return
    }

    /* renamed from: BottomAppBar-1oL4kX8  reason: not valid java name */
    public static final void m1444BottomAppBar1oL4kX8(androidx.compose.ui.Modifier r24, long r25, long r27, float r29, androidx.compose.foundation.layout.PaddingValues r30, androidx.compose.foundation.layout.WindowInsets r31, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r32, androidx.compose.runtime.Composer r33, int r34, int r35) {
            r10 = r34
            r0 = -1391700845(0xffffffffad0c5493, float:-7.976858E-12)
            r1 = r33
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(BottomAppBar)P(4,0:c#ui.graphics.Color,2:c#ui.graphics.Color,5:c#ui.unit.Dp,3,6)807@39959L14,808@40001L31,811@40227L12,814@40294L302:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r35 & 1
            if (r2 == 0) goto L1a
            r3 = r10 | 6
            r4 = r3
            r3 = r24
            goto L2e
        L1a:
            r3 = r10 & 6
            if (r3 != 0) goto L2b
            r3 = r24
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L28
            r4 = 4
            goto L29
        L28:
            r4 = 2
        L29:
            r4 = r4 | r10
            goto L2e
        L2b:
            r3 = r24
            r4 = r10
        L2e:
            r5 = r10 & 48
            if (r5 != 0) goto L47
            r5 = r35 & 2
            if (r5 != 0) goto L41
            r5 = r25
            boolean r7 = r1.changed(r5)
            if (r7 == 0) goto L43
            r7 = 32
            goto L45
        L41:
            r5 = r25
        L43:
            r7 = 16
        L45:
            r4 = r4 | r7
            goto L49
        L47:
            r5 = r25
        L49:
            r7 = r10 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L62
            r7 = r35 & 4
            if (r7 != 0) goto L5c
            r7 = r27
            boolean r9 = r1.changed(r7)
            if (r9 == 0) goto L5e
            r9 = 256(0x100, float:3.59E-43)
            goto L60
        L5c:
            r7 = r27
        L5e:
            r9 = 128(0x80, float:1.8E-43)
        L60:
            r4 = r4 | r9
            goto L64
        L62:
            r7 = r27
        L64:
            r9 = r35 & 8
            if (r9 == 0) goto L6b
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L7e
        L6b:
            r11 = r10 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L7e
            r11 = r29
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L7a
            r12 = 2048(0x800, float:2.87E-42)
            goto L7c
        L7a:
            r12 = 1024(0x400, float:1.435E-42)
        L7c:
            r4 = r4 | r12
            goto L80
        L7e:
            r11 = r29
        L80:
            r12 = r35 & 16
            if (r12 == 0) goto L87
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L9a
        L87:
            r13 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L9a
            r13 = r30
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto L96
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L96:
            r14 = 8192(0x2000, float:1.148E-41)
        L98:
            r4 = r4 | r14
            goto L9c
        L9a:
            r13 = r30
        L9c:
            r14 = 196608(0x30000, float:2.75506E-40)
            r14 = r14 & r10
            if (r14 != 0) goto Lb6
            r14 = r35 & 32
            if (r14 != 0) goto Lb0
            r14 = r31
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto Lb2
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb4
        Lb0:
            r14 = r31
        Lb2:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb4:
            r4 = r4 | r15
            goto Lb8
        Lb6:
            r14 = r31
        Lb8:
            r15 = r35 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r15 == 0) goto Lc1
            r4 = r4 | r16
            goto Ld5
        Lc1:
            r15 = r10 & r16
            if (r15 != 0) goto Ld5
            r15 = r32
            boolean r17 = r1.changedInstance(r15)
            if (r17 == 0) goto Ld0
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld2
        Ld0:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld2:
            r4 = r4 | r17
            goto Ld7
        Ld5:
            r15 = r32
        Ld7:
            r17 = 599187(0x92493, float:8.3964E-40)
            r0 = r4 & r17
            r3 = 599186(0x92492, float:8.39638E-40)
            if (r0 != r3) goto Lef
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto Le8
            goto Lef
        Le8:
            r1.skipToGroupEnd()
            r2 = r24
            goto L1b4
        Lef:
            r1.startDefaults()
            r0 = r10 & 1
            r3 = -458753(0xfffffffffff8ffff, float:NaN)
            if (r0 == 0) goto L11b
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto L100
            goto L11b
        L100:
            r1.skipToGroupEnd()
            r0 = r35 & 2
            if (r0 == 0) goto L109
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        L109:
            r0 = r35 & 4
            if (r0 == 0) goto L10f
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        L10f:
            r0 = r35 & 32
            if (r0 == 0) goto L114
            r4 = r4 & r3
        L114:
            r0 = r24
        L116:
            r9 = r4
            r2 = r11
            r3 = r13
            r4 = r14
            goto L164
        L11b:
            if (r2 == 0) goto L122
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L124
        L122:
            r0 = r24
        L124:
            r2 = r35 & 2
            r3 = 6
            if (r2 == 0) goto L131
            androidx.compose.material3.BottomAppBarDefaults r2 = androidx.compose.material3.BottomAppBarDefaults.INSTANCE
            long r5 = r2.getContainerColor(r1, r3)
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        L131:
            r2 = r35 & 4
            if (r2 == 0) goto L140
            int r2 = r4 >> 3
            r2 = r2 & 14
            long r7 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r5, r1, r2)
            r2 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
            r4 = r2
        L140:
            if (r9 == 0) goto L149
            androidx.compose.material3.BottomAppBarDefaults r2 = androidx.compose.material3.BottomAppBarDefaults.INSTANCE
            float r2 = r2.m1469getContainerElevationD9Ej5fM()
            r11 = r2
        L149:
            if (r12 == 0) goto L152
            androidx.compose.material3.BottomAppBarDefaults r2 = androidx.compose.material3.BottomAppBarDefaults.INSTANCE
            androidx.compose.foundation.layout.PaddingValues r2 = r2.getContentPadding()
            r13 = r2
        L152:
            r2 = r35 & 32
            if (r2 == 0) goto L116
            androidx.compose.material3.BottomAppBarDefaults r2 = androidx.compose.material3.BottomAppBarDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r2 = r2.getWindowInsets(r1, r3)
            r3 = -458753(0xfffffffffff8ffff, float:NaN)
            r4 = r4 & r3
            r9 = r4
            r3 = r13
            r4 = r2
            r2 = r11
        L164:
            r1.endDefaults()
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L176
            r11 = -1
            java.lang.String r12 = "androidx.compose.material3.BottomAppBar (AppBar.kt:814)"
            r13 = -1391700845(0xffffffffad0c5493, float:-7.976858E-12)
            androidx.compose.runtime.ComposerKt.traceEventStart(r13, r9, r11, r12)
        L176:
            r11 = r9 & 14
            r11 = r11 | r16
            r12 = r9 & 112(0x70, float:1.57E-43)
            r11 = r11 | r12
            r12 = r9 & 896(0x380, float:1.256E-42)
            r11 = r11 | r12
            r12 = r9 & 7168(0x1c00, float:1.0045E-41)
            r11 = r11 | r12
            r12 = 57344(0xe000, float:8.0356E-41)
            r12 = r12 & r9
            r11 = r11 | r12
            r12 = 458752(0x70000, float:6.42848E-40)
            r12 = r12 & r9
            r11 = r11 | r12
            r12 = 29360128(0x1c00000, float:7.052966E-38)
            int r9 = r9 << 3
            r9 = r9 & r12
            r22 = r11 | r9
            r23 = 0
            r19 = 0
            r11 = r0
            r12 = r5
            r14 = r7
            r16 = r2
            r17 = r3
            r18 = r4
            r20 = r32
            r21 = r1
            m1446BottomAppBare3WI5M(r11, r12, r14, r16, r17, r18, r19, r20, r21, r22, r23)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L1b0
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1b0:
            r11 = r2
            r13 = r3
            r14 = r4
            r2 = r0
        L1b4:
            androidx.compose.runtime.ScopeUpdateScope r12 = r1.endRestartGroup()
            if (r12 == 0) goto L1d1
            androidx.compose.material3.AppBarKt$BottomAppBar$4 r15 = new androidx.compose.material3.AppBarKt$BottomAppBar$4
            r0 = r15
            r1 = r2
            r2 = r5
            r4 = r7
            r6 = r11
            r7 = r13
            r8 = r14
            r9 = r32
            r10 = r34
            r11 = r35
            r0.<init>(r1, r2, r4, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15
            r12.updateScope(r15)
        L1d1:
            return
    }

    /* renamed from: BottomAppBar-Snr_uVM  reason: not valid java name */
    public static final void m1445BottomAppBarSnr_uVM(kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r31, androidx.compose.ui.Modifier r32, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r33, long r34, long r36, float r38, androidx.compose.foundation.layout.PaddingValues r39, androidx.compose.foundation.layout.WindowInsets r40, androidx.compose.runtime.Composer r41, int r42, int r43) {
            r11 = r42
            r12 = r43
            r0 = 2141738945(0x7fa857c1, float:NaN)
            r1 = r41
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(BottomAppBar)P(!1,5,4,1:c#ui.graphics.Color,2:c#ui.graphics.Color,6:c#ui.unit.Dp)678@33855L14,679@33897L31,682@34123L12,684@34145L355:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r12 & 1
            if (r2 == 0) goto L1c
            r2 = r11 | 6
            r3 = r2
            r2 = r31
            goto L30
        L1c:
            r2 = r11 & 6
            if (r2 != 0) goto L2d
            r2 = r31
            boolean r3 = r1.changedInstance(r2)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r11
            goto L30
        L2d:
            r2 = r31
            r3 = r11
        L30:
            r4 = r12 & 2
            if (r4 == 0) goto L37
            r3 = r3 | 48
            goto L4a
        L37:
            r5 = r11 & 48
            if (r5 != 0) goto L4a
            r5 = r32
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L46
            r6 = 32
            goto L48
        L46:
            r6 = 16
        L48:
            r3 = r3 | r6
            goto L4c
        L4a:
            r5 = r32
        L4c:
            r6 = r12 & 4
            if (r6 == 0) goto L53
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r7 = r11 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L66
            r7 = r33
            boolean r8 = r1.changedInstance(r7)
            if (r8 == 0) goto L62
            r8 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r8 = 128(0x80, float:1.8E-43)
        L64:
            r3 = r3 | r8
            goto L68
        L66:
            r7 = r33
        L68:
            r8 = r11 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L81
            r8 = r12 & 8
            if (r8 != 0) goto L7b
            r8 = r34
            boolean r10 = r1.changed(r8)
            if (r10 == 0) goto L7d
            r10 = 2048(0x800, float:2.87E-42)
            goto L7f
        L7b:
            r8 = r34
        L7d:
            r10 = 1024(0x400, float:1.435E-42)
        L7f:
            r3 = r3 | r10
            goto L83
        L81:
            r8 = r34
        L83:
            r10 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L9a
            r10 = r12 & 16
            r13 = r36
            if (r10 != 0) goto L96
            boolean r10 = r1.changed(r13)
            if (r10 == 0) goto L96
            r10 = 16384(0x4000, float:2.2959E-41)
            goto L98
        L96:
            r10 = 8192(0x2000, float:1.148E-41)
        L98:
            r3 = r3 | r10
            goto L9c
        L9a:
            r13 = r36
        L9c:
            r10 = r12 & 32
            r15 = 196608(0x30000, float:2.75506E-40)
            if (r10 == 0) goto La4
            r3 = r3 | r15
            goto Lb7
        La4:
            r15 = r15 & r11
            if (r15 != 0) goto Lb7
            r15 = r38
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto Lb2
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb4
        Lb2:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb4:
            r3 = r3 | r16
            goto Lb9
        Lb7:
            r15 = r38
        Lb9:
            r16 = r12 & 64
            r17 = 1572864(0x180000, float:2.204052E-39)
            if (r16 == 0) goto Lc4
            r3 = r3 | r17
            r0 = r39
            goto Ld7
        Lc4:
            r17 = r11 & r17
            r0 = r39
            if (r17 != 0) goto Ld7
            boolean r18 = r1.changed(r0)
            if (r18 == 0) goto Ld3
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto Ld5
        Ld3:
            r18 = 524288(0x80000, float:7.34684E-40)
        Ld5:
            r3 = r3 | r18
        Ld7:
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            r18 = r11 & r18
            if (r18 != 0) goto Lf3
            r0 = r12 & 128(0x80, float:1.8E-43)
            if (r0 != 0) goto Lec
            r0 = r40
            boolean r18 = r1.changed(r0)
            if (r18 == 0) goto Lee
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf0
        Lec:
            r0 = r40
        Lee:
            r18 = 4194304(0x400000, float:5.877472E-39)
        Lf0:
            r3 = r3 | r18
            goto Lf5
        Lf3:
            r0 = r40
        Lf5:
            r18 = 4793491(0x492493, float:6.717112E-39)
            r0 = r3 & r18
            r2 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r2) goto L114
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto L106
            goto L114
        L106:
            r1.skipToGroupEnd()
            r10 = r40
            r2 = r5
            r3 = r7
            r4 = r8
            r6 = r13
            r8 = r15
            r9 = r39
            goto L1f2
        L114:
            r1.startDefaults()
            r0 = r11 & 1
            r2 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r18 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L144
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto L128
            goto L144
        L128:
            r1.skipToGroupEnd()
            r0 = r12 & 8
            if (r0 == 0) goto L131
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L131:
            r0 = r12 & 16
            if (r0 == 0) goto L137
            r3 = r3 & r18
        L137:
            r0 = r12 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L13c
            r3 = r3 & r2
        L13c:
            r4 = r39
            r6 = r40
        L140:
            r10 = r3
            r2 = r13
        L142:
            r0 = r15
            goto L193
        L144:
            if (r4 == 0) goto L14b
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r5 = r0
        L14b:
            if (r6 == 0) goto L14f
            r0 = 0
            r7 = r0
        L14f:
            r0 = r12 & 8
            r4 = 6
            if (r0 == 0) goto L15c
            androidx.compose.material3.BottomAppBarDefaults r0 = androidx.compose.material3.BottomAppBarDefaults.INSTANCE
            long r8 = r0.getContainerColor(r1, r4)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L15c:
            r0 = r12 & 16
            if (r0 == 0) goto L16b
            int r0 = r3 >> 9
            r0 = r0 & 14
            long r13 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r8, r1, r0)
            r0 = r3 & r18
            r3 = r0
        L16b:
            if (r10 == 0) goto L174
            androidx.compose.material3.BottomAppBarDefaults r0 = androidx.compose.material3.BottomAppBarDefaults.INSTANCE
            float r0 = r0.m1469getContainerElevationD9Ej5fM()
            r15 = r0
        L174:
            if (r16 == 0) goto L17d
            androidx.compose.material3.BottomAppBarDefaults r0 = androidx.compose.material3.BottomAppBarDefaults.INSTANCE
            androidx.compose.foundation.layout.PaddingValues r0 = r0.getContentPadding()
            goto L17f
        L17d:
            r0 = r39
        L17f:
            r6 = r12 & 128(0x80, float:1.8E-43)
            if (r6 == 0) goto L18f
            androidx.compose.material3.BottomAppBarDefaults r6 = androidx.compose.material3.BottomAppBarDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r4 = r6.getWindowInsets(r1, r4)
            r3 = r3 & r2
            r10 = r3
            r6 = r4
            r2 = r13
            r4 = r0
            goto L142
        L18f:
            r6 = r40
            r4 = r0
            goto L140
        L193:
            r1.endDefaults()
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L1a5
            r13 = -1
            java.lang.String r14 = "androidx.compose.material3.BottomAppBar (AppBar.kt:684)"
            r15 = 2141738945(0x7fa857c1, float:NaN)
            androidx.compose.runtime.ComposerKt.traceEventStart(r15, r10, r13, r14)
        L1a5:
            r13 = r10 & 14
            r14 = 100663296(0x6000000, float:2.4074124E-35)
            r13 = r13 | r14
            r14 = r10 & 112(0x70, float:1.57E-43)
            r13 = r13 | r14
            r14 = r10 & 896(0x380, float:1.256E-42)
            r13 = r13 | r14
            r14 = r10 & 7168(0x1c00, float:1.0045E-41)
            r13 = r13 | r14
            r14 = 57344(0xe000, float:8.0356E-41)
            r14 = r14 & r10
            r13 = r13 | r14
            r14 = 458752(0x70000, float:6.42848E-40)
            r14 = r14 & r10
            r13 = r13 | r14
            r14 = 3670016(0x380000, float:5.142788E-39)
            r14 = r14 & r10
            r13 = r13 | r14
            r14 = 29360128(0x1c00000, float:7.052966E-38)
            r10 = r10 & r14
            r25 = r13 | r10
            r26 = 0
            r23 = 0
            r13 = r31
            r14 = r5
            r15 = r7
            r16 = r8
            r18 = r2
            r20 = r0
            r21 = r4
            r22 = r6
            r24 = r1
            m1447BottomAppBarqhFBPw4(r13, r14, r15, r16, r18, r20, r21, r22, r23, r24, r25, r26)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L1e5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1e5:
            r10 = r6
            r27 = r8
            r8 = r0
            r9 = r4
            r29 = r2
            r2 = r5
            r3 = r7
            r4 = r27
            r6 = r29
        L1f2:
            androidx.compose.runtime.ScopeUpdateScope r13 = r1.endRestartGroup()
            if (r13 == 0) goto L209
            androidx.compose.material3.AppBarKt$BottomAppBar$1 r14 = new androidx.compose.material3.AppBarKt$BottomAppBar$1
            r0 = r14
            r1 = r31
            r11 = r42
            r12 = r43
            r0.<init>(r1, r2, r3, r4, r6, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L209:
            return
    }

    /* renamed from: BottomAppBar-e-3WI5M  reason: not valid java name */
    public static final void m1446BottomAppBare3WI5M(androidx.compose.ui.Modifier r35, long r36, long r38, float r40, androidx.compose.foundation.layout.PaddingValues r41, androidx.compose.foundation.layout.WindowInsets r42, androidx.compose.material3.BottomAppBarScrollBehavior r43, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r44, androidx.compose.runtime.Composer r45, int r46, int r47) {
            r10 = r44
            r11 = r46
            r12 = r47
            r0 = 422438773(0x192de775, float:8.990633E-24)
            r1 = r45
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(BottomAppBar)P(4,0:c#ui.graphics.Color,2:c#ui.graphics.Color,6:c#ui.unit.Dp,3,7,5)860@42630L14,861@42672L31,864@42898L12,896@44292L5,899@44363L596,911@45008L364,891@44025L1347:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r12 & 1
            if (r2 == 0) goto L1e
            r3 = r11 | 6
            r4 = r3
            r3 = r35
            goto L32
        L1e:
            r3 = r11 & 6
            if (r3 != 0) goto L2f
            r3 = r35
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L2c
            r4 = 4
            goto L2d
        L2c:
            r4 = 2
        L2d:
            r4 = r4 | r11
            goto L32
        L2f:
            r3 = r35
            r4 = r11
        L32:
            r5 = r11 & 48
            if (r5 != 0) goto L4b
            r5 = r12 & 2
            if (r5 != 0) goto L45
            r5 = r36
            boolean r7 = r1.changed(r5)
            if (r7 == 0) goto L47
            r7 = 32
            goto L49
        L45:
            r5 = r36
        L47:
            r7 = 16
        L49:
            r4 = r4 | r7
            goto L4d
        L4b:
            r5 = r36
        L4d:
            r7 = r11 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L66
            r7 = r12 & 4
            if (r7 != 0) goto L60
            r7 = r38
            boolean r9 = r1.changed(r7)
            if (r9 == 0) goto L62
            r9 = 256(0x100, float:3.59E-43)
            goto L64
        L60:
            r7 = r38
        L62:
            r9 = 128(0x80, float:1.8E-43)
        L64:
            r4 = r4 | r9
            goto L68
        L66:
            r7 = r38
        L68:
            r9 = r12 & 8
            if (r9 == 0) goto L6f
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r13 = r11 & 3072(0xc00, float:4.305E-42)
            if (r13 != 0) goto L82
            r13 = r40
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto L7e
            r14 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r14 = 1024(0x400, float:1.435E-42)
        L80:
            r4 = r4 | r14
            goto L84
        L82:
            r13 = r40
        L84:
            r14 = r12 & 16
            if (r14 == 0) goto L8b
            r4 = r4 | 24576(0x6000, float:3.4438E-41)
            goto L9f
        L8b:
            r15 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r15 != 0) goto L9f
            r15 = r41
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto L9a
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r16 = 8192(0x2000, float:1.148E-41)
        L9c:
            r4 = r4 | r16
            goto La1
        L9f:
            r15 = r41
        La1:
            r16 = 196608(0x30000, float:2.75506E-40)
            r16 = r11 & r16
            if (r16 != 0) goto Lbb
            r16 = r12 & 32
            r0 = r42
            if (r16 != 0) goto Lb6
            boolean r17 = r1.changed(r0)
            if (r17 == 0) goto Lb6
            r17 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r17 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r4 = r4 | r17
            goto Lbd
        Lbb:
            r0 = r42
        Lbd:
            r17 = r12 & 64
            r18 = 1572864(0x180000, float:2.204052E-39)
            if (r17 == 0) goto Lc8
            r4 = r4 | r18
            r0 = r43
            goto Ldb
        Lc8:
            r18 = r11 & r18
            r0 = r43
            if (r18 != 0) goto Ldb
            boolean r18 = r1.changed(r0)
            if (r18 == 0) goto Ld7
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto Ld9
        Ld7:
            r18 = 524288(0x80000, float:7.34684E-40)
        Ld9:
            r4 = r4 | r18
        Ldb:
            r0 = r12 & 128(0x80, float:1.8E-43)
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le4
            r4 = r4 | r18
            goto Lf4
        Le4:
            r0 = r11 & r18
            if (r0 != 0) goto Lf4
            boolean r0 = r1.changedInstance(r10)
            if (r0 == 0) goto Lf1
            r0 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf3
        Lf1:
            r0 = 4194304(0x400000, float:5.877472E-39)
        Lf3:
            r4 = r4 | r0
        Lf4:
            r0 = 4793491(0x492493, float:6.717112E-39)
            r0 = r0 & r4
            r3 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r3) goto L113
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto L104
            goto L113
        L104:
            r1.skipToGroupEnd()
            r26 = r35
            r9 = r43
            r2 = r5
            r4 = r7
            r6 = r13
            r7 = r15
            r8 = r42
            goto L2ca
        L113:
            r1.startDefaults()
            r0 = r11 & 1
            r19 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = 6
            if (r0 == 0) goto L144
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto L125
            goto L144
        L125:
            r1.skipToGroupEnd()
            r0 = r12 & 2
            if (r0 == 0) goto L12e
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        L12e:
            r0 = r12 & 4
            if (r0 == 0) goto L134
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        L134:
            r0 = r12 & 32
            if (r0 == 0) goto L13a
            r4 = r4 & r19
        L13a:
            r0 = r35
            r9 = r42
            r2 = r13
            r13 = r4
            r4 = r15
        L141:
            r15 = r43
            goto L18f
        L144:
            if (r2 == 0) goto L14b
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L14d
        L14b:
            r0 = r35
        L14d:
            r2 = r12 & 2
            if (r2 == 0) goto L159
            androidx.compose.material3.BottomAppBarDefaults r2 = androidx.compose.material3.BottomAppBarDefaults.INSTANCE
            long r5 = r2.getContainerColor(r1, r3)
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        L159:
            r2 = r12 & 4
            if (r2 == 0) goto L167
            int r2 = r4 >> 3
            r2 = r2 & 14
            long r7 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r5, r1, r2)
            r4 = r4 & (-897(0xfffffffffffffc7f, float:NaN))
        L167:
            if (r9 == 0) goto L170
            androidx.compose.material3.BottomAppBarDefaults r2 = androidx.compose.material3.BottomAppBarDefaults.INSTANCE
            float r2 = r2.m1469getContainerElevationD9Ej5fM()
            r13 = r2
        L170:
            if (r14 == 0) goto L179
            androidx.compose.material3.BottomAppBarDefaults r2 = androidx.compose.material3.BottomAppBarDefaults.INSTANCE
            androidx.compose.foundation.layout.PaddingValues r2 = r2.getContentPadding()
            r15 = r2
        L179:
            r2 = r12 & 32
            if (r2 == 0) goto L186
            androidx.compose.material3.BottomAppBarDefaults r2 = androidx.compose.material3.BottomAppBarDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r2 = r2.getWindowInsets(r1, r3)
            r4 = r4 & r19
            goto L188
        L186:
            r2 = r42
        L188:
            r9 = r2
            r2 = r13
            r13 = r4
            r4 = r15
            if (r17 == 0) goto L141
            r15 = 0
        L18f:
            r1.endDefaults()
            boolean r14 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r14 == 0) goto L1a1
            r14 = -1
            java.lang.String r3 = "androidx.compose.material3.BottomAppBar (AppBar.kt:867)"
            r11 = 422438773(0x192de775, float:8.990633E-24)
            androidx.compose.runtime.ComposerKt.traceEventStart(r11, r13, r14, r3)
        L1a1:
            r3 = 1393560009(0x531009c9, float:6.1863946E11)
            r1.startReplaceGroup(r3)
            java.lang.String r3 = "874@43358L55,874@43335L78,875@43447L289"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r3)
            r3 = 3670016(0x380000, float:5.142788E-39)
            java.lang.String r11 = "CC(remember):AppBar.kt#9igjgp"
            if (r15 == 0) goto L233
            boolean r16 = r15.isPinned()
            if (r16 != 0) goto L233
            androidx.compose.ui.Modifier$Companion r16 = androidx.compose.ui.Modifier.Companion
            androidx.compose.foundation.gestures.Orientation r23 = androidx.compose.foundation.gestures.Orientation.Vertical
            r14 = 1393566103(0x53102197, float:6.1903883E11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r14, r11)
            r14 = r13 & r3
            r3 = 1048576(0x100000, float:1.469368E-39)
            if (r14 != r3) goto L1ca
            r3 = 1
            goto L1cb
        L1ca:
            r3 = 0
        L1cb:
            java.lang.Object r12 = r1.rememberedValue()
            if (r3 != 0) goto L1d9
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r12 != r3) goto L1e4
        L1d9:
            androidx.compose.material3.AppBarKt$BottomAppBar$appBarDragModifier$1$1 r3 = new androidx.compose.material3.AppBarKt$BottomAppBar$appBarDragModifier$1$1
            r3.<init>(r15)
            r12 = r3
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            r1.updateRememberedValue(r12)
        L1e4:
            kotlin.jvm.functions.Function1 r12 = (kotlin.jvm.functions.Function1) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r3 = 0
            androidx.compose.foundation.gestures.DraggableState r22 = androidx.compose.foundation.gestures.DraggableKt.rememberDraggableState(r12, r1, r3)
            r21 = r16
            androidx.compose.ui.Modifier r21 = (androidx.compose.ui.Modifier) r21
            r12 = 1393569185(0x53102da1, float:6.192408E11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r12, r11)
            r12 = 1048576(0x100000, float:1.469368E-39)
            if (r14 != r12) goto L1fe
            r12 = 1
            goto L1ff
        L1fe:
            r12 = r3
        L1ff:
            java.lang.Object r14 = r1.rememberedValue()
            if (r12 != 0) goto L20d
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r14 != r12) goto L219
        L20d:
            androidx.compose.material3.AppBarKt$BottomAppBar$appBarDragModifier$2$1 r12 = new androidx.compose.material3.AppBarKt$BottomAppBar$appBarDragModifier$2$1
            r14 = 0
            r12.<init>(r15, r14)
            r14 = r12
            kotlin.jvm.functions.Function3 r14 = (kotlin.jvm.functions.Function3) r14
            r1.updateRememberedValue(r14)
        L219:
            r28 = r14
            kotlin.jvm.functions.Function3 r28 = (kotlin.jvm.functions.Function3) r28
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            r30 = 188(0xbc, float:2.63E-43)
            r31 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r29 = 0
            androidx.compose.ui.Modifier r12 = androidx.compose.foundation.gestures.DraggableKt.draggable$default(r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31)
            goto L238
        L233:
            r3 = 0
            androidx.compose.ui.Modifier$Companion r12 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r12 = (androidx.compose.ui.Modifier) r12
        L238:
            r1.endReplaceGroup()
            androidx.compose.material3.tokens.BottomAppBarTokens r14 = androidx.compose.material3.tokens.BottomAppBarTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r14 = r14.getContainerShape()
            r3 = 6
            androidx.compose.ui.graphics.Shape r14 = androidx.compose.material3.ShapesKt.getValue(r14, r1, r3)
            r3 = 1393598804(0x5310a154, float:6.211819E11)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r1, r3, r11)
            r3 = 3670016(0x380000, float:5.142788E-39)
            r3 = r3 & r13
            r11 = 1048576(0x100000, float:1.469368E-39)
            if (r3 != r11) goto L255
            r3 = 1
            goto L256
        L255:
            r3 = 0
        L256:
            java.lang.Object r11 = r1.rememberedValue()
            if (r3 != 0) goto L264
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r11 != r3) goto L26f
        L264:
            androidx.compose.material3.AppBarKt$BottomAppBar$5$1 r3 = new androidx.compose.material3.AppBarKt$BottomAppBar$5$1
            r3.<init>(r15)
            r11 = r3
            kotlin.jvm.functions.Function3 r11 = (kotlin.jvm.functions.Function3) r11
            r1.updateRememberedValue(r11)
        L26f:
            kotlin.jvm.functions.Function3 r11 = (kotlin.jvm.functions.Function3) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r1)
            androidx.compose.ui.Modifier r3 = androidx.compose.ui.layout.LayoutModifierKt.layout(r0, r11)
            androidx.compose.ui.Modifier r3 = r3.then(r12)
            androidx.compose.material3.AppBarKt$BottomAppBar$6 r11 = new androidx.compose.material3.AppBarKt$BottomAppBar$6
            r11.<init>(r9, r4, r10)
            r12 = 54
            r26 = r0
            r0 = 1243053520(0x4a177dd0, float:2482036.0)
            r27 = r4
            r4 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r0, r4, r11, r1, r12)
            r22 = r0
            kotlin.jvm.functions.Function2 r22 = (kotlin.jvm.functions.Function2) r22
            int r0 = r13 << 3
            r4 = r0 & 896(0x380, float:1.256E-42)
            r4 = r4 | r18
            r11 = r0 & 7168(0x1c00, float:1.0045E-41)
            r4 = r4 | r11
            r11 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r11
            r24 = r4 | r0
            r25 = 96
            r20 = 0
            r21 = 0
            r13 = r3
            r0 = r15
            r15 = r5
            r17 = r7
            r19 = r2
            r23 = r1
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r13, r14, r15, r17, r19, r20, r21, r22, r23, r24, r25)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L2bd
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L2bd:
            r32 = r9
            r9 = r0
            r33 = r5
            r6 = r2
            r2 = r33
            r4 = r7
            r8 = r32
            r7 = r27
        L2ca:
            androidx.compose.runtime.ScopeUpdateScope r13 = r1.endRestartGroup()
            if (r13 == 0) goto L2e3
            androidx.compose.material3.AppBarKt$BottomAppBar$7 r14 = new androidx.compose.material3.AppBarKt$BottomAppBar$7
            r0 = r14
            r1 = r26
            r10 = r44
            r11 = r46
            r12 = r47
            r0.<init>(r1, r2, r4, r6, r7, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L2e3:
            return
    }

    /* renamed from: BottomAppBar-qhFBPw4  reason: not valid java name */
    public static final void m1447BottomAppBarqhFBPw4(kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.ui.Modifier r31, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r32, long r33, long r35, float r37, androidx.compose.foundation.layout.PaddingValues r38, androidx.compose.foundation.layout.WindowInsets r39, androidx.compose.material3.BottomAppBarScrollBehavior r40, androidx.compose.runtime.Composer r41, int r42, int r43) {
            r1 = r30
            r12 = r42
            r13 = r43
            r0 = -1044837119(0xffffffffc1b90d01, float:-23.13135)
            r2 = r41
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r3 = "C(BottomAppBar)P(!1,5,4,1:c#ui.graphics.Color,2:c#ui.graphics.Color,7:c#ui.unit.Dp!1,8)743@37109L14,744@37151L31,747@37377L12,758@37741L539,750@37455L825:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r3)
            r3 = r13 & 1
            if (r3 == 0) goto L1b
            r3 = r12 | 6
            goto L2b
        L1b:
            r3 = r12 & 6
            if (r3 != 0) goto L2a
            boolean r3 = r2.changedInstance(r1)
            if (r3 == 0) goto L27
            r3 = 4
            goto L28
        L27:
            r3 = 2
        L28:
            r3 = r3 | r12
            goto L2b
        L2a:
            r3 = r12
        L2b:
            r4 = r13 & 2
            if (r4 == 0) goto L32
            r3 = r3 | 48
            goto L45
        L32:
            r5 = r12 & 48
            if (r5 != 0) goto L45
            r5 = r31
            boolean r6 = r2.changed(r5)
            if (r6 == 0) goto L41
            r6 = 32
            goto L43
        L41:
            r6 = 16
        L43:
            r3 = r3 | r6
            goto L47
        L45:
            r5 = r31
        L47:
            r6 = r13 & 4
            if (r6 == 0) goto L4e
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L61
        L4e:
            r7 = r12 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L61
            r7 = r32
            boolean r8 = r2.changedInstance(r7)
            if (r8 == 0) goto L5d
            r8 = 256(0x100, float:3.59E-43)
            goto L5f
        L5d:
            r8 = 128(0x80, float:1.8E-43)
        L5f:
            r3 = r3 | r8
            goto L63
        L61:
            r7 = r32
        L63:
            r8 = r12 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L7c
            r8 = r13 & 8
            if (r8 != 0) goto L76
            r8 = r33
            boolean r10 = r2.changed(r8)
            if (r10 == 0) goto L78
            r10 = 2048(0x800, float:2.87E-42)
            goto L7a
        L76:
            r8 = r33
        L78:
            r10 = 1024(0x400, float:1.435E-42)
        L7a:
            r3 = r3 | r10
            goto L7e
        L7c:
            r8 = r33
        L7e:
            r10 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r10 != 0) goto L97
            r10 = r13 & 16
            if (r10 != 0) goto L91
            r10 = r35
            boolean r14 = r2.changed(r10)
            if (r14 == 0) goto L93
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L95
        L91:
            r10 = r35
        L93:
            r14 = 8192(0x2000, float:1.148E-41)
        L95:
            r3 = r3 | r14
            goto L99
        L97:
            r10 = r35
        L99:
            r14 = r13 & 32
            r15 = 196608(0x30000, float:2.75506E-40)
            if (r14 == 0) goto La1
            r3 = r3 | r15
            goto Lb4
        La1:
            r15 = r15 & r12
            if (r15 != 0) goto Lb4
            r15 = r37
            boolean r16 = r2.changed(r15)
            if (r16 == 0) goto Laf
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb1
        Laf:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb1:
            r3 = r3 | r16
            goto Lb6
        Lb4:
            r15 = r37
        Lb6:
            r16 = r13 & 64
            r17 = 1572864(0x180000, float:2.204052E-39)
            if (r16 == 0) goto Lc1
            r3 = r3 | r17
            r0 = r38
            goto Ld4
        Lc1:
            r17 = r12 & r17
            r0 = r38
            if (r17 != 0) goto Ld4
            boolean r18 = r2.changed(r0)
            if (r18 == 0) goto Ld0
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto Ld2
        Ld0:
            r18 = 524288(0x80000, float:7.34684E-40)
        Ld2:
            r3 = r3 | r18
        Ld4:
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            r19 = r12 & r18
            if (r19 != 0) goto Lf0
            r0 = r13 & 128(0x80, float:1.8E-43)
            if (r0 != 0) goto Le9
            r0 = r39
            boolean r19 = r2.changed(r0)
            if (r19 == 0) goto Leb
            r19 = 8388608(0x800000, float:1.1754944E-38)
            goto Led
        Le9:
            r0 = r39
        Leb:
            r19 = 4194304(0x400000, float:5.877472E-39)
        Led:
            r3 = r3 | r19
            goto Lf2
        Lf0:
            r0 = r39
        Lf2:
            r0 = r13 & 256(0x100, float:3.59E-43)
            r19 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto Lfd
            r3 = r3 | r19
            r5 = r40
            goto L110
        Lfd:
            r19 = r12 & r19
            r5 = r40
            if (r19 != 0) goto L110
            boolean r19 = r2.changed(r5)
            if (r19 == 0) goto L10c
            r19 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10e
        L10c:
            r19 = 33554432(0x2000000, float:9.403955E-38)
        L10e:
            r3 = r3 | r19
        L110:
            r19 = 38347923(0x2492493, float:1.4777644E-37)
            r5 = r3 & r19
            r7 = 38347922(0x2492492, float:1.4777643E-37)
            if (r5 != r7) goto L131
            boolean r5 = r2.getSkipping()
            if (r5 != 0) goto L121
            goto L131
        L121:
            r2.skipToGroupEnd()
            r4 = r31
            r3 = r32
            r27 = r40
            r6 = r10
            r10 = r38
            r11 = r39
            goto L22c
        L131:
            r2.startDefaults()
            r5 = r12 & 1
            r19 = -57345(0xffffffffffff1fff, float:NaN)
            r7 = 6
            if (r5 == 0) goto L168
            boolean r5 = r2.getDefaultsInvalid()
            if (r5 == 0) goto L143
            goto L168
        L143:
            r2.skipToGroupEnd()
            r0 = r13 & 8
            if (r0 == 0) goto L14c
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L14c:
            r0 = r13 & 16
            if (r0 == 0) goto L152
            r3 = r3 & r19
        L152:
            r0 = r13 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L15a
            r0 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r3 = r3 & r0
        L15a:
            r4 = r31
            r6 = r32
            r5 = r39
            r27 = r40
            r14 = r3
            r0 = r15
            r3 = r38
            goto L1c3
        L168:
            if (r4 == 0) goto L16f
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            goto L171
        L16f:
            r4 = r31
        L171:
            if (r6 == 0) goto L175
            r6 = 0
            goto L177
        L175:
            r6 = r32
        L177:
            r20 = r13 & 8
            if (r20 == 0) goto L183
            androidx.compose.material3.BottomAppBarDefaults r8 = androidx.compose.material3.BottomAppBarDefaults.INSTANCE
            long r8 = r8.getContainerColor(r2, r7)
            r3 = r3 & (-7169(0xffffffffffffe3ff, float:NaN))
        L183:
            r20 = r13 & 16
            if (r20 == 0) goto L191
            int r10 = r3 >> 9
            r10 = r10 & 14
            long r10 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r8, r2, r10)
            r3 = r3 & r19
        L191:
            if (r14 == 0) goto L19a
            androidx.compose.material3.BottomAppBarDefaults r14 = androidx.compose.material3.BottomAppBarDefaults.INSTANCE
            float r14 = r14.m1469getContainerElevationD9Ej5fM()
            goto L19b
        L19a:
            r14 = r15
        L19b:
            if (r16 == 0) goto L1a4
            androidx.compose.material3.BottomAppBarDefaults r15 = androidx.compose.material3.BottomAppBarDefaults.INSTANCE
            androidx.compose.foundation.layout.PaddingValues r15 = r15.getContentPadding()
            goto L1a6
        L1a4:
            r15 = r38
        L1a6:
            r5 = r13 & 128(0x80, float:1.8E-43)
            if (r5 == 0) goto L1b6
            androidx.compose.material3.BottomAppBarDefaults r5 = androidx.compose.material3.BottomAppBarDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r5 = r5.getWindowInsets(r2, r7)
            r16 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r3 = r3 & r16
            goto L1b8
        L1b6:
            r5 = r39
        L1b8:
            if (r0 == 0) goto L1be
            r0 = r14
            r27 = 0
            goto L1c1
        L1be:
            r27 = r40
            r0 = r14
        L1c1:
            r14 = r3
            r3 = r15
        L1c3:
            r2.endDefaults()
            boolean r15 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r15 == 0) goto L1d5
            r15 = -1
            java.lang.String r7 = "androidx.compose.material3.BottomAppBar (AppBar.kt:750)"
            r12 = -1044837119(0xffffffffc1b90d01, float:-23.13135)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r14, r15, r7)
        L1d5:
            androidx.compose.material3.AppBarKt$BottomAppBar$2 r7 = new androidx.compose.material3.AppBarKt$BottomAppBar$2
            r7.<init>(r1, r6)
            r12 = 54
            r15 = 1566394874(0x5d5d49fa, float:9.965969E17)
            r1 = 1
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r15, r1, r7, r2, r12)
            r23 = r1
            kotlin.jvm.functions.Function3 r23 = (kotlin.jvm.functions.Function3) r23
            int r1 = r14 >> 3
            r1 = r1 & 14
            r1 = r1 | r18
            r7 = 6
            int r7 = r14 >> 6
            r12 = r7 & 112(0x70, float:1.57E-43)
            r1 = r1 | r12
            r12 = r7 & 896(0x380, float:1.256E-42)
            r1 = r1 | r12
            r12 = r7 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r12
            r12 = 57344(0xe000, float:8.0356E-41)
            r12 = r12 & r7
            r1 = r1 | r12
            r12 = 458752(0x70000, float:6.42848E-40)
            r12 = r12 & r7
            r1 = r1 | r12
            r12 = 3670016(0x380000, float:5.142788E-39)
            r7 = r7 & r12
            r25 = r1 | r7
            r26 = 0
            r14 = r4
            r15 = r8
            r17 = r10
            r19 = r0
            r20 = r3
            r21 = r5
            r22 = r27
            r24 = r2
            m1446BottomAppBare3WI5M(r14, r15, r17, r19, r20, r21, r22, r23, r24, r25, r26)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L224
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L224:
            r15 = r0
            r28 = r10
            r10 = r3
            r11 = r5
            r3 = r6
            r6 = r28
        L22c:
            androidx.compose.runtime.ScopeUpdateScope r14 = r2.endRestartGroup()
            if (r14 == 0) goto L24d
            androidx.compose.material3.AppBarKt$BottomAppBar$3 r16 = new androidx.compose.material3.AppBarKt$BottomAppBar$3
            r0 = r16
            r1 = r30
            r2 = r4
            r4 = r8
            r8 = r15
            r9 = r10
            r10 = r11
            r11 = r27
            r12 = r42
            r13 = r43
            r0.<init>(r1, r2, r3, r4, r6, r8, r9, r10, r11, r12, r13)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r14.updateScope(r0)
        L24d:
            return
    }

    public static final androidx.compose.material3.BottomAppBarState BottomAppBarState(float r1, float r2, float r3) {
            androidx.compose.material3.BottomAppBarStateImpl r0 = new androidx.compose.material3.BottomAppBarStateImpl
            r0.<init>(r1, r2, r3)
            androidx.compose.material3.BottomAppBarState r0 = (androidx.compose.material3.BottomAppBarState) r0
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Deprecated in favor of CenterAlignedTopAppBar with expandedHeight parameter")
    public static final /* synthetic */ void CenterAlignedTopAppBar(kotlin.jvm.functions.Function2 r20, androidx.compose.ui.Modifier r21, kotlin.jvm.functions.Function2 r22, kotlin.jvm.functions.Function3 r23, androidx.compose.foundation.layout.WindowInsets r24, androidx.compose.material3.TopAppBarColors r25, androidx.compose.material3.TopAppBarScrollBehavior r26, androidx.compose.runtime.Composer r27, int r28, int r29) {
            r8 = r28
            r0 = -2139286460(0xffffffff807d1444, float:-1.1486707E-38)
            r1 = r27
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(CenterAlignedTopAppBar)P(5,2,3!1,6)269@12968L12,270@13030L30,273@13122L319:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r29 & 1
            if (r2 == 0) goto L1a
            r2 = r8 | 6
            r3 = r2
            r2 = r20
            goto L2e
        L1a:
            r2 = r8 & 6
            if (r2 != 0) goto L2b
            r2 = r20
            boolean r3 = r1.changedInstance(r2)
            if (r3 == 0) goto L28
            r3 = 4
            goto L29
        L28:
            r3 = 2
        L29:
            r3 = r3 | r8
            goto L2e
        L2b:
            r2 = r20
            r3 = r8
        L2e:
            r4 = r29 & 2
            if (r4 == 0) goto L35
            r3 = r3 | 48
            goto L48
        L35:
            r5 = r8 & 48
            if (r5 != 0) goto L48
            r5 = r21
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L44
            r6 = 32
            goto L46
        L44:
            r6 = 16
        L46:
            r3 = r3 | r6
            goto L4a
        L48:
            r5 = r21
        L4a:
            r6 = r29 & 4
            if (r6 == 0) goto L51
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L64
        L51:
            r7 = r8 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L64
            r7 = r22
            boolean r9 = r1.changedInstance(r7)
            if (r9 == 0) goto L60
            r9 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r9 = 128(0x80, float:1.8E-43)
        L62:
            r3 = r3 | r9
            goto L66
        L64:
            r7 = r22
        L66:
            r9 = r29 & 8
            if (r9 == 0) goto L6d
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L80
        L6d:
            r10 = r8 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L80
            r10 = r23
            boolean r11 = r1.changedInstance(r10)
            if (r11 == 0) goto L7c
            r11 = 2048(0x800, float:2.87E-42)
            goto L7e
        L7c:
            r11 = 1024(0x400, float:1.435E-42)
        L7e:
            r3 = r3 | r11
            goto L82
        L80:
            r10 = r23
        L82:
            r11 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L9b
            r11 = r29 & 16
            if (r11 != 0) goto L95
            r11 = r24
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L97
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L99
        L95:
            r11 = r24
        L97:
            r12 = 8192(0x2000, float:1.148E-41)
        L99:
            r3 = r3 | r12
            goto L9d
        L9b:
            r11 = r24
        L9d:
            r12 = 196608(0x30000, float:2.75506E-40)
            r12 = r12 & r8
            if (r12 != 0) goto Lb7
            r12 = r29 & 32
            if (r12 != 0) goto Lb1
            r12 = r25
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto Lb3
            r13 = 131072(0x20000, float:1.83671E-40)
            goto Lb5
        Lb1:
            r12 = r25
        Lb3:
            r13 = 65536(0x10000, float:9.1835E-41)
        Lb5:
            r3 = r3 | r13
            goto Lb9
        Lb7:
            r12 = r25
        Lb9:
            r13 = r29 & 64
            r14 = 1572864(0x180000, float:2.204052E-39)
            if (r13 == 0) goto Lc1
            r3 = r3 | r14
            goto Ld3
        Lc1:
            r14 = r14 & r8
            if (r14 != 0) goto Ld3
            r14 = r26
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto Lcf
            r15 = 1048576(0x100000, float:1.469368E-39)
            goto Ld1
        Lcf:
            r15 = 524288(0x80000, float:7.34684E-40)
        Ld1:
            r3 = r3 | r15
            goto Ld5
        Ld3:
            r14 = r26
        Ld5:
            r15 = 599187(0x92493, float:8.3964E-40)
            r15 = r15 & r3
            r0 = 599186(0x92492, float:8.39638E-40)
            if (r15 != r0) goto Lee
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto Le5
            goto Lee
        Le5:
            r1.skipToGroupEnd()
            r3 = r7
            r4 = r10
            r6 = r12
            r7 = r14
            goto L1a9
        Lee:
            r1.startDefaults()
            r0 = r8 & 1
            r15 = -458753(0xfffffffffff8ffff, float:NaN)
            r17 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L117
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto L102
            goto L117
        L102:
            r1.skipToGroupEnd()
            r0 = r29 & 16
            if (r0 == 0) goto L10b
            r3 = r3 & r17
        L10b:
            r0 = r29 & 32
            if (r0 == 0) goto L110
            r3 = r3 & r15
        L110:
            r9 = r3
            r0 = r5
        L112:
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r14
            goto L156
        L117:
            if (r4 == 0) goto L11e
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L11f
        L11e:
            r0 = r5
        L11f:
            if (r6 == 0) goto L128
            androidx.compose.material3.ComposableSingletons$AppBarKt r4 = androidx.compose.material3.ComposableSingletons$AppBarKt.INSTANCE
            kotlin.jvm.functions.Function2 r4 = r4.m1632getLambda5$material3_release()
            r7 = r4
        L128:
            if (r9 == 0) goto L131
            androidx.compose.material3.ComposableSingletons$AppBarKt r4 = androidx.compose.material3.ComposableSingletons$AppBarKt.INSTANCE
            kotlin.jvm.functions.Function3 r4 = r4.m1633getLambda6$material3_release()
            r10 = r4
        L131:
            r4 = r29 & 16
            r5 = 6
            if (r4 == 0) goto L13f
            androidx.compose.material3.TopAppBarDefaults r4 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r4 = r4.getWindowInsets(r1, r5)
            r3 = r3 & r17
            r11 = r4
        L13f:
            r4 = r29 & 32
            if (r4 == 0) goto L14b
            androidx.compose.material3.TopAppBarDefaults r4 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            androidx.compose.material3.TopAppBarColors r4 = r4.centerAlignedTopAppBarColors(r1, r5)
            r3 = r3 & r15
            r12 = r4
        L14b:
            if (r13 == 0) goto L154
            r4 = 0
            r9 = r3
            r6 = r4
            r3 = r10
            r4 = r11
            r5 = r12
            goto L156
        L154:
            r9 = r3
            goto L112
        L156:
            r1.endDefaults()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L168
            r10 = -1
            java.lang.String r11 = "androidx.compose.material3.CenterAlignedTopAppBar (AppBar.kt:273)"
            r12 = -2139286460(0xffffffff807d1444, float:-1.1486707E-38)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r9, r10, r11)
        L168:
            androidx.compose.material3.TopAppBarDefaults r10 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            float r13 = r10.m2541getTopAppBarExpandedHeightD9Ej5fM()
            r10 = r9 & 14
            r10 = r10 | 24576(0x6000, float:3.4438E-41)
            r11 = r9 & 112(0x70, float:1.57E-43)
            r10 = r10 | r11
            r11 = r9 & 896(0x380, float:1.256E-42)
            r10 = r10 | r11
            r11 = r9 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r11
            int r9 = r9 << 3
            r11 = 458752(0x70000, float:6.42848E-40)
            r11 = r11 & r9
            r10 = r10 | r11
            r11 = 3670016(0x380000, float:5.142788E-39)
            r11 = r11 & r9
            r10 = r10 | r11
            r11 = 29360128(0x1c00000, float:7.052966E-38)
            r9 = r9 & r11
            r18 = r10 | r9
            r19 = 0
            r9 = r20
            r10 = r0
            r11 = r7
            r12 = r3
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r1
            m1448CenterAlignedTopAppBarGHTll3U(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L1a3
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1a3:
            r11 = r4
            r4 = r3
            r3 = r7
            r7 = r6
            r6 = r5
            r5 = r0
        L1a9:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L1c2
            androidx.compose.material3.AppBarKt$CenterAlignedTopAppBar$1 r12 = new androidx.compose.material3.AppBarKt$CenterAlignedTopAppBar$1
            r0 = r12
            r1 = r20
            r2 = r5
            r5 = r11
            r8 = r28
            r9 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r10.updateScope(r12)
        L1c2:
            return
    }

    /* renamed from: CenterAlignedTopAppBar-GHTll3U  reason: not valid java name */
    public static final void m1448CenterAlignedTopAppBarGHTll3U(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.ui.Modifier r25, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r26, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r27, float r28, androidx.compose.foundation.layout.WindowInsets r29, androidx.compose.material3.TopAppBarColors r30, androidx.compose.material3.TopAppBarScrollBehavior r31, androidx.compose.runtime.Composer r32, int r33, int r34) {
            r9 = r33
            r10 = r34
            r0 = 1952988048(0x74683b90, float:7.359747E31)
            r1 = r32
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(CenterAlignedTopAppBar)P(6,3,4!1,2:c#ui.unit.Dp,7)328@16080L12,329@16142L30,335@16365L5,332@16234L578:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r10 & 1
            if (r2 == 0) goto L1c
            r2 = r9 | 6
            r3 = r2
            r2 = r24
            goto L30
        L1c:
            r2 = r9 & 6
            if (r2 != 0) goto L2d
            r2 = r24
            boolean r3 = r1.changedInstance(r2)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r9
            goto L30
        L2d:
            r2 = r24
            r3 = r9
        L30:
            r4 = r10 & 2
            if (r4 == 0) goto L37
            r3 = r3 | 48
            goto L4a
        L37:
            r5 = r9 & 48
            if (r5 != 0) goto L4a
            r5 = r25
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L46
            r6 = 32
            goto L48
        L46:
            r6 = 16
        L48:
            r3 = r3 | r6
            goto L4c
        L4a:
            r5 = r25
        L4c:
            r6 = r10 & 4
            if (r6 == 0) goto L53
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r7 = r9 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L66
            r7 = r26
            boolean r8 = r1.changedInstance(r7)
            if (r8 == 0) goto L62
            r8 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r8 = 128(0x80, float:1.8E-43)
        L64:
            r3 = r3 | r8
            goto L68
        L66:
            r7 = r26
        L68:
            r8 = r10 & 8
            if (r8 == 0) goto L6f
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r11 = r9 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L82
            r11 = r27
            boolean r12 = r1.changedInstance(r11)
            if (r12 == 0) goto L7e
            r12 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r12 = 1024(0x400, float:1.435E-42)
        L80:
            r3 = r3 | r12
            goto L84
        L82:
            r11 = r27
        L84:
            r12 = r10 & 16
            if (r12 == 0) goto L8b
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9e
        L8b:
            r13 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L9e
            r13 = r28
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto L9a
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r14 = 8192(0x2000, float:1.148E-41)
        L9c:
            r3 = r3 | r14
            goto La0
        L9e:
            r13 = r28
        La0:
            r14 = 196608(0x30000, float:2.75506E-40)
            r14 = r14 & r9
            if (r14 != 0) goto Lba
            r14 = r10 & 32
            if (r14 != 0) goto Lb4
            r14 = r29
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto Lb6
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb4:
            r14 = r29
        Lb6:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r3 = r3 | r15
            goto Lbc
        Lba:
            r14 = r29
        Lbc:
            r15 = 1572864(0x180000, float:2.204052E-39)
            r15 = r15 & r9
            if (r15 != 0) goto Ld7
            r15 = r10 & 64
            if (r15 != 0) goto Ld0
            r15 = r30
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto Ld2
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld4
        Ld0:
            r15 = r30
        Ld2:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld4:
            r3 = r3 | r16
            goto Ld9
        Ld7:
            r15 = r30
        Ld9:
            r0 = r10 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le4
            r3 = r3 | r17
            r2 = r31
            goto Lf7
        Le4:
            r17 = r9 & r17
            r2 = r31
            if (r17 != 0) goto Lf7
            boolean r17 = r1.changed(r2)
            if (r17 == 0) goto Lf3
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf5
        Lf3:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Lf5:
            r3 = r3 | r17
        Lf7:
            r17 = 4793491(0x492493, float:6.717112E-39)
            r2 = r3 & r17
            r5 = 4793490(0x492492, float:6.71711E-39)
            if (r2 != r5) goto L116
            boolean r2 = r1.getSkipping()
            if (r2 != 0) goto L108
            goto L116
        L108:
            r1.skipToGroupEnd()
            r2 = r25
            r8 = r31
            r3 = r7
            r4 = r11
            r5 = r13
            r6 = r14
            r7 = r15
            goto L20d
        L116:
            r1.startDefaults()
            r2 = r9 & 1
            r17 = -458753(0xfffffffffff8ffff, float:NaN)
            r5 = 6
            if (r2 == 0) goto L143
            boolean r2 = r1.getDefaultsInvalid()
            if (r2 == 0) goto L128
            goto L143
        L128:
            r1.skipToGroupEnd()
            r0 = r10 & 32
            if (r0 == 0) goto L131
            r3 = r3 & r17
        L131:
            r0 = r10 & 64
            if (r0 == 0) goto L139
            r0 = -3670017(0xffffffffffc7ffff, float:NaN)
            r3 = r3 & r0
        L139:
            r2 = r25
        L13b:
            r8 = r31
        L13d:
            r0 = r11
            r4 = r14
            r6 = r15
            r11 = r3
            r3 = r13
            goto L188
        L143:
            if (r4 == 0) goto L14a
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L14c
        L14a:
            r2 = r25
        L14c:
            if (r6 == 0) goto L155
            androidx.compose.material3.ComposableSingletons$AppBarKt r4 = androidx.compose.material3.ComposableSingletons$AppBarKt.INSTANCE
            kotlin.jvm.functions.Function2 r4 = r4.m1634getLambda7$material3_release()
            r7 = r4
        L155:
            if (r8 == 0) goto L15e
            androidx.compose.material3.ComposableSingletons$AppBarKt r4 = androidx.compose.material3.ComposableSingletons$AppBarKt.INSTANCE
            kotlin.jvm.functions.Function3 r4 = r4.m1635getLambda8$material3_release()
            r11 = r4
        L15e:
            if (r12 == 0) goto L167
            androidx.compose.material3.TopAppBarDefaults r4 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            float r4 = r4.m2541getTopAppBarExpandedHeightD9Ej5fM()
            r13 = r4
        L167:
            r4 = r10 & 32
            if (r4 == 0) goto L174
            androidx.compose.material3.TopAppBarDefaults r4 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r4 = r4.getWindowInsets(r1, r5)
            r3 = r3 & r17
            r14 = r4
        L174:
            r4 = r10 & 64
            if (r4 == 0) goto L183
            androidx.compose.material3.TopAppBarDefaults r4 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            androidx.compose.material3.TopAppBarColors r4 = r4.centerAlignedTopAppBarColors(r1, r5)
            r6 = -3670017(0xffffffffffc7ffff, float:NaN)
            r3 = r3 & r6
            r15 = r4
        L183:
            if (r0 == 0) goto L13b
            r0 = 0
            r8 = r0
            goto L13d
        L188:
            r1.endDefaults()
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L19a
            r12 = -1
            java.lang.String r13 = "androidx.compose.material3.CenterAlignedTopAppBar (AppBar.kt:332)"
            r14 = 1952988048(0x74683b90, float:7.359747E31)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r11, r12, r13)
        L19a:
            androidx.compose.material3.tokens.TopAppBarSmallTokens r12 = androidx.compose.material3.tokens.TopAppBarSmallTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r12 = r12.getHeadlineFont()
            androidx.compose.ui.text.TextStyle r13 = androidx.compose.material3.TypographyKt.getValue(r12, r1, r5)
            androidx.compose.ui.unit.Dp$Companion r12 = androidx.compose.ui.unit.Dp.Companion
            float r12 = r12.m6319getUnspecifiedD9Ej5fM()
            boolean r12 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r3, r12)
            if (r12 != 0) goto L1c0
            androidx.compose.ui.unit.Dp$Companion r12 = androidx.compose.ui.unit.Dp.Companion
            float r12 = r12.m6318getInfinityD9Ej5fM()
            boolean r12 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r3, r12)
            if (r12 == 0) goto L1bd
            goto L1c0
        L1bd:
            r17 = r3
            goto L1c8
        L1c0:
            androidx.compose.material3.TopAppBarDefaults r12 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            float r12 = r12.m2541getTopAppBarExpandedHeightD9Ej5fM()
            r17 = r12
        L1c8:
            int r12 = r11 >> 3
            r12 = r12 & 14
            r12 = r12 | 3072(0xc00, float:4.305E-42)
            int r14 = r11 << 3
            r14 = r14 & 112(0x70, float:1.57E-43)
            r12 = r12 | r14
            int r5 = r11 << 6
            r11 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r5
            r11 = r11 | r12
            r12 = 458752(0x70000, float:6.42848E-40)
            r12 = r12 & r5
            r11 = r11 | r12
            r12 = 29360128(0x1c00000, float:7.052966E-38)
            r12 = r12 & r5
            r11 = r11 | r12
            r12 = 234881024(0xe000000, float:1.5777218E-30)
            r12 = r12 & r5
            r11 = r11 | r12
            r12 = 1879048192(0x70000000, float:1.5845633E29)
            r5 = r5 & r12
            r22 = r11 | r5
            r23 = 0
            r14 = 1
            r11 = r2
            r12 = r24
            r15 = r7
            r16 = r0
            r18 = r4
            r19 = r6
            r20 = r8
            r21 = r1
            m1451SingleRowTopAppBarcJHQLPU(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L208
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L208:
            r5 = r3
            r3 = r7
            r7 = r6
            r6 = r4
            r4 = r0
        L20d:
            androidx.compose.runtime.ScopeUpdateScope r11 = r1.endRestartGroup()
            if (r11 == 0) goto L224
            androidx.compose.material3.AppBarKt$CenterAlignedTopAppBar$2 r12 = new androidx.compose.material3.AppBarKt$CenterAlignedTopAppBar$2
            r0 = r12
            r1 = r24
            r9 = r33
            r10 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r11.updateScope(r12)
        L224:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Deprecated in favor of LargeTopAppBar with collapsedHeight and expandedHeight parameters")
    public static final /* synthetic */ void LargeTopAppBar(kotlin.jvm.functions.Function2 r21, androidx.compose.ui.Modifier r22, kotlin.jvm.functions.Function2 r23, kotlin.jvm.functions.Function3 r24, androidx.compose.foundation.layout.WindowInsets r25, androidx.compose.material3.TopAppBarColors r26, androidx.compose.material3.TopAppBarScrollBehavior r27, androidx.compose.runtime.Composer r28, int r29, int r30) {
            r8 = r29
            r0 = -474540752(0xffffffffe3b71530, float:-6.754562E21)
            r1 = r28
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(LargeTopAppBar)P(5,2,3!1,6)541@26855L12,542@26917L22,545@27001L385:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r30 & 1
            if (r2 == 0) goto L1a
            r2 = r8 | 6
            r3 = r2
            r2 = r21
            goto L2e
        L1a:
            r2 = r8 & 6
            if (r2 != 0) goto L2b
            r2 = r21
            boolean r3 = r1.changedInstance(r2)
            if (r3 == 0) goto L28
            r3 = 4
            goto L29
        L28:
            r3 = 2
        L29:
            r3 = r3 | r8
            goto L2e
        L2b:
            r2 = r21
            r3 = r8
        L2e:
            r4 = r30 & 2
            if (r4 == 0) goto L35
            r3 = r3 | 48
            goto L48
        L35:
            r5 = r8 & 48
            if (r5 != 0) goto L48
            r5 = r22
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L44
            r6 = 32
            goto L46
        L44:
            r6 = 16
        L46:
            r3 = r3 | r6
            goto L4a
        L48:
            r5 = r22
        L4a:
            r6 = r30 & 4
            if (r6 == 0) goto L51
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L64
        L51:
            r7 = r8 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L64
            r7 = r23
            boolean r9 = r1.changedInstance(r7)
            if (r9 == 0) goto L60
            r9 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r9 = 128(0x80, float:1.8E-43)
        L62:
            r3 = r3 | r9
            goto L66
        L64:
            r7 = r23
        L66:
            r9 = r30 & 8
            if (r9 == 0) goto L6d
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L80
        L6d:
            r10 = r8 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L80
            r10 = r24
            boolean r11 = r1.changedInstance(r10)
            if (r11 == 0) goto L7c
            r11 = 2048(0x800, float:2.87E-42)
            goto L7e
        L7c:
            r11 = 1024(0x400, float:1.435E-42)
        L7e:
            r3 = r3 | r11
            goto L82
        L80:
            r10 = r24
        L82:
            r11 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L9b
            r11 = r30 & 16
            if (r11 != 0) goto L95
            r11 = r25
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L97
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L99
        L95:
            r11 = r25
        L97:
            r12 = 8192(0x2000, float:1.148E-41)
        L99:
            r3 = r3 | r12
            goto L9d
        L9b:
            r11 = r25
        L9d:
            r12 = 196608(0x30000, float:2.75506E-40)
            r12 = r12 & r8
            if (r12 != 0) goto Lb7
            r12 = r30 & 32
            if (r12 != 0) goto Lb1
            r12 = r26
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto Lb3
            r13 = 131072(0x20000, float:1.83671E-40)
            goto Lb5
        Lb1:
            r12 = r26
        Lb3:
            r13 = 65536(0x10000, float:9.1835E-41)
        Lb5:
            r3 = r3 | r13
            goto Lb9
        Lb7:
            r12 = r26
        Lb9:
            r13 = r30 & 64
            r14 = 1572864(0x180000, float:2.204052E-39)
            if (r13 == 0) goto Lc1
            r3 = r3 | r14
            goto Ld3
        Lc1:
            r14 = r14 & r8
            if (r14 != 0) goto Ld3
            r14 = r27
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto Lcf
            r15 = 1048576(0x100000, float:1.469368E-39)
            goto Ld1
        Lcf:
            r15 = 524288(0x80000, float:7.34684E-40)
        Ld1:
            r3 = r3 | r15
            goto Ld5
        Ld3:
            r14 = r27
        Ld5:
            r15 = 599187(0x92493, float:8.3964E-40)
            r15 = r15 & r3
            r0 = 599186(0x92492, float:8.39638E-40)
            if (r15 != r0) goto Lee
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto Le5
            goto Lee
        Le5:
            r1.skipToGroupEnd()
            r3 = r7
            r4 = r10
            r6 = r12
            r7 = r14
            goto L1b4
        Lee:
            r1.startDefaults()
            r0 = r8 & 1
            r17 = -57345(0xffffffffffff1fff, float:NaN)
            r15 = 6
            if (r0 == 0) goto L118
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto L100
            goto L118
        L100:
            r1.skipToGroupEnd()
            r0 = r30 & 16
            if (r0 == 0) goto L109
            r3 = r3 & r17
        L109:
            r0 = r30 & 32
            if (r0 == 0) goto L111
            r0 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = r3 & r0
        L111:
            r9 = r3
            r0 = r5
        L113:
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r14
            goto L159
        L118:
            if (r4 == 0) goto L11f
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L120
        L11f:
            r0 = r5
        L120:
            if (r6 == 0) goto L129
            androidx.compose.material3.ComposableSingletons$AppBarKt r4 = androidx.compose.material3.ComposableSingletons$AppBarKt.INSTANCE
            kotlin.jvm.functions.Function2 r4 = r4.m1623getLambda13$material3_release()
            r7 = r4
        L129:
            if (r9 == 0) goto L132
            androidx.compose.material3.ComposableSingletons$AppBarKt r4 = androidx.compose.material3.ComposableSingletons$AppBarKt.INSTANCE
            kotlin.jvm.functions.Function3 r4 = r4.m1624getLambda14$material3_release()
            r10 = r4
        L132:
            r4 = r30 & 16
            if (r4 == 0) goto L13f
            androidx.compose.material3.TopAppBarDefaults r4 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r4 = r4.getWindowInsets(r1, r15)
            r3 = r3 & r17
            r11 = r4
        L13f:
            r4 = r30 & 32
            if (r4 == 0) goto L14e
            androidx.compose.material3.TopAppBarDefaults r4 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            androidx.compose.material3.TopAppBarColors r4 = r4.largeTopAppBarColors(r1, r15)
            r5 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = r3 & r5
            r12 = r4
        L14e:
            if (r13 == 0) goto L157
            r4 = 0
            r9 = r3
            r6 = r4
            r3 = r10
            r4 = r11
            r5 = r12
            goto L159
        L157:
            r9 = r3
            goto L113
        L159:
            r1.endDefaults()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L16b
            r10 = -1
            java.lang.String r11 = "androidx.compose.material3.LargeTopAppBar (AppBar.kt:545)"
            r12 = -474540752(0xffffffffe3b71530, float:-6.754562E21)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r9, r10, r11)
        L16b:
            androidx.compose.material3.TopAppBarDefaults r10 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            float r13 = r10.m2537getLargeAppBarCollapsedHeightD9Ej5fM()
            androidx.compose.material3.TopAppBarDefaults r10 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            float r14 = r10.m2538getLargeAppBarExpandedHeightD9Ej5fM()
            r10 = r9 & 14
            r11 = 221184(0x36000, float:3.09945E-40)
            r10 = r10 | r11
            r11 = r9 & 112(0x70, float:1.57E-43)
            r10 = r10 | r11
            r11 = r9 & 896(0x380, float:1.256E-42)
            r10 = r10 | r11
            r11 = r9 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r11
            int r9 = r9 << r15
            r11 = 3670016(0x380000, float:5.142788E-39)
            r11 = r11 & r9
            r10 = r10 | r11
            r11 = 29360128(0x1c00000, float:7.052966E-38)
            r11 = r11 & r9
            r10 = r10 | r11
            r11 = 234881024(0xe000000, float:1.5777218E-30)
            r9 = r9 & r11
            r19 = r10 | r9
            r20 = 0
            r9 = r21
            r10 = r0
            r11 = r7
            r12 = r3
            r15 = r4
            r16 = r5
            r17 = r6
            r18 = r1
            m1449LargeTopAppBaroKE7A98(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L1ae
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1ae:
            r11 = r4
            r4 = r3
            r3 = r7
            r7 = r6
            r6 = r5
            r5 = r0
        L1b4:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L1cd
            androidx.compose.material3.AppBarKt$LargeTopAppBar$1 r12 = new androidx.compose.material3.AppBarKt$LargeTopAppBar$1
            r0 = r12
            r1 = r21
            r2 = r5
            r5 = r11
            r8 = r29
            r9 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r10.updateScope(r12)
        L1cd:
            return
    }

    /* renamed from: LargeTopAppBar-oKE7A98  reason: not valid java name */
    public static final void m1449LargeTopAppBaroKE7A98(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.ui.Modifier r31, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r32, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r33, float r34, float r35, androidx.compose.foundation.layout.WindowInsets r36, androidx.compose.material3.TopAppBarColors r37, androidx.compose.material3.TopAppBarScrollBehavior r38, androidx.compose.runtime.Composer r39, int r40, int r41) {
            r10 = r40
            r11 = r41
            r0 = -630005584(0xffffffffda72e0b0, float:-1.7090998E16)
            r1 = r39
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(LargeTopAppBar)P(7,4,5!1,1:c#ui.unit.Dp,3:c#ui.unit.Dp,8)610@30747L12,611@30809L22,616@30993L5,617@31064L5,614@30893L943:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r11 & 1
            if (r2 == 0) goto L1c
            r2 = r10 | 6
            r3 = r2
            r2 = r30
            goto L30
        L1c:
            r2 = r10 & 6
            if (r2 != 0) goto L2d
            r2 = r30
            boolean r3 = r1.changedInstance(r2)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r10
            goto L30
        L2d:
            r2 = r30
            r3 = r10
        L30:
            r4 = r11 & 2
            if (r4 == 0) goto L37
            r3 = r3 | 48
            goto L4a
        L37:
            r5 = r10 & 48
            if (r5 != 0) goto L4a
            r5 = r31
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L46
            r6 = 32
            goto L48
        L46:
            r6 = 16
        L48:
            r3 = r3 | r6
            goto L4c
        L4a:
            r5 = r31
        L4c:
            r6 = r11 & 4
            if (r6 == 0) goto L53
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r7 = r10 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L66
            r7 = r32
            boolean r8 = r1.changedInstance(r7)
            if (r8 == 0) goto L62
            r8 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r8 = 128(0x80, float:1.8E-43)
        L64:
            r3 = r3 | r8
            goto L68
        L66:
            r7 = r32
        L68:
            r8 = r11 & 8
            if (r8 == 0) goto L6f
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r9 = r10 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L82
            r9 = r33
            boolean r12 = r1.changedInstance(r9)
            if (r12 == 0) goto L7e
            r12 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r12 = 1024(0x400, float:1.435E-42)
        L80:
            r3 = r3 | r12
            goto L84
        L82:
            r9 = r33
        L84:
            r12 = r11 & 16
            if (r12 == 0) goto L8b
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9e
        L8b:
            r13 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L9e
            r13 = r34
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto L9a
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r14 = 8192(0x2000, float:1.148E-41)
        L9c:
            r3 = r3 | r14
            goto La0
        L9e:
            r13 = r34
        La0:
            r14 = r11 & 32
            r15 = 196608(0x30000, float:2.75506E-40)
            if (r14 == 0) goto La8
            r3 = r3 | r15
            goto Lbb
        La8:
            r15 = r15 & r10
            if (r15 != 0) goto Lbb
            r15 = r35
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto Lb6
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r3 = r3 | r16
            goto Lbd
        Lbb:
            r15 = r35
        Lbd:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r10 & r16
            if (r16 != 0) goto Ld7
            r16 = r11 & 64
            r0 = r36
            if (r16 != 0) goto Ld2
            boolean r17 = r1.changed(r0)
            if (r17 == 0) goto Ld2
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld4
        Ld2:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld4:
            r3 = r3 | r17
            goto Ld9
        Ld7:
            r0 = r36
        Ld9:
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            r17 = r10 & r17
            if (r17 != 0) goto Lf5
            r0 = r11 & 128(0x80, float:1.8E-43)
            if (r0 != 0) goto Lee
            r0 = r37
            boolean r17 = r1.changed(r0)
            if (r17 == 0) goto Lf0
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf2
        Lee:
            r0 = r37
        Lf0:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Lf2:
            r3 = r3 | r17
            goto Lf7
        Lf5:
            r0 = r37
        Lf7:
            r0 = r11 & 256(0x100, float:3.59E-43)
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto L102
            r3 = r3 | r17
            r2 = r38
            goto L115
        L102:
            r17 = r10 & r17
            r2 = r38
            if (r17 != 0) goto L115
            boolean r17 = r1.changed(r2)
            if (r17 == 0) goto L111
            r17 = 67108864(0x4000000, float:1.5046328E-36)
            goto L113
        L111:
            r17 = 33554432(0x2000000, float:9.403955E-38)
        L113:
            r3 = r3 | r17
        L115:
            r17 = 38347923(0x2492493, float:1.4777644E-37)
            r2 = r3 & r17
            r5 = 38347922(0x2492492, float:1.4777643E-37)
            if (r2 != r5) goto L137
            boolean r2 = r1.getSkipping()
            if (r2 != 0) goto L126
            goto L137
        L126:
            r1.skipToGroupEnd()
            r2 = r31
            r8 = r37
            r3 = r7
            r4 = r9
            r5 = r13
            r6 = r15
            r7 = r36
            r9 = r38
            goto L283
        L137:
            r1.startDefaults()
            r2 = r10 & 1
            r17 = -3670017(0xffffffffffc7ffff, float:NaN)
            r5 = 6
            if (r2 == 0) goto L169
            boolean r2 = r1.getDefaultsInvalid()
            if (r2 == 0) goto L149
            goto L169
        L149:
            r1.skipToGroupEnd()
            r0 = r11 & 64
            if (r0 == 0) goto L152
            r3 = r3 & r17
        L152:
            r0 = r11 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L15a
            r0 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r3 = r3 & r0
        L15a:
            r2 = r31
            r0 = r37
            r12 = r3
            r4 = r7
            r6 = r9
            r7 = r13
            r8 = r15
            r9 = r36
        L165:
            r3 = r38
            goto L1c7
        L169:
            if (r4 == 0) goto L170
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L172
        L170:
            r2 = r31
        L172:
            if (r6 == 0) goto L17b
            androidx.compose.material3.ComposableSingletons$AppBarKt r4 = androidx.compose.material3.ComposableSingletons$AppBarKt.INSTANCE
            kotlin.jvm.functions.Function2 r4 = r4.m1625getLambda15$material3_release()
            goto L17c
        L17b:
            r4 = r7
        L17c:
            if (r8 == 0) goto L185
            androidx.compose.material3.ComposableSingletons$AppBarKt r6 = androidx.compose.material3.ComposableSingletons$AppBarKt.INSTANCE
            kotlin.jvm.functions.Function3 r6 = r6.m1626getLambda16$material3_release()
            goto L186
        L185:
            r6 = r9
        L186:
            if (r12 == 0) goto L18f
            androidx.compose.material3.TopAppBarDefaults r7 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            float r7 = r7.m2537getLargeAppBarCollapsedHeightD9Ej5fM()
            goto L190
        L18f:
            r7 = r13
        L190:
            if (r14 == 0) goto L199
            androidx.compose.material3.TopAppBarDefaults r8 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            float r8 = r8.m2538getLargeAppBarExpandedHeightD9Ej5fM()
            goto L19a
        L199:
            r8 = r15
        L19a:
            r9 = r11 & 64
            if (r9 == 0) goto L1a7
            androidx.compose.material3.TopAppBarDefaults r9 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r9 = r9.getWindowInsets(r1, r5)
            r3 = r3 & r17
            goto L1a9
        L1a7:
            r9 = r36
        L1a9:
            r12 = r11 & 128(0x80, float:1.8E-43)
            if (r12 == 0) goto L1b8
            androidx.compose.material3.TopAppBarDefaults r12 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            androidx.compose.material3.TopAppBarColors r12 = r12.largeTopAppBarColors(r1, r5)
            r13 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r3 = r3 & r13
            goto L1ba
        L1b8:
            r12 = r37
        L1ba:
            if (r0 == 0) goto L1c4
            r0 = 0
            r29 = r3
            r3 = r0
            r0 = r12
            r12 = r29
            goto L1c7
        L1c4:
            r0 = r12
            r12 = r3
            goto L165
        L1c7:
            r1.endDefaults()
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L1d9
            r13 = -1
            java.lang.String r14 = "androidx.compose.material3.LargeTopAppBar (AppBar.kt:614)"
            r15 = -630005584(0xffffffffda72e0b0, float:-1.7090998E16)
            androidx.compose.runtime.ComposerKt.traceEventStart(r15, r12, r13, r14)
        L1d9:
            androidx.compose.material3.tokens.TopAppBarLargeTokens r13 = androidx.compose.material3.tokens.TopAppBarLargeTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r13 = r13.getHeadlineFont()
            androidx.compose.ui.text.TextStyle r14 = androidx.compose.material3.TypographyKt.getValue(r13, r1, r5)
            androidx.compose.material3.tokens.TopAppBarSmallTokens r13 = androidx.compose.material3.tokens.TopAppBarSmallTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r13 = r13.getHeadlineFont()
            androidx.compose.ui.text.TextStyle r17 = androidx.compose.material3.TypographyKt.getValue(r13, r1, r5)
            float r15 = androidx.compose.material3.AppBarKt.LargeTitleBottomPadding
            androidx.compose.ui.unit.Dp$Companion r5 = androidx.compose.ui.unit.Dp.Companion
            float r5 = r5.m6319getUnspecifiedD9Ej5fM()
            boolean r5 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r7, r5)
            if (r5 != 0) goto L20b
            androidx.compose.ui.unit.Dp$Companion r5 = androidx.compose.ui.unit.Dp.Companion
            float r5 = r5.m6318getInfinityD9Ej5fM()
            boolean r5 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r7, r5)
            if (r5 == 0) goto L208
            goto L20b
        L208:
            r20 = r7
            goto L213
        L20b:
            androidx.compose.material3.TopAppBarDefaults r5 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            float r5 = r5.m2537getLargeAppBarCollapsedHeightD9Ej5fM()
            r20 = r5
        L213:
            androidx.compose.ui.unit.Dp$Companion r5 = androidx.compose.ui.unit.Dp.Companion
            float r5 = r5.m6319getUnspecifiedD9Ej5fM()
            boolean r5 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r8, r5)
            if (r5 != 0) goto L22f
            androidx.compose.ui.unit.Dp$Companion r5 = androidx.compose.ui.unit.Dp.Companion
            float r5 = r5.m6318getInfinityD9Ej5fM()
            boolean r5 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r8, r5)
            if (r5 == 0) goto L22c
            goto L22f
        L22c:
            r21 = r8
            goto L237
        L22f:
            androidx.compose.material3.TopAppBarDefaults r5 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            float r5 = r5.m2538getLargeAppBarExpandedHeightD9Ej5fM()
            r21 = r5
        L237:
            int r5 = r12 >> 3
            r5 = r5 & 14
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            int r13 = r12 << 3
            r13 = r13 & 112(0x70, float:1.57E-43)
            r5 = r5 | r13
            int r13 = r12 << 12
            r16 = 57344(0xe000, float:8.0356E-41)
            r16 = r13 & r16
            r5 = r5 | r16
            r16 = 3670016(0x380000, float:5.142788E-39)
            r16 = r13 & r16
            r5 = r5 | r16
            r16 = 29360128(0x1c00000, float:7.052966E-38)
            r13 = r13 & r16
            r26 = r5 | r13
            int r5 = r12 >> 18
            r5 = r5 & 1022(0x3fe, float:1.432E-42)
            r27 = r5
            r28 = 0
            r12 = r2
            r13 = r30
            r16 = r30
            r18 = r4
            r19 = r6
            r22 = r9
            r23 = r0
            r24 = r3
            r25 = r1
            m1454TwoRowsTopAppBarnS6u9G4(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L27c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L27c:
            r5 = r7
            r7 = r9
            r9 = r3
            r3 = r4
            r4 = r6
            r6 = r8
            r8 = r0
        L283:
            androidx.compose.runtime.ScopeUpdateScope r12 = r1.endRestartGroup()
            if (r12 == 0) goto L29a
            androidx.compose.material3.AppBarKt$LargeTopAppBar$2 r13 = new androidx.compose.material3.AppBarKt$LargeTopAppBar$2
            r0 = r13
            r1 = r30
            r10 = r40
            r11 = r41
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L29a:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Deprecated in favor of MediumTopAppBar with collapsedHeight and expandedHeight parameters")
    public static final /* synthetic */ void MediumTopAppBar(kotlin.jvm.functions.Function2 r21, androidx.compose.ui.Modifier r22, kotlin.jvm.functions.Function2 r23, kotlin.jvm.functions.Function3 r24, androidx.compose.foundation.layout.WindowInsets r25, androidx.compose.material3.TopAppBarColors r26, androidx.compose.material3.TopAppBarScrollBehavior r27, androidx.compose.runtime.Composer r28, int r29, int r30) {
            r8 = r29
            r0 = 1805417862(0x6b9c7d86, float:3.783704E26)
            r1 = r28
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(MediumTopAppBar)P(5,2,3!1,6)396@19336L12,397@19398L23,400@19483L388:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r30 & 1
            if (r2 == 0) goto L1a
            r2 = r8 | 6
            r3 = r2
            r2 = r21
            goto L2e
        L1a:
            r2 = r8 & 6
            if (r2 != 0) goto L2b
            r2 = r21
            boolean r3 = r1.changedInstance(r2)
            if (r3 == 0) goto L28
            r3 = 4
            goto L29
        L28:
            r3 = 2
        L29:
            r3 = r3 | r8
            goto L2e
        L2b:
            r2 = r21
            r3 = r8
        L2e:
            r4 = r30 & 2
            if (r4 == 0) goto L35
            r3 = r3 | 48
            goto L48
        L35:
            r5 = r8 & 48
            if (r5 != 0) goto L48
            r5 = r22
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L44
            r6 = 32
            goto L46
        L44:
            r6 = 16
        L46:
            r3 = r3 | r6
            goto L4a
        L48:
            r5 = r22
        L4a:
            r6 = r30 & 4
            if (r6 == 0) goto L51
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L64
        L51:
            r7 = r8 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L64
            r7 = r23
            boolean r9 = r1.changedInstance(r7)
            if (r9 == 0) goto L60
            r9 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r9 = 128(0x80, float:1.8E-43)
        L62:
            r3 = r3 | r9
            goto L66
        L64:
            r7 = r23
        L66:
            r9 = r30 & 8
            if (r9 == 0) goto L6d
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L80
        L6d:
            r10 = r8 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L80
            r10 = r24
            boolean r11 = r1.changedInstance(r10)
            if (r11 == 0) goto L7c
            r11 = 2048(0x800, float:2.87E-42)
            goto L7e
        L7c:
            r11 = 1024(0x400, float:1.435E-42)
        L7e:
            r3 = r3 | r11
            goto L82
        L80:
            r10 = r24
        L82:
            r11 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L9b
            r11 = r30 & 16
            if (r11 != 0) goto L95
            r11 = r25
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L97
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L99
        L95:
            r11 = r25
        L97:
            r12 = 8192(0x2000, float:1.148E-41)
        L99:
            r3 = r3 | r12
            goto L9d
        L9b:
            r11 = r25
        L9d:
            r12 = 196608(0x30000, float:2.75506E-40)
            r12 = r12 & r8
            if (r12 != 0) goto Lb7
            r12 = r30 & 32
            if (r12 != 0) goto Lb1
            r12 = r26
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto Lb3
            r13 = 131072(0x20000, float:1.83671E-40)
            goto Lb5
        Lb1:
            r12 = r26
        Lb3:
            r13 = 65536(0x10000, float:9.1835E-41)
        Lb5:
            r3 = r3 | r13
            goto Lb9
        Lb7:
            r12 = r26
        Lb9:
            r13 = r30 & 64
            r14 = 1572864(0x180000, float:2.204052E-39)
            if (r13 == 0) goto Lc1
            r3 = r3 | r14
            goto Ld3
        Lc1:
            r14 = r14 & r8
            if (r14 != 0) goto Ld3
            r14 = r27
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto Lcf
            r15 = 1048576(0x100000, float:1.469368E-39)
            goto Ld1
        Lcf:
            r15 = 524288(0x80000, float:7.34684E-40)
        Ld1:
            r3 = r3 | r15
            goto Ld5
        Ld3:
            r14 = r27
        Ld5:
            r15 = 599187(0x92493, float:8.3964E-40)
            r15 = r15 & r3
            r0 = 599186(0x92492, float:8.39638E-40)
            if (r15 != r0) goto Lee
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto Le5
            goto Lee
        Le5:
            r1.skipToGroupEnd()
            r3 = r7
            r4 = r10
            r6 = r12
            r7 = r14
            goto L1b4
        Lee:
            r1.startDefaults()
            r0 = r8 & 1
            r17 = -57345(0xffffffffffff1fff, float:NaN)
            r15 = 6
            if (r0 == 0) goto L118
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto L100
            goto L118
        L100:
            r1.skipToGroupEnd()
            r0 = r30 & 16
            if (r0 == 0) goto L109
            r3 = r3 & r17
        L109:
            r0 = r30 & 32
            if (r0 == 0) goto L111
            r0 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = r3 & r0
        L111:
            r9 = r3
            r0 = r5
        L113:
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r14
            goto L159
        L118:
            if (r4 == 0) goto L11f
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L120
        L11f:
            r0 = r5
        L120:
            if (r6 == 0) goto L129
            androidx.compose.material3.ComposableSingletons$AppBarKt r4 = androidx.compose.material3.ComposableSingletons$AppBarKt.INSTANCE
            kotlin.jvm.functions.Function2 r4 = r4.m1636getLambda9$material3_release()
            r7 = r4
        L129:
            if (r9 == 0) goto L132
            androidx.compose.material3.ComposableSingletons$AppBarKt r4 = androidx.compose.material3.ComposableSingletons$AppBarKt.INSTANCE
            kotlin.jvm.functions.Function3 r4 = r4.m1620getLambda10$material3_release()
            r10 = r4
        L132:
            r4 = r30 & 16
            if (r4 == 0) goto L13f
            androidx.compose.material3.TopAppBarDefaults r4 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r4 = r4.getWindowInsets(r1, r15)
            r3 = r3 & r17
            r11 = r4
        L13f:
            r4 = r30 & 32
            if (r4 == 0) goto L14e
            androidx.compose.material3.TopAppBarDefaults r4 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            androidx.compose.material3.TopAppBarColors r4 = r4.mediumTopAppBarColors(r1, r15)
            r5 = -458753(0xfffffffffff8ffff, float:NaN)
            r3 = r3 & r5
            r12 = r4
        L14e:
            if (r13 == 0) goto L157
            r4 = 0
            r9 = r3
            r6 = r4
            r3 = r10
            r4 = r11
            r5 = r12
            goto L159
        L157:
            r9 = r3
            goto L113
        L159:
            r1.endDefaults()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L16b
            r10 = -1
            java.lang.String r11 = "androidx.compose.material3.MediumTopAppBar (AppBar.kt:400)"
            r12 = 1805417862(0x6b9c7d86, float:3.783704E26)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r9, r10, r11)
        L16b:
            androidx.compose.material3.TopAppBarDefaults r10 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            float r13 = r10.m2539getMediumAppBarCollapsedHeightD9Ej5fM()
            androidx.compose.material3.TopAppBarDefaults r10 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            float r14 = r10.m2540getMediumAppBarExpandedHeightD9Ej5fM()
            r10 = r9 & 14
            r11 = 221184(0x36000, float:3.09945E-40)
            r10 = r10 | r11
            r11 = r9 & 112(0x70, float:1.57E-43)
            r10 = r10 | r11
            r11 = r9 & 896(0x380, float:1.256E-42)
            r10 = r10 | r11
            r11 = r9 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r11
            int r9 = r9 << r15
            r11 = 3670016(0x380000, float:5.142788E-39)
            r11 = r11 & r9
            r10 = r10 | r11
            r11 = 29360128(0x1c00000, float:7.052966E-38)
            r11 = r11 & r9
            r10 = r10 | r11
            r11 = 234881024(0xe000000, float:1.5777218E-30)
            r9 = r9 & r11
            r19 = r10 | r9
            r20 = 0
            r9 = r21
            r10 = r0
            r11 = r7
            r12 = r3
            r15 = r4
            r16 = r5
            r17 = r6
            r18 = r1
            m1450MediumTopAppBaroKE7A98(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L1ae
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1ae:
            r11 = r4
            r4 = r3
            r3 = r7
            r7 = r6
            r6 = r5
            r5 = r0
        L1b4:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L1cd
            androidx.compose.material3.AppBarKt$MediumTopAppBar$1 r12 = new androidx.compose.material3.AppBarKt$MediumTopAppBar$1
            r0 = r12
            r1 = r21
            r2 = r5
            r5 = r11
            r8 = r29
            r9 = r30
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r10.updateScope(r12)
        L1cd:
            return
    }

    /* renamed from: MediumTopAppBar-oKE7A98  reason: not valid java name */
    public static final void m1450MediumTopAppBaroKE7A98(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.ui.Modifier r31, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r32, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r33, float r34, float r35, androidx.compose.foundation.layout.WindowInsets r36, androidx.compose.material3.TopAppBarColors r37, androidx.compose.material3.TopAppBarScrollBehavior r38, androidx.compose.runtime.Composer r39, int r40, int r41) {
            r10 = r40
            r11 = r41
            r0 = 1879191686(0x70023086, float:1.6116685E29)
            r1 = r39
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(MediumTopAppBar)P(7,4,5!1,1:c#ui.unit.Dp,3:c#ui.unit.Dp,8)465@23246L12,466@23308L23,472@23523L5,473@23594L5,469@23393L947:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r11 & 1
            if (r2 == 0) goto L1c
            r2 = r10 | 6
            r3 = r2
            r2 = r30
            goto L30
        L1c:
            r2 = r10 & 6
            if (r2 != 0) goto L2d
            r2 = r30
            boolean r3 = r1.changedInstance(r2)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r10
            goto L30
        L2d:
            r2 = r30
            r3 = r10
        L30:
            r4 = r11 & 2
            if (r4 == 0) goto L37
            r3 = r3 | 48
            goto L4a
        L37:
            r5 = r10 & 48
            if (r5 != 0) goto L4a
            r5 = r31
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L46
            r6 = 32
            goto L48
        L46:
            r6 = 16
        L48:
            r3 = r3 | r6
            goto L4c
        L4a:
            r5 = r31
        L4c:
            r6 = r11 & 4
            if (r6 == 0) goto L53
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r7 = r10 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L66
            r7 = r32
            boolean r8 = r1.changedInstance(r7)
            if (r8 == 0) goto L62
            r8 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r8 = 128(0x80, float:1.8E-43)
        L64:
            r3 = r3 | r8
            goto L68
        L66:
            r7 = r32
        L68:
            r8 = r11 & 8
            if (r8 == 0) goto L6f
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r9 = r10 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L82
            r9 = r33
            boolean r12 = r1.changedInstance(r9)
            if (r12 == 0) goto L7e
            r12 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r12 = 1024(0x400, float:1.435E-42)
        L80:
            r3 = r3 | r12
            goto L84
        L82:
            r9 = r33
        L84:
            r12 = r11 & 16
            if (r12 == 0) goto L8b
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9e
        L8b:
            r13 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L9e
            r13 = r34
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto L9a
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r14 = 8192(0x2000, float:1.148E-41)
        L9c:
            r3 = r3 | r14
            goto La0
        L9e:
            r13 = r34
        La0:
            r14 = r11 & 32
            r15 = 196608(0x30000, float:2.75506E-40)
            if (r14 == 0) goto La8
            r3 = r3 | r15
            goto Lbb
        La8:
            r15 = r15 & r10
            if (r15 != 0) goto Lbb
            r15 = r35
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto Lb6
            r16 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb6:
            r16 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r3 = r3 | r16
            goto Lbd
        Lbb:
            r15 = r35
        Lbd:
            r16 = 1572864(0x180000, float:2.204052E-39)
            r16 = r10 & r16
            if (r16 != 0) goto Ld7
            r16 = r11 & 64
            r0 = r36
            if (r16 != 0) goto Ld2
            boolean r17 = r1.changed(r0)
            if (r17 == 0) goto Ld2
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto Ld4
        Ld2:
            r17 = 524288(0x80000, float:7.34684E-40)
        Ld4:
            r3 = r3 | r17
            goto Ld9
        Ld7:
            r0 = r36
        Ld9:
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            r17 = r10 & r17
            if (r17 != 0) goto Lf5
            r0 = r11 & 128(0x80, float:1.8E-43)
            if (r0 != 0) goto Lee
            r0 = r37
            boolean r17 = r1.changed(r0)
            if (r17 == 0) goto Lf0
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf2
        Lee:
            r0 = r37
        Lf0:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Lf2:
            r3 = r3 | r17
            goto Lf7
        Lf5:
            r0 = r37
        Lf7:
            r0 = r11 & 256(0x100, float:3.59E-43)
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto L102
            r3 = r3 | r17
            r2 = r38
            goto L115
        L102:
            r17 = r10 & r17
            r2 = r38
            if (r17 != 0) goto L115
            boolean r17 = r1.changed(r2)
            if (r17 == 0) goto L111
            r17 = 67108864(0x4000000, float:1.5046328E-36)
            goto L113
        L111:
            r17 = 33554432(0x2000000, float:9.403955E-38)
        L113:
            r3 = r3 | r17
        L115:
            r17 = 38347923(0x2492493, float:1.4777644E-37)
            r2 = r3 & r17
            r5 = 38347922(0x2492492, float:1.4777643E-37)
            if (r2 != r5) goto L137
            boolean r2 = r1.getSkipping()
            if (r2 != 0) goto L126
            goto L137
        L126:
            r1.skipToGroupEnd()
            r2 = r31
            r8 = r37
            r3 = r7
            r4 = r9
            r5 = r13
            r6 = r15
            r7 = r36
            r9 = r38
            goto L283
        L137:
            r1.startDefaults()
            r2 = r10 & 1
            r17 = -3670017(0xffffffffffc7ffff, float:NaN)
            r5 = 6
            if (r2 == 0) goto L169
            boolean r2 = r1.getDefaultsInvalid()
            if (r2 == 0) goto L149
            goto L169
        L149:
            r1.skipToGroupEnd()
            r0 = r11 & 64
            if (r0 == 0) goto L152
            r3 = r3 & r17
        L152:
            r0 = r11 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L15a
            r0 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r3 = r3 & r0
        L15a:
            r2 = r31
            r0 = r37
            r12 = r3
            r4 = r7
            r6 = r9
            r7 = r13
            r8 = r15
            r9 = r36
        L165:
            r3 = r38
            goto L1c7
        L169:
            if (r4 == 0) goto L170
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L172
        L170:
            r2 = r31
        L172:
            if (r6 == 0) goto L17b
            androidx.compose.material3.ComposableSingletons$AppBarKt r4 = androidx.compose.material3.ComposableSingletons$AppBarKt.INSTANCE
            kotlin.jvm.functions.Function2 r4 = r4.m1621getLambda11$material3_release()
            goto L17c
        L17b:
            r4 = r7
        L17c:
            if (r8 == 0) goto L185
            androidx.compose.material3.ComposableSingletons$AppBarKt r6 = androidx.compose.material3.ComposableSingletons$AppBarKt.INSTANCE
            kotlin.jvm.functions.Function3 r6 = r6.m1622getLambda12$material3_release()
            goto L186
        L185:
            r6 = r9
        L186:
            if (r12 == 0) goto L18f
            androidx.compose.material3.TopAppBarDefaults r7 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            float r7 = r7.m2539getMediumAppBarCollapsedHeightD9Ej5fM()
            goto L190
        L18f:
            r7 = r13
        L190:
            if (r14 == 0) goto L199
            androidx.compose.material3.TopAppBarDefaults r8 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            float r8 = r8.m2540getMediumAppBarExpandedHeightD9Ej5fM()
            goto L19a
        L199:
            r8 = r15
        L19a:
            r9 = r11 & 64
            if (r9 == 0) goto L1a7
            androidx.compose.material3.TopAppBarDefaults r9 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r9 = r9.getWindowInsets(r1, r5)
            r3 = r3 & r17
            goto L1a9
        L1a7:
            r9 = r36
        L1a9:
            r12 = r11 & 128(0x80, float:1.8E-43)
            if (r12 == 0) goto L1b8
            androidx.compose.material3.TopAppBarDefaults r12 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            androidx.compose.material3.TopAppBarColors r12 = r12.mediumTopAppBarColors(r1, r5)
            r13 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r3 = r3 & r13
            goto L1ba
        L1b8:
            r12 = r37
        L1ba:
            if (r0 == 0) goto L1c4
            r0 = 0
            r29 = r3
            r3 = r0
            r0 = r12
            r12 = r29
            goto L1c7
        L1c4:
            r0 = r12
            r12 = r3
            goto L165
        L1c7:
            r1.endDefaults()
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L1d9
            r13 = -1
            java.lang.String r14 = "androidx.compose.material3.MediumTopAppBar (AppBar.kt:469)"
            r15 = 1879191686(0x70023086, float:1.6116685E29)
            androidx.compose.runtime.ComposerKt.traceEventStart(r15, r12, r13, r14)
        L1d9:
            androidx.compose.material3.tokens.TopAppBarMediumTokens r13 = androidx.compose.material3.tokens.TopAppBarMediumTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r13 = r13.getHeadlineFont()
            androidx.compose.ui.text.TextStyle r14 = androidx.compose.material3.TypographyKt.getValue(r13, r1, r5)
            androidx.compose.material3.tokens.TopAppBarSmallTokens r13 = androidx.compose.material3.tokens.TopAppBarSmallTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r13 = r13.getHeadlineFont()
            androidx.compose.ui.text.TextStyle r17 = androidx.compose.material3.TypographyKt.getValue(r13, r1, r5)
            float r15 = androidx.compose.material3.AppBarKt.MediumTitleBottomPadding
            androidx.compose.ui.unit.Dp$Companion r5 = androidx.compose.ui.unit.Dp.Companion
            float r5 = r5.m6319getUnspecifiedD9Ej5fM()
            boolean r5 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r7, r5)
            if (r5 != 0) goto L20b
            androidx.compose.ui.unit.Dp$Companion r5 = androidx.compose.ui.unit.Dp.Companion
            float r5 = r5.m6318getInfinityD9Ej5fM()
            boolean r5 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r7, r5)
            if (r5 == 0) goto L208
            goto L20b
        L208:
            r20 = r7
            goto L213
        L20b:
            androidx.compose.material3.TopAppBarDefaults r5 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            float r5 = r5.m2539getMediumAppBarCollapsedHeightD9Ej5fM()
            r20 = r5
        L213:
            androidx.compose.ui.unit.Dp$Companion r5 = androidx.compose.ui.unit.Dp.Companion
            float r5 = r5.m6319getUnspecifiedD9Ej5fM()
            boolean r5 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r8, r5)
            if (r5 != 0) goto L22f
            androidx.compose.ui.unit.Dp$Companion r5 = androidx.compose.ui.unit.Dp.Companion
            float r5 = r5.m6318getInfinityD9Ej5fM()
            boolean r5 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r8, r5)
            if (r5 == 0) goto L22c
            goto L22f
        L22c:
            r21 = r8
            goto L237
        L22f:
            androidx.compose.material3.TopAppBarDefaults r5 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            float r5 = r5.m2540getMediumAppBarExpandedHeightD9Ej5fM()
            r21 = r5
        L237:
            int r5 = r12 >> 3
            r5 = r5 & 14
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            int r13 = r12 << 3
            r13 = r13 & 112(0x70, float:1.57E-43)
            r5 = r5 | r13
            int r13 = r12 << 12
            r16 = 57344(0xe000, float:8.0356E-41)
            r16 = r13 & r16
            r5 = r5 | r16
            r16 = 3670016(0x380000, float:5.142788E-39)
            r16 = r13 & r16
            r5 = r5 | r16
            r16 = 29360128(0x1c00000, float:7.052966E-38)
            r13 = r13 & r16
            r26 = r5 | r13
            int r5 = r12 >> 18
            r5 = r5 & 1022(0x3fe, float:1.432E-42)
            r27 = r5
            r28 = 0
            r12 = r2
            r13 = r30
            r16 = r30
            r18 = r4
            r19 = r6
            r22 = r9
            r23 = r0
            r24 = r3
            r25 = r1
            m1454TwoRowsTopAppBarnS6u9G4(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L27c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L27c:
            r5 = r7
            r7 = r9
            r9 = r3
            r3 = r4
            r4 = r6
            r6 = r8
            r8 = r0
        L283:
            androidx.compose.runtime.ScopeUpdateScope r12 = r1.endRestartGroup()
            if (r12 == 0) goto L29a
            androidx.compose.material3.AppBarKt$MediumTopAppBar$2 r13 = new androidx.compose.material3.AppBarKt$MediumTopAppBar$2
            r0 = r13
            r1 = r30
            r10 = r40
            r11 = r41
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L29a:
            return
    }

    /* renamed from: SingleRowTopAppBar-cJHQLPU  reason: not valid java name */
    private static final void m1451SingleRowTopAppBarcJHQLPU(androidx.compose.ui.Modifier r36, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r37, androidx.compose.ui.text.TextStyle r38, boolean r39, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r40, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r41, float r42, androidx.compose.foundation.layout.WindowInsets r43, androidx.compose.material3.TopAppBarColors r44, androidx.compose.material3.TopAppBarScrollBehavior r45, androidx.compose.runtime.Composer r46, int r47, int r48) {
            r6 = r41
            r5 = r42
            r4 = r44
            r3 = r45
            r2 = r47
            r1 = r48
            r0 = -342194911(0xffffffffeb9a8521, float:-3.7360652E26)
            r7 = r46
            androidx.compose.runtime.Composer r15 = r7.startRestartGroup(r0)
            java.lang.String r7 = "C(SingleRowTopAppBar)P(4,7,8,1,5!1,3:c#ui.unit.Dp,9)*1865@85622L7,1866@85690L284,1866@85679L295,1879@86382L321,1887@86744L178,1894@87005L197,1926@88369L1014,1926@88285L1098:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r7)
            r7 = r1 & 1
            if (r7 == 0) goto L24
            r8 = r2 | 6
            r9 = r8
            r8 = r36
            goto L38
        L24:
            r8 = r2 & 6
            if (r8 != 0) goto L35
            r8 = r36
            boolean r9 = r15.changed(r8)
            if (r9 == 0) goto L32
            r9 = 4
            goto L33
        L32:
            r9 = 2
        L33:
            r9 = r9 | r2
            goto L38
        L35:
            r8 = r36
            r9 = r2
        L38:
            r10 = r1 & 2
            if (r10 == 0) goto L41
            r9 = r9 | 48
            r14 = r37
            goto L53
        L41:
            r10 = r2 & 48
            r14 = r37
            if (r10 != 0) goto L53
            boolean r10 = r15.changedInstance(r14)
            if (r10 == 0) goto L50
            r10 = 32
            goto L52
        L50:
            r10 = 16
        L52:
            r9 = r9 | r10
        L53:
            r10 = r1 & 4
            if (r10 == 0) goto L5c
            r9 = r9 | 384(0x180, float:5.38E-43)
            r13 = r38
            goto L6e
        L5c:
            r10 = r2 & 384(0x180, float:5.38E-43)
            r13 = r38
            if (r10 != 0) goto L6e
            boolean r10 = r15.changed(r13)
            if (r10 == 0) goto L6b
            r10 = 256(0x100, float:3.59E-43)
            goto L6d
        L6b:
            r10 = 128(0x80, float:1.8E-43)
        L6d:
            r9 = r9 | r10
        L6e:
            r10 = r1 & 8
            if (r10 == 0) goto L77
            r9 = r9 | 3072(0xc00, float:4.305E-42)
            r12 = r39
            goto L89
        L77:
            r10 = r2 & 3072(0xc00, float:4.305E-42)
            r12 = r39
            if (r10 != 0) goto L89
            boolean r10 = r15.changed(r12)
            if (r10 == 0) goto L86
            r10 = 2048(0x800, float:2.87E-42)
            goto L88
        L86:
            r10 = 1024(0x400, float:1.435E-42)
        L88:
            r9 = r9 | r10
        L89:
            r10 = r1 & 16
            if (r10 == 0) goto L92
            r9 = r9 | 24576(0x6000, float:3.4438E-41)
            r11 = r40
            goto La4
        L92:
            r10 = r2 & 24576(0x6000, float:3.4438E-41)
            r11 = r40
            if (r10 != 0) goto La4
            boolean r10 = r15.changedInstance(r11)
            if (r10 == 0) goto La1
            r10 = 16384(0x4000, float:2.2959E-41)
            goto La3
        La1:
            r10 = 8192(0x2000, float:1.148E-41)
        La3:
            r9 = r9 | r10
        La4:
            r10 = r1 & 32
            r16 = 196608(0x30000, float:2.75506E-40)
            if (r10 == 0) goto Lad
            r9 = r9 | r16
            goto Lbd
        Lad:
            r10 = r2 & r16
            if (r10 != 0) goto Lbd
            boolean r10 = r15.changedInstance(r6)
            if (r10 == 0) goto Lba
            r10 = 131072(0x20000, float:1.83671E-40)
            goto Lbc
        Lba:
            r10 = 65536(0x10000, float:9.1835E-41)
        Lbc:
            r9 = r9 | r10
        Lbd:
            r10 = r1 & 64
            r16 = 1572864(0x180000, float:2.204052E-39)
            if (r10 == 0) goto Lc6
            r9 = r9 | r16
            goto Ld6
        Lc6:
            r10 = r2 & r16
            if (r10 != 0) goto Ld6
            boolean r10 = r15.changed(r5)
            if (r10 == 0) goto Ld3
            r10 = 1048576(0x100000, float:1.469368E-39)
            goto Ld5
        Ld3:
            r10 = 524288(0x80000, float:7.34684E-40)
        Ld5:
            r9 = r9 | r10
        Ld6:
            r10 = r1 & 128(0x80, float:1.8E-43)
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            if (r10 == 0) goto Ldf
            r9 = r9 | r16
            goto Lf3
        Ldf:
            r10 = r2 & r16
            if (r10 != 0) goto Lf3
            r10 = r43
            boolean r16 = r15.changed(r10)
            if (r16 == 0) goto Lee
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf0
        Lee:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Lf0:
            r9 = r9 | r16
            goto Lf5
        Lf3:
            r10 = r43
        Lf5:
            r0 = r1 & 256(0x100, float:3.59E-43)
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto Lfe
            r9 = r9 | r17
            goto L10e
        Lfe:
            r0 = r2 & r17
            if (r0 != 0) goto L10e
            boolean r0 = r15.changed(r4)
            if (r0 == 0) goto L10b
            r0 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10d
        L10b:
            r0 = 33554432(0x2000000, float:9.403955E-38)
        L10d:
            r9 = r9 | r0
        L10e:
            r0 = r1 & 512(0x200, float:7.17E-43)
            r17 = 805306368(0x30000000, float:4.656613E-10)
            if (r0 == 0) goto L117
            r9 = r9 | r17
            goto L127
        L117:
            r0 = r2 & r17
            if (r0 != 0) goto L127
            boolean r0 = r15.changed(r3)
            if (r0 == 0) goto L124
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            goto L126
        L124:
            r0 = 268435456(0x10000000, float:2.524355E-29)
        L126:
            r9 = r9 | r0
        L127:
            r0 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r0 & r9
            r14 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r14) goto L13e
            boolean r0 = r15.getSkipping()
            if (r0 != 0) goto L137
            goto L13e
        L137:
            r15.skipToGroupEnd()
            r1 = r8
            r3 = r15
            goto L315
        L13e:
            if (r7 == 0) goto L145
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L146
        L145:
            r0 = r8
        L146:
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto L155
            r7 = -1
            java.lang.String r8 = "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:1861)"
            r14 = -342194911(0xffffffffeb9a8521, float:-3.7360652E26)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r9, r7, r8)
        L155:
            boolean r7 = java.lang.Float.isNaN(r42)
            if (r7 != 0) goto L33d
            r7 = 2139095040(0x7f800000, float:Infinity)
            int r7 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r7 != 0) goto L163
            r7 = 1
            goto L164
        L163:
            r7 = 0
        L164:
            if (r7 != 0) goto L33d
            androidx.compose.runtime.ProvidableCompositionLocal r7 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r7 = (androidx.compose.runtime.CompositionLocal) r7
            r8 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r14 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r8, r14)
            java.lang.Object r7 = r15.consume(r7)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.ui.unit.Density r7 = (androidx.compose.ui.unit.Density) r7
            float r7 = r7.mo373toPx0680j_4(r5)
            r8 = 0
            float r7 = kotlin.ranges.RangesKt.coerceAtLeast(r7, r8)
            r8 = -1193658092(0xffffffffb8da3914, float:-1.0405682E-4)
            java.lang.String r14 = "CC(remember):AppBar.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r8, r14)
            r8 = 1879048192(0x70000000, float:1.5845633E29)
            r9 = r9 & r8
            r8 = 536870912(0x20000000, float:1.0842022E-19)
            if (r9 != r8) goto L197
            r8 = 1
            goto L198
        L197:
            r8 = 0
        L198:
            boolean r17 = r15.changed(r7)
            r8 = r8 | r17
            java.lang.Object r1 = r15.rememberedValue()
            if (r8 != 0) goto L1ac
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r1 != r8) goto L1b6
        L1ac:
            androidx.compose.material3.AppBarKt$SingleRowTopAppBar$2$1 r1 = new androidx.compose.material3.AppBarKt$SingleRowTopAppBar$2$1
            r1.<init>(r3, r7)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r15.updateRememberedValue(r1)
        L1b6:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r7 = 0
            androidx.compose.runtime.EffectsKt.SideEffect(r1, r15, r7)
            r1 = -1193635911(0xffffffffb8da8fb9, float:-1.04218205E-4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r14)
            r1 = 536870912(0x20000000, float:1.0842022E-19)
            if (r9 != r1) goto L1cb
            r8 = 1
            goto L1cc
        L1cb:
            r8 = r7
        L1cc:
            java.lang.Object r1 = r15.rememberedValue()
            if (r8 != 0) goto L1da
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r1 != r8) goto L1e8
        L1da:
            androidx.compose.material3.AppBarKt$SingleRowTopAppBar$colorTransitionFraction$2$1 r1 = new androidx.compose.material3.AppBarKt$SingleRowTopAppBar$colorTransitionFraction$2$1
            r1.<init>(r3)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.runtime.State r1 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r1)
            r15.updateRememberedValue(r1)
        L1e8:
            androidx.compose.runtime.State r1 = (androidx.compose.runtime.State) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            float r1 = SingleRowTopAppBar_cJHQLPU$lambda$9(r1)
            long r16 = r4.m2529containerColorvNxB06k$material3_release(r1)
            r1 = 1137180672(0x43c80000, float:400.0)
            r8 = 5
            r7 = 0
            r19 = r14
            r14 = 0
            androidx.compose.animation.core.SpringSpec r1 = androidx.compose.animation.core.AnimationSpecKt.spring$default(r7, r1, r14, r8, r14)
            androidx.compose.animation.core.AnimationSpec r1 = (androidx.compose.animation.core.AnimationSpec) r1
            r20 = 48
            r21 = 12
            r22 = 0
            r23 = 0
            r18 = 0
            r7 = r16
            r24 = r9
            r9 = r1
            r10 = r22
            r11 = r23
            r12 = r15
            r13 = r20
            r1 = r19
            r2 = 536870912(0x20000000, float:1.0842022E-19)
            r14 = r21
            androidx.compose.runtime.State r7 = androidx.compose.animation.SingleValueAnimationKt.m114animateColorAsStateeuL9pac(r7, r9, r10, r11, r12, r13, r14)
            androidx.compose.material3.AppBarKt$SingleRowTopAppBar$actionsRow$1 r8 = new androidx.compose.material3.AppBarKt$SingleRowTopAppBar$actionsRow$1
            r8.<init>(r6)
            r9 = 54
            r10 = 1370231018(0x51ac10ea, float:9.237727E10)
            r14 = 1
            androidx.compose.runtime.internal.ComposableLambda r8 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r10, r14, r8, r15, r9)
            r17 = r8
            kotlin.jvm.functions.Function2 r17 = (kotlin.jvm.functions.Function2) r17
            r8 = -1193605157(0xffffffffb8db07db, float:-1.0444197E-4)
            r15.startReplaceGroup(r8)
            java.lang.String r8 = "1908@87542L55,1908@87519L78,1909@87631L283"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r8)
            if (r3 == 0) goto L2bc
            boolean r8 = r45.isPinned()
            if (r8 != 0) goto L2bc
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.foundation.gestures.Orientation r27 = androidx.compose.foundation.gestures.Orientation.Vertical
            r9 = -1193599057(0xffffffffb8db1faf, float:-1.0448635E-4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r9, r1)
            r9 = r24
            if (r9 != r2) goto L258
            r10 = r14
            goto L259
        L258:
            r10 = 0
        L259:
            java.lang.Object r11 = r15.rememberedValue()
            if (r10 != 0) goto L267
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r11 != r10) goto L272
        L267:
            androidx.compose.material3.AppBarKt$SingleRowTopAppBar$appBarDragModifier$1$1 r10 = new androidx.compose.material3.AppBarKt$SingleRowTopAppBar$appBarDragModifier$1$1
            r10.<init>(r3)
            r11 = r10
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            r15.updateRememberedValue(r11)
        L272:
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r10 = 0
            androidx.compose.foundation.gestures.DraggableState r26 = androidx.compose.foundation.gestures.DraggableKt.rememberDraggableState(r11, r15, r10)
            r25 = r8
            androidx.compose.ui.Modifier r25 = (androidx.compose.ui.Modifier) r25
            r8 = -1193595981(0xffffffffb8db2bb3, float:-1.04508734E-4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r8, r1)
            if (r9 != r2) goto L289
            r10 = r14
        L289:
            java.lang.Object r1 = r15.rememberedValue()
            if (r10 != 0) goto L297
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r1 != r2) goto L2a2
        L297:
            androidx.compose.material3.AppBarKt$SingleRowTopAppBar$appBarDragModifier$2$1 r1 = new androidx.compose.material3.AppBarKt$SingleRowTopAppBar$appBarDragModifier$2$1
            r2 = 0
            r1.<init>(r3, r2)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            r15.updateRememberedValue(r1)
        L2a2:
            r32 = r1
            kotlin.jvm.functions.Function3 r32 = (kotlin.jvm.functions.Function3) r32
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r34 = 188(0xbc, float:2.63E-43)
            r35 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r33 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.gestures.DraggableKt.draggable$default(r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            goto L2c0
        L2bc:
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
        L2c0:
            r15.endReplaceGroup()
            androidx.compose.ui.Modifier r1 = r0.then(r1)
            long r18 = SingleRowTopAppBar_cJHQLPU$lambda$10(r7)
            androidx.compose.material3.AppBarKt$SingleRowTopAppBar$3 r2 = new androidx.compose.material3.AppBarKt$SingleRowTopAppBar$3
            r7 = r2
            r8 = r43
            r9 = r42
            r10 = r45
            r11 = r44
            r12 = r37
            r13 = r38
            r20 = r0
            r0 = r14
            r14 = r39
            r3 = r15
            r15 = r40
            r16 = r17
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r7 = 54
            r8 = -1943739546(0xffffffff8c24e366, float:-1.2702531E-31)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r8, r0, r2, r3, r7)
            r16 = r0
            kotlin.jvm.functions.Function2 r16 = (kotlin.jvm.functions.Function2) r16
            r0 = 12582912(0xc00000, float:1.7632415E-38)
            r2 = 122(0x7a, float:1.71E-43)
            r8 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r7 = r1
            r9 = r18
            r17 = r3
            r18 = r0
            r19 = r2
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r7, r8, r9, r11, r13, r14, r15, r16, r17, r18, r19)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L313
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L313:
            r1 = r20
        L315:
            androidx.compose.runtime.ScopeUpdateScope r13 = r3.endRestartGroup()
            if (r13 == 0) goto L33c
            androidx.compose.material3.AppBarKt$SingleRowTopAppBar$4 r14 = new androidx.compose.material3.AppBarKt$SingleRowTopAppBar$4
            r0 = r14
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r6 = r41
            r7 = r42
            r8 = r43
            r9 = r44
            r10 = r45
            r11 = r47
            r12 = r48
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L33c:
            return
        L33d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The expandedHeight is expected to be specified and finite"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    private static final long SingleRowTopAppBar_cJHQLPU$lambda$10(androidx.compose.runtime.State<androidx.compose.ui.graphics.Color> r2) {
            java.lang.Object r2 = r2.getValue()
            androidx.compose.ui.graphics.Color r2 = (androidx.compose.ui.graphics.Color) r2
            long r0 = r2.m3850unboximpl()
            return r0
    }

    private static final float SingleRowTopAppBar_cJHQLPU$lambda$9(androidx.compose.runtime.State<java.lang.Float> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Deprecated in favor of TopAppBar with expandedHeight parameter")
    public static final /* synthetic */ void TopAppBar(kotlin.jvm.functions.Function2 r20, androidx.compose.ui.Modifier r21, kotlin.jvm.functions.Function2 r22, kotlin.jvm.functions.Function3 r23, androidx.compose.foundation.layout.WindowInsets r24, androidx.compose.material3.TopAppBarColors r25, androidx.compose.material3.TopAppBarScrollBehavior r26, androidx.compose.runtime.Composer r27, int r28, int r29) {
            r8 = r28
            r0 = 1906353009(0x71a0a371, float:1.5908861E30)
            r1 = r27
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(TopAppBar)P(5,2,3!1,6)142@6819L12,143@6881L17,146@6960L306:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r29 & 1
            if (r2 == 0) goto L1a
            r2 = r8 | 6
            r3 = r2
            r2 = r20
            goto L2e
        L1a:
            r2 = r8 & 6
            if (r2 != 0) goto L2b
            r2 = r20
            boolean r3 = r1.changedInstance(r2)
            if (r3 == 0) goto L28
            r3 = 4
            goto L29
        L28:
            r3 = 2
        L29:
            r3 = r3 | r8
            goto L2e
        L2b:
            r2 = r20
            r3 = r8
        L2e:
            r4 = r29 & 2
            if (r4 == 0) goto L35
            r3 = r3 | 48
            goto L48
        L35:
            r5 = r8 & 48
            if (r5 != 0) goto L48
            r5 = r21
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L44
            r6 = 32
            goto L46
        L44:
            r6 = 16
        L46:
            r3 = r3 | r6
            goto L4a
        L48:
            r5 = r21
        L4a:
            r6 = r29 & 4
            if (r6 == 0) goto L51
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L64
        L51:
            r7 = r8 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L64
            r7 = r22
            boolean r9 = r1.changedInstance(r7)
            if (r9 == 0) goto L60
            r9 = 256(0x100, float:3.59E-43)
            goto L62
        L60:
            r9 = 128(0x80, float:1.8E-43)
        L62:
            r3 = r3 | r9
            goto L66
        L64:
            r7 = r22
        L66:
            r9 = r29 & 8
            if (r9 == 0) goto L6d
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L80
        L6d:
            r10 = r8 & 3072(0xc00, float:4.305E-42)
            if (r10 != 0) goto L80
            r10 = r23
            boolean r11 = r1.changedInstance(r10)
            if (r11 == 0) goto L7c
            r11 = 2048(0x800, float:2.87E-42)
            goto L7e
        L7c:
            r11 = 1024(0x400, float:1.435E-42)
        L7e:
            r3 = r3 | r11
            goto L82
        L80:
            r10 = r23
        L82:
            r11 = r8 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto L9b
            r11 = r29 & 16
            if (r11 != 0) goto L95
            r11 = r24
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L97
            r12 = 16384(0x4000, float:2.2959E-41)
            goto L99
        L95:
            r11 = r24
        L97:
            r12 = 8192(0x2000, float:1.148E-41)
        L99:
            r3 = r3 | r12
            goto L9d
        L9b:
            r11 = r24
        L9d:
            r12 = 196608(0x30000, float:2.75506E-40)
            r12 = r12 & r8
            if (r12 != 0) goto Lb7
            r12 = r29 & 32
            if (r12 != 0) goto Lb1
            r12 = r25
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto Lb3
            r13 = 131072(0x20000, float:1.83671E-40)
            goto Lb5
        Lb1:
            r12 = r25
        Lb3:
            r13 = 65536(0x10000, float:9.1835E-41)
        Lb5:
            r3 = r3 | r13
            goto Lb9
        Lb7:
            r12 = r25
        Lb9:
            r13 = r29 & 64
            r14 = 1572864(0x180000, float:2.204052E-39)
            if (r13 == 0) goto Lc1
            r3 = r3 | r14
            goto Ld3
        Lc1:
            r14 = r14 & r8
            if (r14 != 0) goto Ld3
            r14 = r26
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto Lcf
            r15 = 1048576(0x100000, float:1.469368E-39)
            goto Ld1
        Lcf:
            r15 = 524288(0x80000, float:7.34684E-40)
        Ld1:
            r3 = r3 | r15
            goto Ld5
        Ld3:
            r14 = r26
        Ld5:
            r15 = 599187(0x92493, float:8.3964E-40)
            r15 = r15 & r3
            r0 = 599186(0x92492, float:8.39638E-40)
            if (r15 != r0) goto Lee
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto Le5
            goto Lee
        Le5:
            r1.skipToGroupEnd()
            r3 = r7
            r4 = r10
            r6 = r12
            r7 = r14
            goto L1a9
        Lee:
            r1.startDefaults()
            r0 = r8 & 1
            r15 = -458753(0xfffffffffff8ffff, float:NaN)
            r17 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L117
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto L102
            goto L117
        L102:
            r1.skipToGroupEnd()
            r0 = r29 & 16
            if (r0 == 0) goto L10b
            r3 = r3 & r17
        L10b:
            r0 = r29 & 32
            if (r0 == 0) goto L110
            r3 = r3 & r15
        L110:
            r9 = r3
            r0 = r5
        L112:
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r14
            goto L156
        L117:
            if (r4 == 0) goto L11e
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L11f
        L11e:
            r0 = r5
        L11f:
            if (r6 == 0) goto L128
            androidx.compose.material3.ComposableSingletons$AppBarKt r4 = androidx.compose.material3.ComposableSingletons$AppBarKt.INSTANCE
            kotlin.jvm.functions.Function2 r4 = r4.m1619getLambda1$material3_release()
            r7 = r4
        L128:
            if (r9 == 0) goto L131
            androidx.compose.material3.ComposableSingletons$AppBarKt r4 = androidx.compose.material3.ComposableSingletons$AppBarKt.INSTANCE
            kotlin.jvm.functions.Function3 r4 = r4.m1629getLambda2$material3_release()
            r10 = r4
        L131:
            r4 = r29 & 16
            r5 = 6
            if (r4 == 0) goto L13f
            androidx.compose.material3.TopAppBarDefaults r4 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r4 = r4.getWindowInsets(r1, r5)
            r3 = r3 & r17
            r11 = r4
        L13f:
            r4 = r29 & 32
            if (r4 == 0) goto L14b
            androidx.compose.material3.TopAppBarDefaults r4 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            androidx.compose.material3.TopAppBarColors r4 = r4.topAppBarColors(r1, r5)
            r3 = r3 & r15
            r12 = r4
        L14b:
            if (r13 == 0) goto L154
            r4 = 0
            r9 = r3
            r6 = r4
            r3 = r10
            r4 = r11
            r5 = r12
            goto L156
        L154:
            r9 = r3
            goto L112
        L156:
            r1.endDefaults()
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L168
            r10 = -1
            java.lang.String r11 = "androidx.compose.material3.TopAppBar (AppBar.kt:146)"
            r12 = 1906353009(0x71a0a371, float:1.5908861E30)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r9, r10, r11)
        L168:
            androidx.compose.material3.TopAppBarDefaults r10 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            float r13 = r10.m2541getTopAppBarExpandedHeightD9Ej5fM()
            r10 = r9 & 14
            r10 = r10 | 24576(0x6000, float:3.4438E-41)
            r11 = r9 & 112(0x70, float:1.57E-43)
            r10 = r10 | r11
            r11 = r9 & 896(0x380, float:1.256E-42)
            r10 = r10 | r11
            r11 = r9 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r11
            int r9 = r9 << 3
            r11 = 458752(0x70000, float:6.42848E-40)
            r11 = r11 & r9
            r10 = r10 | r11
            r11 = 3670016(0x380000, float:5.142788E-39)
            r11 = r11 & r9
            r10 = r10 | r11
            r11 = 29360128(0x1c00000, float:7.052966E-38)
            r9 = r9 & r11
            r18 = r10 | r9
            r19 = 0
            r9 = r20
            r10 = r0
            r11 = r7
            r12 = r3
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r1
            m1452TopAppBarGHTll3U(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L1a3
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1a3:
            r11 = r4
            r4 = r3
            r3 = r7
            r7 = r6
            r6 = r5
            r5 = r0
        L1a9:
            androidx.compose.runtime.ScopeUpdateScope r10 = r1.endRestartGroup()
            if (r10 == 0) goto L1c2
            androidx.compose.material3.AppBarKt$TopAppBar$1 r12 = new androidx.compose.material3.AppBarKt$TopAppBar$1
            r0 = r12
            r1 = r20
            r2 = r5
            r5 = r11
            r8 = r28
            r9 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r10.updateScope(r12)
        L1c2:
            return
    }

    /* renamed from: TopAppBar-GHTll3U  reason: not valid java name */
    public static final void m1452TopAppBarGHTll3U(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r24, androidx.compose.ui.Modifier r25, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r26, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r27, float r28, androidx.compose.foundation.layout.WindowInsets r29, androidx.compose.material3.TopAppBarColors r30, androidx.compose.material3.TopAppBarScrollBehavior r31, androidx.compose.runtime.Composer r32, int r33, int r34) {
            r9 = r33
            r10 = r34
            r0 = 226148675(0xd7ac143, float:7.726983E-31)
            r1 = r32
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(TopAppBar)P(6,3,4!1,2:c#ui.unit.Dp,7)204@9890L12,205@9952L17,211@10162L5,208@10031L579:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r10 & 1
            if (r2 == 0) goto L1c
            r2 = r9 | 6
            r3 = r2
            r2 = r24
            goto L30
        L1c:
            r2 = r9 & 6
            if (r2 != 0) goto L2d
            r2 = r24
            boolean r3 = r1.changedInstance(r2)
            if (r3 == 0) goto L2a
            r3 = 4
            goto L2b
        L2a:
            r3 = 2
        L2b:
            r3 = r3 | r9
            goto L30
        L2d:
            r2 = r24
            r3 = r9
        L30:
            r4 = r10 & 2
            if (r4 == 0) goto L37
            r3 = r3 | 48
            goto L4a
        L37:
            r5 = r9 & 48
            if (r5 != 0) goto L4a
            r5 = r25
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L46
            r6 = 32
            goto L48
        L46:
            r6 = 16
        L48:
            r3 = r3 | r6
            goto L4c
        L4a:
            r5 = r25
        L4c:
            r6 = r10 & 4
            if (r6 == 0) goto L53
            r3 = r3 | 384(0x180, float:5.38E-43)
            goto L66
        L53:
            r7 = r9 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L66
            r7 = r26
            boolean r8 = r1.changedInstance(r7)
            if (r8 == 0) goto L62
            r8 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r8 = 128(0x80, float:1.8E-43)
        L64:
            r3 = r3 | r8
            goto L68
        L66:
            r7 = r26
        L68:
            r8 = r10 & 8
            if (r8 == 0) goto L6f
            r3 = r3 | 3072(0xc00, float:4.305E-42)
            goto L82
        L6f:
            r11 = r9 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L82
            r11 = r27
            boolean r12 = r1.changedInstance(r11)
            if (r12 == 0) goto L7e
            r12 = 2048(0x800, float:2.87E-42)
            goto L80
        L7e:
            r12 = 1024(0x400, float:1.435E-42)
        L80:
            r3 = r3 | r12
            goto L84
        L82:
            r11 = r27
        L84:
            r12 = r10 & 16
            if (r12 == 0) goto L8b
            r3 = r3 | 24576(0x6000, float:3.4438E-41)
            goto L9e
        L8b:
            r13 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L9e
            r13 = r28
            boolean r14 = r1.changed(r13)
            if (r14 == 0) goto L9a
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L9c
        L9a:
            r14 = 8192(0x2000, float:1.148E-41)
        L9c:
            r3 = r3 | r14
            goto La0
        L9e:
            r13 = r28
        La0:
            r14 = 196608(0x30000, float:2.75506E-40)
            r14 = r14 & r9
            if (r14 != 0) goto Lba
            r14 = r10 & 32
            if (r14 != 0) goto Lb4
            r14 = r29
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto Lb6
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb8
        Lb4:
            r14 = r29
        Lb6:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb8:
            r3 = r3 | r15
            goto Lbc
        Lba:
            r14 = r29
        Lbc:
            r15 = 1572864(0x180000, float:2.204052E-39)
            r15 = r15 & r9
            if (r15 != 0) goto Ld7
            r15 = r10 & 64
            if (r15 != 0) goto Ld0
            r15 = r30
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto Ld2
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld4
        Ld0:
            r15 = r30
        Ld2:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld4:
            r3 = r3 | r16
            goto Ld9
        Ld7:
            r15 = r30
        Ld9:
            r0 = r10 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le4
            r3 = r3 | r17
            r2 = r31
            goto Lf7
        Le4:
            r17 = r9 & r17
            r2 = r31
            if (r17 != 0) goto Lf7
            boolean r17 = r1.changed(r2)
            if (r17 == 0) goto Lf3
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf5
        Lf3:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Lf5:
            r3 = r3 | r17
        Lf7:
            r17 = 4793491(0x492493, float:6.717112E-39)
            r2 = r3 & r17
            r5 = 4793490(0x492492, float:6.71711E-39)
            if (r2 != r5) goto L116
            boolean r2 = r1.getSkipping()
            if (r2 != 0) goto L108
            goto L116
        L108:
            r1.skipToGroupEnd()
            r2 = r25
            r8 = r31
            r3 = r7
            r4 = r11
            r5 = r13
            r6 = r14
            r7 = r15
            goto L20d
        L116:
            r1.startDefaults()
            r2 = r9 & 1
            r17 = -458753(0xfffffffffff8ffff, float:NaN)
            r5 = 6
            if (r2 == 0) goto L143
            boolean r2 = r1.getDefaultsInvalid()
            if (r2 == 0) goto L128
            goto L143
        L128:
            r1.skipToGroupEnd()
            r0 = r10 & 32
            if (r0 == 0) goto L131
            r3 = r3 & r17
        L131:
            r0 = r10 & 64
            if (r0 == 0) goto L139
            r0 = -3670017(0xffffffffffc7ffff, float:NaN)
            r3 = r3 & r0
        L139:
            r2 = r25
        L13b:
            r8 = r31
        L13d:
            r0 = r11
            r4 = r14
            r6 = r15
            r11 = r3
            r3 = r13
            goto L188
        L143:
            if (r4 == 0) goto L14a
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L14c
        L14a:
            r2 = r25
        L14c:
            if (r6 == 0) goto L155
            androidx.compose.material3.ComposableSingletons$AppBarKt r4 = androidx.compose.material3.ComposableSingletons$AppBarKt.INSTANCE
            kotlin.jvm.functions.Function2 r4 = r4.m1630getLambda3$material3_release()
            r7 = r4
        L155:
            if (r8 == 0) goto L15e
            androidx.compose.material3.ComposableSingletons$AppBarKt r4 = androidx.compose.material3.ComposableSingletons$AppBarKt.INSTANCE
            kotlin.jvm.functions.Function3 r4 = r4.m1631getLambda4$material3_release()
            r11 = r4
        L15e:
            if (r12 == 0) goto L167
            androidx.compose.material3.TopAppBarDefaults r4 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            float r4 = r4.m2541getTopAppBarExpandedHeightD9Ej5fM()
            r13 = r4
        L167:
            r4 = r10 & 32
            if (r4 == 0) goto L174
            androidx.compose.material3.TopAppBarDefaults r4 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r4 = r4.getWindowInsets(r1, r5)
            r3 = r3 & r17
            r14 = r4
        L174:
            r4 = r10 & 64
            if (r4 == 0) goto L183
            androidx.compose.material3.TopAppBarDefaults r4 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            androidx.compose.material3.TopAppBarColors r4 = r4.topAppBarColors(r1, r5)
            r6 = -3670017(0xffffffffffc7ffff, float:NaN)
            r3 = r3 & r6
            r15 = r4
        L183:
            if (r0 == 0) goto L13b
            r0 = 0
            r8 = r0
            goto L13d
        L188:
            r1.endDefaults()
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L19a
            r12 = -1
            java.lang.String r13 = "androidx.compose.material3.TopAppBar (AppBar.kt:208)"
            r14 = 226148675(0xd7ac143, float:7.726983E-31)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r11, r12, r13)
        L19a:
            androidx.compose.material3.tokens.TopAppBarSmallTokens r12 = androidx.compose.material3.tokens.TopAppBarSmallTokens.INSTANCE
            androidx.compose.material3.tokens.TypographyKeyTokens r12 = r12.getHeadlineFont()
            androidx.compose.ui.text.TextStyle r13 = androidx.compose.material3.TypographyKt.getValue(r12, r1, r5)
            androidx.compose.ui.unit.Dp$Companion r12 = androidx.compose.ui.unit.Dp.Companion
            float r12 = r12.m6319getUnspecifiedD9Ej5fM()
            boolean r12 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r3, r12)
            if (r12 != 0) goto L1c0
            androidx.compose.ui.unit.Dp$Companion r12 = androidx.compose.ui.unit.Dp.Companion
            float r12 = r12.m6318getInfinityD9Ej5fM()
            boolean r12 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r3, r12)
            if (r12 == 0) goto L1bd
            goto L1c0
        L1bd:
            r17 = r3
            goto L1c8
        L1c0:
            androidx.compose.material3.TopAppBarDefaults r12 = androidx.compose.material3.TopAppBarDefaults.INSTANCE
            float r12 = r12.m2541getTopAppBarExpandedHeightD9Ej5fM()
            r17 = r12
        L1c8:
            int r12 = r11 >> 3
            r12 = r12 & 14
            r12 = r12 | 3072(0xc00, float:4.305E-42)
            int r14 = r11 << 3
            r14 = r14 & 112(0x70, float:1.57E-43)
            r12 = r12 | r14
            int r5 = r11 << 6
            r11 = 57344(0xe000, float:8.0356E-41)
            r11 = r11 & r5
            r11 = r11 | r12
            r12 = 458752(0x70000, float:6.42848E-40)
            r12 = r12 & r5
            r11 = r11 | r12
            r12 = 29360128(0x1c00000, float:7.052966E-38)
            r12 = r12 & r5
            r11 = r11 | r12
            r12 = 234881024(0xe000000, float:1.5777218E-30)
            r12 = r12 & r5
            r11 = r11 | r12
            r12 = 1879048192(0x70000000, float:1.5845633E29)
            r5 = r5 & r12
            r22 = r11 | r5
            r23 = 0
            r14 = 0
            r11 = r2
            r12 = r24
            r15 = r7
            r16 = r0
            r18 = r4
            r19 = r6
            r20 = r8
            r21 = r1
            m1451SingleRowTopAppBarcJHQLPU(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L208
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L208:
            r5 = r3
            r3 = r7
            r7 = r6
            r6 = r4
            r4 = r0
        L20d:
            androidx.compose.runtime.ScopeUpdateScope r11 = r1.endRestartGroup()
            if (r11 == 0) goto L224
            androidx.compose.material3.AppBarKt$TopAppBar$2 r12 = new androidx.compose.material3.AppBarKt$TopAppBar$2
            r0 = r12
            r1 = r24
            r9 = r33
            r10 = r34
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r11.updateScope(r12)
        L224:
            return
    }

    /* renamed from: TopAppBarLayout-kXwM9vE  reason: not valid java name */
    private static final void m1453TopAppBarLayoutkXwM9vE(androidx.compose.ui.Modifier r46, androidx.compose.material3.ScrolledOffset r47, long r48, long r50, long r52, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r54, androidx.compose.ui.text.TextStyle r55, float r56, androidx.compose.foundation.layout.Arrangement.Vertical r57, androidx.compose.foundation.layout.Arrangement.Horizontal r58, int r59, boolean r60, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r61, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r62, androidx.compose.runtime.Composer r63, int r64, int r65) {
            r1 = r46
            r2 = r47
            r12 = r57
            r13 = r58
            r14 = r59
            r15 = r60
            r11 = r61
            r10 = r62
            r9 = r64
            r7 = r65
            r0 = -742442296(0xffffffffd3bf3ac8, float:-1.6426499E12)
            r3 = r63
            androidx.compose.runtime.Composer r3 = r3.startRestartGroup(r0)
            java.lang.String r4 = "C(TopAppBarLayout)P(3,6,5:c#ui.graphics.Color,10:c#ui.graphics.Color,0:c#ui.graphics.Color,7,12,8,13,11,9,2,4)2163@98873L5882,2135@97725L7030:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r3, r4)
            r4 = r9 & 6
            if (r4 != 0) goto L31
            boolean r4 = r3.changed(r1)
            if (r4 == 0) goto L2e
            r4 = 4
            goto L2f
        L2e:
            r4 = 2
        L2f:
            r4 = r4 | r9
            goto L32
        L31:
            r4 = r9
        L32:
            r8 = r9 & 48
            if (r8 != 0) goto L4b
            r8 = r9 & 64
            if (r8 != 0) goto L3f
            boolean r8 = r3.changed(r2)
            goto L43
        L3f:
            boolean r8 = r3.changedInstance(r2)
        L43:
            if (r8 == 0) goto L48
            r8 = 32
            goto L4a
        L48:
            r8 = 16
        L4a:
            r4 = r4 | r8
        L4b:
            r8 = r9 & 384(0x180, float:5.38E-43)
            r16 = 256(0x100, float:3.59E-43)
            r17 = 128(0x80, float:1.8E-43)
            r5 = r48
            if (r8 != 0) goto L62
            boolean r19 = r3.changed(r5)
            if (r19 == 0) goto L5e
            r19 = r16
            goto L60
        L5e:
            r19 = r17
        L60:
            r4 = r4 | r19
        L62:
            r8 = r9 & 3072(0xc00, float:4.305E-42)
            r0 = r50
            if (r8 != 0) goto L75
            boolean r20 = r3.changed(r0)
            if (r20 == 0) goto L71
            r20 = 2048(0x800, float:2.87E-42)
            goto L73
        L71:
            r20 = 1024(0x400, float:1.435E-42)
        L73:
            r4 = r4 | r20
        L75:
            r8 = r9 & 24576(0x6000, float:3.4438E-41)
            r5 = r52
            if (r8 != 0) goto L87
            boolean r8 = r3.changed(r5)
            if (r8 == 0) goto L84
            r8 = 16384(0x4000, float:2.2959E-41)
            goto L86
        L84:
            r8 = 8192(0x2000, float:1.148E-41)
        L86:
            r4 = r4 | r8
        L87:
            r8 = 196608(0x30000, float:2.75506E-40)
            r8 = r8 & r9
            if (r8 != 0) goto L9c
            r8 = r54
            boolean r21 = r3.changedInstance(r8)
            if (r21 == 0) goto L97
            r21 = 131072(0x20000, float:1.83671E-40)
            goto L99
        L97:
            r21 = 65536(0x10000, float:9.1835E-41)
        L99:
            r4 = r4 | r21
            goto L9e
        L9c:
            r8 = r54
        L9e:
            r21 = 1572864(0x180000, float:2.204052E-39)
            r21 = r9 & r21
            r8 = r55
            if (r21 != 0) goto Lb3
            boolean r21 = r3.changed(r8)
            if (r21 == 0) goto Laf
            r21 = 1048576(0x100000, float:1.469368E-39)
            goto Lb1
        Laf:
            r21 = 524288(0x80000, float:7.34684E-40)
        Lb1:
            r4 = r4 | r21
        Lb3:
            r21 = 12582912(0xc00000, float:1.7632415E-38)
            r21 = r9 & r21
            r8 = r56
            if (r21 != 0) goto Lc8
            boolean r21 = r3.changed(r8)
            if (r21 == 0) goto Lc4
            r21 = 8388608(0x800000, float:1.1754944E-38)
            goto Lc6
        Lc4:
            r21 = 4194304(0x400000, float:5.877472E-39)
        Lc6:
            r4 = r4 | r21
        Lc8:
            r21 = 100663296(0x6000000, float:2.4074124E-35)
            r21 = r9 & r21
            if (r21 != 0) goto Ldb
            boolean r21 = r3.changed(r12)
            if (r21 == 0) goto Ld7
            r21 = 67108864(0x4000000, float:1.5046328E-36)
            goto Ld9
        Ld7:
            r21 = 33554432(0x2000000, float:9.403955E-38)
        Ld9:
            r4 = r4 | r21
        Ldb:
            r21 = 805306368(0x30000000, float:4.656613E-10)
            r21 = r9 & r21
            if (r21 != 0) goto Lee
            boolean r21 = r3.changed(r13)
            if (r21 == 0) goto Lea
            r21 = 536870912(0x20000000, float:1.0842022E-19)
            goto Lec
        Lea:
            r21 = 268435456(0x10000000, float:2.524355E-29)
        Lec:
            r4 = r4 | r21
        Lee:
            r21 = r7 & 6
            if (r21 != 0) goto L100
            boolean r21 = r3.changed(r14)
            if (r21 == 0) goto Lfb
            r21 = 4
            goto Lfd
        Lfb:
            r21 = 2
        Lfd:
            r21 = r7 | r21
            goto L102
        L100:
            r21 = r7
        L102:
            r22 = r7 & 48
            if (r22 != 0) goto L113
            boolean r22 = r3.changed(r15)
            if (r22 == 0) goto L10f
            r22 = 32
            goto L111
        L10f:
            r22 = 16
        L111:
            r21 = r21 | r22
        L113:
            r0 = r7 & 384(0x180, float:5.38E-43)
            if (r0 != 0) goto L122
            boolean r0 = r3.changedInstance(r11)
            if (r0 == 0) goto L11e
            goto L120
        L11e:
            r16 = r17
        L120:
            r21 = r21 | r16
        L122:
            r0 = r7 & 3072(0xc00, float:4.305E-42)
            if (r0 != 0) goto L133
            boolean r0 = r3.changedInstance(r10)
            if (r0 == 0) goto L12f
            r0 = 2048(0x800, float:2.87E-42)
            goto L131
        L12f:
            r0 = 1024(0x400, float:1.435E-42)
        L131:
            r21 = r21 | r0
        L133:
            r0 = r21
            r1 = 306783379(0x12492493, float:6.34695E-28)
            r1 = r1 & r4
            r5 = 306783378(0x12492492, float:6.3469493E-28)
            if (r1 != r5) goto L150
            r1 = r0 & 1171(0x493, float:1.641E-42)
            r5 = 1170(0x492, float:1.64E-42)
            if (r1 != r5) goto L150
            boolean r1 = r3.getSkipping()
            if (r1 != 0) goto L14b
            goto L150
        L14b:
            r3.skipToGroupEnd()
            goto L547
        L150:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L15e
            java.lang.String r1 = "androidx.compose.material3.TopAppBarLayout (AppBar.kt:2134)"
            r5 = -742442296(0xffffffffd3bf3ac8, float:-1.6426499E12)
            androidx.compose.runtime.ComposerKt.traceEventStart(r5, r4, r0, r1)
        L15e:
            r1 = 1539011656(0x5bbb7448, float:1.0552735E17)
            java.lang.String r5 = "CC(remember):AppBar.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r5)
            r1 = r4 & 112(0x70, float:1.57E-43)
            r5 = 32
            if (r1 == r5) goto L179
            r1 = r4 & 64
            if (r1 == 0) goto L177
            boolean r1 = r3.changedInstance(r2)
            if (r1 == 0) goto L177
            goto L179
        L177:
            r1 = 0
            goto L17a
        L179:
            r1 = 1
        L17a:
            r5 = 1879048192(0x70000000, float:1.5845633E29)
            r5 = r5 & r4
            r6 = 536870912(0x20000000, float:1.0842022E-19)
            if (r5 != r6) goto L183
            r5 = 1
            goto L184
        L183:
            r5 = 0
        L184:
            r1 = r1 | r5
            r5 = 234881024(0xe000000, float:1.5777218E-30)
            r5 = r5 & r4
            r6 = 67108864(0x4000000, float:1.5046328E-36)
            if (r5 != r6) goto L18e
            r5 = 1
            goto L18f
        L18e:
            r5 = 0
        L18f:
            r1 = r1 | r5
            r5 = r0 & 14
            r6 = 4
            if (r5 != r6) goto L197
            r5 = 1
            goto L198
        L197:
            r5 = 0
        L198:
            r1 = r1 | r5
            java.lang.Object r5 = r3.rememberedValue()
            if (r1 != 0) goto L1a7
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r5 != r1) goto L1b2
        L1a7:
            androidx.compose.material3.AppBarKt$TopAppBarLayout$2$1 r1 = new androidx.compose.material3.AppBarKt$TopAppBarLayout$2$1
            r1.<init>(r2, r13, r12, r14)
            r5 = r1
            androidx.compose.ui.layout.MeasurePolicy r5 = (androidx.compose.ui.layout.MeasurePolicy) r5
            r3.updateRememberedValue(r5)
        L1b2:
            androidx.compose.ui.layout.MeasurePolicy r5 = (androidx.compose.ui.layout.MeasurePolicy) r5
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r1 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r6 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r6)
            r1 = 0
            int r16 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r3, r1)
            androidx.compose.runtime.CompositionLocalMap r1 = r3.getCurrentCompositionLocalMap()
            r2 = r46
            androidx.compose.ui.Modifier r7 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r3, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r17 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r2 = r17.getConstructor()
            r8 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r9 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r8, r9)
            androidx.compose.runtime.Applier r8 = r3.getApplier()
            boolean r8 = r8 instanceof androidx.compose.runtime.Applier
            if (r8 != 0) goto L1e7
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L1e7:
            r3.startReusableNode()
            boolean r8 = r3.getInserting()
            if (r8 == 0) goto L1f4
            r3.createNode(r2)
            goto L1f7
        L1f4:
            r3.useNode()
        L1f7:
            androidx.compose.runtime.Composer r2 = androidx.compose.runtime.Updater.m3333constructorimpl(r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r5, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r1, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r5 = r2.getInserting()
            if (r5 != 0) goto L227
            java.lang.Object r5 = r2.rememberedValue()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r16)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r8)
            if (r5 != 0) goto L235
        L227:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r16)
            r2.updateRememberedValue(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r16)
            r2.apply(r5, r1)
        L235:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r7, r1)
            r1 = 9049318(0x8a14e6, float:1.2680795E-38)
            java.lang.String r2 = "C2137@97755L280,2143@98048L502,2155@98563L264:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r2)
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            java.lang.String r2 = "navigationIcon"
            androidx.compose.ui.Modifier r16 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r1, r2)
            float r1 = androidx.compose.material3.AppBarKt.TopAppBarHorizontalPadding
            r21 = 14
            r22 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r17 = r1
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.PaddingKt.m685paddingqDBjuR0$default(r16, r17, r18, r19, r20, r21, r22)
            r5 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r7 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r5, r7)
            androidx.compose.ui.Alignment$Companion r8 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r8 = r8.getTopStart()
            r5 = 0
            androidx.compose.ui.layout.MeasurePolicy r8 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r8, r5)
            r12 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r12, r6)
            int r12 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r3, r5)
            androidx.compose.runtime.CompositionLocalMap r5 = r3.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r2 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r3, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r16 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r13 = r16.getConstructor()
            r14 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r14, r9)
            androidx.compose.runtime.Applier r14 = r3.getApplier()
            boolean r14 = r14 instanceof androidx.compose.runtime.Applier
            if (r14 != 0) goto L29e
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L29e:
            r3.startReusableNode()
            boolean r14 = r3.getInserting()
            if (r14 == 0) goto L2ab
            r3.createNode(r13)
            goto L2ae
        L2ab:
            r3.useNode()
        L2ae:
            androidx.compose.runtime.Composer r13 = androidx.compose.runtime.Updater.m3333constructorimpl(r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r14 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r14 = r14.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r8, r14)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r5, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetCompositeKeyHash()
            boolean r8 = r13.getInserting()
            if (r8 != 0) goto L2de
            java.lang.Object r8 = r13.rememberedValue()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r12)
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r14)
            if (r8 != 0) goto L2ec
        L2de:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r12)
            r13.updateRememberedValue(r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r12)
            r13.apply(r8, r5)
        L2ec:
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r13, r2, r5)
            r2 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r5 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r2, r5)
            androidx.compose.foundation.layout.BoxScopeInstance r8 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r8 = (androidx.compose.foundation.layout.BoxScope) r8
            r8 = 249765716(0xee31f54, float:5.598999E-30)
            java.lang.String r12 = "C2138@97858L163:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r8, r12)
            androidx.compose.runtime.ProvidableCompositionLocal r8 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.ui.graphics.Color r12 = androidx.compose.ui.graphics.Color.m3830boximpl(r48)
            androidx.compose.runtime.ProvidedValue r8 = r8.provides(r12)
            int r12 = androidx.compose.runtime.ProvidedValue.$stable
            int r13 = r0 >> 3
            r13 = r13 & 112(0x70, float:1.57E-43)
            r12 = r12 | r13
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r8, r11, r3, r12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r3.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            java.lang.String r12 = "title"
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r8, r12)
            r12 = 0
            r13 = 0
            r14 = 2
            androidx.compose.ui.Modifier r8 = androidx.compose.foundation.layout.PaddingKt.m683paddingVpY3zN4$default(r8, r1, r12, r14, r13)
            androidx.compose.ui.Modifier$Companion r12 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r12 = (androidx.compose.ui.Modifier) r12
            if (r15 == 0) goto L351
            androidx.compose.material3.AppBarKt$TopAppBarLayout$1$2 r13 = androidx.compose.material3.AppBarKt$TopAppBarLayout$1$2.INSTANCE
            kotlin.jvm.functions.Function1 r13 = (kotlin.jvm.functions.Function1) r13
            androidx.compose.ui.Modifier r12 = androidx.compose.ui.semantics.SemanticsModifierKt.clearAndSetSemantics(r12, r13)
        L351:
            androidx.compose.ui.Modifier r22 = r8.then(r12)
            r43 = 131067(0x1fffb, float:1.83664E-40)
            r44 = 0
            r23 = 0
            r24 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r35 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r40 = 0
            r42 = 0
            r25 = r56
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.m4001graphicsLayerAp8cVGQ$default(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r35, r36, r37, r38, r40, r42, r43, r44)
            r12 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r12, r7)
            androidx.compose.ui.Alignment$Companion r12 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r12 = r12.getTopStart()
            r13 = 0
            androidx.compose.ui.layout.MeasurePolicy r12 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r12, r13)
            r14 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r14, r6)
            int r14 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r3, r13)
            androidx.compose.runtime.CompositionLocalMap r13 = r3.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r3, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r16 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r2 = r16.getConstructor()
            r11 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r11, r9)
            androidx.compose.runtime.Applier r11 = r3.getApplier()
            boolean r11 = r11 instanceof androidx.compose.runtime.Applier
            if (r11 != 0) goto L3ba
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L3ba:
            r3.startReusableNode()
            boolean r11 = r3.getInserting()
            if (r11 == 0) goto L3c7
            r3.createNode(r2)
            goto L3ca
        L3c7:
            r3.useNode()
        L3ca:
            androidx.compose.runtime.Composer r2 = androidx.compose.runtime.Updater.m3333constructorimpl(r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r12, r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r13, r11)
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetCompositeKeyHash()
            boolean r12 = r2.getInserting()
            if (r12 != 0) goto L3fa
            java.lang.Object r12 = r2.rememberedValue()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r14)
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r13)
            if (r12 != 0) goto L408
        L3fa:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r14)
            r2.updateRememberedValue(r12)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r14)
            r2.apply(r12, r11)
        L408:
            androidx.compose.ui.node.ComposeUiNode$Companion r11 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r11 = r11.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r2, r8, r11)
            r2 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r2, r5)
            androidx.compose.foundation.layout.BoxScopeInstance r2 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r2 = (androidx.compose.foundation.layout.BoxScope) r2
            r2 = 250255454(0xeea985e, float:5.7832178E-30)
            java.lang.String r8 = "C2149@98351L185:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r2, r8)
            int r2 = r4 >> 9
            r8 = r2 & 14
            int r4 = r4 >> 15
            r4 = r4 & 112(0x70, float:1.57E-43)
            r4 = r4 | r8
            r2 = r2 & 896(0x380, float:1.256E-42)
            r21 = r4 | r2
            r16 = r50
            r18 = r55
            r19 = r54
            r20 = r3
            androidx.compose.material3.internal.ProvideContentColorTextStyleKt.m2583ProvideContentColorTextStyle3JVO9M(r16, r18, r19, r20, r21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r3.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            java.lang.String r4 = "actionIcons"
            androidx.compose.ui.Modifier r17 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r2, r4)
            r22 = 11
            r23 = 0
            r18 = 0
            r19 = 0
            r21 = 0
            r20 = r1
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.PaddingKt.m685paddingqDBjuR0$default(r17, r18, r19, r20, r21, r22, r23)
            r2 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r2, r7)
            androidx.compose.ui.Alignment$Companion r2 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r2 = r2.getTopStart()
            r4 = 0
            androidx.compose.ui.layout.MeasurePolicy r2 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r2, r4)
            r7 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r7, r6)
            int r4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r3, r4)
            androidx.compose.runtime.CompositionLocalMap r6 = r3.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r1 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r3, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r7 = r7.getConstructor()
            r8 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r8, r9)
            androidx.compose.runtime.Applier r8 = r3.getApplier()
            boolean r8 = r8 instanceof androidx.compose.runtime.Applier
            if (r8 != 0) goto L4a1
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L4a1:
            r3.startReusableNode()
            boolean r8 = r3.getInserting()
            if (r8 == 0) goto L4ae
            r3.createNode(r7)
            goto L4b1
        L4ae:
            r3.useNode()
        L4b1:
            androidx.compose.runtime.Composer r7 = androidx.compose.runtime.Updater.m3333constructorimpl(r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r2, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r6, r2)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r6 = r7.getInserting()
            if (r6 != 0) goto L4e1
            java.lang.Object r6 = r7.rememberedValue()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r8)
            if (r6 != 0) goto L4ef
        L4e1:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            r7.updateRememberedValue(r6)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r7.apply(r4, r2)
        L4ef:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r7, r1, r2)
            r1 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r5)
            androidx.compose.foundation.layout.BoxScopeInstance r1 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r1 = (androidx.compose.foundation.layout.BoxScope) r1
            r1 = 250561951(0xeef459f, float:5.898509E-30)
            java.lang.String r2 = "C2156@98661L152:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r2)
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.material3.ContentColorKt.getLocalContentColor()
            androidx.compose.ui.graphics.Color r2 = androidx.compose.ui.graphics.Color.m3830boximpl(r52)
            androidx.compose.runtime.ProvidedValue r1 = r1.provides(r2)
            int r2 = androidx.compose.runtime.ProvidedValue.$stable
            int r0 = r0 >> 6
            r0 = r0 & 112(0x70, float:1.57E-43)
            r0 = r0 | r2
            androidx.compose.runtime.CompositionLocalKt.CompositionLocalProvider(r1, r10, r3, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r3.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r3.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L547
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L547:
            androidx.compose.runtime.ScopeUpdateScope r14 = r3.endRestartGroup()
            if (r14 == 0) goto L57f
            androidx.compose.material3.AppBarKt$TopAppBarLayout$3 r20 = new androidx.compose.material3.AppBarKt$TopAppBarLayout$3
            r0 = r20
            r1 = r46
            r2 = r47
            r3 = r48
            r5 = r50
            r7 = r52
            r9 = r54
            r10 = r55
            r11 = r56
            r12 = r57
            r13 = r58
            r45 = r14
            r14 = r59
            r15 = r60
            r16 = r61
            r17 = r62
            r18 = r64
            r19 = r65
            r0.<init>(r1, r2, r3, r5, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r0 = r20
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r45
            r1.updateScope(r0)
        L57f:
            return
    }

    /* renamed from: TwoRowsTopAppBar-nS6u9G4  reason: not valid java name */
    private static final void m1454TwoRowsTopAppBarnS6u9G4(androidx.compose.ui.Modifier r40, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r41, androidx.compose.ui.text.TextStyle r42, float r43, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r44, androidx.compose.ui.text.TextStyle r45, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r46, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.RowScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r47, float r48, float r49, androidx.compose.foundation.layout.WindowInsets r50, androidx.compose.material3.TopAppBarColors r51, androidx.compose.material3.TopAppBarScrollBehavior r52, androidx.compose.runtime.Composer r53, int r54, int r55, int r56) {
            r4 = r43
            r8 = r47
            r7 = r48
            r6 = r49
            r5 = r51
            r3 = r52
            r2 = r54
            r1 = r55
            r0 = r56
            r9 = 1169193376(0x45b079a0, float:5647.203)
            r10 = r53
            androidx.compose.runtime.Composer r15 = r10.startRestartGroup(r9)
            java.lang.String r10 = "C(TwoRowsTopAppBar)P(4,9,11,10:c#ui.unit.Dp,7,8,5!1,1:c#ui.unit.Dp,3:c#ui.unit.Dp,12)*1984@90586L7,1992@90915L205,1992@90904L216,2008@91751L197,2042@93233L2309,2042@93149L2393:AppBar.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r10)
            r10 = r0 & 1
            if (r10 == 0) goto L2a
            r13 = r2 | 6
            r14 = r13
            r13 = r40
            goto L3e
        L2a:
            r13 = r2 & 6
            if (r13 != 0) goto L3b
            r13 = r40
            boolean r14 = r15.changed(r13)
            if (r14 == 0) goto L38
            r14 = 4
            goto L39
        L38:
            r14 = 2
        L39:
            r14 = r14 | r2
            goto L3e
        L3b:
            r13 = r40
            r14 = r2
        L3e:
            r16 = r0 & 2
            r17 = 32
            r18 = 16
            if (r16 == 0) goto L4b
            r14 = r14 | 48
            r9 = r41
            goto L5e
        L4b:
            r16 = r2 & 48
            r9 = r41
            if (r16 != 0) goto L5e
            boolean r19 = r15.changedInstance(r9)
            if (r19 == 0) goto L5a
            r19 = r17
            goto L5c
        L5a:
            r19 = r18
        L5c:
            r14 = r14 | r19
        L5e:
            r19 = r0 & 4
            r20 = 128(0x80, float:1.8E-43)
            if (r19 == 0) goto L67
            r14 = r14 | 384(0x180, float:5.38E-43)
            goto L7b
        L67:
            r12 = r2 & 384(0x180, float:5.38E-43)
            if (r12 != 0) goto L7b
            r12 = r42
            boolean r21 = r15.changed(r12)
            if (r21 == 0) goto L76
            r21 = 256(0x100, float:3.59E-43)
            goto L78
        L76:
            r21 = r20
        L78:
            r14 = r14 | r21
            goto L7d
        L7b:
            r12 = r42
        L7d:
            r21 = r0 & 8
            if (r21 == 0) goto L84
            r14 = r14 | 3072(0xc00, float:4.305E-42)
            goto L94
        L84:
            r11 = r2 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L94
            boolean r11 = r15.changed(r4)
            if (r11 == 0) goto L91
            r11 = 2048(0x800, float:2.87E-42)
            goto L93
        L91:
            r11 = 1024(0x400, float:1.435E-42)
        L93:
            r14 = r14 | r11
        L94:
            r11 = r0 & 16
            if (r11 == 0) goto L9b
            r14 = r14 | 24576(0x6000, float:3.4438E-41)
            goto Laf
        L9b:
            r11 = r2 & 24576(0x6000, float:3.4438E-41)
            if (r11 != 0) goto Laf
            r11 = r44
            boolean r22 = r15.changedInstance(r11)
            if (r22 == 0) goto Laa
            r22 = 16384(0x4000, float:2.2959E-41)
            goto Lac
        Laa:
            r22 = 8192(0x2000, float:1.148E-41)
        Lac:
            r14 = r14 | r22
            goto Lb1
        Laf:
            r11 = r44
        Lb1:
            r22 = r0 & 32
            r23 = 196608(0x30000, float:2.75506E-40)
            if (r22 == 0) goto Lbc
            r14 = r14 | r23
            r13 = r45
            goto Lcf
        Lbc:
            r22 = r2 & r23
            r13 = r45
            if (r22 != 0) goto Lcf
            boolean r22 = r15.changed(r13)
            if (r22 == 0) goto Lcb
            r22 = 131072(0x20000, float:1.83671E-40)
            goto Lcd
        Lcb:
            r22 = 65536(0x10000, float:9.1835E-41)
        Lcd:
            r14 = r14 | r22
        Lcf:
            r22 = r0 & 64
            r23 = 1572864(0x180000, float:2.204052E-39)
            if (r22 == 0) goto Lda
            r14 = r14 | r23
            r13 = r46
            goto Led
        Lda:
            r22 = r2 & r23
            r13 = r46
            if (r22 != 0) goto Led
            boolean r22 = r15.changedInstance(r13)
            if (r22 == 0) goto Le9
            r22 = 1048576(0x100000, float:1.469368E-39)
            goto Leb
        Le9:
            r22 = 524288(0x80000, float:7.34684E-40)
        Leb:
            r14 = r14 | r22
        Led:
            r9 = r0 & 128(0x80, float:1.8E-43)
            r22 = 12582912(0xc00000, float:1.7632415E-38)
            if (r9 == 0) goto Lf6
            r14 = r14 | r22
            goto L106
        Lf6:
            r9 = r2 & r22
            if (r9 != 0) goto L106
            boolean r9 = r15.changedInstance(r8)
            if (r9 == 0) goto L103
            r9 = 8388608(0x800000, float:1.1754944E-38)
            goto L105
        L103:
            r9 = 4194304(0x400000, float:5.877472E-39)
        L105:
            r14 = r14 | r9
        L106:
            r9 = r0 & 256(0x100, float:3.59E-43)
            r22 = 100663296(0x6000000, float:2.4074124E-35)
            if (r9 == 0) goto L10f
            r14 = r14 | r22
            goto L11f
        L10f:
            r9 = r2 & r22
            if (r9 != 0) goto L11f
            boolean r9 = r15.changed(r7)
            if (r9 == 0) goto L11c
            r9 = 67108864(0x4000000, float:1.5046328E-36)
            goto L11e
        L11c:
            r9 = 33554432(0x2000000, float:9.403955E-38)
        L11e:
            r14 = r14 | r9
        L11f:
            r9 = r0 & 512(0x200, float:7.17E-43)
            r22 = 805306368(0x30000000, float:4.656613E-10)
            if (r9 == 0) goto L128
            r14 = r14 | r22
            goto L138
        L128:
            r9 = r2 & r22
            if (r9 != 0) goto L138
            boolean r9 = r15.changed(r6)
            if (r9 == 0) goto L135
            r9 = 536870912(0x20000000, float:1.0842022E-19)
            goto L137
        L135:
            r9 = 268435456(0x10000000, float:2.524355E-29)
        L137:
            r14 = r14 | r9
        L138:
            r9 = r0 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto L143
            r9 = r1 | 6
            r19 = r9
            r9 = r50
            goto L15b
        L143:
            r9 = r1 & 6
            if (r9 != 0) goto L157
            r9 = r50
            boolean r22 = r15.changed(r9)
            if (r22 == 0) goto L152
            r19 = 4
            goto L154
        L152:
            r19 = 2
        L154:
            r19 = r1 | r19
            goto L15b
        L157:
            r9 = r50
            r19 = r1
        L15b:
            r2 = r0 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L162
            r19 = r19 | 48
            goto L171
        L162:
            r2 = r1 & 48
            if (r2 != 0) goto L171
            boolean r2 = r15.changed(r5)
            if (r2 == 0) goto L16d
            goto L16f
        L16d:
            r17 = r18
        L16f:
            r19 = r19 | r17
        L171:
            r2 = r19
            r9 = r0 & 4096(0x1000, float:5.74E-42)
            if (r9 == 0) goto L17a
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L188
        L17a:
            r9 = r1 & 384(0x180, float:5.38E-43)
            if (r9 != 0) goto L188
            boolean r9 = r15.changed(r3)
            if (r9 == 0) goto L186
            r20 = 256(0x100, float:3.59E-43)
        L186:
            r2 = r2 | r20
        L188:
            r9 = 306783379(0x12492493, float:6.34695E-28)
            r9 = r9 & r14
            r0 = 306783378(0x12492492, float:6.3469493E-28)
            if (r9 != r0) goto L1a6
            r0 = r2 & 147(0x93, float:2.06E-43)
            r9 = 146(0x92, float:2.05E-43)
            if (r0 != r9) goto L1a6
            boolean r0 = r15.getSkipping()
            if (r0 != 0) goto L19e
            goto L1a6
        L19e:
            r15.skipToGroupEnd()
            r1 = r40
            r3 = r15
            goto L382
        L1a6:
            if (r10 == 0) goto L1ad
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L1af
        L1ad:
            r0 = r40
        L1af:
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L1bd
            java.lang.String r9 = "androidx.compose.material3.TwoRowsTopAppBar (AppBar.kt:1971)"
            r10 = 1169193376(0x45b079a0, float:5647.203)
            androidx.compose.runtime.ComposerKt.traceEventStart(r10, r14, r2, r9)
        L1bd:
            boolean r9 = java.lang.Float.isNaN(r48)
            if (r9 != 0) goto L3d1
            r9 = 2139095040(0x7f800000, float:Infinity)
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r9 != 0) goto L1cb
            r9 = 1
            goto L1cc
        L1cb:
            r9 = 0
        L1cc:
            if (r9 != 0) goto L3d1
            boolean r9 = java.lang.Float.isNaN(r49)
            if (r9 != 0) goto L3c5
            r9 = 2139095040(0x7f800000, float:Infinity)
            int r9 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r9 != 0) goto L1dc
            r9 = 1
            goto L1dd
        L1dc:
            r9 = 0
        L1dd:
            if (r9 != 0) goto L3c5
            int r9 = androidx.compose.ui.unit.Dp.m6298compareTo0680j_4(r6, r7)
            if (r9 < 0) goto L3b9
            kotlin.jvm.internal.Ref$FloatRef r9 = new kotlin.jvm.internal.Ref$FloatRef
            r9.<init>()
            kotlin.jvm.internal.Ref$FloatRef r14 = new kotlin.jvm.internal.Ref$FloatRef
            r14.<init>()
            kotlin.jvm.internal.Ref$IntRef r10 = new kotlin.jvm.internal.Ref$IntRef
            r10.<init>()
            androidx.compose.runtime.ProvidableCompositionLocal r16 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            r1 = r16
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            r11 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r12 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r11, r12)
            java.lang.Object r1 = r15.consume(r1)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            androidx.compose.ui.unit.Density r1 = (androidx.compose.ui.unit.Density) r1
            float r11 = r1.mo373toPx0680j_4(r6)
            r9.element = r11
            float r11 = r1.mo373toPx0680j_4(r7)
            r14.element = r11
            int r1 = r1.mo367roundToPx0680j_4(r4)
            r10.element = r1
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            r1 = 1641215730(0x61d2f6f2, float:4.864513E20)
            java.lang.String r11 = "CC(remember):AppBar.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r1, r11)
            r1 = r2 & 896(0x380, float:1.256E-42)
            r2 = 256(0x100, float:3.59E-43)
            if (r1 != r2) goto L231
            r2 = 1
            goto L232
        L231:
            r2 = 0
        L232:
            float r12 = r14.element
            boolean r12 = r15.changed(r12)
            r2 = r2 | r12
            float r12 = r9.element
            boolean r12 = r15.changed(r12)
            r2 = r2 | r12
            java.lang.Object r12 = r15.rememberedValue()
            if (r2 != 0) goto L24e
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r12 != r2) goto L259
        L24e:
            androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$5$1 r2 = new androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$5$1
            r2.<init>(r3, r14, r9)
            r12 = r2
            kotlin.jvm.functions.Function0 r12 = (kotlin.jvm.functions.Function0) r12
            r15.updateRememberedValue(r12)
        L259:
            kotlin.jvm.functions.Function0 r12 = (kotlin.jvm.functions.Function0) r12
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r2 = 0
            androidx.compose.runtime.EffectsKt.SideEffect(r12, r15, r2)
            if (r3 == 0) goto L26f
            androidx.compose.material3.TopAppBarState r2 = r52.getState()
            if (r2 == 0) goto L26f
            float r2 = r2.getCollapsedFraction()
            goto L270
        L26f:
            r2 = 0
        L270:
            long r26 = r5.m2529containerColorvNxB06k$material3_release(r2)
            androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1 r9 = new androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$actionsRow$1
            r9.<init>(r8)
            r12 = 54
            r14 = -89435287(0xfffffffffaab5369, float:-4.4478726E35)
            r4 = 1
            androidx.compose.runtime.internal.ComposableLambda r9 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r14, r4, r9, r15, r12)
            r18 = r9
            kotlin.jvm.functions.Function2 r18 = (kotlin.jvm.functions.Function2) r18
            androidx.compose.animation.core.CubicBezierEasing r9 = androidx.compose.material3.AppBarKt.TopTitleAlphaEasing
            float r16 = r9.transform(r2)
            r9 = 1065353216(0x3f800000, float:1.0)
            float r23 = r9 - r2
            r9 = 1056964608(0x3f000000, float:0.5)
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 >= 0) goto L299
            r2 = r4
            goto L29a
        L299:
            r2 = 0
        L29a:
            r25 = r2 ^ 1
            r9 = 1641266888(0x61d3bec8, float:4.8825128E20)
            r15.startReplaceGroup(r9)
            java.lang.String r9 = "2028@92709L55,2028@92686L78,2029@92798L283"
            androidx.compose.runtime.ComposerKt.sourceInformation(r15, r9)
            if (r3 == 0) goto L325
            boolean r9 = r52.isPinned()
            if (r9 != 0) goto L325
            androidx.compose.ui.Modifier$Companion r9 = androidx.compose.ui.Modifier.Companion
            androidx.compose.foundation.gestures.Orientation r30 = androidx.compose.foundation.gestures.Orientation.Vertical
            r12 = 1641272988(0x61d3d69c, float:4.884659E20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r12, r11)
            r12 = 256(0x100, float:3.59E-43)
            if (r1 != r12) goto L2bf
            r12 = r4
            goto L2c0
        L2bf:
            r12 = 0
        L2c0:
            java.lang.Object r14 = r15.rememberedValue()
            if (r12 != 0) goto L2ce
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r14 != r12) goto L2d9
        L2ce:
            androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$appBarDragModifier$1$1 r12 = new androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$appBarDragModifier$1$1
            r12.<init>(r3)
            r14 = r12
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            r15.updateRememberedValue(r14)
        L2d9:
            kotlin.jvm.functions.Function1 r14 = (kotlin.jvm.functions.Function1) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r12 = 0
            androidx.compose.foundation.gestures.DraggableState r29 = androidx.compose.foundation.gestures.DraggableKt.rememberDraggableState(r14, r15, r12)
            r28 = r9
            androidx.compose.ui.Modifier r28 = (androidx.compose.ui.Modifier) r28
            r9 = 1641276064(0x61d3e2a0, float:4.8857413E20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r15, r9, r11)
            r9 = 256(0x100, float:3.59E-43)
            if (r1 != r9) goto L2f2
            r12 = r4
        L2f2:
            java.lang.Object r1 = r15.rememberedValue()
            if (r12 != 0) goto L300
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r1 != r9) goto L30b
        L300:
            androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$appBarDragModifier$2$1 r1 = new androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$appBarDragModifier$2$1
            r9 = 0
            r1.<init>(r3, r9)
            kotlin.jvm.functions.Function3 r1 = (kotlin.jvm.functions.Function3) r1
            r15.updateRememberedValue(r1)
        L30b:
            r35 = r1
            kotlin.jvm.functions.Function3 r35 = (kotlin.jvm.functions.Function3) r35
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r15)
            r37 = 188(0xbc, float:2.63E-43)
            r38 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r36 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.gestures.DraggableKt.draggable$default(r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38)
            goto L329
        L325:
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
        L329:
            r15.endReplaceGroup()
            androidx.compose.ui.Modifier r1 = r0.then(r1)
            androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$6 r14 = new androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$6
            r9 = r14
            r24 = r10
            r10 = r50
            r11 = r48
            r12 = r51
            r13 = r44
            r28 = r0
            r0 = r4
            r4 = r14
            r14 = r45
            r3 = r15
            r15 = r16
            r16 = r2
            r17 = r46
            r19 = r49
            r20 = r52
            r21 = r41
            r22 = r42
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r2 = 54
            r9 = -1350062619(0xffffffffaf87ade5, float:-2.4679916E-10)
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r9, r0, r4, r3, r2)
            r19 = r0
            kotlin.jvm.functions.Function2 r19 = (kotlin.jvm.functions.Function2) r19
            r21 = 12582912(0xc00000, float:1.7632415E-38)
            r22 = 122(0x7a, float:1.71E-43)
            r11 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r10 = r1
            r12 = r26
            r20 = r3
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r10, r11, r12, r14, r16, r17, r18, r19, r20, r21, r22)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L380
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L380:
            r1 = r28
        L382:
            androidx.compose.runtime.ScopeUpdateScope r15 = r3.endRestartGroup()
            if (r15 == 0) goto L3b8
            androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$7 r17 = new androidx.compose.material3.AppBarKt$TwoRowsTopAppBar$7
            r0 = r17
            r2 = r41
            r3 = r42
            r4 = r43
            r5 = r44
            r6 = r45
            r7 = r46
            r8 = r47
            r9 = r48
            r10 = r49
            r11 = r50
            r12 = r51
            r13 = r52
            r14 = r54
            r39 = r15
            r15 = r55
            r16 = r56
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r0 = r17
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r39
            r1.updateScope(r0)
        L3b8:
            return
        L3b9:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The expandedHeight is expected to be greater or equal to the collapsedHeight"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L3c5:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The expandedHeight is expected to be specified and finite"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L3d1:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "The collapsedHeight is expected to be specified and finite"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: access$SingleRowTopAppBar-cJHQLPU  reason: not valid java name */
    public static final /* synthetic */ void m1455access$SingleRowTopAppBarcJHQLPU(androidx.compose.ui.Modifier r0, kotlin.jvm.functions.Function2 r1, androidx.compose.ui.text.TextStyle r2, boolean r3, kotlin.jvm.functions.Function2 r4, kotlin.jvm.functions.Function3 r5, float r6, androidx.compose.foundation.layout.WindowInsets r7, androidx.compose.material3.TopAppBarColors r8, androidx.compose.material3.TopAppBarScrollBehavior r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
            m1451SingleRowTopAppBarcJHQLPU(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    /* renamed from: access$TopAppBarLayout-kXwM9vE  reason: not valid java name */
    public static final /* synthetic */ void m1456access$TopAppBarLayoutkXwM9vE(androidx.compose.ui.Modifier r0, androidx.compose.material3.ScrolledOffset r1, long r2, long r4, long r6, kotlin.jvm.functions.Function2 r8, androidx.compose.ui.text.TextStyle r9, float r10, androidx.compose.foundation.layout.Arrangement.Vertical r11, androidx.compose.foundation.layout.Arrangement.Horizontal r12, int r13, boolean r14, kotlin.jvm.functions.Function2 r15, kotlin.jvm.functions.Function2 r16, androidx.compose.runtime.Composer r17, int r18, int r19) {
            m1453TopAppBarLayoutkXwM9vE(r0, r1, r2, r4, r6, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return
    }

    /* renamed from: access$TwoRowsTopAppBar-nS6u9G4  reason: not valid java name */
    public static final /* synthetic */ void m1457access$TwoRowsTopAppBarnS6u9G4(androidx.compose.ui.Modifier r0, kotlin.jvm.functions.Function2 r1, androidx.compose.ui.text.TextStyle r2, float r3, kotlin.jvm.functions.Function2 r4, androidx.compose.ui.text.TextStyle r5, kotlin.jvm.functions.Function2 r6, kotlin.jvm.functions.Function3 r7, float r8, float r9, androidx.compose.foundation.layout.WindowInsets r10, androidx.compose.material3.TopAppBarColors r11, androidx.compose.material3.TopAppBarScrollBehavior r12, androidx.compose.runtime.Composer r13, int r14, int r15, int r16) {
            m1454TwoRowsTopAppBarnS6u9G4(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return
    }

    public static final /* synthetic */ float access$getBottomAppBarHorizontalPadding$p() {
            float r0 = androidx.compose.material3.AppBarKt.BottomAppBarHorizontalPadding
            return r0
    }

    public static final /* synthetic */ float access$getFABHorizontalPadding$p() {
            float r0 = androidx.compose.material3.AppBarKt.FABHorizontalPadding
            return r0
    }

    public static final /* synthetic */ float access$getFABVerticalPadding$p() {
            float r0 = androidx.compose.material3.AppBarKt.FABVerticalPadding
            return r0
    }

    public static final /* synthetic */ float access$getTopAppBarTitleInset$p() {
            float r0 = androidx.compose.material3.AppBarKt.TopAppBarTitleInset
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$settleAppBar(androidx.compose.material3.TopAppBarState r0, float r1, androidx.compose.animation.core.DecayAnimationSpec r2, androidx.compose.animation.core.AnimationSpec r3, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = settleAppBar(r0, r1, r2, r3, r4)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$settleAppBarBottom(androidx.compose.material3.BottomAppBarState r0, float r1, androidx.compose.animation.core.DecayAnimationSpec r2, androidx.compose.animation.core.AnimationSpec r3, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = settleAppBarBottom(r0, r1, r2, r3, r4)
            return r0
    }

    public static final float getBottomAppBarVerticalPadding() {
            float r0 = androidx.compose.material3.AppBarKt.BottomAppBarVerticalPadding
            return r0
    }

    public static final androidx.compose.animation.core.CubicBezierEasing getTopTitleAlphaEasing() {
            androidx.compose.animation.core.CubicBezierEasing r0 = androidx.compose.material3.AppBarKt.TopTitleAlphaEasing
            return r0
    }

    public static final androidx.compose.material3.BottomAppBarState rememberBottomAppBarState(float r8, float r9, float r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
            java.lang.String r0 = "C(rememberBottomAppBarState)P(2,1)1611@75546L102,1611@75496L152:AppBar.kt#uh7d8r"
            r1 = 1420874240(0x54b0d200, float:6.0754997E12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r0)
            r0 = r13 & 1
            if (r0 == 0) goto Lf
            r8 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
        Lf:
            r0 = r13 & 2
            r2 = 0
            if (r0 == 0) goto L15
            r9 = r2
        L15:
            r0 = 4
            r13 = r13 & r0
            if (r13 == 0) goto L1a
            r10 = r2
        L1a:
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L26
            r13 = -1
            java.lang.String r2 = "androidx.compose.material3.rememberBottomAppBarState (AppBar.kt:1610)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r12, r13, r2)
        L26:
            r13 = 0
            java.lang.Object[] r1 = new java.lang.Object[r13]
            androidx.compose.material3.BottomAppBarState$Companion r2 = androidx.compose.material3.BottomAppBarState.Companion
            androidx.compose.runtime.saveable.Saver r2 = r2.getSaver()
            r3 = -1399214710(0xffffffffac99ad8a, float:-4.3677882E-12)
            java.lang.String r4 = "CC(remember):AppBar.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r3, r4)
            r3 = r12 & 14
            r3 = r3 ^ 6
            r4 = 1
            if (r3 <= r0) goto L44
            boolean r3 = r11.changed(r8)
            if (r3 != 0) goto L48
        L44:
            r3 = r12 & 6
            if (r3 != r0) goto L4a
        L48:
            r0 = r4
            goto L4b
        L4a:
            r0 = r13
        L4b:
            r3 = r12 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r5 = 32
            if (r3 <= r5) goto L59
            boolean r3 = r11.changed(r9)
            if (r3 != 0) goto L5d
        L59:
            r3 = r12 & 48
            if (r3 != r5) goto L5f
        L5d:
            r3 = r4
            goto L60
        L5f:
            r3 = r13
        L60:
            r0 = r0 | r3
            r3 = r12 & 896(0x380, float:1.256E-42)
            r3 = r3 ^ 384(0x180, float:5.38E-43)
            r5 = 256(0x100, float:3.59E-43)
            if (r3 <= r5) goto L6f
            boolean r3 = r11.changed(r10)
            if (r3 != 0) goto L73
        L6f:
            r12 = r12 & 384(0x180, float:5.38E-43)
            if (r12 != r5) goto L74
        L73:
            r13 = r4
        L74:
            r12 = r0 | r13
            java.lang.Object r13 = r11.rememberedValue()
            if (r12 != 0) goto L84
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r13 != r12) goto L8f
        L84:
            androidx.compose.material3.AppBarKt$rememberBottomAppBarState$1$1 r12 = new androidx.compose.material3.AppBarKt$rememberBottomAppBarState$1$1
            r12.<init>(r8, r9, r10)
            r13 = r12
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            r11.updateRememberedValue(r13)
        L8f:
            r4 = r13
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r6 = 0
            r7 = 4
            r3 = 0
            r5 = r11
            java.lang.Object r8 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.material3.BottomAppBarState r8 = (androidx.compose.material3.BottomAppBarState) r8
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto La8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La8:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            return r8
    }

    public static final androidx.compose.material3.TopAppBarState rememberTopAppBarState(float r8, float r9, float r10, androidx.compose.runtime.Composer r11, int r12, int r13) {
            java.lang.String r0 = "C(rememberTopAppBarState)P(2,1)1292@62790L99,1292@62743L146:AppBar.kt#uh7d8r"
            r1 = 1801969826(0x6b67e0a2, float:2.8032266E26)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r1, r0)
            r0 = r13 & 1
            if (r0 == 0) goto Lf
            r8 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
        Lf:
            r0 = r13 & 2
            r2 = 0
            if (r0 == 0) goto L15
            r9 = r2
        L15:
            r0 = 4
            r13 = r13 & r0
            if (r13 == 0) goto L1a
            r10 = r2
        L1a:
            boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r13 == 0) goto L26
            r13 = -1
            java.lang.String r2 = "androidx.compose.material3.rememberTopAppBarState (AppBar.kt:1291)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r12, r13, r2)
        L26:
            r13 = 0
            java.lang.Object[] r1 = new java.lang.Object[r13]
            androidx.compose.material3.TopAppBarState$Companion r2 = androidx.compose.material3.TopAppBarState.Companion
            androidx.compose.runtime.saveable.Saver r2 = r2.getSaver()
            r3 = 1949255933(0x742f48fd, float:5.555007E31)
            java.lang.String r4 = "CC(remember):AppBar.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r11, r3, r4)
            r3 = r12 & 14
            r3 = r3 ^ 6
            r4 = 1
            if (r3 <= r0) goto L44
            boolean r3 = r11.changed(r8)
            if (r3 != 0) goto L48
        L44:
            r3 = r12 & 6
            if (r3 != r0) goto L4a
        L48:
            r0 = r4
            goto L4b
        L4a:
            r0 = r13
        L4b:
            r3 = r12 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r5 = 32
            if (r3 <= r5) goto L59
            boolean r3 = r11.changed(r9)
            if (r3 != 0) goto L5d
        L59:
            r3 = r12 & 48
            if (r3 != r5) goto L5f
        L5d:
            r3 = r4
            goto L60
        L5f:
            r3 = r13
        L60:
            r0 = r0 | r3
            r3 = r12 & 896(0x380, float:1.256E-42)
            r3 = r3 ^ 384(0x180, float:5.38E-43)
            r5 = 256(0x100, float:3.59E-43)
            if (r3 <= r5) goto L6f
            boolean r3 = r11.changed(r10)
            if (r3 != 0) goto L73
        L6f:
            r12 = r12 & 384(0x180, float:5.38E-43)
            if (r12 != r5) goto L74
        L73:
            r13 = r4
        L74:
            r12 = r0 | r13
            java.lang.Object r13 = r11.rememberedValue()
            if (r12 != 0) goto L84
            androidx.compose.runtime.Composer$Companion r12 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r12 = r12.getEmpty()
            if (r13 != r12) goto L8f
        L84:
            androidx.compose.material3.AppBarKt$rememberTopAppBarState$1$1 r12 = new androidx.compose.material3.AppBarKt$rememberTopAppBarState$1$1
            r12.<init>(r8, r9, r10)
            r13 = r12
            kotlin.jvm.functions.Function0 r13 = (kotlin.jvm.functions.Function0) r13
            r11.updateRememberedValue(r13)
        L8f:
            r4 = r13
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            r6 = 0
            r7 = 4
            r3 = 0
            r5 = r11
            java.lang.Object r8 = androidx.compose.runtime.saveable.RememberSaveableKt.m3426rememberSaveable(r1, r2, r3, r4, r5, r6, r7)
            androidx.compose.material3.TopAppBarState r8 = (androidx.compose.material3.TopAppBarState) r8
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto La8
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La8:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r11)
            return r8
    }

    private static final java.lang.Object settleAppBar(androidx.compose.material3.TopAppBarState r22, float r23, androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r24, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r25, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r26) {
            r0 = r22
            r1 = r26
            boolean r2 = r1 instanceof androidx.compose.material3.AppBarKt$settleAppBar$1
            if (r2 == 0) goto L18
            r2 = r1
            androidx.compose.material3.AppBarKt$settleAppBar$1 r2 = (androidx.compose.material3.AppBarKt$settleAppBar$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r4
            if (r3 == 0) goto L18
            int r1 = r2.label
            int r1 = r1 - r4
            r2.label = r1
            goto L1d
        L18:
            androidx.compose.material3.AppBarKt$settleAppBar$1 r2 = new androidx.compose.material3.AppBarKt$settleAppBar$1
            r2.<init>(r1)
        L1d:
            java.lang.Object r1 = r2.result
            java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r2.label
            r10 = 2
            r4 = 1
            r12 = 0
            if (r3 == 0) goto L52
            if (r3 == r4) goto L3f
            if (r3 != r10) goto L37
            java.lang.Object r0 = r2.L$0
            kotlin.jvm.internal.Ref$FloatRef r0 = (kotlin.jvm.internal.Ref.FloatRef) r0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L114
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r0 = r2.L$2
            kotlin.jvm.internal.Ref$FloatRef r0 = (kotlin.jvm.internal.Ref.FloatRef) r0
            java.lang.Object r3 = r2.L$1
            androidx.compose.animation.core.AnimationSpec r3 = (androidx.compose.animation.core.AnimationSpec) r3
            java.lang.Object r4 = r2.L$0
            androidx.compose.material3.TopAppBarState r4 = (androidx.compose.material3.TopAppBarState) r4
            kotlin.ResultKt.throwOnFailure(r1)
            r1 = r0
            r13 = r3
            r0 = r4
            goto Lb5
        L52:
            kotlin.ResultKt.throwOnFailure(r1)
            float r1 = r22.getCollapsedFraction()
            r3 = 1008981770(0x3c23d70a, float:0.01)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto L120
            float r1 = r22.getCollapsedFraction()
            r3 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L6c
            goto L120
        L6c:
            kotlin.jvm.internal.Ref$FloatRef r1 = new kotlin.jvm.internal.Ref$FloatRef
            r1.<init>()
            r5 = r23
            r1.element = r5
            if (r24 == 0) goto Lb7
            float r6 = java.lang.Math.abs(r23)
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 <= 0) goto Lb7
            kotlin.jvm.internal.Ref$FloatRef r3 = new kotlin.jvm.internal.Ref$FloatRef
            r3.<init>()
            r20 = 28
            r21 = 0
            r13 = 0
            r15 = 0
            r17 = 0
            r19 = 0
            r14 = r23
            androidx.compose.animation.core.AnimationState r5 = androidx.compose.animation.core.AnimationStateKt.AnimationState$default(r13, r14, r15, r17, r19, r20, r21)
            androidx.compose.material3.AppBarKt$settleAppBar$2 r6 = new androidx.compose.material3.AppBarKt$settleAppBar$2
            r6.<init>(r3, r0, r1)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r2.L$0 = r0
            r13 = r25
            r2.L$1 = r13
            r2.L$2 = r1
            r2.label = r4
            r7 = 0
            r8 = 2
            r9 = 0
            r3 = r5
            r4 = r24
            r5 = r7
            r7 = r2
            java.lang.Object r3 = androidx.compose.animation.core.SuspendAnimationKt.animateDecay$default(r3, r4, r5, r6, r7, r8, r9)
            if (r3 != r11) goto Lb5
            return r11
        Lb5:
            r5 = r13
            goto Lba
        Lb7:
            r13 = r25
            goto Lb5
        Lba:
            if (r5 == 0) goto L115
            float r3 = r0.getHeightOffset()
            int r3 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r3 >= 0) goto L115
            float r3 = r0.getHeightOffset()
            float r4 = r0.getHeightOffsetLimit()
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L115
            float r13 = r0.getHeightOffset()
            r20 = 30
            r21 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r19 = 0
            androidx.compose.animation.core.AnimationState r3 = androidx.compose.animation.core.AnimationStateKt.AnimationState$default(r13, r14, r15, r17, r19, r20, r21)
            float r4 = r0.getCollapsedFraction()
            r6 = 1056964608(0x3f000000, float:0.5)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 >= 0) goto Lef
            r4 = r12
            goto Lf3
        Lef:
            float r4 = r0.getHeightOffsetLimit()
        Lf3:
            java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r4)
            androidx.compose.material3.AppBarKt$settleAppBar$3 r6 = new androidx.compose.material3.AppBarKt$settleAppBar$3
            r6.<init>(r0)
            r7 = r6
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r2.L$0 = r1
            r0 = 0
            r2.L$1 = r0
            r2.L$2 = r0
            r2.label = r10
            r6 = 0
            r9 = 4
            r10 = 0
            r8 = r2
            java.lang.Object r0 = androidx.compose.animation.core.SuspendAnimationKt.animateTo$default(r3, r4, r5, r6, r7, r8, r9, r10)
            if (r0 != r11) goto L113
            return r11
        L113:
            r0 = r1
        L114:
            r1 = r0
        L115:
            float r0 = r1.element
            long r0 = androidx.compose.ui.unit.VelocityKt.Velocity(r12, r0)
            androidx.compose.ui.unit.Velocity r0 = androidx.compose.ui.unit.Velocity.m6527boximpl(r0)
            return r0
        L120:
            androidx.compose.ui.unit.Velocity$Companion r0 = androidx.compose.ui.unit.Velocity.Companion
            long r0 = r0.m6547getZero9UxMQ8M()
            androidx.compose.ui.unit.Velocity r0 = androidx.compose.ui.unit.Velocity.m6527boximpl(r0)
            return r0
    }

    private static final java.lang.Object settleAppBarBottom(androidx.compose.material3.BottomAppBarState r22, float r23, androidx.compose.animation.core.DecayAnimationSpec<java.lang.Float> r24, androidx.compose.animation.core.AnimationSpec<java.lang.Float> r25, kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity> r26) {
            r0 = r22
            r1 = r26
            boolean r2 = r1 instanceof androidx.compose.material3.AppBarKt$settleAppBarBottom$1
            if (r2 == 0) goto L18
            r2 = r1
            androidx.compose.material3.AppBarKt$settleAppBarBottom$1 r2 = (androidx.compose.material3.AppBarKt$settleAppBarBottom$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r4
            if (r3 == 0) goto L18
            int r1 = r2.label
            int r1 = r1 - r4
            r2.label = r1
            goto L1d
        L18:
            androidx.compose.material3.AppBarKt$settleAppBarBottom$1 r2 = new androidx.compose.material3.AppBarKt$settleAppBarBottom$1
            r2.<init>(r1)
        L1d:
            java.lang.Object r1 = r2.result
            java.lang.Object r11 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r2.label
            r10 = 2
            r4 = 1
            r12 = 0
            if (r3 == 0) goto L52
            if (r3 == r4) goto L3f
            if (r3 != r10) goto L37
            java.lang.Object r0 = r2.L$0
            kotlin.jvm.internal.Ref$FloatRef r0 = (kotlin.jvm.internal.Ref.FloatRef) r0
            kotlin.ResultKt.throwOnFailure(r1)
            goto L114
        L37:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3f:
            java.lang.Object r0 = r2.L$2
            kotlin.jvm.internal.Ref$FloatRef r0 = (kotlin.jvm.internal.Ref.FloatRef) r0
            java.lang.Object r3 = r2.L$1
            androidx.compose.animation.core.AnimationSpec r3 = (androidx.compose.animation.core.AnimationSpec) r3
            java.lang.Object r4 = r2.L$0
            androidx.compose.material3.BottomAppBarState r4 = (androidx.compose.material3.BottomAppBarState) r4
            kotlin.ResultKt.throwOnFailure(r1)
            r1 = r0
            r13 = r3
            r0 = r4
            goto Lb5
        L52:
            kotlin.ResultKt.throwOnFailure(r1)
            float r1 = r22.getCollapsedFraction()
            r3 = 1008981770(0x3c23d70a, float:0.01)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 < 0) goto L120
            float r1 = r22.getCollapsedFraction()
            r3 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L6c
            goto L120
        L6c:
            kotlin.jvm.internal.Ref$FloatRef r1 = new kotlin.jvm.internal.Ref$FloatRef
            r1.<init>()
            r5 = r23
            r1.element = r5
            if (r24 == 0) goto Lb7
            float r6 = java.lang.Math.abs(r23)
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 <= 0) goto Lb7
            kotlin.jvm.internal.Ref$FloatRef r3 = new kotlin.jvm.internal.Ref$FloatRef
            r3.<init>()
            r20 = 28
            r21 = 0
            r13 = 0
            r15 = 0
            r17 = 0
            r19 = 0
            r14 = r23
            androidx.compose.animation.core.AnimationState r5 = androidx.compose.animation.core.AnimationStateKt.AnimationState$default(r13, r14, r15, r17, r19, r20, r21)
            androidx.compose.material3.AppBarKt$settleAppBarBottom$2 r6 = new androidx.compose.material3.AppBarKt$settleAppBarBottom$2
            r6.<init>(r3, r0, r1)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r2.L$0 = r0
            r13 = r25
            r2.L$1 = r13
            r2.L$2 = r1
            r2.label = r4
            r7 = 0
            r8 = 2
            r9 = 0
            r3 = r5
            r4 = r24
            r5 = r7
            r7 = r2
            java.lang.Object r3 = androidx.compose.animation.core.SuspendAnimationKt.animateDecay$default(r3, r4, r5, r6, r7, r8, r9)
            if (r3 != r11) goto Lb5
            return r11
        Lb5:
            r5 = r13
            goto Lba
        Lb7:
            r13 = r25
            goto Lb5
        Lba:
            if (r5 == 0) goto L115
            float r3 = r0.getHeightOffset()
            int r3 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r3 >= 0) goto L115
            float r3 = r0.getHeightOffset()
            float r4 = r0.getHeightOffsetLimit()
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L115
            float r13 = r0.getHeightOffset()
            r20 = 30
            r21 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r19 = 0
            androidx.compose.animation.core.AnimationState r3 = androidx.compose.animation.core.AnimationStateKt.AnimationState$default(r13, r14, r15, r17, r19, r20, r21)
            float r4 = r0.getCollapsedFraction()
            r6 = 1056964608(0x3f000000, float:0.5)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 >= 0) goto Lef
            r4 = r12
            goto Lf3
        Lef:
            float r4 = r0.getHeightOffsetLimit()
        Lf3:
            java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r4)
            androidx.compose.material3.AppBarKt$settleAppBarBottom$3 r6 = new androidx.compose.material3.AppBarKt$settleAppBarBottom$3
            r6.<init>(r0)
            r7 = r6
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r2.L$0 = r1
            r0 = 0
            r2.L$1 = r0
            r2.L$2 = r0
            r2.label = r10
            r6 = 0
            r9 = 4
            r10 = 0
            r8 = r2
            java.lang.Object r0 = androidx.compose.animation.core.SuspendAnimationKt.animateTo$default(r3, r4, r5, r6, r7, r8, r9, r10)
            if (r0 != r11) goto L113
            return r11
        L113:
            r0 = r1
        L114:
            r1 = r0
        L115:
            float r0 = r1.element
            long r0 = androidx.compose.ui.unit.VelocityKt.Velocity(r12, r0)
            androidx.compose.ui.unit.Velocity r0 = androidx.compose.ui.unit.Velocity.m6527boximpl(r0)
            return r0
        L120:
            androidx.compose.ui.unit.Velocity$Companion r0 = androidx.compose.ui.unit.Velocity.Companion
            long r0 = r0.m6547getZero9UxMQ8M()
            androidx.compose.ui.unit.Velocity r0 = androidx.compose.ui.unit.Velocity.m6527boximpl(r0)
            return r0
    }
}
