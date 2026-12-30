.class public final LA/f;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:LA/o;

.field public final synthetic f:Z

.field public final synthetic g:Z


# direct methods
.method public constructor <init>(LA/o;ZZ)V
    .locals 0

    .line 1
    iput-object p1, p0, LA/f;->e:LA/o;

    .line 2
    .line 3
    iput-boolean p2, p0, LA/f;->f:Z

    .line 4
    .line 5
    iput-boolean p3, p0, LA/f;->g:Z

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Lx0/i;

    .line 2
    .line 3
    iget-object v0, p0, LA/f;->e:LA/o;

    .line 4
    .line 5
    invoke-interface {v0}, LA/o;->a()J

    .line 6
    .line 7
    .line 8
    move-result-wide v3

    .line 9
    sget-object v0, LA/G;->c:Lx0/s;

    .line 10
    .line 11
    new-instance v7, LA/F;

    .line 12
    .line 13
    iget-boolean v1, p0, LA/f;->f:Z

    .line 14
    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    sget-object v1, Lw/F;->e:Lw/F;

    .line 18
    .line 19
    :goto_0
    move-object v2, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    sget-object v1, Lw/F;->f:Lw/F;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :goto_1
    iget-boolean v1, p0, LA/f;->g:Z

    .line 25
    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    :goto_2
    move v5, v1

    .line 30
    goto :goto_3

    .line 31
    :cond_1
    const/4 v1, 0x3

    .line 32
    goto :goto_2

    .line 33
    :goto_3
    invoke-static {v3, v4}, LY/d;->b0(J)Z

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    move-object v1, v7

    .line 38
    invoke-direct/range {v1 .. v6}, LA/F;-><init>(Lw/F;JIZ)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, v0, v7}, Lx0/i;->c(Lx0/s;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 45
    .line 46
    return-object p1
.end method
