- [x] Levantar estado atual do backend (rotas existentes, entities, repositórios)

- [x] Implementar backend JWT (Spring Security):
  - [x] Adicionar dependências (spring-security, jjwt)
  - [x] Criar endpoints `/api/v1/auth/register` e `/api/v1/auth/login`
  - [x] Gerar token JWT
  - [x] Filtro/validador JWT
  - [x] Proteger endpoints de musics/playlists

- [ ] Implementar Android:
  - [x] Adicionar modelos/requests para login/registro
  - [x] Tela simples de login/registro (Fragment)
  - [x] Persistência do token (SharedPreferences/DataStore)
  - [x] Interceptor OkHttp para `Authorization: Bearer`

- [x] Ajustar navigation (exibir login antes de usar app quando não autenticado)
- [x] Tratamento 401/403 no Android (limpar token e voltar para login)


- [x] Atualizar documentação (LOCAL_SETUP_GUIDE.md / README.md)

- [x] Validar manualmente o fluxo:
  - [x] Registrar usuário
  - [x] Login e obter token
  - [x] Baixar música e playlists com token


