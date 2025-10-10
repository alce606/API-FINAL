USE master IF EXISTS(select * from sys.databases where name='bd_gestao_eventos') 
DROP DATABASE bd_gestao_eventos
GO 
-- CRIAR UM BANCO DE DADOS
CREATE DATABASE bd_gestao_eventos
GO
-- ACESSAR O BANCO DE DADOS
USE bd_gestao_eventos
GO

CREATE TABLE Usuario
( 
   id            INT			IDENTITY,
   nome          VARCHAR(100)	NOT NULL,
   email         VARCHAR(100)	UNIQUE NOT NULL,
   senha         VARCHAR(100)	NOT NULL,
   nivelAcesso   VARCHAR(10)    NULL, -- ADMIN ou USER
   foto			 VARBINARY(MAX) NULL,
   dataCadastro	 SMALLDATETIME	NOT NULL,
   statusUsuario VARCHAR(20)    NOT NULL, -- ATIVO ou INATIVO ou TROCAR_SENHA

   PRIMARY KEY (id)
)
GO
INSERT Mensagem (nome, email, senha, nivelAcesso, foto, dataCadastro, statusUsuario)
VALUES ('Fulan da Silva', 'fulano@email.com.br', 'MTIzNDU2Nzg=', 'ADMIN', NULL, GETDATE(), 'ATIVO')
INSERT Usuario (nome, email, senha, nivelAcesso, foto, dataCadastro, statusUsuario)
VALUES ('Ordnael Zurc', 'ordnael@email.com.br', 'MTIzNDU2Nzg=', 'ADMIN', NULL, GETDATE(), 'ATIVO')
INSERT Usuario (nome, email, senha, nivelAcesso, foto, dataCadastro, statusUsuario)
VALUES ('Beltrana de Sá', 'beltrana@email.com.br', 'MTIzNDU2Nzg=', 'USER', NULL, GETDATE(), 'ATIVO')
INSERT Usuario (nome, email, senha, nivelAcesso, foto, dataCadastro, statusUsuario)
VALUES ('Sicrana de Oliveira', 'sicrana@email.com.br', 'MTIzNDU2Nzg=', 'USER', NULL, GETDATE(), 'INATIVO')

GO

CREATE TABLE Categoria
(
	id	 INT		  IDENTITY,
	nome VARCHAR(100) NOT NULL,  -- bazar, almoço, show...

	PRIMARY KEY(id)
)
GO
INSERT Categoria (nome) VALUES ('Almoço Beneficente')
INSERT Categoria (nome) VALUES ('Jantar Solidário')
INSERT Categoria (nome) VALUES ('Bazar')
INSERT Categoria (nome) VALUES ('Festa Típica')
INSERT Categoria (nome) VALUES ('Caminhada')
INSERT Categoria (nome) VALUES ('Palestra')
INSERT Categoria (nome) VALUES ('Outro')


CREATE TABLE Evento
(
	id			 INT		    IDENTITY,
	nome	     VARCHAR(100)	NOT NULL,
	descricao	 VARCHAR(400)	NOT NULL,
	localEvento  VARCHAR(100)	NOT NULL,
	cep			 CHAR(8)			NULL,
	numero		 VARCHAR(10)		NULL,
	complemento	 VARCHAR(50)		NULL,
	dataEvento	 DATE 			NOT NULL,
	horaEvento	 CHAR(5)			NULL,
	periodo		 VARCHAR(20)	NOT NULL,
	foto				VARBINARY(max)		NULL,
	precoEntrada		DECIMAL(8,2)		NULL,
	totalParticipantes	INT					NULL,
	dataCadastro		SMALLDATETIME	NOT NULL,
	usuario_id			INT			   NOT NULL,
	categoria_id		INT				NOT NULL,
	statusEvento		VARCHAR(10)		NOT NULL, -- ATIVO, CONCLUÍDO, CANCELADO ou INATIVO

	PRIMARY KEY (id),
	FOREIGN KEY (categoria_id) REFERENCES Categoria (id),
	FOREIGN KEY (usuario_id) REFERENCES Usuario (id)
)
GO

CREATE TABLE Mensagem
(
	id	            INT			  IDENTITY,
	dataMensagem    SMALLDATETIME NOT NULL,
	Nome			VARCHAR(100)  NOT NULL,
	email 	        VARCHAR(100)  NOT NULL,
	telefone	    VARCHAR(20)       NULL,
	texto 	        VARCHAR(400)  NOT NULL,
	usuario_id		INT			  NOT NULL,
	resposta VARCHAR (500)  NULL,
	statusMensagem  VARCHAR(10)   NOT NULL, -- ATIVO ou INATIVO

	PRIMARY KEY (id),
	FOREIGN KEY (usuario_id) REFERENCES Usuario (id)
)
GO

CREATE TABLE PasswordResetToken
( 
   id            INT			IDENTITY,
   token         VARCHAR(100)	NOT NULL,
   email         VARCHAR(100)	NOT NULL,
   expiration	 SMALLDATETIME	NOT NULL,

   PRIMARY KEY (id)
)

CREATE TABLE Presenca
(
	id	            INT			   IDENTITY,
    dataCadastro	SMALLDATETIME  NOT NULL,
	evento_id		INT			   NOT NULL,
	usuario_id		INT			   NOT NULL,
	statusPresenca	VARCHAR(10)	   NOT NULL, -- ATIVO, CONFIRMADO, CANCELADO ou INATIVO

	PRIMARY KEY (id),
	FOREIGN KEY (evento_id) REFERENCES Evento (id),
	FOREIGN KEY (usuario_id) REFERENCES Usuario (id)
)

SELECT * FROM Usuario
SELECT * FROM Mensagem
SELECT * FROM Categoria
SELECT * FROM Evento
SELECT * FROM Presenca

select * from PasswordResetToken

drop table Mensagem


UPDATE Usuario
SET senha = 'MTIzNDU2Nzg='
WHERE email = 'fulano@email.com.br';



/* VERIFICAR CONEXÕES EXISTENTES */
/*
SELECT * FROM sys.dm_exec_sessions
WHERE database_id = DB_ID('bd_pizzaria_3d')
AND host_name IS NOT NULL
AND program_name LIKE 'Microsoft SQL Server Management Studio%'
*/




