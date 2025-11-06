INSERT INTO Curso ( nome, codigo_curso) VALUES
( 'Ciência da Computação', 'CCOMP2025'),
( 'Engenharia de Software', 'ESOFT2025'),
('Sistemas de Informação', 'SINFO2025');



INSERT INTO Professor ( nome, especialidade) VALUES
( 'Carlos Almeida', 'Banco de Dados'),
('Fernanda Souza', 'Programação Orientada a Objetos'),
( 'Ricardo Lima', 'Redes de Computadores');


INSERT INTO Estudante ( nome, matricula) VALUES
( 'João Pereira', 2025001),
( 'Mariana Costa', 2025002),
( 'Pedro Oliveira', 2025003),
( 'Ana Beatriz', 2025004),
( 'Lucas Santos', 2025005);



INSERT INTO Turma (CODIGO_TURMA, HORARIO, CURSO_DA_TURMA, PROFESOR_DA_TURMA) VALUES
(323232, 'Segunda e Quarta - 08:00 às 10:00', 1, 1),
(23231312, 'Terça e Quinta - 10:00 às 12:00', 1, 2),
(23231314, 'Segunda e Quarta - 14:00 às 16:00', 2, 3),
(63662352, 'Terça e Quinta - 16:00 às 18:00', 3, 1);