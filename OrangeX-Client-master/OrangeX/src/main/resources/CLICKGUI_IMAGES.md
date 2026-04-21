# Como Usar Imagens na ClickGUI

## Estrutura de Pastas

Coloque suas imagens em:
```
OrangeX/src/main/resources/textures/gui/
```

## Formatos Suportados
- PNG (recomendado - suporta transparência)
- JPG/JPEG
- GIF

## Exemplo de Uso

### 1. Carregar uma Imagem

```java
import cn.xiaozhou233.orangex.ui.clickgui.utils.ImageUtil;
import net.minecraft.util.ResourceLocation;

// Carregar imagem (é automaticamente cacheada)
ResourceLocation logo = ImageUtil.loadImage("textures/gui/eternal_logo.png");
```

### 2. Desenhar a Imagem

```java
// Desenhar imagem simples
if (logo != null) {
    ImageUtil.drawImage(logo, x, y, width, height);
}

// Desenhar imagem com cor/tint
if (logo != null) {
    int color = 0xFFA050F0; // ARGB format (roxo com alpha)
    ImageUtil.drawImageWithColor(logo, x, y, width, height, color);
}
```

### 3. Exemplo Completo - Logo no Header

```java
private void drawTopbar(int mx, int my) {
    // Carregar logo
    ResourceLocation logo = ImageUtil.loadImage("textures/gui/eternal_logo.png");
    
    // Desenhar logo (32x32 pixels)
    if (logo != null) {
        float logoSize = 32;
        float logoY = (TOPBAR_H - logoSize) / 2f;
        ImageUtil.drawImage(logo, PAD, logoY, logoSize, logoSize);
    }
    
    // Desenhar texto ao lado do logo
    String eternal = "Eternal";
    float textX = PAD + 32 + 8; // Logo width + spacing
    font.drawStringWithShadow(eternal, textX, ty, C_LOGO_TEXT.getRGB());
}
```

### 4. Ícones para Categorias

```java
private void drawSidebar(int mx, int my) {
    // Carregar ícones
    ResourceLocation combatIcon = ImageUtil.loadImage("textures/gui/icons/combat.png");
    ResourceLocation movementIcon = ImageUtil.loadImage("textures/gui/icons/movement.png");
    
    for (ModuleCategory cat : ModuleCategory.values()) {
        // Desenhar ícone da categoria
        ResourceLocation icon = getIconForCategory(cat);
        if (icon != null) {
            ImageUtil.drawImage(icon, PAD + 4, cy + 6, 18, 18);
        }
        
        // Desenhar nome da categoria
        font.drawString(cat.name(), PAD + 26, cy + 8, color);
    }
}

private ResourceLocation getIconForCategory(ModuleCategory cat) {
    switch (cat) {
        case COMBAT: return ImageUtil.loadImage("textures/gui/icons/combat.png");
        case MOVEMENT: return ImageUtil.loadImage("textures/gui/icons/movement.png");
        case RENDER: return ImageUtil.loadImage("textures/gui/icons/render.png");
        default: return null;
    }
}
```

### 5. Background Customizado

```java
private void drawBackground() {
    ResourceLocation bg = ImageUtil.loadImage("textures/gui/background.png");
    if (bg != null) {
        // Desenhar background com transparência
        int color = 0x80FFFFFF; // 50% transparente
        ImageUtil.drawImageWithColor(bg, 0, 0, WIN_W, WIN_H, color);
    }
}
```

## Dicas

1. **Otimização**: Imagens são automaticamente cacheadas. Não precisa se preocupar com performance.

2. **Transparência**: Use PNG para imagens com transparência (logos, ícones).

3. **Tamanho**: Recomendado usar imagens em tamanhos próximos ao que serão renderizadas para melhor qualidade.

4. **Cores**: Use `drawImageWithColor` para aplicar tints/cores nas imagens (útil para ícones que mudam de cor).

5. **Limpeza**: Se precisar limpar o cache de imagens:
   ```java
   ImageUtil.clearCache();
   ```

## Exemplos de Estrutura

```
OrangeX/src/main/resources/
├── textures/
│   └── gui/
│       ├── eternal_logo.png          (Logo principal)
│       ├── background.png            (Background opcional)
│       └── icons/
│           ├── combat.png            (Ícone Combat)
│           ├── movement.png          (Ícone Movement)
│           ├── render.png            (Ícone Render)
│           ├── misc.png              (Ícone Misc)
│           └── player.png            (Ícone Player)
```
