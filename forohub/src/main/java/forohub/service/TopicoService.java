package forohub.service;

import forohub.controller.TopicoController;
import com.forohub.foro_api.dto.*;
import com.forohub.foro_api.model.*;
import forohub.dto.DatosListadoTopico;
import forohub.model.Curso;
import forohub.model.Topico;
import forohub.model.Usuario;
import forohub.repository.CursoRepository;
import forohub.repository.TopicoRepository;
import forohub.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class TopicoService {

    private final TopicoRepository topicoRepository;
    private final UsuarioRepository usuarioRepository;
    private final CursoRepository cursoRepository;

    @Transactional
    public Topico registrarTopico(DatosRegistroTopico datosRegistroTopico) {
        // Verificar si ya existe un tópico con el mismo título
        if (topicoRepository.existsByTitulo(datosRegistroTopico.titulo())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ya existe un tópico con este título");
        }

        Usuario autor = usuarioRepository.findById(datosRegistroTopico.autorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

        Curso curso = cursoRepository.findById(datosRegistroTopico.cursoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Curso no encontrado"));

        Topico topico = new Topico(datosRegistroTopico, autor, curso);
        return topicoRepository.save(topico);
    }

    public Page<DatosListadoTopico> listarTopicos(Pageable paginacion) {
        return topicoRepository.findAll(paginacion).map(DatosListadoTopico::new);
    }

    @Transactional
    public void actualizarTopico(Long id, DatosActualizarTopico datosActualizarTopico) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tópico no encontrado"));

        if (datosActualizarTopico.titulo() != null) {
            topico.setTitulo(datosActualizarTopico.titulo());
        }

        if (datosActualizarTopico.mensaje() != null) {
            topico.setMensaje(datosActualizarTopico.mensaje());
        }

        if (datosActualizarTopico.status() != null) {
            topico.setStatus(Topico.StatusTopico.valueOf(datosActualizarTopico.status()));
        }

        topicoRepository.save(topico);
    }

    @Transactional
    public void cerrarTopico(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tópico no encontrado"));
        topico.cerrarTopico();
        topicoRepository.save(topico);
    }

    public PagedModel<EntityModel<DatosListadoTopico>> convertirAPagedModel(
            Page<DatosListadoTopico> topicosPage,
            PagedResourcesAssembler<DatosListadoTopico> pagedResourcesAssembler,
            Pageable paginacion) {

        return pagedResourcesAssembler.toModel(topicosPage,
                topico -> EntityModel.of(topico,
                        WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(TopicoController.class)
                                .listadoTopicos(paginacion)).withSelfRel()));
    }

}
