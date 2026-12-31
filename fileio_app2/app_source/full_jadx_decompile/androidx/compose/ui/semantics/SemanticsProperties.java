package androidx.compose.ui.semantics;
/* compiled from: SemanticsProperties.kt */
@kotlin.Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0007R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0007R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0007R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0007R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R#\u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020*0)0\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\"\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b-\u0010\u0002\u001a\u0004\b.\u0010\u0007R \u0010/\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b0\u0010\u0002\u001a\u0004\b1\u0010\u0007R\u0017\u00102\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0007R\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0007R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0007R\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0007R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0004¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0007R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\u0004¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0007R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020*0\u0004¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\u0007R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\u0007R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\u0007R\u0017\u0010E\u001a\b\u0012\u0004\u0012\u00020F0\u0004¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0007R\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020I0\u0004¢\u0006\b\n\u0000\u001a\u0004\bJ\u0010\u0007R\u0017\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004¢\u0006\b\n\u0000\u001a\u0004\bL\u0010\u0007R\u0017\u0010M\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0004¢\u0006\b\n\u0000\u001a\u0004\bN\u0010\u0007R\u0017\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\bP\u0010\u0007R\u0017\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\bR\u0010\u0007R\u001d\u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\bT\u0010\u0007R\u0017\u0010U\u001a\b\u0012\u0004\u0012\u00020V0\u0004¢\u0006\b\n\u0000\u001a\u0004\bW\u0010\u0007R\u0017\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00190\u0004¢\u0006\b\n\u0000\u001a\u0004\bY\u0010\u0007R\u0017\u0010Z\u001a\b\u0012\u0004\u0012\u00020[0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010\u0007R\u0017\u0010]\u001a\b\u0012\u0004\u0012\u00020^0\u0004¢\u0006\b\n\u0000\u001a\u0004\b_\u0010\u0007R\u0017\u0010`\u001a\b\u0012\u0004\u0012\u00020#0\u0004¢\u0006\b\n\u0000\u001a\u0004\ba\u0010\u0007¨\u0006b"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsProperties;", "", "()V", "CollectionInfo", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "Landroidx/compose/ui/semantics/CollectionInfo;", "getCollectionInfo", "()Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "CollectionItemInfo", "Landroidx/compose/ui/semantics/CollectionItemInfo;", "getCollectionItemInfo", "ContentDataType", "Landroidx/compose/ui/autofill/ContentDataType;", "getContentDataType$ui_release", "ContentDescription", "", "", "getContentDescription", "ContentType", "Landroidx/compose/ui/autofill/ContentType;", "getContentType$ui_release", "Disabled", "", "getDisabled", "EditableText", "Landroidx/compose/ui/text/AnnotatedString;", "getEditableText", "Error", "getError", "Focused", "", "getFocused", "Heading", "getHeading", "HorizontalScrollAxisRange", "Landroidx/compose/ui/semantics/ScrollAxisRange;", "getHorizontalScrollAxisRange", "ImeAction", "Landroidx/compose/ui/text/input/ImeAction;", "getImeAction", "IndexForKey", "Lkotlin/Function1;", "", "getIndexForKey", "InvisibleToUser", "getInvisibleToUser$annotations", "getInvisibleToUser", "IsContainer", "getIsContainer$annotations", "getIsContainer", "IsDialog", "getIsDialog", "IsEditable", "getIsEditable", "IsPopup", "getIsPopup", "IsShowingTextSubstitution", "getIsShowingTextSubstitution", "IsTraversalGroup", "getIsTraversalGroup", "LiveRegion", "Landroidx/compose/ui/semantics/LiveRegionMode;", "getLiveRegion", "MaxTextLength", "getMaxTextLength", "PaneTitle", "getPaneTitle", "Password", "getPassword", "ProgressBarRangeInfo", "Landroidx/compose/ui/semantics/ProgressBarRangeInfo;", "getProgressBarRangeInfo", "Role", "Landroidx/compose/ui/semantics/Role;", "getRole", "SelectableGroup", "getSelectableGroup", "Selected", "getSelected", "StateDescription", "getStateDescription", "TestTag", "getTestTag", "Text", "getText", "TextSelectionRange", "Landroidx/compose/ui/text/TextRange;", "getTextSelectionRange", "TextSubstitution", "getTextSubstitution", "ToggleableState", "Landroidx/compose/ui/state/ToggleableState;", "getToggleableState", "TraversalIndex", "", "getTraversalIndex", "VerticalScrollAxisRange", "getVerticalScrollAxisRange", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SemanticsProperties {
    public static final int $stable = 0;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.CollectionInfo> CollectionInfo = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.CollectionItemInfo> CollectionItemInfo = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.autofill.ContentDataType> ContentDataType = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<java.util.List<java.lang.String>> ContentDescription = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.autofill.ContentType> ContentType = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> Disabled = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.text.AnnotatedString> EditableText = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.String> Error = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> Focused = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> Heading = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.ScrollAxisRange> HorizontalScrollAxisRange = null;
    public static final androidx.compose.ui.semantics.SemanticsProperties INSTANCE = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.text.input.ImeAction> ImeAction = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Integer>> IndexForKey = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> InvisibleToUser = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> IsDialog = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> IsEditable = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> IsPopup = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> IsShowingTextSubstitution = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> IsTraversalGroup = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.LiveRegionMode> LiveRegion = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Integer> MaxTextLength = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.String> PaneTitle = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> Password = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.ProgressBarRangeInfo> ProgressBarRangeInfo = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.Role> Role = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> SelectableGroup = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> Selected = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.String> StateDescription = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.String> TestTag = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<java.util.List<androidx.compose.ui.text.AnnotatedString>> Text = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.text.TextRange> TextSelectionRange = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.text.AnnotatedString> TextSubstitution = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.state.ToggleableState> ToggleableState = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Float> TraversalIndex = null;
    private static final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.ScrollAxisRange> VerticalScrollAxisRange = null;

    static {
            androidx.compose.ui.semantics.SemanticsProperties r0 = new androidx.compose.ui.semantics.SemanticsProperties
            r0.<init>()
            androidx.compose.ui.semantics.SemanticsProperties.INSTANCE = r0
            androidx.compose.ui.semantics.SemanticsProperties$ContentDescription$1 r0 = androidx.compose.ui.semantics.SemanticsProperties$ContentDescription$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.String r1 = "ContentDescription"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r1, r0)
            androidx.compose.ui.semantics.SemanticsProperties.ContentDescription = r0
            java.lang.String r0 = "StateDescription"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r0)
            androidx.compose.ui.semantics.SemanticsProperties.StateDescription = r0
            java.lang.String r0 = "ProgressBarRangeInfo"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r0)
            androidx.compose.ui.semantics.SemanticsProperties.ProgressBarRangeInfo = r0
            androidx.compose.ui.semantics.SemanticsProperties$PaneTitle$1 r0 = androidx.compose.ui.semantics.SemanticsProperties$PaneTitle$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.String r1 = "PaneTitle"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r1, r0)
            androidx.compose.ui.semantics.SemanticsProperties.PaneTitle = r0
            java.lang.String r0 = "SelectableGroup"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r0)
            androidx.compose.ui.semantics.SemanticsProperties.SelectableGroup = r0
            java.lang.String r0 = "CollectionInfo"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r0)
            androidx.compose.ui.semantics.SemanticsProperties.CollectionInfo = r0
            java.lang.String r0 = "CollectionItemInfo"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r0)
            androidx.compose.ui.semantics.SemanticsProperties.CollectionItemInfo = r0
            java.lang.String r0 = "Heading"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r0)
            androidx.compose.ui.semantics.SemanticsProperties.Heading = r0
            java.lang.String r0 = "Disabled"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r0)
            androidx.compose.ui.semantics.SemanticsProperties.Disabled = r0
            java.lang.String r0 = "LiveRegion"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r0)
            androidx.compose.ui.semantics.SemanticsProperties.LiveRegion = r0
            java.lang.String r0 = "Focused"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r0)
            androidx.compose.ui.semantics.SemanticsProperties.Focused = r0
            java.lang.String r0 = "IsTraversalGroup"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r0)
            androidx.compose.ui.semantics.SemanticsProperties.IsTraversalGroup = r0
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = new androidx.compose.ui.semantics.SemanticsPropertyKey
            androidx.compose.ui.semantics.SemanticsProperties$InvisibleToUser$1 r1 = androidx.compose.ui.semantics.SemanticsProperties$InvisibleToUser$1.INSTANCE
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.String r2 = "InvisibleToUser"
            r0.<init>(r2, r1)
            androidx.compose.ui.semantics.SemanticsProperties.InvisibleToUser = r0
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = new androidx.compose.ui.semantics.SemanticsPropertyKey
            androidx.compose.ui.semantics.SemanticsProperties$ContentType$1 r1 = androidx.compose.ui.semantics.SemanticsProperties$ContentType$1.INSTANCE
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.String r2 = "ContentType"
            r0.<init>(r2, r1)
            androidx.compose.ui.semantics.SemanticsProperties.ContentType = r0
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = new androidx.compose.ui.semantics.SemanticsPropertyKey
            androidx.compose.ui.semantics.SemanticsProperties$ContentDataType$1 r1 = androidx.compose.ui.semantics.SemanticsProperties$ContentDataType$1.INSTANCE
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.String r2 = "ContentDataType"
            r0.<init>(r2, r1)
            androidx.compose.ui.semantics.SemanticsProperties.ContentDataType = r0
            androidx.compose.ui.semantics.SemanticsProperties$TraversalIndex$1 r0 = androidx.compose.ui.semantics.SemanticsProperties$TraversalIndex$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.String r1 = "TraversalIndex"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r1, r0)
            androidx.compose.ui.semantics.SemanticsProperties.TraversalIndex = r0
            java.lang.String r0 = "HorizontalScrollAxisRange"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r0)
            androidx.compose.ui.semantics.SemanticsProperties.HorizontalScrollAxisRange = r0
            java.lang.String r0 = "VerticalScrollAxisRange"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r0)
            androidx.compose.ui.semantics.SemanticsProperties.VerticalScrollAxisRange = r0
            androidx.compose.ui.semantics.SemanticsProperties$IsPopup$1 r0 = androidx.compose.ui.semantics.SemanticsProperties$IsPopup$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.String r1 = "IsPopup"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r1, r0)
            androidx.compose.ui.semantics.SemanticsProperties.IsPopup = r0
            androidx.compose.ui.semantics.SemanticsProperties$IsDialog$1 r0 = androidx.compose.ui.semantics.SemanticsProperties$IsDialog$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.String r1 = "IsDialog"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r1, r0)
            androidx.compose.ui.semantics.SemanticsProperties.IsDialog = r0
            androidx.compose.ui.semantics.SemanticsProperties$Role$1 r0 = androidx.compose.ui.semantics.SemanticsProperties$Role$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.String r1 = "Role"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r1, r0)
            androidx.compose.ui.semantics.SemanticsProperties.Role = r0
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = new androidx.compose.ui.semantics.SemanticsPropertyKey
            androidx.compose.ui.semantics.SemanticsProperties$TestTag$1 r1 = androidx.compose.ui.semantics.SemanticsProperties$TestTag$1.INSTANCE
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            java.lang.String r2 = "TestTag"
            r3 = 0
            r0.<init>(r2, r3, r1)
            androidx.compose.ui.semantics.SemanticsProperties.TestTag = r0
            androidx.compose.ui.semantics.SemanticsProperties$Text$1 r0 = androidx.compose.ui.semantics.SemanticsProperties$Text$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            java.lang.String r1 = "Text"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r1, r0)
            androidx.compose.ui.semantics.SemanticsProperties.Text = r0
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = new androidx.compose.ui.semantics.SemanticsPropertyKey
            java.lang.String r1 = "TextSubstitution"
            r2 = 0
            r3 = 2
            r0.<init>(r1, r2, r3, r2)
            androidx.compose.ui.semantics.SemanticsProperties.TextSubstitution = r0
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = new androidx.compose.ui.semantics.SemanticsPropertyKey
            java.lang.String r1 = "IsShowingTextSubstitution"
            r0.<init>(r1, r2, r3, r2)
            androidx.compose.ui.semantics.SemanticsProperties.IsShowingTextSubstitution = r0
            java.lang.String r0 = "EditableText"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r0)
            androidx.compose.ui.semantics.SemanticsProperties.EditableText = r0
            java.lang.String r0 = "TextSelectionRange"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r0)
            androidx.compose.ui.semantics.SemanticsProperties.TextSelectionRange = r0
            java.lang.String r0 = "ImeAction"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r0)
            androidx.compose.ui.semantics.SemanticsProperties.ImeAction = r0
            java.lang.String r0 = "Selected"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r0)
            androidx.compose.ui.semantics.SemanticsProperties.Selected = r0
            java.lang.String r0 = "ToggleableState"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r0)
            androidx.compose.ui.semantics.SemanticsProperties.ToggleableState = r0
            java.lang.String r0 = "Password"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r0)
            androidx.compose.ui.semantics.SemanticsProperties.Password = r0
            java.lang.String r0 = "Error"
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = androidx.compose.ui.semantics.SemanticsPropertiesKt.AccessibilityKey(r0)
            androidx.compose.ui.semantics.SemanticsProperties.Error = r0
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = new androidx.compose.ui.semantics.SemanticsPropertyKey
            java.lang.String r1 = "IndexForKey"
            r0.<init>(r1, r2, r3, r2)
            androidx.compose.ui.semantics.SemanticsProperties.IndexForKey = r0
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = new androidx.compose.ui.semantics.SemanticsPropertyKey
            java.lang.String r1 = "IsEditable"
            r0.<init>(r1, r2, r3, r2)
            androidx.compose.ui.semantics.SemanticsProperties.IsEditable = r0
            androidx.compose.ui.semantics.SemanticsPropertyKey r0 = new androidx.compose.ui.semantics.SemanticsPropertyKey
            java.lang.String r1 = "MaxTextLength"
            r0.<init>(r1, r2, r3, r2)
            androidx.compose.ui.semantics.SemanticsProperties.MaxTextLength = r0
            r0 = 8
            androidx.compose.ui.semantics.SemanticsProperties.$stable = r0
            return
    }

    private SemanticsProperties() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ void getInvisibleToUser$annotations() {
            return
    }

    @kotlin.Deprecated(message = "Use `isTraversalGroup` instead.", replaceWith = @kotlin.ReplaceWith(expression = "IsTraversalGroup", imports = {}))
    public static /* synthetic */ void getIsContainer$annotations() {
            return
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.CollectionInfo> getCollectionInfo() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.CollectionInfo> r0 = androidx.compose.ui.semantics.SemanticsProperties.CollectionInfo
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.CollectionItemInfo> getCollectionItemInfo() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.CollectionItemInfo> r0 = androidx.compose.ui.semantics.SemanticsProperties.CollectionItemInfo
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.autofill.ContentDataType> getContentDataType$ui_release() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.autofill.ContentDataType> r0 = androidx.compose.ui.semantics.SemanticsProperties.ContentDataType
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<java.util.List<java.lang.String>> getContentDescription() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<java.util.List<java.lang.String>> r0 = androidx.compose.ui.semantics.SemanticsProperties.ContentDescription
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.autofill.ContentType> getContentType$ui_release() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.autofill.ContentType> r0 = androidx.compose.ui.semantics.SemanticsProperties.ContentType
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> getDisabled() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> r0 = androidx.compose.ui.semantics.SemanticsProperties.Disabled
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.text.AnnotatedString> getEditableText() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.text.AnnotatedString> r0 = androidx.compose.ui.semantics.SemanticsProperties.EditableText
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.String> getError() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.String> r0 = androidx.compose.ui.semantics.SemanticsProperties.Error
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> getFocused() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> r0 = androidx.compose.ui.semantics.SemanticsProperties.Focused
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> getHeading() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> r0 = androidx.compose.ui.semantics.SemanticsProperties.Heading
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.ScrollAxisRange> getHorizontalScrollAxisRange() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.ScrollAxisRange> r0 = androidx.compose.ui.semantics.SemanticsProperties.HorizontalScrollAxisRange
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.text.input.ImeAction> getImeAction() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.text.input.ImeAction> r0 = androidx.compose.ui.semantics.SemanticsProperties.ImeAction
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Integer>> getIndexForKey() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Integer>> r0 = androidx.compose.ui.semantics.SemanticsProperties.IndexForKey
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> getInvisibleToUser() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> r0 = androidx.compose.ui.semantics.SemanticsProperties.InvisibleToUser
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> getIsContainer() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> r0 = androidx.compose.ui.semantics.SemanticsProperties.IsTraversalGroup
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> getIsDialog() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> r0 = androidx.compose.ui.semantics.SemanticsProperties.IsDialog
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> getIsEditable() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> r0 = androidx.compose.ui.semantics.SemanticsProperties.IsEditable
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> getIsPopup() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> r0 = androidx.compose.ui.semantics.SemanticsProperties.IsPopup
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> getIsShowingTextSubstitution() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> r0 = androidx.compose.ui.semantics.SemanticsProperties.IsShowingTextSubstitution
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> getIsTraversalGroup() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> r0 = androidx.compose.ui.semantics.SemanticsProperties.IsTraversalGroup
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.LiveRegionMode> getLiveRegion() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.LiveRegionMode> r0 = androidx.compose.ui.semantics.SemanticsProperties.LiveRegion
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Integer> getMaxTextLength() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Integer> r0 = androidx.compose.ui.semantics.SemanticsProperties.MaxTextLength
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.String> getPaneTitle() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.String> r0 = androidx.compose.ui.semantics.SemanticsProperties.PaneTitle
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> getPassword() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> r0 = androidx.compose.ui.semantics.SemanticsProperties.Password
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.ProgressBarRangeInfo> getProgressBarRangeInfo() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.ProgressBarRangeInfo> r0 = androidx.compose.ui.semantics.SemanticsProperties.ProgressBarRangeInfo
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.Role> getRole() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.Role> r0 = androidx.compose.ui.semantics.SemanticsProperties.Role
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> getSelectableGroup() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Unit> r0 = androidx.compose.ui.semantics.SemanticsProperties.SelectableGroup
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> getSelected() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Boolean> r0 = androidx.compose.ui.semantics.SemanticsProperties.Selected
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.String> getStateDescription() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.String> r0 = androidx.compose.ui.semantics.SemanticsProperties.StateDescription
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.String> getTestTag() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.String> r0 = androidx.compose.ui.semantics.SemanticsProperties.TestTag
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<java.util.List<androidx.compose.ui.text.AnnotatedString>> getText() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<java.util.List<androidx.compose.ui.text.AnnotatedString>> r0 = androidx.compose.ui.semantics.SemanticsProperties.Text
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.text.TextRange> getTextSelectionRange() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.text.TextRange> r0 = androidx.compose.ui.semantics.SemanticsProperties.TextSelectionRange
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.text.AnnotatedString> getTextSubstitution() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.text.AnnotatedString> r0 = androidx.compose.ui.semantics.SemanticsProperties.TextSubstitution
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.state.ToggleableState> getToggleableState() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.state.ToggleableState> r0 = androidx.compose.ui.semantics.SemanticsProperties.ToggleableState
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Float> getTraversalIndex() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<java.lang.Float> r0 = androidx.compose.ui.semantics.SemanticsProperties.TraversalIndex
            return r0
    }

    public final androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.ScrollAxisRange> getVerticalScrollAxisRange() {
            r1 = this;
            androidx.compose.ui.semantics.SemanticsPropertyKey<androidx.compose.ui.semantics.ScrollAxisRange> r0 = androidx.compose.ui.semantics.SemanticsProperties.VerticalScrollAxisRange
            return r0
    }
}
