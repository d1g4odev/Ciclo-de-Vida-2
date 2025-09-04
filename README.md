# Aplicativo Android - Ciclo de Vida das Activities

Este aplicativo demonstra o ciclo de vida das Activities do Android através de um formulário de cadastro em 4 telas.

## Funcionalidades

### Telas do Aplicativo

1. **PerfilActivity** - Tela inicial
   - Campos: Nome completo e E-mail
   - Botão "Próximo" para navegar para a próxima tela

2. **EnderecoActivity** - Segunda tela
   - Campos: Rua e Cidade
   - Botões "Voltar" e "Próximo"

3. **PreferenciasActivity** - Terceira tela
   - Campo: Newsletter (Switch)
   - Campo: Tema (Spinner com opções Claro/Escuro)
   - Botões "Voltar" e "Próximo"

4. **ResumoActivity** - Tela final
   - Exibe todos os dados preenchidos
   - Botão "Editar Perfil" (volta para a primeira tela)
   - Botão "Finalizar" (salva os dados e mostra mensagem de sucesso)

### Características Técnicas

- **Navegação**: Uso de `Intent.putExtra()` e `getStringExtra()` para passar dados entre Activities
- **Persistência**: `SharedPreferences` para salvar e recuperar dados
- **Ciclo de Vida**: Implementação completa dos métodos do ciclo de vida em todas as Activities:
  - `onCreate()` - Configuração inicial e carregamento de dados
  - `onStart()` - Activity visível
  - `onResume()` - Usuário pode interagir
  - `onPause()` - Salvamento temporário de dados
  - `onStop()` - Activity não está mais visível
  - `onRestart()` - Activity voltando após ter sido parada
  - `onDestroy()` - Activity sendo destruída

### Logs do Ciclo de Vida

Todos os métodos do ciclo de vida registram logs no Logcat com a tag específica de cada Activity:
- `PerfilActivity`
- `EnderecoActivity`
- `PreferenciasActivity`
- `ResumoActivity`

## Como Usar

1. Abra o aplicativo
2. Preencha os dados na tela de Perfil
3. Navegue pelas telas usando os botões "Próximo" e "Voltar"
4. Na tela final, visualize o resumo dos dados
5. Use "Finalizar" para salvar os dados
6. Feche e reabra o aplicativo para ver os dados preenchidos automaticamente

## Estrutura do Projeto

```
app/
├── src/main/
│   ├── java/
│   │   └── PerfilActivity.java
│   │   └── EnderecoActivity.java
│   │   └── PreferenciasActivity.java
│   │   └── ResumoActivity.java
│   ├── res/
│   │   ├── layout/
│   │   │   ├── activity_perfil.xml
│   │   │   ├── activity_endereco.xml
│   │   │   ├── activity_preferencias.xml
│   │   │   └── activity_resumo.xml
│   │   ├── values/
│   │   │   ├── strings.xml
│   │   │   ├── colors.xml
│   │   │   └── themes.xml
│   │   └── xml/
│   │       ├── backup_rules.xml
│   │       └── data_extraction_rules.xml
│   └── AndroidManifest.xml
├── build.gradle
└── README.md
```

## Requisitos

- Android Studio
- SDK mínimo: API 24 (Android 7.0)
- SDK alvo: API 34 (Android 14)
