from flask import Flask, request, jsonify, send_file
import mysql.connector
from mysql.connector import Error
import os
from io import BytesIO

app = Flask(__name__)

# Database connection
def get_db_connection():
    try:
        connection = mysql.connector.connect(
            host="database",  # This must match the service name in docker-compose.yml
            user="root",
            password="root",
            database="cloud_load_balancer"
        )
        return connection
    except Error as e:
        print(f"Error: {e}")
        return None

@app.route('/upload', methods=['POST'])
def upload_file():
    if 'file' not in request.files or 'user_id' not in request.form:
        return jsonify({"error": "Invalid request, file and user_id required"}), 400

    file = request.files['file']
    user_id = request.form['user_id']

    try:
        connection = get_db_connection()
        if connection:
            cursor = connection.cursor()
            query = """
                INSERT INTO files (file_name, file_content, user_id)
                VALUES (%s, %s, %s)
            """
            cursor.execute(query, (file.filename, file.read(), user_id))
            connection.commit()
            return jsonify({"message": "File uploaded successfully"}), 200
    except Error as e:
        return jsonify({"error": str(e)}), 500
    finally:
        if connection:
            connection.close()

@app.route('/download/<file_id>', methods=['GET'])
def download_file(file_id):
    try:
        connection = get_db_connection()
        if connection:
            cursor = connection.cursor()
            query = "SELECT file_name, file_content FROM files WHERE id = %s"
            cursor.execute(query, (file_id,))
            result = cursor.fetchone()

            if not result:
                return jsonify({"error": "File not found"}), 404

            file_name, file_content = result
            return send_file(
                BytesIO(file_content),
                as_attachment=True,
                download_name=file_name
            )
    except Error as e:
        return jsonify({"error": str(e)}), 500
    finally:
        if connection:
            connection.close()

@app.route('/delete/<file_id>', methods=['DELETE'])
def delete_file(file_id):
    try:
        connection = get_db_connection()
        if connection:
            cursor = connection.cursor()
            query = "DELETE FROM files WHERE id = %s"
            cursor.execute(query, (file_id,))
            connection.commit()

            if cursor.rowcount == 0:
                return jsonify({"error": "File not found"}), 404

            return jsonify({"message": "File deleted successfully"}), 200
    except Error as e:
        return jsonify({"error": str(e)}), 500
    finally:
        if connection:
            connection.close()

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=9000)
