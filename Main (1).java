import java.util.ArrayList;//professor e aluno
import java.util.HashMap;//organização dos dados em planilha 
import java.util.List;
import java.util.Map;//armazenamento de dados
import java.util.Scanner;
//class pessoa servindo como base 
abstract class Pessoa {
    private String nome;
    private int nascimento;
    private int cep;
    private int telefone;

    public Pessoa(String nome, int nascimento, int cep, int telefone) {
        this.nome = nome;
        this.nascimento = nascimento;
        this.cep = cep;
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNascimento() {
        return nascimento;
    }

    public void setNascimento(int nascimento) {
        this.nascimento = nascimento;
    }

    public int getCep() {
        return cep;
    }

    public void setCep(int cep) {
        this.cep = cep;
    }

    public int getTelefone() {
        return telefone;
    }

    public void setTelefone(int telefone) {
        this.telefone = telefone;
    }

    public abstract void Email();
}

// Classe Professor que herda de Pessoa
class Professor extends Pessoa {
    private String DRT;
    private String email;
    private String unidadeAcademica;
    private List<String> cursos = new ArrayList<>();

    public Professor(String nome, int nascimento, int cep, int telefone, String DRT, String unidadeAcademica) {
        super(nome, nascimento, cep, telefone);
        this.DRT = DRT;
        this.unidadeAcademica = unidadeAcademica;
        this.Email(); // Inicializa o email,como uma função 
    }

    public String getDRT() {
        return DRT;
    }

    public void setDRT(String DRT) {
        this.DRT = DRT;
        this.Email(); // Atualiza junto email quando o DRT for alterado
    }

    public String getEmail() {
        return email;
    }

    public String getUnidadeAcademica() {
        return unidadeAcademica;
    }

    public void setUnidadeAcademica(String unidadeAcademica) {
        this.unidadeAcademica = unidadeAcademica;
    }

    public List<String> getCursos() {
        return cursos;
    }

    public void addCurso(String curso) {
        if (!cursos.contains(curso)) {
            cursos.add(curso);
        }
    }

    public void Email() {// cronstruindo email
        this.email = this.DRT + "@mackenzie.br";
    }
}

// Classe Estudante que herda de Pessoa
class Estudante extends Pessoa {
    private String RA;
    private String email;
    private String curso;
    private String anoSemestreInicio;
    private List<String> disciplinas = new ArrayList<>();// criando lista de disciplina 

    public Estudante(String nome, int nascimento, int cep, int telefone, String RA, String curso, String anoSemestreInicio) {
        super(nome, nascimento, cep, telefone);
        this.RA = RA;
        this.curso = curso;
        this.anoSemestreInicio = anoSemestreInicio;
        this.Email(); // Inicializa o email
    }

    public String getRA() {
        return RA;
    }

    public void setRA(String RA) {
        this.RA = RA;
        this.Email(); // Atualiza o email quando o RA for alterado
    }

    public String getEmail() {
        return email;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getAnoSemestreInicio() {
        return anoSemestreInicio;
    }

    public void setAnoSemestreInicio(String anoSemestreInicio) {
        this.anoSemestreInicio = anoSemestreInicio;
    }

    public List<String> getDisciplinas() {//lista de disciplina 
        return disciplinas;
    }

    public void addDisciplina(String codigoDisciplina) {
        if (!disciplinas.contains(codigoDisciplina)) {
            disciplinas.add(codigoDisciplina);
        }
    }

    public void Email() {
        this.email = this.RA + "@mackenzista.com.br";
    }
}

// Classe Disciplina
class Disciplina {
    private String codigo;
    private String nome;
    private String siglaUnidadeAcademica;
    private String nomeCurso;
    private List<Oferecimento> oferecimentos = new ArrayList<>();// lista oferecimento

