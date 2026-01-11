import { useState, useEffect } from 'react'
import './App.css'

function App() {
  const [tasks, setTasks] = useState([])
  const [title, setTitle] = useState('')
  const [description, setDescription] = useState('')

  useEffect(() => { fetchTasks() }, [])

  const fetchTasks = () => {
    fetch('http://localhost:8080/api/tasks')
      .then(res => res.json())
      .then(data => setTasks(data))
  }

  const handleCreateTask = (e) => {
    e.preventDefault()
    const newTask = { title, description, completed: false }
    fetch('http://localhost:8080/api/tasks', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(newTask)
    }).then(() => {
      setTitle(''); setDescription(''); fetchTasks();
    })
  }

  const handleDeleteTask = (id) => {
    fetch(`http://localhost:8080/api/tasks/${id}`, { method: 'DELETE' })
      .then(() => fetchTasks())
  }

  // --- NUEVO: Función para cambiar estado ---
  const handleToggleTask = (task) => {
    const updatedTask = { ...task, completed: !task.completed } // Invierte el estado (true <-> false)
    
    fetch(`http://localhost:8080/api/tasks/${task.id}`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(updatedTask)
    }).then(() => fetchTasks())
  }

  return (
    <div className="app-container">
      <h1>🚀 Mi Lista de Tareas</h1>

      <form onSubmit={handleCreateTask} className="task-form">
        <input type="text" placeholder="Nueva tarea..." value={title} onChange={(e) => setTitle(e.target.value)} required />
        <input type="text" placeholder="Descripción..." value={description} onChange={(e) => setDescription(e.target.value)} />
        <button type="submit" className="add-btn">Agregar</button>
      </form>
      
      <div className="task-list">
        {tasks.map(task => (
          <div key={task.id} className={`task-card ${task.completed ? "completed" : ""}`}>
            <div className="card-content">
              {/* Si está completada, tachamos el texto */}
              <h3 style={{ textDecoration: task.completed ? 'line-through' : 'none' }}>
                {task.title}
              </h3>
              <p>{task.description}</p>
            </div>
            
            <div className="actions">
              {/* Botón Check */}
              <button onClick={() => handleToggleTask(task)} className="check-btn">
                {task.completed ? "↩️" : "✅"}
              </button>
              
              {/* Botón Borrar */}
              <button onClick={() => handleDeleteTask(task.id)} className="delete-btn">
                🗑️
              </button>
            </div>
          </div>
        ))}
      </div>
    </div>
  )
}

export default App