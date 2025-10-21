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
INSERT Usuario (nome, email, senha, nivelAcesso, foto, dataCadastro, statusUsuario)
VALUES ('Fulano da Silva', 'fulano@email.com.br', 'MTIzNDU2Nzg=', 'ADMIN', NULL, GETDATE(), 'ATIVO')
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
	arrecadacao			DECIMAL(8,2)		NULL,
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
INSERT Evento (nome, descricao, localEvento, cep, numero, complemento, dataEvento, horaEvento, periodo, foto, precoEntrada, totalParticipantes, dataCadastro, usuario_id, categoria_id, statusEvento)
VALUES ('Almoço Vegano com Carne', 'Almoço Vegano com Carne à vontade', 'Na Praça', '06420150', '138', 'ITB - Brasilio Flores de Azevedo',  '10/10/2025', '12:00', 'ALMOÇO', NULL, 0, 0, 0, GETDATE(), 1, 1, 'ATIVO')
 DROP TABLE mensagem
(
create TABLE Mensagem

(
	id	            INT			  IDENTITY,
	dataMensagem    SMALLDATETIME NOT NULL,
	nome		VARCHAR(100)  NOT NULL,
	email 	        VARCHAR(100)  NOT NULL,
	telefone	    VARCHAR(20)       NULL,
	texto 	        VARCHAR(400)   NULL,
	resposta	        VARCHAR(400)   NULL,
	dataResposta    SMALLDATETIME NULL,
	usuario_id		INT			  NOT NULL,
	statusMensagem  VARCHAR(10)   NOT NULL, -- ATIVO ou INATIVO
 
	PRIMARY KEY (id),
	FOREIGN KEY (usuario_id) REFERENCES Usuario (id)
)
GO
 
CREATE TABLE Presenca
(
	id	             INT			   IDENTITY,
    dataCadastro	 SMALLDATETIME     NOT NULL,
	dataCancelamento SMALLDATETIME     NULL,
	codigo			 VARCHAR(10)	   NULL,
	evento_id		 INT			   NOT NULL,
	usuario_id		 INT			   NOT NULL,
	statusPresenca	 VARCHAR(10)	   NOT NULL, -- ATIVO, CONFIRMADO, CANCELADO ou INATIVO
 
	PRIMARY KEY (id),
	FOREIGN KEY (evento_id) REFERENCES Evento (id),
	FOREIGN KEY (usuario_id) REFERENCES Usuario (id)
)
 CREATE TABLE PasswordResetToken
( 
   id            INT			IDENTITY,
   token         VARCHAR(100)	NOT NULL,
   email         VARCHAR(100)	NOT NULL,
   expiration	 SMALLDATETIME	NOT NULL,

   PRIMARY KEY (id)
)
select * from PasswordResetToken
SELECT * FROM Usuario
SELECT * FROM Mensagem
SELECT * FROM Categoria
SELECT * FROM Evento
SELECT * FROM Presenca
 
 
 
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
drop table presenca