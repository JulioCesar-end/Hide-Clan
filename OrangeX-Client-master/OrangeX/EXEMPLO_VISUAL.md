# 🎨 Exemplos Visuais dos Novos Botões

## Toggle Switch (BooleanComponent)

### Estado Desligado
```
┌─────────────────────────────────┐
│  Nome da Opção      ╭─────╮     │
│                     │ ○   │     │
│                     ╰─────╯     │
└─────────────────────────────────┘
```
- Fundo: Cinza escuro (#3A3A3A)
- Círculo: Branco, posicionado à esquerda

### Estado Ligado
```
┌─────────────────────────────────┐
│  Nome da Opção      ╭─────╮     │
│                     │   ○ │     │
│                     ╰─────╯     │
└─────────────────────────────────┘
```
- Fundo: Verde (#4CAF50)
- Círculo: Branco, posicionado à direita

### Animação
O círculo desliza suavemente da esquerda para a direita (ou vice-versa) com uma animação fluida de 150ms.

---

## Botões Arredondados (RoundedButton)

### Botão Normal
```
╭──────────────╮
│    Save      │
╰──────────────╯
```
- Cantos arredondados (raio: 10px)
- Cor de fundo customizável
- Texto centralizado

### Botão com Hover
```
╭──────────────╮
│    Save      │  ← Cor mais clara
╰──────────────╯
```
- Transição suave de cor ao passar o mouse
- Animação de 150ms

### Botão Desabilitado
```
╭──────────────╮
│    Save      │  ← 50% mais escuro
╰──────────────╯
```
- Cor e texto escurecidos
- Não responde a cliques

---

## Exemplos de Código Completos

### 1. Toggle Switch Simples
```java
// Já integrado automaticamente em BooleanValue
BooleanValue myOption = new BooleanValue("Enable Feature", true);
```

### 2. Botão de Confirmação (Verde)
```java
RoundedButton saveButton = new RoundedButton(1, x, y, 100, 20, "Save")
    .setNormalColor(0xFF4CAF50)  // Verde
    .setHoverColor(0xFF45A049)   // Verde mais escuro
    .setCornerRadius(10.0);      // Bem arredondado
```

### 3. Botão de Cancelamento (Cinza)
```java
RoundedButton cancelButton = new RoundedButton(2, x, y, 100, 20, "Cancel")
    .setNormalColor(0xFF2C2C2C)  // Cinza escuro
    .setHoverColor(0xFF3A3A3A)   // Cinza médio
    .setCornerRadius(10.0);
```

### 4. Botão de Exclusão (Vermelho)
```java
RoundedButton deleteButton = new RoundedButton(3, x, y, 100, 20, "Delete")
    .setNormalColor(0xFFF44336)  // Vermelho
    .setHoverColor(0xFFD32F2F)   // Vermelho escuro
    .setCornerRadius(10.0);
```

### 5. Botão Informativo (Azul)
```java
RoundedButton infoButton = new RoundedButton(4, x, y, 100, 20, "Info")
    .setNormalColor(0xFF2196F3)  // Azul
    .setHoverColor(0xFF1976D2)   // Azul escuro
    .setCornerRadius(10.0);
```

### 6. Botão de Aviso (Laranja)
```java
RoundedButton warningButton = new RoundedButton(5, x, y, 100, 20, "Warning")
    .setNormalColor(0xFFFF9800)  // Laranja
    .setHoverColor(0xFFF57C00)   // Laranja escuro
    .setCornerRadius(10.0);
```

---

## Comparação: Antes vs Depois

### Toggle Switch

**ANTES:**
```
☐ Enable Feature  (Quadrado simples, sem animação)
```

**DEPOIS:**
```
Enable Feature  ╭─────╮
                │ ○   │  (Toggle moderno com animação)
                ╰─────╯
```

### Botões

**ANTES:**
```
┌──────────────┐
│    Save      │  (Retângulo simples do Minecraft)
└──────────────┘
```

**DEPOIS:**
```
╭──────────────╮
│    Save      │  (Arredondado com animação suave)
╰──────────────╯
```

---

## Características Técnicas

### Animações
- **Duração:** ~150ms (ajustável via speed parameter)
- **Tipo:** Interpolação suave (smooth lerp)
- **FPS Independent:** Funciona em qualquer taxa de quadros

### Renderização
- **OpenGL:** Usa Tessellator para formas suaves
- **Anti-aliasing:** GL_LINE_SMOOTH ativado
- **Blending:** Alpha blending para transparência

### Performance
- **Otimizado:** Apenas recalcula quando necessário
- **Leve:** Mínimo impacto no FPS
- **Eficiente:** Usa delta time para animações

---

## Dicas de Design

### Cores Semânticas
- 🟢 **Verde:** Ações positivas (Save, Confirm, Enable)
- 🔴 **Vermelho:** Ações destrutivas (Delete, Remove, Disable)
- 🔵 **Azul:** Ações informativas (Info, Details, View)
- 🟠 **Laranja:** Avisos (Warning, Caution)
- ⚫ **Cinza:** Ações neutras (Back, Cancel, Close)

### Raio dos Cantos
- **10px:** Botões normais (recomendado)
- **8px:** Botões menores
- **12-15px:** Botões grandes ou destaque
- **height/2:** Botões totalmente arredondados (pílula)

### Tamanhos Recomendados
- **Pequeno:** 80x18
- **Médio:** 100x20 (padrão)
- **Grande:** 120x24
- **Toggle:** 32x16 (fixo)

---

**Aproveite os novos botões modernos! 🎉**
