package com.pisip.hanvision.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import com.pisip.hanvision.dominio.entidades.Menu;
import com.pisip.hanvision.infraestructura.persistencia.jpa.MenuJpa;

@Mapper(componentModel = "spring")
public interface MenuJpaMapper {

    // ------------------------------
    // Mapear JPA → Dominio
    // ------------------------------
    @Mapping(target = "parentId", source = "parent", qualifiedByName = "mapParentToDomain")
    Menu toDomain(MenuJpa entity);

    @Mapping(target = "parent", source = "parentId.id", qualifiedByName = "mapParentId")
    @Mapping(target = "children", ignore = true)
    @Mapping(target = "roles", ignore = true)
    MenuJpa toEntityJpa(Menu domain);

    @Named("mapParentId")
    default MenuJpa mapParentId(Long parentId) {
        if (parentId == null)
            return null; // Sin padre
        MenuJpa parent = new MenuJpa();
        parent.setId(parentId); // Solo ID, Hibernate se encarga del fetch real
        return parent;
    }

    // Mapear parentId de JPA → Dominio
    @Named("mapParentToDomain")
    default Menu mapParentToDomain(MenuJpa parent) {
        if (parent == null) {
            return null;
        }
        Menu domainParent = new Menu();
        domainParent.setId(parent.getId());
        domainParent.setCodigo(parent.getCodigo());
        domainParent.setTitulo(parent.getTitulo());
        // opcional: puedes mapear más campos si quieres
        return domainParent;
    }
}