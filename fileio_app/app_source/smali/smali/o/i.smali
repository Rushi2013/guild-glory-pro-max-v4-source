.class public final Lo/i;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Z

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LD/N;ZLF0/y;LA/b0;Lw/Q;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lo/i;->e:I

    .line 1
    iput-object p1, p0, Lo/i;->g:Ljava/lang/Object;

    iput-boolean p2, p0, Lo/i;->f:Z

    iput-object p3, p0, Lo/i;->h:Ljava/lang/Object;

    iput-object p4, p0, Lo/i;->i:Ljava/lang/Object;

    iput-object p5, p0, Lo/i;->j:Ljava/lang/Object;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lw/j;ZLS/q;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lo/i;->e:I

    .line 2
    iput-object p1, p0, Lo/i;->g:Ljava/lang/Object;

    iput-boolean p2, p0, Lo/i;->f:Z

    iput-object p3, p0, Lo/i;->h:Ljava/lang/Object;

    iput-object p4, p0, Lo/i;->i:Ljava/lang/Object;

    check-cast p5, LD1/j;

    iput-object p5, p0, Lo/i;->j:Ljava/lang/Object;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget-object v0, p0, Lo/i;->j:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lo/i;->i:Ljava/lang/Object;

    .line 4
    .line 5
    iget-object v2, p0, Lo/i;->h:Ljava/lang/Object;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    iget-object v4, p0, Lo/i;->g:Ljava/lang/Object;

    .line 9
    .line 10
    iget v5, p0, Lo/i;->e:I

    .line 11
    .line 12
    packed-switch v5, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    check-cast p1, Ljava/lang/Number;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    check-cast p2, Ljava/lang/Number;

    .line 22
    .line 23
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    check-cast p3, Ljava/lang/Boolean;

    .line 28
    .line 29
    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 30
    .line 31
    .line 32
    move-result p3

    .line 33
    check-cast v4, LD/N;

    .line 34
    .line 35
    if-eqz p3, :cond_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {v4, p1}, LD/N;->b(I)I

    .line 39
    .line 40
    .line 41
    :goto_0
    if-eqz p3, :cond_1

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_1
    invoke-virtual {v4, p2}, LD/N;->b(I)I

    .line 45
    .line 46
    .line 47
    :goto_1
    iget-boolean v4, p0, Lo/i;->f:Z

    .line 48
    .line 49
    if-nez v4, :cond_2

    .line 50
    .line 51
    goto :goto_4

    .line 52
    :cond_2
    check-cast v2, LF0/y;

    .line 53
    .line 54
    sget v4, Lz0/F;->c:I

    .line 55
    .line 56
    const/16 v4, 0x20

    .line 57
    .line 58
    iget-wide v5, v2, LF0/y;->b:J

    .line 59
    .line 60
    shr-long v7, v5, v4

    .line 61
    .line 62
    long-to-int v4, v7

    .line 63
    if-ne p1, v4, :cond_3

    .line 64
    .line 65
    const-wide v7, 0xffffffffL

    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    and-long v4, v5, v7

    .line 71
    .line 72
    long-to-int v4, v4

    .line 73
    if-ne p2, v4, :cond_3

    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_3
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    check-cast v1, LA/b0;

    .line 81
    .line 82
    sget-object v5, Lw/G;->d:Lw/G;

    .line 83
    .line 84
    if-ltz v4, :cond_6

    .line 85
    .line 86
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 87
    .line 88
    .line 89
    move-result v4

    .line 90
    iget-object v2, v2, LF0/y;->a:Lz0/f;

    .line 91
    .line 92
    iget-object v6, v2, Lz0/f;->a:Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    if-gt v4, v6, :cond_6

    .line 99
    .line 100
    const/4 v4, 0x1

    .line 101
    if-nez p3, :cond_5

    .line 102
    .line 103
    if-ne p1, p2, :cond_4

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_4
    invoke-virtual {v1, v4}, LA/b0;->f(Z)V

    .line 107
    .line 108
    .line 109
    goto :goto_3

    .line 110
    :cond_5
    :goto_2
    invoke-virtual {v1, v3}, LA/b0;->p(Z)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v1, v5}, LA/b0;->n(Lw/G;)V

    .line 114
    .line 115
    .line 116
    :goto_3
    check-cast v0, Lw/Q;

    .line 117
    .line 118
    new-instance p3, LF0/y;

    .line 119
    .line 120
    invoke-static {p1, p2}, LY/f;->e(II)J

    .line 121
    .line 122
    .line 123
    move-result-wide p1

    .line 124
    const/4 v1, 0x0

    .line 125
    invoke-direct {p3, v2, p1, p2, v1}, LF0/y;-><init>(Lz0/f;JLz0/F;)V

    .line 126
    .line 127
    .line 128
    iget-object p1, v0, Lw/Q;->t:Lw/r;

    .line 129
    .line 130
    invoke-virtual {p1, p3}, Lw/r;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move v3, v4

    .line 134
    goto :goto_4

    .line 135
    :cond_6
    invoke-virtual {v1, v3}, LA/b0;->p(Z)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v1, v5}, LA/b0;->n(Lw/G;)V

    .line 139
    .line 140
    .line 141
    :goto_4
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    return-object p1

    .line 146
    :pswitch_0
    check-cast p1, Lo/c;

    .line 147
    .line 148
    move-object v6, p2

    .line 149
    check-cast v6, LG/p;

    .line 150
    .line 151
    check-cast p3, Ljava/lang/Number;

    .line 152
    .line 153
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 154
    .line 155
    .line 156
    move-result p2

    .line 157
    and-int/lit8 p3, p2, 0x6

    .line 158
    .line 159
    if-nez p3, :cond_8

    .line 160
    .line 161
    invoke-virtual {v6, p1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    move-result p3

    .line 165
    if-eqz p3, :cond_7

    .line 166
    .line 167
    const/4 p3, 0x4

    .line 168
    goto :goto_5

    .line 169
    :cond_7
    const/4 p3, 0x2

    .line 170
    :goto_5
    or-int/2addr p2, p3

    .line 171
    :cond_8
    and-int/lit8 p3, p2, 0x13

    .line 172
    .line 173
    const/16 v5, 0x12

    .line 174
    .line 175
    if-ne p3, v5, :cond_a

    .line 176
    .line 177
    invoke-virtual {v6}, LG/p;->B()Z

    .line 178
    .line 179
    .line 180
    move-result p3

    .line 181
    if-nez p3, :cond_9

    .line 182
    .line 183
    goto :goto_6

    .line 184
    :cond_9
    invoke-virtual {v6}, LG/p;->P()V

    .line 185
    .line 186
    .line 187
    goto :goto_7

    .line 188
    :cond_a
    :goto_6
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 189
    .line 190
    .line 191
    move-result-object p3

    .line 192
    check-cast v4, Lw/j;

    .line 193
    .line 194
    invoke-virtual {v4, v6, p3}, Lw/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object p3

    .line 198
    check-cast p3, Ljava/lang/String;

    .line 199
    .line 200
    invoke-static {p3}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 201
    .line 202
    .line 203
    move-result v3

    .line 204
    if-nez v3, :cond_b

    .line 205
    .line 206
    shl-int/lit8 p2, p2, 0x6

    .line 207
    .line 208
    and-int/lit16 v7, p2, 0x380

    .line 209
    .line 210
    move-object v5, v0

    .line 211
    check-cast v5, LD1/j;

    .line 212
    .line 213
    iget-boolean p2, p0, Lo/i;->f:Z

    .line 214
    .line 215
    move-object v3, v2

    .line 216
    check-cast v3, LS/q;

    .line 217
    .line 218
    move-object v4, v1

    .line 219
    check-cast v4, Lkotlin/jvm/functions/Function3;

    .line 220
    .line 221
    move-object v0, p3

    .line 222
    move v1, p2

    .line 223
    move-object v2, p1

    .line 224
    invoke-static/range {v0 .. v7}, Lo/p;->b(Ljava/lang/String;ZLo/c;LS/q;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;LG/p;I)V

    .line 225
    .line 226
    .line 227
    :goto_7
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 228
    .line 229
    return-object p1

    .line 230
    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 231
    .line 232
    const-string p2, "Label must not be blank"

    .line 233
    .line 234
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    throw p1

    .line 238
    nop

    .line 239
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
