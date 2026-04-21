# 🧪 Como Testar os Novos Botões

## Compilação

### 1. Compilar o Projeto
```bash
cd OrangeX-Client-master
./gradlew build
```

### 2. Executar o Cliente
```bash
./gradlew runClient
```

---

## Onde Ver os Novos Botões

### Toggle Switches (BooleanComponent)
1. Abra o jogo
2. Pressione a tecla do ClickGUI (geralmente `Right Shift`)
3. Navegue até qualquer módulo
4. Clique no módulo para expandir
5. Todos os `BooleanValue` agora têm o novo design de toggle

**Exemplo de módulos com toggles:**
- Sprint
- Fly
- NoFall
- FullBright
- Qualquer módulo com opções boolean

### Botões Arredondados (RoundedButton)
1. Abra o jogo
2. Vá para o menu principal
3. Abra o Alt Manager (se disponível)
4. Clique em "Add Cracked"
5. Você verá os novos botões "Save" e "Back" arredondados

---

## Testes Recomendados

### ✅ Teste 1: Animação do Toggle
1. Abra o ClickGUI
2. Clique em um toggle várias vezes rapidamente
3. **Esperado:** Animação suave sem travamentos

### ✅ Teste 2: Hover nos Botões
1. Passe o mouse sobre um botão
2. **Esperado:** Cor muda suavemente
3. Tire o mouse
4. **Esperado:** Cor volta suavemente ao normal

### ✅ Teste 3: Toggle em Diferentes Estados
1. Ligue um toggle (deve ficar verde)
2. Desligue o toggle (deve ficar cinza)
3. **Esperado:** Transição suave de cor e posição do círculo

### ✅ Teste 4: Botões Desabilitados
1. Encontre um botão desabilitado (se houver)
2. **Esperado:** Cor escurecida, não responde a cliques

### ✅ Teste 5: Performance
1. Abra o ClickGUI com muitos toggles
2. Verifique o FPS (F3)
3. **Esperado:** Sem queda significativa de FPS

---

## Solução de Problemas

### Problema: Botões não aparecem arredondados
**Solução:** Verifique se o OpenGL está habilitado corretamente. Alguns drivers antigos podem não suportar.

### Problema: Animação está travando
**Solução:** Verifique se o FPS está muito baixo. As animações são baseadas em delta time, mas FPS muito baixo pode causar travamentos visuais.

### Problema: Cores estão erradas
**Solução:** Verifique se você está usando o formato de cor correto (0xAARRGGBB). O primeiro byte é o alpha (transparência).

### Problema: Botões não respondem a cliques
**Solução:** Verifique se o botão não está desabilitado e se as coordenadas de clique estão corretas.

---

## Customização Adicional

### Mudar Cores do Toggle
Edite `BooleanComponent.java`:
```java
int offColor = 0xFF3A3A3A;  // Cor quando desligado
int onColor = 0xFF4CAF50;   // Cor quando ligado
```

### Mudar Velocidade da Animação
Edite o valor em `smoothLerp`:
```java
animationProgress = GuiRenderUtils.smoothLerp(animationProgress, targetProgress, 0.15);
//                                                                                  ^^^^
//                                                                          Aumente para mais rápido
//                                                                          Diminua para mais lento
```

### Mudar Tamanho do Toggle
Edite `BooleanComponent.java`:
```java
double toggleWidth = 32;   // Largura do toggle
double toggleHeight = 16;  // Altura do toggle
```

### Criar Novos Estilos de Botão
Crie uma nova classe estendendo `RoundedButton`:
```java
public class MyCustomButton extends RoundedButton {
    public MyCustomButton(int buttonId, int x, int y, String buttonText) {
        super(buttonId, x, y, buttonText);
        // Customize aqui
        this.setNormalColor(0xFF123456);
        this.setHoverColor(0xFF234567);
        this.setCornerRadius(15.0);
    }
}
```

---

## Checklist de Verificação

Antes de considerar completo, verifique:

- [ ] Toggles aparecem arredondados
- [ ] Animação do círculo é suave
- [ ] Cor muda de cinza para verde
- [ ] Botões têm cantos arredondados
- [ ] Hover funciona nos botões
- [ ] Texto está centralizado
- [ ] Sem erros no console
- [ ] FPS não caiu significativamente
- [ ] Funciona em diferentes resoluções
- [ ] Funciona com GUI scale diferente

---

## Próximos Passos

Após testar, você pode:

1. **Aplicar em mais telas:** Use `RoundedButton` em outras GUIs
2. **Criar variações:** Faça botões com ícones, gradientes, etc.
3. **Adicionar sons:** Adicione feedback sonoro aos cliques
4. **Criar mais componentes:** Sliders arredondados, dropdowns, etc.

---

## Suporte

Se encontrar problemas:
1. Verifique os logs do Minecraft
2. Confirme que todos os arquivos foram modificados corretamente
3. Recompile o projeto do zero
4. Verifique a versão do Java (recomendado: Java 8)

---

**Boa sorte com os testes! 🚀**
