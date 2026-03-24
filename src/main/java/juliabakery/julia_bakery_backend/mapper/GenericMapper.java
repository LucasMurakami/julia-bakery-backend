package juliabakery.julia_bakery_backend.mapper;


public interface GenericMapper<D, E> {

    D toDTO(E entity);

    E toEntity(D dto, E entity);

}
