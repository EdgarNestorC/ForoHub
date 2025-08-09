package forohub.dto;

import forohub.model.Topico;

public record DatosListadoTopico(
        Long id,
        String titulo,
        String status,
        String autor,
        String curso
) {
    public DatosListadoTopico(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getStatus().toString(),
                topico.getAutor().getNombre(),
                topico.getCurso().getNombre()
        );
    }
}
