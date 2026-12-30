.class public final Lp/X0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:F

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(FLA/Z;LZ/l;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lp/X0;->e:I

    .line 1
    iput p1, p0, Lp/X0;->f:F

    iput-object p2, p0, Lp/X0;->g:Ljava/lang/Object;

    iput-object p3, p0, Lp/X0;->h:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lp/Y0;FLkotlin/jvm/functions/Function1;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lp/X0;->e:I

    .line 2
    iput-object p1, p0, Lp/X0;->g:Ljava/lang/Object;

    iput p2, p0, Lp/X0;->f:F

    iput-object p3, p0, Lp/X0;->h:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget v0, p0, Lp/X0;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lq0/F;

    .line 7
    .line 8
    invoke-virtual {p1}, Lq0/F;->a()V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lp/X0;->f:F

    .line 12
    .line 13
    iget-object v1, p0, Lp/X0;->g:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, LA/Z;

    .line 16
    .line 17
    iget-object v2, p0, Lp/X0;->h:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v2, LZ/l;

    .line 20
    .line 21
    iget-object v3, p1, Lq0/F;->d:Lb0/b;

    .line 22
    .line 23
    iget-object v3, v3, Lb0/b;->e:LF0/n;

    .line 24
    .line 25
    invoke-virtual {v3}, LF0/n;->p()J

    .line 26
    .line 27
    .line 28
    move-result-wide v4

    .line 29
    invoke-virtual {v3}, LF0/n;->h()LZ/p;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    invoke-interface {v6}, LZ/p;->h()V

    .line 34
    .line 35
    .line 36
    :try_start_0
    iget-object v6, v3, LF0/n;->b:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v6, LA/Z;

    .line 39
    .line 40
    const/4 v7, 0x0

    .line 41
    invoke-virtual {v6, v0, v7}, LA/Z;->C(FF)V

    .line 42
    .line 43
    .line 44
    iget-object v0, v6, LA/Z;->e:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, LF0/n;

    .line 47
    .line 48
    invoke-virtual {v0}, LF0/n;->h()LZ/p;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const-wide/16 v6, 0x0

    .line 53
    .line 54
    invoke-static {v6, v7}, LY/c;->d(J)F

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    invoke-static {v6, v7}, LY/c;->e(J)F

    .line 59
    .line 60
    .line 61
    move-result v9

    .line 62
    invoke-interface {v0, v8, v9}, LZ/p;->q(FF)V

    .line 63
    .line 64
    .line 65
    invoke-interface {v0}, LZ/p;->r()V

    .line 66
    .line 67
    .line 68
    invoke-static {v6, v7}, LY/c;->d(J)F

    .line 69
    .line 70
    .line 71
    move-result v8

    .line 72
    neg-float v8, v8

    .line 73
    invoke-static {v6, v7}, LY/c;->e(J)F

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    neg-float v6, v6

    .line 78
    invoke-interface {v0, v8, v6}, LZ/p;->q(FF)V

    .line 79
    .line 80
    .line 81
    invoke-static {p1, v1, v2}, Lb0/d;->y(Lq0/F;LA/Z;LZ/l;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    .line 83
    .line 84
    invoke-virtual {v3}, LF0/n;->h()LZ/p;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-interface {p1}, LZ/p;->b()V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v3, v4, v5}, LF0/n;->A(J)V

    .line 92
    .line 93
    .line 94
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 95
    .line 96
    return-object p1

    .line 97
    :catchall_0
    move-exception p1

    .line 98
    invoke-virtual {v3}, LF0/n;->h()LZ/p;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-interface {v0}, LZ/p;->b()V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v3, v4, v5}, LF0/n;->A(J)V

    .line 106
    .line 107
    .line 108
    throw p1

    .line 109
    :pswitch_0
    check-cast p1, Ljava/lang/Number;

    .line 110
    .line 111
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 112
    .line 113
    .line 114
    move-result-wide v0

    .line 115
    iget-object p1, p0, Lp/X0;->g:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast p1, Lp/Y0;

    .line 118
    .line 119
    iget-wide v2, p1, Lp/Y0;->b:J

    .line 120
    .line 121
    const-wide/high16 v4, -0x8000000000000000L

    .line 122
    .line 123
    cmp-long v2, v2, v4

    .line 124
    .line 125
    if-nez v2, :cond_0

    .line 126
    .line 127
    iput-wide v0, p1, Lp/Y0;->b:J

    .line 128
    .line 129
    :cond_0
    new-instance v2, Lm/k;

    .line 130
    .line 131
    iget v3, p1, Lp/Y0;->e:F

    .line 132
    .line 133
    invoke-direct {v2, v3}, Lm/k;-><init>(F)V

    .line 134
    .line 135
    .line 136
    const/4 v4, 0x0

    .line 137
    iget v5, p0, Lp/X0;->f:F

    .line 138
    .line 139
    cmpg-float v4, v5, v4

    .line 140
    .line 141
    sget-object v9, Lp/Y0;->f:Lm/k;

    .line 142
    .line 143
    if-nez v4, :cond_1

    .line 144
    .line 145
    new-instance v4, Lm/k;

    .line 146
    .line 147
    invoke-direct {v4, v3}, Lm/k;-><init>(F)V

    .line 148
    .line 149
    .line 150
    iget-object v3, p1, Lp/Y0;->c:Lm/k;

    .line 151
    .line 152
    iget-object v5, p1, Lp/Y0;->a:Lm/o0;

    .line 153
    .line 154
    invoke-interface {v5, v4, v9, v3}, Lm/o0;->b(Lm/o;Lm/o;Lm/o;)J

    .line 155
    .line 156
    .line 157
    move-result-wide v3

    .line 158
    :goto_0
    move-wide v10, v3

    .line 159
    goto :goto_1

    .line 160
    :cond_1
    iget-wide v3, p1, Lp/Y0;->b:J

    .line 161
    .line 162
    sub-long v3, v0, v3

    .line 163
    .line 164
    long-to-float v3, v3

    .line 165
    div-float/2addr v3, v5

    .line 166
    float-to-double v3, v3

    .line 167
    invoke-static {v3, v4}, Ljava/lang/Double;->isNaN(D)Z

    .line 168
    .line 169
    .line 170
    move-result v5

    .line 171
    if-nez v5, :cond_2

    .line 172
    .line 173
    invoke-static {v3, v4}, Ljava/lang/Math;->round(D)J

    .line 174
    .line 175
    .line 176
    move-result-wide v3

    .line 177
    goto :goto_0

    .line 178
    :goto_1
    iget-object v8, p1, Lp/Y0;->c:Lm/k;

    .line 179
    .line 180
    iget-object v3, p1, Lp/Y0;->a:Lm/o0;

    .line 181
    .line 182
    move-wide v4, v10

    .line 183
    move-object v6, v2

    .line 184
    move-object v7, v9

    .line 185
    invoke-interface/range {v3 .. v8}, Lm/o0;->f(JLm/o;Lm/o;Lm/o;)Lm/o;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    check-cast v3, Lm/k;

    .line 190
    .line 191
    iget v12, v3, Lm/k;->a:F

    .line 192
    .line 193
    iget-object v8, p1, Lp/Y0;->c:Lm/k;

    .line 194
    .line 195
    iget-object v3, p1, Lp/Y0;->a:Lm/o0;

    .line 196
    .line 197
    move-wide v4, v10

    .line 198
    move-object v6, v2

    .line 199
    move-object v7, v9

    .line 200
    invoke-interface/range {v3 .. v8}, Lm/o0;->d(JLm/o;Lm/o;Lm/o;)Lm/o;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    check-cast v2, Lm/k;

    .line 205
    .line 206
    iput-object v2, p1, Lp/Y0;->c:Lm/k;

    .line 207
    .line 208
    iput-wide v0, p1, Lp/Y0;->b:J

    .line 209
    .line 210
    iget v0, p1, Lp/Y0;->e:F

    .line 211
    .line 212
    sub-float/2addr v0, v12

    .line 213
    iput v12, p1, Lp/Y0;->e:F

    .line 214
    .line 215
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    iget-object v0, p0, Lp/X0;->h:Ljava/lang/Object;

    .line 220
    .line 221
    check-cast v0, Lkotlin/jvm/functions/Function1;

    .line 222
    .line 223
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 227
    .line 228
    return-object p1

    .line 229
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 230
    .line 231
    const-string v0, "Cannot round NaN value."

    .line 232
    .line 233
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 234
    .line 235
    .line 236
    throw p1

    .line 237
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
