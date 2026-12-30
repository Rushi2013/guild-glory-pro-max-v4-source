.class public final Lp/i;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lp/Y0;

.field public final synthetic k:Lp/k;

.field public final synthetic l:Lp/d;

.field public final synthetic m:LM1/U;


# direct methods
.method public constructor <init>(Lp/Y0;Lp/k;Lp/d;LM1/U;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp/i;->j:Lp/Y0;

    .line 2
    .line 3
    iput-object p2, p0, Lp/i;->k:Lp/k;

    .line 4
    .line 5
    iput-object p3, p0, Lp/i;->l:Lp/d;

    .line 6
    .line 7
    iput-object p4, p0, Lp/i;->m:LM1/U;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lx1/i;-><init>(ILv1/d;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 7

    .line 1
    new-instance v6, Lp/i;

    .line 2
    .line 3
    iget-object v3, p0, Lp/i;->l:Lp/d;

    .line 4
    .line 5
    iget-object v4, p0, Lp/i;->m:LM1/U;

    .line 6
    .line 7
    iget-object v1, p0, Lp/i;->j:Lp/Y0;

    .line 8
    .line 9
    iget-object v2, p0, Lp/i;->k:Lp/k;

    .line 10
    .line 11
    move-object v0, v6

    .line 12
    move-object v5, p2

    .line 13
    invoke-direct/range {v0 .. v5}, Lp/i;-><init>(Lp/Y0;Lp/k;Lp/d;LM1/U;Lv1/d;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, v6, Lp/i;->i:Ljava/lang/Object;

    .line 17
    .line 18
    return-object v6
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, Lp/i;->h:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    iget-object p1, p0, Lp/i;->i:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p1, Lp/r0;

    .line 28
    .line 29
    iget-object v1, p0, Lp/i;->l:Lp/d;

    .line 30
    .line 31
    iget-object v3, p0, Lp/i;->k:Lp/k;

    .line 32
    .line 33
    invoke-static {v3, v1}, Lp/k;->w0(Lp/k;Lp/d;)F

    .line 34
    .line 35
    .line 36
    move-result v4

    .line 37
    iget-object v5, p0, Lp/i;->j:Lp/Y0;

    .line 38
    .line 39
    iput v4, v5, Lp/Y0;->e:F

    .line 40
    .line 41
    new-instance v4, LP/h;

    .line 42
    .line 43
    iget-object v6, p0, Lp/i;->m:LM1/U;

    .line 44
    .line 45
    const/16 v7, 0x8

    .line 46
    .line 47
    invoke-direct {v4, v3, v6, p1, v7}, LP/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 48
    .line 49
    .line 50
    new-instance p1, Ln/o;

    .line 51
    .line 52
    const/4 v6, 0x1

    .line 53
    invoke-direct {p1, v3, v5, v1, v6}, Ln/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    iput v2, p0, Lp/i;->h:I

    .line 57
    .line 58
    invoke-virtual {v5, v4, p1, p0}, Lp/Y0;->a(LP/h;Ln/o;Lx1/c;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    if-ne p1, v0, :cond_2

    .line 63
    .line 64
    return-object v0

    .line 65
    :cond_2
    :goto_0
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 66
    .line 67
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lp/r0;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lp/i;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lp/i;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lp/i;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
