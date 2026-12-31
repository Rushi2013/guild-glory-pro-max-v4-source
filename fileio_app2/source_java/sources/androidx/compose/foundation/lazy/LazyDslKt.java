package androidx.compose.foundation.lazy;
/* compiled from: LazyDsl.kt */
@kotlin.Metadata(d1 = {"\u0000\u008c\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001al\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0011¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0002\u0010\u0014\u001av\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\t2\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0011¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0002\u0010\u0016\u001al\u0010\u0017\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0011¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0002\u0010\u001c\u001av\u0010\u0017\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\t2\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0011¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0002\u0010\u001d\u001a©\u0001\u0010\u001e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u001f*\u00020\u00122\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001f0 2%\b\n\u0010!\u001a\u001f\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020%\u0018\u00010\u00112%\b\n\u0010&\u001a\u001f\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0006\u0012\u0004\u0018\u00010%0\u001123\b\u0004\u0010'\u001a-\u0012\u0004\u0012\u00020)\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00010(¢\u0006\u0002\b*¢\u0006\u0002\b\u0013H\u0086\b¢\u0006\u0002\u0010+\u001a\u0082\u0001\u0010\u001e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u001f*\u00020\u00122\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001f0 2%\b\n\u0010!\u001a\u001f\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020%\u0018\u00010\u001123\b\u0004\u0010'\u001a-\u0012\u0004\u0012\u00020)\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00010(¢\u0006\u0002\b*¢\u0006\u0002\b\u0013H\u0087\b¢\u0006\u0002\u0010,\u001a©\u0001\u0010\u001e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u001f*\u00020\u00122\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001f0-2%\b\n\u0010!\u001a\u001f\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020%\u0018\u00010\u00112%\b\n\u0010&\u001a\u001f\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0006\u0012\u0004\u0018\u00010%0\u001123\b\u0004\u0010'\u001a-\u0012\u0004\u0012\u00020)\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00010(¢\u0006\u0002\b*¢\u0006\u0002\b\u0013H\u0086\b¢\u0006\u0002\u0010.\u001a\u0082\u0001\u0010\u001e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u001f*\u00020\u00122\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001f0-2%\b\n\u0010!\u001a\u001f\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020%\u0018\u00010\u001123\b\u0004\u0010'\u001a-\u0012\u0004\u0012\u00020)\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00010(¢\u0006\u0002\b*¢\u0006\u0002\b\u0013H\u0087\b¢\u0006\u0002\u0010/\u001aè\u0001\u00100\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u001f*\u00020\u00122\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001f0 2:\b\n\u0010!\u001a4\u0012\u0013\u0012\u001101¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(2\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020%\u0018\u00010(2:\b\u0006\u0010&\u001a4\u0012\u0013\u0012\u001101¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(2\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0006\u0012\u0004\u0018\u00010%0(2H\b\u0004\u0010'\u001aB\u0012\u0004\u0012\u00020)\u0012\u0013\u0012\u001101¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(2\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u000103¢\u0006\u0002\b*¢\u0006\u0002\b\u0013H\u0086\b¢\u0006\u0002\u00104\u001a¬\u0001\u00100\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u001f*\u00020\u00122\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001f0 2:\b\n\u0010!\u001a4\u0012\u0013\u0012\u001101¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(2\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020%\u0018\u00010(2H\b\u0004\u0010'\u001aB\u0012\u0004\u0012\u00020)\u0012\u0013\u0012\u001101¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(2\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u000103¢\u0006\u0002\b*¢\u0006\u0002\b\u0013H\u0087\b¢\u0006\u0002\u00105\u001aè\u0001\u00100\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u001f*\u00020\u00122\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001f0-2:\b\n\u0010!\u001a4\u0012\u0013\u0012\u001101¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(2\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020%\u0018\u00010(2:\b\u0006\u0010&\u001a4\u0012\u0013\u0012\u001101¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(2\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0006\u0012\u0004\u0018\u00010%0(2H\b\u0004\u0010'\u001aB\u0012\u0004\u0012\u00020)\u0012\u0013\u0012\u001101¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(2\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u000103¢\u0006\u0002\b*¢\u0006\u0002\b\u0013H\u0086\b¢\u0006\u0002\u00106\u001a¬\u0001\u00100\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u001f*\u00020\u00122\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u001f0-2:\b\n\u0010!\u001a4\u0012\u0013\u0012\u001101¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(2\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020%\u0018\u00010(2H\b\u0004\u0010'\u001aB\u0012\u0004\u0012\u00020)\u0012\u0013\u0012\u001101¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b(2\u0012\u0013\u0012\u0011H\u001f¢\u0006\f\b\"\u0012\b\b#\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u000103¢\u0006\u0002\b*¢\u0006\u0002\b\u0013H\u0087\b¢\u0006\u0002\u00107¨\u00068"}, d2 = {"LazyColumn", "", "modifier", "Landroidx/compose/ui/Modifier;", "state", "Landroidx/compose/foundation/lazy/LazyListState;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "reverseLayout", "", "verticalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "horizontalAlignment", "Landroidx/compose/ui/Alignment$Horizontal;", "flingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "content", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/LazyListScope;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "userScrollEnabled", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Vertical;Landroidx/compose/ui/Alignment$Horizontal;Landroidx/compose/foundation/gestures/FlingBehavior;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "LazyRow", "horizontalArrangement", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "verticalAlignment", "Landroidx/compose/ui/Alignment$Vertical;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/FlingBehavior;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/layout/PaddingValues;ZLandroidx/compose/foundation/layout/Arrangement$Horizontal;Landroidx/compose/ui/Alignment$Vertical;Landroidx/compose/foundation/gestures/FlingBehavior;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "items", "T", "", "key", "Lkotlin/ParameterName;", "name", "item", "", "contentType", "itemContent", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/LazyItemScope;", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/foundation/lazy/LazyListScope;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "(Landroidx/compose/foundation/lazy/LazyListScope;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "", "(Landroidx/compose/foundation/lazy/LazyListScope;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "(Landroidx/compose/foundation/lazy/LazyListScope;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "itemsIndexed", "", "index", "Lkotlin/Function3;", "(Landroidx/compose/foundation/lazy/LazyListScope;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "(Landroidx/compose/foundation/lazy/LazyListScope;[Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "(Landroidx/compose/foundation/lazy/LazyListScope;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "(Landroidx/compose/foundation/lazy/LazyListScope;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function5;)V", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyDslKt {
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    public static final /* synthetic */ void LazyColumn(androidx.compose.ui.Modifier r23, androidx.compose.foundation.lazy.LazyListState r24, androidx.compose.foundation.layout.PaddingValues r25, boolean r26, androidx.compose.foundation.layout.Arrangement.Vertical r27, androidx.compose.ui.Alignment.Horizontal r28, androidx.compose.foundation.gestures.FlingBehavior r29, kotlin.jvm.functions.Function1 r30, androidx.compose.runtime.Composer r31, int r32, int r33) {
            r9 = r32
            r10 = r33
            r0 = -563353797(0xffffffffde6be73b, float:-4.249655E18)
            r1 = r31
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(LazyColumn)P(4,6,1,5,7,3,2)385@18761L23,391@19115L15,394@19178L350:LazyDsl.kt#428nma"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r10 & 1
            if (r2 == 0) goto L1c
            r3 = r9 | 6
            r4 = r3
            r3 = r23
            goto L30
        L1c:
            r3 = r9 & 6
            if (r3 != 0) goto L2d
            r3 = r23
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L2a
            r4 = 4
            goto L2b
        L2a:
            r4 = 2
        L2b:
            r4 = r4 | r9
            goto L30
        L2d:
            r3 = r23
            r4 = r9
        L30:
            r5 = r9 & 48
            if (r5 != 0) goto L49
            r5 = r10 & 2
            if (r5 != 0) goto L43
            r5 = r24
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L45
            r6 = 32
            goto L47
        L43:
            r5 = r24
        L45:
            r6 = 16
        L47:
            r4 = r4 | r6
            goto L4b
        L49:
            r5 = r24
        L4b:
            r6 = r10 & 4
            if (r6 == 0) goto L52
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L65
        L52:
            r7 = r9 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L65
            r7 = r25
            boolean r8 = r1.changed(r7)
            if (r8 == 0) goto L61
            r8 = 256(0x100, float:3.59E-43)
            goto L63
        L61:
            r8 = 128(0x80, float:1.8E-43)
        L63:
            r4 = r4 | r8
            goto L67
        L65:
            r7 = r25
        L67:
            r8 = r10 & 8
            if (r8 == 0) goto L6e
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L81
        L6e:
            r11 = r9 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L81
            r11 = r26
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L7d
            r12 = 2048(0x800, float:2.87E-42)
            goto L7f
        L7d:
            r12 = 1024(0x400, float:1.435E-42)
        L7f:
            r4 = r4 | r12
            goto L83
        L81:
            r11 = r26
        L83:
            r12 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L9c
            r12 = r10 & 16
            if (r12 != 0) goto L96
            r12 = r27
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L98
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L9a
        L96:
            r12 = r27
        L98:
            r13 = 8192(0x2000, float:1.148E-41)
        L9a:
            r4 = r4 | r13
            goto L9e
        L9c:
            r12 = r27
        L9e:
            r13 = r10 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto La6
            r4 = r4 | r14
            goto Lb8
        La6:
            r14 = r14 & r9
            if (r14 != 0) goto Lb8
            r14 = r28
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto Lb4
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb6
        Lb4:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb6:
            r4 = r4 | r15
            goto Lba
        Lb8:
            r14 = r28
        Lba:
            r15 = 1572864(0x180000, float:2.204052E-39)
            r15 = r15 & r9
            if (r15 != 0) goto Ld5
            r15 = r10 & 64
            if (r15 != 0) goto Lce
            r15 = r29
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto Ld0
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld2
        Lce:
            r15 = r29
        Ld0:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld2:
            r4 = r4 | r16
            goto Ld7
        Ld5:
            r15 = r29
        Ld7:
            r0 = r10 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le0
            r4 = r4 | r17
            goto Lf4
        Le0:
            r0 = r9 & r17
            if (r0 != 0) goto Lf4
            r0 = r30
            boolean r18 = r1.changedInstance(r0)
            if (r18 == 0) goto Lef
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf1
        Lef:
            r18 = 4194304(0x400000, float:5.877472E-39)
        Lf1:
            r4 = r4 | r18
            goto Lf6
        Lf4:
            r0 = r30
        Lf6:
            r18 = 4793491(0x492493, float:6.717112E-39)
            r0 = r4 & r18
            r3 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r3) goto L112
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto L107
            goto L112
        L107:
            r1.skipToGroupEnd()
            r2 = r23
            r3 = r7
            r4 = r11
            r6 = r14
            r7 = r15
            goto L1f1
        L112:
            r1.startDefaults()
            r0 = r9 & 1
            r18 = -57345(0xffffffffffff1fff, float:NaN)
            r3 = 3
            if (r0 == 0) goto L143
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto L124
            goto L143
        L124:
            r1.skipToGroupEnd()
            r0 = r10 & 2
            if (r0 == 0) goto L12d
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        L12d:
            r0 = r10 & 16
            if (r0 == 0) goto L133
            r4 = r4 & r18
        L133:
            r0 = r10 & 64
            if (r0 == 0) goto L13b
            r0 = -3670017(0xffffffffffc7ffff, float:NaN)
            r4 = r4 & r0
        L13b:
            r0 = r23
            r2 = r11
            r6 = r14
            r8 = r15
        L140:
            r11 = r4
            r4 = r12
            goto L19c
        L143:
            if (r2 == 0) goto L14a
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L14c
        L14a:
            r0 = r23
        L14c:
            r2 = r10 & 2
            r23 = r0
            r0 = 0
            if (r2 == 0) goto L15a
            androidx.compose.foundation.lazy.LazyListState r2 = androidx.compose.foundation.lazy.LazyListStateKt.rememberLazyListState(r0, r0, r1, r0, r3)
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
            r5 = r2
        L15a:
            if (r6 == 0) goto L166
            float r2 = (float) r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.foundation.layout.PaddingValues r2 = androidx.compose.foundation.layout.PaddingKt.m674PaddingValues0680j_4(r2)
            r7 = r2
        L166:
            if (r8 == 0) goto L169
            r11 = r0
        L169:
            r0 = r10 & 16
            if (r0 == 0) goto L17e
            androidx.compose.foundation.layout.Arrangement r0 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            if (r11 != 0) goto L176
            androidx.compose.foundation.layout.Arrangement$Vertical r0 = r0.getTop()
            goto L17a
        L176:
            androidx.compose.foundation.layout.Arrangement$Vertical r0 = r0.getBottom()
        L17a:
            r2 = r4 & r18
            r12 = r0
            r4 = r2
        L17e:
            if (r13 == 0) goto L187
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r0 = r0.getStart()
            r14 = r0
        L187:
            r0 = r10 & 64
            if (r0 == 0) goto L13b
            androidx.compose.foundation.gestures.ScrollableDefaults r0 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE
            r2 = 6
            androidx.compose.foundation.gestures.FlingBehavior r0 = r0.flingBehavior(r1, r2)
            r2 = -3670017(0xffffffffffc7ffff, float:NaN)
            r4 = r4 & r2
            r8 = r0
            r2 = r11
            r6 = r14
            r0 = r23
            goto L140
        L19c:
            r1.endDefaults()
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L1ae
            r12 = -1
            java.lang.String r13 = "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:393)"
            r14 = -563353797(0xffffffffde6be73b, float:-4.249655E18)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r11, r12, r13)
        L1ae:
            r12 = r11 & 14
            r12 = r12 | r17
            r13 = r11 & 112(0x70, float:1.57E-43)
            r12 = r12 | r13
            r13 = r11 & 896(0x380, float:1.256E-42)
            r12 = r12 | r13
            r13 = r11 & 7168(0x1c00, float:1.0045E-41)
            r12 = r12 | r13
            r13 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r11
            r12 = r12 | r13
            r13 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r11
            r12 = r12 | r13
            r13 = 3670016(0x380000, float:5.142788E-39)
            r13 = r13 & r11
            r12 = r12 | r13
            r13 = 234881024(0xe000000, float:1.5777218E-30)
            int r3 = r11 << 3
            r3 = r3 & r13
            r21 = r12 | r3
            r22 = 0
            r18 = 1
            r11 = r0
            r12 = r5
            r13 = r7
            r14 = r2
            r15 = r4
            r16 = r6
            r17 = r8
            r19 = r30
            r20 = r1
            LazyColumn(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L1ec
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1ec:
            r12 = r4
            r3 = r7
            r7 = r8
            r4 = r2
            r2 = r0
        L1f1:
            androidx.compose.runtime.ScopeUpdateScope r11 = r1.endRestartGroup()
            if (r11 == 0) goto L20b
            androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2 r13 = new androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$2
            r0 = r13
            r1 = r2
            r2 = r5
            r5 = r12
            r8 = r30
            r9 = r32
            r10 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r11.updateScope(r13)
        L20b:
            return
    }

    public static final void LazyColumn(androidx.compose.ui.Modifier r29, androidx.compose.foundation.lazy.LazyListState r30, androidx.compose.foundation.layout.PaddingValues r31, boolean r32, androidx.compose.foundation.layout.Arrangement.Vertical r33, androidx.compose.ui.Alignment.Horizontal r34, androidx.compose.foundation.gestures.FlingBehavior r35, boolean r36, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.LazyListScope, kotlin.Unit> r37, androidx.compose.runtime.Composer r38, int r39, int r40) {
            r10 = r39
            r11 = r40
            r0 = -740714857(0xffffffffd3d99697, float:-1.8690688E12)
            r1 = r38
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(LazyColumn)P(4,6,1,5,8,3,2,7)357@17743L23,363@18097L15,367@18199L388:LazyDsl.kt#428nma"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r11 & 1
            if (r2 == 0) goto L1c
            r3 = r10 | 6
            r4 = r3
            r3 = r29
            goto L30
        L1c:
            r3 = r10 & 6
            if (r3 != 0) goto L2d
            r3 = r29
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L2a
            r4 = 4
            goto L2b
        L2a:
            r4 = 2
        L2b:
            r4 = r4 | r10
            goto L30
        L2d:
            r3 = r29
            r4 = r10
        L30:
            r5 = r10 & 48
            if (r5 != 0) goto L49
            r5 = r11 & 2
            if (r5 != 0) goto L43
            r5 = r30
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L45
            r6 = 32
            goto L47
        L43:
            r5 = r30
        L45:
            r6 = 16
        L47:
            r4 = r4 | r6
            goto L4b
        L49:
            r5 = r30
        L4b:
            r6 = r11 & 4
            if (r6 == 0) goto L52
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L65
        L52:
            r7 = r10 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L65
            r7 = r31
            boolean r8 = r1.changed(r7)
            if (r8 == 0) goto L61
            r8 = 256(0x100, float:3.59E-43)
            goto L63
        L61:
            r8 = 128(0x80, float:1.8E-43)
        L63:
            r4 = r4 | r8
            goto L67
        L65:
            r7 = r31
        L67:
            r8 = r11 & 8
            if (r8 == 0) goto L6e
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L81
        L6e:
            r9 = r10 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L81
            r9 = r32
            boolean r12 = r1.changed(r9)
            if (r12 == 0) goto L7d
            r12 = 2048(0x800, float:2.87E-42)
            goto L7f
        L7d:
            r12 = 1024(0x400, float:1.435E-42)
        L7f:
            r4 = r4 | r12
            goto L83
        L81:
            r9 = r32
        L83:
            r12 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L9c
            r12 = r11 & 16
            if (r12 != 0) goto L96
            r12 = r33
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L98
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L9a
        L96:
            r12 = r33
        L98:
            r13 = 8192(0x2000, float:1.148E-41)
        L9a:
            r4 = r4 | r13
            goto L9e
        L9c:
            r12 = r33
        L9e:
            r13 = r11 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto La6
            r4 = r4 | r14
            goto Lb8
        La6:
            r14 = r14 & r10
            if (r14 != 0) goto Lb8
            r14 = r34
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto Lb4
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb6
        Lb4:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb6:
            r4 = r4 | r15
            goto Lba
        Lb8:
            r14 = r34
        Lba:
            r15 = 1572864(0x180000, float:2.204052E-39)
            r15 = r15 & r10
            if (r15 != 0) goto Ld5
            r15 = r11 & 64
            if (r15 != 0) goto Lce
            r15 = r35
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto Ld0
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld2
        Lce:
            r15 = r35
        Ld0:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld2:
            r4 = r4 | r16
            goto Ld7
        Ld5:
            r15 = r35
        Ld7:
            r0 = r11 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le2
            r4 = r4 | r17
            r3 = r36
            goto Lf5
        Le2:
            r17 = r10 & r17
            r3 = r36
            if (r17 != 0) goto Lf5
            boolean r17 = r1.changed(r3)
            if (r17 == 0) goto Lf1
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf3
        Lf1:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Lf3:
            r4 = r4 | r17
        Lf5:
            r3 = r11 & 256(0x100, float:3.59E-43)
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            if (r3 == 0) goto Lfe
            r4 = r4 | r17
            goto L112
        Lfe:
            r3 = r10 & r17
            if (r3 != 0) goto L112
            r3 = r37
            boolean r17 = r1.changedInstance(r3)
            if (r17 == 0) goto L10d
            r17 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10f
        L10d:
            r17 = 33554432(0x2000000, float:9.403955E-38)
        L10f:
            r4 = r4 | r17
            goto L114
        L112:
            r3 = r37
        L114:
            r17 = 38347923(0x2492493, float:1.4777644E-37)
            r3 = r4 & r17
            r5 = 38347922(0x2492492, float:1.4777643E-37)
            if (r3 != r5) goto L135
            boolean r3 = r1.getSkipping()
            if (r3 != 0) goto L125
            goto L135
        L125:
            r1.skipToGroupEnd()
            r2 = r29
            r3 = r30
            r6 = r7
            r4 = r9
            r5 = r12
            r8 = r14
            r7 = r15
            r9 = r36
            goto L22f
        L135:
            r1.startDefaults()
            r3 = r10 & 1
            r5 = -3670017(0xffffffffffc7ffff, float:NaN)
            r17 = -57345(0xffffffffffff1fff, float:NaN)
            if (r3 == 0) goto L16a
            boolean r3 = r1.getDefaultsInvalid()
            if (r3 == 0) goto L149
            goto L16a
        L149:
            r1.skipToGroupEnd()
            r0 = r11 & 2
            if (r0 == 0) goto L152
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        L152:
            r0 = r11 & 16
            if (r0 == 0) goto L158
            r4 = r4 & r17
        L158:
            r0 = r11 & 64
            if (r0 == 0) goto L15d
            r4 = r4 & r5
        L15d:
            r2 = r29
            r3 = r30
            r0 = r36
            r6 = r7
            r5 = r9
            r7 = r12
            r8 = r14
            r9 = r15
            goto L1c9
        L16a:
            if (r2 == 0) goto L171
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L173
        L171:
            r2 = r29
        L173:
            r3 = r11 & 2
            r5 = 0
            if (r3 == 0) goto L180
            r3 = 3
            androidx.compose.foundation.lazy.LazyListState r3 = androidx.compose.foundation.lazy.LazyListStateKt.rememberLazyListState(r5, r5, r1, r5, r3)
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
            goto L182
        L180:
            r3 = r30
        L182:
            if (r6 == 0) goto L18e
            float r6 = (float) r5
            float r6 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r6)
            androidx.compose.foundation.layout.PaddingValues r6 = androidx.compose.foundation.layout.PaddingKt.m674PaddingValues0680j_4(r6)
            goto L18f
        L18e:
            r6 = r7
        L18f:
            if (r8 == 0) goto L192
            goto L193
        L192:
            r5 = r9
        L193:
            r7 = r11 & 16
            if (r7 == 0) goto L1a7
            androidx.compose.foundation.layout.Arrangement r7 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            if (r5 != 0) goto L1a0
            androidx.compose.foundation.layout.Arrangement$Vertical r7 = r7.getTop()
            goto L1a4
        L1a0:
            androidx.compose.foundation.layout.Arrangement$Vertical r7 = r7.getBottom()
        L1a4:
            r4 = r4 & r17
            goto L1a8
        L1a7:
            r7 = r12
        L1a8:
            if (r13 == 0) goto L1b1
            androidx.compose.ui.Alignment$Companion r8 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Horizontal r8 = r8.getStart()
            goto L1b2
        L1b1:
            r8 = r14
        L1b2:
            r9 = r11 & 64
            if (r9 == 0) goto L1c2
            androidx.compose.foundation.gestures.ScrollableDefaults r9 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE
            r12 = 6
            androidx.compose.foundation.gestures.FlingBehavior r9 = r9.flingBehavior(r1, r12)
            r12 = -3670017(0xffffffffffc7ffff, float:NaN)
            r4 = r4 & r12
            goto L1c3
        L1c2:
            r9 = r15
        L1c3:
            if (r0 == 0) goto L1c7
            r0 = 1
            goto L1c9
        L1c7:
            r0 = r36
        L1c9:
            r1.endDefaults()
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L1db
            r12 = -1
            java.lang.String r13 = "androidx.compose.foundation.lazy.LazyColumn (LazyDsl.kt:366)"
            r14 = -740714857(0xffffffffd3d99697, float:-1.8690688E12)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r4, r12, r13)
        L1db:
            r12 = r4 & 14
            r12 = r12 | 24576(0x6000, float:3.4438E-41)
            r13 = r4 & 112(0x70, float:1.57E-43)
            r12 = r12 | r13
            r13 = r4 & 896(0x380, float:1.256E-42)
            r12 = r12 | r13
            r13 = r4 & 7168(0x1c00, float:1.0045E-41)
            r12 = r12 | r13
            int r13 = r4 >> 3
            r14 = 458752(0x70000, float:6.42848E-40)
            r14 = r14 & r13
            r12 = r12 | r14
            r14 = 3670016(0x380000, float:5.142788E-39)
            r13 = r13 & r14
            r12 = r12 | r13
            int r13 = r4 << 9
            r14 = 234881024(0xe000000, float:1.5777218E-30)
            r13 = r13 & r14
            r12 = r12 | r13
            int r13 = r4 << 15
            r14 = 1879048192(0x70000000, float:1.5845633E29)
            r13 = r13 & r14
            r26 = r12 | r13
            int r4 = r4 >> 18
            r4 = r4 & 896(0x380, float:1.256E-42)
            r27 = r4
            r28 = 3200(0xc80, float:4.484E-42)
            r16 = 1
            r19 = 0
            r22 = 0
            r23 = 0
            r12 = r2
            r13 = r3
            r14 = r6
            r15 = r5
            r17 = r9
            r18 = r0
            r20 = r8
            r21 = r7
            r24 = r37
            r25 = r1
            androidx.compose.foundation.lazy.LazyListKt.LazyList(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L22b
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L22b:
            r4 = r5
            r5 = r7
            r7 = r9
            r9 = r0
        L22f:
            androidx.compose.runtime.ScopeUpdateScope r12 = r1.endRestartGroup()
            if (r12 == 0) goto L24b
            androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1 r13 = new androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
            r0 = r13
            r1 = r2
            r2 = r3
            r3 = r6
            r6 = r8
            r8 = r9
            r9 = r37
            r10 = r39
            r11 = r40
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L24b:
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    public static final /* synthetic */ void LazyRow(androidx.compose.ui.Modifier r23, androidx.compose.foundation.lazy.LazyListState r24, androidx.compose.foundation.layout.PaddingValues r25, boolean r26, androidx.compose.foundation.layout.Arrangement.Horizontal r27, androidx.compose.ui.Alignment.Vertical r28, androidx.compose.foundation.gestures.FlingBehavior r29, kotlin.jvm.functions.Function1 r30, androidx.compose.runtime.Composer r31, int r32, int r33) {
            r9 = r32
            r10 = r33
            r0 = 407929823(0x185083df, float:2.6949948E-24)
            r1 = r31
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(LazyRow)P(4,6,1,5,3,7,2)411@19699L23,417@20050L15,420@20113L347:LazyDsl.kt#428nma"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r10 & 1
            if (r2 == 0) goto L1c
            r3 = r9 | 6
            r4 = r3
            r3 = r23
            goto L30
        L1c:
            r3 = r9 & 6
            if (r3 != 0) goto L2d
            r3 = r23
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L2a
            r4 = 4
            goto L2b
        L2a:
            r4 = 2
        L2b:
            r4 = r4 | r9
            goto L30
        L2d:
            r3 = r23
            r4 = r9
        L30:
            r5 = r9 & 48
            if (r5 != 0) goto L49
            r5 = r10 & 2
            if (r5 != 0) goto L43
            r5 = r24
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L45
            r6 = 32
            goto L47
        L43:
            r5 = r24
        L45:
            r6 = 16
        L47:
            r4 = r4 | r6
            goto L4b
        L49:
            r5 = r24
        L4b:
            r6 = r10 & 4
            if (r6 == 0) goto L52
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L65
        L52:
            r7 = r9 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L65
            r7 = r25
            boolean r8 = r1.changed(r7)
            if (r8 == 0) goto L61
            r8 = 256(0x100, float:3.59E-43)
            goto L63
        L61:
            r8 = 128(0x80, float:1.8E-43)
        L63:
            r4 = r4 | r8
            goto L67
        L65:
            r7 = r25
        L67:
            r8 = r10 & 8
            if (r8 == 0) goto L6e
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L81
        L6e:
            r11 = r9 & 3072(0xc00, float:4.305E-42)
            if (r11 != 0) goto L81
            r11 = r26
            boolean r12 = r1.changed(r11)
            if (r12 == 0) goto L7d
            r12 = 2048(0x800, float:2.87E-42)
            goto L7f
        L7d:
            r12 = 1024(0x400, float:1.435E-42)
        L7f:
            r4 = r4 | r12
            goto L83
        L81:
            r11 = r26
        L83:
            r12 = r9 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L9c
            r12 = r10 & 16
            if (r12 != 0) goto L96
            r12 = r27
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L98
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L9a
        L96:
            r12 = r27
        L98:
            r13 = 8192(0x2000, float:1.148E-41)
        L9a:
            r4 = r4 | r13
            goto L9e
        L9c:
            r12 = r27
        L9e:
            r13 = r10 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto La6
            r4 = r4 | r14
            goto Lb8
        La6:
            r14 = r14 & r9
            if (r14 != 0) goto Lb8
            r14 = r28
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto Lb4
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb6
        Lb4:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb6:
            r4 = r4 | r15
            goto Lba
        Lb8:
            r14 = r28
        Lba:
            r15 = 1572864(0x180000, float:2.204052E-39)
            r15 = r15 & r9
            if (r15 != 0) goto Ld5
            r15 = r10 & 64
            if (r15 != 0) goto Lce
            r15 = r29
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto Ld0
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld2
        Lce:
            r15 = r29
        Ld0:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld2:
            r4 = r4 | r16
            goto Ld7
        Ld5:
            r15 = r29
        Ld7:
            r0 = r10 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le0
            r4 = r4 | r17
            goto Lf4
        Le0:
            r0 = r9 & r17
            if (r0 != 0) goto Lf4
            r0 = r30
            boolean r18 = r1.changedInstance(r0)
            if (r18 == 0) goto Lef
            r18 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf1
        Lef:
            r18 = 4194304(0x400000, float:5.877472E-39)
        Lf1:
            r4 = r4 | r18
            goto Lf6
        Lf4:
            r0 = r30
        Lf6:
            r18 = 4793491(0x492493, float:6.717112E-39)
            r0 = r4 & r18
            r3 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r3) goto L112
            boolean r0 = r1.getSkipping()
            if (r0 != 0) goto L107
            goto L112
        L107:
            r1.skipToGroupEnd()
            r2 = r23
            r3 = r7
            r4 = r11
            r6 = r14
            r7 = r15
            goto L1f1
        L112:
            r1.startDefaults()
            r0 = r9 & 1
            r18 = -57345(0xffffffffffff1fff, float:NaN)
            r3 = 3
            if (r0 == 0) goto L143
            boolean r0 = r1.getDefaultsInvalid()
            if (r0 == 0) goto L124
            goto L143
        L124:
            r1.skipToGroupEnd()
            r0 = r10 & 2
            if (r0 == 0) goto L12d
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        L12d:
            r0 = r10 & 16
            if (r0 == 0) goto L133
            r4 = r4 & r18
        L133:
            r0 = r10 & 64
            if (r0 == 0) goto L13b
            r0 = -3670017(0xffffffffffc7ffff, float:NaN)
            r4 = r4 & r0
        L13b:
            r0 = r23
            r2 = r11
            r6 = r14
            r8 = r15
        L140:
            r11 = r4
            r4 = r12
            goto L19c
        L143:
            if (r2 == 0) goto L14a
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            goto L14c
        L14a:
            r0 = r23
        L14c:
            r2 = r10 & 2
            r23 = r0
            r0 = 0
            if (r2 == 0) goto L15a
            androidx.compose.foundation.lazy.LazyListState r2 = androidx.compose.foundation.lazy.LazyListStateKt.rememberLazyListState(r0, r0, r1, r0, r3)
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
            r5 = r2
        L15a:
            if (r6 == 0) goto L166
            float r2 = (float) r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            androidx.compose.foundation.layout.PaddingValues r2 = androidx.compose.foundation.layout.PaddingKt.m674PaddingValues0680j_4(r2)
            r7 = r2
        L166:
            if (r8 == 0) goto L169
            r11 = r0
        L169:
            r0 = r10 & 16
            if (r0 == 0) goto L17e
            androidx.compose.foundation.layout.Arrangement r0 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            if (r11 != 0) goto L176
            androidx.compose.foundation.layout.Arrangement$Horizontal r0 = r0.getStart()
            goto L17a
        L176:
            androidx.compose.foundation.layout.Arrangement$Horizontal r0 = r0.getEnd()
        L17a:
            r2 = r4 & r18
            r12 = r0
            r4 = r2
        L17e:
            if (r13 == 0) goto L187
            androidx.compose.ui.Alignment$Companion r0 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r0 = r0.getTop()
            r14 = r0
        L187:
            r0 = r10 & 64
            if (r0 == 0) goto L13b
            androidx.compose.foundation.gestures.ScrollableDefaults r0 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE
            r2 = 6
            androidx.compose.foundation.gestures.FlingBehavior r0 = r0.flingBehavior(r1, r2)
            r2 = -3670017(0xffffffffffc7ffff, float:NaN)
            r4 = r4 & r2
            r8 = r0
            r2 = r11
            r6 = r14
            r0 = r23
            goto L140
        L19c:
            r1.endDefaults()
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L1ae
            r12 = -1
            java.lang.String r13 = "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:419)"
            r14 = 407929823(0x185083df, float:2.6949948E-24)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r11, r12, r13)
        L1ae:
            r12 = r11 & 14
            r12 = r12 | r17
            r13 = r11 & 112(0x70, float:1.57E-43)
            r12 = r12 | r13
            r13 = r11 & 896(0x380, float:1.256E-42)
            r12 = r12 | r13
            r13 = r11 & 7168(0x1c00, float:1.0045E-41)
            r12 = r12 | r13
            r13 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r11
            r12 = r12 | r13
            r13 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r11
            r12 = r12 | r13
            r13 = 3670016(0x380000, float:5.142788E-39)
            r13 = r13 & r11
            r12 = r12 | r13
            r13 = 234881024(0xe000000, float:1.5777218E-30)
            int r3 = r11 << 3
            r3 = r3 & r13
            r21 = r12 | r3
            r22 = 0
            r18 = 1
            r11 = r0
            r12 = r5
            r13 = r7
            r14 = r2
            r15 = r4
            r16 = r6
            r17 = r8
            r19 = r30
            r20 = r1
            LazyRow(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L1ec
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1ec:
            r12 = r4
            r3 = r7
            r7 = r8
            r4 = r2
            r2 = r0
        L1f1:
            androidx.compose.runtime.ScopeUpdateScope r11 = r1.endRestartGroup()
            if (r11 == 0) goto L20b
            androidx.compose.foundation.lazy.LazyDslKt$LazyRow$2 r13 = new androidx.compose.foundation.lazy.LazyDslKt$LazyRow$2
            r0 = r13
            r1 = r2
            r2 = r5
            r5 = r12
            r8 = r30
            r9 = r32
            r10 = r33
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r11.updateScope(r13)
        L20b:
            return
    }

    public static final void LazyRow(androidx.compose.ui.Modifier r29, androidx.compose.foundation.lazy.LazyListState r30, androidx.compose.foundation.layout.PaddingValues r31, boolean r32, androidx.compose.foundation.layout.Arrangement.Horizontal r33, androidx.compose.ui.Alignment.Vertical r34, androidx.compose.foundation.gestures.FlingBehavior r35, boolean r36, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.LazyListScope, kotlin.Unit> r37, androidx.compose.runtime.Composer r38, int r39, int r40) {
            r10 = r39
            r11 = r40
            r0 = -1724297413(0xffffffff99394f3b, float:-9.580276E-24)
            r1 = r38
            androidx.compose.runtime.Composer r1 = r1.startRestartGroup(r0)
            java.lang.String r2 = "C(LazyRow)P(4,6,1,5,3,8,2,7)301@14811L23,307@15162L15,311@15264L389:LazyDsl.kt#428nma"
            androidx.compose.runtime.ComposerKt.sourceInformation(r1, r2)
            r2 = r11 & 1
            if (r2 == 0) goto L1c
            r3 = r10 | 6
            r4 = r3
            r3 = r29
            goto L30
        L1c:
            r3 = r10 & 6
            if (r3 != 0) goto L2d
            r3 = r29
            boolean r4 = r1.changed(r3)
            if (r4 == 0) goto L2a
            r4 = 4
            goto L2b
        L2a:
            r4 = 2
        L2b:
            r4 = r4 | r10
            goto L30
        L2d:
            r3 = r29
            r4 = r10
        L30:
            r5 = r10 & 48
            if (r5 != 0) goto L49
            r5 = r11 & 2
            if (r5 != 0) goto L43
            r5 = r30
            boolean r6 = r1.changed(r5)
            if (r6 == 0) goto L45
            r6 = 32
            goto L47
        L43:
            r5 = r30
        L45:
            r6 = 16
        L47:
            r4 = r4 | r6
            goto L4b
        L49:
            r5 = r30
        L4b:
            r6 = r11 & 4
            if (r6 == 0) goto L52
            r4 = r4 | 384(0x180, float:5.38E-43)
            goto L65
        L52:
            r7 = r10 & 384(0x180, float:5.38E-43)
            if (r7 != 0) goto L65
            r7 = r31
            boolean r8 = r1.changed(r7)
            if (r8 == 0) goto L61
            r8 = 256(0x100, float:3.59E-43)
            goto L63
        L61:
            r8 = 128(0x80, float:1.8E-43)
        L63:
            r4 = r4 | r8
            goto L67
        L65:
            r7 = r31
        L67:
            r8 = r11 & 8
            if (r8 == 0) goto L6e
            r4 = r4 | 3072(0xc00, float:4.305E-42)
            goto L81
        L6e:
            r9 = r10 & 3072(0xc00, float:4.305E-42)
            if (r9 != 0) goto L81
            r9 = r32
            boolean r12 = r1.changed(r9)
            if (r12 == 0) goto L7d
            r12 = 2048(0x800, float:2.87E-42)
            goto L7f
        L7d:
            r12 = 1024(0x400, float:1.435E-42)
        L7f:
            r4 = r4 | r12
            goto L83
        L81:
            r9 = r32
        L83:
            r12 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r12 != 0) goto L9c
            r12 = r11 & 16
            if (r12 != 0) goto L96
            r12 = r33
            boolean r13 = r1.changed(r12)
            if (r13 == 0) goto L98
            r13 = 16384(0x4000, float:2.2959E-41)
            goto L9a
        L96:
            r12 = r33
        L98:
            r13 = 8192(0x2000, float:1.148E-41)
        L9a:
            r4 = r4 | r13
            goto L9e
        L9c:
            r12 = r33
        L9e:
            r13 = r11 & 32
            r14 = 196608(0x30000, float:2.75506E-40)
            if (r13 == 0) goto La6
            r4 = r4 | r14
            goto Lb8
        La6:
            r14 = r14 & r10
            if (r14 != 0) goto Lb8
            r14 = r34
            boolean r15 = r1.changed(r14)
            if (r15 == 0) goto Lb4
            r15 = 131072(0x20000, float:1.83671E-40)
            goto Lb6
        Lb4:
            r15 = 65536(0x10000, float:9.1835E-41)
        Lb6:
            r4 = r4 | r15
            goto Lba
        Lb8:
            r14 = r34
        Lba:
            r15 = 1572864(0x180000, float:2.204052E-39)
            r15 = r15 & r10
            if (r15 != 0) goto Ld5
            r15 = r11 & 64
            if (r15 != 0) goto Lce
            r15 = r35
            boolean r16 = r1.changed(r15)
            if (r16 == 0) goto Ld0
            r16 = 1048576(0x100000, float:1.469368E-39)
            goto Ld2
        Lce:
            r15 = r35
        Ld0:
            r16 = 524288(0x80000, float:7.34684E-40)
        Ld2:
            r4 = r4 | r16
            goto Ld7
        Ld5:
            r15 = r35
        Ld7:
            r0 = r11 & 128(0x80, float:1.8E-43)
            r17 = 12582912(0xc00000, float:1.7632415E-38)
            if (r0 == 0) goto Le2
            r4 = r4 | r17
            r3 = r36
            goto Lf5
        Le2:
            r17 = r10 & r17
            r3 = r36
            if (r17 != 0) goto Lf5
            boolean r17 = r1.changed(r3)
            if (r17 == 0) goto Lf1
            r17 = 8388608(0x800000, float:1.1754944E-38)
            goto Lf3
        Lf1:
            r17 = 4194304(0x400000, float:5.877472E-39)
        Lf3:
            r4 = r4 | r17
        Lf5:
            r3 = r11 & 256(0x100, float:3.59E-43)
            r17 = 100663296(0x6000000, float:2.4074124E-35)
            if (r3 == 0) goto Lfe
            r4 = r4 | r17
            goto L112
        Lfe:
            r3 = r10 & r17
            if (r3 != 0) goto L112
            r3 = r37
            boolean r17 = r1.changedInstance(r3)
            if (r17 == 0) goto L10d
            r17 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10f
        L10d:
            r17 = 33554432(0x2000000, float:9.403955E-38)
        L10f:
            r4 = r4 | r17
            goto L114
        L112:
            r3 = r37
        L114:
            r17 = 38347923(0x2492493, float:1.4777644E-37)
            r3 = r4 & r17
            r5 = 38347922(0x2492492, float:1.4777643E-37)
            if (r3 != r5) goto L135
            boolean r3 = r1.getSkipping()
            if (r3 != 0) goto L125
            goto L135
        L125:
            r1.skipToGroupEnd()
            r2 = r29
            r3 = r30
            r6 = r7
            r4 = r9
            r5 = r12
            r8 = r14
            r7 = r15
            r9 = r36
            goto L22c
        L135:
            r1.startDefaults()
            r3 = r10 & 1
            r5 = -3670017(0xffffffffffc7ffff, float:NaN)
            r17 = -57345(0xffffffffffff1fff, float:NaN)
            if (r3 == 0) goto L16a
            boolean r3 = r1.getDefaultsInvalid()
            if (r3 == 0) goto L149
            goto L16a
        L149:
            r1.skipToGroupEnd()
            r0 = r11 & 2
            if (r0 == 0) goto L152
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
        L152:
            r0 = r11 & 16
            if (r0 == 0) goto L158
            r4 = r4 & r17
        L158:
            r0 = r11 & 64
            if (r0 == 0) goto L15d
            r4 = r4 & r5
        L15d:
            r2 = r29
            r3 = r30
            r0 = r36
            r6 = r7
            r5 = r9
            r7 = r12
            r8 = r14
            r9 = r15
            goto L1c9
        L16a:
            if (r2 == 0) goto L171
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r2 = (androidx.compose.ui.Modifier) r2
            goto L173
        L171:
            r2 = r29
        L173:
            r3 = r11 & 2
            r5 = 0
            if (r3 == 0) goto L180
            r3 = 3
            androidx.compose.foundation.lazy.LazyListState r3 = androidx.compose.foundation.lazy.LazyListStateKt.rememberLazyListState(r5, r5, r1, r5, r3)
            r4 = r4 & (-113(0xffffffffffffff8f, float:NaN))
            goto L182
        L180:
            r3 = r30
        L182:
            if (r6 == 0) goto L18e
            float r6 = (float) r5
            float r6 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r6)
            androidx.compose.foundation.layout.PaddingValues r6 = androidx.compose.foundation.layout.PaddingKt.m674PaddingValues0680j_4(r6)
            goto L18f
        L18e:
            r6 = r7
        L18f:
            if (r8 == 0) goto L192
            goto L193
        L192:
            r5 = r9
        L193:
            r7 = r11 & 16
            if (r7 == 0) goto L1a7
            androidx.compose.foundation.layout.Arrangement r7 = androidx.compose.foundation.layout.Arrangement.INSTANCE
            if (r5 != 0) goto L1a0
            androidx.compose.foundation.layout.Arrangement$Horizontal r7 = r7.getStart()
            goto L1a4
        L1a0:
            androidx.compose.foundation.layout.Arrangement$Horizontal r7 = r7.getEnd()
        L1a4:
            r4 = r4 & r17
            goto L1a8
        L1a7:
            r7 = r12
        L1a8:
            if (r13 == 0) goto L1b1
            androidx.compose.ui.Alignment$Companion r8 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment$Vertical r8 = r8.getTop()
            goto L1b2
        L1b1:
            r8 = r14
        L1b2:
            r9 = r11 & 64
            if (r9 == 0) goto L1c2
            androidx.compose.foundation.gestures.ScrollableDefaults r9 = androidx.compose.foundation.gestures.ScrollableDefaults.INSTANCE
            r12 = 6
            androidx.compose.foundation.gestures.FlingBehavior r9 = r9.flingBehavior(r1, r12)
            r12 = -3670017(0xffffffffffc7ffff, float:NaN)
            r4 = r4 & r12
            goto L1c3
        L1c2:
            r9 = r15
        L1c3:
            if (r0 == 0) goto L1c7
            r0 = 1
            goto L1c9
        L1c7:
            r0 = r36
        L1c9:
            r1.endDefaults()
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L1db
            r12 = -1
            java.lang.String r13 = "androidx.compose.foundation.lazy.LazyRow (LazyDsl.kt:310)"
            r14 = -1724297413(0xffffffff99394f3b, float:-9.580276E-24)
            androidx.compose.runtime.ComposerKt.traceEventStart(r14, r4, r12, r13)
        L1db:
            r12 = r4 & 14
            r12 = r12 | 24576(0x6000, float:3.4438E-41)
            r13 = r4 & 112(0x70, float:1.57E-43)
            r12 = r12 | r13
            r13 = r4 & 896(0x380, float:1.256E-42)
            r12 = r12 | r13
            r13 = r4 & 7168(0x1c00, float:1.0045E-41)
            r12 = r12 | r13
            int r13 = r4 >> 3
            r14 = 458752(0x70000, float:6.42848E-40)
            r14 = r14 & r13
            r12 = r12 | r14
            r14 = 3670016(0x380000, float:5.142788E-39)
            r13 = r13 & r14
            r26 = r12 | r13
            int r12 = r4 >> 15
            r12 = r12 & 14
            int r13 = r4 >> 9
            r13 = r13 & 112(0x70, float:1.57E-43)
            r12 = r12 | r13
            int r4 = r4 >> 18
            r4 = r4 & 896(0x380, float:1.256E-42)
            r27 = r12 | r4
            r28 = 896(0x380, float:1.256E-42)
            r16 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r12 = r2
            r13 = r3
            r14 = r6
            r15 = r5
            r17 = r9
            r18 = r0
            r22 = r8
            r23 = r7
            r24 = r37
            r25 = r1
            androidx.compose.foundation.lazy.LazyListKt.LazyList(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            boolean r4 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r4 == 0) goto L228
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L228:
            r4 = r5
            r5 = r7
            r7 = r9
            r9 = r0
        L22c:
            androidx.compose.runtime.ScopeUpdateScope r12 = r1.endRestartGroup()
            if (r12 == 0) goto L248
            androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1 r13 = new androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
            r0 = r13
            r1 = r2
            r2 = r3
            r3 = r6
            r6 = r8
            r8 = r9
            r9 = r37
            r10 = r39
            r11 = r40
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            kotlin.jvm.functions.Function2 r13 = (kotlin.jvm.functions.Function2) r13
            r12.updateScope(r13)
        L248:
            return
    }

    public static final <T> void items(androidx.compose.foundation.lazy.LazyListScope r2, java.util.List<? extends T> r3, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> r4, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> r5, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.lazy.LazyItemScope, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r6) {
            int r0 = r3.size()
            if (r4 == 0) goto Le
            androidx.compose.foundation.lazy.LazyDslKt$items$2 r1 = new androidx.compose.foundation.lazy.LazyDslKt$items$2
            r1.<init>(r4, r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto Lf
        Le:
            r1 = 0
        Lf:
            androidx.compose.foundation.lazy.LazyDslKt$items$3 r4 = new androidx.compose.foundation.lazy.LazyDslKt$items$3
            r4.<init>(r5, r3)
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            androidx.compose.foundation.lazy.LazyDslKt$items$4 r5 = new androidx.compose.foundation.lazy.LazyDslKt$items$4
            r5.<init>(r6, r3)
            r3 = -632812321(0xffffffffda480cdf, float:-1.4077287E16)
            r6 = 1
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r3, r6, r5)
            kotlin.jvm.functions.Function4 r3 = (kotlin.jvm.functions.Function4) r3
            r2.items(r0, r1, r4, r3)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    public static final /* synthetic */ <T> void items(androidx.compose.foundation.lazy.LazyListScope r3, java.util.List<? extends T> r4, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> r5, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.lazy.LazyItemScope, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r6) {
            androidx.compose.foundation.lazy.LazyDslKt$items$1 r0 = androidx.compose.foundation.lazy.LazyDslKt$items$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            int r1 = r4.size()
            if (r5 == 0) goto L12
            androidx.compose.foundation.lazy.LazyDslKt$items$2 r2 = new androidx.compose.foundation.lazy.LazyDslKt$items$2
            r2.<init>(r5, r4)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            goto L13
        L12:
            r2 = 0
        L13:
            androidx.compose.foundation.lazy.LazyDslKt$items$3 r5 = new androidx.compose.foundation.lazy.LazyDslKt$items$3
            r5.<init>(r0, r4)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.foundation.lazy.LazyDslKt$items$4 r0 = new androidx.compose.foundation.lazy.LazyDslKt$items$4
            r0.<init>(r6, r4)
            r4 = -632812321(0xffffffffda480cdf, float:-1.4077287E16)
            r6 = 1
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r4, r6, r0)
            kotlin.jvm.functions.Function4 r4 = (kotlin.jvm.functions.Function4) r4
            r3.items(r1, r2, r5, r4)
            return
    }

    public static final <T> void items(androidx.compose.foundation.lazy.LazyListScope r2, T[] r3, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> r4, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> r5, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.lazy.LazyItemScope, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r6) {
            int r0 = r3.length
            if (r4 == 0) goto Lb
            androidx.compose.foundation.lazy.LazyDslKt$items$6 r1 = new androidx.compose.foundation.lazy.LazyDslKt$items$6
            r1.<init>(r4, r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            androidx.compose.foundation.lazy.LazyDslKt$items$7 r4 = new androidx.compose.foundation.lazy.LazyDslKt$items$7
            r4.<init>(r5, r3)
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            androidx.compose.foundation.lazy.LazyDslKt$items$8 r5 = new androidx.compose.foundation.lazy.LazyDslKt$items$8
            r5.<init>(r6, r3)
            r3 = -1043393750(0xffffffffc1cf132a, float:-25.884357)
            r6 = 1
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r3, r6, r5)
            kotlin.jvm.functions.Function4 r3 = (kotlin.jvm.functions.Function4) r3
            r2.items(r0, r1, r4, r3)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    public static final /* synthetic */ <T> void items(androidx.compose.foundation.lazy.LazyListScope r3, T[] r4, kotlin.jvm.functions.Function1<? super T, ? extends java.lang.Object> r5, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.lazy.LazyItemScope, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r6) {
            androidx.compose.foundation.lazy.LazyDslKt$items$5 r0 = androidx.compose.foundation.lazy.LazyDslKt$items$5.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            int r1 = r4.length
            if (r5 == 0) goto Lf
            androidx.compose.foundation.lazy.LazyDslKt$items$6 r2 = new androidx.compose.foundation.lazy.LazyDslKt$items$6
            r2.<init>(r5, r4)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            goto L10
        Lf:
            r2 = 0
        L10:
            androidx.compose.foundation.lazy.LazyDslKt$items$7 r5 = new androidx.compose.foundation.lazy.LazyDslKt$items$7
            r5.<init>(r0, r4)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.foundation.lazy.LazyDslKt$items$8 r0 = new androidx.compose.foundation.lazy.LazyDslKt$items$8
            r0.<init>(r6, r4)
            r4 = -1043393750(0xffffffffc1cf132a, float:-25.884357)
            r6 = 1
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r4, r6, r0)
            kotlin.jvm.functions.Function4 r4 = (kotlin.jvm.functions.Function4) r4
            r3.items(r1, r2, r5, r4)
            return
    }

    public static /* synthetic */ void items$default(androidx.compose.foundation.lazy.LazyListScope r1, java.util.List r2, kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function1 r4, kotlin.jvm.functions.Function4 r5, int r6, java.lang.Object r7) {
            r7 = r6 & 2
            r0 = 0
            if (r7 == 0) goto L6
            r3 = r0
        L6:
            r6 = r6 & 4
            if (r6 == 0) goto Le
            androidx.compose.foundation.lazy.LazyDslKt$items$1 r4 = androidx.compose.foundation.lazy.LazyDslKt$items$1.INSTANCE
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
        Le:
            int r6 = r2.size()
            if (r3 == 0) goto L1c
            androidx.compose.foundation.lazy.LazyDslKt$items$2 r7 = new androidx.compose.foundation.lazy.LazyDslKt$items$2
            r7.<init>(r3, r2)
            r0 = r7
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
        L1c:
            androidx.compose.foundation.lazy.LazyDslKt$items$3 r3 = new androidx.compose.foundation.lazy.LazyDslKt$items$3
            r3.<init>(r4, r2)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.foundation.lazy.LazyDslKt$items$4 r4 = new androidx.compose.foundation.lazy.LazyDslKt$items$4
            r4.<init>(r5, r2)
            r2 = -632812321(0xffffffffda480cdf, float:-1.4077287E16)
            r5 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r2, r5, r4)
            kotlin.jvm.functions.Function4 r2 = (kotlin.jvm.functions.Function4) r2
            r1.items(r6, r0, r3, r2)
            return
    }

    public static /* synthetic */ void items$default(androidx.compose.foundation.lazy.LazyListScope r1, java.util.List r2, kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function4 r4, int r5, java.lang.Object r6) {
            r5 = r5 & 2
            r6 = 0
            if (r5 == 0) goto L6
            r3 = r6
        L6:
            androidx.compose.foundation.lazy.LazyDslKt$items$1 r5 = androidx.compose.foundation.lazy.LazyDslKt$items$1.INSTANCE
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            int r0 = r2.size()
            if (r3 == 0) goto L17
            androidx.compose.foundation.lazy.LazyDslKt$items$2 r6 = new androidx.compose.foundation.lazy.LazyDslKt$items$2
            r6.<init>(r3, r2)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
        L17:
            androidx.compose.foundation.lazy.LazyDslKt$items$3 r3 = new androidx.compose.foundation.lazy.LazyDslKt$items$3
            r3.<init>(r5, r2)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.foundation.lazy.LazyDslKt$items$4 r5 = new androidx.compose.foundation.lazy.LazyDslKt$items$4
            r5.<init>(r4, r2)
            r2 = -632812321(0xffffffffda480cdf, float:-1.4077287E16)
            r4 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r2, r4, r5)
            kotlin.jvm.functions.Function4 r2 = (kotlin.jvm.functions.Function4) r2
            r1.items(r0, r6, r3, r2)
            return
    }

    public static /* synthetic */ void items$default(androidx.compose.foundation.lazy.LazyListScope r1, java.lang.Object[] r2, kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function1 r4, kotlin.jvm.functions.Function4 r5, int r6, java.lang.Object r7) {
            r7 = r6 & 2
            r0 = 0
            if (r7 == 0) goto L6
            r3 = r0
        L6:
            r6 = r6 & 4
            if (r6 == 0) goto Le
            androidx.compose.foundation.lazy.LazyDslKt$items$5 r4 = androidx.compose.foundation.lazy.LazyDslKt$items$5.INSTANCE
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
        Le:
            int r6 = r2.length
            if (r3 == 0) goto L19
            androidx.compose.foundation.lazy.LazyDslKt$items$6 r7 = new androidx.compose.foundation.lazy.LazyDslKt$items$6
            r7.<init>(r3, r2)
            r0 = r7
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
        L19:
            androidx.compose.foundation.lazy.LazyDslKt$items$7 r3 = new androidx.compose.foundation.lazy.LazyDslKt$items$7
            r3.<init>(r4, r2)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.foundation.lazy.LazyDslKt$items$8 r4 = new androidx.compose.foundation.lazy.LazyDslKt$items$8
            r4.<init>(r5, r2)
            r2 = -1043393750(0xffffffffc1cf132a, float:-25.884357)
            r5 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r2, r5, r4)
            kotlin.jvm.functions.Function4 r2 = (kotlin.jvm.functions.Function4) r2
            r1.items(r6, r0, r3, r2)
            return
    }

    public static /* synthetic */ void items$default(androidx.compose.foundation.lazy.LazyListScope r1, java.lang.Object[] r2, kotlin.jvm.functions.Function1 r3, kotlin.jvm.functions.Function4 r4, int r5, java.lang.Object r6) {
            r5 = r5 & 2
            r6 = 0
            if (r5 == 0) goto L6
            r3 = r6
        L6:
            androidx.compose.foundation.lazy.LazyDslKt$items$5 r5 = androidx.compose.foundation.lazy.LazyDslKt$items$5.INSTANCE
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            int r0 = r2.length
            if (r3 == 0) goto L14
            androidx.compose.foundation.lazy.LazyDslKt$items$6 r6 = new androidx.compose.foundation.lazy.LazyDslKt$items$6
            r6.<init>(r3, r2)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
        L14:
            androidx.compose.foundation.lazy.LazyDslKt$items$7 r3 = new androidx.compose.foundation.lazy.LazyDslKt$items$7
            r3.<init>(r5, r2)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.foundation.lazy.LazyDslKt$items$8 r5 = new androidx.compose.foundation.lazy.LazyDslKt$items$8
            r5.<init>(r4, r2)
            r2 = -1043393750(0xffffffffc1cf132a, float:-25.884357)
            r4 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r2, r4, r5)
            kotlin.jvm.functions.Function4 r2 = (kotlin.jvm.functions.Function4) r2
            r1.items(r0, r6, r3, r2)
            return
    }

    public static final <T> void itemsIndexed(androidx.compose.foundation.lazy.LazyListScope r2, java.util.List<? extends T> r3, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends java.lang.Object> r4, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends java.lang.Object> r5, kotlin.jvm.functions.Function5<? super androidx.compose.foundation.lazy.LazyItemScope, ? super java.lang.Integer, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r6) {
            int r0 = r3.size()
            if (r4 == 0) goto Le
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$2 r1 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$2
            r1.<init>(r4, r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto Lf
        Le:
            r1 = 0
        Lf:
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$3 r4 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$3
            r4.<init>(r5, r3)
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$4 r5 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$4
            r5.<init>(r6, r3)
            r3 = -1091073711(0xffffffffbef78951, float:-0.48346952)
            r6 = 1
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r3, r6, r5)
            kotlin.jvm.functions.Function4 r3 = (kotlin.jvm.functions.Function4) r3
            r2.items(r0, r1, r4, r3)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    public static final /* synthetic */ <T> void itemsIndexed(androidx.compose.foundation.lazy.LazyListScope r3, java.util.List<? extends T> r4, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends java.lang.Object> r5, kotlin.jvm.functions.Function5<? super androidx.compose.foundation.lazy.LazyItemScope, ? super java.lang.Integer, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r6) {
            int r0 = r4.size()
            if (r5 == 0) goto Le
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$2 r1 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$2
            r1.<init>(r5, r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto Lf
        Le:
            r1 = 0
        Lf:
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$$inlined$itemsIndexed$default$1 r5 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$$inlined$itemsIndexed$default$1
            r5.<init>(r4)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$4 r2 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$4
            r2.<init>(r6, r4)
            r4 = -1091073711(0xffffffffbef78951, float:-0.48346952)
            r6 = 1
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r4, r6, r2)
            kotlin.jvm.functions.Function4 r4 = (kotlin.jvm.functions.Function4) r4
            r3.items(r0, r1, r5, r4)
            return
    }

    public static final <T> void itemsIndexed(androidx.compose.foundation.lazy.LazyListScope r2, T[] r3, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends java.lang.Object> r4, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends java.lang.Object> r5, kotlin.jvm.functions.Function5<? super androidx.compose.foundation.lazy.LazyItemScope, ? super java.lang.Integer, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r6) {
            int r0 = r3.length
            if (r4 == 0) goto Lb
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$6 r1 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$6
            r1.<init>(r4, r3)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$7 r4 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$7
            r4.<init>(r5, r3)
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$8 r5 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$8
            r5.<init>(r6, r3)
            r3 = 1600639390(0x5f67d19e, float:1.6704306E19)
            r6 = 1
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r3, r6, r5)
            kotlin.jvm.functions.Function4 r3 = (kotlin.jvm.functions.Function4) r3
            r2.items(r0, r1, r4, r3)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use the non deprecated overload")
    public static final /* synthetic */ <T> void itemsIndexed(androidx.compose.foundation.lazy.LazyListScope r3, T[] r4, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super T, ? extends java.lang.Object> r5, kotlin.jvm.functions.Function5<? super androidx.compose.foundation.lazy.LazyItemScope, ? super java.lang.Integer, ? super T, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r6) {
            int r0 = r4.length
            if (r5 == 0) goto Lb
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$6 r1 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$6
            r1.<init>(r5, r4)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto Lc
        Lb:
            r1 = 0
        Lc:
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$$inlined$itemsIndexed$default$2 r5 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$$inlined$itemsIndexed$default$2
            r5.<init>(r4)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$8 r2 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$8
            r2.<init>(r6, r4)
            r4 = 1600639390(0x5f67d19e, float:1.6704306E19)
            r6 = 1
            androidx.compose.runtime.internal.ComposableLambda r4 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r4, r6, r2)
            kotlin.jvm.functions.Function4 r4 = (kotlin.jvm.functions.Function4) r4
            r3.items(r0, r1, r5, r4)
            return
    }

    public static /* synthetic */ void itemsIndexed$default(androidx.compose.foundation.lazy.LazyListScope r1, java.util.List r2, kotlin.jvm.functions.Function2 r3, kotlin.jvm.functions.Function2 r4, kotlin.jvm.functions.Function5 r5, int r6, java.lang.Object r7) {
            r7 = r6 & 2
            r0 = 0
            if (r7 == 0) goto L6
            r3 = r0
        L6:
            r6 = r6 & 4
            if (r6 == 0) goto Le
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$1 r4 = androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$1.INSTANCE
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
        Le:
            int r6 = r2.size()
            if (r3 == 0) goto L1c
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$2 r7 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$2
            r7.<init>(r3, r2)
            r0 = r7
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
        L1c:
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$3 r3 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$3
            r3.<init>(r4, r2)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$4 r4 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$4
            r4.<init>(r5, r2)
            r2 = -1091073711(0xffffffffbef78951, float:-0.48346952)
            r5 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r2, r5, r4)
            kotlin.jvm.functions.Function4 r2 = (kotlin.jvm.functions.Function4) r2
            r1.items(r6, r0, r3, r2)
            return
    }

    public static /* synthetic */ void itemsIndexed$default(androidx.compose.foundation.lazy.LazyListScope r1, java.util.List r2, kotlin.jvm.functions.Function2 r3, kotlin.jvm.functions.Function5 r4, int r5, java.lang.Object r6) {
            r5 = r5 & 2
            r6 = 0
            if (r5 == 0) goto L6
            r3 = r6
        L6:
            int r5 = r2.size()
            if (r3 == 0) goto L13
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$2 r6 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$2
            r6.<init>(r3, r2)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
        L13:
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$$inlined$itemsIndexed$default$1 r3 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$$inlined$itemsIndexed$default$1
            r3.<init>(r2)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$4 r0 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$4
            r0.<init>(r4, r2)
            r2 = -1091073711(0xffffffffbef78951, float:-0.48346952)
            r4 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r2, r4, r0)
            kotlin.jvm.functions.Function4 r2 = (kotlin.jvm.functions.Function4) r2
            r1.items(r5, r6, r3, r2)
            return
    }

    public static /* synthetic */ void itemsIndexed$default(androidx.compose.foundation.lazy.LazyListScope r1, java.lang.Object[] r2, kotlin.jvm.functions.Function2 r3, kotlin.jvm.functions.Function2 r4, kotlin.jvm.functions.Function5 r5, int r6, java.lang.Object r7) {
            r7 = r6 & 2
            r0 = 0
            if (r7 == 0) goto L6
            r3 = r0
        L6:
            r6 = r6 & 4
            if (r6 == 0) goto Le
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$5 r4 = androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$5.INSTANCE
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
        Le:
            int r6 = r2.length
            if (r3 == 0) goto L19
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$6 r7 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$6
            r7.<init>(r3, r2)
            r0 = r7
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
        L19:
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$7 r3 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$7
            r3.<init>(r4, r2)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$8 r4 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$8
            r4.<init>(r5, r2)
            r2 = 1600639390(0x5f67d19e, float:1.6704306E19)
            r5 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r2, r5, r4)
            kotlin.jvm.functions.Function4 r2 = (kotlin.jvm.functions.Function4) r2
            r1.items(r6, r0, r3, r2)
            return
    }

    public static /* synthetic */ void itemsIndexed$default(androidx.compose.foundation.lazy.LazyListScope r1, java.lang.Object[] r2, kotlin.jvm.functions.Function2 r3, kotlin.jvm.functions.Function5 r4, int r5, java.lang.Object r6) {
            r5 = r5 & 2
            r6 = 0
            if (r5 == 0) goto L6
            r3 = r6
        L6:
            int r5 = r2.length
            if (r3 == 0) goto L10
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$6 r6 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$6
            r6.<init>(r3, r2)
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
        L10:
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$$inlined$itemsIndexed$default$2 r3 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$$inlined$itemsIndexed$default$2
            r3.<init>(r2)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$8 r0 = new androidx.compose.foundation.lazy.LazyDslKt$itemsIndexed$8
            r0.<init>(r4, r2)
            r2 = 1600639390(0x5f67d19e, float:1.6704306E19)
            r4 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r2, r4, r0)
            kotlin.jvm.functions.Function4 r2 = (kotlin.jvm.functions.Function4) r2
            r1.items(r5, r6, r3, r2)
            return
    }
}
