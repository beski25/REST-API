from flask import Flask, jsonify, request
from datetime import date, datetime, timedelta

app = Flask(__name__)

tasks = []
next_id = 1

class Task:
    def __init__(self, title, completed=False):
        global next_id
        self.id = next_id
        next_id += 1
        self.title = title
        self.completed = completed

        today = date.today()
        now_datetime = datetime.now()

        self.productDueDate = today + timedelta(days=5) # ProductDueDate
        self.orderDeliveryDate = now_datetime + timedelta(days=5) # OrderDeliveryDate

    def to_dict(self):
        return {
            "id": self.id,
            "title": self.title,
            "completed": self.completed,
            "productDueDate": self.productDueDate.isoformat(),
            "orderDeliveryDate": self.orderDeliveryDate.isoformat()
        }

@app.route('/api/tasks', methods=['POST'])
def create_task():
    data = request.get_json()
    if 'title' not in data:
        return jsonify({"error": "Missing title"}), 400

    new_task = Task(title=data['title'])
    tasks.append(new_task)
    return jsonify(new_task.to_dict()), 201

@app.route('/api/tasks', methods=['GET'])
def get_all_tasks():
    return jsonify([t.to_dict() for t in tasks])

@app.route('/api/tasks/<int:task_id>', methods=['GET'])
def get_task_by_id(task_id):
    task = next((t for t in tasks if t.id == task_id), None)
    if task is None:
        return jsonify({"error": "Task not found"}), 404
    return jsonify(task.to_dict())

@app.route('/api/tasks/<int:task_id>', methods=['PUT'])
def update_task(task_id):
    task = next((t for t in tasks if t.id == task_id), None)
    if task is None:
        return jsonify({"error": "Task not found"}), 404

    data = request.get_json()
    task.title = data.get('title', task.title)
    task.completed = data.get('completed', task.completed)
    return jsonify(task.to_dict())

@app.route('/api/tasks/<int:task_id>', methods=['DELETE'])
def delete_task(task_id):
    global tasks
    initial_length = len(tasks)
    tasks = [t for t in tasks if t.id != task_id]
    if len(tasks) == initial_length:
        return jsonify({"error": "Task not found"}), 404
    return '', 204 # HTTP 204 No Content

if __name__ == '__main__':
    app.run(debug=True, port=5000)