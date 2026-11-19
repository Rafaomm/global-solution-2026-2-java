CREATE SEQUENCE sq_tb_zela_usuario START WITH 13 INCREMENT BY 1 NOCACHE NOCYCLE;

CREATE SEQUENCE sq_tb_zela_bairro START WITH 6 INCREMENT BY 1 NOCACHE NOCYCLE;

CREATE SEQUENCE sq_tb_zela_categoria START WITH 5 INCREMENT BY 1 NOCACHE NOCYCLE;

CREATE SEQUENCE sq_tb_zela_ocorrencia START WITH 13 INCREMENT BY 1 NOCACHE NOCYCLE;

CREATE SEQUENCE sq_tb_zela_historico_status START WITH 31 INCREMENT BY 1 NOCACHE NOCYCLE;

CREATE TABLE tb_zela_usuario (
    cd_usuario NUMBER(10) NOT NULL,
    nm_usuario VARCHAR2(100 CHAR) NOT NULL,
    ds_email VARCHAR2(150 CHAR) NOT NULL,
    tp_perfil VARCHAR2(10 CHAR) NOT NULL,
    CONSTRAINT pk_zela_usuario PRIMARY KEY (cd_usuario),
    CONSTRAINT uq_zela_usuario_email UNIQUE (ds_email),
    CONSTRAINT ck_zela_usuario_email CHECK (ds_email = LOWER(TRIM(ds_email)) AND TRIM(ds_email) IS NOT NULL),
    CONSTRAINT ck_zela_usuario_perfil CHECK (tp_perfil IN ('MORADOR', 'PREFEITURA'))
);

COMMENT ON TABLE tb_zela_usuario IS 'Pessoas que registram ocorrencias ou realizam atendimento municipal.';

CREATE TABLE tb_zela_bairro (
    cd_bairro NUMBER(10) NOT NULL,
    nm_bairro VARCHAR2(80 CHAR) NOT NULL,
    CONSTRAINT pk_zela_bairro PRIMARY KEY (cd_bairro),
    CONSTRAINT uq_zela_bairro_nome UNIQUE (nm_bairro)
);

COMMENT ON TABLE tb_zela_bairro IS 'Bairros de um unico municipio atendido pelo projeto.';

CREATE TABLE tb_zela_categoria (
    cd_categoria NUMBER(10) NOT NULL,
    nm_categoria VARCHAR2(60 CHAR) NOT NULL,
    nr_gravidade NUMBER(1) NOT NULL,
    CONSTRAINT pk_zela_categoria PRIMARY KEY (cd_categoria),
    CONSTRAINT uq_zela_categoria_nome UNIQUE (nm_categoria),
    CONSTRAINT ck_zela_categoria_grav CHECK (nr_gravidade BETWEEN 1 AND 3)
);

COMMENT ON TABLE tb_zela_categoria IS 'Tipos de problema urbano e gravidade inicial de triagem.';

CREATE TABLE tb_zela_ocorrencia (
    cd_ocorrencia NUMBER(10) NOT NULL,
    cd_usuario NUMBER(10) NOT NULL,
    cd_bairro NUMBER(10) NOT NULL,
    cd_categoria NUMBER(10) NOT NULL,
    ds_ocorrencia VARCHAR2(500 CHAR) NOT NULL,
    nm_logradouro VARCHAR2(120 CHAR) NOT NULL,
    ds_numero VARCHAR2(15 CHAR),
    ds_referencia VARCHAR2(150 CHAR),
    dt_abertura DATE NOT NULL,
    st_ocorrencia VARCHAR2(15 CHAR) NOT NULL,
    dt_resolucao DATE,
    CONSTRAINT pk_zela_ocorrencia PRIMARY KEY (cd_ocorrencia),
    CONSTRAINT fk_zela_ocorrencia_usuario FOREIGN KEY (cd_usuario) REFERENCES tb_zela_usuario (cd_usuario),
    CONSTRAINT fk_zela_ocorrencia_bairro FOREIGN KEY (cd_bairro) REFERENCES tb_zela_bairro (cd_bairro),
    CONSTRAINT fk_zela_ocorrencia_categoria FOREIGN KEY (cd_categoria) REFERENCES tb_zela_categoria (cd_categoria),
    CONSTRAINT ck_zela_ocorrencia_status CHECK (st_ocorrencia IN ('ABERTA', 'EM_ANALISE', 'EM_ATENDIMENTO', 'RESOLVIDA', 'CANCELADA')),
    CONSTRAINT ck_zela_ocorrencia_resolucao CHECK ((st_ocorrencia = 'RESOLVIDA' AND dt_resolucao IS NOT NULL AND dt_resolucao >= dt_abertura) OR (st_ocorrencia <> 'RESOLVIDA' AND dt_resolucao IS NULL))
);

