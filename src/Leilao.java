import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Leilao {

    private int idLeilao;
    private LocalDate dataInicioLeilao;
    private LocalTime horaInicioLeilao;
    private LocalDate dataFimLeilao;
    private LocalTime horaFimLeilao;
    private String statusLeilao;

    public Leilao() {
    }

    public Leilao(int idLeilao, LocalDate dataInicioLeilao, LocalTime horaInicioLeilao,
            LocalDate dataFimLeilao, LocalTime horaFimLeilao, String statusLeilao) {
        this.idLeilao = idLeilao;
        this.dataInicioLeilao = dataInicioLeilao;
        this.horaInicioLeilao = horaInicioLeilao;
        this.dataFimLeilao = dataFimLeilao;
        this.horaFimLeilao = horaFimLeilao;
        this.statusLeilao = statusLeilao;
    }

    public int getIdLeilao() {
        return idLeilao;
    }

    public void setIdLeilao(int idLeilao) {
        this.idLeilao = idLeilao;
    }

    public LocalDate getDataInicioLeilao() {
        return dataInicioLeilao;
    }

    public void setDataInicioLeilao(LocalDate dataInicioLeilao) {
        this.dataInicioLeilao = dataInicioLeilao;
    }

    public LocalTime getHoraInicioLeilao() {
        return horaInicioLeilao;
    }

    public void setHoraInicioLeilao(LocalTime horaInicioLeilao) {
        this.horaInicioLeilao = horaInicioLeilao;
    }

    public LocalDate getDataFimLeilao() {
        return dataFimLeilao;
    }

    public void setDataFimLeilao(LocalDate dataFimLeilao) {
        this.dataFimLeilao = dataFimLeilao;
    }

    public LocalTime getHoraFimLeilao() {
        return horaFimLeilao;
    }

    public void setHoraFimLeilao(LocalTime horaFimLeilao) {
        this.horaFimLeilao = horaFimLeilao;
    }

    public String getStatusLeilao() {
        return statusLeilao;
    }

    public void setStatusLeilao(String statusLeilao) {
        this.statusLeilao = statusLeilao;
    }

    public boolean registrarLeilao() {
        try {
            FileWriter fw = new FileWriter("leilao.txt", true);
            BufferedWriter bw = new BufferedWriter(fw);

            this.statusLeilao = "Registrado";

            String linha = this.idLeilao + ";" +
                    this.dataInicioLeilao + ";" +
                    this.horaInicioLeilao + ";" +
                    this.dataFimLeilao + ";" +
                    this.horaFimLeilao + ";" +
                    this.statusLeilao;

            bw.write(linha);
            bw.newLine();
            bw.close();
            return true;

        } catch (Exception e) {
            System.out.println("Erro ao registrar: " + e.getMessage());
            return false;
        }
    }

    public boolean iniciarLeilao(LocalDate dataInicio, LocalTime horaInicio) {
        this.dataInicioLeilao = dataInicio;
        this.horaInicioLeilao = horaInicio;
        this.statusLeilao = "Agendado";

        return atualizarArquivo();
    }

    public boolean finalizarLeilao(LocalDate dataFim, LocalTime horaFim) {
        this.dataFimLeilao = dataFim;
        this.horaFimLeilao = horaFim;
        this.statusLeilao = "Finalizado";

        return atualizarArquivo();
    }

    public ArrayList<Leilao> listarLeiloes() {
        ArrayList<Leilao> lista = new ArrayList<>();

        try {
            FileReader fr = new FileReader("leilao.txt");
            BufferedReader br = new BufferedReader(fr);
            String linha;

            while ((linha = br.readLine()) != null) {
                if (linha.trim().isEmpty())
                    continue;

                String[] dados = linha.split(";");
                Leilao leilao = new Leilao();

                leilao.setIdLeilao(Integer.parseInt(dados[0]));

                if (!dados[1].equals("null"))
                    leilao.setDataInicioLeilao(LocalDate.parse(dados[1]));
                if (!dados[2].equals("null"))
                    leilao.setHoraInicioLeilao(LocalTime.parse(dados[2]));
                if (!dados[3].equals("null"))
                    leilao.setDataFimLeilao(LocalDate.parse(dados[3]));
                if (!dados[4].equals("null"))
                    leilao.setHoraFimLeilao(LocalTime.parse(dados[4]));

                leilao.setStatusLeilao(dados[5]);

                lista.add(leilao);
            }
            br.close();

        } catch (Exception e) {
            System.out.println("Aviso: " + e.getMessage());
        }
        return lista;
    }

    private boolean atualizarArquivo() {
        ArrayList<Leilao> todos = listarLeiloes();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("leilao.txt", false))) {

            for (Leilao l : todos) {
                if (l.getIdLeilao() == this.idLeilao) {
                    l.setDataInicioLeilao(this.dataInicioLeilao);
                    l.setHoraInicioLeilao(this.horaInicioLeilao);
                    l.setDataFimLeilao(this.dataFimLeilao);
                    l.setHoraFimLeilao(this.horaFimLeilao);
                    l.setStatusLeilao(this.statusLeilao);
                }

                String linha = l.getIdLeilao() + ";" +
                        l.getDataInicioLeilao() + ";" +
                        l.getHoraInicioLeilao() + ";" +
                        l.getDataFimLeilao() + ";" +
                        l.getHoraFimLeilao() + ";" +
                        l.getStatusLeilao();

                bw.write(linha);
                bw.newLine();
            }
            return true;

        } catch (Exception e) {
            System.out.println("Erro ao atualizar: " + e.getMessage());
            return false;
        }
    }
}
