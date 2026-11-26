-- Remove o schema public inteiro com todas as tabelas e dependências, e o recria limpo
DROP SCHEMA public CASCADE;
CREATE SCHEMA public;

-- Opcional: Garante as permissões padrão no schema recriado
GRANT ALL ON SCHEMA public TO public;