package androidx.compose.ui.platform;
/* compiled from: AndroidComposeView.android.kt */
@kotlin.Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002Bc\u0012\\\u0010\u0003\u001aX\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\u0002\u0010\u0011J;\u0010\u001b\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0017\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0014H\u0016J\u0018\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0014H\u0016R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u0016X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000Rd\u0010\u0003\u001aX\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012$\u0012\"\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, d2 = {"Landroidx/compose/ui/platform/DragAndDropModifierOnDragListener;", "Landroid/view/View$OnDragListener;", "Landroidx/compose/ui/draganddrop/DragAndDropManager;", "startDrag", "Lkotlin/Function3;", "Landroidx/compose/ui/draganddrop/DragAndDropTransferData;", "Lkotlin/ParameterName;", "name", "transferData", "Landroidx/compose/ui/geometry/Size;", "decorationSize", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "Lkotlin/ExtensionFunctionType;", "drawDragDecoration", "", "(Lkotlin/jvm/functions/Function3;)V", "interestedNodes", "Landroidx/collection/ArraySet;", "Landroidx/compose/ui/draganddrop/DragAndDropModifierNode;", "modifier", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "rootDragAndDropNode", "Landroidx/compose/ui/draganddrop/DragAndDropNode;", "drag", "drag-12SF9DM", "(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z", "isInterestedNode", "node", "onDrag", "view", "Landroid/view/View;", "event", "Landroid/view/DragEvent;", "registerNodeInterest", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class DragAndDropModifierOnDragListener implements android.view.View.OnDragListener, androidx.compose.ui.draganddrop.DragAndDropManager {
    private final androidx.collection.ArraySet<androidx.compose.ui.draganddrop.DragAndDropModifierNode> interestedNodes;
    private final androidx.compose.ui.Modifier modifier;
    private final androidx.compose.ui.draganddrop.DragAndDropNode rootDragAndDropNode;
    private final kotlin.jvm.functions.Function3<androidx.compose.ui.draganddrop.DragAndDropTransferData, androidx.compose.ui.geometry.Size, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>, java.lang.Boolean> startDrag;

    public DragAndDropModifierOnDragListener(kotlin.jvm.functions.Function3<? super androidx.compose.ui.draganddrop.DragAndDropTransferData, ? super androidx.compose.ui.geometry.Size, ? super kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>, java.lang.Boolean> r4) {
            r3 = this;
            r3.<init>()
            r3.startDrag = r4
            androidx.compose.ui.draganddrop.DragAndDropNode r4 = new androidx.compose.ui.draganddrop.DragAndDropNode
            androidx.compose.ui.platform.DragAndDropModifierOnDragListener$rootDragAndDropNode$1 r0 = androidx.compose.ui.platform.DragAndDropModifierOnDragListener$rootDragAndDropNode$1.INSTANCE
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r4.<init>(r0)
            r3.rootDragAndDropNode = r4
            androidx.collection.ArraySet r4 = new androidx.collection.ArraySet
            r0 = 1
            r1 = 0
            r2 = 0
            r4.<init>(r2, r0, r1)
            r3.interestedNodes = r4
            androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1 r4 = new androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
            r4.<init>(r3)
            androidx.compose.ui.Modifier r4 = (androidx.compose.ui.Modifier) r4
            r3.modifier = r4
            return
    }

    public static final /* synthetic */ androidx.compose.ui.draganddrop.DragAndDropNode access$getRootDragAndDropNode$p(androidx.compose.ui.platform.DragAndDropModifierOnDragListener r0) {
            androidx.compose.ui.draganddrop.DragAndDropNode r0 = r0.rootDragAndDropNode
            return r0
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropManager
    /* renamed from: drag-12SF9DM */
    public boolean mo3470drag12SF9DM(androidx.compose.ui.draganddrop.DragAndDropTransferData r2, long r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit> r5) {
            r1 = this;
            kotlin.jvm.functions.Function3<androidx.compose.ui.draganddrop.DragAndDropTransferData, androidx.compose.ui.geometry.Size, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>, java.lang.Boolean> r0 = r1.startDrag
            androidx.compose.ui.geometry.Size r3 = androidx.compose.ui.geometry.Size.m3656boximpl(r3)
            java.lang.Object r2 = r0.invoke(r2, r3, r5)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            return r2
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropManager
    public androidx.compose.ui.Modifier getModifier() {
            r1 = this;
            androidx.compose.ui.Modifier r0 = r1.modifier
            return r0
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropManager
    public boolean isInterestedNode(androidx.compose.ui.draganddrop.DragAndDropModifierNode r2) {
            r1 = this;
            androidx.collection.ArraySet<androidx.compose.ui.draganddrop.DragAndDropModifierNode> r0 = r1.interestedNodes
            boolean r2 = r0.contains(r2)
            return r2
    }

    @Override // android.view.View.OnDragListener
    public boolean onDrag(android.view.View r3, android.view.DragEvent r4) {
            r2 = this;
            androidx.compose.ui.draganddrop.DragAndDropEvent r3 = new androidx.compose.ui.draganddrop.DragAndDropEvent
            r3.<init>(r4)
            int r4 = r4.getAction()
            r0 = 0
            switch(r4) {
                case 1: goto L2d;
                case 2: goto L27;
                case 3: goto L20;
                case 4: goto L1a;
                case 5: goto L14;
                case 6: goto Le;
                default: goto Ld;
            }
        Ld:
            goto L4b
        Le:
            androidx.compose.ui.draganddrop.DragAndDropNode r4 = r2.rootDragAndDropNode
            r4.onExited(r3)
            goto L4b
        L14:
            androidx.compose.ui.draganddrop.DragAndDropNode r4 = r2.rootDragAndDropNode
            r4.onEntered(r3)
            goto L4b
        L1a:
            androidx.compose.ui.draganddrop.DragAndDropNode r4 = r2.rootDragAndDropNode
            r4.onEnded(r3)
            goto L4b
        L20:
            androidx.compose.ui.draganddrop.DragAndDropNode r4 = r2.rootDragAndDropNode
            boolean r0 = r4.onDrop(r3)
            goto L4b
        L27:
            androidx.compose.ui.draganddrop.DragAndDropNode r4 = r2.rootDragAndDropNode
            r4.onMoved(r3)
            goto L4b
        L2d:
            androidx.compose.ui.draganddrop.DragAndDropNode r4 = r2.rootDragAndDropNode
            boolean r0 = r4.acceptDragAndDropTransfer(r3)
            androidx.collection.ArraySet<androidx.compose.ui.draganddrop.DragAndDropModifierNode> r4 = r2.interestedNodes
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L3b:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L4b
            java.lang.Object r1 = r4.next()
            androidx.compose.ui.draganddrop.DragAndDropModifierNode r1 = (androidx.compose.ui.draganddrop.DragAndDropModifierNode) r1
            r1.onStarted(r3)
            goto L3b
        L4b:
            return r0
    }

    @Override // androidx.compose.ui.draganddrop.DragAndDropManager
    public void registerNodeInterest(androidx.compose.ui.draganddrop.DragAndDropModifierNode r2) {
            r1 = this;
            androidx.collection.ArraySet<androidx.compose.ui.draganddrop.DragAndDropModifierNode> r0 = r1.interestedNodes
            r0.add(r2)
            return
    }
}
