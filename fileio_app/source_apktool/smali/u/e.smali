.class public final synthetic Lu/e;
.super LD1/g;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic l:Lu/i;

.field public final synthetic m:Lq0/Z;

.field public final synthetic n:LD1/j;


# direct methods
.method public constructor <init>(Lu/i;Lq0/Z;Lkotlin/jvm/functions/Function0;)V
    .locals 6

    .line 1
    iput-object p1, p0, Lu/e;->l:Lu/i;

    .line 2
    .line 3
    iput-object p2, p0, Lu/e;->m:Lq0/Z;

    .line 4
    .line 5
    check-cast p3, LD1/j;

    .line 6
    .line 7
    iput-object p3, p0, Lu/e;->n:LD1/j;

    .line 8
    .line 9
    const-class v2, LD1/h;

    .line 10
    .line 11
    const-string v3, "localRect"

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    const-string v4, "bringChildIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;"

    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    move-object v0, p0

    .line 18
    invoke-direct/range {v0 .. v5}, LD1/g;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, Lu/e;->n:LD1/j;

    .line 2
    .line 3
    iget-object v1, p0, Lu/e;->m:Lq0/Z;

    .line 4
    .line 5
    iget-object v2, p0, Lu/e;->l:Lu/i;

    .line 6
    .line 7
    invoke-static {v2, v1, v0}, Lu/i;->w0(Lu/i;Lq0/Z;Lkotlin/jvm/functions/Function0;)LY/e;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
