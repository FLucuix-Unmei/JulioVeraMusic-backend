package com.example.FranLucuixProyectoIntegrado.services;

import com.example.FranLucuixProyectoIntegrado.DTOs.*;
import com.example.FranLucuixProyectoIntegrado.entities.*;
import com.example.FranLucuixProyectoIntegrado.repositories.IMetodoPagoRepository;
import com.example.FranLucuixProyectoIntegrado.repositories.IProductoRepository;
import com.example.FranLucuixProyectoIntegrado.repositories.IUsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DTOConverter {

    @Autowired
    private IUsuarioRepository usuarioRepository;

    @Autowired
    private IMetodoPagoRepository metodoPagoRepository;

    @Autowired
    private IProductoRepository productoRepository;

    // ===== Usuario =====
    public UsuarioDTO usuarioToDTO(Usuario usuario) {
        return new UsuarioDTO(
                usuario.getIdUsuario(),
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getRol(),
                usuario.getPassword()
        );
    }

    public Usuario usuarioToEntity(UsuarioDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(dto.getIdUsuario());
        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        usuario.setRol(dto.getRol());
        usuario.setPassword(dto.getPassword());
        return usuario;
    }

    // ===== Producto =====
    public ProductoDTO productoToDTO(Producto producto) {
        ProductoDTO dto = new ProductoDTO(
                producto.getIdProducto(),
                producto.getNombre(),
                producto.getPrecio(),
                producto.getPrecioRebaja(),
                producto.getStock(),
                producto.getDescripcionCorta(),
                producto.getDescripcion(),
                producto.getImagenUrl(),
                producto.getCategoria() != null ? producto.getCategoria().getIdCategoria() : 0,
                producto.isDisponible(),
                producto.isDestacado()
        );
        dto.setDisponible(producto.isDisponible());
        dto.setDestacado(producto.isDestacado());

        // 🔹 Convertir variaciones
        if (producto.getVariaciones() != null && !producto.getVariaciones().isEmpty()) {
            List<ProductoVariacionDTO> variacionesDTO = producto.getVariaciones().stream()
                    .map(this::variacionToDTO)
                    .collect(Collectors.toList());
            dto.setVariaciones(variacionesDTO);
        }

        return dto;
    }

    public Producto productoToEntity(ProductoDTO dto) {
        Producto producto = new Producto();
        producto.setIdProducto(dto.getIdProducto());
        producto.setNombre(dto.getNombre());
        producto.setPrecio(dto.getPrecio());
        producto.setPrecioRebaja(dto.getPrecioRebajado());
        producto.setStock(dto.getStock());
        producto.setDescripcionCorta(dto.getDescripcionCorta());
        producto.setDescripcion(dto.getDescripcion());
        producto.setImagenUrl(dto.getImagenUrl());
        producto.setDisponible(dto.isDisponible());
        producto.setDestacado(dto.isDestacado());

        if (dto.getCategoriaId() > 0) {
            Categoria categoria = new Categoria();
            categoria.setIdCategoria(dto.getCategoriaId());
            producto.setCategoria(categoria);
        }

        if (dto.getVariaciones() != null && !dto.getVariaciones().isEmpty()) {
            List<ProductoVariacion> variaciones = dto.getVariaciones().stream()
                    .map(this::variacionToEntity)
                    .peek(v -> v.setProducto(producto))
                    .collect(Collectors.toList());
            producto.setVariaciones(variaciones);
        }

        return producto;
    }

    // ===== ProductoVariacion =====
    public ProductoVariacionDTO variacionToDTO(ProductoVariacion variacion) {
        return new ProductoVariacionDTO(
                variacion.getIdVariacion(),
                variacion.getProducto().getIdProducto(),
                variacion.getNombre(),
                variacion.getPrecio(),
                variacion.getPrecioRebaja(),
                variacion.getStock(),
                variacion.getSku(),
                variacion.getImagenUrl()
        );
    }

    public ProductoVariacion variacionToEntity(ProductoVariacionDTO dto) {
        ProductoVariacion variacion = new ProductoVariacion();
        variacion.setIdVariacion(dto.getIdVariacion());
        variacion.setNombre(dto.getNombre());
        variacion.setPrecio(dto.getPrecio());
        variacion.setPrecioRebaja(dto.getPrecioRebaja());
        variacion.setStock(dto.getStock());
        variacion.setSku(dto.getSku());
        variacion.setImagenUrl(dto.getImagenUrl());
        return variacion;
    }

    // ===== Carrito =====
    public Carrito carritoToEntity(CarritoDTO dto) {
        Carrito carrito = new Carrito();
        carrito.setIdCarrito(dto.getIdCarrito());

        Usuario usuario = new Usuario();
        usuario.setIdUsuario(dto.getIdUsuario());
        carrito.setUsuario(usuario);

        return carrito;
    }

    public CarritoDTO carritoToDTO(Carrito carrito) {
        return new CarritoDTO(
                carrito.getIdCarrito(),
                carrito.getUsuario().getIdUsuario()
        );
    }

    // ===== Pedido =====
    public Pedido pedidoToEntity(PedidoDTO dto) {
        Pedido pedido = new Pedido();
        pedido.setIdPedido(dto.getIdPedido());
        pedido.setFechapedido(dto.getFechaPedido());
        pedido.setTotal(dto.getTotal());
        pedido.setEstado(dto.getEstado());
        pedido.setDireccion(dto.getDireccion());
        pedido.setFechaEntrega(dto.getFechaEntrega());

        Usuario usuario = usuarioRepository.findById(dto.getIdUsuario())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + dto.getIdUsuario()));
        pedido.setUsuario(usuario);

        MetodoPago metodoPago = metodoPagoRepository.findById(dto.getIdPago())
                .orElseThrow(() -> new RuntimeException("Método de pago no encontrado: " + dto.getIdPago()));
        pedido.setMetodoPago(metodoPago);

        if (dto.getDetalles() != null && !dto.getDetalles().isEmpty()) {
            List<DetallePedido> detalles = dto.getDetalles().stream().map(detalleDTO -> {

                Producto producto = productoRepository.findById(detalleDTO.getIdProducto())
                        .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + detalleDTO.getIdProducto()));

                DetallePedido detalle = new DetallePedido();
                detalle.setId(new DetallePedidoId(dto.getIdPedido(), producto.getIdProducto()));
                detalle.setPedido(pedido);
                detalle.setProducto(producto);
                detalle.setCantidad(detalleDTO.getCantidad());
                detalle.setPrecioUnitario(detalleDTO.getPrecioUnitario());
                return detalle;
            }).collect(Collectors.toList());

            pedido.setDetalles(detalles);
        }

        return pedido;
    }

    public PedidoDTO pedidoToDTO(Pedido pedido) {
        List<DetallePedidoDTO> detallesDTO = null;
        if (pedido.getDetalles() != null) {
            detallesDTO = pedido.getDetalles().stream()
                    .map(this::detallePedidoToDTO)
                    .collect(Collectors.toList());
        }

        return new PedidoDTO(
                pedido.getIdPedido(),
                pedido.getUsuario().getIdUsuario(),
                pedido.getMetodoPago().getIdPago(),
                pedido.getFechapedido(),
                pedido.getTotal(),
                pedido.getEstado(),
                pedido.getDireccion(),
                pedido.getFechaEntrega(),
                detallesDTO
        );
    }

    // ===== MetodoPago =====
    public MetodoPagoDTO metodoPagoToDTO(MetodoPago metodoPago) {
        return new MetodoPagoDTO(
                metodoPago.getIdPago(),
                metodoPago.getTipo()
        );
    }

    public MetodoPago metodoPagoToEntity(MetodoPagoDTO dto) {
        MetodoPago metodoPago = new MetodoPago();
        metodoPago.setIdPago(dto.getIdPago());
        metodoPago.setTipo(dto.getTipo());
        return metodoPago;
    }

    // ===== DetallePedido =====
    public DetallePedidoDTO detallePedidoToDTO(DetallePedido detalle) {
        return new DetallePedidoDTO(
                detalle.getId().getIdPedido(),
                detalle.getId().getIdProducto(),
                detalle.getCantidad(),
                detalle.getPrecioUnitario()
        );
    }

    public DetallePedido detallePedidoToEntity(DetallePedidoDTO dto, Producto producto, Pedido pedido) {
        DetallePedido detalle = new DetallePedido();
        detalle.setId(new DetallePedidoId(pedido.getIdPedido(), producto.getIdProducto()));
        detalle.setPedido(pedido);
        detalle.setProducto(producto);
        detalle.setCantidad(dto.getCantidad());
        detalle.setPrecioUnitario(dto.getPrecioUnitario());
        return detalle;
    }

    // ===== CarritoProducto =====
    public CarritoProductoDTO carritoProductoToDTO(CarritoProducto cp) {
        Integer idVariacion = null;
        if (cp.getVariacion() != null) {
            idVariacion = cp.getVariacion().getIdVariacion();
        }

        return new CarritoProductoDTO(
                cp.getId(),
                cp.getCarrito().getIdCarrito(),
                cp.getProducto().getIdProducto(),
                idVariacion,
                cp.getCantidad()
        );
    }

    public CarritoProducto carritoProductoToEntity(CarritoProductoDTO dto) {
        CarritoProducto cp = new CarritoProducto();

        if (dto.getId() != null) {
            cp.setId(dto.getId());
        }

        cp.setCarrito(new Carrito(dto.getIdCarrito()));
        cp.setProducto(new Producto(dto.getIdProducto()));

        if (dto.getIdVariacion() != null) {
            cp.setVariacion(new ProductoVariacion(dto.getIdVariacion()));
        }

        cp.setCantidad(dto.getCantidad());
        return cp;
    }





    // ===== Chat =====
    public ChatDTO chatToDTO(Chat chat) {
        return new ChatDTO(
                chat.getIdChat(),
                chat.getTitulo(),
                chat.getCliente().getIdUsuario(),
                chat.getFechaCreacion(),
                chat.isCerrado(),
                chat.getFechaCierre()
        );
    }

    public Chat chatToEntity(ChatDTO dto) {
        Chat chat = new Chat();
        chat.setIdChat(dto.getIdChat());
        chat.setTitulo(dto.getTitulo());
        chat.setFechaCreacion(dto.getFechaCreacion());
        chat.setCerrado(dto.isCerrado());
        chat.setFechaCierre(dto.getFechaCierre());

        Usuario cliente = new Usuario();
        cliente.setIdUsuario(dto.getIdCliente());
        chat.setCliente(cliente);

        return chat;
    }

    // ===== Mensaje =====
    public MensajeDTO mensajeToDTO(Mensaje mensaje) {
        return new MensajeDTO(
                mensaje.getIdMensaje(),
                mensaje.getChat().getIdChat(),
                mensaje.getUsuario().getIdUsuario(),
                mensaje.getContenido(),
                mensaje.getFechaEnvio(),
                mensaje.isLeido()
        );
    }

    public Mensaje mensajeToEntity(MensajeDTO dto) {
        Mensaje mensaje = new Mensaje();
        mensaje.setIdMensaje(dto.getIdMensaje());
        mensaje.setContenido(dto.getContenido());
        mensaje.setFechaEnvio(dto.getFechaEnvio());
        mensaje.setLeido(dto.isLeido());

        Usuario usuario = new Usuario();
        usuario.setIdUsuario(dto.getIdUsuario());
        mensaje.setUsuario(usuario);

        Chat chat = new Chat();
        chat.setIdChat(dto.getIdChat());
        mensaje.setChat(chat);

        return mensaje;
    }

    // ===== Categoria =====
    public CategoriaDTO categoriaToDTO(Categoria categoria) {
        return new CategoriaDTO(
                categoria.getIdCategoria(),
                categoria.getNombre(),
                categoria.getImagenUrl(),
                categoria.getPadre() != null ? categoria.getPadre().getIdCategoria() : null
        );
    }

    public Categoria categoriaToEntity(CategoriaDTO dto) {
        Categoria categoria = new Categoria();
        categoria.setIdCategoria(dto.getIdCategoria());
        categoria.setNombre(dto.getNombre());
        categoria.setImagenUrl(dto.getImagenUrl());

        if (dto.getPadreId() != null) {
            Categoria padre = new Categoria();
            padre.setIdCategoria(dto.getPadreId());
            categoria.setPadre(padre);
        }

        return categoria;
    }

    // ===== Atributo =====
    public AtributoDTO atributoToDTO(Atributo atributo) {
        return new AtributoDTO(
                atributo.getIdAtributo(),
                atributo.getNombre()
        );
    }

    public Atributo atributoToEntity(AtributoDTO dto) {
        Atributo atributo = new Atributo();
        atributo.setIdAtributo(dto.getIdAtributo());
        atributo.setNombre(dto.getNombre());
        return atributo;
    }

    // ===== ValorAtributo =====
    public ValorAtributoDTO valorAtributoToDTO(ValorAtributo valor) {
        return new ValorAtributoDTO(
                valor.getIdValor(),
                valor.getValor(),
                valor.getAtributo() != null ? valor.getAtributo().getIdAtributo() : 0
        );
    }

    public ValorAtributo valorAtributoToEntity(ValorAtributoDTO dto) {
        ValorAtributo valor = new ValorAtributo();
        valor.setIdValor(dto.getIdValor());
        valor.setValor(dto.getValor());

        if (dto.getAtributoId() > 0) {
            Atributo atributo = new Atributo();
            atributo.setIdAtributo(dto.getAtributoId());
            valor.setAtributo(atributo);
        }

        return valor;
    }

    // ===== ProductoValorAtributo =====
    public ProductoValorAtributoDTO productoValorAtributoToDTO(ProductoValorAtributo pva) {
        return new ProductoValorAtributoDTO(
                pva.getId(),
                pva.getProducto().getIdProducto(),
                pva.getValorAtributo().getIdValor()
        );
    }

    public ProductoValorAtributo productoValorAtributoToEntity(ProductoValorAtributoDTO dto) {
        ProductoValorAtributo pva = new ProductoValorAtributo();
        pva.setId(dto.getId());

        Producto producto = new Producto();
        producto.setIdProducto(dto.getProductoId());
        pva.setProducto(producto);

        ValorAtributo valor = new ValorAtributo();
        valor.setIdValor(dto.getValorAtributoId());
        pva.setValorAtributo(valor);

        return pva;
    }
}