COMMENT ON TABLE tb_zela_ocorrencia IS 'Relatos de problemas urbanos registrados pelos moradores.';

CREATE TABLE tb_zela_confirmacao (
    cd_usuario NUMBER(10) NOT NULL,
    cd_ocorrencia NUMBER(10) NOT NULL,
    dt_confirmacao DATE NOT NULL,
    CONSTRAINT pk_zela_confirmacao PRIMARY KEY (cd_usuario, cd_ocorrencia),
    CONSTRAINT fk_zela_confirmacao_usuario FOREIGN KEY (cd_usuario) REFERENCES tb_zela_usuario (cd_usuario),
    CONSTRAINT fk_zela_confirmacao_ocorrencia FOREIGN KEY (cd_ocorrencia) REFERENCES tb_zela_ocorrencia (cd_ocorrencia)
);

COMMENT ON TABLE tb_zela_confirmacao IS 'Confirmacoes Eu tambem vi realizadas pelos moradores.';

CREATE TABLE tb_zela_historico_status (
    cd_historico NUMBER(10) NOT NULL,
    cd_ocorrencia NUMBER(10) NOT NULL,
    cd_usuario NUMBER(10) NOT NULL,
    st_anterior VARCHAR2(15 CHAR),
    st_novo VARCHAR2(15 CHAR) NOT NULL,
    dt_alteracao DATE NOT NULL,
    ds_observacao VARCHAR2(250 CHAR) NOT NULL,
    CONSTRAINT pk_zela_historico PRIMARY KEY (cd_historico),
    CONSTRAINT fk_zela_historico_ocorrencia FOREIGN KEY (cd_ocorrencia) REFERENCES tb_zela_ocorrencia (cd_ocorrencia),
    CONSTRAINT fk_zela_historico_usuario FOREIGN KEY (cd_usuario) REFERENCES tb_zela_usuario (cd_usuario),
    CONSTRAINT uq_zela_historico_estado UNIQUE (cd_ocorrencia, st_novo),
    CONSTRAINT ck_zela_historico_transicao CHECK ((st_anterior IS NULL AND st_novo = 'ABERTA') OR (st_anterior IS NOT NULL AND ((st_anterior = 'ABERTA' AND st_novo IN ('EM_ANALISE', 'CANCELADA')) OR (st_anterior = 'EM_ANALISE' AND st_novo IN ('EM_ATENDIMENTO', 'CANCELADA')) OR (st_anterior = 'EM_ATENDIMENTO' AND st_novo IN ('RESOLVIDA', 'CANCELADA')))))
);

COMMENT ON TABLE tb_zela_historico_status IS 'Registro de abertura e transicoes de atendimento das ocorrencias.';

