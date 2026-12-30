.class public final LH0/e;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:J

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;JI)V
    .locals 0

    .line 1
    iput p4, p0, LH0/e;->e:I

    iput-object p1, p0, LH0/e;->g:Ljava/lang/Object;

    iput-wide p2, p0, LH0/e;->f:J

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, LH0/e;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LH0/e;->g:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lq0/K;

    .line 9
    .line 10
    invoke-virtual {v0}, Lq0/K;->a()Lq0/Z;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lq0/Z;->G0()Lq0/O;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-wide v1, p0, LH0/e;->f:J

    .line 22
    .line 23
    invoke-interface {v0, v1, v2}, Lo0/D;->a(J)Lo0/M;

    .line 24
    .line 25
    .line 26
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 27
    .line 28
    return-object v0

    .line 29
    :pswitch_0
    iget-object v0, p0, LH0/e;->g:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v0, LZ/J;

    .line 32
    .line 33
    check-cast v0, LZ/M;

    .line 34
    .line 35
    iget-wide v1, p0, LH0/e;->f:J

    .line 36
    .line 37
    invoke-virtual {v0, v1, v2}, LZ/M;->G(J)Landroid/graphics/Shader;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    return-object v0

    .line 42
    nop

    .line 43
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
