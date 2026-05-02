package com.erp.gestor;

import com.erp.modelo.Cliente;
import java.util.ArrayList;
import java.util.List;

public class GestorDatosMemory extends GestorDatos {

    private final List<Cliente> clientes = new ArrayList<>();

    @Override
    public void insertar(Cliente cliente) {
        if (buscar(cliente.getId()) != null) {
            System.out.println("  Error: ya existe un cliente con ID " + cliente.getId());
            return;
        }
        clientes.add(cliente);
        System.out.println("  Cliente insertado en memoria.");
    }

    @Override
    public void actualizar(Cliente cliente) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getId() == cliente.getId()) {
                clientes.set(i, cliente);
                System.out.println("  Cliente actualizado.");
                return;
            }
        }
        System.out.println("  Error: cliente no encontrado.");
    }

    @Override
    public void borrar(int id) {
        boolean eliminado = clientes.removeIf(c -> c.getId() == id);
        if (eliminado) {
            System.out.println("  Cliente eliminado.");
        } else {
            System.out.println("  Error: cliente no encontrado.");
        }
    }

    @Override
    public Cliente buscar(int id) {
        return clientes.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Cliente> listarTodos() {
        return new ArrayList<>(clientes);
    }
}
