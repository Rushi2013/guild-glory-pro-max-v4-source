.class public final Lo1/j0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic d:Lq1/i;

.field public final synthetic e:Lq1/f;

.field public final synthetic f:LG/c0;


# direct methods
.method public constructor <init>(Lq1/i;Lq1/f;LG/c0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo1/j0;->d:Lq1/i;

    .line 5
    .line 6
    iput-object p2, p0, Lo1/j0;->e:Lq1/f;

    .line 7
    .line 8
    iput-object p3, p0, Lo1/j0;->f:LG/c0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, Lr/u;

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
    move-result p3

    .line 11
    const-string v0, "$this$DropdownMenu"

    .line 12
    .line 13
    invoke-static {p1, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    and-int/lit8 p1, p3, 0x11

    .line 17
    .line 18
    const/16 p3, 0x10

    .line 19
    .line 20
    if-ne p1, p3, :cond_1

    .line 21
    .line 22
    invoke-virtual {p2}, LG/p;->B()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    invoke-virtual {p2}, LG/p;->P()V

    .line 30
    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_1
    :goto_0
    sget-object p1, Lq1/g;->a:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 40
    .line 41
    .line 42
    move-result p3

    .line 43
    if-eqz p3, :cond_4

    .line 44
    .line 45
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object p3

    .line 49
    check-cast p3, Ljava/lang/String;

    .line 50
    .line 51
    iget-object v0, p0, Lo1/j0;->d:Lq1/i;

    .line 52
    .line 53
    iget-object v0, v0, Lq1/i;->r:Ljava/lang/String;

    .line 54
    .line 55
    invoke-static {p3, v0}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v0

    .line 59
    new-instance v1, Lo1/F;

    .line 60
    .line 61
    const/4 v2, 0x1

    .line 62
    invoke-direct {v1, v2, p3, v0}, Lo1/F;-><init>(ILjava/lang/Object;Z)V

    .line 63
    .line 64
    .line 65
    const v0, 0x71a62d23

    .line 66
    .line 67
    .line 68
    invoke-static {v0, v1, p2}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    const v1, 0x1c3c6fc

    .line 73
    .line 74
    .line 75
    invoke-virtual {p2, v1}, LG/p;->U(I)V

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, Lo1/j0;->e:Lq1/f;

    .line 79
    .line 80
    invoke-virtual {p2, v1}, LG/p;->h(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    invoke-virtual {p2, p3}, LG/p;->f(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v3

    .line 88
    or-int/2addr v2, v3

    .line 89
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    if-nez v2, :cond_2

    .line 94
    .line 95
    sget-object v2, LG/l;->a:LG/W;

    .line 96
    .line 97
    if-ne v3, v2, :cond_3

    .line 98
    .line 99
    :cond_2
    new-instance v3, Lo1/j;

    .line 100
    .line 101
    iget-object v2, p0, Lo1/j0;->f:LG/c0;

    .line 102
    .line 103
    invoke-direct {v3, v1, p3, v2}, Lo1/j;-><init>(Lq1/f;Ljava/lang/String;LG/c0;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p2, v3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    :cond_3
    move-object v1, v3

    .line 110
    check-cast v1, Lkotlin/jvm/functions/Function0;

    .line 111
    .line 112
    const/4 p3, 0x0

    .line 113
    invoke-virtual {p2, p3}, LG/p;->p(Z)V

    .line 114
    .line 115
    .line 116
    const/4 v6, 0x0

    .line 117
    const/4 v10, 0x6

    .line 118
    const/4 v2, 0x0

    .line 119
    const/4 v3, 0x0

    .line 120
    const/4 v4, 0x0

    .line 121
    const/4 v5, 0x0

    .line 122
    const/4 v7, 0x0

    .line 123
    const/4 v8, 0x0

    .line 124
    move-object v9, p2

    .line 125
    invoke-static/range {v0 .. v10}, LD/s;->b(LO/o;Lkotlin/jvm/functions/Function0;LS/q;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLD/U;Lr/H;Lq/i;LG/p;I)V

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_4
    :goto_2
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 130
    .line 131
    return-object p1
.end method
