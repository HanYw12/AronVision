package com.pisip.hanvision.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.pisip.hanvision.aplicacion.casouso.entrada.EnviarEmailUseCase;
import com.pisip.hanvision.aplicacion.casouso.entrada.estudio.ActualizarEstudiosProfesionalesCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.estudio.BuscarEstudiosProfesionalesPorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.estudio.CrearEstudiosProfesionalesCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.estudio.EliminarEstudiosProfesionalesCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.estudio.ListarEstudiosProfesionalesCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.historia.ActualizarHistoriaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.historia.BuscarHistoriaPorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.historia.CrearHistoriaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.historia.EliminarHistoriaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.historia.ListarHistoriasCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.historiadetalle.ActualizarHistoriaDetalleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.historiadetalle.BuscarHistoriaDetallePorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.historiadetalle.CrearHistoriaDetalleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.historiadetalle.EliminarHistoriaDetalleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.historiadetalle.ListarHistoriaDetallesCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.menu.BuscarMenuPorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.menu.CrearMenuCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.menu.EliminarMenuCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.menu.ListarMenusCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.role.ActualizarRoleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.role.BuscarRolePorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.role.CrearRoleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.role.EliminarRoleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.role.ListarRolesCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.rolmenu.BuscarRolMenuPorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.rolmenu.CrearRolMenuCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.rolmenu.EliminarRolMenuCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.rolmenu.ListarRolMenusCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.tipodetalle.ActualizarTipoDetalleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.tipodetalle.BuscarTipoDetallePorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.tipodetalle.CrearTipoDetalleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.tipodetalle.EliminarTipoDetalleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.tipodetalle.ListarTipoDetallesCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.tipohistoria.ActualizarTipoHistoriaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.tipohistoria.BuscarTipoHistoriaPorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.tipohistoria.CrearTipoHistoriaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.tipohistoria.EliminarTipoHistoriaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.tipohistoria.ListarTipoHistoriasCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.userrole.ActualizarUserRoleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.userrole.BuscarUserRolePorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.userrole.CrearUserRoleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.userrole.EliminarUserRoleCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.userrole.ListarUserRolesCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.ActualizarUsuarioCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.BuscarUsuarioPorIdCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.CambiarContraseniaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.CrearUsuarioCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.EliminarUsuarioCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.ListarUsuariosCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.LoginCasoUso;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.PasswordEncoderPort;
import com.pisip.hanvision.aplicacion.casouso.entrada.usuario.RecuperarContraseniaCasoUso;
import com.pisip.hanvision.aplicacion.casouso.impl.estudio.ActualizarEstudiosProfesionalesCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.estudio.BuscarEstudiosProfesionalesPorIdCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.estudio.CrearEstudiosProfesionalesCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.estudio.EliminarEstudiosProfesionalesCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.estudio.ListarEstudiosProfesionalesCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.historia.ActualizarHistoriaCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.historia.BuscarHistoriaPorIdCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.historia.CrearHistoriaCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.historia.EliminarHistoriaCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.historia.ListarHistoriasCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.historiadetalle.ActualizarHistoriaDetalleCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.historiadetalle.BuscarHistoriaDetallePorIdCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.historiadetalle.CrearHistoriaDetalleCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.historiadetalle.EliminarHistoriaDetalleCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.historiadetalle.ListarHistoriaDetallesCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.menu.BuscarMenuPorIdCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.menu.CrearMenuCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.menu.EliminarMenuCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.menu.ListarMenusCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.role.ActualizarRoleCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.role.BuscarRolePorIdCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.role.CrearRoleCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.role.EliminarRoleCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.role.ListarRolesCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.rolmenu.BuscarRolMenuPorIdCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.rolmenu.CrearRolMenuCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.rolmenu.EliminarRolMenuCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.rolmenu.ListarRolMenusCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.tipodetalle.ActualizarTipoDetalleCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.tipodetalle.BuscarTipoDetallePorIdCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.tipodetalle.CrearTipoDetalleCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.tipodetalle.EliminarTipoDetalleCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.tipodetalle.ListarTipoDetallesCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.tipohistoria.ActualizarTipoHistoriaCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.tipohistoria.BuscarTipoHistoriaPorIdCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.tipohistoria.CrearTipoHistoriaCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.tipohistoria.EliminarTipoHistoriaCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.tipohistoria.ListarTipoHistoriasCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.userrole.ActualizarUserRoleCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.userrole.BuscarUserRolePorIdCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.userrole.CrearUserRoleCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.userrole.EliminarUserRoleCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.userrole.ListarUserRolesCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.usuario.ActualizarUsuarioCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.usuario.BuscarUsuarioPorIdCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.usuario.CambiarContraseniaCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.usuario.CrearUsuarioCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.usuario.EliminarUsuarioCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.usuario.ListarUsuariosCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.usuario.LoginCasoUsoImpl;
import com.pisip.hanvision.aplicacion.casouso.impl.usuario.RecuperarContraseniaCasoUsoImpl;
import com.pisip.hanvision.dominio.repositorios.EstudiosProfesionalesRepositorio;
import com.pisip.hanvision.dominio.repositorios.HistoriaDetalleRepositorio;
import com.pisip.hanvision.dominio.repositorios.HistoriaRepositorio;
import com.pisip.hanvision.dominio.repositorios.MenuRepositorio;
import com.pisip.hanvision.dominio.repositorios.RolMenuRepositorio;
import com.pisip.hanvision.dominio.repositorios.RoleRepositorio;
import com.pisip.hanvision.dominio.repositorios.TipoDetalleRepositorio;
import com.pisip.hanvision.dominio.repositorios.TipoHistoriaRepositorio;
import com.pisip.hanvision.dominio.repositorios.UserRoleRepositorio;
import com.pisip.hanvision.dominio.repositorios.UsuarioRepositorio;
import com.pisip.hanvision.infraestructura.persistencia.adaptadores.UserRoleRepositorioAdaptador;
import com.pisip.hanvision.infraestructura.persistencia.mapeadores.UserRoleJpaMapper;
import com.pisip.hanvision.infraestructura.repositorios.UserRoleSpringDataJpaRepository;

