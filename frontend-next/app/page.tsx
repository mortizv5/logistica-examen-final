"use client";

import { useEffect, useState } from "react";

const API_BASE =
  process.env.NEXT_PUBLIC_API_BASE || "http://localhost:8080/api/dashboard";

export default function HomePage() {
  const [proveedores, setProveedores] = useState<any[]>([]);
  const [facturas, setFacturas] = useState<any[]>([]);
  const [clientes, setClientes] = useState<any[]>([]);
  const [pedidos, setPedidos] = useState<any[]>([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const [nuevoProveedorId, setNuevoProveedorId] = useState("");
  const [nuevoMonto, setNuevoMonto] = useState("");

  // estilos reutilizables para tablas
  const tableStyle = {
    width: "100%",
    borderCollapse: "collapse" as const,
    backgroundColor: "#111",
  };
  const thStyle = {
    border: "1px solid #333",
    padding: "0.5rem",
    textAlign: "left" as const,
    backgroundColor: "#222",
  };
  const tdStyle = {
    border: "1px solid #333",
    padding: "0.5rem",
  };

  // ---- Cargar datos desde C (que llama a A y B) ----
  const cargarDatos = async () => {
    setLoading(true);
    setError("");
    try {
      const [provRes, facRes, cliRes, pedRes] = await Promise.all([
        fetch(`${API_BASE}/proveedores`),
        fetch(`${API_BASE}/facturas`),
        fetch(`${API_BASE}/clientes`),
        fetch(`${API_BASE}/pedidos`),
      ]);

      if (!provRes.ok || !facRes.ok || !cliRes.ok || !pedRes.ok) {
        throw new Error("Error al obtener datos del backend");
      }

      const [provData, facData, cliData, pedData] = await Promise.all([
        provRes.json(),
        facRes.json(),
        cliRes.json(),
        pedRes.json(),
      ]);

      setProveedores(provData);
      setFacturas(facData);
      setClientes(cliData);
      setPedidos(pedData);
    } catch (err: any) {
      console.error(err);
      setError(err.message || "Error desconocido");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    cargarDatos();
  }, []);

  // ---- Crear factura vía POST a C ----
  const crearFactura = async (e: any) => {
    e.preventDefault();
    setError("");

    try {
      const res = await fetch(`${API_BASE}/facturas`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          proveedorId: Number(nuevoProveedorId),
          montoTotal: Number(nuevoMonto),
        }),
      });

      if (!res.ok) {
        const text = await res.text();
        throw new Error(`Error al crear factura: ${res.status} - ${text}`);
      }

      setNuevoProveedorId("");
      setNuevoMonto("");
      await cargarDatos();
    } catch (err: any) {
      console.error(err);
      setError(err.message || "Error al crear factura");
    }
  };

  return (
    <main
      style={{
        padding: "2rem",
        fontFamily: "sans-serif",
        color: "#fff",
        background: "#000",
        minHeight: "100vh",
      }}
    >
      <h1>Dashboard de Logística</h1>
      <p>Frontend Next.js consumiendo el componente C (que llama a A y B).</p>

      {loading && <p>Cargando datos...</p>}
      {error && (
        <p style={{ color: "red" }}>
          <strong>Error:</strong> {error}
        </p>
      )}

      <button onClick={cargarDatos} style={{ marginBottom: "1rem" }}>
        Recargar datos
      </button>

      {/* ---------------- PROVEEDORES (B) ---------------- */}
      <section style={{ marginBottom: "2rem" }}>
        <h2>Proveedores</h2>
        <table style={tableStyle}>
          <thead>
            <tr>
              <th style={thStyle}>ID</th>
              <th style={thStyle}>Código</th>
              <th style={thStyle}>Nombre</th>
              <th style={thStyle}>Email</th>
              <th style={thStyle}>Teléfono</th>
              <th style={thStyle}>Dirección</th>
              <th style={thStyle}>Fecha Registro</th>
              <th style={thStyle}>Estado</th>
            </tr>
          </thead>
          <tbody>
            {proveedores.map((p) => (
              <tr key={p.id}>
                <td style={tdStyle}>{p.id}</td>
                <td style={tdStyle}>{p.codigo}</td>
                <td style={tdStyle}>{p.nombre}</td>
                <td style={tdStyle}>{p.email}</td>
                <td style={tdStyle}>{p.telefono}</td>
                <td style={tdStyle}>{p.direccion}</td>
                <td style={tdStyle}>{p.fechaRegistro}</td>
                <td style={tdStyle}>{p.estado}</td>
              </tr>
            ))}
            {proveedores.length === 0 && (
              <tr>
                <td style={tdStyle} colSpan={8}>
                  No hay proveedores
                </td>
              </tr>
            )}
          </tbody>
        </table>
      </section>

      {/* ---------------- FACTURAS (B) ---------------- */}
      <section style={{ marginBottom: "2rem" }}>
        <h2>Facturas</h2>
        <table style={tableStyle}>
          <thead>
            <tr>
              <th style={thStyle}>ID</th>
              <th style={thStyle}>Código</th>
              <th style={thStyle}>Fecha Emisión</th>
              <th style={thStyle}>Monto Total</th>
              <th style={thStyle}>Estado</th>
              <th style={thStyle}>Proveedor</th>
            </tr>
          </thead>
          <tbody>
            {facturas.map((f) => (
              <tr key={f.id}>
                <td style={tdStyle}>{f.id}</td>
                <td style={tdStyle}>{f.codigo}</td>
                <td style={tdStyle}>{f.fechaEmision}</td>
                <td style={tdStyle}>{f.montoTotal}</td>
                <td style={tdStyle}>{f.estado}</td>
                <td style={tdStyle}>{f.proveedor?.nombre}</td>
              </tr>
            ))}
            {facturas.length === 0 && (
              <tr>
                <td style={tdStyle} colSpan={6}>
                  No hay facturas
                </td>
              </tr>
            )}
          </tbody>
        </table>
      </section>

      {/* ---------------- CREAR FACTURA ---------------- */}
      <section style={{ marginBottom: "2rem" }}>
        <h2>Crear nueva factura</h2>
        <form onSubmit={crearFactura} style={{ maxWidth: "400px" }}>
          <div style={{ marginBottom: "0.5rem" }}>
            <label>
              ID Proveedor:
              <input
                type="number"
                value={nuevoProveedorId}
                onChange={(e) => setNuevoProveedorId(e.target.value)}
                required
                style={{ marginLeft: "0.5rem", width: "100%" }}
              />
            </label>
          </div>
          <div style={{ marginBottom: "0.5rem" }}>
            <label>
              Monto total:
              <input
                type="number"
                step="0.01"
                value={nuevoMonto}
                onChange={(e) => setNuevoMonto(e.target.value)}
                required
                style={{ marginLeft: "0.5rem", width: "100%" }}
              />
            </label>
          </div>
          <button type="submit">Guardar factura</button>
        </form>
      </section>

      {/* ---------------- CLIENTES (A) ---------------- */}
      <section style={{ marginBottom: "2rem" }}>
        <h2>Clientes (desde componente A)</h2>
        <table style={tableStyle}>
          <thead>
            <tr>
              <th style={thStyle}>ID</th>
              <th style={thStyle}>Código</th>
              <th style={thStyle}>Nombre</th>
              <th style={thStyle}>Email</th>
              <th style={thStyle}>Teléfono</th>
            </tr>
          </thead>
          <tbody>
            {clientes.map((c) => (
              <tr key={c.id}>
                <td style={tdStyle}>{c.id}</td>
                <td style={tdStyle}>{c.codigo}</td>
                <td style={tdStyle}>{c.nombre}</td>
                <td style={tdStyle}>{c.email}</td>
                <td style={tdStyle}>{c.telefono}</td>
              </tr>
            ))}
            {clientes.length === 0 && (
              <tr>
                <td style={tdStyle} colSpan={5}>
                  No hay clientes
                </td>
              </tr>
            )}
          </tbody>
        </table>
      </section>

      {/* ---------------- PEDIDOS (A) ---------------- */}
      <section>
        <h2>Pedidos (desde componente A)</h2>
        <table style={tableStyle}>
          <thead>
            <tr>
              <th style={thStyle}>ID</th>
              <th style={thStyle}>Código</th>
              <th style={thStyle}>Cliente</th>
              <th style={thStyle}>Fecha creación</th>
              <th style={thStyle}>Total</th>
              <th style={thStyle}>Estado</th>
            </tr>
          </thead>
          <tbody>
            {pedidos.map((p) => (
              <tr key={p.id}>
                <td style={tdStyle}>{p.id}</td>
                <td style={tdStyle}>{p.codigo}</td>
                <td style={tdStyle}>{p.cliente?.nombre}</td>
                <td style={tdStyle}>{p.fechaCreacion}</td>
                <td style={tdStyle}>{p.total}</td>
                <td style={tdStyle}>{p.estado}</td>
              </tr>
            ))}
            {pedidos.length === 0 && (
              <tr>
                <td style={tdStyle} colSpan={6}>
                  No hay pedidos
                </td>
              </tr>
            )}
          </tbody>
        </table>
      </section>
    </main>
  );
}
