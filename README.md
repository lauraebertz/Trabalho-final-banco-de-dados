# Mulheres nas Ciências Exatas

Abra esta pasta no VS Code (File > Open Folder). O driver JDBC já está em lib.
No terminal PowerShell, na raiz do projeto, configure a senha e execute:

```powershell
$env:DB_PASSWORD = Read-Host "Senha do PostgreSQL"
javac -encoding UTF-8 -cp "lib/*" -d bin (Get-ChildItem src -Recurse -Filter *.java).FullName
java -cp "bin;lib/*" view.Main
```

A senha não está armazenada no código. O banco e o schema existentes são utilizados sem recriação. Teste primeiro a opção 2. A exclusão de contribuições vinculadas a sugestões pode ser bloqueada pelas chaves estrangeiras.