    public Disciplina(String codigo, String nome, String siglaUnidadeAcademica, String nomeCurso) {
        this.codigo = codigo;
        this.nome = nome;
        this.siglaUnidadeAcademica = siglaUnidadeAcademica;
        this.nomeCurso = nomeCurso;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getSiglaUnidadeAcademica() {
        return siglaUnidadeAcademica;
    }

    public String getNomeCurso() {
        return nomeCurso;
    }

    public List<Oferecimento> getOferecimentos() {
        return oferecimentos;
    }

    public void addOferecimento(Oferecimento oferecimento) {
        if (!oferecimentos.contains(oferecimento)) {
            oferecimentos.add(oferecimento);
        }
    }
}

// Classe Oferecimento
class Oferecimento {
    private String codigo;
    private String anoSemestre;
    private Professor professor;
    private List<Estudante> estudantes = new ArrayList<>();//lista aluno matriculados

    public Oferecimento(String codigo, String anoSemestre, Professor professor) {
        this.codigo = codigo;
        this.anoSemestre = anoSemestre;
        this.professor = professor;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getAnoSemestre() {
        return anoSemestre;
    }

    public Professor getProfessor() {
        return professor;
    }

    public List<Estudante> getEstudantes() {
        return estudantes;
    }

    public void addEstudante(Estudante estudante) {
        if (!estudantes.contains(estudante)) {
            estudantes.add(estudante);
        }
    }
}

// Classe Principal
class Principal {
    private Map<String, Estudante> estudantes;
    private Map<String, Professor> professores;
    private Map<String, Disciplina> disciplinas;
//gavetas sendo criadas
    public Principal() {
        this.estudantes = new HashMap<>();
        this.professores = new HashMap<>();
        this.disciplinas = new HashMap<>();
    //importando o hashmap para organizar dados e acessar mais rápidos
    }

    public void cadastrarEstudante(String nome, int nascimento, int cep, int telefone, String RA, String curso, String anoSemestreInicio) {
        if (!estudantes.containsKey(RA)) {
            Estudante estudante = new Estudante(nome, nascimento, cep, telefone, RA, curso, anoSemestreInicio);
            estudantes.put(RA, estudante);
        } else {
            System.out.println("Estudante com RA " + RA + " já cadastrado.");
        }
    }

    public void cadastrarProfessor(String nome, int nascimento, int cep, int telefone, String DRT, String unidadeAcademica) {
        if (!professores.containsKey(DRT)) {
            Professor professor = new Professor(nome, nascimento, cep, telefone, DRT, unidadeAcademica);
            professores.put(DRT, professor);
        } else {
            System.out.println("Professor com DRT " + DRT + " já cadastrado.");
        }
    }

    public void cadastrarDisciplina(String codigo, String nome, String siglaUnidadeAcademica, String nomeCurso) {
        if (!disciplinas.containsKey(codigo)) {
            Disciplina disciplina = new Disciplina(codigo, nome, siglaUnidadeAcademica, nomeCurso);
            disciplinas.put(codigo, disciplina);
        } else {
            System.out.println("Disciplina com código " + codigo + " já cadastrada.");
        }
    }

    public void cadastrarOferecimento(String codigoDisciplina, String codigoOferecimento, String anoSemestre, String DRT) {
        Disciplina disciplina = disciplinas.get(codigoDisciplina);
        Professor professor = professores.get(DRT);

        if (disciplina != null && professor != null) {
            Oferecimento oferecimento = new Oferecimento(codigoOferecimento, anoSemestre, professor);
            disciplina.addOferecimento(oferecimento);
            professor.addCurso(codigoDisciplina);
        } else {
            System.out.println("Disciplina ou professor não encontrado.");
        }
    }
//buscnado informações nas gavetas, map
    public Estudante buscarEstudante(String RA) {
        return estudantes.get(RA);
    }

    public Professor buscarProfessor(String DRT) {
        return professores.get(DRT);
    }

    public Disciplina buscarDisciplina(String codigo) {
        return disciplinas.get(codigo);
    }

