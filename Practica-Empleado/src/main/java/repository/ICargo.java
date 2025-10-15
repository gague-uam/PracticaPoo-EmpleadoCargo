package repository;

import entities.Cargo;

import java.util.List;

public interface ICargo {
    public Cargo guardar(Cargo cargo);
    public List<Cargo> listarCargo();
    public void eliminarCargo(Long id);
    public Cargo editarCargo(Long id, Cargo cargo);
}
