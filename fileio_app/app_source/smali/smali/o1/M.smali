.class public final Lo1/M;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public final synthetic i:Z

.field public final synthetic j:Ljava/util/List;

.field public final synthetic k:Ln/o0;


# direct methods
.method public constructor <init>(ZLjava/util/List;Ln/o0;Lv1/d;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo1/M;->i:Z

    .line 2
    .line 3
    iput-object p2, p0, Lo1/M;->j:Ljava/util/List;

    .line 4
    .line 5
    iput-object p3, p0, Lo1/M;->k:Ln/o0;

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
    new-instance p1, Lo1/M;

    .line 2
    .line 3
    iget-object v0, p0, Lo1/M;->j:Ljava/util/List;

    .line 4
    .line 5
    iget-object v1, p0, Lo1/M;->k:Ln/o0;

    .line 6
    .line 7
    iget-boolean v2, p0, Lo1/M;->i:Z

    .line 8
    .line 9
    invoke-direct {p1, v2, v0, v1, p2}, Lo1/M;-><init>(ZLjava/util/List;Ln/o0;Lv1/d;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, Lo1/M;->h:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v3, :cond_1

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 20
    .line 21
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p1

    .line 25
    :cond_1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_2
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-boolean p1, p0, Lo1/M;->i:Z

    .line 33
    .line 34
    if-eqz p1, :cond_4

    .line 35
    .line 36
    iget-object p1, p0, Lo1/M;->j:Ljava/util/List;

    .line 37
    .line 38
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-nez p1, :cond_4

    .line 43
    .line 44
    iput v3, p0, Lo1/M;->h:I

    .line 45
    .line 46
    const-wide/16 v3, 0x28

    .line 47
    .line 48
    invoke-static {v3, v4, p0}, LM1/x;->e(JLx1/c;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    if-ne p1, v0, :cond_3

    .line 53
    .line 54
    return-object v0

    .line 55
    :cond_3
    :goto_0
    iget-object p1, p0, Lo1/M;->k:Ln/o0;

    .line 56
    .line 57
    iget-object v1, p1, Ln/o0;->d:LG/g0;

    .line 58
    .line 59
    invoke-virtual {v1}, LG/g0;->g()I

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    iput v2, p0, Lo1/M;->h:I

    .line 64
    .line 65
    iget-object v2, p1, Ln/o0;->a:LG/g0;

    .line 66
    .line 67
    invoke-virtual {v2}, LG/g0;->g()I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    sub-int/2addr v1, v2

    .line 72
    int-to-float v1, v1

    .line 73
    invoke-static {p1, v1, p0}, LY/h;->F(Lp/m0;FLx1/c;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    if-ne p1, v0, :cond_4

    .line 78
    .line 79
    return-object v0

    .line 80
    :cond_4
    :goto_1
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 81
    .line 82
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM1/w;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lo1/M;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lo1/M;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lo1/M;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
