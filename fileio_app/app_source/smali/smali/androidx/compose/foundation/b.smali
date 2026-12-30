.class public final Landroidx/compose/foundation/b;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic e:Ln/J;

.field public final synthetic f:Z

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Lx0/f;

.field public final synthetic i:Lkotlin/jvm/functions/Function0;


# direct methods
.method public constructor <init>(Ln/J;ZLjava/lang/String;Lx0/f;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/b;->e:Ln/J;

    .line 2
    .line 3
    iput-boolean p2, p0, Landroidx/compose/foundation/b;->f:Z

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/b;->g:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/b;->h:Lx0/f;

    .line 8
    .line 9
    iput-object p5, p0, Landroidx/compose/foundation/b;->i:Lkotlin/jvm/functions/Function0;

    .line 10
    .line 11
    const/4 p1, 0x3

    .line 12
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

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
    const p1, -0x5af0b3b9

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2, p1}, LG/p;->U(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    sget-object p3, LG/l;->a:LG/W;

    .line 21
    .line 22
    if-ne p1, p3, :cond_0

    .line 23
    .line 24
    new-instance p1, Lq/i;

    .line 25
    .line 26
    invoke-direct {p1}, Lq/i;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, p1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :cond_0
    move-object v1, p1

    .line 33
    check-cast v1, Lq/i;

    .line 34
    .line 35
    iget-object p1, p0, Landroidx/compose/foundation/b;->e:Ln/J;

    .line 36
    .line 37
    invoke-static {v1, p1}, Landroidx/compose/foundation/d;->a(Lq/i;Ln/J;)LS/q;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    new-instance p3, Landroidx/compose/foundation/ClickableElement;

    .line 42
    .line 43
    iget-boolean v3, p0, Landroidx/compose/foundation/b;->f:Z

    .line 44
    .line 45
    iget-object v6, p0, Landroidx/compose/foundation/b;->i:Lkotlin/jvm/functions/Function0;

    .line 46
    .line 47
    const/4 v2, 0x0

    .line 48
    iget-object v4, p0, Landroidx/compose/foundation/b;->g:Ljava/lang/String;

    .line 49
    .line 50
    iget-object v5, p0, Landroidx/compose/foundation/b;->h:Lx0/f;

    .line 51
    .line 52
    move-object v0, p3

    .line 53
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/ClickableElement;-><init>(Lq/i;Ln/O;ZLjava/lang/String;Lx0/f;Lkotlin/jvm/functions/Function0;)V

    .line 54
    .line 55
    .line 56
    invoke-interface {p1, p3}, LS/q;->i(LS/q;)LS/q;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    const/4 p3, 0x0

    .line 61
    invoke-virtual {p2, p3}, LG/p;->p(Z)V

    .line 62
    .line 63
    .line 64
    return-object p1
.end method
