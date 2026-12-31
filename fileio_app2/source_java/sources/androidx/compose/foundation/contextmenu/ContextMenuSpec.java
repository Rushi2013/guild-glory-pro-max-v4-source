package androidx.compose.foundation.contextmenu;
/* compiled from: ContextMenuUi.android.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/ø\u0001\u0000¢\u0006\u0004\b0\u00101R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\rø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0015\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0016\u0010\u0006R\u0019\u0010\u0017\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0018\u0010\u0006R\u0019\u0010\u0019\u001a\u00020\u001aø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0019\u0010\"\u001a\u00020\rø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b#\u0010\u000fR\u0019\u0010$\u001a\u00020\rø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b%\u0010\u000fR\u0019\u0010&\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b'\u0010\u0006R\u0019\u0010(\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b)\u0010\u0006R\u0019\u0010*\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b+\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00062"}, d2 = {"Landroidx/compose/foundation/contextmenu/ContextMenuSpec;", "", "()V", "ContainerWidthMax", "Landroidx/compose/ui/unit/Dp;", "getContainerWidthMax-D9Ej5fM", "()F", "F", "ContainerWidthMin", "getContainerWidthMin-D9Ej5fM", "CornerRadius", "getCornerRadius-D9Ej5fM", "FontSize", "Landroidx/compose/ui/unit/TextUnit;", "getFontSize-XSAIIZE", "()J", "J", "FontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "getFontWeight", "()Landroidx/compose/ui/text/font/FontWeight;", "HorizontalPadding", "getHorizontalPadding-D9Ej5fM", "IconSize", "getIconSize-D9Ej5fM", "LabelHorizontalTextAlignment", "Landroidx/compose/ui/text/style/TextAlign;", "getLabelHorizontalTextAlignment-e0LSkKk", "()I", "I", "LabelVerticalTextAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "getLabelVerticalTextAlignment", "()Landroidx/compose/ui/Alignment$Vertical;", "LetterSpacing", "getLetterSpacing-XSAIIZE", "LineHeight", "getLineHeight-XSAIIZE", "ListItemHeight", "getListItemHeight-D9Ej5fM", "MenuContainerElevation", "getMenuContainerElevation-D9Ej5fM", "VerticalPadding", "getVerticalPadding-D9Ej5fM", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "color", "Landroidx/compose/ui/graphics/Color;", "textStyle-8_81llA", "(J)Landroidx/compose/ui/text/TextStyle;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ContextMenuSpec {
    public static final int $stable = 0;
    private static final float ContainerWidthMax = 0.0f;
    private static final float ContainerWidthMin = 0.0f;
    private static final float CornerRadius = 0.0f;
    private static final long FontSize = 0;
    private static final androidx.compose.ui.text.font.FontWeight FontWeight = null;
    private static final float HorizontalPadding = 0.0f;
    public static final androidx.compose.foundation.contextmenu.ContextMenuSpec INSTANCE = null;
    private static final float IconSize = 0.0f;
    private static final int LabelHorizontalTextAlignment = 0;
    private static final androidx.compose.ui.Alignment.Vertical LabelVerticalTextAlignment = null;
    private static final long LetterSpacing = 0;
    private static final long LineHeight = 0;
    private static final float ListItemHeight = 0.0f;
    private static final float MenuContainerElevation = 0.0f;
    private static final float VerticalPadding = 0.0f;

    static {
            androidx.compose.foundation.contextmenu.ContextMenuSpec r0 = new androidx.compose.foundation.contextmenu.ContextMenuSpec
            r0.<init>()
            androidx.compose.foundation.contextmenu.ContextMenuSpec.INSTANCE = r0
            r0 = 112(0x70, float:1.57E-43)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.contextmenu.ContextMenuSpec.ContainerWidthMin = r0
            r0 = 280(0x118, float:3.92E-43)
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.contextmenu.ContextMenuSpec.ContainerWidthMax = r0
            r0 = 48
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.contextmenu.ContextMenuSpec.ListItemHeight = r0
            r0 = 3
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.contextmenu.ContextMenuSpec.MenuContainerElevation = r0
            r0 = 4
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.contextmenu.ContextMenuSpec.CornerRadius = r0
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r0 = r0.getCenterVertically()
            androidx.compose.foundation.contextmenu.ContextMenuSpec.LabelVerticalTextAlignment = r0
            androidx.compose.ui.text.style.TextAlign$Companion r0 = androidx.compose.ui.text.style.TextAlign.Companion
            int r0 = r0.m6193getStarte0LSkKk()
            androidx.compose.foundation.contextmenu.ContextMenuSpec.LabelHorizontalTextAlignment = r0
            r0 = 12
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.contextmenu.ContextMenuSpec.HorizontalPadding = r0
            r0 = 8
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.contextmenu.ContextMenuSpec.VerticalPadding = r0
            r0 = 24
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.contextmenu.ContextMenuSpec.IconSize = r0
            r0 = 14
            long r0 = androidx.compose.ui.unit.TextUnitKt.getSp(r0)
            androidx.compose.foundation.contextmenu.ContextMenuSpec.FontSize = r0
            androidx.compose.ui.text.font.FontWeight$Companion r0 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r0 = r0.getMedium()
            androidx.compose.foundation.contextmenu.ContextMenuSpec.FontWeight = r0
            r0 = 20
            long r0 = androidx.compose.ui.unit.TextUnitKt.getSp(r0)
            androidx.compose.foundation.contextmenu.ContextMenuSpec.LineHeight = r0
            r0 = 1036831949(0x3dcccccd, float:0.1)
            long r0 = androidx.compose.ui.unit.TextUnitKt.getSp(r0)
            androidx.compose.foundation.contextmenu.ContextMenuSpec.LetterSpacing = r0
            return
    }

    private ContextMenuSpec() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: getContainerWidthMax-D9Ej5fM  reason: not valid java name */
    public final float m346getContainerWidthMaxD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.foundation.contextmenu.ContextMenuSpec.ContainerWidthMax
            return r0
    }

    /* renamed from: getContainerWidthMin-D9Ej5fM  reason: not valid java name */
    public final float m347getContainerWidthMinD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.foundation.contextmenu.ContextMenuSpec.ContainerWidthMin
            return r0
    }

    /* renamed from: getCornerRadius-D9Ej5fM  reason: not valid java name */
    public final float m348getCornerRadiusD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.foundation.contextmenu.ContextMenuSpec.CornerRadius
            return r0
    }

    /* renamed from: getFontSize-XSAIIZE  reason: not valid java name */
    public final long m349getFontSizeXSAIIZE() {
            r2 = this;
            long r0 = androidx.compose.foundation.contextmenu.ContextMenuSpec.FontSize
            return r0
    }

    public final androidx.compose.ui.text.font.FontWeight getFontWeight() {
            r1 = this;
            androidx.compose.ui.text.font.FontWeight r0 = androidx.compose.foundation.contextmenu.ContextMenuSpec.FontWeight
            return r0
    }

    /* renamed from: getHorizontalPadding-D9Ej5fM  reason: not valid java name */
    public final float m350getHorizontalPaddingD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.foundation.contextmenu.ContextMenuSpec.HorizontalPadding
            return r0
    }

    /* renamed from: getIconSize-D9Ej5fM  reason: not valid java name */
    public final float m351getIconSizeD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.foundation.contextmenu.ContextMenuSpec.IconSize
            return r0
    }

    /* renamed from: getLabelHorizontalTextAlignment-e0LSkKk  reason: not valid java name */
    public final int m352getLabelHorizontalTextAlignmente0LSkKk() {
            r1 = this;
            int r0 = androidx.compose.foundation.contextmenu.ContextMenuSpec.LabelHorizontalTextAlignment
            return r0
    }

    public final androidx.compose.ui.Alignment.Vertical getLabelVerticalTextAlignment() {
            r1 = this;
            androidx.compose.ui.Alignment$Vertical r0 = androidx.compose.foundation.contextmenu.ContextMenuSpec.LabelVerticalTextAlignment
            return r0
    }

    /* renamed from: getLetterSpacing-XSAIIZE  reason: not valid java name */
    public final long m353getLetterSpacingXSAIIZE() {
            r2 = this;
            long r0 = androidx.compose.foundation.contextmenu.ContextMenuSpec.LetterSpacing
            return r0
    }

    /* renamed from: getLineHeight-XSAIIZE  reason: not valid java name */
    public final long m354getLineHeightXSAIIZE() {
            r2 = this;
            long r0 = androidx.compose.foundation.contextmenu.ContextMenuSpec.LineHeight
            return r0
    }

    /* renamed from: getListItemHeight-D9Ej5fM  reason: not valid java name */
    public final float m355getListItemHeightD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.foundation.contextmenu.ContextMenuSpec.ListItemHeight
            return r0
    }

    /* renamed from: getMenuContainerElevation-D9Ej5fM  reason: not valid java name */
    public final float m356getMenuContainerElevationD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.foundation.contextmenu.ContextMenuSpec.MenuContainerElevation
            return r0
    }

    /* renamed from: getVerticalPadding-D9Ej5fM  reason: not valid java name */
    public final float m357getVerticalPaddingD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.foundation.contextmenu.ContextMenuSpec.VerticalPadding
            return r0
    }

    /* renamed from: textStyle-8_81llA  reason: not valid java name */
    public final androidx.compose.ui.text.TextStyle m358textStyle8_81llA(long r34) {
            r33 = this;
            r1 = r34
            int r20 = androidx.compose.foundation.contextmenu.ContextMenuSpec.LabelHorizontalTextAlignment
            long r3 = androidx.compose.foundation.contextmenu.ContextMenuSpec.FontSize
            androidx.compose.ui.text.font.FontWeight r5 = androidx.compose.foundation.contextmenu.ContextMenuSpec.FontWeight
            long r22 = androidx.compose.foundation.contextmenu.ContextMenuSpec.LineHeight
            long r10 = androidx.compose.foundation.contextmenu.ContextMenuSpec.LetterSpacing
            androidx.compose.ui.text.TextStyle r32 = new androidx.compose.ui.text.TextStyle
            r0 = r32
            r30 = 16613240(0xfd7f78, float:2.3280108E-38)
            r31 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r21 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r0.<init>(r1, r3, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15, r17, r18, r19, r20, r21, r22, r24, r25, r26, r27, r28, r29, r30, r31)
            return r32
    }
}
