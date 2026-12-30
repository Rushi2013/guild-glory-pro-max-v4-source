.class public final LJ0/b;
.super Landroid/text/style/CharacterStyle;
.source "SourceFile"

# interfaces
.implements Landroid/text/style/UpdateAppearance;


# instance fields
.field public final a:LZ/M;

.field public final b:F

.field public final c:LG/j0;

.field public final d:LG/F;


# direct methods
.method public constructor <init>(LZ/M;F)V
    .locals 2

    .line 1
    invoke-direct {p0}, Landroid/text/style/CharacterStyle;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ0/b;->a:LZ/M;

    .line 5
    .line 6
    iput p2, p0, LJ0/b;->b:F

    .line 7
    .line 8
    new-instance p1, LY/i;

    .line 9
    .line 10
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    invoke-direct {p1, v0, v1}, LY/i;-><init>(J)V

    .line 16
    .line 17
    .line 18
    sget-object p2, LG/W;->i:LG/W;

    .line 19
    .line 20
    invoke-static {p1, p2}, LG/d;->J(Ljava/lang/Object;LG/M0;)LG/j0;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, LJ0/b;->c:LG/j0;

    .line 25
    .line 26
    new-instance p1, LA/K;

    .line 27
    .line 28
    const/4 p2, 0x7

    .line 29
    invoke-direct {p1, p2, p0}, LA/K;-><init>(ILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p1}, LG/d;->B(Lkotlin/jvm/functions/Function0;)LG/F;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, LJ0/b;->d:LG/F;

    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final updateDrawState(Landroid/text/TextPaint;)V
    .locals 1

    .line 1
    iget v0, p0, LJ0/b;->b:F

    .line 2
    .line 3
    invoke-static {p1, v0}, LH0/k;->b(Landroid/text/TextPaint;F)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LJ0/b;->d:LG/F;

    .line 7
    .line 8
    invoke-virtual {v0}, LG/F;->getValue()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Landroid/graphics/Shader;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 15
    .line 16
    .line 17
    return-void
.end method
