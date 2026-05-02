package com.erp.gestor;

import com.erp.modelo.Cliente;
import java.util.List;

public abstract class GestorDatos {

    public abstract void insertar(Cliente cliente);

    public abstract void actualizar(Cliente cliente);

    public abstract void borrar(int id);

    public abstract Cliente buscar(int id);

    public abstract List<Cliente> listarTodos();
}
