.class public final Ly/e;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:LO0/g;

.field public final synthetic k:Ly/f;

.field public final synthetic l:Ly/u;


# direct methods
.method public constructor <init>(LO0/g;Ly/f;Ly/u;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly/e;->j:LO0/g;

    .line 2
    .line 3
    iput-object p2, p0, Ly/e;->k:Ly/f;

    .line 4
    .line 5
    iput-object p3, p0, Ly/e;->l:Ly/u;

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
    .locals 4

    .line 1
    new-instance v0, Ly/e;

    .line 2
    .line 3
    iget-object v1, p0, Ly/e;->l:Ly/u;

    .line 4
    .line 5
    iget-object v2, p0, Ly/e;->j:LO0/g;

    .line 6
    .line 7
    iget-object v3, p0, Ly/e;->k:Ly/f;

    .line 8
    .line 9
    invoke-direct {v0, v2, v3, v1, p2}, Ly/e;-><init>(LO0/g;Ly/f;Ly/u;Lv1/d;)V

    .line 10
    .line 11
    .line 12
    iput-object p1, v0, Ly/e;->i:Ljava/lang/Object;

    .line 13
    .line 14
    return-object v0
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, Ly/e;->h:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-eq v1, v2, :cond_0

    .line 9
    .line 10
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 13
    .line 14
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p1

    .line 18
    :cond_0
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Ly/e;->i:Ljava/lang/Object;

    .line 26
    .line 27
    move-object v4, p1

    .line 28
    check-cast v4, Lr0/X;

    .line 29
    .line 30
    new-instance p1, Ly/d;

    .line 31
    .line 32
    iget-object v5, p0, Ly/e;->j:LO0/g;

    .line 33
    .line 34
    iget-object v6, p0, Ly/e;->k:Ly/f;

    .line 35
    .line 36
    iget-object v7, p0, Ly/e;->l:Ly/u;

    .line 37
    .line 38
    const/4 v8, 0x0

    .line 39
    move-object v3, p1

    .line 40
    invoke-direct/range {v3 .. v8}, Ly/d;-><init>(Lr0/X;LO0/g;Ly/f;Ly/u;Lv1/d;)V

    .line 41
    .line 42
    .line 43
    iput v2, p0, Ly/e;->h:I

    .line 44
    .line 45
    invoke-static {p1, p0}, LM1/x;->d(Lkotlin/jvm/functions/Function2;Lv1/d;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-ne p1, v0, :cond_2

    .line 50
    .line 51
    return-object v0

    .line 52
    :cond_2
    :goto_0
    new-instance p1, LM1/o;

    .line 53
    .line 54
    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    .line 55
    .line 56
    .line 57
    throw p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lr0/X;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Ly/e;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Ly/e;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Ly/e;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    sget-object p1, Lw1/a;->d:Lw1/a;

    .line 17
    .line 18
    return-object p1
.end method
