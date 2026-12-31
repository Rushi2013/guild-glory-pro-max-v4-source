package androidx.compose.material3;
/* compiled from: SearchBar.android.kt */
@kotlin.Metadata(d1 = {"\u0000¾\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0091\u0001\u0010,\u001a\u00020-2\u0011\u0010.\u001a\r\u0012\u0004\u0012\u00020-0/¢\u0006\u0002\b02\u0006\u00101\u001a\u0002022\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020-042\b\b\u0002\u00105\u001a\u0002062\b\b\u0002\u00107\u001a\u0002082\b\b\u0002\u00109\u001a\u00020:2\b\b\u0002\u0010;\u001a\u00020\u00152\b\b\u0002\u0010<\u001a\u00020\u00152\u001c\u0010=\u001a\u0018\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020-04¢\u0006\u0002\b0¢\u0006\u0002\b?H\u0007ø\u0001\u0000¢\u0006\u0004\b@\u0010A\u001a\u0089\u0002\u0010,\u001a\u00020-2\u0006\u0010B\u001a\u00020\u001a2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020-042\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020-042\u0006\u0010E\u001a\u0002022\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020-042\b\b\u0002\u00105\u001a\u0002062\b\b\u0002\u0010G\u001a\u0002022\u0015\b\u0002\u0010H\u001a\u000f\u0012\u0004\u0012\u00020-\u0018\u00010/¢\u0006\u0002\b02\u0015\b\u0002\u0010I\u001a\u000f\u0012\u0004\u0012\u00020-\u0018\u00010/¢\u0006\u0002\b02\u0015\b\u0002\u0010J\u001a\u000f\u0012\u0004\u0012\u00020-\u0018\u00010/¢\u0006\u0002\b02\b\b\u0002\u00107\u001a\u0002082\b\b\u0002\u00109\u001a\u00020:2\b\b\u0002\u0010;\u001a\u00020\u00152\b\b\u0002\u0010<\u001a\u00020\u00152\n\b\u0002\u0010K\u001a\u0004\u0018\u00010L2\u001c\u0010=\u001a\u0018\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020-04¢\u0006\u0002\b0¢\u0006\u0002\b?H\u0007ø\u0001\u0000¢\u0006\u0004\bM\u0010N\u001a\u009b\u0001\u0010O\u001a\u00020-2\u0011\u0010.\u001a\r\u0012\u0004\u0012\u00020-0/¢\u0006\u0002\b02\u0006\u00101\u001a\u0002022\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020-042\b\b\u0002\u00105\u001a\u0002062\b\b\u0002\u00107\u001a\u0002082\b\b\u0002\u00109\u001a\u00020:2\b\b\u0002\u0010;\u001a\u00020\u00152\b\b\u0002\u0010<\u001a\u00020\u00152\b\b\u0002\u0010P\u001a\u00020Q2\u001c\u0010=\u001a\u0018\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020-04¢\u0006\u0002\b0¢\u0006\u0002\b?H\u0007ø\u0001\u0000¢\u0006\u0004\bR\u0010S\u001a\u0093\u0002\u0010O\u001a\u00020-2\u0006\u0010B\u001a\u00020\u001a2\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020-042\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020-042\u0006\u0010E\u001a\u0002022\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00020-042\b\b\u0002\u00105\u001a\u0002062\b\b\u0002\u0010G\u001a\u0002022\u0015\b\u0002\u0010H\u001a\u000f\u0012\u0004\u0012\u00020-\u0018\u00010/¢\u0006\u0002\b02\u0015\b\u0002\u0010I\u001a\u000f\u0012\u0004\u0012\u00020-\u0018\u00010/¢\u0006\u0002\b02\u0015\b\u0002\u0010J\u001a\u000f\u0012\u0004\u0012\u00020-\u0018\u00010/¢\u0006\u0002\b02\b\b\u0002\u00107\u001a\u0002082\b\b\u0002\u00109\u001a\u00020:2\b\b\u0002\u0010;\u001a\u00020\u00152\b\b\u0002\u0010<\u001a\u00020\u00152\b\b\u0002\u0010P\u001a\u00020Q2\n\b\u0002\u0010K\u001a\u0004\u0018\u00010L2\u001c\u0010=\u001a\u0018\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020-04¢\u0006\u0002\b0¢\u0006\u0002\b?H\u0007ø\u0001\u0000¢\u0006\u0004\bT\u0010U\u001a»\u0001\u0010V\u001a\u00020-2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020Y0X2\u0006\u0010Z\u001a\u00020[2\u000e\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010^0]2\u000e\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010^0]2\b\b\u0002\u00105\u001a\u0002062\u0011\u0010.\u001a\r\u0012\u0004\u0012\u00020-0/¢\u0006\u0002\b02\b\b\u0002\u00107\u001a\u0002082\b\b\u0002\u00109\u001a\u00020:2\b\b\u0002\u0010;\u001a\u00020\u00152\b\b\u0002\u0010<\u001a\u00020\u00152\b\b\u0002\u0010P\u001a\u00020Q2\u001c\u0010=\u001a\u0018\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020-04¢\u0006\u0002\b0¢\u0006\u0002\b?H\u0001ø\u0001\u0000¢\u0006\u0004\b`\u0010a\u001a\u0094\u0001\u0010b\u001a\u00020-2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020Y0X2\u0006\u0010Z\u001a\u00020[2\u000e\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010^0]2\u000e\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010^0]2\u0006\u00105\u001a\u0002062\u0006\u0010P\u001a\u00020Q2\u0011\u0010.\u001a\r\u0012\u0004\u0012\u00020-0/¢\u0006\u0002\b02\u0011\u0010c\u001a\r\u0012\u0004\u0012\u00020-0/¢\u0006\u0002\b02\u0013\u0010=\u001a\u000f\u0012\u0004\u0012\u00020-\u0018\u00010/¢\u0006\u0002\b0H\u0003¢\u0006\u0002\u0010d\u001a\"\u0010e\u001a\u00020\u00072\b\u0010_\u001a\u0004\u0018\u00010^2\u0006\u0010f\u001a\u00020\u00072\u0006\u0010Z\u001a\u00020\u0007H\u0002\u001aD\u0010g\u001a\u00020\u00012\u0006\u0010h\u001a\u00020i2\u0006\u0010j\u001a\u00020\u00012\b\u0010_\u001a\u0004\u0018\u00010^2\u0006\u0010k\u001a\u00020l2\u0006\u0010f\u001a\u00020\u00072\u0006\u0010m\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\bn\u0010o\u001aN\u0010p\u001a\u00020\u00012\u0006\u0010h\u001a\u00020i2\u0006\u0010j\u001a\u00020\u00012\b\u0010_\u001a\u0004\u0018\u00010^2\b\u0010\\\u001a\u0004\u0018\u00010^2\u0006\u0010q\u001a\u00020\u00012\u0006\u0010r\u001a\u00020\u00012\u0006\u0010m\u001a\u00020\u0007H\u0002ø\u0001\u0000¢\u0006\u0004\bs\u0010t\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u0014\u001a\u00020\u0015X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017\"\u000e\u0010\u0019\u001a\u00020\u001aX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u001aX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u001aX\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u001d\u001a\u00020\u0015X\u0082\u0004¢\u0006\n\n\u0002\u0010\u0018\u0012\u0004\b\u001e\u0010\u001f\"\u0010\u0010 \u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018\"\u0010\u0010!\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018\"\u0016\u0010\"\u001a\u00020\u0015X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b#\u0010\u0017\"\u000e\u0010$\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010%\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018\"\u0010\u0010&\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018\"\u000e\u0010'\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010(\u001a\u00020\u0015X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b)\u0010\u0017\"\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006u²\u0006\n\u0010v\u001a\u000202X\u008a\u0084\u0002²\u0006\n\u0010w\u001a\u000202X\u008a\u0084\u0002"}, d2 = {"AnimationDelayMillis", "", "AnimationEnterDurationMillis", "AnimationEnterEasing", "Landroidx/compose/animation/core/CubicBezierEasing;", "AnimationEnterFloatSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "AnimationEnterSizeSpec", "Landroidx/compose/ui/unit/IntSize;", "AnimationExitDurationMillis", "AnimationExitEasing", "AnimationExitFloatSpec", "AnimationExitSizeSpec", "AnimationPredictiveBackExitFloatSpec", "DockedEnterTransition", "Landroidx/compose/animation/EnterTransition;", "DockedExitTransition", "Landroidx/compose/animation/ExitTransition;", "DockedExpandedTableMaxHeightScreenRatio", "DockedExpandedTableMinHeight", "Landroidx/compose/ui/unit/Dp;", "getDockedExpandedTableMinHeight", "()F", "F", "LayoutIdInputField", "", "LayoutIdSearchContent", "LayoutIdSurface", "SearchBarCornerRadius", "getSearchBarCornerRadius$annotations", "()V", "SearchBarIconOffsetX", "SearchBarMaxWidth", "SearchBarMinWidth", "getSearchBarMinWidth", "SearchBarPredictiveBackMaxOffsetXRatio", "SearchBarPredictiveBackMaxOffsetY", "SearchBarPredictiveBackMinMargin", "SearchBarPredictiveBackMinScale", "SearchBarVerticalPadding", "getSearchBarVerticalPadding", "UnspecifiedTextFieldColors", "Landroidx/compose/material3/TextFieldColors;", "DockedSearchBar", "", "inputField", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "expanded", "", "onExpandedChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "shape", "Landroidx/compose/ui/graphics/Shape;", "colors", "Landroidx/compose/material3/SearchBarColors;", "tonalElevation", "shadowElevation", "content", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "DockedSearchBar-EQC0FA8", "(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/SearchBarColors;FFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "query", "onQueryChange", "onSearch", "active", "onActiveChange", "enabled", "placeholder", "leadingIcon", "trailingIcon", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "DockedSearchBar-eWTbjVg", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/SearchBarColors;FFLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "SearchBar", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "SearchBar-Y92LkZI", "(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/SearchBarColors;FFLandroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "SearchBar-WuY5d9Q", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/SearchBarColors;FFLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "SearchBarImpl", "animationProgress", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "finalBackProgress", "Landroidx/compose/runtime/MutableFloatState;", "firstBackEvent", "Landroidx/compose/runtime/MutableState;", "Landroidx/activity/BackEventCompat;", "currentBackEvent", "SearchBarImpl-j1jLAyQ", "(Landroidx/compose/animation/core/Animatable;Landroidx/compose/runtime/MutableFloatState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/SearchBarColors;FFLandroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "SearchBarLayout", "surface", "(Landroidx/compose/animation/core/Animatable;Landroidx/compose/runtime/MutableFloatState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/WindowInsets;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "calculatePredictiveBackMultiplier", "progress", "calculatePredictiveBackOffsetX", "constraints", "Landroidx/compose/ui/unit/Constraints;", "minMargin", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "predictiveBackMultiplier", "calculatePredictiveBackOffsetX-rOvwMX4", "(JILandroidx/activity/BackEventCompat;Landroidx/compose/ui/unit/LayoutDirection;FF)I", "calculatePredictiveBackOffsetY", "height", "maxOffsetY", "calculatePredictiveBackOffsetY-dzo92Q0", "(JILandroidx/activity/BackEventCompat;Landroidx/activity/BackEventCompat;IIF)I", "material3_release", "useFullScreenShape", "showContent"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SearchBar_androidKt {
    private static final int AnimationDelayMillis = 100;
    private static final int AnimationEnterDurationMillis = 600;
    private static final androidx.compose.animation.core.CubicBezierEasing AnimationEnterEasing = null;
    private static final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> AnimationEnterFloatSpec = null;
    private static final androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> AnimationEnterSizeSpec = null;
    private static final int AnimationExitDurationMillis = 350;
    private static final androidx.compose.animation.core.CubicBezierEasing AnimationExitEasing = null;
    private static final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> AnimationExitFloatSpec = null;
    private static final androidx.compose.animation.core.FiniteAnimationSpec<androidx.compose.ui.unit.IntSize> AnimationExitSizeSpec = null;
    private static final androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> AnimationPredictiveBackExitFloatSpec = null;
    private static final androidx.compose.animation.EnterTransition DockedEnterTransition = null;
    private static final androidx.compose.animation.ExitTransition DockedExitTransition = null;
    private static final float DockedExpandedTableMaxHeightScreenRatio = 0.6666667f;
    private static final float DockedExpandedTableMinHeight = 0.0f;
    private static final java.lang.String LayoutIdInputField = "InputField";
    private static final java.lang.String LayoutIdSearchContent = "Content";
    private static final java.lang.String LayoutIdSurface = "Surface";
    private static final float SearchBarCornerRadius = 0.0f;
    private static final float SearchBarIconOffsetX = 0.0f;
    private static final float SearchBarMaxWidth = 0.0f;
    private static final float SearchBarMinWidth = 0.0f;
    private static final float SearchBarPredictiveBackMaxOffsetXRatio = 0.05f;
    private static final float SearchBarPredictiveBackMaxOffsetY = 0.0f;
    private static final float SearchBarPredictiveBackMinMargin = 0.0f;
    private static final float SearchBarPredictiveBackMinScale = 0.9f;
    private static final float SearchBarVerticalPadding = 0.0f;
    private static final androidx.compose.material3.TextFieldColors UnspecifiedTextFieldColors = null;

    static {
            androidx.compose.material3.TextFieldColors r87 = new androidx.compose.material3.TextFieldColors
            r0 = r87
            androidx.compose.ui.graphics.Color$Companion r1 = androidx.compose.ui.graphics.Color.Companion
            long r1 = r1.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r3 = androidx.compose.ui.graphics.Color.Companion
            long r3 = r3.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r5 = androidx.compose.ui.graphics.Color.Companion
            long r5 = r5.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r7 = androidx.compose.ui.graphics.Color.Companion
            long r7 = r7.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r9 = androidx.compose.ui.graphics.Color.Companion
            long r9 = r9.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r11 = androidx.compose.ui.graphics.Color.Companion
            long r11 = r11.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r13 = androidx.compose.ui.graphics.Color.Companion
            long r13 = r13.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r15 = androidx.compose.ui.graphics.Color.Companion
            long r15 = r15.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r17 = androidx.compose.ui.graphics.Color.Companion
            long r17 = r17.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r19 = androidx.compose.ui.graphics.Color.Companion
            long r19 = r19.m3876getUnspecified0d7_KjU()
            androidx.compose.foundation.text.selection.TextSelectionColors r22 = new androidx.compose.foundation.text.selection.TextSelectionColors
            r21 = r22
            androidx.compose.ui.graphics.Color$Companion r23 = androidx.compose.ui.graphics.Color.Companion
            long r23 = r23.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r25 = androidx.compose.ui.graphics.Color.Companion
            long r25 = r25.m3876getUnspecified0d7_KjU()
            r27 = 0
            r22.<init>(r23, r25, r27)
            androidx.compose.ui.graphics.Color$Companion r22 = androidx.compose.ui.graphics.Color.Companion
            long r22 = r22.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r24 = androidx.compose.ui.graphics.Color.Companion
            long r24 = r24.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r26 = androidx.compose.ui.graphics.Color.Companion
            long r26 = r26.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r28 = androidx.compose.ui.graphics.Color.Companion
            long r28 = r28.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r30 = androidx.compose.ui.graphics.Color.Companion
            long r30 = r30.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r32 = androidx.compose.ui.graphics.Color.Companion
            long r32 = r32.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r34 = androidx.compose.ui.graphics.Color.Companion
            long r34 = r34.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r36 = androidx.compose.ui.graphics.Color.Companion
            long r36 = r36.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r38 = androidx.compose.ui.graphics.Color.Companion
            long r38 = r38.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r40 = androidx.compose.ui.graphics.Color.Companion
            long r40 = r40.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r42 = androidx.compose.ui.graphics.Color.Companion
            long r42 = r42.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r44 = androidx.compose.ui.graphics.Color.Companion
            long r44 = r44.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r46 = androidx.compose.ui.graphics.Color.Companion
            long r46 = r46.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r48 = androidx.compose.ui.graphics.Color.Companion
            long r48 = r48.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r50 = androidx.compose.ui.graphics.Color.Companion
            long r50 = r50.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r52 = androidx.compose.ui.graphics.Color.Companion
            long r52 = r52.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r54 = androidx.compose.ui.graphics.Color.Companion
            long r54 = r54.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r56 = androidx.compose.ui.graphics.Color.Companion
            long r56 = r56.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r58 = androidx.compose.ui.graphics.Color.Companion
            long r58 = r58.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r60 = androidx.compose.ui.graphics.Color.Companion
            long r60 = r60.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r62 = androidx.compose.ui.graphics.Color.Companion
            long r62 = r62.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r64 = androidx.compose.ui.graphics.Color.Companion
            long r64 = r64.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r66 = androidx.compose.ui.graphics.Color.Companion
            long r66 = r66.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r68 = androidx.compose.ui.graphics.Color.Companion
            long r68 = r68.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r70 = androidx.compose.ui.graphics.Color.Companion
            long r70 = r70.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r72 = androidx.compose.ui.graphics.Color.Companion
            long r72 = r72.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r74 = androidx.compose.ui.graphics.Color.Companion
            long r74 = r74.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r76 = androidx.compose.ui.graphics.Color.Companion
            long r76 = r76.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r78 = androidx.compose.ui.graphics.Color.Companion
            long r78 = r78.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r80 = androidx.compose.ui.graphics.Color.Companion
            long r80 = r80.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r82 = androidx.compose.ui.graphics.Color.Companion
            long r82 = r82.m3876getUnspecified0d7_KjU()
            androidx.compose.ui.graphics.Color$Companion r84 = androidx.compose.ui.graphics.Color.Companion
            long r84 = r84.m3876getUnspecified0d7_KjU()
            r86 = 0
            r0.<init>(r1, r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r22, r24, r26, r28, r30, r32, r34, r36, r38, r40, r42, r44, r46, r48, r50, r52, r54, r56, r58, r60, r62, r64, r66, r68, r70, r72, r74, r76, r78, r80, r82, r84, r86)
            androidx.compose.material3.SearchBar_androidKt.UnspecifiedTextFieldColors = r87
            androidx.compose.material3.SearchBarDefaults r0 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            float r0 = r0.m2098getInputFieldHeightD9Ej5fM()
            r1 = 2
            float r2 = (float) r1
            float r0 = r0 / r2
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.SearchBar_androidKt.SearchBarCornerRadius = r0
            r0 = 240(0xf0, float:3.36E-43)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.SearchBar_androidKt.DockedExpandedTableMinHeight = r0
            r0 = 360(0x168, float:5.04E-43)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.SearchBar_androidKt.SearchBarMinWidth = r0
            r0 = 720(0x2d0, float:1.009E-42)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.SearchBar_androidKt.SearchBarMaxWidth = r0
            r0 = 8
            float r0 = (float) r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.SearchBar_androidKt.SearchBarVerticalPadding = r2
            r2 = 4
            float r2 = (float) r2
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.material3.SearchBar_androidKt.SearchBarIconOffsetX = r2
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.SearchBar_androidKt.SearchBarPredictiveBackMinMargin = r0
            r0 = 24
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.material3.SearchBar_androidKt.SearchBarPredictiveBackMaxOffsetY = r0
            androidx.compose.material3.tokens.MotionTokens r0 = androidx.compose.material3.tokens.MotionTokens.INSTANCE
            androidx.compose.animation.core.CubicBezierEasing r0 = r0.getEasingEmphasizedDecelerateCubicBezier()
            androidx.compose.material3.SearchBar_androidKt.AnimationEnterEasing = r0
            androidx.compose.animation.core.CubicBezierEasing r2 = new androidx.compose.animation.core.CubicBezierEasing
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = 0
            r2.<init>(r4, r3, r4, r3)
            androidx.compose.material3.SearchBar_androidKt.AnimationExitEasing = r2
            r3 = r0
            androidx.compose.animation.core.Easing r3 = (androidx.compose.animation.core.Easing) r3
            r5 = 600(0x258, float:8.41E-43)
            r6 = 100
            androidx.compose.animation.core.TweenSpec r3 = androidx.compose.animation.core.AnimationSpecKt.tween(r5, r6, r3)
            androidx.compose.animation.core.FiniteAnimationSpec r3 = (androidx.compose.animation.core.FiniteAnimationSpec) r3
            androidx.compose.material3.SearchBar_androidKt.AnimationEnterFloatSpec = r3
            r7 = r2
            androidx.compose.animation.core.Easing r7 = (androidx.compose.animation.core.Easing) r7
            r8 = 350(0x15e, float:4.9E-43)
            androidx.compose.animation.core.TweenSpec r7 = androidx.compose.animation.core.AnimationSpecKt.tween(r8, r6, r7)
            androidx.compose.animation.core.FiniteAnimationSpec r7 = (androidx.compose.animation.core.FiniteAnimationSpec) r7
            androidx.compose.material3.SearchBar_androidKt.AnimationExitFloatSpec = r7
            r9 = r2
            androidx.compose.animation.core.Easing r9 = (androidx.compose.animation.core.Easing) r9
            r10 = 0
            r11 = 0
            androidx.compose.animation.core.TweenSpec r9 = androidx.compose.animation.core.AnimationSpecKt.tween$default(r8, r10, r9, r1, r11)
            androidx.compose.animation.core.FiniteAnimationSpec r9 = (androidx.compose.animation.core.FiniteAnimationSpec) r9
            androidx.compose.material3.SearchBar_androidKt.AnimationPredictiveBackExitFloatSpec = r9
            androidx.compose.animation.core.Easing r0 = (androidx.compose.animation.core.Easing) r0
            androidx.compose.animation.core.TweenSpec r0 = androidx.compose.animation.core.AnimationSpecKt.tween(r5, r6, r0)
            r12 = r0
            androidx.compose.animation.core.FiniteAnimationSpec r12 = (androidx.compose.animation.core.FiniteAnimationSpec) r12
            androidx.compose.material3.SearchBar_androidKt.AnimationEnterSizeSpec = r12
            androidx.compose.animation.core.Easing r2 = (androidx.compose.animation.core.Easing) r2
            androidx.compose.animation.core.TweenSpec r0 = androidx.compose.animation.core.AnimationSpecKt.tween(r8, r6, r2)
            androidx.compose.animation.core.FiniteAnimationSpec r0 = (androidx.compose.animation.core.FiniteAnimationSpec) r0
            androidx.compose.material3.SearchBar_androidKt.AnimationExitSizeSpec = r0
            androidx.compose.animation.EnterTransition r2 = androidx.compose.animation.EnterExitTransitionKt.fadeIn$default(r3, r4, r1, r11)
            r16 = 14
            r17 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            androidx.compose.animation.EnterTransition r3 = androidx.compose.animation.EnterExitTransitionKt.expandVertically$default(r12, r13, r14, r15, r16, r17)
            androidx.compose.animation.EnterTransition r2 = r2.plus(r3)
            androidx.compose.material3.SearchBar_androidKt.DockedEnterTransition = r2
            androidx.compose.animation.ExitTransition r1 = androidx.compose.animation.EnterExitTransitionKt.fadeOut$default(r7, r4, r1, r11)
            r17 = 14
            r18 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r13 = r0
            androidx.compose.animation.ExitTransition r0 = androidx.compose.animation.EnterExitTransitionKt.shrinkVertically$default(r13, r14, r15, r16, r17, r18)
            androidx.compose.animation.ExitTransition r0 = r1.plus(r0)
            androidx.compose.material3.SearchBar_androidKt.DockedExitTransition = r0
            return
    }

    /* renamed from: DockedSearchBar-EQC0FA8  reason: not valid java name */
    public static final void m2103DockedSearchBarEQC0FA8(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r25, boolean r26, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r27, androidx.compose.ui.Modifier r28, androidx.compose.ui.graphics.Shape r29, androidx.compose.material3.SearchBarColors r30, float r31, float r32, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.runtime.Composer r34, int r35, int r36) {
            r1 = r25
            r2 = r26
            r3 = r27
            r9 = r33
            r10 = r35
            r11 = r36
            r0 = 1209217899(0x4813336b, float:150733.67)
            r4 = r34
            androidx.compose.runtime.Composer r4 = r4.startRestartGroup(r0)
            java.lang.String r5 = "C(DockedSearchBar)P(3,2,5,4,7!1,8:c#ui.unit.Dp,6:c#ui.unit.Dp)287@13410L11,288@13471L8,296@13752L38,300@13946L831,293@13658L1119,325@14815L27,325@14783L59:SearchBar.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r4, r5)
            r5 = r11 & 1
            if (r5 == 0) goto L21
            r5 = r10 | 6
            goto L31
        L21:
            r5 = r10 & 6
            if (r5 != 0) goto L30
            boolean r5 = r4.changedInstance(r1)
            if (r5 == 0) goto L2d
            r5 = 4
            goto L2e
        L2d:
            r5 = 2
        L2e:
            r5 = r5 | r10
            goto L31
        L30:
            r5 = r10
        L31:
            r6 = r11 & 2
            if (r6 == 0) goto L38
            r5 = r5 | 48
            goto L48
        L38:
            r6 = r10 & 48
            if (r6 != 0) goto L48
            boolean r6 = r4.changed(r2)
            if (r6 == 0) goto L45
            r6 = 32
            goto L47
        L45:
            r6 = 16
        L47:
            r5 = r5 | r6
        L48:
            r6 = r11 & 4
            if (r6 == 0) goto L4f
            r5 = r5 | 384(0x180, float:5.38E-43)
            goto L5f
        L4f:
            r6 = r10 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L5f
            boolean r6 = r4.changedInstance(r3)
            if (r6 == 0) goto L5c
            r6 = 256(0x100, float:3.59E-43)
            goto L5e
        L5c:
            r6 = 128(0x80, float:1.8E-43)
        L5e:
            r5 = r5 | r6
        L5f:
            r6 = r11 & 8
            if (r6 == 0) goto L66
            r5 = r5 | 3072(0xc00, float:4.305E-42)
            goto L79
        L66:
            r8 = r10 & 3072(0xc00, float:4.305E-42)
            if (r8 != 0) goto L79
            r8 = r28
            boolean r12 = r4.changed(r8)
            if (r12 == 0) goto L75
            r12 = 2048(0x800, float:2.87E-42)
            goto L77
        L75:
            r12 = 1024(0x400, float:1.435E-42)
        L77:
            r5 = r5 | r12
            goto L7b
        L79:
            r8 = r28
        L7b:
            r12 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L94
            r12 = r11 & 16
            if (r12 != 0) goto L8e
            r12 = r29
            boolean r13 = r4.changed(r12)
            if (r13 == 0) goto L90
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L92
        L8e:
            r12 = r29
        L90:
            r13 = 8192(0x2000, float:1.148E-41)
        L92:
            r5 = r5 | r13
            goto L96
        L94:
            r12 = r29
        L96:
            r13 = 196608(0x30000, float:2.75506E-40)
            r13 = r13 & r10
            if (r13 != 0) goto Lb0
            r13 = r11 & 32
            if (r13 != 0) goto Laa
            r13 = r30
            boolean r14 = r4.changed(r13)
            if (r14 == 0) goto Lac
            r14 = 131072(0x20000, float:1.83671E-40)
            goto Lae
        Laa:
            r13 = r30
        Lac:
            r14 = 65536(0x10000, float:9.1835E-41)
        Lae:
            r5 = r5 | r14
            goto Lb2
        Lb0:
            r13 = r30
        Lb2:
            r20 = r11 & 64
            r14 = 1572864(0x180000, float:2.204052E-39)
            if (r20 == 0) goto Lbc
            r5 = r5 | r14
            r15 = r31
            goto Lcd
        Lbc:
            r14 = r14 & r10
            r15 = r31
            if (r14 != 0) goto Lcd
            boolean r14 = r4.changed(r15)
            if (r14 == 0) goto Lca
            r14 = 1048576(0x100000, float:1.469368E-39)
            goto Lcc
        Lca:
            r14 = 524288(0x80000, float:7.34684E-40)
        Lcc:
            r5 = r5 | r14
        Lcd:
            r14 = r11 & 128(0x80, float:1.8E-43)
            r21 = 12582912(0xc00000, float:1.7632415E-38)
            if (r14 == 0) goto Ld8
            r5 = r5 | r21
            r7 = r32
            goto Leb
        Ld8:
            r16 = r10 & r21
            r7 = r32
            if (r16 != 0) goto Leb
            boolean r16 = r4.changed(r7)
            if (r16 == 0) goto Le7
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Le9
        Le7:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Le9:
            r5 = r5 | r16
        Leb:
            r0 = r11 & 256(0x100, float:3.59E-43)
            r16 = 100663296(0x6000000, float:2.4074124E-35)
            if (r0 == 0) goto Lf4
            r5 = r5 | r16
            goto L104
        Lf4:
            r0 = r10 & r16
            if (r0 != 0) goto L104
            boolean r0 = r4.changedInstance(r9)
            if (r0 == 0) goto L101
            r0 = 67108864(0x4000000, float:1.5046328E-36)
            goto L103
        L101:
            r0 = 33554432(0x2000000, float:9.403955E-38)
        L103:
            r5 = r5 | r0
        L104:
            r0 = 38347923(0x2492493, float:1.4777644E-37)
            r0 = r0 & r5
            r7 = 38347922(0x2492492, float:1.4777643E-37)
            if (r0 != r7) goto L11e
            boolean r0 = r4.getSkipping()
            if (r0 != 0) goto L114
            goto L11e
        L114:
            r4.skipToGroupEnd()
            r10 = r32
            r5 = r12
            r6 = r13
            r7 = r15
            goto L23b
        L11e:
            r4.startDefaults()
            r0 = r10 & 1
            r7 = -458753(0xfffffffffff8ffff, float:NaN)
            r16 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L147
            boolean r0 = r4.getDefaultsInvalid()
            if (r0 == 0) goto L132
            goto L147
        L132:
            r4.skipToGroupEnd()
            r0 = r11 & 16
            if (r0 == 0) goto L13b
            r5 = r5 & r16
        L13b:
            r0 = r11 & 32
            if (r0 == 0) goto L140
            r5 = r5 & r7
        L140:
            r6 = r32
            r14 = r5
            r0 = r12
            r5 = r13
            r7 = r15
            goto L192
        L147:
            if (r6 == 0) goto L14e
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r8 = r0
        L14e:
            r0 = r11 & 16
            if (r0 == 0) goto L15c
            androidx.compose.material3.SearchBarDefaults r0 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            r6 = 6
            androidx.compose.ui.graphics.Shape r0 = r0.getDockedShape(r4, r6)
            r5 = r5 & r16
            goto L15d
        L15c:
            r0 = r12
        L15d:
            r6 = r11 & 32
            if (r6 == 0) goto L178
            androidx.compose.material3.SearchBarDefaults r12 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            r18 = 384(0x180, float:5.38E-43)
            r19 = 3
            r16 = 0
            r23 = 0
            r6 = r14
            r13 = r16
            r15 = r23
            r17 = r4
            androidx.compose.material3.SearchBarColors r12 = r12.m2096colorsdgg9oW8(r13, r15, r17, r18, r19)
            r5 = r5 & r7
            goto L17a
        L178:
            r6 = r14
            r12 = r13
        L17a:
            if (r20 == 0) goto L183
            androidx.compose.material3.SearchBarDefaults r7 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            float r7 = r7.m2100getTonalElevationD9Ej5fM()
            goto L185
        L183:
            r7 = r31
        L185:
            if (r6 == 0) goto L18e
            androidx.compose.material3.SearchBarDefaults r6 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            float r6 = r6.m2099getShadowElevationD9Ej5fM()
            goto L190
        L18e:
            r6 = r32
        L190:
            r14 = r5
            r5 = r12
        L192:
            r4.endDefaults()
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L1a4
            r12 = -1
            java.lang.String r13 = "androidx.compose.material3.DockedSearchBar (SearchBar.android.kt:292)"
            r15 = 1209217899(0x4813336b, float:150733.67)
            androidx.compose.runtime.ComposerKt.traceEventStart(r15, r14, r12, r13)
        L1a4:
            long r15 = r5.m2092getContainerColor0d7_KjU()
            long r12 = r5.m2092getContainerColor0d7_KjU()
            r10 = 0
            long r17 = androidx.compose.material3.ColorSchemeKt.m1609contentColorForek8zF_U(r12, r4, r10)
            r12 = 1065353216(0x3f800000, float:1.0)
            androidx.compose.ui.Modifier r12 = androidx.compose.ui.ZIndexModifierKt.zIndex(r8, r12)
            float r13 = androidx.compose.material3.SearchBar_androidKt.SearchBarMinWidth
            androidx.compose.ui.Modifier r12 = androidx.compose.foundation.layout.SizeKt.m731width3ABfNKs(r12, r13)
            androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$1 r13 = new androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$1
            r13.<init>(r1, r2, r5, r9)
            r10 = 54
            r1 = 878471280(0x345c6870, float:2.0527091E-7)
            r29 = r5
            r5 = 1
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r5, r13, r4, r10)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            int r10 = r14 >> 9
            r10 = r10 & 112(0x70, float:1.57E-43)
            r10 = r10 | r21
            int r13 = r14 >> 6
            r19 = 57344(0xe000, float:8.0356E-41)
            r19 = r13 & r19
            r10 = r10 | r19
            r19 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r19
            r23 = r10 | r13
            r24 = 64
            r20 = 0
            r13 = r0
            r10 = r14
            r14 = r15
            r16 = r17
            r18 = r7
            r19 = r6
            r21 = r1
            r22 = r4
            androidx.compose.material3.SurfaceKt.m2223SurfaceT9BRK9s(r12, r13, r14, r16, r18, r19, r20, r21, r22, r23, r24)
            r1 = -994322031(0xffffffffc4bbd991, float:-1502.799)
            java.lang.String r12 = "CC(remember):SearchBar.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r12)
            r1 = r10 & 896(0x380, float:1.256E-42)
            r12 = 256(0x100, float:3.59E-43)
            if (r1 != r12) goto L208
            goto L209
        L208:
            r5 = 0
        L209:
            java.lang.Object r1 = r4.rememberedValue()
            if (r5 != 0) goto L217
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r1 != r5) goto L221
        L217:
            androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$2$1 r1 = new androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$2$1
            r1.<init>(r3)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            r4.updateRememberedValue(r1)
        L221:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            int r5 = r10 >> 3
            r5 = r5 & 14
            r10 = 0
            androidx.activity.compose.BackHandlerKt.BackHandler(r2, r1, r4, r5, r10)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L237
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L237:
            r5 = r0
            r10 = r6
            r6 = r29
        L23b:
            androidx.compose.runtime.ScopeUpdateScope r12 = r4.endRestartGroup()
            if (r12 == 0) goto L25a
            androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$3 r13 = new androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$3
            r0 = r13
            r1 = r25
            r2 = r26
            r3 = r27
            r4 = r8
            r8 = r10
            r9 = r33
            r10 = r35
            r11 = r36
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L25a:
            return
    }

    @kotlin.Deprecated(message = "Use overload which takes inputField as a parameter", replaceWith = @kotlin.ReplaceWith(expression = "DockedSearchBar(\n    inputField = {\n        SearchBarDefaults.InputField(\n            query = query,\n            onQueryChange = onQueryChange,\n            onSearch = onSearch,\n            expanded = active,\n            onExpandedChange = onActiveChange,\n            enabled = enabled,\n            placeholder = placeholder,\n            leadingIcon = leadingIcon,\n            trailingIcon = trailingIcon,\n            colors = colors.inputFieldColors,\n            interactionSource = interactionSource,\n        )\n    },\n    expanded = active,\n    onExpandedChange = onActiveChange,\n    modifier = modifier,\n    shape = shape,\n    colors = colors,\n    tonalElevation = tonalElevation,\n    shadowElevation = shadowElevation,\n    content = content,\n)", imports = {}))
    /* renamed from: DockedSearchBar-eWTbjVg  reason: not valid java name */
    public static final void m2104DockedSearchBareWTbjVg(java.lang.String r42, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r43, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r44, boolean r45, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r46, androidx.compose.ui.Modifier r47, boolean r48, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r49, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r50, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r51, androidx.compose.ui.graphics.Shape r52, androidx.compose.material3.SearchBarColors r53, float r54, float r55, androidx.compose.foundation.interaction.MutableInteractionSource r56, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r57, androidx.compose.runtime.Composer r58, int r59, int r60, int r61) {
            r15 = r59
            r14 = r60
            r13 = r61
            r0 = 1299054533(0x4d6dffc5, float:2.4956014E8)
            r1 = r58
            androidx.compose.runtime.Composer r12 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(DockedSearchBar)P(11,8,9!1,7,6,3,10,5,15,13!1,14:c#ui.unit.Dp,12:c#ui.unit.Dp,4)818@37222L11,819@37283L8,826@37565L591,825@37527L894:SearchBar.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r1)
            r1 = r13 & 1
            if (r1 == 0) goto L1d
            r1 = r15 | 6
            r11 = r42
            goto L2f
        L1d:
            r1 = r15 & 6
            r11 = r42
            if (r1 != 0) goto L2e
            boolean r1 = r12.changed(r11)
            if (r1 == 0) goto L2b
            r1 = 4
            goto L2c
        L2b:
            r1 = 2
        L2c:
            r1 = r1 | r15
            goto L2f
        L2e:
            r1 = r15
        L2f:
            r4 = r13 & 2
            if (r4 == 0) goto L38
            r1 = r1 | 48
            r10 = r43
            goto L4a
        L38:
            r4 = r15 & 48
            r10 = r43
            if (r4 != 0) goto L4a
            boolean r4 = r12.changedInstance(r10)
            if (r4 == 0) goto L47
            r4 = 32
            goto L49
        L47:
            r4 = 16
        L49:
            r1 = r1 | r4
        L4a:
            r4 = r13 & 4
            if (r4 == 0) goto L53
            r1 = r1 | 384(0x180, float:5.38E-43)
            r9 = r44
            goto L65
        L53:
            r4 = r15 & 384(0x180, float:5.38E-43)
            r9 = r44
            if (r4 != 0) goto L65
            boolean r4 = r12.changedInstance(r9)
            if (r4 == 0) goto L62
            r4 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r4 = 128(0x80, float:1.8E-43)
        L64:
            r1 = r1 | r4
        L65:
            r4 = r13 & 8
            r16 = 2048(0x800, float:2.87E-42)
            r17 = 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L70
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L84
        L70:
            r4 = r15 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L84
            r4 = r45
            boolean r18 = r12.changed(r4)
            if (r18 == 0) goto L7f
            r18 = r16
            goto L81
        L7f:
            r18 = r17
        L81:
            r1 = r1 | r18
            goto L86
        L84:
            r4 = r45
        L86:
            r18 = r13 & 16
            r19 = 16384(0x4000, float:2.2959E-41)
            r20 = 8192(0x2000, float:1.148E-41)
            if (r18 == 0) goto L91
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto La5
        L91:
            r2 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r2 != 0) goto La5
            r2 = r46
            boolean r18 = r12.changedInstance(r2)
            if (r18 == 0) goto La0
            r18 = r19
            goto La2
        La0:
            r18 = r20
        La2:
            r1 = r1 | r18
            goto La7
        La5:
            r2 = r46
        La7:
            r18 = r13 & 32
            r21 = 131072(0x20000, float:1.83671E-40)
            r22 = 65536(0x10000, float:9.1835E-41)
            r23 = 196608(0x30000, float:2.75506E-40)
            if (r18 == 0) goto Lb6
            r1 = r1 | r23
            r3 = r47
            goto Lc9
        Lb6:
            r24 = r15 & r23
            r3 = r47
            if (r24 != 0) goto Lc9
            boolean r25 = r12.changed(r3)
            if (r25 == 0) goto Lc5
            r25 = r21
            goto Lc7
        Lc5:
            r25 = r22
        Lc7:
            r1 = r1 | r25
        Lc9:
            r25 = r13 & 64
            r26 = 1572864(0x180000, float:2.204052E-39)
            if (r25 == 0) goto Ld4
            r1 = r1 | r26
            r5 = r48
            goto Le7
        Ld4:
            r26 = r15 & r26
            r5 = r48
            if (r26 != 0) goto Le7
            boolean r27 = r12.changed(r5)
            if (r27 == 0) goto Le3
            r27 = 1048576(0x100000, float:1.469368E-39)
            goto Le5
        Le3:
            r27 = 524288(0x80000, float:7.34684E-40)
        Le5:
            r1 = r1 | r27
        Le7:
            r6 = r13 & 128(0x80, float:1.8E-43)
            r28 = 12582912(0xc00000, float:1.7632415E-38)
            if (r6 == 0) goto Lf2
            r1 = r1 | r28
            r7 = r49
            goto L105
        Lf2:
            r28 = r15 & r28
            r7 = r49
            if (r28 != 0) goto L105
            boolean r29 = r12.changedInstance(r7)
            if (r29 == 0) goto L101
            r29 = 8388608(0x800000, float:1.1754944E-38)
            goto L103
        L101:
            r29 = 4194304(0x400000, float:5.877472E-39)
        L103:
            r1 = r1 | r29
        L105:
            r8 = r13 & 256(0x100, float:3.59E-43)
            r30 = 100663296(0x6000000, float:2.4074124E-35)
            if (r8 == 0) goto L110
            r1 = r1 | r30
            r0 = r50
            goto L123
        L110:
            r30 = r15 & r30
            r0 = r50
            if (r30 != 0) goto L123
            boolean r31 = r12.changedInstance(r0)
            if (r31 == 0) goto L11f
            r31 = 67108864(0x4000000, float:1.5046328E-36)
            goto L121
        L11f:
            r31 = 33554432(0x2000000, float:9.403955E-38)
        L121:
            r1 = r1 | r31
        L123:
            r0 = r13 & 512(0x200, float:7.17E-43)
            r31 = 805306368(0x30000000, float:4.656613E-10)
            if (r0 == 0) goto L12e
            r1 = r1 | r31
            r2 = r51
            goto L141
        L12e:
            r31 = r15 & r31
            r2 = r51
            if (r31 != 0) goto L141
            boolean r31 = r12.changedInstance(r2)
            if (r31 == 0) goto L13d
            r31 = 536870912(0x20000000, float:1.0842022E-19)
            goto L13f
        L13d:
            r31 = 268435456(0x10000000, float:2.524355E-29)
        L13f:
            r1 = r1 | r31
        L141:
            r31 = r14 & 6
            if (r31 != 0) goto L15b
            r2 = r13 & 1024(0x400, float:1.435E-42)
            if (r2 != 0) goto L154
            r2 = r52
            boolean r31 = r12.changed(r2)
            if (r31 == 0) goto L156
            r24 = 4
            goto L158
        L154:
            r2 = r52
        L156:
            r24 = 2
        L158:
            r24 = r14 | r24
            goto L15f
        L15b:
            r2 = r52
            r24 = r14
        L15f:
            r31 = r14 & 48
            if (r31 != 0) goto L179
            r2 = r13 & 2048(0x800, float:2.87E-42)
            if (r2 != 0) goto L172
            r2 = r53
            boolean r31 = r12.changed(r2)
            if (r31 == 0) goto L174
            r26 = 32
            goto L176
        L172:
            r2 = r53
        L174:
            r26 = 16
        L176:
            r24 = r24 | r26
            goto L17b
        L179:
            r2 = r53
        L17b:
            r2 = r24
            r7 = r13 & 4096(0x1000, float:5.74E-42)
            if (r7 == 0) goto L184
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L198
        L184:
            r3 = r14 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L198
            r3 = r54
            boolean r24 = r12.changed(r3)
            if (r24 == 0) goto L193
            r28 = 256(0x100, float:3.59E-43)
            goto L195
        L193:
            r28 = 128(0x80, float:1.8E-43)
        L195:
            r2 = r2 | r28
            goto L19a
        L198:
            r3 = r54
        L19a:
            r24 = r7
            r7 = r13 & 8192(0x2000, float:1.148E-41)
            if (r7 == 0) goto L1a3
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            goto L1b5
        L1a3:
            r3 = r14 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L1b5
            r3 = r55
            boolean r26 = r12.changed(r3)
            if (r26 == 0) goto L1b0
            goto L1b2
        L1b0:
            r16 = r17
        L1b2:
            r2 = r2 | r16
            goto L1b7
        L1b5:
            r3 = r55
        L1b7:
            r16 = r7
            r7 = r13 & 16384(0x4000, float:2.2959E-41)
            if (r7 == 0) goto L1c0
            r2 = r2 | 24576(0x6000, float:3.4438E-41)
            goto L1d2
        L1c0:
            r3 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto L1d2
            r3 = r56
            boolean r17 = r12.changed(r3)
            if (r17 == 0) goto L1cd
            goto L1cf
        L1cd:
            r19 = r20
        L1cf:
            r2 = r2 | r19
            goto L1d4
        L1d2:
            r3 = r56
        L1d4:
            r17 = 32768(0x8000, float:4.5918E-41)
            r17 = r13 & r17
            if (r17 == 0) goto L1de
            r2 = r2 | r23
            goto L1f2
        L1de:
            r17 = r14 & r23
            if (r17 != 0) goto L1f2
            r17 = r7
            r7 = r57
            boolean r19 = r12.changedInstance(r7)
            if (r19 == 0) goto L1ed
            goto L1ef
        L1ed:
            r21 = r22
        L1ef:
            r2 = r2 | r21
            goto L1f6
        L1f2:
            r17 = r7
            r7 = r57
        L1f6:
            r19 = 306783379(0x12492493, float:6.34695E-28)
            r3 = r1 & r19
            r58 = r1
            r1 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 != r1) goto L22c
            r1 = 74899(0x12493, float:1.04956E-40)
            r1 = r1 & r2
            r3 = 74898(0x12492, float:1.04954E-40)
            if (r1 != r3) goto L22c
            boolean r1 = r12.getSkipping()
            if (r1 != 0) goto L212
            goto L22c
        L212:
            r12.skipToGroupEnd()
            r6 = r47
            r8 = r49
            r9 = r50
            r10 = r51
            r11 = r52
            r37 = r54
            r38 = r55
            r39 = r56
            r7 = r5
            r16 = r12
            r12 = r53
            goto L3ac
        L22c:
            r12.startDefaults()
            r1 = r15 & 1
            r3 = 6
            r7 = 1
            if (r1 == 0) goto L265
            boolean r1 = r12.getDefaultsInvalid()
            if (r1 == 0) goto L23c
            goto L265
        L23c:
            r12.skipToGroupEnd()
            r0 = r13 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L245
            r2 = r2 & (-15)
        L245:
            r0 = r13 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L24b
            r2 = r2 & (-113(0xffffffffffffff8f, float:NaN))
        L24b:
            r0 = r47
            r31 = r49
            r33 = r50
            r34 = r51
            r35 = r52
            r36 = r53
            r37 = r54
            r38 = r55
            r39 = r56
            r32 = r58
            r29 = r3
            r28 = r5
            goto L316
        L265:
            if (r18 == 0) goto L26e
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r18 = r1
            goto L270
        L26e:
            r18 = r47
        L270:
            if (r25 == 0) goto L275
            r19 = r7
            goto L277
        L275:
            r19 = r5
        L277:
            r20 = 0
            if (r6 == 0) goto L27e
            r21 = r20
            goto L280
        L27e:
            r21 = r49
        L280:
            if (r8 == 0) goto L285
            r22 = r20
            goto L287
        L285:
            r22 = r50
        L287:
            if (r0 == 0) goto L28c
            r0 = r20
            goto L28e
        L28c:
            r0 = r51
        L28e:
            r1 = r13 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L29d
            androidx.compose.material3.SearchBarDefaults r1 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r1 = r1.getDockedShape(r12, r3)
            r2 = r2 & (-15)
            r23 = r1
            goto L29f
        L29d:
            r23 = r52
        L29f:
            r25 = r2
            r1 = r13 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L2cb
            androidx.compose.material3.SearchBarDefaults r1 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            r8 = 384(0x180, float:5.38E-43)
            r26 = 3
            r5 = 0
            r27 = 0
            r2 = r58
            r32 = r2
            r29 = r3
            r2 = r5
            r4 = r27
            r6 = r12
            r41 = r17
            r17 = r16
            r16 = r24
            r24 = r41
            r7 = r8
            r8 = r26
            androidx.compose.material3.SearchBarColors r1 = r1.m2096colorsdgg9oW8(r2, r4, r6, r7, r8)
            r2 = r25 & (-113(0xffffffffffffff8f, float:NaN))
            goto L2db
        L2cb:
            r32 = r58
            r29 = r3
            r41 = r17
            r17 = r16
            r16 = r24
            r24 = r41
            r1 = r53
            r2 = r25
        L2db:
            if (r16 == 0) goto L2e4
            androidx.compose.material3.SearchBarDefaults r3 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            float r3 = r3.m2100getTonalElevationD9Ej5fM()
            goto L2e6
        L2e4:
            r3 = r54
        L2e6:
            if (r17 == 0) goto L2ef
            androidx.compose.material3.SearchBarDefaults r4 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            float r4 = r4.m2099getShadowElevationD9Ej5fM()
            goto L2f1
        L2ef:
            r4 = r55
        L2f1:
            if (r24 == 0) goto L302
            r34 = r0
            r36 = r1
            r37 = r3
            r38 = r4
            r0 = r18
            r28 = r19
            r39 = r20
            goto L310
        L302:
            r39 = r56
            r34 = r0
            r36 = r1
            r37 = r3
            r38 = r4
            r0 = r18
            r28 = r19
        L310:
            r31 = r21
            r33 = r22
            r35 = r23
        L316:
            r12.endDefaults()
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L32a
            java.lang.String r1 = "androidx.compose.material3.DockedSearchBar (SearchBar.android.kt:825)"
            r3 = r32
            r4 = 1299054533(0x4d6dffc5, float:2.4956014E8)
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r3, r2, r1)
            goto L32c
        L32a:
            r3 = r32
        L32c:
            androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$4 r1 = new androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$4
            r16 = r1
            r17 = r36
            r18 = r42
            r19 = r43
            r20 = r44
            r21 = r45
            r22 = r46
            r23 = r28
            r24 = r31
            r25 = r33
            r26 = r34
            r27 = r39
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r4 = 54
            r5 = -303118761(0xffffffffedeec657, float:-9.2371513E27)
            r6 = 1
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r5, r6, r1, r12, r4)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            int r3 = r3 >> 6
            r4 = r3 & 112(0x70, float:1.57E-43)
            r4 = r4 | 6
            r5 = r3 & 896(0x380, float:1.256E-42)
            r4 = r4 | r5
            r3 = r3 & 7168(0x1c00, float:1.0045E-41)
            r3 = r3 | r4
            int r4 = r2 << 12
            r5 = 57344(0xe000, float:8.0356E-41)
            r5 = r5 & r4
            r3 = r3 | r5
            r5 = 458752(0x70000, float:6.42848E-40)
            r5 = r5 & r4
            r3 = r3 | r5
            r5 = 3670016(0x380000, float:5.142788E-39)
            r5 = r5 & r4
            r3 = r3 | r5
            r5 = 29360128(0x1c00000, float:7.052966E-38)
            r4 = r4 & r5
            r3 = r3 | r4
            int r2 = r2 << 9
            r4 = 234881024(0xe000000, float:1.5777218E-30)
            r2 = r2 & r4
            r16 = r3 | r2
            r17 = 0
            r2 = r45
            r3 = r46
            r4 = r0
            r5 = r35
            r6 = r36
            r7 = r37
            r8 = r38
            r9 = r57
            r10 = r12
            r11 = r16
            r16 = r12
            r12 = r17
            m2103DockedSearchBarEQC0FA8(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L39f
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L39f:
            r6 = r0
            r7 = r28
            r8 = r31
            r9 = r33
            r10 = r34
            r11 = r35
            r12 = r36
        L3ac:
            androidx.compose.runtime.ScopeUpdateScope r5 = r16.endRestartGroup()
            if (r5 == 0) goto L3dc
            androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$5 r20 = new androidx.compose.material3.SearchBar_androidKt$DockedSearchBar$5
            r0 = r20
            r1 = r42
            r2 = r43
            r3 = r44
            r4 = r45
            r40 = r5
            r5 = r46
            r13 = r37
            r14 = r38
            r15 = r39
            r16 = r57
            r17 = r59
            r18 = r60
            r19 = r61
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r0 = r20
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r40
            r1.updateScope(r0)
        L3dc:
            return
    }

    @kotlin.Deprecated(message = "Use overload which takes inputField as a parameter", replaceWith = @kotlin.ReplaceWith(expression = "SearchBar(\n    inputField = {\n        SearchBarDefaults.InputField(\n            query = query,\n            onQueryChange = onQueryChange,\n            onSearch = onSearch,\n            expanded = active,\n            onExpandedChange = onActiveChange,\n            enabled = enabled,\n            placeholder = placeholder,\n            leadingIcon = leadingIcon,\n            trailingIcon = trailingIcon,\n            colors = colors.inputFieldColors,\n            interactionSource = interactionSource,\n        )\n    },\n    expanded = active,\n    onExpandedChange = onActiveChange,\n    modifier = modifier,\n    shape = shape,\n    colors = colors,\n    tonalElevation = tonalElevation,\n    shadowElevation = shadowElevation,\n    windowInsets = windowInsets,\n    content = content,\n)", imports = {}))
    /* renamed from: SearchBar-WuY5d9Q  reason: not valid java name */
    public static final void m2105SearchBarWuY5d9Q(java.lang.String r36, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r37, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r38, boolean r39, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r40, androidx.compose.ui.Modifier r41, boolean r42, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r43, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r44, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r45, androidx.compose.ui.graphics.Shape r46, androidx.compose.material3.SearchBarColors r47, float r48, float r49, androidx.compose.foundation.layout.WindowInsets r50, androidx.compose.foundation.interaction.MutableInteractionSource r51, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r52, androidx.compose.runtime.Composer r53, int r54, int r55, int r56) {
            r15 = r54
            r14 = r55
            r13 = r56
            r0 = 1001512593(0x3bb1de91, float:0.0054281433)
            r1 = r53
            androidx.compose.runtime.Composer r9 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(SearchBar)P(11,8,9!1,7,6,3,10,5,15,13!1,14:c#ui.unit.Dp,12:c#ui.unit.Dp,16,4)737@34012L15,738@34077L8,741@34258L12,746@34418L591,745@34386L925:SearchBar.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r9, r1)
            r1 = r13 & 1
            if (r1 == 0) goto L1d
            r1 = r15 | 6
            r10 = r36
            goto L2f
        L1d:
            r1 = r15 & 6
            r10 = r36
            if (r1 != 0) goto L2e
            boolean r1 = r9.changed(r10)
            if (r1 == 0) goto L2b
            r1 = 4
            goto L2c
        L2b:
            r1 = 2
        L2c:
            r1 = r1 | r15
            goto L2f
        L2e:
            r1 = r15
        L2f:
            r4 = r13 & 2
            if (r4 == 0) goto L38
            r1 = r1 | 48
            r11 = r37
            goto L4a
        L38:
            r4 = r15 & 48
            r11 = r37
            if (r4 != 0) goto L4a
            boolean r4 = r9.changedInstance(r11)
            if (r4 == 0) goto L47
            r4 = 32
            goto L49
        L47:
            r4 = 16
        L49:
            r1 = r1 | r4
        L4a:
            r4 = r13 & 4
            if (r4 == 0) goto L53
            r1 = r1 | 384(0x180, float:5.38E-43)
            r12 = r38
            goto L65
        L53:
            r4 = r15 & 384(0x180, float:5.38E-43)
            r12 = r38
            if (r4 != 0) goto L65
            boolean r4 = r9.changedInstance(r12)
            if (r4 == 0) goto L62
            r4 = 256(0x100, float:3.59E-43)
            goto L64
        L62:
            r4 = 128(0x80, float:1.8E-43)
        L64:
            r1 = r1 | r4
        L65:
            r4 = r13 & 8
            r16 = 2048(0x800, float:2.87E-42)
            r17 = 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto L70
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L84
        L70:
            r4 = r15 & 3072(0xc00, float:4.305E-42)
            if (r4 != 0) goto L84
            r4 = r39
            boolean r18 = r9.changed(r4)
            if (r18 == 0) goto L7f
            r18 = r16
            goto L81
        L7f:
            r18 = r17
        L81:
            r1 = r1 | r18
            goto L86
        L84:
            r4 = r39
        L86:
            r18 = r13 & 16
            r19 = 8192(0x2000, float:1.148E-41)
            r20 = 16384(0x4000, float:2.2959E-41)
            if (r18 == 0) goto L91
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto La5
        L91:
            r2 = r15 & 24576(0x6000, float:3.4438E-41)
            if (r2 != 0) goto La5
            r2 = r40
            boolean r18 = r9.changedInstance(r2)
            if (r18 == 0) goto La0
            r18 = r20
            goto La2
        La0:
            r18 = r19
        La2:
            r1 = r1 | r18
            goto La7
        La5:
            r2 = r40
        La7:
            r18 = r13 & 32
            r21 = 131072(0x20000, float:1.83671E-40)
            r22 = 65536(0x10000, float:9.1835E-41)
            r23 = 196608(0x30000, float:2.75506E-40)
            if (r18 == 0) goto Lb6
            r1 = r1 | r23
            r3 = r41
            goto Lc9
        Lb6:
            r24 = r15 & r23
            r3 = r41
            if (r24 != 0) goto Lc9
            boolean r25 = r9.changed(r3)
            if (r25 == 0) goto Lc5
            r25 = r21
            goto Lc7
        Lc5:
            r25 = r22
        Lc7:
            r1 = r1 | r25
        Lc9:
            r25 = r13 & 64
            r26 = 1572864(0x180000, float:2.204052E-39)
            if (r25 == 0) goto Ld4
            r1 = r1 | r26
            r5 = r42
            goto Le7
        Ld4:
            r27 = r15 & r26
            r5 = r42
            if (r27 != 0) goto Le7
            boolean r28 = r9.changed(r5)
            if (r28 == 0) goto Le3
            r28 = 1048576(0x100000, float:1.469368E-39)
            goto Le5
        Le3:
            r28 = 524288(0x80000, float:7.34684E-40)
        Le5:
            r1 = r1 | r28
        Le7:
            r6 = r13 & 128(0x80, float:1.8E-43)
            r29 = 12582912(0xc00000, float:1.7632415E-38)
            if (r6 == 0) goto Lf2
            r1 = r1 | r29
            r7 = r43
            goto L105
        Lf2:
            r29 = r15 & r29
            r7 = r43
            if (r29 != 0) goto L105
            boolean r30 = r9.changedInstance(r7)
            if (r30 == 0) goto L101
            r30 = 8388608(0x800000, float:1.1754944E-38)
            goto L103
        L101:
            r30 = 4194304(0x400000, float:5.877472E-39)
        L103:
            r1 = r1 | r30
        L105:
            r8 = r13 & 256(0x100, float:3.59E-43)
            r31 = 100663296(0x6000000, float:2.4074124E-35)
            if (r8 == 0) goto L110
            r1 = r1 | r31
            r0 = r44
            goto L123
        L110:
            r31 = r15 & r31
            r0 = r44
            if (r31 != 0) goto L123
            boolean r32 = r9.changedInstance(r0)
            if (r32 == 0) goto L11f
            r32 = 67108864(0x4000000, float:1.5046328E-36)
            goto L121
        L11f:
            r32 = 33554432(0x2000000, float:9.403955E-38)
        L121:
            r1 = r1 | r32
        L123:
            r0 = r13 & 512(0x200, float:7.17E-43)
            r32 = 805306368(0x30000000, float:4.656613E-10)
            if (r0 == 0) goto L12e
            r1 = r1 | r32
            r2 = r45
            goto L141
        L12e:
            r32 = r15 & r32
            r2 = r45
            if (r32 != 0) goto L141
            boolean r32 = r9.changedInstance(r2)
            if (r32 == 0) goto L13d
            r32 = 536870912(0x20000000, float:1.0842022E-19)
            goto L13f
        L13d:
            r32 = 268435456(0x10000000, float:2.524355E-29)
        L13f:
            r1 = r1 | r32
        L141:
            r32 = r14 & 6
            if (r32 != 0) goto L15b
            r2 = r13 & 1024(0x400, float:1.435E-42)
            if (r2 != 0) goto L154
            r2 = r46
            boolean r32 = r9.changed(r2)
            if (r32 == 0) goto L156
            r24 = 4
            goto L158
        L154:
            r2 = r46
        L156:
            r24 = 2
        L158:
            r24 = r14 | r24
            goto L15f
        L15b:
            r2 = r46
            r24 = r14
        L15f:
            r32 = r14 & 48
            if (r32 != 0) goto L179
            r2 = r13 & 2048(0x800, float:2.87E-42)
            if (r2 != 0) goto L172
            r2 = r47
            boolean r32 = r9.changed(r2)
            if (r32 == 0) goto L174
            r27 = 32
            goto L176
        L172:
            r2 = r47
        L174:
            r27 = 16
        L176:
            r24 = r24 | r27
            goto L17b
        L179:
            r2 = r47
        L17b:
            r2 = r24
            r7 = r13 & 4096(0x1000, float:5.74E-42)
            if (r7 == 0) goto L184
            r2 = r2 | 384(0x180, float:5.38E-43)
            goto L198
        L184:
            r3 = r14 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L198
            r3 = r48
            boolean r24 = r9.changed(r3)
            if (r24 == 0) goto L193
            r29 = 256(0x100, float:3.59E-43)
            goto L195
        L193:
            r29 = 128(0x80, float:1.8E-43)
        L195:
            r2 = r2 | r29
            goto L19a
        L198:
            r3 = r48
        L19a:
            r24 = r7
            r7 = r13 & 8192(0x2000, float:1.148E-41)
            if (r7 == 0) goto L1a3
            r2 = r2 | 3072(0xc00, float:4.305E-42)
            goto L1b5
        L1a3:
            r3 = r14 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L1b5
            r3 = r49
            boolean r27 = r9.changed(r3)
            if (r27 == 0) goto L1b0
            goto L1b2
        L1b0:
            r16 = r17
        L1b2:
            r2 = r2 | r16
            goto L1b7
        L1b5:
            r3 = r49
        L1b7:
            r3 = r14 & 24576(0x6000, float:3.4438E-41)
            if (r3 != 0) goto L1cf
            r3 = r13 & 16384(0x4000, float:2.2959E-41)
            if (r3 != 0) goto L1ca
            r3 = r50
            boolean r16 = r9.changed(r3)
            if (r16 == 0) goto L1cc
            r19 = r20
            goto L1cc
        L1ca:
            r3 = r50
        L1cc:
            r2 = r2 | r19
            goto L1d1
        L1cf:
            r3 = r50
        L1d1:
            r16 = 32768(0x8000, float:4.5918E-41)
            r16 = r13 & r16
            if (r16 == 0) goto L1db
            r2 = r2 | r23
            goto L1ef
        L1db:
            r17 = r14 & r23
            if (r17 != 0) goto L1ef
            r17 = r7
            r7 = r51
            boolean r19 = r9.changed(r7)
            if (r19 == 0) goto L1ea
            goto L1ec
        L1ea:
            r21 = r22
        L1ec:
            r2 = r2 | r21
            goto L1f3
        L1ef:
            r17 = r7
            r7 = r51
        L1f3:
            r19 = r13 & r22
            if (r19 == 0) goto L1fc
            r2 = r2 | r26
            r7 = r52
            goto L20f
        L1fc:
            r19 = r14 & r26
            r7 = r52
            if (r19 != 0) goto L20f
            boolean r19 = r9.changedInstance(r7)
            if (r19 == 0) goto L20b
            r19 = 1048576(0x100000, float:1.469368E-39)
            goto L20d
        L20b:
            r19 = 524288(0x80000, float:7.34684E-40)
        L20d:
            r2 = r2 | r19
        L20f:
            r19 = 306783379(0x12492493, float:6.34695E-28)
            r3 = r1 & r19
            r53 = r1
            r1 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 != r1) goto L245
            r1 = 599187(0x92493, float:8.3964E-40)
            r1 = r1 & r2
            r3 = 599186(0x92492, float:8.39638E-40)
            if (r1 != r3) goto L245
            boolean r1 = r9.getSkipping()
            if (r1 != 0) goto L22b
            goto L245
        L22b:
            r9.skipToGroupEnd()
            r6 = r41
            r8 = r43
            r10 = r44
            r11 = r45
            r12 = r46
            r16 = r47
            r17 = r48
            r29 = r49
            r30 = r50
            r32 = r51
            r7 = r5
            goto L3dd
        L245:
            r9.startDefaults()
            r1 = r15 & 1
            r3 = 6
            r7 = 1
            if (r1 == 0) goto L286
            boolean r1 = r9.getDefaultsInvalid()
            if (r1 == 0) goto L255
            goto L286
        L255:
            r9.skipToGroupEnd()
            r0 = r13 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L25e
            r2 = r2 & (-15)
        L25e:
            r0 = r13 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L264
            r2 = r2 & (-113(0xffffffffffffff8f, float:NaN))
        L264:
            r0 = r13 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L26c
            r0 = -57345(0xffffffffffff1fff, float:NaN)
            r2 = r2 & r0
        L26c:
            r0 = r41
            r3 = r44
            r4 = r45
            r6 = r46
            r7 = r47
            r8 = r48
            r29 = r49
            r30 = r50
            r32 = r51
            r33 = r53
            r1 = r5
            r5 = r2
            r2 = r43
            goto L340
        L286:
            if (r18 == 0) goto L28f
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            r18 = r1
            goto L291
        L28f:
            r18 = r41
        L291:
            if (r25 == 0) goto L296
            r19 = r7
            goto L298
        L296:
            r19 = r5
        L298:
            r20 = 0
            if (r6 == 0) goto L29f
            r21 = r20
            goto L2a1
        L29f:
            r21 = r43
        L2a1:
            if (r8 == 0) goto L2a6
            r22 = r20
            goto L2a8
        L2a6:
            r22 = r44
        L2a8:
            if (r0 == 0) goto L2ad
            r0 = r20
            goto L2af
        L2ad:
            r0 = r45
        L2af:
            r1 = r13 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L2be
            androidx.compose.material3.SearchBarDefaults r1 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r1 = r1.getInputFieldShape(r9, r3)
            r2 = r2 & (-15)
            r23 = r1
            goto L2c0
        L2be:
            r23 = r46
        L2c0:
            r25 = r2
            r1 = r13 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L2e8
            androidx.compose.material3.SearchBarDefaults r1 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            r8 = 384(0x180, float:5.38E-43)
            r26 = 3
            r5 = 0
            r27 = 0
            r2 = r53
            r33 = r2
            r2 = r5
            r4 = r27
            r6 = r9
            r35 = r24
            r24 = r17
            r17 = r35
            r7 = r8
            r8 = r26
            androidx.compose.material3.SearchBarColors r1 = r1.m2096colorsdgg9oW8(r2, r4, r6, r7, r8)
            r25 = r25 & (-113(0xffffffffffffff8f, float:NaN))
            goto L2f2
        L2e8:
            r33 = r53
            r35 = r24
            r24 = r17
            r17 = r35
            r1 = r47
        L2f2:
            if (r17 == 0) goto L2fb
            androidx.compose.material3.SearchBarDefaults r2 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            float r2 = r2.m2100getTonalElevationD9Ej5fM()
            goto L2fd
        L2fb:
            r2 = r48
        L2fd:
            if (r24 == 0) goto L306
            androidx.compose.material3.SearchBarDefaults r3 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            float r3 = r3.m2099getShadowElevationD9Ej5fM()
            goto L308
        L306:
            r3 = r49
        L308:
            r4 = r13 & 16384(0x4000, float:2.2959E-41)
            if (r4 == 0) goto L319
            androidx.compose.material3.SearchBarDefaults r4 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            r5 = 6
            androidx.compose.foundation.layout.WindowInsets r4 = r4.getWindowInsets(r9, r5)
            r6 = -57345(0xffffffffffff1fff, float:NaN)
            r6 = r25 & r6
            goto L31e
        L319:
            r5 = 6
            r4 = r50
            r6 = r25
        L31e:
            if (r16 == 0) goto L32c
            r7 = r1
            r8 = r2
            r29 = r3
            r30 = r4
            r5 = r6
            r1 = r19
            r32 = r20
            goto L337
        L32c:
            r32 = r51
            r7 = r1
            r8 = r2
            r29 = r3
            r30 = r4
            r5 = r6
            r1 = r19
        L337:
            r2 = r21
            r3 = r22
            r6 = r23
            r4 = r0
            r0 = r18
        L340:
            r9.endDefaults()
            boolean r16 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r16 == 0) goto L354
            java.lang.String r10 = "androidx.compose.material3.SearchBar (SearchBar.android.kt:745)"
            r11 = r33
            r12 = 1001512593(0x3bb1de91, float:0.0054281433)
            androidx.compose.runtime.ComposerKt.traceEventStart(r12, r11, r5, r10)
            goto L356
        L354:
            r11 = r33
        L356:
            androidx.compose.material3.SearchBar_androidKt$SearchBar$4 r10 = new androidx.compose.material3.SearchBar_androidKt$SearchBar$4
            r16 = r10
            r17 = r7
            r18 = r36
            r19 = r37
            r20 = r38
            r21 = r39
            r22 = r40
            r23 = r1
            r24 = r2
            r25 = r3
            r26 = r4
            r27 = r32
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r12 = 54
            r41 = r1
            r1 = -1158111311(0xffffffffbaf89fb1, float:-0.001896849)
            r42 = r2
            r2 = 1
            androidx.compose.runtime.internal.ComposableLambda r1 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r1, r2, r10, r9, r12)
            r16 = r1
            kotlin.jvm.functions.Function2 r16 = (kotlin.jvm.functions.Function2) r16
            r1 = 6
            int r2 = r11 >> 6
            r10 = r2 & 112(0x70, float:1.57E-43)
            r1 = r1 | r10
            r10 = r2 & 896(0x380, float:1.256E-42)
            r1 = r1 | r10
            r2 = r2 & 7168(0x1c00, float:1.0045E-41)
            r1 = r1 | r2
            int r2 = r5 << 12
            r10 = 57344(0xe000, float:8.0356E-41)
            r10 = r10 & r2
            r1 = r1 | r10
            r10 = 458752(0x70000, float:6.42848E-40)
            r10 = r10 & r2
            r1 = r1 | r10
            r10 = 3670016(0x380000, float:5.142788E-39)
            r10 = r10 & r2
            r1 = r1 | r10
            r10 = 29360128(0x1c00000, float:7.052966E-38)
            r10 = r10 & r2
            r1 = r1 | r10
            r10 = 234881024(0xe000000, float:1.5777218E-30)
            r2 = r2 & r10
            r1 = r1 | r2
            int r2 = r5 << 9
            r5 = 1879048192(0x70000000, float:1.5845633E29)
            r2 = r2 & r5
            r27 = r1 | r2
            r28 = 0
            r17 = r39
            r18 = r40
            r19 = r0
            r20 = r6
            r21 = r7
            r22 = r8
            r23 = r29
            r24 = r30
            r25 = r52
            r26 = r9
            m2106SearchBarY92LkZI(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L3d1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3d1:
            r10 = r3
            r11 = r4
            r12 = r6
            r16 = r7
            r17 = r8
            r7 = r41
            r8 = r42
            r6 = r0
        L3dd:
            androidx.compose.runtime.ScopeUpdateScope r9 = r9.endRestartGroup()
            if (r9 == 0) goto L414
            androidx.compose.material3.SearchBar_androidKt$SearchBar$5 r21 = new androidx.compose.material3.SearchBar_androidKt$SearchBar$5
            r0 = r21
            r1 = r36
            r2 = r37
            r3 = r38
            r4 = r39
            r5 = r40
            r34 = r9
            r9 = r10
            r10 = r11
            r11 = r12
            r12 = r16
            r13 = r17
            r14 = r29
            r15 = r30
            r16 = r32
            r17 = r52
            r18 = r54
            r19 = r55
            r20 = r56
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r0 = r21
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r34
            r1.updateScope(r0)
        L414:
            return
    }

    /* renamed from: SearchBar-Y92LkZI  reason: not valid java name */
    public static final void m2106SearchBarY92LkZI(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r34, boolean r35, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r36, androidx.compose.ui.Modifier r37, androidx.compose.ui.graphics.Shape r38, androidx.compose.material3.SearchBarColors r39, float r40, float r41, androidx.compose.foundation.layout.WindowInsets r42, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r43, androidx.compose.runtime.Composer r44, int r45, int r46) {
            r7 = r35
            r11 = r45
            r12 = r46
            r0 = 1444649673(0x561b9ac9, float:4.2772275E13)
            r1 = r44
            androidx.compose.runtime.Composer r8 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(SearchBar)P(3,2,5,4,7!1,8:c#ui.unit.Dp,6:c#ui.unit.Dp,9)171@8255L15,172@8320L8,175@8501L12,178@8596L64,179@8689L43,180@8758L51,181@8837L51,183@8919L638,183@8894L663,199@9582L27,200@9656L1062,200@9614L1104,226@10724L458:SearchBar.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r8, r1)
            r1 = r12 & 1
            if (r1 == 0) goto L1d
            r1 = r11 | 6
            r9 = r34
            goto L2f
        L1d:
            r1 = r11 & 6
            r9 = r34
            if (r1 != 0) goto L2e
            boolean r1 = r8.changedInstance(r9)
            if (r1 == 0) goto L2b
            r1 = 4
            goto L2c
        L2b:
            r1 = 2
        L2c:
            r1 = r1 | r11
            goto L2f
        L2e:
            r1 = r11
        L2f:
            r3 = r12 & 2
            if (r3 == 0) goto L36
            r1 = r1 | 48
            goto L46
        L36:
            r3 = r11 & 48
            if (r3 != 0) goto L46
            boolean r3 = r8.changed(r7)
            if (r3 == 0) goto L43
            r3 = 32
            goto L45
        L43:
            r3 = 16
        L45:
            r1 = r1 | r3
        L46:
            r3 = r12 & 4
            if (r3 == 0) goto L4f
            r1 = r1 | 384(0x180, float:5.38E-43)
            r6 = r36
            goto L61
        L4f:
            r3 = r11 & 384(0x180, float:5.38E-43)
            r6 = r36
            if (r3 != 0) goto L61
            boolean r3 = r8.changedInstance(r6)
            if (r3 == 0) goto L5e
            r3 = 256(0x100, float:3.59E-43)
            goto L60
        L5e:
            r3 = 128(0x80, float:1.8E-43)
        L60:
            r1 = r1 | r3
        L61:
            r3 = r12 & 8
            if (r3 == 0) goto L68
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            goto L7b
        L68:
            r5 = r11 & 3072(0xc00, float:4.305E-42)
            if (r5 != 0) goto L7b
            r5 = r37
            boolean r13 = r8.changed(r5)
            if (r13 == 0) goto L77
            r13 = 2048(0x800, float:2.87E-42)
            goto L79
        L77:
            r13 = 1024(0x400, float:1.435E-42)
        L79:
            r1 = r1 | r13
            goto L7d
        L7b:
            r5 = r37
        L7d:
            r13 = r11 & 24576(0x6000, float:3.4438E-41)
            if (r13 != 0) goto L96
            r13 = r12 & 16
            if (r13 != 0) goto L90
            r13 = r38
            boolean r14 = r8.changed(r13)
            if (r14 == 0) goto L92
            r14 = 16384(0x4000, float:2.2959E-41)
            goto L94
        L90:
            r13 = r38
        L92:
            r14 = 8192(0x2000, float:1.148E-41)
        L94:
            r1 = r1 | r14
            goto L98
        L96:
            r13 = r38
        L98:
            r14 = 196608(0x30000, float:2.75506E-40)
            r14 = r14 & r11
            if (r14 != 0) goto Lb2
            r14 = r12 & 32
            if (r14 != 0) goto Lac
            r14 = r39
            boolean r15 = r8.changed(r14)
            if (r15 == 0) goto Lae
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb0
        Lac:
            r14 = r39
        Lae:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb0:
            r1 = r1 | r15
            goto Lb4
        Lb2:
            r14 = r39
        Lb4:
            r21 = r12 & 64
            r15 = 1572864(0x180000, float:2.204052E-39)
            if (r21 == 0) goto Lbc
            r1 = r1 | r15
            goto Lcf
        Lbc:
            r15 = r15 & r11
            if (r15 != 0) goto Lcf
            r15 = r40
            boolean r16 = r8.changed(r15)
            if (r16 == 0) goto Lca
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Lcc
        Lca:
            r16 = 524288(0x80000, float:7.34684E-40)
        Lcc:
            r1 = r1 | r16
            goto Ld1
        Lcf:
            r15 = r40
        Ld1:
            r10 = r12 & 128(0x80, float:1.8E-43)
            r16 = 12582912(0xc00000, float:1.7632415E-38)
            if (r10 == 0) goto Ldc
            r1 = r1 | r16
            r4 = r41
            goto Lef
        Ldc:
            r16 = r11 & r16
            r4 = r41
            if (r16 != 0) goto Lef
            boolean r16 = r8.changed(r4)
            if (r16 == 0) goto Leb
            r16 = 8388608(0x800000, float:1.1754944E-38)
            goto Led
        Leb:
            r16 = 4194304(0x400000, float:5.877472E-39)
        Led:
            r1 = r1 | r16
        Lef:
            r16 = 100663296(0x6000000, float:2.4074124E-35)
            r16 = r11 & r16
            if (r16 != 0) goto L10b
            r2 = r12 & 256(0x100, float:3.59E-43)
            if (r2 != 0) goto L104
            r2 = r42
            boolean r16 = r8.changed(r2)
            if (r16 == 0) goto L106
            r16 = 67108864(0x4000000, float:1.5046328E-36)
            goto L108
        L104:
            r2 = r42
        L106:
            r16 = 33554432(0x2000000, float:9.403955E-38)
        L108:
            r1 = r1 | r16
            goto L10d
        L10b:
            r2 = r42
        L10d:
            r0 = r12 & 512(0x200, float:7.17E-43)
            r16 = 805306368(0x30000000, float:4.656613E-10)
            if (r0 == 0) goto L116
            r1 = r1 | r16
            goto L12a
        L116:
            r0 = r11 & r16
            if (r0 != 0) goto L12a
            r0 = r43
            boolean r16 = r8.changedInstance(r0)
            if (r16 == 0) goto L125
            r16 = 536870912(0x20000000, float:1.0842022E-19)
            goto L127
        L125:
            r16 = 268435456(0x10000000, float:2.524355E-29)
        L127:
            r1 = r1 | r16
            goto L12c
        L12a:
            r0 = r43
        L12c:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r0 = r1 & r16
            r2 = 306783378(0x12492492, float:6.3469493E-28)
            if (r0 != r2) goto L149
            boolean r0 = r8.getSkipping()
            if (r0 != 0) goto L13d
            goto L149
        L13d:
            r8.skipToGroupEnd()
            r9 = r42
            r32 = r4
            r4 = r5
            r5 = r13
            r6 = r14
            goto L39b
        L149:
            r8.startDefaults()
            r0 = r11 & 1
            r2 = -234881025(0xfffffffff1ffffff, float:-2.535301E30)
            r25 = -458753(0xfffffffffff8ffff, float:NaN)
            r16 = -57345(0xffffffffffff1fff, float:NaN)
            if (r0 == 0) goto L182
            boolean r0 = r8.getDefaultsInvalid()
            if (r0 == 0) goto L160
            goto L182
        L160:
            r8.skipToGroupEnd()
            r0 = r12 & 16
            if (r0 == 0) goto L169
            r1 = r1 & r16
        L169:
            r0 = r12 & 32
            if (r0 == 0) goto L16f
            r1 = r1 & r25
        L16f:
            r0 = r12 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L174
            r1 = r1 & r2
        L174:
            r33 = r42
            r32 = r4
            r10 = r5
            r29 = r13
            r30 = r14
            r31 = r15
            r15 = r1
            goto L1e4
        L182:
            if (r3 == 0) goto L189
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r5 = r0
        L189:
            r0 = r12 & 16
            r3 = 6
            if (r0 == 0) goto L197
            androidx.compose.material3.SearchBarDefaults r0 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r0 = r0.getInputFieldShape(r8, r3)
            r1 = r1 & r16
            goto L198
        L197:
            r0 = r13
        L198:
            r13 = r12 & 32
            if (r13 == 0) goto L1b3
            androidx.compose.material3.SearchBarDefaults r13 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            r19 = 384(0x180, float:5.38E-43)
            r20 = 3
            r16 = 0
            r26 = 0
            r14 = r16
            r16 = r26
            r18 = r8
            androidx.compose.material3.SearchBarColors r13 = r13.m2096colorsdgg9oW8(r14, r16, r18, r19, r20)
            r1 = r1 & r25
            goto L1b4
        L1b3:
            r13 = r14
        L1b4:
            if (r21 == 0) goto L1bd
            androidx.compose.material3.SearchBarDefaults r14 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            float r14 = r14.m2100getTonalElevationD9Ej5fM()
            goto L1bf
        L1bd:
            r14 = r40
        L1bf:
            if (r10 == 0) goto L1c7
            androidx.compose.material3.SearchBarDefaults r4 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            float r4 = r4.m2099getShadowElevationD9Ej5fM()
        L1c7:
            r10 = r12 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L1d8
            androidx.compose.material3.SearchBarDefaults r10 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            androidx.compose.foundation.layout.WindowInsets r3 = r10.getWindowInsets(r8, r3)
            r1 = r1 & r2
            r29 = r0
            r15 = r1
            r33 = r3
            goto L1dd
        L1d8:
            r33 = r42
            r29 = r0
            r15 = r1
        L1dd:
            r32 = r4
            r10 = r5
            r30 = r13
            r31 = r14
        L1e4:
            r8.endDefaults()
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L1f6
            r0 = -1
            java.lang.String r1 = "androidx.compose.material3.SearchBar (SearchBar.android.kt:177)"
            r2 = 1444649673(0x561b9ac9, float:4.2772275E13)
            androidx.compose.runtime.ComposerKt.traceEventStart(r2, r15, r0, r1)
        L1f6:
            r0 = 626005896(0x25501788, float:1.8049097E-16)
            java.lang.String r13 = "CC(remember):SearchBar.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r13)
            java.lang.Object r0 = r8.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            r2 = 0
            if (r0 != r1) goto L21a
            r0 = 0
            if (r7 == 0) goto L211
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L212
        L211:
            r1 = r0
        L212:
            r3 = 2
            androidx.compose.animation.core.Animatable r0 = androidx.compose.animation.core.AnimatableKt.Animatable$default(r1, r0, r3, r2)
            r8.updateRememberedValue(r0)
        L21a:
            r14 = r0
            androidx.compose.animation.core.Animatable r14 = (androidx.compose.animation.core.Animatable) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r0 = 626008851(0x25502313, float:1.8053008E-16)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r13)
            java.lang.Object r0 = r8.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L23b
            r0 = 2143289344(0x7fc00000, float:NaN)
            androidx.compose.runtime.MutableFloatState r0 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r0)
            r8.updateRememberedValue(r0)
        L23b:
            r21 = r0
            androidx.compose.runtime.MutableFloatState r21 = (androidx.compose.runtime.MutableFloatState) r21
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r0 = 626011067(0x25502bbb, float:1.805594E-16)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r13)
            java.lang.Object r0 = r8.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L25c
            r1 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r2, r1, r2)
            r8.updateRememberedValue(r0)
        L25c:
            r24 = r0
            androidx.compose.runtime.MutableState r24 = (androidx.compose.runtime.MutableState) r24
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r0 = 626013595(0x2550359b, float:1.8059286E-16)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r13)
            java.lang.Object r0 = r8.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r0 != r1) goto L27d
            r1 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r2, r2, r1, r2)
            r8.updateRememberedValue(r0)
        L27d:
            r23 = r0
            androidx.compose.runtime.MutableState r23 = (androidx.compose.runtime.MutableState) r23
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r35)
            r0 = 626016806(0x25504226, float:1.8063536E-16)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r0, r13)
            boolean r0 = r8.changedInstance(r14)
            r1 = r15 & 112(0x70, float:1.57E-43)
            r4 = 0
            r16 = 1
            r2 = 32
            if (r1 != r2) goto L29e
            r1 = r16
            goto L29f
        L29e:
            r1 = r4
        L29f:
            r0 = r0 | r1
            java.lang.Object r1 = r8.rememberedValue()
            if (r0 != 0) goto L2b1
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L2af
            goto L2b1
        L2af:
            r9 = r5
            goto L2cd
        L2b1:
            androidx.compose.material3.SearchBar_androidKt$SearchBar$1$1 r17 = new androidx.compose.material3.SearchBar_androidKt$SearchBar$1$1
            r18 = 0
            r0 = r17
            r1 = r14
            r2 = r35
            r3 = r21
            r4 = r24
            r9 = r5
            r5 = r23
            r6 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r1 = r17
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r8.updateRememberedValue(r1)
        L2cd:
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            int r0 = r15 >> 3
            r0 = r0 & 14
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r9, r1, r8, r0)
            r1 = 626037411(0x255092a3, float:1.8090807E-16)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r1, r13)
            java.lang.Object r1 = r8.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r1 != r2) goto L2f3
            androidx.compose.foundation.MutatorMutex r1 = new androidx.compose.foundation.MutatorMutex
            r1.<init>()
            r8.updateRememberedValue(r1)
        L2f3:
            androidx.compose.foundation.MutatorMutex r1 = (androidx.compose.foundation.MutatorMutex) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r2 = 626040814(0x25509fee, float:1.809531E-16)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r8, r2, r13)
            boolean r2 = r8.changedInstance(r14)
            r3 = r15 & 896(0x380, float:1.256E-42)
            r4 = 256(0x100, float:3.59E-43)
            if (r3 != r4) goto L30b
            r4 = r16
            goto L30c
        L30b:
            r4 = 0
        L30c:
            r2 = r2 | r4
            java.lang.Object r3 = r8.rememberedValue()
            if (r2 != 0) goto L320
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L31c
            goto L320
        L31c:
            r2 = r3
            r3 = r14
            r1 = r15
            goto L33a
        L320:
            androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1 r2 = new androidx.compose.material3.SearchBar_androidKt$SearchBar$2$1
            r20 = 0
            r13 = r2
            r3 = r14
            r14 = r1
            r1 = r15
            r15 = r21
            r16 = r3
            r17 = r36
            r18 = r24
            r19 = r23
            r13.<init>(r14, r15, r16, r17, r18, r19, r20)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r8.updateRememberedValue(r2)
        L33a:
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r8)
            r4 = 0
            androidx.activity.compose.PredictiveBackHandlerKt.PredictiveBackHandler(r7, r2, r8, r0, r4)
            int r0 = androidx.compose.animation.core.Animatable.$stable
            r0 = r0 | 3504(0xdb0, float:4.91E-42)
            int r2 = r1 << 3
            r4 = 57344(0xe000, float:8.0356E-41)
            r2 = r2 & r4
            r0 = r0 | r2
            int r2 = r1 << 15
            r4 = 458752(0x70000, float:6.42848E-40)
            r2 = r2 & r4
            r0 = r0 | r2
            int r2 = r1 << 6
            r4 = 3670016(0x380000, float:5.142788E-39)
            r4 = r4 & r2
            r0 = r0 | r4
            r4 = 29360128(0x1c00000, float:7.052966E-38)
            r4 = r4 & r2
            r0 = r0 | r4
            r4 = 234881024(0xe000000, float:1.5777218E-30)
            r4 = r4 & r2
            r0 = r0 | r4
            r4 = 1879048192(0x70000000, float:1.5845633E29)
            r2 = r2 & r4
            r26 = r0 | r2
            int r0 = r1 >> 24
            r27 = r0 & 126(0x7e, float:1.77E-43)
            r28 = 0
            r13 = r3
            r14 = r21
            r15 = r24
            r16 = r23
            r17 = r10
            r18 = r34
            r19 = r29
            r20 = r30
            r21 = r31
            r22 = r32
            r23 = r33
            r24 = r43
            r25 = r8
            m2107SearchBarImplj1jLAyQ(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L392
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L392:
            r4 = r10
            r5 = r29
            r6 = r30
            r15 = r31
            r9 = r33
        L39b:
            androidx.compose.runtime.ScopeUpdateScope r13 = r8.endRestartGroup()
            if (r13 == 0) goto L3bb
            androidx.compose.material3.SearchBar_androidKt$SearchBar$3 r14 = new androidx.compose.material3.SearchBar_androidKt$SearchBar$3
            r0 = r14
            r1 = r34
            r2 = r35
            r3 = r36
            r7 = r15
            r8 = r32
            r10 = r43
            r11 = r45
            r12 = r46
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.jvm.functions.Function2 r14 = (kotlin.jvm.functions.Function2) r14
            r13.updateScope(r14)
        L3bb:
            return
    }

    /* renamed from: SearchBarImpl-j1jLAyQ  reason: not valid java name */
    public static final void m2107SearchBarImplj1jLAyQ(androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r29, androidx.compose.runtime.MutableFloatState r30, androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> r31, androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> r32, androidx.compose.ui.Modifier r33, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r34, androidx.compose.ui.graphics.Shape r35, androidx.compose.material3.SearchBarColors r36, float r37, float r38, androidx.compose.foundation.layout.WindowInsets r39, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r40, androidx.compose.runtime.Composer r41, int r42, int r43, int r44) {
            r11 = r29
            r12 = r40
            r13 = r42
            r15 = r44
            r0 = -440333505(0xffffffffe5c10b3f, float:-1.1395302E23)
            r1 = r41
            androidx.compose.runtime.Composer r14 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(SearchBarImpl)P(!1,4,5,3,7,6,9!1,10:c#ui.unit.Dp,8:c#ui.unit.Dp,11)861@38824L15,862@38889L8,865@39070L12,868@39168L7,870@39228L15,871@39295L15,872@39341L101,876@39475L666,892@40180L333,903@40538L99,916@40970L362:SearchBar.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r1)
            r1 = r15 & 1
            if (r1 == 0) goto L1d
            r1 = r13 | 6
            goto L36
        L1d:
            r1 = r13 & 6
            if (r1 != 0) goto L35
            r1 = r13 & 8
            if (r1 != 0) goto L2a
            boolean r1 = r14.changed(r11)
            goto L2e
        L2a:
            boolean r1 = r14.changedInstance(r11)
        L2e:
            if (r1 == 0) goto L32
            r1 = 4
            goto L33
        L32:
            r1 = 2
        L33:
            r1 = r1 | r13
            goto L36
        L35:
            r1 = r13
        L36:
            r4 = r15 & 2
            if (r4 == 0) goto L3f
            r1 = r1 | 48
            r10 = r30
            goto L51
        L3f:
            r4 = r13 & 48
            r10 = r30
            if (r4 != 0) goto L51
            boolean r4 = r14.changed(r10)
            if (r4 == 0) goto L4e
            r4 = 32
            goto L50
        L4e:
            r4 = 16
        L50:
            r1 = r1 | r4
        L51:
            r4 = r15 & 4
            if (r4 == 0) goto L5a
            r1 = r1 | 384(0x180, float:5.38E-43)
            r9 = r31
            goto L6c
        L5a:
            r4 = r13 & 384(0x180, float:5.38E-43)
            r9 = r31
            if (r4 != 0) goto L6c
            boolean r4 = r14.changed(r9)
            if (r4 == 0) goto L69
            r4 = 256(0x100, float:3.59E-43)
            goto L6b
        L69:
            r4 = 128(0x80, float:1.8E-43)
        L6b:
            r1 = r1 | r4
        L6c:
            r4 = r15 & 8
            if (r4 == 0) goto L75
            r1 = r1 | 3072(0xc00, float:4.305E-42)
            r8 = r32
            goto L87
        L75:
            r4 = r13 & 3072(0xc00, float:4.305E-42)
            r8 = r32
            if (r4 != 0) goto L87
            boolean r4 = r14.changed(r8)
            if (r4 == 0) goto L84
            r4 = 2048(0x800, float:2.87E-42)
            goto L86
        L84:
            r4 = 1024(0x400, float:1.435E-42)
        L86:
            r1 = r1 | r4
        L87:
            r4 = r15 & 16
            if (r4 == 0) goto L8e
            r1 = r1 | 24576(0x6000, float:3.4438E-41)
            goto La2
        L8e:
            r7 = r13 & 24576(0x6000, float:3.4438E-41)
            if (r7 != 0) goto La2
            r7 = r33
            boolean r16 = r14.changed(r7)
            if (r16 == 0) goto L9d
            r16 = 16384(0x4000, float:2.2959E-41)
            goto L9f
        L9d:
            r16 = 8192(0x2000, float:1.148E-41)
        L9f:
            r1 = r1 | r16
            goto La4
        La2:
            r7 = r33
        La4:
            r16 = r15 & 32
            r17 = 196608(0x30000, float:2.75506E-40)
            if (r16 == 0) goto Laf
            r1 = r1 | r17
            r0 = r34
            goto Lc2
        Laf:
            r16 = r13 & r17
            r0 = r34
            if (r16 != 0) goto Lc2
            boolean r17 = r14.changedInstance(r0)
            if (r17 == 0) goto Lbe
            r17 = 131072(0x20000, float:1.83671E-40)
            goto Lc0
        Lbe:
            r17 = 65536(0x10000, float:9.1835E-41)
        Lc0:
            r1 = r1 | r17
        Lc2:
            r17 = 1572864(0x180000, float:2.204052E-39)
            r18 = r13 & r17
            if (r18 != 0) goto Ldc
            r18 = r15 & 64
            r2 = r35
            if (r18 != 0) goto Ld7
            boolean r18 = r14.changed(r2)
            if (r18 == 0) goto Ld7
            r18 = 1048576(0x100000, float:1.469368E-39)
            goto Ld9
        Ld7:
            r18 = 524288(0x80000, float:7.34684E-40)
        Ld9:
            r1 = r1 | r18
            goto Lde
        Ldc:
            r2 = r35
        Lde:
            r18 = 12582912(0xc00000, float:1.7632415E-38)
            r19 = r13 & r18
            if (r19 != 0) goto Lfa
            r3 = r15 & 128(0x80, float:1.8E-43)
            if (r3 != 0) goto Lf3
            r3 = r36
            boolean r20 = r14.changed(r3)
            if (r20 == 0) goto Lf5
            r20 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf7
        Lf3:
            r3 = r36
        Lf5:
            r20 = 4194304(0x400000, float:5.877472E-39)
        Lf7:
            r1 = r1 | r20
            goto Lfc
        Lfa:
            r3 = r36
        Lfc:
            r8 = r15 & 256(0x100, float:3.59E-43)
            r21 = 100663296(0x6000000, float:2.4074124E-35)
            if (r8 == 0) goto L105
            r1 = r1 | r21
            goto L11b
        L105:
            r21 = r13 & r21
            if (r21 != 0) goto L11b
            r21 = r8
            r8 = r37
            boolean r22 = r14.changed(r8)
            if (r22 == 0) goto L116
            r22 = 67108864(0x4000000, float:1.5046328E-36)
            goto L118
        L116:
            r22 = 33554432(0x2000000, float:9.403955E-38)
        L118:
            r1 = r1 | r22
            goto L11f
        L11b:
            r21 = r8
            r8 = r37
        L11f:
            r8 = r15 & 512(0x200, float:7.17E-43)
            r22 = 805306368(0x30000000, float:4.656613E-10)
            if (r8 == 0) goto L128
            r1 = r1 | r22
            goto L13e
        L128:
            r22 = r13 & r22
            if (r22 != 0) goto L13e
            r22 = r8
            r8 = r38
            boolean r23 = r14.changed(r8)
            if (r23 == 0) goto L139
            r23 = 536870912(0x20000000, float:1.0842022E-19)
            goto L13b
        L139:
            r23 = 268435456(0x10000000, float:2.524355E-29)
        L13b:
            r1 = r1 | r23
            goto L142
        L13e:
            r22 = r8
            r8 = r38
        L142:
            r23 = r43 & 6
            if (r23 != 0) goto L15c
            r5 = r15 & 1024(0x400, float:1.435E-42)
            if (r5 != 0) goto L155
            r5 = r39
            boolean r24 = r14.changed(r5)
            if (r24 == 0) goto L157
            r19 = 4
            goto L159
        L155:
            r5 = r39
        L157:
            r19 = 2
        L159:
            r19 = r43 | r19
            goto L160
        L15c:
            r5 = r39
            r19 = r43
        L160:
            r6 = r15 & 2048(0x800, float:2.87E-42)
            if (r6 == 0) goto L167
            r19 = r19 | 48
            goto L178
        L167:
            r6 = r43 & 48
            if (r6 != 0) goto L178
            boolean r6 = r14.changedInstance(r12)
            if (r6 == 0) goto L174
            r23 = 32
            goto L176
        L174:
            r23 = 16
        L176:
            r19 = r19 | r23
        L178:
            r6 = 306783379(0x12492493, float:6.34695E-28)
            r6 = r6 & r1
            r0 = 306783378(0x12492492, float:6.3469493E-28)
            if (r6 != r0) goto L19b
            r0 = r19 & 19
            r6 = 18
            if (r0 != r6) goto L19b
            boolean r0 = r14.getSkipping()
            if (r0 != 0) goto L18e
            goto L19b
        L18e:
            r14.skipToGroupEnd()
            r9 = r37
            r20 = r5
            r5 = r7
            r10 = r8
            r7 = r2
            r8 = r3
            goto L3c8
        L19b:
            r14.startDefaults()
            r0 = r13 & 1
            r6 = 6
            if (r0 == 0) goto L1d2
            boolean r0 = r14.getDefaultsInvalid()
            if (r0 == 0) goto L1aa
            goto L1d2
        L1aa:
            r14.skipToGroupEnd()
            r0 = r15 & 64
            if (r0 == 0) goto L1b5
            r0 = -3670017(0xffffffffffc7ffff, float:NaN)
            r1 = r1 & r0
        L1b5:
            r0 = r15 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L1bd
            r0 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r1 = r1 & r0
        L1bd:
            r0 = r15 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L1c3
            r19 = r19 & (-15)
        L1c3:
            r20 = r5
            r4 = r8
            r0 = 1048576(0x100000, float:1.469368E-39)
            r5 = r37
            r8 = r2
            r2 = r19
            r19 = r7
            r7 = r3
            goto L257
        L1d2:
            if (r4 == 0) goto L1d9
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L1da
        L1d9:
            r0 = r7
        L1da:
            r4 = r15 & 64
            if (r4 == 0) goto L1e8
            androidx.compose.material3.SearchBarDefaults r2 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r2 = r2.getInputFieldShape(r14, r6)
            r4 = -3670017(0xffffffffffc7ffff, float:NaN)
            r1 = r1 & r4
        L1e8:
            r24 = r1
            r23 = r2
            r1 = r15 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L211
            androidx.compose.material3.SearchBarDefaults r1 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            r7 = 384(0x180, float:5.38E-43)
            r25 = 3
            r2 = 0
            r26 = 0
            r4 = r26
            r6 = r14
            r33 = r0
            r20 = r21
            r21 = r22
            r0 = 1048576(0x100000, float:1.469368E-39)
            r8 = r25
            androidx.compose.material3.SearchBarColors r1 = r1.m2096colorsdgg9oW8(r2, r4, r6, r7, r8)
            r2 = -29360129(0xfffffffffe3fffff, float:-6.380294E37)
            r2 = r24 & r2
            goto L21c
        L211:
            r33 = r0
            r20 = r21
            r21 = r22
            r0 = 1048576(0x100000, float:1.469368E-39)
            r1 = r3
            r2 = r24
        L21c:
            if (r20 == 0) goto L225
            androidx.compose.material3.SearchBarDefaults r3 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            float r3 = r3.m2100getTonalElevationD9Ej5fM()
            goto L227
        L225:
            r3 = r37
        L227:
            if (r21 == 0) goto L230
            androidx.compose.material3.SearchBarDefaults r4 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            float r4 = r4.m2099getShadowElevationD9Ej5fM()
            goto L232
        L230:
            r4 = r38
        L232:
            r5 = r15 & 1024(0x400, float:1.435E-42)
            if (r5 == 0) goto L24b
            androidx.compose.material3.SearchBarDefaults r5 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            r6 = 6
            androidx.compose.foundation.layout.WindowInsets r5 = r5.getWindowInsets(r14, r6)
            r19 = r19 & (-15)
            r7 = r1
            r1 = r2
            r20 = r5
            r2 = r19
            r8 = r23
            r19 = r33
            r5 = r3
            goto L257
        L24b:
            r6 = 6
            r20 = r39
            r7 = r1
            r1 = r2
            r5 = r3
            r2 = r19
            r8 = r23
            r19 = r33
        L257:
            r14.endDefaults()
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L268
            java.lang.String r3 = "androidx.compose.material3.SearchBarImpl (SearchBar.android.kt:867)"
            r0 = -440333505(0xffffffffe5c10b3f, float:-1.1395302E23)
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L268:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r3 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r6 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r3, r6)
            java.lang.Object r0 = r14.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.ui.unit.Density r0 = (androidx.compose.ui.unit.Density) r0
            androidx.compose.material3.SearchBarDefaults r3 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            r6 = 6
            androidx.compose.ui.graphics.Shape r3 = r3.getInputFieldShape(r14, r6)
            androidx.compose.material3.SearchBarDefaults r9 = androidx.compose.material3.SearchBarDefaults.INSTANCE
            androidx.compose.ui.graphics.Shape r6 = r9.getFullScreenShape(r14, r6)
            r9 = -1567245043(0xffffffffa295bd0d, float:-4.0586696E-18)
            r33 = r6
            java.lang.String r6 = "CC(remember):SearchBar.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r9, r6)
            java.lang.Object r9 = r14.rememberedValue()
            androidx.compose.runtime.Composer$Companion r16 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r16.getEmpty()
            if (r9 != r10) goto L2b4
            androidx.compose.runtime.SnapshotMutationPolicy r9 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
            androidx.compose.material3.SearchBar_androidKt$SearchBarImpl$useFullScreenShape$2$1 r10 = new androidx.compose.material3.SearchBar_androidKt$SearchBarImpl$useFullScreenShape$2$1
            r10.<init>(r11)
            kotlin.jvm.functions.Function0 r10 = (kotlin.jvm.functions.Function0) r10
            androidx.compose.runtime.State r9 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r9, r10)
            r14.updateRememberedValue(r9)
        L2b4:
            androidx.compose.runtime.State r9 = (androidx.compose.runtime.State) r9
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            boolean r10 = SearchBarImpl_j1jLAyQ$lambda$9(r9)
            r13 = -1567240190(0xffffffffa295d002, float:-4.0606768E-18)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r13, r6)
            boolean r10 = r14.changed(r10)
            r13 = 3670016(0x380000, float:5.142788E-39)
            r13 = r13 & r1
            r13 = r13 ^ r17
            r15 = 1048576(0x100000, float:1.469368E-39)
            if (r13 <= r15) goto L2d6
            boolean r13 = r14.changed(r8)
            if (r13 != 0) goto L2da
        L2d6:
            r13 = r1 & r17
            if (r13 != r15) goto L2dc
        L2da:
            r13 = 1
            goto L2dd
        L2dc:
            r13 = 0
        L2dd:
            r10 = r10 | r13
            java.lang.Object r13 = r14.rememberedValue()
            if (r10 != 0) goto L2ec
            androidx.compose.runtime.Composer$Companion r10 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r10 = r10.getEmpty()
            if (r13 != r10) goto L310
        L2ec:
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r3)
            if (r3 == 0) goto L302
            androidx.compose.foundation.shape.GenericShape r3 = new androidx.compose.foundation.shape.GenericShape
            androidx.compose.material3.SearchBar_androidKt$SearchBarImpl$animatedShape$1$1 r9 = new androidx.compose.material3.SearchBar_androidKt$SearchBarImpl$animatedShape$1$1
            r9.<init>(r0, r11)
            kotlin.jvm.functions.Function3 r9 = (kotlin.jvm.functions.Function3) r9
            r3.<init>(r9)
            r0 = r3
            androidx.compose.ui.graphics.Shape r0 = (androidx.compose.ui.graphics.Shape) r0
            goto L30c
        L302:
            boolean r0 = SearchBarImpl_j1jLAyQ$lambda$9(r9)
            if (r0 == 0) goto L30b
            r0 = r33
            goto L30c
        L30b:
            r0 = r8
        L30c:
            r14.updateRememberedValue(r0)
            r13 = r0
        L310:
            androidx.compose.ui.graphics.Shape r13 = (androidx.compose.ui.graphics.Shape) r13
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            androidx.compose.material3.SearchBar_androidKt$SearchBarImpl$surface$1 r0 = new androidx.compose.material3.SearchBar_androidKt$SearchBarImpl$surface$1
            r0.<init>(r13, r7, r5, r4)
            r3 = 54
            r9 = -170534294(0xfffffffff5d5da6a, float:-5.4218222E32)
            r10 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r9, r10, r0, r14, r3)
            r9 = r0
            kotlin.jvm.functions.Function2 r9 = (kotlin.jvm.functions.Function2) r9
            r0 = -1567206741(0xffffffffa29652ab, float:-4.074511E-18)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r0, r6)
            java.lang.Object r0 = r14.rememberedValue()
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r0 != r3) goto L34b
            androidx.compose.runtime.SnapshotMutationPolicy r0 = androidx.compose.runtime.SnapshotStateKt.structuralEqualityPolicy()
            androidx.compose.material3.SearchBar_androidKt$SearchBarImpl$showContent$2$1 r3 = new androidx.compose.material3.SearchBar_androidKt$SearchBarImpl$showContent$2$1
            r3.<init>(r11)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            androidx.compose.runtime.State r0 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r0, r3)
            r14.updateRememberedValue(r0)
        L34b:
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r14)
            r3 = -1567201454(0xffffffffa2966752, float:-4.0766976E-18)
            r14.startReplaceGroup(r3)
            java.lang.String r3 = "908@40729L215"
            androidx.compose.runtime.ComposerKt.sourceInformation(r14, r3)
            boolean r0 = SearchBarImpl_j1jLAyQ$lambda$12(r0)
            if (r0 == 0) goto L373
            androidx.compose.material3.SearchBar_androidKt$SearchBarImpl$wrappedContent$1 r0 = new androidx.compose.material3.SearchBar_androidKt$SearchBarImpl$wrappedContent$1
            r0.<init>(r11, r7, r12)
            r3 = 54
            r6 = 147843820(0x8cfeaec, float:1.2513589E-33)
            r10 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r6, r10, r0, r14, r3)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            goto L374
        L373:
            r0 = 0
        L374:
            r10 = r0
            r14.endReplaceGroup()
            int r0 = androidx.compose.animation.core.Animatable.$stable
            r0 = r0 | r18
            r3 = r1 & 14
            r0 = r0 | r3
            r3 = r1 & 112(0x70, float:1.57E-43)
            r0 = r0 | r3
            r3 = r1 & 896(0x380, float:1.256E-42)
            r0 = r0 | r3
            r3 = r1 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r3
            r3 = 57344(0xe000, float:8.0356E-41)
            r3 = r3 & r1
            r0 = r0 | r3
            int r2 = r2 << 15
            r3 = 458752(0x70000, float:6.42848E-40)
            r2 = r2 & r3
            r0 = r0 | r2
            int r1 = r1 << 3
            r2 = 3670016(0x380000, float:5.142788E-39)
            r1 = r1 & r2
            r13 = r0 | r1
            r0 = r29
            r1 = r30
            r2 = r31
            r3 = r32
            r15 = r4
            r4 = r19
            r16 = r5
            r5 = r20
            r6 = r34
            r17 = r7
            r7 = r9
            r23 = r8
            r8 = r10
            r9 = r14
            r10 = r13
            SearchBarLayout(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L3bf
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L3bf:
            r10 = r15
            r9 = r16
            r8 = r17
            r5 = r19
            r7 = r23
        L3c8:
            androidx.compose.runtime.ScopeUpdateScope r15 = r14.endRestartGroup()
            if (r15 == 0) goto L3f4
            androidx.compose.material3.SearchBar_androidKt$SearchBarImpl$1 r16 = new androidx.compose.material3.SearchBar_androidKt$SearchBarImpl$1
            r0 = r16
            r1 = r29
            r2 = r30
            r3 = r31
            r4 = r32
            r6 = r34
            r11 = r20
            r12 = r40
            r13 = r42
            r14 = r43
            r28 = r15
            r15 = r44
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r28
            r1.updateScope(r0)
        L3f4:
            return
    }

    private static final boolean SearchBarImpl_j1jLAyQ$lambda$12(androidx.compose.runtime.State<java.lang.Boolean> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private static final boolean SearchBarImpl_j1jLAyQ$lambda$9(androidx.compose.runtime.State<java.lang.Boolean> r0) {
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private static final void SearchBarLayout(androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r19, androidx.compose.runtime.MutableFloatState r20, androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> r21, androidx.compose.runtime.MutableState<androidx.activity.BackEventCompat> r22, androidx.compose.ui.Modifier r23, androidx.compose.foundation.layout.WindowInsets r24, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r25, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r26, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r27, androidx.compose.runtime.Composer r28, int r29) {
            r6 = r19
            r7 = r23
            r8 = r24
            r9 = r25
            r10 = r26
            r11 = r27
            r12 = r29
            r0 = 70029564(0x42c90fc, float:2.0285076E-36)
            r1 = r28
            androidx.compose.runtime.Composer r13 = r1.startRestartGroup(r0)
            java.lang.String r1 = "C(SearchBarLayout)P(!1,3,4,2,6,8,5,7)945@42029L34,950@42191L120,965@42827L5009,946@42068L5768:SearchBar.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r1)
            r1 = r12 & 6
            if (r1 != 0) goto L34
            r1 = r12 & 8
            if (r1 != 0) goto L29
            boolean r1 = r13.changed(r6)
            goto L2d
        L29:
            boolean r1 = r13.changedInstance(r6)
        L2d:
            if (r1 == 0) goto L31
            r1 = 4
            goto L32
        L31:
            r1 = 2
        L32:
            r1 = r1 | r12
            goto L35
        L34:
            r1 = r12
        L35:
            r3 = r12 & 48
            r14 = r20
            if (r3 != 0) goto L47
            boolean r3 = r13.changed(r14)
            if (r3 == 0) goto L44
            r3 = 32
            goto L46
        L44:
            r3 = 16
        L46:
            r1 = r1 | r3
        L47:
            r3 = r12 & 384(0x180, float:5.38E-43)
            r15 = r21
            if (r3 != 0) goto L59
            boolean r3 = r13.changed(r15)
            if (r3 == 0) goto L56
            r3 = 256(0x100, float:3.59E-43)
            goto L58
        L56:
            r3 = 128(0x80, float:1.8E-43)
        L58:
            r1 = r1 | r3
        L59:
            r3 = r12 & 3072(0xc00, float:4.305E-42)
            if (r3 != 0) goto L6d
            r3 = r22
            boolean r16 = r13.changed(r3)
            if (r16 == 0) goto L68
            r16 = 2048(0x800, float:2.87E-42)
            goto L6a
        L68:
            r16 = 1024(0x400, float:1.435E-42)
        L6a:
            r1 = r1 | r16
            goto L6f
        L6d:
            r3 = r22
        L6f:
            r4 = r12 & 24576(0x6000, float:3.4438E-41)
            if (r4 != 0) goto L7f
            boolean r4 = r13.changed(r7)
            if (r4 == 0) goto L7c
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L7e
        L7c:
            r4 = 8192(0x2000, float:1.148E-41)
        L7e:
            r1 = r1 | r4
        L7f:
            r4 = 196608(0x30000, float:2.75506E-40)
            r4 = r4 & r12
            if (r4 != 0) goto L90
            boolean r4 = r13.changed(r8)
            if (r4 == 0) goto L8d
            r4 = 131072(0x20000, float:1.83671E-40)
            goto L8f
        L8d:
            r4 = 65536(0x10000, float:9.1835E-41)
        L8f:
            r1 = r1 | r4
        L90:
            r4 = 1572864(0x180000, float:2.204052E-39)
            r4 = r4 & r12
            if (r4 != 0) goto La1
            boolean r4 = r13.changedInstance(r9)
            if (r4 == 0) goto L9e
            r4 = 1048576(0x100000, float:1.469368E-39)
            goto La0
        L9e:
            r4 = 524288(0x80000, float:7.34684E-40)
        La0:
            r1 = r1 | r4
        La1:
            r4 = 12582912(0xc00000, float:1.7632415E-38)
            r4 = r4 & r12
            if (r4 != 0) goto Lb2
            boolean r4 = r13.changedInstance(r10)
            if (r4 == 0) goto Laf
            r4 = 8388608(0x800000, float:1.1754944E-38)
            goto Lb1
        Laf:
            r4 = 4194304(0x400000, float:5.877472E-39)
        Lb1:
            r1 = r1 | r4
        Lb2:
            r4 = 100663296(0x6000000, float:2.4074124E-35)
            r4 = r4 & r12
            if (r4 != 0) goto Lc3
            boolean r4 = r13.changedInstance(r11)
            if (r4 == 0) goto Lc0
            r4 = 67108864(0x4000000, float:1.5046328E-36)
            goto Lc2
        Lc0:
            r4 = 33554432(0x2000000, float:9.403955E-38)
        Lc2:
            r1 = r1 | r4
        Lc3:
            r4 = r1
            r1 = 38347923(0x2492493, float:1.4777644E-37)
            r1 = r1 & r4
            r2 = 38347922(0x2492492, float:1.4777643E-37)
            if (r1 != r2) goto Ld9
            boolean r1 = r13.getSkipping()
            if (r1 != 0) goto Ld4
            goto Ld9
        Ld4:
            r13.skipToGroupEnd()
            goto L4c7
        Ld9:
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto Le5
            r1 = -1
            java.lang.String r2 = "androidx.compose.material3.SearchBarLayout (SearchBar.android.kt:941)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r4, r1, r2)
        Le5:
            r0 = -660147884(0xffffffffd8a6f154, float:-1.4684434E15)
            java.lang.String r1 = "CC(remember):SearchBar.android.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r1)
            java.lang.Object r0 = r13.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            r5 = 1
            if (r0 != r2) goto L103
            androidx.compose.material3.internal.MutableWindowInsets r0 = new androidx.compose.material3.internal.MutableWindowInsets
            r2 = 0
            r0.<init>(r2, r5, r2)
            r13.updateRememberedValue(r0)
        L103:
            r2 = r0
            androidx.compose.material3.internal.MutableWindowInsets r2 = (androidx.compose.material3.internal.MutableWindowInsets) r2
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r0 = 1065353216(0x3f800000, float:1.0)
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ZIndexModifierKt.zIndex(r7, r0)
            r5 = -660142614(0xffffffffd8a705ea, float:-1.4691507E15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r5, r1)
            r5 = 458752(0x70000, float:6.42848E-40)
            r5 = r5 & r4
            r7 = 131072(0x20000, float:1.83671E-40)
            if (r5 != r7) goto L11e
            r5 = 1
            goto L11f
        L11e:
            r5 = 0
        L11f:
            java.lang.Object r7 = r13.rememberedValue()
            if (r5 != 0) goto L12d
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r5.getEmpty()
            if (r7 != r5) goto L138
        L12d:
            androidx.compose.material3.SearchBar_androidKt$SearchBarLayout$1$1 r5 = new androidx.compose.material3.SearchBar_androidKt$SearchBarLayout$1$1
            r5.<init>(r2, r8)
            r7 = r5
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r13.updateRememberedValue(r7)
        L138:
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.ui.Modifier r0 = androidx.compose.foundation.layout.WindowInsetsPaddingKt.onConsumedWindowInsetsChanged(r0, r7)
            androidx.compose.ui.Modifier r7 = androidx.compose.foundation.layout.WindowInsetsPaddingKt.consumeWindowInsets(r0, r8)
            r0 = -660117373(0xffffffffd8a76883, float:-1.4725385E15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r1)
            r0 = r4 & 14
            r1 = 4
            if (r0 == r1) goto L15d
            r0 = r4 & 8
            if (r0 == 0) goto L15b
            boolean r0 = r13.changedInstance(r6)
            if (r0 == 0) goto L15b
            goto L15d
        L15b:
            r0 = 0
            goto L15e
        L15d:
            r0 = 1
        L15e:
            r1 = r4 & 7168(0x1c00, float:1.0045E-41)
            r5 = 2048(0x800, float:2.87E-42)
            if (r1 != r5) goto L166
            r1 = 1
            goto L167
        L166:
            r1 = 0
        L167:
            r0 = r0 | r1
            r1 = r4 & 112(0x70, float:1.57E-43)
            r5 = 32
            if (r1 != r5) goto L170
            r1 = 1
            goto L171
        L170:
            r1 = 0
        L171:
            r0 = r0 | r1
            r1 = r4 & 896(0x380, float:1.256E-42)
            r5 = 256(0x100, float:3.59E-43)
            if (r1 != r5) goto L17a
            r1 = 1
            goto L17b
        L17a:
            r1 = 0
        L17b:
            r0 = r0 | r1
            java.lang.Object r1 = r13.rememberedValue()
            if (r0 != 0) goto L18f
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r0.getEmpty()
            if (r1 != r0) goto L18b
            goto L18f
        L18b:
            r17 = r4
            r6 = 1
            goto L1a8
        L18f:
            androidx.compose.material3.SearchBar_androidKt$SearchBarLayout$2$1 r16 = new androidx.compose.material3.SearchBar_androidKt$SearchBarLayout$2$1
            r0 = r16
            r1 = r19
            r3 = r22
            r17 = r4
            r4 = r20
            r6 = 1
            r5 = r21
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = r16
            androidx.compose.ui.layout.MeasurePolicy r1 = (androidx.compose.ui.layout.MeasurePolicy) r1
            r13.updateRememberedValue(r1)
        L1a8:
            androidx.compose.ui.layout.MeasurePolicy r1 = (androidx.compose.ui.layout.MeasurePolicy) r1
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r0 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            java.lang.String r2 = "CC(Layout)P(!1,2)78@3182L23,81@3333L411:Layout.kt#80mrfh"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r2)
            r3 = 0
            int r4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r13, r3)
            androidx.compose.runtime.CompositionLocalMap r3 = r13.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r13, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r7 = r7.getConstructor()
            r0 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            java.lang.String r6 = "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r6)
            androidx.compose.runtime.Applier r0 = r13.getApplier()
            boolean r0 = r0 instanceof androidx.compose.runtime.Applier
            if (r0 != 0) goto L1db
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L1db:
            r13.startReusableNode()
            boolean r0 = r13.getInserting()
            if (r0 == 0) goto L1e8
            r13.createNode(r7)
            goto L1eb
        L1e8:
            r13.useNode()
        L1eb:
            androidx.compose.runtime.Composer r0 = androidx.compose.runtime.Updater.m3333constructorimpl(r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r7 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r7 = r7.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r1, r7)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r3, r1)
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetCompositeKeyHash()
            boolean r3 = r0.getInserting()
            if (r3 != 0) goto L21b
            java.lang.Object r3 = r0.rememberedValue()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r4)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r7)
            if (r3 != 0) goto L229
        L21b:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r0.updateRememberedValue(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r0.apply(r3, r1)
        L229:
            androidx.compose.ui.node.ComposeUiNode$Companion r1 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r1 = r1.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r5, r1)
            r0 = 36789781(0x2315e15, float:1.3030906E-37)
            java.lang.String r1 = "C955@42396L85,956@42494L119:SearchBar.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r1)
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            java.lang.String r1 = "Surface"
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r0, r1)
            r1 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            java.lang.String r3 = "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r3)
            androidx.compose.ui.Alignment$Companion r4 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r4 = r4.getTopStart()
            r5 = 1
            androidx.compose.ui.layout.MeasurePolicy r4 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r4, r5)
            r5 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r5, r2)
            r5 = 0
            int r7 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r13, r5)
            androidx.compose.runtime.CompositionLocalMap r5 = r13.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r13, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r18 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r1 = r18.getConstructor()
            r8 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r8, r6)
            androidx.compose.runtime.Applier r8 = r13.getApplier()
            boolean r8 = r8 instanceof androidx.compose.runtime.Applier
            if (r8 != 0) goto L281
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L281:
            r13.startReusableNode()
            boolean r8 = r13.getInserting()
            if (r8 == 0) goto L28e
            r13.createNode(r1)
            goto L291
        L28e:
            r13.useNode()
        L291:
            androidx.compose.runtime.Composer r1 = androidx.compose.runtime.Updater.m3333constructorimpl(r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r8 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r8 = r8.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r4, r8)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r5, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetCompositeKeyHash()
            boolean r5 = r1.getInserting()
            if (r5 != 0) goto L2c1
            java.lang.Object r5 = r1.rememberedValue()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r7)
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r8)
            if (r5 != 0) goto L2cf
        L2c1:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            r1.updateRememberedValue(r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            r1.apply(r5, r4)
        L2cf:
            androidx.compose.ui.node.ComposeUiNode$Companion r4 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r4 = r4.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r1, r0, r4)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            java.lang.String r1 = "C73@3429L9:Box.kt#2w3rfo"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r4 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r4 = (androidx.compose.foundation.layout.BoxScope) r4
            r4 = 1442016074(0x55f36b4a, float:3.3455266E13)
            java.lang.String r5 = "C955@42470L9:SearchBar.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r4, r5)
            int r4 = r17 >> 21
            r4 = r4 & 14
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r10.invoke(r13, r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r13.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.ui.Modifier$Companion r4 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            java.lang.String r5 = "InputField"
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r4, r5)
            r5 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r5, r3)
            androidx.compose.ui.Alignment$Companion r5 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r5 = r5.getTopStart()
            r7 = 1
            androidx.compose.ui.layout.MeasurePolicy r5 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r5, r7)
            r7 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r7, r2)
            r7 = 0
            int r8 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r13, r7)
            androidx.compose.runtime.CompositionLocalMap r7 = r13.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r13, r4)
            androidx.compose.ui.node.ComposeUiNode$Companion r18 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r0 = r18.getConstructor()
            r10 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r10, r6)
            androidx.compose.runtime.Applier r10 = r13.getApplier()
            boolean r10 = r10 instanceof androidx.compose.runtime.Applier
            if (r10 != 0) goto L34e
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L34e:
            r13.startReusableNode()
            boolean r10 = r13.getInserting()
            if (r10 == 0) goto L35b
            r13.createNode(r0)
            goto L35e
        L35b:
            r13.useNode()
        L35e:
            androidx.compose.runtime.Composer r0 = androidx.compose.runtime.Updater.m3333constructorimpl(r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r10 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r10 = r10.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r5, r10)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r7, r5)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetCompositeKeyHash()
            boolean r7 = r0.getInserting()
            if (r7 != 0) goto L38e
            java.lang.Object r7 = r0.rememberedValue()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r8)
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r10)
            if (r7 != 0) goto L39c
        L38e:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
            r0.updateRememberedValue(r7)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
            r0.apply(r7, r5)
        L39c:
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r5 = r5.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r0, r4, r5)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 1442132231(0x55f53107, float:3.3698865E13)
            java.lang.String r4 = "C957@42587L12:SearchBar.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r4)
            int r0 = r17 >> 18
            r0 = r0 & 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r9.invoke(r13, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r13.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r0 = -1107184481(0xffffffffbe01b49f, float:-0.12666558)
            r13.startReplaceGroup(r0)
            java.lang.String r0 = "*960@42668L127"
            androidx.compose.runtime.ComposerKt.sourceInformation(r13, r0)
            if (r11 != 0) goto L3e3
            goto L4af
        L3e3:
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            java.lang.String r4 = "Content"
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.layout.LayoutIdKt.layoutId(r0, r4)
            r4 = 733328855(0x2bb5b5d7, float:1.2911294E-12)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r4, r3)
            androidx.compose.ui.Alignment$Companion r3 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r3 = r3.getTopStart()
            r4 = 1
            androidx.compose.ui.layout.MeasurePolicy r3 = androidx.compose.foundation.layout.BoxKt.maybeCachedBoxMeasurePolicy(r3, r4)
            r4 = -1323940314(0xffffffffb1164626, float:-2.1867748E-9)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r4, r2)
            r2 = 0
            int r4 = androidx.compose.runtime.ComposablesKt.getCurrentCompositeKeyHash(r13, r2)
            androidx.compose.runtime.CompositionLocalMap r2 = r13.getCurrentCompositionLocalMap()
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.ComposedModifierKt.materializeModifier(r13, r0)
            androidx.compose.ui.node.ComposeUiNode$Companion r5 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function0 r5 = r5.getConstructor()
            r7 = -692256719(0xffffffffd6bd0031, float:-1.0390426E14)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r7, r6)
            androidx.compose.runtime.Applier r6 = r13.getApplier()
            boolean r6 = r6 instanceof androidx.compose.runtime.Applier
            if (r6 != 0) goto L428
            androidx.compose.runtime.ComposablesKt.invalidApplier()
        L428:
            r13.startReusableNode()
            boolean r6 = r13.getInserting()
            if (r6 == 0) goto L435
            r13.createNode(r5)
            goto L438
        L435:
            r13.useNode()
        L438:
            androidx.compose.runtime.Composer r5 = androidx.compose.runtime.Updater.m3333constructorimpl(r13)
            androidx.compose.ui.node.ComposeUiNode$Companion r6 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r6 = r6.getSetMeasurePolicy()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r3, r6)
            androidx.compose.ui.node.ComposeUiNode$Companion r3 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r3 = r3.getSetResolvedCompositionLocals()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r2, r3)
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetCompositeKeyHash()
            boolean r3 = r5.getInserting()
            if (r3 != 0) goto L468
            java.lang.Object r3 = r5.rememberedValue()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r6)
            if (r3 != 0) goto L476
        L468:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r5.updateRememberedValue(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r5.apply(r3, r2)
        L476:
            androidx.compose.ui.node.ComposeUiNode$Companion r2 = androidx.compose.ui.node.ComposeUiNode.Companion
            kotlin.jvm.functions.Function2 r2 = r2.getSetModifier()
            androidx.compose.runtime.Updater.m3340setimpl(r5, r0, r2)
            r0 = -2146769399(0xffffffff800ae609, float:-1.000876E-39)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r1)
            androidx.compose.foundation.layout.BoxScopeInstance r0 = androidx.compose.foundation.layout.BoxScopeInstance.INSTANCE
            androidx.compose.foundation.layout.BoxScope r0 = (androidx.compose.foundation.layout.BoxScope) r0
            r0 = 1302856683(0x4da803eb, float:3.5235363E8)
            java.lang.String r1 = "C961@42768L9:SearchBar.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r0, r1)
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r11.invoke(r13, r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r13.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L4af:
            r13.endReplaceGroup()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            r13.endNode()
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L4c7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L4c7:
            androidx.compose.runtime.ScopeUpdateScope r13 = r13.endRestartGroup()
            if (r13 == 0) goto L4ef
            androidx.compose.material3.SearchBar_androidKt$SearchBarLayout$4 r16 = new androidx.compose.material3.SearchBar_androidKt$SearchBarLayout$4
            r0 = r16
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r26
            r9 = r27
            r10 = r29
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0 = r16
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r13.updateScope(r0)
        L4ef:
            return
    }

    public static final /* synthetic */ void access$SearchBarLayout(androidx.compose.animation.core.Animatable r0, androidx.compose.runtime.MutableFloatState r1, androidx.compose.runtime.MutableState r2, androidx.compose.runtime.MutableState r3, androidx.compose.ui.Modifier r4, androidx.compose.foundation.layout.WindowInsets r5, kotlin.jvm.functions.Function2 r6, kotlin.jvm.functions.Function2 r7, kotlin.jvm.functions.Function2 r8, androidx.compose.runtime.Composer r9, int r10) {
            SearchBarLayout(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public static final /* synthetic */ float access$calculatePredictiveBackMultiplier(androidx.activity.BackEventCompat r0, float r1, float r2) {
            float r0 = calculatePredictiveBackMultiplier(r0, r1, r2)
            return r0
    }

    /* renamed from: access$calculatePredictiveBackOffsetX-rOvwMX4  reason: not valid java name */
    public static final /* synthetic */ int m2108access$calculatePredictiveBackOffsetXrOvwMX4(long r0, int r2, androidx.activity.BackEventCompat r3, androidx.compose.ui.unit.LayoutDirection r4, float r5, float r6) {
            int r0 = m2110calculatePredictiveBackOffsetXrOvwMX4(r0, r2, r3, r4, r5, r6)
            return r0
    }

    /* renamed from: access$calculatePredictiveBackOffsetY-dzo92Q0  reason: not valid java name */
    public static final /* synthetic */ int m2109access$calculatePredictiveBackOffsetYdzo92Q0(long r0, int r2, androidx.activity.BackEventCompat r3, androidx.activity.BackEventCompat r4, int r5, int r6, float r7) {
            int r0 = m2111calculatePredictiveBackOffsetYdzo92Q0(r0, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec access$getAnimationEnterFloatSpec$p() {
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r0 = androidx.compose.material3.SearchBar_androidKt.AnimationEnterFloatSpec
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec access$getAnimationExitFloatSpec$p() {
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r0 = androidx.compose.material3.SearchBar_androidKt.AnimationExitFloatSpec
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.core.FiniteAnimationSpec access$getAnimationPredictiveBackExitFloatSpec$p() {
            androidx.compose.animation.core.FiniteAnimationSpec<java.lang.Float> r0 = androidx.compose.material3.SearchBar_androidKt.AnimationPredictiveBackExitFloatSpec
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.EnterTransition access$getDockedEnterTransition$p() {
            androidx.compose.animation.EnterTransition r0 = androidx.compose.material3.SearchBar_androidKt.DockedEnterTransition
            return r0
    }

    public static final /* synthetic */ androidx.compose.animation.ExitTransition access$getDockedExitTransition$p() {
            androidx.compose.animation.ExitTransition r0 = androidx.compose.material3.SearchBar_androidKt.DockedExitTransition
            return r0
    }

    public static final /* synthetic */ float access$getSearchBarCornerRadius$p() {
            float r0 = androidx.compose.material3.SearchBar_androidKt.SearchBarCornerRadius
            return r0
    }

    public static final /* synthetic */ float access$getSearchBarIconOffsetX$p() {
            float r0 = androidx.compose.material3.SearchBar_androidKt.SearchBarIconOffsetX
            return r0
    }

    public static final /* synthetic */ float access$getSearchBarMaxWidth$p() {
            float r0 = androidx.compose.material3.SearchBar_androidKt.SearchBarMaxWidth
            return r0
    }

    public static final /* synthetic */ float access$getSearchBarPredictiveBackMaxOffsetY$p() {
            float r0 = androidx.compose.material3.SearchBar_androidKt.SearchBarPredictiveBackMaxOffsetY
            return r0
    }

    public static final /* synthetic */ float access$getSearchBarPredictiveBackMinMargin$p() {
            float r0 = androidx.compose.material3.SearchBar_androidKt.SearchBarPredictiveBackMinMargin
            return r0
    }

    public static final /* synthetic */ androidx.compose.material3.TextFieldColors access$getUnspecifiedTextFieldColors$p() {
            androidx.compose.material3.TextFieldColors r0 = androidx.compose.material3.SearchBar_androidKt.UnspecifiedTextFieldColors
            return r0
    }

    private static final float calculatePredictiveBackMultiplier(androidx.activity.BackEventCompat r1, float r2, float r3) {
            r0 = 0
            if (r1 != 0) goto L4
            goto L14
        L4:
            boolean r1 = java.lang.Float.isNaN(r3)
            if (r1 == 0) goto Ld
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L14
        Ld:
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 > 0) goto L12
            goto L14
        L12:
            float r0 = r2 / r3
        L14:
            return r0
    }

    /* renamed from: calculatePredictiveBackOffsetX-rOvwMX4  reason: not valid java name */
    private static final int m2110calculatePredictiveBackOffsetXrOvwMX4(long r3, int r5, androidx.activity.BackEventCompat r6, androidx.compose.ui.unit.LayoutDirection r7, float r8, float r9) {
            if (r6 == 0) goto L30
            r0 = 0
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 != 0) goto L8
            goto L30
        L8:
            int r6 = r6.getSwipeEdge()
            r0 = -1
            r1 = 1
            if (r6 != 0) goto L12
            r6 = r1
            goto L13
        L12:
            r6 = r0
        L13:
            androidx.compose.ui.unit.LayoutDirection r2 = androidx.compose.ui.unit.LayoutDirection.Ltr
            if (r7 != r2) goto L18
            r0 = r1
        L18:
            int r3 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r3)
            float r3 = (float) r3
            r4 = 1028443341(0x3d4ccccd, float:0.05)
            float r3 = r3 * r4
            float r4 = (float) r5
            float r3 = r3 - r4
            float r4 = (float) r1
            float r4 = r4 - r8
            float r3 = r3 * r4
            float r3 = r3 * r9
            float r4 = (float) r6
            float r3 = r3 * r4
            float r4 = (float) r0
            float r3 = r3 * r4
            int r3 = kotlin.math.MathKt.roundToInt(r3)
            return r3
        L30:
            r3 = 0
            return r3
    }

    /* renamed from: calculatePredictiveBackOffsetY-dzo92Q0  reason: not valid java name */
    private static final int m2111calculatePredictiveBackOffsetYdzo92Q0(long r2, int r4, androidx.activity.BackEventCompat r5, androidx.activity.BackEventCompat r6, int r7, int r8, float r9) {
            r0 = 0
            if (r6 == 0) goto L3e
            if (r5 == 0) goto L3e
            r1 = 0
            int r1 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r1 != 0) goto Lb
            goto L3e
        Lb:
            int r1 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r2)
            int r1 = r1 - r7
            int r1 = r1 / 2
            int r1 = r1 - r4
            int r4 = java.lang.Math.max(r0, r1)
            int r4 = java.lang.Math.min(r4, r8)
            float r5 = r5.getTouchY()
            float r6 = r6.getTouchY()
            float r5 = r5 - r6
            float r6 = java.lang.Math.abs(r5)
            int r2 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r2)
            float r2 = (float) r2
            float r6 = r6 / r2
            float r2 = java.lang.Math.signum(r5)
            int r3 = androidx.compose.ui.util.MathHelpersKt.lerp(r0, r4, r6)
            float r3 = (float) r3
            float r3 = r3 * r9
            float r3 = r3 * r2
            int r2 = kotlin.math.MathKt.roundToInt(r3)
            return r2
        L3e:
            return r0
    }

    public static final float getDockedExpandedTableMinHeight() {
            float r0 = androidx.compose.material3.SearchBar_androidKt.DockedExpandedTableMinHeight
            return r0
    }

    private static /* synthetic */ void getSearchBarCornerRadius$annotations() {
            return
    }

    public static final float getSearchBarMinWidth() {
            float r0 = androidx.compose.material3.SearchBar_androidKt.SearchBarMinWidth
            return r0
    }

    public static final float getSearchBarVerticalPadding() {
            float r0 = androidx.compose.material3.SearchBar_androidKt.SearchBarVerticalPadding
            return r0
    }
}
