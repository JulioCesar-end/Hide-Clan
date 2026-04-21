# Botões Arredondados com Animação Suave

Este projeto agora possui botões modernos e arredondados com animações suaves de ligar/desligar.

## 🎨 Componentes Implementados

### 1. BooleanComponent (Toggle Switch)
Botão toggle estilo iOS com animação suave de deslizamento.

**Características:**
- Design arredondado moderno
- Animação suave do círculo interno
- Transição de cor suave (cinza → verde)
- Efeito hover sutil
- Dimensões: 32x16 pixels

**Cores:**
- Desligado: `#3A3A3A` (cinza escuro)
- Ligado: `#4CAF50` (verde)
- Círculo: `#FFFFFF` (branco)

**Localização:** `cn.xiaozhou233.orangex.ui.clickgui.component.impl.BooleanComponent`

### 2. RoundedButton (Botão Arredondado)
Botão customizado para substituir os GuiButton padrão do Minecraft.

**Características:**
- Cantos arredondados customizáveis
- Animação suave de hover
- Cores totalmente customizáveis
- Texto centralizado
- Suporte para estado desabilitado

**Exemplo de uso:**
```java
// Botão verde (para ações positivas como "Save", "Confirm")
this.buttonList.add(new RoundedButton(1, x, y, 100, 20, "Save")
    .setNormalColor(0xFF4CAF50)
    .setHoverColor(0xFF45A049)
    .setCornerRadius(10.0));

// Botão cinza (para ações neutras como "Back", "Cancel")
this.buttonList.add(new RoundedButton(0, x, y, 100, 20, "Back")
    .setNormalColor(0xFF2C2C2C)
    .setHoverColor(0xFF3A3A3A)
    .setCornerRadius(10.0));

// Botão vermelho (para ações destrutivas como "Delete")
this.buttonList.add(new RoundedButton(2, x, y, 100, 20, "Delete")
    .setNormalColor(0xFFF44336)
    .setHoverColor(0xFFD32F2F)
    .setCornerRadius(10.0));
```

**Localização:** `cn.xiaozhou233.orangex.ui.component.RoundedButton`

## 🛠️ Métodos Utilitários Adicionados

### GuiRenderUtils

Novos métodos adicionados para suportar os componentes arredondados:

#### `drawRoundedRect(double x, double y, double width, double height, double radius, int color)`
Desenha um retângulo com cantos arredondados.

**Parâmetros:**
- `x, y`: Posição
- `width, height`: Dimensões
- `radius`: Raio dos cantos arredondados
- `color`: Cor no formato ARGB (0xAARRGGBB)

#### `drawCircle(double x, double y, double radius, int color)`
Desenha um círculo perfeito.

**Parâmetros:**
- `x, y`: Centro do círculo
- `radius`: Raio
- `color`: Cor no formato ARGB

#### `smoothLerp(double current, double target, double speed)`
Interpolação suave entre dois valores (usado para animações).

**Parâmetros:**
- `current`: Valor atual
- `target`: Valor alvo
- `speed`: Velocidade da interpolação (0.0 - 1.0)

**Retorna:** Novo valor interpolado

## 🎯 Como Usar

### Para Toggle Switches (BooleanValue)
O componente `BooleanComponent` já está integrado ao sistema de valores do ClickGUI. Todos os `BooleanValue` automaticamente usarão o novo design.

### Para Botões Normais
Substitua `GuiButton` por `RoundedButton` em suas telas:

**Antes:**
```java
this.buttonList.add(new GuiButton(1, x, y, 100, 20, "Texto"));
```

**Depois:**
```java
this.buttonList.add(new RoundedButton(1, x, y, 100, 20, "Texto")
    .setNormalColor(0xFF2C2C2C)
    .setHoverColor(0xFF3A3A3A)
    .setCornerRadius(10.0));
```

## 🎨 Paleta de Cores Recomendada

```java
// Cores primárias
int GREEN = 0xFF4CAF50;      // Ações positivas
int RED = 0xFFF44336;        // Ações destrutivas
int BLUE = 0xFF2196F3;       // Ações informativas
int ORANGE = 0xFFFF9800;     // Avisos

// Cores neutras
int DARK_GRAY = 0xFF2C2C2C;  // Fundo escuro
int GRAY = 0xFF3A3A3A;       // Fundo hover
int LIGHT_GRAY = 0xFF757575; // Texto secundário
int WHITE = 0xFFFFFFFF;      // Texto principal

// Cores de estado
int TOGGLE_OFF = 0xFF3A3A3A; // Toggle desligado
int TOGGLE_ON = 0xFF4CAF50;  // Toggle ligado
```

## ⚡ Performance

As animações são otimizadas usando:
- Interpolação suave baseada em delta time
- Renderização eficiente com OpenGL
- Cálculos de animação apenas quando necessário

## 📝 Notas

- Todos os botões são compatíveis com o sistema existente do Minecraft
- As animações funcionam em qualquer taxa de FPS
- Os componentes suportam estados hover, disabled e normal
- O código é totalmente customizável e extensível

## 🔧 Arquivos Modificados

1. `GuiRenderUtils.java` - Adicionados métodos de renderização arredondada
2. `BooleanComponent.java` - Redesenhado com toggle moderno
3. `RoundedButton.java` - Nova classe de botão arredondado (criada)
4. `GUIAddCracked.java` - Exemplo de implementação (atualizado)

---

**Desenvolvido para OrangeX Client**
