.class public final Lo0/U;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lo0/V;


# direct methods
.method public synthetic constructor <init>(Lo0/V;I)V
    .locals 0

    .line 1
    iput p2, p0, Lo0/U;->e:I

    iput-object p1, p0, Lo0/U;->f:Lo0/V;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lo0/U;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lq0/D;

    .line 7
    .line 8
    check-cast p2, Lo0/V;

    .line 9
    .line 10
    iget-object p2, p1, Lq0/D;->A:Lo0/A;

    .line 11
    .line 12
    iget-object v0, p0, Lo0/U;->f:Lo0/V;

    .line 13
    .line 14
    if-nez p2, :cond_0

    .line 15
    .line 16
    new-instance p2, Lo0/A;

    .line 17
    .line 18
    iget-object v1, v0, Lo0/V;->a:Lo0/Y;

    .line 19
    .line 20
    invoke-direct {p2, p1, v1}, Lo0/A;-><init>(Lq0/D;Lo0/Y;)V

    .line 21
    .line 22
    .line 23
    iput-object p2, p1, Lq0/D;->A:Lo0/A;

    .line 24
    .line 25
    :cond_0
    iput-object p2, v0, Lo0/V;->b:Lo0/A;

    .line 26
    .line 27
    invoke-virtual {v0}, Lo0/V;->a()Lo0/A;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p1}, Lo0/A;->e()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Lo0/V;->a()Lo0/A;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    iget-object p2, p1, Lo0/A;->f:Lo0/Y;

    .line 39
    .line 40
    iget-object v0, v0, Lo0/V;->a:Lo0/Y;

    .line 41
    .line 42
    if-eq p2, v0, :cond_1

    .line 43
    .line 44
    iput-object v0, p1, Lo0/A;->f:Lo0/Y;

    .line 45
    .line 46
    const/4 p2, 0x0

    .line 47
    invoke-virtual {p1, p2}, Lo0/A;->f(Z)V

    .line 48
    .line 49
    .line 50
    const/4 v0, 0x7

    .line 51
    iget-object p1, p1, Lo0/A;->d:Lq0/D;

    .line 52
    .line 53
    invoke-static {p1, p2, v0}, Lq0/D;->R(Lq0/D;ZI)V

    .line 54
    .line 55
    .line 56
    :cond_1
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 57
    .line 58
    return-object p1

    .line 59
    :pswitch_0
    check-cast p1, Lq0/D;

    .line 60
    .line 61
    check-cast p2, Lkotlin/jvm/functions/Function2;

    .line 62
    .line 63
    iget-object v0, p0, Lo0/U;->f:Lo0/V;

    .line 64
    .line 65
    invoke-virtual {v0}, Lo0/V;->a()Lo0/A;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    new-instance v1, Lo0/x;

    .line 70
    .line 71
    iget-object v2, v0, Lo0/A;->s:Ljava/lang/String;

    .line 72
    .line 73
    invoke-direct {v1, v0, p2, v2}, Lo0/x;-><init>(Lo0/A;Lkotlin/jvm/functions/Function2;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v1}, Lq0/D;->W(Lo0/E;)V

    .line 77
    .line 78
    .line 79
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 80
    .line 81
    return-object p1

    .line 82
    :pswitch_1
    check-cast p1, Lq0/D;

    .line 83
    .line 84
    check-cast p2, LG/r;

    .line 85
    .line 86
    iget-object p1, p0, Lo0/U;->f:Lo0/V;

    .line 87
    .line 88
    invoke-virtual {p1}, Lo0/V;->a()Lo0/A;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    iput-object p2, p1, Lo0/A;->e:LG/r;

    .line 93
    .line 94
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 95
    .line 96
    return-object p1

    .line 97
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
