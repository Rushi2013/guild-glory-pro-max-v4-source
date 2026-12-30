.class public final synthetic Lo1/G;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lo1/G;->d:I

    iput-object p2, p0, Lo1/G;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lo1/G;->d:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p1

    .line 9
    .line 10
    check-cast v1, Ljava/lang/String;

    .line 11
    .line 12
    const-string v2, "value"

    .line 13
    .line 14
    invoke-static {v1, v2}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lp1/r;->j()Z

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    iget-object v3, v0, Lo1/G;->e:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v3, Lq1/f;

    .line 24
    .line 25
    if-eqz v2, :cond_3

    .line 26
    .line 27
    invoke-static {}, Lp1/r;->g()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_3

    .line 32
    .line 33
    invoke-static {}, Lp1/r;->g()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_4

    .line 38
    .line 39
    invoke-static {}, Lp1/r;->i()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_0

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_0
    invoke-virtual {v3}, Lq1/f;->h()Lq1/i;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    new-instance v2, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    const/4 v6, 0x0

    .line 60
    :goto_0
    if-ge v6, v5, :cond_2

    .line 61
    .line 62
    invoke-virtual {v1, v6}, Ljava/lang/String;->charAt(I)C

    .line 63
    .line 64
    .line 65
    move-result v7

    .line 66
    invoke-static {v7}, Ljava/lang/Character;->isDigit(C)Z

    .line 67
    .line 68
    .line 69
    move-result v8

    .line 70
    if-eqz v8, :cond_1

    .line 71
    .line 72
    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/Appendable;

    .line 73
    .line 74
    .line 75
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    const-string v2, "toString(...)"

    .line 83
    .line 84
    invoke-static {v1, v2}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    const/16 v2, 0x14

    .line 88
    .line 89
    invoke-static {v1, v2}, LL1/g;->C0(Ljava/lang/String;I)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v21

    .line 93
    const/16 v23, 0x0

    .line 94
    .line 95
    const v26, 0x1effff

    .line 96
    .line 97
    .line 98
    const/4 v5, 0x0

    .line 99
    const/4 v6, 0x0

    .line 100
    const/4 v7, 0x0

    .line 101
    const/4 v8, 0x0

    .line 102
    const/4 v9, 0x0

    .line 103
    const/4 v10, 0x0

    .line 104
    const/4 v11, 0x0

    .line 105
    const/4 v12, 0x0

    .line 106
    const/4 v13, 0x0

    .line 107
    const/4 v14, 0x0

    .line 108
    const/4 v15, 0x0

    .line 109
    const/16 v16, 0x0

    .line 110
    .line 111
    const/16 v17, 0x0

    .line 112
    .line 113
    const/16 v18, 0x0

    .line 114
    .line 115
    const/16 v19, 0x0

    .line 116
    .line 117
    const/16 v20, 0x0

    .line 118
    .line 119
    const/16 v22, 0x0

    .line 120
    .line 121
    const/16 v24, 0x0

    .line 122
    .line 123
    const/16 v25, 0x0

    .line 124
    .line 125
    invoke-static/range {v4 .. v26}, Lq1/i;->a(Lq1/i;ZZZZIIILjava/lang/Double;IILjava/lang/String;Ljava/lang/String;IIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)Lq1/i;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v3, v1}, Lq1/f;->l(Lq1/i;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v3}, Lq1/f;->j()V

    .line 133
    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_3
    invoke-virtual {v3}, Lq1/f;->g()V

    .line 137
    .line 138
    .line 139
    :cond_4
    :goto_1
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 140
    .line 141
    return-object v1

    .line 142
    :pswitch_0
    move-object/from16 v1, p1

    .line 143
    .line 144
    check-cast v1, Ls/f;

    .line 145
    .line 146
    const-string v2, "$this$LazyColumn"

    .line 147
    .line 148
    invoke-static {v1, v2}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    iget-object v2, v0, Lo1/G;->e:Ljava/lang/Object;

    .line 152
    .line 153
    check-cast v2, Lq1/i;

    .line 154
    .line 155
    iget-object v2, v2, Lq1/i;->p:Ljava/util/List;

    .line 156
    .line 157
    new-instance v3, Lo1/H;

    .line 158
    .line 159
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 160
    .line 161
    .line 162
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 163
    .line 164
    .line 165
    move-result v4

    .line 166
    new-instance v5, LA/y;

    .line 167
    .line 168
    const/16 v6, 0x14

    .line 169
    .line 170
    invoke-direct {v5, v3, v6, v2}, LA/y;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 171
    .line 172
    .line 173
    new-instance v3, LA/h0;

    .line 174
    .line 175
    const/16 v6, 0x15

    .line 176
    .line 177
    invoke-direct {v3, v6, v2}, LA/h0;-><init>(ILjava/lang/Object;)V

    .line 178
    .line 179
    .line 180
    new-instance v6, LH0/c;

    .line 181
    .line 182
    const/4 v7, 0x1

    .line 183
    invoke-direct {v6, v7, v2}, LH0/c;-><init>(ILjava/lang/Object;)V

    .line 184
    .line 185
    .line 186
    new-instance v2, LO/o;

    .line 187
    .line 188
    const v7, -0x410876af

    .line 189
    .line 190
    .line 191
    const/4 v8, 0x1

    .line 192
    invoke-direct {v2, v7, v6, v8}, LO/o;-><init>(ILjava/lang/Object;Z)V

    .line 193
    .line 194
    .line 195
    new-instance v6, LF0/n;

    .line 196
    .line 197
    invoke-direct {v6, v5, v3, v2}, LF0/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    iget-object v1, v1, Ls/f;->a:LA/l;

    .line 201
    .line 202
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 203
    .line 204
    .line 205
    if-ltz v4, :cond_6

    .line 206
    .line 207
    if-nez v4, :cond_5

    .line 208
    .line 209
    goto :goto_2

    .line 210
    :cond_5
    new-instance v2, Lt/h;

    .line 211
    .line 212
    iget v3, v1, LA/l;->d:I

    .line 213
    .line 214
    invoke-direct {v2, v3, v4, v6}, Lt/h;-><init>(IILF0/n;)V

    .line 215
    .line 216
    .line 217
    iget v3, v1, LA/l;->d:I

    .line 218
    .line 219
    add-int/2addr v3, v4

    .line 220
    iput v3, v1, LA/l;->d:I

    .line 221
    .line 222
    iget-object v1, v1, LA/l;->e:Ljava/lang/Object;

    .line 223
    .line 224
    check-cast v1, LI/d;

    .line 225
    .line 226
    invoke-virtual {v1, v2}, LI/d;->b(Ljava/lang/Object;)V

    .line 227
    .line 228
    .line 229
    :goto_2
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 230
    .line 231
    return-object v1

    .line 232
    :cond_6
    const-string v1, "size should be >=0, but was "

    .line 233
    .line 234
    invoke-static {v1, v4}, LA/m;->d(Ljava/lang/String;I)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 239
    .line 240
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v1

    .line 244
    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 245
    .line 246
    .line 247
    throw v2

    .line 248
    nop

    .line 249
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