@Configuration
public class CasosUsoConfig {

	// -------- USUARIO --------
	@Bean
	public CrearUsuarioCasoUso crearUsuarioCasoUso(UsuarioRepositorio usuarioRepositorio,
			PasswordEncoderPort passwordEncoder, EnviarEmailUseCase enviarEmailCasoUso) {
		return new CrearUsuarioCasoUsoImpl(usuarioRepositorio, passwordEncoder, enviarEmailCasoUso);
	}

	@Bean
	public RecuperarContraseniaCasoUso RecuperarContraseniaCasoUso(
			UsuarioRepositorio usuarioRepositorio, EnviarEmailUseCase enviarEmailUseCase,
			PasswordEncoderPort passwordEncoder) {
		return new RecuperarContraseniaCasoUsoImpl(usuarioRepositorio, enviarEmailUseCase, passwordEncoder);
	}

	@Bean
	public CambiarContraseniaCasoUso CambiarContraseniaCasoUso(UsuarioRepositorio usuarioRepositorio,
			PasswordEncoderPort passwordEncoder) {
		return new CambiarContraseniaCasoUsoImpl(usuarioRepositorio, passwordEncoder);
	}

	@Bean
	public ListarUsuariosCasoUso listarUsuariosCasoUso(UsuarioRepositorio repo) {
		return new ListarUsuariosCasoUsoImpl(repo);
	}

	@Bean
	public BuscarUsuarioPorIdCasoUso buscarUsuarioPorIdCasoUso(UsuarioRepositorio repo) {
		return new BuscarUsuarioPorIdCasoUsoImpl(repo);
	}

	@Bean
	public ActualizarUsuarioCasoUso actualizarUsuarioCasoUso(UsuarioRepositorio repo) {
		return new ActualizarUsuarioCasoUsoImpl(repo);
	}

	@Bean
	public EliminarUsuarioCasoUso eliminarUsuarioCasoUso(UsuarioRepositorio repo) {
		return new EliminarUsuarioCasoUsoImpl(repo);
	}

	// -------- ROLE --------
	@Bean
	public CrearRoleCasoUso crearRoleCasoUso(RoleRepositorio repo) {
		return new CrearRoleCasoUsoImpl(repo);
	}

	@Bean
	public ListarRolesCasoUso listarRolesCasoUso(RoleRepositorio repo) {
		return new ListarRolesCasoUsoImpl(repo);
	}

	@Bean
	public BuscarRolePorIdCasoUso buscarRolePorIdCasoUso(RoleRepositorio repo) {
		return new BuscarRolePorIdCasoUsoImpl(repo);
	}

	@Bean
	public ActualizarRoleCasoUso actualizarRoleCasoUso(RoleRepositorio repo) {
		return new ActualizarRoleCasoUsoImpl(repo);
	}

	@Bean
	public EliminarRoleCasoUso eliminarRoleCasoUso(RoleRepositorio repo) {
		return new EliminarRoleCasoUsoImpl(repo);
	}

