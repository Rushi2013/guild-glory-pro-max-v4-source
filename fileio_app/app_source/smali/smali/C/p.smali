.class public final LC/p;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:LY/c;

.field public final b:F

.field public final c:Z

.field public d:Ljava/lang/Float;

.field public e:LY/c;

.field public final f:Lm/d;

.field public final g:Lm/d;

.field public final h:Lm/d;

.field public final i:LM1/k;

.field public final j:LG/j0;

.field public final k:LG/j0;


# direct methods
.method public constructor <init>(LY/c;FZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC/p;->a:LY/c;

    .line 5
    .line 6
    iput p2, p0, LC/p;->b:F

    .line 7
    .line 8
    iput-boolean p3, p0, LC/p;->c:Z

    .line 9
    .line 10
    invoke-static {}, Lm/e;->a()Lm/d;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, LC/p;->f:Lm/d;

    .line 15
    .line 16
    invoke-static {}, Lm/e;->a()Lm/d;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, LC/p;->g:Lm/d;

    .line 21
    .line 22
    invoke-static {}, Lm/e;->a()Lm/d;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    iput-object p1, p0, LC/p;->h:Lm/d;

    .line 27
    .line 28
    new-instance p1, LM1/k;

    .line 29
    .line 30
    const/4 p2, 0x1

    .line 31
    invoke-direct {p1, p2}, LM1/d0;-><init>(Z)V

    .line 32
    .line 33
    .line 34
    const/4 p2, 0x0

    .line 35
    invoke-virtual {p1, p2}, LM1/d0;->T(LM1/U;)V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, LC/p;->i:LM1/k;

    .line 39
    .line 40
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 41
    .line 42
    sget-object p2, LG/W;->i:LG/W;

    .line 43
    .line 44
    invoke-static {p1, p2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    iput-object p3, p0, LC/p;->j:LG/j0;

    .line 49
    .line 50
    invoke-static {p1, p2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    iput-object p1, p0, LC/p;->k:LG/j0;

    .line 55
    .line 56
    return-void
.end method


# virtual methods
.method public final a(Lx1/c;)Ljava/lang/Object;
    .locals 10

    .line 1
    instance-of v0, p1, LC/i;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, LC/i;

    .line 7
    .line 8
    iget v1, v0, LC/i;->j:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, LC/i;->j:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, LC/i;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, LC/i;-><init>(LC/p;Lx1/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, LC/i;->h:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 28
    .line 29
    iget v2, v0, LC/i;->j:I

    .line 30
    .line 31
    sget-object v3, Lr1/m;->a:Lr1/m;

    .line 32
    .line 33
    const/4 v4, 0x3

    .line 34
    const/4 v5, 0x2

    .line 35
    const/4 v6, 0x0

    .line 36
    const/4 v7, 0x1

    .line 37
    if-eqz v2, :cond_4

    .line 38
    .line 39
    if-eq v2, v7, :cond_3

    .line 40
    .line 41
    if-eq v2, v5, :cond_2

    .line 42
    .line 43
    if-ne v2, v4, :cond_1

    .line 44
    .line 45
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    goto/16 :goto_6

    .line 49
    .line 50
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 51
    .line 52
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 53
    .line 54
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    throw p1

    .line 58
    :cond_2
    iget-object v2, v0, LC/i;->g:LC/p;

    .line 59
    .line 60
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto/16 :goto_4

    .line 64
    .line 65
    :cond_3
    iget-object v2, v0, LC/i;->g:LC/p;

    .line 66
    .line 67
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_4
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iput-object p0, v0, LC/i;->g:LC/p;

    .line 75
    .line 76
    iput v7, v0, LC/i;->j:I

    .line 77
    .line 78
    new-instance p1, LC/m;

    .line 79
    .line 80
    invoke-direct {p1, p0, v6}, LC/m;-><init>(LC/p;Lv1/d;)V

    .line 81
    .line 82
    .line 83
    invoke-static {p1, v0}, LM1/x;->d(Lkotlin/jvm/functions/Function2;Lv1/d;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    if-ne p1, v1, :cond_5

    .line 88
    .line 89
    goto :goto_1

    .line 90
    :cond_5
    move-object p1, v3

    .line 91
    :goto_1
    if-ne p1, v1, :cond_6

    .line 92
    .line 93
    return-object v1

    .line 94
    :cond_6
    move-object v2, p0

    .line 95
    :goto_2
    iget-object p1, v2, LC/p;->j:LG/j0;

    .line 96
    .line 97
    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 98
    .line 99
    invoke-virtual {p1, v8}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    iput-object v2, v0, LC/i;->g:LC/p;

    .line 103
    .line 104
    iput v5, v0, LC/i;->j:I

    .line 105
    .line 106
    :cond_7
    iget-object p1, v2, LC/p;->i:LM1/k;

    .line 107
    .line 108
    invoke-virtual {p1}, LM1/d0;->Q()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v5

    .line 112
    instance-of v8, v5, LM1/P;

    .line 113
    .line 114
    if-nez v8, :cond_9

    .line 115
    .line 116
    instance-of p1, v5, LM1/m;

    .line 117
    .line 118
    if-nez p1, :cond_8

    .line 119
    .line 120
    invoke-static {v5}, LM1/x;->u(Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    goto :goto_3

    .line 125
    :cond_8
    check-cast v5, LM1/m;

    .line 126
    .line 127
    iget-object p1, v5, LM1/m;->a:Ljava/lang/Throwable;

    .line 128
    .line 129
    throw p1

    .line 130
    :cond_9
    invoke-virtual {p1, v5}, LM1/d0;->b0(Ljava/lang/Object;)I

    .line 131
    .line 132
    .line 133
    move-result v5

    .line 134
    if-ltz v5, :cond_7

    .line 135
    .line 136
    new-instance v5, LM1/Z;

    .line 137
    .line 138
    invoke-static {v0}, LY/h;->w(Lv1/d;)Lv1/d;

    .line 139
    .line 140
    .line 141
    move-result-object v8

    .line 142
    invoke-direct {v5, v8, p1}, LM1/Z;-><init>(Lv1/d;LM1/k;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {v5}, LM1/f;->q()V

    .line 146
    .line 147
    .line 148
    new-instance v8, LM1/T;

    .line 149
    .line 150
    const/4 v9, 0x1

    .line 151
    invoke-direct {v8, v9, v5}, LM1/T;-><init>(ILjava/lang/Object;)V

    .line 152
    .line 153
    .line 154
    const/4 v9, 0x0

    .line 155
    invoke-virtual {p1, v9, v7, v8}, LM1/d0;->c(ZZLkotlin/jvm/functions/Function1;)LM1/E;

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    new-instance v7, LM1/F;

    .line 160
    .line 161
    const/4 v8, 0x0

    .line 162
    invoke-direct {v7, v8, p1}, LM1/F;-><init>(ILjava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {v5, v7}, LM1/f;->t(Lkotlin/jvm/functions/Function1;)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v5}, LM1/f;->p()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    :goto_3
    if-ne p1, v1, :cond_a

    .line 173
    .line 174
    return-object v1

    .line 175
    :cond_a
    :goto_4
    iput-object v6, v0, LC/i;->g:LC/p;

    .line 176
    .line 177
    iput v4, v0, LC/i;->j:I

    .line 178
    .line 179
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 180
    .line 181
    .line 182
    new-instance p1, LC/o;

    .line 183
    .line 184
    invoke-direct {p1, v2, v6}, LC/o;-><init>(LC/p;Lv1/d;)V

    .line 185
    .line 186
    .line 187
    invoke-static {p1, v0}, LM1/x;->d(Lkotlin/jvm/functions/Function2;Lv1/d;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object p1

    .line 191
    if-ne p1, v1, :cond_b

    .line 192
    .line 193
    goto :goto_5

    .line 194
    :cond_b
    move-object p1, v3

    .line 195
    :goto_5
    if-ne p1, v1, :cond_c

    .line 196
    .line 197
    return-object v1

    .line 198
    :cond_c
    :goto_6
    return-object v3
.end method
