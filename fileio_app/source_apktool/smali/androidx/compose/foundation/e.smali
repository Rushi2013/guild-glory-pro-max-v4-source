.class public final Landroidx/compose/foundation/e;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic e:Ln/o0;

.field public final synthetic f:Z

.field public final synthetic g:Lp/m;

.field public final synthetic h:Z


# direct methods
.method public constructor <init>(Ln/o0;ZLp/m;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/e;->e:Ln/o0;

    .line 2
    .line 3
    iput-boolean p2, p0, Landroidx/compose/foundation/e;->f:Z

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/e;->g:Lp/m;

    .line 6
    .line 7
    iput-boolean p4, p0, Landroidx/compose/foundation/e;->h:Z

    .line 8
    .line 9
    const/4 p1, 0x3

    .line 10
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LS/q;

    .line 2
    .line 3
    check-cast p2, LG/p;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    const p1, 0x581dd9c4

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2, p1}, LG/p;->U(I)V

    .line 14
    .line 15
    .line 16
    new-instance v0, Landroidx/compose/foundation/ScrollSemanticsElement;

    .line 17
    .line 18
    iget-object p1, p0, Landroidx/compose/foundation/e;->e:Ln/o0;

    .line 19
    .line 20
    iget-boolean v4, p0, Landroidx/compose/foundation/e;->f:Z

    .line 21
    .line 22
    iget-object v5, p0, Landroidx/compose/foundation/e;->g:Lp/m;

    .line 23
    .line 24
    iget-boolean v3, p0, Landroidx/compose/foundation/e;->h:Z

    .line 25
    .line 26
    invoke-direct {v0, p1, v4, v5, v3}, Landroidx/compose/foundation/ScrollSemanticsElement;-><init>(Ln/o0;ZLp/m;Z)V

    .line 27
    .line 28
    .line 29
    sget-object v2, Lp/N;->d:Lp/N;

    .line 30
    .line 31
    iget-object v6, p1, Ln/o0;->c:Lq/i;

    .line 32
    .line 33
    move-object v1, p1

    .line 34
    move-object v7, p2

    .line 35
    invoke-static/range {v0 .. v7}, LY/f;->x(LS/q;Lp/m0;Lp/N;ZZLp/m;Lq/i;LG/p;)LS/q;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    new-instance v0, Landroidx/compose/foundation/ScrollingLayoutElement;

    .line 40
    .line 41
    iget-boolean v1, p0, Landroidx/compose/foundation/e;->f:Z

    .line 42
    .line 43
    invoke-direct {v0, p1, v1}, Landroidx/compose/foundation/ScrollingLayoutElement;-><init>(Ln/o0;Z)V

    .line 44
    .line 45
    .line 46
    invoke-interface {p3, v0}, LS/q;->i(LS/q;)LS/q;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    const/4 p3, 0x0

    .line 51
    invoke-virtual {p2, p3}, LG/p;->p(Z)V

    .line 52
    .line 53
    .line 54
    return-object p1
.end method