	// -------- USER ROLE --------
	@Bean
	public CrearUserRoleCasoUso crearUserRoleCasoUso(UserRoleRepositorio repo) {
		return new CrearUserRoleCasoUsoImpl(repo);
	}

	@Bean
	public ListarUserRolesCasoUso listarUserRolesCasoUso(UserRoleRepositorio repo) {
		return new ListarUserRolesCasoUsoImpl(repo);
	}

	@Bean
	public BuscarUserRolePorIdCasoUso buscarUserRolePorIdCasoUso(UserRoleRepositorio repo) {
		return new BuscarUserRolePorIdCasoUsoImpl(repo);
	}

	@Bean
	public ActualizarUserRoleCasoUso actualizarUserRoleCasoUso(UserRoleRepositorio repo) {
		return new ActualizarUserRoleCasoUsoImpl(repo);
	}

	@Bean
	public EliminarUserRoleCasoUso eliminarUserRoleCasoUso(UserRoleRepositorio repo) {
		return new EliminarUserRoleCasoUsoImpl(repo);
	}

	// -------- TIPO HISTORIA --------
	@Bean
	public CrearTipoHistoriaCasoUso crearTipoHistoriaCasoUso(TipoHistoriaRepositorio repo) {
		return new CrearTipoHistoriaCasoUsoImpl(repo);
	}

	@Bean
	public ListarTipoHistoriasCasoUso listarTipoHistoriasCasoUso(TipoHistoriaRepositorio repo) {
		return new ListarTipoHistoriasCasoUsoImpl(repo);
	}

	@Bean
	public BuscarTipoHistoriaPorIdCasoUso buscarTipoHistoriaPorIdCasoUso(TipoHistoriaRepositorio repo) {
		return new BuscarTipoHistoriaPorIdCasoUsoImpl(repo);
	}

	@Bean
	public ActualizarTipoHistoriaCasoUso actualizarTipoHistoriaCasoUso(TipoHistoriaRepositorio repo) {
		return new ActualizarTipoHistoriaCasoUsoImpl(repo);
	}

	@Bean
	public EliminarTipoHistoriaCasoUso eliminarTipoHistoriaCasoUso(TipoHistoriaRepositorio repo) {
		return new EliminarTipoHistoriaCasoUsoImpl(repo);
	}

	// -------- TIPO DETALLE --------
	@Bean
	public CrearTipoDetalleCasoUso crearTipoDetalleCasoUso(TipoDetalleRepositorio repo) {
		return new CrearTipoDetalleCasoUsoImpl(repo);
	}

	@Bean
	public ListarTipoDetallesCasoUso listarTipoDetallesCasoUso(TipoDetalleRepositorio repo) {
		return new ListarTipoDetallesCasoUsoImpl(repo);
	}

	@Bean
	public BuscarTipoDetallePorIdCasoUso buscarTipoDetallePorIdCasoUso(TipoDetalleRepositorio repo) {
		return new BuscarTipoDetallePorIdCasoUsoImpl(repo);
	}

	@Bean
	public ActualizarTipoDetalleCasoUso actualizarTipoDetalleCasoUso(TipoDetalleRepositorio repo) {
		return new ActualizarTipoDetalleCasoUsoImpl(repo);
	}

	@Bean
	public EliminarTipoDetalleCasoUso eliminarTipoDetalleCasoUso(TipoDetalleRepositorio repo) {
		return new EliminarTipoDetalleCasoUsoImpl(repo);
	}

	// -------- HISTORIA --------
	@Bean
	public CrearHistoriaCasoUso crearHistoriaCasoUso(HistoriaRepositorio repo) {
		return new CrearHistoriaCasoUsoImpl(repo);
	}

	@Bean
	public ListarHistoriasCasoUso listarHistoriasCasoUso(HistoriaRepositorio repo) {
		return new ListarHistoriasCasoUsoImpl(repo);
	}

	@Bean
	public BuscarHistoriaPorIdCasoUso buscarHistoriaPorIdCasoUso(HistoriaRepositorio repo) {
		return new BuscarHistoriaPorIdCasoUsoImpl(repo);
	}

	@Bean
	public ActualizarHistoriaCasoUso actualizarHistoriaCasoUso(HistoriaRepositorio repo) {
		return new ActualizarHistoriaCasoUsoImpl(repo);
	}

	@Bean
	public EliminarHistoriaCasoUso eliminarHistoriaCasoUso(HistoriaRepositorio repo) {
		return new EliminarHistoriaCasoUsoImpl(repo);
	}

	// -------- HISTORIA DETALLE --------
	@Bean
	public CrearHistoriaDetalleCasoUso crearHistoriaDetalleCasoUso(HistoriaDetalleRepositorio repo) {
		return new CrearHistoriaDetalleCasoUsoImpl(repo);
	}

