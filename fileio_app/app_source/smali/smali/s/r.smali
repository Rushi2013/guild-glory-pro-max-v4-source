.class public final Ls/r;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic h:Ls/u;

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public constructor <init>(Ls/u;IILv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ls/r;->h:Ls/u;

    .line 2
    .line 3
    iput p2, p0, Ls/r;->i:I

    .line 4
    .line 5
    iput p3, p0, Ls/r;->j:I

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lx1/i;-><init>(ILv1/d;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 3

    .line 1
    new-instance p1, Ls/r;

    .line 2
    .line 3
    iget v0, p0, Ls/r;->i:I

    .line 4
    .line 5
    iget v1, p0, Ls/r;->j:I

    .line 6
    .line 7
    iget-object v2, p0, Ls/r;->h:Ls/u;

    .line 8
    .line 9
    invoke-direct {p1, v2, v0, v1, p2}, Ls/r;-><init>(Ls/u;IILv1/d;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Ls/r;->h:Ls/u;

    .line 5
    .line 6
    iget-object v0, p1, Ls/u;->d:LC/F;

    .line 7
    .line 8
    iget-object v1, v0, LC/F;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, LG/g0;

    .line 11
    .line 12
    invoke-virtual {v1}, LG/g0;->g()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget v2, p0, Ls/r;->i:I

    .line 17
    .line 18
    iget v3, p0, Ls/r;->j:I

    .line 19
    .line 20
    if-ne v1, v2, :cond_0

    .line 21
    .line 22
    iget-object v1, v0, LC/F;->c:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, LG/g0;

    .line 25
    .line 26
    invoke-virtual {v1}, LG/g0;->g()I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eq v1, v3, :cond_1

    .line 31
    .line 32
    :cond_0
    iget-object v1, p1, Ls/u;->m:Landroidx/compose/foundation/lazy/layout/a;

    .line 33
    .line 34
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/layout/a;->c()V

    .line 35
    .line 36
    .line 37
    :cond_1
    invoke-virtual {v0, v2, v3}, LC/F;->e(II)V

    .line 38
    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    iput-object v1, v0, LC/F;->d:Ljava/lang/Object;

    .line 42
    .line 43
    iget-object p1, p1, Ls/u;->j:Lq0/D;

    .line 44
    .line 45
    if-eqz p1, :cond_2

    .line 46
    .line 47
    invoke-virtual {p1}, Lq0/D;->k()V

    .line 48
    .line 49
    .line 50
    :cond_2
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 51
    .line 52
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lp/U;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Ls/r;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ls/r;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Ls/r;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-object p2
.end method
