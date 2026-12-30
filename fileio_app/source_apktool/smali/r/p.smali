.class public final Lr/p;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:[Lo0/M;

.field public final synthetic f:Ljava/util/List;

.field public final synthetic g:Lo0/G;

.field public final synthetic h:LD1/r;

.field public final synthetic i:LD1/r;

.field public final synthetic j:Lr/q;


# direct methods
.method public constructor <init>([Lo0/M;Ljava/util/List;Lo0/G;LD1/r;LD1/r;Lr/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr/p;->e:[Lo0/M;

    .line 2
    .line 3
    iput-object p2, p0, Lr/p;->f:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lr/p;->g:Lo0/G;

    .line 6
    .line 7
    iput-object p4, p0, Lr/p;->h:LD1/r;

    .line 8
    .line 9
    iput-object p5, p0, Lr/p;->i:LD1/r;

    .line 10
    .line 11
    iput-object p6, p0, Lr/p;->j:Lr/q;

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, Lo0/L;

    .line 2
    .line 3
    iget-object v7, p0, Lr/p;->e:[Lo0/M;

    .line 4
    .line 5
    array-length v8, v7

    .line 6
    const/4 v0, 0x0

    .line 7
    move v9, v0

    .line 8
    :goto_0
    if-ge v9, v8, :cond_0

    .line 9
    .line 10
    aget-object v1, v7, v9

    .line 11
    .line 12
    add-int/lit8 v10, v0, 0x1

    .line 13
    .line 14
    const-string v2, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable"

    .line 15
    .line 16
    invoke-static {v1, v2}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object v2, p0, Lr/p;->f:Ljava/util/List;

    .line 20
    .line 21
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    move-object v2, v0

    .line 26
    check-cast v2, Lo0/D;

    .line 27
    .line 28
    iget-object v0, p0, Lr/p;->g:Lo0/G;

    .line 29
    .line 30
    invoke-interface {v0}, Lo0/m;->getLayoutDirection()LL0/k;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    iget-object v0, p0, Lr/p;->h:LD1/r;

    .line 35
    .line 36
    iget v4, v0, LD1/r;->d:I

    .line 37
    .line 38
    iget-object v0, p0, Lr/p;->i:LD1/r;

    .line 39
    .line 40
    iget v5, v0, LD1/r;->d:I

    .line 41
    .line 42
    iget-object v0, p0, Lr/p;->j:Lr/q;

    .line 43
    .line 44
    iget-object v6, v0, Lr/q;->a:LS/i;

    .line 45
    .line 46
    move-object v0, p1

    .line 47
    invoke-static/range {v0 .. v6}, Lr/n;->b(Lo0/L;Lo0/M;Lo0/D;LL0/k;IILS/i;)V

    .line 48
    .line 49
    .line 50
    add-int/lit8 v9, v9, 0x1

    .line 51
    .line 52
    move v0, v10

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 55
    .line 56
    return-object p1
.end method