INSERT INTO tb_zela_usuario (cd_usuario, nm_usuario, ds_email, tp_perfil) VALUES (1, 'Ana Lima', 'usuario01@example.com', 'MORADOR');
INSERT INTO tb_zela_usuario (cd_usuario, nm_usuario, ds_email, tp_perfil) VALUES (2, 'Bruno Melo', 'usuario02@example.com', 'MORADOR');
INSERT INTO tb_zela_usuario (cd_usuario, nm_usuario, ds_email, tp_perfil) VALUES (3, 'Carla Dias', 'usuario03@example.com', 'MORADOR');
INSERT INTO tb_zela_usuario (cd_usuario, nm_usuario, ds_email, tp_perfil) VALUES (4, 'Diego Alves', 'usuario04@example.com', 'MORADOR');
INSERT INTO tb_zela_usuario (cd_usuario, nm_usuario, ds_email, tp_perfil) VALUES (5, 'Elisa Rocha', 'usuario05@example.com', 'MORADOR');
INSERT INTO tb_zela_usuario (cd_usuario, nm_usuario, ds_email, tp_perfil) VALUES (6, 'Fabio Costa', 'usuario06@example.com', 'MORADOR');
INSERT INTO tb_zela_usuario (cd_usuario, nm_usuario, ds_email, tp_perfil) VALUES (7, 'Giovana Reis', 'usuario07@example.com', 'MORADOR');
INSERT INTO tb_zela_usuario (cd_usuario, nm_usuario, ds_email, tp_perfil) VALUES (8, 'Hugo Martins', 'usuario08@example.com', 'MORADOR');
INSERT INTO tb_zela_usuario (cd_usuario, nm_usuario, ds_email, tp_perfil) VALUES (9, 'Iara Lopes', 'usuario09@example.com', 'MORADOR');
INSERT INTO tb_zela_usuario (cd_usuario, nm_usuario, ds_email, tp_perfil) VALUES (10, 'Joao Santos', 'usuario10@example.com', 'MORADOR');
INSERT INTO tb_zela_usuario (cd_usuario, nm_usuario, ds_email, tp_perfil) VALUES (11, 'Marina Souza', 'usuario11@example.com', 'PREFEITURA');
INSERT INTO tb_zela_usuario (cd_usuario, nm_usuario, ds_email, tp_perfil) VALUES (12, 'Paulo Ribeiro', 'usuario12@example.com', 'PREFEITURA');
INSERT INTO tb_zela_bairro (cd_bairro, nm_bairro) VALUES (1, 'Centro');
INSERT INTO tb_zela_bairro (cd_bairro, nm_bairro) VALUES (2, 'Vila Esperanca');
INSERT INTO tb_zela_bairro (cd_bairro, nm_bairro) VALUES (3, 'Jardim das Flores');
INSERT INTO tb_zela_bairro (cd_bairro, nm_bairro) VALUES (4, 'Parque Verde');
INSERT INTO tb_zela_bairro (cd_bairro, nm_bairro) VALUES (5, 'Vila Nova');
INSERT INTO tb_zela_categoria (cd_categoria, nm_categoria, nr_gravidade) VALUES (1, 'Buraco na via', 2);
INSERT INTO tb_zela_categoria (cd_categoria, nm_categoria, nr_gravidade) VALUES (2, 'Ponto de alagamento', 3);
INSERT INTO tb_zela_categoria (cd_categoria, nm_categoria, nr_gravidade) VALUES (3, 'Iluminacao publica', 2);
INSERT INTO tb_zela_categoria (cd_categoria, nm_categoria, nr_gravidade) VALUES (4, 'Lixo acumulado', 1);
INSERT INTO tb_zela_ocorrencia (cd_ocorrencia, cd_usuario, cd_bairro, cd_categoria, ds_ocorrencia, nm_logradouro, ds_numero, ds_referencia, dt_abertura, st_ocorrencia, dt_resolucao) VALUES (1, 1, 1, 1, 'Buraco junto a faixa de pedestres', 'Rua das Acacias', '110', 'Proximo a esquina', TO_DATE('2026-11-01 09:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'ABERTA', NULL);
INSERT INTO tb_zela_ocorrencia (cd_ocorrencia, cd_usuario, cd_bairro, cd_categoria, ds_ocorrencia, nm_logradouro, ds_numero, ds_referencia, dt_abertura, st_ocorrencia, dt_resolucao) VALUES (2, 2, 2, 2, 'Agua acumulada junto ao bueiro', 'Avenida Central', '120', 'Proximo a esquina', TO_DATE('2026-11-01 15:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'EM_ANALISE', NULL);
INSERT INTO tb_zela_ocorrencia (cd_ocorrencia, cd_usuario, cd_bairro, cd_categoria, ds_ocorrencia, nm_logradouro, ds_numero, ds_referencia, dt_abertura, st_ocorrencia, dt_resolucao) VALUES (3, 3, 3, 3, 'Poste apagado em frente a praca', 'Rua do Parque', '130', 'Proximo a esquina', TO_DATE('2026-11-01 21:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'EM_ATENDIMENTO', NULL);
INSERT INTO tb_zela_ocorrencia (cd_ocorrencia, cd_usuario, cd_bairro, cd_categoria, ds_ocorrencia, nm_logradouro, ds_numero, ds_referencia, dt_abertura, st_ocorrencia, dt_resolucao) VALUES (4, 4, 4, 4, 'Residuos acumulados na calcada', 'Rua das Palmeiras', NULL, 'Proximo a esquina', TO_DATE('2026-11-02 03:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'RESOLVIDA', TO_DATE('2026-11-08 03:00:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_ocorrencia (cd_ocorrencia, cd_usuario, cd_bairro, cd_categoria, ds_ocorrencia, nm_logradouro, ds_numero, ds_referencia, dt_abertura, st_ocorrencia, dt_resolucao) VALUES (5, 5, 1, 1, 'Relato duplicado de buraco na via', 'Rua das Acacias', '150', 'Proximo a esquina', TO_DATE('2026-11-02 09:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'CANCELADA', NULL);
INSERT INTO tb_zela_ocorrencia (cd_ocorrencia, cd_usuario, cd_bairro, cd_categoria, ds_ocorrencia, nm_logradouro, ds_numero, ds_referencia, dt_abertura, st_ocorrencia, dt_resolucao) VALUES (6, 6, 2, 2, 'Alagamento apos chuva na avenida', 'Avenida Central', '160', 'Proximo a esquina', TO_DATE('2026-11-02 15:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'RESOLVIDA', TO_DATE('2026-11-05 15:00:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_ocorrencia (cd_ocorrencia, cd_usuario, cd_bairro, cd_categoria, ds_ocorrencia, nm_logradouro, ds_numero, ds_referencia, dt_abertura, st_ocorrencia, dt_resolucao) VALUES (7, 7, 3, 3, 'Dois postes apagados no acesso ao parque', 'Rua do Parque', '170', 'Proximo a esquina', TO_DATE('2026-11-02 21:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'EM_ANALISE', NULL);
INSERT INTO tb_zela_ocorrencia (cd_ocorrencia, cd_usuario, cd_bairro, cd_categoria, ds_ocorrencia, nm_logradouro, ds_numero, ds_referencia, dt_abertura, st_ocorrencia, dt_resolucao) VALUES (8, 8, 4, 4, 'Sacos de lixo bloqueando a passagem', 'Rua das Palmeiras', NULL, 'Proximo a esquina', TO_DATE('2026-11-03 03:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'ABERTA', NULL);
INSERT INTO tb_zela_ocorrencia (cd_ocorrencia, cd_usuario, cd_bairro, cd_categoria, ds_ocorrencia, nm_logradouro, ds_numero, ds_referencia, dt_abertura, st_ocorrencia, dt_resolucao) VALUES (9, 9, 1, 1, 'Local informado fora do municipio', 'Rua das Acacias', '190', 'Proximo a esquina', TO_DATE('2026-11-03 09:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'CANCELADA', NULL);
INSERT INTO tb_zela_ocorrencia (cd_ocorrencia, cd_usuario, cd_bairro, cd_categoria, ds_ocorrencia, nm_logradouro, ds_numero, ds_referencia, dt_abertura, st_ocorrencia, dt_resolucao) VALUES (10, 10, 2, 2, 'Agua impede passagem de pedestres', 'Avenida Central', '200', 'Proximo a esquina', TO_DATE('2026-11-03 15:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'EM_ATENDIMENTO', NULL);
INSERT INTO tb_zela_ocorrencia (cd_ocorrencia, cd_usuario, cd_bairro, cd_categoria, ds_ocorrencia, nm_logradouro, ds_numero, ds_referencia, dt_abertura, st_ocorrencia, dt_resolucao) VALUES (11, 1, 3, 3, 'Luminaria sem funcionamento', 'Rua do Parque', '210', 'Proximo a esquina', TO_DATE('2026-11-03 21:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'RESOLVIDA', TO_DATE('2026-11-12 21:00:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_ocorrencia (cd_ocorrencia, cd_usuario, cd_bairro, cd_categoria, ds_ocorrencia, nm_logradouro, ds_numero, ds_referencia, dt_abertura, st_ocorrencia, dt_resolucao) VALUES (12, 2, 4, 4, 'Entulho proximo ao ponto de onibus', 'Rua das Palmeiras', NULL, 'Proximo a esquina', TO_DATE('2026-11-04 03:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'ABERTA', NULL);
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (3, 2, TO_DATE('2026-11-01 16:00:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (4, 2, TO_DATE('2026-11-01 16:01:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (5, 2, TO_DATE('2026-11-01 16:02:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (6, 2, TO_DATE('2026-11-01 16:03:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (7, 2, TO_DATE('2026-11-01 16:04:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (8, 2, TO_DATE('2026-11-01 16:05:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (9, 2, TO_DATE('2026-11-01 16:06:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (10, 2, TO_DATE('2026-11-01 16:07:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (1, 2, TO_DATE('2026-11-01 16:08:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (4, 3, TO_DATE('2026-11-01 22:00:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (5, 3, TO_DATE('2026-11-01 22:01:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (5, 4, TO_DATE('2026-11-02 04:00:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (6, 4, TO_DATE('2026-11-02 04:01:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (7, 4, TO_DATE('2026-11-02 04:02:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (7, 6, TO_DATE('2026-11-02 16:00:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (8, 6, TO_DATE('2026-11-02 16:01:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (9, 6, TO_DATE('2026-11-02 16:02:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (10, 6, TO_DATE('2026-11-02 16:03:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (8, 7, TO_DATE('2026-11-02 22:00:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (10, 9, TO_DATE('2026-11-03 10:00:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (1, 9, TO_DATE('2026-11-03 10:01:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (1, 10, TO_DATE('2026-11-03 16:00:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (2, 10, TO_DATE('2026-11-03 16:01:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (3, 10, TO_DATE('2026-11-03 16:02:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (4, 10, TO_DATE('2026-11-03 16:03:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (5, 10, TO_DATE('2026-11-03 16:04:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (2, 11, TO_DATE('2026-11-03 22:00:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (3, 11, TO_DATE('2026-11-03 22:01:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (4, 11, TO_DATE('2026-11-03 22:02:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_confirmacao (cd_usuario, cd_ocorrencia, dt_confirmacao) VALUES (3, 12, TO_DATE('2026-11-04 04:00:00', 'YYYY-MM-DD HH24:MI:SS'));
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (1, 1, 1, NULL, 'ABERTA', TO_DATE('2026-11-01 09:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Relato cadastrado pelo morador');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (2, 2, 2, NULL, 'ABERTA', TO_DATE('2026-11-01 15:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Relato cadastrado pelo morador');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (3, 2, 11, 'ABERTA', 'EM_ANALISE', TO_DATE('2026-11-04 15:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Equipe verifica o relato');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (4, 3, 3, NULL, 'ABERTA', TO_DATE('2026-11-01 21:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Relato cadastrado pelo morador');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (5, 3, 12, 'ABERTA', 'EM_ANALISE', TO_DATE('2026-11-02 21:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Equipe verifica o relato');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (6, 3, 12, 'EM_ANALISE', 'EM_ATENDIMENTO', TO_DATE('2026-11-03 21:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Equipe encaminhada ao local');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (7, 4, 4, NULL, 'ABERTA', TO_DATE('2026-11-02 03:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Relato cadastrado pelo morador');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (8, 4, 11, 'ABERTA', 'EM_ANALISE', TO_DATE('2026-11-04 03:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Equipe verifica o relato');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (9, 4, 11, 'EM_ANALISE', 'EM_ATENDIMENTO', TO_DATE('2026-11-06 03:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Equipe encaminhada ao local');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (10, 4, 11, 'EM_ATENDIMENTO', 'RESOLVIDA', TO_DATE('2026-11-08 03:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Servico concluido no local');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (11, 5, 5, NULL, 'ABERTA', TO_DATE('2026-11-02 09:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Relato cadastrado pelo morador');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (12, 5, 12, 'ABERTA', 'CANCELADA', TO_DATE('2026-11-05 09:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Relato duplicado');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (13, 6, 6, NULL, 'ABERTA', TO_DATE('2026-11-02 15:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Relato cadastrado pelo morador');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (14, 6, 11, 'ABERTA', 'EM_ANALISE', TO_DATE('2026-11-03 15:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Equipe verifica o relato');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (15, 6, 11, 'EM_ANALISE', 'EM_ATENDIMENTO', TO_DATE('2026-11-04 15:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Equipe encaminhada ao local');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (16, 6, 11, 'EM_ATENDIMENTO', 'RESOLVIDA', TO_DATE('2026-11-05 15:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Servico concluido no local');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (17, 7, 7, NULL, 'ABERTA', TO_DATE('2026-11-02 21:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Relato cadastrado pelo morador');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (18, 7, 12, 'ABERTA', 'EM_ANALISE', TO_DATE('2026-11-04 21:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Equipe verifica o relato');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (19, 8, 8, NULL, 'ABERTA', TO_DATE('2026-11-03 03:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Relato cadastrado pelo morador');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (20, 9, 9, NULL, 'ABERTA', TO_DATE('2026-11-03 09:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Relato cadastrado pelo morador');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (21, 9, 12, 'ABERTA', 'EM_ANALISE', TO_DATE('2026-11-04 09:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Equipe verifica o relato');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (22, 9, 12, 'EM_ANALISE', 'CANCELADA', TO_DATE('2026-11-05 09:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Local fora do municipio');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (23, 10, 10, NULL, 'ABERTA', TO_DATE('2026-11-03 15:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Relato cadastrado pelo morador');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (24, 10, 11, 'ABERTA', 'EM_ANALISE', TO_DATE('2026-11-05 15:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Equipe verifica o relato');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (25, 10, 11, 'EM_ANALISE', 'EM_ATENDIMENTO', TO_DATE('2026-11-07 15:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Equipe encaminhada ao local');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (26, 11, 1, NULL, 'ABERTA', TO_DATE('2026-11-03 21:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Relato cadastrado pelo morador');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (27, 11, 12, 'ABERTA', 'EM_ANALISE', TO_DATE('2026-11-06 21:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Equipe verifica o relato');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (28, 11, 12, 'EM_ANALISE', 'EM_ATENDIMENTO', TO_DATE('2026-11-09 21:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Equipe encaminhada ao local');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (29, 11, 12, 'EM_ATENDIMENTO', 'RESOLVIDA', TO_DATE('2026-11-12 21:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Servico concluido no local');
INSERT INTO tb_zela_historico_status (cd_historico, cd_ocorrencia, cd_usuario, st_anterior, st_novo, dt_alteracao, ds_observacao) VALUES (30, 12, 2, NULL, 'ABERTA', TO_DATE('2026-11-04 03:00:00', 'YYYY-MM-DD HH24:MI:SS'), 'Relato cadastrado pelo morador');

COMMIT;

-- 01. Quais ocorrências pendentes devem ser atendidas primeiro?
SELECT o.cd_ocorrencia, c.nm_categoria, b.nm_bairro, o.st_ocorrencia,
       NVL(a.total, 0) AS total_confirmacoes,
       c.nr_gravidade * 10 + LEAST(NVL(a.total, 0), 9) AS pontuacao
FROM tb_zela_ocorrencia o
INNER JOIN tb_zela_categoria c ON c.cd_categoria = o.cd_categoria
INNER JOIN tb_zela_bairro b ON b.cd_bairro = o.cd_bairro
LEFT JOIN (SELECT cd_ocorrencia, COUNT(*) AS total
           FROM tb_zela_confirmacao GROUP BY cd_ocorrencia) a
       ON a.cd_ocorrencia = o.cd_ocorrencia
WHERE o.st_ocorrencia IN ('ABERTA', 'EM_ANALISE', 'EM_ATENDIMENTO')
ORDER BY pontuacao DESC, o.dt_abertura, o.cd_ocorrencia;

-- 02. Quais alagamentos não encerrados existem na Vila Esperanca?
SELECT o.cd_ocorrencia, o.ds_ocorrencia, o.nm_logradouro,
       o.ds_numero, o.st_ocorrencia, o.dt_abertura
FROM tb_zela_ocorrencia o
INNER JOIN tb_zela_bairro b ON b.cd_bairro = o.cd_bairro
INNER JOIN tb_zela_categoria c ON c.cd_categoria = o.cd_categoria
WHERE b.nm_bairro = 'Vila Esperanca'
  AND c.nm_categoria = 'Ponto de alagamento'
  AND o.st_ocorrencia IN ('ABERTA', 'EM_ANALISE', 'EM_ATENDIMENTO')
ORDER BY o.dt_abertura, o.cd_ocorrencia;

-- 03. Quantas ocorrências e pendências existem por bairro, inclusive bairros sem relatos?
SELECT b.cd_bairro, b.nm_bairro, COUNT(o.cd_ocorrencia) AS total_ocorrencias,
       SUM(CASE WHEN o.st_ocorrencia IN ('ABERTA', 'EM_ANALISE', 'EM_ATENDIMENTO')
                THEN 1 ELSE 0 END) AS total_pendentes
FROM tb_zela_bairro b
LEFT JOIN tb_zela_ocorrencia o ON o.cd_bairro = b.cd_bairro
GROUP BY b.cd_bairro, b.nm_bairro
ORDER BY total_pendentes DESC, b.nm_bairro;

-- 04. Quais ocorrências receberam pelo menos três confirmações?
SELECT o.cd_ocorrencia, o.ds_ocorrencia, COUNT(a.cd_usuario) AS total_confirmacoes
FROM tb_zela_ocorrencia o
INNER JOIN tb_zela_confirmacao a ON a.cd_ocorrencia = o.cd_ocorrencia
GROUP BY o.cd_ocorrencia, o.ds_ocorrencia
HAVING COUNT(a.cd_usuario) >= 3
ORDER BY total_confirmacoes DESC, o.cd_ocorrencia;

-- 05. Quantas ocorrências existem por categoria, inclusive categorias sem relatos?
SELECT c.cd_categoria, c.nm_categoria, COUNT(o.cd_ocorrencia) AS total_ocorrencias
FROM tb_zela_ocorrencia o
RIGHT JOIN tb_zela_categoria c ON c.cd_categoria = o.cd_categoria
GROUP BY c.cd_categoria, c.nm_categoria
ORDER BY total_ocorrencias DESC, c.nm_categoria;

-- 06. Qual é o tempo médio, mínimo e máximo de resolução por categoria em dias?
SELECT c.cd_categoria, c.nm_categoria,
       ROUND(AVG(o.dt_resolucao - o.dt_abertura), 2) AS media_dias,
       MIN(o.dt_resolucao - o.dt_abertura) AS minimo_dias,
       MAX(o.dt_resolucao - o.dt_abertura) AS maximo_dias
FROM tb_zela_ocorrencia o
INNER JOIN tb_zela_categoria c ON c.cd_categoria = o.cd_categoria
WHERE o.st_ocorrencia = 'RESOLVIDA'
GROUP BY c.cd_categoria, c.nm_categoria
ORDER BY media_dias DESC, c.nm_categoria;

-- 07. Quais ocorrências receberam mais confirmações que a média de todas as ocorrências?
WITH totais AS (
    SELECT o.cd_ocorrencia, COUNT(a.cd_usuario) AS total_confirmacoes
    FROM tb_zela_ocorrencia o
    LEFT JOIN tb_zela_confirmacao a ON a.cd_ocorrencia = o.cd_ocorrencia
    GROUP BY o.cd_ocorrencia
)
SELECT cd_ocorrencia, total_confirmacoes
FROM totais
WHERE total_confirmacoes > (SELECT AVG(total_confirmacoes) FROM totais)
ORDER BY total_confirmacoes DESC, cd_ocorrencia;

-- 08. Quantos relatos foram registrados por cada morador?
SELECT u.cd_usuario, u.nm_usuario, COUNT(o.cd_ocorrencia) AS total_relatos
FROM tb_zela_usuario u
LEFT JOIN tb_zela_ocorrencia o ON o.cd_usuario = u.cd_usuario
WHERE u.tp_perfil = 'MORADOR'
GROUP BY u.cd_usuario, u.nm_usuario
ORDER BY total_relatos DESC, u.nm_usuario;

-- 09. Como evoluiu o atendimento da ocorrência 4 e quem realizou cada etapa?
SELECT h.cd_historico, h.st_anterior, h.st_novo, h.dt_alteracao,
       u.nm_usuario AS responsavel, h.ds_observacao
FROM tb_zela_historico_status h
INNER JOIN tb_zela_usuario u ON u.cd_usuario = h.cd_usuario
WHERE h.cd_ocorrencia = 4
ORDER BY h.dt_alteracao, h.cd_historico;

-- 10. Quais ocorrências estão em atendimento e em quais bairros?
SELECT o.cd_ocorrencia, b.nm_bairro, c.nm_categoria,
       o.ds_ocorrencia, o.dt_abertura
FROM tb_zela_ocorrencia o
INNER JOIN tb_zela_bairro b ON b.cd_bairro = o.cd_bairro
INNER JOIN tb_zela_categoria c ON c.cd_categoria = o.cd_categoria
WHERE o.st_ocorrencia = 'EM_ATENDIMENTO'
ORDER BY o.dt_abertura, o.cd_ocorrencia;

UPDATE tb_zela_ocorrencia
SET ds_ocorrencia = 'Buraco junto a faixa de pedestres, sentido centro'
WHERE cd_ocorrencia = 1;

DELETE FROM tb_zela_confirmacao
WHERE cd_usuario = 3 AND cd_ocorrencia = 2;

COMMIT;
