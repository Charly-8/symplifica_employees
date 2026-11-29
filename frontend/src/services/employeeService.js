export async function getAllEmployees() {
  const res = await fetch('api/employees');
  if(!res.ok) throw new Error("Error al listar empleados");
  return res.json();
}
