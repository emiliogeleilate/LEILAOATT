import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Participante {

    private int idParticipante;
    private String nomeParticipante;
    private String loginParticipante;
    private String senhaParticipante;
    private String emailParticipante;
    private String enderecoParticipante;
    private String telefoneParticipante;

    public Participante(){
        
    }

    public Participante(int id, String nome, String login, String senha, String email, String endereco,
            String telefone) {
        this.idParticipante = id;
        this.nomeParticipante = nome;
        this.loginParticipante = login;
        this.senhaParticipante = senha;
        this.emailParticipante = email;
        this.enderecoParticipante = endereco;
        this.telefoneParticipante = telefone;
    }

    public int getIdParticipante() {
        return idParticipante;
    }

    public String getNomeParticipante() {
        return nomeParticipante;
    }

    public String getLoginParticipante() {
        return loginParticipante;
    }

    public String getSenhaParticipante() {
        return senhaParticipante;
    }

    public String getEmailParticipante() {
        return emailParticipante;
    }

    public String getEnderecoParticipante() {
        return enderecoParticipante;
    }

    public String getTelefoneParticipante() {
        return telefoneParticipante;
    }

    public void setIdParticipante(int idParticipante) {
        this.idParticipante = idParticipante;
    }

    public void setNomeParticipante(String nomeParticipante) {
        this.nomeParticipante = nomeParticipante;
    }

    public void setLoginParticipante(String loginParticipante) {
        this.loginParticipante = loginParticipante;
    }

    public void setSenhaParticipante(String senhaParticipante) {
        this.senhaParticipante = senhaParticipante;
    }

    public void setEmailParticipante(String emailParticipante) {
        this.emailParticipante = emailParticipante;
    }

    public void setEnderecoParticipante(String enderecoParticipante) {
        this.enderecoParticipante = enderecoParticipante;
    }

    public void setTelefoneParticipante(String telefoneParticipante) {
        this.telefoneParticipante = telefoneParticipante;
    }

    public ArrayList<Participante> listar() throws Exception {
        FileReader fr = new FileReader("participantes.txt");
        BufferedReader br = new BufferedReader(fr);
        ArrayList<Participante> listaParticipantes = new ArrayList<>();
        String linha;

        while ((linha = br.readLine()) != null) {
            String[] dados = linha.split(";");

            Participante participante = new Participante(
                    Integer.parseInt(dados[0]), dados[1], dados[2], dados[3], dados[4], dados[5], dados[6]);
            listaParticipantes.add(participante);
        }

        br.close();
        return listaParticipantes;
    };

    public boolean registrarParticipante(Participante participante) throws Exception {
        try (FileWriter fw = new FileWriter("participantes.txt", true);
                BufferedWriter bw = new BufferedWriter(fw)) {

            String linha = participante.getIdParticipante() + ";"
                    + participante.getNomeParticipante() + ";"
                    + participante.getLoginParticipante() + ";"
                    + participante.getSenhaParticipante() + ";"
                    + participante.getEmailParticipante() + ";"
                    + participante.getEnderecoParticipante() + ";"
                    + participante.getTelefoneParticipante();

            bw.write(linha);
            bw.newLine();

            System.out.println("Participante cadastrado " + participante.getIdParticipante());
            return true;
        } catch (IOException e) {
            System.out.println("Erro ao gravar arquivo: " + e.getMessage());
            return false;
        }
    }

    public Participante loginParticipante(String loginParticipante, String senhaParticipante) {
        try (FileReader x = new FileReader("participantes.txt");
                BufferedReader y = new BufferedReader(x)) {

            String linha;

            while ((linha = y.readLine()) != null) {
                String dados[] = linha.split(";");

                if (dados.length < 7) {
                    continue;
                }

                String loginAcesso = dados[2];
                String senhaAcesso = dados[3];

                if (loginAcesso.equals(loginParticipante) && senhaAcesso.equals(senhaParticipante)) {
                    Participante participanteLogado = new Participante(
                            Integer.parseInt(dados[0]), dados[1], loginAcesso, senhaAcesso,
                            dados[4], dados[5], dados[6]);
                    return participanteLogado;
                }
            }

            return null;

        } catch (IOException | NumberFormatException e) {
            System.err.println("Erro durante o login: " + e.getMessage());
            return null;
        }
    }
}