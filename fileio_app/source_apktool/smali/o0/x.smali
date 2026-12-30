.class public final Lo0/x;
.super Lq0/B;
.source "SourceFile"


# instance fields
.field public final synthetic b:Lo0/A;

.field public final synthetic c:Lkotlin/jvm/functions/Function2;


# direct methods
.method public constructor <init>(Lo0/A;Lkotlin/jvm/functions/Function2;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo0/x;->b:Lo0/A;

    .line 2
    .line 3
    iput-object p2, p0, Lo0/x;->c:Lkotlin/jvm/functions/Function2;

    .line 4
    .line 5
    invoke-direct {p0, p3}, Lq0/B;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final c(Lo0/G;Ljava/util/List;J)Lo0/F;
    .locals 6

    .line 1
    iget-object v2, p0, Lo0/x;->b:Lo0/A;

    .line 2
    .line 3
    invoke-interface {p1}, Lo0/m;->getLayoutDirection()LL0/k;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    iget-object v0, v2, Lo0/A;->k:Lo0/v;

    .line 8
    .line 9
    iput-object p2, v0, Lo0/v;->d:LL0/k;

    .line 10
    .line 11
    invoke-interface {p1}, LL0/b;->b()F

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    iput p2, v0, Lo0/v;->e:F

    .line 16
    .line 17
    invoke-interface {p1}, LL0/b;->q()F

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    iput p2, v0, Lo0/v;->f:F

    .line 22
    .line 23
    invoke-interface {p1}, Lo0/m;->A()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    iget-object p2, p0, Lo0/x;->c:Lkotlin/jvm/functions/Function2;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    if-nez p1, :cond_0

    .line 31
    .line 32
    iget-object p1, v2, Lo0/A;->d:Lq0/D;

    .line 33
    .line 34
    iget-object p1, p1, Lq0/D;->f:Lq0/D;

    .line 35
    .line 36
    if-eqz p1, :cond_0

    .line 37
    .line 38
    iput v1, v2, Lo0/A;->h:I

    .line 39
    .line 40
    new-instance p1, LL0/a;

    .line 41
    .line 42
    invoke-direct {p1, p3, p4}, LL0/a;-><init>(J)V

    .line 43
    .line 44
    .line 45
    iget-object p3, v2, Lo0/A;->l:Lo0/t;

    .line 46
    .line 47
    invoke-interface {p2, p3, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    move-object v4, p1

    .line 52
    check-cast v4, Lo0/F;

    .line 53
    .line 54
    iget v3, v2, Lo0/A;->h:I

    .line 55
    .line 56
    new-instance p1, Lo0/w;

    .line 57
    .line 58
    const/4 v5, 0x0

    .line 59
    move-object v0, p1

    .line 60
    move-object v1, v4

    .line 61
    invoke-direct/range {v0 .. v5}, Lo0/w;-><init>(Lo0/F;Lo0/A;ILo0/F;I)V

    .line 62
    .line 63
    .line 64
    return-object p1

    .line 65
    :cond_0
    iput v1, v2, Lo0/A;->g:I

    .line 66
    .line 67
    new-instance p1, LL0/a;

    .line 68
    .line 69
    invoke-direct {p1, p3, p4}, LL0/a;-><init>(J)V

    .line 70
    .line 71
    .line 72
    invoke-interface {p2, v0, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    move-object v4, p1

    .line 77
    check-cast v4, Lo0/F;

    .line 78
    .line 79
    iget v3, v2, Lo0/A;->g:I

    .line 80
    .line 81
    new-instance p1, Lo0/w;

    .line 82
    .line 83
    const/4 v5, 0x1

    .line 84
    move-object v0, p1

    .line 85
    move-object v1, v4

    .line 86
    invoke-direct/range {v0 .. v5}, Lo0/w;-><init>(Lo0/F;Lo0/A;ILo0/F;I)V

    .line 87
    .line 88
    .line 89
    return-object p1
.end method