	@Bean
	public ListarHistoriaDetallesCasoUso listarHistoriaDetallesCasoUso(HistoriaDetalleRepositorio repo) {
		return new ListarHistoriaDetallesCasoUsoImpl(repo);
	}

	@Bean
	public BuscarHistoriaDetallePorIdCasoUso buscarHistoriaDetallePorIdCasoUso(HistoriaDetalleRepositorio repo) {
		return new BuscarHistoriaDetallePorIdCasoUsoImpl(repo);
	}

	@Bean
	public ActualizarHistoriaDetalleCasoUso actualizarHistoriaDetalleCasoUso(HistoriaDetalleRepositorio repo) {
		return new ActualizarHistoriaDetalleCasoUsoImpl(repo);
	}

	@Bean
	public EliminarHistoriaDetalleCasoUso eliminarHistoriaDetalleCasoUso(HistoriaDetalleRepositorio repo) {
		return new EliminarHistoriaDetalleCasoUsoImpl(repo);
	}

	// -------- ESTUDIOS PROFESIONALES --------
	@Bean
	public CrearEstudiosProfesionalesCasoUso crearEstudiosProfesionalesCasoUso(EstudiosProfesionalesRepositorio repo) {
		return new CrearEstudiosProfesionalesCasoUsoImpl(repo);
	}

	@Bean
	public ListarEstudiosProfesionalesCasoUso listarEstudiosProfesionalesCasoUso(
			EstudiosProfesionalesRepositorio repo) {
		return new ListarEstudiosProfesionalesCasoUsoImpl(repo);
	}

	@Bean
	public BuscarEstudiosProfesionalesPorIdCasoUso buscarEstudiosProfesionalesPorIdCasoUso(
			EstudiosProfesionalesRepositorio repo) {
		return new BuscarEstudiosProfesionalesPorIdCasoUsoImpl(repo);
	}

	@Bean
	public ActualizarEstudiosProfesionalesCasoUso actualizarEstudiosProfesionalesCasoUso(
			EstudiosProfesionalesRepositorio repo) {
		return new ActualizarEstudiosProfesionalesCasoUsoImpl(repo);
	}

	@Bean
	public EliminarEstudiosProfesionalesCasoUso eliminarEstudiosProfesionalesCasoUso(
			EstudiosProfesionalesRepositorio repo) {
		return new EliminarEstudiosProfesionalesCasoUsoImpl(repo);
	}

	// -------- LOGIN --------
	@Bean
	public LoginCasoUso loginCasoUso(UsuarioRepositorio usuarioRepositorio, PasswordEncoderPort passwordEncoder) {
		return new LoginCasoUsoImpl(usuarioRepositorio, passwordEncoder);
	}

	@Bean
	public CrearMenuCasoUso crearMenuCasoUso(MenuRepositorio repo) {
		return new CrearMenuCasoUsoImpl(repo);
	}

	@Bean
	public ListarMenusCasoUso listarMenusCasoUso(MenuRepositorio repo) {
		return new ListarMenusCasoUsoImpl(repo);
	}

	@Bean
	public BuscarMenuPorIdCasoUso buscarMenuPorIdCasoUso(MenuRepositorio repo) {
		return new BuscarMenuPorIdCasoUsoImpl(repo);
	}

	@Bean
	public EliminarMenuCasoUso eliminarMenuCasoUso(MenuRepositorio repo) {
		return new EliminarMenuCasoUsoImpl(repo);
	}

	@Bean
	public CrearRolMenuCasoUso crearRolMenuCasoUso(RolMenuRepositorio repo) {
		return new CrearRolMenuCasoUsoImpl(repo);
	}

	@Bean
	public ListarRolMenusCasoUso listarRolMenusCasoUso(RolMenuRepositorio repo) {
		return new ListarRolMenusCasoUsoImpl(repo);
	}

	@Bean
	public BuscarRolMenuPorIdCasoUso buscarRolMenuPorIdCasoUso(RolMenuRepositorio repo) {
		return new BuscarRolMenuPorIdCasoUsoImpl(repo);
	}

	@Bean
	public EliminarRolMenuCasoUso eliminarRolMenuCasoUso(RolMenuRepositorio repo) {
		return new EliminarRolMenuCasoUsoImpl(repo);
	}

	// @Bean
	// public ActualizarRolMenuCasoUso actualizarRolMenuCasoUso(RolMenuRepositorio
	// repo) {
	// return new ActualizarRolMenuCasoUsoImpl(repo);
	// }

}