    public boolean professorDaAulaParaAluno(String DRT, String RA) {
        Professor professor = professores.get(DRT);
        Estudante estudante = estudantes.get(RA);
    //buscará na gaveta, professor e estudante para saber se eles tem o curso/disciplina em comum 
    //get:busca entrando na gaveta, e retorna resultado
        if (professor == null || estudante == null) {
            return false; // Se o professor ou estudante não existir, retorna falso.
        }

        for (String codigoOferecimento : professor.getCursos()) {
            for (Disciplina disciplina : disciplinas.values()) {
                for (Oferecimento oferecimento : disciplina.getOferecimentos()) {
                    if (oferecimento.getCodigo().equals(codigoOferecimento)) {
                        if (oferecimento.getEstudantes().contains(estudante)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public void listarEstudantes() {
        for (Estudante estudante : estudantes.values()) {
            System.out.println("Nome: " + estudante.getNome() + ", RA: " + estudante.getRA() + ", Curso: " + estudante.getCurso() + ", Email: " + estudante.getEmail());
        }
    }

    public void listarProfessores() {
        for (Professor professor : professores.values()) {
            System.out.println("Nome: " + professor.getNome() + ", DRT: " + professor.getDRT() + ", Unidade Acadêmica: " + professor.getUnidadeAcademica() + ", Email: " + professor.getEmail());
        }
    }

    public void listarDisciplinas() {
        for (Disciplina disciplina : disciplinas.values()) {
            System.out.println("Código: " + disciplina.getCodigo() + ", Nome: " + disciplina.getNome() + ", Unidade Acadêmica: " + disciplina.getSiglaUnidadeAcademica() + ", Curso: " + disciplina.getNomeCurso());
        }
    }

    public void listarOferecimentos(String codigoDisciplina) {
        Disciplina disciplina = disciplinas.get(codigoDisciplina);
        if (disciplina != null) {
            for (Oferecimento oferecimento : disciplina.getOferecimentos()) {
                System.out.println("Código: " + oferecimento.getCodigo() + ", Ano/Semestre: " + oferecimento.getAnoSemestre() + ", Professor: " + oferecimento.getProfessor().getNome());
            }
        } else {
            System.out.println("Disciplina não encontrada.");
        }
    }
      public void listarInformacoesOferecimento(String codigoDisciplina, String codigoOferecimento) {
        Disciplina disciplina = disciplinas.get(codigoDisciplina);
        if (disciplina != null) {
            for (Oferecimento oferecimento : disciplina.getOferecimentos()) {
                if (oferecimento.getCodigo().equals(codigoOferecimento)) {
                    System.out.println("Nome da Disciplina: " + disciplina.getNome() + ", Professor Responsável: " + oferecimento.getProfessor().getNome() + ", Ano/Semestre: " + oferecimento.getAnoSemestre());
                    System.out.println("Estudantes Matriculados:");
                    for (Estudante estudante : oferecimento.getEstudantes()) {
                        System.out.println("RA: " + estudante.getRA() + ", Nome: " + estudante.getNome());
                    }
                    return;
                }
            }
            System.out.println("Oferecimento não encontrado para a disciplina " + codigoDisciplina);
        } else {
            System.out.println("Disciplina não encontrada.");
        }
    }

    public int contarEstudantesPorCurso(String curso) {
        int count = 0;
        for (Estudante estudante : estudantes.values()) {
            if (estudante.getCurso().equalsIgnoreCase(curso)) {
                count++;
            }
        }
        return count;
    }
}

// Classe Main
public class Main {
public static void main(String[] args) {
        Principal sistema = new Principal();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Selecione uma opção:");
            System.out.println("1 - Cadastrar Estudante");
            System.out.println("2 - Cadastrar Professor");
            System.out.println("3 - Cadastrar Disciplina");
            System.out.println("4 - Cadastrar Oferecimento");
            System.out.println("5 - Listar Estudantes");
            System.out.println("6 - Listar Professores");
            System.out.println("7 - Listar Disciplinas");
            System.out.println("8 - Listar Oferecimentos de uma Disciplina");
            System.out.println("9 - Listar Informações de um Oferecimento");
            System.out.println("10 - Contar Estudantes por Curso");
            System.out.println("0 - Sair");

            int opcao = scanner.nextInt();
            scanner.nextLine();  // Consumir nova linha

            switch (opcao) {
                case 1:
                    System.out.println("Nome do Estudante:");
                    String nomeEstudante = scanner.nextLine();
                    System.out.println("Ano de Nascimento:");
                    int nascimentoEstudante = scanner.nextInt();
                    System.out.println("CEP:");
                    int cepEstudante = scanner.nextInt();
                    System.out.println("Telefone:");
                    int telefoneEstudante = scanner.nextInt();
                    scanner.nextLine();  // Consumir nova linha
                    System.out.println("RA:");
                    String ra = scanner.nextLine();
                    System.out.println("Curso:");
                    String cursoEstudante = scanner.nextLine();
                    System.out.println("Ano/Semestre de Início:");
                    String anoSemestreInicio = scanner.nextLine();
                    sistema.cadastrarEstudante(nomeEstudante, nascimentoEstudante, cepEstudante, telefoneEstudante, ra, cursoEstudante, anoSemestreInicio);
                    break;
                case 2:
                    System.out.println("Nome do Professor:");
                    String nomeProfessor = scanner.nextLine();
                    System.out.println("Ano de Nascimento:");
                    int nascimentoProfessor = scanner.nextInt();
                    System.out.println("CEP:");
                    int cepProfessor = scanner.nextInt();
                    System.out.println("Telefone:");
                    int telefoneProfessor = scanner.nextInt();
                    scanner.nextLine();  // Consumir nova linha
                    System.out.println("DRT:");
                    String drt = scanner.nextLine();
                    System.out.println("Unidade Acadêmica:");
                    String unidadeAcademica = scanner.nextLine();
                    sistema.cadastrarProfessor(nomeProfessor, nascimentoProfessor, cepProfessor, telefoneProfessor, drt, unidadeAcademica);
                    break;
                case 3:
                    System.out.println("Código da Disciplina:");
                    String codigoDisciplina = scanner.nextLine();
                    System.out.println("Nome da Disciplina:");
                    String nomeDisciplina = scanner.nextLine();
                    System.out.println("Sigla da Unidade Acadêmica:");
                    String siglaUnidadeAcademica = scanner.nextLine();
                    System.out.println("Nome do Curso:");
                    String nomeCurso = scanner.nextLine();
                    sistema.cadastrarDisciplina(codigoDisciplina, nomeDisciplina, siglaUnidadeAcademica, nomeCurso);
                    break;
                case 4:
                    System.out.println("Código da Disciplina:");
                    String codigoDisciplinaOf = scanner.nextLine();
                    System.out.println("Código do Oferecimento:");
                    String codigoOferecimento = scanner.nextLine();
                    System.out.println("Ano/Semestre:");
                    String anoSemestre = scanner.nextLine();
                    System.out.println("DRT do Professor:");
                    String drtProfessor = scanner.nextLine();
                    sistema.cadastrarOferecimento(codigoDisciplinaOf, codigoOferecimento, anoSemestre, drtProfessor);
                    break;
                case 5:
                    System.out.println("Lista de Estudantes:");
                    sistema.listarEstudantes();
                    break;
                case 6:
                    System.out.println("Lista de Professores:");
                    sistema.listarProfessores();
                    break;
                case 7:
                    System.out.println("Lista de Disciplinas:");
                    sistema.listarDisciplinas();
                    break;
                case 8:
                    System.out.println("Código da Disciplina:");
                    String codigoDisciplinaListaOf = scanner.nextLine();
                    System.out.println("Oferecimentos da disciplina " + codigoDisciplinaListaOf + ":");
                    sistema.listarOferecimentos(codigoDisciplinaListaOf);
                    break;
                case 9:
                    System.out.println("Código da Disciplina:");
                    String codigoDisciplinaInfo = scanner.nextLine();
                    System.out.println("Código do Oferecimento:");
                    String codigoOferecimentoInfo = scanner.nextLine();
                    System.out.println("Informações sobre o oferecimento " + codigoOferecimentoInfo + " da disciplina " + codigoDisciplinaInfo + ":");
                    sistema.listarInformacoesOferecimento(codigoDisciplinaInfo, codigoOferecimentoInfo);
                    break;
                case 10:
                    System.out.println("Nome do Curso:");
                    String nomeCursoContar = scanner.nextLine();
                    int count = sistema.contarEstudantesPorCurso(nomeCursoContar);
                    System.out.println("Número de estudantes no curso " + nomeCursoContar + ": " + count);
                    break;
                case 0:
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    break;
            }
        }
    }
}

