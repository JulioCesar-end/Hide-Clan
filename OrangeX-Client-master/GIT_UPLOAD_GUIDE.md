# 📤 Guia de Upload para GitHub

## 🔧 Pré-requisitos

1. **Instalar Git**
   - Download: https://git-scm.com/download/win
   - Instale com as opções padrão

2. **Configurar Git** (primeira vez apenas)
   ```bash
   git config --global user.name "JulioCesar-end"
   git config --global user.email "seu-email@exemplo.com"
   ```

## 🚀 Comandos para Upload

### Opção 1: Repositório Novo (Vazio)

Abra o PowerShell ou Git Bash na pasta `OrangeX-Client-master` e execute:

```bash
# Inicializar repositório
git init

# Adicionar todos os arquivos
git add .

# Fazer o primeiro commit
git commit -m "Initial commit: ClanHider with modern GUI and tag management system"

# Conectar ao repositório remoto
git remote add origin https://github.com/JulioCesar-end/Hide-Clan.git

# Renomear branch para main
git branch -M main

# Fazer upload
git push -u origin main
```

### Opção 2: Repositório Já Existe

Se o repositório já tem conteúdo:

```bash
# Inicializar repositório
git init

# Adicionar todos os arquivos
git add .

# Fazer o primeiro commit
git commit -m "Initial commit: ClanHider with modern GUI"

# Conectar ao repositório remoto
git remote add origin https://github.com/JulioCesar-end/Hide-Clan.git

# Renomear branch para main
git branch -M main

# Baixar conteúdo existente e mesclar
git pull origin main --allow-unrelated-histories

# Fazer upload
git push -u origin main
```

## 🔐 Autenticação

O GitHub não aceita mais senha. Use um **Personal Access Token**:

1. Acesse: https://github.com/settings/tokens
2. Clique em "Generate new token (classic)"
3. Dê um nome: "Hide-Clan Upload"
4. Marque: `repo` (Full control of private repositories)
5. Clique em "Generate token"
6. **COPIE O TOKEN** (você não verá ele novamente!)
7. Quando o git pedir senha, cole o token

## 📝 Comandos Úteis

### Ver status dos arquivos
```bash
git status
```

### Ver histórico de commits
```bash
git log --oneline
```

### Adicionar mais arquivos depois
```bash
git add .
git commit -m "Descrição das mudanças"
git push
```

### Atualizar do GitHub
```bash
git pull
```

## ⚠️ Problemas Comuns

### Erro: "remote origin already exists"
```bash
git remote remove origin
git remote add origin https://github.com/JulioCesar-end/Hide-Clan.git
```

### Erro: "failed to push some refs"
```bash
git pull origin main --rebase
git push
```

### Erro: "Authentication failed"
- Certifique-se de usar o Personal Access Token, não a senha
- Verifique se o token tem permissões de `repo`

## 📂 Estrutura do Projeto

```
OrangeX-Client-master/
├── .gitignore              # Arquivos ignorados pelo Git
├── README.md               # Documentação do projeto
├── GIT_UPLOAD_GUIDE.md     # Este guia
├── build.gradle            # Configuração do Gradle
├── OrangeX/                # Código fonte
│   └── src/main/java/
│       └── cn/xiaozhou233/orangex/
│           ├── module/impl/render/ClanHider.java
│           ├── ui/clickgui/NewClickGuiScreen.java
│           └── manager/CommandManager.java
└── decompiled/             # Código decompilado
```

## ✅ Checklist

- [ ] Git instalado
- [ ] Git configurado (user.name e user.email)
- [ ] Personal Access Token criado
- [ ] Repositório criado no GitHub
- [ ] Comandos executados na ordem correta
- [ ] Upload concluído com sucesso

## 🎉 Pronto!

Após executar os comandos, seu projeto estará disponível em:
https://github.com/JulioCesar-end/Hide-Clan

---

**Dica**: Salve seu Personal Access Token em um lugar seguro para futuros uploads!
