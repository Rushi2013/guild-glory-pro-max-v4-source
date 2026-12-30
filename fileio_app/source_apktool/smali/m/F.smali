.class public final Lm/F;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:LD1/q;

.field public i:I

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LG/c0;

.field public final synthetic l:Lm/G;


# direct methods
.method public constructor <init>(LG/c0;Lm/G;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm/F;->k:LG/c0;

    .line 2
    .line 3
    iput-object p2, p0, Lm/F;->l:Lm/G;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lx1/i;-><init>(ILv1/d;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 3

    .line 1
    new-instance v0, Lm/F;

    .line 2
    .line 3
    iget-object v1, p0, Lm/F;->k:LG/c0;

    .line 4
    .line 5
    iget-object v2, p0, Lm/F;->l:Lm/G;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, p2}, Lm/F;-><init>(LG/c0;Lm/G;Lv1/d;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Lm/F;->j:Ljava/lang/Object;

    .line 11
    .line 12
    return-object v0
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, Lm/F;->i:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x2

    .line 7
    if-eqz v1, :cond_2

    .line 8
    .line 9
    if-eq v1, v2, :cond_1

    .line 10
    .line 11
    if-ne v1, v3, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lm/F;->h:LD1/q;

    .line 14
    .line 15
    iget-object v4, p0, Lm/F;->j:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v4, LM1/w;

    .line 18
    .line 19
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    move-object p1, v4

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p1

    .line 32
    :cond_1
    iget-object v1, p0, Lm/F;->h:LD1/q;

    .line 33
    .line 34
    iget-object v4, p0, Lm/F;->j:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v4, LM1/w;

    .line 37
    .line 38
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    move-object p1, v4

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lm/F;->j:Ljava/lang/Object;

    .line 47
    .line 48
    check-cast p1, LM1/w;

    .line 49
    .line 50
    new-instance v1, LD1/q;

    .line 51
    .line 52
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 53
    .line 54
    .line 55
    const/high16 v4, 0x3f800000    # 1.0f

    .line 56
    .line 57
    iput v4, v1, LD1/q;->d:F

    .line 58
    .line 59
    :cond_3
    :goto_0
    new-instance v4, Lm/a;

    .line 60
    .line 61
    iget-object v6, p0, Lm/F;->k:LG/c0;

    .line 62
    .line 63
    iget-object v7, p0, Lm/F;->l:Lm/G;

    .line 64
    .line 65
    const/4 v10, 0x1

    .line 66
    move-object v5, v4

    .line 67
    move-object v8, v1

    .line 68
    move-object v9, p1

    .line 69
    invoke-direct/range {v5 .. v10}, Lm/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 70
    .line 71
    .line 72
    iput-object p1, p0, Lm/F;->j:Ljava/lang/Object;

    .line 73
    .line 74
    iput-object v1, p0, Lm/F;->h:LD1/q;

    .line 75
    .line 76
    iput v2, p0, Lm/F;->i:I

    .line 77
    .line 78
    invoke-interface {p0}, Lv1/d;->l()Lv1/i;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    sget-object v6, Lr0/w0;->d:Lr0/w0;

    .line 83
    .line 84
    invoke-interface {v5, v6}, Lv1/i;->j(Lv1/h;)Lv1/g;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    if-nez v5, :cond_5

    .line 89
    .line 90
    invoke-interface {p0}, Lv1/d;->l()Lv1/i;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-static {v5}, LG/d;->E(Lv1/i;)LG/X;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    invoke-interface {v5, v4, p0}, LG/X;->v(Lkotlin/jvm/functions/Function1;Lx1/c;)Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    if-ne v4, v0, :cond_4

    .line 103
    .line 104
    return-object v0

    .line 105
    :cond_4
    :goto_1
    iget v4, v1, LD1/q;->d:F

    .line 106
    .line 107
    const/4 v5, 0x0

    .line 108
    cmpg-float v4, v4, v5

    .line 109
    .line 110
    if-nez v4, :cond_3

    .line 111
    .line 112
    new-instance v4, LA/K;

    .line 113
    .line 114
    const/16 v5, 0x11

    .line 115
    .line 116
    invoke-direct {v4, v5, p1}, LA/K;-><init>(ILjava/lang/Object;)V

    .line 117
    .line 118
    .line 119
    new-instance v5, LG/P0;

    .line 120
    .line 121
    const/4 v6, 0x0

    .line 122
    invoke-direct {v5, v4, v6}, LG/P0;-><init>(Lkotlin/jvm/functions/Function0;Lv1/d;)V

    .line 123
    .line 124
    .line 125
    new-instance v4, LA/Z;

    .line 126
    .line 127
    invoke-direct {v4, v5}, LA/Z;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 128
    .line 129
    .line 130
    new-instance v5, Lm/E;

    .line 131
    .line 132
    invoke-direct {v5, v3, v6}, Lx1/i;-><init>(ILv1/d;)V

    .line 133
    .line 134
    .line 135
    iput-object p1, p0, Lm/F;->j:Ljava/lang/Object;

    .line 136
    .line 137
    iput-object v1, p0, Lm/F;->h:LD1/q;

    .line 138
    .line 139
    iput v3, p0, Lm/F;->i:I

    .line 140
    .line 141
    invoke-static {v4, v5, p0}, LP1/w;->e(LP1/e;Lkotlin/jvm/functions/Function2;Lx1/c;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v4

    .line 145
    if-ne v4, v0, :cond_3

    .line 146
    .line 147
    return-object v0

    .line 148
    :cond_5
    new-instance p1, Ljava/lang/ClassCastException;

    .line 149
    .line 150
    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    .line 151
    .line 152
    .line 153
    throw p1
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
    invoke-virtual {p0, p1, p2}, Lm/F;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lm/F;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lm/F;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    sget-object p1, Lw1/a;->d:Lw1/a;

    .line 17
    .line 18
    return-object p1
.end method
