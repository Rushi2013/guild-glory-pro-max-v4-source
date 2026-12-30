.class public final Lq1/c;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic h:Lq1/f;

.field public final synthetic i:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;Lq1/f;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lq1/c;->h:Lq1/f;

    .line 2
    .line 3
    iput-object p1, p0, Lq1/c;->i:Ljava/util/ArrayList;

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
    .locals 2

    .line 1
    new-instance p1, Lq1/c;

    .line 2
    .line 3
    iget-object v0, p0, Lq1/c;->i:Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object v1, p0, Lq1/c;->h:Lq1/f;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, p2}, Lq1/c;-><init>(Ljava/util/ArrayList;Lq1/f;Lv1/d;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lq1/c;->h:Lq1/f;

    .line 5
    .line 6
    iget-object v0, p1, Lq1/f;->c:Lp1/u;

    .line 7
    .line 8
    sget-object v1, Lp1/b;->a:Ljava/util/Set;

    .line 9
    .line 10
    iget-object v1, p0, Lq1/c;->i:Ljava/util/ArrayList;

    .line 11
    .line 12
    new-instance v2, Lorg/json/JSONArray;

    .line 13
    .line 14
    invoke-direct {v2}, Lorg/json/JSONArray;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-eqz v4, :cond_4

    .line 26
    .line 27
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    check-cast v4, Lp1/J;

    .line 32
    .line 33
    new-instance v5, Lorg/json/JSONObject;

    .line 34
    .line 35
    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    .line 36
    .line 37
    .line 38
    iget-object v6, v4, Lp1/J;->a:Ljava/lang/String;

    .line 39
    .line 40
    const-string v7, "uid"

    .line 41
    .line 42
    invoke-virtual {v5, v7, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 43
    .line 44
    .line 45
    iget-object v6, v4, Lp1/J;->b:Ljava/lang/String;

    .line 46
    .line 47
    const-string v7, "password"

    .line 48
    .line 49
    invoke-virtual {v5, v7, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 50
    .line 51
    .line 52
    const-string v6, "name"

    .line 53
    .line 54
    iget-object v7, v4, Lp1/J;->c:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v5, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 57
    .line 58
    .line 59
    const-string v6, "region"

    .line 60
    .line 61
    iget-object v7, v4, Lp1/J;->d:Ljava/lang/String;

    .line 62
    .line 63
    invoke-virtual {v5, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 64
    .line 65
    .line 66
    iget-object v6, v4, Lp1/J;->e:Ljava/lang/Integer;

    .line 67
    .line 68
    if-nez v6, :cond_0

    .line 69
    .line 70
    sget-object v6, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    .line 71
    .line 72
    :cond_0
    const-string v7, "honor_score"

    .line 73
    .line 74
    invoke-virtual {v5, v7, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 75
    .line 76
    .line 77
    iget-object v6, v4, Lp1/J;->f:Ljava/lang/Integer;

    .line 78
    .line 79
    if-nez v6, :cond_1

    .line 80
    .line 81
    sget-object v6, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    .line 82
    .line 83
    :cond_1
    const-string v7, "br_rank"

    .line 84
    .line 85
    invoke-virtual {v5, v7, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 86
    .line 87
    .line 88
    iget-object v6, v4, Lp1/J;->g:Ljava/lang/Integer;

    .line 89
    .line 90
    if-nez v6, :cond_2

    .line 91
    .line 92
    sget-object v6, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    .line 93
    .line 94
    :cond_2
    const-string v7, "level"

    .line 95
    .line 96
    invoke-virtual {v5, v7, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 97
    .line 98
    .line 99
    iget-object v6, v4, Lp1/J;->h:Ljava/lang/Long;

    .line 100
    .line 101
    if-nez v6, :cond_3

    .line 102
    .line 103
    sget-object v6, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    .line 104
    .line 105
    :cond_3
    const-string v7, "ingame_id"

    .line 106
    .line 107
    invoke-virtual {v5, v7, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 108
    .line 109
    .line 110
    const-string v6, "enabled"

    .line 111
    .line 112
    iget-boolean v4, v4, Lp1/J;->i:Z

    .line 113
    .line 114
    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v2, v5}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 118
    .line 119
    .line 120
    goto :goto_0

    .line 121
    :cond_4
    invoke-virtual {v2}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    const-string v3, "toString(...)"

    .line 126
    .line 127
    invoke-static {v2, v3}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 131
    .line 132
    .line 133
    invoke-static {}, Lp1/r;->g()Z

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    const/4 v4, 0x0

    .line 138
    if-eqz v3, :cond_6

    .line 139
    .line 140
    invoke-static {}, Lp1/r;->j()Z

    .line 141
    .line 142
    .line 143
    move-result v3

    .line 144
    if-nez v3, :cond_5

    .line 145
    .line 146
    goto :goto_1

    .line 147
    :cond_5
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    const-wide/16 v5, 0xf

    .line 152
    .line 153
    const-string v3, "import_accounts"

    .line 154
    .line 155
    invoke-virtual {v0, v3, v2, v5, v6}, Lp1/u;->a(Ljava/lang/String;[Ljava/lang/Object;J)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v0

    .line 159
    goto :goto_2

    .line 160
    :cond_6
    :goto_1
    move-object v0, v4

    .line 161
    :goto_2
    if-eqz v0, :cond_b

    .line 162
    .line 163
    invoke-static {v0}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    if-eqz v2, :cond_7

    .line 168
    .line 169
    goto :goto_4

    .line 170
    :cond_7
    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    .line 171
    .line 172
    invoke-direct {v2, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 173
    .line 174
    .line 175
    goto :goto_3

    .line 176
    :catchall_0
    move-object v2, v4

    .line 177
    :goto_3
    if-nez v2, :cond_8

    .line 178
    .line 179
    const-string v4, "Import failed: invalid engine response"

    .line 180
    .line 181
    goto :goto_5

    .line 182
    :cond_8
    const-string v0, "ok"

    .line 183
    .line 184
    const/4 v3, 0x0

    .line 185
    invoke-virtual {v2, v0, v3}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-nez v0, :cond_a

    .line 190
    .line 191
    const-string p1, "error"

    .line 192
    .line 193
    invoke-virtual {v2, p1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    invoke-static {p1}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    if-eqz v0, :cond_9

    .line 202
    .line 203
    const-string p1, "unknown error"

    .line 204
    .line 205
    :cond_9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 206
    .line 207
    const-string v1, "Import failed: "

    .line 208
    .line 209
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v4

    .line 219
    goto :goto_5

    .line 220
    :cond_a
    iget-object p1, p1, Lq1/f;->d:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 221
    .line 222
    invoke-virtual {p1, v1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->importAccounts(Ljava/util/List;)Ljava/lang/String;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    if-eqz p1, :cond_c

    .line 227
    .line 228
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 229
    .line 230
    .line 231
    move-result v0

    .line 232
    new-instance v1, Ljava/lang/StringBuilder;

    .line 233
    .line 234
    const-string v2, "Imported "

    .line 235
    .line 236
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 237
    .line 238
    .line 239
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 240
    .line 241
    .line 242
    const-string v0, " accounts, engine sync warning: "

    .line 243
    .line 244
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 245
    .line 246
    .line 247
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 251
    .line 252
    .line 253
    move-result-object v4

    .line 254
    goto :goto_5

    .line 255
    :cond_b
    :goto_4
    const-string v4, "Import failed: engine unavailable"

    .line 256
    .line 257
    :cond_c
    :goto_5
    return-object v4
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
    invoke-virtual {p0, p1, p2}, Lq1/c;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lq1/c;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lq1/c;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
